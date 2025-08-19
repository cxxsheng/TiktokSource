package com.ss.android.ugc.aweme.live;

import X.AbstractBinderC1450780nkP;
import X.C1HOT;
import X.InterfaceC1407340mcL;
import X.InterfaceC1407350mcM;
import X.InterfaceC1407380mcP;
import X.InterfaceC1407440mcV;
import X.InterfaceC1407460mcX;
import X.InterfaceC1407470mcY;
import X.InterfaceC1407780md3;
import X.InterfaceC1416290mqm;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC278990Apq;
import X.InterfaceC283580AxF;
import X.InterfaceC311710C3q;
import X.InterfaceC904320ZSx;
import X.InterfaceC944200aZL;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdkapi.IRecordStub;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.gamecp.IGameCpService;
import com.bytedance.android.livesdkapi.hybrid.ILiveHybridTool;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.monitor.ILiveHybridMonitor;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerFunctionHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.service.ILiveAnchorCenter;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface ILive extends ILiveService {
    /* bridge */ /* synthetic */ void asyncCheckRoomStatus(long j, String str, InterfaceC278990Apq interfaceC278990Apq);

    /* bridge */ /* synthetic */ IAuthRoutine authRoutine();

    /* bridge */ /* synthetic */ void clearGiftMarkResource();

    /* bridge */ /* synthetic */ View createLiveEntranceView(Context context);

    /* bridge */ /* synthetic */ InterfaceC1407380mcP createLiveVerticalViewPager(Context context);

    /* bridge */ /* synthetic */ void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv);

    /* bridge */ /* synthetic */ InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle);

    /* bridge */ /* synthetic */ void createStartLiveFragment(Context context, Bundle bundle, InterfaceC1448010nfw interfaceC1448010nfw);

    /* bridge */ /* synthetic */ void dismissLiveWindow();

    /* bridge */ /* synthetic */ void dismissLiveWindowAndStop();

    /* bridge */ /* synthetic */ void enterLiveForTask(InterfaceC278990Apq interfaceC278990Apq, CoinTaskStatus coinTaskStatus, Map map);

    Observable<Room> fetchRoomInfo(long j, String str, String str2);

    Observable<Room> fetchRoomInfoWithScene(long j, String str, String str2, String str3);

    /* bridge */ /* synthetic */ IGameCpService gameCpService();

    /* bridge */ /* synthetic */ IAuthLogHelper getAuthLogHelper();

    /* bridge */ /* synthetic */ long getAuthToastTimeWithId(String str);

    /* bridge */ /* synthetic */ AbstractBinderC1450780nkP getBgBroadcastService();

    /* bridge */ /* synthetic */ IBroadcastMiniAppService getBroadcastMiniappService();

    /* synthetic */ ICalendarManager getCalendarManager(Context context);

    /* synthetic */ ILiveCloudGameTraceMonitor getCloudGameTraceMonitor();

    /* bridge */ /* synthetic */ ICustomizeTool getCustomizeTool();

    /* bridge */ /* synthetic */ IDislikeRepository getDislikeRepository();

    /* bridge */ /* synthetic */ IOpenFeedRepository getFeedRepository();

    /* synthetic */ C1HOT getGameStickerServiceV2();

    /* synthetic */ ILiveGameTraceMonitor getGameTraceMonitor();

    /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    /* synthetic */ InterfaceC311710C3q getKtvComponentFeedViewManage();

    /* bridge */ /* synthetic */ ILiveHybridMonitor getLiveHybridMonitor();

    /* bridge */ /* synthetic */ ILiveHybridTool getLiveHybridTool();

    /* synthetic */ ILiveInnerDependentTaskHelper getLiveInnerDependentTaskHelper();

    /* synthetic */ InterfaceC283580AxF getLiveInnerIndependentManage();

    boolean getLiveNotificationSettingEnableShow();

    /* bridge */ /* synthetic */ ILivePlayerFunctionHandler getLivePlayerFunctionHandler();

    /* bridge */ /* synthetic */ ILivePreviewFragment getLivePreviewFragment(Context context, LiveMetricsParams liveMetricsParams);

    /* synthetic */ InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget();

    /* bridge */ /* synthetic */ InterfaceC1407470mcY getLiveProvider();

    /* bridge */ /* synthetic */ InterfaceC1407440mcV getLivePush();

    /* bridge */ /* synthetic */ IRecordStub getLiveRecordStub();

    /* bridge */ /* synthetic */ ILiveStateChecker getLiveStateChecker();

    /* bridge */ /* synthetic */ ILiveStateService getLiveStateService();

    /* synthetic */ long getNotificationOppositeValue(long j);

    /* bridge */ /* synthetic */ IOpenLiveListFactory getOpenLiveListFactory();

    /* bridge */ /* synthetic */ String getOutFlowFeedUrl(String str, String str2, FeedType feedType);

    /* bridge */ /* synthetic */ InterfaceC1407460mcX getOuterLiveRoomService();

    /* bridge */ /* synthetic */ IInteractFeedViewManager getPreviewInteractFeedViewManager(ViewGroup viewGroup, int i);

    /* synthetic */ IPreviewSeiService getPreviewSeiService();

    /* bridge */ /* synthetic */ InterfaceC1407350mcM getRecommendController();

    /* synthetic */ Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2);

    /* bridge */ /* synthetic */ IUserRealtimeSignalFeature getUserRealtimeSignalFeature();

    /* bridge */ /* synthetic */ boolean handleSchemaFromHost(Context context, Uri uri, boolean z);

    /* bridge */ /* synthetic */ void initECFloatWindowService();

    /* bridge */ /* synthetic */ void initFileProvider(String str);

    /* bridge */ /* synthetic */ boolean isDigHoleDevice(Context context);

    /* synthetic */ boolean isSupportedCommonInteractFeedView(int i, int i2);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle);

    /* bridge */ /* synthetic */ ILivePurePreviewView makePurePreviewView(Context context, LiveMetricsParams liveMetricsParams);

    /* synthetic */ void notificationSettingModify(Context context, String str, long j, String str2, InterfaceC944200aZL interfaceC944200aZL, boolean z);

    /* bridge */ /* synthetic */ void openAnchorCenter(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter);

    void openLiveFeedActivity(Context context, HashMap<String, String> map);

    boolean openLiveRecord();

    boolean openLiveRecordByJSB(JSONObject jSONObject);

    boolean openLiveRecordBySchema(String str);

    boolean openLiveRecordBySchema(String str, Activity activity);

    /* synthetic */ ParseSeiData parseSeiDataBySei(String str);

    /* synthetic */ void postDialogSuccess(boolean z);

    void refreshLoginState();

    /* synthetic */ void registerUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);

    void reportAwemeStats(Map<String, String> map);

    /* bridge */ /* synthetic */ void setEventListener(InterfaceC1407780md3 interfaceC1407780md3);

    /* synthetic */ void setOnNeedMuteAudioFullPage(boolean z);

    /* bridge */ /* synthetic */ void showLiveWindow(Activity activity, JSONObject jSONObject);

    /* synthetic */ void unRegisterUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);

    /* bridge */ /* synthetic */ void updateAppSettings(JSONObject jSONObject);

    /* bridge */ /* synthetic */ void updateSetting(HostSettingKey hostSettingKey, Object obj);
}
