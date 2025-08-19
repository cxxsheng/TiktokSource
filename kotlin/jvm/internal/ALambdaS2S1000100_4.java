package kotlin.jvm.internal;

import X.C08CG;
import X.C21032085r;
import X.C779860Ubl;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS2S1000100_4 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1000100_4 aLambdaS2S1000100_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("助力失败 errorMsg:");
        sb.append(th);
        C779860Ubl.LIZIZ("WechatGoldExitRules", StringBuilderCache.release(sb));
        String str = aLambdaS2S1000100_4.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S1000100_4.j1, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1000100_4 aLambdaS2S1000100_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("助力失败 errorMsg:");
        sb.append(th);
        C779860Ubl.LIZIZ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb));
        C08CG.LIZ(AFLambdaS300S0000000_4.get$arr$(999));
        String str = aLambdaS2S1000100_4.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S1000100_4.j1, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1000100_4 aLambdaS2S1000100_4, Object obj) {
        Throwable th = (Throwable) obj;
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("分享发奖失败 errorMsg:");
        sb.append(th);
        C779860Ubl.LIZIZ("WeChatTaskRulesManager", StringBuilderCache.release(sb));
        String str = aLambdaS2S1000100_4.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S1000100_4.j1, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1000100_4(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
