package com.tt.miniapp.component.livereservation;

import O.O;
import X.C479670Ikk;
import X.C479680Ikl;
import X.C479690Ikm;
import X.C479700Ikn;
import X.C479710Iko;
import X.C479720Ikp;
import X.C479750Iks;
import X.C479790Ikw;
import X.C488690IzI;
import X.C488700IzJ;
import X.C488710IzK;
import X.C488720IzL;
import X.C488730IzM;
import X.C488740IzN;
import X.C488750IzO;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCancelBooking;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsMakeBooking;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRequestBooking;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveReservationCardController {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public String bookingId;
    public C488690IzI bookingModel;
    public String componentId;
    public AtomicBoolean isBookBtnClick;
    public LiveReservationCardView liveReservationCardView;

    public static final class Companion {
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final LiveReservationCardView getLiveReservationCardView() {
        return this.liveReservationCardView;
    }

    public final void showFloatingView() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 521));
    }

    private final void callBackJumpIntoAnchorPage() {
        C488730IzM c488730IzM = new C488730IzM();
        String str = this.componentId;
        if (str == null) {
            str = "";
        }
        c488730IzM.LIZ.put("componentId", str);
        ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(this.liveReservationCardView.getWebviewId(), "onJumpIntoAnchorPage", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new BdpCpApiInvokeParam(c488730IzM.LIZ).toJson().toJson()));
    }

    private final void callBackJumpIntoLiveRoom() {
        C488740IzN c488740IzN = new C488740IzN();
        String str = this.componentId;
        if (str == null) {
            str = "";
        }
        c488740IzN.LIZ.put("componentId", str);
        ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(this.liveReservationCardView.getWebviewId(), "onJumpIntoLiveRoom", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new BdpCpApiInvokeParam(c488740IzN.LIZ).toJson().toJson()));
    }

    public final void callBackJumpIntoReservation() {
        C488750IzO c488750IzO = new C488750IzO();
        String str = this.componentId;
        if (str == null) {
            str = "";
        }
        c488750IzO.LIZ.put("componentId", str);
        ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(this.liveReservationCardView.getWebviewId(), "onJumpIntoReservation", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new BdpCpApiInvokeParam(c488750IzO.LIZ).toJson().toJson()));
    }

    private final void fetchBookingData() {
        if (TextUtils.isEmpty(this.bookingId)) {
            return;
        }
        final MiniAppContext miniAppContext = this.appContext;
        AbsRequestBooking absRequestBooking = new AbsRequestBooking(miniAppContext) { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$fetchBookingData$request$1
            @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRequestBooking
            public long getAidNumParam() throws ReqParamError {
                try {
                    return Long.parseLong(getAidParam());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.LiveReservationCardController$fetchBookingData$request$1", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
                }
            }
        };
        String str = this.bookingId;
        Intrinsics.checkNotNull(str);
        C479680Ikl c479680Ikl = new C479680Ikl(str);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Chain<NetResult<C488700IzJ>> chainRequestGetBooking = absRequestBooking.requestGetBooking(new C479670Ikk(c479680Ikl));
        chainRequestGetBooking.runOnIO();
        Chain<N> map = chainRequestGetBooking.map(new ALambdaS587S0200000_11(atomicBoolean, this, 205));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(atomicBoolean, this, 206);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$fetchBookingData$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void openUserProfileOrLiveRoom() {
        BdpLogger.i("LiveReservationCardController", "openUserProfileOrLiveRoom");
        C488690IzI c488690IzI = this.bookingModel;
        if (c488690IzI != null) {
            Long l = c488690IzI.LJFF;
            if (l != null && l.longValue() == 1) {
                String str = c488690IzI.LIZ;
                if (str != null) {
                    jumpIntoAwemeSchema(str);
                    callBackJumpIntoLiveRoom();
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                callBackOnAwemeLiveBookError("open live room failed, schema is null", 9, "F");
                return;
            }
            String str2 = c488690IzI.LIZIZ;
            if (str2 != null) {
                jumpIntoAwemeSchema(str2);
                callBackJumpIntoAnchorPage();
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            callBackOnAwemeLiveBookError("open user profile failed, schema is null", 8, "F");
        }
    }

    public final void bookLiveOrUnBook() {
        final C488690IzI c488690IzI = this.bookingModel;
        if (c488690IzI != null) {
            Long l = c488690IzI.LJFF;
            if (l != null) {
                if (l.longValue() == 1) {
                    String str = c488690IzI.LIZ;
                    if (str != null) {
                        jumpIntoAwemeSchema(str);
                        callBackJumpIntoLiveRoom();
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    callBackOnAwemeLiveBookError("open live room failed, schema is null", 9, "F");
                    return;
                }
                if (l.longValue() == 2) {
                    return;
                }
                if (l.longValue() == 0) {
                    Long l2 = c488690IzI.LJII;
                    if (l2 != null && l2.longValue() == 1) {
                        unBook(new Function4<Boolean, Integer, String, String, Unit>() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$bookLiveOrUnBook$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str2, String str3) {
                                boolean zBooleanValue = bool.booleanValue();
                                Integer num2 = num;
                                String str4 = str2;
                                String str5 = str3;
                                if (zBooleanValue) {
                                    c488690IzI.LJII = 0L;
                                    this.callBackOnBookingStatusChange(0L);
                                    this.getLiveReservationCardView().onUnBookSucceed(c488690IzI);
                                }
                                this.reportMpLiveReservation(0, zBooleanValue, num2, str4, str5);
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    Long l3 = c488690IzI.LJII;
                    if (l3 == null || l3.longValue() != 0) {
                        return;
                    }
                    book(new Function4<Boolean, Integer, String, String, Unit>() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$bookLiveOrUnBook$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str2, String str3) {
                            boolean zBooleanValue = bool.booleanValue();
                            Integer num2 = num;
                            String str4 = str2;
                            String str5 = str3;
                            if (zBooleanValue) {
                                c488690IzI.LJII = 1L;
                                this.callBackOnBookingStatusChange(1L);
                                this.getLiveReservationCardView().onBookSucceed(c488690IzI);
                                this.showFloatingView();
                            }
                            this.reportMpLiveReservation(1, zBooleanValue, num2, str4, str5);
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbelivable: livingstatus = ");
            sb.append(c488690IzI.LJFF);
            BdpLogger.e("LiveReservationCardController", StringBuilderCache.release(sb));
        }
    }

    public final void setLiveReservationCardView(LiveReservationCardView liveReservationCardView) {
        Intrinsics.checkNotNullParameter(liveReservationCardView, "<set-?>");
        this.liveReservationCardView = liveReservationCardView;
    }

    public final boolean jumpIntoAwemeSchema(String str) {
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            ((RouterService) this.appContext.getService(RouterService.class)).openSchema(new RouterService.OpenSchemaEntity(uri, true, true), null);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.liv434", "juint7awsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveReservationCardController", e);
            return false;
        }
    }

    public final void monitorGetSessionFail(BdpUserInfo bdpUserInfo) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login host success, but get userInfo: ");
        sb.append(bdpUserInfo);
        BdpLogger.e("LiveReservationCardController", StringBuilderCache.release(sb));
        MiniAppContext miniAppContext = this.appContext;
        if (bdpUserInfo.isLogin) {
            i = 1004;
        } else {
            i = 1003;
        }
        AppBrandMonitor.statusRate(miniAppContext, null, null, "mp_user_session_id_error", i, new JSONObject());
    }

    private final void book(final Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4) {
        BdpLogger.i("LiveReservationCardController", "follow");
        HostAppUserInfo hostAppUserInfoFromMainProcess = ((AccountService) this.appContext.getService(AccountService.class)).getHostAppUserInfoFromMainProcess();
        if (hostAppUserInfoFromMainProcess.isLogin()) {
            bookWhenLogin(function4);
            if (TextUtils.isEmpty(hostAppUserInfoFromMainProcess.getSessionId())) {
                monitorGetSessionFail(hostAppUserInfoFromMainProcess);
                return;
            }
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        FragmentActivity currentNotFinishedActivity = this.appContext.getCurrentNotFinishedActivity();
        if (currentNotFinishedActivity == null) {
            objectRef.element = "the current activity does not exist when logging in";
            callBackOnAwemeLiveBookError("the current activity does not exist when logging in", 4, "F");
            function4.invoke(Boolean.FALSE, 4, objectRef.element, "F");
            return;
        }
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(currentNotFinishedActivity, null, new BdpLoginCallback() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController.book.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onSuccess(BdpUserInfo bdpUserInfo) {
                if (bdpUserInfo != null && bdpUserInfo.isLogin) {
                    LiveReservationCardController.this.bookWhenLogin(function4);
                    if (TextUtils.isEmpty(bdpUserInfo.sessionId)) {
                        LiveReservationCardController.this.monitorGetSessionFail(bdpUserInfo);
                        return;
                    }
                    return;
                }
                objectRef.element = "login failed when logging in";
                LiveReservationCardController.this.callBackOnAwemeLiveBookError("login failed when logging in", 5, "F");
                function4.invoke(Boolean.FALSE, 5, objectRef.element, "F");
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onCancel(String str, String str2) {
                objectRef.element = "login canceled when logging in";
                LiveReservationCardController.this.callBackOnAwemeLiveBookError("login canceled when logging in", 97, "U");
                function4.invoke(Boolean.FALSE, 97, objectRef.element, "U");
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onFail(String str, String str2) {
                Ref.ObjectRef<String> objectRef2 = objectRef;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login failed when logging in, code = ");
                sb.append(str);
                sb.append(", msg = ");
                sb.append(str2);
                objectRef2.element = StringBuilderCache.release(sb);
                LiveReservationCardController.this.callBackOnAwemeLiveBookError(objectRef.element, 5, "F");
                function4.invoke(Boolean.FALSE, 5, objectRef.element, "F");
            }
        }, this.appContext.getAppInfo().getAppId());
    }

    private final void monitorGetSessionFail(HostAppUserInfo hostAppUserInfo) {
        BdpUserInfo bdpUserInfo = new BdpUserInfo();
        bdpUserInfo.isLogin = hostAppUserInfo.isLogin();
        bdpUserInfo.sessionId = hostAppUserInfo.getSessionId();
        bdpUserInfo.userId = hostAppUserInfo.getUserId();
        bdpUserInfo.secUID = hostAppUserInfo.getSecUserId();
        monitorGetSessionFail(bdpUserInfo);
    }

    public final void callBackOnBookingStatusChange(long j) {
        String str;
        C488720IzL c488720IzL = new C488720IzL();
        String str2 = this.componentId;
        if (str2 == null) {
            str2 = "";
        }
        c488720IzL.LIZ.put("componentId", str2);
        if (j == 1) {
            str = "success";
        } else {
            str = "cancel";
        }
        c488720IzL.LIZ.put("state", str);
        ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(this.liveReservationCardView.getWebviewId(), "onBookingStateChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new BdpCpApiInvokeParam(c488720IzL.LIZ).toJson().toJson()));
    }

    private final void unBook(final Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4) {
        BdpLogger.i("LiveReservationCardController", "unfollow");
        final String str = this.bookingId;
        if (str == null) {
            BdpLogger.e("LiveReservationCardController", "unbook aweme live failed, bookingId is null");
            callBackOnAwemeLiveBookError("unbook aweme live failed, bookingId is null", 7, "F");
            function4.invoke(Boolean.FALSE, 7, "unbook aweme live failed, bookingId is null", "F");
            return;
        }
        HostAppUserInfo hostAppUserInfoFromMainProcess = ((AccountService) this.appContext.getService(AccountService.class)).getHostAppUserInfoFromMainProcess();
        if (hostAppUserInfoFromMainProcess.isLogin()) {
            unBookWhenLogin(str, function4);
            if (TextUtils.isEmpty(hostAppUserInfoFromMainProcess.getSessionId())) {
                monitorGetSessionFail(hostAppUserInfoFromMainProcess);
                return;
            }
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        FragmentActivity currentNotFinishedActivity = this.appContext.getCurrentNotFinishedActivity();
        if (currentNotFinishedActivity == null) {
            objectRef.element = "the current activity does not exist when logging in";
            callBackOnAwemeLiveBookError("the current activity does not exist when logging in", 4, "F");
            function4.invoke(Boolean.FALSE, 4, objectRef.element, "F");
            return;
        }
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(currentNotFinishedActivity, null, new BdpLoginCallback() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController.unBook.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onSuccess(BdpUserInfo bdpUserInfo) {
                if (bdpUserInfo != null && bdpUserInfo.isLogin) {
                    LiveReservationCardController.this.unBookWhenLogin(str, function4);
                    if (TextUtils.isEmpty(bdpUserInfo.sessionId)) {
                        LiveReservationCardController.this.monitorGetSessionFail(bdpUserInfo);
                        return;
                    }
                    return;
                }
                objectRef.element = "login failed when logging in";
                LiveReservationCardController.this.callBackOnAwemeLiveBookError("login failed when logging in", 5, "F");
                function4.invoke(Boolean.FALSE, 5, objectRef.element, "F");
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onCancel(String str2, String str3) {
                objectRef.element = "login canceled when logging in";
                LiveReservationCardController.this.callBackOnAwemeLiveBookError("login canceled when logging in", 97, "U");
                function4.invoke(Boolean.FALSE, 97, objectRef.element, "U");
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public void onFail(String str2, String str3) {
                Ref.ObjectRef<String> objectRef2 = objectRef;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login failed when logging in, code = ");
                sb.append(str2);
                sb.append(", msg = ");
                sb.append(str3);
                objectRef2.element = StringBuilderCache.release(sb);
                LiveReservationCardController.this.callBackOnAwemeLiveBookError(objectRef.element, 5, "F");
                function4.invoke(Boolean.FALSE, 5, objectRef.element, "F");
            }
        }, this.appContext.getAppInfo().getAppId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bookWhenLogin(Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4) {
        long jLongValue;
        Long l;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (TextUtils.isEmpty(this.bookingId)) {
            objectRef.element = "book aweme live failed, bookingId is null";
            BdpLogger.e("LiveReservationCardController", "book aweme live failed, bookingId is null");
            callBackOnAwemeLiveBookError((String) objectRef.element, 6, "F");
            function4.invoke(Boolean.FALSE, 6, objectRef.element, "F");
            return;
        }
        if (!this.isBookBtnClick.compareAndSet(false, true)) {
            objectRef.element = "user click too frequently";
            BdpLogger.e("LiveReservationCardController", "user click too frequently");
            callBackOnAwemeLiveBookError((String) objectRef.element, 12, "U");
            function4.invoke(Boolean.FALSE, 12, objectRef.element, "U");
            return;
        }
        final MiniAppContext miniAppContext = this.appContext;
        AbsMakeBooking absMakeBooking = new AbsMakeBooking(miniAppContext) { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$bookWhenLogin$request$1
            @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsMakeBooking
            public long getAidNumParam() throws ReqParamError {
                try {
                    return Long.parseLong(getAidParam());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.LiveReservationCardController$bookWhenLogin$request$1", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
                }
            }
        };
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        String str = this.bookingId;
        Intrinsics.checkNotNull(str);
        C488690IzI c488690IzI = this.bookingModel;
        if (c488690IzI != null && (l = c488690IzI.LJIIIIZZ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Chain<NetResult<C479750Iks>> chainRequestMakeBooking = absMakeBooking.requestMakeBooking(new C479710Iko(new C479720Ikp(str, jLongValue)));
        chainRequestMakeBooking.runOnIO();
        Chain<N> map = chainRequestMakeBooking.map(new ALambdaS172S0400000_11(atomicBoolean, (AtomicBoolean) objectRef, (Ref.ObjectRef<String>) this, (LiveReservationCardController) function4, (Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit>) 32));
        final ALambdaS172S0400000_11 aLambdaS172S0400000_11 = new ALambdaS172S0400000_11(atomicBoolean, (AtomicBoolean) objectRef, (Ref.ObjectRef<String>) this, (LiveReservationCardController) function4, (Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit>) 33);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$bookWhenLogin$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS172S0400000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).certain(new ALambdaS998S0100000_11(this, 50)).start();
    }

    public LiveReservationCardController(MiniAppContext appContext, LiveReservationCardView liveReservationCardView) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(liveReservationCardView, "liveReservationCardView");
        this.appContext = appContext;
        this.liveReservationCardView = liveReservationCardView;
        this.isBookBtnClick = new AtomicBoolean(false);
    }

    public final void setBookingId(String str, String bookingId) {
        Intrinsics.checkNotNullParameter(bookingId, "bookingId");
        this.componentId = str;
        if (!Intrinsics.areEqual(this.bookingId, bookingId)) {
            this.bookingId = bookingId;
            fetchBookingData();
        }
    }

    public final void unBookWhenLogin(String str, Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4) {
        long jLongValue;
        Long l;
        if (!this.isBookBtnClick.compareAndSet(false, true)) {
            BdpLogger.e("LiveReservationCardController", "user click too frequently");
            callBackOnAwemeLiveBookError("user click too frequently", 12, "U");
            function4.invoke(Boolean.FALSE, 12, "user click too frequently", "U");
            return;
        }
        final MiniAppContext miniAppContext = this.appContext;
        AbsCancelBooking absCancelBooking = new AbsCancelBooking(miniAppContext) { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$unBookWhenLogin$request$1
            @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCancelBooking
            public long getAidNumParam() throws ReqParamError {
                try {
                    return Long.parseLong(getAidParam());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.LiveReservationCardController$unBookWhenLogin$request$1", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
                }
            }
        };
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C488690IzI c488690IzI = this.bookingModel;
        if (c488690IzI != null && (l = c488690IzI.LJIIIIZZ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Chain<NetResult<C479790Ikw>> chainRequestCancelBooking = absCancelBooking.requestCancelBooking(new C479690Ikm(new C479700Ikn(str, jLongValue)));
        chainRequestCancelBooking.runOnIO();
        Chain<N> map = chainRequestCancelBooking.map(new ALambdaS172S0400000_11(atomicBoolean, (AtomicBoolean) objectRef, (Ref.ObjectRef<String>) this, (LiveReservationCardController) function4, (Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit>) 34));
        final ALambdaS172S0400000_11 aLambdaS172S0400000_11 = new ALambdaS172S0400000_11(atomicBoolean, (AtomicBoolean) objectRef, (Ref.ObjectRef<String>) this, (LiveReservationCardController) function4, (Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit>) 35);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$unBookWhenLogin$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS172S0400000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).certain(new ALambdaS998S0100000_11(this, 51)).start();
    }

    public final void callBackOnAwemeLiveBookError(String errMsg, int i, String errType) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errType, "errType");
        C488710IzK c488710IzK = new C488710IzK();
        String str = this.componentId;
        if (str == null) {
            str = "";
        }
        c488710IzK.LIZ.put("componentId", str);
        c488710IzK.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        c488710IzK.LIZ.put("errorCode", Integer.valueOf(i));
        c488710IzK.LIZ.put("errorType", errType);
        ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(this.liveReservationCardView.getWebviewId(), "onAwemeLiveBookError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new BdpCpApiInvokeParam(c488710IzK.LIZ).toJson().toJson()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errMsg: ");
        sb.append(errMsg);
        sb.append(", errCode: ");
        sb.append(i);
        sb.append(", errType: ");
        sb.append(errType);
        BdpLogger.e("LiveReservationCardController", StringBuilderCache.release(sb));
    }

    public final void reportMpLiveReservation(int i, boolean z, Integer num, String str, String str2) {
        String str3;
        String str4;
        Event.Builder builder = Event.builder("mp_live_reservation", this.appContext, null, null);
        if (i != 0) {
            if (i != 1) {
                str3 = "unbelivable";
            } else {
                str3 = "book";
            }
        } else {
            str3 = "unbook";
        }
        builder.kv("operation_type", str3);
        if (z) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        builder.kv("result_type", str4);
        builder.kv("errorCode", num);
        builder.kv("errorMsg", str);
        builder.kv("errorType", str2);
        builder.flush();
    }
}
