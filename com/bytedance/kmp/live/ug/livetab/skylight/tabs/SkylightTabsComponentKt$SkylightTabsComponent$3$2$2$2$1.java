package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.InterfaceC384620Evp;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1", f = "SkylightTabsComponent.kt", i = {}, l = {105, 109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.IntRef $boxWidth;
    public final /* synthetic */ KMPTabUIInfo $it;
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ Ref.FloatRef $spaceWidth;
    public final /* synthetic */ Ref.IntRef $totalWidth;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1(LazyListState lazyListState, KMPTabUIInfo kMPTabUIInfo, Ref.IntRef intRef, Ref.FloatRef floatRef, Ref.IntRef intRef2, Continuation<? super SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$it = kMPTabUIInfo;
        this.$boxWidth = intRef;
        this.$spaceWidth = floatRef;
        this.$totalWidth = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1(this.$listState, this.$it, this.$boxWidth, this.$spaceWidth, this.$totalWidth, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (((InterfaceC384620Evp) CollectionsKt___CollectionsKt.last((List) this.$listState.LJIIIIZZ().LIZ())).getIndex() == this.$it.LIZJ) {
                float size = (((this.$boxWidth.element * this.$listState.LJIIIIZZ().LIZ().size()) + (this.$spaceWidth.element * (this.$listState.LJIIIIZZ().LIZ().size() - 1))) - this.$totalWidth.element) - this.$listState.LJII();
                LazyListState lazyListState = this.$listState;
                this.label = 1;
                if (ScrollExtensionsKt.LIZJ(lazyListState, size, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (this.$listState.LJI() == 0) {
                LazyListState lazyListState2 = this.$listState;
                this.label = 2;
                if (lazyListState2.LJIIJ(0, 0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
