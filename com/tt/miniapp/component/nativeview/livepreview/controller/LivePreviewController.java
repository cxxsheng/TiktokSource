package com.tt.miniapp.component.nativeview.livepreview.controller;

import X.C2230191CAk;
import X.C2230211CAm;
import X.C2230221CAn;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.api.LivePreviewWrap;
import com.tt.miniapp.component.nativeview.livepreview.event.LivePreviewEvents;
import com.tt.miniapp.component.nativeview.livepreview.request.LivePreviewRequester;
import com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes43.dex */
public final class LivePreviewController {
    public static final Companion Companion = new Companion();
    public final LivePreviewView livePreviewView;
    public volatile C2230191CAk requestData;
    public final LivePreviewController$requestListener$1 requestListener;
    public final LivePreviewRequester requester;
    public volatile LivePreviewWrap wrap;

    public static final class Companion {
    }

    public final LivePreviewView getLivePreviewView() {
        return this.livePreviewView;
    }

    public final void destroy() {
        this.livePreviewView.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewComponentDestroyedEvent());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[PHI: r5
      0x0049: PHI (r5v3 boolean) = (r5v1 boolean), (r5v4 boolean), (r5v4 boolean) binds: [B:18:0x0032, B:10:0x0023, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.Boolean> getSettings() {
        /*
            r9 = this;
            java.lang.String r6 = "api_LivePreviewController"
            r8 = 0
            r7 = 1
            com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView r0 = r9.livePreviewView     // Catch: java.lang.Exception -> L30
            android.content.Context r2 = r0.getContext()     // Catch: java.lang.Exception -> L30
            java.lang.Enum[] r1 = new java.lang.Enum[r7]     // Catch: java.lang.Exception -> L30
            com.tt.miniapp.settings.keys.Settings r0 = com.tt.miniapp.settings.keys.Settings.BDP_LIVE_FLOW_CARD     // Catch: java.lang.Exception -> L30
            r1[r8] = r0     // Catch: java.lang.Exception -> L30
            org.json.JSONObject r1 = com.tt.miniapp.settings.data.SettingsDAO.getJSONObject(r2, r1)     // Catch: java.lang.Exception -> L30
            if (r1 == 0) goto L20
            java.lang.String r0 = "enable_live_flow_card"
            int r0 = r1.optInt(r0, r7)     // Catch: java.lang.Exception -> L30
            if (r0 != 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            r5 = r0 ^ 1
            if (r1 == 0) goto L49
            java.lang.String r0 = "enable_follow_card"
            int r0 = r1.optInt(r0, r7)     // Catch: java.lang.Exception -> L2e
            if (r0 != 0) goto L49
            goto L4b
        L2e:
            r4 = move-exception
            goto L32
        L30:
            r4 = move-exception
            r5 = 1
        L32:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.com3.na.livepreview.con2.LivePreviewController"
            java.lang.String r0 = "gset1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "getSettings error"
            r1[r8] = r0
            r1[r7] = r4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r1)
        L49:
            r3 = 1
            goto L4c
        L4b:
            r3 = 0
        L4c:
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getSettings, enableLiveFlowCard: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", enableFollowCard: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.livepreview.controller.LivePreviewController.getSettings():kotlin.Pair");
    }

    public final void showLivePreviewPanelLogic(C2230191CAk c2230191CAk) {
        this.livePreviewView.showLivePreviewPanel(c2230191CAk);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tt.miniapp.component.nativeview.livepreview.controller.LivePreviewController$requestListener$1] */
    public LivePreviewController(LivePreviewView livePreviewView) {
        Intrinsics.checkNotNullParameter(livePreviewView, "livePreviewView");
        this.livePreviewView = livePreviewView;
        this.requester = new LivePreviewRequester();
        this.requestListener = new LivePreviewRequester.GetPreviewListener() { // from class: com.tt.miniapp.component.nativeview.livepreview.controller.LivePreviewController$requestListener$1
            @Override // com.tt.miniapp.component.nativeview.livepreview.request.LivePreviewRequester.GetPreviewListener
            public void onSucceed(C2230221CAn getPreviewModel) {
                Long l;
                Long l2;
                Intrinsics.checkNotNullParameter(getPreviewModel, "getPreviewModel");
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSucceed dataModel = ");
                C2230191CAk c2230191CAk = getPreviewModel.LIZIZ;
                if (c2230191CAk != null) {
                    l = c2230191CAk.LIZJ;
                } else {
                    l = null;
                }
                sb.append(l);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.d("api_LivePreviewController", objArr);
                if (!this.this$0.isParamValid(getPreviewModel)) {
                    return;
                }
                this.this$0.requestData = getPreviewModel.LIZIZ;
                C2230191CAk c2230191CAk2 = getPreviewModel.LIZIZ;
                if (c2230191CAk2 != null && (l2 = c2230191CAk2.LIZJ) != null && l2.longValue() == 1 && this.this$0.getSettings().getFirst().booleanValue()) {
                    LivePreviewController livePreviewController = this.this$0;
                    C2230191CAk c2230191CAk3 = getPreviewModel.LIZIZ;
                    Intrinsics.checkNotNull(c2230191CAk3);
                    livePreviewController.showLivePreviewPanelLogic(c2230191CAk3);
                    return;
                }
                LivePreviewController livePreviewController2 = this.this$0;
                C2230191CAk c2230191CAk4 = getPreviewModel.LIZIZ;
                Intrinsics.checkNotNull(c2230191CAk4);
                livePreviewController2.showFollowPanelLogic(c2230191CAk4);
            }

            @Override // com.tt.miniapp.component.nativeview.livepreview.request.LivePreviewRequester.GetPreviewListener
            public void onError(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request error: ");
                sb.append(i);
                sb.append(", ");
                sb.append(msg);
                BdpLogger.e("api_LivePreviewController", StringBuilderCache.release(sb));
                if (10000 <= i && (i < 11001 || i == 28005063 || i == 28005061)) {
                    LivePreviewView.EventSubscriber eventsSubscriber = this.this$0.getLivePreviewView().getEventsSubscriber();
                    String str = String.format("server error (code = %d, msg = %s)", Arrays.copyOf(new Object[]{Integer.valueOf(i), msg}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    eventsSubscriber.onEvent(new LivePreviewEvents.OnPreviewErrorEvent(6, str));
                    return;
                }
                this.this$0.getLivePreviewView().getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewErrorEvent(5, "network error"));
            }
        };
    }

    public final void openSchema(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RouterService routerService = (RouterService) this.livePreviewView.getLivePreviewComponent().getMiniAppContext().getService(RouterService.class);
        Uri uri = Uri.parse(it);
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        routerService.openSchema(new RouterService.OpenSchemaEntity(uri, true, true), new ExtendOperateListener<OpenSchemaError>() { // from class: com.tt.miniapp.component.nativeview.livepreview.controller.LivePreviewController.openSchema.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
                BdpLogger.i("api_LivePreviewController", "openSchema success");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openSchema fail, ");
                sb.append(operateResult.getErrMsg());
                BdpLogger.e("api_LivePreviewController", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
            }

            public void onBusinessError(OpenSchemaError failType, ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openSchema fail, ");
                sb.append(failType);
                sb.append(", ");
                sb.append(operateResult.getErrMsg());
                BdpLogger.e("api_LivePreviewController", StringBuilderCache.release(sb));
            }
        });
    }

    public final void request(LivePreviewWrap wrap) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.wrap = wrap;
        MiniAppContext miniAppContext = this.livePreviewView.getLivePreviewComponent().getMiniAppContext();
        String appId = miniAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(appId);
        LivePreviewRequester livePreviewRequester = this.requester;
        String str = wrap.awemeId;
        Intrinsics.checkNotNullExpressionValue(str, "wrap.awemeId");
        String appId2 = BdpAppInfoUtil.getInstance().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId2, "getInstance().appId");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(appId2);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        livePreviewRequester.getPreview(miniAppContext, str, appId, jLongValue, 2L, "", deviceId, BdpAppInfoUtil.getInstance().getDevicePlatform(), BdpAppInfoUtil.getInstance().getVersionCode(), new WeakReference<>(this.requestListener));
    }

    public final void showFollowPanelLogic(C2230191CAk c2230191CAk) {
        boolean z;
        String str;
        LivePreviewWrap livePreviewWrap = this.wrap;
        if (livePreviewWrap != null && livePreviewWrap.showDefaultFollowBtn) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showFollowPanelLogic: not show follow btn, ");
            sb.append(this.wrap);
            BdpLogger.i("api_LivePreviewController", StringBuilderCache.release(sb));
            this.livePreviewView.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewErrorEvent(17, "anchor is not live, and showDefaultFollowBtn is false"));
            return;
        }
        if (!getSettings().getSecond().booleanValue()) {
            BdpLogger.i("api_LivePreviewController", "showFollowPanelLogic: not show follow btn, due to settings");
            this.livePreviewView.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewErrorEvent(18, "anchor is not streaming, and follow card is not allowed to show"));
            return;
        }
        C2230211CAm c2230211CAm = c2230191CAk.LIZLLL;
        if (c2230211CAm != null && (str = c2230211CAm.LIZJ) != null) {
            this.livePreviewView.showFollowPanel(str);
        }
    }

    public final boolean isParamValid(C2230221CAn c2230221CAn) {
        C2230211CAm c2230211CAm;
        String str;
        C2230191CAk c2230191CAk;
        C2230211CAm c2230211CAm2;
        String str2;
        C2230191CAk c2230191CAk2;
        C2230211CAm c2230211CAm3;
        String str3;
        C2230191CAk c2230191CAk3;
        C2230211CAm c2230211CAm4;
        String str4;
        String str5;
        C2230191CAk c2230191CAk4;
        String str6;
        C2230191CAk c2230191CAk5 = c2230221CAn.LIZIZ;
        if (c2230191CAk5 == null) {
            BdpLogger.e("api_LivePreviewController", "onSucceed dataModel is null");
            LivePreviewView.EventSubscriber eventsSubscriber = this.livePreviewView.getEventsSubscriber();
            String str7 = String.format("server error (code = %d, msg = %s)", Arrays.copyOf(new Object[]{0, "data is null"}, 2));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            eventsSubscriber.onEvent(new LivePreviewEvents.OnPreviewErrorEvent(6, str7));
            return false;
        }
        Intrinsics.checkNotNull(c2230191CAk5);
        Long l = c2230191CAk5.LIZJ;
        if (l != null && l.longValue() == 1) {
            C2230191CAk c2230191CAk6 = c2230221CAn.LIZIZ;
            if (c2230191CAk6 == null || (str5 = c2230191CAk6.LIZIZ) == null || str5.length() == 0 || (c2230191CAk4 = c2230221CAn.LIZIZ) == null || (str6 = c2230191CAk4.LIZ) == null || str6.length() == 0) {
                BdpLogger.e("api_LivePreviewController", "onSucceed previewurl or roomurl is null");
                LivePreviewView.EventSubscriber eventsSubscriber2 = this.livePreviewView.getEventsSubscriber();
                String str8 = String.format("server error (code = %d, msg = %s)", Arrays.copyOf(new Object[]{0, "previewurl or roomurl is null"}, 2));
                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                eventsSubscriber2.onEvent(new LivePreviewEvents.OnPreviewErrorEvent(6, str8));
                return false;
            }
        } else {
            C2230191CAk c2230191CAk7 = c2230221CAn.LIZIZ;
            if (c2230191CAk7 == null || c2230191CAk7.LIZLLL == null || c2230191CAk7 == null || (c2230211CAm = c2230191CAk7.LIZLLL) == null || (str = c2230211CAm.LIZ) == null || str.length() == 0 || (c2230191CAk = c2230221CAn.LIZIZ) == null || (c2230211CAm2 = c2230191CAk.LIZLLL) == null || (str2 = c2230211CAm2.LIZIZ) == null || str2.length() == 0 || (c2230191CAk2 = c2230221CAn.LIZIZ) == null || (c2230211CAm3 = c2230191CAk2.LIZLLL) == null || (str3 = c2230211CAm3.LIZJ) == null || str3.length() == 0 || (c2230191CAk3 = c2230221CAn.LIZIZ) == null || (c2230211CAm4 = c2230191CAk3.LIZLLL) == null || (str4 = c2230211CAm4.LIZLLL) == null || str4.length() == 0) {
                BdpLogger.e("api_LivePreviewController", "onSucceed anchorinfo or anchorinfo's field is null");
                LivePreviewView.EventSubscriber eventsSubscriber3 = this.livePreviewView.getEventsSubscriber();
                String str9 = String.format("server error (code = %d, msg = %s)", Arrays.copyOf(new Object[]{0, "anchorinfo or anchorinfo's field is null"}, 2));
                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                eventsSubscriber3.onEvent(new LivePreviewEvents.OnPreviewErrorEvent(6, str9));
                return false;
            }
        }
        return true;
    }
}
