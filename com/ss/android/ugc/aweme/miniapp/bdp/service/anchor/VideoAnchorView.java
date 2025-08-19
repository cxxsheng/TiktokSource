package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import X.C0XNL;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.se.contextservice.video.VideoContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.miniapp.bdp.api.GetPresetCardResponse;
import com.ss.android.ugc.aweme.miniapp.bdp.api.VideoAnchorApi;
import com.ss.android.ugc.aweme.miniapp.bdp.api.VideoPreCheckRequest;
import com.ss.android.ugc.aweme.miniapp.bdp.api.VideoPreCheckResponse;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapphost.process.HostProcessBridge;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoAnchorView extends NormalAnchorView {
    public Disposable LIZLLL;

    static {
        new Companion(0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJII() {
        HostProcessBridge.closeAnchorBaseActivity();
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
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILLIIL() {
        this.LIZJ.setText("将此页添加到视频");
        this.LIZJ.setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZIZ() {
        JSONObject bdpLog;
        String strOptString;
        SchemaInfo schemeInfo = this.LIZIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (strOptString = bdpLog.optString("channel")) == null || StringsKt__StringsKt.isBlank(strOptString)) {
            return "anchor";
        }
        return strOptString;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZLLL() {
        JSONObject bdpLog;
        String strOptString;
        SchemaInfo schemeInfo = this.LIZIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (strOptString = bdpLog.optString("from")) == null || StringsKt__StringsKt.isBlank(strOptString)) {
            return "anchor";
        }
        return strOptString;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILJJIL() {
        if (ShareExperimentHelper.INSTANCE.isSpiltEnable()) {
            ((VideoContextService) this.LIZIZ.getService(VideoContextService.class)).sendVideoMountEventToJsCore("anchor");
            InnerEventHelper.mpVideoPublishClick(this.LIZIZ, "direct_shoot");
        } else {
            LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView, com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJIILIIL() {
        ALambdaS919S0100000_35 aLambdaS919S0100000_35 = new ALambdaS919S0100000_35(this, 143);
        ALambdaS919S0100000_35 aLambdaS919S0100000_352 = new ALambdaS919S0100000_35(this, 144);
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
        Integer numValueOf = Integer.valueOf(Integer.parseInt(appId));
        String appId2 = this.LIZIZ.getAppInfo().getAppId();
        String strLIZJ = LIZJ();
        VideoAnchorApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder("https://ma.zijieapi.com").build().create(VideoAnchorApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<Response<VideoPreCheckResponse>> observableObserveOn = ((VideoAnchorApi) objCreate).getVideoPreCheck(new VideoPreCheckRequest(numValueOf, appId2, strLIZJ)).timeout(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        final ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(aLambdaS919S0100000_35, (Function1<? super GetPresetCardResponse, Unit>) aLambdaS919S0100000_352, (Function1<? super Throwable, Unit>) 29);
        Consumer<? super Response<VideoPreCheckResponse>> consumer = new Consumer(aLambdaS508S0200000_35) { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS508S0200000_35, "function");
                this.a = aLambdaS508S0200000_35;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(aLambdaS919S0100000_352, (Function1<? super Bitmap, Unit>) 292);
        this.LIZLLL = observableObserveOn.subscribe(consumer, new Consumer(aLambdaS886S0100000_2) { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS886S0100000_2, "function");
                this.a = aLambdaS886S0100000_2;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[PHI: r7 r8
      0x003e: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:31:0x0074, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r8v2 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v3 java.lang.Integer) binds: [B:31:0x0074, B:21:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[PHI: r7
      0x0073: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:28:0x0070, B:16:0x002a, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(final com.tt.option.share.ShareInfoModel r11) throws org.json.JSONException {
        /*
            r10 = this;
            if (r11 == 0) goto L77
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L77
            java.lang.String r0 = "modify_custom_title_permission"
            java.lang.Object r0 = r1.getData(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L77
            boolean r1 = java.lang.Boolean.parseBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L77
        L17:
            r2 = 0
            if (r0 == 0) goto L79
            if (r11 == 0) goto L6f
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L6f
            java.lang.String r0 = "modify_custom_title_description"
            java.lang.Object r7 = r1.getData(r0)
            java.lang.String r7 = (java.lang.String) r7
        L28:
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo$ShareExtraInfo r1 = r11.shareExtra
            if (r1 == 0) goto L73
            java.lang.String r0 = "modify_custom_title_max_num"
            java.lang.Object r0 = r1.getData(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L73
            java.lang.Integer r8 = kotlin.text.StringsKt.toIntOrNull(r0)
        L3a:
            java.lang.String r6 = r11.title
            if (r6 != 0) goto L40
        L3e:
            java.lang.String r6 = ""
        L40:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.LIZIZ
            android.app.Activity r5 = r0.getCurrentActivity()
            if (r5 == 0) goto L6e
            com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog r3 = new com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog
            com.bytedance.bdp.appbase.context.BdpAppContext r4 = r10.LIZIZ
            com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$onGetShareInfoSuccess$1$1 r9 = new com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$onGetShareInfoSuccess$1$1
            r9.<init>()
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3)
            com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter r0 = com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter.LIZ
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.getAppContext()
            r0.getClass()
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "mp_video_anchor_self_edit_push_show"
            com.tt.miniapp.event.Event$Builder r0 = com.tt.miniapp.event.Event.builder(r0, r1, r2, r2)
            r0.flush()
        L6e:
            return
        L6f:
            r7 = r2
            if (r11 == 0) goto L73
            goto L28
        L73:
            r8 = r2
            if (r11 == 0) goto L3e
            goto L3a
        L77:
            r0 = 0
            goto L17
        L79:
            r10.LJIIZILJ(r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView.LJIIIIZZ(com.tt.option.share.ShareInfoModel):void");
    }

    public final void LJIJ(boolean z) {
        String str;
        this.LIZ.addView(this.LIZJ);
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (z) {
            str = "#FF95AA";
        } else {
            str = "#FE2C55";
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        gradientDrawable.setCornerRadius(LJIIIZ(Float.valueOf(27.0f)));
        this.LIZJ.setBackground(gradientDrawable);
        this.LIZJ.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f084629, 0, 0, 0);
        LJIILLIIL();
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$showAnchor$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, VideoAnchorView$showAnchor$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(VideoAnchorView$showAnchor$1 videoAnchorView$showAnchor$1, View view) {
                    String simpleName;
                    BasicUiService basicUiService = (BasicUiService) videoAnchorView$showAnchor$1.a.LIZIZ.getService(BasicUiService.class);
                    String string = ResUtils.getString(R.string.__res_0x7f11593d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    basicUiService.showToast(string, 1000L);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(videoAnchorView$showAnchor$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.an.VideoAnchorView$showAnchor$1", "com_ss_android_ugc_aweme_miniapp_bdp_service_anchor_VideoAnchorView$showAnchor$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView$showAnchor$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, VideoAnchorView$showAnchor$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(VideoAnchorView$showAnchor$2 videoAnchorView$showAnchor$2, View view) {
                    String simpleName;
                    videoAnchorView$showAnchor$2.a.LJIILJJIL();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(videoAnchorView$showAnchor$2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.an.VideoAnchorView$showAnchor$2", "com_ss_android_ugc_aweme_miniapp_bdp_service_anchor_VideoAnchorView$showAnchor$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LJIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        super(container, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.tt.option.share.ShareInfoModel r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.VideoAnchorView.LJIIZILJ(com.tt.option.share.ShareInfoModel, java.lang.String):void");
    }
}
