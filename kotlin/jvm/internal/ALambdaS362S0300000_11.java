package kotlin.jvm.internal;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.TeaEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import com.tt.miniapp.business.ui.MiniAppBasicUiService;
import com.tt.miniapp.jsbridge.DataBuffer;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS362S0300000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS362S0300000_11(ExtendOperateListener extendOperateListener, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener2, NavigateToMiniAppEntity navigateToMiniAppEntity, AppRouterService appRouterService) {
        super(3);
        this.$t = appRouterService;
        this.l0 = extendOperateListener;
        this.l1 = extendOperateListener2;
        this.l2 = navigateToMiniAppEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS362S0300000_11(AtomicBoolean atomicBoolean, JsRuntime jsRuntime, DataBuffer dataBuffer, int i) {
        super(3);
        this.$t = i;
        this.l0 = atomicBoolean;
        this.l2 = jsRuntime;
        this.l1 = dataBuffer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS362S0300000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, MiniAppFileDao miniAppFileDao, int i) {
        super(3);
        this.$t = i;
        this.l1 = webJsFileResult;
        this.l2 = nestWebView;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS362S0300000_11(SchemaInfo schemaInfo, MiniAppMetaRequester miniAppMetaRequester, Ref.LongRef longRef, int i) {
        super(3);
        this.$t = i;
        this.l0 = schemaInfo;
        this.l2 = miniAppMetaRequester;
        this.l1 = longRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS362S0300000_11 aLambdaS362S0300000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        String host;
        String str;
        Flow certain = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        String stackTraceString = "";
        if (miniAppMetaInfo == null) {
            host = "";
        } else {
            try {
                host = Uri.parse(miniAppMetaInfo.getRequestUrl()).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.MiniAppMetaRequester$requestGameMeta$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (host == null) {
                host = "";
            }
        }
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS362S0300000_11.l0;
        TriggerType triggerType = ((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).triggerType;
        if (miniAppMetaInfo == null) {
            str = "fail";
        } else {
            str = "success";
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Ref.LongRef) aLambdaS362S0300000_11.l1).element;
        String curProcessName = ProcessUtil.getCurProcessName(((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).context);
        Intrinsics.checkNotNullExpressionValue(curProcessName, "getCurProcessName(context)");
        if (miniAppMetaInfo == null) {
            stackTraceString = Log.getStackTraceString(th);
        }
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "if (metaInfo == null) Lo…ckTraceString(tr) else \"\"");
        TeaEvent.LIZIZ(schemaInfo, miniAppMetaInfo, triggerType, host, str, jElapsedRealtime, curProcessName, stackTraceString);
        if (miniAppMetaInfo == null) {
            if (th == null) {
                throw new IllegalArgumentException("metaInfo is null");
            }
            throw th;
        }
        return miniAppMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS362S0300000_11 aLambdaS362S0300000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        String host;
        String str;
        Flow certain = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        String stackTraceString = "";
        if (miniAppMetaInfo == null) {
            host = "";
        } else {
            try {
                host = Uri.parse(miniAppMetaInfo.getRequestUrl()).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.MiniAppMetaRequester$requestInteractMeta$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (host == null) {
                host = "";
            }
        }
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS362S0300000_11.l0;
        TriggerType triggerType = ((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).triggerType;
        if (miniAppMetaInfo == null) {
            str = "fail";
        } else {
            str = "success";
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Ref.LongRef) aLambdaS362S0300000_11.l1).element;
        String curProcessName = ProcessUtil.getCurProcessName(((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).context);
        Intrinsics.checkNotNullExpressionValue(curProcessName, "getCurProcessName(context)");
        if (miniAppMetaInfo == null) {
            stackTraceString = Log.getStackTraceString(th);
        }
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "if (metaInfo == null) Lo…ckTraceString(tr) else \"\"");
        TeaEvent.LIZIZ(schemaInfo, miniAppMetaInfo, triggerType, host, str, jElapsedRealtime, curProcessName, stackTraceString);
        if (miniAppMetaInfo == null) {
            if (th == null) {
                throw new IllegalArgumentException("metaInfo is null");
            }
            throw th;
        }
        return miniAppMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS362S0300000_11 aLambdaS362S0300000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((MiniAppViewService) ((MiniAppBasicUiService) aLambdaS362S0300000_11.l2).getContext().getService(MiniAppViewService.class)).getMiniAppView().getCanShowSplashView().set(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("modal resumed, title = ");
        sb.append(((BdpModalConfig) aLambdaS362S0300000_11.l1).title);
        sb.append(" content = ");
        sb.append(((BdpModalConfig) aLambdaS362S0300000_11.l1).content);
        BdpLogger.i("DialogShowEntity TYPE_MODAL", StringBuilderCache.release(sb));
        return super/*com.bytedance.bdp.appbase.ui.contextservice.BasicUiService*/.showModal((BdpModalConfig) aLambdaS362S0300000_11.l1, (BdpShowModalCallback) aLambdaS362S0300000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS362S0300000_11 aLambdaS362S0300000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        AtomicBoolean atomicBoolean = (AtomicBoolean) aLambdaS362S0300000_11.l0;
        DataBuffer dataBuffer = (DataBuffer) aLambdaS362S0300000_11.l1;
        synchronized (atomicBoolean) {
            ByteBuffer cache = dataBuffer.getCache();
            if (cache != null) {
                BufferPool.release(cache);
            }
            atomicBoolean.set(true);
        }
        if (Intrinsics.areEqual(((JsRuntime) aLambdaS362S0300000_11.l2).type, JscType.Tma.INSTANCE)) {
            IBdpService service = BdpManager.getInst().getService(BdpBulletService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(BdpBulletService::class.java)");
            BdpBulletService.DefaultImpls.transmitNative2TmaEvent$default((BdpBulletService) service, ((JsRuntime) aLambdaS362S0300000_11.l2).getAppContext(), ((DataBuffer) aLambdaS362S0300000_11.l1).getEvent(), LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(((DataBuffer) aLambdaS362S0300000_11.l1).getData(), 564)), false, null, 24, null);
        }
        if (th == null) {
            return th2;
        }
        return th;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (r3 != null) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS362S0300000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r6 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto L28
            r6 = r7
            if (r6 != 0) goto L28
            r3 = 0
        L11:
            java.lang.Object r1 = r4.l2
            com.tt.miniapp.view.webcore.NestWebView r1 = (com.tt.miniapp.view.webcore.NestWebView) r1
            java.lang.Object r0 = r4.l0
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r0 = (com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao) r0
            r1.setBizCustomInfo(r0)
            java.lang.Object r2 = r4.l2
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerPathFrameReady suc"
            r2.logInfo(r1, r0)
            return r3
        L28:
            boolean r0 = r6 instanceof com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            if (r0 != 0) goto L4b
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$WEBVIEW r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR
            java.lang.String r1 = "triggerPathFrameReady crash"
            r0 = 0
            r3.<init>(r2, r1, r6, r0)
        L36:
            java.lang.Object r0 = r4.l1
            com.tt.miniapp.view.webcore.WebJsFileResult r0 = (com.tt.miniapp.view.webcore.WebJsFileResult) r0
            com.bytedance.bdp.appbase.chain.AbsentValue<com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent> r0 = r0.finishResult
            r0.setValueIfAbsent(r3)
            java.lang.Object r2 = r4.l2
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerPathFrameReady error:"
            r2.logError(r1, r0, r3)
            return r3
        L4b:
            r3 = r6
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r3
            if (r3 == 0) goto L11
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS362S0300000_11.invoke$6(kotlin.jvm.internal.ALambdaS362S0300000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS362S0300000_11(MiniAppBasicUiService miniAppBasicUiService, BdpModalConfig bdpModalConfig, BdpShowModalCallback bdpShowModalCallback, int i) {
        super(3);
        this.$t = i;
        this.l2 = miniAppBasicUiService;
        this.l1 = bdpModalConfig;
        this.l0 = bdpShowModalCallback;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS362S0300000_11 aLambdaS362S0300000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        String host;
        String str;
        String stackTraceString;
        Flow certain = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        String str2 = "";
        if (miniAppMetaInfo == null) {
            host = "";
        } else {
            try {
                host = Uri.parse(miniAppMetaInfo.getRequestUrl()).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.MiniAppMetaRequester$requestMiniAppMeta$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (host == null) {
                host = "";
            }
        }
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS362S0300000_11.l0;
        TriggerType triggerType = ((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).triggerType;
        if (miniAppMetaInfo == null) {
            str = "fail";
        } else {
            str = "success";
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Ref.LongRef) aLambdaS362S0300000_11.l1).element;
        String curProcessName = ProcessUtil.getCurProcessName(((MiniAppMetaRequester) aLambdaS362S0300000_11.l2).context);
        Intrinsics.checkNotNullExpressionValue(curProcessName, "getCurProcessName(context)");
        if (miniAppMetaInfo != null) {
            stackTraceString = "";
        } else {
            stackTraceString = Log.getStackTraceString(th);
        }
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "if (metaInfo == null) Lo…ckTraceString(tr) else \"\"");
        TeaEvent.LIZIZ(schemaInfo, miniAppMetaInfo, triggerType, host, str, jElapsedRealtime, curProcessName, stackTraceString);
        if (th instanceof ReqParamError) {
            if (miniAppMetaInfo == null) {
                ErrorCode.META meta = ErrorCode.META.META_REQUEST_INVALID_PARAMS;
                String message = th.getMessage();
                if (message != null) {
                    str2 = message;
                }
                throw new ErrorCodeEvent(meta, str2, th, null);
            }
        } else if (miniAppMetaInfo == null) {
            if (th == null) {
                throw new IllegalArgumentException("metaInfo is null");
            }
            throw th;
        }
        return miniAppMetaInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS362S0300000_11 r15, java.lang.Object r16, java.lang.Object r17, java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS362S0300000_11.invoke$3(kotlin.jvm.internal.ALambdaS362S0300000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
