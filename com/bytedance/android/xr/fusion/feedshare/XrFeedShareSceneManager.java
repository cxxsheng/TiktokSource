package com.bytedance.android.xr.fusion.feedshare;

import X.AbstractC1816440xGB;
import X.AbstractC1817700xID;
import X.C1442905e4;
import X.C149B;
import X.C149D;
import X.C1812680xA7;
import X.C1812720xAB;
import X.C1814930xDk;
import X.C1814980xDp;
import X.C1815160xE7;
import X.C1815170xE8;
import X.C1815190xEA;
import X.C1815220xED;
import X.C1815290xEK;
import X.C1815410xEW;
import X.C1815550xEk;
import X.C1815600xEp;
import X.C1816600xGR;
import X.C1816900xGv;
import X.C1816960xH1;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1817530xHw;
import X.C1817570xI0;
import X.C1817870xIU;
import X.C1820480xMh;
import X.C1822330xPg;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C19590911e4;
import X.C500380Jd3;
import X.C776370UQu;
import X.C778180UXt;
import X.InterfaceC1813980xCD;
import X.InterfaceC1815070xDy;
import X.InterfaceC1815260xEH;
import X.InterfaceC1815310xEM;
import X.InterfaceC1815330xEO;
import X.InterfaceC1815360xER;
import X.InterfaceC1816770xGi;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$onRinging$interactStateCallback$1;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.DismissType;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.fusion.ShareFeedScrollGuideDialog;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareRoomABExpr;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareRoomConfig;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.clock.XrRoomClockController;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareEndReason;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedSharePayload;
import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.api.model.RoomType;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.impl.settings.XrFloatWindowShareVideoBlock;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.monitor.XrMonitorManager;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.DispatchRequest;
import com.bytedance.android.xr.xrsdk_api.model.DispatchType;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.PullCMDResponse;
import com.bytedance.android.xr.xrsdk_api.model.PullRequest;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.SEIType;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrFeedShareSyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgMonitorInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;
import com.bytedance.android.xrsdk.api.host.IXrFeedShareService;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrsdk.api.host.ShareFeedStreamType;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.host.XrFeedShareServiceImpl;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS11S1000100_36;
import kotlin.jvm.internal.ALambdaS15S0220000_36;
import kotlin.jvm.internal.ALambdaS20S0120000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS67S0010000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS9S1310000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrFeedShareSceneManager implements InterfaceC1813980xCD, ByteXGenericLifecycleObserver {
    public static final XrFeedShareSceneManager$roomActionCallback$1 A;
    public static final XrFeedShareSceneManager a = new XrFeedShareSceneManager();
    public static XrRoomInfo b;
    public static Fragment c;
    public static InterfaceC1815260xEH d;
    public static Object e;
    public static volatile boolean f;
    public static volatile XrFeedShareLocalInfo g;
    public static boolean h;
    public static IXrFeedShareEventCallback i;
    public static boolean j;
    public static boolean k;
    public static boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static final IXrFeedShareService f7389m;
    public static final Lazy n;
    public static IXrFeedShareAbility o;
    public static XrRoomClockController p;
    public static String q;
    public static boolean r;
    public static Function0<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f7390t;
    public static FeedShareDataItemModel u;
    public static boolean v;
    public static final C1815160xE7 w;
    public static volatile boolean x;
    public static final List<String> y;
    public static InterfaceC1815360xER z;

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static boolean LJIILLIIL() {
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        if (g == null || (xrFeedShareLocalInfo = g) == null || xrFeedShareLocalInfo.LJFF) {
            return false;
        }
        return true;
    }

    public static boolean LJJIII() {
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null && iXrFeedShareService.LJ()) {
            return true;
        }
        return false;
    }

    public static void LJII() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "checkAndDestroyFeedShareFloatWindow", 1);
        if (LJJ()) {
            C1822620xQ9.LIZLLL(AFLambdaS334S0000000_36.get$arr$(134));
        }
    }

    public static boolean LJIL() {
        ItemSharingParam itemSharingParam;
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            Long sharing_user = itemSharingParam.getSharing_user();
            long jLIZJ = XrUserManager.LIZJ();
            if (sharing_user != null && sharing_user.longValue() == jLIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJ() {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        if (!LJIILLIIL() || d == null || (xrRoomInfo = b) == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.isFeedShareFloatWindow()) {
            return false;
        }
        return true;
    }

    public static boolean LJJI() {
        if (f && LJIILLIIL()) {
            if (c != null || d != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJIFFI() {
        Bundle bundleLJFF;
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null && (bundleLJFF = iXrFeedShareService.LJFF()) != null && bundleLJFF.getBoolean("play_control_enable")) {
            return true;
        }
        return false;
    }

    public static boolean LJJII() {
        boolean zLJFF = C19590911e4.LJFF(XQContext.INSTANCE.getContextSecurity());
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null && iXrFeedShareService.LJ()) {
            if (!zLJFF || Build.VERSION.SDK_INT < 31) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJIIJ() {
        Bundle bundleLJFF;
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null && (bundleLJFF = iXrFeedShareService.LJFF()) != null && bundleLJFF.getBoolean("support_float_window")) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ() {
        XrEvnModel xrEvnModel;
        FeedShareRoomABInfo feedShareRoomABInfo;
        XrEvnModel xrEvnModel2;
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.getAutoOpenCastVideoPanel()) {
            XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
            if (xrFeedShareLocalInfo != null) {
                feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
            } else {
                feedShareRoomABInfo = null;
            }
            if (C1815170xE8.LIZIZ(feedShareRoomABInfo)) {
                XrRoomInfo xrRoomInfo2 = b;
                if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null) {
                    xrEvnModel2.setAutoOpenCastVideoPanel(false);
                }
                LJJJJI();
            }
        }
    }

    public static boolean LJIIZILJ() {
        C1815190xEA c1815190xEA;
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null && c1815190xEA.LIZIZ > 0 && LJIILLIIL()) {
            if (c != null || d != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIJJ() {
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        Long sharing_user;
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null) {
            serverRoom = xrRoomInfo.LIZJ;
        } else {
            serverRoom = null;
        }
        p = new XrRoomClockController(serverRoom, AFLambdaS394S0000000_36.get$arr$(19));
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null && (sharing_user = itemSharingParam.getSharing_user()) != null) {
            long jLongValue = sharing_user.longValue();
            XrRoomClockController xrRoomClockController = p;
            if (xrRoomClockController != null) {
                XrRoomClockController.LIZ(xrRoomClockController, String.valueOf(jLongValue));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$roomActionCallback$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$xrFeedShareService$1$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0xE7] */
    static {
        IXrFeedShareService iXrFeedShareService;
        XrFeedShareServiceImpl xrFeedShareServiceImplLJIILL = XrtcHostServiceImpl.LJIJJLI().LJIILL();
        if (xrFeedShareServiceImplLJIILL != 0) {
            xrFeedShareServiceImplLJIILL.LJJIFFI(new C149D() { // from class: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$xrFeedShareService$1$1
                @Override // X.C149D
                public final boolean LIZIZ() {
                    return C1820480xMh.LIZ(XrFeedShareSceneManager.b);
                }

                @Override // X.C149D
                public final View getGameListView() {
                    IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                    if (iXrFeedShareEventCallback != null) {
                        return iXrFeedShareEventCallback.getGameListView();
                    }
                    return null;
                }

                @Override // X.C149D
                public final boolean LIZ() {
                    FeedShareRoomABInfo feedShareRoomABInfo;
                    XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo != null) {
                        feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
                    } else {
                        feedShareRoomABInfo = null;
                    }
                    if (!C1815170xE8.LIZIZ(feedShareRoomABInfo) && !C1820480xMh.LIZ(XrFeedShareSceneManager.b)) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C149D
                public final void onClickStartFeedShare(Object obj) {
                    XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                    if (xrRoomInfo instanceof VoipRoomInfo) {
                        Intrinsics.checkNotNull(xrRoomInfo, "null cannot be cast to non-null type com.bytedance.android.xr.group.room.VoipRoomInfo");
                        if (xrRoomInfo.LJIJJLI().LJII()) {
                            XrFeedShareSceneManager.e = obj;
                            xrRoomInfo.LJIJJLI().LIZJ(260, true, true, AFLambdaS394S0000000_36.get$arr$(24));
                        }
                    }
                }
            });
            iXrFeedShareService = xrFeedShareServiceImplLJIILL;
        } else {
            iXrFeedShareService = null;
        }
        f7389m = iXrFeedShareService;
        n = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(136));
        v = true;
        w = new IXrtcHostFeedShareComponent() { // from class: X.0xE7
            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIIZILJ() {
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJJIJ() {
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJJIIJZLJL() {
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LIZIZ() {
                FeedShareRoomABInfo feedShareRoomABInfo;
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null) {
                    feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
                } else {
                    feedShareRoomABInfo = null;
                }
                return C1815170xE8.LIZ(feedShareRoomABInfo);
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final IXrtcHostFeedShareComponent.XrVoiceTraitListener LIZJ() {
                IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                if (iXrFeedShareAbility != null) {
                    return iXrFeedShareAbility.getVoiceTrait();
                }
                return null;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJIL() {
                XrFeedShareSceneManager.a.getClass();
                return XrFeedShareSceneManager.LJJJJL();
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final long LJJIII() {
                XrFeedShareSceneManager.a.getClass();
                return XrFeedShareSceneManager.LJIIL();
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final View getMicrophoneViewExternal() {
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    return iXrFeedShareEventCallback.getMicrophoneViewExternal();
                }
                return null;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final String getRoomId() {
                ServerRoom serverRoom;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    return serverRoom.getRoomId();
                }
                return null;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LIZLLL() {
                ItemSharingParam itemSharingParam;
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
                    itemSharingParam.setSharing_user(Long.valueOf(XrUserManager.LIZJ()));
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJ() {
                XrEvnModel xrEvnModel;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.isFeedShareFloatWindow()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final ArrayList<Integer> LJIILIIL() {
                ArrayList<Integer> arrayListLIZ;
                C785070UkA c785070UkA = XrFloatWindowShareVideoBlock.LIZ;
                C785070UkA c785070UkA2 = (C785070UkA) XrFloatWindowShareVideoBlock.LIZIZ.getValue();
                if (c785070UkA2 == null || (arrayListLIZ = c785070UkA2.LIZ()) == null) {
                    return new ArrayList<>();
                }
                return arrayListLIZ;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIJ() {
                XrFeedShareSceneManager.a.getClass();
                XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$showShareFeedScrollGuideDialog$run$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                        if (activityLJ != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ShareFeedScrollGuideDialog(activityLJ, new XrFeedShareSceneManager$showShareFeedScrollGuideDialog$run$1$1$1(XrFeedShareSceneManager.a)));
                        }
                    }
                });
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final String LJJII() {
                Long sharing_user;
                ItemSharingParam itemSharingParam;
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
                    sharing_user = itemSharingParam.getSharing_user();
                } else {
                    sharing_user = null;
                }
                return String.valueOf(sharing_user);
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJJIIJ() {
                XrEvnModel xrEvnModel;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.isFeedShareFloatWindow()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final long LJIILJJIL() {
                long audioLongAddress;
                IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                if (iXrFeedShareAbility != null) {
                    audioLongAddress = iXrFeedShareAbility.getAudioLongAddress();
                } else {
                    audioLongAddress = 0;
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPlayerWrapperPoint audioLongAddress = ");
                sb.append(audioLongAddress);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
                return audioLongAddress;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final List<String> LJIILL() {
                List<ServerRoomParticipant> listLJIILL;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo != null && (listLJIILL = xrRoomInfo.LJIILL()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILL, 10));
                    Iterator<T> it = listLJIILL.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((ServerRoomParticipant) it.next()).getUserImUid()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJIJI() {
                XrFeedShareLocalInfo xrFeedShareLocalInfo;
                FeedShareRoomABInfo feedShareRoomABInfo;
                FeedShareRoomABInfo feedShareRoomABInfo2;
                Integer supportPhotos;
                XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo2 != null && xrFeedShareLocalInfo2.LIZJ != null) {
                    XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                    if ((xrFeedShareLocalInfo3 != null && (feedShareRoomABInfo2 = xrFeedShareLocalInfo3.LIZJ) != null && (supportPhotos = feedShareRoomABInfo2.getSupportPhotos()) != null && supportPhotos.intValue() == 1) || (xrFeedShareLocalInfo = XrFeedShareSceneManager.g) == null || (feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ) == null || feedShareRoomABInfo.getSupportPhotos() == null) {
                        return true;
                    }
                    return false;
                }
                XrFeedShareRoomConfig xrFeedShareRoomConfig = XrFeedShareRoomABExpr.LIZ;
                return XrFeedShareRoomABExpr.LIZJ;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJIJJ() {
                FeedShareRoomABInfo feedShareRoomABInfo;
                Integer supportLongVideoDetailEntrance;
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null) {
                    feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
                } else {
                    feedShareRoomABInfo = null;
                }
                XrFeedShareSceneManager.a.getClass();
                if (!XrFeedShareSceneManager.LJJIIJ()) {
                    return false;
                }
                if (feedShareRoomABInfo == null) {
                    if (!XrFeedShareRoomABExpr.LIZLLL && !XrFeedShareRoomABExpr.LJFF) {
                        return false;
                    }
                } else {
                    Integer supportLongVideoTab = feedShareRoomABInfo.getSupportLongVideoTab();
                    if ((supportLongVideoTab == null || supportLongVideoTab.intValue() != 1) && ((supportLongVideoDetailEntrance = feedShareRoomABInfo.getSupportLongVideoDetailEntrance()) == null || supportLongVideoDetailEntrance.intValue() != 1)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final boolean LJJIFFI() {
                FeedShareRoomABInfo feedShareRoomABInfo;
                Integer supportPinch;
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null) {
                    feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
                } else {
                    feedShareRoomABInfo = null;
                }
                if (feedShareRoomABInfo == null) {
                    XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ = XrFeedShareRoomABExpr.LIZ();
                    if (xrFeedShareRoomConfigLIZ != null && (supportPinch = xrFeedShareRoomConfigLIZ.getSupportPinch()) != null && supportPinch.intValue() == 1) {
                        return true;
                    }
                    return false;
                }
                Integer supportPinch2 = feedShareRoomABInfo.getSupportPinch();
                if (supportPinch2 != null && supportPinch2.intValue() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void onRequestLandscape() {
                String roomId;
                ServerRoom serverRoom;
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.onRequestLandscape();
                }
                String str = C1817500xHt.LIZ;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                String strLIZ = null;
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                XrFeedShareSceneManager.a.getClass();
                FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
                if (feedShareDataItemModel != null) {
                    strLIZ = feedShareDataItemModel.LIZ();
                }
                C1817500xHt.LJIIIZ(roomId, "lateral", strLIZ);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJJI() {
                /*
                    r5 = this;
                    com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
                    if (r0 == 0) goto L46
                    com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
                    if (r0 == 0) goto L46
                    java.lang.Long r0 = r0.getSharing_user()
                    long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                    if (r0 == 0) goto L46
                    long r1 = r0.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L46
                    r0 = 1
                L1b:
                    r2 = 0
                    if (r0 == 0) goto L29
                    X.0xTV r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZ()
                    if (r0 == 0) goto L28
                    java.lang.String r2 = r0.LJFF()
                L28:
                    return r2
                L29:
                    com.bytedance.android.xr.group.room.XrRoomInfo r1 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
                    if (r1 == 0) goto L28
                    com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
                    if (r0 == 0) goto L44
                    com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
                    if (r0 == 0) goto L44
                    java.lang.Long r0 = r0.getSharing_user()
                L39:
                    com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r0 = r1.LJI(r0)
                    if (r0 == 0) goto L28
                    java.lang.String r2 = r0.getUserSecUid()
                    return r2
                L44:
                    r0 = r2
                    goto L39
                L46:
                    r0 = 0
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815160xE7.LJJI():java.lang.String");
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public void onEnterCleanModeEvent(boolean z2) {
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.onEnterCleanModeEvent(z2);
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void updateTextureViewVisible(boolean z2) {
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.updateTextureViewVisible(z2);
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void updatePinchMode(boolean z2) {
                XrFusionTextureViewController xrFusionTextureViewController;
                XrFusionTexturePresenter xrFusionTexturePresenter;
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.updatePinchMode(z2);
                }
                if (z2 && (xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m) != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                    xrFusionTexturePresenter.LJ();
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIJJLI(Fragment fragment) {
                ServerRoom serverRoom;
                String str;
                Integer num;
                XrFeedShareLocalInfo xrFeedShareLocalInfo;
                XrRoomInfo xrRoomInfo;
                ServerRoom serverRoom2;
                List<ServerRoomParticipant> participantList;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFragmentLoaded isCurrentUserSharing = ");
                XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                xrFeedShareSceneManager.getClass();
                sb.append(XrFeedShareSceneManager.LJIL());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
                XrFeedShareSceneManager.c = fragment;
                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null && serverRoom.getRoomId() != null) {
                    XrFeedShareSceneManager.LJIJJ();
                    if (XrFeedShareSceneManager.LJIL() || (((xrFeedShareLocalInfo = XrFeedShareSceneManager.g) != null && xrFeedShareLocalInfo.LJIIZILJ != null) || ((xrRoomInfo = XrFeedShareSceneManager.b) != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && (participantList = serverRoom2.getParticipantList()) != null && participantList.size() == 0))) {
                        Object obj = XrFeedShareSceneManager.e;
                        if (obj != null) {
                            XrFeedShareSceneManager.LJJJJJL(xrFeedShareSceneManager, null, null, false, false, obj, 63);
                            XrFeedShareSceneManager.e = null;
                            return;
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
                        if (xrFeedShareLocalInfo2 != null) {
                            str = xrFeedShareLocalInfo2.LJIIZILJ;
                        } else {
                            str = null;
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                        if (xrFeedShareLocalInfo3 != null && xrFeedShareLocalInfo3.LJIIZILJ != null) {
                            num = 101;
                        } else {
                            num = null;
                        }
                        XrFeedShareSceneManager.LJJJJJL(xrFeedShareSceneManager, str, num, false, false, null, 124);
                    }
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJJIIZ(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, C1ISH c1ish) {
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.onActivityInfoChanged(xrTogetherFeedActivityInfo, c1ish);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v3 */
            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIILLIIL(int i2, int i3) throws JSONException {
                C1815190xEA c1815190xEA;
                ?? r8;
                String roomId;
                InterfaceC1815330xEO interfaceC1815330xEO;
                AbstractC1817700xID abstractC1817700xIDLIZIZ;
                ServerRoom serverRoom;
                XrRoomInfo xrRoomInfo;
                ServerRoom serverRoom2;
                String roomId2;
                ServerRoom serverRoom3;
                XrEvnModel xrEvnModel;
                InterfaceC1815330xEO interfaceC1815330xEO2;
                AbstractC1817700xID abstractC1817700xIDLIZIZ2;
                if (i2 == 5) {
                    XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                    if (xrRoomInfo2 != null && (interfaceC1815330xEO2 = xrRoomInfo2.LJJIJL) != null && (abstractC1817700xIDLIZIZ2 = interfaceC1815330xEO2.LIZIZ("feed_first_frame")) != null) {
                        abstractC1817700xIDLIZIZ2.LIZ(0, null);
                    }
                    XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null) {
                        XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && xrEvnModel.isFromWindow()) {
                            r8 = 1;
                        } else {
                            r8 = 0;
                        }
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onVideoPlayerEventCallback status = ");
                        sb.append(i2);
                        sb.append(", isFromWindow = ");
                        sb.append((boolean) r8);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
                        if (c1815190xEA.LJIIJ == 0 && c1815190xEA.LJII > 0 && (xrRoomInfo = XrFeedShareSceneManager.b) != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && serverRoom2.isStatusValid()) {
                            c1815190xEA.LJIIJ = System.currentTimeMillis();
                            C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                            XrRoomInfo xrRoomInfo4 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo4 != null && (serverRoom3 = xrRoomInfo4.LIZJ) != null) {
                                roomId2 = serverRoom3.getRoomId();
                            } else {
                                roomId2 = null;
                            }
                            long j2 = c1815190xEA.LJIIJ - c1815190xEA.LJII;
                            String strValueOf = String.valueOf(i3);
                            Long lValueOf = Long.valueOf(j2);
                            Integer num = 1;
                            Integer numValueOf = Integer.valueOf((int) r8);
                            JSONObject jSONObject = new JSONObject();
                            c1817530xHw.getClass();
                            if (roomId2 != null) {
                                try {
                                    jSONObject.put("room_id", roomId2);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.fee8", "lfeshdev1firfrafuscr", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            if (num != null) {
                                jSONObject.put("is_success", num.intValue());
                            }
                            if (lValueOf != null) {
                                jSONObject.put("duration", lValueOf.longValue());
                            }
                            if (strValueOf != null) {
                                jSONObject.put("aweme_type", strValueOf);
                            }
                            if (numValueOf != null) {
                                jSONObject.put("is_from_window", numValueOf.intValue());
                            }
                            C1817530xHw.LJI("rtv_feed_share_dev_first_frame_full_screen", jSONObject);
                            IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                            if (iXrFeedShareEventCallback != null) {
                                iXrFeedShareEventCallback.onVideoFirstFrameShow();
                            }
                        }
                        if (!c1815190xEA.LJIILJJIL) {
                            C1817530xHw c1817530xHw2 = C1817530xHw.LIZ;
                            XrRoomInfo xrRoomInfo5 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo5 != null && (serverRoom = xrRoomInfo5.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            } else {
                                roomId = null;
                            }
                            C1817530xHw.LIZLLL(c1817530xHw2, roomId, Long.valueOf(c1815190xEA.LJIIJ - c1815190xEA.LJII), 1, null, String.valueOf(i3), 40);
                            c1815190xEA.LJIILJJIL = true;
                            XrRoomInfo xrRoomInfo6 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo6 != null && (interfaceC1815330xEO = xrRoomInfo6.LJJIJL) != null && (abstractC1817700xIDLIZIZ = interfaceC1815330xEO.LIZIZ("feed_first_frame")) != null) {
                                abstractC1817700xIDLIZIZ.LIZ(0, null);
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIIJJI(Long l2, String str, Boolean bool) {
                XrFeedShareSceneManager.a.getClass();
                XrFeedShareSceneManager.LJJJJJ(bool, l2, str);
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJJIIZI(String aid, String ownerUid, C1ISI c1isi) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.onFirstInsertAwemeGet(aid, ownerUid, c1isi);
                }
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJJ(boolean z2, int i2, Observer<Long> observer) {
                FusionFeatureManager fusionFeatureManagerLJIIJJI;
                FusionFeatureManager fusionFeatureManagerLJIIJJI2;
                Intrinsics.checkNotNullParameter(observer, "observer");
                if (z2) {
                    XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                    if (xrRoomInfo != null && (fusionFeatureManagerLJIIJJI2 = xrRoomInfo.LJIIJJI()) != null) {
                        FusionFeatureManager.FusionFeature feature = C1815030xDu.LIZ(i2);
                        Intrinsics.checkNotNullParameter(feature, "feature");
                        MutableLiveData<Long> mutableLiveData = fusionFeatureManagerLJIIJJI2.LIZIZ.get(feature);
                        if (mutableLiveData != null) {
                            mutableLiveData.observeForever(observer);
                            return;
                        }
                        return;
                    }
                    return;
                }
                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                if (xrRoomInfo2 == null || (fusionFeatureManagerLJIIJJI = xrRoomInfo2.LJIIJJI()) == null) {
                    return;
                }
                FusionFeatureManager.FusionFeature feature2 = C1815030xDu.LIZ(i2);
                Intrinsics.checkNotNullParameter(feature2, "feature");
                MutableLiveData<Long> mutableLiveData2 = fusionFeatureManagerLJIIJJI.LIZIZ.get(feature2);
                if (mutableLiveData2 == null) {
                    return;
                }
                mutableLiveData2.removeObserver(observer);
            }

            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent
            public final void LJIIL(String str, Integer num, Boolean bool, HashMap<String, String> map) throws JSONException {
                String strLIZLLL;
                String str2;
                String roomId;
                ServerRoom serverRoom;
                String roomId2;
                ServerRoom serverRoom2;
                Integer num2;
                String strLIZ;
                String str3;
                String str4;
                String roomId3;
                String str5;
                Long lValueOf;
                String str6;
                XrEvnModel xrEvnModel;
                ServerRoom serverRoom3;
                HashMap<String, String> map2;
                HashMap<String, String> map3;
                String roomId4;
                Object obj;
                ServerRoom serverRoom4;
                final C08O8 c08o8LIZIZ;
                C1814670xDK c1814670xDK;
                IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
                if (iXrFeedShareEventCallback != null) {
                    iXrFeedShareEventCallback.onCurrentSelectPageChanged(str, map);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("滑动视频实时数据：   \nsharing_user:");
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo == null || (c1814670xDK = xrRoomInfo.LJJIJLIJ) == null || (strLIZLLL = c1814670xDK.LIZLLL) == null) {
                    strLIZLLL = XrHostInquireUtils.LIZ().getCurrentUser().LIZLLL();
                }
                sb.append(strLIZLLL);
                sb.append("\naid:");
                sb.append(str);
                sb.append("\nplay_index:");
                sb.append(map.get("play_index"));
                sb.append("\nfeed_type:");
                sb.append(map.get("operator_tag"));
                sb.append("\n ");
                final String strRelease = StringBuilderCache.release(sb);
                if (XrDebugUtils.LIZ() && (c08o8LIZIZ = C2240108jM.LIZIZ()) != null) {
                    TimonTransmit.android_view_View_post(c08o8LIZIZ.LIZIZ, new Runnable() { // from class: X.08O7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FrameLayout frameLayout;
                            FrameLayout frameLayout2;
                            C08O8 c08o8LIZIZ2;
                            FrameLayout frameLayout3;
                            if (!C2240108jM.LIZIZ && (c08o8LIZIZ2 = C2240108jM.LIZIZ()) != null && (frameLayout3 = c08o8LIZIZ2.LIZ) != null) {
                                frameLayout3.setVisibility(0);
                            }
                            String str7 = strRelease;
                            if (str7 == null) {
                                str7 = "null";
                            }
                            c08o8LIZIZ.LIZIZ.setText(str7);
                            if (C2240108jM.LIZIZ) {
                                C08O8 c08o8LIZIZ3 = C2240108jM.LIZIZ();
                                if (c08o8LIZIZ3 != null && (frameLayout2 = c08o8LIZIZ3.LIZ) != null) {
                                    frameLayout2.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            C08O8 c08o8LIZIZ4 = C2240108jM.LIZIZ();
                            if (c08o8LIZIZ4 == null || (frameLayout = c08o8LIZIZ4.LIZ) == null) {
                                return;
                            }
                            frameLayout.setVisibility(0);
                        }
                    });
                }
                XrFeedShareSceneManager.a.getClass();
                FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
                if (feedShareDataItemModel != null) {
                    str2 = feedShareDataItemModel.LIZIZ;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, str) && str != null) {
                    FeedShareDataItemModel feedShareDataItemModel2 = XrFeedShareSceneManager.u;
                    if (feedShareDataItemModel2 != null) {
                        feedShareDataItemModel2.LJFF = SystemClock.elapsedRealtime();
                        if (feedShareDataItemModel2.LJII) {
                            feedShareDataItemModel2.LIZIZ();
                        }
                    }
                    String str7 = "0";
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        String str8 = C1817500xHt.LIZ;
                        String str9 = map.get("author_id");
                        String str10 = map.get("author_room_id");
                        XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo2 != null && (serverRoom4 = xrRoomInfo2.LIZJ) != null) {
                            roomId4 = serverRoom4.getRoomId();
                        } else {
                            roomId4 = null;
                        }
                        if (!XrFeedShareSceneManager.r) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (roomId4 != null) {
                            try {
                                jSONObject.put("room_id", roomId4);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xr", "lcopllivitse", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        jSONObject.put("enter_from_merge", "co_play");
                        jSONObject.put("enter_method", "head_icon");
                        if (str9 != null) {
                            jSONObject.put("anchor_id", str9);
                        }
                        if (str10 != null) {
                            jSONObject.put("live_room_id", str10);
                        }
                        jSONObject.put("is_host", obj);
                        C1817500xHt.LJJIIZI("livesdk_co_play_live_show", jSONObject);
                    }
                    XrFeedShareSceneManager.a.getClass();
                    FeedShareDataItemModel feedShareDataItemModel3 = XrFeedShareSceneManager.u;
                    if (feedShareDataItemModel3 != null && (num2 = feedShareDataItemModel3.LIZJ) != null && num2.intValue() == 101) {
                        String str11 = C1817500xHt.LIZ;
                        FeedShareDataItemModel feedShareDataItemModel4 = XrFeedShareSceneManager.u;
                        if (feedShareDataItemModel4 != null) {
                            strLIZ = C778180UXt.LIZ(feedShareDataItemModel4.LIZLLL);
                        } else {
                            strLIZ = null;
                        }
                        FeedShareDataItemModel feedShareDataItemModel5 = XrFeedShareSceneManager.u;
                        if (feedShareDataItemModel5 != null && (map3 = feedShareDataItemModel5.LIZLLL) != null) {
                            str3 = map3.get("anchor_id");
                        } else {
                            str3 = null;
                        }
                        FeedShareDataItemModel feedShareDataItemModel6 = XrFeedShareSceneManager.u;
                        if (feedShareDataItemModel6 != null && (map2 = feedShareDataItemModel6.LIZLLL) != null) {
                            str4 = map2.get("live_room_id");
                        } else {
                            str4 = null;
                        }
                        XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo3 != null && (serverRoom3 = xrRoomInfo3.LIZJ) != null) {
                            roomId3 = serverRoom3.getRoomId();
                        } else {
                            roomId3 = null;
                        }
                        XrRoomInfo xrRoomInfo4 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo4 != null && (xrEvnModel = xrRoomInfo4.LJI) != null && xrEvnModel.getCallStartPoint() == 0) {
                            str5 = "0";
                        } else {
                            str5 = ProfileManager.VERSION;
                        }
                        FeedShareDataItemModel feedShareDataItemModel7 = XrFeedShareSceneManager.u;
                        if (feedShareDataItemModel7 != null) {
                            lValueOf = Long.valueOf((feedShareDataItemModel7.LJFF - feedShareDataItemModel7.LJ) / 1000);
                        } else {
                            lValueOf = null;
                        }
                        if (!XrFeedShareSceneManager.r) {
                            str6 = "0";
                        } else {
                            str6 = ProfileManager.VERSION;
                        }
                        C1817500xHt.LJIIIIZZ(strLIZ, str3, str4, roomId3, lValueOf, str5, str6);
                    }
                    if (num != null && num.intValue() == 101) {
                        String str12 = C1817500xHt.LIZ;
                        String strLIZ2 = C778180UXt.LIZ(map);
                        String str13 = map.get("anchor_id");
                        String str14 = map.get("live_room_id");
                        XrRoomInfo xrRoomInfo5 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null) {
                            roomId2 = serverRoom2.getRoomId();
                        } else {
                            roomId2 = null;
                        }
                        if (XrFeedShareSceneManager.r) {
                            str7 = ProfileManager.VERSION;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        if (roomId2 != null) {
                            try {
                                jSONObject2.put("room_id", roomId2);
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.ev.xr", "lcopllivitple", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        jSONObject2.put("enter_from_merge", "co_play");
                        jSONObject2.put("enter_method", strLIZ2);
                        if (str13 != null) {
                            jSONObject2.put("anchor_id", str13);
                        }
                        if (str14 != null) {
                            jSONObject2.put("live_room_id", str14);
                        }
                        jSONObject2.put("is_host", str7);
                        C1817500xHt.LJJIIZI("livesdk_co_play_live_play", jSONObject2);
                    }
                    XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                    XrRoomInfo xrRoomInfo6 = XrFeedShareSceneManager.b;
                    if (xrRoomInfo6 != null && (serverRoom = xrRoomInfo6.LIZJ) != null) {
                        roomId = serverRoom.getRoomId();
                    } else {
                        roomId = null;
                    }
                    FeedShareDataItemModel feedShareDataItemModel8 = new FeedShareDataItemModel(roomId, str, num, map);
                    feedShareDataItemModel8.LJ = SystemClock.elapsedRealtime();
                    feedShareDataItemModel8.LIZJ(C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity()));
                    xrFeedShareSceneManager.getClass();
                    XrFeedShareSceneManager.u = feedShareDataItemModel8;
                }
            }
        };
        y = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"related_video_page", "lvideo_detail_page", "lvideo_page"});
        A = new InterfaceC1816770xGi() { // from class: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$roomActionCallback$1
            @Override // X.InterfaceC1816770xGi
            public final void LJII(long j2, String str, boolean z2) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJI(boolean z2) {
                InterfaceC1815260xEH interfaceC1815260xEH = XrFeedShareSceneManager.d;
                if (interfaceC1815260xEH != null) {
                    interfaceC1815260xEH.F1(z2);
                }
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIIIZ(BizInfo bizInfo) {
                ItemSharingParam item_sharing;
                RoomState roomState;
                if (bizInfo != null && (item_sharing = bizInfo.getItem_sharing()) != null) {
                    Integer version = item_sharing.getVersion();
                    if (version == null || version.intValue() != 0) {
                        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                        xrFeedShareSceneManager.getClass();
                        if (!XrFeedShareSceneManager.LJIILLIIL()) {
                            XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                            if (xrRoomInfo != null) {
                                roomState = xrRoomInfo.LJJIL;
                            } else {
                                roomState = null;
                            }
                            if (roomState == RoomState.ONTHECALL) {
                                AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(21);
                                xrFeedShareSceneManager.getClass();
                                XrFeedShareSceneManager.LJJIJIIJI(null, aFLambdaS394S0000000_36);
                                return;
                            }
                        }
                    }
                    XrFeedShareSceneManager.a.LJJJJLI(item_sharing, "net");
                }
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZJ(String str, long j2, CameraState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZLLL(String str, long j2, RecordState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIILJJIL(String str, UpdateAction updateAction, long j2, int i2, Integer num) {
                ItemSharingParam itemSharingParam;
                Long sharing_user;
                String roomId;
                ServerRoom serverRoom;
                String roomId2;
                ServerRoom serverRoom2;
                ServerRoom serverRoom3;
                List<ServerRoomParticipant> participantList;
                Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                int i3 = C1812720xAB.LIZ[updateAction.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            if (i2 == VoipStatus.ONTHECALL.getValue() && j2 != XrUserManager.LIZJ()) {
                                IXrFeedShareService iXrFeedShareService2 = XrFeedShareSceneManager.f7389m;
                                if (iXrFeedShareService2 != null) {
                                    String.valueOf(j2);
                                    iXrFeedShareService2.LJIIJJI(IXrFeedShareService.XrFeedShareRoomUpdateAction.SWITCH_ON_THE_CALL.getValue());
                                }
                                XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                                String strValueOf = String.valueOf(j2);
                                xrFeedShareSceneManager.getClass();
                                XrFeedShareSceneManager.LJJIJLIJ(strValueOf);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    IXrFeedShareService iXrFeedShareService3 = XrFeedShareSceneManager.f7389m;
                    if (iXrFeedShareService3 != null) {
                        String.valueOf(j2);
                        iXrFeedShareService3.LJIIJJI(IXrFeedShareService.XrFeedShareRoomUpdateAction.LEAVE_ROOM.getValue());
                    }
                    XrFeedShareSceneManager xrFeedShareSceneManager2 = XrFeedShareSceneManager.a;
                    xrFeedShareSceneManager2.getClass();
                    XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                    boolean z2 = false;
                    if (xrFeedShareLocalInfo == null || (itemSharingParam = xrFeedShareLocalInfo.LIZ) == null || (sharing_user = itemSharingParam.getSharing_user()) == null || j2 != sharing_user.longValue()) {
                        return;
                    }
                    if (XrFeedShareSceneManager.LJJIIJ()) {
                        XrFeedShareSceneManager.LJJJJJL(xrFeedShareSceneManager2, null, null, true, true, null, 79);
                        return;
                    }
                    XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                    if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null && (participantList = serverRoom3.getParticipantList()) != null && participantList.size() == 1) {
                        z2 = true;
                    }
                    if (z2) {
                        XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                            roomId2 = serverRoom2.getRoomId();
                        } else {
                            roomId2 = null;
                        }
                        xrFeedShareSceneManager2.LJIIJ(roomId2, XrFeedShareEndReason.END_REASON_CALL_END, null);
                        IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                        if (iXrFeedShareAbility == null) {
                            return;
                        }
                        iXrFeedShareAbility.tryEndCalling("200", true);
                        return;
                    }
                    XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
                    if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                        roomId = serverRoom.getRoomId();
                    } else {
                        roomId = null;
                    }
                    xrFeedShareSceneManager2.LJIIJ(roomId, XrFeedShareEndReason.END_REASON_CALL_END, null);
                    return;
                }
                XrFeedShareSceneManager.a.getClass();
            }
        };
    }

    public static boolean LJI() {
        long jLongValue;
        List<ServerRoomParticipant> listLJIILLIIL;
        ServerRoom serverRoom;
        Long conversationShortId;
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (conversationShortId = serverRoom.getConversationShortId()) != null) {
            jLongValue = conversationShortId.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue != 0) {
            return true;
        }
        long jLIZJ = XrUserManager.LIZJ();
        XrRoomInfo xrRoomInfo2 = b;
        if (xrRoomInfo2 != null && (listLJIILLIIL = xrRoomInfo2.LJIILLIIL(Long.valueOf(jLIZJ))) != null) {
            int i2 = 0;
            int i3 = 0;
            for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                if (!serverRoomParticipant.isAccepted() && !serverRoomParticipant.isOnTheCall()) {
                    i2++;
                } else {
                    i3++;
                }
            }
            if (i3 > 0 || i2 == 1) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIIZ() {
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (participantList = serverRoom.getParticipantList()) != null) {
            if (!(participantList instanceof Collection) || !participantList.isEmpty()) {
                for (ServerRoomParticipant serverRoomParticipant : participantList) {
                    if (serverRoomParticipant.isOnTheCall() || serverRoomParticipant.isAccepted()) {
                        if (Intrinsics.areEqual(serverRoomParticipant.getExternalUserFeedShareWindowStatus(), "0")) {
                        }
                    }
                }
            }
            InterfaceC1815260xEH interfaceC1815260xEH = d;
            if (interfaceC1815260xEH != null) {
                interfaceC1815260xEH.F1(true);
                return;
            }
            return;
        }
        InterfaceC1815260xEH interfaceC1815260xEH2 = d;
        if (interfaceC1815260xEH2 == null) {
            return;
        }
        interfaceC1815260xEH2.F1(false);
    }

    public static long LJIIL() {
        C1815410xEW c1815410xEWLJIIIIZZ;
        Integer version;
        InterfaceC1815310xEM interfaceC1815310xEMLIZIZ;
        long jLIZIZ;
        ItemSharingParam itemSharingParam;
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null) {
            c1815410xEWLJIIIIZZ = iXrFeedShareService.LJIIIIZZ();
            if (c1815410xEWLJIIIIZZ != null) {
                c1815410xEWLJIIIIZZ.getClass();
            }
        } else {
            c1815410xEWLJIIIIZZ = null;
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            version = itemSharingParam.getVersion();
        } else {
            version = null;
        }
        if (!Intrinsics.areEqual((Object) null, version) && c1815410xEWLJIIIIZZ != null) {
            c1815410xEWLJIIIIZZ.getClass();
        }
        if (LJIL()) {
            return SystemClock.elapsedRealtime();
        }
        XrRoomClockController xrRoomClockController = p;
        if (xrRoomClockController != null) {
            InterfaceC1815310xEM interfaceC1815310xEMLIZIZ2 = xrRoomClockController.LIZIZ();
            if (interfaceC1815310xEMLIZIZ2 != null) {
                jLIZIZ = interfaceC1815310xEMLIZIZ2.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            Long lValueOf = Long.valueOf(jLIZIZ);
            if (lValueOf != null && lValueOf.longValue() != 0) {
                return lValueOf.longValue() + SystemClock.elapsedRealtime();
            }
        }
        XrRoomClockController xrRoomClockController2 = p;
        if (xrRoomClockController2 == null || (interfaceC1815310xEMLIZIZ = xrRoomClockController2.LIZIZ()) == null || !interfaceC1815310xEMLIZIZ.LIZLLL()) {
            return 0L;
        }
        return SystemClock.elapsedRealtime();
    }

    public static void LJIILL() {
        Integer guest_sliding_off;
        Integer host_sliding_off;
        ItemSharingParam itemSharingParam;
        ItemSharingParam itemSharingParam2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSlidingChangeEvent guest_sliding_off: ");
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam2 = xrFeedShareLocalInfo.LIZ) != null) {
            guest_sliding_off = itemSharingParam2.getGuest_sliding_off();
        } else {
            guest_sliding_off = null;
        }
        sb.append(guest_sliding_off);
        sb.append(", host_sliding_off: ");
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
        if (xrFeedShareLocalInfo2 != null && (itemSharingParam = xrFeedShareLocalInfo2.LIZ) != null) {
            host_sliding_off = itemSharingParam.getHost_sliding_off();
        } else {
            host_sliding_off = null;
        }
        sb.append(host_sliding_off);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null) {
            iXrFeedShareService.onSlidingChangeEvent();
        }
    }

    public static void LJIJJLI() {
        String roomId;
        XrRoomInfo xrRoomInfo;
        XrMonitorManager.MonitorRoleType monitorRoleType;
        AbstractC1817700xID abstractC1817700xIDLIZIZ;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        ServerRoom serverRoom2;
        XrRoomInfo xrRoomInfo2 = b;
        if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
            roomId = serverRoom2.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo3 = b;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && roomMetaData.LJIIZILJ()) {
            return;
        }
        XrRoomInfo xrRoomInfo4 = b;
        if ((xrRoomInfo4 != null && xrRoomInfo4.LJJIJL != null) || roomId == null || (xrRoomInfo = b) == null) {
            return;
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && xrFeedShareLocalInfo.LIZLLL) {
            monitorRoleType = XrMonitorManager.MonitorRoleType.FEED_SHARE_HOST;
        } else {
            monitorRoleType = XrMonitorManager.MonitorRoleType.FEED_SHARE_GUEST;
        }
        C1817570xI0 c1817570xI0LIZ = XrMonitorManager.LIZ(roomId, monitorRoleType);
        XrRoomInfo xrRoomInfo5 = b;
        if (xrRoomInfo5 != null && (xrRoomInfo5.LJJIIZ() || xrRoomInfo5.LJJ() || xrRoomInfo5.LJJIIZI())) {
            c1817570xI0LIZ.start();
            XRLiveCoreController.a.getClass();
            if (XRLiveCoreController.LIZLLL() && (abstractC1817700xIDLIZIZ = c1817570xI0LIZ.LIZIZ("join_rtc")) != null) {
                abstractC1817700xIDLIZIZ.LIZ(0, null);
            }
        }
        xrRoomInfo.LJJIJL = c1817570xI0LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJ() {
        /*
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r9 = 0
            java.lang.String r1 = "[xr_feed] XrFeedShareManager"
            java.lang.String r0 = "showGameListPanel"
            r7 = 1
            X.C1822560xQ3.LIZLLL(r2, r9, r1, r0, r7)
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService r5 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.f7389m
            if (r5 == 0) goto L62
            androidx.fragment.app.Fragment r6 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.c
            com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L67
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto L67
            java.lang.Long r0 = r0.getSharing_user()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L67
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L67
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Anchor
        L30:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L42
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getRoomId()
            if (r0 == 0) goto L42
            java.lang.Long r9 = kotlin.text.StringsKt.toLongOrNull(r0)
        L42:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$ShareFeedStatus r10 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.ShareFeedStatus.GAME
            X.0vxv r0 = X.C1766680vxv.LIZ
            r0.getClass()
            X.0voE r1 = X.C1766680vxv.LIZIZ
            int r0 = r1.LIZIZ()
            if (r0 != r7) goto L65
            r11 = 1
        L52:
            int r0 = r1.LIZJ()
            if (r0 != r7) goto L63
            r12 = 1
        L59:
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService$XrFeedPanelTabIndex r0 = com.bytedance.android.xrsdk.api.host.IXrFeedShareService.XrFeedPanelTabIndex.GAME
            int r13 = r0.getValue()
            r5.LJIILL(r6, r7, r8, r9, r10, r11, r12, r13)
        L62:
            return
        L63:
            r12 = 0
            goto L59
        L65:
            r11 = 0
            goto L52
        L67:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Audience
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJJJJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJI() {
        /*
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r9 = 0
            java.lang.String r1 = "[xr_feed] XrFeedShareManager"
            java.lang.String r0 = "showLongVideoTabPanel"
            r7 = 1
            X.C1822560xQ3.LIZLLL(r2, r9, r1, r0, r7)
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService r5 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.f7389m
            if (r5 == 0) goto L62
            androidx.fragment.app.Fragment r6 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.c
            com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L67
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto L67
            java.lang.Long r0 = r0.getSharing_user()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L67
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L67
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Anchor
        L30:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L42
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getRoomId()
            if (r0 == 0) goto L42
            java.lang.Long r9 = kotlin.text.StringsKt.toLongOrNull(r0)
        L42:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$ShareFeedStatus r10 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_RECOMMEND
            X.0vxv r0 = X.C1766680vxv.LIZ
            r0.getClass()
            X.0voE r1 = X.C1766680vxv.LIZIZ
            int r0 = r1.LIZIZ()
            if (r0 != r7) goto L65
            r11 = 1
        L52:
            int r0 = r1.LIZJ()
            if (r0 != r7) goto L63
            r12 = 1
        L59:
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService$XrFeedPanelTabIndex r0 = com.bytedance.android.xrsdk.api.host.IXrFeedShareService.XrFeedPanelTabIndex.THEATER
            int r13 = r0.getValue()
            r5.LJIILL(r6, r7, r8, r9, r10, r11, r12, r13)
        L62:
            return
        L63:
            r12 = 0
            goto L59
        L65:
            r11 = 0
            goto L52
        L67:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Audience
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJJJJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJIZL() {
        /*
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r9 = 0
            java.lang.String r1 = "[xr_feed] XrFeedShareManager"
            java.lang.String r0 = "showProfileAwemeListPanel"
            r7 = 1
            X.C1822560xQ3.LIZLLL(r2, r9, r1, r0, r7)
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService r5 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.f7389m
            if (r5 == 0) goto L62
            androidx.fragment.app.Fragment r6 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.c
            com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L67
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto L67
            java.lang.Long r0 = r0.getSharing_user()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L67
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L67
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Anchor
        L30:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L42
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getRoomId()
            if (r0 == 0) goto L42
            java.lang.Long r9 = kotlin.text.StringsKt.toLongOrNull(r0)
        L42:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$ShareFeedStatus r10 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_RECOMMEND
            X.0vxv r0 = X.C1766680vxv.LIZ
            r0.getClass()
            X.0voE r1 = X.C1766680vxv.LIZIZ
            int r0 = r1.LIZIZ()
            if (r0 != r7) goto L65
            r11 = 1
        L52:
            int r0 = r1.LIZJ()
            if (r0 != r7) goto L63
            r12 = 1
        L59:
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService$XrFeedPanelTabIndex r0 = com.bytedance.android.xrsdk.api.host.IXrFeedShareService.XrFeedPanelTabIndex.NOT_USED
            int r13 = r0.getValue()
            r5.LJIILL(r6, r7, r8, r9, r10, r11, r12, r13)
        L62:
            return
        L63:
            r12 = 0
            goto L59
        L65:
            r11 = 0
            goto L52
        L67:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r8 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Audience
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJJJJIZL():void");
    }

    public static boolean LJJJJL() {
        FeedShareRoomABInfo feedShareRoomABInfo;
        Integer supportSpeed;
        List<ServerRoomParticipant> listLJIILL;
        String supportSpeed2;
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ;
        Integer supportSpeed3;
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null) {
            feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
        } else {
            feedShareRoomABInfo = null;
        }
        if (feedShareRoomABInfo != null ? (supportSpeed = feedShareRoomABInfo.getSupportSpeed()) == null || supportSpeed.intValue() != 1 : (xrFeedShareRoomConfigLIZ = XrFeedShareRoomABExpr.LIZ()) == null || (supportSpeed3 = xrFeedShareRoomConfigLIZ.getSupportSpeed()) == null || supportSpeed3.intValue() != 1) {
            return false;
        }
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo == null || (listLJIILL = xrRoomInfo.LJIILL()) == null) {
            return false;
        }
        for (Object obj : listLJIILL) {
            XrParticipantFeature enableConfigMap = ((ServerRoomParticipant) obj).getEnableConfigMap();
            if (enableConfigMap != null) {
                supportSpeed2 = enableConfigMap.getSupportSpeed();
            } else {
                supportSpeed2 = null;
            }
            if (!TextUtils.equals(supportSpeed2, "0")) {
                if (obj == null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static void LJJIJIL(XrBaseRingManager$onRinging$interactStateCallback$1 xrBaseRingManager$onRinging$interactStateCallback$1) {
        ItemSharingParam itemSharingParam;
        InterfaceC1815360xER interfaceC1815360xER;
        ItemSharingParam itemSharingParam2;
        Integer version;
        z = xrBaseRingManager$onRinging$interactStateCallback$1;
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null && itemSharingParam.getVersion() != null) {
            XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
            if ((xrFeedShareLocalInfo2 != null && (itemSharingParam2 = xrFeedShareLocalInfo2.LIZ) != null && (version = itemSharingParam2.getVersion()) != null && version.intValue() == 0) || (interfaceC1815360xER = z) == null) {
                return;
            }
            interfaceC1815360xER.LIZ(InteractState.FEED_SHARE.getValue());
        }
    }

    public static void LJJIJLIJ(String name) {
        boolean z2;
        String str;
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        String str2;
        Intrinsics.checkNotNullParameter(name, "name");
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null && iXrFeedShareService.LJI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
        if (xrFeedShareLocalInfo2 != null && (str = xrFeedShareLocalInfo2.LJIIIIZZ) != null && str.length() != 0 && z2 && (xrFeedShareLocalInfo = g) != null && (str2 = xrFeedShareLocalInfo.LJIIIIZZ) != null) {
            LJJIJL(a, str2);
            XrRoomInfo xrRoomInfo = b;
            if (xrRoomInfo != null) {
                xrRoomInfo.getClass();
            }
        }
    }

    public static void LIZIZ(Function0 backRecommendFeedCallback) {
        IXrFeedShareService iXrFeedShareService;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(backRecommendFeedCallback, "backRecommendFeedCallback");
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.getRoomId() != null) {
            C1814930xDk c1814930xDk = RoomState.Companion;
            XrRoomInfo xrRoomInfo2 = b;
            Intrinsics.checkNotNull(xrRoomInfo2);
            RoomState roomState = xrRoomInfo2.LJJIL;
            c1814930xDk.getClass();
            if (C1814930xDk.LIZ(roomState)) {
                return;
            }
        }
        if (c != null && (iXrFeedShareService = f7389m) != null) {
            iXrFeedShareService.LJIJJLI(null, Integer.valueOf(ShareFeedStreamType.RECOMMEND.getValue()), null, new ALambdaS920S0100000_36(backRecommendFeedCallback, (Function0<Unit>) 33), true, false, true);
        }
    }

    public static void LIZLLL(ItemSharingParam itemSharingParam) {
        String roomABMap;
        if (!h && (roomABMap = itemSharingParam.getRoomABMap()) != null && roomABMap.length() != 0) {
            try {
                FeedShareRoomABInfo feedShareRoomABInfo = (FeedShareRoomABInfo) new Gson().fromJson(itemSharingParam.getRoomABMap(), FeedShareRoomABInfo.class);
                if (feedShareRoomABInfo != null) {
                    XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
                    if (xrFeedShareLocalInfo != null) {
                        xrFeedShareLocalInfo.LIZJ = feedShareRoomABInfo;
                    }
                    h = true;
                    IXrFeedShareEventCallback iXrFeedShareEventCallback = i;
                    if (iXrFeedShareEventCallback != null) {
                        iXrFeedShareEventCallback.onInitRoomABAbility(feedShareRoomABInfo);
                    }
                    IXrFeedShareAbility iXrFeedShareAbility = o;
                    if (iXrFeedShareAbility != null) {
                        iXrFeedShareAbility.onMediaTypeChanged();
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.xrf2", "buroababi1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJJJJLL(Integer num, boolean z2) {
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        if (num != null) {
            num.intValue();
            if (z2 && (xrFeedShareLocalInfo = g) != null) {
                xrFeedShareLocalInfo.LJIIJJI = num.intValue();
            }
            IXrFeedShareAbility iXrFeedShareAbility = o;
            if (iXrFeedShareAbility != null) {
                iXrFeedShareAbility.setRemoteAudioPlaybackVolume(num.intValue());
            }
        }
    }

    public static void LJJJJZ(Integer num, boolean z2) {
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        if (num != null) {
            num.intValue();
            if (z2 && (xrFeedShareLocalInfo = g) != null) {
                xrFeedShareLocalInfo.LJIIL = num.intValue();
            }
            float fIntValue = num.intValue() / 200.0f;
            XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
            if (xrFeedShareLocalInfo2 != null) {
                xrFeedShareLocalInfo2.LJIILIIL = num.intValue();
            }
            IXrFeedShareAbility iXrFeedShareAbility = o;
            if (iXrFeedShareAbility != null) {
                iXrFeedShareAbility.setBackgroundMusicVolume(fIntValue);
            }
        }
    }

    public static void LJJIL(XrFeedShareSceneManager xrFeedShareSceneManager, XrRoomInfo xrRoomInfo) {
        String roomId;
        String roomId2;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        ItemSharingParam itemSharingParamLJII;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom2;
        ServerRoom serverRoom3;
        xrFeedShareSceneManager.getClass();
        XrRoomInfo xrRoomInfo3 = b;
        if (xrRoomInfo3 != null && (serverRoom3 = xrRoomInfo3.LIZJ) != null) {
            roomId = serverRoom3.getRoomId();
        } else {
            roomId = null;
        }
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
            roomId2 = serverRoom2.getRoomId();
        } else {
            roomId2 = null;
        }
        if (!Intrinsics.areEqual(roomId, roomId2) || (xrRoomInfo2 = b) == null || xrRoomInfo2.LIZJ == null) {
            g = null;
        }
        b = xrRoomInfo;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJIZ(A);
        }
        XrRoomInfo xrRoomInfo4 = b;
        if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (itemSharingParamLJII = roomMetaData.LJII()) != null) {
            a.LJJJJLI(itemSharingParamLJII, "net");
        }
    }

    public static void LJJIJIIJI(final Function0 function0, final Function1 function1) {
        ServerRoom serverRoom;
        Long lValueOf;
        String roomId;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pullFeedShare roomInfo = ");
        sb.append(b);
        xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb));
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.getRoomId() != null) {
            C1814930xDk c1814930xDk = RoomState.Companion;
            RoomState roomState = xrRoomInfo.LJJIL;
            c1814930xDk.getClass();
            if (!C1814930xDk.LIZ(roomState)) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC1816440xGB<ResultData<PullCMDResponse>> abstractC1816440xGB = new AbstractC1816440xGB<ResultData<PullCMDResponse>>() { // from class: X.0xEj
                    @Override // X.AbstractC1816440xGB
                    public final C1816450xGC LIZ() {
                        return new C1816450xGC("maya/item_sharing/pull/v1/", jCurrentTimeMillis, "pull");
                    }

                    @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                    public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                        Intrinsics.checkNotNullParameter(errorData, "errorData");
                        super.onError(errorData, list);
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pullFeedShare onError:");
                        sb2.append(errorData);
                        XrRtcLogger.LIZ.LJFF("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb2), null);
                    }

                    @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                    public final void onSuccess(Object obj, List list) {
                        PullCMDResponse pullCMDResponse;
                        String payload;
                        ResultData resultData = (ResultData) obj;
                        super.onSuccess(resultData, list);
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        xrRtcLogger2.LJI("[xr_feed] XrFeedShareManager", "pullFeedShare onSuccess");
                        if (resultData != null && (pullCMDResponse = (PullCMDResponse) resultData.getData()) != null) {
                            Function0<Unit> function02 = function0;
                            Function1<ItemSharingParam, Unit> function12 = function1;
                            if (pullCMDResponse.getVersion() != 0) {
                                if (function02 != null) {
                                    try {
                                        function02.invoke();
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.XrFeedShareSceneManager$pullFeedShare$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("parse XrFeedShareSyncInfo fail:");
                                        sb2.append(e2.getMessage());
                                        XrRtcLogger.LIZ.LJFF("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb2), null);
                                    }
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("pullFeedShare onSuccess:itemData:");
                                sb3.append(pullCMDResponse.getItemData());
                                xrRtcLogger2.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb3));
                                Gson gson = C1815290xEK.LIZ;
                                XrFeedShareSyncInfo xrFeedShareSyncInfo = (XrFeedShareSyncInfo) C1817140xHJ.LIZIZ(XrFeedShareSyncInfo.class, pullCMDResponse.getItemData());
                                Integer version = xrFeedShareSyncInfo.getVersion();
                                if ((version == null || version.intValue() != 0) && (payload = xrFeedShareSyncInfo.getPayload()) != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("pullFeedShare onSuccess, payload:");
                                    sb4.append(payload);
                                    sb4.append(", sessionId:");
                                    XrFeedShareSceneManager.a.getClass();
                                    sb4.append(XrFeedShareSceneManager.q);
                                    xrRtcLogger2.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb4));
                                    IXrFeedShareService iXrFeedShareService = XrFeedShareSceneManager.f7389m;
                                    if (iXrFeedShareService != null) {
                                        iXrFeedShareService.LJIJJ(XrFeedShareSceneManager.q, payload);
                                    }
                                }
                                ItemSharingParam itemSharingParamLIZ = C1815550xEk.LIZ(pullCMDResponse);
                                XrFeedShareSceneManager.a.LJJJJLI(itemSharingParamLIZ, "net");
                                if (function12 != null) {
                                    function12.invoke(itemSharingParamLIZ);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        XrRtcLogger.LIZ.LJFF("[xr_feed] XrFeedShareManager", "pullFeedShare onSuccess, data?.data is Null!!", null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(true);
                    }
                };
                ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
                if (serverRoom2 != null && (roomId = serverRoom2.getRoomId()) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(roomId));
                } else {
                    lValueOf = null;
                }
                PullRequest pullRequest = new PullRequest(lValueOf, RoomType.ROOM_TYPE_CALL.getVALUE());
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", "sharingPull", null, 4);
                Lazy lazy = XQNetworkUtils.LIZ;
                XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "maya/item_sharing/pull/v1/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), pullRequest, abstractC1816440xGB, new TypeToken<ResultData<PullCMDResponse>>() { // from class: X.0xEb
                }.getType(), false, 192);
            }
        }
    }

    public final void LJJIJ(Object obj, Function0<Unit> function0) {
        String roomId;
        ServerRoom serverRoom;
        String roomId2;
        ServerRoom serverRoom2;
        C1815190xEA c1815190xEA;
        ServerRoom serverRoom3;
        String roomId3 = null;
        if (obj != null) {
            if (obj instanceof Integer) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startShareRecommendFeed and return version = ");
                sb.append(((Number) obj).intValue());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
                if (!Intrinsics.areEqual(obj, (Object) 0)) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                    r = true;
                    XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
                    if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null && c1815190xEA.LJIIIIZZ == 0) {
                        c1815190xEA.LJIIIIZZ = System.currentTimeMillis();
                        C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                        XrRoomInfo xrRoomInfo = b;
                        if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null) {
                            roomId3 = serverRoom3.getRoomId();
                        }
                        C1817530xHw.LIZIZ(c1817530xHw, roomId3, 1, Long.valueOf(c1815190xEA.LJIIIIZZ - c1815190xEA.LIZ), 1);
                        return;
                    }
                    return;
                }
                XrRoomInfo xrRoomInfo2 = b;
                if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                    roomId2 = serverRoom2.getRoomId();
                } else {
                    roomId2 = null;
                }
                LJIIJ(roomId2, XrFeedShareEndReason.END_REASON_CALL_END, null);
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo3 = b;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        LJIIJ(roomId, XrFeedShareEndReason.END_REASON_CALL_END, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0xE9] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0xDx] */
    public final synchronized View LJJIZ(final Function0 function0, final boolean z2) {
        View videoView;
        boolean z3;
        IXrFeedShareService iXrFeedShareService;
        XrEvnModel xrEvnModel;
        IXrFeedShareService iXrFeedShareService2;
        videoView = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "showFeedShareFloatWindow", 1);
        boolean z4 = false;
        if (d == null) {
            if (z2 && (iXrFeedShareService2 = f7389m) != null) {
                iXrFeedShareService2.LJIILIIL();
            }
            LJJIIZ(this, LJIL(), function0, false, 4);
        } else {
            XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
            if (xrFeedShareLocalInfo != null && !xrFeedShareLocalInfo.LJII) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                LIZJ(z2, true);
                XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
                if (xrFeedShareLocalInfo2 != null) {
                    xrFeedShareLocalInfo2.LJII = true;
                }
                Bundle bundle = new Bundle();
                a.getClass();
                bundle.putBoolean("is_sharing", LJIL());
                XrRoomInfo xrRoomInfo = b;
                if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isSwitchToWindow()) {
                    z4 = true;
                }
                bundle.putBoolean("is_switch", z4);
                if (z2 && (iXrFeedShareService = f7389m) != null) {
                    iXrFeedShareService.LJIILIIL();
                }
                InterfaceC1815260xEH interfaceC1815260xEH = d;
                if (interfaceC1815260xEH != null) {
                    interfaceC1815260xEH.getVideoView();
                }
                InterfaceC1815260xEH interfaceC1815260xEH2 = d;
                if (interfaceC1815260xEH2 != 0) {
                    interfaceC1815260xEH2.G1(bundle, new InterfaceC1815070xDy() { // from class: X.0xDx
                        @Override // X.InterfaceC1815070xDy
                        public final void LIZ(boolean z5) throws JSONException {
                            String roomId;
                            String str;
                            ServerRoom serverRoom;
                            XrCallingFloatWindowController.a.onFloatingUiEvent(IXrFloatWindow.FloatingUIEvent.UPDATE_SIZE.getValue(), XrCallingFloatWindowController.LIZJ(Boolean.valueOf(z5)));
                            String str2 = C1817500xHt.LIZ;
                            XrRoomInfo xrRoomInfo2 = C1814770xDU.f3758Y.c;
                            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            } else {
                                roomId = null;
                            }
                            if (z5) {
                                str = "lateral";
                            } else {
                                str = "vertical";
                            }
                            Integer num = 4;
                            JSONObject jSONObject = new JSONObject();
                            if (roomId != null) {
                                try {
                                    jSONObject.put("room_id", roomId);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xr", "lcoplsha4chae", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            jSONObject.put("shape", str);
                            if (num != null) {
                                jSONObject.put("zoom_type", num.intValue());
                            }
                            C1817500xHt.LJJIIZI("livesdk_co_play_mini_shape", jSONObject);
                        }
                    }, new C149B() { // from class: X.0xE9
                        @Override // X.C149B
                        public final void LIZ() throws JSONException {
                            String roomId;
                            ServerRoom serverRoom;
                            IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                            if (iXrFeedShareAbility != null) {
                                iXrFeedShareAbility.floatWindowPlayStatusChange();
                            }
                            String str = C1817500xHt.LIZ;
                            XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            } else {
                                roomId = null;
                            }
                            C1817500xHt.LIZLLL(roomId, "next");
                        }

                        @Override // X.C149B
                        public final void LJ() throws JSONException {
                            String roomId;
                            ServerRoom serverRoom;
                            IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                            if (iXrFeedShareAbility != null) {
                                iXrFeedShareAbility.floatWindowPlayStatusChange();
                            }
                            String str = C1817500xHt.LIZ;
                            XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            } else {
                                roomId = null;
                            }
                            C1817500xHt.LIZLLL(roomId, "previous");
                        }

                        @Override // X.C149B
                        public final void LIZJ(boolean z5) throws JSONException {
                            ServerRoom serverRoom;
                            ServerRoom serverRoom2;
                            IXrFeedShareAbility iXrFeedShareAbility = XrFeedShareSceneManager.o;
                            if (iXrFeedShareAbility != null) {
                                iXrFeedShareAbility.floatWindowPlayStatusChange();
                            }
                            String roomId = null;
                            if (z5) {
                                String str = C1817500xHt.LIZ;
                                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                                if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                                    roomId = serverRoom2.getRoomId();
                                }
                                JSONObject jSONObject = new JSONObject();
                                if (roomId != null) {
                                    try {
                                        jSONObject.put("room_id", roomId);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xr", "lcoplclviple", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                jSONObject.put("event_page", "co_play_mini");
                                C1817500xHt.LJJIIZI("livesdk_click_video_play", jSONObject);
                                return;
                            }
                            String str2 = C1817500xHt.LIZ;
                            XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
                            if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                                roomId = serverRoom.getRoomId();
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            if (roomId != null) {
                                try {
                                    jSONObject2.put("room_id", roomId);
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.ev.xr", "lcoplclplpaue", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            jSONObject2.put("event_page", "co_play_mini");
                            C1817500xHt.LJJIIZI("livesdk_video_play_pause", jSONObject2);
                        }

                        @Override // X.C149B
                        public final void LIZLLL(Integer num) throws JSONException {
                            C1815190xEA c1815190xEA;
                            String roomId;
                            InterfaceC1815330xEO interfaceC1815330xEO;
                            AbstractC1817700xID abstractC1817700xIDLIZIZ;
                            ServerRoom serverRoom;
                            String roomId2;
                            ServerRoom serverRoom2;
                            Integer num2 = 1;
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "onFloatWindowFirstFrame", 1);
                            XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                            if (xrFeedShareLocalInfo3 != null && (c1815190xEA = xrFeedShareLocalInfo3.LJIJ) != null) {
                                boolean z5 = z2;
                                Function0<Unit> function02 = function0;
                                if (c1815190xEA.LJIIJJI > 0 && c1815190xEA.LJIILIIL == 0) {
                                    c1815190xEA.LJIILIIL = System.currentTimeMillis();
                                    C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                                    XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                                    if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                                        roomId2 = serverRoom2.getRoomId();
                                    } else {
                                        roomId2 = null;
                                    }
                                    Long lValueOf = Long.valueOf(c1815190xEA.LJIILIIL - c1815190xEA.LJIIJJI);
                                    Integer numValueOf = Integer.valueOf(z5 ? 1 : 0);
                                    c1817530xHw.getClass();
                                    JSONObject jSONObject = new JSONObject();
                                    if (roomId2 != null) {
                                        try {
                                            jSONObject.put("room_id", roomId2);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.fee8", "lfeshdev1firfrawi", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                    }
                                    if (numValueOf != null) {
                                        jSONObject.put("is_switch", numValueOf.intValue());
                                    }
                                    if (lValueOf != null) {
                                        jSONObject.put("duration", lValueOf.longValue());
                                    }
                                    if (num2 != null) {
                                        jSONObject.put("is_success", num2.intValue());
                                    }
                                    C1817530xHw.LJI("rtv_feed_share_dev_first_frame_window", jSONObject);
                                }
                                if (!c1815190xEA.LJIILJJIL) {
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    c1815190xEA.LJIILJJIL = true;
                                    c1815190xEA.LJIIJ = System.currentTimeMillis();
                                    C1817530xHw c1817530xHw2 = C1817530xHw.LIZ;
                                    XrRoomInfo xrRoomInfo3 = XrFeedShareSceneManager.b;
                                    if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                                        roomId = serverRoom.getRoomId();
                                    } else {
                                        roomId = null;
                                    }
                                    C1817530xHw.LIZLLL(c1817530xHw2, roomId, Long.valueOf(c1815190xEA.LJIIJ - c1815190xEA.LJIIJJI), num2, null, String.valueOf(num), 40);
                                    XrRoomInfo xrRoomInfo4 = XrFeedShareSceneManager.b;
                                    if (xrRoomInfo4 != null && (interfaceC1815330xEO = xrRoomInfo4.LJJIJL) != null && (abstractC1817700xIDLIZIZ = interfaceC1815330xEO.LIZIZ("feed_first_frame")) != null) {
                                        abstractC1817700xIDLIZIZ.LIZ(0, null);
                                    }
                                }
                            }
                        }

                        @Override // X.C149B
                        public final void LIZIZ(long j2, boolean z5) throws JSONException {
                            C1815190xEA c1815190xEA;
                            ServerRoom serverRoom;
                            String roomId = null;
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "onRenderFirstFrame", 1);
                            XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                            if (xrFeedShareLocalInfo3 != null && (c1815190xEA = xrFeedShareLocalInfo3.LJIJ) != null && c1815190xEA.LJIIJJI > 0) {
                                C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                                if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                                    roomId = serverRoom.getRoomId();
                                }
                                Long lValueOf = Long.valueOf(j2);
                                Boolean boolValueOf = Boolean.valueOf(z5);
                                c1817530xHw.getClass();
                                JSONObject jSONObject = new JSONObject();
                                if (roomId != null) {
                                    try {
                                        jSONObject.put("room_id", roomId);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.fee8", "lfeshdev1virenfis1fra", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                if (lValueOf != null) {
                                    jSONObject.put("duration", lValueOf.longValue());
                                }
                                if (boolValueOf != null) {
                                    jSONObject.put("get_first_frame", boolValueOf.booleanValue());
                                }
                                C1817530xHw.LJI("rtv_feed_share_dev_video_render_first_frame", jSONObject);
                            }
                        }
                    });
                }
                Boolean bool = Boolean.TRUE;
                IXrFeedShareAbility iXrFeedShareAbility = o;
                if (iXrFeedShareAbility != null) {
                    iXrFeedShareAbility.changeFloatWindowControlStatus(bool);
                }
                f7390t = true;
                LJIIIZ();
            } else {
                LIZJ(z2, true);
            }
        }
        LIZ(true, z2);
        InterfaceC1815260xEH interfaceC1815260xEH3 = d;
        if (interfaceC1815260xEH3 != null) {
            videoView = interfaceC1815260xEH3.getVideoView();
        }
        return videoView;
    }

    public final synchronized void LJJJI(boolean z2, boolean z3) {
        String roomId;
        IXrFeedShareEventCallback iXrFeedShareEventCallback;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFeedSharePage roomId = ");
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        sb.append(roomId);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        boolean z4 = false;
        LIZJ(z2, false);
        if (c == null) {
            XrRoomInfo xrRoomInfo2 = b;
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && (liveParam = xrEvnModel.getLiveParam()) != null && liveParam.getSmoothEnter()) {
                z4 = true;
            }
            LJJIIZ(this, LJIL(), null, z4, 2);
        } else {
            XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
            if (xrFeedShareLocalInfo != null && !xrFeedShareLocalInfo.LJI && (iXrFeedShareEventCallback = i) != null) {
                XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
                if (xrFeedShareLocalInfo2 != null) {
                    xrFeedShareLocalInfo2.LJI = true;
                }
                iXrFeedShareEventCallback.onFeedShareFragmentInit(c);
            }
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback2 = i;
        if (iXrFeedShareEventCallback2 != null) {
            iXrFeedShareEventCallback2.onFeedShareFragmentShow(c, z3, new ALambdaS67S0010000_36(z2, 0));
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback3 = i;
        if (iXrFeedShareEventCallback3 != null) {
            iXrFeedShareEventCallback3.onSwitchPanel(true);
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback4 = i;
        if (iXrFeedShareEventCallback4 != null) {
            iXrFeedShareEventCallback4.onFeedVideoTypeChange(v);
        }
    }

    public static void LJIILIIL(long j2, Long l2) throws JSONException {
        String calleeSwap;
        String userSecUid;
        InterfaceC1815330xEO interfaceC1815330xEO;
        C1815190xEA c1815190xEA;
        ServerRoom serverRoom;
        ServerRoomParticipant serverRoomParticipantLJI;
        boolean z2;
        boolean z3;
        String roomId;
        C1815190xEA c1815190xEA2;
        ServerRoom serverRoom2;
        String roomId2;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        ServerRoomParticipant serverRoomParticipantLJI2;
        XrParticipantFeature enableConfigMap;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleScreenUserChangeEvent oldUid = ");
        sb.append(l2);
        sb.append(", newUid = ");
        sb.append(j2);
        String roomId3 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        IXrFeedShareEventCallback iXrFeedShareEventCallback = i;
        if (iXrFeedShareEventCallback != null) {
            iXrFeedShareEventCallback.onScreenUserChange(j2);
        }
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoomParticipantLJI2 = xrRoomInfo.LJI(Long.valueOf(j2))) != null && (enableConfigMap = serverRoomParticipantLJI2.getEnableConfigMap()) != null) {
            calleeSwap = enableConfigMap.getCalleeSwap();
        } else {
            calleeSwap = null;
        }
        if (!Intrinsics.areEqual(calleeSwap, "0")) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb11, null, null, 13);
        }
        XrRoomClockController xrRoomClockController = p;
        if (xrRoomClockController != null) {
            XrRoomClockController.LIZ(xrRoomClockController, String.valueOf(j2));
        }
        if (l2 != null) {
            long jLongValue = l2.longValue();
            a.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("logCurrentScreenUserChange oldUid = ");
            sb2.append(jLongValue);
            sb2.append(" isMe? ");
            if (jLongValue == XrUserManager.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            sb2.append(", newUid = ");
            sb2.append(j2);
            sb2.append(" isMe? ");
            if (j2 == XrUserManager.LIZJ()) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb2.append(z3);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb2), 1);
            C1817530xHw c1817530xHw = C1817530xHw.LIZ;
            XrRoomInfo xrRoomInfo2 = b;
            if (xrRoomInfo2 != null && (serverRoom4 = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom4.getRoomId();
            } else {
                roomId = null;
            }
            c1817530xHw.getClass();
            JSONObject jSONObject = new JSONObject();
            if (roomId != null) {
                try {
                    jSONObject.put("room_id", roomId);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.fee8", "lfeshdev1showcha", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            C1817530xHw.LJI("rtv_feed_share_fake_stream", jSONObject);
            XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
            if (xrFeedShareLocalInfo != null && (c1815190xEA2 = xrFeedShareLocalInfo.LJIJ) != null && (j2 == XrUserManager.LIZJ() || jLongValue == XrUserManager.LIZJ())) {
                XrRoomInfo xrRoomInfo3 = b;
                if (xrRoomInfo3 != null) {
                    serverRoom2 = xrRoomInfo3.LIZJ;
                } else {
                    serverRoom2 = null;
                }
                c1815190xEA2.LIZIZ(serverRoom2);
                c1815190xEA2.LIZ();
                if (j2 == XrUserManager.LIZJ()) {
                    C1817530xHw c1817530xHw2 = C1817530xHw.LIZ;
                    C1817530xHw.LIZ(c1817530xHw2, 0);
                    XrRoomInfo xrRoomInfo4 = b;
                    if (xrRoomInfo4 != null && (serverRoom3 = xrRoomInfo4.LIZJ) != null) {
                        roomId2 = serverRoom3.getRoomId();
                    } else {
                        roomId2 = null;
                    }
                    C1817530xHw.LIZIZ(c1817530xHw2, roomId2, 1, Long.valueOf(c1815190xEA2.LJIIIIZZ - c1815190xEA2.LIZ), 0);
                }
            }
        }
        XrRoomInfo xrRoomInfo5 = b;
        if (xrRoomInfo5 != null && (serverRoomParticipantLJI = xrRoomInfo5.LJI(Long.valueOf(j2))) != null) {
            userSecUid = serverRoomParticipantLJI.getUserSecUid();
        } else {
            userSecUid = null;
        }
        String strValueOf = String.valueOf(userSecUid);
        XrUserManager.LJFF(j2, strValueOf, new ALambdaS11S1000100_36(j2, strValueOf, 0));
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
        if (xrFeedShareLocalInfo2 != null && (c1815190xEA = xrFeedShareLocalInfo2.LJIJ) != null && !c1815190xEA.LJIILJJIL) {
            c1815190xEA.LJIIJ = System.currentTimeMillis();
            C1817530xHw c1817530xHw3 = C1817530xHw.LIZ;
            XrRoomInfo xrRoomInfo6 = b;
            if (xrRoomInfo6 != null && (serverRoom = xrRoomInfo6.LIZJ) != null) {
                roomId3 = serverRoom.getRoomId();
            }
            C1817530xHw.LIZLLL(c1817530xHw3, roomId3, Long.valueOf(c1815190xEA.LJIIJ - c1815190xEA.LJII), 0, 1, null, 48);
        }
        XrRoomInfo xrRoomInfo7 = b;
        if (xrRoomInfo7 != null && (interfaceC1815330xEO = xrRoomInfo7.LJJIJL) != null) {
            interfaceC1815330xEO.cancel(102);
        }
    }

    public static void LJJIJL(XrFeedShareSceneManager xrFeedShareSceneManager, String str) {
        int i2;
        String roomId;
        Integer version;
        Long lValueOf;
        boolean z2;
        String roomId2;
        C1815190xEA c1815190xEA;
        ServerRoom serverRoom;
        C1815190xEA c1815190xEA2;
        ServerRoom serverRoom2;
        FusionFeatureManager fusionFeatureManagerLJIIJJI;
        ItemSharingParam itemSharingParam;
        Integer version2;
        ItemSharingParam itemSharingParam2;
        ServerRoom serverRoom3;
        xrFeedShareSceneManager.getClass();
        String strLIZ = C500380Jd3.LIZ();
        double dRandom = Math.random();
        XrFeedShareRTMConfig xrFeedShareRTMConfig = C776370UQu.LIZ;
        if (dRandom < xrFeedShareRTMConfig.getMsgReportSample()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        XrRoomInfo xrRoomInfo = b;
        String roomId3 = null;
        if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom3.getRoomId();
        } else {
            roomId = null;
        }
        String json = GsonUtil.toJson(new XrMsgMonitorInfo(String.valueOf(XrUserManager.LIZJ()), Long.valueOf(LJIIL()), Integer.valueOf(i2), roomId));
        long jLIZJ = XrUserManager.LIZJ();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam2 = xrFeedShareLocalInfo.LIZ) != null) {
            version = itemSharingParam2.getVersion();
        } else {
            version = null;
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
        if (xrFeedShareLocalInfo2 != null && (itemSharingParam = xrFeedShareLocalInfo2.LIZ) != null && (version2 = itemSharingParam.getVersion()) != null) {
            lValueOf = Long.valueOf(version2.intValue());
        } else {
            lValueOf = null;
        }
        XrFeedShareSyncInfo xrFeedShareSyncInfo = new XrFeedShareSyncInfo(str, Long.valueOf(jLIZJ), lValueOf, version, 1, 3, Long.valueOf(LJIIL()), strLIZ, json, null, null, null);
        VoipSEISyncInfo voipSEISyncInfo = new VoipSEISyncInfo(SEIType.FEED_SHARE.getValue(), xrFeedShareSyncInfo, null);
        XrRoomInfo xrRoomInfo2 = b;
        if ((xrRoomInfo2 != null && (fusionFeatureManagerLJIIJJI = xrRoomInfo2.LJIIJJI()) != null && fusionFeatureManagerLJIIJJI.LJ(FusionFeatureManager.FusionFeature.SUPPORT_RTM, false)) || xrFeedShareRTMConfig.getUseRtm() != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendFeedShareSyncInfo removeSEIExp = true, mNeedFallbackServer = ");
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "[xr_feed] XrFeedShareManager", strRelease);
        if (z2) {
            XrRoomInfo xrRoomInfo3 = b;
            if (xrRoomInfo3 != null && (serverRoom2 = xrRoomInfo3.LIZJ) != null) {
                roomId3 = serverRoom2.getRoomId();
            }
            C1815600xEp.LIZLLL(XrMsgChannel.SERVER, roomId3, null, voipSEISyncInfo);
            XrFeedShareLocalInfo xrFeedShareLocalInfo3 = g;
            if (xrFeedShareLocalInfo3 != null && (c1815190xEA2 = xrFeedShareLocalInfo3.LJIJ) != null) {
                c1815190xEA2.LJFF++;
            }
        }
        if (xrFeedShareRTMConfig.getUseRtm() == 1) {
            XrMsgModel xrMsgModel = new XrMsgModel(strLIZ, Integer.valueOf(XrMsgType.FEED.getValue()), GsonUtil.toJson(xrFeedShareSyncInfo), json);
            XrRoomInfo xrRoomInfo4 = b;
            if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null) {
                roomId2 = serverRoom.getRoomId();
            } else {
                roomId2 = null;
            }
            C1815600xEp.LIZLLL(XrMsgChannel.RTM, roomId2, null, xrMsgModel);
            XrFeedShareLocalInfo xrFeedShareLocalInfo4 = g;
            if (xrFeedShareLocalInfo4 != null && (c1815190xEA = xrFeedShareLocalInfo4.LJIJ) != null) {
                c1815190xEA.LJ++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4 A[Catch: Exception -> 0x00e0, TryCatch #0 {Exception -> 0x00e0, blocks: (B:3:0x0022, B:5:0x0032, B:7:0x0059, B:9:0x005d, B:10:0x0061, B:12:0x0067, B:14:0x006d, B:29:0x00a4, B:24:0x0091, B:31:0x00b2, B:33:0x00b8, B:35:0x00bc, B:36:0x00c1, B:38:0x00d0, B:16:0x0073, B:18:0x0079, B:20:0x007d, B:21:0x007f, B:23:0x0083, B:25:0x0094, B:27:0x0098, B:41:0x00d8), top: B:46:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.xr.xrsdk_api.model.ItemSharing r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJIILJJIL(com.bytedance.android.xr.xrsdk_api.model.ItemSharing, java.lang.String):void");
    }

    public final void LJJIIZI(XrFeedShareSyncInfo xrFeedShareSyncInfo, XrMsgChannel msgChannel) {
        RoomState roomState;
        ItemSharingParam itemSharingParam;
        Integer version;
        boolean z2;
        Intrinsics.checkNotNullParameter(msgChannel, "msgChannel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveFeedMsg time = ");
        sb.append(xrFeedShareSyncInfo.getIndex());
        sb.append(", channel = ");
        sb.append(msgChannel.name());
        sb.append("payload = ");
        sb.append(xrFeedShareSyncInfo.getPayload());
        sb.append(", fromUid = ");
        sb.append(xrFeedShareSyncInfo.getFrom_uid());
        sb.append(". sharingId = ");
        sb.append(xrFeedShareSyncInfo.getSharing_id());
        sb.append(", isActive = ");
        sb.append(xrFeedShareSyncInfo.is_active());
        sb.append(", newVersion = ");
        sb.append(xrFeedShareSyncInfo.getVersion());
        xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb));
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null) {
            iXrFeedShareService.LIZIZ(xrFeedShareSyncInfo.getPayload());
        }
        XrFeedSharePayload xrFeedSharePayload = (XrFeedSharePayload) GsonProtectorUtils.fromJson(new Gson(), xrFeedShareSyncInfo.getPayload(), XrFeedSharePayload.class);
        Integer cmd = xrFeedSharePayload.getCmd();
        boolean z3 = true;
        if (cmd != null && (cmd.intValue() == 2 || cmd.intValue() == 1)) {
            Intrinsics.checkNotNull(xrFeedSharePayload);
            int iIntValue = 0;
            if (!r) {
                Integer type = xrFeedSharePayload.getType();
                if (type != null && type.intValue() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v = z2;
                IXrFeedShareEventCallback iXrFeedShareEventCallback = i;
                if (iXrFeedShareEventCallback != null) {
                    Integer type2 = xrFeedSharePayload.getType();
                    if (type2 == null || type2.intValue() != 0) {
                        z3 = false;
                    }
                    iXrFeedShareEventCallback.onFeedVideoTypeChange(z3);
                }
            }
            Integer version2 = xrFeedShareSyncInfo.getVersion();
            if (version2 != null) {
                int iIntValue2 = version2.intValue();
                XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
                if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null && (version = itemSharingParam.getVersion()) != null) {
                    iIntValue = version.intValue();
                }
                xrFeedShareSyncInfo.getSharing_id();
                if (iIntValue2 != 0 && !LJIILLIIL()) {
                    XrRoomInfo xrRoomInfo = b;
                    if (xrRoomInfo != null) {
                        roomState = xrRoomInfo.LJJIL;
                    } else {
                        roomState = null;
                    }
                    if (roomState == RoomState.ONTHECALL) {
                        LJJIJIIJI(new ALambdaS867S0100000_36(xrFeedShareSyncInfo, 132), AFLambdaS394S0000000_36.get$arr$(20));
                        return;
                    }
                }
                LJJJJLI(C1815550xEk.LIZIZ(xrFeedShareSyncInfo), SyncSampleEntry.TYPE);
                if (LJIILLIIL() && iIntValue2 >= iIntValue) {
                    xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", "hasEnteringFeedShareScene() && newVersion >= oldVersion is TRUE!");
                    String payload = xrFeedShareSyncInfo.getPayload();
                    if (payload == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("payload = ");
                    sb2.append(payload);
                    xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb2));
                    if (iXrFeedShareService == null) {
                        return;
                    }
                    iXrFeedShareService.LJIJJ(q, payload);
                    return;
                }
                xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", "hasEnteringFeedShareScene() && newVersion >= oldVersion is false!");
                return;
            }
            return;
        }
        if (LJIILLIIL()) {
            xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", "hasEnteringFeedShareScene() is TRUE!");
            String payload2 = xrFeedShareSyncInfo.getPayload();
            if (payload2 == null) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("payload = ");
            sb3.append(payload2);
            xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb3));
            if (iXrFeedShareService == null) {
                return;
            }
            iXrFeedShareService.LJIJJ(q, payload2);
            return;
        }
        xrRtcLogger.LJI("[xr_feed] XrFeedShareManager", "hasEnteringFeedShareScene() is false!");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175 A[PHI: r11
      0x0175: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v6 java.lang.String) binds: [B:94:0x0172, B:77:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e A[Catch: JSONException -> 0x019b, TryCatch #2 {JSONException -> 0x019b, blocks: (B:99:0x017e, B:100:0x0181, B:97:0x0177), top: B:130:0x0177 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(boolean r13, boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LIZ(boolean, boolean):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:101|(32:146|(0)(1:149)|109|(1:111)(1:145)|(32:142|(1:144)|117|(1:119)(1:141)|(25:134|(0)(2:137|(2:127|(1:140))(0))|131|(2:198|150)|(1:152)|153|(1:155)|156|208|157|(1:159)|(1:161)|(1:163)|168|(1:189)(1:172)|(1:188)(1:178)|(1:180)(1:187)|181|(1:183)|184|(2:206|190)|(1:192)|193|196|197)(1:123)|124|(1:126)(0)|127|(2:129|140)(0)|131|(0)|(0)|153|(0)|156|208|157|(0)|(0)|(0)|168|(2:170|189)(0)|(2:174|188)(0)|(0)(0)|181|(0)|184|(0)|(0)|193|196|197)(1:115)|116|117|(0)(0)|(3:121|134|(0)(4:124|(0)(0)|127|(0)(0)))(0)|131|(0)|(0)|153|(0)|156|208|157|(0)|(0)|(0)|168|(0)(0)|(0)(0)|(0)(0)|181|(0)|184|(0)|(0)|193|196|197)(1:105)|106|(1:108)(0)|109|(0)(0)|(3:113|142|(1:116)(0))(0)|117|(0)(0)|(0)(0)|131|(0)|(0)|153|(0)|156|208|157|(0)|(0)|(0)|168|(0)(0)|(0)(0)|(0)(0)|181|(0)|184|(0)|(0)|193|196|197) */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0250, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f0 A[PHI: r1
      0x01f0: PHI (r1v10 int) = (r1v9 int), (r1v17 int) binds: [B:135:0x01ed, B:125:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f5 A[PHI: r1 r21
      0x01f5: PHI (r1v11 int) = (r1v10 int), (r1v16 int), (r1v16 int) binds: [B:138:0x01f2, B:128:0x01be, B:130:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01f5: PHI (r21v1 java.lang.String) = (r21v0 java.lang.String), (r21v3 java.lang.String), (r21v3 java.lang.String) binds: [B:138:0x01f2, B:128:0x01be, B:130:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0207 A[PHI: r15
      0x0207: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v7 java.lang.String) binds: [B:147:0x0203, B:107:0x0181] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0211 A[Catch: JSONException -> 0x0252, TryCatch #0 {JSONException -> 0x0252, blocks: (B:152:0x0211, B:153:0x0214, B:155:0x0219, B:156:0x021c, B:150:0x020a), top: B:198:0x020a }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0219 A[Catch: JSONException -> 0x0252, TryCatch #0 {JSONException -> 0x0252, blocks: (B:152:0x0211, B:153:0x0214, B:155:0x0219, B:156:0x021c, B:150:0x020a), top: B:198:0x020a }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0232 A[Catch: JSONException -> 0x0250, TryCatch #5 {JSONException -> 0x0250, blocks: (B:157:0x022b, B:159:0x0232, B:161:0x023d, B:163:0x0246), top: B:208:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023d A[Catch: JSONException -> 0x0250, TryCatch #5 {JSONException -> 0x0250, blocks: (B:157:0x022b, B:159:0x0232, B:161:0x023d, B:163:0x0246), top: B:208:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0246 A[Catch: JSONException -> 0x0250, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0250, blocks: (B:157:0x022b, B:159:0x0232, B:161:0x023d, B:163:0x0246), top: B:208:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029f A[Catch: JSONException -> 0x02bf, TryCatch #4 {JSONException -> 0x02bf, blocks: (B:192:0x029f, B:193:0x02a2, B:190:0x029a), top: B:206:0x029a }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x029a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(boolean r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LIZJ(boolean, boolean):void");
    }

    public final synchronized void LJJIIJZLJL(XrFeedShareEndReason xrFeedShareEndReason, Function0<Unit> function0) {
        Integer numValueOf;
        boolean z2;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        InterfaceC1815330xEO interfaceC1815330xEO;
        int i2;
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        C1815190xEA c1815190xEA;
        String roomId;
        int i3;
        Integer numValueOf2;
        ServerRoom serverRoom2;
        String roomId2;
        ServerRoom serverRoom3;
        C1817870xIU c1817870xIU;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom4;
        Integer num;
        String strLIZ;
        String str;
        String str2;
        String str3;
        Long lValueOf;
        String str4;
        XrEvnModel xrEvnModel5;
        ServerRoom serverRoom5;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        XrEvnModel xrEvnModel6;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedShareFinished endReason = ");
        String roomId3 = null;
        if (xrFeedShareEndReason == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(xrFeedShareEndReason.getValue());
        }
        sb.append(numValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        f = false;
        h = false;
        ((XrEnvImpl) n.getValue()).destroyChatRoomPersonalDialog();
        XrRoomInfo xrRoomInfo3 = b;
        if (xrRoomInfo3 != null && (xrEvnModel6 = xrRoomInfo3.LJI) != null && xrEvnModel6.isFloatWindow() && xrFeedShareEndReason == XrFeedShareEndReason.ACTIVITY_DESTROY) {
            z2 = true;
        } else {
            z2 = false;
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback = i;
        if (iXrFeedShareEventCallback != null) {
            iXrFeedShareEventCallback.onFeedShareFragmentDestroy(c);
        }
        IXrFeedShareService iXrFeedShareService = f7389m;
        if (iXrFeedShareService != null) {
            iXrFeedShareService.LJIILIIL();
        }
        c = null;
        k = false;
        XrFeedShareEndReason xrFeedShareEndReason2 = XrFeedShareEndReason.END_REASON_FEED_SHARE_ALL_END;
        if (xrFeedShareEndReason == xrFeedShareEndReason2 && LJJ() && !LJIL()) {
            RoomInfoUtils.LJI(true, true, false, 10);
        }
        FeedShareDataItemModel feedShareDataItemModel = u;
        if (feedShareDataItemModel != null && (num = feedShareDataItemModel.LIZJ) != null && num.intValue() == 101) {
            String str5 = C1817500xHt.LIZ;
            FeedShareDataItemModel feedShareDataItemModel2 = u;
            if (feedShareDataItemModel2 != null) {
                strLIZ = C778180UXt.LIZ(feedShareDataItemModel2.LIZLLL);
            } else {
                strLIZ = null;
            }
            FeedShareDataItemModel feedShareDataItemModel3 = u;
            if (feedShareDataItemModel3 != null && (map2 = feedShareDataItemModel3.LIZLLL) != null) {
                str = map2.get("anchor_id");
            } else {
                str = null;
            }
            FeedShareDataItemModel feedShareDataItemModel4 = u;
            if (feedShareDataItemModel4 != null && (map = feedShareDataItemModel4.LIZLLL) != null) {
                str2 = map.get("live_room_id");
            } else {
                str2 = null;
            }
            XrRoomInfo xrRoomInfo4 = b;
            if (xrRoomInfo4 != null && (serverRoom5 = xrRoomInfo4.LIZJ) != null) {
                roomId3 = serverRoom5.getRoomId();
            }
            XrRoomInfo xrRoomInfo5 = b;
            if (xrRoomInfo5 != null && (xrEvnModel5 = xrRoomInfo5.LJI) != null && xrEvnModel5.getCallStartPoint() == 0) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            FeedShareDataItemModel feedShareDataItemModel5 = u;
            if (feedShareDataItemModel5 != null) {
                lValueOf = Long.valueOf((feedShareDataItemModel5.LJFF - feedShareDataItemModel5.LJ) / 1000);
            } else {
                lValueOf = null;
            }
            if (r) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            C1817500xHt.LJIIIIZZ(strLIZ, str, str2, roomId3, lValueOf, str3, str4);
        }
        if (!z2) {
            if (LJIL() && (xrRoomInfo2 = b) != null && (serverRoom4 = xrRoomInfo2.LIZJ) != null && serverRoom4.isStatusValid() && (xrFeedShareEndReason == xrFeedShareEndReason2 || xrFeedShareEndReason == XrFeedShareEndReason.END_REASON_FEED_SHARE_ALL_END_AND_CALL_END)) {
                if (iXrFeedShareService != null) {
                    iXrFeedShareService.LIZ(new ALambdaS867S0100000_36(function0, (Function0<Unit>) 130), false);
                }
            } else if (xrFeedShareEndReason == XrFeedShareEndReason.END_REASON_SWITCH_TO_GAME && iXrFeedShareService != null) {
                iXrFeedShareService.LIZ(new ALambdaS867S0100000_36(function0, (Function0<Unit>) 131), true);
            }
            LJJJJZ(0, false);
            C1822620xQ9.LIZLLL(AFLambdaS334S0000000_36.get$arr$(135));
            xrRtcLogger.LJI("FeedShareLifeCycle", "onFeedShareFinished");
            if (iXrFeedShareService != null) {
                iXrFeedShareService.LIZLLL();
            }
            q = null;
            d = null;
            f7390t = false;
            C1812680xA7.LIZ.clear();
            C1812680xA7.LIZIZ = null;
            C1812680xA7.LIZLLL = null;
            XrRoomClockController xrRoomClockController = p;
            if (xrRoomClockController != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_controller", "invalidClock", 1);
                InterfaceC1815310xEM interfaceC1815310xEMLIZIZ = xrRoomClockController.LIZIZ();
                if (interfaceC1815310xEMLIZIZ != null) {
                    interfaceC1815310xEMLIZIZ.release();
                }
                xrRoomClockController.LIZJ = null;
            }
            XrRoomInfo xrRoomInfo6 = b;
            if (xrRoomInfo6 != null) {
                xrRoomInfo6.LJJJJIZL(A);
            }
            if (g != null && (xrRoomInfo = b) != null && (serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.getServerRoomType() != null) {
                XrRoomInfo xrRoomInfo7 = b;
                if (xrRoomInfo7 != null && (c1817870xIU = xrRoomInfo7.LJIJJ) != null && c1817870xIU.p) {
                    c1817870xIU.p = false;
                    c1817870xIU.LJIIIIZZ();
                }
                if (LJIL()) {
                    C1814980xDp c1814980xDp = C1814980xDp.LIZ;
                    XrRoomInfo xrRoomInfo8 = b;
                    c1814980xDp.getClass();
                    C1814980xDp.LIZLLL(xrRoomInfo8);
                } else {
                    C1814980xDp c1814980xDp2 = C1814980xDp.LIZ;
                    XrRoomInfo xrRoomInfo9 = b;
                    c1814980xDp2.getClass();
                    C1814980xDp.LJFF(xrRoomInfo9);
                }
                XrFeedShareLocalInfo xrFeedShareLocalInfo = g;
                if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null && c1815190xEA.LIZ > 0) {
                    if (!c1815190xEA.LJIILJJIL) {
                        c1815190xEA.LJIIJ = System.currentTimeMillis();
                        C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                        XrRoomInfo xrRoomInfo10 = b;
                        if (xrRoomInfo10 != null && (serverRoom3 = xrRoomInfo10.LIZJ) != null) {
                            roomId2 = serverRoom3.getRoomId();
                        } else {
                            roomId2 = null;
                        }
                        C1817530xHw.LIZLLL(c1817530xHw, roomId2, Long.valueOf(c1815190xEA.LJIIJ - c1815190xEA.LJII), 0, null, null, 56);
                    }
                    c1815190xEA.LIZJ = System.currentTimeMillis();
                    C1817530xHw c1817530xHw2 = C1817530xHw.LIZ;
                    XrRoomInfo xrRoomInfo11 = b;
                    if (xrRoomInfo11 != null && (serverRoom2 = xrRoomInfo11.LIZJ) != null) {
                        roomId = serverRoom2.getRoomId();
                    } else {
                        roomId = null;
                    }
                    long j2 = c1815190xEA.LIZJ - c1815190xEA.LIZ;
                    if (c1815190xEA.LJIIJ <= 0 && c1815190xEA.LJIILIIL <= 0) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    if (xrFeedShareEndReason == null) {
                        numValueOf2 = null;
                    } else {
                        numValueOf2 = Integer.valueOf(xrFeedShareEndReason.getValue());
                    }
                    C1817530xHw.LIZJ(c1817530xHw2, roomId, Long.valueOf(j2), numValueOf2, Integer.valueOf(i3));
                }
            }
            XrRoomInfo xrRoomInfo12 = b;
            if (xrRoomInfo12 != null && (interfaceC1815330xEO = xrRoomInfo12.LJJIJL) != null) {
                if (xrFeedShareEndReason == XrFeedShareEndReason.END_REASON_CALL_END) {
                    i2 = 100;
                } else {
                    i2 = 101;
                }
                interfaceC1815330xEO.cancel(i2);
            }
            XrRoomInfo xrRoomInfo13 = b;
            if (xrRoomInfo13 != null) {
                xrRoomInfo13.LJJIJL = null;
            }
            XrRoomInfo xrRoomInfo14 = b;
            if (xrRoomInfo14 != null && (xrEvnModel4 = xrRoomInfo14.LJI) != null) {
                xrEvnModel4.setEnterFromForFeed(null);
            }
            XrRoomInfo xrRoomInfo15 = b;
            if (xrRoomInfo15 != null && (xrEvnModel3 = xrRoomInfo15.LJI) != null) {
                xrEvnModel3.setEnterMethodForFeed(null);
            }
            XrRoomInfo xrRoomInfo16 = b;
            if (xrRoomInfo16 != null && (xrEvnModel2 = xrRoomInfo16.LJI) != null) {
                xrEvnModel2.setInitAwemeType(null);
            }
            XrRoomClockController xrRoomClockController2 = p;
            if (xrRoomClockController2 != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_controller", "invalidClock", 1);
                InterfaceC1815310xEM interfaceC1815310xEMLIZIZ2 = xrRoomClockController2.LIZIZ();
                if (interfaceC1815310xEMLIZIZ2 != null) {
                    interfaceC1815310xEMLIZIZ2.release();
                }
                xrRoomClockController2.LIZJ = null;
            }
            XrRoomInfo xrRoomInfo17 = b;
            if (xrRoomInfo17 != null) {
                xrRoomInfo17.LJJJJIZL(A);
            }
            j = false;
            XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
            if (xrFeedShareLocalInfo2 != null) {
                xrFeedShareLocalInfo2.LIZ();
            }
            x = false;
            r = false;
            g = null;
            v = true;
            DismissType dismissType = DismissType.DEFAULT;
            XrRoomInfo xrRoomInfo18 = b;
            if (xrRoomInfo18 != null && (xrEvnModel = xrRoomInfo18.LJI) != null) {
                xrEvnModel.setFeedShareFloatWindow(false);
            }
            l = false;
        }
    }

    public final synchronized void LJJJJLI(ItemSharingParam feedShareInfo, String enterFrom) {
        Integer version;
        boolean z2;
        Integer version2;
        ServerRoom serverRoom;
        String roomId;
        ServerRoom serverRoom2;
        boolean z3;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel2;
        ItemSharingParam itemSharingParam;
        Long lValueOf;
        XrFeedShareLocalInfo xrFeedShareLocalInfo;
        ItemSharingParam itemSharingParam2;
        Integer host_sliding_off;
        ItemSharingParam itemSharingParam3;
        ItemSharingParam itemSharingParam4;
        ItemSharingParam itemSharingParam5;
        ItemSharingParam itemSharingParam6;
        String roomId2;
        ServerRoom serverRoom3;
        ItemSharingParam itemSharingParam7;
        Intrinsics.checkNotNullParameter(feedShareInfo, "feedShareInfo");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFeedShareInfo feedShareInfo = ");
        sb.append(feedShareInfo);
        sb.append(", enterFrom = ");
        sb.append(enterFrom);
        boolean z4 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = g;
        if (xrFeedShareLocalInfo2 != null && (itemSharingParam7 = xrFeedShareLocalInfo2.LIZ) != null) {
            version = itemSharingParam7.getVersion();
        } else {
            version = null;
        }
        Integer version3 = feedShareInfo.getVersion();
        if (version3 != null) {
            int iIntValue = version3.intValue();
            if (iIntValue == 0) {
                XrRoomInfo xrRoomInfo2 = b;
                if (xrRoomInfo2 != null && (serverRoom3 = xrRoomInfo2.LIZJ) != null) {
                    roomId2 = serverRoom3.getRoomId();
                } else {
                    roomId2 = null;
                }
                LJIIJ(roomId2, XrFeedShareEndReason.END_REASON_FEED_SHARE_ALL_END, null);
                return;
            }
            XrFeedShareLocalInfo xrFeedShareLocalInfo3 = g;
            if (xrFeedShareLocalInfo3 != null && xrFeedShareLocalInfo3.LJFF) {
                z2 = true;
            } else {
                z2 = false;
            }
            long jLongValue = 0;
            if (!z2 && g != null) {
                Intrinsics.checkNotNull(version);
                if (version.intValue() > iIntValue) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                    xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "[xr_feed] XrFeedShareManager", "updateFeedShareInfo, feedShareInfo version low");
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateFeedShareInfo, feedShareInfo valid version = ");
                    sb2.append(feedShareInfo.getVersion());
                    sb2.append(", sharingUser = ");
                    sb2.append(feedShareInfo.getSharing_user());
                    String strRelease = StringBuilderCache.release(sb2);
                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                    C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                    xrRtcLogger3.LIZLLL(C1817510xHu.LIZIZ(), "[xr_feed] XrFeedShareManager", strRelease);
                    LIZLLL(feedShareInfo);
                    if (iIntValue > version.intValue() || Intrinsics.areEqual(enterFrom, "init")) {
                        Long sharing_user = feedShareInfo.getSharing_user();
                        XrFeedShareLocalInfo xrFeedShareLocalInfo4 = g;
                        if (xrFeedShareLocalInfo4 != null) {
                            lValueOf = Long.valueOf(xrFeedShareLocalInfo4.LJ);
                        } else {
                            lValueOf = null;
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo5 = g;
                        if (xrFeedShareLocalInfo5 != null && (itemSharingParam4 = xrFeedShareLocalInfo5.LIZ) != null) {
                            itemSharingParam4.setVersion(feedShareInfo.getVersion());
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo6 = g;
                        if (xrFeedShareLocalInfo6 != null && (itemSharingParam3 = xrFeedShareLocalInfo6.LIZ) != null) {
                            itemSharingParam3.setSharing_user(feedShareInfo.getSharing_user());
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo7 = g;
                        if (xrFeedShareLocalInfo7 != null) {
                            Long sharing_user2 = feedShareInfo.getSharing_user();
                            if (sharing_user2 != null) {
                                jLongValue = sharing_user2.longValue();
                            }
                            xrFeedShareLocalInfo7.LJ = jLongValue;
                        }
                        if (!Intrinsics.areEqual(lValueOf, sharing_user) && sharing_user != null) {
                            LJIILIIL(sharing_user.longValue(), lValueOf);
                        }
                        if (version.intValue() == 1 && (xrFeedShareLocalInfo = g) != null && (itemSharingParam2 = xrFeedShareLocalInfo.LIZ) != null && (host_sliding_off = itemSharingParam2.getHost_sliding_off()) != null && host_sliding_off.intValue() == 1) {
                            getClass();
                            LJJIJIIJI(null, null);
                        }
                        Long sharing_user3 = feedShareInfo.getSharing_user();
                        long jLIZJ = XrUserManager.LIZJ();
                        if (sharing_user3 == null || sharing_user3.longValue() != jLIZJ) {
                            z4 = false;
                        }
                        r = z4;
                    }
                    if (Intrinsics.areEqual(enterFrom, "net")) {
                        if (feedShareInfo.getHost_sliding_off() != null || feedShareInfo.getGuest_sliding_off() != null) {
                            XrFeedShareLocalInfo xrFeedShareLocalInfo8 = g;
                            if (xrFeedShareLocalInfo8 != null && (itemSharingParam6 = xrFeedShareLocalInfo8.LIZ) != null) {
                                itemSharingParam6.setGuest_sliding_off(feedShareInfo.getGuest_sliding_off());
                            }
                            XrFeedShareLocalInfo xrFeedShareLocalInfo9 = g;
                            if (xrFeedShareLocalInfo9 != null && (itemSharingParam5 = xrFeedShareLocalInfo9.LIZ) != null) {
                                itemSharingParam5.setHost_sliding_off(feedShareInfo.getHost_sliding_off());
                            }
                            LJIILL();
                        }
                        XrFeedShareLocalInfo xrFeedShareLocalInfo10 = g;
                        if (xrFeedShareLocalInfo10 != null) {
                            xrFeedShareLocalInfo10.LIZ = feedShareInfo;
                        }
                    }
                }
            } else {
                XrFeedShareLocalInfo xrFeedShareLocalInfo11 = g;
                if (xrFeedShareLocalInfo11 != null && (itemSharingParam = xrFeedShareLocalInfo11.LIZ) != null) {
                    version2 = itemSharingParam.getVersion();
                } else {
                    version2 = null;
                }
                if (!Intrinsics.areEqual(version2, feedShareInfo.getVersion())) {
                    XrRoomInfo xrRoomInfo3 = b;
                    if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && xrEvnModel.isFloatWindow() && (xrRoomInfo = b) != null && (xrEvnModel2 = xrRoomInfo.LJI) != null && !xrEvnModel2.isFeedShareFloatWindow()) {
                        k = true;
                    }
                    InterfaceC1815360xER interfaceC1815360xER = z;
                    if (interfaceC1815360xER != null) {
                        interfaceC1815360xER.LIZ(InteractState.FEED_SHARE.getValue());
                    }
                    XrRoomInfo xrRoomInfo4 = b;
                    if (xrRoomInfo4 != null) {
                        serverRoom = xrRoomInfo4.LIZJ;
                    } else {
                        serverRoom = null;
                    }
                    g = new XrFeedShareLocalInfo(feedShareInfo, serverRoom);
                    XrFeedShareLocalInfo xrFeedShareLocalInfo12 = g;
                    if (xrFeedShareLocalInfo12 != null) {
                        Long sharing_user4 = feedShareInfo.getSharing_user();
                        long jLIZJ2 = XrUserManager.LIZJ();
                        if (sharing_user4 != null && sharing_user4.longValue() == jLIZJ2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xrFeedShareLocalInfo12.LIZLLL = z3;
                    }
                    XrFeedShareLocalInfo xrFeedShareLocalInfo13 = g;
                    if (xrFeedShareLocalInfo13 != null) {
                        Long sharing_user5 = feedShareInfo.getSharing_user();
                        if (sharing_user5 != null) {
                            jLongValue = sharing_user5.longValue();
                        }
                        xrFeedShareLocalInfo13.LJ = jLongValue;
                    }
                    LJIJJLI();
                    IXrFeedShareService iXrFeedShareService = f7389m;
                    if (iXrFeedShareService != null) {
                        Long sharing_user6 = feedShareInfo.getSharing_user();
                        long jLIZJ3 = XrUserManager.LIZJ();
                        if (sharing_user6 == null || sharing_user6.longValue() != jLIZJ3) {
                            z4 = false;
                        }
                        XrRoomInfo xrRoomInfo5 = b;
                        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null) {
                            roomId = serverRoom2.getRoomId();
                        } else {
                            roomId = null;
                        }
                        iXrFeedShareService.LJIIJ(roomId, AFLambdaS394S0000000_36.get$arr$(23), z4);
                    }
                    LIZLLL(feedShareInfo);
                    XrRoomInfo xrRoomInfo6 = b;
                    if (xrRoomInfo6 != null) {
                        C1816960xH1.LIZLLL(xrRoomInfo6.LJIJ(), null, 3);
                    }
                    if (iXrFeedShareService != null) {
                        iXrFeedShareService.LJIIL(new C1815220xED());
                    }
                } else {
                    XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                    C1817510xHu c1817510xHu3 = C1817510xHu.LIZ;
                    xrRtcLogger4.LIZLLL(C1817510xHu.LIZIZ(), "[xr_feed] XrFeedShareManager", "updateFeedShareInfo, feedShareInfo update after release");
                }
            }
        }
    }

    public final synchronized void LJIIJ(String str, XrFeedShareEndReason xrFeedShareEndReason, Function0<Unit> function0) {
        ServerRoom serverRoom;
        String roomId = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "destroyFeedShareFragment", 1);
        if (!LJIILLIIL()) {
            return;
        }
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        }
        if (!Intrinsics.areEqual(str, roomId)) {
            return;
        }
        if (C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
            C1822620xQ9.LJ(new ALambdaS561S0200000_36(xrFeedShareEndReason, (XrFeedShareEndReason) function0, (Function0<Unit>) 51));
        } else {
            C1822620xQ9.LJ(new ALambdaS561S0200000_36(xrFeedShareEndReason, (XrFeedShareEndReason) function0, (Function0<Unit>) 52));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJJ(java.lang.Boolean r8, java.lang.Long r9, java.lang.String r10) {
        /*
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showProfileDialog userId: "
            r1.append(r0)
            r6 = r9
            r1.append(r6)
            java.lang.String r0 = ", secUid: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", needDim = "
            r1.append(r0)
            r8 = r8
            r1.append(r8)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9 = 0
            java.lang.String r1 = "[xr_feed] XrFeedShareManager"
            r0 = 1
            X.C1822560xQ3.LIZLLL(r3, r9, r1, r2, r0)
            if (r10 == 0) goto L3e
            if (r6 == 0) goto L3e
            long r0 = r6.longValue()
            r2 = 22
            kotlin.jvm.internal.AFLambdaS394S0000000_36 r2 = kotlin.jvm.internal.AFLambdaS394S0000000_36.get$arr$(r2)
            kotlin.jvm.internal.AFLambdaS394S0000000_36 r2 = (kotlin.jvm.internal.AFLambdaS394S0000000_36) r2
            com.bytedance.android.xr.business.user.XrUserManager.LJFF(r0, r10, r2)
        L3e:
            com.bytedance.android.xrsdk.api.host.context.IXQContextApi r0 = com.bytedance.android.xrtc.host.context.XQContextImpl.LJIIIIZZ()
            android.app.Activity r5 = r0.LJ()
            if (r5 == 0) goto Lda
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            kotlin.Lazy r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.n
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.xr.impl.env.XrEnvImpl r4 = (com.bytedance.android.xr.impl.env.XrEnvImpl) r4
            com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r0 = com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum.INTERACT
            int r7 = r0.getValue()
            android.app.Dialog r0 = r4.createChatRoomPersonalDialog(r5, r6, r7, r8, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
            java.lang.String r0 = X.C1817500xHt.LIZ
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto Lab
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto Lab
            java.lang.Long r0 = r0.getSharing_user()
        L70:
            java.lang.String r8 = java.lang.String.valueOf(r0)
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L80
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L80
            java.lang.String r9 = r0.getRoomId()
        L80:
            java.lang.String r7 = "call"
            java.lang.String r6 = java.lang.String.valueOf(r6)
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto La8
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto La8
            java.lang.Long r0 = r0.getSharing_user()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto La8
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto La8
            java.lang.String r1 = "anchor"
        La2:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto Lad
        La8:
            java.lang.String r1 = "guest"
            goto La2
        Lab:
            r0 = r9
            goto L70
        Lad:
            java.lang.String r0 = "anchor_id"
            r5.put(r0, r8)     // Catch: org.json.JSONException -> Lc9
            if (r9 == 0) goto Lb9
            java.lang.String r0 = "room_id"
            r5.put(r0, r9)     // Catch: org.json.JSONException -> Lc9
        Lb9:
            java.lang.String r0 = "privacy_status"
            r5.put(r0, r7)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r0 = "to_user_id"
            r5.put(r0, r6)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r0 = "user_type"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> Lc9
            goto Ld5
        Lc9:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.x.bu.ev.xr"
            java.lang.String r2 = "lcoplcarse"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld5:
            java.lang.String r0 = "livesdk_co_play_card_show"
            X.C1817500xHt.LJJIIZI(r0, r5)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJJJJJ(java.lang.Boolean, java.lang.Long, java.lang.String):void");
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0xEl] */
    public static void LJIIJJI(String str, Integer num, DispatchType dispatchType, XrFeedShareSyncInfo obj) {
        Intrinsics.checkNotNullParameter(dispatchType, "dispatchType");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchFeedShare dispatchType: ");
        sb.append(dispatchType);
        sb.append(", syncInfo: ");
        sb.append(obj);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        if (str != null && num != null) {
            C1814930xDk c1814930xDk = RoomState.Companion;
            XrRoomInfo xrRoomInfo = b;
            Intrinsics.checkNotNull(xrRoomInfo);
            RoomState roomState = xrRoomInfo.LJJIL;
            c1814930xDk.getClass();
            if (!C1814930xDk.LIZ(roomState)) {
                try {
                    Gson gson = C1815290xEK.LIZ;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    String json = GsonProtectorUtils.toJson(C1815290xEK.LIZ, obj);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    if (StringUtilsKt.isNonNullOrEmpty(json)) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        C1816600xGR.LJ(new DispatchRequest(Long.parseLong(str), num.intValue(), dispatchType.getValue(), json), new AbstractC1816440xGB<ResultData<Object>>() { // from class: X.0xEl
                            @Override // X.AbstractC1816440xGB
                            public final C1816450xGC LIZ() {
                                return new C1816450xGC("/maya/item_sharing/dispatch/v1/", jCurrentTimeMillis, "unknown");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(false);
                            }

                            @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                            public final void onSuccess(Object obj2, List list) {
                                super.onSuccess(obj2, list);
                            }

                            @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
                            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                                Intrinsics.checkNotNullParameter(errorData, "errorData");
                                super.onError(errorData, list);
                            }
                        });
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.xrf2", "dis2fesh", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final synchronized void LJIJ(boolean z2, boolean z3, boolean z4, XrFeedShareEndReason xrFeedShareEndReason) {
        RoomState roomState;
        XrEvnModel xrEvnModel;
        IXrFeedShareAbility iXrFeedShareAbility;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideFeedSharePage isFinish = ");
        sb.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        if (z3 && C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
            C1822620xQ9.LJ(new ALambdaS20S0120000_36(z2, z4, xrFeedShareEndReason, 3));
            return;
        }
        XrRoomInfo xrRoomInfo = b;
        if (xrRoomInfo != null) {
            roomState = xrRoomInfo.LJJIL;
        } else {
            roomState = null;
        }
        if (roomState == RoomState.CALLING && xrRoomInfo.LJIILJJIL() >= 2) {
            if (XrAudioOutputSwitch.LIZ()) {
                IXrFeedShareAbility iXrFeedShareAbility2 = o;
                if (iXrFeedShareAbility2 != null) {
                    iXrFeedShareAbility2.checkOutputDevice();
                }
            } else {
                IXrFeedShareAbility iXrFeedShareAbility3 = o;
                if (iXrFeedShareAbility3 != null) {
                    iXrFeedShareAbility3.checkSpeakerMode();
                }
            }
            if (!xrRoomInfo.LJI.isFeedShareFloatWindow() && (iXrFeedShareAbility = o) != null) {
                iXrFeedShareAbility.resumeIncomingRinging();
            }
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback = i;
        if (iXrFeedShareEventCallback != null) {
            iXrFeedShareEventCallback.updateTextureViewVisible(true);
        }
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && !xrEvnModel.isFeedShareFloatWindow()) {
            LJJJJZ(0, false);
        }
        f = false;
        IXrFeedShareAbility iXrFeedShareAbility4 = o;
        if (iXrFeedShareAbility4 != null) {
            iXrFeedShareAbility4.trySwitchCamera();
        }
        if (xrFeedShareEndReason != XrFeedShareEndReason.ACTIVITY_DESTROY) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                iXRLiveCore.switchFeedShare(false, null);
            }
        }
        C1822620xQ9.LJ(new ALambdaS15S0220000_36(z2, z4, xrFeedShareEndReason, xrRoomInfo, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:10:0x0011, B:12:0x003f, B:14:0x0043, B:16:0x0049, B:39:0x0089, B:41:0x0099, B:43:0x009d, B:44:0x00a1, B:46:0x00aa, B:48:0x00ae, B:49:0x00b3, B:52:0x00ba, B:54:0x00be, B:55:0x00c0, B:57:0x00d2, B:59:0x00d6, B:61:0x00dc, B:63:0x00e2, B:65:0x00e8, B:66:0x00ec, B:68:0x0103, B:70:0x0107, B:72:0x010d, B:74:0x0115, B:77:0x011d, B:78:0x0122, B:80:0x0126, B:81:0x012e, B:83:0x0132, B:85:0x0136, B:87:0x013c, B:89:0x0148, B:91:0x014c, B:93:0x0150, B:94:0x0154, B:96:0x015c, B:97:0x0163, B:99:0x0176, B:18:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0069, B:26:0x006d, B:28:0x0071, B:30:0x0077, B:32:0x007b, B:34:0x007f), top: B:107:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099 A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:10:0x0011, B:12:0x003f, B:14:0x0043, B:16:0x0049, B:39:0x0089, B:41:0x0099, B:43:0x009d, B:44:0x00a1, B:46:0x00aa, B:48:0x00ae, B:49:0x00b3, B:52:0x00ba, B:54:0x00be, B:55:0x00c0, B:57:0x00d2, B:59:0x00d6, B:61:0x00dc, B:63:0x00e2, B:65:0x00e8, B:66:0x00ec, B:68:0x0103, B:70:0x0107, B:72:0x010d, B:74:0x0115, B:77:0x011d, B:78:0x0122, B:80:0x0126, B:81:0x012e, B:83:0x0132, B:85:0x0136, B:87:0x013c, B:89:0x0148, B:91:0x014c, B:93:0x0150, B:94:0x0154, B:96:0x015c, B:97:0x0163, B:99:0x0176, B:18:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0069, B:26:0x006d, B:28:0x0071, B:30:0x0077, B:32:0x007b, B:34:0x007f), top: B:107:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:10:0x0011, B:12:0x003f, B:14:0x0043, B:16:0x0049, B:39:0x0089, B:41:0x0099, B:43:0x009d, B:44:0x00a1, B:46:0x00aa, B:48:0x00ae, B:49:0x00b3, B:52:0x00ba, B:54:0x00be, B:55:0x00c0, B:57:0x00d2, B:59:0x00d6, B:61:0x00dc, B:63:0x00e2, B:65:0x00e8, B:66:0x00ec, B:68:0x0103, B:70:0x0107, B:72:0x010d, B:74:0x0115, B:77:0x011d, B:78:0x0122, B:80:0x0126, B:81:0x012e, B:83:0x0132, B:85:0x0136, B:87:0x013c, B:89:0x0148, B:91:0x014c, B:93:0x0150, B:94:0x0154, B:96:0x015c, B:97:0x0163, B:99:0x0176, B:18:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0069, B:26:0x006d, B:28:0x0071, B:30:0x0077, B:32:0x007b, B:34:0x007f), top: B:107:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126 A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:10:0x0011, B:12:0x003f, B:14:0x0043, B:16:0x0049, B:39:0x0089, B:41:0x0099, B:43:0x009d, B:44:0x00a1, B:46:0x00aa, B:48:0x00ae, B:49:0x00b3, B:52:0x00ba, B:54:0x00be, B:55:0x00c0, B:57:0x00d2, B:59:0x00d6, B:61:0x00dc, B:63:0x00e2, B:65:0x00e8, B:66:0x00ec, B:68:0x0103, B:70:0x0107, B:72:0x010d, B:74:0x0115, B:77:0x011d, B:78:0x0122, B:80:0x0126, B:81:0x012e, B:83:0x0132, B:85:0x0136, B:87:0x013c, B:89:0x0148, B:91:0x014c, B:93:0x0150, B:94:0x0154, B:96:0x015c, B:97:0x0163, B:99:0x0176, B:18:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0069, B:26:0x006d, B:28:0x0071, B:30:0x0077, B:32:0x007b, B:34:0x007f), top: B:107:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0176 A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:10:0x0011, B:12:0x003f, B:14:0x0043, B:16:0x0049, B:39:0x0089, B:41:0x0099, B:43:0x009d, B:44:0x00a1, B:46:0x00aa, B:48:0x00ae, B:49:0x00b3, B:52:0x00ba, B:54:0x00be, B:55:0x00c0, B:57:0x00d2, B:59:0x00d6, B:61:0x00dc, B:63:0x00e2, B:65:0x00e8, B:66:0x00ec, B:68:0x0103, B:70:0x0107, B:72:0x010d, B:74:0x0115, B:77:0x011d, B:78:0x0122, B:80:0x0126, B:81:0x012e, B:83:0x0132, B:85:0x0136, B:87:0x013c, B:89:0x0148, B:91:0x014c, B:93:0x0150, B:94:0x0154, B:96:0x015c, B:97:0x0163, B:99:0x0176, B:18:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0069, B:26:0x006d, B:28:0x0071, B:30:0x0077, B:32:0x007b, B:34:0x007f), top: B:107:0x0011 }] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0xEJ] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0xEI] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0xEZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIZ(com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r13, boolean r14, kotlin.jvm.functions.Function0 r15, boolean r16, int r17) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJJIIZ(com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager, boolean, kotlin.jvm.functions.Function0, boolean, int):void");
    }

    public static void LJJJJJL(XrFeedShareSceneManager xrFeedShareSceneManager, String str, Integer num, boolean z2, boolean z3, Object obj, int i2) {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        boolean z4 = z3;
        Integer num2 = num;
        String str2 = str;
        if ((i2 & 1) != 0) {
            str2 = null;
        }
        if ((i2 & 2) != 0) {
            num2 = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        if ((i2 & 32) != 0) {
            z4 = false;
        }
        if ((i2 & 64) != 0) {
            obj = null;
        }
        xrFeedShareSceneManager.getClass();
        XrRoomInfo xrRoomInfo2 = b;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null && serverRoom.getRoomId() != null) {
            C1814930xDk c1814930xDk = RoomState.Companion;
            XrRoomInfo xrRoomInfo3 = b;
            Intrinsics.checkNotNull(xrRoomInfo3);
            RoomState roomState = xrRoomInfo3.LJJIL;
            c1814930xDk.getClass();
            if (C1814930xDk.LIZ(roomState)) {
                return;
            }
        }
        if (f7390t && (xrRoomInfo = b) != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFromWindow() && !z2) {
            f7390t = false;
        } else if (obj != null) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS561S0200000_36(obj, (Object) null, (Function0<Unit>) 53));
        } else {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS9S1310000_36(str2, (String) num2, (Integer) null, (Integer) z4, (boolean) null, (Function0<Unit>) 1));
        }
    }
}
