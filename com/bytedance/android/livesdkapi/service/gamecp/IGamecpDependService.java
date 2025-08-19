package com.bytedance.android.livesdkapi.service.gamecp;

import X.InterfaceC1095690eVg;
import X.InterfaceC1236290iAS;
import X.InterfaceC1415550mpa;
import X.InterfaceC1460490o04;
import X.InterfaceC1460980o0r;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.message.Text;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.gamecp.GamecpDependService")
/* loaded from: classes35.dex */
public interface IGamecpDependService extends IService {
    Fragment createCommonVerifyFragment(Context context, Bundle bundle);

    Object dataCenterOperate(boolean z, String str, Object obj, Object obj2);

    void dataMapping(String str, String str2, Map<String, String> map);

    void fullDialogHoverStateChange(int i, int i2, int i3);

    void gamePrivacyMonitorEnsureRelease();

    Map<String, Object> getAdLogExtra();

    IAiService getAiService();

    int getCurrentScene();

    String getEventLiveType();

    String getFunctionType();

    Long getGameCategoryId();

    String getGamePromoteSceneSub();

    IHybridService getHybridService();

    String getIfClearModeValueWithClick();

    String getIfClearModeValueWithIntroCardShow();

    ILiveFloatViewService getLiveFloatViewService();

    InterfaceC1460980o0r getLiveIMService();

    InterfaceC1095690eVg getLiveMiniGamePlayService();

    ILiveMonitorService getLiveMonitorService();

    ILiveMultiLinkService getLiveMultiLinkService();

    ILiveRoomLandScapeService getLiveRoomLandScapeService();

    String getLiveSdkVersion();

    Map<String, Object> getLiveSettingMap();

    <T> T getLiveSettingValue(String str, Type type, T t2, T t3, Boolean bool);

    <T> T getLiveSettingsValue(String str, T t2);

    String getLiveTypeForH5();

    String getPreviewEventLiveType();

    Map<String, Object> getPreviewTrackParams(String str, String str2, String str3);

    String getProtectedName(String str, String str2);

    long getStartRoomTime();

    long getTimeStamp(String str, String str2);

    boolean handle(Context context, Uri uri);

    boolean handle(Context context, String str);

    boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);

    boolean hasFullWatchRight();

    boolean hasToolbarShow();

    boolean hideToolbar(boolean z);

    void insertLivePublishMessage(String str);

    boolean isAnchor();

    boolean isEqualOnVoice();

    boolean isLivePlayerClientMute();

    boolean isNewLandscape();

    void logV3NoPrefix(String str, Map<String, String> map);

    void muteLivePlayerClient();

    void notifyLiveLoginEvent(boolean z, IUser iUser);

    Spannable parseText2Spannable(Text text, String str);

    void pauseLive();

    void putFunctionTypeToLogMap(Map<String, String> map, int i);

    void resumeLive(InterfaceC1460490o04 interfaceC1460490o04);

    void sendLiveAdLog(String str, String str2, Long l, JSONObject jSONObject, boolean z);

    void sendLiveAdLogForSaas(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> map);

    void setGameDetailCameraOperation(boolean z);

    void setLiveLogData(HashMap<String, String> map);

    void setOrientation(int i);

    void setPromoteInstanceId(String str);

    <T> Observable<T> shareFlavorObservable(Observable<T> observable);

    boolean shouldRegisterAnimationListener(String str, String str2);

    void showAnchorFloatBallGamePromoteNotice(Integer num, String str, String str2, String str3, String str4, long j, String str5);

    void showInteractionAndEnterRoom(String str);

    void showLiveAdLandingPage(Context context, Bundle bundle, FragmentManager fragmentManager);

    void showUserPanel(String str);

    Observable<String> subscribeLiveMessage(int i);

    void toolbarMoveToFold(boolean z, int i);

    UserType tryGetTargetUserType(long j);

    void unMuteLivePlayerClient();

    void updateAnchorFloatBallDownloadData(int i, boolean z, int i2, boolean z2, boolean z3);

    void updatePlayData(String str, int i);

    void updateTeamApplyMsg(String str, boolean z, long j);

    boolean userNameIsProtected();

    void verify(Activity activity, String str, String str2, Bundle bundle, InterfaceC1236290iAS interfaceC1236290iAS, Map<String, String> map, boolean z);

    void verifyV3(Context context, String str, String str2, boolean z, InterfaceC1415550mpa interfaceC1415550mpa);
}
