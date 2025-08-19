package kotlin.jvm.internal;

import X.C1316870kGQ;
import X.C1316930kGW;
import X.C855730Xaq;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS4S1301000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1301000_28 aLambdaS4S1301000_28, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("设置用户睡觉提醒成功，睡觉时间: ");
            sb.append(aLambdaS4S1301000_28.i4);
            ALog.i("FastTimeManagerHelper", StringBuilderCache.release(sb));
            C1316870kGQ c1316870kGQ = new C1316870kGQ(C1316930kGW.LJII((User) aLambdaS4S1301000_28.l3));
            C855730Xaq.LIZJ.LIZLLL(aLambdaS4S1301000_28.i4, c1316870kGQ.LIZ);
            FastTimeManagerRemindHelper.LJI((Context) aLambdaS4S1301000_28.l1, aLambdaS4S1301000_28.s0);
            Function0 function0 = (Function0) aLambdaS4S1301000_28.l2;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("设置用户睡觉提醒失败，参数:");
            sb2.append(aLambdaS4S1301000_28.i4);
            sb2.append(" 错误码:");
            sb2.append(baseResponse.error_code);
            sb2.append(" 错误信息:");
            sb2.append(baseResponse.message);
            ALog.i("FastTimeManagerHelper", StringBuilderCache.release(sb2));
            FastTimeManagerRemindHelper.LIZ((Context) aLambdaS4S1301000_28.l1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1301000_28 aLambdaS4S1301000_28, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            ALog.i("FastTimeManagerHelper", "打开休息提醒状态成功");
            Lazy lazy = FastTimeManagerRemindHelper.LIZ;
            int i = aLambdaS4S1301000_28.i4;
            FastTimeManagerRemindHelper.LIZLLL(i, (Context) aLambdaS4S1301000_28.l1, aLambdaS4S1301000_28.s0, new ALambdaS118S0201000_28((C1316870kGQ) aLambdaS4S1301000_28.l3, i, (Function0) aLambdaS4S1301000_28.l2, 0));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("打开休息提醒状态失败，错误码:");
            sb.append(baseResponse.error_code);
            sb.append(" 错误信息:");
            sb.append(baseResponse.message);
            ALog.i("FastTimeManagerHelper", StringBuilderCache.release(sb));
            FastTimeManagerRemindHelper.LIZ((Context) aLambdaS4S1301000_28.l1, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S1301000_28(int i, int i2, User user, Context context, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i4 = i;
        this.l3 = i2;
        this.l1 = user;
        this.s0 = context;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S1301000_28(int i, int i2, String str, Context context, C1316870kGQ c1316870kGQ, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i4 = i;
        this.s0 = i2;
        this.l1 = str;
        this.l3 = context;
        this.l2 = c1316870kGQ;
    }
}
