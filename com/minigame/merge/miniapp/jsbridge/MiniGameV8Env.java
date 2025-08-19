package com.minigame.merge.miniapp.jsbridge;

import android.app.Application;
import android.os.Build;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.Serializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.miniapp.jsbridge.NativeBridgeAB;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameV8Env {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.jsbridge.MiniGameV8Env.LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext):org.json.JSONObject");
    }

    public static Function1 LIZ(final BaseBundleModel baseBundle, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        final Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        final int iCeil = (int) Math.ceil(DevicesUtil.getScreenWidth(application) / DevicesUtil.getPixelRadio(application));
        final int screenHeight = (DevicesUtil.getScreenHeight(application) * iCeil) / DevicesUtil.getScreenWidth(application);
        return new ALambdaS234S0300000_11(new Function1<ObjectSerializer, Unit>() { // from class: com.minigame.merge.miniapp.jsbridge.MiniGameV8Env$initEnv$deviceInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ObjectSerializer objectSerializer) {
                String language;
                ObjectSerializer objectSerializer2 = objectSerializer;
                Intrinsics.checkNotNullParameter(objectSerializer2, "$this$null");
                float pixelRadio = DevicesUtil.getPixelRadio(application);
                String BRAND = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                objectSerializer2.key(Constants.PHONE_BRAND).value(BRAND);
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                objectSerializer2.key("model").value(MODEL);
                String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
                Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(\"\")");
                objectSerializer2.key("did").value(deviceId);
                objectSerializer2.key("pixelRatio").value(pixelRadio);
                if (z) {
                    objectSerializer2.key("screenWidth").value(iCeil);
                    objectSerializer2.key("screenHeight").value(screenHeight);
                }
                objectSerializer2.key("platform").value("android");
                String RELEASE = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                objectSerializer2.key("system").value(RELEASE);
                Serializer serializerKey = objectSerializer2.key("lang");
                Locale currentLocale = LocaleManager.getInst().getCurrentLocale(application);
                if (currentLocale != null) {
                    language = currentLocale.getLanguage();
                } else {
                    language = null;
                }
                serializerKey.value((Object) language);
                objectSerializer2.key("statusBarHeight").value(UIUtils.px2dip(application, DevicesUtil.getStatusBarHeight(application)));
                return Unit.INSTANCE;
            }
        }, (Function1<? super ObjectSerializer, Unit>) AFLambdaS364S0000000_11.get$arr$(66), new Function1<ObjectSerializer, Unit>() { // from class: com.minigame.merge.miniapp.jsbridge.MiniGameV8Env$initEnv$sdkInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ObjectSerializer objectSerializer) {
                ObjectSerializer objectSerializer2 = objectSerializer;
                Intrinsics.checkNotNullParameter(objectSerializer2, "$this$null");
                objectSerializer2.key("nativeSDKVersion").value(MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
                String updateVersionStr = baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
                Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
                objectSerializer2.key("sdkVersion").value(updateVersionStr);
                boolean z3 = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("step 1 isSc:");
                sb.append(z);
                BdpLogger.i("V8Env", StringBuilderCache.release(sb));
                objectSerializer2.key("isSc").value(z);
                objectSerializer2.key("isPlayable").value(z2);
                Serializer serializerKey = objectSerializer2.key("useNativeBridge");
                if (z || !NativeBridgeAB.available(baseBundle.getBaseBundleModel())) {
                    z3 = false;
                }
                serializerKey.value(z3);
                return Unit.INSTANCE;
            }
        }, (Function1<? super ObjectSerializer, Unit>) 7);
    }
}
