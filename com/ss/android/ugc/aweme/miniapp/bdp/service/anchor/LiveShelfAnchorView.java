package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.view.DrawableCenterTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.model.ProductInfo;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpShelfSettings;
import com.ss.android.ugc.aweme.miniapp_impl.settings.LiveMiniAppAnchorConfigSetting;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveShelfAnchorView extends AbsAnchorView {
    public final /* synthetic */ LiveAnchorPlugin LIZJ;
    public final DrawableCenterTextView LIZLLL;
    public final TextView LJ;
    public boolean LJFF;
    public int LJI;
    public long LJII;
    public Disposable LJIIIIZZ;
    public ProductInfo LJIIIZ;

    static {
        new Companion(0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZIZ() {
        return "live_anchor";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZLLL() {
        return "live_anchor";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LIZ() {
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZJ() {
        return LJIILLIIL(super.LIZJ());
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final boolean LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check should show anchor button, appId: ");
        sb.append(this.LIZIZ.getAppInfo().getAppId());
        BdpLogger.i("LiveShelfAnchorView", StringBuilderCache.release(sb));
        LiveMiniAppAnchorConfigSetting liveMiniAppAnchorConfigSetting = LiveMiniAppAnchorConfigSetting.INSTANCE;
        String appId = this.LIZIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (liveMiniAppAnchorConfigSetting.isHideAnchorButtonNewBehavior(appId)) {
            return true;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJIILIIL() {
        this.LIZLLL.setVisibility(8);
        this.LJ.setVisibility(8);
        this.LIZ.addView(this.LIZLLL);
        this.LIZ.addView(this.LJ);
        BdpLogger.i("LiveShelfAnchorView", "update inner");
        BdpPool.execute(new ALambdaS842S0100000_11(this, 479));
    }

    public final void LJIILL() {
        Bundle bundle = new Bundle();
        bundle.putLong("save_timestamp", SystemClock.uptimeMillis());
        LiveAnchorPlugin liveAnchorPlugin = this.LIZJ;
        liveAnchorPlugin.getClass();
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        String appId = liveAnchorPlugin.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        miniAppEventBridge.dispatchEventAsync(appId, "on_live_shelf_save", bundle);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJIIIIZZ(ShareInfoModel shareInfoModel) {
        this.LIZJ.LIZ(new ALambdaS484S0200000_11(this, shareInfoModel, 20));
    }

    public final String LJIILLIIL(String page) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(page, "page");
        LiveAnchorPlugin liveAnchorPlugin = this.LIZJ;
        liveAnchorPlugin.getClass();
        try {
            Uri uri = Uri.parse(page);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!LiveAnchorPlugin.LIZIZ.contains(str)) {
                    BdpShelfSettings bdpShelfSettings = BdpShelfSettings.INSTANCE;
                    String appId = liveAnchorPlugin.LIZ.getAppInfo().getAppId();
                    if (appId == null) {
                        appId = "";
                    }
                    if (!bdpShelfSettings.getIgnoreQueryKeys(appId).contains(str)) {
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
            }
            objCreateFailure = builderClearQuery.build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.an.plu.liv689", "str13igq", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 != null) {
            return str2;
        }
        return page;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView, com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView
    public final boolean beforeCloseCheck(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LJFF) {
            Activity currentActivity = this.LIZIZ.getCurrentActivity();
            if (currentActivity != null) {
                if (this.LJI == 0) {
                    BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                    builder.setTitle("确认退出小程序展示吗");
                    builder.setConfirmText("退出");
                    builder.showCancel(true);
                    builder.setCancelText("取消");
                    builder.setContent("当前未添加任何展示页");
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView.beforeCloseCheck.1
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onCancelClick() {
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onConfirmClickWithContent(String str) {
                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onShow() {
                            BdpShowModalCallback.CC.$default$onShow(this);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClick() {
                            LiveShelfAnchorView.this.LJIILL();
                        }
                    });
                } else {
                    BdpModalConfig.Builder builder2 = new BdpModalConfig.Builder();
                    builder2.setTitle("是否保存本次编辑的内容");
                    builder2.setConfirmText("保存");
                    builder2.showCancel(true);
                    builder2.setCancelText("放弃");
                    if (this.LJII != 0) {
                        builder2.setContent("保存后页面将实时在直播间生效");
                    }
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, builder2.build(), new BdpShowModalCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView.beforeCloseCheck.2
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onConfirmClickWithContent(String str) {
                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onShow() {
                            BdpShowModalCallback.CC.$default$onShow(this);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onCancelClick() {
                            runnable.run();
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClick() {
                            LiveShelfAnchorView.this.LJIILL();
                        }
                    });
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShelfAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        super(container, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZJ = new LiveAnchorPlugin(appContext);
        DrawableCenterTextView drawableCenterTextView = new DrawableCenterTextView(appContext.getApplicationContext());
        drawableCenterTextView.setId(R.id.q4p);
        SceneContextHookUtil.setViewInvokePoint(drawableCenterTextView, "com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView.<init>()");
        drawableCenterTextView.setCompoundDrawablePadding(LJIIIZ(8));
        drawableCenterTextView.setTextSize(15.0f);
        drawableCenterTextView.setElevation(LJIIIZ(3));
        drawableCenterTextView.setVisibility(8);
        this.LIZLLL = drawableCenterTextView;
        TextView textView = new TextView(appContext.getApplicationContext());
        textView.setId(R.id.q4o);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView.<init>()");
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
        textView.setGravity(17);
        textView.setTextSize(15.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(LJIIIZ(100));
        textView.setBackground(gradientDrawable);
        textView.setElevation(LJIIIZ(3));
        textView.setVisibility(8);
        this.LJ = textView;
        BdpLogger.i("LiveShelfAnchorView", "anchor is inited");
    }

    public final void LJIILJJIL(int i, long j, String str) {
        Object obj;
        Object objCreateFailure;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch get/preset_card/ duration: ");
        sb.append(jCurrentTimeMillis);
        BdpLogger.i("LiveShelfAnchorView", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_param_for_special", "micro_app");
            jSONObject.put("fromSource", ProfileManager.VERSION);
            try {
                objCreateFailure = ((AccountService) this.LIZIZ.getService(AccountService.class)).getHostAppUserInfoFromMainProcess().getUserId();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.an.liv176", "rreqres", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            jSONObject.put("anchorId", objCreateFailure);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/microapp/get/preset_card/");
            jSONObject.put("roomid", this.LJII);
            jSONObject.put("errNo", i);
            if (str == null) {
                str = "";
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            String appId = this.LIZIZ.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            jSONObject.put(Constants.APP_ID, appId);
            jSONObject.put("duration", jCurrentTimeMillis);
            jSONObject.put(Scene.SCENE_SERVICE, "");
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.bd.se.an.liv176", "rreqres", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        HostProcessBridge.logEvent("mp_live_anchor_req_result", (JSONObject) obj2);
    }
}
