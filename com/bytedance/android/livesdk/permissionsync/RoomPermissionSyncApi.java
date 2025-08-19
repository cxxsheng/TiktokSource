package com.bytedance.android.livesdk.permissionsync;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes34.dex */
public interface RoomPermissionSyncApi {
    @GET("/webcast/distribution/check_permission/")
    Observable<C941030aUE<CheckPermissionResponse>> checkPermission(@QueryMap HashMap<String, String> map);

    public static final class CheckPermissionResponse {

        @SerializedName("allow")
        public final boolean allow;

        @SerializedName("text")
        public final String text;

        public final boolean getAllow() {
            return this.allow;
        }

        public final String getText() {
            return this.text;
        }

        public CheckPermissionResponse() {
            this(false, "");
        }

        public CheckPermissionResponse(boolean z, String str) {
            this.allow = z;
            this.text = str;
        }
    }
}
