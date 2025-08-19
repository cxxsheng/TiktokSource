package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C124M;
import X.C124W;
import X.C1618880s7X;
import X.C197348123b;
import X.C197349123c;
import Y.ACListenerS76S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance;
import com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TxLoginDialog extends CGBaseLifecycleDialog {
    public final Handler handler;
    public boolean isLoginSuc;
    public LoginFailErrorType lastLoginErrorType;
    public LoginType lastLoginType;
    public FrameLayout loading;
    public String mGameId;
    public LoginInfoResponse mInitLoginInfo;
    public String mUnifiedGameId;
    public Function2<? super LoginFailErrorType, ? super String, Unit> onLoginStopBlock;
    public Function0<Unit> onLoginSuccessBlock;
    public final Runnable runnable;

    @Override // com.bytedance.gamecp.cloudgame_impl.dialog.CGBaseLifecycleDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void onLoginSucClose() {
        this.isLoginSuc = true;
        dismiss();
    }

    public final void hideLoading() {
        FrameLayout frameLayout = this.loading;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(frameLayout, false);
        }
        QmiHandler.removeCallbacks2(this.handler, this.runnable);
    }

    public final void showLoading() {
        FrameLayout frameLayout = this.loading;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(frameLayout, true);
        }
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.dialog.CGBaseLifecycleDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C124M c124mLIZJ;
        String str = this.mGameId;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        C124W c124wLIZ = C197349123c.LIZ(str);
        if (c124wLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_PAGE_DISMISS;
            linkedHashMap.put("event_type", String.valueOf(traceTxLoginStepEvent.getEventType()));
            linkedHashMap.put("msg", traceTxLoginStepEvent.getDesc());
            c124wLIZ.LJL("dygame_tech_cg_txlogin_event", linkedHashMap);
        }
        if (!this.isLoginSuc) {
            String str3 = this.mGameId;
            if (str3 != null) {
                str2 = str3;
            }
            C124W c124wLIZ2 = C197349123c.LIZ(str2);
            if (c124wLIZ2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(Scene.SCENE_SERVICE, "outer");
                LoginFailErrorType loginFailErrorType = LoginFailErrorType.LOGIN_PAGE_CANCEL;
                linkedHashMap2.put("error_code", String.valueOf(loginFailErrorType.getErrorCode()));
                linkedHashMap2.put("error_msg", loginFailErrorType.getErrorMsg());
                c124wLIZ2.LJL("dygame_tech_cg_txlogin_auth_fail", linkedHashMap2);
            }
        }
        String str4 = this.mGameId;
        if (str4 != null && (c124mLIZJ = C197348123b.LIZJ(str4)) != null) {
            c124mLIZJ.LJJIII("login_mode_page_dismiss", null, null, null);
        }
        super.dismiss();
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.dialog.CGBaseLifecycleDialog
    public void onPageResume() {
        boolean z;
        FrameLayout frameLayout = this.loading;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            this.handler.postDelayed(this.runnable, 5000L);
            String str = this.mGameId;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C124W c124wLIZ = C197349123c.LIZ(str);
            if (c124wLIZ != null) {
                TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_REFRESH;
                c124wLIZ.LJL("dygame_tech_cg_txlogin_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", String.valueOf(traceTxLoginStepEvent.getEventType())), TuplesKt.to("msg", traceTxLoginStepEvent.getDesc()), TuplesKt.to(Scene.SCENE_SERVICE, "outer"), TuplesKt.to("login_type", this.lastLoginType.getTypeName())));
            }
            Context ctx = getCtx();
            String str3 = this.mGameId;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.mUnifiedGameId;
            if (str4 != null) {
                str2 = str4;
            }
            if (this.lastLoginErrorType != LoginFailErrorType.NO_REAL_NAME) {
                z = true;
            } else {
                z = false;
            }
            TxLoginInstance.LJII(ctx, str3, str2, this, false, z, false, new ALambdaS923S0100000_39(this, 382), new ALambdaS976S0100000_39(this, 37));
        }
    }

    private final void initView() {
        String str;
        Activity activity;
        String str2;
        Activity activity2;
        View viewFindViewById = findViewById(R.id.root_view);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (viewFindViewById.getResources().getConfiguration().orientation == 2) {
            layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(400);
        } else {
            layoutParams.width = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.i1d);
        this.loading = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04fD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1195204fD.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1195204fD viewOnClickListenerC1195204fD, View view) {
                    String simpleName;
                    viewOnClickListenerC1195204fD.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1195204fD.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.g.cl.di.TxLoginDialog$initView$2", "com_bytedance_gamecp_cloudgame_impl_dialog_TxLoginDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GenericDraweeView genericDraweeView = (GenericDraweeView) findViewById(R.id.m3j);
        ImageModel imageModel = new ImageModel();
        boolean z = true;
        String[] strArr = new String[1];
        LoginInfoResponse loginInfoResponse = this.mInitLoginInfo;
        String str3 = null;
        if (loginInfoResponse != null) {
            str = loginInfoResponse.b;
        } else {
            str = null;
        }
        strArr[0] = str;
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strArr));
        C1618880s7X.LIZIZ(genericDraweeView, imageModel);
        TextView textView = (TextView) findViewById(R.id._2bj_res_0x7f0ab848);
        LoginInfoResponse loginInfoResponse2 = this.mInitLoginInfo;
        if (loginInfoResponse2 != null) {
            str3 = loginInfoResponse2.a;
        }
        textView.setText(str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.pu9), new ACListenerS76S0100000_39(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ppi), new ACListenerS76S0100000_39(this, 12));
        String str4 = this.mGameId;
        if (str4 != null) {
            C124W c124wLIZ = C197349123c.LIZ(str4);
            if (c124wLIZ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("join_mode", "4");
                c124wLIZ.LJL("livesdk_cg_tx_account_bind_window_show", linkedHashMap);
            }
            Context ctx = getCtx();
            if (!(ctx instanceof Activity) || (activity2 = (Activity) ctx) == null || !activity2.isFinishing()) {
                Context ctx2 = getCtx();
                if (!(ctx2 instanceof Activity) || (activity = (Activity) ctx2) == null || !activity.isDestroyed()) {
                    z = false;
                }
            }
            C124W c124wLIZ2 = C197349123c.LIZ(str4);
            if (c124wLIZ2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_PAGE_SHOW;
                linkedHashMap2.put("event_type", String.valueOf(traceTxLoginStepEvent.getEventType()));
                linkedHashMap2.put("msg", String.valueOf(traceTxLoginStepEvent.getEventType()));
                if (z) {
                    str2 = "0";
                } else {
                    str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                linkedHashMap2.put("error_code", str2);
                String simpleName = getCtx().getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                linkedHashMap2.put(MiPushMessage.KEY_EXTRA, simpleName);
                c124wLIZ2.LJL("dygame_tech_cg_txlogin_event", linkedHashMap2);
            }
        }
    }

    public final TxLoginDialog onLoginStop(Function2<? super LoginFailErrorType, ? super String, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onLoginStopBlock = block;
        return this;
    }

    public final TxLoginDialog onLoginSuccess(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onLoginSuccessBlock = block;
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1382);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setCanceledOnTouchOutside(true);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxLoginDialog(Context content) {
        super(content, R.style.__res_0x7f120802);
        Intrinsics.checkNotNullParameter(content, "content");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TxLoginDialog_<init>_handler");
        this.handler = transmitHandler;
        this.lastLoginErrorType = LoginFailErrorType.UNKNOW;
        this.lastLoginType = LoginType.UNKNOWN;
        this.runnable = new Runnable() { // from class: X.12BP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f1134c6), 0);
                FrameLayout frameLayout = this.a.loading;
                if (frameLayout != null) {
                    UtilityKotlinExtentionsKt.LJIIJJI(frameLayout, false);
                }
            }
        };
    }

    public final TxLoginDialog bindJumpInfo(String gameId, String unifiedGameId, LoginInfoResponse loginInfoResponse) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(unifiedGameId, "unifiedGameId");
        this.mInitLoginInfo = loginInfoResponse;
        this.mGameId = gameId;
        this.mUnifiedGameId = unifiedGameId;
        return this;
    }
}
