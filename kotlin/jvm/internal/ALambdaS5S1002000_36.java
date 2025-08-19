package kotlin.jvm.internal;

import X.AbstractC1861480yQp;
import X.AbstractC1863140yTV;
import X.AnonymousClass0356;
import X.C0IR7;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C960890b0G;
import android.app.Activity;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigApi;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS5S1002000_36 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1002000_36 aLambdaS5S1002000_36, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            int i = aLambdaS5S1002000_36.i1;
            int i2 = aLambdaS5S1002000_36.i2;
            String str = aLambdaS5S1002000_36.s0;
            boolean z = false;
            if (baseResponse != null && baseResponse.error_code == 0) {
                if (i2 == 1) {
                    z = true;
                }
                EventBusWrapper.post(new C960890b0G(i, z));
                NoticeConfigApi noticeConfigApi = NoticeConfigModel.LIZ;
                AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(str);
                if (abstractC1861480yQpLJ != null && (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                    if (i2 == 1) {
                        NoticeConfigModel.LJII(i, 1, i2, ((AbstractC1863140yTV) abstractC1861480yQpLJ).n, str);
                    } else {
                        NoticeConfigModel.LJII(i, 2, i2, ((AbstractC1863140yTV) abstractC1861480yQpLJ).n, str);
                    }
                }
            } else {
                C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1002000_36 aLambdaS5S1002000_36, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            int i = aLambdaS5S1002000_36.i1;
            int i2 = aLambdaS5S1002000_36.i2;
            String str = aLambdaS5S1002000_36.s0;
            int i3 = 0;
            if (baseResponse != null && baseResponse.error_code == 0) {
                if (i == AnonymousClass0356.LIZ && IMInternalProxy.get().getB2CService().LIZIZ()) {
                    NoticeConfigApi noticeConfigApi = NoticeConfigModel.LIZ;
                    NoticeConfigModel.LIZIZ = Integer.valueOf(i2);
                }
                EventBusWrapper.post(new C0IR7(i, i2));
                NoticeConfigApi noticeConfigApi2 = NoticeConfigModel.LIZ;
                AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(str);
                if (abstractC1861480yQpLJ != null) {
                    if (i2 == 1) {
                        i3 = 50;
                    }
                    abstractC1861480yQpLJ.i = i3;
                    if (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract) {
                        ((GeneralNoticeSessionInteract) abstractC1861480yQpLJ).p.LJIL(Integer.valueOf(i2));
                    }
                    IMInternalProxy.get().getNoticeService().LJI(abstractC1861480yQpLJ);
                }
            } else {
                C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1002000_36(int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.s0 = str;
    }
}
