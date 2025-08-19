package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.awemepushapi.PushGuideFromPsort;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public /* synthetic */ class IMPushBannerManager$showBanner$6 extends FunctionReferenceImpl implements Function1<PushGuideResponse, Unit> {
    public IMPushBannerManager$showBanner$6(Object obj) {
        super(1, obj, IMPushBannerManager.class, "doAfterRequest", "doAfterRequest(Lcom/ss/android/ugc/awemepushapi/PushGuideResponse;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PushGuideResponse pushGuideResponse) {
        invoke2(pushGuideResponse);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PushGuideResponse p0) {
        PushGuideFromPsort pushGuideFromPsort;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        IMPushBannerManager iMPushBannerManager = (IMPushBannerManager) this.receiver;
        iMPushBannerManager.getClass();
        try {
            if (p0.status_code == 0 && p0.getPushGuide() != null) {
                Map<String, Object> pushGuide = p0.getPushGuide();
                if (pushGuide != null && (pushGuideFromPsort = (PushGuideFromPsort) GsonUtil.LIZ(GsonUtil.LJIIIZ(pushGuide), PushGuideFromPsort.class)) != null) {
                    PushGuideMessage pushGuideMessage = new PushGuideMessage();
                    Double dValueOf = Double.valueOf(pushGuideFromPsort.getGroupId());
                    if (dValueOf != null) {
                        dDoubleValue = dValueOf.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    pushGuideMessage.setGroupId(dDoubleValue);
                    pushGuideMessage.setExtraStr(pushGuideFromPsort.getExtraStr());
                    if (iMPushBannerManager.LJIIJ(pushGuideMessage)) {
                        iMPushBannerManager.LJIIJJI(0);
                        iMPushBannerManager.LJII();
                    } else {
                        IMLog iMLog = IMLog.LIZ;
                    }
                }
            } else {
                iMPushBannerManager.LJIIJJI(2);
                IMLog iMLog2 = IMLog.LIZ;
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
