package kotlin.jvm.internal;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.commentv2.api.CommentResponse;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentCacheManagerNew;
import com.bytedance.android.shopping.commentv3.data.CommentCachePool;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS23S1110000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1110000_42 aLambdaS23S1110000_42, Object obj) {
        boolean z;
        CommentResponse commentResponse = (CommentResponse) obj;
        ((CommentCacheManagerNew) aLambdaS23S1110000_42.l1).LIZJ(aLambdaS23S1110000_42.z2);
        if (commentResponse != null && commentResponse.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        ((CommentCacheManagerNew) aLambdaS23S1110000_42.l1).LIZIZ(z, aLambdaS23S1110000_42.s0, commentResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1110000_42 aLambdaS23S1110000_42, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ((CommentCacheManagerNew) aLambdaS23S1110000_42.l1).LIZJ(aLambdaS23S1110000_42.z2);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentCacheManagerNew");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchCommentData, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        eCLoggerTag.e(StringBuilderCache.release(sb), th);
        ((CommentCacheManagerNew) aLambdaS23S1110000_42.l1).LIZIZ(false, aLambdaS23S1110000_42.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S1110000_42 aLambdaS23S1110000_42, Object obj) {
        boolean z;
        com.bytedance.android.shopping.commentv3.data.interfaces.CommentResponse commentResponse = (com.bytedance.android.shopping.commentv3.data.interfaces.CommentResponse) obj;
        ((CommentCachePool) aLambdaS23S1110000_42.l1).LIZJ(aLambdaS23S1110000_42.z2);
        if (commentResponse != null && commentResponse.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        ((CommentCachePool) aLambdaS23S1110000_42.l1).LIZIZ(z, aLambdaS23S1110000_42.s0, commentResponse, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S1110000_42 aLambdaS23S1110000_42, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ((CommentCachePool) aLambdaS23S1110000_42.l1).LIZJ(aLambdaS23S1110000_42.z2);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentCachePool");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        eCLoggerTag.e(StringBuilderCache.release(sb), th);
        ((CommentCachePool) aLambdaS23S1110000_42.l1).LIZIZ(false, aLambdaS23S1110000_42.s0, null, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1110000_42(CommentCacheManagerNew commentCacheManagerNew, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentCacheManagerNew;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1110000_42(CommentCachePool commentCachePool, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentCachePool;
        this.z2 = z;
        this.s0 = str;
    }
}
