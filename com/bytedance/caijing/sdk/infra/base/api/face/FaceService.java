package com.bytedance.caijing.sdk.infra.base.api.face;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import android.view.SurfaceView;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface FaceService extends ICJService {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* loaded from: classes30.dex */
    public interface IFaceServiceCallback<T> {
        void callback(T t2);
    }

    void ensurePluginReady(Context context, CJCallback<PluginState> cJCallback, String str);

    Activity[] getHostActivityStack();

    void init(SurfaceView surfaceView);

    void initVirtual(List<String> list, IFaceServiceCallback<Boolean> iFaceServiceCallback);

    boolean invokeFace(Context context, Map<String, String> map, TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback);

    boolean isExternalTargetSecure(Intent intent, Context context);

    void release();

    void setImage(byte[] bArr, int i, int i2);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Pair<Integer, String> FACE_PLUGIN_DEFAULT_ERROR = new Pair<>(-10000, "服务正在启动，请稍等");
        public static final Pair<Integer, String> FACE_PLUGIN_ENSURE_NOT_IMP = new Pair<>(-10001, "宿主没有实现插件确保逻辑");
        public static final Pair<Integer, String> FACE_PLUGIN_ENSURE_INIT_EXCEPTION = new Pair<>(-10002, "获取活体插件包名异常");
        public static final Pair<Integer, String> FACE_CAMERA_PERMISSION_REQUEST_FAILED = new Pair<>(-10003, "无法使用相机，请检查是否打开相机权限");

        public final Pair<Integer, String> getFACE_CAMERA_PERMISSION_REQUEST_FAILED() {
            return FACE_CAMERA_PERMISSION_REQUEST_FAILED;
        }

        public final Pair<Integer, String> getFACE_PLUGIN_DEFAULT_ERROR() {
            return FACE_PLUGIN_DEFAULT_ERROR;
        }

        public final Pair<Integer, String> getFACE_PLUGIN_ENSURE_INIT_EXCEPTION() {
            return FACE_PLUGIN_ENSURE_INIT_EXCEPTION;
        }

        public final Pair<Integer, String> getFACE_PLUGIN_ENSURE_NOT_IMP() {
            return FACE_PLUGIN_ENSURE_NOT_IMP;
        }

        public final JSONObject buildParams(boolean z, int i, int i2, String str, String errorDetail, String str2, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(errorDetail, "errorDetail");
            JSONObject jSONObject2 = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject2, "success", Boolean.valueOf(z));
            KtSafeMethodExtensionKt.safePut(jSONObject2, "errorCode", Integer.valueOf(i));
            KtSafeMethodExtensionKt.safePut(jSONObject2, "serverCode", Integer.valueOf(i2));
            if (str == null) {
                str = "";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject2, "errorMsg", str);
            KtSafeMethodExtensionKt.safePut(jSONObject2, "errorDetail", errorDetail);
            if (str2 == null) {
                str2 = "";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject2, "ticket", str2);
            Object obj = jSONObject;
            if (jSONObject == null) {
                obj = "";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject2, "jsonData", obj);
            return jSONObject2;
        }
    }

    public static final class DefaultImpls {
        public static Activity[] getHostActivityStack(FaceService faceService) {
            return null;
        }

        public static void init(FaceService faceService, SurfaceView surfaceView) {
        }

        public static boolean isExternalTargetSecure(FaceService faceService, Intent intent, Context context) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(context, "context");
            return true;
        }

        public static void release(FaceService faceService) {
        }

        public static void setImage(FaceService faceService, byte[] bArr, int i, int i2) {
        }

        public static void initVirtual(FaceService faceService, List<String> list, IFaceServiceCallback<Boolean> iFaceServiceCallback) {
            if (iFaceServiceCallback != null) {
                iFaceServiceCallback.callback(Boolean.FALSE);
            }
        }

        public static void ensurePluginReady(FaceService faceService, Context ctx, CJCallback<PluginState> callback, String riskSource) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(riskSource, "riskSource");
            Companion companion = FaceService.Companion;
            Object first = companion.getFACE_PLUGIN_ENSURE_NOT_IMP().first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            int iIntValue = ((Number) first).intValue();
            Object second = companion.getFACE_PLUGIN_ENSURE_NOT_IMP().second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            callback.onResult(new CJResult<>(iIntValue, (String) second, null));
        }
    }
}
