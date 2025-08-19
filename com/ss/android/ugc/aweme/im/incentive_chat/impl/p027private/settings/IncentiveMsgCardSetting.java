package com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings;

import X.C1854570yFg;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_singlechat_incentive_msg_card_config")
/* loaded from: classes50.dex */
public final class IncentiveMsgCardSetting {

    @Group(isDefault = true, value = "默认文案")
    public static final Map<String, C1854570yFg> LIZ = LIZIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(371));

    public static Map LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Invitecard_Inviting", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "待接受", "接受", null, null));
        linkedHashMap.put("Invitecard_Approved", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "已接受", "已接受", null, null));
        linkedHashMap.put("Invitecard_Expire", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "邀请需在 24 小时内接受", "邀请需在 24 小时内接受", "超时未接受", "超时未接受", null, null));
        linkedHashMap.put("Invitecard_Exit", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "活动已结束", "活动已结束", null, null));
        linkedHashMap.put("Approvecard_Exit", new C1854570yFg("我们开始聊天开红包", "我们开始聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "活动已结束", "活动已结束", null, null));
        linkedHashMap.put("Invitecard_SelfNoQuota", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "你的名额已用完", "活动名额已用完", null, null));
        linkedHashMap.put("Invitecard_PeerNoQuota", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "待接受", "对方名额已用完", null, null));
        linkedHashMap.put("Invitecard_Fallback", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "待接受", "活动暂未开放", null, null));
        linkedHashMap.put("Approvecard_Fallback", new C1854570yFg("接受已失效", "接受已失效", "暂无法和好友聊天开红包", "暂无法和好友聊天开红包", "已失效", "已失效", null, null));
        linkedHashMap.put("Approvecard_Approve", new C1854570yFg("我们开始聊天开红包", "我们开始聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "查看攻略", "查看攻略", null, null));
        linkedHashMap.put("OutSite_NotFriend", new C1854570yFg("我们开始聊天开红包", "我们开始聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "互关后开启", "互关后开启", null, null));
        linkedHashMap.put("OutSite_Expire", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "邀请需在 24 小时内接受", "邀请需在 24 小时内接受", "超时未接受", "超时未接受", null, null));
        linkedHashMap.put("OutSite_PeerNoQuota", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "待接受", "对方名额已用完", null, null));
        linkedHashMap.put("OutSite_SelfNoQuota", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "聊 7 天最高得 10 元", "聊 7 天最高得 10 元", "活动名额已用完", "活动名额已用完", null, null));
        linkedHashMap.put("Invitecard_Cancel", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "已取消邀请", "聊 7 天最高得 10 元", "已失效", "已失效", null, null));
        linkedHashMap.put("Invitecard_Inviting_Cancel", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "取消邀请对方", "聊 7 天最高得 10 元", "待接受", "接受", "aweme://im/incentive_invite_cancel?click_location=cancel_invitation", null));
        linkedHashMap.put("invitecard_non_c_account", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "企业、机构或经营账号无法参与活动", "企业、机构或经营账号无法参与活动", "本次不可参与", "本次不可参与", null, null));
        linkedHashMap.put("approvecard_non_c_account", new C1854570yFg("接受已失效", "接受已失效", "企业、机构或经营账号无法参与活动", "企业、机构或经营账号无法参与活动", "已失效", "已失效", null, null));
        linkedHashMap.put("invitecard_reverse_group", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "因规则限制，暂无法接受邀请", "因规则限制，暂无法接受邀请", "本次不可参与", "本次不可参与", null, null));
        linkedHashMap.put("approvecard_reverse_group", new C1854570yFg("接受已失效", "接受已失效", "因规则限制，暂无法参与活动", "因规则限制，暂无法参与活动", "已失效", "已失效", null, null));
        linkedHashMap.put("invitecard_overseas_ip", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "本活动仅限在中国大陆参与", "本活动仅限在中国大陆参与", "本次不可参与", "本次不可参与", null, null));
        linkedHashMap.put("approvecard_overseas_ip", new C1854570yFg("接受已失效", "接受已失效", "本活动仅限在中国大陆参与", "本活动仅限在中国大陆参与", "已失效", "已失效", null, null));
        linkedHashMap.put("invitecard_low_version", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "系统版本较低，暂无法接受邀请", "系统版本较低，暂无法接受邀请", "升级后尝试", "升级后尝试", null, null));
        linkedHashMap.put("approvecard_low_version", new C1854570yFg("我们开始聊天开红包", "我们开始聊天开红包", "系统版本较低，暂不可查看", "系统版本较低，暂不可查看", "升级后尝试", "升级后尝试", null, null));
        linkedHashMap.put("invitecard_other_reason", new C1854570yFg("邀请聊天开红包", "邀请聊天开红包", "因规则限制，暂无法接受邀请", "因规则限制，暂无法接受邀请", "本次不可参与", "本次不可参与", null, null));
        linkedHashMap.put("approvecard_other_reason", new C1854570yFg("接受已失效", "接受已失效", "因规则限制，暂无法参与活动", "因规则限制，暂无法参与活动", "已失效", "已失效", null, null));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0132 A[PHI: r6 r7 r8 r9 r10 r11
      0x0132: PHI (r6v16 java.lang.String) = (r6v10 java.lang.String), (r6v17 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r7v8 java.lang.String) = (r7v2 java.lang.String), (r7v9 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r8v8 java.lang.String) = (r8v2 java.lang.String), (r8v9 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r9v14 java.lang.String) = (r9v8 java.lang.String), (r9v15 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r10v6 java.lang.String) = (r10v0 java.lang.String), (r10v7 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r11v6 java.lang.String) = (r11v0 java.lang.String), (r11v12 java.lang.String) binds: [B:94:0x010d, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138 A[PHI: r6 r7 r8 r9 r10 r11
      0x0138: PHI (r6v11 java.lang.String) = (r6v16 java.lang.String), (r6v17 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r7v3 java.lang.String) = (r7v8 java.lang.String), (r7v9 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r8v3 java.lang.String) = (r8v8 java.lang.String), (r8v9 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r9v9 java.lang.String) = (r9v14 java.lang.String), (r9v15 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r10v1 java.lang.String) = (r10v6 java.lang.String), (r10v7 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r11v1 java.lang.String) = (r11v6 java.lang.String), (r11v12 java.lang.String) binds: [B:110:0x0136, B:108:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015b A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x015b: PHI (r6v15 java.lang.String) = (r6v11 java.lang.String), (r6v16 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r7v7 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r8v7 java.lang.String) = (r8v3 java.lang.String), (r8v8 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r9v13 java.lang.String) = (r9v9 java.lang.String), (r9v14 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r10v5 java.lang.String) = (r10v1 java.lang.String), (r10v6 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r11v5 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r12v12 java.lang.String) = (r12v6 java.lang.String), (r12v13 java.lang.String) binds: [B:124:0x0159, B:110:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0161 A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x0161: PHI (r6v14 java.lang.String) = (r6v11 java.lang.String), (r6v15 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v7 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r8v6 java.lang.String) = (r8v3 java.lang.String), (r8v7 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r9v12 java.lang.String) = (r9v9 java.lang.String), (r9v13 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r11v4 java.lang.String) = (r11v1 java.lang.String), (r11v5 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r12v11 java.lang.String) = (r12v6 java.lang.String), (r12v12 java.lang.String) binds: [B:124:0x0159, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0188 A[PHI: r1 r6 r7 r8 r9 r10 r11 r12
      0x0188: PHI (r1v2 java.lang.String) = (r1v5 java.lang.String), (r1v6 java.lang.String), (r1v8 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r6v12 java.lang.String) = (r6v14 java.lang.String), (r6v14 java.lang.String), (r6v15 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r7v4 java.lang.String) = (r7v6 java.lang.String), (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r8v4 java.lang.String) = (r8v6 java.lang.String), (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r9v10 java.lang.String) = (r9v12 java.lang.String), (r9v12 java.lang.String), (r9v13 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r10v2 java.lang.String) = (r10v4 java.lang.String), (r10v4 java.lang.String), (r10v5 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r11v2 java.lang.String) = (r11v4 java.lang.String), (r11v4 java.lang.String), (r11v5 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r12v9 java.lang.String) = (r12v11 java.lang.String), (r12v11 java.lang.String), (r12v12 java.lang.String) binds: [B:135:0x0177, B:132:0x016f, B:126:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[PHI: r6
      0x0065: PHI (r6v23 java.lang.String) = (r6v5 java.lang.String), (r6v24 java.lang.String) binds: [B:28:0x0063, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[PHI: r6
      0x006b: PHI (r6v22 java.lang.String) = (r6v5 java.lang.String), (r6v23 java.lang.String) binds: [B:28:0x0063, B:30:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e A[PHI: r6 r7
      0x008e: PHI (r6v8 java.lang.String) = (r6v22 java.lang.String), (r6v23 java.lang.String) binds: [B:44:0x008c, B:30:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r7v0 java.lang.String) = (r7v19 java.lang.String), (r7v22 java.lang.String) binds: [B:44:0x008c, B:30:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094 A[PHI: r6 r7
      0x0094: PHI (r6v21 java.lang.String) = (r6v8 java.lang.String), (r6v22 java.lang.String) binds: [B:46:0x0092, B:44:0x008c] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r7v13 java.lang.String) = (r7v0 java.lang.String), (r7v19 java.lang.String) binds: [B:46:0x0092, B:44:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7 A[PHI: r6 r7 r8
      0x00b7: PHI (r6v20 java.lang.String) = (r6v8 java.lang.String), (r6v21 java.lang.String) binds: [B:46:0x0092, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r7v12 java.lang.String) = (r7v0 java.lang.String), (r7v13 java.lang.String) binds: [B:46:0x0092, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r8v12 java.lang.String) = (r8v0 java.lang.String), (r8v18 java.lang.String) binds: [B:46:0x0092, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd A[PHI: r6 r7 r8
      0x00bd: PHI (r6v9 java.lang.String) = (r6v20 java.lang.String), (r6v21 java.lang.String) binds: [B:62:0x00bb, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r7v1 java.lang.String) = (r7v12 java.lang.String), (r7v13 java.lang.String) binds: [B:62:0x00bb, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r8v1 java.lang.String) = (r8v12 java.lang.String), (r8v18 java.lang.String) binds: [B:62:0x00bb, B:60:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0 A[PHI: r6 r7 r8 r9
      0x00e0: PHI (r6v19 java.lang.String) = (r6v9 java.lang.String), (r6v20 java.lang.String) binds: [B:76:0x00de, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r7v11 java.lang.String) = (r7v1 java.lang.String), (r7v12 java.lang.String) binds: [B:76:0x00de, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r8v11 java.lang.String) = (r8v1 java.lang.String), (r8v12 java.lang.String) binds: [B:76:0x00de, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r9v17 java.lang.String) = (r9v5 java.lang.String), (r9v18 java.lang.String) binds: [B:76:0x00de, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6 A[PHI: r6 r7 r8 r9
      0x00e6: PHI (r6v18 java.lang.String) = (r6v9 java.lang.String), (r6v19 java.lang.String) binds: [B:76:0x00de, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r7v10 java.lang.String) = (r7v1 java.lang.String), (r7v11 java.lang.String) binds: [B:76:0x00de, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r8v10 java.lang.String) = (r8v1 java.lang.String), (r8v11 java.lang.String) binds: [B:76:0x00de, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r9v16 java.lang.String) = (r9v5 java.lang.String), (r9v17 java.lang.String) binds: [B:76:0x00de, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109 A[PHI: r6 r7 r8 r9 r10
      0x0109: PHI (r6v10 java.lang.String) = (r6v18 java.lang.String), (r6v19 java.lang.String) binds: [B:92:0x0107, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r7v2 java.lang.String) = (r7v10 java.lang.String), (r7v11 java.lang.String) binds: [B:92:0x0107, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r8v2 java.lang.String) = (r8v10 java.lang.String), (r8v11 java.lang.String) binds: [B:92:0x0107, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r9v8 java.lang.String) = (r9v16 java.lang.String), (r9v17 java.lang.String) binds: [B:92:0x0107, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r10v0 java.lang.String) = (r10v13 java.lang.String), (r10v16 java.lang.String) binds: [B:92:0x0107, B:78:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f A[PHI: r6 r7 r8 r9 r10
      0x010f: PHI (r6v17 java.lang.String) = (r6v10 java.lang.String), (r6v18 java.lang.String) binds: [B:94:0x010d, B:92:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x010f: PHI (r7v9 java.lang.String) = (r7v2 java.lang.String), (r7v10 java.lang.String) binds: [B:94:0x010d, B:92:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x010f: PHI (r8v9 java.lang.String) = (r8v2 java.lang.String), (r8v10 java.lang.String) binds: [B:94:0x010d, B:92:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x010f: PHI (r9v15 java.lang.String) = (r9v8 java.lang.String), (r9v16 java.lang.String) binds: [B:94:0x010d, B:92:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x010f: PHI (r10v7 java.lang.String) = (r10v0 java.lang.String), (r10v13 java.lang.String) binds: [B:94:0x010d, B:92:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1854570yFg LIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent r12, java.lang.String r13, X.C1854570yFg r14) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveMsgCardSetting.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent, java.lang.String, X.0yFg):X.0yFg");
    }
}
