package com.bytedance.android.livesdk.padutils;

import X.C1621630sBy;
import X.C2269491DlY;
import X.C2270181Dmf;
import android.content.Context;
import android.provider.Settings;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class PadConfigUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static Boolean LIZIZ;
    public static Boolean LIZJ;

    @Deprecated(message = "VSPad播放器实验命中时可能不准 VS下使用UIState")
    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ() {
        String devicePlatform;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            devicePlatform = iMiddleWareHostContext.getDevicePlatform();
        } else {
            devicePlatform = null;
        }
        return Intrinsics.areEqual("Android_Pad", devicePlatform);
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        String string = C1621630sBy.LJIJI().getConfiguration().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hw-magic-windows", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "miui-magic-windows", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Context contextLJI;
        Boolean bool;
        if (LIZIZ == null) {
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null) {
                Boolean bool2 = Boolean.FALSE;
                bool = (Boolean) iMiddleWareHostContext.getHostABValue("douyin_pad_ui_opt_setting", "pad_ui_adapter", bool2, bool2);
            } else {
                bool = null;
            }
            LIZIZ = bool;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get host pad ： ");
            sb.append(LIZIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALogger.i("PadConfig", msg);
        }
        if (LIZJ == null) {
            LIZJ = Boolean.valueOf(new SettingKey<Boolean>() { // from class: X.0aMI
                {
                    Boolean bool3 = Boolean.FALSE;
                }
            }.getValue().booleanValue());
        }
        Boolean bool3 = LIZIZ;
        Boolean bool4 = Boolean.TRUE;
        boolean z = true;
        if (Intrinsics.areEqual(bool3, bool4) && LIZ() && !Intrinsics.areEqual(LIZJ, bool4)) {
            C2269491DlY c2269491DlY = C2269491DlY.LIZ;
            if (!Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.12Cc
                {
                    Boolean bool5 = Boolean.TRUE;
                }
            }.getValue(), Boolean.FALSE)) {
                IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                if (iMiddlewareHostBusiness != null && iMiddlewareHostBusiness.isUserAgreePrivacyPolicy()) {
                    if (C2269491DlY.LIZIZ == null && (contextLJI = C1621630sBy.LJI()) != null) {
                        C2270181Dmf c2270181Dmf = new C2270181Dmf(contextLJI, AFLambdaS302S0000000_6.get$arr$(278));
                        C2269491DlY.LIZIZ = c2270181Dmf;
                        c2270181Dmf.enable();
                    }
                } else if (!C2269491DlY.LIZJ) {
                    if (iMiddlewareHostBusiness == null || !iMiddlewareHostBusiness.addPrivacyAgreeListener(c2269491DlY)) {
                        z = false;
                    }
                    C2269491DlY.LIZJ = z;
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1) {
            return false;
        }
        return true;
    }
}
