package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("im_incentive_msg_push_hint")
/* loaded from: classes2.dex */
public final class IncentiveChatCardHintSetting {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("approve_push_or_hint", "我们一起聊天开红包"), TuplesKt.to("invite_sender_push_or_hint", "邀请对方一起聊天开红包"), TuplesKt.to("invite_receiver_push_or_hint", "邀你一起聊天开红包"), TuplesKt.to("new_group_approve_push_or_hint", "我们一起来聊天开宝箱"), TuplesKt.to("new_group_invite_sender_hint", "邀请群友一起聊天开宝箱"), TuplesKt.to("new_group_invite_receiver_hint", "邀请你和群友一起聊天开宝箱"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(259));

    public static Map LIZJ() {
        return (Map) LIZIZ.getValue();
    }

    public static String LIZ(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                String str = (String) LIZJ().get("new_group_invite_sender_hint");
                if (str == null) {
                    return LIZ.get("new_group_invite_sender_hint");
                }
                return str;
            }
            String str2 = (String) LIZJ().get("new_group_invite_receiver_hint");
            if (str2 == null) {
                return LIZ.get("new_group_invite_receiver_hint");
            }
            return str2;
        }
        String str3 = (String) LIZJ().get("new_group_approve_push_or_hint");
        if (str3 == null) {
            return LIZ.get("new_group_approve_push_or_hint");
        }
        return str3;
    }

    public static String LIZIZ(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                String str = (String) LIZJ().get("invite_sender_push_or_hint");
                if (str == null) {
                    return LIZ.get("invite_sender_push_or_hint");
                }
                return str;
            }
            String str2 = (String) LIZJ().get("invite_receiver_push_or_hint");
            if (str2 == null) {
                return LIZ.get("invite_receiver_push_or_hint");
            }
            return str2;
        }
        String str3 = (String) LIZJ().get("approve_push_or_hint");
        if (str3 == null) {
            return LIZ.get("approve_push_or_hint");
        }
        return str3;
    }
}
