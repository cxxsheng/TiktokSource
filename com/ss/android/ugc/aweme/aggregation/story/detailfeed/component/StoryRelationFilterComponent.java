package com.ss.android.ugc.aweme.aggregation.story.detailfeed.component;

import X.C08CP;
import X.C103Q;
import X.C1232420i4D;
import X.C1402460mUT;
import X.C1405120mYl;
import X.C1405290mZ2;
import X.C19362310iI;
import X.C1DCZ;
import X.C21629519e6;
import X.C556160Lkp;
import X.InterfaceC1659530tB6;
import Y.AObjectS166S0100000_29;
import Y.AObjectS320S0100000_29;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class StoryRelationFilterComponent extends AbsFeedComponent {
    public final AObjectS166S0100000_29 j;
    public final AObjectS166S0100000_29 k;
    public final AObjectS166S0100000_29 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS166S0100000_29 f8533m;
    public final AObjectS166S0100000_29 n;
    public final AObjectS166S0100000_29 o;
    public final AObjectS320S0100000_29 p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "StoryRelationFilterComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZIZ(this.j);
        iUserService.LJI(this.l);
        iUserService.LIZ(this.k);
        iUserService.LJIILL(this.n);
        iUserService.LJIILLIIL(this.o);
        iUserService.LJJJLL(this.f8533m);
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 2 && 1 == event.LIZJ) {
            LJJZ(event.LIZ, new C1405290mZ2(false, false, 31));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendChangeEvent(C1402460mUT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = event.LIZIZ.iterator();
        while (it.hasNext()) {
            LJJZ((String) it.next(), new C1405290mZ2(true, false, 29));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryRelationFilterComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new AObjectS166S0100000_29(this, 39);
        this.k = new AObjectS166S0100000_29(this, 42);
        this.l = new AObjectS166S0100000_29(this, 38);
        this.f8533m = new AObjectS166S0100000_29(this, 40);
        this.n = new AObjectS166S0100000_29(this, 43);
        this.o = new AObjectS166S0100000_29(this, 41);
        this.p = new AObjectS320S0100000_29(feedContext, 0);
    }

    public final void LJJZ(String str, C1405290mZ2 c1405290mZ2) {
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV3) {
            if (Intrinsics.areEqual(((Aweme) obj).getAuthorUid(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!C21629519e6.LJJJZ((Aweme) next)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Aweme aweme = (Aweme) next2;
            if (!c1405290mZ2.LIZ || !PrivacyPermissionService.LIZIZ.LJFF(aweme)) {
                if (!c1405290mZ2.LIZIZ || !C1405120mYl.LIZIZ.LIZ(aweme)) {
                    if (!c1405290mZ2.LIZJ || !PrivacyPermissionService.LIZIZ.LJJIJIL(aweme)) {
                        if (!c1405290mZ2.LIZLLL || !PrivacyPermissionService.LIZIZ.LJII(aweme)) {
                            arrayList3.add(next2);
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            String aid = ((Aweme) it3.next()).getAid();
            if (aid != null) {
                arrayList4.add(aid);
            }
        }
        for (String str2 : CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4)) {
            if (!TextUtils.isEmpty(str2)) {
                this.a.feedDataContext().LJIIJ(str2, "none");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 72)), this.j);
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS913S0100000_29(this, 74)), this.l);
        iUserService.LJJIJLIJ(this.k);
        iUserService.LJII(C08CP.LIZ(new ALambdaS913S0100000_29(this, 73)), this.n);
        iUserService.LJFF(C08CP.LIZ(AFLambdaS387S0000000_29.get$arr$(33)), this.o);
        iUserService.LJIIZILJ(C08CP.LIZ(AFLambdaS387S0000000_29.get$arr$(32)), this.f8533m);
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(this.a.getFragmentP(), "moment_observe"), this.p);
        }
    }
}
