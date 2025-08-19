package com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc;

import X.C0XTA;
import X.C0XTE;
import X.C0XUX;
import X.C0XUZ;
import X.C1006140cBF;
import X.C1280830jKI;
import X.C20670715nq;
import X.C20680015pL;
import X.C2360051HJw;
import X.InterfaceC852270XOs;
import Y.AConsumerS129S0100000_42;
import Y.AConsumerS134S0100000_47;
import Y.AObjectS338S0100000_51;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpPluginConfig;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.hostimpl.account.UserInfoFlavor;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.bdplatform.model.AuthCodeResponse;
import com.bytedance.sdk.account.bdplatform.model.AuthInfoResponse;
import com.bytedance.sdk.account.bdplatform.model.TicketResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformDepend;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AwemeIpcProviderImpl implements AwemeIpcProvider {
    public static final LinkedBlockingDeque<Boolean> canShowStack = new LinkedBlockingDeque<>();

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public boolean getAwemeSideMenuInMainPageSync() {
        return HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain();
    }

    /* loaded from: classes43.dex */
    public class d implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ C0XTA a;
        public final /* synthetic */ IpcBaseCallback b;
        public final /* synthetic */ String c;

        public class a implements InterfaceC852270XOs {
            @Override // X.InterfaceC852270XOs
            public final void onShowCancel() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowCancel");
            }

            @Override // X.InterfaceC852270XOs
            public final void onShowStart() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowStart");
            }

            @Override // X.InterfaceC852270XOs
            public final void onShowEnd() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowEnd");
                d.this.b.onResponse(100, null, Boolean.TRUE);
            }

            public a() {
            }

            @Override // X.InterfaceC852270XOs
            public final void LIZ(SideBarEntryAnimFailReason sideBarEntryAnimFailReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showAwemeSideBarAnimGuide onShowFailed");
                sb.append(sideBarEntryAnimFailReason.getCode());
                BdpLogger.d("AwemeIpcProviderImpl", StringBuilderCache.release(sb));
                d.this.b.onResponse(103, null, Boolean.FALSE);
            }
        }

        public class b implements Runnable {
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IOUtils.delete(new File(d.this.c));
            }

            public b() {
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            HomeSideBarServiceProxy.INSTANCE.showEntranceAnim(this.a, new a());
            BdpPool.execute(BdpTask.TaskType.IO, new b());
        }

        public d(C0XTA c0xta, IpcBaseCallback ipcBaseCallback, String str) {
            this.a = c0xta;
            this.b = ipcBaseCallback;
            this.c = str;
        }
    }

    /* loaded from: classes43.dex */
    public class e implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ C0XTA a;
        public final /* synthetic */ IpcBaseCallback b;

        public class a implements InterfaceC852270XOs {
            @Override // X.InterfaceC852270XOs
            public final void onShowCancel() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowCancel");
            }

            @Override // X.InterfaceC852270XOs
            public final void onShowStart() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowStart");
            }

            @Override // X.InterfaceC852270XOs
            public final void onShowEnd() {
                BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide onShowEnd");
                e.this.b.onResponse(100, null, Boolean.TRUE);
            }

            public a() {
            }

            @Override // X.InterfaceC852270XOs
            public final void LIZ(SideBarEntryAnimFailReason sideBarEntryAnimFailReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showAwemeSideBarAnimGuide onShowFailed");
                sb.append(sideBarEntryAnimFailReason.getCode());
                BdpLogger.d("AwemeIpcProviderImpl", StringBuilderCache.release(sb));
                e.this.b.onResponse(103, null, Boolean.FALSE);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            HomeSideBarServiceProxy.INSTANCE.showEntranceAnim(this.a, new a());
        }

        public e(C0XTA c0xta, IpcBaseCallback ipcBaseCallback) {
            this.a = c0xta;
            this.b = ipcBaseCallback;
        }
    }

    /* loaded from: classes47.dex */
    public class c implements C0XUX {
        public final /* synthetic */ IpcBaseCallback LIZ;

        @Override // X.C0XUX
        public final void LIZIZ(CaptionDismissReason captionDismissReason, String str) {
        }

        @Override // X.C0XUX
        public final void LIZJ(String str) {
        }

        @Override // X.C0XUX
        public final void onClickClose() {
        }

        @Override // X.C0XUX
        public final void LIZ() {
            this.LIZ.onResponse(100, null, Boolean.TRUE);
        }

        public c(IpcBaseCallback ipcBaseCallback) {
            this.LIZ = ipcBaseCallback;
        }

        @Override // X.C0XUX
        public final void LIZLLL(CaptionShowFailedReason captionShowFailedReason, String str) {
            this.LIZ.onResponse(100, null, Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void tryInstallMapPlugin() {
        BdpPluginService bdpPluginService = (BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class);
        BdpPluginConfig.Builder builder = new BdpPluginConfig.Builder();
        builder.setContext(bdpPluginService.getHostApplication());
        builder.setPackageName("com.bytedance.aweme.map.plugin");
        builder.setShowDialog(false);
        builder.setListener(new f());
        bdpPluginService.install(builder.build());
    }

    private String getAvatarUrl(User user) {
        List<String> urlList;
        UrlModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || urlList.size() <= 0) {
            return "";
        }
        return urlList.get(0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void getAwemeSideMenuInMainPage(IpcBaseCallback<Boolean> ipcBaseCallback) {
        ipcBaseCallback.onResponse(100, null, Boolean.valueOf(HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain()));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void updateShareDialogInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo) {
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend == null) {
            BdpLogger.e("AwemeIpcProviderImpl", "update share dialog info, depend is null");
        } else {
            routerDepend.updateChatMergeImInfo(microShareInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public Bundle getUser(String str) {
        User curUser;
        try {
            curUser = UserService_extension.getCurUser(AccountProxyService.userService(), new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.ip.awe18", "gus", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("AwemeIpcProviderImpl", e2);
            curUser = null;
        }
        Bundle bundle = new Bundle();
        if (curUser != null) {
            bundle.putSerializable("user", curUser);
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void loadRecentContact(IpcBaseCallback<Bundle> ipcBaseCallback) {
        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
        if (iMDepend != null) {
            iMDepend.loadRecentContact(new AObjectS338S0100000_51(ipcBaseCallback, 5), new AObjectS338S0100000_51(ipcBaseCallback, 6));
        } else {
            ipcBaseCallback.onResponse(103, "feature not support", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void updateCurUser(String str) {
        try {
            Bundle user = getUser(str);
            if (user != null && user.containsKey("user")) {
                AccountProxyService.userService().updateCurUser((User) user.getSerializable("user"), "bdp_game_account_service");
            }
        } catch (IpcException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.ip.awe18", "ucur1us", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("AwemeIpcProviderImpl", e2);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public synchronized void setIsCanShowShareFlow(boolean z) {
        if (!z) {
            Boolean boolValueOf = Boolean.valueOf(ShareServiceImpl.LIZIZ().isCanShow());
            if (DebugUtil.DEBUG) {
                BdpLogger.d("AwemeIpcProviderImpl", "reset isCanShowShareFlow, current isCanShow: ", boolValueOf);
            }
            canShowStack.push(boolValueOf);
            if (boolValueOf.booleanValue()) {
                ShareServiceImpl.LIZIZ().setIsCanShow(false);
            }
        } else {
            Boolean boolPoll = canShowStack.poll();
            if (DebugUtil.DEBUG) {
                BdpLogger.d("AwemeIpcProviderImpl", "revert isCanShowShareFlow, original isCanShow: ", boolPoll);
            }
            if (boolPoll != null && boolPoll.booleanValue()) {
                ShareServiceImpl.LIZIZ().setIsCanShow(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public Bundle getUserInfo(String str) {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        try {
            curUser = UserService_extension.getCurUser(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.ip.awe18", "gusi", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("AwemeIpcProviderImpl", e2);
            curUser = null;
        }
        BdpUserInfo bdpUserInfo = new BdpUserInfo();
        if (curUser != null) {
            bdpUserInfo.avatarUrl = getAvatarUrl(curUser);
            bdpUserInfo.nickName = curUser.getNickname();
            bdpUserInfo.gender = String.valueOf(curUser.getGender());
            bdpUserInfo.language = Locale.getDefault().getLanguage();
            bdpUserInfo.country = Locale.getDefault().getCountry();
            bdpUserInfo.userId = curUser.getUid();
            bdpUserInfo.secUID = curUser.getSecUid();
            bdpUserInfo.sessionId = C1280830jKI.LIZLLL();
            bdpUserInfo.phoneNum = curUser.getBindPhone();
        }
        try {
            bdpUserInfo.isLogin = UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.bd.ip.awe18", "gusi", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("AwemeIpcProviderImpl", e3);
        }
        return UserInfoFlavor.toBundle(bdpUserInfo);
    }

    /* loaded from: classes43.dex */
    public class f implements IBdpPluginInstallListener {
        @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
        public final /* synthetic */ void onFailedWithMessage(String str, boolean z, int i, Throwable th) {
            IBdpPluginInstallListener.CC.$default$onFailedWithMessage(this, str, z, i, th);
        }

        @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
        public final void onDownloadProgressUpdate(long j, long j2) {
            BdpLogger.d("AwemeIpcProviderImpl", "onDownloadProgressUpdate");
        }

        @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
        public final void onSuccess(String str, boolean z) {
            BdpLogger.i("AwemeIpcProviderImpl", "onSuccess: ", str);
        }

        @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
        public final void onFailed(String str, boolean z, int i) {
            BdpLogger.e("AwemeIpcProviderImpl", "onFailed: ", str, Integer.valueOf(i));
        }
    }

    private Bundle createFailBundle(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("errorCode", i);
        bundle.putString("errorMsg", str);
        return bundle;
    }

    public static /* synthetic */ Unit lambda$loadRecentContact$2(IpcBaseCallback ipcBaseCallback, Throwable th) {
        ipcBaseCallback.onResponse(103, th.getMessage(), null);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void logEventV3(String str, JSONObject jSONObject) {
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV3(str, jSONObject);
    }

    public static /* synthetic */ Unit lambda$loadRecentContact$1(IpcBaseCallback ipcBaseCallback, List list) {
        Bundle bundle = new Bundle();
        bundle.putInt("content_size", list.size());
        for (int i = 0; i < list.size(); i++) {
            IMContact iMContact = (IMContact) list.get(i);
            iMContact.getDisplayAvatar();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MiPushMessage.KEY_CONTENT);
            sb.append(i);
            bundle.putSerializable(StringBuilderCache.release(sb), iMContact);
        }
        ipcBaseCallback.onResponse(100, null, bundle);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void getChannelMsg(String str, IpcBaseCallback<String> ipcBaseCallback) {
        C20670715nq c20670715nqLIZJ = ShareHelper.LIZJ(str, ShareHelper.LIZLLL());
        if (c20670715nqLIZJ != null && !TextUtils.isEmpty(c20670715nqLIZJ.LIZ())) {
            ipcBaseCallback.onResponse(100, null, c20670715nqLIZJ.LIZ());
        } else {
            ipcBaseCallback.onResponse(100, null, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void sendPageEvent(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent in main process, eventName=");
        sb.append(str);
        sb.append(", data=");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("AwemeIpcProviderImpl", StringBuilderCache.release(sb));
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
    }

    public static /* synthetic */ void lambda$handlePageEventListener$3(IpcBaseCallback ipcBaseCallback, Js2NativeEvent js2NativeEvent) {
        JSONObject jSONObject = new JSONObject();
        if (js2NativeEvent.getParams() != null) {
            jSONObject = new JSONObject(js2NativeEvent.getParams().toMap());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName=");
        sb.append(js2NativeEvent.getEventName());
        sb.append(", data=");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("AwemeIpcProviderImpl", StringBuilderCache.release(sb));
        Bundle bundle = new Bundle();
        bundle.putString("eventName", js2NativeEvent.getEventName());
        bundle.putString("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        ipcBaseCallback.onResponse(100, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void handlePageEventListener(String str, boolean z, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.a
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public final void onReceiveJsEvent(Js2NativeEvent js2NativeEvent) {
                AwemeIpcProviderImpl.lambda$handlePageEventListener$3(ipcBaseCallback, js2NativeEvent);
            }
        };
        if (z) {
            EventCenter.registerJsEventSubscriber(str, jsEventSubscriber);
        } else {
            EventCenter.unregisterJsEventSubscriber(str, jsEventSubscriber);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void requestAuthTicket(String str, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        JSONObject jSONObjectOptJSONObject;
        C2360051HJw c2360051HJw = new C2360051HJw(AppContextManager.INSTANCE.getApplicationContext(), new MiniAppAuthorizePlatformDepend());
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.clientKey = str;
        sendAuth$Request.scope = str2;
        TicketResponse ticketResponseRequestGetTicket = c2360051HJw.requestGetTicket(sendAuth$Request);
        if (ticketResponseRequestGetTicket == null) {
            ipcBaseCallback.onResponse(103, null, createFailBundle(-1, "response is null"));
            return;
        }
        JSONObject jSONObject = ticketResponseRequestGetTicket.data;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("normal_scopes");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (ticketResponseRequestGetTicket.success && jSONObjectOptJSONObject != null) {
            ipcBaseCallback.onResponse(100, null, createSuccessBundle(jSONObjectOptJSONObject.optJSONArray(MiPushMessage.KEY_CONTENT), jSONObjectOptJSONObject.optBoolean("can_skip_confirm"), ticketResponseRequestGetTicket.ticket, null, "", ticketResponseRequestGetTicket.errorCode));
        } else {
            ipcBaseCallback.onResponse(103, null, createFailBundle(ticketResponseRequestGetTicket.errorCode, ticketResponseRequestGetTicket.errorMessage));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAwemeSideBarAnimGuide$0(String str, IpcBaseCallback ipcBaseCallback, String str2, Bitmap bitmap) {
        BdpPool.postMain(800L, new e(new C0XTA("recently_apps", str, bitmap, null, true, "", C0XTE.LIZ), ipcBaseCallback));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void getTokenCommand(String str, int i, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        new C20680015pL(AppContextManager.INSTANCE.getApplicationContext()).LIZ(str, i, str2, "").doOnSuccess(new AConsumerS129S0100000_42(ipcBaseCallback, 75)).doOnError(new AConsumerS134S0100000_47(ipcBaseCallback, 21)).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void showAwemeSideBarAnimGuide(String str, String str2, final String str3, final IpcBaseCallback<Boolean> ipcBaseCallback) {
        BdpLogger.d("AwemeIpcProviderImpl", "showAwemeSideBarAnimGuide ");
        if (str2.isEmpty()) {
            BdpPool.postMain(800L, new d(new C0XTA("recently_apps", str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str)), ipcBaseCallback, str));
        } else {
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).getBitmap(str2, new BdpImageService.GetBitmapListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.b
                @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService.GetBitmapListener
                public final void consume(String str4, Bitmap bitmap) {
                    this.LIZ.lambda$showAwemeSideBarAnimGuide$0(str3, ipcBaseCallback, str4, bitmap);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void requestAuthCode(String str, String str2, String str3, IpcBaseCallback<Bundle> ipcBaseCallback) {
        C2360051HJw c2360051HJw = new C2360051HJw(AppContextManager.INSTANCE.getApplicationContext(), new MiniAppAuthorizePlatformDepend());
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.clientKey = str;
        sendAuth$Request.scope = str2;
        sendAuth$Request.authFrom = "applet";
        AuthCodeResponse authCodeResponseRequestGetAuthCode = c2360051HJw.requestGetAuthCode(sendAuth$Request, str2, str3, null);
        if (authCodeResponseRequestGetAuthCode.success) {
            ipcBaseCallback.onResponse(100, null, createSuccessBundle(null, false, "", null, authCodeResponseRequestGetAuthCode.authCode, authCodeResponseRequestGetAuthCode.errorCode));
        } else {
            ipcBaseCallback.onResponse(103, null, createFailBundle(authCodeResponseRequestGetAuthCode.errorCode, authCodeResponseRequestGetAuthCode.errorMessage));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void requestGetAuthInfo(String str, String str2, String str3, IpcBaseCallback<Bundle> ipcBaseCallback) {
        C2360051HJw c2360051HJw = new C2360051HJw(AppContextManager.INSTANCE.getApplicationContext(), new MiniAppAuthorizePlatformDepend());
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.clientKey = str;
        sendAuth$Request.scope = str2;
        AuthInfoResponse authInfoResponseRequestGetAuthInfo = c2360051HJw.requestGetAuthInfo(sendAuth$Request, str2, str3, null);
        if (authInfoResponseRequestGetAuthInfo.success) {
            ipcBaseCallback.onResponse(100, null, createSuccessBundle(null, false, "", authInfoResponseRequestGetAuthInfo.scope_dict, "", authInfoResponseRequestGetAuthInfo.errorCode));
        } else {
            ipcBaseCallback.onResponse(103, null, createFailBundle(authInfoResponseRequestGetAuthInfo.errorCode, authInfoResponseRequestGetAuthInfo.errorMessage));
        }
    }

    private Bundle createSuccessBundle(JSONArray jSONArray, boolean z, String str, JSONObject jSONObject, String str2, int i) {
        String string;
        Bundle bundle = new Bundle();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (jSONArray == null) {
            string = null;
        } else {
            string = jSONArray.toString();
        }
        bundle.putString(MiPushMessage.KEY_CONTENT, string);
        bundle.putBoolean("canSkipConfirm", z);
        bundle.putString("ticket", str);
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        bundle.putString("dict", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        bundle.putString("authCode", str2);
        bundle.putInt("errorCode", i);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void logEventV1(String str, String str2, String str3, long j, long j2, String str4) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str4)) {
            try {
                jSONObject = new JSONObject(str4);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.ip.awe18", "lev1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            jSONObject = null;
        }
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV1(str, str2, str3, j, j2, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void showAwemeSideMenuCaption(String str, String str2, String str3, String str4, String str5, String str6, String str7, IpcBaseCallback<Boolean> ipcBaseCallback) {
        if (!(ActivityStack.getMainActivity() instanceof FragmentActivity)) {
            ipcBaseCallback.onResponse(100, null, Boolean.FALSE);
        } else {
            HomeSideBarServiceProxy.INSTANCE.tryShowEntranceCaption(str5, new C0XUZ(str6, str, null, str2, str3, false, str4, false, str7, null), new c(ipcBaseCallback));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider
    public void followAwemeAccountWithOutJump(String str, String str2, int i, int i2, int i3, String str3, int i4, String str4, String str5, IpcBaseCallback<Integer> ipcBaseCallback) {
        String strLJI = str4;
        if (TextUtils.isEmpty(strLJI)) {
            strLJI = C1006140cBF.LJI();
        }
        IUserService iUserServiceLJJLIIIJ = UserService.LJJLIIIJ();
        if (iUserServiceLJJLIIIJ == null) {
            ipcBaseCallback.onResponse(100, null, -1);
            return;
        }
        try {
            FollowStatus followStatusFollow = UserService_extension.follow(iUserServiceLJJLIIIJ, str, str2, i, i2, i3, str3, i4, strLJI, new OfgAppIdToken(ClientKey.MicroApp, str5));
            if (followStatusFollow == null) {
                ipcBaseCallback.onResponse(100, null, -1);
            } else {
                ipcBaseCallback.onResponse(100, null, Integer.valueOf(followStatusFollow.getFollowStatus()));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.ip.awe18", "folawacc1wouju", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            ipcBaseCallback.onResponse(100, null, -1);
        }
    }
}
