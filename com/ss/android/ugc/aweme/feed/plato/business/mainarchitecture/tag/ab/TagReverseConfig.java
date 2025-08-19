package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab;

import X.C0W61;
import X.C419901dS;
import X.C784120Uid;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_interaction_label_reverse_config")
/* loaded from: classes13.dex */
public final class TagReverseConfig {

    @Group(isDefault = true, value = "线上，不反转")
    public static final C784120Uid LIZ = new C784120Uid(false, CollectionsKt__CollectionsJVMKt.listOf(75), CollectionsKt__CollectionsJVMKt.listOf("watch_later_info_tag"), CollectionsKt__CollectionsJVMKt.listOf("reverse_exp_recommend_guide"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(596));

    public static boolean LIZ(TagReverseType type, Object obj, String str, Aweme aweme) {
        Integer num;
        Intrinsics.checkNotNullParameter(type, "type");
        if (C0W61.LIZIZ.LIZ(obj, str)) {
            IExternalShareService shareService = IMProxy.get().getShareService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit reverse, key: social_interaction_label_reverse_config, eventType: ");
            sb.append(str);
            sb.append(", id: ");
            sb.append(obj);
            shareService.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb));
            return true;
        }
        if (C419901dS.LIZIZ(type, obj, str, aweme)) {
            IExternalShareService shareService2 = IMProxy.get().getShareService();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hit feed reverse 2025, eventType: ");
            sb2.append(str);
            sb2.append(", id: ");
            sb2.append(obj);
            sb2.append('}');
            shareService2.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb2));
            return true;
        }
        boolean z = false;
        if ((!((Boolean) TagReverseExperiment.LIZ.getValue()).booleanValue() && (((C784120Uid) LIZIZ.getValue()).LIZ() || aweme == null || aweme.feedLabelShow != 2)) || !Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            num.intValue();
            List<Integer> listLIZJ = ((C784120Uid) LIZIZ.getValue()).LIZJ();
            if (listLIZJ != null && listLIZJ.contains(obj)) {
                return false;
            }
        } else if ((obj instanceof String) && obj != null) {
            Lazy lazy = LIZIZ;
            List<String> listLIZIZ = ((C784120Uid) lazy.getValue()).LIZIZ();
            if (listLIZIZ != null && listLIZIZ.contains(obj)) {
                return false;
            }
            List<String> listLIZLLL = ((C784120Uid) lazy.getValue()).LIZLLL();
            if (listLIZLLL != null && listLIZLLL.contains(obj)) {
                return false;
            }
        }
        IExternalShareService shareService3 = IMProxy.get().getShareService();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hit reverse, key: feed_interaction_label_reverse_2, eventType: ");
        sb3.append(str);
        sb3.append(", id: ");
        sb3.append(obj);
        sb3.append(", serverJudgeReverse: ");
        if (!((C784120Uid) LIZIZ.getValue()).LIZ() && aweme != null && aweme.feedLabelShow == 2) {
            z = true;
        }
        sb3.append(z);
        shareService3.LJJJJLL(null, "", "unread share tag", StringBuilderCache.release(sb3));
        return true;
    }
}
