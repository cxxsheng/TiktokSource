package com.bytedance.android.window.shop.eventcard.handler;

import X.C026F;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public /* synthetic */ class LynxABReadHandler$handleEvent$reader$2 extends FunctionReferenceImpl implements Function1<String, Object> {
    public LynxABReadHandler$handleEvent$reader$2(Object obj) {
        super(1, obj, C026F.class, "readShopAB", "readShopAB(Ljava/lang/String;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting(p0, String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                return OptSettingManager.getShopSetting(p0, obj, "");
            }
            Object obj2 = ExperimentEntityUtiilKt.setting(p0, String.class, "", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            return obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.eve18.hos.ech14", "reasho1ab", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
