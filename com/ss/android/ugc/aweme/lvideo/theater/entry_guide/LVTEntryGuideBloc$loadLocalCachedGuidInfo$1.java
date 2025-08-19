package com.ss.android.ugc.aweme.lvideo.theater.entry_guide;

import X.C815870Vsk;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.LinkedHashMap;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$loadLocalCachedGuidInfo$1", f = "LVTEntryGuideBloc.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LVTEntryGuideBloc$loadLocalCachedGuidInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LVTEntryGuideBloc$loadLocalCachedGuidInfo$1(Continuation<? super LVTEntryGuideBloc$loadLocalCachedGuidInfo$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTEntryGuideBloc$loadLocalCachedGuidInfo$1(continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LVTEntryGuideBloc.LJFF = null;
            ((LinkedHashMap) LVTEntryGuideBloc.LIZLLL).clear();
            ((LinkedHashMap) LVTEntryGuideBloc.LJ).clear();
            Keva keva = LVTEntryGuideBloc.LIZIZ;
            LVTEntryGuideBloc lVTEntryGuideBloc = LVTEntryGuideBloc.LIZ;
            String string = keva.getString(LVTEntryGuideBloc.LIZLLL(), "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                LVTEntryGuideBloc.LJFF = (C815870Vsk) JsonParseUtils.LIZJ(string, C815870Vsk.class);
            }
            MutableSharedFlow<C815870Vsk> mutableSharedFlow = LVTEntryGuideBloc.LJI;
            C815870Vsk c815870Vsk = LVTEntryGuideBloc.LJFF;
            this.label = 1;
            if (mutableSharedFlow.emit(c815870Vsk, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
