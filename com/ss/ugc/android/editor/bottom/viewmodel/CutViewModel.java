package com.ss.ugc.android.editor.bottom.viewmodel;

import X.C03AC;
import X.C0SHM;
import X.C0SHN;
import X.C0SHR;
import X.C0SKT;
import X.C0SKU;
import X.C0SKW;
import X.C0SLH;
import X.C0SU7;
import X.C408490FtE;
import X.C713120RrP;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC723080SHv;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CutViewModel extends BaseEditorViewModel {
    public static final C0SKU Companion = new C0SKU();
    public final Lazy changeTone$delegate;
    public final MutableLiveData<Boolean> disableApplyAll;
    public final InterfaceC723080SHv editor;
    public final Lazy keyframeCalculate$delegate;
    public final MutableLiveData<Long> seekVideoPositionEvent;
    public final MutableLiveData<NLETrackSlot> slotSelectChangedEvent;
    public final Lazy speed$delegate;
    public final MutableLiveData<C408490FtE> speedUpdate;
    public final MutableLiveData<C0SLH> trackSelectChangedEvent;
    public final Lazy undoRedoListener$delegate;
    public final LiveData<Object> volumeKeyframe;
    public final MutableLiveData<C03AC> volumeUpdate;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MutableLiveData<Boolean> getDisableApplyAll() {
        return this.disableApplyAll;
    }

    public final MutableLiveData<Long> getSeekVideoPositionEvent() {
        return this.seekVideoPositionEvent;
    }

    public final MutableLiveData<NLETrackSlot> getSlotSelectChangedEvent() {
        return this.slotSelectChangedEvent;
    }

    public final MutableLiveData<C408490FtE> getSpeedUpdate() {
        return this.speedUpdate;
    }

    public final MutableLiveData<C0SLH> getTrackSelectChangedEvent() {
        return this.trackSelectChangedEvent;
    }

    public final LiveData<Object> getVolumeKeyframe() {
        return this.volumeKeyframe;
    }

    public final MutableLiveData<C03AC> getVolumeUpdate() {
        return this.volumeUpdate;
    }

    @Override // X.C1566770qlU
    public void onCreate() {
        addUndoRedoListener(getUndoRedoListener());
    }

    public final void refreshVolume() {
        this.editor.LJJI();
    }

    public final void rotate() {
        this.editor.LJII(CommitLevel.DONE);
    }

    private final C0SKW getKeyframeCalculate() {
        return (C0SKW) this.keyframeCalculate$delegate.getValue();
    }

    private final C0SKT getUndoRedoListener() {
        return (C0SKT) this.undoRedoListener$delegate.getValue();
    }

    public final MutableLiveData<Boolean> getChangeTone() {
        return (MutableLiveData) this.changeTone$delegate.getValue();
    }

    public final MutableLiveData<Float> getSpeed() {
        return (MutableLiveData) this.speed$delegate.getValue();
    }

    public final boolean deleteClip() {
        NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null && selectedTrack.LJJLIIIJ()) {
            return this.editor.LJIJJ(CommitLevel.DONE);
        }
        return this.editor.LJIJJ(CommitLevel.DONE);
    }

    public final void deleteLoudnessAudioFilter() {
        NLETrack nLETrackLJJJJI = this.editor.LJJIIJZLJL().LJJJJI("AudioTrackType", "ORIGIN");
        Boolean boolValueOf = null;
        if (nLETrackLJJJJI != null) {
            boolValueOf = Boolean.valueOf(nLETrackLJJJJI.LJJZZI(nLETrackLJJJJI.LJJL(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER())));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C722920SHf.LJ(getNleEditorContext());
        }
    }

    public final float getCurrentVolumeIntensity() {
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot == null) {
            return 0.0f;
        }
        if (getNleEditorContext().getKeyframeEditor().LIZ()) {
            NLESegment nLESegmentLJJLIIIJILLIZJL = selectedTrackSlot.LJJLIIIJILLIZJL();
            if (nLESegmentLJJLIIIJILLIZJL == null) {
                return 0.0f;
            }
            return C721520SBv.LJIIJ(nLESegmentLJJLIIIJILLIZJL);
        }
        NLESegment nLESegmentLJJLIIIJILLIZJL2 = selectedTrackSlot.LJJLIIIJILLIZJL();
        if (nLESegmentLJJLIIIJILLIZJL2 == null) {
            return 0.0f;
        }
        return C721520SBv.LJIIJ(nLESegmentLJJLIIIJILLIZJL2);
    }

    public final boolean splitClip() {
        if (getNleEditorContext().getSelectedTrack() == null) {
            String string = getActivity().getString(R.string.__res_0x7f116837);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C0SU7.LIZJ(string);
            return false;
        }
        return this.editor.LIZJ(CommitLevel.DONE);
    }

    public final void checkAbsSpeedAndTone() {
        float fLJJJZ = this.editor.LJJJZ();
        if (!Intrinsics.areEqual(getSpeed().getValue(), fLJJJZ)) {
            getSpeed().setValue(Float.valueOf(fLJJJZ));
        }
        boolean zLJJJJ = this.editor.LJJJJ();
        if (!Intrinsics.areEqual(getChangeTone().getValue(), Boolean.valueOf(zLJJJJ))) {
            getChangeTone().setValue(Boolean.valueOf(zLJJJJ));
        }
        float fLJJJLL = this.editor.LJJJLL();
        if (!Intrinsics.areEqual(getSpeed().getValue(), fLJJJLL)) {
            getSpeed().setValue(Float.valueOf(fLJJJLL));
        }
        boolean zLJJJJ2 = this.editor.LJJJJ();
        if (!Intrinsics.areEqual(getChangeTone().getValue(), Boolean.valueOf(zLJJJJ2))) {
            getChangeTone().setValue(Boolean.valueOf(zLJJJJ2));
        }
    }

    public final void reversePlay(C0SHR c0shr) {
        this.editor.LJJJJZ(c0shr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.volumeUpdate = C722920SHf.LIZIZ(getNleEditorContext(), "volume_changed_event");
        this.speedUpdate = C722920SHf.LIZIZ(getNleEditorContext(), "speed_changed_event");
        this.slotSelectChangedEvent = C722920SHf.LIZIZ(getNleEditorContext(), "selected_nle_track_slot");
        this.trackSelectChangedEvent = C722920SHf.LIZIZ(getNleEditorContext(), "track_select_change_event");
        this.disableApplyAll = C722920SHf.LIZIZ(getNleEditorContext(), "disable_apply_all");
        this.volumeKeyframe = getNleEditorContext().getKeyframeUpdateEvent();
        this.seekVideoPositionEvent = C722920SHf.LIZIZ(getNleEditorContext(), "video_position_event");
        this.keyframeCalculate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(440));
        this.undoRedoListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1355));
        this.editor = getNleEditorContext().getEditor();
        this.speed$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1032));
        this.changeTone$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1031));
    }

    public final void changeVolume(float f, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(commitLevel, "commitLevel");
        this.editor.LJ(f, commitLevel);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SKS] */
    public final void changeSpeed(Float f, Boolean bool, boolean z) {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLEResourceNode resource;
        NLEResType nLEResTypeLJIIIIZZ;
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null && (nLESegmentLJJLIIIJILLIZJL = selectedTrackSlot.LJJLIIIJILLIZJL()) != null && (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) != null && (nLEResTypeLJIIIIZZ = resource.LJIIIIZZ()) != null) {
            C0SHM c0shm = new C0SHM(f, bool, z, new C0SHN() { // from class: X.0SKS
                @Override // X.C0SHN
                public final void LIZ(float f2, boolean z2) {
                    this.LIZ.deleteLoudnessAudioFilter();
                    this.LIZ.getSpeed().setValue(Float.valueOf(f2));
                    this.LIZ.getChangeTone().setValue(Boolean.valueOf(z2));
                }
            });
            int i = C713120RrP.LIZ[nLEResTypeLJIIIIZZ.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3 && i != 4) {
                    return;
                }
                this.editor.LJJIJL(c0shm, CommitLevel.COMMIT);
                return;
            }
            NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
            if (selectedTrack != null) {
                selectedTrack.setExtra("track_extra_is_user_edit_video", "true");
            }
            this.editor.LJJIJ(c0shm, CommitLevel.COMMIT);
        }
    }
}
