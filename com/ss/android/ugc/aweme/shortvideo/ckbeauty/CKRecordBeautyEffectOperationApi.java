package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C0RFF;
import X.C700870RUk;
import X.C700880RUl;
import X.InterfaceC1373870lkM;
import X.InterfaceC1773750w9K;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.api.ComposeProcessType;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfig;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfigModel;
import com.ss.android.ugc.aweme.property.RecordPageAddStyleBeauty;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class CKRecordBeautyEffectOperationApi implements InterfaceC1373870lkM {
    public final IEffectController LIZ;
    public final Function0<Boolean> LIZIZ;
    public final int LIZJ;
    public C0RFF LIZLLL;

    @Override // X.InterfaceC1373870lkM
    public final void LJII() {
    }

    @Override // X.InterfaceC1373870lkM
    public final void LIZ() {
        this.LIZ.enableComposerMode(true);
    }

    @Override // X.InterfaceC1373870lkM
    public final void LIZLLL(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        C0RFF c0rff = this.LIZLLL;
        if (c0rff != null) {
            c0rff.LIZ(nodeCKBeauties, ComposeProcessType.ADD);
        }
        this.LIZ.batchAddNodes(C700870RUk.LIZ(nodeCKBeauties), this.LIZJ);
    }

    @Override // X.InterfaceC1373870lkM
    public final void LIZJ(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        C0RFF c0rff = this.LIZLLL;
        if (c0rff != null) {
            c0rff.LIZ(nodeCKBeauties, ComposeProcessType.REMOVE);
        }
        try {
            this.LIZ.batchRemoveNodes(C700870RUk.LIZ(nodeCKBeauties), this.LIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ckb1.ckr1", "remcom6nod1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ckBeauty removeComposerNodes crash, ");
            sb.append(e.getMessage());
            sb.append(' ');
            CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1373870lkM
    public final Map<String, Boolean> LJ(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!this.LIZIZ.invoke().booleanValue()) {
            Iterator<T> it = nodeCKBeauties.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(((C700880RUl) it.next()).LIZJ, Boolean.FALSE);
            }
            return linkedHashMap;
        }
        for (C700880RUl c700880RUl : nodeCKBeauties) {
            String str = c700880RUl.LIZJ;
            int[] iArrCheckComposerNodeExclusion = this.LIZ.checkComposerNodeExclusion(c700880RUl.LIZ, c700880RUl.LJ);
            boolean z = false;
            if (iArrCheckComposerNodeExclusion.length == 2 && iArrCheckComposerNodeExclusion[0] == 0 && iArrCheckComposerNodeExclusion[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                z = true;
            }
            linkedHashMap.put(str, Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJI(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        C0RFF c0rff = this.LIZLLL;
        if (c0rff != null) {
            c0rff.LIZ(nodeCKBeauties, ComposeProcessType.UPDATE);
        }
        if (RecordPageAddStyleBeauty.LIZ()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (C700880RUl c700880RUl : nodeCKBeauties) {
                Float f = c700880RUl.LJFF;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    arrayList.add(c700880RUl.LIZ);
                    arrayList2.add(c700880RUl.LJ);
                    arrayList3.add(Float.valueOf(fFloatValue));
                }
            }
            this.LIZ.updateMultiComposerNodes(arrayList.size(), (String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]), CollectionsKt___CollectionsKt.toFloatArray(arrayList3));
            return;
        }
        for (C700880RUl c700880RUl2 : nodeCKBeauties) {
            Float f2 = c700880RUl2.LJFF;
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                InterfaceC1773750w9K interfaceC1773750w9KBeginComposerTransition = this.LIZ.beginComposerTransition();
                interfaceC1773750w9KBeginComposerTransition.LIZIZ(fFloatValue2, 10000, c700880RUl2.LIZ, c700880RUl2.LJ);
                interfaceC1773750w9KBeginComposerTransition.commit();
            }
        }
    }

    public CKRecordBeautyEffectOperationApi(IEffectController effectController, Function0<Boolean> needCheckExclusion) {
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(needCheckExclusion, "needCheckExclusion");
        this.LIZ = effectController;
        this.LIZIZ = needCheckExclusion;
        this.LIZJ = 10000;
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJIIIIZZ(List<C700880RUl> oldNodeCKBeauties, List<C700880RUl> newNodeCKBeauties) {
        Intrinsics.checkNotNullParameter(oldNodeCKBeauties, "oldNodeCKBeauties");
        Intrinsics.checkNotNullParameter(newNodeCKBeauties, "newNodeCKBeauties");
        C0RFF c0rff = this.LIZLLL;
        if (c0rff != null) {
            c0rff.LIZ(oldNodeCKBeauties, ComposeProcessType.REPLACE_OLD);
        }
        C0RFF c0rff2 = this.LIZLLL;
        if (c0rff2 != null) {
            c0rff2.LIZ(newNodeCKBeauties, ComposeProcessType.REPLACE_NEW);
        }
        this.LIZ.replaceNodes(C700870RUk.LIZ(oldNodeCKBeauties), C700870RUk.LIZ(newNodeCKBeauties), this.LIZJ);
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJFF(List<C700880RUl> nodeCKBeauties, boolean z) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        C0RFF c0rff = this.LIZLLL;
        if (c0rff != null) {
            c0rff.LIZ(nodeCKBeauties, ComposeProcessType.SET);
        }
        List<ComposerInfo> listLIZ = C700870RUk.LIZ(nodeCKBeauties);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_beauty_first_frame", new ALambdaS21S0000100_16(System.currentTimeMillis(), 4));
        CKBeautyLog.LIZ("PreFetchBeautyData-Step setComposerNodes");
        if (z) {
            BeautyMemoryPreloadConfigModel beautyMemoryPreloadConfigModel = BeautyMemoryPreloadConfig.LIZ;
            if (System.currentTimeMillis() - BeautyMemoryPreloadConfig.LIZJ >= ((BeautyMemoryPreloadConfigModel) BeautyMemoryPreloadConfig.LIZIZ.getValue()).getPreloadMiniGap()) {
                BeautyMemoryPreloadConfig.LIZJ = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                if (!nodeCKBeauties.isEmpty()) {
                    for (C700880RUl c700880RUl : nodeCKBeauties) {
                        VEPreloadNodeParam vEPreloadNodeParam = new VEPreloadNodeParam();
                        vEPreloadNodeParam.LIZJ = 2L;
                        vEPreloadNodeParam.LJ = c700880RUl.LIZ;
                        if (!StringsKt__StringsKt.isBlank(c700880RUl.LJ)) {
                            vEPreloadNodeParam.LJFF = c700880RUl.LJ;
                        }
                        arrayList.add(vEPreloadNodeParam);
                    }
                }
                IEffectController iEffectController = this.LIZ;
                VEPreloadContext vEPreloadContext = new VEPreloadContext();
                vEPreloadContext.LIZ = UserPublishActiveness.INVALID_VALUE;
                vEPreloadContext.LIZIZ = UserPublishActiveness.INVALID_VALUE;
                vEPreloadContext.LIZJ = 1;
                iEffectController.updateMemoryPreloadEffects(arrayList, vEPreloadContext);
            }
        }
        this.LIZ.setNodesByType(listLIZ, this.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    @Override // X.InterfaceC1373870lkM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<X.C700880RUl> r11, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.Boolean>> r12) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyEffectOperationApi.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
