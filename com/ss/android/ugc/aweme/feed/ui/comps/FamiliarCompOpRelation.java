package com.ss.android.ugc.aweme.feed.ui.comps;

import X.AbstractC21647719h2;
import X.C08CP;
import X.C1023480cdD;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C1232390i4A;
import X.C556160Lkp;
import X.C565630M0g;
import X.C806602yj;
import X.C850903Ea;
import X.C978530bSi;
import X.InterfaceC1023790cdi;
import X.InterfaceC1024630cf4;
import X.InterfaceC1659530tB6;
import Y.AObjectS161S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS199S1100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class FamiliarCompOpRelation extends FamiliarAbsComp {
    public final Set<String> o;
    public final FTFeedCRUDScene p;
    public final AObjectS161S0100000_23 q;

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpRelation";
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C556160Lkp.LIZ.LJIILL(this.q);
    }

    public final void LJLJL() {
        if (!this.o.isEmpty()) {
            for (String str : this.o) {
                if (FTFeedOptExp.LIZ()) {
                    C1023480cdD c1023480cdDLJLIL = LJLIL();
                    if (c1023480cdDLJLIL != null) {
                        c1023480cdDLJLIL.Yk1(str, true, false, this.p);
                    }
                } else {
                    InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
                    if (interfaceC1023790cdiLIZJ != null) {
                        interfaceC1023790cdiLIZJ.deleteItemByUid(str);
                    }
                    InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
                    if (interfaceC1024630cf4LIZLLL != null) {
                        interfaceC1024630cf4LIZLLL.WK(str);
                    }
                }
            }
            this.o.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpRelation(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = new LinkedHashSet();
        this.p = FTFeedCRUDScene.FAMILIAR_COMP_OP_RELATION;
        this.q = new AObjectS161S0100000_23(this, 84);
    }

    public final void LJLJJLL(String str) {
        if (FTFeedOptExp.LIZ()) {
            C1023480cdD c1023480cdDLJLIL = LJLIL();
            if (c1023480cdDLJLIL != null) {
                c1023480cdDLJLIL.Nf0(str, this.p);
                return;
            }
            return;
        }
        InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
        if (interfaceC1023790cdiLIZJ == null) {
            return;
        }
        interfaceC1023790cdiLIZJ.Nf0(str, this.p);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C1025020cfh c1025020cfhLJL;
        QArchLiveData<Boolean> qArchLiveData;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        if (fragment != null && (c1025020cfhLJL = LJL()) != null && (qArchLiveData = c1025020cfhLJL.a) != null) {
            qArchLiveData.observe(fragment, new C850903Ea(new ALambdaS907S0100000_23(this, 397)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeUserEvent(C1232390i4A event) {
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null) {
            String str = "";
            if (FTFeedOptExp.LIZ()) {
                C1023480cdD c1023480cdDLJLIL = LJLIL();
                if (c1023480cdDLJLIL != null) {
                    String uid = user.getUid();
                    if (uid != null) {
                        str = uid;
                    }
                    c1023480cdDLJLIL.Yk1(str, false, false, this.p);
                }
            } else {
                InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
                if (interfaceC1023790cdiLIZJ != null) {
                    String uid2 = user.getUid();
                    if (uid2 != null) {
                        str = uid2;
                    }
                    interfaceC1023790cdiLIZJ.deleteItemByUid(str);
                }
            }
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL != null) {
                interfaceC1024630cf4LIZLLL.Uw0(event);
            }
        }
    }

    @Subscribe
    public final void onPrivacyControlEvent(C806602yj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<String> list = event.LIZ;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                ALambdaS199S1100000_23 aLambdaS199S1100000_23 = new ALambdaS199S1100000_23(str, this, 4);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aLambdaS199S1100000_23);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatus(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.getUserId())) {
            if (event.getFollowStatus() == 0) {
                Set<String> set = this.o;
                String userId = event.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                set.add(userId);
            } else {
                this.o.remove(event.getUserId());
            }
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c565630M0g.getClass();
        if (C565630M0g.LIZ(fragmentActivityLJJLIIJ).isCurrentPager("page_feed")) {
            LJLJL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReduceRecommendEvent(X.AnonymousClass1070 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "reduceRecommendEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp.LIZ()
            if (r0 == 0) goto L3b
            X.0cdD r1 = r2.LJLIL()
            if (r1 == 0) goto L48
            com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene r0 = r2.p
            java.util.List r1 = r1.ct(r0)
        L17:
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0cf8 r0 = r0.LJIIIIZZ()
            java.util.List r0 = r0.check(r1)
            java.util.Iterator r1 = r0.iterator()
        L25:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getAid()
            r2.LJLJJLL(r0)
            goto L25
        L3b:
            X.0cdi r1 = X.C1025110cfq.LIZJ()
            if (r1 == 0) goto L48
            com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene r0 = r2.p
            java.util.List r1 = r1.ct(r0)
            goto L17
        L48:
            r1 = 0
            goto L17
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpRelation.onReduceRecommendEvent(X.1070):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C556160Lkp.LIZ.LJII(C08CP.LIZ(new ALambdaS907S0100000_23(this, 398)), this.q);
    }
}
