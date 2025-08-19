package com.ss.android.ugc.aweme.im.compatible;

import O.O;
import X.C1723450uqC;
import X.C1737140vCH;
import X.C1748520vUd;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1837340xnt;
import X.C1846190y2A;
import X.C1848800y6N;
import X.C1848860y6T;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C559640LqR;
import X.InterfaceC1843170xxI;
import X.InterfaceC559030LpS;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class LegacyLoggerKt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(InterfaceC559030LpS iEventMapBuilder, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(iEventMapBuilder, "iEventMapBuilder");
        if (!PlatformAbility.LIZIZ.getAwemeChapter().LJI() || sharePackage == null) {
            return;
        }
        if (sharePackage.getExtras().getInt("chapter_share_index", 999) != 999) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        iEventMapBuilder.LJJIFFI("is_share_chapter", str);
    }

    @JvmStatic
    public static final void LJIIJJI(SharePackage sharePackage, List<IMContact> contactList) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Map<String, String> mapLJI = C1848800y6N.LJI(sharePackage, contactList, null);
        Bundle extras = sharePackage.getExtras();
        SerializableMap serializableMap = new SerializableMap();
        serializableMap.setMap(mapLJI);
        extras.putSerializable("vs_log_map", serializableMap);
        C1866710yZG.LJFF("vs_video_share_to_chat", C1848800y6N.LJI(sharePackage, contactList, null));
        C1866710yZG.LJFF("vs_livesdk_share_to_chat", C1848800y6N.LJI(sharePackage, contactList, null));
    }

    public static void LJIIL(C1848860y6T commentMobParams, Function1 function1) {
        String string;
        Intrinsics.checkNotNullParameter(commentMobParams, "commentMobParams");
        HashMap map = new HashMap();
        map.put("platform", commentMobParams.LJFF);
        map.put("enter_method", commentMobParams.LJI);
        map.put("chat_type", commentMobParams.LJII);
        map.put("group_type", commentMobParams.LJIIIIZZ);
        map.put("enter_from", commentMobParams.LIZ);
        map.put("group_id", commentMobParams.LIZIZ);
        map.put("comment_id", commentMobParams.LIZJ);
        map.put("to_user_id", commentMobParams.LIZLLL);
        map.put("author_id", commentMobParams.LJ);
        for (String str : commentMobParams.LJIIIZ.keySet()) {
            Object obj = commentMobParams.LJIIIZ.get(str);
            if (obj != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            map.put(str, string);
        }
        function1.invoke(map);
        C1866710yZG.LJFF("share_comment", map);
    }

    public static void LIZLLL(Bundle bundle, String str, Map map) {
        try {
            for (Map.Entry<String, String> entry : C1837340xnt.LIZIZ(bundle, str).entrySet()) {
                CharSequence charSequence = (CharSequence) map.get(entry.getKey());
                if (charSequence == null || charSequence.length() == 0) {
                    if (IMExtensionsKt.isNonNullOrEmpty(entry.getValue())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg6", "fil1mpfshpacma", "org/json/JSONException", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SHARE_ICON_FLIP, O.C("fillMobParamsFromSharePackageMap: ", e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(IMContact iMContact, JSONObject jSONObject, Bundle bundle) throws JSONException, NumberFormatException {
        long j;
        int iIsIncentiveChat;
        if (TextUtils.equals("group", C1854550yFe.LJIL(iMContact))) {
            jSONObject.put("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
        }
        jSONObject.put("chat_type", C1854550yFe.LJIL(iMContact));
        if (iMContact == null) {
            jSONObject.put("to_user_id", "null");
            jSONObject.put("conversation_id", "null");
        } else if (iMContact instanceof IMUser) {
            IMUser iMUser = (IMUser) iMContact;
            String uid = iMUser.getUid();
            if (uid != null) {
                j = Long.parseLong(uid);
            } else {
                j = 0;
            }
            jSONObject.put("to_user_id", iMUser.getUid());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iMUser.getFollowStatus());
            sb.append("");
            jSONObject.put("relation_tag", StringBuilderCache.release(sb));
            jSONObject.put("rec_type", iMUser.getRecType());
            String strLIZIZ = C1754620veT.LIZIZ(j);
            jSONObject.put("conversation_id", strLIZIZ);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(strLIZIZ);
            if (conversationLJII != null) {
                jSONObject.put("is_top_chat", conversationLJII.isStickTop() ? 1 : 0);
            }
        } else if (iMContact instanceof IMConversation) {
            jSONObject.put("conversation_id", ((IMConversation) iMContact).getConversationId());
            jSONObject.put("to_user_id", "null");
            jSONObject.put("is_top_chat", C1748520vUd.LIZ(iMContact) ? 1 : 0);
        }
        String string = bundle.getString("from_group_id");
        String string2 = bundle.getString("from_user_id");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            jSONObject.put("from_group_id", string);
            jSONObject.put("from_user_id", string2);
        } else if (!TextUtils.isEmpty(string)) {
            jSONObject.put("from_group_id", string);
        }
        String string3 = bundle.getString("repost_from_group_id");
        String string4 = bundle.getString("repost_from_user_id");
        if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
            jSONObject.put("is_reposted", ProfileManager.VERSION);
            jSONObject.put("repost_from_group_id", string3);
            jSONObject.put("repost_from_user_id", string4);
        }
        if (C1855070yGU.LIZIZ.LIZJ().LJIIL(C1846190y2A.LIZ)) {
            if (iMContact instanceof IMUser) {
                iIsIncentiveChat = ((IMUser) iMContact).isIncentiveChat();
            } else if (iMContact instanceof IMConversation) {
                iIsIncentiveChat = ((IMConversation) iMContact).isIncentiveChat();
            } else {
                iIsIncentiveChat = 0;
            }
            jSONObject.put("is_red_packet_show", iIsIncentiveChat);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(android.os.Bundle r11, com.ss.android.ugc.aweme.im.service.model.IMContact r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt.LJI(android.os.Bundle, com.ss.android.ugc.aweme.im.service.model.IMContact, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void LJII(SharePackage sharePackage, String str, List contactList) {
        int i;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (CommonExtKt.LJJIII(sharePackage)) {
            if (!contactList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : contactList) {
                    if (obj instanceof IMUser) {
                        arrayList.add(obj);
                    }
                }
                String string = C1748520vUd.LJ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)).toString();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "system_upload");
                c1849320y7D.LJJIFFI("enter_method", "system_upload");
                c1849320y7D.LJJIFFI("platform", "chat");
                c1849320y7D.LJJIFFI("conversation_id", C1748520vUd.LJ(contactList).toString());
                c1849320y7D.LJJIFFI("to_user_id", string);
                c1849320y7D.LJIL(contactList.size(), "chat_cnt");
                C1866710yZG.LJFF("share_video_to_chat_system_upload", c1849320y7D.builder());
            }
            return;
        }
        String itemType = sharePackage.getItemType();
        switch (itemType.hashCode()) {
            case -1709545048:
                if (itemType.equals("live_episode")) {
                    LJIIJJI(sharePackage, contactList);
                    break;
                }
                break;
            case -1567554875:
                if (itemType.equals("close_friend")) {
                    LJIIJ(sharePackage, str, contactList);
                    break;
                }
                break;
            case -913038159:
                if (itemType.equals("story_video") && !contactList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : contactList) {
                        if (obj2 instanceof IMUser) {
                            arrayList2.add(obj2);
                        }
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                    String string2 = C1748520vUd.LJ(mutableList).toString();
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("enter_from", "message");
                    c1849320y7D2.LJJIFFI("forward_from", sharePackage.getExtras().getString("enter_from"));
                    c1849320y7D2.LJJIFFI("to_user_id", string2);
                    c1849320y7D2.LJIL(mutableList.size(), "forward_to_private_cnt");
                    c1849320y7D2.LJIL(contactList.size() - mutableList.size(), "forward_to_group_cnt");
                    if (str != null && str.length() != 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    c1849320y7D2.LJIL(1 ^ i, "is_with_text");
                    C1866710yZG.LJFF("forward_video_to_chat", c1849320y7D2.builder());
                    break;
                }
                break;
            case -780512022:
                if (itemType.equals("music_card")) {
                    LJIIJ(sharePackage, str, contactList);
                    break;
                }
                break;
            case -493561241:
                if (itemType.equals("playlet")) {
                    LJIIJ(sharePackage, str, contactList);
                    break;
                }
                break;
            case 93227207:
                if (itemType.equals("aweme")) {
                    LJIIJ(sharePackage, str, contactList);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.os.Bundle r13, com.ss.android.ugc.aweme.sharer.ui.SharePackage r14, final org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt.LIZ(android.os.Bundle, com.ss.android.ugc.aweme.sharer.ui.SharePackage, org.json.JSONObject):void");
    }

    @JvmStatic
    public static final void LJIIJ(SharePackage sharePackage, String str, List<IMContact> contactList) {
        int i;
        String str2;
        String string;
        String str3;
        String str4;
        IMConversation iMConversation;
        Integer num;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        String string2 = sharePackage.getExtras().getString("enter_method");
        if (Intrinsics.areEqual(string2, "long_press")) {
            Bundle extras = sharePackage.getExtras();
            PlatformAbility.LIZIZ.getCommonFeed().LJJIIJZLJL();
            String string3 = extras.getString("lpp_create_group_enter_method");
            if (string3 != null) {
                string2 = string3;
            }
        } else if (!Intrinsics.areEqual(string2, "long_press_more") && !Intrinsics.areEqual(string2, "outside_share_more") && !Intrinsics.areEqual(string2, "download_more") && !Intrinsics.areEqual(string2, "share_after_publish") && !Intrinsics.areEqual(string2, "im_forward") && !Intrinsics.areEqual(string2, InterfaceC1843170xxI.LIZ) && !Intrinsics.areEqual(string2, "share_like_video") && !Intrinsics.areEqual(string2, "share_mine_video") && !Intrinsics.areEqual(string2, "click_share_to_friend") && !Intrinsics.areEqual(string2, "coin_share_video_bottom_btn")) {
            string2 = "more_button";
        }
        String str5 = "chat";
        String string4 = sharePackage.getExtras().getString("platform", "chat");
        if (!TextUtils.equals(string4, "chat_list") || Intrinsics.areEqual(sharePackage.getExtras().getString("panel_type"), "publish_share_panel")) {
            str5 = string4;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("platform", str5);
        c1849320y7D.LJJIFFI("group_id", sharePackage.getExtras().getString("aid"));
        c1849320y7D.LJJIFFI("from_group_id", sharePackage.getExtras().getString("from_group_id"));
        c1849320y7D.LJJIFFI("author_id", sharePackage.getExtras().getString("author_id"));
        c1849320y7D.LJJIFFI("enter_from", sharePackage.getExtras().getString("enter_from"));
        c1849320y7D.LJJIFFI("conversation_id", C1748520vUd.LJ(contactList).toString());
        c1849320y7D.LJIL(contactList.size(), "chat_cnt");
        c1849320y7D.LJIL(sharePackage.getExtras().getInt("aweme_type"), "aweme_type");
        if (str != null && str.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        c1849320y7D.LJIL(i ^ 1, "is_with_text");
        c1849320y7D.LJJIFFI("enter_method", string2);
        c1849320y7D.LJJIFFI("log_pb", sharePackage.getExtras().getString("log_pb"));
        c1849320y7D.LJJIFFI("to_user_id", C1748520vUd.LJIIIIZZ(contactList).toString());
        c1849320y7D.LJJIFFI("playlet_id", sharePackage.getExtras().getString("playlet_id"));
        c1849320y7D.LJJIFFI("panel_type", sharePackage.getExtras().getString("panel_type"));
        c1849320y7D.LJIL(C1748520vUd.LJI(contactList), "top_chat_cnt");
        String string5 = sharePackage.getExtras().getString("recent_share_cnt");
        String str6 = "0";
        if (string5 == null) {
            string5 = "0";
        }
        c1849320y7D.LJJIFFI("recent_share_cnt", string5);
        c1849320y7D.LJIL(platformAbility.getAccount().getCurUser().negativeSocialUserType, "negative_social_user_type");
        if (!platformAbility.getShare().isContactListContainFlow(contactList)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_flow", str2);
        if (C1737140vCH.LIZ(awemeExtractAwemeFromSharePackage)) {
            c1849320y7D.LJIIZILJ(platformAbility.getFamiliarFeed().LJFF(awemeExtractAwemeFromSharePackage));
        }
        if (awemeExtractAwemeFromSharePackage == null || (num = awemeExtractAwemeFromSharePackage.categoryDa) == null || (string = num.toString()) == null) {
            string = "null";
        }
        c1849320y7D.LJJIFFI("category_da", string);
        if (awemeExtractAwemeFromSharePackage == null || !awemeExtractAwemeFromSharePackage.isStory()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_story", str3);
        if (sharePackage.getExtras().getString("poi_id") != null) {
            c1849320y7D.LJJIFFI("poi_id", sharePackage.getExtras().getString("poi_id"));
            c1849320y7D.LJJIFFI("poi_type", sharePackage.getExtras().getString("poi_type"));
            String string6 = sharePackage.getExtras().getString("poi_city");
            if (!TextUtils.isEmpty(string6)) {
                c1849320y7D.LJJIFFI("poi_city", string6);
                String string7 = sharePackage.getExtras().getString("poi_device_samecity");
                if (TextUtils.isEmpty(string7)) {
                    if (platformAbility.getPoi().LIZ(string6)) {
                        str6 = ProfileManager.VERSION;
                    }
                    c1849320y7D.LJJIFFI("poi_device_samecity", str6);
                } else {
                    c1849320y7D.LJJIFFI("poi_device_samecity", string7);
                }
            }
            c1849320y7D.LJJIFFI("poi_label_type", sharePackage.getExtras().getString("poi_label_type"));
            c1849320y7D.LJJIFFI("poi_backend_type", sharePackage.getExtras().getString("poi_backend_type"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_type"))) {
            c1849320y7D.LJJIFFI("product_type", sharePackage.getExtras().getString("product_type"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_bizline"))) {
            c1849320y7D.LJJIFFI("product_bizline", sharePackage.getExtras().getString("product_bizline"));
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("life_share_ext"))) {
            c1849320y7D.LJJIFFI("life_share_ext", sharePackage.getExtras().getString("life_share_ext"));
        }
        LIZIZ(c1849320y7D, sharePackage);
        platformAbility.getCommonFeed().LJI();
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"im_forward", "share_like_video", "share_mine_video", "long_press", "long_press_group"}).contains(string2) && contactList.size() == 1) {
            IMContact iMContact = contactList.get(0);
            if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                str4 = "group";
            } else {
                str4 = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str4);
        }
        Map<String, String> mapBuilder = c1849320y7D.builder();
        LIZLLL(sharePackage.getExtras(), "share_icon_flip_params", mapBuilder);
        LIZLLL(sharePackage.getExtras(), "start_share_params", mapBuilder);
        mapBuilder.put("share_with_timestamp", String.valueOf(sharePackage.getExtras().getBoolean("is_select_mark_time_share") ? 1 : 0));
        C1866710yZG.LJFF("share_video_to_chat", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(org.json.JSONObject r10, com.ss.android.ugc.aweme.sharer.ui.SharePackage r11, android.os.Bundle r12, com.ss.android.ugc.aweme.im.service.model.IMContact r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt.LJ(org.json.JSONObject, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.os.Bundle, com.ss.android.ugc.aweme.im.service.model.IMContact):void");
    }

    public static void LJFF(JSONObject jSONObject, Bundle bundle, String str, boolean z, boolean z2) throws JSONException {
        String str2;
        if (C1754270vdu.LIZ().LIZ().isMtCase()) {
            str2 = "chat_head";
        } else {
            str2 = "chat_list";
        }
        String string = bundle.getString("enter_method");
        PlatformAbility.LIZIZ.getCommonFeed().LJJIIZI();
        String string2 = bundle.getString("lpp_create_group_platform");
        if (string2 != null) {
            str = string2;
        } else if ((Intrinsics.areEqual("share_after_publish", string) && bundle.getString("platform") != null && !bundle.containsKey("multi_share_panel_model")) || Intrinsics.areEqual("click_share_button_group", string)) {
            str = bundle.getString("platform");
        } else if (z) {
            str = "duoshan";
        } else if (z2) {
            str = "chat_merge";
        } else if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        jSONObject.put("platform", str);
    }

    public static void LJIIIIZZ(Bundle shareExtra, String conversationId, boolean z, boolean z2, String str, SharePackage sharePackage) {
        long jLJ;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(shareExtra, "shareExtra");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (z) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("platform", "chat");
        c1849320y7D.LJJIFFI("group_id", shareExtra.getString("aid"));
        c1849320y7D.LJJIFFI("author_id", shareExtra.getString("author_id"));
        c1849320y7D.LJJIFFI("enter_from", shareExtra.getString("enter_from"));
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        if (jLJ > 0) {
            c1849320y7D.LJIJJLI(jLJ, "to_user_id");
        }
        if (IMContact.UserSource.Flow == null) {
            str2 = "ai";
        } else if (z) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("enter_method", "more_button");
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1849320y7D.LJJIFFI("status", str3);
        c1849320y7D.LJJIFFI("error_code", str);
        if (Intrinsics.areEqual(shareExtra.getString("enter_from"), "chat")) {
            C559640LqR.LIZ(c1849320y7D, PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(sharePackage));
        }
        c1849320y7D.LJJIFFI("if_friend_search", shareExtra.getString("if_friend_search"));
        C1866710yZG.LJFF("share_video_response", c1849320y7D.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0670 A[PHI: r5
      0x0670: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:290:0x066a, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0712 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v183, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v185 */
    /* JADX WARN: Type inference failed for: r0v186, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v262, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v299 */
    /* JADX WARN: Type inference failed for: r0v300 */
    /* JADX WARN: Type inference failed for: r0v78, types: [X.0y6S] */
    /* JADX WARN: Type inference failed for: r0v94, types: [X.0e9b] */
    /* JADX WARN: Type inference failed for: r2v35, types: [X.0yZH] */
    /* JADX WARN: Type inference failed for: r2v52, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v55, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.0LpS, X.0y7D] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(android.os.Bundle r21, java.lang.String r22, boolean r23, boolean r24, com.ss.android.ugc.aweme.sharer.ui.SharePackage r25, X.C1847130y3g r26) {
        /*
            Method dump skipped, instructions count: 2041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt.LJIIIZ(android.os.Bundle, java.lang.String, boolean, boolean, com.ss.android.ugc.aweme.sharer.ui.SharePackage, X.0y3g):void");
    }

    public static void LJIILIIL(String str, String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final IMContact iMContact, final Bundle bundle) {
        String strLJJJLZIJ;
        String uid;
        String str9;
        String string;
        String string2;
        Map<String, Object> linkedHashMap;
        String string3;
        Serializable serializable = null;
        String str10 = "";
        if (iMContact instanceof IMUser) {
            uid = ((IMUser) iMContact).getUid();
            str9 = "private";
            strLJJJLZIJ = "";
        } else if (!(iMContact instanceof IMConversation)) {
            strLJJJLZIJ = "";
            uid = "";
            str9 = "";
        } else {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((IMConversation) iMContact).getConversationId());
            if (conversationLJII != null) {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            } else {
                strLJJJLZIJ = null;
            }
            str9 = "group";
            uid = "";
        }
        C1848860y6T c1848860y6T = new C1848860y6T();
        if (bundle == null || (string = bundle.getString("platform")) == null) {
            string = "chat";
        }
        c1848860y6T.LJFF = string;
        if (bundle == null || (string2 = bundle.getString("enter_method")) == null) {
            string2 = "click_share_comment";
        }
        c1848860y6T.LJI = string2;
        c1848860y6T.LJII = str9;
        if (strLJJJLZIJ == null) {
            strLJJJLZIJ = "";
        }
        c1848860y6T.LJIIIIZZ = strLJJJLZIJ;
        if (bundle != null && (string3 = bundle.getString("enter_from")) != null) {
            str10 = string3;
        }
        c1848860y6T.LIZ = str10;
        c1848860y6T.LIZIZ = str;
        c1848860y6T.LIZJ = str2;
        c1848860y6T.LJ = str3;
        c1848860y6T.LIZLLL = uid;
        if (bundle != null) {
            serializable = bundle.getSerializable("comment_mob_params");
        }
        if (!(serializable instanceof HashMap) || (linkedHashMap = (HashMap) serializable) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        c1848860y6T.LJIIIZ = linkedHashMap;
        LJIIL(c1848860y6T, new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt$mobShareComment$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String string4;
                int followStatus;
                Serializable serializable2;
                HashMap map2;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                String str11;
                IMUser iMUser;
                Map<String, String> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                it.put("emoji_id", str8);
                Bundle bundle2 = bundle;
                if (bundle2 == null || (string4 = bundle2.getString("parent_enter_from")) == null) {
                    string4 = "";
                }
                it.put("parent_enter_from", string4);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAwemeComment().LJIILIIL();
                it.put("contain_gif", str4);
                platformAbility.getAwemeComment().LJIILLIIL();
                it.put("contain_video", str6);
                platformAbility.getAwemeComment().LJJI();
                it.put("contain_image", str5);
                platformAbility.getAwemeComment().LJJIJIIJIL();
                it.put("contain_audio", str7);
                IMContact iMContact2 = iMContact;
                String string10 = null;
                if ((iMContact2 instanceof IMUser) && (iMUser = (IMUser) iMContact2) != null) {
                    followStatus = iMUser.getFollowStatus();
                } else {
                    followStatus = -1;
                }
                it.put("relation_tag", String.valueOf(followStatus));
                String str12 = str3;
                if (str12 != null) {
                    platformAbility.getAwemeComment().LJFF();
                    if (platformAbility.getAccount().LIZIZ(str12)) {
                        str11 = ProfileManager.VERSION;
                    } else {
                        str11 = "0";
                    }
                    it.put("is_author", str11);
                }
                Bundle bundle3 = bundle;
                if (bundle3 != null) {
                    platformAbility.getAwemeComment().LJIL();
                    platformAbility.getAwemeComment().LJIL();
                    Object obj = bundle3.get("sort_tags");
                    if (obj != null) {
                        string7 = obj.toString();
                    } else {
                        string7 = null;
                    }
                    it.put("sort_tags", string7);
                    platformAbility.getAwemeComment().LJJIFFI();
                    platformAbility.getAwemeComment().LJJIFFI();
                    Object obj2 = bundle3.get("parent_sort_tags");
                    if (obj2 != null) {
                        string8 = obj2.toString();
                    } else {
                        string8 = null;
                    }
                    it.put("parent_sort_tags", string8);
                    Object obj3 = bundle3.get("is_with_text");
                    if (obj3 != null) {
                        string9 = obj3.toString();
                    } else {
                        string9 = null;
                    }
                    it.put("is_with_text", string9);
                    it.put("clue_is_biz_account", String.valueOf(bundle3.get("clue_is_biz_account")));
                }
                Bundle bundle4 = bundle;
                if (bundle4 != null) {
                    serializable2 = bundle4.getSerializable(MiPushMessage.KEY_EXTRA);
                } else {
                    serializable2 = null;
                }
                if ((serializable2 instanceof HashMap) && (map2 = (HashMap) serializable2) != null) {
                    platformAbility.getAwemeComment().LJI();
                    platformAbility.getAwemeComment().LJI();
                    Object obj4 = map2.get("inner_pic_inflow");
                    if (obj4 != null) {
                        string5 = obj4.toString();
                    } else {
                        string5 = null;
                    }
                    it.put("inner_pic_inflow", string5);
                    platformAbility.getAwemeComment().LJIILJJIL();
                    platformAbility.getAwemeComment().LJIILJJIL();
                    Object obj5 = map2.get("is_pic_inflow");
                    if (obj5 != null) {
                        string6 = obj5.toString();
                    } else {
                        string6 = null;
                    }
                    it.put("is_pic_inflow", string6);
                    platformAbility.getAwemeComment().LJIIIIZZ();
                    platformAbility.getAwemeComment().LJIIIIZZ();
                    Object obj6 = map2.get("inflow_icon_position");
                    if (obj6 != null) {
                        string10 = obj6.toString();
                    }
                    it.put("inflow_icon_position", string10);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
