package com.ss.android.ugc.push.permission_dialog;

import X.C0HDD;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C15ER;
import X.C15G0;
import X.C15GR;
import X.C385001Uv;
import X.InterfaceC20532515Fw;
import android.app.Activity;
import android.text.TextUtils;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment;
import com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment;
import com.ss.android.ugc.push.permission_dialog.modelview.UnSelectDialogFragment;
import com.ss.android.ugc.push.permission_dialog.optionalview.OptionalDialogFragment;
import com.ss.android.ugc.push.permission_dialog.popview.AfterCommentPushGuideTrigger;
import com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.unionview.UnselectUnionDialogFragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PushPermissionDialogManager {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
    public static final TransmitHandler LIZIZ;
    public static final ConcurrentHashMap<String, IBasePushPermissionLoadStrategy<IPushPermissionGuideData>> LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PushPermissionDialogManager_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    public static void LIZ() {
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        PitayaCoreFactory.getCore(strValueOf).registerMessageHandler("permission_trigger", new PitayaMessageSuccessHandler());
        PitayaCoreFactory.getCore(strValueOf).registerMessageHandler("permission_trigger_failed", new PitayaMessageFailedHandler());
        PitayaCoreFactory.getCore(strValueOf).registerMessageHandler("permission_trigger_check", new PTYMessageHandler() { // from class: com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$init$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("push", C0HDD.LIZJ(ApplicationHolder.getApplication()));
                jSONObject.put("result", jSONObject2);
                return jSONObject;
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        callScope.getCallResult();
    }

    public static final class PitayaMessageSuccessHandler implements PTYMessageHandler {
        private final JSONObject getOnMessageResult(boolean z) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", z);
            return jSONObject;
        }

        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) throws JSONException, NumberFormatException {
            boolean z;
            String strOptString;
            long j;
            Intrinsics.checkNotNullParameter(message, "message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage() called with: message = ");
            sb.append(message);
            CrashlyticsWrapper.log(4, "PushPermission", StringBuilderCache.release(sb));
            String str = "";
            final String strOptString2 = message.optString("pitaya_trace_id", "");
            final JSONObject jSONObjectOptJSONObject = message.optJSONObject(MiPushMessage.KEY_EXTRA);
            message.optString(MiPushMessage.KEY_EXTRA);
            JSONObject jSONObjectOptJSONObject2 = message.optJSONObject("origin_track_params");
            if (jSONObjectOptJSONObject != null) {
                String strOptString3 = jSONObjectOptJSONObject.optString("permission_scene", "");
                Intrinsics.checkNotNull(strOptString3);
                final PermissionScene permissionSceneLIZ = C15ER.LIZ(strOptString3);
                final IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = PushPermissionDialogManager.LIZJ.get(permissionSceneLIZ.getScene());
                if (iBasePushPermissionLoadStrategy != null) {
                    if (PushGuideReverseExperiment.LIZ()) {
                        IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> pushPermissionUIComponentLoadListener = iBasePushPermissionLoadStrategy.getPushPermissionUIComponentLoadListener();
                        if (pushPermissionUIComponentLoadListener != null) {
                            pushPermissionUIComponentLoadListener.onLoadFailed(FailedType.REVERSE_EXPERIMENT);
                        }
                        Intrinsics.checkNotNull(strOptString2);
                        reportDialogPullResult(strOptString2, 2, jSONObjectOptJSONObject, "in push guide reverse experiment.");
                    } else {
                        if (!popViewTrigger(permissionSceneLIZ, jSONObjectOptJSONObject)) {
                            if (jSONObjectOptJSONObject2 == null) {
                                strOptString = null;
                            } else {
                                try {
                                    strOptString = jSONObjectOptJSONObject2.optString("event_author_id");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus32", "createEventAuthorId", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log(4, "PushPermission", "supply event_author_id failed, " + e.getMessage());
                                }
                            }
                            String strOptString4 = jSONObjectOptJSONObject.optString("int_feature64");
                            if (strOptString4 != null) {
                                str = strOptString4;
                            }
                            if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject = new JSONObject();
                                if (strOptString == null) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(strOptString);
                                }
                                jSONObject.put("event_author_id", j);
                                jSONObjectOptJSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                            ExecutorService executorService = PushPermissionDialogManager.LIZ;
                            PushPermissionDialogManager.LJ(permissionSceneLIZ, iBasePushPermissionLoadStrategy.getPermissionType(), new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>(iBasePushPermissionLoadStrategy, this, strOptString2, jSONObjectOptJSONObject, permissionSceneLIZ) { // from class: X.15Dh
                                public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> LIZ;
                                public final /* synthetic */ PushPermissionDialogManager.PitayaMessageSuccessHandler LIZIZ;
                                public final /* synthetic */ String LIZJ;
                                public final /* synthetic */ JSONObject LIZLLL;

                                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                                public final void onLoadSucceed(IPushPermissionGuideData uiComponent) throws JSONException {
                                    Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                                    PushPermissionDialogManager.PitayaMessageSuccessHandler pitayaMessageSuccessHandler = this.LIZIZ;
                                    String str2 = this.LIZJ;
                                    Intrinsics.checkNotNull(str2);
                                    PushPermissionDialogManager.PitayaMessageSuccessHandler.reportDialogPullResult$default(pitayaMessageSuccessHandler, str2, 0, this.LIZLLL, null, 8, null);
                                    IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> iPushPermissionUIGuideLoadListener = this.LIZ;
                                    if (iPushPermissionUIGuideLoadListener != null) {
                                        iPushPermissionUIGuideLoadListener.onLoadSucceed(uiComponent);
                                    }
                                }

                                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                                public final void onLoadFailed(FailedType failedType) throws JSONException {
                                    Intrinsics.checkNotNullParameter(failedType, "failedType");
                                    PushPermissionDialogManager.PitayaMessageSuccessHandler pitayaMessageSuccessHandler = this.LIZIZ;
                                    String str2 = this.LIZJ;
                                    Intrinsics.checkNotNull(str2);
                                    PushPermissionDialogManager.PitayaMessageSuccessHandler.reportDialogPullResult$default(pitayaMessageSuccessHandler, str2, 1, this.LIZLLL, null, 8, null);
                                    IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> iPushPermissionUIGuideLoadListener = this.LIZ;
                                    if (iPushPermissionUIGuideLoadListener != null) {
                                        iPushPermissionUIGuideLoadListener.onLoadFailed(failedType);
                                    }
                                }

                                {
                                    this.LIZIZ = this;
                                    this.LIZJ = strOptString2;
                                    this.LIZLLL = jSONObjectOptJSONObject;
                                    this.LIZ = iBasePushPermissionLoadStrategy.getPushPermissionUIComponentLoadListener();
                                }
                            }, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, "pitaya");
                        }
                        z = true;
                    }
                } else {
                    Intrinsics.checkNotNull(strOptString2);
                    reportDialogPullResult(strOptString2, 2, jSONObjectOptJSONObject, "permission strategy is null");
                }
                z = false;
            } else {
                z = false;
            }
            return getOnMessageResult(z);
        }

        private final boolean popViewTrigger(PermissionScene permissionScene, JSONObject jSONObject) {
            ComponentActivity componentActivity;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger by popview, permission=");
            sb.append(permissionScene.getScene());
            CrashlyticsWrapper.log(4, "PushPermission", StringBuilderCache.release(sb));
            if (!PushGuidePopViewExperiment.LIZ() || !Intrinsics.areEqual(permissionScene.getScene(), PermissionScene.SCENE_AFTER_COMMENT.getScene())) {
                return false;
            }
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) validTopActivity) == null) {
                return false;
            }
            AfterCommentPushGuideTrigger afterCommentPushGuideTrigger = AfterCommentPushGuideTrigger.LIZ;
            afterCommentPushGuideTrigger.getClass();
            PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(afterCommentPushGuideTrigger)}, new ALambdaS838S0100000_7(jSONObject, 1086));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), afterCommentPushGuideTrigger);
            return true;
        }

        private final void reportDialogPullResult(String str, int i, JSONObject jSONObject, String str2) throws JSONException {
            CrashlyticsWrapper.log("PushPermission", "reportDialogPullResult() called with: pitayaTraceId = " + str + ", pullSucceed = " + i + ", extraStr = " + jSONObject + ", message = " + str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pitaya_trace_id", str);
            jSONObject2.put("pull_success", i);
            jSONObject2.put("pull_type", "pull_permission");
            jSONObject2.put("msg", str2);
            jSONObject2.put("ext_str", jSONObject);
            jSONObject2.put("event_type", jSONObject.optString("event_type"));
            jSONObject2.put("surface", jSONObject.optString("surface"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pitaya_pull", jSONObject2, "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager", "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$PitayaMessageSuccessHandler", "reportDialogPullResult", "(Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;)V", "0");
        }

        public static /* synthetic */ void reportDialogPullResult$default(PitayaMessageSuccessHandler pitayaMessageSuccessHandler, String str, int i, JSONObject jSONObject, String str2, int i2, Object obj) throws JSONException {
            if ((i2 & 8) != 0) {
                str2 = "";
            }
            pitayaMessageSuccessHandler.reportDialogPullResult(str, i, jSONObject, str2);
        }
    }

    public static final class PitayaMessageFailedHandler implements PTYMessageHandler {
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) throws JSONException {
            IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> pushPermissionUIComponentLoadListener;
            Intrinsics.checkNotNullParameter(message, "message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage() called with: message = ");
            sb.append(message);
            CrashlyticsWrapper.log(4, "PushPermission", StringBuilderCache.release(sb));
            String strOptString = message.optString("permission_scene");
            String strOptString2 = message.optString("message");
            Intrinsics.checkNotNull(strOptString);
            IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = PushPermissionDialogManager.LIZJ.get(C15ER.LIZ(strOptString).getScene());
            if (iBasePushPermissionLoadStrategy != null) {
                pushPermissionUIComponentLoadListener = iBasePushPermissionLoadStrategy.getPushPermissionUIComponentLoadListener();
            } else {
                pushPermissionUIComponentLoadListener = null;
            }
            FailedType failedType = FailedType.PITAYA_FAILED;
            Intrinsics.checkNotNull(strOptString2);
            failedType.setReason(strOptString2);
            if (pushPermissionUIComponentLoadListener != null) {
                pushPermissionUIComponentLoadListener.onLoadFailed(failedType);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", true);
            return jSONObject;
        }
    }

    public static void LJFF(C15G0 subscribeGuideRequest, InterfaceC20532515Fw requestCallback) {
        Intrinsics.checkNotNullParameter(subscribeGuideRequest, "subscribeGuideRequest");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1(subscribeGuideRequest, requestCallback, null), 3, null);
    }

    public static void LIZJ(PermissionScene permissionScene, IBasePushPermissionLoadStrategy pushPermissionLoadStrategy) {
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        Intrinsics.checkNotNullParameter(pushPermissionLoadStrategy, "pushPermissionLoadStrategy");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            LIZJ.put(permissionScene.getScene(), pushPermissionLoadStrategy);
        } else {
            callScope.getCallResult();
        }
    }

    public static DialogFragment LIZIZ(IPushPermissionGuideData pushPermissionGuideData, C15GR c15gr) {
        Object obj;
        DialogFragment unSelectDialogFragment;
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        Map<String, Object> extraData = pushPermissionGuideData.getExtraData();
        Object obj2 = null;
        if (extraData != null) {
            obj = extraData.get("layout_type");
        } else {
            obj = null;
        }
        if (pushPermissionGuideData.LJJJLL()) {
            GoogleUnionDialogFragment.Companion.getClass();
            Map<String, Object> extraData2 = pushPermissionGuideData.getExtraData();
            if (extraData2 != null) {
                obj2 = extraData2.get("layout_type");
            }
            if (obj2 instanceof Number) {
                if (((Number) obj2).intValue() == 0) {
                    unSelectDialogFragment = new OptionUnionDialogFragment();
                } else {
                    unSelectDialogFragment = new UnselectUnionDialogFragment();
                }
            } else {
                unSelectDialogFragment = new UnSelectDialogFragment();
            }
        } else if ((!pushPermissionGuideData.getLayoutInfo().isEmpty()) && pushPermissionGuideData.LJJIIZ() != 2 && !pushPermissionGuideData.LJJJLL()) {
            unSelectDialogFragment = new DynamicDialogFragment();
        } else if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 2 || iIntValue != 3) {
                    unSelectDialogFragment = new UnSelectDialogFragment();
                } else {
                    unSelectDialogFragment = new CenterPermissionDialogFragment();
                }
            } else {
                unSelectDialogFragment = new OptionalDialogFragment();
            }
        } else {
            unSelectDialogFragment = new UnSelectDialogFragment();
        }
        if (unSelectDialogFragment instanceof BasePermissionDialogFragment) {
            BasePermissionDialogFragment.setDialogParams$default((BasePermissionDialogFragment) unSelectDialogFragment, pushPermissionGuideData, c15gr, null, 4, null);
        } else {
            if (unSelectDialogFragment instanceof CenterPermissionDialogFragment) {
                ((CenterPermissionDialogFragment) unSelectDialogFragment).setDialogParams(pushPermissionGuideData, c15gr);
                return unSelectDialogFragment;
            }
            if (unSelectDialogFragment instanceof DynamicDialogFragment) {
                BasePermissionDynamicFragment.setDialogParams$default((BasePermissionDynamicFragment) unSelectDialogFragment, pushPermissionGuideData, c15gr, null, 4, null);
                return unSelectDialogFragment;
            }
            if (unSelectDialogFragment instanceof BaseUnionDialogFragment) {
                BaseUnionDialogFragment.setDialogParams$default((BaseUnionDialogFragment) unSelectDialogFragment, pushPermissionGuideData, c15gr, null, 4, null);
                return unSelectDialogFragment;
            }
        }
        return unSelectDialogFragment;
    }

    public static void LIZLLL(PermissionScene permissionScene, PermissionType permissionType, IBasePushPermissionLoadStrategy pushPermissionLoadStrategy, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(pushPermissionLoadStrategy, "pushPermissionLoadStrategy");
        LJ(permissionScene, permissionType, pushPermissionLoadStrategy.getPushPermissionUIComponentLoadListener(), jSONObject, new JSONObject(), "default");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(PermissionScene permissionScene, PermissionType permissionType, final IPushPermissionUIGuideLoadListener iPushPermissionUIGuideLoadListener, JSONObject jSONObject, JSONObject jSONObject2, String triggerMode) {
        T tOptString;
        T tOptJSONArray;
        T tOptString2;
        boolean z;
        boolean zOptBoolean;
        T t2;
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(triggerMode, "triggerMode");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strOptString = null;
        if (jSONObject != null) {
            tOptString = jSONObject.optString("single_scene");
        } else {
            tOptString = 0;
        }
        objectRef.element = tOptString;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (jSONObject != null) {
            tOptJSONArray = jSONObject.optJSONArray("single_scene_list");
        } else {
            tOptJSONArray = 0;
        }
        objectRef2.element = tOptJSONArray;
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        if (jSONObject != null) {
            tOptString2 = jSONObject.optString("open_all_scene");
        } else {
            tOptString2 = 0;
        }
        objectRef3.element = tOptString2;
        if (jSONObject != null) {
            jSONObject.remove("single_scene_list");
            jSONObject.remove("single_scene");
            jSONObject.remove("open_all_scene");
        }
        if (!TextUtils.isEmpty((CharSequence) objectRef.element) || ((t2 = objectRef2.element) != 0 && ((JSONArray) t2).length() > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("force_request", false);
        } else {
            zOptBoolean = false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (C0HDD.LIZJ(appContextManager.getApplicationContext()) && !z && !zOptBoolean) {
            LIZIZ.post(new Runnable() { // from class: X.15Do
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> iPushPermissionUIGuideLoadListener2 = iPushPermissionUIGuideLoadListener;
                    if (iPushPermissionUIGuideLoadListener2 != null) {
                        iPushPermissionUIGuideLoadListener2.onLoadFailed(FailedType.NOTIFICATION_ENABLE);
                    }
                }
            });
            CrashlyticsWrapper.log("PushPermission", "notification has enable");
            return;
        }
        if (!C0HDD.LIZJ(appContextManager.getApplicationContext()) && z && !zOptBoolean) {
            if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("single_scene_support_out_notify", "com/ss/android/ugc/awemepushapi/settings/SingleSceneSupportOutNotifyExperiment", "default", false)) {
                LIZIZ.post(new Runnable() { // from class: X.15Dp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> iPushPermissionUIGuideLoadListener2 = iPushPermissionUIGuideLoadListener;
                        if (iPushPermissionUIGuideLoadListener2 != null) {
                            iPushPermissionUIGuideLoadListener2.onLoadFailed(FailedType.NOTIFICATION_DISABLE);
                        }
                    }
                });
                return;
            } else {
                objectRef.element = null;
                objectRef3.element = null;
                objectRef2.element = null;
            }
        }
        if (jSONObject != null && jSONObject.optInt("enable_skip_permission_fc") == 1 && PushGuideReverseExperiment.LIZ() && iPushPermissionUIGuideLoadListener != null) {
            iPushPermissionUIGuideLoadListener.onLoadFailed(FailedType.REVERSE_EXPERIMENT);
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("toast_enable");
        }
        boolean zAreEqual = true ^ Intrinsics.areEqual(strOptString, "0");
        if (jSONObject != null) {
            jSONObject.remove("toast_enable");
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PushPermissionDialogManager$tryLoadPushPermissionGuideData$3(permissionType, z, objectRef, objectRef2, jSONObject, permissionScene, triggerMode, zAreEqual, jSONObject2, iPushPermissionUIGuideLoadListener, objectRef3, null), 3, null);
    }
}
