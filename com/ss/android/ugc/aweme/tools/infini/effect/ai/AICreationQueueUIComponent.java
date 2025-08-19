package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C06TN;
import X.C0GOD;
import X.C0SH7;
import X.C1776250wDM;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418200GLf;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AICreationQueueUIComponent extends LogicComponent<InterfaceC418200GLf> implements InterfaceC680210QfQ, InterfaceC418200GLf, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final AICreationQueueUIComponent e;
    public AICreationQueueDialog f;
    public Long g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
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

    @Override // X.InterfaceC418200GLf
    public final Long kY() {
        return this.g;
    }

    @Override // X.InterfaceC418200GLf
    public final boolean RH() {
        AICreationQueueDialog aICreationQueueDialog = this.f;
        if (aICreationQueueDialog != null) {
            return aICreationQueueDialog.isShowing();
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, i[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C06TN.LIZ(this.f);
        this.f = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (EnableEditKitAudio.LIZ() && this.a.LIZLLL(AudioPlayComponent.class)) {
            whenReadyOrThrowInternal(this.a, AudioPlayComponent.class, new ALambdaS893S0100000_9(this, 793));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationQueueUIComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationQueueUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationQueueUIComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC418200GLf
    public final void J51(long j) {
        this.g = Long.valueOf(j);
    }

    public AICreationQueueUIComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.e = this;
        this.h = "AICreationQueueUIComponent";
    }

    @Override // X.InterfaceC418200GLf
    public final void ib1(QueueState state, Object obj) {
        Intrinsics.checkNotNullParameter(state, "state");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setQueueState ");
        sb.append(state);
        sb.append(':');
        sb.append(obj);
        C1G59.LJII(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
        AICreationQueueDialog aICreationQueueDialog = this.f;
        if (aICreationQueueDialog != null) {
            aICreationQueueDialog.setQueueState(state, obj, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013c A[PHI: r8
      0x013c: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:59:0x0138, B:13:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0141 A[PHI: r8 r9
      0x0141: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:62:0x013d, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v5 java.lang.String) binds: [B:62:0x013d, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0146 A[PHI: r8 r9 r10
      0x0146: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:65:0x0142, B:19:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:65:0x0142, B:19:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:65:0x0142, B:19:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC418200GLf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ub0(final java.lang.String r30, com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState r31) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueUIComponent.ub0(java.lang.String, com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState):void");
    }
}
