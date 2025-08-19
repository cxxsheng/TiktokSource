package com.ss.android.ugc.aweme.im.service.utils;

import com.bytedance.im.core.utils.IIMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class IMModuleTag implements IIMModuleTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMModuleTag[] $VALUES;
    public final String tag;
    public static final IMModuleTag INIT = new IMModuleTag("INIT", 0, "Init");
    public static final IMModuleTag LAUNCH = new IMModuleTag("LAUNCH", 1, "LAUNCH");
    public static final IMModuleTag UNREAD = new IMModuleTag("UNREAD", 2, "UnRead");
    public static final IMModuleTag UNREAD_COUNT = new IMModuleTag("UNREAD_COUNT", 3, "UnreadCount");
    public static final IMModuleTag SESSION_LIST = new IMModuleTag("SESSION_LIST", 4, "Session_List");
    public static final IMModuleTag ActionBar = new IMModuleTag("ActionBar", 5, "ActionBar");
    public static final IMModuleTag TOP_ONLINE = new IMModuleTag("TOP_ONLINE", 6, "Top_Online");
    public static final IMModuleTag CHAT_ROOM_TOP_BAR = new IMModuleTag("CHAT_ROOM_TOP_BAR", 7, "ChatRoomTopBar");
    public static final IMModuleTag PRELOAD = new IMModuleTag("PRELOAD", 8, "Im_Preload");
    public static final IMModuleTag IM_VIDEO_PRELOAD = new IMModuleTag("IM_VIDEO_PRELOAD", 9, "Im_Video_Preload");
    public static final IMModuleTag CHAT_ROOM = new IMModuleTag("CHAT_ROOM", 10, "Chat_Room");
    public static final IMModuleTag FEED = new IMModuleTag("FEED", 11, "CHAT_FEED");
    public static final IMModuleTag ENTER_CHAT_REQUEST = new IMModuleTag("ENTER_CHAT_REQUEST", 12, "EnterChatRequest");
    public static final IMModuleTag ENTER_CHAT_ACTION = new IMModuleTag("ENTER_CHAT_ACTION", 13, "EnterChatAction");
    public static final IMModuleTag REFRESH = new IMModuleTag("REFRESH", 14, "Im_Refresh");
    public static final IMModuleTag MESSAGE_TAB = new IMModuleTag("MESSAGE_TAB", 15, "MESSAGE_TAB");
    public static final IMModuleTag ROUTE = new IMModuleTag("ROUTE", 16, "Route");
    public static final IMModuleTag SAVE_IMAGE = new IMModuleTag("SAVE_IMAGE", 17, "Save_Image");
    public static final IMModuleTag MESSAGE_SPLIT = new IMModuleTag("MESSAGE_SPLIT", 18, "Msg_Split");
    public static final IMModuleTag IM_USER = new IMModuleTag("IM_USER", 19, "ImUser");
    public static final IMModuleTag SERVICE_CONTAINER = new IMModuleTag("SERVICE_CONTAINER", 20, "Service_Container");
    public static final IMModuleTag SHARE_SNACK_BAR = new IMModuleTag("SHARE_SNACK_BAR", 21, "Share_snack_bar");
    public static final IMModuleTag QUICK_SHARE = new IMModuleTag("QUICK_SHARE", 22, "Quick_share");
    public static final IMModuleTag SHARE_ICON_FLIP = new IMModuleTag("SHARE_ICON_FLIP", 23, "share_icon_flip");
    public static final IMModuleTag CONSECUTIVE_CHAT = new IMModuleTag("CONSECUTIVE_CHAT", 24, "Consecutive_Chat");
    public static final IMModuleTag HUNTER = new IMModuleTag("HUNTER", 25, "Hunter");
    public static final IMModuleTag STRATEGY = new IMModuleTag("STRATEGY", 26, "Strategy_Config");
    public static final IMModuleTag GROUP_PFP = new IMModuleTag("GROUP_PFP", 27, "Group_PFP");
    public static final IMModuleTag LONG_PICTURE_COVER = new IMModuleTag("LONG_PICTURE_COVER", 28, "Long_Picture_Cover");
    public static final IMModuleTag MEDIA_CHOOSE = new IMModuleTag("MEDIA_CHOOSE", 29, "Media_Choose");
    public static final IMModuleTag STREAK = new IMModuleTag("STREAK", 30, "Streak");
    public static final IMModuleTag STREAK_PET = new IMModuleTag("STREAK_PET", 31, "Streak_Pet");
    public static final IMModuleTag STREAK_PET_SPACE = new IMModuleTag("STREAK_PET_SPACE", 32, "Streak_Space");
    public static final IMModuleTag IM_WIDGET = new IMModuleTag("IM_WIDGET", 33, "Im_Widget");
    public static final IMModuleTag NETWORK_LOADING_MSG_TAB = new IMModuleTag("NETWORK_LOADING_MSG_TAB", 34, "NetWorkLoadingMsgTab");
    public static final IMModuleTag NETWORK_LOADING_CHAT_ROOM = new IMModuleTag("NETWORK_LOADING_CHAT_ROOM", 35, "NetWorkLoadingChatRoom");
    public static final IMModuleTag GROUP_PANEL_ROUTE = new IMModuleTag("GROUP_PANEL_ROUTE", 36, "group_panel_route");
    public static final IMModuleTag COMMENT_GROUP = new IMModuleTag("COMMENT_GROUP", 37, "Comment_Group");
    public static final IMModuleTag GROUP_MEMBER = new IMModuleTag("GROUP_MEMBER", 38, "Group_Member");
    public static final IMModuleTag GROUP_CHAT = new IMModuleTag("GROUP_CHAT", 39, "Group_Chat");
    public static final IMModuleTag SINGLE_MEMBER = new IMModuleTag("SINGLE_MEMBER", 40, "Single_Member");
    public static final IMModuleTag SINGLE_CHAT = new IMModuleTag("SINGLE_CHAT", 41, "Single_Chat");
    public static final IMModuleTag INCENTIVE_CHAT = new IMModuleTag("INCENTIVE_CHAT", 42, "Incentive_Chat");
    public static final IMModuleTag INCENTIVE_SHARE_TASK = new IMModuleTag("INCENTIVE_SHARE_TASK", 43, "Incentive_Share_Task");
    public static final IMModuleTag INCENTIVE_CHAT_PRIVATE = new IMModuleTag("INCENTIVE_CHAT_PRIVATE", 44, "Incentive_Chat_Private");
    public static final IMModuleTag INCENTIVE_CHAT_GROUP = new IMModuleTag("INCENTIVE_CHAT_GROUP", 45, "Incentive_Chat_Group");
    public static final IMModuleTag INCENTIVE_CHAT_FEED_SHARE_TASK = new IMModuleTag("INCENTIVE_CHAT_FEED_SHARE_TASK", 46, "Incentive_Chat_Feed_Share_Task");
    public static final IMModuleTag SAVE_VIDEO = new IMModuleTag("SAVE_VIDEO", 47, "save_video");
    public static final IMModuleTag CLEAR_CHAT_STORAGE = new IMModuleTag("CLEAR_CHAT_STORAGE", 48, "clear_chat_storage");
    public static final IMModuleTag MOB = new IMModuleTag("MOB", 49, "Mob");
    public static final IMModuleTag MessageConfManager = new IMModuleTag("MessageConfManager", 50, "MessageConfManager");
    public static final IMModuleTag SEARCH = new IMModuleTag("SEARCH", 51, "search");
    public static final IMModuleTag SWITCH_PANEL = new IMModuleTag("SWITCH_PANEL", 52, "Panel_Switch");
    public static final IMModuleTag NOTICE_LIST = new IMModuleTag("NOTICE_LIST", 53, "notice_list");
    public static final IMModuleTag ERROR = new IMModuleTag("ERROR", 54, "Error");
    public static final IMModuleTag SHARE = new IMModuleTag("SHARE", 55, "Share");
    public static final IMModuleTag SHARE_SEARCH = new IMModuleTag("SHARE_SEARCH", 56, "ShareSearch");
    public static final IMModuleTag EMOJI = new IMModuleTag("EMOJI", 57, "Emoji");
    public static final IMModuleTag DISK_OPT = new IMModuleTag("DISK_OPT", 58, "DiskOpt");
    public static final IMModuleTag AUTO_EMOJI = new IMModuleTag("AUTO_EMOJI", 59, "Auto_Emoji");
    public static final IMModuleTag AUTO_EMOJI_USELESS_KEYWORD = new IMModuleTag("AUTO_EMOJI_USELESS_KEYWORD", 60, "AutoEmojiUselessKeyword");
    public static final IMModuleTag SHARE_PANEL = new IMModuleTag("SHARE_PANEL", 61, "Share_Panel");
    public static final IMModuleTag SHARE_MY_GROUP_PANEL = new IMModuleTag("SHARE_MY_GROUP_PANEL", 62, "share_my_group_panel");
    public static final IMModuleTag IM_EXCEPTION_MONITOR = new IMModuleTag("IM_EXCEPTION_MONITOR", 63, "im_exception_monitor");
    public static final IMModuleTag BELONG_ERROR = new IMModuleTag("BELONG_ERROR", 64, "BELONG_ERROR");
    public static final IMModuleTag SHOOT_TOGETHER = new IMModuleTag("SHOOT_TOGETHER", 65, "Shoot_Together");
    public static final IMModuleTag GROUP_SETTING = new IMModuleTag("GROUP_SETTING", 66, "Group_Setting");
    public static final IMModuleTag GROUP_MEMBER_TAG = new IMModuleTag("GROUP_MEMBER_TAG", 67, "Group_Member_Tag");
    public static final IMModuleTag PUBLIC_GROUP_CREATE_PAGE = new IMModuleTag("PUBLIC_GROUP_CREATE_PAGE", 68, "Public_Group_Create_page");
    public static final IMModuleTag JOIN_GROUP = new IMModuleTag("JOIN_GROUP", 69, "Join_Group");
    public static final IMModuleTag PUBLIC_GROUP_LIST = new IMModuleTag("PUBLIC_GROUP_LIST", 70, "Public_Group_List");
    public static final IMModuleTag LEAVE_CHAT_EVENT = new IMModuleTag("LEAVE_CHAT_EVENT", 71, "LEAVE_CHAT_EVENT");
    public static final IMModuleTag GROUP_CHAINS = new IMModuleTag("GROUP_CHAINS", 72, "GROUP_CHAINS");
    public static final IMModuleTag SHARED_ALBUM = new IMModuleTag("SHARED_ALBUM", 73, "SHARED_ALBUM");
    public static final IMModuleTag HADES = new IMModuleTag("HADES", 74, "HADES");
    public static final IMModuleTag IM_TICKLE = new IMModuleTag("IM_TICKLE", 75, "IM_Tickle");
    public static final IMModuleTag GROUP_OWNER_AB = new IMModuleTag("GROUP_OWNER_AB", 76, "GROUP_OWNER_AB");
    public static final IMModuleTag MESSAGE_ANCHOR = new IMModuleTag("MESSAGE_ANCHOR", 77, "message_anchor");
    public static final IMModuleTag THREAD_INFO = new IMModuleTag("THREAD_INFO", 78, "thread_info");
    public static final IMModuleTag IM_MEDIA_ALBUM = new IMModuleTag("IM_MEDIA_ALBUM", 79, "im_media_album");
    public static final IMModuleTag IM_MEDIA_ALBUM_DATA = new IMModuleTag("IM_MEDIA_ALBUM_DATA", 80, "im_media_album_data");
    public static final IMModuleTag IM_MEDIA = new IMModuleTag("IM_MEDIA", 81, "im_media");
    public static final IMModuleTag IM_MEDIA_PERMISSION = new IMModuleTag("IM_MEDIA_PERMISSION", 82, "im_media_permission");
    public static final IMModuleTag NEW_IM_MEDIA_SEND = new IMModuleTag("NEW_IM_MEDIA_SEND", 83, "new_im_media_send");
    public static final IMModuleTag CHAT_MENU = new IMModuleTag("CHAT_MENU", 84, "chat_menu");
    public static final IMModuleTag CHAT_THEME = new IMModuleTag("CHAT_THEME", 85, "Chat_THEME");
    public static final IMModuleTag ACTIVE_STATUS = new IMModuleTag("ACTIVE_STATUS", 86, "Active_Status");
    public static final IMModuleTag DYNAMIC_INDICATOR = new IMModuleTag("DYNAMIC_INDICATOR", 87, "Dynamic_Indicator");
    public static final IMModuleTag SYNCHRONIZER = new IMModuleTag("SYNCHRONIZER", 88, "IM_Synchronizer");
    public static final IMModuleTag LARGE_FONT = new IMModuleTag("LARGE_FONT", 89, "IM_LARGE_FONT");
    public static final IMModuleTag SMART_CLIENT = new IMModuleTag("SMART_CLIENT", 90, "Smart_Client");
    public static final IMModuleTag READ_STATE = new IMModuleTag("READ_STATE", 91, "[ReadState]");
    public static final IMModuleTag RECOVER_MSG = new IMModuleTag("RECOVER_MSG", 92, "Recover_Msg");
    public static final IMModuleTag ReadPacket = new IMModuleTag("ReadPacket", 93, "[RedPacket]");
    public static final IMModuleTag SHARE_PANEL_REMOVE = new IMModuleTag("SHARE_PANEL_REMOVE", 94, "[share_panel_remove]");
    public static final IMModuleTag POSTSCRIPT_PANEL = new IMModuleTag("POSTSCRIPT_PANEL", 95, "POSTSCRIPT_PANEL");
    public static final IMModuleTag BULLET_CARD = new IMModuleTag("BULLET_CARD", 96, "IMCard-dev-client");
    public static final IMModuleTag CHAT_PROFILE = new IMModuleTag("CHAT_PROFILE", 97, "Chat_Profile");
    public static final IMModuleTag CHAT_PROFILE_CELL = new IMModuleTag("CHAT_PROFILE_CELL", 98, "Chat_Profile_Cell");
    public static final IMModuleTag CHAT_MANGGUO_CARD = new IMModuleTag("CHAT_MANGGUO_CARD", 99, "Recognize_Sense");
    public static final IMModuleTag CHAT_PROFILE_CELL_POOL = new IMModuleTag("CHAT_PROFILE_CELL_POOL", 100, "Chat_Profile_Cell_Pool");
    public static final IMModuleTag INNER_PUSH = new IMModuleTag("INNER_PUSH", 101, "InnerPush");
    public static final IMModuleTag PAD_MODE = new IMModuleTag("PAD_MODE", 102, "PadMode");
    public static final IMModuleTag XR_INNER_PUSH = new IMModuleTag("XR_INNER_PUSH", 103, "XrInnerPush");
    public static final IMModuleTag GENERAL_NOTICE = new IMModuleTag("GENERAL_NOTICE", 104, "General_Notice");
    public static final IMModuleTag ENTER_GROUP_REVIEW = new IMModuleTag("ENTER_GROUP_REVIEW", 105, "enter_group_review");
    public static final IMModuleTag AUTH_GUIDE = new IMModuleTag("AUTH_GUIDE", 106, "[AUTH_GUIDE]");
    public static final IMModuleTag GROUP_CREATE = new IMModuleTag("GROUP_CREATE", 107, "[GROUP_CREATE]");
    public static final IMModuleTag CREATE_GROUP_SHARE_QR_CODE = new IMModuleTag("CREATE_GROUP_SHARE_QR_CODE", 108, "CreateGroupShareQrCode");
    public static final IMModuleTag CREATE_GROUP_SHARE_LINK = new IMModuleTag("CREATE_GROUP_SHARE_LINK", 109, "CreateGroupShareLink");
    public static final IMModuleTag CHAT_BAN = new IMModuleTag("CHAT_BAN", 110, "chat_ban");
    public static final IMModuleTag UNBIND_NPD = new IMModuleTag("UNBIND_NPD", 111, "unbind.NPD");
    public static final IMModuleTag FORMAT = new IMModuleTag("FORMAT", 112, "format");
    public static final IMModuleTag PETAI = new IMModuleTag("PETAI", 113, "pet_ai");
    public static final IMModuleTag AI_CHAT = new IMModuleTag("AI_CHAT", 114, "ai_chat");
    public static final IMModuleTag GROUP_AI = new IMModuleTag("GROUP_AI", 115, "group_ai");
    public static final IMModuleTag RECOMMEND_GROUP_CELL = new IMModuleTag("RECOMMEND_GROUP_CELL", 116, "recommend_group_cell");
    public static final IMModuleTag GROUP_LINK = new IMModuleTag("GROUP_LINK", 117, "group_link");
    public static final IMModuleTag MANGO_AI = new IMModuleTag("MANGO_AI", 118, "Mango_AI");
    public static final IMModuleTag NETWORK = new IMModuleTag("NETWORK", 119, "Network");
    public static final IMModuleTag FAST_REPLY = new IMModuleTag("FAST_REPLY", 120, "fast_reply");
    public static final IMModuleTag SPEAK_PERMISSION = new IMModuleTag("SPEAK_PERMISSION", BuildConfig.VERSION_CODE, "SpeakPermission");
    public static final IMModuleTag BIZ_DB = new IMModuleTag("BIZ_DB", 122, "BizDB");
    public static final IMModuleTag CONTACT_PICKER = new IMModuleTag("CONTACT_PICKER", 123, "ContactPicker");
    public static final IMModuleTag UNPINNED_SORTED = new IMModuleTag("UNPINNED_SORTED", 124, "UNPINNED_SORTED");
    public static final IMModuleTag ENTERPRISE_CELL = new IMModuleTag("ENTERPRISE_CELL", 125, "enterprise_cell");
    public static final IMModuleTag READ_STATE_REFACTOR = new IMModuleTag("READ_STATE_REFACTOR", 126, "[ReadState_Refactor]");
    public static final IMModuleTag DUOSHAN_PUSH = new IMModuleTag("DUOSHAN_PUSH", NitaOptAB.OPEN_ALL, "DuoshanPush");
    public static final IMModuleTag THREAD_MSG_CELL = new IMModuleTag("THREAD_MSG_CELL", 128, "thread_msg_cell");
    public static final IMModuleTag DBRepair = new IMModuleTag("DBRepair", 129, "[IM_DB_Repair]");
    public static final IMModuleTag WCDB2 = new IMModuleTag("WCDB2", 130, "[WCDB2]");
    public static final IMModuleTag CELL_LONG_CLICK = new IMModuleTag("CELL_LONG_CLICK", 131, "[Cell_Long_Click]");
    public static final IMModuleTag MANGO_INCENTIVE_GROUP = new IMModuleTag("MANGO_INCENTIVE_GROUP", 132, "mango_incentive_group");
    public static final IMModuleTag InputDrawer = new IMModuleTag("InputDrawer", 133, "InputDrawer");
    public static final IMModuleTag RefMessageWidgetUI = new IMModuleTag("RefMessageWidgetUI", 134, "RefMessageWidgetUI");
    public static final IMModuleTag STREAK_REMIND_PUSH = new IMModuleTag("STREAK_REMIND_PUSH", 135, "StreakRemindPush");
    public static final IMModuleTag QuickReplyWidgetUI = new IMModuleTag("QuickReplyWidgetUI", 136, "QuickReplyWidgetUI");
    public static final IMModuleTag EditingMessageWidgetUI = new IMModuleTag("EditingMessageWidgetUI", 137, "EditingMessageWidgetUI");
    public static final IMModuleTag FORMAT_PLOG = new IMModuleTag("FORMAT_PLOG", 138, "Format_Plog");
    public static final IMModuleTag InputDraft = new IMModuleTag("InputDraft", 139, "InputDraft");
    public static final IMModuleTag MANGO_DANMU = new IMModuleTag("MANGO_DANMU", 140, "Mango_Danmu");
    public static final IMModuleTag AUDIO_RECORD = new IMModuleTag("AUDIO_RECORD", 141, "Audio_Record");
    public static final IMModuleTag AudioUI = new IMModuleTag("AudioUI", 142, "AudioUI");
    public static final IMModuleTag MOB_REFACTOR = new IMModuleTag("MOB_REFACTOR", 143, "Mob_Refactor");
    public static final IMModuleTag InputMenu = new IMModuleTag("InputMenu", 144, "InputMenu");
    public static final IMModuleTag InputMonitor = new IMModuleTag("InputMonitor", 145, "InputMonitor");
    public static final IMModuleTag FeturePanel = new IMModuleTag("FeturePanel", 146, "Feature_panel");
    public static final IMModuleTag MAYA_PROFILE_CHANGE_DIALOG = new IMModuleTag("MAYA_PROFILE_CHANGE_DIALOG", MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, "MayaProfileChangeDialog");
    public static final IMModuleTag GroupAnnouncementServiceLogic = new IMModuleTag("GroupAnnouncementServiceLogic", 148, "GroupAnnouncementServiceLogic");
    public static final IMModuleTag GROUP_ANNOUNCE_HINT = new IMModuleTag("GROUP_ANNOUNCE_HINT", 149, "GROUP_ANNOUNCE_HINT");
    public static final IMModuleTag TopMsg = new IMModuleTag("TopMsg", 150, "TopMsg");
    public static final IMModuleTag NewFloatingBar = new IMModuleTag("NewFloatingBar", 151, "NewFloatingBar");
    public static final IMModuleTag NewFloatingBarSessionList = new IMModuleTag("NewFloatingBarSessionList", 152, "NewFloatingBarSessionList");
    public static final IMModuleTag NewFloatingBarClick = new IMModuleTag("NewFloatingBarClick", 153, "NewFloatingBarClick");
    public static final IMModuleTag SendMsg = new IMModuleTag("SendMsg", 154, "SendMsg");
    public static final IMModuleTag ClientBridge = new IMModuleTag("ClientBridge", 155, "ClientBridge");
    public static final IMModuleTag RECOGNIZE_SENSE = new IMModuleTag("RECOGNIZE_SENSE", 156, "Recognize_Sense");
    public static final IMModuleTag MANGO_INCENTIVE = new IMModuleTag("MANGO_INCENTIVE", 157, "mango_incentive");
    public static final IMModuleTag MANGO_CONTACT = new IMModuleTag("MANGO_CONTACT", 158, "Mango_contact");
    public static final IMModuleTag MANGO_SHARE_PANEL = new IMModuleTag("MANGO_SHARE_PANEL", 159, "mango_share_panel");
    public static final IMModuleTag MANGO_CARD25 = new IMModuleTag("MANGO_CARD25", BalanceExecutionNormalLow.ID, "mango_card25");
    public static final IMModuleTag FLUENCY = new IMModuleTag("FLUENCY", 161, "Fluency");
    public static final IMModuleTag VIDEO_CACHE = new IMModuleTag("VIDEO_CACHE", 162, "video_cache");
    public static final IMModuleTag MARK_TIME_SHARE = new IMModuleTag("MARK_TIME_SHARE", 163, "share_video_mark_time");
    public static final IMModuleTag MANGO_WEB_SHARE_CARD_GUIDE_MAYA = new IMModuleTag("MANGO_WEB_SHARE_CARD_GUIDE_MAYA", 164, "mango_web_share_card_guide_maya");
    public static final IMModuleTag FOLD_MSG = new IMModuleTag("FOLD_MSG", 165, "FoldMsg");
    public static final IMModuleTag RIPS = new IMModuleTag("RIPS", 166, "Rips");
    public static final IMModuleTag SHARE_MERGE = new IMModuleTag("SHARE_MERGE", 167, "share_merge_new");
    public static final IMModuleTag MAYA_MESSAGE_NOTICE_BLOCK = new IMModuleTag("MAYA_MESSAGE_NOTICE_BLOCK", 168, "maya_msg_nts_block");
    public static final IMModuleTag MAYA_NOTICE_PUSH_SETTING = new IMModuleTag("MAYA_NOTICE_PUSH_SETTING", 169, "maya_notice_push");
    public static final IMModuleTag WATER_MARK = new IMModuleTag("WATER_MARK", 170, "[water_mark]");
    public static final IMModuleTag OTHER_PUBLIC_GROUP_LIST = new IMModuleTag("OTHER_PUBLIC_GROUP_LIST", 171, "OtherPublicGroupList");
    public static final IMModuleTag GuideMaya = new IMModuleTag("GuideMaya", 172, "GuideMaya");
    public static final IMModuleTag WECHAT_WORK = new IMModuleTag("WECHAT_WORK", 173, "Wechat_work");
    public static final IMModuleTag QRCODE = new IMModuleTag("QRCODE", 174, "QrCode");
    public static final IMModuleTag SHARE_WEB_VIEWHOLDER = new IMModuleTag("SHARE_WEB_VIEWHOLDER", 175, "SHARE_WEB_VIEWHOLDER");
    public static final IMModuleTag PICKER = new IMModuleTag("PICKER", 176, "Picker");
    public static final IMModuleTag OPEN_GROUP_SCHEMA = new IMModuleTag("OPEN_GROUP_SCHEMA", 177, "OpenGroupSchema");
    public static final IMModuleTag OPEN_GROUP_JSB = new IMModuleTag("OPEN_GROUP_JSB", 178, "OpenGroupJsb");
    public static final IMModuleTag SILENT = new IMModuleTag("SILENT", 179, "SILENT");
    public static final IMModuleTag MSG_TAB_LIFECYCLE = new IMModuleTag("MSG_TAB_LIFECYCLE", 180, "msgTabLifecycle");
    public static final IMModuleTag COMMON_SCHEMA = new IMModuleTag("COMMON_SCHEMA", 181, "common_schema");
    public static final IMModuleTag IM_TO_PIGEON = new IMModuleTag("IM_TO_PIGEON", 182, "IMToPigeon");
    public static final IMModuleTag CSBBox = new IMModuleTag("CSBBox", 183, "CSBBox");
    public static final IMModuleTag BIRTHDAY = new IMModuleTag("BIRTHDAY", 184, "birthday");
    public static final IMModuleTag TAB_CLICK_TO_UNREAD = new IMModuleTag("TAB_CLICK_TO_UNREAD", 185, "TabClickToUnread");
    public static final IMModuleTag IM_SCROLL_FPS_TRACE = new IMModuleTag("IM_SCROLL_FPS_TRACE", 186, "scroll_fps");
    public static final IMModuleTag UC_MIGRATE = new IMModuleTag("UC_MIGRATE", 187, "uc_migrate");
    public static final IMModuleTag IMUSER_UC_ADAPT = new IMModuleTag("IMUSER_UC_ADAPT", 188, "imuser_adapt");
    public static final IMModuleTag NewMsgTip = new IMModuleTag("NewMsgTip", 189, "NewMsgTip");
    public static final IMModuleTag ChatList = new IMModuleTag("ChatList", com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, "ChatList");
    public static final IMModuleTag CLEAR_MSG = new IMModuleTag("CLEAR_MSG", 191, "CLEAR_MSG");
    public static final IMModuleTag GROUP_MSG_PUBLISH = new IMModuleTag("GROUP_MSG_PUBLISH", 192, "group_msg_publish");
    public static final IMModuleTag FORMAT_PUBLISH = new IMModuleTag("FORMAT_PUBLISH", 193, "format_publish");
    public static final IMModuleTag IM_ELF_EMOJI = new IMModuleTag("IM_ELF_EMOJI", 194, "petelf_emoji");
    public static final IMModuleTag NEW_SHARE_PANEL = new IMModuleTag("NEW_SHARE_PANEL", 195, "New_Share_Panel");
    public static final IMModuleTag SearchAdQuestion = new IMModuleTag("SearchAdQuestion", 196, "SearchAdQuestion");
    public static final IMModuleTag CHAT_BUBBLE = new IMModuleTag("CHAT_BUBBLE", 197, "chat_bubble");
    public static final IMModuleTag GROUP_COLLECT = new IMModuleTag("GROUP_COLLECT", 198, "group_collect");
    public static final IMModuleTag IM_LAUNCH_TASK = new IMModuleTag("IM_LAUNCH_TASK", 199, "im_launch_task");

    public static final /* synthetic */ IMModuleTag[] LIZIZ() {
        return new IMModuleTag[]{INIT, LAUNCH, UNREAD, UNREAD_COUNT, SESSION_LIST, ActionBar, TOP_ONLINE, CHAT_ROOM_TOP_BAR, PRELOAD, IM_VIDEO_PRELOAD, CHAT_ROOM, FEED, ENTER_CHAT_REQUEST, ENTER_CHAT_ACTION, REFRESH, MESSAGE_TAB, ROUTE, SAVE_IMAGE, MESSAGE_SPLIT, IM_USER, SERVICE_CONTAINER, SHARE_SNACK_BAR, QUICK_SHARE, SHARE_ICON_FLIP, CONSECUTIVE_CHAT, HUNTER, STRATEGY, GROUP_PFP, LONG_PICTURE_COVER, MEDIA_CHOOSE, STREAK, STREAK_PET, STREAK_PET_SPACE, IM_WIDGET, NETWORK_LOADING_MSG_TAB, NETWORK_LOADING_CHAT_ROOM, GROUP_PANEL_ROUTE, COMMENT_GROUP, GROUP_MEMBER, GROUP_CHAT, SINGLE_MEMBER, SINGLE_CHAT, INCENTIVE_CHAT, INCENTIVE_SHARE_TASK, INCENTIVE_CHAT_PRIVATE, INCENTIVE_CHAT_GROUP, INCENTIVE_CHAT_FEED_SHARE_TASK, SAVE_VIDEO, CLEAR_CHAT_STORAGE, MOB, MessageConfManager, SEARCH, SWITCH_PANEL, NOTICE_LIST, ERROR, SHARE, SHARE_SEARCH, EMOJI, DISK_OPT, AUTO_EMOJI, AUTO_EMOJI_USELESS_KEYWORD, SHARE_PANEL, SHARE_MY_GROUP_PANEL, IM_EXCEPTION_MONITOR, BELONG_ERROR, SHOOT_TOGETHER, GROUP_SETTING, GROUP_MEMBER_TAG, PUBLIC_GROUP_CREATE_PAGE, JOIN_GROUP, PUBLIC_GROUP_LIST, LEAVE_CHAT_EVENT, GROUP_CHAINS, SHARED_ALBUM, HADES, IM_TICKLE, GROUP_OWNER_AB, MESSAGE_ANCHOR, THREAD_INFO, IM_MEDIA_ALBUM, IM_MEDIA_ALBUM_DATA, IM_MEDIA, IM_MEDIA_PERMISSION, NEW_IM_MEDIA_SEND, CHAT_MENU, CHAT_THEME, ACTIVE_STATUS, DYNAMIC_INDICATOR, SYNCHRONIZER, LARGE_FONT, SMART_CLIENT, READ_STATE, RECOVER_MSG, ReadPacket, SHARE_PANEL_REMOVE, POSTSCRIPT_PANEL, BULLET_CARD, CHAT_PROFILE, CHAT_PROFILE_CELL, CHAT_MANGGUO_CARD, CHAT_PROFILE_CELL_POOL, INNER_PUSH, PAD_MODE, XR_INNER_PUSH, GENERAL_NOTICE, ENTER_GROUP_REVIEW, AUTH_GUIDE, GROUP_CREATE, CREATE_GROUP_SHARE_QR_CODE, CREATE_GROUP_SHARE_LINK, CHAT_BAN, UNBIND_NPD, FORMAT, PETAI, AI_CHAT, GROUP_AI, RECOMMEND_GROUP_CELL, GROUP_LINK, MANGO_AI, NETWORK, FAST_REPLY, SPEAK_PERMISSION, BIZ_DB, CONTACT_PICKER, UNPINNED_SORTED, ENTERPRISE_CELL, READ_STATE_REFACTOR, DUOSHAN_PUSH, THREAD_MSG_CELL, DBRepair, WCDB2, CELL_LONG_CLICK, MANGO_INCENTIVE_GROUP, InputDrawer, RefMessageWidgetUI, STREAK_REMIND_PUSH, QuickReplyWidgetUI, EditingMessageWidgetUI, FORMAT_PLOG, InputDraft, MANGO_DANMU, AUDIO_RECORD, AudioUI, MOB_REFACTOR, InputMenu, InputMonitor, FeturePanel, MAYA_PROFILE_CHANGE_DIALOG, GroupAnnouncementServiceLogic, GROUP_ANNOUNCE_HINT, TopMsg, NewFloatingBar, NewFloatingBarSessionList, NewFloatingBarClick, SendMsg, ClientBridge, RECOGNIZE_SENSE, MANGO_INCENTIVE, MANGO_CONTACT, MANGO_SHARE_PANEL, MANGO_CARD25, FLUENCY, VIDEO_CACHE, MARK_TIME_SHARE, MANGO_WEB_SHARE_CARD_GUIDE_MAYA, FOLD_MSG, RIPS, SHARE_MERGE, MAYA_MESSAGE_NOTICE_BLOCK, MAYA_NOTICE_PUSH_SETTING, WATER_MARK, OTHER_PUBLIC_GROUP_LIST, GuideMaya, WECHAT_WORK, QRCODE, SHARE_WEB_VIEWHOLDER, PICKER, OPEN_GROUP_SCHEMA, OPEN_GROUP_JSB, SILENT, MSG_TAB_LIFECYCLE, COMMON_SCHEMA, IM_TO_PIGEON, CSBBox, BIRTHDAY, TAB_CLICK_TO_UNREAD, IM_SCROLL_FPS_TRACE, UC_MIGRATE, IMUSER_UC_ADAPT, NewMsgTip, ChatList, CLEAR_MSG, GROUP_MSG_PUBLISH, FORMAT_PUBLISH, IM_ELF_EMOJI, NEW_SHARE_PANEL, SearchAdQuestion, CHAT_BUBBLE, GROUP_COLLECT, IM_LAUNCH_TASK};
    }

    public static EnumEntries<IMModuleTag> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.im.core.utils.IIMModuleTag
    public String getTag() {
        return this.tag;
    }

    static {
        IMModuleTag[] iMModuleTagArrLIZIZ = LIZIZ();
        $VALUES = iMModuleTagArrLIZIZ;
        $ENTRIES = EnumEntriesKt.enumEntries(iMModuleTagArrLIZIZ);
    }

    public static IMModuleTag[] values() {
        return (IMModuleTag[]) $VALUES.clone();
    }

    public static IMModuleTag valueOf(String str) {
        return (IMModuleTag) Enum.valueOf(IMModuleTag.class, str);
    }

    public IMModuleTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
