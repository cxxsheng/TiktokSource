package com.ss.android.ugc.aweme.familiar.notice.utils;

import X.C1024870cfS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarUnreadAvatarRequestFTDListener implements FTDListener {
    public static volatile FamiliarUnreadAvatarRequestFTDListener LIZ;

    public static FamiliarUnreadAvatarRequestFTDListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarUnreadAvatarRequestFTDListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarUnreadAvatarRequestFTDListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (i == 53) {
            FamiliarUnreadAvatarRequestHelper.LIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSocialCountResponse: source=");
            sb.append(source);
            FamiliarUnreadAvatarRequestHelper.LJFF(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(source, "familiar_apply_friend")) {
                FamiliarUnreadAvatarRequestHelper.LJFF("进入朋友页触发的红点,无需取消延迟任务");
            } else {
                FamiliarUnreadAvatarRequestHelper.LIZ("onSocialCountResponse");
            }
        }
    }
}
