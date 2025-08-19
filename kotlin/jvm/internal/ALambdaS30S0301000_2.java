package kotlin.jvm.internal;

import X.C1293004uz;
import X.C1293104v0;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notification.disturb.NoticeSettingActivity;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ALambdaS30S0301000_2 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0301000_2 aLambdaS30S0301000_2, Object obj) {
        boolean z;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            boolean z2 = false;
            ((NoticeSettingActivity) aLambdaS30S0301000_2.l2).c = false;
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS30S0301000_2.l0;
                int i = aLambdaS30S0301000_2.i3;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef.element = z;
                CommonItemView commonItemView = (CommonItemView) aLambdaS30S0301000_2.l1;
                if (i == 1) {
                    z2 = true;
                }
                commonItemView.setChecked(z2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0301000_2 aLambdaS30S0301000_2, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            boolean z = false;
            ((C1293004uz) aLambdaS30S0301000_2.l2).a = false;
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                ((NoticeSubscribeStruct) aLambdaS30S0301000_2.l1).LIZJ(aLambdaS30S0301000_2.i3);
                CommonItemView commonItemView = (CommonItemView) aLambdaS30S0301000_2.l0;
                if (((NoticeSubscribeStruct) aLambdaS30S0301000_2.l1).LIZIZ() != 1) {
                    z = true;
                }
                commonItemView.setChecked(z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0301000_2 aLambdaS30S0301000_2, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            boolean z = false;
            ((C1293104v0) aLambdaS30S0301000_2.l2).a = false;
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                ((NoticeSubscribeStruct) aLambdaS30S0301000_2.l1).LIZJ(aLambdaS30S0301000_2.i3);
                CommonItemView commonItemView = (CommonItemView) aLambdaS30S0301000_2.l0;
                if (((NoticeSubscribeStruct) aLambdaS30S0301000_2.l1).LIZIZ() == 1) {
                    z = true;
                }
                commonItemView.setChecked(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0301000_2(C1293104v0 c1293104v0, NoticeSubscribeStruct noticeSubscribeStruct, int i, CommonItemView commonItemView, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1293104v0;
        this.l1 = noticeSubscribeStruct;
        this.i3 = i;
        this.l0 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0301000_2(NoticeSettingActivity noticeSettingActivity, Ref.BooleanRef booleanRef, int i, CommonItemView commonItemView, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = noticeSettingActivity;
        this.l0 = booleanRef;
        this.i3 = i;
        this.l1 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0301000_2(C1293004uz c1293004uz, NoticeSubscribeStruct noticeSubscribeStruct, int i, CommonItemView commonItemView, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1293004uz;
        this.l1 = noticeSubscribeStruct;
        this.i3 = i;
        this.l0 = commonItemView;
    }
}
