package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview;

import X.C693740R2z;
import X.InterfaceC528840Khr;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class EcAssetPreviewViewModel extends JediViewModel<MediaPreviewState> implements InterfaceC528840Khr, CoroutineScope {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(356));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaPreviewState(new C693740R2z(), null, null);
    }

    public final void Yk1() {
        setState(AFLambdaS387S0000000_29.get$arr$(110));
        setState(AFLambdaS387S0000000_29.get$arr$(111));
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus((CoroutineContext) this.a.getValue());
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Job.DefaultImpls.cancel$default((Job) this.a.getValue(), (CancellationException) null, 1, (Object) null);
    }

    @Override // X.InterfaceC528840Khr
    public final void P00(final int i, final boolean z) {
        setState(AFLambdaS387S0000000_29.get$arr$(109));
        setState(new Function1<MediaPreviewState, MediaPreviewState>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel$startPreview$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ MediaPreviewState invoke(MediaPreviewState mediaPreviewState) {
                MediaPreviewState setState = mediaPreviewState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.ui, new JediPairEvent<>(new Pair(Integer.valueOf(i), Boolean.valueOf(z))), setState.previewStopEvent);
            }
        });
    }
}
