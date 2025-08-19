package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab;

import X.C0W61;
import X.C784110Uic;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_bottom_button_reverse_config")
/* loaded from: classes13.dex */
public final class BottomActionReverseConfig {

    @Group(isDefault = true)
    public static final C784110Uic LIZ = new C784110Uic(false, CollectionsKt__CollectionsJVMKt.listOf(38), null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(592));

    public static boolean LIZ(Aweme aweme, String str, String str2) {
        List<String> list;
        List<String> list2;
        if (str != null && Intrinsics.areEqual(str2, "homepage_hot") && aweme != null) {
            FeedComponentHideCtrl feedComponentHideCtrl = aweme.feedComponentHideCtrl;
            if (feedComponentHideCtrl != null && (list2 = feedComponentHideCtrl.hideBtnList) != null && list2.contains(str)) {
                return true;
            }
            FeedComponentHideCtrl feedComponentHideCtrl2 = aweme.feedComponentHideCtrl;
            if (feedComponentHideCtrl2 != null && (list = feedComponentHideCtrl2.showBtnList) != null && (!list.isEmpty()) && !list.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme, Integer num, String str, String str2) {
        boolean z;
        List<Integer> listLIZ;
        if (C0W61.LIZIZ.LIZLLL(num, str)) {
            IExternalShareService shareService = IMProxy.get().getShareService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit reverse, key: social_bottom_button_reverse_config, eventType: ");
            sb.append(str);
            sb.append(", id: ");
            sb.append(num);
            shareService.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb));
            return true;
        }
        if (LIZ(aweme, str2, str)) {
            IExternalShareService shareService2 = IMProxy.get().getShareService();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hit reverse, key: feed_bottom_button_reverse_config, eventType: ");
            sb2.append(str);
            sb2.append(", id: ");
            sb2.append(num);
            sb2.append(", btnName: ");
            sb2.append(str2);
            shareService2.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb2));
            return true;
        }
        boolean zBooleanValue = ((Boolean) BottomActionReverseExp.LIZ.getValue()).booleanValue();
        Lazy lazy = LIZIZ;
        if (!((C784110Uic) lazy.getValue()).LIZIZ() && aweme != null && aweme.feedButtonShow == 2) {
            z = true;
        } else {
            z = false;
        }
        if ((!zBooleanValue && !z) || !Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        if (aweme != null && aweme.isAd()) {
            return false;
        }
        if (num != null && (listLIZ = ((C784110Uic) lazy.getValue()).LIZ()) != null && listLIZ.contains(num)) {
            return false;
        }
        IExternalShareService shareService3 = IMProxy.get().getShareService();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hit reverse, key: feed_bottom_button_reverse, eventType: ");
        sb3.append(str);
        sb3.append(", id: ");
        sb3.append(num);
        sb3.append(", btnName: ");
        sb3.append(str2);
        sb3.append(", serverJudgeReverse: ");
        sb3.append(z);
        shareService3.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb3));
        return true;
    }
}
