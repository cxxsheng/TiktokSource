package com.ss.android.ugc.aweme.task.test;

import O.O;
import X.C1101900efh;
import X.C1102740eh3;
import X.InterfaceC1101640efH;
import X.InterfaceC1102150eg6;
import X.InterfaceC1102410egW;
import Y.AObjectS163S0100000_25;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.task.test.NeoTestTrigger;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class NeoTestTrigger implements InterfaceC1102150eg6 {
    public static final C1101900efh Companion = new Object() { // from class: X.0efh
    };
    public Observer<C1102740eh3> observer;

    @Override // X.InterfaceC1102150eg6
    public void onDestory() {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 368);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, final InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    NeoTestTrigger neoTestTrigger = this.a;
                    AObjectS163S0100000_25 aObjectS163S0100000_25 = new AObjectS163S0100000_25(delegate, 25);
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
                    if (obj == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(C0UN5.class).getQualifiedName()));
                    }
                    if (!(obj instanceof C0UN5)) {
                        obj = null;
                    }
                    C0UN5 c0un5 = (C0UN5) obj;
                    if (c0un5 != null) {
                        c0un5.LJIIL(ProcessLifecycleOwner.Companion.get(), aObjectS163S0100000_25);
                    }
                    neoTestTrigger.observer = aObjectS163S0100000_25;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.tes.NeoTestTrigger$onCreate$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
