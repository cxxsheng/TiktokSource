package com.ss.ugc.android.editor.bottom.viewmodel;

import X.C0SLH;
import X.C0SNK;
import X.C721120SAh;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.C723000SHn;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioViewModel extends BaseEditorViewModel {
    public static final C723000SHn Companion = new C723000SHn();
    public final long maxFadeDuration;
    public final MutableLiveData<NLETrackSlot> slotSelectChangedEvent;
    public final MutableLiveData<C0SLH> trackSelectChangedEvent;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MutableLiveData<NLETrackSlot> getSlotSelectChangedEvent() {
        return this.slotSelectChangedEvent;
    }

    public final MutableLiveData<C0SLH> getTrackSelectChangedEvent() {
        return this.trackSelectChangedEvent;
    }

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel
    public NLETrackSlot copySlot() {
        NLETrackSlot nLETrackSlotCopySlot = super.copySlot();
        sendSelectEvent(nLETrackSlotCopySlot);
        return nLETrackSlotCopySlot;
    }

    public final float getMaxFadeDuration() {
        return TimeUnit.MICROSECONDS.toMillis(calculateMaxFadeDuration()) / 1000.0f;
    }

    private final long calculateMaxFadeDuration() {
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null) {
            long j = 2;
            long duration = selectedTrackSlot.getDuration() / j;
            long j2 = this.maxFadeDuration;
            if (duration < j2) {
                return selectedTrackSlot.getDuration() / j;
            }
            return j2;
        }
        return 0L;
    }

    public final boolean deleteAudio() {
        boolean zLJIIIIZZ = getNleEditorContext().getEditor().LJIIIIZZ(CommitLevel.COMMIT);
        C721120SAh.LIZIZ(C722920SHf.LJIIJ(getNleEditorContext()));
        return zLJIIIIZZ;
    }

    public final void playRange() {
        NLETrackSlot selectedTrackSlot;
        if (getNleEditorContext().getSelectedTrack() != null && (selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot()) != null) {
            getNleEditorContext().getPlayer().LJI(selectedTrackSlot.LJIIJJI(), selectedTrackSlot.LIZLLL(), false);
        }
    }

    private final void sendSelectEvent(NLETrackSlot nLETrackSlot) {
        C0SNK c0snk = null;
        if (nLETrackSlot != null) {
            c0snk = new C0SNK(nLETrackSlot, 0, null, 14);
        }
        C722920SHf.LJIJI(getNleEditorContext(), "select_slot_event", c0snk);
    }

    public final float getCurDuration(boolean z) {
        float fFloatValue;
        float maxFadeDuration = getMaxFadeDuration();
        Float progress = getProgress(z);
        if (progress != null) {
            fFloatValue = progress.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        return maxFadeDuration * fFloatValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.trackSelectChangedEvent = C722920SHf.LIZIZ(getNleEditorContext(), "track_select_change_event");
        this.slotSelectChangedEvent = C722920SHf.LIZIZ(getNleEditorContext(), "selected_nle_track_slot");
        this.maxFadeDuration = TimeUnit.SECONDS.toMicros(10L);
    }

    public final Float getProgress(boolean z) {
        NLETrackSlot selectedTrackSlot;
        long fadeOutLength;
        if (getNleEditorContext().getSelectedTrack() == null || (selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot()) == null) {
            return null;
        }
        long jCalculateMaxFadeDuration = calculateMaxFadeDuration();
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast != null) {
            if (z) {
                fadeOutLength = nLESegmentAudioDynamicCast.getFadeInLength();
            } else {
                fadeOutLength = nLESegmentAudioDynamicCast.getFadeOutLength();
            }
        } else {
            fadeOutLength = 0;
        }
        float f = 1.0f;
        float f2 = (fadeOutLength * 1.0f) / jCalculateMaxFadeDuration;
        if (f2 <= 1.0f) {
            f = f2;
        }
        return Float.valueOf(f);
    }

    public final void updateFadeInOut(float f, boolean z, boolean z2) {
        NLETrackSlot selectedTrackSlot;
        long fadeInLength;
        NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null && (selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot()) != null) {
            long jCalculateMaxFadeDuration = calculateMaxFadeDuration();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("拖动时间：");
            long fadeOutLength = (long) (jCalculateMaxFadeDuration * f);
            sb.append(fadeOutLength);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                if (z) {
                    fadeInLength = fadeOutLength;
                } else {
                    fadeInLength = nLESegmentAudioDynamicCast.getFadeInLength();
                }
                nLESegmentAudioDynamicCast.setFadeInLength(fadeInLength);
                if (z) {
                    fadeOutLength = nLESegmentAudioDynamicCast.getFadeOutLength();
                }
                nLESegmentAudioDynamicCast.setFadeOutLength(fadeOutLength);
            }
            if (C721520SBv.LJIIL(selectedTrack) && selectedTrack.LJJLIIJ().size() > 1) {
                selectedTrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
            }
            if (!selectedTrack.hasExtra("track_extra_is_fade")) {
                selectedTrack.setExtra("track_extra_is_fade", "true");
            }
        }
        if (z2) {
            C722920SHf.LJFF(getNleEditorContext());
        } else {
            C722920SHf.LJ(getNleEditorContext());
        }
    }
}
