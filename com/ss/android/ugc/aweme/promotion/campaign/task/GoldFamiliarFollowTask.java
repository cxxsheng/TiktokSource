package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C0G0B;
import X.C1105660ell;
import X.C1105700elp;
import Y.AConsumerS112S0100000_25;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.promotion.campaign.api.SocialCampaignApi;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldFamiliarFollowTask extends AbsSocialCampaignTask {
    public final Lazy c;
    public boolean d;

    public final IGoldFamiliarFollowService LJFF() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IGoldFamiliarFollowService) value;
    }

    public final void LJ() {
        this.d = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoldFamiliarFollowTask_delayInvokeSwapListener");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0elf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF().LIZ();
            }
        }, 2000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldFamiliarFollowTask(C1105700elp params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(403));
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZIZ(Bundle bundle, Function2<? super String, ? super String, Unit> handleSchema, Function0<Unit> completeCallback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(handleSchema, "handleSchema");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        String string = bundle.getString("follow_target_uid");
        String string2 = bundle.getString("activity_id");
        String string3 = bundle.getString("enter_from");
        C1105660ell c1105660ell = new C1105660ell();
        c1105660ell.LIZ = string2;
        c1105660ell.LIZIZ = "follow";
        c1105660ell.LIZLLL = string;
        c1105660ell.LJI = string3;
        FamiliarActivityTriggerParam familiarActivityTriggerParamLIZ = c1105660ell.LIZ();
        this.d = false;
        C0G0B.LIZ(SocialCampaignApi.LIZ(familiarActivityTriggerParamLIZ)).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS107S1200000_25(this, (GoldFamiliarFollowTask) string, (String) completeCallback, (Function0<Unit>) 10), 102), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 173), 102));
    }
}
