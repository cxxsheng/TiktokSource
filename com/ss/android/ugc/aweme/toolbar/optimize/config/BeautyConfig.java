package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C0UCM;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C680420Qfl;
import X.C681650Qhk;
import X.C686850Qq8;
import X.C688170QsG;
import X.C688890QtQ;
import X.C690140QvR;
import X.C690170QvU;
import X.C690830QwY;
import X.C690980Qwn;
import X.C691140Qx3;
import X.C691450QxY;
import X.C692300Qyv;
import X.InterfaceC419010GOi;
import X.InterfaceC681950QiE;
import X.InterfaceC682010QiK;
import X.InterfaceC682780QjZ;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC688720Qt9;
import X.InterfaceC689590QuY;
import X.InterfaceC690160QvT;
import X.InterfaceC691090Qwy;
import X.InterfaceC691150Qx4;
import X.InterfaceC691220QxB;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObserverS246S0100000_16;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.AlbumState;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.camera.ToolbarPrompt;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.RecordCKBeautyExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.BeautyMobHelper;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class BeautyConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] G;
    public boolean A;
    public final AObserverS246S0100000_16 B;
    public final C691140Qx3 C;
    public final AObjectS286S0100000_16 D;
    public final AObserverS246S0100000_16 E;
    public final AObjectS286S0100000_16 F;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13035m;
    public final ObjectContainer n;
    public final InterfaceC691220QxB o;
    public final C686850Qq8 p;
    public final C690980Qwn q;
    public final C688170QsG r;
    public final C688890QtQ s;

    /* renamed from: t, reason: collision with root package name */
    public final C680420Qfl f13036t;
    public final C681650Qhk u;
    public boolean v;
    public boolean w;
    public View x;
    public final C680150QfK y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f110d05;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110d05;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return !this.f;
    }

    public final boolean LJJJJ() {
        return LJIIJ().p50(OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION);
    }

    public final InterfaceC691150Qx4 LJJJJI() {
        return (InterfaceC691150Qx4) this.q.getValue(this, G[1]);
    }

    public final ShortVideoContext LJJJJJ() {
        return (ShortVideoContext) this.y.getValue(this, G[8]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        if (LJJJJI() == null || !LJJJJIZL()) {
            return 1;
        }
        C690830QwY.LIZ.getClass();
        if (C690830QwY.LIZ()) {
            return 1;
        }
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        if (!this.A) {
            BeautyMobHelper.LIZ(LJJJJJ());
        }
        this.A = false;
        final ScheduleType scheduleType = ScheduleType.UI_FRAME_AVAILABLE;
        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
            this.w = true;
            LJIILLIIL(true);
        } else {
            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0Qx1
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        BeautyConfig beautyConfig = this;
                        beautyConfig.w = true;
                        beautyConfig.LJIILLIIL(true);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Integer num;
        Creation creation = LJJJJJ().U6;
        if ((creation == null || creation.getFeatureConfig() == null) && RecordCKBeautyExperiment.LIZ(LJJJJJ()) && (num = (Integer) this.b.getValue()) != null && num.intValue() == 3) {
            return R.drawable.__res_0x7f08340a;
        }
        return R.drawable.__res_0x7f08340b;
    }

    public final boolean LJJJJIZL() {
        if (C2268221DjV.LIZ().LJJLJLI().isRecordPageCompat(LJI())) {
            Creation creation = LJJJJJ().U6;
            if (creation == null || creation.getFeatureConfig() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        InterfaceC682780QjZ interfaceC682780QjZ;
        if (this.z.getValue() == null || !C691450QxY.LIZJ.LIZLLL() || (((interfaceC682780QjZ = (InterfaceC682780QjZ) this.f13036t.getValue(this, G[4])) != null && interfaceC682780QjZ.Ey0()) || this.v || !this.w)) {
            return false;
        }
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691090Qwy interfaceC691090Qwy = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII).B41(InterfaceC691090Qwy.class);
        if (interfaceC691090Qwy != null && interfaceC691090Qwy.IO()) {
            return false;
        }
        Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691090Qwy interfaceC691090Qwy2 = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC691090Qwy.class);
        if (interfaceC691090Qwy2 != null && interfaceC691090Qwy2.Ik1()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BeautyConfig.class, "beautyPanelApiComponent", "getBeautyPanelApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyPanelApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BeautyConfig.class, "beautyToolbarComponent", "getBeautyToolbarComponent()Lcom/ss/android/ugc/aweme/beauty/toolbar/BeautyToolbarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BeautyConfig.class, "ckBeautyPanelApiComponent", "getCkBeautyPanelApiComponent()Lcom/ss/android/ugc/aweme/top/component/CKBeautyPanelApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BeautyConfig.class, "ckRecordBeautyRootApiComponent", "getCkRecordBeautyRootApiComponent()Lcom/ss/android/ugc/aweme/component/beauty/CKRecordBeautyRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(BeautyConfig.class, "permissionApi", "getPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(BeautyConfig.class, "albumApi", "getAlbumApi()Lcom/ss/android/ugc/aweme/album/als/AlbumApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(BeautyConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(BeautyConfig.class, "dockBarApiComponent", "getDockBarApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(BeautyConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl9);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C690170QvU.LJ(this, InterfaceC691150Qx4.class, new ALambdaS900S0100000_16(this, 941));
        Object objLJII = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688720Qt9.class, new ALambdaS900S0100000_16(this, 938));
        C690170QvU.LJ(this, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 942));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 943));
        C690170QvU.LJ(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 944));
        C690170QvU.LJ(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 945));
        Object objLJII2 = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 939));
        Object objLJII3 = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII3).IE0(C0UCM.class, new ALambdaS900S0100000_16(this, 940));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        if (i != 1 && i != 4) {
            return;
        }
        LJJJJJL(false);
    }

    public final void LJJJJJL(boolean z) {
        C0RDW c0rdwLJJIJIL;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        this.v = true;
        if (z) {
            C691450QxY.LIZJ.LIZIZ();
        } else {
            C691450QxY.LIZJ.LIZ();
        }
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition = OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION;
        c0ucmLJIIJ.of1(optimizedRecordToolbarLocalPosition);
        InterfaceC691220QxB interfaceC691220QxB = this.o;
        if (interfaceC691220QxB != null && (absToolbarItemConfigurationLIZIZ = interfaceC691220QxB.LIZIZ()) != null) {
            c0rdwLJJIJIL = absToolbarItemConfigurationLIZIZ.LJJIJIL();
        } else {
            c0rdwLJJIJIL = null;
        }
        if (c0rdwLJJIJIL == optimizedRecordToolbarLocalPosition) {
            this.o.LJ(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r9) {
        /*
            r8 = this;
            super.onClick(r9)
            boolean r0 = X.C685110QnK.LIZ
            if (r0 == 0) goto L8
            return
        L8:
            androidx.lifecycle.MutableLiveData r0 = r8.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            if (r0 != 0) goto L19
            return
        L19:
            X.0QxY r0 = X.C691450QxY.LIZJ
            r0.LJI()
            r3 = 0
            r8.LJJJJJL(r3)
            r2 = 1
            r8.LJIILLIIL(r2)
            kotlin.jvm.internal.ALambdaS900S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 937(0x3a9, float:1.313E-42)
            r1.<init>(r8, r0)
            java.lang.String r0 = "click_beautify_entrance"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            X.0QsG r1 = r8.r
            kotlin.reflect.KProperty<java.lang.Object>[] r7 = com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig.G
            r6 = 2
            r0 = r7[r6]
            java.lang.Object r0 = r1.getValue(r8, r0)
            r5 = 3
            r4 = 0
            if (r0 != 0) goto L53
            X.0QtQ r1 = r8.s
            r0 = r7[r5]
            java.lang.Object r0 = r1.getValue(r8, r0)
            X.0QtN r0 = (X.InterfaceC688860QtN) r0
            if (r0 == 0) goto Lcd
            X.0QpX r0 = r0.getPanel()
            if (r0 == 0) goto Lcd
        L53:
            r1 = 1
        L54:
            if (r9 == 0) goto L84
            X.0Qx4 r0 = r8.LJJJJI()
            if (r0 == 0) goto L84
            boolean r0 = r8.LJJJJIZL()
            if (r0 == 0) goto L84
            if (r1 == 0) goto Lb8
            X.0Qx4 r0 = r8.LJJJJI()
            if (r0 == 0) goto L6d
            r0.nO(r9)
        L6d:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r8.LJJJJJ()
            java.lang.String r1 = "beautify"
            r0 = 12
            com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJZ(r2, r1, r4, r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r8.LJJJJJ()
            kotlin.Pair[] r1 = new kotlin.Pair[r3]
            java.lang.String r0 = "beautify_panel_show"
            X.C677990Qbq.LIZLLL(r0, r2, r1)
            return
        L84:
            if (r1 == 0) goto Lb8
            X.0QsG r1 = r8.r
            r0 = r7[r6]
            java.lang.Object r1 = r1.getValue(r8, r0)
            X.0Qpc r1 = (X.InterfaceC686530Qpc) r1
            if (r1 == 0) goto L9c
            boolean r0 = r1.pg()
            r0 = r0 ^ 1
            r1.E3(r0, r2)
            return
        L9c:
            X.0QtQ r1 = r8.s
            r0 = r7[r5]
            java.lang.Object r0 = r1.getValue(r8, r0)
            X.0QtN r0 = (X.InterfaceC688860QtN) r0
            if (r0 == 0) goto L6d
            X.0QpX r1 = r0.getPanel()
            if (r1 == 0) goto L6d
            boolean r0 = r1.pg()
            r0 = r0 ^ 1
            r1.E3(r0, r2)
            return
        Lb8:
            X.0Qq8 r1 = r8.p
            r0 = r7[r3]
            java.lang.Object r1 = r1.getValue(r8, r0)
            X.0QpY r1 = (X.InterfaceC686490QpY) r1
            if (r1 == 0) goto L6d
            boolean r0 = r1.LJJII()
            r2 = r2 ^ r0
            r1.b31(r2)
            goto L6d
        Lcd:
            r1 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        String guideText;
        InterfaceC691220QxB interfaceC691220QxB;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        C692300Qyv c692300QyvHe0;
        if (smartImageView != null && !LJI().isFinishing() && smartImageView.getWindowToken() != null && (!this.f)) {
            C0RDW c0rdwLJJIJIL = null;
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
            if (interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.FALSE)) {
                C680420Qfl c680420Qfl = this.f13036t;
                KProperty<Object>[] kPropertyArr = G;
                InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) c680420Qfl.getValue(this, kPropertyArr[4]);
                if (interfaceC682780QjZ != null && interfaceC682780QjZ.Ey0()) {
                    return false;
                }
                InterfaceC681950QiE interfaceC681950QiE = (InterfaceC681950QiE) this.u.getValue(this, kPropertyArr[5]);
                if ((interfaceC681950QiE == null || !interfaceC681950QiE.mb1()) && LJJJJ()) {
                    InterfaceC691220QxB interfaceC691220QxB2 = this.o;
                    if (interfaceC691220QxB2 != null && interfaceC691220QxB2.isShowing()) {
                        return false;
                    }
                    C691450QxY c691450QxY = C691450QxY.LIZJ;
                    ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 962);
                    c691450QxY.getClass();
                    C691450QxY.LJ = aLambdaS847S0100000_16;
                    FragmentActivity fragmentActivityLJI = LJI();
                    ToolbarPrompt toolbarPrompt = (ToolbarPrompt) this.z.getValue();
                    if (toolbarPrompt == null || (guideText = toolbarPrompt.getGuideText()) == null) {
                        guideText = "";
                    }
                    c691450QxY.LIZJ(fragmentActivityLJI, smartImageView, null, guideText);
                    InterfaceC691220QxB interfaceC691220QxB3 = this.o;
                    if (interfaceC691220QxB3 != null && (absToolbarItemConfigurationLIZIZ = interfaceC691220QxB3.LIZIZ()) != null) {
                        c0rdwLJJIJIL = absToolbarItemConfigurationLIZIZ.LJJIJIL();
                    }
                    if (c0rdwLJJIJIL != OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION && (interfaceC691220QxB = this.o) != null) {
                        interfaceC691220QxB.LJ(this);
                    }
                    this.x = smartImageView;
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Qx3] */
    public BeautyConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, InterfaceC691220QxB interfaceC691220QxB) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13035m = lifecycleOwner;
        this.n = diContainer;
        this.o = interfaceC691220QxB;
        this.p = new C686850Qq8(diContainer);
        this.q = new C690980Qwn(diContainer);
        this.r = new C688170QsG(diContainer);
        this.s = new C688890QtQ(diContainer);
        this.f13036t = new C680420Qfl(diContainer);
        this.u = new C681650Qhk(diContainer);
        C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.y = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 963));
        this.B = new AObserverS246S0100000_16(this, 7);
        this.C = new InterfaceC682010QiK() { // from class: X.0Qx3
            @Override // X.InterfaceC682010QiK
            public final void LIZ(AlbumState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == AlbumState.OPEN) {
                    this.LIZ.LJJJJJL(false);
                    this.LIZ.getClass();
                }
            }
        };
        this.D = new AObjectS286S0100000_16(this, 512);
        this.E = new AObserverS246S0100000_16(this, 6);
        this.F = new AObjectS286S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }
}
