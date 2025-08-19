package com.ss.android.ugc.aweme.social.edit;

import X.C0GU1;
import X.C0L9O;
import X.C0LBY;
import X.C1FEZ;
import X.C1G59;
import X.C2268221DjV;
import X.C530450KkS;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.ugc.aweme.sticker.StickersConfig;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class EditComposerSourceParser implements C0LBY {
    public final Context LIZ;
    public final Creation LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Workspace LJ;
    public final Pair<Integer, Integer> LJFF;
    public final CompositeDisposable LJI;
    public EditComposerCompat LJII;

    @Override // X.C0LBY
    public final Object LIZ(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LBY
    public final Object LIZIZ(ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerSourceParser$doParse$2$1(this, cancellableContinuationImpl, null), 3, null), 599));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    public final Deferred LIZJ(Function1 function1, CoroutineScope coroutineScope) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new EditComposerSourceParser$genAsync$1(function1, null), 3, null);
    }

    public final void LIZLLL(StickersConfig stickersConfig, CancellableContinuation<? super Unit> cancellableContinuation) {
        C0GU1 c0gu1LIZIZ;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        C1G59.LIZJ(c530450KkS, "EditComposerCompat -> prepareStickerSource: start");
        if (stickersConfig == null) {
            C1G59.LIZJ(c530450KkS, "EditComposerCompat -> prepareStickerSource: without sticker");
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuation.resumeWith(unit);
            return;
        }
        if (StoryOptimizeSwitch.LJII()) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(this.LIZ, true, null);
        }
        cancellableContinuation.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EditComposerSourceParser$prepareStickersSource$1(stickersConfig, cancellableContinuation, c0gu1LIZIZ, null), 3, null), 602));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerSourceParser(Context context, Creation creation, boolean z, boolean z2) {
        LifecycleOwner lifecycleOwnerCompatV1;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = context;
        this.LIZIZ = creation;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = C1FEZ.LIZ();
        this.LJFF = C0L9O.LIZ(context);
        this.LJI = new CompositeDisposable();
        if ((context instanceof LifecycleOwner) && (lifecycleOwnerCompatV1 = C2268221DjV.LIZ().LJJLJLI().getLifecycleOwnerCompatV1((LifecycleOwner) context)) != null && (lifecycle = lifecycleOwnerCompatV1.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Gp9
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJI.dispose();
                }
            });
        }
    }
}
