package com.bytedance.android.livesdkapi.service;

import X.AbstractBinderC1450780nkP;
import X.InterfaceC1407350mcM;
import X.InterfaceC1407380mcP;
import X.InterfaceC1407410mcS;
import X.InterfaceC1407440mcV;
import X.InterfaceC1407460mcX;
import X.InterfaceC1407470mcY;
import X.InterfaceC1407780md3;
import X.InterfaceC1416290mqm;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC278990Apq;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.livesdkapi.IRecordStub;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.gamecp.IGameCpService;
import com.bytedance.android.livesdkapi.hybrid.ILiveHybridTool;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.monitor.ILiveHybridMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerFunctionHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.bytedance.android.livesdkapi.service.ILiveServiceForSaas$-CC, reason: invalid class name */
/* loaded from: classes25.dex */
public final /* synthetic */ class ILiveServiceForSaas$CC {
    public static void $default$asyncCheckRoomStatus(InterfaceC1407410mcS interfaceC1407410mcS, long j, String str, InterfaceC278990Apq interfaceC278990Apq) {
    }

    public static IAuthRoutine $default$authRoutine(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static void $default$clearGiftMarkResource(InterfaceC1407410mcS interfaceC1407410mcS) {
    }

    public static View $default$createLiveEntranceView(InterfaceC1407410mcS interfaceC1407410mcS, Context context) {
        return null;
    }

    public static InterfaceC1407380mcP $default$createLiveVerticalViewPager(InterfaceC1407410mcS interfaceC1407410mcS, Context context) {
        return null;
    }

    public static void $default$createPreviewContainerFragment(InterfaceC1407410mcS interfaceC1407410mcS, Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
    }

    public static InterfaceC1416290mqm $default$createSimpleBrowserFragment(InterfaceC1407410mcS interfaceC1407410mcS, Bundle bundle) {
        return null;
    }

    public static void $default$createStartLiveFragment(InterfaceC1407410mcS interfaceC1407410mcS, Context context, Bundle bundle, InterfaceC1448010nfw interfaceC1448010nfw) {
    }

    public static void $default$dismissLiveWindow(InterfaceC1407410mcS interfaceC1407410mcS) {
    }

    public static void $default$dismissLiveWindowAndStop(InterfaceC1407410mcS interfaceC1407410mcS) {
    }

    public static void $default$enterLiveForTask(InterfaceC1407410mcS interfaceC1407410mcS, InterfaceC278990Apq interfaceC278990Apq, CoinTaskStatus coinTaskStatus, Map map) {
    }

    public static IGameCpService $default$gameCpService(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IAuthLogHelper $default$getAuthLogHelper(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static long $default$getAuthToastTimeWithId(InterfaceC1407410mcS interfaceC1407410mcS, String str) {
        return 0L;
    }

    public static AbstractBinderC1450780nkP $default$getBgBroadcastService(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IBroadcastMiniAppService $default$getBroadcastMiniappService(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ICustomizeTool $default$getCustomizeTool(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IDislikeRepository $default$getDislikeRepository(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IOpenFeedRepository $default$getFeedRepository(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static HybridCard $default$getHybridCard(InterfaceC1407410mcS interfaceC1407410mcS, Context context, Uri uri, CommonLifecycle commonLifecycle) {
        return null;
    }

    public static HybridCard $default$getHybridCard(InterfaceC1407410mcS interfaceC1407410mcS, Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        return null;
    }

    public static ILiveHybridMonitor $default$getLiveHybridMonitor(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ILiveHybridTool $default$getLiveHybridTool(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ILivePlayerFunctionHandler $default$getLivePlayerFunctionHandler(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ILivePreviewFragment $default$getLivePreviewFragment(InterfaceC1407410mcS interfaceC1407410mcS, Context context, LiveMetricsParams liveMetricsParams) {
        return null;
    }

    public static InterfaceC1407470mcY $default$getLiveProvider(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static InterfaceC1407440mcV $default$getLivePush(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ILiveStateChecker $default$getLiveStateChecker(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static ILiveStateService $default$getLiveStateService(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IOpenLiveListFactory $default$getOpenLiveListFactory(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static String $default$getOutFlowFeedUrl(InterfaceC1407410mcS interfaceC1407410mcS, String str, String str2, FeedType feedType) {
        return null;
    }

    public static InterfaceC1407460mcX $default$getOuterLiveRoomService(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IInteractFeedViewManager $default$getPreviewInteractFeedViewManager(InterfaceC1407410mcS interfaceC1407410mcS, ViewGroup viewGroup, int i) {
        return null;
    }

    public static InterfaceC1407350mcM $default$getRecommendController(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static IUserRealtimeSignalFeature $default$getUserRealtimeSignalFeature(InterfaceC1407410mcS interfaceC1407410mcS) {
        return null;
    }

    public static boolean $default$handleSchemaFromHost(InterfaceC1407410mcS interfaceC1407410mcS, Context context, Uri uri, boolean z) {
        return false;
    }

    public static void $default$initECFloatWindowService(InterfaceC1407410mcS interfaceC1407410mcS) {
    }

    public static void $default$initFileProvider(InterfaceC1407410mcS interfaceC1407410mcS, String str) {
    }

    public static boolean $default$isDigHoleDevice(InterfaceC1407410mcS interfaceC1407410mcS, Context context) {
        return false;
    }

    public static ILivePreviewCoverView $default$makePreviewCoverView(InterfaceC1407410mcS interfaceC1407410mcS, Context context) {
        return null;
    }

    public static ILivePreviewCoverView $default$makePreviewCoverView(InterfaceC1407410mcS interfaceC1407410mcS, Context context, LiveMetricsParams liveMetricsParams) {
        return null;
    }

    public static ILivePreviewCoverView $default$makePreviewCoverView(InterfaceC1407410mcS interfaceC1407410mcS, Context context, LiveMetricsParams liveMetricsParams, Bundle bundle) {
        return null;
    }

    public static ILivePurePreviewView $default$makePurePreviewView(InterfaceC1407410mcS interfaceC1407410mcS, Context context, LiveMetricsParams liveMetricsParams) {
        return null;
    }

    public static void $default$openAnchorCenter(InterfaceC1407410mcS interfaceC1407410mcS, FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
    }

    public static void $default$setEventListener(InterfaceC1407410mcS interfaceC1407410mcS, InterfaceC1407780md3 interfaceC1407780md3) {
    }

    public static void $default$showLiveWindow(InterfaceC1407410mcS interfaceC1407410mcS, Activity activity, JSONObject jSONObject) {
    }

    public static void $default$updateAppSettings(InterfaceC1407410mcS interfaceC1407410mcS, JSONObject jSONObject) {
    }

    public static void $default$updateSetting(InterfaceC1407410mcS interfaceC1407410mcS, HostSettingKey hostSettingKey, Object obj) {
    }

    public static IRecordStub $default$getLiveRecordStub(InterfaceC1407410mcS interfaceC1407410mcS) {
        return new IRecordStub() { // from class: X.0mcC
        };
    }
}
