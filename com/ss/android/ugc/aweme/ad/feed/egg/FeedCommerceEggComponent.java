package com.ss.android.ugc.aweme.ad.feed.egg;

import X.C146D;
import X.C199L;
import X.C199O;
import X.C215304197r;
import X.C890720YqB;
import X.InterfaceC215305197s;
import X.InterfaceC944310aZW;
import Y.AObjectS95S0200000_44;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.commercialize.egg.impl.service.CommerceEggServiceImpl;
import com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ItemCommentEggGroup;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedCommerceEggComponent extends BaseAdFeedComponent {
    public ICommerceEggService A;
    public InterfaceC215305197s B;
    public ViewStub C;
    public final AObjectS95S0200000_44 D;
    public final AObjectS95S0200000_44 E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FEED_EGG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null) {
            adFeedUIControlVM.h.removeObserver(this.D);
            adFeedUIControlVM.i.removeObserver(this.E);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        ICommerceEggService iCommerceEggService = this.A;
        if (iCommerceEggService != null) {
            iCommerceEggService.LJI();
        }
        InterfaceC215305197s interfaceC215305197s = this.B;
        if (interfaceC215305197s != null) {
            interfaceC215305197s.clear();
        }
    }

    public final void LJJLIIIJJIZ() {
        C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
        Aweme aweme = this.a.getAweme();
        if (c890720YqBLJIIJJI != null && aweme != null && CommonAdDataBaseUtils.LJJJJJL(this.a.getEventType())) {
            c890720YqBLJIIJJI.LJFF(aweme.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        AdFeedUIControlVM adFeedUIControlVM;
        ViewStub viewStub;
        C199O c199oLJIIIIZZ;
        super.LJJIJLIJ();
        this.C = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ef1);
        this.A = CommerceEggServiceImpl.LJIIIZ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (viewStub = this.C) != null) {
            ICommerceEggService iCommerceEggService = this.A;
            if (iCommerceEggService != null) {
                c199oLJIIIIZZ = iCommerceEggService.LJIIIIZZ(viewStub, new ALambdaS875S0100000_44(fragment, 113));
            } else {
                c199oLJIIIIZZ = null;
            }
            this.B = c199oLJIIIIZZ;
        }
        Fragment fragment2 = this.a.getFragment();
        if (fragment2 != null && (adFeedUIControlVM = this.c) != null) {
            adFeedUIControlVM.h.observe(fragment2, this.D, false);
            adFeedUIControlVM.i.observe(fragment2, this.E, false);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.feed.model.ItemLikeEggData] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        ICommerceEggService iCommerceEggService;
        String eventType;
        ICommerceEggService iCommerceEggService2;
        String uid;
        super.LJJJJJL();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            ?? commerceAdLikeDigg = aweme.getCommerceAdLikeDigg();
            String uid2 = null;
            if (commerceAdLikeDigg != 0 && (eventType = this.a.getEventType()) != null && (iCommerceEggService2 = this.A) != null) {
                C215304197r c215304197r = new C215304197r();
                c215304197r.LIZ = commerceAdLikeDigg;
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                c215304197r.LJ = aid;
                User author = aweme.getAuthor();
                if (author != null && (uid = author.getUid()) != null) {
                    str = uid;
                }
                c215304197r.LJFF = str;
                c215304197r.LJI = eventType;
                c215304197r.LJII = AwemeRawAdExtensions.LIZIZ(aweme);
                iCommerceEggService2.LIZIZ(new C199L(c215304197r), "like");
            }
            ItemCommentEggGroup commentEggGroup = aweme.getCommentEggGroup();
            if (commentEggGroup != null && (iCommerceEggService = this.A) != null) {
                String aid2 = aweme.getAid();
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    uid2 = author2.getUid();
                }
                iCommerceEggService.LIZ(aid2, uid2, commentEggGroup);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCommerceEggComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = new AObjectS95S0200000_44(this, provider, 3);
        this.E = new AObjectS95S0200000_44(this, provider, 2);
    }
}
