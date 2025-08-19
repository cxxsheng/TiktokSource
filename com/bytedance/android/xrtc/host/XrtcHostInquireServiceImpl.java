package com.bytedance.android.xrtc.host;

import X.C03HC;
import X.C1671020tTd;
import X.C1817980xIf;
import X.C1824700xTV;
import X.C1837670xoQ;
import X.C1849500y7V;
import X.C21337218Vj;
import X.InterfaceC1824560xTH;
import Y.AConsumerS123S0100000_36;
import Y.AObjectS173S0100000_36;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrsdk.api.host.XrEnvChangedCallBack;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.business.QixiActivityApi;
import com.bytedance.android.xrtc.notification.CallingNotificationService;
import com.bytedance.android.xrtc.notification.XRtcBackgroundIncomingCallService;
import com.bytedance.android.xrtc.notification.XrtcNotificationHostActivity;
import com.bytedance.android.xrtc.proxy.XrSettingsService;
import com.bytedance.android.xrtc.utils.XrtcAppEnvUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class XrtcHostInquireServiceImpl implements IXrtcHostInquireService {
    public static volatile XrtcHostInquireServiceImpl LJFF;
    public WeakReference<XrEnvChangedCallBack> LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public InterfaceC1824560xTH LIZLLL;
    public final AObjectS173S0100000_36 LJ;

    public static XrtcHostInquireServiceImpl LIZIZ() {
        if (LJFF == null) {
            synchronized (XrtcHostInquireServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new XrtcHostInquireServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJIIJJI() {
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJIJI() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SceneType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SceneType[] $VALUES;
        public static final SceneType CALLING_PAGE;
        public static final SceneType CAPTURE;
        public static final SceneType COMMENT_PAGE;
        public static final SceneType CONVERSATION_PAGE;
        public static final SceneType FEED;
        public static final SceneType MESSAGE_LIST_PAGE;
        public static final SceneType SEARCH_PAGE;
        public static final SceneType USER_PROFILE_PAGE;
        public final int value;

        public static EnumEntries<SceneType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SceneType[] values() {
            return (SceneType[]) $VALUES.clone();
        }

        static {
            SceneType sceneType = new SceneType("CALLING_PAGE", 0, 0);
            CALLING_PAGE = sceneType;
            SceneType sceneType2 = new SceneType("FEED", 1, 1);
            FEED = sceneType2;
            SceneType sceneType3 = new SceneType("MESSAGE_LIST_PAGE", 2, 2);
            MESSAGE_LIST_PAGE = sceneType3;
            SceneType sceneType4 = new SceneType("USER_PROFILE_PAGE", 3, 3);
            USER_PROFILE_PAGE = sceneType4;
            SceneType sceneType5 = new SceneType("SEARCH_PAGE", 4, 4);
            SEARCH_PAGE = sceneType5;
            SceneType sceneType6 = new SceneType("COMMENT_PAGE", 5, 5);
            COMMENT_PAGE = sceneType6;
            SceneType sceneType7 = new SceneType("CONVERSATION_PAGE", 6, 6);
            CONVERSATION_PAGE = sceneType7;
            SceneType sceneType8 = new SceneType("CAPTURE", 7, 7);
            CAPTURE = sceneType8;
            SceneType[] sceneTypeArr = {sceneType, sceneType2, sceneType3, sceneType4, sceneType5, sceneType6, sceneType7, sceneType8};
            $VALUES = sceneTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
        }

        public static SceneType valueOf(String str) {
            return (SceneType) Enum.valueOf(SceneType.class, str);
        }

        public SceneType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final Class<? extends Activity> LJIIIIZZ() {
        return XrtcNotificationHostActivity.class;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final Class LJIIJ() {
        return CallingNotificationService.class;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final Class<?> LJIIL() {
        return XRtcBackgroundIncomingCallService.class;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJFF() {
        return XrtcAppEnvUtils.LIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final C1824700xTV getCurrentUser() {
        return C1849500y7V.LJ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LIZJ() {
        return IMProxy.get().getShareService().LIZJ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJIIZILJ() {
        return XrSettingsService.LIZ.getValue("key_feed_share_pip", true);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJIJJ() {
        return NetworkUtils.LJFF(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean isBOEEnable() {
        return ((Boolean) XrtcAppEnvUtils.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean isLogin() {
        return AccountProxyService.get().userService().isLogin();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean isTeenModeON() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    public XrtcHostInquireServiceImpl() {
        EventBusWrapper.register(this);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XrtcHostInquireServiceImpl$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJ = new AObjectS173S0100000_36(this, 7);
    }

    public static IXrtcHostInquireService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcHostInquireService.class, false);
        if (serviceFromMap != null) {
            return (IXrtcHostInquireService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LIZLLL() {
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (iNotificationManagerLIZ.LJJJJZ()) {
            return iNotificationManagerLIZ.LJJIIJ();
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJII() {
        IConfigService iConfigServiceConfigService;
        IShortVideoConfig iShortVideoConfigShortVideoConfig;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iConfigServiceConfigService = orNull.configService()) == null || (iShortVideoConfigShortVideoConfig = iConfigServiceConfigService.shortVideoConfig()) == null || !iShortVideoConfigShortVideoConfig.isCallingInFloatWindowEnable()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJIILIIL() {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337218Vj value = C03HC.LIZ().LIZ.getValue();
        if (value != null && value.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final Boolean LJIJJLI() {
        IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) C1837670xoQ.LIZ(IXrtcProxyService.class);
        if (iXrtcProxyService != null) {
            return Boolean.valueOf(iXrtcProxyService.LJJIIJZLJL());
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final String getInnerPushEnterFrom() {
        String innerPushEnterFrom;
        IIMMainProxy proxy = AwemeImManager.instance().getProxy();
        if (proxy == null || (innerPushEnterFrom = proxy.getInnerPushEnterFrom()) == null) {
            return "others";
        }
        return innerPushEnterFrom;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final Uri LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.resource://");
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        sb.append('/');
        sb.append(R.raw.voip_ring);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final boolean LJIILLIIL() {
        try {
            if (!ComplianceServiceProvider.antiAddictionService().LJJJJZI()) {
                if (!ComplianceServiceProvider.antiAddictionService().LJJJJL()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.xrt.hos.xrt2", "isantadd1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJIILJJIL() {
        /*
            r7 = this;
            com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi r0 = com.bytedance.android.xrtc.host.env.XrAppInfoImpl.LJ()
            X.0xAr r1 = r0.LIZ()
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            r5 = 0
            r4 = 1
            if (r6 == 0) goto L27
            com.bytedance.android.xrtc.api.proxy.IXrtcProxyService r0 = com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl.LJJIJ()
            if (r0 == 0) goto L27
            boolean r0 = r0.LIZJ(r6)
            if (r0 != r4) goto L27
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.CALLING_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L26:
            return r2
        L27:
            boolean r0 = r7.LJII()
            if (r0 != 0) goto L38
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.CAPTURE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L38:
            if (r1 == 0) goto L4b
            boolean r0 = r1.LJIIIIZZ(r6)
            if (r0 != r4) goto L4b
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.COMMENT_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L4b:
            com.ss.android.ugc.aweme.service.MainActivityTabService r0 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            boolean r0 = r0.U(r6)
            if (r0 == 0) goto L60
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.MESSAGE_LIST_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L60:
            com.ss.android.ugc.aweme.service.MainActivityTabService r0 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            boolean r0 = r0.isUnderMainTab(r6)
            if (r0 != 0) goto L87
            com.ss.android.ugc.aweme.service.MainActivityTabService r0 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            boolean r0 = r0.LIZIZ(r6)
            if (r0 != 0) goto L87
            if (r1 == 0) goto Lab
        L76:
            boolean r0 = r1.LJII(r6)
            if (r0 != r4) goto L9a
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.USER_PROFILE_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L87:
            if (r1 == 0) goto Lab
            boolean r0 = r1.LJIIIZ(r6)
            if (r0 != r4) goto L76
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.FEED
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L9a:
            boolean r0 = r1.LIZIZ(r6)
            if (r0 != r4) goto Lab
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.SEARCH_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        Lab:
            r3 = 2
            r2 = 0
            if (r6 == 0) goto L26
            java.lang.String r1 = r6.getLocalClassName()
            if (r1 == 0) goto Lc8
            java.lang.String r0 = "im.business.chat.root.ChatRoomActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r3, r2)
            if (r0 != r4) goto Lc8
        Lbd:
            com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$SceneType r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.SceneType.CONVERSATION_PAGE
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        Lc8:
            java.lang.String r1 = r6.getLocalClassName()
            if (r1 == 0) goto L26
            java.lang.String r0 = "im.sdk.redpacket.RedPacketSendActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r3, r2)
            if (r0 != r4) goto L26
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.LJIILJJIL():java.lang.Integer");
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJ(XrEnvChangedCallBack xrEnvChangedCallBack) {
        WeakReference<XrEnvChangedCallBack> weakReference;
        if (xrEnvChangedCallBack == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(xrEnvChangedCallBack);
        }
        this.LIZ = weakReference;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJIL(C1817980xIf c1817980xIf) {
        this.LIZLLL = c1817980xIf;
        MutableLiveData mutableLiveDataLJIJJ = CommonFeedServiceImpl.LJJJ().LJIJJ();
        if (c1817980xIf == null) {
            LJJ(new ALambdaS561S0200000_36((LiveData) mutableLiveDataLJIJJ, (LiveData<C1671020tTd>) this, (XrtcHostInquireServiceImpl) 78));
        } else {
            LJJ(new ALambdaS561S0200000_36((LiveData) mutableLiveDataLJIJJ, (LiveData<C1671020tTd>) this, (XrtcHostInquireServiceImpl) 79));
        }
    }

    public final void LJJ(final Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f.invoke();
        } else {
            ((Handler) this.LIZJ.getValue()).post(new Runnable(f) { // from class: X.0UWJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(f, "function");
                    this.a = f;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    @Subscribe
    public final void onTeenageModeChange(TeenageModeChangeEvent event) {
        XrEnvChangedCallBack xrEnvChangedCallBack;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZIZ != event.getStatus()) {
            this.LIZIZ = event.getStatus();
            WeakReference<XrEnvChangedCallBack> weakReference = this.LIZ;
            if (weakReference != null && (xrEnvChangedCallBack = weakReference.get()) != null) {
                xrEnvChangedCallBack.LIZ(XrEnvChangedCallBack.XrEnvType.TEEN_MODE.getValue(), event.getStatus());
            }
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJI(final Function1<? super C1824700xTV, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AccountProxyService.get().userService().isLogin()) {
            callback.invoke(new C1824700xTV(null, null, null, null, null, 0, 0, 0, null, false, false, false));
            return;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.0xoN
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                Object obj;
                Object obj2;
                User user = null;
                if (message != null) {
                    obj = message.obj;
                } else {
                    obj = null;
                }
                if (obj instanceof Exception) {
                    callback.invoke(null);
                    return;
                }
                if (message != null) {
                    obj2 = message.obj;
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof User) {
                    Function1<C1824700xTV, Unit> function1 = callback;
                    Object obj3 = message.obj;
                    if (obj3 instanceof User) {
                        user = (User) obj3;
                    }
                    function1.invoke(C1849500y7V.LIZJ(user));
                    return;
                }
                callback.invoke(null);
            }
        });
        QmiHandler.setName2(weakHandler, "XrtcUserUtils_queryCurrentUser");
        iAccountUserServiceUserService.queryUser(weakHandler, "XrtcUserUtils_queryCurrentUser");
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService
    public final void LJIJ(String token, String str, final Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        QixiActivityApi.Companion.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(QixiActivityApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        QixiActivityApi qixiActivityApi = (QixiActivityApi) objCreate;
        if (str == null) {
            str = "";
        }
        qixiActivityApi.doAction(token, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS890S0100000_6(callback, (Function2<? super Boolean, ? super String, Unit>) 658), 5), new AConsumerS123S0100000_36((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl$uploadQixiTaskDone$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                callback.invoke(Boolean.FALSE, null);
                return Unit.INSTANCE;
            }
        }, 5));
    }
}
