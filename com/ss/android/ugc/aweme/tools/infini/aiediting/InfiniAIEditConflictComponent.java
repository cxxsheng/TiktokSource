package com.ss.android.ugc.aweme.tools.infini.aiediting;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760690Tlw;
import X.C760740Tm1;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC761450TnA;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniAIEditConflictComponent extends LogicComponent<InterfaceC761440Tn9> implements InterfaceC761440Tn9, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final String b;
    public final MutableLiveData<Unit> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC761440Tn9
    public final MutableLiveData TO() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAIEditConflictComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAIEditConflictComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAIEditConflictComponent.class, "imageExpandApi", "getImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 447));
        }
        if (this.a.LIZLLL(InterfaceC731710SgI.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC731710SgI.class, new ALambdaS902S0100000_18(this, 448));
        }
    }

    public InfiniAIEditConflictComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "AIEditConflictComponent";
        this.c = new MutableLiveData<>();
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
    }

    public final String t0(InfiniAIEditConflictType infiniAIEditConflictType) {
        if (infiniAIEditConflictType != null) {
            int i = C760690Tlw.LIZ[infiniAIEditConflictType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return "裁剪";
                            }
                            return "";
                        }
                        return "模板";
                    }
                    CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
                    if (AIEnhanceSwitch.LIZIZ(CreationReviewerExtKt.LLLZ((CreationData) this.e.getValue(this, g[1]))).getEnable() && AIEnhanceSwitch.LJ()) {
                        return AIEnhanceSwitch.LIZJ();
                    }
                    return "画质增强";
                }
                return "消除笔";
            }
            return "AI扩图";
        }
        return "";
    }

    @Override // X.InterfaceC761440Tn9
    public final void DT(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LinkedList<InfiniAIEditConflictData> conflictStack = pack.getData().getAiCommonData().getConflictStack();
        if (conflictStack.isEmpty()) {
            return;
        }
        Iterator<InfiniAIEditConflictData> it = conflictStack.iterator();
        while (it.hasNext()) {
            int i = C760690Tlw.LIZ[it.next().getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        pack.getData().setAiEnhanceData(new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null));
                    }
                } else {
                    pack.getData().setEraseData(new InfiniEraseData(false, false, false, false, false, "", "", "", null));
                }
            } else {
                pack.getData().setAiImageExpandData(new AIImageExpandData(0, null, null, null));
                pack.getData().getAiImageExpandData().setStatus(0);
                InterfaceC761450TnA interfaceC761450TnA = (InterfaceC761450TnA) this.f.getValue(this, g[2]);
                MutableLiveData mutableLiveDataE61 = null;
                if (interfaceC761450TnA != null) {
                    mutableLiveDataE61 = interfaceC761450TnA.e61();
                }
                if ((mutableLiveDataE61 instanceof MutableLiveData) && mutableLiveDataE61 != null) {
                    mutableLiveDataE61.setValue(0);
                }
            }
        }
        conflictStack.clear();
        this.c.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC761440Tn9
    public final PushStatus Dr0(InterfaceC741680SwN pack, InfiniAIEditConflictData data) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedList<InfiniAIEditConflictData> conflictStack = pack.getData().getAiCommonData().getConflictStack();
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) CollectionsKt___CollectionsKt.lastOrNull((List) conflictStack);
        InfiniAIEditConflictType type = null;
        if (infiniAIEditConflictData != null) {
            type = infiniAIEditConflictData.getType();
        }
        if (type == data.getType()) {
            if (infiniAIEditConflictData != null) {
                infiniAIEditConflictData.setExtra(data.getExtra());
            }
            return PushStatus.UPDATE;
        }
        Iterator<InfiniAIEditConflictData> it = conflictStack.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InfiniAIEditConflictData next = it.next();
            if (ArraysKt___ArraysKt.contains(C760740Tm1.LIZ, next.getType())) {
                if (next != null) {
                    return PushStatus.FAIL;
                }
            }
        }
        conflictStack.addLast(data);
        this.c.setValue(Unit.INSTANCE);
        return PushStatus.SUCCESS;
    }

    @Override // X.InterfaceC761440Tn9
    public final boolean YH(InterfaceC741680SwN pack, InfiniAIEditConflictType type) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList<InfiniAIEditConflictData> conflictStack = pack.getData().getAiCommonData().getConflictStack();
        if (conflictStack.isEmpty()) {
            return false;
        }
        Iterator<InfiniAIEditConflictData> it = conflictStack.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InfiniAIEditConflictData next = it.next();
            if (ArraysKt___ArraysKt.contains(C760740Tm1.LIZ, next.getType())) {
                if (next != null) {
                    return true;
                }
            }
        }
        if (ArraysKt___ArraysKt.contains(C760740Tm1.LIZIZ, type)) {
            return false;
        }
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) CollectionsKt___CollectionsKt.lastOrNull((List) conflictStack);
        if (infiniAIEditConflictData != null && infiniAIEditConflictData.getType() == type) {
            return false;
        }
        Iterator<InfiniAIEditConflictData> it2 = conflictStack.iterator();
        while (it2.hasNext()) {
            InfiniAIEditConflictData next2 = it2.next();
            if (next2.getType() == type) {
                if (next2 == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC761440Tn9
    public final Pair<Boolean, AIEditConflictExtra> mF0(InterfaceC741680SwN pack, InfiniAIEditConflictType type) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList<InfiniAIEditConflictData> conflictStack = pack.getData().getAiCommonData().getConflictStack();
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) CollectionsKt___CollectionsKt.lastOrNull((List) conflictStack);
        if (infiniAIEditConflictData != null && infiniAIEditConflictData.getType() == type) {
            InfiniAIEditConflictData infiniAIEditConflictDataRemoveLast = conflictStack.removeLast();
            this.c.setValue(Unit.INSTANCE);
            return TuplesKt.to(Boolean.TRUE, infiniAIEditConflictDataRemoveLast.getExtra());
        }
        return TuplesKt.to(Boolean.FALSE, null);
    }

    @Override // X.InterfaceC761440Tn9
    public final String Jx(InterfaceC741680SwN pack, InfiniAIEditConflictType type) {
        InfiniAIEditConflictType type2;
        String name;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList<InfiniAIEditConflictData> conflictStack = pack.getData().getAiCommonData().getConflictStack();
        InfiniAIEditConflictType type3 = null;
        String strT0 = null;
        if (conflictStack.isEmpty()) {
            return null;
        }
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) CollectionsKt___CollectionsKt.lastOrNull((List) conflictStack);
        if (infiniAIEditConflictData != null) {
            type2 = infiniAIEditConflictData.getType();
        } else {
            type2 = null;
        }
        if (type2 == InfiniAIEditConflictType.AI_ERASE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(t0(infiniAIEditConflictData.getType()));
            sb.append("后不可关闭");
            sb.append(t0(type));
            return StringBuilderCache.release(sb);
        }
        if (infiniAIEditConflictData != null) {
            AIEditConflictExtra extra = infiniAIEditConflictData.getExtra();
            if (extra != null && (name = extra.getName()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(name)) {
                AIEditConflictExtra extra2 = infiniAIEditConflictData.getExtra();
                if (extra2 != null) {
                    strT0 = extra2.getName();
                }
            } else {
                type3 = infiniAIEditConflictData.getType();
                strT0 = t0(type3);
            }
        } else {
            strT0 = t0(type3);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("功能");
        sb2.append(t0(type));
        sb2.append("不可用,请先关闭");
        sb2.append(strT0);
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC761440Tn9
    public final void VU0(boolean z, InterfaceC741680SwN pack, InfiniAIEditConflictData data) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            mF0(pack, data.getType());
        } else {
            Dr0(pack, data);
        }
    }
}
