package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C01GZ;
import X.C1382570lyO;
import X.C1382580lyP;
import X.C1382610lyS;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$writeDraftData$1", f = "DraftTransDataHandler.kt", i = {4, 5, 6}, l = {156, 159, BalanceExecutionNormalLow.ID, 162, 163, 164, 165, 172, 174}, m = "invokeSuspend", n = {"nleDraftContent", "nleDraftContent", "nleDraftContent"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes24.dex */
public final class DraftSenderTransDataHandler$writeDraftData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $callback;
    public final /* synthetic */ AwemeDraft $draft;
    public Object L$0;
    public int label;
    public final /* synthetic */ DraftSenderTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSenderTransDataHandler$writeDraftData$1(AwemeDraft awemeDraft, DraftSenderTransDataHandler draftSenderTransDataHandler, Function1<Object, Unit> function1, Continuation<? super DraftSenderTransDataHandler$writeDraftData$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.this$0 = draftSenderTransDataHandler;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSenderTransDataHandler$writeDraftData$1(this.$draft, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010c A[Catch: Exception -> 0x0164, TryCatch #0 {Exception -> 0x0164, blocks: (B:51:0x0159, B:52:0x015c, B:54:0x0160, B:45:0x0126, B:46:0x0129, B:48:0x0154, B:41:0x0111, B:42:0x0114, B:9:0x0021, B:11:0x0029, B:13:0x002d, B:17:0x0046, B:19:0x005f, B:22:0x0064, B:24:0x0099, B:28:0x00a1, B:32:0x00b4, B:36:0x00de, B:38:0x010c, B:27:0x009e, B:31:0x00b1, B:35:0x00db), top: B:70:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154 A[Catch: Exception -> 0x0164, TryCatch #0 {Exception -> 0x0164, blocks: (B:51:0x0159, B:52:0x015c, B:54:0x0160, B:45:0x0126, B:46:0x0129, B:48:0x0154, B:41:0x0111, B:42:0x0114, B:9:0x0021, B:11:0x0029, B:13:0x002d, B:17:0x0046, B:19:0x005f, B:22:0x0064, B:24:0x0099, B:28:0x00a1, B:32:0x00b4, B:36:0x00de, B:38:0x010c, B:27:0x009e, B:31:0x00b1, B:35:0x00db), top: B:70:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0158 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160 A[Catch: Exception -> 0x0164, TRY_LEAVE, TryCatch #0 {Exception -> 0x0164, blocks: (B:51:0x0159, B:52:0x015c, B:54:0x0160, B:45:0x0126, B:46:0x0129, B:48:0x0154, B:41:0x0111, B:42:0x0114, B:9:0x0021, B:11:0x0029, B:13:0x002d, B:17:0x0046, B:19:0x005f, B:22:0x0064, B:24:0x0099, B:28:0x00a1, B:32:0x00b4, B:36:0x00de, B:38:0x010c, B:27:0x009e, B:31:0x00b1, B:35:0x00db), top: B:70:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a4  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$writeDraftData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$writeDraftData$1$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<OutputStream, String, C01GZ, Continuation<? super Unit>, Object>, SuspendFunction {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(4, C1382570lyO.class, "writeSendDraftFile", "writeSendDraftFile(Ljava/io/OutputStream;Ljava/lang/String;Lcom/ss/android/ugc/aweme/tools/draftui/drafttrans/handler/SendDraftFileInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(OutputStream outputStream, String str, C01GZ c01gz, Continuation<? super Unit> continuation) {
            C1382570lyO.LIZ("send_draft_file");
            Object objLIZ = C1382580lyP.LIZ(str, new C1382610lyS("send_draft_file", c01gz), outputStream, continuation);
            if (objLIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objLIZ;
        }
    }
}
