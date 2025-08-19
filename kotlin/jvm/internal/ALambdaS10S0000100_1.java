package kotlin.jvm.internal;

import X.C21032085r;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS10S0000100_1 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0000100_1(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        ((Number) obj).longValue();
        return Long.valueOf(aLambdaS10S0000100_1.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        ((Number) obj).longValue();
        return Long.valueOf(aLambdaS10S0000100_1.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(aLambdaS10S0000100_1.j0 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        return Long.valueOf((aLambdaS10S0000100_1.j0 / 1000) - ((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(aLambdaS10S0000100_1.j0 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).longValue() == aLambdaS10S0000100_1.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(aLambdaS10S0000100_1.j0 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(aLambdaS10S0000100_1.j0 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(aLambdaS10S0000100_1.j0 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(((Throwable) obj).getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS10S0000100_1.j0, "/aweme/ughun/incentive/pendant_activate/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(((Throwable) obj).getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS10S0000100_1.j0, "/aweme/ughun/incentive/pendant_activate/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, true, null, false, 220, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(((Throwable) obj).getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS10S0000100_1.j0, "/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/video_task_info/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(((Throwable) obj).getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS10S0000100_1.j0, "/aweme/ughun/incentive/pendant_activate/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS10S0000100_1 aLambdaS10S0000100_1, Object obj) {
        Throwable th = (Throwable) obj;
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, false, null, false, 252, null);
        if (iDuxToastOperationMakeShowSystemToast$default != null) {
            iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS10S0000100_1.j0, "/aweme/ughun/incentive/pendant_activate/_new_user", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
