package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.AnonymousClass0345;
import X.C1680020ti9;
import X.C1682500tm9;
import X.InterfaceC1659530tB6;
import Y.ACallableS420S0100000_33;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IMGreetCardComponent extends AbsSocialCardLifeComponent {
    public static final ConcurrentLinkedDeque<Aweme> i = new ConcurrentLinkedDeque<>();
    public final String e;
    public final String f;
    public final int g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final String LIZJ() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final int LIZLLL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final String LJ() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final Aweme LIZ() {
        C1682500tm9.LIZ("consumeOneTicket");
        return i.pollFirst();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final void LIZIZ() {
        ImTask.callInBackground("IMGreetCardComponent_fetchCardIfNeeded", new ACallableS420S0100000_33(this, 2));
    }

    public final QPlayVM getQPlayVM() {
        return (QPlayVM) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMGreetCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        String eventType = feedContext.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        this.e = AnonymousClass0345.LIZ(eventType);
        this.f = BusinessIdModel.IM_GREET_CARD.getBusinessId();
        this.g = RelationService.INSTANCE.abService().LJFF();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 320));
    }

    @Override // X.AbstractC1676830td0
    public void handleLoadMore(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleLoadMore(list, z);
        if (i.size() <= 0) {
            return;
        }
        LJFF(list);
    }

    @Override // X.AbstractC1676830td0
    public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleRefreshResult(list, z);
        if (i.size() <= 0) {
            return;
        }
        LJFF(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent, X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        C1680020ti9 c1680020ti9;
        Fragment fragmentP;
        super.onViewCreated(view, bundle);
        QPlayVM qPlayVM = getQPlayVM();
        if (qPlayVM == null || (c1680020ti9 = qPlayVM.c) == null || (fragmentP = this.b.getFragmentP()) == null) {
            return;
        }
        c1680020ti9.observe(fragmentP, new AObjectS170S0100000_33(this, 241));
    }
}
