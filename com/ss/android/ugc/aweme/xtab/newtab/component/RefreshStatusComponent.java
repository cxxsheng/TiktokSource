package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C1501805nZ;
import X.C374220Ef3;
import X.C565910M1i;
import X.C565920M1j;
import X.C932530aGW;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC931920aFX;
import Y.ACListenerS50S0100000_13;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes6.dex */
public final class RefreshStatusComponent extends AbstractC933230aHe {
    public final String c;
    public FrameLayout d;
    public DmtStatusView e;
    public boolean f;
    public final Function0<Boolean> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshStatusComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "RefreshStatusComponent";
        this.g = new ALambdaS844S0100000_13(this, 745);
    }

    public final DmtStatusView LJIJ(boolean z) {
        DmtStatusView dmtStatusView;
        if (this.e == null && z) {
            DmtStatusView dmtStatusView2 = null;
            if (LiveTabPerformanceOptSetting.LIZ(1024) && LIZIZ() != null) {
                C565910M1i.LIZ.getClass();
                SoftReference<DmtStatusView> softReference = C565910M1i.LIZIZ;
                if (softReference != null) {
                    dmtStatusView = softReference.get();
                } else {
                    dmtStatusView = null;
                }
                C565910M1i.LIZIZ = null;
                if (dmtStatusView != null && dmtStatusView.getParent() == null) {
                    C932530aGW.LJ("LiveTabFeedStatusViewPreloadHelper", "getDmtStatusView hit cache");
                } else {
                    dmtStatusView = null;
                }
                this.e = dmtStatusView;
                if (dmtStatusView != null) {
                    C565920M1j.LIZ(0, "feed_status", true);
                    Function0<Boolean> clickRetry = this.g;
                    Intrinsics.checkNotNullParameter(clickRetry, "clickRetry");
                    C565910M1i.LIZJ = new SoftReference<>(clickRetry);
                }
            }
            if (this.e == null) {
                C565920M1j.LIZ(0, "feed_status", false);
                FragmentActivity fragmentActivityLIZIZ = LIZIZ();
                if (fragmentActivityLIZIZ != null) {
                    dmtStatusView2 = new DmtStatusView(fragmentActivityLIZIZ);
                    ACListenerS50S0100000_13 aCListenerS50S0100000_13 = new ACListenerS50S0100000_13(this, 249);
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(fragmentActivityLIZIZ);
                    builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(fragmentActivityLIZIZ, R.drawable.__res_0x7f0840bf));
                    builder.title(R.string.__res_0x7f11b48d);
                    builder.desc(R.string.__res_0x7f11b489);
                    builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS50S0100000_13);
                    DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(fragmentActivityLIZIZ);
                    builderCreateDefaultBuilder.setColorMode(1);
                    if (SeekBarBufferBlockTypeExperiment.LIZ()) {
                        builderCreateDefaultBuilder.setEmptyView(C1501805nZ.LIZ(fragmentActivityLIZIZ, aCListenerS50S0100000_13));
                        builderCreateDefaultBuilder.setErrorView(C1501805nZ.LIZ(fragmentActivityLIZIZ, aCListenerS50S0100000_13));
                    } else {
                        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
                        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
                    }
                    dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
                    dmtStatusView2.setUseScreenHeight(fragmentActivityLIZIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
                    dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
                }
                this.e = dmtStatusView2;
            }
            DmtStatusView dmtStatusView3 = this.e;
            if (dmtStatusView3 != null) {
                dmtStatusView3.setBackgroundResource(R.drawable.__res_0x7f081464);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.d;
                if (frameLayout != null) {
                    frameLayout.addView(dmtStatusView3, layoutParams);
                }
            }
        }
        return this.e;
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.whm);
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LIZLLL);
                }
            }, new RefreshStatusComponent$onViewCreated$2(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LJ);
                }
            }, new RefreshStatusComponent$onViewCreated$4(this, null));
        }
        C933440aHz c933440aHzLIZJ3 = LIZJ();
        if (c933440aHzLIZJ3 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ3, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LIZ);
                }
            }, new RefreshStatusComponent$onViewCreated$6(this, null));
        }
        C933440aHz c933440aHzLIZJ4 = LIZJ();
        if (c933440aHzLIZJ4 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ4, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LIZIZ);
                }
            }, new RefreshStatusComponent$onViewCreated$8(this, null));
        }
        C933440aHz c933440aHzLIZJ5 = LIZJ();
        if (c933440aHzLIZJ5 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ5, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.RefreshStatusComponent$onViewCreated$9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LIZJ);
                }
            }, new RefreshStatusComponent$onViewCreated$10(this, null));
        }
    }
}
