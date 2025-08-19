package com.ss.android.ugc.aweme.tools.infini.effect.adapt;

import X.C0UCH;
import X.C0UCM;
import X.C1098190eZi;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC761440Tn9;
import X.InterfaceC771110U6o;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.ApplyMusicEffectSaveDraftBugfix;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS16S1110000_18;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class EffectApplyFeatureAdaptComponent extends LogicComponent<InterfaceC771110U6o> implements InterfaceC771110U6o, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final EffectApplyFeatureAdaptComponent f;
    public final C680150QfK g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final C0UCH s0() {
        return (C0UCH) this.d.getValue(this, i[2]);
    }

    public final C0UCM t0() {
        return (C0UCM) this.c.getValue(this, i[1]);
    }

    @Override // X.InterfaceC771110U6o
    public final void J00() {
        if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt()) {
            if (this.a.LIZLLL(C0UCM.class)) {
                whenReadyOrThrowInternal(this.a, C0UCM.class, new ALambdaS88S0110000_18(this, true, 16));
            }
        } else {
            C0UCM c0ucmT0 = t0();
            if (c0ucmT0 == null) {
                return;
            }
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.CROP, true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EffectApplyFeatureAdaptComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EffectApplyFeatureAdaptComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EffectApplyFeatureAdaptComponent.class, "thumbsApi", "getThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EffectApplyFeatureAdaptComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EffectApplyFeatureAdaptComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean zLJZL;
        super.onCreate();
        if (((Boolean) ApplyMusicEffectSaveDraftBugfix.LIZ.getValue()).booleanValue()) {
            zLJZL = CreationReviewerExtKt.LJZI((CreationData) this.g.getValue(this, i[4]));
        } else {
            zLJZL = CreationReviewerExtKt.LJZL((CreationData) this.g.getValue(this, i[4]));
        }
        if (zLJZL || CreationReviewerExtKt.LLIILII((CreationData) this.g.getValue(this, i[4]))) {
            hI(this.h, false);
        }
        if (this.a.LIZLLL(InterfaceC761440Tn9.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC761440Tn9.class, new ALambdaS902S0100000_18(this, 546));
        }
    }

    public EffectApplyFeatureAdaptComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.f = this;
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = "EffectApplyFeatureAdaptComponent";
    }

    @Override // X.InterfaceC771110U6o
    public final void hI(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        Iu0(from, z);
        if (EditorPerfOptSwitch.LIZ().getEditThumbnailComponentLazyLoadOpt()) {
            if (this.a.LIZLLL(C0UCH.class)) {
                whenReadyOrThrowInternal(this.a, C0UCH.class, new ALambdaS16S1110000_18(this, z, from, 5));
                return;
            }
            return;
        }
        C0UCH c0uchS0 = s0();
        if (c0uchS0 != null) {
            c0uchS0.qs0(from, z);
        }
        C0UCH c0uchS02 = s0();
        if (c0uchS02 == null) {
            return;
        }
        c0uchS02.Qg1(false);
    }

    @Override // X.InterfaceC771110U6o
    public final void Iu0(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFeatureSupport support: ");
        sb.append(z);
        sb.append(" from: ");
        sb.append(from);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        boolean z2 = !z;
        if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt()) {
            if (this.a.LIZLLL(C0UCM.class)) {
                whenReadyOrThrowInternal(this.a, C0UCM.class, new ALambdaS88S0110000_18(this, z2, 17));
            }
        } else {
            C0UCM c0ucmT0 = t0();
            if (c0ucmT0 != null) {
                c0ucmT0.jI(OptimizeEditToolbarLocalPosition.UNIFY_EDITOR, z2);
                c0ucmT0.jI(OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED, z2);
                c0ucmT0.jI(OptimizeEditToolbarLocalPosition.TAG_STICKER, z2);
                c0ucmT0.jI(OptimizeEditToolbarLocalPosition.TRIM, z2);
            }
        }
        if (z2 && this.a.LIZLLL(InterfaceC730710Seg.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC730710Seg.class, new ALambdaS901S0100000_17(this, 457));
        }
    }
}
