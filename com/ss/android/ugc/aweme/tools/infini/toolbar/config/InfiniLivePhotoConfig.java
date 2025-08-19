package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C0TWZ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760580Tll;
import X.InterfaceC419010GOi;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC764920Tsl;
import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.EditPageImportLivePhotoFromAlbum;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniLivePhotoConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13562m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f13563t;
    public final AObjectS156S0100000_18 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.LIVE_PHOTO;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13562m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.o.getValue(this, v[0]);
    }

    public final InfiniWindowsPreviewApi LJJJJI() {
        return (InfiniWindowsPreviewApi) this.q.getValue(this, v[2]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        Object objLJII = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC764920Tsl.class, new ALambdaS902S0100000_18(this, 804));
        Object objLJII2 = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 805));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniLivePhotoConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniLivePhotoConfig.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniLivePhotoConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniLivePhotoConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJI() {
        if (!StudioCreateCameraSpecificationsRecord.LIZ()) {
            return;
        }
        InfiniPackData data = LJJJJI().r5().getData();
        LJJJJIZL(LJJJJI().r5());
        if (LJJJJ().getEditorData().getPackData().size() <= 1 && !CreationReviewerExtKt.LLLLLZ(LJJJJ())) {
            return;
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(data)) {
            LIZJ(1, false);
            return;
        }
        if (data.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            if (CreationReviewerExtKt.LLIFFJFJJ(LJJJJ())) {
                LIZJ(0, true);
                return;
            } else {
                LJIILLIIL(true);
                return;
            }
        }
        LJIILLIIL(true);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        InfiniPackData data = LJJJJI().r5().getData();
        int mode = 3;
        if (InfiniPackDataReviewerExtKt.LJJJJLL(data)) {
            Map map = (Map) this.r.getValue();
            InfiniPackLivePhotoData livePhotoData = data.getLivePhotoData();
            if (livePhotoData != null) {
                mode = livePhotoData.getMode();
            }
            Integer num = (Integer) map.get(Integer.valueOf(mode));
            if (num == null) {
                return R.string.__res_0x7f1152c8;
            }
            return num.intValue();
        }
        Map map2 = (Map) this.r.getValue();
        LivePhotoDraftModel livePhotoModel = LJJJJ().getLivePhotoModel();
        if (livePhotoModel != null) {
            mode = livePhotoModel.getMode();
        }
        Integer num2 = (Integer) map2.get(Integer.valueOf(mode));
        if (num2 == null) {
            return R.string.__res_0x7f1152c8;
        }
        return num2.intValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        InfiniPackData data = LJJJJI().r5().getData();
        int mode = 3;
        if (InfiniPackDataReviewerExtKt.LJJJJLL(data)) {
            Map map = (Map) this.s.getValue();
            InfiniPackLivePhotoData livePhotoData = data.getLivePhotoData();
            if (livePhotoData != null) {
                mode = livePhotoData.getMode();
            }
            Integer num = (Integer) map.get(Integer.valueOf(mode));
            if (num == null) {
                return R.drawable.__res_0x7f0833a4;
            }
            return num.intValue();
        }
        Map map2 = (Map) this.s.getValue();
        LivePhotoDraftModel livePhotoModel = LJJJJ().getLivePhotoModel();
        if (livePhotoModel != null) {
            mode = livePhotoModel.getMode();
        }
        Integer num2 = (Integer) map2.get(Integer.valueOf(mode));
        if (num2 == null) {
            return R.drawable.__res_0x7f0833a4;
        }
        return num2.intValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        InfiniPackData data = LJJJJI().r5().getData();
        int mode = 3;
        if (InfiniPackDataReviewerExtKt.LJJJJLL(data)) {
            Map map = (Map) this.r.getValue();
            InfiniPackLivePhotoData livePhotoData = data.getLivePhotoData();
            if (livePhotoData != null) {
                mode = livePhotoData.getMode();
            }
            Integer num = (Integer) map.get(Integer.valueOf(mode));
            if (num == null) {
                return R.string.__res_0x7f1152c8;
            }
            return num.intValue();
        }
        Map map2 = (Map) this.r.getValue();
        LivePhotoDraftModel livePhotoModel = LJJJJ().getLivePhotoModel();
        if (livePhotoModel != null) {
            mode = livePhotoModel.getMode();
        }
        Integer num2 = (Integer) map2.get(Integer.valueOf(mode));
        if (num2 == null) {
            return R.string.__res_0x7f1152c8;
        }
        return num2.intValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        boolean z;
        boolean z2;
        boolean z3;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        if (CreationReviewerExtKt.LJIIIIZZ(LJJJJ())) {
            return false;
        }
        if ((!C0TWZ.LIZJ(LJJJJ().getLivePhotoModel()) || C760580Tll.LJIILL(LJJJJI().r5()) || C760580Tll.LJIILIIL(LJJJJI().r5()) || C760580Tll.LJIILJJIL(LJJJJI().r5())) && !CreationReviewerExtKt.c(LJJJJ())) {
            z = false;
        } else {
            z = true;
        }
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (AILivePhotoEditToolbarExperiment.LIZIZ() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LJJJJ())) != null) {
            if (z && aigcLivePhotoInfoLJJIIJ.taskIsUpdate()) {
                z = true;
            } else {
                z = false;
            }
        }
        if (CreationReviewerExtKt.j(LJJJJ()) && CreationReviewerExtKt.LLIFFJFJJ(LJJJJ()) && (InfiniPackDataReviewerExtKt.LJJJJLL(LJJJJI().r5().getData()) || LJJJJI().r5().getData().getMode() == InfiniPackMode.SINGLE_IMAGE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (CreationReviewerExtKt.LLLJ(LJJJJ()) && CreationReviewerExtKt.LLIFFJFJJ(LJJJJ()) && ((InfiniPackDataReviewerExtKt.LJJJJLL(LJJJJI().r5().getData()) || LJJJJI().r5().getData().getMode() == InfiniPackMode.SINGLE_IMAGE) && ((Boolean) EditPageImportLivePhotoFromAlbum.LIZ.getValue()).booleanValue())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InterfaceC764920Tsl interfaceC764920Tsl;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if ((num == null || num.intValue() != 0) && (interfaceC764920Tsl = (InterfaceC764920Tsl) this.p.getValue(this, v[1])) != null) {
            interfaceC764920Tsl.M5(LJJJJI().r5());
        }
    }

    public final void LJJJJIZL(InterfaceC741680SwN interfaceC741680SwN) {
        if ((LJJJJ().getEditorData().getPackData().size() <= 1 && !CreationReviewerExtKt.LLLLLZ(LJJJJ())) || CreationReviewerExtKt.LJIIIIZZ(LJJJJ())) {
            return;
        }
        if (InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwN.getData())) {
            LIZJ(1, true);
            return;
        }
        if (interfaceC741680SwN.getData().getMode() == InfiniPackMode.SINGLE_IMAGE) {
            if (CreationReviewerExtKt.LLIFFJFJJ(LJJJJ())) {
                LIZJ(0, true);
                return;
            } else {
                LJIILLIIL(true);
                return;
            }
        }
        LJIILLIIL(true);
    }

    public InfiniLivePhotoConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13562m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.r = LazyKt__LazyJVMKt.lazy((InfiniLivePhotoConfig$titleResMap$2) new Function0<Map<Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniLivePhotoConfig$titleResMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to(3, Integer.valueOf(R.string.__res_0x7f1152c8)), TuplesKt.to(2, Integer.valueOf(R.string.__res_0x7f1152c7)), TuplesKt.to(1, Integer.valueOf(R.string.__res_0x7f1152c6)));
            }
        });
        this.s = LazyKt__LazyJVMKt.lazy((InfiniLivePhotoConfig$iconResMap$2) new Function0<Map<Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniLivePhotoConfig$iconResMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to(3, Integer.valueOf(R.drawable.__res_0x7f0833a4)), TuplesKt.to(2, Integer.valueOf(R.drawable.__res_0x7f08331b)), TuplesKt.to(1, Integer.valueOf(R.drawable.__res_0x7f0833a5)));
            }
        });
        this.f13563t = new AObjectS155S0100000_17(this, 65);
        this.u = new AObjectS156S0100000_18(this, 21);
    }
}
