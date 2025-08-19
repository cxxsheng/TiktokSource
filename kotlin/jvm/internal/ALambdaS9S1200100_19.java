package kotlin.jvm.internal;

import X.C1745020vOz;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.ActionBarCallbackServerRoute;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WatchBallMatchResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS9S1200100_19 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1200100_19 aLambdaS9S1200100_19, Object obj) {
        WatchBallMatchResponse watchBallMatchResponse = (WatchBallMatchResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action_bar_callback do action request response = ");
        sb.append(watchBallMatchResponse);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (IMExtensionsKt.isNonNullOrEmpty(watchBallMatchResponse.LJJLIIIJLJLI())) {
            ((ActionBarCallbackServerRoute) aLambdaS9S1200100_19.l2).mobNet(false, watchBallMatchResponse.error_code, System.currentTimeMillis() - aLambdaS9S1200100_19.j3, aLambdaS9S1200100_19.s0);
            C1745020vOz.LJIIIIZZ((Context) aLambdaS9S1200100_19.l1, watchBallMatchResponse.LJJLIIIJLJLI(), 0, 12);
        } else if (((Context) aLambdaS9S1200100_19.l1) != null && !TextUtils.isEmpty(watchBallMatchResponse.getSchema())) {
            ((ActionBarCallbackServerRoute) aLambdaS9S1200100_19.l2).mobNet(true, watchBallMatchResponse.error_code, System.currentTimeMillis() - aLambdaS9S1200100_19.j3, aLambdaS9S1200100_19.s0);
            ((ActionBarCallbackServerRoute) aLambdaS9S1200100_19.l2).schemaAction((Context) aLambdaS9S1200100_19.l1, watchBallMatchResponse.getSchema());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1200100_19 aLambdaS9S1200100_19, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable th = (Throwable) obj;
        ActionBarCallbackServerRoute actionBarCallbackServerRoute = (ActionBarCallbackServerRoute) aLambdaS9S1200100_19.l2;
        if ((th instanceof ApiException) && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        actionBarCallbackServerRoute.mobNet(false, errorCode, System.currentTimeMillis() - aLambdaS9S1200100_19.j3, aLambdaS9S1200100_19.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action_bar_callback request error = ");
        sb.append(th);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        C1745020vOz.LJIIIIZZ((Context) aLambdaS9S1200100_19.l1, "网络错误，请稍后重试", 0, 12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1200100_19(ActionBarCallbackServerRoute actionBarCallbackServerRoute, long j, String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = actionBarCallbackServerRoute;
        this.j3 = j;
        this.s0 = str;
        this.l1 = context;
    }
}
