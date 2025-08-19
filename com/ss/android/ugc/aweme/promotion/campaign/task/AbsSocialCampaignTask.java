package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C0G0B;
import X.C1105550ela;
import X.C1105560elb;
import X.C1105660ell;
import X.C1105700elp;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.promotion.campaign.api.SocialCampaignApi;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS17S0410000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public abstract class AbsSocialCampaignTask {
    public static final /* synthetic */ int b = 0;
    public final C1105700elp a;

    static {
        new Companion();
    }

    public boolean LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return true;
    }

    public void LIZLLL(Bundle bundle, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public AbsSocialCampaignTask(C1105700elp params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }

    public static final class Companion {
        public static void LIZLLL(String toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            if (!StringsKt__StringsKt.isBlank(toast)) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                DmtToast.makeNegativeToast(currentActivity, toast).show();
            }
        }

        public static void LIZJ(String str, String schema, boolean z) {
            if (z) {
                if (Intrinsics.areEqual(str, "schema")) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    SmartRouter.buildRoute(currentActivity, schema).open();
                    return;
                }
                if (!Intrinsics.areEqual(str, "toast")) {
                    return;
                }
                LIZLLL(schema);
            }
        }

        public static void LIZ(FamiliarActivityTriggerParam params, Function0 clearTask, Function2 handleSchema, Function2 function2, boolean z) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(handleSchema, "handleSchema");
            Intrinsics.checkNotNullParameter(clearTask, "clearTask");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbsSocialCampaignTask.finish: params=");
            sb.append(params);
            C1105550ela.LIZ(StringBuilderCache.release(sb));
            C0G0B.LIZ(SocialCampaignApi.LIZ(params)).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS17S0410000_25(params, (FamiliarActivityTriggerParam) clearTask, (Function0<Unit>) function2, (Function2<? super C1105560elb, ? super String, Unit>) handleSchema, (Function2<? super String, ? super String, Unit>) z, false), 100), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(params, 172), 100));
        }
    }

    public void LIZIZ(Bundle bundle, Function2<? super String, ? super String, Unit> handleSchema, Function0<Unit> completeCallback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(handleSchema, "handleSchema");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        C1105660ell c1105660ell = new C1105660ell();
        C1105700elp c1105700elp = this.a;
        c1105660ell.LIZ = c1105700elp.LIZ;
        c1105660ell.LIZIZ = c1105700elp.LIZIZ;
        c1105660ell.LIZJ = c1105700elp.LIZJ;
        Companion.LIZ(c1105660ell.LIZ(), completeCallback, handleSchema, null, true);
    }
}
