package com.bytedance.ug.sdk.luckycat.impl.settings;

import X.C1150310fvm;
import X.C1156150g5C;
import X.C1156160g5D;
import X.C436220Gwr;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.settings.DogSettingsManager;
import com.bytedance.ug.sdk.luckydog.service.SettingsListener;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DogSettingsManager implements SettingsListener<JSONObject> {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final AtomicBoolean LIZIZ;
    public static final Lazy LIZJ;
    public static final List<SettingsListener<C1156160g5D>> LIZLLL;
    public static volatile C1156150g5C LJ;
    public static final DogSettingsManager LJFF;

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final /* synthetic */ void fail() {
        SettingsListener.CC.$default$fail(this);
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final void update() {
        C436220Gwr.LIZ.submit(new Runnable() { // from class: X.0g5B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KProperty[] kPropertyArr = DogSettingsManager.LIZ;
                List<SettingsListener<C1156160g5D>> list = DogSettingsManager.LIZLLL;
                synchronized (list) {
                    Iterator<SettingsListener<C1156160g5D>> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().update();
                    }
                }
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DogSettingsManager.class), "mGson", "getMGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJFF = new DogSettingsManager();
        LIZIZ = new AtomicBoolean(false);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(132));
        LIZLLL = new ArrayList();
    }

    public final C1156160g5D LIZ(Context context) {
        if (LJ == null) {
            synchronized (this) {
                if (LJ == null) {
                    String settings = C1150310fvm.LIZIZ(context, "luckycat_product_configs.prefs").LIZJ("dog_activity_settings", "");
                    Intrinsics.checkExpressionValueIsNotNull(settings, "settings");
                    if (settings.length() > 0) {
                        try {
                            LJFF.getClass();
                            Lazy lazy = LIZJ;
                            KProperty[] kPropertyArr = LIZ;
                            C1156160g5D settingsBean = (C1156160g5D) ((Gson) lazy.getValue()).fromJson(settings, C1156160g5D.class);
                            Intrinsics.checkExpressionValueIsNotNull(settingsBean, "settingsBean");
                            LJ = new C1156150g5C(settingsBean, settings);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.set1.dog", "gset1andsostr2", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                if (LJ == null) {
                    LJ = new C1156150g5C(new C1156160g5D(), "");
                }
            }
        }
        C1156150g5C c1156150g5C = LJ;
        if (c1156150g5C == null) {
            Intrinsics.throwNpe();
        }
        return c1156150g5C.LIZ;
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final void update(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            try {
                Lazy lazy = LIZJ;
                KProperty[] kPropertyArr = LIZ;
                final C1156160g5D settingModel = (C1156160g5D) ((Gson) lazy.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C1156160g5D.class);
                synchronized (this) {
                    Intrinsics.checkExpressionValueIsNotNull(settingModel, "settingModel");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "settings.toString()");
                    LJ = new C1156150g5C(settingModel, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                C436220Gwr.LIZ.submit(new Runnable() { // from class: X.0g5A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1156160g5D c1156160g5D;
                        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
                        DogSettingsManager.LJFF.getClass();
                        Lazy lazy2 = DogSettingsManager.LIZJ;
                        KProperty[] kPropertyArr2 = DogSettingsManager.LIZ;
                        c1150310fvmLIZ.LJI("dog_activity_settings", GsonProtectorUtils.toJson((Gson) lazy2.getValue(), settingModel));
                        List<SettingsListener<C1156160g5D>> list = DogSettingsManager.LIZLLL;
                        synchronized (list) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                SettingsListener settingsListener = (SettingsListener) it.next();
                                KProperty[] kPropertyArr3 = DogSettingsManager.LIZ;
                                C1156150g5C c1156150g5C = DogSettingsManager.LJ;
                                if (c1156150g5C != null) {
                                    c1156160g5D = c1156150g5C.LIZ;
                                } else {
                                    c1156160g5D = null;
                                }
                                settingsListener.update(c1156160g5D);
                            }
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.set1.dog", "u", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
