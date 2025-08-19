package com.ss.ugc.android.editor.base.viewmodel;

import X.C0SL7;
import X.C722920SHf;
import Y.AObjectS155S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.ugc.android.editor.base.viewmodel.adapter.StickerUIViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PreviewStickerViewModel extends BaseEditorViewModel {
    public static final C0SL7 Companion = new Object() { // from class: X.0SL7
    };
    public final Lazy gestureViewModel$delegate;
    public final Lazy stickerUIViewModel$delegate;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void restoreInfoSticker() {
        getGestureViewModel().restoreInfoSticker();
    }

    public final void tryUpdateInfoSticker() {
        getGestureViewModel().tryUpdateInfoSticker();
    }

    public final StickerGestureViewModel getGestureViewModel() {
        return (StickerGestureViewModel) this.gestureViewModel$delegate.getValue();
    }

    public final StickerUIViewModel getStickerUIViewModel() {
        return (StickerUIViewModel) this.stickerUIViewModel$delegate.getValue();
    }

    public void onVideoPositionChange(long j) {
        getGestureViewModel().onVideoPositionChange(j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewStickerViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        C722920SHf.LIZIZ(getNleEditorContext(), "clip_sticker_slot_event").observe(activity, new AObjectS155S0100000_17(this, 201));
        C722920SHf.LIZIZ(getNleEditorContext(), "slot_select_change_event").observe(activity, new AObjectS155S0100000_17(this, 202));
        this.gestureViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1345));
        this.stickerUIViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 1346));
    }
}
