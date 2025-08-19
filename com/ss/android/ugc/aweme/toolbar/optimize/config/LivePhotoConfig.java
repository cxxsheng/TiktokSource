package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C0RDW;
import X.C0UCM;
import X.C1339120kqJ;
import X.C1G59;
import X.C429440Glv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680430Qfm;
import X.C681670Qhm;
import X.C688900QtR;
import X.C690140QvR;
import X.C690170QvU;
import X.C691190Qx8;
import X.C691240QxD;
import X.C691430QxW;
import X.C692300Qyv;
import X.C694510R5y;
import X.C694900R7l;
import X.InterfaceC419010GOi;
import X.InterfaceC681950QiE;
import X.InterfaceC682010QiK;
import X.InterfaceC682780QjZ;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC688730QtA;
import X.InterfaceC689590QuY;
import X.InterfaceC690160QvT;
import X.InterfaceC691090Qwy;
import X.InterfaceC691210QxA;
import X.InterfaceC691220QxB;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObserverS246S0100000_16;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.AlbumState;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class LivePhotoConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final C691190Qx8 A;
    public final AObjectS286S0100000_16 B;
    public final AObjectS286S0100000_16 C;
    public final AObserverS246S0100000_16 D;
    public View E;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC2274651Dts f13049m;
    public final ObjectContainer n;
    public final InterfaceC691220QxB o;
    public final C680150QfK p;
    public final C688900QtR q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680430Qfm f13050t;
    public final C681670Qhm u;
    public final C680150QfK v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final AObserverS246S0100000_16 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.LIVE_PHOTO;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final boolean LJJJJ() {
        return LJIIJ().p50(OptimizedRecordToolbarLocalPosition.LIVE_PHOTO);
    }

    public final InterfaceC687510QrC LJJJJI() {
        return (InterfaceC687510QrC) this.s.getValue(this, F[3]);
    }

    public final ShortVideoContext LJJJJIZL() {
        return (ShortVideoContext) this.p.getValue(this, F[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        final ScheduleType scheduleType = ScheduleType.UI_FRAME_AVAILABLE;
        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
            this.y = true;
            LJIILLIIL(true);
        } else {
            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0QxC
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        LivePhotoConfig livePhotoConfig = this;
                        livePhotoConfig.y = true;
                        livePhotoConfig.LJIILLIIL(true);
                    }
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LivePhotoConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LivePhotoConfig.class, "livePhotoComponent", "getLivePhotoComponent()Lcom/ss/android/ugc/aweme/livephoto/AwemeLivePhotoApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LivePhotoConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LivePhotoConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LivePhotoConfig.class, "permissionApi", "getPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(LivePhotoConfig.class, "albumApi", "getAlbumApi()Lcom/ss/android/ugc/aweme/album/als/AlbumApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(LivePhotoConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        InterfaceC682780QjZ interfaceC682780QjZ;
        if (!C691430QxW.LIZJ.LIZLLL() || (((interfaceC682780QjZ = (InterfaceC682780QjZ) this.f13050t.getValue(this, F[4])) != null && interfaceC682780QjZ.Ey0()) || this.x || !this.y)) {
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

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        C694510R5y<Boolean> c694510R5yB00;
        Creation creation = null;
        if (RecordLivePhotoOptimize.LIZ()) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688730QtA.class);
            if (interfaceC691210QxA != null && (c694510R5yB00 = interfaceC691210QxA.B00()) != null && Intrinsics.areEqual(c694510R5yB00.LIZLLL(), Boolean.TRUE)) {
                return R.drawable.__res_0x7f0833a5;
            }
        }
        Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691210QxA interfaceC691210QxA2 = (InterfaceC691210QxA) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688730QtA.class);
        if (interfaceC691210QxA2 != null && interfaceC691210QxA2.sF()) {
            return R.drawable.__res_0x7f0833a5;
        }
        Object objLJII3 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691210QxA interfaceC691210QxA3 = (InterfaceC691210QxA) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC688730QtA.class);
        if (interfaceC691210QxA3 != null && interfaceC691210QxA3.mE0()) {
            return R.drawable.__res_0x7f0833a5;
        }
        Object objLJII4 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        if (((InterfaceC419010GOi) objLJII4).B41(InterfaceC688730QtA.class) == null) {
            ShortVideoContext shortVideoContextLJJJJIZL = LJJJJIZL();
            if (shortVideoContextLJJJJIZL != null) {
                creation = shortVideoContextLJJJJIZL.U6;
            }
            if (C694900R7l.LIZJ(false, C694900R7l.LIZIZ(creation))) {
                return R.drawable.__res_0x7f0833a5;
            }
            return R.drawable.__res_0x7f0833a4;
        }
        return R.drawable.__res_0x7f0833a4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv c692300QyvD11;
        final ScheduleType scheduleType = ScheduleType.ACTIVITY_ENTER_ANIMATION_END;
        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto effect camera frame :");
            sb.append(LJJJJIZL().LJIIJJI());
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            LivePhotoModel livePhotoModelLJIIJJI = LJJJJIZL().LJIIJJI();
            Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI, "getLivePhotoModel(...)");
            C691240QxD.LIZ();
            C429440Glv.LIZ(livePhotoModelLJIIJJI, new ALambdaS900S0100000_16(this, 962), new ALambdaS847S0100000_16(this, 968));
        } else {
            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0Qx7
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("livephoto effect camera frame :");
                        sb2.append(this.LJJJJIZL().LJIIJJI());
                        C1G59.LJIILIIL(c1339120kqJ2, StringBuilderCache.release(sb2));
                        LivePhotoModel livePhotoModelLJIIJJI2 = this.LJJJJIZL().LJIIJJI();
                        Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI2, "getLivePhotoModel(...)");
                        C691240QxD.LIZ();
                        C429440Glv.LIZ(livePhotoModelLJIIJJI2, new ALambdaS900S0100000_16(this, 962), new ALambdaS847S0100000_16(this, 968));
                    }
                }
            });
        }
        C680150QfK c680150QfK = this.v;
        KProperty<?>[] kPropertyArr = F;
        if (((Boolean) ((C0R1H) c680150QfK.getValue(this, kPropertyArr[6])).CN().getValue()).booleanValue()) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688730QtA.class, new ALambdaS370S0000000_16(14));
        }
        ((C0R1H) this.v.getValue(this, kPropertyArr[6])).HY().observe(this.f13049m, new AObjectS286S0100000_16(this, 529));
        Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 959));
        Object objLJII3 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII3).IE0(C0UCM.class, new ALambdaS900S0100000_16(this, 960));
        Object objLJII4 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII4).IE0(InterfaceC688720Qt9.class, new ALambdaS900S0100000_16(this, 961));
        C690170QvU.LJ(this, InterfaceC688730QtA.class, new ALambdaS900S0100000_16(this, 967));
        C690170QvU.LJ(this, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 968));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 969));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 963));
        C690170QvU.LJ(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 964));
        InterfaceC687510QrC interfaceC687510QrCLJJJJI = LJJJJI();
        if (interfaceC687510QrCLJJJJI != null && (c692300QyvD11 = interfaceC687510QrCLJJJJI.D11()) != null) {
            c692300QyvD11.observe(this.f13049m, this.C);
        }
        C690170QvU.LJ(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 965));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 966));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJI() {
        /*
            r8 = this;
            com.bytedance.objectcontainer.ObjectContainer r1 = r8.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            r5 = 0
            java.lang.Object r1 = r1.LJII(r5, r0)
            java.lang.String r3 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QtA> r0 = X.InterfaceC688730QtA.class
            X.0Ety r2 = r1.B41(r0)
            X.0QxA r2 = (X.InterfaceC691210QxA) r2
            com.bytedance.objectcontainer.ObjectContainer r1 = r8.n
            if (r1 == 0) goto Lfe
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            java.lang.Object r1 = r1.LJII(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0Qt0> r0 = X.InterfaceC688630Qt0.class
            X.0Ety r0 = r1.B41(r0)
            X.0Qt0 r0 = (X.InterfaceC688630Qt0) r0
            if (r0 == 0) goto Lfe
            com.ss.android.ugc.effectmanager.effect.model.Effect r7 = r0.getCurrentEffect()
        L35:
            r6 = 0
            if (r2 != 0) goto L50
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getShootWay()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            int r0 = r0.X4
            boolean r0 = com.ss.android.ugc.aweme.property.EnableLivePhoto.LIZ(r0, r1)
            if (r0 == 0) goto Lfa
        L50:
            boolean r0 = r8.f
            if (r0 != 0) goto Lfa
            X.0QrC r0 = r8.LJJJJI()
            if (r0 != 0) goto L62
            if (r2 == 0) goto L9a
            boolean r0 = r2.vs()
            if (r0 != 0) goto L9a
        L62:
            X.0QrC r4 = r8.LJJJJI()
            if (r4 == 0) goto Lfa
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r1 = r4.d2()
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_PHOTO
            if (r1 != r0) goto Lfb
            r3 = 1
        L71:
            boolean r0 = r4.Oc0(r5)
            if (r0 != 0) goto L79
            if (r3 == 0) goto Lfa
        L79:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = r4.d2()
            java.lang.String r1 = r0.getUiTag()
            com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LIZJ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L90
            if (r3 == 0) goto Lfa
        L90:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            boolean r0 = X.C687710QrW.LIZ(r0)
            if (r0 == 0) goto Lfa
        L9a:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            int r1 = r0.x2
            r0 = 2
            if (r1 == r0) goto Lcf
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            int r1 = r0.x2
            r0 = 27
            if (r1 == r0) goto Lcf
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            int r0 = r0.x2
            if (r0 != 0) goto Lfa
            if (r2 != 0) goto Lfa
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getShootWay()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            int r0 = r0.X4
            boolean r0 = com.ss.android.ugc.aweme.property.EnableLivePhoto.LIZ(r0, r1)
            if (r0 == 0) goto Lfa
        Lcf:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJJJJIZL()
            boolean r0 = X.C687710QrW.LIZ(r0)
            if (r0 == 0) goto Lfa
            boolean r0 = X.C0RQX.LJJIJLIJ(r7)
            if (r0 != 0) goto Lfa
            boolean r0 = X.C0RQX.LJJIII(r7)
            if (r0 != 0) goto Lfa
            boolean r0 = X.C0RQX.LJIL(r7)
            if (r0 != 0) goto Lfa
            if (r7 == 0) goto Lf9
            java.lang.String r1 = r7.getSdkExtra()
            java.lang.String r0 = "time_consuming_generate_prop_block_livephoto"
            boolean r0 = X.C699860RQn.LJIILJJIL(r1, r0)
            if (r0 != 0) goto Lfa
        Lf9:
            r6 = 1
        Lfa:
            return r6
        Lfb:
            r3 = 0
            goto L71
        Lfe:
            r7 = r5
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig.LJJJI():boolean");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        if (i != 1 && i != 4) {
            return;
        }
        LJJJJJ(false);
        this.w = true;
    }

    public final void LJJJJJ(boolean z) {
        C0RDW c0rdwLJJIJIL;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        this.x = true;
        if (z) {
            C691430QxW.LIZJ.LIZIZ();
        } else {
            C691430QxW.LIZJ.LIZ();
        }
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition = OptimizedRecordToolbarLocalPosition.LIVE_PHOTO;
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

    public final boolean LJJJJL(String str) {
        if (EnableLivePhoto.LIZ(LJJJJIZL().X4, LJJJJIZL().getEditReportModel().getShootWay())) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) this.q.getValue(this, F[1]);
        if (interfaceC691210QxA != null) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "livephoto click side bar");
            interfaceC691210QxA.i51(!interfaceC691210QxA.sF(), true, true, false);
            CreativeMonitorExperiment.LJII("click_shoot_page_live_mode", new ALambdaS86S0110000_16(this, interfaceC691210QxA.sF(), 38));
        }
        C691430QxW.LIZJ.LJI();
        LJJJJJ(false);
        LJIILLIIL(true);
    }

    public final void LJJJJJL(View view) {
        InterfaceC691220QxB interfaceC691220QxB;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        C692300Qyv c692300QyvHe0;
        if (view == null) {
            return;
        }
        C0RDW c0rdwLJJIJIL = null;
        if (!LJI().isFinishing() && view.getWindowToken() != null) {
            if (!LJJJI()) {
                this.E = null;
                return;
            }
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
            if (interfaceC692890Qzs != null && (c692300QyvHe0 = interfaceC692890Qzs.he0()) != null && Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.FALSE)) {
                this.E = null;
                return;
            }
            C680430Qfm c680430Qfm = this.f13050t;
            KProperty<Object>[] kPropertyArr = F;
            InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) c680430Qfm.getValue(this, kPropertyArr[4]);
            if (interfaceC682780QjZ != null && interfaceC682780QjZ.Ey0()) {
                this.E = null;
                return;
            }
            InterfaceC681950QiE interfaceC681950QiE = (InterfaceC681950QiE) this.u.getValue(this, kPropertyArr[5]);
            if (interfaceC681950QiE != null && interfaceC681950QiE.mb1()) {
                this.E = null;
                return;
            }
            if (!LJJJJ()) {
                this.E = null;
                return;
            }
            InterfaceC691220QxB interfaceC691220QxB2 = this.o;
            if (interfaceC691220QxB2 != null && interfaceC691220QxB2.isShowing()) {
                this.E = null;
                return;
            }
            C691430QxW c691430QxW = C691430QxW.LIZJ;
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 969);
            c691430QxW.getClass();
            C691430QxW.LJFF = aLambdaS847S0100000_16;
            FragmentActivity fragmentActivityLJI = LJI();
            String strLIZ = ToolsLivePhotoName.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "<get-name>(...)");
            c691430QxW.LIZJ(fragmentActivityLJI, view, null, strLIZ);
            InterfaceC691220QxB interfaceC691220QxB3 = this.o;
            if (interfaceC691220QxB3 != null && (absToolbarItemConfigurationLIZIZ = interfaceC691220QxB3.LIZIZ()) != null) {
                c0rdwLJJIJIL = absToolbarItemConfigurationLIZIZ.LJJIJIL();
            }
            if (c0rdwLJJIJIL != OptimizedRecordToolbarLocalPosition.LIVE_PHOTO && (interfaceC691220QxB = this.o) != null) {
                interfaceC691220QxB.LJ(this);
            }
            this.E = view;
            return;
        }
        this.E = null;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        LJJJJJL(smartImageView);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ToolsLivePhotoName.LIZ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (X.C694900R7l.LIZJ(false, X.C694900R7l.LIZIZ(r4)) != false) goto L6;
     */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence LJJIIJ(int r7, android.content.Context r8) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.objectcontainer.ObjectContainer r1 = r6.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            r4 = 0
            java.lang.Object r1 = r1.LJII(r4, r0)
            java.lang.String r5 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QtA> r0 = X.InterfaceC688730QtA.class
            X.0Ety r0 = r1.B41(r0)
            X.0QxA r0 = (X.InterfaceC691210QxA) r0
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L37
            boolean r0 = r0.sF()
            if (r0 != r3) goto L37
        L27:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = com.ss.android.ugc.aweme.property.ToolsLivePhotoName.LIZ()
            r1[r2] = r0
            r0 = 2131829614(0x7f11236e, float:1.9292202E38)
            java.lang.String r0 = r8.getString(r0, r1)
            return r0
        L37:
            com.bytedance.objectcontainer.ObjectContainer r1 = r6.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            java.lang.Object r1 = r1.LJII(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QtA> r0 = X.InterfaceC688730QtA.class
            X.0Ety r0 = r1.B41(r0)
            X.0QxA r0 = (X.InterfaceC691210QxA) r0
            if (r0 == 0) goto L55
            boolean r0 = r0.mE0()
            if (r0 != r3) goto L55
            goto L27
        L55:
            com.bytedance.objectcontainer.ObjectContainer r1 = r6.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            java.lang.Object r1 = r1.LJII(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QtA> r0 = X.InterfaceC688730QtA.class
            X.0Ety r0 = r1.B41(r0)
            if (r0 != 0) goto L7d
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJIZL()
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.services.composer.common.Creation r4 = r0.U6
        L72:
            boolean r0 = X.C694900R7l.LIZIZ(r4)
            boolean r0 = X.C694900R7l.LIZJ(r2, r0)
            if (r0 == 0) goto L7d
            goto L27
        L7d:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = com.ss.android.ugc.aweme.property.ToolsLivePhotoName.LIZ()
            r1[r2] = r0
            r0 = 2131829606(0x7f112366, float:1.9292186E38)
            java.lang.String r0 = r8.getString(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig.LJJIIJ(int, android.content.Context):java.lang.CharSequence");
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Qx8] */
    public LivePhotoConfig(AbstractC2274651Dts parentScene, ObjectContainer diContainer, InterfaceC691220QxB interfaceC691220QxB) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        CameraPrompt cameraPrompt;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13049m = parentScene;
        this.n = diContainer;
        this.o = interfaceC691220QxB;
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = new C688900QtR(diContainer);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f13050t = new C680430Qfm(diContainer);
        this.u = new C681670Qhm(diContainer);
        this.v = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        Creation creation = LJJJJIZL().U6;
        String livePhotoRepoNamePrex = (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (cameraPrompt = feature.getCameraPrompt()) == null || (livePhotoRepoNamePrex = cameraPrompt.getLivePhotoRepoNamePrex()) == null) ? "" : livePhotoRepoNamePrex;
        C691430QxW.LIZJ.getClass();
        C691430QxW.LIZLLL = livePhotoRepoNamePrex;
        this.z = new AObserverS246S0100000_16(this, 9);
        this.A = new InterfaceC682010QiK() { // from class: X.0Qx8
            @Override // X.InterfaceC682010QiK
            public final void LIZ(AlbumState state) {
                boolean z;
                CameraShootMode cameraShootModeD2;
                String strT8;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == AlbumState.OPEN) {
                    this.LIZ.LJJJJJ(false);
                    this.LIZ.w = true;
                    return;
                }
                LivePhotoConfig livePhotoConfig = this.LIZ;
                C680160QfL c680160QfL = livePhotoConfig.r;
                KProperty<?>[] kPropertyArr = LivePhotoConfig.F;
                InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(livePhotoConfig, kPropertyArr[2]);
                if (interfaceC689590QuY != null && interfaceC689590QuY.ck()) {
                    z = true;
                } else {
                    z = false;
                }
                String uiTag = null;
                if (z) {
                    LivePhotoConfig livePhotoConfig2 = this.LIZ;
                    InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) livePhotoConfig2.r.getValue(livePhotoConfig2, kPropertyArr[2]);
                    if (interfaceC689590QuY2 != null) {
                        strT8 = interfaceC689590QuY2.t8();
                    } else {
                        strT8 = null;
                    }
                    LivePhotoConfig livePhotoConfig3 = this.LIZ;
                    if (livePhotoConfig3.w && livePhotoConfig3.LJJJJL(strT8)) {
                        LivePhotoConfig livePhotoConfig4 = this.LIZ;
                        livePhotoConfig4.x = false;
                        View view = livePhotoConfig4.E;
                        if (view != null) {
                            livePhotoConfig4.LJJJJJL(view);
                        } else {
                            livePhotoConfig4.LJIILLIIL(true);
                        }
                        this.LIZ.w = false;
                    }
                }
                InterfaceC687510QrC interfaceC687510QrCLJJJJI = this.LIZ.LJJJJI();
                if (interfaceC687510QrCLJJJJI == null || !interfaceC687510QrCLJJJJI.Oc0(null)) {
                    return;
                }
                InterfaceC687510QrC interfaceC687510QrCLJJJJI2 = this.LIZ.LJJJJI();
                if (interfaceC687510QrCLJJJJI2 != null && (cameraShootModeD2 = interfaceC687510QrCLJJJJI2.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                }
                LivePhotoConfig livePhotoConfig5 = this.LIZ;
                if (!livePhotoConfig5.w || !livePhotoConfig5.LJJJJL(uiTag)) {
                    return;
                }
                LivePhotoConfig livePhotoConfig6 = this.LIZ;
                livePhotoConfig6.x = false;
                View view2 = livePhotoConfig6.E;
                if (view2 != null) {
                    livePhotoConfig6.LJJJJJL(view2);
                } else {
                    livePhotoConfig6.LJIILLIIL(true);
                }
                this.LIZ.w = false;
            }
        };
        this.B = new AObjectS286S0100000_16(this, 528);
        this.C = new AObjectS286S0100000_16(this, 530);
        this.D = new AObserverS246S0100000_16(this, 8);
    }
}
