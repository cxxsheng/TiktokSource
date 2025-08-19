package kotlin.jvm.internal;

import X.C0V36;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS21S1201000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S1201000_28 aLambdaS21S1201000_28, Object obj) {
        MusicDetailInterestViewHolder.i2((MusicDetailInterestViewHolder) aLambdaS21S1201000_28.l2, (MusicDetailFragmentData) aLambdaS21S1201000_28.l1, aLambdaS21S1201000_28.i3, aLambdaS21S1201000_28.s0, ((Number) obj).intValue() + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1201000_28 aLambdaS21S1201000_28, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("设置用户休息提醒成功，休息时间:");
            sb.append(aLambdaS21S1201000_28.i3);
            ALog.i("FastTimeManagerHelper", StringBuilderCache.release(sb));
            FastTimeManagerRemindHelper.LJI((Context) aLambdaS21S1201000_28.l1, aLambdaS21S1201000_28.s0);
            Function0 function0 = (Function0) aLambdaS21S1201000_28.l2;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("设置用户休息提醒失败，参数:");
            sb2.append(aLambdaS21S1201000_28.i3);
            sb2.append(" 错误码:");
            sb2.append(baseResponse.error_code);
            sb2.append(" 错误信息:");
            sb2.append(baseResponse.message);
            ALog.i("FastTimeManagerHelper", StringBuilderCache.release(sb2));
            FastTimeManagerRemindHelper.LIZ((Context) aLambdaS21S1201000_28.l1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1201000_28 aLambdaS21S1201000_28, Object obj) {
        int i;
        BaseResponse t2 = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C0V36.LIZ(((TeenagerModePresenter) aLambdaS21S1201000_28.l2).LIZ, "updateTeenageDid success");
        if (t2.status_code == 0) {
            Lazy lazy = TeenageEERefactorExp.LIZ;
            TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(205), AFLambdaS326S0000000_28.get$arr$(206));
            Function0 function0 = (Function0) aLambdaS21S1201000_28.l1;
            if (function0 != null) {
                function0.invoke();
            }
        }
        boolean z = TeenMonitorManager.LIZ;
        int i2 = t2.status_code;
        String str = t2.status_msg;
        if (aLambdaS21S1201000_28.i3 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        TeenMonitorManager.LIZLLL(i2, i, 1, str, aLambdaS21S1201000_28.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1201000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = musicDetailInterestViewHolder;
        this.l1 = musicDetailFragmentData;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S1201000_28(TeenagerModePresenter teenagerModePresenter, TeenagerModePresenter teenagerModePresenter2, Function0<Unit> function0, int i, String str) {
        super(1);
        this.$t = str;
        this.l2 = teenagerModePresenter;
        this.l1 = teenagerModePresenter2;
        this.i3 = function0;
        this.s0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S1201000_28(int i, int i2, Context context, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i3 = i;
        this.l1 = i2;
        this.s0 = context;
        this.l2 = str;
    }
}
