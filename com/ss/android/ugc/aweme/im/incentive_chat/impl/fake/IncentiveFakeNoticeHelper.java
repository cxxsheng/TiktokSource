package com.ss.android.ugc.aweme.im.incentive_chat.impl.fake;

import X.C1855450yH6;
import com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlinx.coroutines.Job;

/* loaded from: classes31.dex */
public final class IncentiveFakeNoticeHelper implements IIncentiveFakeNoticeHelper {
    public static final IncentiveFakeNoticeHelper LIZ = new IncentiveFakeNoticeHelper();

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper
    public final Job LIZ(Integer num, String str, String str2, String str3) {
        return IMGrowthAsyncExtKt.LIZJ(null, new IncentiveFakeNoticeHelper$tryShowCommonNotice$1(str2, str, num, str3, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.bytedance.im.core.model.Conversation r12, int r13, X.C1855450yH6 r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper.LIZJ(com.bytedance.im.core.model.Conversation, int, X.0yH6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper
    public final Job LIZIZ(String str, Integer num, C1855450yH6 c1855450yH6, String str2, String str3) {
        return IMGrowthAsyncExtKt.LIZJ(null, new IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1(str, num, c1855450yH6, str2, str3, null), 3);
    }
}
