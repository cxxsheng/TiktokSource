package com.ss.android.ugc.aweme.serviceimpl;

import X.C2268221DjV;
import X.InterfaceC521040KOt;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeImageEditServiceImpl$gotoImageEditActivity$2", f = "CreativeImageEditServiceImpl.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CreativeImageEditServiceImpl$gotoImageEditActivity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $draftToEditFrom;
    public final /* synthetic */ BaseShortVideoContext $model;
    public final /* synthetic */ VideoComposer $videoComposer;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeImageEditServiceImpl$gotoImageEditActivity$2(Context context, BaseShortVideoContext baseShortVideoContext, int i, VideoComposer videoComposer, Continuation<? super CreativeImageEditServiceImpl$gotoImageEditActivity$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$model = baseShortVideoContext;
        this.$draftToEditFrom = i;
        this.$videoComposer = videoComposer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeImageEditServiceImpl$gotoImageEditActivity$2(this.$context, this.$model, this.$draftToEditFrom, this.$videoComposer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeImageEditServiceImpl$gotoImageEditActivity$2$1", f = "CreativeImageEditServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.serviceimpl.CreativeImageEditServiceImpl$gotoImageEditActivity$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ int $draftToEditFrom;
        public final /* synthetic */ Intent $intent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, int i, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$draftToEditFrom = i;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$intent, this.$draftToEditFrom, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                if (r0 != 0) goto L3b
                kotlin.ResultKt.throwOnFailure(r5)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.draft.DraftMonitorLog.LJ
                android.content.Intent r0 = r4.$intent
                com.ss.android.ugc.aweme.draft.DraftMonitorLog.LJ(r0)
                int r3 = r4.$draftToEditFrom
                r0 = 10007(0x2717, float:1.4023E-41)
                if (r3 != r0) goto L2d
                android.content.Context r2 = r4.$context
                boolean r0 = r2 instanceof android.app.Activity
                if (r0 == 0) goto L2d
                com.ss.android.ugc.tools.large.transaction.LargeTransaction r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZ
                android.app.Activity r2 = (android.app.Activity) r2
                android.content.Intent r1 = r4.$intent
                r0.getClass()
                r0 = 0
                com.ss.android.ugc.tools.large.transaction.LargeTransaction.LJIIJ(r3, r2, r1, r0)
            L2a:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L2d:
                com.ss.android.ugc.tools.large.transaction.LargeTransaction r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZ
                android.content.Context r2 = r4.$context
                android.content.Intent r1 = r4.$intent
                r0.getClass()
                r0 = 0
                com.ss.android.ugc.tools.large.transaction.LargeTransaction.LJIIIIZZ(r2, r1, r0)
                goto L2a
            L3b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeImageEditServiceImpl$gotoImageEditActivity$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC521040KOt interfaceC521040KOtLJJIIJZLJL;
        Context context;
        BaseShortVideoContext baseShortVideoContext;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                i = this.I$0;
                baseShortVideoContext = (BaseShortVideoContext) this.L$2;
                context = (Context) this.L$1;
                interfaceC521040KOtLJJIIJZLJL = (InterfaceC521040KOt) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            interfaceC521040KOtLJJIIJZLJL = C2268221DjV.LIZ().LJJIIJZLJL();
            context = this.$context;
            baseShortVideoContext = this.$model;
            i = this.$draftToEditFrom;
            InterfaceC521040KOt interfaceC521040KOtLJJIIJZLJL2 = C2268221DjV.LIZ().LJJIIJZLJL();
            Context context2 = this.$context;
            VideoComposer videoComposer = this.$videoComposer;
            this.L$0 = interfaceC521040KOtLJJIIJZLJL;
            this.L$1 = context;
            this.L$2 = baseShortVideoContext;
            this.I$0 = i;
            this.label = 1;
            obj = interfaceC521040KOtLJJIIJZLJL2.LIZLLL(context2, videoComposer, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(interfaceC521040KOtLJJIIJZLJL.LIZIZ(context, baseShortVideoContext, i, (Intent) obj), this.$draftToEditFrom, this.$context, null), 3, null);
        return Unit.INSTANCE;
    }
}
