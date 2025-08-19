package com.ss.android.ugc.aweme.account.business.network;

import X.C793500Uxl;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class NetworkException extends Throwable {
    public static final C793500Uxl Companion = new C793500Uxl();
    public final BaseApiResponse baseApiResponse;
    public final int errorCode;
    public final String errorMsg;
    public final JSONObject extra;
    public final Scene scene;
    public final Step step;

    public final BaseApiResponse getBaseApiResponse() {
        return this.baseApiResponse;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final Scene getScene() {
        return this.scene;
    }

    public final Step getStep() {
        return this.step;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(int i, String str, Scene scene, Step step, JSONObject jSONObject, BaseApiResponse baseApiResponse) {
        super(str);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.errorCode = i;
        this.errorMsg = str;
        this.scene = scene;
        this.step = step;
        this.extra = jSONObject;
        this.baseApiResponse = baseApiResponse;
    }
}
