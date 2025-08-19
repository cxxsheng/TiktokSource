package com.ss.android.ugc.aweme.im.sdk.feed.familiar;

import X.AbstractC21633419ej;
import X.C08CP;
import X.C1675580taz;
import X.C1682500tm9;
import X.C1690660tzJ;
import X.C556160Lkp;
import X.C559630LqQ;
import X.InterfaceC1659530tB6;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class FeedGreetCardComponent extends AbsFeedComponent {
    public final Set<String> j;
    public final Lazy k;
    public final AObjectS175S0100000_38 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS175S0100000_38 f10682m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedGreetCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIILL(this.l);
        iUserService.LJJJLL(this.f10682m);
    }

    public final void LJJZ() {
        if (C1675580taz.LIZ(this.a.feedDataContext().getCurrentItem()) && (!this.j.isEmpty())) {
            Iterator<String> it = this.j.iterator();
            while (it.hasNext()) {
                this.a.feedDataContext().LJIILIIL(it.next(), "none");
            }
            this.j.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedGreetCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new LinkedHashSet();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 319));
        this.l = new AObjectS175S0100000_38(this, 103);
        this.f10682m = new AObjectS175S0100000_38(this, 102);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            super.handleResumeP(params);
            LJJZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.f.fa.fee356", "hres3p", "java/lang/Throwable", ProfileManager.VERSION);
            C1682500tm9.LIZJ("??lyd FeedGreetCardComponent handleResumeP() ");
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatus(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.getUserId())) {
            if (event.getFollowStatus() != 0 && event.getFollowerStatus() != 0) {
                this.j.remove(event.getUserId());
            } else {
                Set<String> set = this.j;
                String userId = event.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                set.add(userId);
            }
            AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.k.getValue();
            if (abstractC21633419ej != null && abstractC21633419ej.isCurrentPager("page_feed")) {
                LJJZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJII(C08CP.LIZ(new ALambdaS922S0100000_38(this, 548)), this.l);
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 549)), this.f10682m);
    }
}
