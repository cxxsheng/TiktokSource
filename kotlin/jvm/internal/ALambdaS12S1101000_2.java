package kotlin.jvm.internal;

import X.C1754050vdY;
import X.C559630LqQ;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.disturb.NoticeSettingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS12S1101000_2 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1101000_2 aLambdaS12S1101000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("net err, conversationId is ");
            sb.append(aLambdaS12S1101000_2.s0);
            sb.append(", urgeCommitType is ");
            sb.append(aLambdaS12S1101000_2.i2);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            ApiServerException apiServerException = (ApiServerException) th;
            if (IMExtensionsKt.isNonNullOrEmpty(apiServerException.getErrorMsg())) {
                DuxToast.showText((Context) aLambdaS12S1101000_2.l1, apiServerException.getErrorMsg());
            } else {
                DuxToast.showText((Context) aLambdaS12S1101000_2.l1, R.string.__res_0x7f11452a);
            }
        } else if (th != null) {
            DuxToast.showText((Context) aLambdaS12S1101000_2.l1, R.string.__res_0x7f11452a);
            C559630LqQ.LJI(th, false, true, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1101000_2 aLambdaS12S1101000_2, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            boolean z = false;
            ((NoticeSettingActivity) aLambdaS12S1101000_2.l1).b = false;
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                CommonItemView commonItemView = (CommonItemView) ((NoticeSettingActivity) aLambdaS12S1101000_2.l1)._$_findCachedViewById(R.id.ma1);
                if (aLambdaS12S1101000_2.i2 == 1) {
                    z = true;
                }
                commonItemView.setChecked(z);
            }
            if (ImCancelTopSortOptExp.LIZ() && aLambdaS12S1101000_2.i2 != 1) {
                C1754050vdY.LJ().LJJZZIII(System.currentTimeMillis(), aLambdaS12S1101000_2.s0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1101000_2(String str, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1101000_2(NoticeSettingActivity noticeSettingActivity, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = noticeSettingActivity;
        this.i2 = i;
        this.s0 = str;
    }
}
