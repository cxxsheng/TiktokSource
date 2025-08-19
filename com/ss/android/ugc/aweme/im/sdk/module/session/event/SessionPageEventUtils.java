package com.ss.android.ugc.aweme.im.sdk.module.session.event;

import X.C1723450uqC;
import X.C1731340v2v;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1859600yNn;
import X.C1860170yOi;
import X.C1860180yOj;
import X.C1860190yOk;
import X.C1866710yZG;
import X.C482901nc;
import X.InterfaceC1858670yMI;
import X.InterfaceC1860210yOm;
import X.InterfaceC1861440yQl;
import X.InterfaceC559030LpS;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.msgfilter.RedPacketInfo;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveHintManager;
import com.ss.android.ugc.aweme.im.sdk.live.model.LiveGroupData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchMessage;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0001000_36;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class SessionPageEventUtils {
    public static final ConcurrentHashMap<String, Boolean> LIZ;
    public static final Set<String> LIZIZ;

    static {
        C1860190yOk.LIZIZ = new InterfaceC1860210yOm() { // from class: X.0yOl
            @Override // X.InterfaceC1860210yOm
            public final void onStop() {
            }
        };
        LIZ = new ConcurrentHashMap<>();
        LIZIZ = new LinkedHashSet();
    }

    public static void LJIILLIIL(String str) {
        LIZ.put(str, Boolean.TRUE);
    }

    public static boolean LIZIZ(String str) {
        return Intrinsics.areEqual(LIZ.get(str), Boolean.TRUE);
    }

    @JvmStatic
    public static final void LIZJ(Conversation conversation) {
        C482901nc.LIZIZ(new ALambdaS843S0100000_12(conversation, 154));
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        C482901nc.LIZIZ(new ALambdaS74S0001000_36(i, 2));
    }

    @JvmStatic
    public static final void LJ(C1859600yNn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C482901nc.LIZIZ(new ALambdaS867S0100000_36(params, 531));
    }

    @JvmStatic
    public static final void LJIIJ(String toUid) {
        if (toUid != null && toUid.length() != 0) {
            String strLIZ = LIZ("show_label", toUid);
            if (!LIZIZ(strLIZ)) {
                String str = C1848800y6N.LIZ;
                Intrinsics.checkNotNullParameter(toUid, "toUid");
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("to_user_id", toUid);
                c1849320y7D.LJJIFFI("enter_from", "chat_cell");
                c1849320y7D.LJJIFFI("label_tag", "relation_tag");
                C1866710yZG.LJFF("show_label", c1849320y7D.builder());
                LJIILLIIL(strLIZ);
            }
        }
    }

    public static void LJIIIZ(String str) {
        String str2;
        String anchorId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            String strLIZ = LIZ("show_redpacket_message", str);
            if (!LIZIZ(strLIZ)) {
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (conversationLJII.isSingleChat()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("is_private_chat", str2);
                c1849320y7D.LJJIFFI("conversation_id", str);
                c1849320y7D.LJJIFFI("aid", String.valueOf(C1740710vI2.LIZ()));
                c1849320y7D.LJJIFFI("params_for_special", "tppp");
                RedPacketInfo redPacketInfoLIZIZ = C1731340v2v.LIZIZ(conversationLJII);
                String orderNo = null;
                if (redPacketInfoLIZIZ != null && redPacketInfoLIZIZ.getAnchorId() != null) {
                    c1849320y7D.LJJIFFI("app_platform", "native");
                    c1849320y7D.LJIJJLI(C1740710vI2.LJII(), Constants.EXTRA_KEY_APP_VERSION);
                    if (redPacketInfoLIZIZ != null) {
                        anchorId = redPacketInfoLIZIZ.getAnchorId();
                    } else {
                        anchorId = null;
                    }
                    c1849320y7D.LJJIFFI("anchor_id", anchorId);
                    if (redPacketInfoLIZIZ != null) {
                        orderNo = redPacketInfoLIZIZ.getOrderNo();
                    }
                    c1849320y7D.LJJIFFI("envelope_order_no", orderNo);
                }
                C1866710yZG.LJFF("show_redpacket_message", c1849320y7D.builder());
                LJIILLIIL(strLIZ);
            }
        }
    }

    @JvmStatic
    public static final void LJIIZILJ(String str) {
        Conversation conversationLIZIZ;
        boolean z;
        String str2;
        if (str != null && (conversationLIZIZ = C1754620veT.LIZ(str).LIZIZ()) != null && conversationLIZIZ.getCoreInfo() != null) {
            if ((ConversationExtKt.LLIIJLIL(conversationLIZIZ) || ConversationExtKt.LLIIL(conversationLIZIZ)) && IMSongGroupLiveHintManager.LIZJ(conversationLIZIZ)) {
                LiveGroupData liveGroupData = (LiveGroupData) ((Map) IMSongGroupLiveHintManager.LJIIIIZZ.getValue()).get(str);
                String strValueOf = String.valueOf(conversationLIZIZ.getCoreInfo().getOwner());
                String conversationId = conversationLIZIZ.getConversationId();
                if (liveGroupData != null && liveGroupData.getLiveCount() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strLIZ = LIZ("livesdk_ktv_friends_group_msg_page_link_status_show", conversationId);
                if (!LIZIZ(strLIZ)) {
                    HashMap map = new HashMap();
                    map.put("group_type", "ktv");
                    map.put("owner_id", strValueOf);
                    map.put("group_id", conversationId);
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    map.put("if_status_show", str2);
                    C1866710yZG.LJFF("livesdk_ktv_friends_group_msg_page_link_status_show", map);
                    LJIILLIIL(strLIZ);
                }
            }
        }
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1860190yOk.LIZ);
        sb.append('_');
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LJFF(String str, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = LIZ("notification_notice", str);
        if (!LIZIZ(strLIZ)) {
            C1866710yZG.LJFF("notification_notice", params);
            LJIILLIIL(strLIZ);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(String str, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = LIZ("subscription_box_show", str);
        if (!LIZIZ(strLIZ)) {
            C1866710yZG.LJFF("subscription_box_show", params);
            LJIILLIIL(strLIZ);
        }
    }

    public static void LJIIIIZZ(String str, boolean z) {
        String str2;
        String anchorId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("is_private_chat", str2);
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("aid", String.valueOf(C1740710vI2.LIZ()));
        c1849320y7D.LJJIFFI("params_for_special", "tppp");
        if (conversationLJII != null) {
            RedPacketInfo redPacketInfoLIZIZ = C1731340v2v.LIZIZ(conversationLJII);
            String orderNo = null;
            if (redPacketInfoLIZIZ != null && redPacketInfoLIZIZ.getAnchorId() != null) {
                c1849320y7D.LJJIFFI("app_platform", "native");
                c1849320y7D.LJIJJLI(C1740710vI2.LJII(), Constants.EXTRA_KEY_APP_VERSION);
                if (redPacketInfoLIZIZ != null) {
                    anchorId = redPacketInfoLIZIZ.getAnchorId();
                } else {
                    anchorId = null;
                }
                c1849320y7D.LJJIFFI("anchor_id", anchorId);
                if (redPacketInfoLIZIZ != null) {
                    orderNo = redPacketInfoLIZIZ.getOrderNo();
                }
                c1849320y7D.LJJIFFI("envelope_order_no", orderNo);
            }
        }
        C1866710yZG.LJFF("click_redpacket_message", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJI(FragmentActivity activity, IMSessionInteract sessionInteract) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
        if (!EnableIMLiveShowLogRefactor.LIZ()) {
            return;
        }
        C1860180yOj c1860180yOjLJJIIJ = sessionInteract.LJJIIJ();
        Conversation conversationLJIJI = sessionInteract.LJIJI();
        if (c1860180yOjLJJIIJ.LIZJ.length() != 0 && !TextUtils.equals(c1860180yOjLJJIIJ.LIZJ, GeckoXAdapter.INVALID_BUCKET_ID)) {
            if (!sessionInteract.f) {
                return;
            }
            if (c1860180yOjLJJIIJ instanceof C1860170yOi) {
                Set<String> set = LIZIZ;
                if (!set.contains(conversationLJIJI.getConversationId())) {
                    String conversationId = conversationLJIJI.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    set.add(conversationId);
                    C1866710yZG.LJFF("chat_head_live_show", MapsKt__MapsKt.mapOf(TuplesKt.to("group_category", ConversationExtKt.LJJJI(conversationLJIJI)), TuplesKt.to("group_create_type", ConversationExtKt.LJJJJ(conversationLJIJI)), TuplesKt.to("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJIJI)), TuplesKt.to("conversation_id", conversationLJIJI.getConversationId()), TuplesKt.to("chat_type", "group"), TuplesKt.to("type", "group_live")));
                }
                InterfaceC1858670yMI live = PlatformAbility.LIZIZ.getLive();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(c1860180yOjLJJIIJ.LIZJ);
                if (longOrNull != null) {
                    live.LJIILL(activity, longOrNull.longValue(), MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", "group"), TuplesKt.to("enter_method", "im_list_group_live"), TuplesKt.to("enter_from_merge", "message")));
                    return;
                }
                return;
            }
            HashMap map = new HashMap();
            map.put("room_id", c1860180yOjLJJIIJ.LIZJ);
            map.put("anchor_id", c1860180yOjLJJIIJ.LIZLLL);
            map.put("action_type", "click");
            map.put("enter_from_merge", "message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_list_");
            sb.append(c1860180yOjLJJIIJ.LJ);
            map.put("enter_method", StringBuilderCache.release(sb));
            if (c1860180yOjLJJIIJ.LIZ == PlatformAbility.LIZIZ.getLive().LJI()) {
                map.put("livehead_status", "live");
            } else {
                map.put("livehead_status", "connect");
            }
            C1866710yZG.LJFF("livesdk_live_show", map);
            return;
        }
        LIZIZ.remove(conversationLJIJI.getConversationId());
    }

    @JvmStatic
    public static final void LJIIL(int i, String str, String hintType) {
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        String strLIZ = LIZ("im_show_stranger_message", str);
        if (!LIZIZ(strLIZ)) {
            HashMap map = new HashMap();
            if (i > 0) {
                map.put("yellow_dot", String.valueOf(1));
            } else {
                map.put("yellow_dot", String.valueOf(0));
            }
            map.put("is_hint_show", "0");
            map.put("hint_type", hintType);
            C1866710yZG.LJFF("im_show_stranger_message", map);
            LJIILLIIL(strLIZ);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(String eventName, Function0<Pair<Long, Long>> unreadInfoProvider, WorkBenchCellModel workBenchCellModel) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(unreadInfoProvider, "unreadInfoProvider");
        if (Intrinsics.areEqual("task_workbench_show", eventName)) {
            String strLIZ = LIZ("task_workbench_show", "work_bench_cell_session_id");
            if (LIZIZ(strLIZ)) {
                return;
            }
            LJIILL(eventName, unreadInfoProvider, workBenchCellModel);
            LJIILLIIL(strLIZ);
            return;
        }
        LJIILL(eventName, unreadInfoProvider, workBenchCellModel);
    }

    @JvmStatic
    public static final void LJIIJJI(String conversationId, String hintType, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        String strLIZ = LIZ("chat_cell_hint_show", conversationId);
        if (LIZIZ(strLIZ)) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJIJJLI(C1754620veT.LJ(conversationId), "to_user_id");
        c1849320y7D.LJJIFFI("hint_type", hintType);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("chat_cell_hint_show", c1849320y7D.builder());
        LJIILLIIL(strLIZ);
    }

    public static void LJIILL(String str, Function0 function0, WorkBenchCellModel workBenchCellModel) {
        String string;
        WorkBenchMessage cardsInfo;
        Integer source;
        WorkBenchMessage cardsInfo2;
        Integer missionSource;
        Pair pair;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("task_shape", "message_model");
        if (workBenchCellModel != null) {
            Integer cardType = workBenchCellModel.getCardType();
            if (cardType != null && cardType.intValue() == 1) {
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "business_task");
            } else {
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "invite_cooperation");
            }
        }
        if (function0 != null && (pair = (Pair) function0.invoke()) != null) {
            long jLongValue = ((Number) pair.getFirst()).longValue();
            long jLongValue2 = ((Number) pair.getSecond()).longValue();
            if (jLongValue > 0) {
                c1849320y7D.LJJIFFI("notice_type", "number_dot");
                c1849320y7D.LJIJJLI(jLongValue, "show_cnt");
                c1849320y7D.LJIJJLI(jLongValue + jLongValue2, "total_cnt");
            } else if (jLongValue2 > 0) {
                c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
                c1849320y7D.LJIL(0, "show_cnt");
                c1849320y7D.LJIJJLI(jLongValue + jLongValue2, "total_cnt");
            }
        }
        c1849320y7D.LJIL(C1754050vdY.LJ().LJJLIIIJJI() ? 1 : 0, "is_top");
        String string2 = null;
        if (workBenchCellModel != null && (cardsInfo2 = workBenchCellModel.getCardsInfo()) != null && (missionSource = cardsInfo2.getMissionSource()) != null) {
            string = missionSource.toString();
        } else {
            string = null;
        }
        c1849320y7D.LJJIFFI("mission_source", string);
        if (workBenchCellModel != null && (cardsInfo = workBenchCellModel.getCardsInfo()) != null && (source = cardsInfo.getSource()) != null) {
            string2 = source.toString();
        }
        c1849320y7D.LJJIFFI("source", string2);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJII(String str, int i, int i2, int i3, int i4, String cid, Function1<? super Map<String, String>, Unit> fillParam, Function0<String> highLightHint) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(fillParam, "fillParam");
        Intrinsics.checkNotNullParameter(highLightHint, "highLightHint");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cid);
        sb.append(i4);
        String strLIZ = LIZ("show_official_business_message", StringBuilderCache.release(sb));
        if (!LIZIZ(strLIZ)) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
            platformAbility.getAwemeNotice().LJJI();
            awemeNotice.LJJIJL(str, i4 - 1000, i, i2, i3, cid, fillParam, highLightHint);
            LJIILLIIL(strLIZ);
        }
    }
}
