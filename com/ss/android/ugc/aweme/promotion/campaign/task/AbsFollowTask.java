package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C08CP;
import X.C1105560elb;
import X.C1105660ell;
import X.C1105700elp;
import X.C556160Lkp;
import Y.AObjectS163S0100000_25;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class AbsFollowTask extends AbsSocialCampaignTask {
    public final Function2<? super C1105560elb, ? super String, Unit> c;
    public boolean d;

    public void LJ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public void LJFF(C1105660ell c1105660ell) {
        Intrinsics.checkNotNullParameter(c1105660ell, "<this>");
    }

    public boolean LJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return true;
    }

    public Function2<C1105560elb, String, Unit> LJIIIIZZ() {
        return this.c;
    }

    public final Keva LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.LIZ);
        sb.append("_follow_task_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFollowTask(C1105700elp params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = AFLambdaS438S0000000_25.get$arr$(13);
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public void LIZLLL(Bundle bundle, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LIZLLL(bundle, owner);
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(owner, 613)), new AObjectS163S0100000_25(this, 15));
    }
}
