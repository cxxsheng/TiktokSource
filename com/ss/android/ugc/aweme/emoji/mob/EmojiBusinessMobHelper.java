package com.ss.android.ugc.aweme.emoji.mob;

import X.C1711430uWo;
import X.C1739000vFH;
import X.C1739020vFJ;
import X.C1739050vFM;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1727580uwr;
import X.InterfaceC1739030vFK;
import X.InterfaceC1866720yZH;
import X.InterfaceC559030LpS;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class EmojiBusinessMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(208));
    public static final HashSet<Integer> LIZIZ = new HashSet<>();
    public static boolean LIZJ;

    @JvmStatic
    public static final void LIZIZ() {
        if (SettingsManager.getInstance().getIntValue("im_general_emoji_show_mob_opt", 1) == 1) {
            LIZIZ.clear();
            LIZJ = false;
        }
    }

    @JvmStatic
    public static final void LJJIIJ() {
        HashMap map = new HashMap();
        map.put("status", "0");
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("upload_emoji", map);
    }

    public static String LJI(EmojiChooseParams emojiChooseParams) {
        if (emojiChooseParams != null) {
            int callerType = emojiChooseParams.getCallerType();
            if (callerType == 0) {
                return "chat";
            }
            if (1 == callerType) {
                return UGCMonitor.EVENT_COMMENT;
            }
            if (2 == callerType) {
                return "danmaku";
            }
            if (4 == callerType) {
                return "share_panel";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final void LJIILLIIL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        mobEvent.onEventV3("favorite_emoji_delete", c1849320y7DLJI.builder());
    }

    @JvmStatic
    public static final void LJIJI(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("action_type", actionType);
        mobEvent.onEventV3("gif_search", c1849320y7DLJI.builder());
    }

    @JvmStatic
    public static final void LJJ(C1739000vFH mobParams) {
        String str;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (mobParams.LIZIZ) {
            str = "chat";
        } else {
            str = UGCMonitor.EVENT_COMMENT;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", str);
        String str2 = mobParams.LJ;
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("tab_name", str2);
        c1849320y7DLJI.LJJIFFI("chat_type", mobParams.LJIIJ);
        mobEvent.onEventV3("long_press_preview_emoji", c1849320y7DLJI.builder());
    }

    @JvmStatic
    public static final void LIZLLL(EmojiChooseParams params) {
        boolean z;
        String enterFrom;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getCallerType() == 0) {
            z = true;
        } else {
            z = false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        String chatType = null;
        String str = "chat";
        if (z) {
            enterFrom = "chat";
        } else {
            EmojiExtParams emojiExtParams = params.extParams;
            if (emojiExtParams != null) {
                enterFrom = emojiExtParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
        }
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        if (!z) {
            str = UGCMonitor.EVENT_COMMENT;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str);
        EmojiExtParams emojiExtParams2 = params.extParams;
        if (emojiExtParams2 != null) {
            chatType = emojiExtParams2.getChatType();
        }
        c1849320y7DLJI.LJJIFFI("chat_type", chatType);
        mobEvent.onEventV3("enter_emoji_store", c1849320y7DLJI.builder());
    }

    public static void LJIIIIZZ(C1739000vFH mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        String str = mobParams.LJIIJ;
        if (str != null && str.length() > 0) {
            c1849320y7DLJI.LJJIFFI("chat_type", mobParams.LJIIJ);
        }
        String str2 = mobParams.LJIIIIZZ;
        if (str2 != null && str2.length() > 0) {
            c1849320y7DLJI.LJJIFFI("conversation_id", mobParams.LJIIIIZZ);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LIZ)) {
            c1849320y7DLJI.LJJIFFI("enter_from", mobParams.LIZ);
        }
        long j = mobParams.LJIIJJI;
        if (j > 0) {
            c1849320y7DLJI.LJIJJLI(j, "to_user_id");
        }
        long j2 = mobParams.LJIILIIL;
        if (j2 > 0) {
            c1849320y7DLJI.LJIJJLI(j2, "emoji_id");
        }
        long j3 = mobParams.LJIILJJIL;
        if (j3 > 0) {
            c1849320y7DLJI.LJIJJLI(j3, "emoji_set_id");
        }
        c1849320y7DLJI.LJJIFFI("enter_method", mobParams.LIZLLL);
        platformAbility.getMobEvent().onEventV3("audio_emoji_play", c1849320y7DLJI.builder());
    }

    public static void LJIIL(C1739000vFH mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", mobParams.LIZ);
        c1849320y7DLJI.LJJIFFI("enter_method", "favorite_recommend");
        c1849320y7DLJI.LJJIFFI("chat_type", mobParams.LJIIJ);
        c1849320y7DLJI.LJJIFFI("conversation_id", mobParams.LJIIIIZZ);
        c1849320y7DLJI.LJIJJLI(mobParams.LJIIJJI, "to_user_id");
        Object obj = ((LinkedHashMap) mobParams.LJJIIJZLJL).get("action_type");
        if (obj == null) {
            obj = "";
        }
        c1849320y7DLJI.LJI(obj, "action_type");
        platformAbility.getMobEvent().onEventV3("favorite_recommend_emoji_action", c1849320y7DLJI.builder());
    }

    public static void LJIJJLI(HashMap ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        String str = (String) MapsKt__MapsKt.getValue(ext, "chat_type");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("chat_type", str);
        String str3 = (String) MapsKt__MapsKt.getValue(ext, "enter_from");
        if (str3 == null) {
            str3 = "";
        }
        c1849320y7DLJI.LJJIFFI("enter_from", str3);
        String str4 = (String) MapsKt__MapsKt.getValue(ext, "emoji_type");
        if (str4 == null) {
            str4 = "";
        }
        c1849320y7DLJI.LJJIFFI("emoji_type", str4);
        String str5 = (String) MapsKt__MapsKt.getValue(ext, "to_user_id");
        if (str5 == null) {
            str5 = "";
        }
        c1849320y7DLJI.LJJIFFI("to_user_id", str5);
        String str6 = (String) MapsKt__MapsKt.getValue(ext, "conversation_id");
        if (str6 == null) {
            str6 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str6);
        String str7 = (String) MapsKt__MapsKt.getValue(ext, "is_self_send");
        if (str7 != null) {
            str2 = str7;
        }
        c1849320y7DLJI.LJJIFFI("is_self_send", str2);
        platformAbility.getMobEvent().onEventV3("im_emoji_add_button_show", c1849320y7DLJI.builder());
    }

    public static void LJJI(Map extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        HashMap map = (HashMap) extraParams;
        if (IMExtensionsKt.isNonNullOrEmpty((String) map.get("reorder_info"))) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("reorder_info", (String) map.get("reorder_info"));
        }
        if (IMExtensionsKt.isNonNullOrEmpty((String) map.get("emoji_set_id"))) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("emoji_set_id", (String) map.get("emoji_set_id"));
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("action_type", (String) map.get("action_type"));
        c1849320y7D.LJJIFFI("params_for_special", "hamlet");
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("edit_emoji_shop", c1849320y7D.builder());
    }

    public static String LJJIII(Integer num) {
        if (num != null) {
            if (num.intValue() == 2) {
                return "favorite_emoji";
            }
            if (num.intValue() == 1) {
                return "system_emoji";
            }
            if (num.intValue() == 12) {
                return "lite_emoji";
            }
            if (num.intValue() == 11) {
                return "xemoji";
            }
            if (num.intValue() == 15) {
                return "avatar";
            }
            if (num.intValue() == 16) {
                return "duet_avatar";
            }
            if (num.intValue() == 13) {
                return "store_emoji";
            }
            if (num.intValue() != 14) {
                if (num.intValue() == 18) {
                    return "ai_emoji";
                }
                if (num.intValue() == 20) {
                    return "audio_emoji";
                }
                if (num.intValue() != 21) {
                    if (num.intValue() == 22) {
                        return "bullet_comment_emoji";
                    }
                    return "";
                }
                return "recommended_emoji";
            }
            return "recommended_emoji";
        }
        return "";
    }

    public static void LJIIJJI(C1739050vFM param, String actionType) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("action_type", actionType);
        c1849320y7DLJI.LJJIFFI("search_query", param.LIZ);
        c1849320y7DLJI.LJIL(param.LIZJ, "search_rank");
        c1849320y7DLJI.LJJIFFI("tag_type", param.LIZIZ);
        platformAbility.getMobEvent().onEventV3("search_tag", c1849320y7DLJI.builder());
    }

    public static void LJIILL(String enterFrom, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_new", str);
        mobEvent.onEventV3("add_to_emoji", c1849320y7DLJI.builder());
    }

    @JvmStatic
    public static final void LJIJJ(String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("action_type", actionType);
        if (str != null && str.length() > 0) {
            c1849320y7DLJI.LJJIFFI("search_keyword", str);
        }
        platformAbility.getMobEvent().onEventV3("gif_search", c1849320y7DLJI.builder());
    }

    public static void LIZ(InterfaceC1727580uwr event, Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("enter_from", "enter_method");
        for (Map.Entry entry : params.entrySet()) {
            if (!listMutableListOf.contains(entry.getKey())) {
                event.LIZJ((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static String LJ(int i, BaseEmoji baseEmoji) {
        Emoji detailEmoji;
        Emoji detailEmoji2;
        if (i != 1) {
            if (i != 6) {
                if (i != 8) {
                    if (i != 10) {
                        if (i != 20) {
                            if (i != 24) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 16) {
                                            if (i != 17) {
                                                return "";
                                            }
                                            return "avatar";
                                        }
                                        return "search";
                                    }
                                    return "gif";
                                }
                                if (baseEmoji != null && (detailEmoji2 = baseEmoji.getDetailEmoji()) != null && detailEmoji2.getStickerType() == 2) {
                                    return "favorite";
                                }
                                return "favorite_recommend";
                            }
                            return "audio_emoji";
                        }
                        return "similar_reply";
                    }
                    if (baseEmoji != null && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getStickerType() == 23) {
                        return "monster";
                    }
                    return "store";
                }
                return "lite";
            }
            if (ABIMEmojiMobOpt.LIZ()) {
                return "xmoji";
            }
            return "selfile";
        }
        if (baseEmoji != null && baseEmoji.LJIIJ == 2) {
            return "system_recent";
        }
        return "system_total";
    }

    public static void LJIL(String enterMethod, Map logMap) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", (String) logMap.get("enter_from"));
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("tab_name", (String) logMap.get("tab_name"));
        c1849320y7D.LJJIFFI("chat_type", (String) logMap.get("chat_type"));
        c1849320y7D.LJJIFFI("conversation_id", (String) logMap.get("conversation_id"));
        c1849320y7D.LJJIFFI("to_user_id", (String) logMap.get("to_user_id"));
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("change_emoji_panel_height", c1849320y7D.builder());
    }

    @JvmStatic
    public static final String LJII(Integer num, Integer num2) {
        if (num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            return "system";
        }
        if (num.intValue() == 3) {
            return "favorite";
        }
        if (num.intValue() == 4) {
            return "gif";
        }
        if (num.intValue() == 6) {
            return "xmoji";
        }
        if (num.intValue() == 17) {
            return "avatar";
        }
        if (num.intValue() == 7 || num.intValue() == 8) {
            return "lite_emoji";
        }
        if (num.intValue() == 10) {
            if (num2 != null) {
                if (num2.intValue() == 18) {
                    return "ai_emoji";
                }
                if (num2.intValue() == 23) {
                    return "monster";
                }
                return "stores";
            }
            return "stores";
        }
        if (num.intValue() == 23) {
            return "ai_producer";
        }
        if (num.intValue() == 24) {
            return "audio_emoji";
        }
        return "others";
    }

    public static String LJFF(int i, BaseEmoji baseEmoji, Integer num) {
        Emoji detailEmoji;
        Emoji detailEmoji2;
        AudioEmoji audioEmoji;
        if (i != 1) {
            if (i != 12) {
                if (i != 17) {
                    if (i != 3) {
                        if (i != 4) {
                            Emoji detailEmoji3 = null;
                            switch (i) {
                                case 6:
                                    return "xmoji";
                                case 7:
                                case 8:
                                    return "lite_emoji";
                                case 9:
                                    return "others";
                                case 10:
                                    if ((num == null && (baseEmoji == null || (detailEmoji2 = baseEmoji.getDetailEmoji()) == null || (num = Integer.valueOf(detailEmoji2.getStickerType())) == null)) || num.intValue() != 18) {
                                        return "store_emoji";
                                    }
                                    return "ai_emoji";
                                default:
                                    switch (i) {
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            return "ai_art";
                                        case 24:
                                            if (baseEmoji != null) {
                                                detailEmoji3 = baseEmoji.getDetailEmoji();
                                            }
                                            if ((detailEmoji3 instanceof AudioEmoji) && (audioEmoji = (AudioEmoji) detailEmoji3) != null && audioEmoji.isUgc() == 0) {
                                                return "system_audio_emoji";
                                            }
                                            return "audio_emoji";
                                        case MotionEventCompat.AXIS_TILT /* 25 */:
                                            return "vip_emoji";
                                        default:
                                            return "";
                                    }
                            }
                        }
                        return "recommend_emoji";
                    }
                    if (baseEmoji != null && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getStickerType() == 2) {
                        return "favorite_emoji";
                    }
                    return "recommended_emoji";
                }
                return "avatar";
            }
            return "recommended_emoji";
        }
        return "system";
    }

    public static void LJIIZILJ(String str, String eventName, HashMap mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, (String) mobParams.get(Scene.SCENE_SERVICE));
        c1849320y7D.LJJIFFI("enter_from", (String) mobParams.get("enter_from"));
        if (str != null && str.length() != 0) {
            c1849320y7D.LJJIFFI("duration", str);
        }
        if (mobParams.get("chat_type") != null) {
            c1849320y7D.LJJIFFI("chat_type", (String) mobParams.get("chat_type"));
        }
        if (mobParams.get("conversation_id") != null) {
            c1849320y7D.LJJIFFI("conversation_id", (String) mobParams.get("conversation_id"));
        }
        if (mobParams.get("to_user_id") != null) {
            c1849320y7D.LJJIFFI("to_user_id", (String) mobParams.get("to_user_id"));
        }
        if (mobParams.get("group_category") != null) {
            c1849320y7D.LJJIFFI("group_category", (String) mobParams.get("group_category"));
        }
        if (mobParams.get("group_user_cnt") != null) {
            c1849320y7D.LJJIFFI("group_user_cnt", (String) mobParams.get("group_user_cnt"));
        }
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(eventName, c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJJIFFI(int i, String enterFrom, int i2, Resources resources) {
        Long lValueOf;
        String str;
        String secUid;
        Author author;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (resources != null) {
            lValueOf = Long.valueOf(resources.getId());
        } else {
            lValueOf = null;
        }
        c1849320y7DLJI.LJI(lValueOf, "emoji_set_id");
        if (i == 0) {
            str = "chat";
        } else {
            str = UGCMonitor.EVENT_COMMENT;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str);
        c1849320y7DLJI.LJIL(i2, "rank");
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        if (resources == null || (author = resources.getAuthor()) == null || (secUid = author.getSecUid()) == null) {
            secUid = "";
        }
        c1849320y7DLJI.LJJIFFI("emoji_author_id", secUid);
        mobEvent.onEventV3("store_emoji_show", c1849320y7DLJI.builder());
    }

    @JvmStatic
    public static final void LJJII(Integer num, String source, String scene, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = LIZ;
        Object obj = ((ConcurrentHashMap) lazy.getValue()).get(source);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        ((ConcurrentHashMap) lazy.getValue()).put(source, bool);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("source", source);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, scene);
        if (str != null) {
            c1849320y7DLJI.LJJIFFI("emoji_text", str);
        }
        if (num != null) {
            c1849320y7DLJI.LJIL(num.intValue(), "preload_state");
        }
        mobEvent.onEventV3("little_emoticon_lost", c1849320y7DLJI.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025 A[PHI: r3
      0x0025: PHI (r3v7 java.lang.Object) = (r3v0 java.lang.Object), (r3v18 java.lang.Object), (r3v19 java.lang.Object) binds: [B:183:0x02f9, B:7:0x0023, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0193  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(int r11, X.C1739000vFH r12, com.ss.android.ugc.aweme.emoji.base.BaseEmoji r13, int r14) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper.LJIIIZ(int, X.0vFH, com.ss.android.ugc.aweme.emoji.base.BaseEmoji, int):void");
    }

    @JvmStatic
    public static final void LIZJ(long j, String from, String str, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(from, "from");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", from);
        c1849320y7DLJI.LJIJJLI(j, "emoji_set_id");
        if (z) {
            str3 = "chat";
        } else {
            str3 = UGCMonitor.EVENT_COMMENT;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str3);
        if (str != null) {
            c1849320y7DLJI.LJJIFFI("enter_method", str);
        }
        if (str2 != null) {
            c1849320y7DLJI.LJJIFFI("chat_type", str2);
        }
        platformAbility.getMobEvent().onEventV3("enter_emoji_detail", c1849320y7DLJI.builder());
    }

    public static void LJIJ(String str, String status, Map logMap, boolean z, boolean z2) {
        Long longOrNull;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        boolean zLIZ = ABIMEmojiMobOpt.LIZ();
        String str2 = ProfileManager.VERSION;
        String str3 = "chat";
        if (zLIZ) {
            String str4 = (String) logMap.get("enter_from");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) logMap.get("enter_method");
            if (str5 == null) {
                str5 = "";
            }
            C1711430uWo c1711430uWoLIZ = IMInternalProxy.get().getMobService().LIZ("favorite_emoji_add_confirm", str4, str5);
            if (!z) {
                str3 = UGCMonitor.EVENT_COMMENT;
            }
            c1711430uWoLIZ.LIZJ(Scene.SCENE_SERVICE, str3);
            c1711430uWoLIZ.LIZJ("status", status);
            if (!z2) {
                str2 = "0";
            }
            c1711430uWoLIZ.LIZJ("is_new", str2);
            String str6 = (String) logMap.get("conversation_id");
            if (str6 == null) {
                str6 = "";
            }
            c1711430uWoLIZ.LIZJ("conversation_id", str6);
            c1711430uWoLIZ.LIZJ("emoji_source", (String) logMap.get("emoji_source"));
            c1711430uWoLIZ.LIZJ("emoji_type", (String) logMap.get("emoji_type"));
            String str7 = (String) logMap.get("emoji_id");
            if (str7 == null) {
                str7 = "";
            }
            c1711430uWoLIZ.LIZJ("emoji_id", str7);
            String str8 = (String) logMap.get("emoji_set_id");
            if (str8 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str8)) != null) {
                long jLongValue = longOrNull2.longValue();
                if (jLongValue != -1 && jLongValue != 0) {
                    c1711430uWoLIZ.LIZJ("emoji_set_id", (String) logMap.get("emoji_set_id"));
                }
            }
            if (IMExtensionsKt.isNonNullOrEmpty((String) logMap.get("emoji_from"))) {
                c1711430uWoLIZ.LIZJ("emoji_from", (String) logMap.get("emoji_from"));
            }
            if (z) {
                c1711430uWoLIZ.LIZJ("chat_type", (String) logMap.get("chat_type"));
            }
            if (str != null && IMExtensionsKt.isNonNullOrEmpty(str)) {
                c1711430uWoLIZ.LJ(IMInternalProxy.get().getMobService().LJFF(str));
            }
            c1711430uWoLIZ.report();
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (!z) {
            str3 = UGCMonitor.EVENT_COMMENT;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str3);
        c1849320y7DLJI.LJJIFFI("status", status);
        if (!z2) {
            str2 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_new", str2);
        String str9 = (String) logMap.get("chat_type");
        if (str9 == null) {
            str9 = "";
        }
        c1849320y7DLJI.LJJIFFI("chat_type", str9);
        String str10 = (String) logMap.get("conversation_id");
        if (str10 == null) {
            str10 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str10);
        String str11 = (String) logMap.get("to_user_id");
        if (str11 == null) {
            str11 = "";
        }
        c1849320y7DLJI.LJJIFFI("to_user_id", str11);
        c1849320y7DLJI.LJJIFFI("emoji_source", (String) logMap.get("emoji_source"));
        c1849320y7DLJI.LJJIFFI("enter_from", (String) logMap.get("enter_from"));
        c1849320y7DLJI.LJJIFFI("emoji_type", (String) logMap.get("emoji_type"));
        c1849320y7DLJI.LJJIFFI("enter_method", (String) logMap.get("enter_method"));
        c1849320y7DLJI.LJJIFFI("enter_from", (String) logMap.get("enter_from"));
        String str12 = (String) logMap.get("emoji_id");
        if (str12 == null) {
            str12 = "";
        }
        c1849320y7DLJI.LJJIFFI("emoji_id", str12);
        String str13 = (String) logMap.get("emoji_set_id");
        if (str13 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str13)) != null) {
            long jLongValue2 = longOrNull.longValue();
            if (jLongValue2 != -1 && jLongValue2 != 0) {
                c1849320y7DLJI.LJJIFFI("emoji_set_id", (String) logMap.get("emoji_set_id"));
            }
        }
        if (IMExtensionsKt.isNonNullOrEmpty((String) logMap.get("emoji_from"))) {
            c1849320y7DLJI.LJJIFFI("emoji_from", (String) logMap.get("emoji_from"));
        }
        if (z) {
            c1849320y7DLJI.LJJIFFI("chat_type", (String) logMap.get("chat_type"));
        }
        mobEvent.onEventV3("favorite_emoji_add_confirm", c1849320y7DLJI.builder());
    }

    public static void LJIIJ(int i, C1739000vFH mobParams, int i2, BaseEmoji baseEmoji, int i3, boolean z, boolean z2, boolean z3, int i4) {
        long id;
        Long lValueOf;
        String displayName;
        String authorId;
        String stickerInfoSource;
        Integer numValueOf;
        String stickerInfoSource2;
        Long lValueOf2;
        String authorId2;
        Long longOrNull;
        if ((i4 & 64) != 0) {
            z2 = true;
        }
        if ((i4 & 128) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (baseEmoji != null) {
            if (!z3 && !baseEmoji.LIZ()) {
                return;
            }
            Emoji detailEmoji = baseEmoji.getDetailEmoji();
            if (detailEmoji != null) {
                String singleHeyCanId = detailEmoji.getSingleHeyCanId();
                if (singleHeyCanId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId)) != null) {
                    id = longOrNull.longValue();
                } else {
                    id = detailEmoji.getId();
                }
            } else {
                id = 0;
            }
            if (!z) {
                return;
            }
            if (z2) {
                HashSet<Integer> hashSet = LIZIZ;
                if (hashSet.contains(Integer.valueOf(i2))) {
                    return;
                } else {
                    hashSet.add(Integer.valueOf(i2));
                }
            }
            String strValueOf = String.valueOf(id);
            Integer numValueOf2 = null;
            if (i == 6) {
                if (detailEmoji instanceof XEmoji) {
                    strValueOf = ((XEmoji) detailEmoji).getXmojiId();
                }
            } else if (detailEmoji instanceof CloneXEmoji) {
                strValueOf = ((CloneXEmoji) detailEmoji).getStickerId();
            } else if (!z3) {
                Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                if (detailEmoji2 != null && detailEmoji2.getId() == 0) {
                    Emoji detailEmoji3 = baseEmoji.getDetailEmoji();
                    if (detailEmoji3 != null && detailEmoji3.getJokerId() != null) {
                        Emoji detailEmoji4 = baseEmoji.getDetailEmoji();
                        strValueOf = detailEmoji4 != null ? detailEmoji4.getJokerId() : null;
                    }
                } else {
                    Emoji detailEmoji5 = baseEmoji.getDetailEmoji();
                    if (detailEmoji5 != null) {
                        lValueOf = Long.valueOf(detailEmoji5.getId());
                    } else {
                        lValueOf = null;
                    }
                    strValueOf = String.valueOf(lValueOf);
                }
            }
            String str = "";
            if (!z3 ? detailEmoji == null || (displayName = detailEmoji.getDisplayName()) == null : (displayName = baseEmoji.LJ) == null) {
                displayName = "";
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("emoji_id", strValueOf);
            c1849320y7DLJI.LJJIFFI("emoji_type", mobParams.LIZJ);
            c1849320y7DLJI.LJIL(i3 + 1, "show_rank");
            c1849320y7DLJI.LJIL(i3, "rank");
            if (detailEmoji != null) {
                authorId = detailEmoji.getAuthorId();
            } else {
                authorId = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(authorId)) {
                if (detailEmoji != null) {
                    authorId2 = detailEmoji.getAuthorId();
                } else {
                    authorId2 = null;
                }
                c1849320y7DLJI.LJJIFFI("emoji_author_id", authorId2);
            }
            if (detailEmoji != null && detailEmoji.getResourcesId() > 0) {
                if (detailEmoji != null) {
                    lValueOf2 = Long.valueOf(detailEmoji.getResourcesId());
                } else {
                    lValueOf2 = null;
                }
                c1849320y7DLJI.LJJIFFI("emoji_set_id", String.valueOf(lValueOf2));
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJJII)) {
                String str2 = mobParams.LJJII;
                if (str2 == null) {
                    str2 = "";
                }
                c1849320y7DLJI.LJJIFFI("search_log_id", str2);
            }
            if (detailEmoji != null) {
                stickerInfoSource = detailEmoji.getStickerInfoSource();
            } else {
                stickerInfoSource = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(stickerInfoSource)) {
                if (detailEmoji == null || (stickerInfoSource2 = detailEmoji.getStickerInfoSource()) == null) {
                    stickerInfoSource2 = "";
                }
                c1849320y7DLJI.LJJIFFI("emoji_source", stickerInfoSource2);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(displayName)) {
                c1849320y7DLJI.LJJIFFI("emoji_name", displayName);
            }
            if (mobParams.LJJI) {
                Integer numValueOf3 = Integer.valueOf(i);
                if (detailEmoji != null) {
                    numValueOf = Integer.valueOf(detailEmoji.getStickerType());
                } else {
                    numValueOf = null;
                }
                c1849320y7DLJI.LJJIFFI("tab_name", LJII(numValueOf3, numValueOf));
            } else {
                String str3 = mobParams.LJ;
                if (str3 != null && str3.length() != 0) {
                    c1849320y7DLJI.LJJIFFI("tab_name", mobParams.LJ);
                }
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJIILLIIL)) {
                c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, mobParams.LJIILLIIL);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LIZ)) {
                c1849320y7DLJI.LJJIFFI("enter_from", mobParams.LIZ);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJFF)) {
                c1849320y7DLJI.LJJIFFI("aweme_id", mobParams.LJFF);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJI)) {
                c1849320y7DLJI.LJJIFFI("comment_id", mobParams.LJI);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJIIJ)) {
                c1849320y7DLJI.LJJIFFI("chat_type", mobParams.LJIIJ);
            }
            long j = mobParams.LJIIJJI;
            if (j > 0) {
                c1849320y7DLJI.LJIJJLI(j, "to_user_id");
            }
            long j2 = mobParams.LJIJ;
            if (j2 > 0) {
                c1849320y7DLJI.LJIJJLI(j2, "from_emoji_id");
            }
            String str4 = mobParams.LJIJI;
            if (str4 != null && str4.length() != 0) {
                c1849320y7DLJI.LJJIFFI("reply_emoji_id", mobParams.LJIJI);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(baseEmoji.LJIIIZ) && ABIMEmojiMobOpt.LIZ()) {
                c1849320y7DLJI.LJJIFFI("emoji_from", baseEmoji.LJIIIZ);
            } else if (IMExtensionsKt.isNonNullOrEmpty(mobParams.LJJIFFI)) {
                c1849320y7DLJI.LJJIFFI("emoji_from", mobParams.LJJIFFI);
            }
            String str5 = mobParams.LJIJJ;
            if (str5 != null && str5.length() != 0) {
                c1849320y7DLJI.LJJIFFI("search_keyword", mobParams.LJIJJ);
            }
            String str6 = mobParams.LJIL;
            if (str6 != null && str6.length() != 0) {
                c1849320y7DLJI.LJJIFFI("search_query", mobParams.LJIL);
            }
            String str7 = mobParams.LJJIII;
            if (str7 != null && str7.length() != 0) {
                c1849320y7DLJI.LJJIFFI("relation_tag", mobParams.LJJIII);
            }
            String str8 = mobParams.LIZLLL;
            if (str8 != null && str8.length() != 0) {
                c1849320y7DLJI.LJJIFFI("enter_method", mobParams.LIZLLL);
            }
            String str9 = mobParams.LJJIIJ;
            if (str9 != null && str9.length() != 0) {
                c1849320y7DLJI.LJJIFFI("emoji_source", mobParams.LJJIIJ);
            }
            Integer numValueOf4 = Integer.valueOf(i);
            if (detailEmoji != null) {
                numValueOf2 = Integer.valueOf(detailEmoji.getStickerType());
            }
            if (TextUtils.equals(LJII(numValueOf4, numValueOf2), "ai_emoji")) {
                EmojiServiceProxy.get().LIZIZ();
                c1849320y7DLJI.LJJIFFI("ai_style", C1739020vFJ.LIZ.LIZ(detailEmoji));
            }
            if (ABIMEmojiMobOpt.LIZ()) {
                Map<String, String> mapBuilder = c1849320y7DLJI.builder();
                InterfaceC1739030vFK mobService = IMInternalProxy.get().getMobService();
                String str10 = mobParams.LIZ;
                if (str10 != null) {
                    str = str10;
                }
                C1711430uWo c1711430uWoLIZ = mobService.LIZ("general_emoji_show", str, mobParams.LIZLLL);
                LIZ(c1711430uWoLIZ, mapBuilder);
                c1711430uWoLIZ.LIZJ("conversation_id", mobParams.LJIIIIZZ);
                c1711430uWoLIZ.LIZJ("conversation_short_id", String.valueOf(mobParams.LJIIIZ));
                c1711430uWoLIZ.LIZJ("params_for_special", "hamlet");
                String str11 = mobParams.LJIIIIZZ;
                if (str11 != null && str11.length() != 0) {
                    if (Intrinsics.areEqual(mobParams.LIZ, "message")) {
                        c1711430uWoLIZ.LJ(IMInternalProxy.get().getMobService().LJII(str11));
                    } else {
                        c1711430uWoLIZ.LJ(IMInternalProxy.get().getMobService().LJFF(str11));
                    }
                }
                c1711430uWoLIZ.report();
                return;
            }
            platformAbility.getMobEvent().onEventV3("general_emoji_show", c1849320y7DLJI.builder());
        }
    }

    public static void LJIILIIL(boolean z, String str, String str2, String str3, String str4, String str5, Long l, String str6, String str7, String str8) {
        LJIILJJIL(z, str, str2, str3, str4, str5, l, str6, str7, str8, null);
    }

    public static void LJIILJJIL(boolean z, String str, String str2, String str3, String str4, String str5, Long l, String str6, String str7, String str8, String str9) {
        String str10;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (z) {
            str10 = "chat";
        } else {
            str10 = UGCMonitor.EVENT_COMMENT;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str10);
        if (str != null) {
            c1849320y7DLJI.LJJIFFI("enter_from", str);
        }
        if (str2 != null) {
            c1849320y7DLJI.LJJIFFI("aweme_id", str2);
        }
        if (str3 != null) {
            c1849320y7DLJI.LJJIFFI("comment_id", str3);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str4)) {
            c1849320y7DLJI.LJJIFFI("to_user_id", str4);
        }
        if (str5 != null) {
            c1849320y7DLJI.LJJIFFI("chat_type", str5);
        }
        if (l != null && l.longValue() > 0) {
            c1849320y7DLJI.LJIJJLI(l.longValue(), "emoji_id");
        }
        if (str6 != null) {
            c1849320y7DLJI.LJJIFFI("type", str6);
        }
        if (str7 != null) {
            c1849320y7DLJI.LJJIFFI("emoji_type", str7);
        }
        if (str8 != null) {
            c1849320y7DLJI.LJJIFFI("enter_method", str8);
        }
        if (str9 != null) {
            c1849320y7DLJI.LJJIFFI("emoji_from", str9);
        }
        platformAbility.getMobEvent().onEventV3("favorite_emoji", c1849320y7DLJI.builder());
    }
}
