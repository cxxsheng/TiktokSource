package com.ss.android.ugc.aweme.contact;

import X.AnonymousClass0346;
import X.C1676990tdG;
import X.C19343910fK;
import X.C959070axK;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.contact.experiment.HotFeedContactCardInsertConfigSettings;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContactBigCardComponent extends AbsSocialCardLifeComponent {
    public static final ArrayDeque<Aweme> h = new ArrayDeque<>();
    public final String e;
    public final String f;
    public final int g;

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
        log("consumeOneTicket");
        return h.removeFirstOrNull();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent
    public final void LIZIZ() {
        if (!C19343910fK.LIZ.isEnable()) {
            log("fetchCardIfNeeded: 不满足推荐页推人频控");
        } else {
            fetchCard(new C1676990tdG(BusinessIdModel.CONTACTS_BIG_CARD.getBusinessId(), "big_contact_card", 0), new ALambdaS917S0100000_33(this, 193));
        }
    }

    public final void log(String str) {
        RelationLog.i("ContactBigCardComponent", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactBigCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        String eventType = feedContext.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        this.e = AnonymousClass0346.LIZ(eventType);
        this.f = BusinessIdModel.CONTACTS_BIG_CARD.getBusinessId();
        this.g = ((C959070axK) HotFeedContactCardInsertConfigSettings.LIZJ.getValue()).LIZIZ() - 1;
    }

    @Override // X.AbstractC1676830td0
    public void onAttach(Activity activity, Fragment fragment) {
        super.onAttach(activity, fragment);
        LIZIZ();
    }

    @Override // X.AbstractC1676830td0
    public void handleLoadMore(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleLoadMore(list, z);
        LJFF(list);
    }

    @Override // X.AbstractC1676830td0
    public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleRefreshResult(list, z);
        LJFF(list);
    }
}
