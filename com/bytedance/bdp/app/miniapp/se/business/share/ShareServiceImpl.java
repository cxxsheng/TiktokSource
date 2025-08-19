package com.bytedance.bdp.app.miniapp.se.business.share;

import X.AbstractC1806690x0S;
import X.AbstractC493420JGn;
import X.C1806670x0Q;
import X.C1806720x0V;
import X.C1806730x0W;
import X.C1806740x0X;
import X.C1806750x0Y;
import X.C1806990x0w;
import X.C1807000x0x;
import X.C491650J9s;
import X.C493440JGp;
import X.InterfaceC1807140x1B;
import X.InterfaceC1807150x1C;
import X.RunnableC1806930x0q;
import X.RunnableC1806940x0r;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.MiniAppShareContextService;
import com.tt.miniapp.suffixmeta.SuffixMetaUtil;
import com.tt.option.share.ShareInfoModel;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareServiceImpl extends ShareService {
    public final Vector<AbstractC493420JGn> a;
    public C491650J9s b;

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void clearShareInterceptor() {
        this.b = null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public ShareService.ShareInterceptor getShareInterceptor() {
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.b = null;
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).clearShareInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public boolean showShareButton() {
        if (getAppContext().getAppInfo().getShareLevel() == 3) {
            return false;
        }
        if (getAppContext().getAppInfo().isInteractGame()) {
            return true;
        }
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
        PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
        if (pageModal == null) {
            return true;
        }
        return pageModal.getShowNormalShareItem();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void setSharePosition(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        ApiShareBaseCtrl.LJIJ = position;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Vector<>();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void addGlobalShareListener(AbstractC493420JGn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void removeGlobalShareListener(AbstractC493420JGn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.remove(listener);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0J9s] */
    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void getShareInfo(String channel, String from, final ShareService.OnGetShareInfoListener onGetShareInfoListener) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(from, "from");
        String currentWebViewUrl = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (TextUtils.isEmpty(currentWebViewUrl)) {
            currentWebViewUrl = "";
        }
        this.b = new ShareService.ShareInterceptor() { // from class: X.0J9s
            @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService.ShareInterceptor
            public final void LIZ(boolean z, JSONObject result, String str, ShareAppMsgError shareAppMsgError) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (z) {
                    ShareService.OnGetShareInfoListener onGetShareInfoListener2 = onGetShareInfoListener;
                    if (onGetShareInfoListener2 != null) {
                        onGetShareInfoListener2.onSuccess(result);
                        return;
                    }
                    return;
                }
                ShareService.OnGetShareInfoListener onGetShareInfoListener3 = onGetShareInfoListener;
                if (onGetShareInfoListener3 == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                onGetShareInfoListener3.LIZ(str, shareAppMsgError);
            }
        };
        InnerEventHelper.mpShareClickEvent(getAppContext(), channel, from, currentWebViewUrl);
        MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) getAppContext().getService(MiniAppShareContextService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.channel(channel);
        onShareAppMessageApiInvokeParamBuilderCreate.from(from);
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
        miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void shareAppMessage(ShareAppMessageEntity shareAppMessageEntity, String originParam, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> shareAppMessageListener) {
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        Intrinsics.checkNotNullParameter(shareAppMessageListener, "shareAppMessageListener");
        final C1806670x0Q c1806670x0Q = new C1806670x0Q(getAppContext(), ShareInfoModel.parse(getAppContext(), shareAppMessageEntity), new C493440JGp(shareAppMessageListener, this.a, shareAppMessageEntity));
        if (!c1806670x0Q.LJIJI()) {
            c1806670x0Q.LIZIZ = true;
            c1806670x0Q.LJIILLIIL();
            Activity activityLJII = c1806670x0Q.LJII();
            C1806730x0W c1806730x0W = new C1806730x0W(c1806670x0Q);
            if (c1806670x0Q.LJIIJJI() && ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isSupportPictureToken()) {
                final C1806990x0w c1806990x0w = new C1806990x0w(c1806670x0Q, activityLJII, c1806730x0W);
                c1806670x0Q.LJIIJ = new AtomicBoolean(false);
                BdpPool.postMain(1000L, new Runnable() { // from class: X.0x0u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = c1806670x0Q.LJIIJ;
                        if (atomicBoolean != null && !atomicBoolean.get()) {
                            c1806670x0Q.LJIIIIZZ.LIZIZ();
                        }
                    }
                });
                AtomicBoolean atomicBoolean = c1806670x0Q.LJIIIZ;
                if (atomicBoolean != null && atomicBoolean.get()) {
                    c1806670x0Q.LJIILIIL = new InterfaceC1807140x1B() { // from class: X.0x0n
                        @Override // X.InterfaceC1807140x1B
                        public final void LIZ() {
                            ApiShareBaseCtrl apiShareBaseCtrl = c1806670x0Q;
                            apiShareBaseCtrl.LJIILL.LJIIL(apiShareBaseCtrl.LJIILJJIL).map(new C1806740x0X(apiShareBaseCtrl, c1806990x0w)).start(null);
                        }
                    };
                    BdpPool.postMain(6000L, new RunnableC1806940x0r(c1806670x0Q));
                    return;
                } else {
                    c1806670x0Q.LJIILL.LJIIL(c1806670x0Q.LJIILJJIL).map(new C1806740x0X(c1806670x0Q, c1806990x0w)).start(null);
                    return;
                }
            }
            c1806670x0Q.LJIIJJI = new AtomicBoolean(false);
            ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).openShareDialog(activityLJII, c1806670x0Q.LJIILJJIL, c1806730x0W, false);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0x0R, X.0x0S] */
    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void shareAppMessageV2(ShareAppMessageEntity shareAppMessageEntity, String originParam, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> shareAppMessageListener) {
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        Intrinsics.checkNotNullParameter(shareAppMessageListener, "shareAppMessageListener");
        final BdpAppContext appContext = getAppContext();
        final ShareInfoModel shareInfoModel = ShareInfoModel.parse(getAppContext(), shareAppMessageEntity);
        final C493440JGp c493440JGp = new C493440JGp(shareAppMessageListener, this.a, shareAppMessageEntity);
        final ?? r3 = new AbstractC1806690x0S(appContext, shareInfoModel, c493440JGp) { // from class: X.0x0R
            public final ShareRequester LJIJ;

            @Override // X.AbstractC1806690x0S
            public final boolean LJI() {
                return AbstractC1806690x0S.LJIIJJI(this.LJIILJJIL);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0x17] */
            public final void LJIJJ() {
                final C1806550x0E c1806550x0E = new C1806550x0E(new C1806630x0M(this), this.LJIIIIZZ, new InterfaceC1807230x1K() { // from class: X.0x17
                    @Override // X.InterfaceC1807230x1K
                    public final void onHide() {
                    }

                    @Override // X.InterfaceC1807230x1K
                    public final void onShow() {
                    }

                    @Override // X.InterfaceC1807230x1K
                    public final void onCancel() {
                        LJIILIIL();
                    }
                });
                final BdpAppContext bdpAppContext = this.LIZ;
                final ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x0F
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String c = "inside";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            c1806550x0E.LIZ(bdpAppContext, shareInfoModel2, this.c);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sha.ShareInfoConverterNew$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("ShareInfoConverter", "convertShareInfo", th);
                            C1806550x0E c1806550x0E2 = c1806550x0E;
                            String message = th.getMessage();
                            c1806550x0E2.LIZIZ.LIZ("fail", message);
                            ((C1806630x0M) c1806550x0E2.LIZ).LIZ.LIZLLL(message);
                        }
                    }
                });
            }

            public final boolean LJIJ() throws JSONException {
                boolean z;
                if (TextUtils.equals(this.LJIILJJIL.from, "screenshot") && TextUtils.equals(this.LJIILJJIL.innerChannel, "qrcode")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    BdpLogger.i("apiShareMessageDirectly", "deal with screenshot qrcode share");
                    this.LIZIZ = true;
                    LJIJJ();
                    return true;
                }
                if (!TextUtils.equals(this.LJIILJJIL.from, "live_share") && !TextUtils.equals(this.LJIILJJIL.innerChannel, "live_share")) {
                    if (SuffixMetaUtil.isBlockShareChannel(this.LIZ, this.LJIILJJIL.innerChannel)) {
                        LIZJ(ShareAppMsgError.SHARE_CHANNEL_BLOCK);
                        return true;
                    }
                    ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
                    if (shareInfoModel2 != null && !TextUtils.isEmpty(shareInfoModel2.innerChannel) && this.LJIILJJIL.innerChannel.equals(UGCMonitor.TYPE_ARTICLE)) {
                        BdpLogger.i("apiShareMessageDirectly", "deal with article share");
                        LJIJJ();
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "quick_share")) {
                        ShareInfoModel shareInfoModel3 = this.LJIILJJIL;
                        shareInfoModel3.shareType = "im";
                        shareInfoModel3.shareExtra.updateBdpAnyParam("is_mp_more_selected_friendlist", 1);
                        BdpLogger.i("apiShareMessageDirectly", "deal with contact list share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "quick_share_more")) {
                        this.LJIILJJIL.shareExtra.updateBdpAnyParam("is_mp_more_selected_friendlist", 1);
                        BdpLogger.i("apiShareMessageDirectly", "deal with contact list more share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "rewardVideo")) {
                        this.LJIILJJIL.shareExtra.updateBdpAnyParam("is_from_ad_share", ProfileManager.VERSION);
                        BdpLogger.i("apiShareMessageDirectly", "deal with reward video share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (!AbstractC1806690x0S.LJIIJJI(this.LJIILJJIL)) {
                        return false;
                    }
                    BdpLogger.i("apiShareMessageDirectly", "deal with DailyPresent");
                    LJIJJ();
                    return true;
                }
                BdpLogger.i("apiShareMessageDirectly", "deal with live share");
                LJIJJ();
                return true;
            }

            @Override // X.AbstractC1806690x0S, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
            public final void onCancel(String str) {
                super.onCancel(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShareCancel, ");
                sb.append(str);
                int i = 0;
                BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
                try {
                    i = JSONObjectProtectorUtils.getInt(new JSONObject(str), "is_friendlist_shown");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sha.api5", "ocan1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object[] objArr = new Object[2];
                    objArr[i] = "onShareCancel, ";
                    objArr[1] = th;
                    BdpLogger.w("apiShareMessageDirectly", objArr);
                }
                BdpAppContext bdpAppContext = this.LIZ;
                ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
                C484580Isf.LIZJ(bdpAppContext, shareInfoModel2.innerChannel, shareInfoModel2.from, shareInfoModel2.functionFrom, "cancel", LJIIJ(str), LJIIIIZZ(), LJIIIZ(), ShareErr.SHARE_CANCEL, "", this.LJIILJJIL.isNeedAnchorAttach(), null, false, i);
                if (!this.LIZIZ) {
                    LJIJI("cancel", "{}");
                }
                LIZIZ();
                String str2 = this.LJIILJJIL.shareToken;
                if (str2 != null) {
                    this.LJIJ.LJIIJJI(str2);
                }
                ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
            }

            @Override // X.AbstractC1806690x0S
            public final void LIZ(Activity activity, ShareInfoModel shareInfoModel2) {
                super.LIZ(activity, shareInfoModel2);
                if (TextUtils.equals(this.LJIILJJIL.from, "rewardVideo")) {
                    InnerEventHelper.mpSharePageShow(this.LIZ);
                }
            }

            public final void LJIJI(String str, String str2) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.api5", "opubfin1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("apiShareMessageDirectly", e);
                    jSONObject = new JSONObject();
                }
                InnerEventHelper.mpPublishDone(this.LIZ, "inside", LJIIIIZZ(), "", null, str, 0, "", 0, jSONObject.optString("shareWithBgmId", null), "", LiveAudienceAvatarConfig.DEFAULT, null, null);
            }

            @Override // X.AbstractC1806690x0S, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
            public final void onFail(String str, JSONArray jSONArray) {
                String strGenerateUnknownErrorExtraInfo = str;
                super.onFail(strGenerateUnknownErrorExtraInfo, jSONArray);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShareFail, ");
                sb.append(strGenerateUnknownErrorExtraInfo);
                BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
                BdpAppContext bdpAppContext = this.LIZ;
                ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
                C484580Isf.LIZJ(bdpAppContext, shareInfoModel2.innerChannel, shareInfoModel2.from, shareInfoModel2.functionFrom, "fail", LJIIJ(strGenerateUnknownErrorExtraInfo), LJIIIIZZ(), LJIIIZ(), ShareErr.SHARE_FAIL, strGenerateUnknownErrorExtraInfo, this.LJIILJJIL.isNeedAnchorAttach(), null, false, 0);
                if (TextUtils.isEmpty(strGenerateUnknownErrorExtraInfo)) {
                    strGenerateUnknownErrorExtraInfo = ApiCallResultHelper.generateUnknownErrorExtraInfo("onFail");
                }
                LIZLLL(strGenerateUnknownErrorExtraInfo);
                if (!this.LIZIZ) {
                    LJIJI("fail", "");
                }
                String str2 = this.LJIILJJIL.shareToken;
                if (str2 != null) {
                    this.LJIJ.LJIIJJI(str2);
                }
                ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
            @Override // X.AbstractC1806690x0S, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onProcessEvent(java.lang.String r11, java.lang.String r12) {
                /*
                    r10 = this;
                    super.onProcessEvent(r11, r12)
                    r8 = 1
                    java.lang.Object[] r2 = new java.lang.Object[r8]
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onProcessEvent, event = "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = " extra= "
                    r1.append(r0)
                    r1.append(r12)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r7 = 0
                    r2[r7] = r0
                    java.lang.String r9 = "apiShareMessageDirectly"
                    com.bytedance.bdp.appbase.base.log.BdpLogger.i(r9, r2)
                    r11.getClass()
                    int r0 = r11.hashCode()
                    switch(r0) {
                        case 318992321: goto L49;
                        case 319319420: goto L31;
                        case 1294303977: goto L3b;
                        default: goto L30;
                    }
                L30:
                    return
                L31:
                    java.lang.String r0 = "screenshot_qrcode_share_dialog_show"
                    boolean r0 = r11.equals(r0)
                    if (r0 == 0) goto L30
                    r0 = 1
                    goto L44
                L3b:
                    java.lang.String r0 = "screenshot_qrcode_share_dialog_click"
                    boolean r0 = r11.equals(r0)
                    if (r0 == 0) goto L30
                    r0 = 2
                L44:
                    r6 = 0
                    switch(r0) {
                        case 0: goto L52;
                        case 1: goto L58;
                        case 2: goto L69;
                        default: goto L48;
                    }
                L48:
                    return
                L49:
                    java.lang.String r0 = "screenshot_qrcode_share_dialog_hide"
                    boolean r0 = r11.equals(r0)
                    if (r0 != 0) goto L52
                    return
                L52:
                    com.tt.miniapp.share.ScreenShotShareManager r0 = com.tt.miniapp.share.ScreenShotShareManager.INSTANCE
                    r0.setSharing(r7)
                    return
                L58:
                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r10.LIZ
                    java.lang.String r0 = "mp_screenshot_share_page_show"
                    com.tt.miniapp.event.Event$Builder r0 = com.tt.miniapp.event.Event.builder(r0, r1, r6, r6)
                    r0.flush()
                    com.tt.miniapp.share.ScreenShotShareManager r0 = com.tt.miniapp.share.ScreenShotShareManager.INSTANCE
                    r0.setSharing(r8)
                    return
                L69:
                    java.lang.String r5 = ""
                    boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: org.json.JSONException -> L89
                    if (r0 != 0) goto L9c
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L89
                    r1.<init>(r12)     // Catch: org.json.JSONException -> L89
                    java.lang.String r0 = "click_area"
                    java.lang.String r5 = r1.optString(r0)     // Catch: org.json.JSONException -> L89
                    java.lang.String r0 = "cancel"
                    boolean r0 = android.text.TextUtils.equals(r5, r0)     // Catch: org.json.JSONException -> L89
                    if (r0 != 0) goto L9c
                    com.tt.option.share.ShareInfoModel r0 = r10.LJIILJJIL     // Catch: org.json.JSONException -> L89
                    r0.shareType = r5     // Catch: org.json.JSONException -> L89
                    goto L9c
                L89:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.bd.ap.m.se.sha.api5"
                    java.lang.String r2 = "opre"
                    java.lang.String r1 = "org/json/JSONException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object[] r0 = new java.lang.Object[r8]
                    r0[r7] = r4
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r9, r0)
                L9c:
                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r10.LIZ
                    java.lang.String r0 = "mp_screenshot_share_page_click"
                    com.tt.miniapp.event.Event$Builder r1 = com.tt.miniapp.event.Event.builder(r0, r1, r6, r6)
                    X.0wiq r0 = new X.0wiq
                    r0.<init>(r5)
                    r1.lazyParamsBuilder(r0)
                    r1.flush()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1806680x0R.onProcessEvent(java.lang.String, java.lang.String):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00fc  */
            @Override // X.AbstractC1806690x0S, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r32, org.json.JSONArray r33) {
                /*
                    Method dump skipped, instructions count: 298
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1806680x0R.onSuccess(java.lang.String, org.json.JSONArray):void");
            }

            {
                super(appContext, shareInfoModel, c493440JGp);
                this.LJIJ = new ShareRequester(appContext);
            }
        };
        if (!r3.LJIJ()) {
            r3.LIZIZ = true;
            r3.LJIILLIIL();
            Activity currentActivity = r3.LIZ.getCurrentActivity();
            C1806720x0V c1806720x0V = new C1806720x0V(r3);
            if (r3.LJIIL() && ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isSupportPictureToken()) {
                final C1807000x0x c1807000x0x = new C1807000x0x(r3, currentActivity, c1806720x0V);
                r3.LJIIJ = new AtomicBoolean(false);
                BdpPool.postMain(1000L, new Runnable() { // from class: X.0x0v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = r3.LJIIJ;
                        if (atomicBoolean != null && !atomicBoolean.get()) {
                            r3.LJIIIIZZ.LIZIZ();
                        }
                    }
                });
                AtomicBoolean atomicBoolean = r3.LJIIIZ;
                if (atomicBoolean != null && atomicBoolean.get()) {
                    r3.LJIILIIL = new InterfaceC1807150x1C() { // from class: X.0x0o
                        @Override // X.InterfaceC1807150x1C
                        public final void LIZ() {
                            AbstractC1806690x0S abstractC1806690x0S = r3;
                            abstractC1806690x0S.LJIILL.LJIIL(abstractC1806690x0S.LJIILJJIL).map(new C1806750x0Y(abstractC1806690x0S, c1807000x0x)).start(null);
                        }
                    };
                    BdpPool.postMain(6000L, new RunnableC1806930x0q(r3));
                    return;
                } else {
                    r3.LJIILL.LJIIL(r3.LJIILJJIL).map(new C1806750x0Y(r3, c1807000x0x)).start(null);
                    return;
                }
            }
            r3.LJIIJJI = new AtomicBoolean(false);
            ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).openShareDialog(currentActivity, r3.LJIILJJIL, c1806720x0V, false);
        }
    }
}
