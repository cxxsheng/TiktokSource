package com.ss.ugc.android.editor.base.viewmodel;

import X.C01H5;
import X.C0SL1;
import X.C0SL2;
import X.C0SL3;
import X.C0SL4;
import X.C0SL5;
import X.C0SL8;
import X.C0SNK;
import X.C0SNT;
import X.C721520SBv;
import X.C722920SHf;
import X.C723770SKm;
import Y.AObjectS155S0100000_17;
import android.text.TextUtils;
import android.util.SizeF;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERectF;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoFrameModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.android.editor.base.viewmodel.adapter.StickerUIViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class StickerGestureViewModel extends BaseEditorViewModel {
    public static final C0SL8 Companion = new Object() { // from class: X.0SL8
    };
    public final Observer<C0SNK> observer;
    public final MutableLiveData<Long> playPosition;
    public final MutableLiveData<C0SL5> segmentState;
    public final MutableLiveData<Long> selectedViewFrame;
    public final MutableLiveData<Boolean> stickerPanelVisibility;
    public final Lazy stickerUI$delegate;
    public final Lazy stickerVE$delegate;
    public final Map<String, C0SL2> stickers;
    public final String tag;
    public final MutableLiveData<C0SNT> textBoundUpdate;
    public final MutableLiveData<Boolean> textPanelVisibility;
    public final Lazy undoRedoListener$delegate;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MutableLiveData<Long> getPlayPosition() {
        return this.playPosition;
    }

    public final MutableLiveData<C0SL5> getSegmentState() {
        return this.segmentState;
    }

    public final MutableLiveData<Long> getSelectedViewFrame() {
        return this.selectedViewFrame;
    }

    public final MutableLiveData<Boolean> getStickerPanelVisibility() {
        return this.stickerPanelVisibility;
    }

    public final MutableLiveData<C0SNT> getTextBoundUpdate() {
        return this.textBoundUpdate;
    }

    public final MutableLiveData<Boolean> getTextPanelVisibility() {
        return this.textPanelVisibility;
    }

    public void onScaleRotateEnd() {
        onGestureEnd();
    }

    public void onGestureEnd() {
        getStickerVE().commitOnce();
    }

    private final StickerUIViewModel getStickerUI() {
        return (StickerUIViewModel) this.stickerUI$delegate.getValue();
    }

    private final StickerViewModel getStickerVE() {
        return (StickerViewModel) this.stickerVE$delegate.getValue();
    }

    private final C0SL4 getUndoRedoListener() {
        return (C0SL4) this.undoRedoListener$delegate.getValue();
    }

    public void flip() {
        cancelPlaceholder();
        getStickerVE().updateStickerFlip(null, false);
        tryUpdateInfoSticker();
    }

    public final boolean getCoverMode() {
        return getNleEditorContext().isCoverMode();
    }

    public final List<C0SL2> getStickerSegments() {
        return new ArrayList(this.stickers.values());
    }

    public void copy() {
        C0SL5 value = this.segmentState.getValue();
        if (value != null && value.LIZ != null) {
            getStickerVE().copySlot();
        }
    }

    @Override // X.C1566770qlU
    public void onDestroy() {
        removeUndoRedoListener(getUndoRedoListener());
        C722920SHf.LIZIZ(getNleEditorContext(), "slot_select_change_event").removeObserver(this.observer);
    }

    public void remove() {
        C0SL2 c0sl2;
        C0SL5 value = this.segmentState.getValue();
        if (value != null && (c0sl2 = value.LIZ) != null) {
            this.stickers.remove(c0sl2.LIZIZ);
            cancelPlaceholder();
            getStickerVE().removeSticker();
        }
    }

    private final void cancelPlaceholder() {
        C0SL2 c0sl2;
        C0SL5 value = this.segmentState.getValue();
        if (value != null && (c0sl2 = value.LIZ) != null) {
            LiveData cancelStickerPlaceholderEvent = getStickerUI().getCancelStickerPlaceholderEvent();
            final String str = c0sl2.LIZIZ;
            cancelStickerPlaceholderEvent.setValue(new Object(str) { // from class: X.0SLA
                {
                    Intrinsics.checkNotNullParameter(str, "segmentId");
                }
            });
        }
    }

    public final void removeAllPlaceHolder() {
        if (!getNleEditorContext().getPlayer().isPlaying()) {
            onVideoPositionChange(C721520SBv.LJJ(getNleEditorContext().getPlayer().LJ()));
        }
    }

    public final boolean detectDelete() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(getNleEditorContext()).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIJI(nLETrack)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((NLETrack) it2.next()).LJJLIIJ().size();
        }
        if (size >= this.stickers.size()) {
            return false;
        }
        return true;
    }

    public final void tryUpdateInfoSticker() {
        C0SL5 c0sl5LIZ;
        NLETrackSlot selectedTrackSlot;
        NLETrackSlot nLETrackSlotLJIJ;
        if (getNleEditorContext().isCoverMode()) {
            NLETrack nLETrackLJIIZILJ = C722920SHf.LJIIZILJ(getNleEditorContext());
            if (nLETrackLJIIZILJ != null && (nLETrackSlotLJIJ = C722920SHf.LJIJ(getNleEditorContext())) != null && getStickerVE().isTrackSticker(nLETrackLJIIZILJ)) {
                C0SL1.LIZ(nLETrackLJIIZILJ, nLETrackSlotLJIJ);
                c0sl5LIZ = new C0SL5(new C0SL2(nLETrackSlotLJIJ));
            } else {
                c0sl5LIZ = C0SL3.LIZ();
            }
        } else {
            NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
            if (selectedTrack != null && (selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot()) != null && getStickerVE().isTrackSticker(selectedTrack)) {
                C0SL1.LIZ(selectedTrack, selectedTrackSlot);
                c0sl5LIZ = new C0SL5(new C0SL2(selectedTrackSlot));
            } else {
                c0sl5LIZ = C0SL3.LIZ();
            }
        }
        if (!StringsKt__StringsKt.isBlank(c0sl5LIZ.LIZ.LIZIZ)) {
            this.stickers.containsKey(c0sl5LIZ.LIZ.LIZIZ);
            Map<String, C0SL2> map = this.stickers;
            C0SL2 c0sl2 = c0sl5LIZ.LIZ;
            map.put(c0sl2.LIZIZ, c0sl2);
        }
        this.segmentState.setValue(c0sl5LIZ);
    }

    public final void restoreInfoSticker() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(getNleEditorContext()).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.STICKER) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack = (NLETrack) it2.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    Intrinsics.checkNotNull(nLETrack);
                    C0SL1.LIZ(nLETrack, next2);
                    C0SL5 c0sl5 = new C0SL5(new C0SL2(next2));
                    if (!StringsKt__StringsKt.isBlank(c0sl5.LIZ.LIZIZ)) {
                        this.stickers.containsKey(c0sl5.LIZ.LIZIZ);
                        Map<String, C0SL2> map = this.stickers;
                        C0SL2 c0sl2 = c0sl5.LIZ;
                        map.put(c0sl2.LIZIZ, c0sl2);
                    }
                }
            }
        }
        ArrayList<NLETrack> arrayListLJJJJ = C722920SHf.LJIIJ(getNleEditorContext()).LJJJJLL().LJJJJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJJJ, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJJJ.iterator();
        while (it4.hasNext()) {
            NLETrack next3 = it4.next();
            if (next3.LJJLJ() == NLETrackType.STICKER) {
                arrayList2.add(next3);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it5.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack2.LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                while (it6.hasNext()) {
                    NLETrackSlot next4 = it6.next();
                    Intrinsics.checkNotNull(nLETrack2);
                    C0SL1.LIZ(nLETrack2, next4);
                    C0SL5 c0sl52 = new C0SL5(new C0SL2(next4));
                    if (!StringsKt__StringsKt.isBlank(c0sl52.LIZ.LIZIZ)) {
                        this.stickers.containsKey(c0sl52.LIZ.LIZIZ);
                        Map<String, C0SL2> map2 = this.stickers;
                        C0SL2 c0sl22 = c0sl52.LIZ;
                        map2.put(c0sl22.LIZIZ, c0sl22);
                    }
                }
            }
        }
    }

    public final void updateSticker() {
        ArrayList<NLETrack> arrayListLJJJJ;
        NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(getNleEditorContext());
        HashSet hashSet = new HashSet(this.stickers.keySet());
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIJ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIJI(nLETrack)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    hashSet.remove(String.valueOf(it3.next().getId()));
                }
            }
        }
        NLEVideoFrameModel nLEVideoFrameModelLJJJJLL = nLEModelLJIIJ.LJJJJLL();
        if (nLEVideoFrameModelLJJJJLL != null && (arrayListLJJJJ = nLEVideoFrameModelLJJJJLL.LJJJJ()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<NLETrack> it4 = arrayListLJJJJ.iterator();
            while (it4.hasNext()) {
                NLETrack next2 = it4.next();
                NLETrack nLETrack2 = next2;
                Intrinsics.checkNotNull(nLETrack2);
                if (C721520SBv.LJIJI(nLETrack2)) {
                    arrayList2.add(next2);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
                if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                    Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (it6.hasNext()) {
                        hashSet.remove(String.valueOf(it6.next().getId()));
                    }
                }
            }
        }
        for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(hashSet)) {
            this.stickers.remove(obj);
            cancelPlaceholder();
            NLETrack selectedTrack = getNleEditorContext().getSelectedTrack();
            if (selectedTrack != null) {
                Long lValueOf = null;
                if (C721520SBv.LJIJI(selectedTrack)) {
                    NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
                    if (selectedTrackSlot != null) {
                        lValueOf = Long.valueOf(selectedTrackSlot.getId());
                    }
                    if (Intrinsics.areEqual(String.valueOf(lValueOf), obj)) {
                        this.segmentState.setValue(C0SL3.LIZ());
                    }
                }
            }
        }
        MutableLiveData<Long> mutableLiveData = this.selectedViewFrame;
        Long value = this.playPosition.getValue();
        if (value == null) {
            value = Long.valueOf(getNleEditorContext().getPlayer().LJ());
        }
        mutableLiveData.setValue(value);
    }

    public void rotate(float f) {
        tryUpdateInfoSticker();
    }

    public final void deleteTextStickOnChangeFocus(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        remove();
    }

    public void onVideoPositionChange(long j) {
        this.playPosition.setValue(Long.valueOf(j));
    }

    public void scale(float f) {
        getStickerVE().updateStickerScale(Float.valueOf(f), false);
        tryUpdateInfoSticker();
    }

    public final C01H5 getTextTemplateInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String strLIZJ = getNleEditorContext().getNleSession().LIZJ().LIZJ(id);
        if (!TextUtils.isEmpty(strLIZJ)) {
            return (C01H5) GsonProtectorUtils.fromJson(new Gson(), strLIZJ, C01H5.class);
        }
        return null;
    }

    public final SizeF getBoundingBox(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            NLERectF nLERectFLJLJJI = getNleEditorContext().getNleSession().LIZJ().LJLJJI(id, false);
            return new SizeF(nLERectFLJLJJI.getRight() - nLERectFLJLJJI.getLeft(), nLERectFLJLJJI.getBottom() - nLERectFLJLJJI.getTop());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.vie1.sti42", "gbou1box", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStickerBoundingBox error:");
            sb.append(e.getMessage());
            sb.append(" segment:");
            sb.append(id);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerGestureViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.tag = "StickerGesture";
        this.stickerVE$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1348));
        this.stickerUI$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1347));
        this.textBoundUpdate = new MutableLiveData<>();
        this.playPosition = new MutableLiveData<>();
        this.selectedViewFrame = new MutableLiveData<>();
        this.segmentState = new MutableLiveData<>();
        this.textPanelVisibility = new MutableLiveData<>();
        this.stickerPanelVisibility = new MutableLiveData<>();
        this.stickers = new LinkedHashMap();
        this.undoRedoListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1349));
        AObjectS155S0100000_17 aObjectS155S0100000_17 = new AObjectS155S0100000_17(this, 203);
        this.observer = aObjectS155S0100000_17;
        addUndoRedoListener(getUndoRedoListener());
        C722920SHf.LIZIZ(getNleEditorContext(), "slot_select_change_event").observe(activity, aObjectS155S0100000_17);
    }

    public final C723770SKm getSelectInfoSticker(String str) {
        NLETrackSlot nLETrackSlot;
        NLETrackSlot nLETrackSlotLJJJJZ;
        C0SL2 c0sl2 = this.stickers.get(str);
        if (c0sl2 != null && (nLETrackSlot = c0sl2.LIZ) != null) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(getNleEditorContext()).LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                StickerViewModel stickerVE = getStickerVE();
                Intrinsics.checkNotNull(next);
                if (stickerVE.isTrackSticker(next) && (nLETrackSlotLJJJJZ = next.LJJJJZ(nLETrackSlot.getUUID())) != null) {
                    return new C723770SKm(nLETrackSlotLJJJJZ);
                }
            }
            ArrayList<NLETrack> arrayListLJJJJ = C722920SHf.LJIIJ(getNleEditorContext()).LJJJJLL().LJJJJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJJJ, "getTracks(...)");
            Iterator<NLETrack> it2 = arrayListLJJJJ.iterator();
            while (it2.hasNext()) {
                NLETrack next2 = it2.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = next2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ);
                StickerViewModel stickerVE2 = getStickerVE();
                Intrinsics.checkNotNull(next2);
                if (stickerVE2.isTrackSticker(next2) && Intrinsics.areEqual(nLETrackSlot2.getUUID(), nLETrackSlot.getUUID())) {
                    return new C723770SKm(nLETrackSlot2);
                }
            }
            return null;
        }
        return null;
    }

    public void changePosition(float f, float f2) {
        getStickerVE().updateStickPosition(Float.valueOf(f), Float.valueOf(f2), false);
        tryUpdateInfoSticker();
    }

    public void scaleRotate(float f, float f2) {
        getStickerVE().updateStickerScaleAndRotation(Float.valueOf(f), Float.valueOf(f2), false);
        tryUpdateInfoSticker();
    }

    public final void updateClipRange(Long l, Long l2, boolean z) {
        getStickerVE().updateStickerTimeRange(l, l2, z);
        if (z) {
            tryUpdateInfoSticker();
        }
    }

    public final void adjustClipRange(NLETrackSlot slot, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        updateClipRange(Long.valueOf(slot.LJIIJJI() + j), Long.valueOf(slot.LJIIJJI() + j + j2), z);
    }
}
