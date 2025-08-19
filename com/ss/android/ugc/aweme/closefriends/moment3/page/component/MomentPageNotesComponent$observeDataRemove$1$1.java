package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.C1402430mUQ;
import X.C1403870mWk;
import X.C1407050mbs;
import X.C21629519e6;
import X.InterfaceC1403920mWp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageNotesComponent$observeDataRemove$1$1", f = "MomentPageNotesComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MomentPageNotesComponent$observeDataRemove$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1403920mWp<C1402430mUQ> $dataChangeResult;
    public int label;
    public final /* synthetic */ C1403870mWk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageNotesComponent$observeDataRemove$1$1(InterfaceC1403920mWp<C1402430mUQ> interfaceC1403920mWp, C1403870mWk c1403870mWk, Continuation<? super MomentPageNotesComponent$observeDataRemove$1$1> continuation) {
        super(2, continuation);
        this.$dataChangeResult = interfaceC1403920mWp;
        this.this$0 = c1403870mWk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPageNotesComponent$observeDataRemove$1$1(this.$dataChangeResult, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<C1402430mUQ> listLIZ = this.$dataChangeResult.LIZ();
            C1403870mWk c1403870mWk = this.this$0;
            for (C1402430mUQ c1402430mUQ : listLIZ) {
                c1403870mWk.getClass();
                Aweme aweme = c1402430mUQ.LIZ;
                if (aweme != null && C21629519e6.LJIJI(aweme) && ((i = aweme.cfItemType) == 9 || i == 7)) {
                    C1407050mbs.LIZIZ.Mc(aweme);
                }
                IMomentPublishModel iMomentPublishModel = c1402430mUQ.LIZJ;
                if (iMomentPublishModel != null && (Intrinsics.areEqual(iMomentPublishModel.getSourceType(), "notes") || Intrinsics.areEqual(iMomentPublishModel.getSourceType(), "voice"))) {
                    C1407050mbs.LIZIZ.Lc(iMomentPublishModel);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
