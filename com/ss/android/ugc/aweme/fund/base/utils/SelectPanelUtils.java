package com.ss.android.ugc.aweme.fund.base.utils;

import X.C0MRZ;
import X.C1512350pLi;
import X.InterfaceC1512360pLj;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS63S1300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class SelectPanelUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity, String conversationId, C1512350pLi params, InterfaceC1512360pLj callback) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity.isFinishing() || StringsKt__StringsKt.isBlank(conversationId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SelectPanel invoke time: ");
            sb.append(System.currentTimeMillis());
            sb.append(", conversationId:");
            sb.append(conversationId);
            sb.append(", activity:");
            sb.append(activity.getLocalClassName());
            sb.append(", params:");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enterFrom: ");
            HashMap<String, String> map = params.LIZ;
            if (map == null || (string = map.toString()) == null) {
                string = "unknown";
            }
            sb2.append(string);
            sb2.append(", panelTitle: ");
            sb2.append(params.LIZIZ);
            sb2.append(", leftIconRes:");
            if (params.LIZJ == null) {
                str = "defaultRes";
            } else {
                str = "inputRes";
            }
            sb2.append(str);
            sb2.append(", rightIconRes:");
            sb2.append("defaultRes");
            sb.append(StringBuilderCache.release(sb2));
            C0MRZ.LIZIZ("SelectPanelUtils", StringBuilderCache.release(sb));
            callback.LIZIZ();
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(conversationId, new ALambdaS63S1300000_36(activity, conversationId, params, callback, 0), true);
    }
}
