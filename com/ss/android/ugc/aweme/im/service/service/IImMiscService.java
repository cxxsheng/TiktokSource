package com.ss.android.ugc.aweme.im.service.service;

import X.C1731730v3Y;
import X.C1738700vEn;
import X.C1738720vEp;
import X.C2214361Bep;
import X.InterfaceC19870312i2;
import X.InterfaceC503740JiT;
import X.InterfaceC562520Lv5;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;

/* loaded from: classes43.dex */
public interface IImMiscService {
    void appendDiggInfo(Aweme aweme, C1731730v3Y c1731730v3Y);

    void appendDiggInfo(Aweme aweme, String str);

    void appendMsgInfoForAweme(Aweme aweme);

    void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, String str);

    boolean clearImCache();

    void clearResource(boolean z, long j);

    void forceRefreshActionBar();

    int getCurrentUserActiveLevel();

    int getCustomWordsMaxCount();

    String getDefaultFeedEntryInteractText(Context context);

    InterfaceC503740JiT getForceInsertSessionManager();

    C2214361Bep getFrequencyControlSetting(int i);

    IIMFormatOutService getIMFormatOutService();

    String getIMGreetCardNextShowTime();

    File getImCachePath();

    IIMAwemeIdProvider.ImDiggInfo getImDiggInfoFromAweme(Aweme aweme, String str);

    InterfaceC19870312i2 getImPopViewFrequencyManager();

    Bitmap getMosaicBitmapForMomentPfp(Bitmap bitmap);

    String getNewCreateTimeDescriptionForSessionList(Context context, long j);

    int getNewMomentColorByUidWithScopeCheck(String str);

    C1738720vEp getRedPointReporterStatusInfo();

    InterfaceC562520Lv5 getRepairModel();

    void getScreenshotInfo(String str);

    String getSlideBarNoticeTimeDescription(Context context, long j);

    boolean isAwemeValidInIM(Aweme aweme);

    boolean isLiveTalkRoomFloatWindowShowing();

    boolean isNeedToContinuePlayInAct();

    boolean needRequestMicrophoneBySystem();

    void openAlbum(Activity activity, String str);

    Observable<BaseResponse> postChatBlockSetting(int i, long j, List<String> list, List<String> list2, int i2);

    void putSessionUnreadCountCheck(String str, int i, boolean z, List<Integer> list);

    void setFrequencyControlSettings(List<C2214361Bep> list);

    void setLastGroupId(String str, String str2, String str3);

    void setNeedToContinuePlayInAct(boolean z);

    void setUnReadNotification(int i);

    void storageScreenshotInfo(C1738700vEn c1738700vEn);

    void syncFrequencyControlSettings2Server(int i, List<Integer> list);

    IIMAwemeIdProvider.ImDiggInfo unwrapAidIfNecessary(String str);

    void updateSessionCountRips(String str, int i, boolean z, int i2, Integer num);

    String wrapAidIfNecessary(Aweme aweme, String str);
}
