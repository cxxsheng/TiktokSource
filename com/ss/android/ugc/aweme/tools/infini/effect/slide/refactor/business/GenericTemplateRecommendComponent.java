package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.C0SHF;
import X.C0UAE;
import X.C0UAH;
import X.C0UB7;
import X.C1098190eZi;
import X.C1875260yn3;
import X.C1875430ynK;
import X.C1875830yny;
import X.C512730Jwy;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C761430Tn8;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC771740U8z;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.property.EditSlideSlipReuseTarotFeature;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateShootReuseSafeFrames;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class GenericTemplateRecommendComponent extends LogicComponent<C0UAE> implements C0UAE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final GenericTemplateRecommendComponent b;
    public final String c;
    public final C694510R5y<Unit> d;
    public final C694510R5y<Pair<Long, MaterialFeatureSource>> e;
    public final C694510R5y<Map<String, List<ILAImageBuffer>>> f;
    public final C694510R5y<C1875430ynK> g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13315m;
    public final Lazy n;
    public final MutableLiveData<Boolean> o;
    public Pair<? extends List<MaterialFeatureBean>, String> p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13316t;

    @Override // X.C0UAE
    public final C694510R5y SV0() {
        return this.d;
    }

    @Override // X.C0UAE
    public final C694510R5y Z9() {
        return this.f;
    }

    @Override // X.C0UAE
    public final C694510R5y e10() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0UAE
    public final C694510R5y xe0() {
        return this.e;
    }

    @Override // X.C0UAE
    public final C1875260yn3 Gy0() {
        return (C1875260yn3) this.s.getValue();
    }

    @Override // X.C0UAE
    public final C1875260yn3 O61() {
        return (C1875260yn3) this.q.getValue();
    }

    @Override // X.C0UAE
    public final C1875260yn3 O81() {
        return (C1875260yn3) this.r.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, u[0]);
    }

    @Override // X.C0UAE
    public final void lU0() {
        ((CountDownTimer) this.f13316t.getValue()).start();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((CountDownTimer) this.f13316t.getValue()).cancel();
    }

    @Override // X.C0UAE
    public final Pair<List<MaterialFeatureBean>, String> qE() {
        Pair pair = this.p;
        if (pair == null) {
            return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), "");
        }
        return pair;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.o.observe(this, new C512730Jwy(new ALambdaS902S0100000_18(this, 573)));
        ((InfiniWindowsPreviewApi) this.i.getValue(this, u[1])).Yh().observe(this, new C512730Jwy(new ALambdaS902S0100000_18(this, 574)));
    }

    public final boolean t0() {
        if (EditSlideSlipReuseTarotFeature.LIZ() && CreationReviewerExtKt.y(getCreationData()) && !getCreationData().fromDraft() && !getCreationData().isFromCrash()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateRecommendComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateRecommendComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateRecommendComponent.class, "framePreProcessApi", "getFramePreProcessApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniGenericTemplatePreProcessFrameApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateRecommendComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateRecommendComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl5);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0UAE
    public final boolean XA(FetchGenericTemplateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C761430Tn8.LIZJ(getCreationData())) {
            return false;
        }
        int i = C0UAH.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                if (i == 4) {
                    if (!GenericTemplateShootReuseSafeFrames.LIZ() || C1875830yny.LJI(getCreationData()) == 1 || !CreationReviewerExtKt.LLZLLIL(getCreationData()) || CreationReviewerExtKt.S(getCreationData())) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return t0();
            }
        } else if (!C0UB7.LIZJ(getCreationData()) || t0()) {
            return false;
        }
        return true;
    }

    public final void s0(Map<String, Object> map) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        MvMobModel mvMobModel;
        if (getCreationData().fromDraft()) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            if (!UnifyAIGCEffectConfig.LJFF(getCreationData())) {
                return;
            }
        }
        InfiniPackData data = ((InfiniWindowsPreviewApi) this.i.getValue(this, u[1])).r5().getData();
        if (data != null && (editPageEffectData = data.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
            List<String> fromSoftMvIds = mvMobModel.getFromSoftMvIds();
            if (fromSoftMvIds != null && !fromSoftMvIds.isEmpty()) {
                map.put("template_ids", fromSoftMvIds);
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try insert templates,fromSoftMvId:");
            sb.append(mvMobModel.getFromSoftMvIds());
            sb.append(",fromSoftMvSource:");
            sb.append(mvMobModel.getFromSoftMvSource());
            sb.append(",scene:slide_bar");
            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        }
    }

    public GenericTemplateRecommendComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "GenericTemplateRecommendComponent";
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = new C694510R5y<>();
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC771740U8z.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.l = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.f13315m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(581));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(790));
        this.o = new MutableLiveData<>(Boolean.FALSE);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 454));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 571));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 455));
        this.f13316t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 572));
    }
}
