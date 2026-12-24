

# PkceSettings

PKCE settings for hosted login.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**pkceRequired** | **Boolean** | Whether PKCE is required at hosted login entry. Required when updating PKCE settings; defaults to false for unconfigured environments. |  |
|**pkceStartUrl** | **String** | HTTP(S) URL where the application starts PKCE. Required when updating PKCE settings. An empty string uses callback_url. |  |



