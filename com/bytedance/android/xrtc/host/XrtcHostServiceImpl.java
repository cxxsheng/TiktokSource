package com.bytedance.android.xrtc.host;

import X.AnonymousClass1463;
import X.C1824700xTV;
import X.C1825990xVa;
import X.C1827480xXz;
import X.C1827550xY6;
import X.C1837670xoQ;
import X.C1837720xoV;
import X.C1837760xoZ;
import X.C2002107m4;
import X.C2080907ym;
import X.C2329561G0p;
import X.C824470WFu;
import X.C824480WFv;
import X.InterfaceC1302190jsk;
import X.InterfaceC2209291BSa;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.api.proxy.IXrtcHostInitService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.init.XRtcInitializer;
import com.bytedance.android.xrtc.proxy.RtcAbLabel;
import com.bytedance.android.xrtc.proxy.VoipRoomAbLabel;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.android.xrtc.utils.XrtcAppEnvUtils;
import com.bytedance.android.xrtc.widget.XrStickerLoadingDialog;
import com.bytedance.android.xrtc.widget.XrtcLoadingDialog;
import com.bytedance.android.xrtc.widget.XrtcSecurityDialog;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.framework.services.IFollowService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.security.IIMSecurityService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.FollowService;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes31.dex */
public final class XrtcHostServiceImpl implements IXrtcHostService {
    public static volatile XrtcHostServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(214));

    public static XrtcHostServiceImpl LJIL() {
        if (LIZIZ == null) {
            synchronized (XrtcHostServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XrtcHostServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final C1837760xoZ LIZLLL() {
        return C1837720xoV.LIZLLL;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final C1827550xY6 LJIILLIIL() {
        return C1837720xoV.LJ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final XrFeedShareServiceImpl LJIILL() {
        return new XrFeedShareServiceImpl();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean LIZIZ() {
        return FlsExpServiceImpl.LJIIJ().LIZIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final JsonObject LJII() {
        return (JsonObject) RtcAbLabel.LIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final XrtcImProxyImpl LJIIIZ() {
        return (XrtcImProxyImpl) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final JsonObject LJIIL() {
        return (JsonObject) VoipRoomAbLabel.LIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJIJ() {
        XRtcInitializer.initHostImpl();
        ((IXrtcHostInitService) C1837670xoQ.LIZ(IXrtcHostInitService.class)).init();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean isAudienceLinkEngineOn() {
        return ((ILiveOuterService) C1837670xoQ.LIZ(ILiveOuterService.class)).isAudienceLinkEngineOn();
    }

    public static IXrtcHostService LJIJJLI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcHostService.class, false);
        if (serviceFromMap != null) {
            return (IXrtcHostService) serviceFromMap;
        }
        return LJIL();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean LJIIIIZZ() {
        ILiveRoomService iLiveRoomServiceRoomService;
        LiveOuterService.LLLLLLIL().LLIILZL();
        if (!C2329561G0p.LIZ.hasPluginInstalled()) {
            return false;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService == null || (iLiveRoomServiceRoomService = iLiveService.roomService()) == null || !iLiveRoomServiceRoomService.isInteracting()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity instanceof AnonymousClass1463;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LIZJ(int i) {
        IIMSecurityService securityService = IMProxy.get().getSecurityService();
        if (securityService != null) {
            securityService.LIZJ(i);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Aweme awemeAl1 = C2002107m4.al1((FragmentActivity) activity);
        if (awemeAl1 != null && awemeAl1.isLive()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final boolean LJIIZILJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof IMainActivity) && (((IMainActivity) activity).getCurFragment() instanceof InterfaceC2209291BSa)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final XrtcLoadingDialog LJIJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (XrtcAppEnvUtils.LIZ()) {
            return new XrtcLoadingDialog(activity);
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final XrtcSecurityDialog LJIIJJI(C1827480xXz securityDialogInfo) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(securityDialogInfo, "securityDialogInfo");
        List<C1825990xVa> list = securityDialogInfo.LJ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C1825990xVa c1825990xVa : list) {
                arrayList.add(new C824470WFu(c1825990xVa.LIZ, c1825990xVa.LIZIZ, c1825990xVa.LIZJ, c1825990xVa.LIZLLL));
            }
        } else {
            arrayList = null;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        String str = securityDialogInfo.LIZ;
        if (str == null) {
            str = "";
        }
        String str2 = securityDialogInfo.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = securityDialogInfo.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = securityDialogInfo.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return new XrtcSecurityDialog(validTopActivity, new C824480WFv(str, str2, str3, str4, arrayList));
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJIJJ(InitScene scene, InterfaceC1302190jsk interfaceC1302190jsk) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        XrtcSdkProxy.LJFF(scene, 1, null, interfaceC1302190jsk, false, 20);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final XrStickerLoadingDialog LJIIJ(XrAvCallActivity activity, Function0 closeCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeCallback, "closeCallback");
        XrStickerLoadingDialog xrStickerLoadingDialog = new XrStickerLoadingDialog(activity);
        xrStickerLoadingDialog.setCloseCallback(closeCallback);
        return xrStickerLoadingDialog;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void endWatchLiveForCall(boolean z, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ((ILiveOuterService) C1837670xoQ.LIZ(ILiveOuterService.class)).endWatchLiveForCall(z, onSuccess);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJIILJJIL(C1824700xTV userModel, final Function1<? super C2080907ym, Unit> callback) {
        Intrinsics.checkNotNullParameter(userModel, "userModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFollowService iFollowServiceCreateIFollowServicebyMonsterPlugin = FollowService.createIFollowServicebyMonsterPlugin(false);
        if (iFollowServiceCreateIFollowServicebyMonsterPlugin == null) {
            callback.invoke(new C2080907ym(false, new IllegalStateException("followService null")));
            return;
        }
        String strLJI = userModel.LJI();
        String strLJFF = userModel.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        iFollowServiceCreateIFollowServicebyMonsterPlugin.sendRequest(strLJI, strLJFF, 1, new IFollowService.IFollowCallback() { // from class: X.0xcG
            @Override // com.ss.android.ugc.aweme.framework.services.IFollowService.IFollowCallback
            public final void onFollowFailed(Exception exc) {
                callback.invoke(new C2080907ym(false, exc));
            }

            @Override // com.ss.android.ugc.aweme.framework.services.IFollowService.IFollowCallback
            public final void onFollowSuccess(FollowStatus followStatus) {
                callback.invoke(new C2080907ym(true, null));
            }
        });
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJI(final Function0<Unit> onUserLogout, final Function0<Unit> onUserLogin, final Function0<Unit> onUserSwitched) {
        Intrinsics.checkNotNullParameter(onUserLogout, "onUserLogout");
        Intrinsics.checkNotNullParameter(onUserLogin, "onUserLogin");
        Intrinsics.checkNotNullParameter(onUserSwitched, "onUserSwitched");
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0kAW
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "XrtcHostServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                onUserLogout.invoke();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String userDisplayName;
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLogin username: ");
                String uid = null;
                if (user != null) {
                    userDisplayName = user.getUserDisplayName();
                } else {
                    userDisplayName = null;
                }
                sb.append(userDisplayName);
                sb.append(" uid: ");
                if (user != null) {
                    uid = user.getUid();
                }
                sb.append(uid);
                xrALogGlobal.LJFF("XrtcHostServiceImpl", StringBuilderCache.release(sb), true);
                onUserLogin.invoke();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                onUserSwitched.invoke();
            }
        });
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJIILIIL(Activity activity, AvatarImageView avatarImageView, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBizProxy.INSTANCE.LJII());
        builder.setLeftView(avatarImageView);
        if (str != null) {
            builder.setLeftTitle(str);
        }
        builder.setRightTitle("去私信");
        builder.setRightAction(new ALambdaS909S0100000_25(function0, (Function0<Unit>) 17));
        builder.build().show();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostService
    public final void LJFF(Context context, String groupId, long j, long j2, String targetSecUid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(targetSecUid, "targetSecUid");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.reportVoipClickTrack(context, Long.valueOf(j), groupId, targetSecUid, Long.valueOf(j2));
        }
    }
}
