package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import X.C1227850hwq;
import X.C1296900jkD;
import X.C1355300lGP;
import X.C1699130uCy;
import X.C1699190uD4;
import X.C1699230uD8;
import X.C1699260uDB;
import X.C1699430uDS;
import X.C1I11;
import X.C2055207ud;
import X.C2396821IlR;
import X.C510170Jsq;
import X.InterfaceC1297170jke;
import X.InterfaceC1659530tB6;
import X.InterfaceC1699280uDD;
import X.InterfaceC1699520uDb;
import X.RunnableC1699220uD7;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.utils.CompilationState;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.PadSplitCompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.SelectionDialogComponent;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SelectionDialogComponent extends AbsCompilationComponent {
    public static final /* synthetic */ int n = 0;
    public final String e;
    public String f;
    public InterfaceC1699280uDD g;
    public Observer<C1I11> h;
    public float i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1699220uD7 f11309m;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        Observer<C1I11> observer = this.h;
        if (observer != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.h = null;
        }
    }

    public final boolean LJIIIIZZ() {
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && IPadMultiScreenDelegate.INSTANCE.LJIIJ(LIZ())) {
            return true;
        }
        if (C2396821IlR.LIZIZ.LJIIZILJ() && IPadMultiScreenDelegate.INSTANCE.LJIIJ(LIZ())) {
            return true;
        }
        return false;
    }

    public final InterfaceC1699280uDD LJIIIZ() {
        InterfaceC1699280uDD interfaceC1699280uDD;
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (c2396821IlR.LJIIIIZZ() && !c2396821IlR.LJIILLIIL() && (interfaceC1699280uDD = this.g) != null) {
            return interfaceC1699280uDD;
        }
        if (c2396821IlR.LJIIIIZZ() && (c2396821IlR.LJIILLIIL() || IPadMultiScreenDelegate.INSTANCE.LJIIJ(null))) {
            return (InterfaceC1699280uDD) this.k.getValue();
        }
        return (InterfaceC1699280uDD) this.l.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0uD7] */
    public SelectionDialogComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = "EpisodeDialogComponent";
        this.f = "";
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 597));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33((IDetailFeedContext) detailFeedContext, (IDetailFeedContext<CompilationPageParam>) this, (SelectionDialogComponent) 59));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33((IDetailFeedContext) detailFeedContext, (IDetailFeedContext<CompilationPageParam>) this, (SelectionDialogComponent) 60));
        this.f11309m = new Runnable() { // from class: X.0uD7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Long lValueOf;
                MixVideoParam mixParam;
                SelectionDialogComponent selectionDialogComponent = this.a;
                CompilationPageParam compilationPageParamLJII = selectionDialogComponent.LJII();
                if (compilationPageParamLJII != null && (mixParam = compilationPageParamLJII.getMixParam()) != null) {
                    lValueOf = Long.valueOf(mixParam.enterEpisode);
                } else {
                    lValueOf = null;
                }
                selectionDialogComponent.LJIILIIL(5, lValueOf);
            }
        };
    }

    public final void LJIIJ(CompilationDialogFragment compilationDialogFragment) {
        C1699430uDS c1699430uDS = new C1699430uDS();
        c1699430uDS.LJIIJ = (C1699190uD4) this.j.getValue();
        MixVideoParam mixVideoParamLJI = LJI();
        if (mixVideoParamLJI != null && mixVideoParamLJI.getOfflineType() > 0) {
            c1699430uDS.LIZIZ = false;
            c1699430uDS.LIZJ = false;
            c1699430uDS.LJ = false;
        }
        compilationDialogFragment.setListConfig(c1699430uDS);
        compilationDialogFragment.setDialogCallBack(new InterfaceC1699520uDb() { // from class: X.0uD9
            @Override // X.InterfaceC1699520uDb
            public final void LIZIZ(String str) {
                InterfaceC1659530tB6 feedContextNullable;
                IFeedViewHolder currentViewHolderP;
                String str2;
                int i;
                MixStruct mixInfo;
                MixStruct mixInfo2;
                SelectionDialogComponent selectionDialogComponent = this.LIZ;
                MixStruct mixInfo3 = null;
                selectionDialogComponent.g = null;
                CompilationInnerPageFragment compilationInnerPageFragmentLJ = selectionDialogComponent.LJ();
                if (compilationInnerPageFragmentLJ != null && compilationInnerPageFragmentLJ.isDetached()) {
                    return;
                }
                CompilationInnerPageFragment compilationInnerPageFragmentLJ2 = selectionDialogComponent.LJ();
                if (compilationInnerPageFragmentLJ2 != null && compilationInnerPageFragmentLJ2.isDestroyed()) {
                    return;
                }
                if (!Intrinsics.areEqual(str, "click_item")) {
                    Aweme awemeLIZJ = selectionDialogComponent.LIZJ();
                    String strLIZIZ = C1699130uCy.LIZIZ(selectionDialogComponent.LIZLLL().Zk1());
                    Aweme awemeLIZJ2 = selectionDialogComponent.LIZJ();
                    if (awemeLIZJ2 != null && (mixInfo2 = awemeLIZJ2.getMixInfo()) != null) {
                        str2 = mixInfo2.mixId;
                    } else {
                        str2 = null;
                    }
                    Aweme awemeLIZJ3 = selectionDialogComponent.LIZJ();
                    if (awemeLIZJ3 != null && (mixInfo = awemeLIZJ3.getMixInfo()) != null) {
                        i = mixInfo.mixType;
                    } else {
                        i = -1;
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    MixVideoParam mixVideoParamLJI2 = selectionDialogComponent.LJI();
                    if (mixVideoParamLJI2 != null) {
                        mixInfo3 = mixVideoParamLJI2.getMixInfo();
                    }
                    MixEventExportExtensionKt.compilationSelectionPanelShowEvent$default(awemeLIZJ, false, strLIZIZ, str, str2, numValueOf, mixInfo3, C1699130uCy.LIZIZ(selectionDialogComponent.LIZLLL().Zk1()), null, 256, null);
                }
                if (selectionDialogComponent.LJIIIIZZ() || (feedContextNullable = selectionDialogComponent.getDetailFeedContext().getFeedContextNullable()) == null || (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) == null) {
                    return;
                }
                VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
                float f = selectionDialogComponent.i;
                PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
                videoScalingPanelUtil.getClass();
                VideoScalingPanelUtil.LIZIZ(f, false, currentViewHolderP, photoScaleScene);
            }

            @Override // X.InterfaceC1699520uDb
            public final void LIZ(float f, float f2) {
                InterfaceC1659530tB6 feedContextNullable;
                IFeedViewHolder currentViewHolderP;
                SelectionDialogComponent selectionDialogComponent = this.LIZ;
                CompilationInnerPageFragment compilationInnerPageFragmentLJ = selectionDialogComponent.LJ();
                if (compilationInnerPageFragmentLJ != null && compilationInnerPageFragmentLJ.isAdded()) {
                    selectionDialogComponent.i = f2;
                    if (!selectionDialogComponent.LJIIIIZZ() && (feedContextNullable = selectionDialogComponent.getDetailFeedContext().getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
                        VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
                        PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
                        videoScalingPanelUtil.getClass();
                        VideoScalingPanelUtil.LIZLLL(f, f2, currentViewHolderP, photoScaleScene);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Lifecycle lifecycle;
        MixVideoParam mixParam;
        Long lValueOf;
        MixVideoParam mixParam2;
        Intrinsics.checkNotNullParameter(view, "view");
        ((C1355300lGP) this.c.getValue()).b.observe(getDetailFeedContext().getActivity(), new C510170Jsq(new ALambdaS917S0100000_33(this, 421)));
        CompilationPageParam compilationPageParamLJII = LJII();
        if (compilationPageParamLJII != null && (mixParam = compilationPageParamLJII.getMixParam()) != null && mixParam.isShowDialogMixList()) {
            CrashlyticsWrapper.log(this.e, "not hit compilation preload or performance experiment");
            CompilationPageParam compilationPageParamLJII2 = LJII();
            if (compilationPageParamLJII2 != null && (mixParam2 = compilationPageParamLJII2.getMixParam()) != null) {
                lValueOf = Long.valueOf(mixParam2.enterEpisode);
            } else {
                lValueOf = null;
            }
            LJIILIIL(5, lValueOf);
        }
        CompilationInnerPageFragment compilationInnerPageFragmentLJ = LJ();
        if (compilationInnerPageFragmentLJ != null && (lifecycle = compilationInnerPageFragmentLJ.getLifecycle()) != null) {
            lifecycle.addObserver(new C1699260uDB(this));
        }
    }

    public final void LJIIL(String method, InterfaceC1699280uDD interfaceC1699280uDD) {
        String str;
        String str2;
        int i;
        MixStruct mixInfo;
        MixStruct mixInfo2;
        MixVideoParam mixParam;
        MixStruct mixInfo3;
        this.f = method;
        this.g = interfaceC1699280uDD;
        CompilationPageParam compilationPageParamLJII = LJII();
        MixStruct mixInfo4 = null;
        if (compilationPageParamLJII != null && (mixParam = compilationPageParamLJII.getMixParam()) != null && (mixInfo3 = mixParam.getMixInfo()) != null) {
            str = mixInfo3.mixId;
        } else {
            str = null;
        }
        C1699230uD8 c1699230uD8LIZJ = C1296900jkD.LIZJ(str, "mix_video_play");
        c1699230uD8LIZJ.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        if (!Intrinsics.areEqual(c1699230uD8LIZJ, C1296900jkD.LIZJ) && c1699230uD8LIZJ.LJIIIZ()) {
            c1699230uD8LIZJ.LJIJJLI = method;
        }
        C2055207ud.LIZJ = method;
        if (!Intrinsics.areEqual(method, "slide_tab")) {
            Aweme awemeLIZJ = LIZJ();
            String strLIZIZ = C1699130uCy.LIZIZ(LIZLLL().Zk1());
            MixVideoParam mixVideoParamLJI = LJI();
            if (mixVideoParamLJI != null && (mixInfo2 = mixVideoParamLJI.getMixInfo()) != null) {
                str2 = mixInfo2.mixId;
            } else {
                str2 = null;
            }
            MixVideoParam mixVideoParamLJI2 = LJI();
            if (mixVideoParamLJI2 != null && (mixInfo = mixVideoParamLJI2.getMixInfo()) != null) {
                i = mixInfo.mixType;
            } else {
                i = -1;
            }
            Integer numValueOf = Integer.valueOf(i);
            MixVideoParam mixVideoParamLJI3 = LJI();
            if (mixVideoParamLJI3 != null) {
                mixInfo4 = mixVideoParamLJI3.getMixInfo();
            }
            MixEventExportExtensionKt.compilationSelectionPanelShowEvent$default(awemeLIZJ, true, strLIZIZ, method, str2, numValueOf, mixInfo4, C1699130uCy.LIZIZ(LIZLLL().Zk1()), null, 256, null);
        }
        if (this.h == null) {
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (!c2396821IlR.LJIILLIIL() && c2396821IlR.LJIIIIZZ() && !(this.g instanceof PadSplitCompilationDialogFragment)) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1227850hwq c1227850hwq = new C1227850hwq(getDetailFeedContext().getActivity());
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0uDC
                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 windowSizeUpdate) {
                        InterfaceC1699280uDD interfaceC1699280uDD2;
                        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                        InterfaceC1699280uDD interfaceC1699280uDD3 = this.LIZ.g;
                        if (interfaceC1699280uDD3 != null && !(interfaceC1699280uDD3 instanceof PadSplitCompilationDialogFragment) && interfaceC1699280uDD3.isShowing()) {
                            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                            AvailableWindowSize availableWindowSize = windowSizeUpdate.LIZIZ;
                            if (iPadMultiScreenDelegate.LIZLLL(availableWindowSize.LIZJ, availableWindowSize.LIZLLL) && (interfaceC1699280uDD2 = this.LIZ.g) != null) {
                                interfaceC1699280uDD2.hide(null);
                            }
                        }
                    }
                };
                duxWindowAdaptManager.getClass();
                this.h = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            }
        }
    }

    public final void LJIILIIL(int i, Long l) {
        String str;
        String str2;
        MixVideoParam mixParam;
        FragmentManager fragmentManager;
        long jLongValue;
        IFeedViewHolder currentViewHolderP;
        MixVideoParam mixParam2;
        MixStruct mixInfo;
        InterfaceC1699280uDD interfaceC1699280uDD;
        String str3 = null;
        if (C2396821IlR.LIZIZ.LJIIZILJ() && (interfaceC1699280uDD = this.g) != null && interfaceC1699280uDD.isShowing()) {
            InterfaceC1699280uDD interfaceC1699280uDD2 = this.g;
            if (interfaceC1699280uDD2 != null) {
                interfaceC1699280uDD2.hide(null);
                return;
            }
            return;
        }
        this.g = null;
        InterfaceC1699280uDD interfaceC1699280uDDLJIIIZ = LJIIIZ();
        CompilationPageParam compilationPageParamLJII = LJII();
        if (compilationPageParamLJII != null && (mixParam2 = compilationPageParamLJII.getMixParam()) != null && (mixInfo = mixParam2.getMixInfo()) != null) {
            str = mixInfo.mixId;
        } else {
            str = null;
        }
        C1699230uD8 c1699230uD8LIZJ = C1296900jkD.LIZJ(str, "mix_video_play");
        c1699230uD8LIZJ.getClass();
        if (!Intrinsics.areEqual(c1699230uD8LIZJ, C1296900jkD.LIZJ) && c1699230uD8LIZJ.LJIIIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1699230uD8LIZJ.LJIJI = jCurrentTimeMillis;
            c1699230uD8LIZJ.LJIL = jCurrentTimeMillis - c1699230uD8LIZJ.LJFF;
        }
        C2055207ud.LIZ(CompilationState.ONSHOW);
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if (feedContextNullable != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
            VideoScalingPanelUtil.INSTANCE.getClass();
            VideoScalingPanelUtil.LIZJ(currentViewHolderP);
        }
        CompilationInnerPageFragment compilationInnerPageFragmentLJ = LJ();
        if (compilationInnerPageFragmentLJ != null && (fragmentManager = compilationInnerPageFragmentLJ.getFragmentManager()) != null && interfaceC1699280uDDLJIIIZ != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 1;
            }
            interfaceC1699280uDDLJIIIZ.show(fragmentManager, jLongValue, this.e);
        }
        if (i != 4) {
            if (i == 5) {
                CompilationPageParam compilationPageParamLJII2 = LJII();
                if (compilationPageParamLJII2 != null && (mixParam = compilationPageParamLJII2.getMixParam()) != null) {
                    str3 = mixParam.enterMethod;
                }
                if (Intrinsics.areEqual(str3, "click_last_video")) {
                    str2 = "click_last_video_auto";
                } else {
                    str2 = "auto";
                }
                LJIIL(str2, interfaceC1699280uDDLJIIIZ);
                return;
            }
            return;
        }
        LJIIL("click_mix_select_bar", interfaceC1699280uDDLJIIIZ);
    }
}
