package com.ss.android.ugc.aweme.c2recommend.component.feed;

import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePlayerControllerComponent;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrancePlayerExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePlayerControllerComponent$observePreviewState$1", f = "C2PreviewEntrancePlayerControllerComponent.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2PreviewEntrancePlayerControllerComponent$observePreviewState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2PreviewEntrancePlayerControllerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PreviewEntrancePlayerControllerComponent$observePreviewState$1(C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent, Continuation<? super C2PreviewEntrancePlayerControllerComponent$observePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = c2PreviewEntrancePlayerControllerComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2PreviewEntrancePlayerControllerComponent$observePreviewState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.k.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.14Ah
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        PreviewModeGesture value;
                        MutableLiveData<PreviewModeGesture> mutableLiveData;
                        Aweme currentItem = c2PreviewEntrancePlayerControllerComponent.a.feedDataContext().getCurrentItem();
                        IFeedViewHolder currentViewHolderP = c2PreviewEntrancePlayerControllerComponent.a.getCurrentViewHolderP();
                        if (Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
                            if (((Number) C2PreviewEntrancePlayerExp.LIZ.getValue()).intValue() == 1) {
                                if (!c2PreviewEntrancePlayerControllerComponent.a.feedPlayerContext().LJIIJJI().getVideoInfoProvider().isMute()) {
                                    Log.INSTANCE.d(c2PreviewEntrancePlayerControllerComponent.j, "to preview, do mute");
                                    if (C21621719cq.LJJIII(currentViewHolderP)) {
                                        C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent2 = c2PreviewEntrancePlayerControllerComponent;
                                        c2PreviewEntrancePlayerControllerComponent2.l = true;
                                        c2PreviewEntrancePlayerControllerComponent2.a.feedPlayerContext().LJIIJJI().getConfigSetter().mute();
                                    }
                                }
                            } else if (C2PreviewEntrancePlayerExp.LIZ() && C21621719cq.LJJIII(currentViewHolderP) && !c2PreviewEntrancePlayerControllerComponent.a.feedPlayerContext().LJIJI(currentItem)) {
                                Log.INSTANCE.d(c2PreviewEntrancePlayerControllerComponent.j, "to normal, do pause");
                                c2PreviewEntrancePlayerControllerComponent.f8829m = true;
                                if (currentItem != null) {
                                    currentItem.putOtherParams("C2_IGNORE_PLAYABLE_CARD_PAUSE", Boolean.TRUE);
                                }
                                c2PreviewEntrancePlayerControllerComponent.a.feedPlayerContext().LJJIJIL(currentItem, false);
                            }
                        } else if (Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE)) {
                            if (((Number) C2PreviewEntrancePlayerExp.LIZ.getValue()).intValue() == 1) {
                                C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent3 = c2PreviewEntrancePlayerControllerComponent;
                                if (c2PreviewEntrancePlayerControllerComponent3.l) {
                                    Log.INSTANCE.d(c2PreviewEntrancePlayerControllerComponent3.j, "to normal, do unMute");
                                    if (C21621719cq.LJJIII(currentViewHolderP)) {
                                        C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent4 = c2PreviewEntrancePlayerControllerComponent;
                                        c2PreviewEntrancePlayerControllerComponent4.l = false;
                                        c2PreviewEntrancePlayerControllerComponent4.a.feedPlayerContext().LJIIJJI().getConfigSetter().unmute();
                                    }
                                }
                            } else if (C2PreviewEntrancePlayerExp.LIZ()) {
                                C2PreviewViewModel c2PreviewViewModel2 = (C2PreviewViewModel) c2PreviewEntrancePlayerControllerComponent.k.getValue();
                                if (c2PreviewViewModel2 != null && (mutableLiveData = c2PreviewViewModel2.n) != null) {
                                    value = mutableLiveData.getValue();
                                } else {
                                    value = null;
                                }
                                if (Intrinsics.areEqual(value, PreviewModeGesture.HANDLE_PAUSE.INSTANCE)) {
                                    Log.INSTANCE.d(c2PreviewEntrancePlayerControllerComponent.j, "to normal by onPause, do not resume play");
                                    return Unit.INSTANCE;
                                }
                                C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent5 = c2PreviewEntrancePlayerControllerComponent;
                                if (c2PreviewEntrancePlayerControllerComponent5.f8829m) {
                                    Log.INSTANCE.d(c2PreviewEntrancePlayerControllerComponent5.j, "to normal, do unPause");
                                    if (C21621719cq.LJJIII(currentViewHolderP)) {
                                        C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent6 = c2PreviewEntrancePlayerControllerComponent;
                                        c2PreviewEntrancePlayerControllerComponent6.f8829m = false;
                                        c2PreviewEntrancePlayerControllerComponent6.a.feedPlayerContext().LJIIJ().resumePlay();
                                    }
                                }
                            }
                        }
                        Log log = Log.INSTANCE;
                        String str = c2PreviewEntrancePlayerControllerComponent.j;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("previewState collect -> ");
                        sb.append(obj2);
                        log.d(str, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
