package com.bytedance.minigame.merge.appbase;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpConfigFlavor {

    public static class AuthorizeDescription {
        public String address;
        public String album;
        public String camera;
        public String record;
        public String userLocation;

        public String getAddress() {
            return this.address;
        }

        public String getAlbum() {
            return this.album;
        }

        public String getCamera() {
            return this.camera;
        }

        public String getRecord() {
            return this.record;
        }

        public String getUserLocation() {
            return this.userLocation;
        }

        public static AuthorizeDescription parseAuthorizeDescription(JSONObject jSONObject) {
            AuthorizeDescription authorizeDescription = new AuthorizeDescription();
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("scope.userLocation");
                if (jSONObjectOptJSONObject != null) {
                    authorizeDescription.userLocation = jSONObjectOptJSONObject.optString("desc", null);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("scope.address");
                if (jSONObjectOptJSONObject2 != null) {
                    authorizeDescription.address = jSONObjectOptJSONObject2.optString("desc", null);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("scope.record");
                if (jSONObjectOptJSONObject3 != null) {
                    authorizeDescription.record = jSONObjectOptJSONObject3.optString("desc", null);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("scope.album");
                if (jSONObjectOptJSONObject4 != null) {
                    authorizeDescription.album = jSONObjectOptJSONObject4.optString("desc", null);
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("scope.camera");
                if (jSONObjectOptJSONObject5 != null) {
                    authorizeDescription.camera = jSONObjectOptJSONObject5.optString("desc", null);
                }
            }
            return authorizeDescription;
        }
    }
}
