package com.ss.android.ugc.aweme.lvideo.theater.entry_guide;

import X.C815870Vsk;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideContentType;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$onNewGuideInfo$1", f = "LVTEntryGuideBloc.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LVTEntryGuideBloc$onNewGuideInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C815870Vsk $newGuideInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTEntryGuideBloc$onNewGuideInfo$1(C815870Vsk c815870Vsk, Continuation<? super LVTEntryGuideBloc$onNewGuideInfo$1> continuation) {
        super(2, continuation);
        this.$newGuideInfo = c815870Vsk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTEntryGuideBloc$onNewGuideInfo$1(this.$newGuideInfo, continuation);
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
            C815870Vsk c815870Vsk = this.$newGuideInfo;
            if (c815870Vsk != null && c815870Vsk.LJ() != GuideContentType.LIVE) {
                if (LVTEntryGuideBloc.LJFF == null) {
                    Keva keva = LVTEntryGuideBloc.LIZIZ;
                    LVTEntryGuideBloc lVTEntryGuideBloc = LVTEntryGuideBloc.LIZ;
                    keva.storeString(LVTEntryGuideBloc.LIZLLL(), JsonParseUtils.LIZLLL(this.$newGuideInfo));
                } else {
                    String strLIZJ = this.$newGuideInfo.LIZJ();
                    C815870Vsk c815870Vsk2 = LVTEntryGuideBloc.LJFF;
                    Intrinsics.checkNotNull(c815870Vsk2);
                    if (!Intrinsics.areEqual(strLIZJ, c815870Vsk2.LIZJ())) {
                        Keva keva2 = LVTEntryGuideBloc.LIZIZ;
                        LVTEntryGuideBloc lVTEntryGuideBloc2 = LVTEntryGuideBloc.LIZ;
                        keva2.erase(LVTEntryGuideBloc.LIZLLL());
                    } else {
                        Keva keva3 = LVTEntryGuideBloc.LIZIZ;
                        LVTEntryGuideBloc lVTEntryGuideBloc3 = LVTEntryGuideBloc.LIZ;
                        keva3.storeString(LVTEntryGuideBloc.LIZLLL(), JsonParseUtils.LIZLLL(this.$newGuideInfo));
                    }
                }
            } else {
                Keva keva4 = LVTEntryGuideBloc.LIZIZ;
                LVTEntryGuideBloc lVTEntryGuideBloc4 = LVTEntryGuideBloc.LIZ;
                keva4.erase(LVTEntryGuideBloc.LIZLLL());
            }
            LVTEntryGuideBloc.LJFF = this.$newGuideInfo;
            ((LinkedHashMap) LVTEntryGuideBloc.LIZLLL).clear();
            ((LinkedHashMap) LVTEntryGuideBloc.LJ).clear();
            MutableSharedFlow<C815870Vsk> mutableSharedFlow = LVTEntryGuideBloc.LJI;
            C815870Vsk c815870Vsk3 = LVTEntryGuideBloc.LJFF;
            this.label = 1;
            if (mutableSharedFlow.emit(c815870Vsk3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
