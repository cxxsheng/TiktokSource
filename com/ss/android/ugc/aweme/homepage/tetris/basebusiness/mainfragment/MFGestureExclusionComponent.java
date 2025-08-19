package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C1100704Cc;
import X.C1BN0;
import X.C2248761CtD;
import X.C565630M0g;
import X.C788130Up6;
import X.C790970Utg;
import X.InterfaceC1234520i7b;
import X.InterfaceC2209471BSs;
import Y.AObserverS274S0100000_48;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.HpEdgeLeftSideGestureExclusionExp;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFGestureExclusionComponent;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MFGestureExclusionComponent extends ViewBaseComponent<ViewModel> {
    public static final /* synthetic */ Collection k;
    public boolean h;
    public boolean i;
    public final Rect d = new Rect(0, 0, 0, 0);
    public final Rect e = new Rect(0, 0, 0, 0);
    public boolean f = true;
    public boolean g = true;
    public final C2248761CtD j = new InterfaceC2209471BSs() { // from class: X.1CtD
        public final void LIZ(String str, String str2, boolean z, boolean z2) {
            this.a.f = C2209831BUc.LJIIL();
            this.a.LLIIIZ();
        }

        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            LIZ(str, str2, z, z2);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        k = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(203, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), k);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFGestureExclusionComponent";
    }

    public final void LLIIIL() {
        int screenWidth = ScreenUtils.getScreenWidth(getActivity());
        this.e.set(screenWidth / 2, 0, screenWidth, ScreenUtils.getScreenHeight(getActivity()));
        C790970Utg c790970Utg = C790970Utg.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initExclusionRect:");
        sb.append(this.e);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c790970Utg.getClass();
            PLog.LJFF("MFGestureExclusionComponent", strRelease);
        }
    }

    public final void LLIIIZ() {
        Fragment fragment;
        View view;
        Fragment fragment2;
        View view2;
        C790970Utg c790970Utg = C790970Utg.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateExclusionEnable isInHomeTab:");
        sb.append(this.f);
        sb.append(" isSlideToProfileEnable:");
        sb.append(this.g);
        sb.append(" !isInProfileOrSideBar:");
        sb.append(!this.h);
        sb.append(" !isAnyPanelShowing:");
        sb.append(!this.i);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c790970Utg.getClass();
            PLog.LJFF("MFGestureExclusionComponent", strRelease);
        }
        if (this.f && this.g && !this.h && !this.i) {
            if (Build.VERSION.SDK_INT >= 29 && (fragment2 = getFragment()) != null && (view2 = fragment2.getView()) != null) {
                view2.setSystemGestureExclusionRects(CollectionsKt__CollectionsJVMKt.listOf(this.e));
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || (fragment = getFragment()) == null || (view = fragment.getView()) == null) {
            return;
        }
        view.setSystemGestureExclusionRects(CollectionsKt__CollectionsJVMKt.listOf(this.d));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            LLIIIL();
            LLIIIZ();
            C0M1D.LIZ(getActivity()).x7(this.j);
            if (((Number) HpEdgeLeftSideGestureExclusionExp.LIZIZ.getValue()).intValue() == 2) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                C565630M0g.LIZ(activity).Cl1(getActivity(), new AObserverS274S0100000_48(this, 6));
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity2 = getActivity();
                c788130Up6.getClass();
                C1BN0 c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, activity2);
                if (c1bn0 != null) {
                    c1bn0.yV(new InterfaceC1234520i7b() { // from class: X.1CtC
                        @Override // X.InterfaceC1234520i7b
                        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                            HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
                            this.a.g = homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.isSlideToProfileEnable(tabId);
                            this.a.LLIIIZ();
                        }
                    }, "homepage_hot_container");
                }
                C565630M0g.LIZ(getActivity()).ul1(getActivity(), new AObserverS274S0100000_48(this, 7));
                DialogShowingManager.Companion.getInstance(getActivity()).addOnAnyPanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1CtE
                    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                    public final void onGuideHide() {
                        MFGestureExclusionComponent mFGestureExclusionComponent = this.a;
                        mFGestureExclusionComponent.i = false;
                        mFGestureExclusionComponent.LLIIIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                    public final void onGuideShow() {
                        MFGestureExclusionComponent mFGestureExclusionComponent = this.a;
                        mFGestureExclusionComponent.i = true;
                        mFGestureExclusionComponent.LLIIIZ();
                    }
                }, false);
                return;
            }
            return;
        }
        if (i == 202) {
            C0M1D.LIZ(getActivity()).Wh(this.j);
        } else if (i == 203) {
            ScreenUtils.clearScreenCache();
            LLIIIL();
            LLIIIZ();
        }
    }
}
