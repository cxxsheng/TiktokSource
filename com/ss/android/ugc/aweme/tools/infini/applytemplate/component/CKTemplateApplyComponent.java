package com.ss.android.ugc.aweme.tools.infini.applytemplate.component;

import X.C0GNE;
import X.C0SHF;
import X.C0U6B;
import X.C0U72;
import X.C0U7G;
import X.C0U7K;
import X.C0U7M;
import X.C1879080ytD;
import X.C425070Ges;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C771070U6k;
import X.C771410U7s;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731710SgI;
import X.InterfaceC732680Shr;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771450U7w;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.tools.infini.renderinfo.InfiniRenderInfoComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CKTemplateApplyComponent extends LogicComponent<C0U7G> implements C0U7G, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13176t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13177m;
    public final Lazy n;
    public final C694510R5y<Triple<InterfaceC741680SwN, String, Long>> o;
    public final Lazy p;
    public final Lazy q;
    public final MutableLiveData<C0U6B> r;
    public final CKTemplateApplyComponent s;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "CKTemplateApplyComponent";
    }

    @Override // X.C0U7G
    public final MutableLiveData SA0() {
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.s;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U7G
    public final C694510R5y pN0() {
        return this.o;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, f13176t[0]);
    }

    @Override // X.C0U7G
    public final MutableLiveData<CKGenericTemplateModel> qI() {
        return (MutableLiveData) this.q.getValue();
    }

    public final InterfaceC732680Shr s0() {
        return (InterfaceC732680Shr) this.f13177m.getValue(this, f13176t[12]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, f13176t[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLIZLLL;
        super.onDestroy();
        ((C0U72) this.n.getValue()).Ye();
        C0U7M.LIZ();
        C1879080ytD.LIZ = null;
        ((LinkedHashMap) C425070Ges.LIZ).clear();
        C425070Ges.LIZIZ.clear();
        C425070Ges.LIZJ.clear();
        C425070Ges.LIZLLL.clear();
        AigcTemplateCacheManager.LIZ().clear();
        NoteMobUtils.LIZ.LIZ();
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = t0().r5().LJIL();
        if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
            iNLEPlayerLIZLLL.L0((INLEListenerCommon) this.p.getValue());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CKTemplateApplyComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "renderInfoApi", "getRenderInfoApi()Lcom/ss/android/ugc/aweme/tools/infini/renderinfo/InfiniRenderInfoComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "pixTemplateApi", "getPixTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/pixel/PixTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "infiniPixelTemplateApi", "getInfiniPixelTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(CKTemplateApplyComponent.class, "fusionRenderBorderApi", "getFusionRenderBorderApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/FusionRenderBorderApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        f13176t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyComponent.onCreate():void");
    }

    @Override // X.C0U7G
    public final NPPreprocessParams Db(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return ((C0U72) this.n.getValue()).Db(uuid);
    }

    @Override // X.C0U7G
    public final void G8(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((C0U72) this.n.getValue()).G8(config);
    }

    @Override // X.C0U7G
    public final void Xe(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((C0U72) this.n.getValue()).Xe(config);
    }

    @Override // X.C0U7G
    public final void l3(List<? extends InterfaceC771450U7w> handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        ((C0U72) this.n.getValue()).l3(handlers);
    }

    public CKTemplateApplyComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, InfiniRenderInfoComponent.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.f = C680170QfM.LIZIZ(diContainer, PixTemplateApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13177m = C680170QfM.LIZIZ(diContainer, InterfaceC732680Shr.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 413));
        new C694510R5y();
        new C694510R5y();
        this.o = new C694510R5y<>();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 414));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(519));
        this.r = new MutableLiveData<>();
        this.s = this;
    }
}
