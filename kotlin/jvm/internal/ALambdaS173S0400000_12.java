package kotlin.jvm.internal;

import X.C0SDQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.AbsSaveTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS173S0400000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS173S0400000_12 aLambdaS173S0400000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        ShareMsgTask shareMsgTask = (ShareMsgTask) aLambdaS173S0400000_12.l3;
        ((ArrayList) shareMsgTask.q).remove((VEImagePublishEditPresenter) aLambdaS173S0400000_12.l1);
        if (!((AtomicBoolean) aLambdaS173S0400000_12.l2).getAndSet(true)) {
            Continuation continuation = (Continuation) aLambdaS173S0400000_12.l0;
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException(message));
            Result.m1866constructorimpl(objCreateFailure);
            continuation.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS173S0400000_12 aLambdaS173S0400000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        ((AbsSaveTask) aLambdaS173S0400000_12.l3).LJIJ((VEImagePublishEditPresenter) aLambdaS173S0400000_12.l1);
        if (!((AtomicBoolean) aLambdaS173S0400000_12.l2).getAndSet(true)) {
            Continuation continuation = (Continuation) aLambdaS173S0400000_12.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Image synthetic failed, errorCode: ");
            sb.append(iIntValue);
            sb.append(", message: ");
            sb.append(message);
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException(StringBuilderCache.release(sb)));
            Result.m1866constructorimpl(objCreateFailure);
            continuation.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS173S0400000_12(ShareMsgTask shareMsgTask, ShareMsgTask shareMsgTask2, VEImagePublishEditPresenter vEImagePublishEditPresenter, AtomicBoolean atomicBoolean, Continuation<? super String> continuation) {
        super(2);
        this.$t = continuation;
        this.l3 = shareMsgTask;
        this.l1 = shareMsgTask2;
        this.l2 = vEImagePublishEditPresenter;
        this.l0 = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS173S0400000_12(AbsSaveTask absSaveTask, AbsSaveTask absSaveTask2, VEImagePublishEditPresenter vEImagePublishEditPresenter, AtomicBoolean atomicBoolean, Continuation<? super List<C0SDQ>> continuation) {
        super(2);
        this.$t = continuation;
        this.l3 = absSaveTask;
        this.l1 = absSaveTask2;
        this.l2 = vEImagePublishEditPresenter;
        this.l0 = atomicBoolean;
    }
}
