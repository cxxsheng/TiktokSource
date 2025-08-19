package com.ss.android.ugc.aweme.feed;

import X.AbstractC1025460cgP;
import X.AnonymousClass1070;
import X.AnonymousClass1164;
import X.C03EX;
import X.C103Q;
import X.C1232390i4A;
import X.C1232420i4D;
import X.C18NZ;
import X.C19357610hX;
import X.C19362310iI;
import X.C1DCZ;
import X.C556160Lkp;
import X.InterfaceC1025530cgW;
import X.InterfaceC972203kL;
import X.InterfaceC973003kT;
import X.InterfaceC986203mb;
import Y.AObjectS141S0100000_1;
import Y.AObjectS175S0100000_38;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RelationFeedWaterFallComponent extends AbstractC1025460cgP implements C18NZ {
    public final InterfaceC972203kL b;
    public final Set<String> c;
    public InterfaceC986203mb d;
    public final AObjectS141S0100000_1 e;
    public final AObjectS141S0100000_1 f;
    public final AObjectS141S0100000_1 g;
    public final AObjectS175S0100000_38 h;

    @Override // X.AbstractC1025460cgP
    public final void LIZJ() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIL(this.f);
        iUserService.LIZ(this.e);
        iUserService.LJI(this.g);
        iUserService.LJJJLL(this.h);
        EventBusWrapper.unregister(this);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    public final void LJIIIIZZ() {
        if (!this.c.isEmpty()) {
            for (String str : this.c) {
                InterfaceC986203mb interfaceC986203mb = this.d;
                if (interfaceC986203mb != null) {
                    interfaceC986203mb.deleteItemByUid(str);
                }
            }
            this.c.clear();
        }
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        InterfaceC986203mb interfaceC986203mb;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ != 0) {
            return;
        }
        if (event.LIZJ == 1 && (interfaceC986203mb = this.d) != null) {
            interfaceC986203mb.deleteItemByUid(event.LIZ);
        }
        C556160Lkp.LIZ.LJJIJLIJ(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationFeedWaterFallComponent(InterfaceC972203kL storyFlowContext) {
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
        this.c = new LinkedHashSet();
        this.e = new AObjectS141S0100000_1(this, 24);
        this.f = new AObjectS141S0100000_1(this, 25);
        this.g = new AObjectS141S0100000_1(this, 23);
        this.h = new AObjectS175S0100000_38(this, 29);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatus(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.getUserId())) {
            if (event.getFollowStatus() == 0) {
                Set<String> set = this.c;
                String userId = event.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                set.add(userId);
            } else {
                this.c.remove(event.getUserId());
            }
        }
        LJIIIIZZ();
    }

    public final void LJIIIZ(String str) {
        List<FamiliarFeed> items;
        String authorUid;
        InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                Aweme aweme = ((BaseFlowFeed) obj).getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(str, authorUid)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = this.b.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null) {
                    interfaceC986203mbLIZIZ2.Js(familiarFeed);
                }
            }
        }
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        List<FamiliarFeed> items;
        if (!z && (interfaceC986203mbLIZIZ = this.b.LIZIZ()) != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (C19362310iI.LIZIZ.LJIJJ(((BaseFlowFeed) obj).getAweme(), this.a.getEventType(), "PersonalRecommend_onStatusChanged")) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = this.b.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null) {
                    interfaceC986203mbLIZIZ2.Js(familiarFeed);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollowMateUserEvent(C19357610hX event) {
        List<FamiliarFeed> items;
        String authorUid;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                Aweme aweme = ((BaseFlowFeed) obj).getAweme();
                String uid = null;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                User user = event.LIZ;
                if (user != null) {
                    uid = user.getUid();
                }
                if (Intrinsics.areEqual(authorUid, uid)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme2 != null) {
                    aweme2.showAddMateBtn = false;
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeUserEvent(C1232390i4A event) {
        List<FamiliarFeed> items;
        String authorUid;
        InterfaceC986203mb interfaceC986203mb;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null && (interfaceC986203mb = this.d) != null) {
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC986203mb.deleteItemByUid(uid);
        }
        InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                Aweme aweme = ((BaseFlowFeed) obj).getAweme();
                String uid2 = null;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                User user2 = event.LIZ;
                if (user2 != null) {
                    uid2 = user2.getUid();
                }
                if (Intrinsics.areEqual(authorUid, uid2)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme2 != null) {
                    aweme2.showAddMateBtn = false;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cf8] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Subscribe
    public final void onReduceRecommendEvent(AnonymousClass1070 reduceRecommendEvent) {
        ?? EmptyList;
        InterfaceC986203mb interfaceC986203mb;
        List<FamiliarFeed> items;
        Intrinsics.checkNotNullParameter(reduceRecommendEvent, "reduceRecommendEvent");
        InterfaceC986203mb interfaceC986203mb2 = this.d;
        if (interfaceC986203mb2 != null && (items = interfaceC986203mb2.getItems()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                EmptyList.add(((BaseFlowFeed) it.next()).getAweme());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (Aweme aweme : AnonymousClass1164.LIZIZ.LJIIIIZZ().check(EmptyList)) {
            if (aweme != null && (interfaceC986203mb = this.d) != null) {
                interfaceC986203mb.iD(aweme.getAid());
            }
        }
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        InterfaceC986203mb interfaceC986203mb;
        LiveData<Integer> liveDataZb;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIIIIZZ(this.f);
        iUserService.LJJIJLIJ(this.e);
        iUserService.LIZJ(this.g);
        iUserService.LJJJJZI(this.h);
        LifecycleOwner lifecycleOwner = this.b.getLifecycleOwner();
        if (lifecycleOwner != null) {
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner, "story_flow"), new ALambdaS892S0100000_8(this, 143));
        }
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
        this.d = this.b.LIZIZ();
        InterfaceC973003kT interfaceC973003kTLIZ = this.b.LIZ();
        if (interfaceC973003kTLIZ != null) {
            interfaceC973003kTLIZ.lJ0(new InterfaceC1025530cgW() { // from class: X.10aw
                @Override // X.InterfaceC1025530cgW
                public final void LIZ() {
                }

                @Override // X.InterfaceC1025530cgW
                public final void onVisible() {
                    this.LIZ.LJIIIIZZ();
                }
            });
        }
        LifecycleOwner lifecycleOwner2 = this.b.getLifecycleOwner();
        if (lifecycleOwner2 != null && (interfaceC986203mb = this.d) != null && (liveDataZb = interfaceC986203mb.zb()) != null) {
            liveDataZb.observe(lifecycleOwner2, new C03EX(new ALambdaS922S0100000_38(this, 334)));
        }
    }
}
