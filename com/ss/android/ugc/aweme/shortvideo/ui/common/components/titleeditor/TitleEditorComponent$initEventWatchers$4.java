package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.InterfaceC529360Kih;
import android.text.Editable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent$initEventWatchers$4", f = "TitleEditorComponent.kt", i = {}, l = {1089}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class TitleEditorComponent$initEventWatchers$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TitleEditorComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleEditorComponent$initEventWatchers$4(TitleEditorComponent titleEditorComponent, Continuation<? super TitleEditorComponent$initEventWatchers$4> continuation) {
        super(2, continuation);
        this.this$0 = titleEditorComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TitleEditorComponent$initEventWatchers$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final MutableSharedFlow mutableSharedFlowOR;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC529360Kih interfaceC529360KihT0 = this.this$0.T0();
            if (interfaceC529360KihT0 != null && (mutableSharedFlowOR = interfaceC529360KihT0.OR()) != null) {
                final TitleEditorComponent titleEditorComponent = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0TqX
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean z;
                        int length;
                        int length2;
                        String str = (String) obj2;
                        Editable text = titleEditorComponent.V0().LLJJJIL().getText();
                        if (text == null) {
                            return Unit.INSTANCE;
                        }
                        Integer numBoxInt = Boxing.boxInt(StringsKt__StringsKt.indexOfAny$default((CharSequence) str, new char[]{':', 65306}, 0, false, 6, (Object) null) + 1);
                        if (numBoxInt.intValue() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            length = numBoxInt.intValue();
                        } else {
                            length = ((String) SequencesKt___SequencesKt.first(StringsKt__StringsKt.lineSequence(str))).length();
                        }
                        if (text.length() == 0) {
                            text.append((CharSequence) str);
                        } else if (mutableSharedFlowOR.getReplayCache().size() > 1 && Intrinsics.areEqual(text.toString(), CollectionsKt___CollectionsKt.first((List) mutableSharedFlowOR.getReplayCache()))) {
                            text.replace(0, text.length(), str);
                        } else {
                            Integer numBoxInt2 = Boxing.boxInt(titleEditorComponent.V0().LLJJJIL().getSelectionStart());
                            if (numBoxInt2.intValue() > 0) {
                                length2 = numBoxInt2.intValue();
                            } else {
                                length2 = text.length();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('\n');
                            sb.append(str);
                            text.insert(length2, StringBuilderCache.release(sb));
                            length += length2 + 1;
                        }
                        if (length < titleEditorComponent.s.getFirst().intValue()) {
                            titleEditorComponent.V0().LLJJJIL().setSelection(length);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlowOR.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
