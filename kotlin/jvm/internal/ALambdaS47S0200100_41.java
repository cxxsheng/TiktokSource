package kotlin.jvm.internal;

import X.C14WJ;
import X.C20304614Qf;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.CompressTask;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.MultiCompressExecutor$executeTasks$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS47S0200100_41 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0200100_41 aLambdaS47S0200100_41, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchRoomInfo failure: ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        ShareLiveStateController shareLiveStateController = (ShareLiveStateController) aLambdaS47S0200100_41.l1;
        shareLiveStateController.h = true;
        if (shareLiveStateController.i) {
            shareLiveStateController.LIZLLL(aLambdaS47S0200100_41.j2, (Bundle) aLambdaS47S0200100_41.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0200100_41 aLambdaS47S0200100_41, Object obj) {
        C14WJ.LIZ.addAndGet(-((int) aLambdaS47S0200100_41.j2));
        ((CompressTask) aLambdaS47S0200100_41.l1).LIZJ.invoke((C20304614Qf) obj);
        C14WJ.LIZJ.decrementAndGet();
        Handler originHandler = (Handler) aLambdaS47S0200100_41.l0;
        Intrinsics.checkNotNullParameter(originHandler, "originHandler");
        if (!C14WJ.LIZIZ.isEmpty()) {
            originHandler.post(new MultiCompressExecutor$executeTasks$1(originHandler));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0200100_41(ShareLiveStateController shareLiveStateController, long j, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareLiveStateController;
        this.j2 = j;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0200100_41(CompressTask compressTask, long j, Handler handler, int i) {
        super(1);
        this.$t = i;
        this.l1 = compressTask;
        this.j2 = j;
        this.l0 = handler;
    }
}
