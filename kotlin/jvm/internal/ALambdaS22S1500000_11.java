package kotlin.jvm.internal;

import X.C0IZT;
import android.net.Uri;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsAnnouncementRequester;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.minigame.merge.miniapp.game.social.room.InvitePanelServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS22S1500000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1500000_11 aLambdaS22S1500000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        BdpShareBaseInfo bdpShareBaseInfo = (BdpShareBaseInfo) param.data;
        if (bdpShareBaseInfo != null) {
            BdpLogger.i("InvitePanel", "get default share info success");
            InvitePanelServiceImpl invitePanelServiceImpl = (InvitePanelServiceImpl) aLambdaS22S1500000_11.l5;
            String str = aLambdaS22S1500000_11.s0;
            JSONObject jSONObject = (JSONObject) aLambdaS22S1500000_11.l4;
            JSONObject jSONObject2 = (JSONObject) aLambdaS22S1500000_11.l3;
            String icon = bdpShareBaseInfo.imageUrl;
            if (icon == null) {
                icon = ((IAppInfo) aLambdaS22S1500000_11.l1).getIcon();
            }
            invitePanelServiceImpl.doShowInvitePanel(str, jSONObject, jSONObject2, icon, (OnInvitePanelCallback) aLambdaS22S1500000_11.l2);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get default share info fail ");
        sb.append(param.errInfo.msg);
        BdpLogger.e("InvitePanel", StringBuilderCache.release(sb));
        ((InvitePanelServiceImpl) aLambdaS22S1500000_11.l5).isShowing = false;
        OnInvitePanelCallback onInvitePanelCallback = (OnInvitePanelCallback) aLambdaS22S1500000_11.l2;
        if (onInvitePanelCallback != null) {
            onInvitePanelCallback.onError("share info invalid");
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1500000_11 aLambdaS22S1500000_11, Object obj, Object obj2) throws JSONException, ReqParamError {
        Object agree;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String gameHostUrl = ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).getGameHostUrl(((AbsAnnouncementRequester.ApiMethod) aLambdaS22S1500000_11.l1).getApiName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/mgplatform/api/apps/data/");
        sb.append(((AbsAnnouncementRequester.ApiMethod) aLambdaS22S1500000_11.l1).getApiName());
        String strRelease = StringBuilderCache.release(sb);
        ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).stageStartUp((ReqInfoCollect) aLambdaS22S1500000_11.l3, gameHostUrl, strRelease);
        Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path(strRelease);
        if (Intrinsics.areEqual(aLambdaS22S1500000_11.s0, "GET")) {
            for (Map.Entry entry : ((Map) aLambdaS22S1500000_11.l4).entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod(aLambdaS22S1500000_11.s0);
        if (Intrinsics.areEqual(aLambdaS22S1500000_11.s0, "POST")) {
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry2 : ((Map) aLambdaS22S1500000_11.l2).entrySet()) {
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
            bdpRequest.setData(((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).postJsonToBytes(jSONObject, bdpRequest));
        }
        bdpRequest.setNeedAddCommonParam(true);
        String hostSessionParam = ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).getHostSessionParam();
        if (TextUtils.isEmpty(hostSessionParam)) {
            return new NetResult(null, null, null, ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).createNetErrorInfo(-1, "session is empty", new ReqParamError("session is empty!")));
        }
        bdpRequest.addHeader("x-tma-host-sessionid", hostSessionParam);
        ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).stageRequest((ReqInfoCollect) aLambdaS22S1500000_11.l3, (Map) aLambdaS22S1500000_11.l4, bdpRequest);
        BdpResponse bdpResponseDoRequest = ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).doRequest(((AbsAnnouncementRequester.ApiMethod) aLambdaS22S1500000_11.l1).getApiName(), bdpRequest);
        ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).stageResponse((ReqInfoCollect) aLambdaS22S1500000_11.l3, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
            int i = JSONObjectProtectorUtils.getInt(jSONObject2, "err_no");
            if (i == 0) {
                if (((AbsAnnouncementRequester.ApiMethod) aLambdaS22S1500000_11.l1) == AbsAnnouncementRequester.ApiMethod.GET_ANNOUNCEMENT) {
                    agree = ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).parseAncModelList(jSONObject2.optJSONObject("data"));
                } else {
                    agree = ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).parseAgree(jSONObject2.optJSONObject("data"));
                }
                ErrorCode errorCode = DefLocalErrorCode.success;
                return new NetResult(agree, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            }
            return new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsAnnouncementRequester) aLambdaS22S1500000_11.l5).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_msg"), null, null));
        }
        AbsAnnouncementRequester absAnnouncementRequester = (AbsAnnouncementRequester) aLambdaS22S1500000_11.l5;
        int code = bdpResponseDoRequest.getCode();
        String message = bdpResponseDoRequest.getMessage();
        if (message == null) {
            message = "";
        }
        return new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absAnnouncementRequester.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.tt.miniapp.jsbridge.JsRuntime$exeInJsc$1$runnable$1, java.lang.Runnable] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S1500000_11 aLambdaS22S1500000_11, Object obj, Object obj2) {
        boolean zPost;
        Boolean boolValueOf;
        Flow map = (Flow) obj;
        Object errorCodeEvent = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == null) {
            if (((JsRuntime) aLambdaS22S1500000_11.l5).isReleased().get()) {
                C0IZT EXT_AFTER_RELEASE = C0IZT.h;
                Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE, "EXT_AFTER_RELEASE");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AppContext isDestroyed:");
                BdpAppContext appContext = ((JsRuntime) aLambdaS22S1500000_11.l5).getAppContext();
                if (appContext != null) {
                    boolValueOf = Boolean.valueOf(appContext.isDestroyed());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", exeInJsc v8 is isReleased");
                errorCodeEvent = new ErrorCodeEvent(EXT_AFTER_RELEASE, StringBuilderCache.release(sb), null, null);
            } else {
                BdpHandler mJsThreadHandler = ((JsRuntime) aLambdaS22S1500000_11.l5).getMJsThreadHandler();
                if (mJsThreadHandler == 0) {
                    C0IZT EXT_AFTER_RELEASE2 = C0IZT.h;
                    Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE2, "EXT_AFTER_RELEASE");
                    return new ErrorCodeEvent(EXT_AFTER_RELEASE2, "jsHandler is null, impossible!", null, null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exeInJsc wait js running finish trace:");
                sb2.append(aLambdaS22S1500000_11.s0);
                final PuppetValue<Event> puppetValueSuspendChain = map.suspendChain(StringBuilderCache.release(sb2));
                final JsRuntime jsRuntime = (JsRuntime) aLambdaS22S1500000_11.l5;
                final String str = aLambdaS22S1500000_11.s0;
                final JsEngine.ScopeCallback scopeCallback = (JsEngine.ScopeCallback) aLambdaS22S1500000_11.l1;
                ?? r4 = new Runnable() { // from class: com.tt.miniapp.jsbridge.JsRuntime$exeInJsc$1$runnable$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (DebugUtil.DEBUG) {
                            JsRuntime jsRuntime2 = jsRuntime;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("#exeInJsc trace:");
                            sb3.append(str);
                            jsRuntime2.logInfo("JsRuntime", StringBuilderCache.release(sb3));
                        }
                        HashSet<PuppetValue<Event>> mExeJsSuspendTask = jsRuntime.getMExeJsSuspendTask();
                        JsRuntime jsRuntime3 = jsRuntime;
                        PuppetValue<Event> puppetValue = puppetValueSuspendChain;
                        synchronized (mExeJsSuspendTask) {
                            jsRuntime3.getMExeJsSuspendTask().remove(puppetValue);
                        }
                        JsEngine mJsEngine = jsRuntime.getMJsEngine();
                        if (mJsEngine == null) {
                            PuppetValue<Event> puppetValue2 = puppetValueSuspendChain;
                            C0IZT EXT_AFTER_RELEASE3 = C0IZT.h;
                            Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE3, "EXT_AFTER_RELEASE");
                            puppetValue2.resume(new ErrorCodeEvent(EXT_AFTER_RELEASE3, "exeInJsc jsContext is null, impossibility!", null, null));
                            return;
                        }
                        Event event = jsRuntime.rejectEvalError;
                        if (event != null) {
                            puppetValueSuspendChain.resume(event);
                            return;
                        }
                        try {
                            mJsEngine.run(scopeCallback);
                            puppetValueSuspendChain.resume(null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.j.JsRuntime$exeInJsc$1$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            JsRuntime jsRuntime4 = jsRuntime;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "jsc run error";
                            }
                            jsRuntime4.sendJscRunError(message, "unCaughtScriptError", 0, 1);
                            JsRuntime jsRuntime5 = jsRuntime;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("#exeInJsc (jsc run error) trace:");
                            sb4.append(str);
                            sb4.append(" error:");
                            jsRuntime5.logError("JsRuntime", StringBuilderCache.release(sb4), e);
                            ErrorCode.JSCORE jscore = ErrorCode.JSCORE.JS_LOAD_SCRIPT_ERROR;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("exeInJsc:");
                            sb5.append(str);
                            sb5.append(" error");
                            puppetValueSuspendChain.resume(new ErrorCodeEvent(jscore, StringBuilderCache.release(sb5), e, null));
                        }
                    }
                };
                HashSet<PuppetValue<Event>> mExeJsSuspendTask = ((JsRuntime) aLambdaS22S1500000_11.l5).getMExeJsSuspendTask();
                JsRuntime jsRuntime2 = (JsRuntime) aLambdaS22S1500000_11.l5;
                synchronized (mExeJsSuspendTask) {
                    jsRuntime2.getMExeJsSuspendTask().add(puppetValueSuspendChain);
                }
                if (((Long) aLambdaS22S1500000_11.l4) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("JscTaskAtTime:");
                    sb3.append(aLambdaS22S1500000_11.s0);
                    zPost = mJsThreadHandler.postAtTime(StringBuilderCache.release(sb3), (Runnable) r4, ((Long) aLambdaS22S1500000_11.l4).longValue());
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("JscTask:");
                    sb4.append(aLambdaS22S1500000_11.s0);
                    zPost = mJsThreadHandler.post(StringBuilderCache.release(sb4), r4);
                }
                if (zPost) {
                    ((Ref.ObjectRef) aLambdaS22S1500000_11.l2).element = r4;
                    Function0 function0 = (Function0) aLambdaS22S1500000_11.l3;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return puppetValueSuspendChain.suspend();
                }
                HashSet<PuppetValue<Event>> mExeJsSuspendTask2 = ((JsRuntime) aLambdaS22S1500000_11.l5).getMExeJsSuspendTask();
                JsRuntime jsRuntime3 = (JsRuntime) aLambdaS22S1500000_11.l5;
                synchronized (mExeJsSuspendTask2) {
                    jsRuntime3.getMExeJsSuspendTask().remove(puppetValueSuspendChain);
                }
                return new Exception("jscHandler is exiting");
            }
        }
        return errorCodeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S1500000_11(JsRuntime jsRuntime, JsRuntime jsRuntime2, String str, Long l, Ref.ObjectRef<Runnable> objectRef, Function0<Unit> function0, JsEngine.ScopeCallback scopeCallback) {
        super(2);
        this.$t = scopeCallback;
        this.l5 = jsRuntime;
        this.s0 = jsRuntime2;
        this.l4 = str;
        this.l2 = l;
        this.l3 = objectRef;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S1500000_11(AbsAnnouncementRequester absAnnouncementRequester, AbsAnnouncementRequester absAnnouncementRequester2, AbsAnnouncementRequester.ApiMethod apiMethod, ReqInfoCollect reqInfoCollect, String str, Map<String, String> map, Map<String, ? extends Object> map2) {
        super(2);
        this.$t = map2;
        this.l5 = absAnnouncementRequester;
        this.l1 = absAnnouncementRequester2;
        this.l3 = apiMethod;
        this.s0 = reqInfoCollect;
        this.l4 = str;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1500000_11(InvitePanelServiceImpl invitePanelServiceImpl, String str, JSONObject jSONObject, JSONObject jSONObject2, IAppInfo iAppInfo, OnInvitePanelCallback onInvitePanelCallback, int i) {
        super(2);
        this.$t = i;
        this.l5 = invitePanelServiceImpl;
        this.s0 = str;
        this.l4 = jSONObject;
        this.l3 = jSONObject2;
        this.l1 = iAppInfo;
        this.l2 = onInvitePanelCallback;
    }
}
