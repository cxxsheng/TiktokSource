package com.ss.android.ugc.aweme.share;

import X.AbstractC1069140dor;
import X.C1084000eCp;
import X.C1090860eNt;
import X.C1092940eRF;
import X.C1094410eTc;
import X.C14NT;
import X.C20683015pp;
import X.C21629419e5;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import X.InterfaceC1340650ksm;
import X.InterfaceC1342010kuy;
import X.InterfaceC1350750l94;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.MobParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.sharer.panelv2.SharePanelConfigV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface ShareService {
    boolean allowCommand(Aweme aweme);

    boolean allowEditAweme();

    boolean allowSave(Activity activity, Aweme aweme);

    boolean canShareVideoToWechat(Aweme aweme);

    boolean checkValidSMSInviteCode(String str);

    void clearClip(Context context);

    void forceIgnoreCheckAfterImgSave(String str);

    void genShareCode(Context context, Bundle bundle, Object obj, Object obj2);

    void generateSubtitleSpannable(TextView textView, Context context, int i, String str, String str2, String str3, String str4, String str5);

    UrlModel getAwemeCover(Context context, Aweme aweme);

    String getChannelForIncentive(int i);

    int getChannelIconKeyResId(String str);

    List<AbstractC1069140dor> getCommentOutsideChannelModel(Activity activity);

    LegoRequest getFetchShareSettingRequest();

    InterfaceC1094210eTI getGroupTokenShareChannel(SharePackage sharePackage, String str, int i, MobParams mobParams);

    String getLongUrl(String str);

    Object getLongUrlSync(String str, Continuation<? super String> continuation);

    String getMicroActualCode(String str);

    InterfaceC1094210eTI getMicroCopyLinkChannel(SharePackage sharePackage);

    InterfaceC1094210eTI getMicroQQShareChannel();

    InterfaceC1094210eTI getMicroQQZoneShareChannel();

    InterfaceC1094210eTI getMicroShareToStoryChannel();

    InterfaceC1094210eTI getMicroWeChatMomentsShareChannel();

    InterfaceC1094210eTI getMicroWeChatShareChannel();

    boolean getMuteDownloadForJapanExperiment();

    List<InterfaceC1094210eTI> getPublishChannelList(Activity activity, SharePackage sharePackage);

    InterfaceC1340650ksm getReuseMvThemeHelper(Context context, int i);

    InterfaceC1342010kuy getReuseStickerHelper(Context context, String str);

    SheetAction getSaveLocalSheetAction(Map<String, String> map);

    Object getShareAwemeMethod(IESJsBridge iESJsBridge);

    LegoTask getShareCacheRegisterTask();

    SharePackage getSharePackageFromScene(C1090860eNt c1090860eNt);

    QModel getSocialView(boolean z, boolean z2);

    InterfaceC1094210eTI getUserQQShareChannel(SharePackage sharePackage, User user);

    InterfaceC1094210eTI getUserQQZoneShareChannel(SharePackage sharePackage, User user);

    InterfaceC1094210eTI getUserWeChatMomentsShareChannel(SharePackage sharePackage, User user);

    InterfaceC1094210eTI getUserWeChatShareChannel(SharePackage sharePackage, User user);

    InterfaceC1094210eTI getUserWeiboShareChannel(SharePackage sharePackage, User user, Activity activity);

    boolean handleLiveSchema(Context context, Uri uri);

    void handleSmsInviteCode(String str, String str2);

    void injectUniversalConfig(SharePanelConfig.Builder builder, Activity activity, boolean z);

    boolean isCanShow();

    boolean isCommandDialogShowing(Activity activity);

    boolean isInterceptShare(Intent intent);

    boolean isRemoveLongPressPanelFavoriteBtn();

    boolean isRemoveShareAndNewLongPressPanelFavoriteBtn();

    boolean isShareCommandActivity(Activity activity);

    boolean isShowingShareCommandDialog();

    boolean isUsingSocialActionsPanel();

    void miniAppQrCodeShareDoShare(Activity activity, SharePackage sharePackage, OnMicroShareEventListener onMicroShareEventListener);

    boolean openSocialActionsPanel(Aweme aweme, String str, Bundle bundle);

    SharePackage parseAweme(Context context, Aweme aweme, int i, String str, String str2);

    InterfaceC1094210eTI provideAwemeShareChannel(String str, InterfaceC1094210eTI interfaceC1094210eTI);

    void removeBackFlowCallBack(String str);

    boolean runBackFlow(Bundle bundle, InterfaceC1350750l94 interfaceC1350750l94);

    void setIsCanShow(boolean z);

    void setIsDeepLink(boolean z);

    void setSupportImChannel(InterfaceC1094210eTI interfaceC1094210eTI, boolean z);

    Dialog shareAweme(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, Bundle bundle);

    SharePanelConfigV2 shareAwemeConfig(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, Bundle bundle);

    void shareAwemeToDaily(Aweme aweme, Activity activity, int i, String str, String str2, Bundle bundle);

    void shareChallenge(Activity activity, Challenge challenge, List<? extends Aweme> list, String str, boolean z, String str2, String str3, String str4);

    void shareCollectionFolder(Activity activity, Bundle bundle);

    void shareDspMusic(Activity activity, Music music, C1094410eTc c1094410eTc, Bundle bundle);

    void shareEmojiResource(Activity activity, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    void shareFsRoom(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareGroup(Activity activity, String str, String str2, MobParams mobParams, boolean z, String str3, String str4, boolean z2, String str5, ShareGroupParams shareGroupParams);

    void shareLongVideo(Activity activity, Aweme aweme, LVideoBriefStruct lVideoBriefStruct, EpisodeInfoStructNew episodeInfoStructNew, String str, String str2, String str3, String str4, Map<String, Object> map, Callback<RelationPanelData> callback);

    Dialog shareMiniLuna(FragmentActivity fragmentActivity, Fragment fragment, String str, Aweme aweme, String str2, C1092940eRF c1092940eRF, InterfaceC1084240eDD interfaceC1084240eDD, IImShareCallback iImShareCallback);

    LinkDefaultSharePackage shareMiniLunaPackage(Context context, String str, Aweme aweme, String str2, C1092940eRF c1092940eRF, IImShareCallback iImShareCallback);

    void shareMix(Activity activity, MixStruct mixStruct, List<? extends Aweme> list, String str, Bundle bundle);

    void shareMusic(Activity activity, Music music, C1094410eTc c1094410eTc, List<? extends Aweme> list, String str, String str2, InterfaceC1084240eDD interfaceC1084240eDD);

    void shareMusicFromMusicDetailPage(Activity activity, Music music, C1094410eTc c1094410eTc, List<? extends Aweme> list, String str, String str2, boolean z, InterfaceC1084240eDD interfaceC1084240eDD, String str3, Function0<Unit> function0);

    boolean sharePanelMessageButtonTransformStyle();

    boolean sharePanelSupportMultiSelectContacts();

    void sharePlaylet(Activity activity, SeriesStructV2 seriesStructV2, List<? extends Aweme> list, String str, String str2);

    void sharePrivateAfterPublishDialog(Activity activity, Aweme aweme, int i, boolean z, Function1<? super CanShowPopupWindow, Unit> function1);

    void sharePrivateAfterPublishDialog(Activity activity, Aweme aweme, int i, boolean z, Function1<? super CanShowPopupWindow, Unit> function1, Function1<? super Integer, Unit> function12);

    void shareProfile(C20683015pp c20683015pp);

    void shareProfile(Handler handler, Activity activity, User user, List<? extends Aweme> list, boolean z, String str, String str2, String str3, HashMap<String, String> map, Bundle bundle);

    void shareSticker(Activity activity, NewFaceStickerBean newFaceStickerBean, String str, List<? extends Aweme> list, String str2, String str3);

    void shareTemplate(Activity activity, TemplateResponseItem templateResponseItem, String str, int i, String str2, Boolean bool, String str3);

    void shareToWechat(Aweme aweme, Context context, String str, String str2, String str3, String str4, Map<String, String> map, Function0<Unit> function0, Function0<Unit> function02);

    void shareTrendsFromTrendsDetailPage(String str, Activity activity, TrendsInfo trendsInfo, UrlModel urlModel, String str2, InterfaceC1084240eDD interfaceC1084240eDD);

    Dialog shareWithoutChannel(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, Bundle bundle);

    Dialog showSocialActionsPanel(C1090860eNt c1090860eNt);

    void startCommandShare(C1084000eCp c1084000eCp, String str);

    void tryToShowCommandDialog(ShowCommandDialogParams showCommandDialogParams);
}
