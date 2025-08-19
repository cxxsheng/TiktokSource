package com.im.platform.aweme.ug;

import X.C1089860eMH;
import X.C1848080y5D;
import X.InterfaceC1093910eSo;
import X.InterfaceC1842810xwi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IShareAbility {
    void addVideoMsgResponseMobParams(InterfaceC1842810xwi interfaceC1842810xwi);

    void contactIsNull();

    void downloadSticker(Context context, String str, boolean z);

    boolean enableElderMode();

    boolean enableMarkTimeShare();

    void enterLikeList(int i);

    void executeSharePlatformQRCodeAction(Context context, SharePackage sharePackage);

    Aweme extractAwemeFromSharePackage(SharePackage sharePackage);

    C1848080y5D extractLiveFromSharePackage(SharePackage sharePackage);

    void fillLogParams(SharePackage sharePackage, Map<String, String> map);

    int getActionCacheCount();

    UrlModel getAwemeCover(Context context, Aweme aweme);

    float getBigFontScale();

    String getChannelForIncentive(int i);

    Map<String, String> getExtraLogParams(SharePackage sharePackage);

    String getExtraMobEventMapForChannelClick(SharePackage sharePackage);

    int getFriendCacheCount();

    String getGroupSharePackage_ENTER_METHOD();

    String getKEY_COLLECTION_ID();

    String getKEY_TAB_ID();

    int getLANDSCAPE_UI_TYPE_V2();

    String getMicroGameScene();

    List<IMContact> getMixRecentShareList(boolean z);

    Pair<List<IMContact>, List<Long>> getMixRecentShareListV2(boolean z);

    String getREPLAY_ID();

    List<String> getRecentShareGroupsList();

    List<IMContact> getRecentShareUserWithShareTimes(boolean z);

    String getSHARE_IM_LOAD_TIME();

    Object getShareCallbackInMiniLunaSharePackage(SharePackage sharePackage);

    IMContact getSharePanelFlowContact();

    boolean isAwemeSharePackage(SharePackage sharePackage);

    boolean isContactListContainFlow(List<? extends IMContact> list);

    boolean isDialogB();

    boolean isFlowContact(IMContact iMContact);

    Boolean isLiveAnnounceBullet(SharePackage sharePackage);

    boolean isLiveSharePackage(SharePackage sharePackage);

    boolean isLongVideoSharePackage(SharePackage sharePackage);

    boolean isMarkTimeShareReceiverEnable();

    boolean isMiniLunaSharePackage(SharePackage sharePackage);

    boolean isShareImBan();

    boolean isSharePanelFlowFollowRecent();

    boolean isWebSharePackage(SharePackage sharePackage);

    boolean needCheckReport();

    Boolean needDownloadAction(Aweme aweme, String str);

    void onContactLoadEnd();

    void onContactRendEnd();

    void onStartContactLoad();

    void openMicroGame(Context context, String str, String str2);

    Dialog openSharePanel(FragmentActivity fragmentActivity, C1089860eMH c1089860eMH);

    SharePackage parseAweme(Context context, Aweme aweme, int i, String str, String str2);

    void parseLiveShareMediaPath(SharePackage sharePackage, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12);

    void recordLastShareType(String str);

    void resizeTextSizeForLargeFontMode(TextView textView, Float f);

    void resizeViewWidthOrHeight(View view, Integer num, Integer num2, Integer num3, boolean z);

    void saveImgFileName(Context context, String str);

    void screenStart(String str);

    void setSharePanelImage(RemoteImageView remoteImageView, SharePackage sharePackage);

    void shareEmojiResource(Activity activity, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    void shareGroup(Activity activity, String str, String str2, InterfaceC1093910eSo interfaceC1093910eSo, boolean z, String str3, String str4, boolean z2, String str5, Object obj);

    void showCreateGroupShareQrCodeDialog(Context context, Object obj, Object obj2, Object obj3, Function0<Unit> function0);

    Dialog showMultiImageSelectionDialog(Activity activity, CharSequence charSequence, CharSequence charSequence2, String str, Aweme aweme, List<Integer> list, Function1<? super List<ImageUrlStruct>, Unit> function1);

    void showSocialActionsPanel(Aweme aweme, Context context, Fragment fragment, String str);

    void startRecordMVTemplate(Activity activity, String str, String str2, Integer num, Map<String, String> map);

    boolean supportAutoSelectContact();

    void tryShowLikeDialog(Context context);
}
