package com.ss.ugc.android.editor.base.viewmodel;

import X.C0SHK;
import X.C0SHV;
import X.C0SM5;
import X.C712230Rpy;
import X.C721520SBv;
import X.C722920SHf;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.vm.BaseViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class BaseEditorViewModel extends BaseViewModel {
    public final MutableLiveData<FragmentType> hide;
    public final Lazy nleEditorContext$delegate;
    public final MutableLiveData<FragmentType> show;

    @Override // com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MutableLiveData<FragmentType> getHide() {
        return this.hide;
    }

    public final MutableLiveData<FragmentType> getShow() {
        return this.show;
    }

    public final NLEEditorContext getNleEditorContext() {
        return (NLEEditorContext) this.nleEditorContext$delegate.getValue();
    }

    public final boolean splitSlot() {
        int i = C0SHV.LIZJ;
        return C0SHK.LIZJ(getNleEditorContext());
    }

    public final boolean removeSlot() {
        NLETrackSlot selectedTrackSlot;
        int i = C0SHV.LIZJ;
        NLEEditorContext editorContext = getNleEditorContext();
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        NLETrack selectedTrack = editorContext.getSelectedTrack();
        if (selectedTrack != null && (selectedTrackSlot = editorContext.getSelectedTrackSlot()) != null && C721520SBv.LJIJI(selectedTrack)) {
            selectedTrack.LJL(selectedTrackSlot);
            C722920SHf.LJ(editorContext);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrackSlot] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrack] */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrack] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrack] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrackSlot] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, com.bytedance.ies.nle.editor_jni.NLENode, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLETrackSlot] */
    public NLETrackSlot copySlot() {
        NLETrackSlot selectedTrackSlot;
        NLETrackSlot nLETrackSlot;
        NLESegment nLESegmentLJIIIZ;
        int i = C0SHV.LIZJ;
        NLEEditorContext editorContext = getNleEditorContext();
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        if (C722920SHf.LJIIJ(editorContext).LJJJJLL().getEnable()) {
            NLETrack nLETrack = (NLETrack) C722920SHf.LJIILIIL(editorContext, "selected_video_cover_track");
            if (nLETrack != null && (nLETrackSlot = (NLETrackSlot) C722920SHf.LJIILIIL(editorContext, "selected_video_cover_track_slot")) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
                if (nLETrackTypeLJJLJ != null && C712230Rpy.LIZ[nLETrackTypeLJJLJ.ordinal()] == 1 && ((nLESegmentLJIIIZ = NLESegmentTextSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL().deepClone())) != null || (nLESegmentLJIIIZ = NLESegmentInfoSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL().deepClone())) != null)) {
                    ?? nLETrack2 = new NLETrack();
                    C721520SBv.LJIJJLI(nLETrack2, "sticker");
                    nLETrack2.LJJIIJ(C721520SBv.LJ(C722920SHf.LJIIJ(editorContext), "sticker"));
                    nLETrack2.LJLIIL(NLETrackType.STICKER);
                    ?? nLETrackSlot2 = new NLETrackSlot();
                    if (nLESegmentLJIIIZ instanceof NLESegmentInfoSticker) {
                        String extra = nLETrackSlot.getExtra("previewIconPath");
                        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                        nLETrackSlot2.setExtra("previewIconPath", extra);
                    }
                    nLETrackSlot2.LJJIJL(nLETrackSlot.LJIIJ());
                    nLETrackSlot2.LJJIL(nLETrackSlot.LJIIL());
                    nLETrackSlot2.LJJIZ(nLETrackSlot.LJIILIIL() - 0.05f);
                    nLETrackSlot2.LJJIJIL(nLETrackSlot.LJIIIZ());
                    nLETrackSlot2.LJJIIJ(C722920SHf.LJIIJ(editorContext).LJJJJZI() + 1);
                    nLETrackSlot2.LJJIJLIJ(nLETrackSlot.LJIIJJI());
                    nLETrackSlot2.LJJIII(nLETrackSlot.LIZIZ());
                    nLETrackSlot2.LJLIIL(nLESegmentLJIIIZ);
                    objectRef2.element = nLETrackSlot2;
                    nLETrack2.LJJJJ(nLETrackSlot2);
                    objectRef.element = nLETrack2;
                }
                NLETrack nLETrack3 = (NLETrack) objectRef.element;
                if (nLETrack3 != null) {
                    C722920SHf.LJIIJ(editorContext).LJJJJLL().LJJJI(nLETrack3);
                    C722920SHf.LJ(editorContext);
                }
                return (NLETrackSlot) objectRef2.element;
            }
            return null;
        }
        NLETrack selectedTrack = editorContext.getSelectedTrack();
        if (selectedTrack != null && (selectedTrackSlot = editorContext.getSelectedTrackSlot()) != null) {
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            NLETrackType nLETrackTypeLJJLJ2 = selectedTrack.LJJLJ();
            if (nLETrackTypeLJJLJ2 != null) {
                int i2 = C712230Rpy.LIZ[nLETrackTypeLJJLJ2.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        ?? LJJJJLI = NLETrack.LJJJJLI(selectedTrack.deepClone(true));
                        LJJJJLI.LJJIIJ(C721520SBv.LIZLLL(selectedTrackSlot.LIZIZ(), C722920SHf.LJIIJ(editorContext)));
                        ?? LJJJJL = NLETrackSlot.LJJJJL(selectedTrackSlot.deepClone(true));
                        LJJJJL.LJJIJLIJ(selectedTrackSlot.LIZIZ());
                        NLEFilter nLEFilterLJJJJLL = LJJJJL.LJJJJLL();
                        if (nLEFilterLJJJJLL != null) {
                            nLEFilterLJJJJLL.LJJIJLIJ(selectedTrackSlot.LJJJJLL().LIZIZ());
                            nLEFilterLJJJJLL.LJJIII(nLEFilterLJJJJLL.LJIIJJI() + selectedTrackSlot.LJJJJLL().getDuration());
                        }
                        objectRef4.element = LJJJJL;
                        LJJJJLI.LJJJJL();
                        LJJJJLI.LJJJJ((NLETrackSlot) objectRef4.element);
                        objectRef3.element = LJJJJLI;
                    }
                } else if (NLESegmentTextSticker.LJIIIZ(selectedTrackSlot.LJJLIIIJILLIZJL().deepClone()) != null || NLESegmentTextTemplate.LIZJ(selectedTrackSlot.LJJLIIIJILLIZJL().deepClone()) != null || NLESegmentInfoSticker.LJIIIZ(selectedTrackSlot.LJJLIIIJILLIZJL().deepClone()) != null) {
                    ?? nLETrack4 = new NLETrack();
                    C721520SBv.LJIJJLI(nLETrack4, "sticker");
                    nLETrack4.LJJIIJ(C721520SBv.LJ(C722920SHf.LJIIJ(editorContext), "sticker"));
                    nLETrack4.LJLIIL(NLETrackType.STICKER);
                    ?? LJJJJL2 = NLETrackSlot.LJJJJL(selectedTrackSlot.deepClone(true));
                    LJJJJL2.LJJIZ(selectedTrackSlot.LJIILIIL() - 0.05f);
                    LJJJJL2.LJJIIJ(C722920SHf.LJIIJ(editorContext).LJJJJZI() + 1);
                    objectRef4.element = LJJJJL2;
                    nLETrack4.LJJJJ(LJJJJL2);
                    objectRef3.element = nLETrack4;
                }
            }
            NLETrack nLETrack5 = (NLETrack) objectRef3.element;
            if (nLETrack5 != null) {
                C722920SHf.LJIIJ(editorContext).LJJJI(nLETrack5);
                C722920SHf.LJFF(editorContext);
            }
            return (NLETrackSlot) objectRef4.element;
        }
        return null;
    }

    public final void addUndoRedoListener(C0SM5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C722920SHf.LIZ(getNleEditorContext(), listener);
    }

    public final void removeUndoRedoListener(C0SM5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C722920SHf.LJIILLIIL(getNleEditorContext(), listener);
    }

    public final String getExtra(String extraKey) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        return C722920SHf.LJIIJ(getNleEditorContext()).getExtra(extraKey);
    }

    public final String getSlotExtra(String extraKey) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null) {
            return selectedTrackSlot.getExtra(extraKey);
        }
        return null;
    }

    public final boolean hasExtra(String extraKey) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        return C722920SHf.LJIIJ(getNleEditorContext()).hasExtra(extraKey);
    }

    public final boolean hasSlotExtra(String extraKey) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null) {
            return selectedTrackSlot.hasExtra(extraKey);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEditorViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.nleEditorContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1344));
        this.show = new MutableLiveData<>();
        this.hide = new MutableLiveData<>();
    }

    public final void setExtra(String extraKey, String inputExtra) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        Intrinsics.checkNotNullParameter(inputExtra, "inputExtra");
        C722920SHf.LJIIJ(getNleEditorContext()).setExtra(extraKey, inputExtra);
    }

    public final void setSlotExtra(String extraKey, String inputExtra) {
        Intrinsics.checkNotNullParameter(extraKey, "extraKey");
        Intrinsics.checkNotNullParameter(inputExtra, "inputExtra");
        NLETrackSlot selectedTrackSlot = getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null) {
            selectedTrackSlot.setExtra(extraKey, inputExtra);
        }
    }
}
