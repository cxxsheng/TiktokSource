package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import X.C0K3O;
import X.C1376410loS;
import X.C1376420loT;
import X.C1G59;
import X.C2268221DjV;
import X.C438850H2q;
import X.C680150QfK;
import X.C680170QfM;
import X.C765390TtW;
import X.C768150Txy;
import X.C768790Tz0;
import X.C768830Tz4;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC768140Txx;
import android.app.Application;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public final class AiEnhanceDataComponent extends LogicComponent<InterfaceC768140Txx> implements InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC768140Txx {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AiEnhanceDataComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, e[1]);
    }

    public final AIEnhanceDataManager s0() {
        return (AIEnhanceDataManager) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiEnhanceDataComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AiEnhanceDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.b.getValue(this, e[0])).Yh().observe(this, new C0K3O(new ALambdaS896S0100000_12(this, 1048)));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(LifecycleOwnerKt.getLifecycleScope(this), null, 1, null);
        AIEnhanceDataManager aIEnhanceDataManagerS0 = s0();
        CompositeDisposable compositeDisposable = aIEnhanceDataManagerS0.LJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ((HashMap) aIEnhanceDataManagerS0.LIZJ.getValue()).clear();
        aIEnhanceDataManagerS0.LJI().clear();
        CoroutineScopeKt.cancel$default(aIEnhanceDataManagerS0.LIZ, null, 1, null);
        aIEnhanceDataManagerS0.LJII().clear();
        aIEnhanceDataManagerS0.LJIIIIZZ().clear();
        ((Map) aIEnhanceDataManagerS0.LIZIZ.getValue()).clear();
        ((LinkedHashMap) aIEnhanceDataManagerS0.LJFF).clear();
        ((LinkedHashMap) aIEnhanceDataManagerS0.LJI).clear();
    }

    @Override // X.InterfaceC768140Txx
    public final AigcEnhanceAlgorithmModel Th0(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return s0().LJFF(filePath);
    }

    public AiEnhanceDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 405));
    }

    @Override // X.InterfaceC768140Txx
    public final AIEnhanceApplyResourceModel ak1(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModelLJFF = s0().LJFF(filePath);
        if (aigcEnhanceAlgorithmModelLJFF == null) {
            return null;
        }
        AIEnhanceDataManager aIEnhanceDataManagerS0 = s0();
        aIEnhanceDataManagerS0.getClass();
        List list = (List) ((LinkedHashMap) aIEnhanceDataManagerS0.LJI).get(filePath);
        if (list == null) {
            return null;
        }
        AIEnhanceDataManager aIEnhanceDataManagerS02 = s0();
        aIEnhanceDataManagerS02.getClass();
        return new AIEnhanceApplyResourceModel(aigcEnhanceAlgorithmModelLJFF, list, (String) ((LinkedHashMap) aIEnhanceDataManagerS02.LJFF).get(filePath));
    }

    @Override // X.InterfaceC768140Txx
    public final boolean UX(String filePath) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModelLJFF = s0().LJFF(filePath);
        AIEnhanceDataManager aIEnhanceDataManagerS0 = s0();
        aIEnhanceDataManagerS0.getClass();
        List list = (List) ((LinkedHashMap) aIEnhanceDataManagerS0.LJI).get(filePath);
        AIEnhanceDataManager aIEnhanceDataManagerS02 = s0();
        aIEnhanceDataManagerS02.getClass();
        String str = (String) ((LinkedHashMap) aIEnhanceDataManagerS02.LJFF).get(filePath);
        if (aigcEnhanceAlgorithmModelLJFF == null || list == null) {
            return false;
        }
        if (!list.isEmpty() && aigcEnhanceAlgorithmModelLJFF.getEffectIds().size() == list.size()) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!FileUtils.LIZJ(((Effect) it.next()).getUnzipPath())) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
        } else {
            z = false;
            break;
        }
        boolean zNeedAip = aigcEnhanceAlgorithmModelLJFF.needAip();
        if (zNeedAip && str != null && str.length() != 0 && FileUtils.LIZJ(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && (!zNeedAip || z2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAllResourceReady] result: ");
        sb.append(z3);
        sb.append(", isEffectValid: ");
        sb.append(z);
        sb.append(", needAip: ");
        sb.append(zNeedAip);
        sb.append(", isAipValid: ");
        sb.append(z2);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
        if (!z3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC768140Txx
    public final void HW0(C768150Txy input, AiEnhanceApplyComponent$requestAipInternal$1 aiEnhanceApplyComponent$requestAipInternal$1) {
        Intrinsics.checkNotNullParameter(input, "input");
        String filePath = input.LIZIZ;
        String str = input.LIZ;
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModelLJFF = s0().LJFF(filePath);
        AIEnhanceDataManager aIEnhanceDataManagerS0 = s0();
        aIEnhanceDataManagerS0.getClass();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        List<? extends Effect> list = (List) ((LinkedHashMap) aIEnhanceDataManagerS0.LJI).get(filePath);
        AIEnhanceDataManager aIEnhanceDataManagerS02 = s0();
        aIEnhanceDataManagerS02.getClass();
        String str2 = (String) ((LinkedHashMap) aIEnhanceDataManagerS02.LJFF).get(filePath);
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAIEnhance] featureCache: ");
        sb.append(aigcEnhanceAlgorithmModelLJFF);
        sb.append(", effectCache: ");
        sb.append(list);
        sb.append(", aipCache: ");
        sb.append(str2);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
        if (UX(filePath)) {
            Intrinsics.checkNotNull(aigcEnhanceAlgorithmModelLJFF);
            aiEnhanceApplyComponent$requestAipInternal$1.LIZ(aigcEnhanceAlgorithmModelLJFF.getFeatureTags());
            Intrinsics.checkNotNull(list);
            aiEnhanceApplyComponent$requestAipInternal$1.LIZIZ(list);
            C1G59.LJIILIIL(c765390TtW, "[requestAIEnhance] hit Cache!!!");
            Intrinsics.checkNotNull(aigcEnhanceAlgorithmModelLJFF);
            AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModelCopy = aigcEnhanceAlgorithmModelLJFF.copy(true, aigcEnhanceAlgorithmModelLJFF.featureInfo, aigcEnhanceAlgorithmModelLJFF.filePath, aigcEnhanceAlgorithmModelLJFF.effectIds, aigcEnhanceAlgorithmModelLJFF.aipModel);
            Intrinsics.checkNotNull(list);
            aiEnhanceApplyComponent$requestAipInternal$1.onSuccess(new AIEnhanceApplyResourceModel(aigcEnhanceAlgorithmModelCopy, list, str2), filePath);
            return;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        if (!C438850H2q.LIZ(applicationLIZIZ)) {
            aiEnhanceApplyComponent$requestAipInternal$1.LIZJ(filePath, "当前网络不可用", "network not available");
            return;
        }
        if (aigcEnhanceAlgorithmModelLJFF != null) {
            aiEnhanceApplyComponent$requestAipInternal$1.LIZ(aigcEnhanceAlgorithmModelLJFF.getFeatureTags());
            C1G59.LJIILIIL(c765390TtW, "[requestAIEnhance] addResourceTask");
            s0().LIZIZ(new C1376410loS(str, filePath, aigcEnhanceAlgorithmModelLJFF.copy(true, aigcEnhanceAlgorithmModelLJFF.featureInfo, aigcEnhanceAlgorithmModelLJFF.filePath, aigcEnhanceAlgorithmModelLJFF.effectIds, aigcEnhanceAlgorithmModelLJFF.aipModel), input.LIZJ), new C768830Tz4(aiEnhanceApplyComponent$requestAipInternal$1));
        } else {
            C1G59.LJIILIIL(c765390TtW, "[requestAIEnhance] addFeatureAndResourceTask");
            s0().LIZ(new C1376420loT(str, (List) CollectionsKt__CollectionsKt.arrayListOf(filePath), (HashMap) input.LIZJ, false, 24), new C768790Tz0(aiEnhanceApplyComponent$requestAipInternal$1, this, str, filePath, input));
        }
    }
}
