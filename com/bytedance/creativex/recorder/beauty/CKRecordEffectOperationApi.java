package com.bytedance.creativex.recorder.beauty;

import O.O;
import X.C700860RUj;
import X.C700880RUl;
import X.InterfaceC1373870lkM;
import X.InterfaceC1773750w9K;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyExclusiveFlag;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CKRecordEffectOperationApi implements InterfaceC1373870lkM {
    public final IEffectController LIZ;
    public final Function0<Boolean> LIZIZ;
    public final int LIZJ;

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
        this.LIZ.batchAddNodes(C700860RUj.LIZ(nodeCKBeauties), this.LIZJ);
    }

    @Override // X.InterfaceC1373870lkM
    public final void LIZJ(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        try {
            this.LIZ.batchRemoveNodes(C700860RUj.LIZ(nodeCKBeauties), this.LIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.rec1.bea.ckr2", "remcom6nod1", "java/lang/Exception", ProfileManager.VERSION);
            BeautyLog.LIZ.e(O.C(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.getMessage()));
        }
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJI(List<C700880RUl> nodeCKBeauties) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        for (C700880RUl c700880RUl : nodeCKBeauties) {
            Float f = c700880RUl.LJFF;
            if (f != null) {
                float fFloatValue = f.floatValue();
                InterfaceC1773750w9K interfaceC1773750w9KBeginComposerTransition = this.LIZ.beginComposerTransition();
                interfaceC1773750w9KBeginComposerTransition.LIZIZ(fFloatValue, 10000, c700880RUl.LIZ, c700880RUl.LJ);
                interfaceC1773750w9KBeginComposerTransition.commit();
            }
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

    public CKRecordEffectOperationApi(IEffectController effectController, Function0<Boolean> needCheckExclusion) {
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(needCheckExclusion, "needCheckExclusion");
        this.LIZ = effectController;
        this.LIZIZ = needCheckExclusion;
        this.LIZJ = 10000;
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJFF(List<C700880RUl> nodeCKBeauties, boolean z) {
        Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
        this.LIZ.setNodesByType(C700860RUj.LIZ(nodeCKBeauties), this.LIZJ);
    }

    @Override // X.InterfaceC1373870lkM
    public final void LJIIIIZZ(List<C700880RUl> oldNodeCKBeauties, List<C700880RUl> newNodeCKBeauties) {
        Intrinsics.checkNotNullParameter(oldNodeCKBeauties, "oldNodeCKBeauties");
        Intrinsics.checkNotNullParameter(newNodeCKBeauties, "newNodeCKBeauties");
        this.LIZ.replaceNodes(C700860RUj.LIZ(oldNodeCKBeauties), C700860RUj.LIZ(newNodeCKBeauties), this.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    @Override // X.InterfaceC1373870lkM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<X.C700880RUl> r11, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.Boolean>> r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.recorder.beauty.CKRecordEffectOperationApi.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
