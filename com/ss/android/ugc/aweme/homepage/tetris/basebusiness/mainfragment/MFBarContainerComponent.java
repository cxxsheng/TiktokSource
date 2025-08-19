package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1021840caZ;
import X.C1BTG;
import X.C21626919dg;
import X.C2209671BTm;
import X.C788130Up6;
import X.C904530ZTs;
import X.InterfaceC1021830caY;
import X.InterfaceC1676930tdA;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabChangeShadowColorExp;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.services.HomePageUIService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MFBarContainerComponent extends BaseComponent<ViewModel> implements InterfaceC1676930tdA {
    public static final /* synthetic */ Collection e;
    public VisibilityControlledFrameLayout a;
    public TopShadowViewProxy b;
    public C21626919dg c;
    public String d;

    static {
        ArrayList arrayList = new ArrayList(3);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFBarContainerComponent";
    }

    @Override // X.InterfaceC1676930tdA
    public final String zT() {
        return this.d;
    }

    @Override // X.InterfaceC1676930tdA
    public final void JE0() {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
        if (visibilityControlledFrameLayout != null) {
            visibilityControlledFrameLayout.setTranslationY(0.0f);
        }
    }

    @Override // X.InterfaceC1676930tdA
    public final float YO() {
        TopShadowViewProxy topShadowViewProxy = this.b;
        if (topShadowViewProxy != null) {
            return topShadowViewProxy.getAlpha();
        }
        return 1.0f;
    }

    @Override // X.InterfaceC1676930tdA
    public final int cc() {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
        if (visibilityControlledFrameLayout != null) {
            return visibilityControlledFrameLayout.getVisibility();
        }
        return 8;
    }

    @Override // X.InterfaceC1676930tdA
    public final float kt0() {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
        if (visibilityControlledFrameLayout != null) {
            return visibilityControlledFrameLayout.getAlpha();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC1676930tdA
    public final boolean LY0() {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
        if (visibilityControlledFrameLayout == null) {
            return false;
        }
        Intrinsics.checkNotNull(visibilityControlledFrameLayout);
        if (visibilityControlledFrameLayout.getVisibility() != 0) {
            return false;
        }
        VisibilityControlledFrameLayout visibilityControlledFrameLayout2 = this.a;
        Intrinsics.checkNotNull(visibilityControlledFrameLayout2);
        if (visibilityControlledFrameLayout2.getAlpha() <= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1676930tdA
    public final void Et0(int i, String caller) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(caller, "caller");
        TopShadowViewProxy topShadowViewProxy = this.b;
        if (topShadowViewProxy != null) {
            topShadowViewProxy.LIZLLL(i, Integer.MIN_VALUE, false, false);
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MFBarContainerComponent caller:");
        sb.append(caller);
        sb.append(" updateShadowVisibility, visibility: ");
        sb.append(i);
        sb.append(", realVisibility: ");
        TopShadowViewProxy topShadowViewProxy2 = this.b;
        if (topShadowViewProxy2 != null) {
            numValueOf = Integer.valueOf(topShadowViewProxy2.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1676930tdA
    public final void pl0(float f, String caller) {
        C2209671BTm c2209671BTm;
        C904530ZTs<Float> c904530ZTs;
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MFBarContainerComponent caller:");
        sb.append(caller);
        sb.append(" updateContainerAlpha, containerAlpha:");
        sb.append(f);
        sb.append(" topTabViewAlpha:");
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        View viewLIZIZ = C1021840caZ.LIZIZ();
        Float fValueOf = null;
        if (viewLIZIZ != null) {
            fValueOf = Float.valueOf(viewLIZIZ.getAlpha());
        }
        sb.append(fValueOf);
        c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
        if (visibilityControlledFrameLayout != null) {
            visibilityControlledFrameLayout.setAlpha(f);
        }
        ViewModel viewModel = getViewModel();
        if ((viewModel instanceof C2209671BTm) && (c2209671BTm = (C2209671BTm) viewModel) != null && (c904530ZTs = c2209671BTm.i) != null) {
            c904530ZTs.setValue(Float.valueOf(f));
        }
    }

    @Override // X.InterfaceC1676930tdA
    public final void zP0(float f, String caller) {
        String eventType;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(caller, "caller");
        C21626919dg c21626919dg = this.c;
        if (c21626919dg == null || (eventType = c21626919dg.getEventType()) == null) {
            eventType = "";
        }
        if (CleanModeServiceImpl.LJJIIJZLJL().isCleanModeOn(getFragment(), eventType)) {
            if (HpTopTabChangeShadowColorExp.LIZ()) {
                CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(getFragment(), eventType);
                if (lastCommand != null && (numValueOf = Integer.valueOf(lastCommand.LJII)) != null && (numValueOf.intValue() & 2) != 0) {
                    return;
                }
            } else {
                return;
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MFBarContainerComponent caller:");
        sb.append(caller);
        sb.append(" updateShadowAlpha ");
        sb.append(f);
        c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
        TopShadowViewProxy topShadowViewProxy = this.b;
        if (topShadowViewProxy != null) {
            topShadowViewProxy.setAlpha(f);
        }
    }

    @Override // X.InterfaceC1676930tdA
    public final void vI(float f, String caller) {
        String eventType;
        Float fValueOf;
        C2209671BTm c2209671BTm;
        C904530ZTs<Float> c904530ZTs;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(caller, "caller");
        C21626919dg c21626919dg = this.c;
        if (c21626919dg == null || (eventType = c21626919dg.getEventType()) == null) {
            eventType = "";
        }
        Float fValueOf2 = null;
        if (CleanModeServiceImpl.LJJIIJZLJL().isCleanModeOn(getFragment(), eventType)) {
            if (HpTopTabChangeShadowColorExp.LIZ()) {
                CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(getFragment(), eventType);
                if (lastCommand != null && (numValueOf = Integer.valueOf(lastCommand.LJII)) != null && (numValueOf.intValue() & 2) != 0) {
                    return;
                }
            } else if (!Intrinsics.areEqual(caller, "lpp_play_control")) {
                return;
            }
        }
        if (f >= 1.0f || f <= 0.0f) {
            VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
            if (visibilityControlledFrameLayout != null) {
                fValueOf = Float.valueOf(visibilityControlledFrameLayout.getAlpha());
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, f)) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MFBarContainerComponent caller:");
                sb.append(caller);
                sb.append(" updateContainerAndShadowAlpha, containerAlpha: ");
                sb.append(f);
                sb.append(" topTabViewAlpha:");
                InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                View viewLIZIZ = C1021840caZ.LIZIZ();
                if (viewLIZIZ != null) {
                    fValueOf2 = Float.valueOf(viewLIZIZ.getAlpha());
                }
                sb.append(fValueOf2);
                c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
            }
        }
        VisibilityControlledFrameLayout visibilityControlledFrameLayout2 = this.a;
        if (visibilityControlledFrameLayout2 != null) {
            visibilityControlledFrameLayout2.setAlpha(f);
        }
        TopShadowViewProxy topShadowViewProxy = this.b;
        if (topShadowViewProxy != null) {
            topShadowViewProxy.setAlpha(f);
        }
        ViewModel viewModel = getViewModel();
        if ((viewModel instanceof C2209671BTm) && (c2209671BTm = (C2209671BTm) viewModel) != null && (c904530ZTs = c2209671BTm.i) != null) {
            c904530ZTs.setValue(Float.valueOf(f));
        }
    }

    @Override // X.InterfaceC1676930tdA
    public final boolean rk(int i, int i2, String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        return wa0(i, i2, caller, false, false);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout;
        String eventType;
        View view;
        View view2;
        View view3;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1676930tdA.class, this, activity);
            return;
        }
        if (i == 102) {
            Fragment fragment = getFragment();
            TopShadowViewProxy topShadowViewProxy = null;
            if (fragment != null && (view3 = fragment.getView()) != null) {
                visibilityControlledFrameLayout = (VisibilityControlledFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, HomePageUIService.INSTANCE.getTitleBarContainerResId());
            } else {
                visibilityControlledFrameLayout = null;
            }
            this.a = visibilityControlledFrameLayout;
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (view2 = fragment2.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, HomePageUIService.INSTANCE.getCommonTitleBarRedId());
            }
            Fragment fragment3 = getFragment();
            if (fragment3 != null && (view = fragment3.getView()) != null) {
                topShadowViewProxy = (TopShadowViewProxy) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, HomePageUIService.INSTANCE.getTitleShadowRedId());
            }
            this.b = topShadowViewProxy;
            this.c = C0M4G.LIZ(getActivity());
            Fragment fragment4 = getFragment();
            if (fragment4 != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LIZ(InterfaceC1676930tdA.class, this, fragment4);
            }
            C21626919dg c21626919dg = this.c;
            if (c21626919dg == null || (eventType = c21626919dg.getEventType()) == null) {
                eventType = "";
            }
            CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(getFragment(), eventType, new AObjectS170S0100000_33(this, 238));
            return;
        }
        if (i == 103) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1676930tdA.class, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    @Override // X.InterfaceC1676930tdA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean wa0(int r11, int r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFBarContainerComponent.wa0(int, int, java.lang.String, boolean, boolean):boolean");
    }
}
