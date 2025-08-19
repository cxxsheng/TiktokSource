package com.ss.android.ugc.aweme.teen.notice.reddot;

import X.C1305620jyH;
import Y.AObjectS83S0200000_28;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount;
import com.ss.android.ugc.aweme.teen.notice.api.TeenNoticeApi;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenNoticeCountManager implements INoticeUnreadCount {
    public static final TeenNoticeCountManager LIZ = new TeenNoticeCountManager();
    public static final MutableLiveData<Integer> LIZIZ = new MutableLiveData<>();
    public static final MutableLiveData<Integer> LIZJ = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final void clear() {
        LIZIZ.setValue(0);
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final void clearAllNoticeRedDot() {
        LIZJ.setValue(0);
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final int getCount() {
        Integer value = LIZIZ.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final void pullNoticeCount() {
        if (!C1305620jyH.LIZIZ.hasLogin()) {
            return;
        }
        TeenNoticeApi.LIZ.getClass();
        TeenNoticeApi value = TeenNoticeApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        UiExtKt.LJFF(value.queryNoticeCount(1, 1, 0, 0, 1, null, null, null, null, 0, null), null, AFLambdaS386S0000000_28.get$arr$(179));
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final void setCount(int i) {
        LIZIZ.setValue(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
    public final void LIZ(LifecycleOwner lifecycleOwner, AObjectS83S0200000_28 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ.observe(lifecycleOwner, observer);
    }
}
