package com.bytedance.ies.argus.api;

import X.AbstractC1522570pcC;
import X.AbstractC1523920peN;
import X.AbstractC1523960peR;
import X.AbstractC1524220per;
import X.C01P8;
import X.C03BY;
import X.C1520960pZb;
import X.C1522460pc1;
import X.C1522490pc4;
import X.C1523330pdQ;
import X.C1523860peH;
import X.C1523870peI;
import X.C1523900peL;
import X.C1524030peY;
import X.C1524050pea;
import X.C1524150pek;
import X.C1524190peo;
import X.C1524950pg2;
import X.C362301Mc;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.aspect.ArgusWebDefaultDelegateKt;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusMonitor;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.base.ArgusServiceManager;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusContainerType;
import com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.plugin.ISecurePlugin;
import com.bytedance.ies.argus.plugin.PluginManager;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusWebDelegate extends AbstractC1523960peR<WebView> {
    public final C1523860peH LIZIZ = new C1523860peH();

    @Override // X.AbstractC1523960peR
    public final AbstractC1522570pcC LIZLLL() {
        return this.LIZIZ;
    }

    public final SecLinkPluginHandler LJI() {
        List<String> listLIZ;
        PluginManager value = PluginManager.LIZLLL.getValue();
        ArgusContainerDelegate argusContainerDelegate = this.LIZ;
        if (argusContainerDelegate == null) {
            argusContainerDelegate = new ArgusContainerDelegate();
        }
        String str = argusContainerDelegate.LIZ.LIZIZ;
        value.getClass();
        ISecurePlugin<?> iSecurePlugin = value.LIZJ.get(SecLinkPluginHandler.class);
        if (iSecurePlugin != null) {
            Object value2 = iSecurePlugin.LIZ.getValue();
            C362301Mc c362301Mc = value.LIZ;
            if (c362301Mc != null && (listLIZ = c362301Mc.LIZ()) != null && listLIZ.contains(value2)) {
                return null;
            }
            SecLinkPluginHandler secLinkPluginHandlerLIZ = iSecurePlugin.LIZ(str);
            if (!(secLinkPluginHandlerLIZ instanceof AbstractC1524220per)) {
                return null;
            }
            return secLinkPluginHandlerLIZ;
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        List<String> listEmptyList;
        List<String> listEmptyList2;
        C01P8 c01p8LIZ;
        C01P8 c01p8LIZ2;
        Intrinsics.checkNotNullParameter(this, "delegate");
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        C1524150pek c1524150pek = C1522490pc4.LIZ().LJIIIZ;
        if (c1524150pek == null || (c01p8LIZ2 = c1524150pek.LIZ()) == null || (listEmptyList = c01p8LIZ2.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!(!listEmptyList.isEmpty())) {
            return false;
        }
        String str = this.LIZIZ.LIZJ;
        if (str == null) {
            ArgusContainerDelegate argusContainerDelegate = this.LIZ;
            if (argusContainerDelegate == null) {
                argusContainerDelegate = new ArgusContainerDelegate();
            }
            str = argusContainerDelegate.LIZ.LIZJ;
            if (str == null) {
                return false;
            }
        }
        C1524150pek c1524150pek2 = C1522490pc4.LIZ().LJIIIZ;
        if (c1524150pek2 == null || (c01p8LIZ = c1524150pek2.LIZ()) == null || (listEmptyList2 = c01p8LIZ.LIZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList2.contains(str)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1523960peR
    public final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(R.id.a30, Boolean.TRUE);
    }

    public final void LJIIIZ(BaseBridgeCall<JSONObject> bridgeCall, C1520960pZb authResult) {
        Intrinsics.checkNotNullParameter(bridgeCall, "bridgeCall");
        Intrinsics.checkNotNullParameter(authResult, "authResult");
        if (LJIIIIZZ()) {
            String methodName = bridgeCall.getMethodName();
            AuthBridgeAccess authBridgeAccess = authResult.LJII;
            if (authBridgeAccess == null) {
                authBridgeAccess = AuthBridgeAccess.UNKNOWN;
            }
            AspectContext aspectContext = new AspectContext(ArgusContainerAspect.JSB_CALL, new C1522460pc1(methodName, authBridgeAccess, bridgeCall.getNamespace(), ArgusContainerType.WEB));
            C1523330pdQ c1523330pdQ = aspectContext.LJIIJ;
            ArgusReportPlatform argusReportPlatform = ArgusReportPlatform.ONLY_TEA;
            c1523330pdQ.getClass();
            Intrinsics.checkNotNullParameter(argusReportPlatform, "<set-?>");
            c1523330pdQ.LIZLLL = argusReportPlatform;
            c1523330pdQ.LIZJ = new ALambdaS862S0100000_31(authResult, 153);
            aspectContext.LJI = this.LIZIZ;
            ArgusMonitor.LIZIZ(aspectContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1524030peY<C1524050pea> LJII(WebView webView, C1523870peI c1523870peI) {
        T tLJI;
        ArgusWebViewAspect argusWebViewAspect = ArgusWebViewAspect.LOAD_URL;
        BaseEventCenter.VerifyHandler verifyHandlerLJ = LJ(argusWebViewAspect, c1523870peI);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
        aspectContext.LJ = false;
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
        AspectContext.Companion.TraceStage traceStage = AspectContext.Companion.TraceStage.START;
        aspectContext.LIZJ(traceType, traceStage, null);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
        verifyHandlerLJ.LIZIZ();
        if (c1523870peI.LJIIIZ) {
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZJ().LIZIZ.getValue(), null, null, new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1(this, c1523870peI, null), 3, null);
            BaseEventCenter baseEventCenterLIZJ = LIZJ();
            ArgusContainerAspect aspect = ArgusContainerAspect.CONTAINER_CREATED;
            baseEventCenterLIZJ.getClass();
            Intrinsics.checkNotNullParameter(aspect, "aspect");
            Deferred<?> deferred = baseEventCenterLIZJ.LIZLLL.get(aspect);
            if (deferred != null) {
                CommonUtils.LIZ.getClass();
                if (CommonUtils.LJII(deferred)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aspect);
                    sb.append(" await time out, give up execute");
                    C1524950pg2.LIZJ("BaseEventCenter", StringBuilderCache.release(sb));
                    Lazy lazy = ArgusMonitor.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    C03BY.LIZIZ("event", "aspect_await_timeout", jSONObject);
                    C03BY.LIZIZ("sec_event", aspect.getStringValue(), jSONObject);
                    C03BY.LIZIZ("msg", "await time out, give up execute", jSONObject);
                    ArgusMonitor.LIZJ(jSONObject);
                }
            }
        }
        if (LJIIIIZZ()) {
            Lazy<ArgusServiceManager> lazy2 = ArgusServiceManager.LIZIZ;
            Iterator<AbstractC1523920peN> it = C1523900peL.LIZ().LIZ.iterator();
            while (it.hasNext()) {
                AbstractC1523920peN next = it.next();
                next.LIZ();
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext3 = verifyHandlerLJ.LIZIZ;
                AspectContext.Companion.TraceType traceType2 = AspectContext.Companion.TraceType.SERVICE_VERIFY;
                aspectContext3.LIZJ(traceType2, AspectContext.Companion.TraceStage.START, "host_inject");
                next.LIZJ(webView, c1523870peI.LIZJ, verifyHandlerLJ.LIZIZ());
                verifyHandlerLJ.LIZIZ.LIZLLL("host_inject", verifyHandlerLJ.LIZIZ().toString(), new C1524190peo(2));
                verifyHandlerLJ.LIZIZ.LIZJ(traceType2, AspectContext.Companion.TraceStage.END, "host_inject");
                if (verifyHandlerLJ.LIZIZ().LIZIZ()) {
                    break;
                }
            }
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext4 = verifyHandlerLJ.LIZIZ;
            AspectContext.Companion.TraceType traceType3 = AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY;
            aspectContext4.LIZJ(traceType3, AspectContext.Companion.TraceStage.START, "");
            LIZIZ(aspectContext2);
            verifyHandlerLJ.LIZIZ.LIZJ(traceType3, AspectContext.Companion.TraceStage.END, "");
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Deferred task = BuildersKt__Builders_commonKt.async$default((CoroutineScope) LIZJ().LIZIZ.getValue(), null, null, new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1(verifyHandlerLJ, webView, c1523870peI, this, objectRef, aspectContext2, null), 3, null);
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext5 = verifyHandlerLJ.LIZIZ;
            AspectContext.Companion.TraceType traceType4 = AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY;
            aspectContext5.LIZJ(traceType4, traceStage, "");
            LIZIZ(aspectContext2);
            C1524050pea c1524050pea = aspectContext2.LIZIZ().LIZIZ;
            if (c1524050pea != null) {
                tLJI = c1524050pea.LJI();
            } else {
                tLJI = 0;
            }
            objectRef.element = tLJI;
            verifyHandlerLJ.LIZIZ.LIZJ(traceType4, AspectContext.Companion.TraceStage.END, "");
            if (verifyHandlerLJ.LIZIZ().LJIIIZ) {
                Intrinsics.checkNotNullParameter(task, "task");
                ((ArrayList) verifyHandlerLJ.LIZJ).add(task);
                aspectContext2.LIZIZ().LIZ("service_async", ProfileManager.VERSION);
            } else {
                CommonUtils.LIZ.getClass();
                CommonUtils.LJII(task);
            }
        }
        if (!verifyHandlerLJ.LIZIZ().LIZIZ()) {
            if (c1523870peI.LJII) {
                Function0<String> function0LIZIZ = ArgusWebDefaultDelegateKt.LIZIZ(this, aspectContext2);
                if (function0LIZIZ != null) {
                    ((ArrayList) verifyHandlerLJ.LIZJ).add(BuildersKt__Builders_commonKt.async$default(verifyHandlerLJ.LJ.LIZ(), null, null, new ArgusWebDelegate$innerVerifyLoadUrl$lambda$12$lambda$11$lambda$8$$inlined$setAsyncReportAwaitTask$1(null, function0LIZIZ, this), 3, null));
                }
            } else if (c1523870peI.LJIIIIZZ || StringsKt__StringsKt.contains$default((CharSequence) c1523870peI.LIZIZ(), (CharSequence) "    window.reactId = ", false, 2, (Object) null)) {
                C1523330pdQ c1523330pdQ = aspectContext2.LJIIJ;
                ArgusReportPlatform argusReportPlatform = ArgusReportPlatform.NONE;
                c1523330pdQ.getClass();
                Intrinsics.checkNotNullParameter(argusReportPlatform, "<set-?>");
                c1523330pdQ.LIZLLL = argusReportPlatform;
            }
        }
        Lazy<ArgusServiceManager> lazy3 = ArgusServiceManager.LIZIZ;
        CopyOnWriteArrayList<AbstractC1523920peN> copyOnWriteArrayList = C1523900peL.LIZ().LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            ((ArrayList) verifyHandlerLJ.LIZJ).add(BuildersKt__Builders_commonKt.async$default(verifyHandlerLJ.LJ.LIZ(), null, null, new ArgusWebDelegate$innerVerifyLoadUrl$lambda$12$lambda$11$$inlined$setAsyncReportAwaitTask$1(null, copyOnWriteArrayList, this, argusWebViewAspect, verifyHandlerLJ), 3, null));
        }
        verifyHandlerLJ.LIZIZ.LIZJ(AspectContext.Companion.TraceType.ASPECT_VERIFY, AspectContext.Companion.TraceStage.END, null);
        verifyHandlerLJ.LIZ(null);
        C1524030peY<C1524050pea> c1524030peYLIZIZ = verifyHandlerLJ.LIZIZ();
        this.LIZIZ.LJIIJ(c1523870peI, c1524030peYLIZIZ);
        return c1524030peYLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String, kotlin.coroutines.Continuation, kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final C1524030peY<C1524050pea> LJIIJ(WebView webView, C1523870peI params) {
        Boolean boolValueOf;
        Function0<String> function0LIZIZ;
        String strLJII;
        Pair<C1523870peI, ? extends C1524030peY<?>> pair;
        C1523870peI first;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(params, "params");
        ArgusWebViewAspect argusWebViewAspect = ArgusWebViewAspect.WEB_REDIRECT;
        C1523870peI c1523870peI = this.LIZIZ.LJII;
        Object obj = 0;
        if (c1523870peI != null) {
            boolValueOf = Boolean.valueOf(c1523870peI.LJIIIZ());
        } else {
            boolValueOf = null;
        }
        this.LIZIZ.LJIIJ(params, null);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (pair = this.LIZIZ.LJI) != null && (first = pair.getFirst()) != null && (first.LJIIIZ() || Intrinsics.areEqual(first.LJIIIIZZ(), "grey_secLink"))) {
            params.LJIIJJI = "grey_secLink";
            C1524030peY<C1524050pea> c1524030peY = new C1524030peY<>(null, 3);
            C1524030peY.LJFF(c1524030peY, ArgusWebLoadVerifyReason.REDIRECT_LAST_URL_IS_SEC_LINK_PAGE, null, 6);
            return c1524030peY;
        }
        BaseEventCenter.VerifyHandler verifyHandlerLJ = LJ(argusWebViewAspect, params);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
        aspectContext.LJ = false;
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
        AspectContext.Companion.TraceStage traceStage = AspectContext.Companion.TraceStage.START;
        aspectContext.LIZJ(traceType, traceStage, null);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
        verifyHandlerLJ.LIZIZ();
        if (LJIIIIZZ()) {
            Lazy<ArgusServiceManager> lazy = ArgusServiceManager.LIZIZ;
            Iterator<AbstractC1523920peN> it = C1523900peL.LIZ().LIZ.iterator();
            while (it.hasNext()) {
                AbstractC1523920peN next = it.next();
                next.LIZ();
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext3 = verifyHandlerLJ.LIZIZ;
                AspectContext.Companion.TraceType traceType2 = AspectContext.Companion.TraceType.SERVICE_VERIFY;
                aspectContext3.LIZJ(traceType2, AspectContext.Companion.TraceStage.START, "host_inject");
                next.LIZLLL(webView, params.LIZJ, verifyHandlerLJ.LIZIZ());
                verifyHandlerLJ.LIZIZ.LIZLLL("host_inject", verifyHandlerLJ.LIZIZ().toString(), new C1524190peo(2));
                verifyHandlerLJ.LIZIZ.LIZJ(traceType2, AspectContext.Companion.TraceStage.END, "host_inject");
                if (verifyHandlerLJ.LIZIZ().LIZIZ()) {
                    break;
                }
            }
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext4 = verifyHandlerLJ.LIZIZ;
            AspectContext.Companion.TraceType traceType3 = AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY;
            aspectContext4.LIZJ(traceType3, AspectContext.Companion.TraceStage.START, "");
            LIZIZ(aspectContext2);
            verifyHandlerLJ.LIZIZ.LIZJ(traceType3, AspectContext.Companion.TraceStage.END, "");
        } else {
            Deferred task = BuildersKt__Builders_commonKt.async$default((CoroutineScope) LIZJ().LIZIZ.getValue(), null, null, new ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1(verifyHandlerLJ, webView, params, null), 3, null);
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext5 = verifyHandlerLJ.LIZIZ;
            AspectContext.Companion.TraceType traceType4 = AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY;
            aspectContext5.LIZJ(traceType4, traceStage, "");
            LIZIZ(aspectContext2);
            verifyHandlerLJ.LIZIZ.LIZJ(traceType4, AspectContext.Companion.TraceStage.END, "");
            if (verifyHandlerLJ.LIZIZ().LJIIIZ) {
                Intrinsics.checkNotNullParameter(task, "task");
                ((ArrayList) verifyHandlerLJ.LIZJ).add(task);
                aspectContext2.LIZIZ().LIZ("service_async", ProfileManager.VERSION);
                obj = null;
            } else {
                CommonUtils.LIZ.getClass();
                CommonUtils.LJII(task);
                obj = null;
            }
        }
        if (verifyHandlerLJ.LIZIZ().LIZIZ()) {
            C1524050pea c1524050pea = verifyHandlerLJ.LIZIZ().LIZIZ;
            if (c1524050pea != null && (strLJII = c1524050pea.LJII()) != null && strLJII.length() > 0) {
                ArgusWebDefaultDelegateKt.LIZ(this, strLJII);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("检测到跳转存在安全风险，已被拦截: ");
                sb.append(params.LIZJ);
                final String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                final WebView webViewLJIIIZ = this.LIZIZ.LJIIIZ();
                if (webViewLJIIIZ != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ArgusWebDefaultDelegateKt_showBlockToast");
                    transmitHandler.post(new Runnable() { // from class: X.0E3y
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String b = "命中安全拦截";

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(webViewLJIIIZ.getContext()).setTitle(this.b).setMessage(msg).setPositiveButton("确认", (DialogInterface.OnClickListener) null));
                        }
                    });
                }
            }
        } else if (params.LJII && (function0LIZIZ = ArgusWebDefaultDelegateKt.LIZIZ(this, aspectContext2)) != null) {
            ((ArrayList) verifyHandlerLJ.LIZJ).add(BuildersKt__Builders_commonKt.async$default(verifyHandlerLJ.LJ.LIZ(), obj, obj, new ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$lambda$20$lambda$19$$inlined$setAsyncReportAwaitTask$1(obj, function0LIZIZ, this), 3, obj));
        }
        Lazy<ArgusServiceManager> lazy2 = ArgusServiceManager.LIZIZ;
        CopyOnWriteArrayList<AbstractC1523920peN> copyOnWriteArrayList = C1523900peL.LIZ().LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            ((ArrayList) verifyHandlerLJ.LIZJ).add(BuildersKt__Builders_commonKt.async$default(verifyHandlerLJ.LJ.LIZ(), obj, obj, new ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$$inlined$setAsyncReportAwaitTask$1(obj, copyOnWriteArrayList, this, argusWebViewAspect, verifyHandlerLJ), 3, obj));
        }
        if (params.LJIIIIZZ) {
            C1523330pdQ c1523330pdQ = aspectContext2.LJIIJ;
            ArgusReportPlatform argusReportPlatform = ArgusReportPlatform.NONE;
            c1523330pdQ.getClass();
            Intrinsics.checkNotNullParameter(argusReportPlatform, "<set-?>");
            c1523330pdQ.LIZLLL = argusReportPlatform;
        }
        verifyHandlerLJ.LIZIZ.LIZJ(AspectContext.Companion.TraceType.ASPECT_VERIFY, AspectContext.Companion.TraceStage.END, obj);
        verifyHandlerLJ.LIZ(obj);
        C1524030peY<C1524050pea> c1524030peYLIZIZ = verifyHandlerLJ.LIZIZ();
        this.LIZIZ.LJIIJ(params, c1524030peYLIZIZ);
        return c1524030peYLIZIZ;
    }
}
