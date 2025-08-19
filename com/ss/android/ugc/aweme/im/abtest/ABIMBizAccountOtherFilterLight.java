package com.ss.android.ugc.aweme.im.abtest;

import X.C1853250yDY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@ABKey("im_lite_interaction_filter_biz_account_other_scene")
/* loaded from: classes31.dex */
public final class ABIMBizAccountOtherFilterLight {
    public static final ABIMBizAccountOtherFilterLight LIZ = new ABIMBizAccountOtherFilterLight();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(264));
    public static final Set<String> LIZJ = new HashSet();
    public static final Set<String> LIZLLL = new HashSet();
    public static boolean LJ;

    public static final boolean LIZLLL() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return LIZJ(ConversationExtKt.LJIL(conversation), ConversationExtKt.LJIJ(conversation));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateUserEvent(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event.LIZLLL.getValue() & 4) == 0 || !LIZLLL()) {
            return;
        }
        IMUser iMUser = event.LIZJ;
        if (iMUser.isBusinessAccount()) {
            LIZ(iMUser.getUid(), iMUser.getSecUid());
            return;
        }
        String uid = iMUser.getUid();
        String secUid = iMUser.getSecUid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFilteredUser: secUid=");
        sb.append(secUid);
        IMLog.LIZIZ("FilterBusiness", StringBuilderCache.release(sb));
        if (uid != null && uid.length() != 0) {
            ((HashSet) LIZJ).remove(uid);
        }
        if (secUid == null || secUid.length() == 0) {
            return;
        }
        ((HashSet) LIZLLL).remove(secUid);
    }

    public static void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFilteredUser: secUid=");
        sb.append(str2);
        IMLog.LIZIZ("FilterBusiness", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            ((HashSet) LIZJ).add(str);
        }
        if (str2 != null && str2.length() != 0) {
            ((HashSet) LIZLLL).add(str2);
        }
    }

    public static boolean LIZJ(String str, String str2) {
        boolean z = false;
        if (!LIZLLL()) {
            return false;
        }
        if (PlatformAbility.LIZIZ.getAccount().getCurUser().isBusinessAccount()) {
            return true;
        }
        if (LJ) {
            if (CollectionsKt___CollectionsKt.contains(LIZJ, str) || CollectionsKt___CollectionsKt.contains(LIZLLL, str2)) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter by cache: secUid=");
            sb.append(str2);
            sb.append(", result=");
            sb.append(z);
            IMLog.LIZIZ("FilterBusiness", StringBuilderCache.release(sb));
            return z;
        }
        IMLog.i("FilterBusiness", "return DEFAULT_FILTER_RESULT");
        return false;
    }
}
