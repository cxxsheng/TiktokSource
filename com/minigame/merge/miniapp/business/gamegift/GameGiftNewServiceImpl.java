package com.minigame.merge.miniapp.business.gamegift;

import X.C0J5K;
import X.C0JJ3;
import X.C0JRY;
import X.C1365340lWb;
import X.C1365390lWg;
import X.C1C1N;
import X.C1C1R;
import X.C1C1S;
import X.C1C1T;
import X.C1C1Z;
import X.C2227781C1d;
import X.C472780IZd;
import X.C473260IaP;
import X.C476550Ifi;
import X.C476560Ifj;
import X.C477910Ihu;
import X.C477920Ihv;
import X.C477940Ihx;
import X.C482310Ip0;
import X.C483820IrR;
import X.C484670Iso;
import X.C784880Ujr;
import X.C784890Ujs;
import X.C784900Ujt;
import X.CountDownTimerC1370640lf9;
import X.InterfaceC487070Iwg;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.business.gamegift.FloatBallShowHelper;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GameGiftNewServiceImpl extends GameGiftService {
    public String TAG;
    public final String a;
    public volatile CountDownTimer activityDurationTimer;
    public volatile boolean b;
    public volatile FloatBallShowingState c;
    public volatile boolean cachePullGame;
    public final C484670Iso context;
    public volatile C1C1R couponInfo;
    public long currentTimeStamp;
    public volatile boolean d;
    public String e;
    public String f;
    public volatile C1C1R floatActivityInfo;
    public volatile FloatBallIconState floatBallIconStatus;
    public volatile C1C1T floatGameGiftInfo;
    public String g;
    public String h;
    public boolean i;
    public volatile boolean isActivityOutOfDuration;
    public volatile boolean isActivityShowed;
    public volatile boolean isCouponShowed;
    public volatile boolean isGameGiftShowed;
    public FloatBallShowHelper j;
    public volatile CountDownTimer joinActivityTimer;
    public volatile boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f8294m;
    public C784900Ujt mFloatBallConfig;
    public FrameLayout mRootView;
    public volatile CountDownTimerC1370640lf9 n;
    public volatile GameGiftNewServiceImpl$createActivityOperatorDownTimer$1 o;
    public final int p;
    public final int q;
    public final Lazy r;
    public volatile CountDownTimer waitCPTimer;
    public volatile boolean waitCPTimerDone;

    /* loaded from: classes24.dex */
    public enum FloatBallIconState {
        Hide,
        Icon,
        IconLittle
    }

    /* loaded from: classes24.dex */
    public enum FloatBallShowingState {
        Hide,
        Activity,
        Coupon,
        GameGift
    }

    public final FloatBallShowHelper getMHelper() {
        return this.j;
    }

    public final Function1<FloatBallEvent, Unit> onFloatBallCallBack() {
        return new ALambdaS913S0100000_29(this, 58);
    }

    public final C1C1N getMLoginListener() {
        return (C1C1N) this.r.getValue();
    }

    public final void operatorTimerCancel() {
        GameGiftNewServiceImpl$createActivityOperatorDownTimer$1 gameGiftNewServiceImpl$createActivityOperatorDownTimer$1 = this.o;
        if (gameGiftNewServiceImpl$createActivityOperatorDownTimer$1 != null) {
            gameGiftNewServiceImpl$createActivityOperatorDownTimer$1.cancel();
        }
        this.o = null;
    }

    public final void LIZIZ() {
        new C476550Ifi(getAppContext()).LIZ(new C476560Ifj(String.valueOf(this.q)), new RequestCallback<C2227781C1d>() { // from class: X.1C1U
            /* JADX WARN: Removed duplicated region for block: B:24:0x00b7  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00e9 A[PHI: r12 r14
              0x00e9: PHI (r12v2 long) = (r12v1 long), (r12v9 long) binds: [B:38:0x00e6, B:23:0x00b5] A[DONT_GENERATE, DONT_INLINE]
              0x00e9: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v8 java.lang.String) binds: [B:38:0x00e6, B:23:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ed A[PHI: r12 r14 r15
              0x00ed: PHI (r12v3 long) = (r12v2 long), (r12v8 long) binds: [B:41:0x00ea, B:26:0x00bb] A[DONT_GENERATE, DONT_INLINE]
              0x00ed: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v7 java.lang.String) binds: [B:41:0x00ea, B:26:0x00bb] A[DONT_GENERATE, DONT_INLINE]
              0x00ed: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v6 java.lang.String) binds: [B:41:0x00ea, B:26:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f1 A[PHI: r5 r12 r14 r15
              0x00f1: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:44:0x00ee, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]
              0x00f1: PHI (r12v4 long) = (r12v3 long), (r12v7 long) binds: [B:44:0x00ee, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]
              0x00f1: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v6 java.lang.String) binds: [B:44:0x00ee, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]
              0x00f1: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v5 java.lang.String) binds: [B:44:0x00ee, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(com.bytedance.bdp.appbase.netapi.base.NetResult<X.C2227781C1d> r20) {
                /*
                    Method dump skipped, instructions count: 247
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1C1U.onResult(com.bytedance.bdp.appbase.netapi.base.NetResult):void");
            }
        });
    }

    public final void onIconClicked() {
        ((UserInfoManager) this.context.getService(UserInfoManager.class)).fetchHostClientUserInfo(new InterfaceC487070Iwg() { // from class: com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl.onIconClicked.1
            @Override // X.InterfaceC487070Iwg
            public final void onFetched(C0JJ3 userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                if (userInfo.LJFF && !TextUtils.isEmpty(userInfo.LJI)) {
                    GameGiftNewServiceImpl.this.openActivityAndGameGift();
                } else {
                    if (GameGiftNewServiceImpl.this.context.getCurrentActivity() == null) {
                        return;
                    }
                    BdpPool.runOnAsyncIfMain(new ALambdaS878S0100000_47(GameGiftNewServiceImpl.this, 132));
                }
            }
        });
    }

    public final void dealActivityShowFirst() {
        C1C1R c1c1r;
        if (this.floatActivityInfo != null || ((c1c1r = this.floatActivityInfo) != null && c1c1r.LJFF > 10)) {
            showFloatBallView(FloatBallShowingState.Activity);
            return;
        }
        BdpLogger.d(this.TAG, "floatActivityInfo is null or effective end duration is less than 10s");
        if (!getActivityJoinFromLocal()) {
            BdpPool.getIOExecutor();
            LIZIZ();
        }
    }

    public final void dealCloseCouponStatus() {
        if (this.cachePullGame) {
            this.i = true;
            BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 129));
        } else if (this.floatActivityInfo != null && !this.isActivityOutOfDuration) {
            showFloatBallView(FloatBallShowingState.Activity);
        } else {
            showFloatBallView(FloatBallShowingState.Hide);
        }
    }

    public final void dealFirstGameGiftResp() {
        if (!this.i) {
            return;
        }
        BdpLogger.d(this.TAG, "dealFirstGameGiftResp");
        this.i = true;
        if (this.floatActivityInfo != null && !this.isActivityOutOfDuration) {
            showFloatBallView(FloatBallShowingState.Activity);
        }
    }

    public final boolean getActivityJoinFromLocal() {
        String strLIZJ = LIZJ();
        if (strLIZJ.length() == 0) {
            BdpLogger.d(this.TAG, "getActivityJoinFromLocal return false, for key user id or date is null");
            return false;
        }
        boolean z = C0JRY.LIZIZ(this.context.a, this.a).getBoolean(strLIZJ, false);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getActivityJoinFromLocal return ");
        sb.append(z);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        return z;
    }

    public final void unRegisterCouponLynx() {
        if (this.f8294m) {
            BdpLogger.d(this.TAG, "unRegisterCouponLynx hg_lynx_close_coupon_icon ");
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", false, new BdpAwemeService.JsEventCallback() { // from class: X.0lxh
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                    String str2 = this.LIZ.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unRegisterCouponLynx eventName=");
                    sb.append(str);
                    sb.append(" data=");
                    sb.append(jSONObject);
                    BdpLogger.d(str2, StringBuilderCache.release(sb));
                }
            });
            this.f8294m = false;
        }
    }

    public final void unRegisterLynxEvent() {
        if (!this.l) {
            return;
        }
        this.l = false;
        BdpLogger.d(this.TAG, "unRegisterJsEventSubscriber hg_lynx_get_gift_deadline ");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_get_gift_deadline", false, new BdpAwemeService.JsEventCallback() { // from class: X.1C1Q
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                String str2 = this.LIZ.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unRegisterJsEventSubscriber ");
                sb.append(str);
                sb.append(" success ");
                BdpLogger.d(str2, StringBuilderCache.release(sb));
            }
        });
    }

    public final String LIZJ() {
        String strRelease;
        C0JJ3 hostClientUserInfo = ((UserInfoManager) this.context.getService(UserInfoManager.class)).getHostClientUserInfo();
        if (hostClientUserInfo.LJI != null) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(1);
            int i2 = calendar.get(2) + 1;
            int i3 = calendar.get(5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hostClientUserInfo.LJI);
            sb.append('_');
            sb.append(i);
            sb.append('/');
            sb.append(i2);
            sb.append('/');
            sb.append(i3);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        String str = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSPUserAndDateKey return ");
        sb2.append(strRelease);
        BdpLogger.d(str, StringBuilderCache.release(sb2));
        return strRelease;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lf9] */
    public final void createGameGiftRequestTimer() {
        final Object objValueOf;
        C784890Ujs c784890UjsLIZIZ;
        C784880Ujr c784880UjrLIZIZ;
        C784900Ujt c784900Ujt = this.mFloatBallConfig;
        if (c784900Ujt == null || (c784890UjsLIZIZ = c784900Ujt.LIZIZ()) == null || (c784880UjrLIZIZ = c784890UjsLIZIZ.LIZIZ()) == null || (objValueOf = Long.valueOf(c784880UjrLIZIZ.LIZJ() * 1000)) == null) {
            objValueOf = "20*1000";
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createGameGiftRequestTimer perTimeConfig ");
        sb.append(objValueOf);
        sb.append(" ... ");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        this.n = new CountDownTimer(objValueOf, this) { // from class: X.0lf9
            public final /* synthetic */ Object LIZ;
            public final /* synthetic */ GameGiftNewServiceImpl LIZIZ;
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    BdpLogger.d(this.LIZIZ.TAG, "requestGamGiftTimer onFinish ... ");
                    cancel();
                    this.LIZIZ.unRegisterLynxEvent();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                String str2 = this.LIZIZ.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestGamGiftTimer onTick, countDownInterval ");
                sb2.append(this.LIZ);
                sb2.append(", millisUntilFinished ");
                sb2.append(j);
                BdpLogger.d(str2, StringBuilderCache.release(sb2));
                BdpPool.getIOExecutor();
                GameGiftNewServiceImpl gameGiftNewServiceImpl = this.LIZIZ;
                long jCurrentTimeMillis = (System.currentTimeMillis() - gameGiftNewServiceImpl.currentTimeStamp) / 1000;
                String str3 = gameGiftNewServiceImpl.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestGamGiftTimer time: ");
                sb3.append(jCurrentTimeMillis);
                BdpLogger.d(str3, StringBuilderCache.release(sb3));
                gameGiftNewServiceImpl.pullRecommendRequest(jCurrentTimeMillis);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(Long.MAX_VALUE, ((Long) objValueOf).longValue());
                this.LIZ = objValueOf;
                this.LIZIZ = this;
                Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Long");
            }
        };
        CountDownTimerC1370640lf9 countDownTimerC1370640lf9 = this.n;
        if (countDownTimerC1370640lf9 != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC1370640lf9);
            countDownTimerC1370640lf9.start();
        }
    }

    public final void gameGiftShowOver() {
        FloatBallShowingState floatBallShowingState;
        BdpLogger.d(this.TAG, "GameGift show  over,,");
        CountDownTimerC1370640lf9 countDownTimerC1370640lf9 = this.n;
        if (countDownTimerC1370640lf9 != null) {
            countDownTimerC1370640lf9.cancel();
        }
        this.n = null;
        unRegisterLynxEvent();
        if (this.floatActivityInfo != null && !this.isActivityOutOfDuration) {
            BdpLogger.d(this.TAG, "GameGift show  over,,show floatActivityInfo");
            floatBallShowingState = FloatBallShowingState.Activity;
        } else {
            BdpLogger.d(this.TAG, "GameGift show time over, no floatActivityInfo or is out duration");
            floatBallShowingState = FloatBallShowingState.Hide;
        }
        showFloatBallView(floatBallShowingState);
    }

    public final void hideActivityAndShowOther() {
        if (this.isActivityOutOfDuration) {
            if (this.c == FloatBallShowingState.Activity) {
                showFloatBallView(FloatBallShowingState.Hide);
                if (getActivityJoinFromLocal()) {
                    BdpLogger.d(this.TAG, "getActivityJoinFromLocal is true, hideActivityAndShowOther return");
                    return;
                } else {
                    if (!this.isCouponShowed) {
                        BdpPool.getIOExecutor();
                        LIZIZ();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (getActivityJoinFromLocal()) {
            BdpLogger.d(this.TAG, "getActivityJoinFromLocal is true, hideActivityAndShowOther return");
        } else {
            BdpPool.getIOExecutor();
            LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl$createActivityOperatorDownTimer$1] */
    public final void operatorTimerStart() {
        int iLIZJ;
        operatorTimerCancel();
        C784900Ujt c784900Ujt = this.mFloatBallConfig;
        if (c784900Ujt != null) {
            iLIZJ = c784900Ujt.LIZJ();
        } else {
            iLIZJ = 900;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createActivityOperatorDownTimer totalTime ");
        sb.append(iLIZJ);
        sb.append("*1000 ... ");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        final long j = iLIZJ * 1000;
        this.o = new CountDownTimer(j, j) { // from class: com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl$createActivityOperatorDownTimer$1
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    BdpLogger.d(this.LIZ.TAG, "operatorTimer onFinish ... ");
                    cancel();
                    BdpPool.runOnMain(new ALambdaS860S0100000_29(this.LIZ, 93));
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        GameGiftNewServiceImpl$createActivityOperatorDownTimer$1 gameGiftNewServiceImpl$createActivityOperatorDownTimer$1 = this.o;
        if (gameGiftNewServiceImpl$createActivityOperatorDownTimer$1 != null) {
            CallbackContextCarrier.captureAndSet(gameGiftNewServiceImpl$createActivityOperatorDownTimer$1);
            gameGiftNewServiceImpl$createActivityOperatorDownTimer$1.start();
        }
    }

    public final void dealCouponLynxSchema() {
        String location;
        String scene;
        C1C1R c1c1r = this.couponInfo;
        if (c1c1r != null) {
            Uri.Builder builderBuildUpon = Uri.parse(c1c1r.LJIIJ).buildUpon();
            String appId = getAppContext().getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("mp_id", appId).appendQueryParameter("mp_name", getAppContext().getAppInfo().getAppName());
            String appId2 = getAppContext().getAppInfo().getAppId();
            if (appId2 == null) {
                appId2 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("session", C483820IrR.LIZJ(appId2));
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (location = schemeInfo.getLocation()) == null) {
                location = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("location", location);
            SchemaInfo schemeInfo2 = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (scene = schemeInfo2.getScene()) != null) {
                str = scene;
            }
            c1c1r.LJIIJ = builderAppendQueryParameter3.appendQueryParameter(Scene.SCENE_SERVICE, str).appendQueryParameter("room_id", this.e).appendQueryParameter("anchor_id", this.f).appendQueryParameter("group_id", this.h).appendQueryParameter("author_id", this.g).appendQueryParameter(Constants.EXTRA_KEY_APP_VERSION, HostAppInfoUtil.getHostInfo().getVersionCode()).build().toString();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService
    public void noticeToOpenGiftPanel() throws JSONException {
        long jValueOf;
        BdpLogger.d(this.TAG, "noticeToOpenGiftPanel ");
        this.l = true;
        BdpLogger.d(this.TAG, "registerJsEventSubscriber hg_lynx_get_gift_deadline ");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_get_gift_deadline", true, new BdpAwemeService.JsEventCallback() { // from class: X.0lxf
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) throws JSONException {
                Object objValueOf;
                String str2 = this.LIZ.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerJsEventSubscriber eventName=");
                sb.append(str);
                sb.append(" data=");
                sb.append(jSONObject);
                BdpLogger.d(str2, StringBuilderCache.release(sb));
                try {
                    FloatBallShowHelper mHelper = this.LIZ.getMHelper();
                    if (mHelper != null) {
                        objValueOf = Long.valueOf(mHelper.getFloatView().getCountDownTime() / 1000);
                    } else {
                        objValueOf = "0";
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("deadline", objValueOf);
                    ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).sendPageEventInMainProcess("hg_lynx_send_gift_deadline", jSONObject2);
                    String str3 = this.LIZ.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("EventCenter.enqueueEvent hg_lynx_send_gift_deadline param: ");
                    sb2.append(jSONObject2);
                    BdpLogger.i(str3, StringBuilderCache.release(sb2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$registerLynxEvent$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    String str4 = this.LIZ.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("hg_lynx_send_gift_deadline failed ");
                    sb3.append(e);
                    BdpLogger.e(str4, StringBuilderCache.release(sb3));
                }
            }
        });
        this.d = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "buyGift");
        jSONObject.put("type", "icon");
        ((JsRuntimeService) this.context.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onPressed", new BdpCpApiInvokeParam(new SandboxJsonObject(jSONObject))).build());
        C1C1T c1c1t = this.floatGameGiftInfo;
        if (c1c1t != null) {
            FloatBallShowHelper floatBallShowHelper = this.j;
            if (floatBallShowHelper == null || (jValueOf = Long.valueOf(floatBallShowHelper.getFloatView().getCountDownTime() / 1000)) == null) {
                jValueOf = 0L;
            }
            c1c1t.LIZJ = jValueOf;
        }
    }

    public final void openActivityAndGameGift() {
        int i = C1365390lWg.LIZ[this.c.ordinal()];
        String str = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    BdpLogger.d(this.TAG, "open GameGift");
                    noticeToOpenGiftPanel();
                    LIZ(FloatBallShowingState.GameGift, "click");
                    return;
                }
                return;
            }
            BdpLogger.d(this.TAG, "open Coupon");
            if (!this.f8294m) {
                BdpLogger.d(this.TAG, "registerCouponLynx hg_lynx_close_coupon_icon ");
                ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", true, new BdpAwemeService.JsEventCallback() { // from class: X.0lxg
                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                    public final void onReceiveJsEvent(String str2, JSONObject jSONObject) {
                        String str3 = this.LIZ.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerJsEventSubscriber eventName=");
                        sb.append(str2);
                        sb.append(" data=");
                        sb.append(jSONObject);
                        BdpLogger.d(str3, StringBuilderCache.release(sb));
                        this.LIZ.showFloatBallView(GameGiftNewServiceImpl.FloatBallShowingState.Hide);
                        this.LIZ.dealCloseCouponStatus();
                        this.LIZ.unRegisterCouponLynx();
                    }
                });
                this.f8294m = true;
            }
            RouterService routerService = (RouterService) this.context.getService(RouterService.class);
            C1C1R c1c1r = this.couponInfo;
            if (c1c1r != null) {
                str = c1c1r.LJIIJ;
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(couponInfo?.activitySchemaUrl)");
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, false, false, false, true, false, LivePhotoEditExperiments.DEFAULT), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0JHg
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                    BdpLogger.d(this.LIZ.TAG, "open Coupon onSuccess");
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    BdpLogger.d(this.LIZ.TAG, "open Coupon onCommonError");
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    String str2 = this.LIZ.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open Coupon onBusinessError ");
                    sb.append(failType);
                    BdpLogger.d(str2, StringBuilderCache.release(sb));
                }
            });
            LIZ(FloatBallShowingState.Coupon, "click");
            return;
        }
        BdpLogger.d(this.TAG, "open Activity");
        String strLIZJ = LIZJ();
        if (strLIZJ.length() == 0) {
            BdpLogger.d(this.TAG, "saveActivityJoinToLocal failed, for key user id or date is null");
        } else {
            C0JRY.LIZIZ(this.context.a, this.a).edit().putBoolean(strLIZJ, true).apply();
        }
        CountDownTimerC1370640lf9 countDownTimerC1370640lf9 = this.n;
        if (countDownTimerC1370640lf9 != null) {
            countDownTimerC1370640lf9.cancel();
        }
        this.n = null;
        CountDownTimer countDownTimer = this.joinActivityTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.joinActivityTimer = null;
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 372));
        LIZ(FloatBallShowingState.Activity, "click");
    }

    public final void dealGameGiftShow() throws JSONException {
        long j;
        Long lValueOf;
        Long l;
        C1C1T c1c1t;
        Long l2;
        Long l3;
        String str;
        String str2;
        Long l4;
        C1C1T c1c1t2 = this.floatGameGiftInfo;
        if (c1c1t2 != null) {
            j = c1c1t2.LJFF;
        } else {
            j = 0;
        }
        String str3 = null;
        if (j > 0 && (c1c1t = this.floatGameGiftInfo) != null && (l2 = c1c1t.LIZJ) != null && l2.longValue() > 0) {
            String str4 = this.TAG;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRecommendRequest ");
            C1C1T c1c1t3 = this.floatGameGiftInfo;
            Intrinsics.checkNotNull(c1c1t3);
            sb.append(c1c1t3.LJFF);
            sb.append(" > 0, ");
            C1C1T c1c1t4 = this.floatGameGiftInfo;
            if (c1c1t4 != null) {
                l3 = c1c1t4.LIZJ;
            } else {
                l3 = null;
            }
            sb.append(l3);
            sb.append(">0, continue");
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d(str4, objArr);
            if (!this.k) {
                this.k = true;
                try {
                    BdpLogger.d(this.TAG, "add gift type info before:", String.valueOf(this.context.e.getSchemeInfo()));
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(Uri.parse(String.valueOf(this.context.e.getSchemeInfo())));
                    C1C1T c1c1t5 = this.floatGameGiftInfo;
                    if (c1c1t5 == null || (str = c1c1t5.LIZIZ) == null) {
                        str = "2";
                    }
                    builder.bdpLogField("mg_gift_type", str);
                    C1C1T c1c1t6 = this.floatGameGiftInfo;
                    if (c1c1t6 == null || (str2 = c1c1t6.LIZ) == null) {
                        str2 = "";
                    }
                    builder.bdpLogField("mg_gift_id", str2);
                    C1C1T c1c1t7 = this.floatGameGiftInfo;
                    if (c1c1t7 != null) {
                        l4 = c1c1t7.LJ;
                    } else {
                        l4 = null;
                    }
                    builder.bdpLogField("mg_gift_price", String.valueOf(l4));
                    C1C1T c1c1t8 = this.floatGameGiftInfo;
                    if (c1c1t8 != null) {
                        str3 = c1c1t8.LJIIJJI;
                    }
                    builder.bdpLogField("mg_strategy_id", String.valueOf(str3));
                    this.context.e.setSchemeInfo(builder.build());
                    BdpLogger.d(this.TAG, "add gift type info after:", String.valueOf(this.context.e.getSchemeInfo()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.gam32", "sagagiifoe", "java/lang/Exception", ProfileManager.VERSION);
                    String str5 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveGameGiftInfoForEvent fail ");
                    sb2.append(e);
                    BdpLogger.d(str5, StringBuilderCache.release(sb2));
                }
            }
            if (this.waitCPTimerDone) {
                BdpLogger.d(this.TAG, "waitCPTimerDone and hide status, deal GameGift show");
                FloatBallShowingState floatBallShowingState = this.c;
                FloatBallShowingState floatBallShowingState2 = FloatBallShowingState.GameGift;
                if (floatBallShowingState != floatBallShowingState2) {
                    BdpLogger.d(this.TAG, "floatBall showing status is not game gift");
                    showFloatBallView(floatBallShowingState2);
                    return;
                }
                return;
            }
            return;
        }
        String str6 = this.TAG;
        Object[] objArr2 = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getRecommendRequest ");
        C1C1T c1c1t9 = this.floatGameGiftInfo;
        if (c1c1t9 != null) {
            lValueOf = Long.valueOf(c1c1t9.LJFF);
        } else {
            lValueOf = null;
        }
        sb3.append(lValueOf);
        sb3.append(" <= 0 or ");
        C1C1T c1c1t10 = this.floatGameGiftInfo;
        if (c1c1t10 != null) {
            l = c1c1t10.LIZJ;
        } else {
            l = null;
        }
        Intrinsics.checkNotNull(l);
        sb3.append(l.longValue());
        sb3.append("<= 0, cancel countDownTimer");
        objArr2[0] = StringBuilderCache.release(sb3);
        BdpLogger.d(str6, objArr2);
        if (this.d) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("availableStock", false);
                ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).sendPageEventInMainProcess("hl_game_gift_info_event", jSONObject);
                String str7 = this.TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("EventCenter.enqueueEvent hl_game_gift_info_event param: ");
                sb4.append(jSONObject);
                BdpLogger.i(str7, StringBuilderCache.release(sb4));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.gam26.gam32", "notlynoavalef", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, e2);
            }
        }
        CountDownTimerC1370640lf9 countDownTimerC1370640lf9 = this.n;
        if (countDownTimerC1370640lf9 != null) {
            countDownTimerC1370640lf9.cancel();
        }
        this.n = null;
    }

    public final void setMHelper(FloatBallShowHelper floatBallShowHelper) {
        this.j = floatBallShowHelper;
    }

    public final void changeIconStatus(FloatBallIconState floatBallIconState) {
        this.floatBallIconStatus = floatBallIconState;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("floatBallIconStatus is ");
        sb.append(this.floatBallIconStatus);
        BdpLogger.d(str, StringBuilderCache.release(sb));
    }

    public final void changeShowingStatus(FloatBallShowingState floatBallShowingState) {
        this.c = floatBallShowingState;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("floatBallShowingStatus is ");
        sb.append(this.c);
        BdpLogger.d(str, StringBuilderCache.release(sb));
    }

    public final void createActivityDurationDownTimer(final long j) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createActivityDurationDownTimer totalTime ");
        sb.append(j);
        sb.append(" ... ");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        this.activityDurationTimer = new CountDownTimer(j, this) { // from class: X.0lWi
            public final /* synthetic */ GameGiftNewServiceImpl LIZ;
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
            }

            public final void LIZ() {
                BdpLogger.d(this.LIZ.TAG, "activityDurationTimer onFinish ... ");
                cancel();
                this.LIZ.isActivityOutOfDuration = true;
                CountDownTimer countDownTimer = this.LIZ.joinActivityTimer;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                this.LIZ.joinActivityTimer = null;
                this.LIZ.hideActivityAndShowOther();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(j, j);
                this.LIZ = this;
            }
        };
    }

    public final void createActivityJoinDownTimer(final long j) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createActivityJoinDownTimer totalTime ");
        sb.append(j);
        sb.append(" ... ");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        this.joinActivityTimer = new CountDownTimer(j, this) { // from class: X.0lWj
            public final /* synthetic */ GameGiftNewServiceImpl LIZ;
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    BdpLogger.d(this.LIZ.TAG, "joinActivityTimer onFinish ... ");
                    cancel();
                    this.LIZ.hideActivityAndShowOther();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                String str2 = this.LIZ.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("joinActivityTimer onTick ");
                sb2.append(j2);
                sb2.append(" ... ");
                BdpLogger.d(str2, StringBuilderCache.release(sb2));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(j, j);
                this.LIZ = this;
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService
    public void initRoot(C0J5K c0j5k) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mg_floatball_base_config");
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("androidEnabled", false)) {
            BdpLogger.d(this.TAG, "initFloatBall, use lynx float ball");
        } else {
            BdpLogger.d(this.TAG, "initRoot...");
            this.mRootView = c0j5k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameGiftNewServiceImpl(C484670Iso context) {
        C784900Ujt c784900UjtFromJson;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "GameGiftNewServiceImpl";
        this.a = "mgl_user_join_activity_date";
        this.c = FloatBallShowingState.Hide;
        this.floatBallIconStatus = FloatBallIconState.Hide;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.p = 1;
        this.q = 2;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MG_GAME_FLOAT_BALL_CONFIG.toString());
        this.mFloatBallConfig = (jSONObjectLIZIZ == null || (c784900UjtFromJson = fromJson(jSONObjectLIZIZ)) == null) ? new C784900Ujt(false, 3, 3, 900, new C784890Ujs(new C784880Ujr(1, 20, 900), new C784880Ujr(1, 20, 900))) : c784900UjtFromJson;
        this.currentTimeStamp = System.currentTimeMillis();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 131));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService
    public void closeGiftPanel(boolean z) {
        Long lValueOf;
        C1C1T c1c1t;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeGiftPanel ");
        sb.append(z);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        this.d = false;
        if (z || (c1c1t = this.floatGameGiftInfo) == null || c1c1t.LJFF <= 0) {
            String str2 = this.TAG;
            Object[] objArr = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("closeGiftPanel, noStock ");
            sb2.append(z);
            sb2.append(" or availableGiftCount ");
            C1C1T c1c1t2 = this.floatGameGiftInfo;
            if (c1c1t2 != null) {
                lValueOf = Long.valueOf(c1c1t2.LJFF);
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(" <= 0, hide the icon and countDownTimer cancel... ");
            objArr[0] = StringBuilderCache.release(sb2);
            BdpLogger.d(str2, objArr);
            gameGiftShowOver();
        }
    }

    public final C784900Ujt fromJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C784900Ujt.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n            Gson().fro…ig::class.java)\n        }");
            return (C784900Ujt) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.gam32", "fj", "java/lang/Exception", ProfileManager.VERSION);
            return new C784900Ujt(false, 3, 3, 900, new C784890Ujs(new C784880Ujr(1, 20, 900), new C784880Ujr(1, 20, 900)));
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1C1V] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Ihw, X.0Ihx, com.bytedance.bdp.appbase.netapi.base.AbsNetRequester] */
    public final void pullRecommendRequest(long j) {
        final BdpAppContext appContext = getAppContext();
        final ?? r5 = new C477940Ihx(appContext) { // from class: X.0Ihw
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getHostSessionParam() {
                String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                if (str != null && str.length() > 0) {
                    return str;
                }
                return "";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        };
        String appId = this.context.e.getAppId();
        if (appId == null) {
            appId = "";
        }
        final C477910Ihu c477910Ihu = new C477910Ihu(new C477920Ihv(j, appId));
        final ?? r3 = new RequestCallback<C1C1Z>() { // from class: X.1C1V
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C1C1Z> result) throws JSONException {
                long jLongValue;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                Intrinsics.checkNotNullParameter(result, "result");
                String str6 = this.LIZ.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pullRecommendRequest result, result.errInfo.errCode: ");
                sb.append(result.errInfo.errCode);
                sb.append(' ');
                BdpLogger.d(str6, StringBuilderCache.release(sb));
                if (result.errInfo.errCode != 0) {
                    BdpLogger.d(this.LIZ.TAG, "result.errInfo.errCode is not 0, return");
                    this.LIZ.dealFirstGameGiftResp();
                    return;
                }
                C1C1Z c1c1z = result.data;
                if (c1c1z == null) {
                    BdpLogger.d(this.LIZ.TAG, "pullRecommendRequest data is null ");
                    this.LIZ.dealFirstGameGiftResp();
                    return;
                }
                BdpLogger.d(this.LIZ.TAG, "pullRecommendRequest data : ", c1c1z.toString());
                C2227771C1c c2227771C1c = c1c1z.LIZ;
                if (c2227771C1c == null) {
                    BdpLogger.d(this.LIZ.TAG, "pullRecommendRequest gift is null, continue countDownTimer");
                    this.LIZ.dealFirstGameGiftResp();
                    return;
                }
                GameGiftNewServiceImpl gameGiftNewServiceImpl = this.LIZ;
                String str7 = c2227771C1c.LIZJ;
                String str8 = c2227771C1c.LIZ;
                Long l = c1c1z.LIZIZ;
                Long l2 = c1c1z.LJ;
                Long l3 = c2227771C1c.LIZLLL;
                Long l4 = c1c1z.LIZLLL;
                if (l4 != null) {
                    jLongValue = l4.longValue();
                } else {
                    jLongValue = 0;
                }
                C2227761C1b c2227761C1b = c1c1z.LJFF;
                if (c2227761C1b != null) {
                    str = c2227761C1b.LIZ;
                    str2 = c2227761C1b.LIZIZ;
                    str3 = c2227761C1b.LIZJ;
                    str4 = c2227761C1b.LIZLLL;
                    str5 = c2227761C1b.LJ;
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                gameGiftNewServiceImpl.floatGameGiftInfo = new C1C1T(str7, str8, l, l2, l3, jLongValue, str, str2, str3, str4, str5, String.valueOf(c1c1z.LIZJ));
                this.LIZ.dealGameGiftShow();
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("PullRecommendGift");
        r5.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Iht
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C1C1Z> netResult;
                String gameHostUrl;
                HashMap map;
                try {
                    gameHostUrl = r5.getGameHostUrl("PullRecommendGift");
                    try {
                        r5.stageStartUp(reqInfoCollect, gameHostUrl, "/mgplatform/api/gift/pull_recommend_gift");
                        if (c477910Ihu.LIZ.LIZIZ.length() == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("postJson->");
                            sb.append("appid is empty!");
                            String strRelease = StringBuilderCache.release(sb);
                            if (strRelease != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("API : PullRecommendGift request param ");
                                sb2.append(strRelease);
                                throw new ReqParamError(StringBuilderCache.release(sb2));
                            }
                        }
                        map = new HashMap();
                        map.put("aid", r5.getAidParam());
                        map.put("device_id", r5.getDeviceIdParam());
                        r5.getClass();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.bd.net18.apt.min60.se.AbsGameGiftNewRequester$requestPullRecommendGift$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            netResult = new NetResult<>(null, null, new HashMap(), r5.createErrorInfo(null, null, null, th));
                            r5.stageFinish(reqInfoCollect, netResult, "micro_game");
                            r3.onResult(netResult);
                        } catch (Throwable th2) {
                            C477940Ihx c477940Ihx = r5;
                            ReqInfoCollect reqInfoCollect2 = reqInfoCollect;
                            Intrinsics.checkNotNull(null);
                            c477940Ihx.stageFinish(reqInfoCollect2, null, "micro_game");
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                if ("Android".length() == 0) {
                    throw new ReqParamError("device_platform is empty!");
                }
                map.put("device_platform", "Android");
                map.put("x-tma-host-sessionid", r5.getHostSessionParam());
                map.put("os", r5.getOSTypeParam());
                map.put(Constants.EXTRA_KEY_APP_VERSION, r5.getHostVersionCodeParam());
                map.put("version_name", r5.getHostVersionCodeParam());
                map.put("version_code", r5.getHostVersionCodeParam());
                Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/gift/pull_recommend_gift");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("POST");
                bdpRequest.addHeader("X-Tma-Host-Sessionid", r5.getHostSessionParam());
                bdpRequest.addHeader("Content-Type", "application/json");
                C477920Ihv c477920Ihv = c477910Ihu.LIZ;
                c477920Ihv.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timer", c477920Ihv.LIZ);
                jSONObject.put(Constants.APP_ID, c477920Ihv.LIZIZ);
                jSONObject.put("aid", r5.getAidParam());
                jSONObject.put("device_id", r5.getDeviceIdParam());
                jSONObject.put("device_platform", r5.getOSTypeParam());
                jSONObject.put("x-tma-host-sessionid", r5.getHostSessionParam());
                String oSTypeParam = r5.getOSTypeParam();
                if (oSTypeParam != null) {
                    jSONObject.put("os", oSTypeParam);
                }
                String hostVersionCodeParam = r5.getHostVersionCodeParam();
                if (hostVersionCodeParam != null) {
                    jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, hostVersionCodeParam);
                }
                String hostVersionCodeParam2 = r5.getHostVersionCodeParam();
                if (hostVersionCodeParam2 != null) {
                    jSONObject.put("version_name", hostVersionCodeParam2);
                }
                String hostVersionCodeParam3 = r5.getHostVersionCodeParam();
                if (hostVersionCodeParam3 != null) {
                    jSONObject.put("version_code", hostVersionCodeParam3);
                }
                bdpRequest.setData(r5.postJsonToBytes(jSONObject, bdpRequest));
                C477940Ihx c477940Ihx2 = r5;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                c477940Ihx2.getClass();
                r5.stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = r5.doRequest("PullRecommendGift", bdpRequest);
                r5.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject2.getInt("err_no");
                    if (i == 0) {
                        C1C1Z data = C1C1Y.LIZ(jSONObject2);
                        C477940Ihx c477940Ihx3 = r5;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        c477940Ihx3.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), r5.createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_msg"), null, null));
                    }
                } else {
                    C477940Ihx c477940Ihx4 = r5;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c477940Ihx4.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                r5.stageFinish(reqInfoCollect, netResult, "micro_game");
                r3.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = r5.buildTask("PullRecommendGift");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(r5.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService
    public void updateGameGiftEntryStatus(boolean z) {
        C1C1R c1c1r;
        BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , visible is ", Boolean.valueOf(z));
        if (z) {
            BdpLogger.d(this.TAG, "mFloatBallConfig: ", String.valueOf(this.mFloatBallConfig));
            C784900Ujt c784900Ujt = this.mFloatBallConfig;
            if (c784900Ujt != null && c784900Ujt.LJ()) {
                BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , switch is true ");
                if (getActivityJoinFromLocal()) {
                    BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , getActivityJoinFromLocal is ture, return");
                    return;
                }
                if (!this.b) {
                    BdpLogger.d(this.TAG, "isFistFrameCallback is not ready,cachePullGame and return");
                    this.cachePullGame = true;
                    return;
                }
                if (this.floatActivityInfo != null && ((this.activityDurationTimer != null && !this.isActivityOutOfDuration) || (this.activityDurationTimer == null && (c1c1r = this.floatActivityInfo) != null && c1c1r.LJFF > 0))) {
                    BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , floatActivityInfo is available, return");
                    this.cachePullGame = true;
                    return;
                } else if (this.couponInfo != null && this.c == FloatBallShowingState.Coupon) {
                    BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , couponInfo is available, and showing, return");
                    this.cachePullGame = true;
                    return;
                } else {
                    BdpLogger.d(this.TAG, "updateGameGiftEntryStatus , create game gift pull recommend timer");
                    BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 133));
                    return;
                }
            }
            return;
        }
        gameGiftShowOver();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService
    public void initFloatBall(C0J5K c0j5k) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mg_floatball_base_config");
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("androidEnabled", false)) {
            BdpLogger.d(this.TAG, "initFloatBall, use lynx float ball");
            return;
        }
        BdpLogger.d(this.TAG, "initFloatBall...");
        JSONObject bdpLog = null;
        if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            this.mRootView = null;
            BdpLogger.d(this.TAG, "is launch with floatStyle, return");
            return;
        }
        if (c0j5k == null && this.mRootView == null) {
            BdpLogger.d(this.TAG, "rootLayout is null, return");
            return;
        }
        C784900Ujt c784900Ujt = this.mFloatBallConfig;
        if (c784900Ujt != null && !c784900Ujt.LJ()) {
            BdpLogger.d(this.TAG, "hg_float_ball_config switch is false, return");
            return;
        }
        this.b = true;
        BdpLogger.d(this.TAG, "isFistFrameCallback = true");
        if (c0j5k != null) {
            this.mRootView = c0j5k;
        }
        BdpPool.runOnMain(new ALambdaS860S0100000_29(this, 94));
        BdpLogger.d(this.TAG, "getFloatBallRequest ...");
        BdpPool.getIOExecutor();
        new C476550Ifi(getAppContext()).LIZ(new C476560Ifj(String.valueOf(this.p)), new RequestCallback<C2227781C1d>() { // from class: com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl$getFloatBallRequest$1
            /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0112 A[PHI: r8
              0x0112: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v8 java.lang.String) binds: [B:47:0x010f, B:26:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0116 A[PHI: r7 r8
              0x0116: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:50:0x0113, B:29:0x00ba] A[DONT_GENERATE, DONT_INLINE]
              0x0116: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v7 java.lang.String) binds: [B:50:0x0113, B:29:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x011a A[PHI: r4 r7 r8
              0x011a: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v7 java.lang.String) binds: [B:53:0x0117, B:32:0x00c0] A[DONT_GENERATE, DONT_INLINE]
              0x011a: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:53:0x0117, B:32:0x00c0] A[DONT_GENERATE, DONT_INLINE]
              0x011a: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v6 java.lang.String) binds: [B:53:0x0117, B:32:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(com.bytedance.bdp.appbase.netapi.base.NetResult<X.C2227781C1d> r24) {
                /*
                    Method dump skipped, instructions count: 304
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl$getFloatBallRequest$1.onResult(com.bytedance.bdp.appbase.netapi.base.NetResult):void");
            }
        });
        SchemaInfo schemeInfo = this.context.e.getSchemeInfo();
        if (schemeInfo != null) {
            bdpLog = schemeInfo.getBdpLog();
        }
        BdpLogger.d(this.TAG, "get room info", String.valueOf(bdpLog));
        if (bdpLog != null) {
            try {
                String strOptString = bdpLog.optString("room_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "bdpLog.optString(\"room_id\")");
                this.e = strOptString;
                String strOptString2 = bdpLog.optString("author_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "bdpLog.optString(\"author_id\")");
                this.g = strOptString2;
                String strOptString3 = bdpLog.optString("anchor_id");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "bdpLog.optString(\"anchor_id\")");
                this.f = strOptString3;
                String strOptString4 = bdpLog.optString("group_id");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "bdpLog.optString(\"group_id\")");
                this.h = strOptString4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.gam32", "samigaifoe", "java/lang/Exception", ProfileManager.VERSION);
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveMiniGameInfoForEvent fail ");
                sb.append(e);
                BdpLogger.d(str, StringBuilderCache.release(sb));
            }
        }
    }

    public final void showFloatBallView(FloatBallShowingState floatBallShowingState) {
        String str;
        String str2;
        String str3;
        C1365340lWb c1365340lWb;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String strValueOf;
        Long lValueOf;
        Long l;
        String str11;
        String str12 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFloatBallView  type: ");
        sb.append(floatBallShowingState);
        BdpLogger.d(str12, StringBuilderCache.release(sb));
        if (this.mRootView == null) {
            BdpLogger.e(this.TAG, "rootView is null, return");
            return;
        }
        if (this.c == floatBallShowingState) {
            String str13 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("floatBallShowingStatus is ");
            sb2.append(this.c);
            sb2.append(", equal, return");
            BdpLogger.d(str13, StringBuilderCache.release(sb2));
            return;
        }
        if (floatBallShowingState == FloatBallShowingState.Hide) {
            BdpLogger.d(this.TAG, "showType is Hide, dealing... and return");
            BdpPool.runOnMain(new ALambdaS554S0200000_29(this, floatBallShowingState, 16));
            return;
        }
        int i = C1365390lWg.LIZ[floatBallShowingState.ordinal()];
        long jLIZ = PageSessionHandleDelay.DEFAULT;
        String str14 = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c1365340lWb = new C1365340lWb("", "", 0L, "", "", false, false);
                } else {
                    C1C1T c1c1t = this.floatGameGiftInfo;
                    if (c1c1t == null || (str9 = c1c1t.LJI) == null) {
                        str9 = "";
                    }
                    C1C1T c1c1t2 = this.floatGameGiftInfo;
                    if (c1c1t2 == null || (str10 = c1c1t2.LJII) == null) {
                        str10 = "";
                    }
                    C1C1T c1c1t3 = this.floatGameGiftInfo;
                    if (c1c1t3 != null && (str11 = c1c1t3.LJIIIIZZ) != null) {
                        str14 = str11;
                    }
                    if (this.floatGameGiftInfo != null) {
                        C1C1T c1c1t4 = this.floatGameGiftInfo;
                        if (c1c1t4 != null && (l = c1c1t4.LIZJ) != null) {
                            lValueOf = Long.valueOf(l.longValue() * 1000);
                        } else {
                            lValueOf = null;
                        }
                        strValueOf = String.valueOf(lValueOf);
                    } else {
                        strValueOf = "0";
                    }
                    boolean z = !this.isGameGiftShowed;
                    if (this.mFloatBallConfig != null) {
                        jLIZ = r4.LIZ() * 1000;
                    }
                    c1365340lWb = new C1365340lWb(str9, str10, jLIZ, str14, strValueOf, true, z);
                }
            } else {
                C1C1R c1c1r = this.couponInfo;
                if (c1c1r == null || (str5 = c1c1r.LJI) == null) {
                    str5 = "";
                }
                C1C1R c1c1r2 = this.couponInfo;
                if (c1c1r2 == null || (str6 = c1c1r2.LJII) == null) {
                    str6 = "";
                }
                C1C1R c1c1r3 = this.couponInfo;
                if (c1c1r3 == null || (str7 = c1c1r3.LJIIIIZZ) == null) {
                    str7 = "";
                }
                C1C1R c1c1r4 = this.couponInfo;
                if (c1c1r4 != null && (str8 = c1c1r4.LJIIIZ) != null) {
                    str14 = str8;
                }
                boolean z2 = !this.isCouponShowed;
                if (this.mFloatBallConfig != null) {
                    jLIZ = r4.LIZ() * 1000;
                }
                c1365340lWb = new C1365340lWb(str5, str6, jLIZ, str7, str14, false, z2);
            }
        } else {
            C1C1R c1c1r5 = this.floatActivityInfo;
            if (c1c1r5 == null || (str = c1c1r5.LJI) == null) {
                str = "";
            }
            C1C1R c1c1r6 = this.floatActivityInfo;
            if (c1c1r6 == null || (str2 = c1c1r6.LJII) == null) {
                str2 = "";
            }
            C1C1R c1c1r7 = this.floatActivityInfo;
            if (c1c1r7 == null || (str3 = c1c1r7.LJIIIIZZ) == null) {
                str3 = "";
            }
            C1C1R c1c1r8 = this.floatActivityInfo;
            if (c1c1r8 != null && (str4 = c1c1r8.LJIIIZ) != null) {
                str14 = str4;
            }
            boolean z3 = !this.isActivityShowed;
            if (this.mFloatBallConfig != null) {
                jLIZ = r4.LIZ() * 1000;
            }
            c1365340lWb = new C1365340lWb(str, str2, jLIZ, str3, str14, false, z3);
        }
        BdpLogger.d(this.TAG, "floatBallInfo " + c1365340lWb);
        BdpPool.runOnMain(new ALambdaS303S0300000_29(this, floatBallShowingState, c1365340lWb, 3));
        LIZ(floatBallShowingState, "show");
    }

    public final void createWaitCountDownTimer(int i, int i2) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createWaitCountDownTimer totalTime ");
        sb.append(i);
        sb.append(" , perTime ");
        sb.append(i2);
        sb.append("... ");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        final long j = i;
        final long j2 = i2;
        this.waitCPTimer = new CountDownTimer(j, j2) { // from class: X.0lWn
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    BdpLogger.d(this.LIZ.TAG, "waitCPTimer onFinish ... ");
                    cancel();
                    this.LIZ.waitCPTimerDone = true;
                    this.LIZ.dealActivityShowFirst();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }

    public final void LIZ(FloatBallShowingState floatBallShowingState, String str) {
        String str2;
        C1C1S c1c1s;
        String str3;
        List<Long> listEmptyList;
        String str4;
        String str5;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String str6;
        Long l;
        Long l2;
        Long l3;
        if (floatBallShowingState == FloatBallShowingState.Hide) {
            return;
        }
        int i = C1365390lWg.LIZ[floatBallShowingState.ordinal()];
        String str7 = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c1c1s = new C1C1S(null, null, 0L, 0L, 0L, null, null, null, null, null, 1023);
                } else {
                    C1C1T c1c1t = this.floatGameGiftInfo;
                    if (c1c1t == null || (str5 = c1c1t.LIZ) == null) {
                        str5 = "";
                    }
                    C1C1T c1c1t2 = this.floatGameGiftInfo;
                    if (c1c1t2 != null && (l3 = c1c1t2.LJ) != null) {
                        jLongValue = l3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C1C1T c1c1t3 = this.floatGameGiftInfo;
                    if (c1c1t3 != null && (l2 = c1c1t3.LIZJ) != null) {
                        jLongValue2 = l2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    C1C1T c1c1t4 = this.floatGameGiftInfo;
                    if (c1c1t4 != null && (l = c1c1t4.LIZLLL) != null) {
                        jLongValue3 = l.longValue();
                    } else {
                        jLongValue3 = 900;
                    }
                    C1C1T c1c1t5 = this.floatGameGiftInfo;
                    if (c1c1t5 != null && (str6 = c1c1t5.LJIIJJI) != null) {
                        str7 = str6;
                    }
                    c1c1s = new C1C1S(str5, "3", jLongValue2, jLongValue3, jLongValue, null, null, str7, "gift", null, 608);
                }
            } else {
                C1C1R c1c1r = this.couponInfo;
                if (c1c1r != null && (str4 = c1c1r.LIZ) != null) {
                    str7 = str4;
                }
                C1C1R c1c1r2 = this.couponInfo;
                if (c1c1r2 == null || (listEmptyList = c1c1r2.LIZJ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                c1c1s = new C1C1S(null, "3", 0L, 0L, 0L, null, str7, null, "coupon", listEmptyList, 161);
            }
        } else {
            C1C1R c1c1r3 = this.floatActivityInfo;
            if (c1c1r3 == null || (str2 = c1c1r3.LIZIZ) == null) {
                str2 = "";
            }
            C1C1R c1c1r4 = this.floatActivityInfo;
            if (c1c1r4 != null && (str3 = c1c1r4.LIZ) != null) {
                str7 = str3;
            }
            c1c1s = new C1C1S(null, "3", 0L, 0L, 0L, str2, str7, null, "event", null, 641);
        }
        if (Intrinsics.areEqual(str, "show")) {
            BdpAppContext appContext = getAppContext();
            String str8 = this.e;
            String str9 = this.f;
            String str10 = this.g;
            String str11 = this.h;
            int i2 = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_microgames_gift_show", appContext, null, null);
            c473260IaP.LIZ.kv("room_id", str8);
            c473260IaP.LIZ.kv("anchor_id", str9);
            c473260IaP.LIZ.kv("group_id", str11);
            c473260IaP.LIZ.kv("author_id", str10);
            c473260IaP.LIZ.kv("mg_gift_id", c1c1s.LIZ);
            c473260IaP.LIZ.kv("mg_gift_price", Long.valueOf(c1c1s.LJ));
            c473260IaP.LIZ.kv("mg_gift_type", c1c1s.LIZIZ);
            c473260IaP.LIZ.kv("mg_gift_remaining_duration", Long.valueOf(c1c1s.LIZJ));
            c473260IaP.LIZ.kv("mg_gift_valid_duration", Long.valueOf(c1c1s.LIZLLL));
            c473260IaP.LIZ.kv("mg_event_id", c1c1s.LJFF);
            c473260IaP.LIZ.kv("mg_event_name", c1c1s.LJI);
            c473260IaP.LIZ.kv("mg_strategy_id", c1c1s.LJII);
            c473260IaP.LIZ.kv("mg_gift_sub_type", c1c1s.LJIIIIZZ);
            c473260IaP.LIZ.kv("mg_task_id", c1c1s.LJIIIZ);
            c473260IaP.LIZ();
            return;
        }
        BdpAppContext appContext2 = getAppContext();
        String str12 = this.e;
        String str13 = this.f;
        String str14 = this.g;
        String str15 = this.h;
        int i3 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP2 = new C473260IaP("mp_microgames_gift_click", appContext2, null, null);
        c473260IaP2.LIZ.kv("room_id", str12);
        c473260IaP2.LIZ.kv("anchor_id", str13);
        c473260IaP2.LIZ.kv("group_id", str15);
        c473260IaP2.LIZ.kv("author_id", str14);
        c473260IaP2.LIZ.kv("mg_gift_id", c1c1s.LIZ);
        c473260IaP2.LIZ.kv("mg_gift_price", Long.valueOf(c1c1s.LJ));
        c473260IaP2.LIZ.kv("mg_gift_type", c1c1s.LIZIZ);
        c473260IaP2.LIZ.kv("mg_gift_remaining_duration", Long.valueOf(c1c1s.LIZJ));
        c473260IaP2.LIZ.kv("mg_gift_valid_duration", Long.valueOf(c1c1s.LIZLLL));
        c473260IaP2.LIZ.kv("mg_event_id", c1c1s.LJFF);
        c473260IaP2.LIZ.kv("mg_event_name", c1c1s.LJI);
        c473260IaP2.LIZ.kv("mg_strategy_id", c1c1s.LJII);
        c473260IaP2.LIZ.kv("mg_gift_sub_type", c1c1s.LJIIIIZZ);
        c473260IaP2.LIZ.kv("mg_task_id", c1c1s.LJIIIZ);
        c473260IaP2.LIZ();
    }
}
