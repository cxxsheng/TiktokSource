package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0SHK;
import X.C0SHV;
import X.C711600Rox;
import X.C712140Rpp;
import X.C721120SAh;
import X.C722920SHf;
import X.C722960SHj;
import X.C723060SHt;
import X.InterfaceC723080SHv;
import X.InterfaceC744940T3x;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TransitionViewModel extends BaseEditorViewModel {
    public static final C723060SHt Companion = new C723060SHt();
    public String curApplyTransitionId;
    public final InterfaceC723080SHv editor;
    public boolean hasShow;
    public final MutableLiveData<String> onChooseTransition;
    public String originTransitionName;
    public final MutableLiveData<Integer> panelMinHeight;
    public final Lazy publishEditModel$delegate;
    public final MutableLiveData<Integer> seekBarPositionChangeEvent;
    public final MutableLiveData<Boolean> seekBarVisibilityChangeEvent;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getCurApplyTransitionId() {
        return this.curApplyTransitionId;
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    public final MutableLiveData<String> getOnChooseTransition() {
        return this.onChooseTransition;
    }

    public final String getOriginTransitionName() {
        return this.originTransitionName;
    }

    public final MutableLiveData<Integer> getPanelMinHeight() {
        return this.panelMinHeight;
    }

    public final MutableLiveData<Integer> getSeekBarPositionChangeEvent() {
        return this.seekBarPositionChangeEvent;
    }

    public final MutableLiveData<Boolean> getSeekBarVisibilityChangeEvent() {
        return this.seekBarVisibilityChangeEvent;
    }

    public final long getMinDuration() {
        int i = C0SHV.LIZJ;
        return C0SHV.LIZIZ;
    }

    public final NLETrackSlot getPreNLESlot() {
        return this.editor.LJJIZ();
    }

    private final InterfaceC744940T3x getPublishEditModel() {
        return (InterfaceC744940T3x) this.publishEditModel$delegate.getValue();
    }

    public final NLESegmentTransition getCurSlotTransition() {
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        if (nLETrackSlotLJJIZ != null) {
            return nLETrackSlotLJJIZ.LJJJLL();
        }
        return null;
    }

    public final long getMaxDuration() {
        int i = C0SHV.LIZJ;
        return C0SHK.LIZ(this.editor.LJJIZ(), this.editor.LIZLLL());
    }

    public final String getSaveTab() {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        String extra;
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        if (nLETrackSlotLJJIZ == null || (nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL()) == null || (extra = nLESegmentTransitionLJJJLL.getExtra("transition_tab")) == null) {
            return "";
        }
        return extra;
    }

    public final boolean hasTransition() {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        int i = C0SHV.LIZJ;
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        if (nLETrackSlotLJJIZ != null && (nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL()) != null) {
            nLESegmentTransitionLJJJLL.LIZLLL();
            return true;
        }
        return false;
    }

    public final long getDefaultDuration() {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        int i = C0SHV.LIZJ;
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        NLETrackSlot nLETrackSlotLIZLLL = this.editor.LIZLLL();
        if (nLETrackSlotLJJIZ != null && (nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL()) != null) {
            return nLESegmentTransitionLJJJLL.LIZLLL();
        }
        long jLIZ = C0SHK.LIZ(nLETrackSlotLJJIZ, nLETrackSlotLIZLLL);
        long j = C0SHV.LIZ;
        if (jLIZ >= j) {
            return j;
        }
        return C0SHK.LIZ(nLETrackSlotLJJIZ, nLETrackSlotLIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getSaveIndex() {
        /*
            r6 = this;
            int r0 = X.C0SHV.LIZJ
            X.0SHv r0 = r6.editor
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r3 = r0.LJJIZ()
            java.lang.String r2 = "transition_position"
            if (r3 == 0) goto L1d
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r3.LJJJLL()
            if (r0 == 0) goto L1d
            boolean r1 = r0.hasExtra(r2)
            r0 = 1
            if (r1 != r0) goto L1d
        L19:
            r5 = -1
            if (r0 == 0) goto L61
            goto L1f
        L1d:
            r0 = 0
            goto L19
        L1f:
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r3.LJJJLL()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getExtra(r2)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L3d
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L3d
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L3f
        L35:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L3f
            goto L52
        L3d:
            r0 = -1
            goto L35
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.s.u.a.ed.co.NLESupportUtils$Companion"
            java.lang.String r2 = "getLastTransitionPosition"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L52:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L59
            r1 = 0
        L59:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L61
            int r5 = r1.intValue()
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionViewModel.getSaveIndex():int");
    }

    public final void applyToAll() {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        C722960SHj c722960SHj;
        String strLJ;
        NLETrackType nLETrackTypeLJIILJJIL;
        long jLIZLLL;
        int i;
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        String extra = null;
        if (nLETrackSlotLJJIZ != null) {
            nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL();
        } else {
            nLESegmentTransitionLJJJLL = null;
        }
        int saveIndex = 0;
        if (nLESegmentTransitionLJJJLL == null) {
            c722960SHj = new C722960SHj("", "", (String) null, 0L, false, 0, 96);
        } else {
            String extra2 = nLESegmentTransitionLJJJLL.getExtra("transition_tab");
            String str = "";
            if (extra2 == null) {
                extra2 = "";
            }
            String extra3 = nLESegmentTransitionLJJJLL.getExtra("transition_name");
            saveIndex = getSaveIndex();
            NLEResourceNode nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL.LIZIZ();
            if (nLEResourceNodeLIZIZ != null && (strLJ = nLEResourceNodeLIZIZ.LJ()) != null) {
                str = strLJ;
            }
            c722960SHj = new C722960SHj(extra2, str, extra3, nLESegmentTransitionLJJJLL.LIZLLL(), nLESegmentTransitionLJJJLL.LIZJ(), saveIndex, 32);
        }
        this.editor.LJIILJJIL(c722960SHj, CommitLevel.COMMIT);
        C721120SAh.LIZLLL(C722920SHf.LJIIJ(getNleEditorContext()));
        C721120SAh.LJFF(C722920SHf.LJIIJ(getNleEditorContext()));
        C722920SHf.LJ(getNleEditorContext());
        NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null) {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(selectedTrack);
        } else {
            nLETrackTypeLJIILJJIL = null;
        }
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        if (nLESegmentTransitionLJJJLL != null) {
            jLIZLLL = nLESegmentTransitionLJJJLL.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        float millis = timeUnit.toMillis(jLIZLLL) / 1000.0f;
        NLETrackSlot nLETrackSlotLJJIZ2 = this.editor.LJJIZ();
        if (nLETrackSlotLJJIZ2 != null) {
            extra = nLETrackSlotLJJIZ2.getExtra("slot_extra_transition_effect_id");
        }
        InterfaceC744940T3x publishEditModel = getPublishEditModel();
        if (publishEditModel != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(getNleEditorContext());
            mapLIZ.put("apply_type", "transfer_effect");
            mapLIZ.put("transfer_effect_duration", String.valueOf(((float) Math.floor(millis * r7)) / 10));
            if (saveIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            mapLIZ.put("is_none", String.valueOf(i));
            if (nLETrackTypeLJIILJJIL != null) {
                mapLIZ.put("material_cnt", String.valueOf(C712140Rpp.LIZ(C722920SHf.LJIIJ(getNleEditorContext()), nLETrackTypeLJIILJJIL)));
            }
            if (extra != null) {
                mapLIZ.put("transfer_effect_id", extra);
            }
            AdvancedEditMobHelperKt.LIZLLL(publishEditModel, mapLIZ);
        }
    }

    public final void setHasShow(boolean z) {
        this.hasShow = z;
    }

    public final void setOriginTransitionName(String str) {
        this.originTransitionName = str;
    }

    public final void setCurApplyTransitionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curApplyTransitionId = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.editor = getNleEditorContext().getEditor();
        this.publishEditModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 52));
        this.panelMinHeight = new MutableLiveData<>();
        this.seekBarVisibilityChangeEvent = new MutableLiveData<>();
        this.seekBarPositionChangeEvent = new MutableLiveData<>();
        this.onChooseTransition = new MutableLiveData<>();
        this.curApplyTransitionId = "";
    }

    public final void updateTransition(long j, int i) {
        this.editor.LJJJJLL(j, CommitLevel.COMMIT);
        C721120SAh.LIZLLL(C722920SHf.LJIIJ(getNleEditorContext()));
        C721120SAh.LJFF(C722920SHf.LJIIJ(getNleEditorContext()));
        C722920SHf.LJ(getNleEditorContext());
        if (i == 1) {
            this.editor.LJI(j);
        }
    }

    public final void setTransition(String tabName, int i, String transition, long j, boolean z, String resourceId, String name) {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLEResourceNode nLEResourceNodeLIZIZ;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(transition, "transition");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(name, "name");
        NLETrackSlot nLETrackSlotLJJIZ = this.editor.LJJIZ();
        String strLJ = null;
        if (nLETrackSlotLJJIZ != null) {
            nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL();
            if (nLESegmentTransitionLJJJLL != null && (nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL.LIZIZ()) != null) {
                strLJ = nLEResourceNodeLIZIZ.LJ();
            }
        } else {
            nLESegmentTransitionLJJJLL = null;
        }
        if (Intrinsics.areEqual(strLJ, transition) && nLESegmentTransitionLJJJLL.LIZLLL() == j) {
            this.editor.LJI(j);
            return;
        }
        this.editor.LJJJJJL(new C722960SHj(tabName, i, transition, j, z, resourceId, name), CommitLevel.COMMIT);
        C721120SAh.LIZLLL(C722920SHf.LJIIJ(getNleEditorContext()));
        C721120SAh.LJFF(C722920SHf.LJIIJ(getNleEditorContext()));
        C722920SHf.LJ(getNleEditorContext());
        this.editor.LJI(j);
    }
}
