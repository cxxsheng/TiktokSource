package com.ss.android.ugc.aweme.im.streak.remind;

import X.C15NB;
import X.C15NF;
import X.C1748600vUl;
import X.C530010Kjk;
import X.C530020Kjl;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS490S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class StreakHintManager {
    public static final StreakHintManager LIZ = new StreakHintManager();
    public static final HashSet<String> LIZIZ = new HashSet<>();

    public final C530010Kjk LIZIZ() {
        return new C530010Kjk(String.valueOf(hashCode()), AFLambdaS490S0000000_34.get$arr$(0));
    }

    public final C530020Kjl LIZJ() {
        return new C530020Kjl(String.valueOf(hashCode()), AFLambdaS490S0000000_34.get$arr$(1));
    }

    public static boolean LIZLLL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "StreakHintManagerisShowed conversation is null", null, 6);
            return false;
        }
        return LIZIZ.contains(conversationId);
    }

    public static String LIZ(Conversation conversation, String str) {
        int iIntValue;
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(conversationId);
        if (c15nbLIZLLL == null) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "StreakHintManagergetFormatHintContent but streakData is null", null, 6);
            return null;
        }
        int i = c15nbLIZLLL.e;
        int i2 = c15nbLIZLLL.b;
        int i3 = c15nbLIZLLL.d;
        Integer num = c15nbLIZLLL.f;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (i2 <= 0) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "StreakHintManagergetFormatHintContent but chatDay small than 0", null, 6);
            return null;
        }
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "{NEED_DAYS}", String.valueOf(i), false, 4, (Object) null), "{KEEP_DAYS}", String.valueOf(iIntValue), false, 4, (Object) null), "{IN_PROGRESS_DAY}", String.valueOf(i3), false, 4, (Object) null), "{DAYS}", String.valueOf(i2), false, 4, (Object) null);
    }
}
