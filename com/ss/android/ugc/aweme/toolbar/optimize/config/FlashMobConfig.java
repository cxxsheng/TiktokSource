package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0L8U;
import X.C0RDW;
import X.C2268221DjV;
import X.C559490LqC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690170QvU;
import X.C690550Qw6;
import X.InterfaceC687510QrC;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class FlashMobConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13047m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final Lazy p;
    public final C680160QfL q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13048t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1107b3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083262;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1107b3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.FLASH_MOB_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 958));
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.o.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashMobConfig.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FlashMobConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FlashMobConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        Creation creation;
        String shootWay;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<String> forceDisableToolbarItems;
        if (!C0L8U.LIZ() || this.s || this.f || (((creation = LJJJJ().U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (forceDisableToolbarItems = toolbar.getForceDisableToolbarItems()) != null && forceDisableToolbarItems.contains(OptimizedRecordToolbarLocalPosition.FLASH_MOB_POSITION.getConfName())) || LJJJJ().g6 || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "shopping_comment") || (shootWay = LJJJJ().getEditReportModel().getShootWay()) == null || StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null))) {
            return false;
        }
        CommentVideoModel commentVideoModel = LJJJJ().s;
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        C559490LqC.LIZIZ(10L);
        InterfaceC688950QtW interfaceC688950QtW = (InterfaceC688950QtW) this.p.getValue();
        if (interfaceC688950QtW != null) {
            interfaceC688950QtW.b3();
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C690550Qw6.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C690550Qw6.LIZ().LIZJ();
    }

    public FlashMobConfig(LifecycleOwner parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13047m = parentScene;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC688950QtW.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f13048t = new AObjectS286S0100000_16(this, 562);
    }
}
