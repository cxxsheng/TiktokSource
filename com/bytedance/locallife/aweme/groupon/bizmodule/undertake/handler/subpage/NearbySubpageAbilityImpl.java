package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import X.C1001740c49;
import X.C1001780c4D;
import X.C1001810c4G;
import X.C980830bWQ;
import X.C981170bWy;
import X.C989900bl3;
import X.C998240byV;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1178070geY;
import X.InterfaceC981300bXB;
import X.InterfaceC998250byW;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.HalfCloseAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySubpageAbilityImpl implements InterfaceC1178070geY {
    public final NearbyPageType LIZ;
    public final String LIZIZ;
    public final NearbyOpenSubPageStruct LIZJ;
    public final InterfaceC1001910c4Q LIZLLL;
    public final CopyOnWriteArrayList<InterfaceC998250byW> LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.InterfaceC1178070geY
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1178070geY
    public final NearbyOpenSubPageStruct LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZLLL() {
        ((NearbySubpageMobHelper) this.LJFF.getValue()).LIZLLL();
    }

    @Override // X.InterfaceC1178070geY
    public final void onResume() {
        if (this.LJI) {
            return;
        }
        NearbyPageType nearbyPageType = this.LIZ;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        if (C980830bWQ.LIZJ(nearbyPageType)) {
            LJFF();
        }
        this.LJI = true;
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZ() {
        Boolean boolValueOf;
        NearbyHighlightStyleDialog nearbyHighlightStyleDialogLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartShow: needShowMask: ");
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct = this.LIZJ;
        if (nearbyOpenSubPageStruct != null) {
            boolValueOf = Boolean.valueOf(nearbyOpenSubPageStruct.getNeedPreOpen());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZJ;
        if (nearbyOpenSubPageStruct2 != null && nearbyOpenSubPageStruct2.getNeedPreOpen() && !C980830bWQ.LIZ() && (nearbyHighlightStyleDialogLJI = LJI()) != null) {
            nearbyHighlightStyleDialogLJI.showMaskFadeInAnim();
        }
    }

    public final NearbyHighlightStyleDialog LJI() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null) {
            return null;
        }
        return ((C998240byV) ViewModelProviders.of(fragmentActivity).get(C998240byV.class)).Yk1(this.LIZIZ);
    }

    @Override // X.InterfaceC1178070geY
    public final void onCreated() {
        ((NearbySubpageMobHelper) this.LJFF.getValue()).onCreated();
        Iterator<InterfaceC998250byW> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // X.InterfaceC1178070geY
    public final void onClose() {
        FragmentActivity fragmentActivity;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        InterfaceC981300bXB interfaceC981300bXB;
        ((NearbySubpageMobHelper) this.LJFF.getValue()).onClose();
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            C998240byV c998240byV = (C998240byV) ViewModelProviders.of(fragmentActivity).get(C998240byV.class);
            NearbyHighlightStyleDialog nearbyHighlightStyleDialogYk1 = c998240byV.Yk1(this.LIZIZ);
            if (nearbyHighlightStyleDialogYk1 != null) {
                nearbyHighlightStyleDialogYk1.dismiss();
            }
            c998240byV.Zk1(this.LIZIZ);
            Iterator<InterfaceC998250byW> it = this.LJ.iterator();
            while (it.hasNext()) {
                it.next().onClose();
            }
            Object objLIZ = C981170bWy.LIZ(this.LIZ);
            if ((objLIZ instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) objLIZ) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                interfaceC981300bXB.ND0(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    @Override // X.InterfaceC1178070geY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r4 = this;
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r4.LIZJ
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r4.LIZ
            X.0bbB r0 = X.C981170bWy.LIZ(r0)
            if (r0 == 0) goto L28
            X.0blx r1 = r0.getLifecycleOwner()
            if (r1 == 0) goto L28
            X.03Cs r0 = X.C847503Cs.LIZIZ
            X.0bho r0 = r0.LIZ(r1)
            if (r0 == 0) goto L28
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager r1 = r0.fj()
            if (r1 == 0) goto L28
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            r1.LJIILJJIL(r0)
        L28:
            kotlin.Lazy r0 = r4.LJFF
            java.lang.Object r0 = r0.getValue()
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbySubpageMobHelper r0 = (com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbySubpageMobHelper) r0
            r0.LJFF()
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r4.LIZJ
            java.lang.Integer r0 = r0.getHeight()
            int r1 = X.C840900Ws1.LIZIZ()
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog r3 = r4.LJI()
            if (r3 != 0) goto L44
            return
        L44:
            r2 = 1
            if (r0 == 0) goto L84
            int r0 = r0.intValue()
            int r1 = r1 - r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
        L50:
            if (r0 == 0) goto L5d
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.addHighLightArea(r0)
        L5d:
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r4.LIZJ
            boolean r0 = r0.getNeedPreOpen()
            if (r0 == 0) goto L68
            r3.showMaskFadeOutAnim()
        L68:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r4.LIZ
            X.0bbB r1 = X.C981170bWy.LIZ(r0)
            boolean r0 = r1 instanceof com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment
            if (r0 == 0) goto L83
            com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment r1 = (com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment) r1
            if (r1 == 0) goto L83
            java.lang.Class<X.0bXB> r0 = X.InterfaceC981300bXB.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.nM(r0)
            X.0bXB r0 = (X.InterfaceC981300bXB) r0
            if (r0 == 0) goto L83
            r0.ND0(r2)
        L83:
            return
        L84:
            X.0c4Q r0 = r4.LIZLLL
            android.view.View r1 = r0.getContentView()
            if (r1 == 0) goto L5d
            r0 = 2
            int[] r0 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r1, r0)
            r0 = r0[r2]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbySubpageAbilityImpl.LJFF():void");
    }

    @Override // X.InterfaceC1178070geY
    public final boolean LIZIZ(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return false;
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZJ(TriggerCloseHalfType triggerType, boolean z) {
        FragmentActivity fragmentActivity;
        HalfDismissAnimType halfDismissAnimTypeLIZ;
        HalfCloseAction halfClosedAction;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        ((NearbySubpageMobHelper) this.LJFF.getValue()).LIZJ(triggerType, z);
        Activity mainActivity = ActivityStack.getMainActivity();
        CloseAnimationConfig closeAnimation = null;
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            C998240byV c998240byV = (C998240byV) ViewModelProviders.of(fragmentActivity).get(C998240byV.class);
            NearbyHighlightStyleDialog nearbyHighlightStyleDialogYk1 = c998240byV.Yk1(this.LIZIZ);
            if (nearbyHighlightStyleDialogYk1 != null) {
                nearbyHighlightStyleDialogYk1.dismiss();
            }
            c998240byV.Zk1(this.LIZIZ);
            NearbyOpenSubPageStruct nearbyOpenSubPageStruct = this.LIZJ;
            if (nearbyOpenSubPageStruct != null && (halfClosedAction = nearbyOpenSubPageStruct.getHalfClosedAction()) != null) {
                closeAnimation = halfClosedAction.getCloseAnimation();
            }
            if (triggerType != TriggerCloseHalfType.OTHER_NORMAL && closeAnimation != null && triggerType != TriggerCloseHalfType.CLICK_BACK) {
                halfDismissAnimTypeLIZ = C1001810c4G.LIZ(closeAnimation);
            } else {
                halfDismissAnimTypeLIZ = HalfDismissAnimType.NORMAL;
            }
            NearbyPageType pageType = this.LIZ;
            C1001780c4D c1001780c4D = new C1001780c4D(this.LIZLLL, halfDismissAnimTypeLIZ, closeAnimation);
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            new C1001740c49(pageType, c1001780c4D).LIZJ();
            Iterator<InterfaceC998250byW> it = this.LJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    public NearbySubpageAbilityImpl(NearbyPageType pageType, String openSessionId, NearbyOpenSubPageStruct nearbyOpenSubPageStruct, InterfaceC1001910c4Q halfAbility) {
        List listListOf;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(openSessionId, "openSessionId");
        Intrinsics.checkNotNullParameter(halfAbility, "halfAbility");
        this.LIZ = pageType;
        this.LIZIZ = openSessionId;
        this.LIZJ = nearbyOpenSubPageStruct;
        this.LIZLLL = halfAbility;
        CopyOnWriteArrayList<InterfaceC998250byW> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.LJ = copyOnWriteArrayList;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 90));
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(pageType);
        if (nearbyOpenSubPageHandlerLJIIJ != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(nearbyOpenSubPageHandlerLJIIJ.LJIIIIZZ)) != null) {
            copyOnWriteArrayList.addAll(listListOf);
        }
    }
}
