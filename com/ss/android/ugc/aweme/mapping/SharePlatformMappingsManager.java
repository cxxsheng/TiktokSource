package com.ss.android.ugc.aweme.mapping;

import X.InterfaceC1094300eTR;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;

/* loaded from: classes18.dex */
public class SharePlatformMappingsManager implements InterfaceC1094300eTR {
    @Override // X.InterfaceC1094300eTR
    public void initPlatformChannelMappings(Map<String, String> map) {
        map.put("ad_auth", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.TalentAuthModel");
        map.put("ad_cooperation", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AdIntraModel");
        map.put("ad_dislike", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.SearchDislikePresenter");
        map.put("ad_like", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.SearchLikePresenter");
        map.put("ad_plan", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AdsPlanModel");
        map.put("add_chapter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AddChapterModel");
        map.put("add_wechat_friends", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AddWeChatFriendsModel");
        map.put("allow_comment", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CommentModel");
        map.put("aweme_desktop", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AddDesktopComponentModel");
        map.put("chat_merge", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.IMModel");
        map.put("collect_to_emoji", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CollectToEmojiModel");
        map.put("contact_friends", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ContactFriendsModel");
        map.put("copy", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkModel");
        map.put("copy_data", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AdShareDataModel");
        map.put("create_group_share", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CreateGroupShareModel");
        map.put("create_mix", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CreateMixModel");
        map.put("data_analytics", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DataAnalysisModel");
        map.put("delete", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DeleteModel");
        map.put("dislike", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DislikeModel");
        map.put("dou_plus", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShareModel");
        map.put("dou_shop", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopModel");
        map.put("download", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DownloadModel");
        map.put("duet", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DuetModel");
        map.put("edit_music", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.EditMusicModel");
        map.put("edit_page_im_chat", "com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageImChatModel");
        map.put("edit_page_save_draft", "com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageSaveDraftModel");
        map.put("f2f", "com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelChannelMode");
        map.put("facebook", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FacebookModel");
        map.put("familiar_recommend", "com.ss.android.ugc.aweme.feed.recommend.sharefeed.FamiliarRecommendModel");
        map.put("fans_tools", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FansManagerModel");
        map.put("favorite", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CollectModel");
        map.put("gold_like", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.GoldLikeModel");
        map.put("hangout_and_learning_debug_entry", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.MarkLifeDecisionModel");
        map.put("instagram", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.InstagramModel");
        map.put("instagram_direct", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.InstagramDirectModel");
        map.put("landscape_auto_rotate_switch", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LandscapeAutoRotateModel");
        map.put("lark", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LarkModel");
        map.put("live_wallpaper", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.WallPaperModel");
        map.put("local_promotion", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionModel");
        map.put("more_channel_list", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.MoreChannelModel");
        map.put("multi_device_resume", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.MultiDeviceResumeModel");
        map.put("music_dislike", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.MusicDislikeModel");
        map.put("not_related", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.NotRelatedModel");
        map.put("pc_resume", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.PCResumeModel");
        map.put("permission_settings", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.PrivateModel");
        map.put("play_remote", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FlsEntranceModel");
        map.put("publish_save_local", "com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageSaveLocalModel");
        map.put("qq", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.QQModel");
        map.put("qr_code", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.QrModel");
        map.put("qzone", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.QZoneModel");
        map.put("red_packet", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketModel");
        map.put("reedit", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.EditAwemeModel");
        map.put("report", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReportModel");
        map.put("report_music", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReportMusicModel");
        map.put("reuse_mv_template", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReuseMvModel");
        map.put("reuse_sticker", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReuseStickerModel");
        map.put("reward", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RewardModel");
        map.put("share_to_daily", "com.ss.android.ugc.aweme.forward.entrance.DailyModel");
        map.put("shoot_same", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ShootSameModel");
        map.put("sync_to_ulike", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.SyncToBeautyMeModel");
        map.put("token", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CopyTokenModel");
        map.put("top", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.TopModel");
        map.put("toutiao", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.TouTiaoModel");
        map.put("upstage", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReactModel");
        map.put("video_feedback", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FeedBackModel");
        map.put("visualize_aweme", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.VisualizeAwemeModel");
        map.put("weibo", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.WeiBoModel");
        map.put("weixin", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.WeChatModel");
        map.put("weixin_moments", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.WeChatMomentModel");
        map.put("whatsapp", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.WhatsappModel");
    }

    @Override // X.InterfaceC1094300eTR
    public void initShareCommandParamsMapping(Map<String, String> map) {
        map.put(ProfileManager.VERSION, "com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams");
        map.put("11", "com.ss.android.ugc.aweme.feed.share.command.WebCommandParams");
        map.put("17", "com.ss.android.ugc.aweme.feed.share.command.StickerShareCommandParams");
        map.put("19", "com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams");
        map.put("2", "com.ss.android.ugc.aweme.feed.share.command.ChallengeCommandParams");
        map.put("20", "com.ss.android.ugc.aweme.feed.share.command.WebCommandParams");
        map.put("23", "com.ss.android.ugc.aweme.feed.share.command.ChallengeCommandParams");
        map.put("24", "com.ss.android.ugc.aweme.feed.share.command.MixCommandParams");
        map.put("3", "com.ss.android.ugc.aweme.feed.share.command.MusicCommandParams");
        map.put("31", "com.ss.android.ugc.aweme.feed.share.command.PreLiveCommandParams");
        map.put("35", "com.ss.android.ugc.aweme.feed.share.command.VsCommandParams");
        map.put("36", "com.ss.android.ugc.aweme.feed.share.command.LiveCommandParams");
        map.put("37", "com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams");
        map.put("39", "com.ss.android.ugc.aweme.feed.share.command.CouponCommandParams");
        map.put("4", "com.ss.android.ugc.aweme.feed.share.command.UserShareCommandParams");
        map.put("43", "com.ss.android.ugc.aweme.feed.share.command.PlayletCommandParams");
        map.put("44", "com.ss.android.ugc.aweme.feed.share.command.CollectionFolderParams");
        map.put("49", "com.ss.android.ugc.aweme.feed.share.command.LiveReplyCommandParams");
        map.put("5", "com.ss.android.ugc.aweme.feed.share.command.LiveCommandParams");
        map.put("50", "com.ss.android.ugc.aweme.feed.share.command.EmojiResourceCommandParams");
        map.put("53", "com.ss.android.ugc.aweme.feed.share.command.LongVideoCommandParams");
        map.put("54", "com.bytedance.ies.ugc.aweme.book.book.share.BookCommandParams");
        map.put("55", "com.ss.android.ugc.aweme.feed.share.command.ArticleCommandParams");
        map.put("65", "com.ss.android.ugc.aweme.hotspot.share.hotsearch.HotSearchPageCommandParams");
        map.put("70", "com.ss.android.ugc.aweme.feed.share.command.LongArticleCommandParams");
    }

    @Override // X.InterfaceC1094300eTR
    public void initShareLinkParamsMapping(Map<String, String> map) {
        map.put(ProfileManager.VERSION, "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams");
        map.put("19", "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams");
        map.put("35", "com.ss.android.ugc.aweme.feed.share.LiveShareLinkParams");
        map.put("37", "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams");
        map.put("49", "com.ss.android.ugc.aweme.feed.share.LiveShareLinkParams");
        map.put("5", "com.ss.android.ugc.aweme.feed.share.LiveShareLinkParams");
    }

    @Override // X.InterfaceC1094300eTR
    public void initShareQrCodeParamsMapping(Map<String, String> map) {
        map.put(ProfileManager.VERSION, "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrCodeParams");
        map.put("11", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.WebShareQrCodeParams");
        map.put("12", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.miniapp.MiniAppShareQrCodeParams");
        map.put("17", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.StickerShareQrCodeParams");
        map.put("19", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrCodeParams");
        map.put("2", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.ChallengeShareQrCodeParams");
        map.put("21", "com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.GoodShopShareQrCodeParams");
        map.put("23", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.ChallengeShareQrCodeParams");
        map.put("24", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MixShareQrCodeParams");
        map.put("3", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MusicShareQrCodeParams");
        map.put("31", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.PreLiveQrCodeParams");
        map.put("35", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams");
        map.put("36", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams");
        map.put("37", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrCodeParams");
        map.put("38", "com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.GoodShopV3ShareQrCodeParams");
        map.put("4", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.UserShareQrCodeParams");
        map.put("42", "com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParams");
        map.put("43", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.PlayletShareQrCodeParams");
        map.put("45", "com.bytedance.locallife.host.share.pdp.qrcode.PoiGoodsQrCodeParams");
        map.put("47", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams");
        map.put("49", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams");
        map.put("5", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams");
        map.put("50", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.EmojiResourcesShareQrCodeParams");
        map.put("53", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LongVideoQrCodeParams");
        map.put("54", "com.bytedance.ies.ugc.aweme.book.book.share.BookShareQrCodeParams");
        map.put("56", "com.ss.android.ugc.aweme.fund.redpacket.share.RedPacketShareQrCodeParams");
        map.put("63", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CloudGameQrCodeParams");
        map.put("7", "com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams");
        map.put("71", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.TemplateShareQrCodeParams");
    }
}
