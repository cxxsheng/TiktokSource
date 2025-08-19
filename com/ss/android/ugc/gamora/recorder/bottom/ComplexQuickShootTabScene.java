package com.ss.android.ugc.gamora.recorder.bottom;

import X.AbstractC687270Qqo;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0QLV;
import X.C2268221DjV;
import X.C686210Qp6;
import X.C687690QrU;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC680210QfQ;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.widget.ScrollableLinearLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerComplianceDialog;
import com.ss.android.ugc.gamora.recorder.bottom.ComplexQuickShootTabScene;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ComplexQuickShootTabScene extends AbstractC687270Qqo implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public final BottomTabManager c;
    public final C692300Qyv<Integer> d;
    public final C689040Qtf<Pair<Boolean, Boolean>> e;
    public final Lazy f;
    public int g;
    public final Keva h;
    public TabHost i;
    public View j;
    public View k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13974m;
    public final int n;
    public final Lazy o;
    public C686210Qp6 p;
    public int q;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
    }

    public final TabHost LLJJJ() {
        TabHost tabHost = this.i;
        if (tabHost == null) {
            return null;
        }
        return tabHost;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ComplexQuickShootTabScene.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractC687270Qqo
    public final int LLJJIJIIJIL(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        TabHost tabHost = this.i;
        if (tabHost == null) {
            return -1;
        }
        int tabCount = tabHost.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabHost tabHost2 = this.i;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                tabHost2 = null;
            }
            if (Intrinsics.areEqual(tag, tabHost2.LIZ(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        CameraComposer camera;
        Mode mode;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.eu__res_0x7f0a23bc);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.i = (TabHost) viewRequireViewById;
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            View viewRequireViewById2 = requireViewById(R.id.eu_);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(viewRequireViewById2, false);
        }
        TabHost tabHost = this.i;
        View view = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.setVisibility(8);
        TabHost tabHost2 = this.i;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost2 = null;
        }
        Boolean bool = Boolean.TRUE;
        tabHost2.setAdjustLayout(bool);
        TabHost tabHost3 = this.i;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost3 = null;
        }
        tabHost3.setNormalTextColor(R.color.ConstTextInverse);
        TabHost tabHost4 = this.i;
        if (tabHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost4 = null;
        }
        tabHost4.setEditContainerView((FrameLayout) requireViewById(R.id.zt__res_0x7f0aa844));
        TabHost tabHost5 = this.i;
        if (tabHost5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost5 = null;
        }
        tabHost5.setScrollFlyingOptimize(true);
        TabHost tabHost6 = this.i;
        if (tabHost6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost6 = null;
        }
        tabHost6.setSelectedTextColor(R.color.TextReverse);
        TabHost tabHost7 = this.i;
        if (tabHost7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost7 = null;
        }
        tabHost7.setTabTextSize(14);
        View viewRequireViewById3 = requireViewById(R.id.eu8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.j = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.y2__res_0x7f0aa366);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = viewRequireViewById4;
        BottomTabManager bottomTabManager = this.c;
        ShortVideoContext shortVideoContext = this.b;
        TabHost tabHost8 = this.i;
        if (tabHost8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost8 = null;
        }
        bottomTabManager.LJI(shortVideoContext, tabHost8);
        ((ScrollableLinearLayout) this.f.getValue()).b = bool;
        Creation creation = this.b.U6;
        if (creation != null && (camera = creation.getCamera()) != null && (mode = camera.getMode()) != null && Intrinsics.areEqual(mode.getSubModeUiVisible(), Boolean.FALSE)) {
            requireView().setVisibility(8);
        }
        this.d.observe(this, new AObjectS286S0100000_16(this, 625));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.o.getValue(), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qqn
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ComplexQuickShootTabScene complexQuickShootTabScene = this.d;
                if (complexQuickShootTabScene.i == null) {
                    return;
                }
                complexQuickShootTabScene.getClass();
                CreativeMonitorExperiment.LJII("click_cross_icon", new ALambdaS900S0100000_16(complexQuickShootTabScene, 1229));
                FamiliarRecordPageUtil.LJIIZILJ(20L);
                TabHost tabHost9 = this.d.i;
                if (tabHost9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost9 = null;
                }
                ComplexQuickShootTabScene complexQuickShootTabScene2 = this.d;
                FamiliarRecordPageUtil.LIZJ.getClass();
                tabHost9.LJ(complexQuickShootTabScene2.LLJJIJIIJIL(FamiliarRecordPageUtil.LJFF), 4, true, false);
            }
        });
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("complianceView");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qqj
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                StickerComplianceDialog stickerComplianceDialog = new StickerComplianceDialog(this.d.getActivity());
                final ComplexQuickShootTabScene complexQuickShootTabScene = this.d;
                stickerComplianceDialog.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(stickerComplianceDialog);
                stickerComplianceDialog.setOnConfirmedListener(new AnonymousClass0594() { // from class: X.0Qqk
                    @Override // X.AnonymousClass0594
                    public final void LIZ() {
                        complexQuickShootTabScene.h.storeBoolean("has_shown_dialog", true);
                        ComplexQuickShootTabScene complexQuickShootTabScene2 = complexQuickShootTabScene;
                        View view4 = complexQuickShootTabScene2.k;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("complianceView");
                            view4 = null;
                        }
                        complexQuickShootTabScene2.h.getBoolean("has_shown_dialog", false);
                        view4.setVisibility(8);
                    }
                });
            }
        });
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.e;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 626));
        }
    }

    @Override // X.AbstractC687270Qqo
    public final void LLJJIJIL(int i, boolean z) {
        TabHost tabHost = this.i;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.LJFF(i, 0, z, false);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            return C687690QrU.LIZIZ(R.layout.__res_0x7f0d4440, activityRequireActivity);
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            return ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d4440);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4440, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ComplexQuickShootTabScene(com.bytedance.objectcontainer.ObjectContainer r4, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r5, com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager r6, X.C692300Qyv<java.lang.Integer> r7, X.C689040Qtf<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r8, X.C694510R5y<java.lang.Boolean> r9) {
        /*
            r3 = this;
            java.lang.String r0 = "diContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "shortVideoContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "bottomTabManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "complexTabVisibility"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "showBottomTabEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r3.<init>()
            r3.a = r4
            r3.b = r5
            r3.c = r6
            r3.d = r7
            r3.e = r8
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 1184(0x4a0, float:1.659E-42)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r3.f = r0
            r2 = -1
            r3.g = r2
            java.lang.String r0 = "compliance_dialog_confirmed"
            com.bytedance.keva.Keva r1 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "getRepo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.h = r1
            int r0 = X.C2276541Dwv.LIZIZ()
            r3.l = r0
            int r0 = X.C2276541Dwv.LIZJ()
            r3.f13974m = r0
            int r0 = X.C2276541Dwv.LIZ()
            r3.n = r0
            java.lang.Class<X.0Qp8> r0 = X.InterfaceC686230Qp8.class
            X.C680170QfM.LIZIZ(r4, r0)
            int r1 = r5.P5
            r0 = 6
            if (r1 == r0) goto Lb8
            r0 = 7
            if (r1 == r0) goto Lb5
            r0 = 16
            if (r1 != r0) goto L7a
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_180S
        L68:
            if (r0 == 0) goto L7a
        L6a:
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 1183(0x49f, float:1.658E-42)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r3.o = r0
            r3.q = r2
            return
        L7a:
            java.util.Map<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.experiment.ShootLandingTabByShootWay.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r5.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            java.lang.String r1 = com.ss.android.ugc.aweme.experiment.ShootLandingTabByShootWay.LIZ(r0)
            if (r1 != 0) goto L8c
            java.lang.String r1 = ""
        L8c:
            com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LIZJ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_15S
            goto L6a
        L9c:
            java.lang.String r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LJIJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_15S
            goto L6a
        La7:
            java.lang.String r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LJIJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_15S
            goto L6a
        Lb2:
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_15S
            goto L6a
        Lb5:
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_60S
            goto L68
        Lb8:
            com.ss.android.ugc.aweme.shortvideo.record.TimeScope r0 = com.ss.android.ugc.aweme.shortvideo.record.TimeScope.TIME_15S
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.bottom.ComplexQuickShootTabScene.<init>(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager, X.0Qyv, X.0Qtf, X.0R5y):void");
    }
}
