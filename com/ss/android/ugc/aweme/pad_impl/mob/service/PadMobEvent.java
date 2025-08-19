package com.ss.android.ugc.aweme.pad_impl.mob.service;

import X.C1105300elB;
import X.C1222350hny;
import X.InterfaceC21684919n2;
import android.app.Activity;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.pad_api.experiment.PadMobOptimizeExperiment;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PadMobEvent {
    public static final PadMobEvent LIZ = new PadMobEvent();
    public static int LIZIZ;
    public static final Lazy LIZJ;

    static {
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        int i = 1;
        if (displayMetrics == null || displayMetrics.widthPixels <= displayMetrics.heightPixels) {
            i = 0;
        }
        LIZIZ = i;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(773));
        if (!PadMobOptimizeExperiment.LIZ()) {
            ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(new InterfaceC21684919n2() { // from class: X.18GM
                public static final /* synthetic */ int LIZ = 0;

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD log, String channelId) {
                    Intrinsics.checkNotNullParameter(log, "log");
                    Intrinsics.checkNotNullParameter(channelId, "channelId");
                    return true;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD log) {
                    Intrinsics.checkNotNullParameter(log, "log");
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        if (C1222350hny.LIZ(topActivity)) {
                            Map<String, Object> map = log.LIZJ;
                            if (map != null) {
                                map.put("is_huawei_landscape", ProfileManager.VERSION);
                                return true;
                            }
                            return true;
                        }
                        Map<String, Object> map2 = log.LIZJ;
                        if (map2 == null) {
                            return true;
                        }
                        map2.put("is_huawei_landscape", "0");
                        return true;
                    }
                    return true;
                }
            });
        }
    }

    public final void onEvent(String str, JSONObject jSONObject) {
        Activity topActivity;
        String ppeLane = null;
        if (PadMobOptimizeExperiment.LIZ()) {
            if (jSONObject != null) {
                jSONObject.put("is_pad_landscape", LIZIZ);
                Lazy lazy = LIZJ;
                LocalTestApi localTestApi = (LocalTestApi) lazy.getValue();
                if (localTestApi != null && localTestApi.enablePpe()) {
                    LocalTestApi localTestApi2 = (LocalTestApi) lazy.getValue();
                    if (localTestApi2 != null) {
                        ppeLane = localTestApi2.getPpeLane();
                    }
                    jSONObject.put("ppe_env", ppeLane);
                    return;
                }
                return;
            }
            return;
        }
        if (jSONObject == null || (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        if (C1222350hny.LIZ(topActivity)) {
            jSONObject.put("is_huawei_landscape", ProfileManager.VERSION);
        } else {
            jSONObject.put("is_huawei_landscape", "0");
        }
        Lazy lazy2 = PadUiUtil.LIZ;
        AppContextManager.INSTANCE.getApplicationContext();
        jSONObject.put("is_pad_landscape", PadUiUtil.LIZIZ() ? 1 : 0);
        DuxWindowAdaptManager.INSTANCE.getClass();
        jSONObject.put("is_pad_full_screen", DuxWindowAdaptManager.LJIIJJI());
        if (DuxWindowAdaptManager.LJI(null).LIZLLL > 0) {
            jSONObject.put("app_window_ratio", Float.valueOf(MathKt__MathJVMKt.roundToInt((r0.LIZJ * 100.0f) / r4) / 100.0f));
        }
        LocalTestApi localTestApi3 = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (!localTestApi3.enablePpe()) {
            return;
        }
        jSONObject.put("ppe_env", localTestApi3.getPpeLane());
    }
}
