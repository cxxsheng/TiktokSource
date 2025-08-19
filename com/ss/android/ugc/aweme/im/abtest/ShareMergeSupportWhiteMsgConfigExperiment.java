package com.ss.android.ugc.aweme.im.abtest;

import X.C1731290v2q;
import X.C580570Mj6;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("share_merge_support_white_msg_config")
/* loaded from: classes6.dex */
public final class ShareMergeSupportWhiteMsgConfigExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C580570Mj6 LIZ;
    public static final Lazy LIZIZ;

    static {
        C580570Mj6 c580570Mj6 = new C580570Mj6();
        c580570Mj6.LIZIZ().put("7", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("8", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("168", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("77", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("27", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("30", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("136", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("5", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("51", CollectionsKt__CollectionsKt.emptyList());
        c580570Mj6.LIZIZ().put("110", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11054, 11063}));
        LIZ = c580570Mj6;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(196));
    }

    public static boolean LIZIZ(Message message) {
        if (message == null || MessageExtKt.LJ(message)) {
            return false;
        }
        return LIZ(message.getMsgType(), C1731290v2q.LIZJ(message));
    }

    public static boolean LIZ(int i, int i2) {
        List<Integer> list;
        Lazy lazy = LIZIZ;
        List<Integer> list2 = ((C580570Mj6) lazy.getValue()).LIZ().get(String.valueOf(i));
        if ((list2 != null && list2.contains(Integer.valueOf(i2))) || (list = ((C580570Mj6) lazy.getValue()).LIZIZ().get(String.valueOf(i))) == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        return list.contains(Integer.valueOf(i2));
    }
}
