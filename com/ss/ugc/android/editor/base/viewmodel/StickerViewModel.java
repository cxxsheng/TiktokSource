package com.ss.ugc.android.editor.base.viewmodel;

import X.C0SLF;
import X.C1241570iIy;
import X.C501510Jes;
import X.C721520SBv;
import X.C722880SHb;
import X.C722890SHc;
import X.C722900SHd;
import X.C722920SHf;
import X.C723710SKg;
import X.C723770SKm;
import X.C723830SKs;
import X.InterfaceC723030SHq;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.base.viewmodel.adapter.StickerUIViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.event.PanelEvent;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerViewModel extends BaseEditorViewModel {
    public static final C723710SKg Companion = new Object() { // from class: X.0SKg
    };
    public final Lazy panelEvent$delegate;
    public final Lazy stickerGes$delegate;
    public final Lazy stickerUI$delegate;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel
    public NLETrackSlot copySlot() {
        NLETrackSlot nLETrackSlotCopySlot = super.copySlot();
        sendSelectEvent(nLETrackSlotCopySlot);
        return nLETrackSlotCopySlot;
    }

    private final StickerGestureViewModel getStickerGes() {
        return (StickerGestureViewModel) this.stickerGes$delegate.getValue();
    }

    private final StickerUIViewModel getStickerUI() {
        return (StickerUIViewModel) this.stickerUI$delegate.getValue();
    }

    public final NLESegmentTextSticker curSticker() {
        return C721520SBv.LJI(getNleEditorContext());
    }

    public final NLETrackSlot curTrackSlot() {
        return getNleEditorContext().getSelectedTrackSlot();
    }

    public final MutableLiveData<PanelEvent> getPanelEvent() {
        return (MutableLiveData) this.panelEvent$delegate.getValue();
    }

    public final void commitOnce() {
        NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null && getNleEditorContext().getSelectedTrackSlot() != null && isTrackSticker(selectedTrack)) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void removeSticker() {
        if (getNleEditorContext().getEditor().LJJIIZ(CommitLevel.COMMIT)) {
            if (getNleEditorContext().isCoverMode()) {
                sendSelectEvent(null);
            } else {
                C722920SHf.LJFF(getNleEditorContext());
            }
        }
    }

    public final void setStickerDefaultTime() {
        long jLJ = getNleEditorContext().getPlayer().LJ();
        updateStickerTimeRange(Long.valueOf(C721520SBv.LJJ(jLJ)), Long.valueOf(C721520SBv.LJJ(jLJ + TimeUnit.SECONDS.toMillis(3L))), false);
    }

    public final void updateInfoOrImageSticker() {
        NLETrackSlot nLETrackSlotLJFF = getNleEditorContext().getEditor().LJFF(CommitLevel.COMMIT);
        if (nLETrackSlotLJFF != null) {
            if (!getNleEditorContext().isCoverMode()) {
                C722920SHf.LJFF(getNleEditorContext());
                sendSelectEvent(nLETrackSlotLJFF);
            } else {
                sendSelectEvent(nLETrackSlotLJFF);
            }
        }
    }

    public final void updateTextSticker() {
        NLETrackSlot nLETrackSlotLJIIJ = getNleEditorContext().getEditor().LJIIJ(CommitLevel.COMMIT);
        if (nLETrackSlotLJIIJ != null) {
            if (!getNleEditorContext().isCoverMode()) {
                C722920SHf.LJFF(getNleEditorContext());
                sendSelectEvent(nLETrackSlotLJIIJ);
            } else {
                sendSelectEvent(nLETrackSlotLJIIJ);
            }
        }
    }

    public final NLESegmentSticker curInfoOrImageSticker() {
        NLETrackSlot selectedTrackSlot;
        NLETrackSlot nLETrackSlotLJIJ;
        if (getNleEditorContext().isCoverMode()) {
            NLETrack nLETrackLJIIZILJ = C722920SHf.LJIIZILJ(getNleEditorContext());
            if (nLETrackLJIIZILJ == null || (nLETrackSlotLJIJ = C722920SHf.LJIJ(getNleEditorContext())) == null || !C721520SBv.LJIJI(nLETrackLJIIZILJ)) {
                return null;
            }
            return NLESegmentSticker.LIZ(nLETrackSlotLJIJ.LJJLIIIJILLIZJL());
        }
        NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
        if (selectedTrack == null || (selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot()) == null || !C721520SBv.LJIJI(selectedTrack)) {
            return null;
        }
        return NLESegmentSticker.LIZ(selectedTrackSlot.LJJLIIIJILLIZJL());
    }

    public final String selectedFlowerPath() {
        NLESegmentTextSticker nLESegmentTextStickerLJI;
        NLEStyText nLEStyTextLJIIJJI;
        NLEResourceNode nLEResourceNodeLJIIIZ;
        String strLJ;
        NLESegmentTextSticker nLESegmentTextStickerLJI2;
        NLEStyText nLEStyTextLJIIJJI2;
        NLEResourceNode nLEResourceNodeLJIIIZ2;
        String strLJ2;
        NLEEditorContext nleEditorContext = getNleEditorContext();
        Intrinsics.checkNotNullParameter(nleEditorContext, "<this>");
        if (nleEditorContext.isCoverMode()) {
            if (C722920SHf.LJIIZILJ(nleEditorContext) != null && C722920SHf.LJIJ(nleEditorContext) != null && (nLESegmentTextStickerLJI2 = C721520SBv.LJI(nleEditorContext)) != null && (nLEStyTextLJIIJJI2 = nLESegmentTextStickerLJI2.LJIIJJI()) != null && (nLEResourceNodeLJIIIZ2 = nLEStyTextLJIIJJI2.LJIIIZ()) != null && (strLJ2 = nLEResourceNodeLJIIIZ2.LJ()) != null) {
                return strLJ2;
            }
        } else if (nleEditorContext.getSelectedTrack() != null && nleEditorContext.getSelectedTrackSlot() != null && (nLESegmentTextStickerLJI = C721520SBv.LJI(nleEditorContext)) != null && (nLEStyTextLJIIJJI = nLESegmentTextStickerLJI.LJIIJJI()) != null && (nLEResourceNodeLJIIIZ = nLEStyTextLJIIJJI.LJIIIZ()) != null && (strLJ = nLEResourceNodeLJIIIZ.LJ()) != null) {
            return strLJ;
        }
        return "";
    }

    public final String selectedFontPath() {
        NLESegmentTextSticker nLESegmentTextStickerLJI;
        NLEStyText nLEStyTextLJIIJJI;
        NLEResourceNode nLEResourceNodeLJIIJ;
        String strLJ;
        NLESegmentTextSticker nLESegmentTextStickerLJI2;
        NLEStyText nLEStyTextLJIIJJI2;
        NLEResourceNode nLEResourceNodeLJIIJ2;
        String strLJ2;
        NLEEditorContext nleEditorContext = getNleEditorContext();
        Intrinsics.checkNotNullParameter(nleEditorContext, "<this>");
        if (nleEditorContext.isCoverMode()) {
            if (C722920SHf.LJIIZILJ(nleEditorContext) != null && C722920SHf.LJIJ(nleEditorContext) != null && (nLESegmentTextStickerLJI2 = C721520SBv.LJI(nleEditorContext)) != null && (nLEStyTextLJIIJJI2 = nLESegmentTextStickerLJI2.LJIIJJI()) != null && (nLEResourceNodeLJIIJ2 = nLEStyTextLJIIJJI2.LJIIJ()) != null && (strLJ2 = nLEResourceNodeLJIIJ2.LJ()) != null) {
                return strLJ2;
            }
        } else if (nleEditorContext.getSelectedTrack() != null && nleEditorContext.getSelectedTrackSlot() != null && (nLESegmentTextStickerLJI = C721520SBv.LJI(nleEditorContext)) != null && (nLEStyTextLJIIJJI = nLESegmentTextStickerLJI.LJIIJJI()) != null && (nLEResourceNodeLJIIJ = nLEStyTextLJIIJJI.LJIIJ()) != null && (strLJ = nLEResourceNodeLJIIJ.LJ()) != null) {
            return strLJ;
        }
        return "";
    }

    public final void tryDeleteEmptySticker() {
        NLETrackSlot selectedTrackSlot;
        NLESegmentTextSticker nLESegmentTextStickerLJIIIZ;
        boolean zAreEqual;
        NLETrackSlot nLETrackSlotLJIJ;
        NLESegmentTextSticker nLESegmentTextStickerLJIIIZ2;
        NLEEditorContext nleEditorContext = getNleEditorContext();
        Intrinsics.checkNotNullParameter(nleEditorContext, "<this>");
        if (nleEditorContext.isCoverMode()) {
            NLETrack nLETrackLJIIZILJ = C722920SHf.LJIIZILJ(nleEditorContext);
            if (nLETrackLJIIZILJ != null && (nLETrackSlotLJIJ = C722920SHf.LJIJ(nleEditorContext)) != null && C721520SBv.LJIJI(nLETrackLJIIZILJ) && (nLESegmentTextStickerLJIIIZ2 = NLESegmentTextSticker.LJIIIZ(nLETrackSlotLJIJ.LJJLIIIJILLIZJL())) != null) {
                String strLJIIJ = nLESegmentTextStickerLJIIIZ2.LJIIJ();
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getContent(...)");
                zAreEqual = Intrinsics.areEqual(strLJIIJ, "输入文字");
            } else {
                return;
            }
        } else {
            NLETrack selectedTrack = nleEditorContext.getSelectedTrack();
            if (selectedTrack == null || (selectedTrackSlot = nleEditorContext.getSelectedTrackSlot()) == null || !C721520SBv.LJIJI(selectedTrack) || (nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(selectedTrackSlot.LJJLIIIJILLIZJL())) == null) {
                return;
            }
            String strLJIIJ2 = nLESegmentTextStickerLJIIIZ.LJIIJ();
            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getContent(...)");
            zAreEqual = Intrinsics.areEqual(strLJIIJ2, "输入文字");
        }
        if (zAreEqual) {
            getStickerGes().remove();
        }
    }

    public final NLESegmentTextSticker trySelectStickerOrAdd() {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL2;
        NLESegmentTextSticker nLESegmentTextSticker = null;
        if (getNleEditorContext().isCoverMode()) {
            NLESegmentTextSticker nLESegmentTextStickerLJI = C721520SBv.LJI(getNleEditorContext());
            if (nLESegmentTextStickerLJI == null) {
                C0SLF c0slfLJJIJIIJIL = getNleEditorContext().getEditor().LJJIJIIJIL(C1241570iIy.LIZ(), null, CommitLevel.COMMIT);
                NLETrackSlot nLETrackSlot = c0slfLJJIJIIJIL.LIZIZ;
                if (nLETrackSlot != null) {
                    nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot.LJJLIIIJILLIZJL();
                } else {
                    nLESegmentLJJLIIIJILLIZJL2 = null;
                }
                NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL2);
                if (nLESegmentTextStickerLJIIIZ != null) {
                    nLESegmentTextSticker = nLESegmentTextStickerLJIIIZ;
                }
                NLEEditorContext nleEditorContext = getNleEditorContext();
                C722920SHf.LJIJI(nleEditorContext, "selected_video_cover_track_slot", c0slfLJJIJIIJIL.LIZIZ);
                C722920SHf.LJIJI(nleEditorContext, "selected_video_cover_track", c0slfLJJIJIIJIL.LIZ);
                C501510Jes.LIZIZ(200L, new ALambdaS542S0200000_17(this, c0slfLJJIJIIJIL, 135));
                return nLESegmentTextSticker;
            }
            sendSelectEvent(C722920SHf.LJIJ(getNleEditorContext()));
            return nLESegmentTextStickerLJI;
        }
        NLESegmentTextSticker nLESegmentTextStickerLJI2 = C721520SBv.LJI(getNleEditorContext());
        if (nLESegmentTextStickerLJI2 != null) {
            sendSelectEvent(getNleEditorContext().getSelectedTrackSlot());
            return nLESegmentTextStickerLJI2;
        }
        NLETrackSlot nLETrackSlot2 = getNleEditorContext().getEditor().LJJIJIIJIL(C1241570iIy.LIZ(), null, CommitLevel.COMMIT).LIZIZ;
        if (nLETrackSlot2 != null) {
            nLESegmentLJJLIIIJILLIZJL = nLETrackSlot2.LJJLIIIJILLIZJL();
        } else {
            nLESegmentLJJLIIIJILLIZJL = null;
        }
        NLESegmentTextSticker nLESegmentTextStickerLJIIIZ2 = NLESegmentTextSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentTextStickerLJIIIZ2 != null) {
            nLESegmentTextSticker = nLESegmentTextStickerLJIIIZ2;
        }
        C501510Jes.LIZIZ(200L, new ALambdaS542S0200000_17(this, nLETrackSlot2, 136));
        return nLESegmentTextSticker;
    }

    public final boolean isTrackSticker(NLETrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        return C721520SBv.LJIJI(track);
    }

    public final void applyEmojiSticker(String utf8Code) {
        Intrinsics.checkNotNullParameter(utf8Code, "utf8Code");
        NLETrackSlot nLETrackSlotLJJJJI = getNleEditorContext().getEditor().LJJJJI(CommitLevel.COMMIT, utf8Code);
        if (nLETrackSlotLJJJJI != null) {
            sendSelectEvent(nLETrackSlotLJJJJI);
        }
    }

    public final void stopStickerAnimationPreview(NLETrackSlot stickerSlot) {
        Intrinsics.checkNotNullParameter(stickerSlot, "stickerSlot");
        InterfaceC723030SHq player = getNleEditorContext().getPlayer();
        if (player != null) {
            player.LJIIL(stickerSlot);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.stickerUI$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1352));
        this.stickerGes$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1351));
        this.panelEvent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1350));
    }

    public final void sendSelectEvent(NLETrackSlot nLETrackSlot) {
        C723770SKm c723770SKm;
        C723770SKm c723770SKm2;
        boolean zIsCoverMode = getNleEditorContext().isCoverMode();
        MutableLiveData<C723770SKm> selectStickerEvent = getStickerUI().getSelectStickerEvent();
        if (nLETrackSlot == null) {
            c723770SKm2 = null;
            if (zIsCoverMode) {
                c723770SKm = new C723770SKm(null);
            }
            selectStickerEvent.setValue(c723770SKm2);
        }
        c723770SKm = new C723770SKm(nLETrackSlot);
        c723770SKm2 = c723770SKm;
        selectStickerEvent.setValue(c723770SKm2);
    }

    private final NLETrackSlot applyTextSticker(C722900SHd c722900SHd, C723830SKs c723830SKs) {
        C0SLF c0slfLJJIJIIJIL = getNleEditorContext().getEditor().LJJIJIIJIL(c722900SHd, null, CommitLevel.COMMIT);
        C501510Jes.LIZIZ(300L, new ALambdaS542S0200000_17(this, c0slfLJJIJIIJIL, 134));
        return c0slfLJJIJIIJIL.LIZIZ;
    }

    public final void startStickerAnimationPreview(NLETrackSlot stickerSlot, int i) {
        Intrinsics.checkNotNullParameter(stickerSlot, "stickerSlot");
        InterfaceC723030SHq player = getNleEditorContext().getPlayer();
        if (player != null) {
            player.LIZIZ(stickerSlot, i);
        }
    }

    public final void updateStickerFlip(Boolean bool, boolean z) {
        if (getNleEditorContext().getEditor().LJJJIL(bool, z, CommitLevel.COMMIT)) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void updateStickerRotation(Float f, boolean z) {
        if (getNleEditorContext().getEditor().LIZIZ(f, CommitLevel.COMMIT) && z) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void updateStickerScale(Float f, boolean z) {
        if (getNleEditorContext().getEditor().LJIJJLI(f, CommitLevel.COMMIT) && z) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void applyInfoSticker(ResourceItem resourceItem, C723830SKs c723830SKs) {
        Intrinsics.checkNotNullParameter(resourceItem, "resourceItem");
        String icon = resourceItem.getIcon();
        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
        String path = resourceItem.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        NLETrackSlot nLETrackSlotLJJJI = getNleEditorContext().getEditor().LJJJI(new C722890SHc(icon, path, resourceItem.getResourceId()), CommitLevel.COMMIT);
        C722920SHf.LJFF(getNleEditorContext());
        sendSelectEvent(nLETrackSlotLJJJI);
    }

    public final void updateStickPosition(Float f, Float f2, boolean z) {
        if (getNleEditorContext().getEditor().LJJIJIL(f, f2, CommitLevel.COMMIT) && z) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void updateStickerScaleAndRotation(Float f, Float f2, boolean z) {
        if (getNleEditorContext().getEditor().LJIL(f, f2, CommitLevel.COMMIT) && z) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void updateStickerTimeRange(Long l, Long l2, boolean z) {
        if (getNleEditorContext().getEditor().LJJ(l, l2, CommitLevel.COMMIT) && z) {
            C722920SHf.LJFF(getNleEditorContext());
        }
    }

    public final void applyImageSticker(String resPath, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        NLETrackSlot nLETrackSlotLJJJJZI = getNleEditorContext().getEditor().LJJJJZI(new C722880SHb(resPath, f, f2, Float.valueOf(f3), Float.valueOf(f4)), CommitLevel.COMMIT);
        if (nLETrackSlotLJJJJZI != null) {
            C722920SHf.LJFF(getNleEditorContext());
            sendSelectEvent(nLETrackSlotLJJJJZI);
        }
    }
}
