package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.AbstractC2274651Dts;
import X.C0XNL;
import X.C1339120kqJ;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C695720RAp;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683340QkT;
import X.InterfaceC683460Qkf;
import X.InterfaceC687510QrC;
import X.InterfaceTextureViewSurfaceTextureListenerC695690RAm;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordTrendsShootDragScene extends AbstractC2274651Dts implements InterfaceC680210QfQ, View.OnClickListener {
    public final InterfaceTextureViewSurfaceTextureListenerC695690RAm a;
    public final ObjectContainer b;
    public CardView c;
    public SmartImageView d;
    public FrameLayout e;
    public TextureView f;
    public AppCompatImageView g;
    public FrameLayout h;
    public AppCompatImageView i;
    public RecordFollowingShootDragProgressBar j;
    public LineToRectView k;
    public LineToRectView l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC683340QkT f12484m;
    public InterfaceC1386040m3z n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final void LLJJL() {
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
    }

    public final void LLJJJIL() {
        LineToRectView lineToRectView = this.k;
        LineToRectView lineToRectView2 = null;
        if (lineToRectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMask");
            lineToRectView = null;
        }
        lineToRectView.LIZ(false, false);
        LineToRectView lineToRectView3 = this.l;
        if (lineToRectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomMask");
        } else {
            lineToRectView2 = lineToRectView3;
        }
        lineToRectView2.LIZ(true, false);
    }

    public final void LLJLLIL() {
        LineToRectView lineToRectView = this.k;
        LineToRectView lineToRectView2 = null;
        if (lineToRectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMask");
            lineToRectView = null;
        }
        lineToRectView.LIZ(true, true);
        LineToRectView lineToRectView3 = this.l;
        if (lineToRectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomMask");
        } else {
            lineToRectView2 = lineToRectView3;
        }
        lineToRectView2.LIZ(false, true);
    }

    public final void LLJJJ() {
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordTrendsShootDragScene", "hideDragViewLoading");
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ValueAnimator) value).cancel();
        AppCompatImageView appCompatImageView = this.g;
        FrameLayout frameLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingImage");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(8);
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverGroup");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setVisibility(8);
        LLJJL();
        this.a.Qk1();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, RecordTrendsShootDragScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public static void LLJLIL(RecordTrendsShootDragScene recordTrendsShootDragScene) {
        Object objLJII = recordTrendsShootDragScene.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null && interfaceC687510QrC.Oc0(null)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDragView, status: ");
            sb.append(0);
            sb.append(", needReplay : ");
            sb.append(true);
            ToolsLogUtil.i(c1339120kqJ, "RecordTrendsShootDragScene", StringBuilderCache.release(sb));
            recordTrendsShootDragScene.a.bO0();
            recordTrendsShootDragScene.getView().setVisibility(0);
            recordTrendsShootDragScene.a.JB0(0);
        }
    }

    public final void i2(int i) throws Throwable {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1f13, (ViewGroup) view, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0se_res_0x7f0aae5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(i);
        C677850Qbc c677850Qbc = new C677850Qbc();
        C677860Qbd c677860Qbd = c677850Qbc.LIZ;
        c677860Qbd.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        c677860Qbd.LJIIIIZZ = true;
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 498);
        C677860Qbd c677860Qbd2 = c677850Qbc.LIZ;
        c677860Qbd2.getClass();
        c677860Qbd2.LJII = aLambdaS900S0100000_16;
        Activity activity = getActivity();
        if (activity != null) {
            InterfaceC683340QkT interfaceC683340QkTLIZ = CreativeStyleToastFactory.LIZ(activity, c677850Qbc);
            interfaceC683340QkTLIZ.show();
            this.f12484m = interfaceC683340QkTLIZ;
        }
    }

    public RecordTrendsShootDragScene(RecordFollowingShootComponent recordFollowingShootApiComponent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(recordFollowingShootApiComponent, "recordFollowingShootApiComponent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = recordFollowingShootApiComponent;
        this.b = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 512));
    }

    public static void LLJJIJIIJIL(RecordTrendsShootDragScene recordTrendsShootDragScene, View view) {
        Integer numValueOf;
        InterfaceC683460Qkf interfaceC683460QkfS0;
        recordTrendsShootDragScene.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.close) {
                recordTrendsShootDragScene.LLJJIJIL(3, false, true);
            } else if (numValueOf.intValue() == R.id._0fi_res_0x7f0aac42) {
                recordTrendsShootDragScene.a.NL0();
            } else if (numValueOf.intValue() == R.id.v57) {
                Object objLJII = recordTrendsShootDragScene.b.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                RecordMusicRootComponent recordMusicRootComponent = (RecordMusicRootComponent) ((InterfaceC419010GOi) objLJII).B41(RecordMusicRootComponent.class);
                if (recordMusicRootComponent != null && recordMusicRootComponent.LJJII() && (interfaceC683460QkfS0 = recordMusicRootComponent.s0()) != null) {
                    interfaceC683460QkfS0.hide();
                }
                LLJLIL(recordTrendsShootDragScene);
                InterfaceC683340QkT interfaceC683340QkT = recordTrendsShootDragScene.f12484m;
                if (interfaceC683340QkT != null) {
                    interfaceC683340QkT.hide();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(recordTrendsShootDragScene.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.RecordTrendsShootDragScene", "com_ss_android_ugc_aweme_shortvideo_followingshoot_RecordTrendsShootDragScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gio);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (CardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0fi_res_0x7f0aac42);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xcm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (RecordFollowingShootDragProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (LineToRectView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.l = (LineToRectView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        RecordFollowingShootDragViewContainer recordFollowingShootDragViewContainer = (RecordFollowingShootDragViewContainer) view;
        CardView dragView = this.c;
        TextureView textureView = null;
        if (dragView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragGroup");
            dragView = null;
        }
        recordFollowingShootDragViewContainer.getClass();
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        recordFollowingShootDragViewContainer.b = dragView;
        if (dragView.getTag(R.id.gi1) == null) {
            dragView.setTag(R.id.gi1, new C695720RAp(0));
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this);
        CardView cardView = this.c;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragGroup");
            cardView = null;
        }
        cardView.setCardElevation(0.0f);
        CardView cardView2 = this.c;
        if (cardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragGroup");
            cardView2 = null;
        }
        cardView2.setAlpha(0.0f);
        TextureView textureView2 = this.f;
        if (textureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
        } else {
            textureView = textureView2;
        }
        textureView.setSurfaceTextureListener(this.a);
        this.a.onViewCreated();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f4f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIL(int i, boolean z, boolean z2) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDragView, status: ");
        sb.append(i);
        sb.append(", directlyRelease: ");
        sb.append(z);
        sb.append(", withToast: ");
        sb.append(z2);
        ToolsLogUtil.i(c1339120kqJ, "RecordTrendsShootDragScene", StringBuilderCache.release(sb));
        getView().setVisibility(8);
        if (z) {
            this.a.rH0();
            this.a.JB0(i);
            this.a.yG();
        } else {
            if (!z2) {
                return;
            }
            this.a.rH0();
            this.a.JB0(i);
            if (i != 5 && i != 6 && i != 7) {
                i2(R.string.__res_0x7f1173ec);
            } else {
                i2(R.string.__res_0x7f1173eb);
            }
        }
    }
}
