package com.ss.android.ugc.aweme.web;

import X.C0VTH;
import X.C1347040l35;
import X.C1350250l8G;
import X.C1520340pYb;
import X.C1551950qNa;
import X.C1571180qsb;
import X.C1572750qv8;
import X.C16NV;
import X.C276700Am9;
import X.C530740Kkv;
import X.C811500Vlh;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.ui.VideoPlayActivity;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.web.jsbridge.CalendarJsMethod;
import com.ss.android.ugc.aweme.web.jsbridge.WithDrawVerifyMethod;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AmeJsMessageHandlerServiceImpl implements IAmeJsMessageHandlerService {
    public static AmeJsMessageHandlerServiceImpl createNewServiceImplInstanceForSPI() {
        return new AmeJsMessageHandlerServiceImpl();
    }

    public List<String> getSafeHosts(List<String> list) {
        return C1520340pYb.LIZ(list, false);
    }

    public static IAmeJsMessageHandlerService createIAmeJsMessageHandlerServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAmeJsMessageHandlerService.class, z);
        if (serviceFromMap != null) {
            return (IAmeJsMessageHandlerService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.web.IAmeJsMessageHandlerService
    public boolean isSafeDomain(String str, List<String> list) {
        Iterator<String> it = getSafeHosts(list).iterator();
        while (it.hasNext()) {
            if (C276700Am9.LIZ(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.web.IAmeJsMessageHandlerService
    public void registerJavaMethod(DMTJsBridge dMTJsBridge, final WeakReference<Context> weakReference) {
        final IESJsBridge iesJsBridge = dMTJsBridge.getIesJsBridge();
        GameCenterServiceImpl.LIZIZ().registerJavaMethod(dMTJsBridge, weakReference);
        CalendarJsMethod calendarJsMethod = new CalendarJsMethod(iesJsBridge);
        calendarJsMethod.attach(weakReference);
        dMTJsBridge.registerJavaMethod("zmCert", new C1572750qv8(weakReference, iesJsBridge));
        C530740Kkv c530740Kkv = new C530740Kkv(iesJsBridge);
        c530740Kkv.attach(weakReference);
        dMTJsBridge.registerJavaMethod("faceVerification", c530740Kkv);
        dMTJsBridge.registerJavaMethod("zmCertForThirdParty", new C1572750qv8(weakReference, iesJsBridge) { // from class: X.0qN1
            @Override // X.C1572750qv8
            public final int LIZIZ() {
                return R.string.__res_0x7f11681f;
            }

            @Override // X.C1572750qv8
            public final String LIZLLL() {
                return "zmCertForThirdParty";
            }

            @Override // X.C1572750qv8
            @Subscribe
            public void onVerifyEvent(C1271350j50 c1271350j50) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 1);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isPassed", true);
                    jSONObject.put("_raw", jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.zhi1", "buarg", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                LJ(jSONObject);
                EventBusWrapper.unregister(this);
            }
        });
        dMTJsBridge.registerJavaMethod("syncCertificationStatus", new IJavaMethod() { // from class: X.0qNY
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                AccountProxyService.userService().queryUser("CertificationMethod_call");
                JSONObject jSONObject2 = jsMsg.params;
                jSONObject2.optInt("result", 0);
                jSONObject2.optInt("type", 0);
                EventBusWrapper.post(new C1551940qNZ(0));
            }
        });
        dMTJsBridge.registerJavaMethod("communityDisciplineInvite", new C811500Vlh());
        dMTJsBridge.registerJavaMethod("showLocationSelect", new C1571180qsb(iesJsBridge));
        dMTJsBridge.registerJavaMethod("finishLiveAgreement", new IJavaMethod() { // from class: X.19CS
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                if (jsMsg.params.has("agreement") && JSONObjectProtectorUtils.getInt(jsMsg.params, "agreement") == 0) {
                    LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                    LiveVerifyChecklist liveVerifyChecklist = C1420670mxq.LJI.LIZ;
                    if (liveVerifyChecklist != null) {
                        liveVerifyChecklist.live_agreement = true;
                    }
                    SharePrefCacheItem<Boolean> sharePrefCacheItemLiveAgreement = SharePrefCache.inst().liveAgreement();
                    Boolean bool = Boolean.TRUE;
                    sharePrefCacheItemLiveAgreement.LIZLLL(bool, false);
                    SharePrefCache.inst().liveAnswer().LIZLLL(bool, false);
                    EventBusWrapper.post(new C1551940qNZ());
                    EventBusWrapper.post(new C1420630mxm());
                }
                jsMsg.needCallback = false;
            }
        });
        dMTJsBridge.registerJavaMethod("finishLiveAnswer", new IJavaMethod() { // from class: X.19CR
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                if (jsMsg.params.has("answer") && JSONObjectProtectorUtils.getBoolean(jsMsg.params, "answer")) {
                    LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                    LiveVerifyChecklist liveVerifyChecklist = C1420670mxq.LJI.LIZ;
                    if (liveVerifyChecklist != null) {
                        liveVerifyChecklist.live_answer = true;
                    }
                    SharePrefCache.inst().liveAnswer().LIZLLL(Boolean.TRUE, false);
                    EventBusWrapper.post(new C1420630mxm());
                }
                jsMsg.needCallback = false;
            }
        });
        BaseCommonJavaMethod baseCommonJavaMethod = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0l3A
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                String strOptString2;
                Activity previous;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("playAddr");
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString3 = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    arrayList.add(strOptString3);
                }
                JSONArray jSONArrayOptJSONArray2 = params.optJSONArray("coverImage");
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString4 = jSONArrayOptJSONArray2.optString(i2);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    arrayList2.add(strOptString4);
                }
                boolean zOptBoolean = params.optBoolean("loop", true);
                String videoId = params.optString("videoId");
                String md5 = params.optString("videoMd5");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("logParams");
                if (jSONObjectOptJSONObject != null) {
                    strOptString2 = jSONObjectOptJSONObject.optString("enter_from");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    strOptString = jSONObjectOptJSONObject.optString("video_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                } else {
                    strOptString = "";
                    strOptString2 = "";
                }
                Context context = this.mContextRef.get();
                if ((context instanceof Activity) && (previous = (Activity) context) != null) {
                    String playAddrString = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String coverImageString = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    Intrinsics.checkNotNull(videoId);
                    Intrinsics.checkNotNull(md5);
                    Intrinsics.checkNotNullParameter(previous, "previous");
                    Intrinsics.checkNotNullParameter(playAddrString, "playAddrString");
                    Intrinsics.checkNotNullParameter(coverImageString, "coverImageString");
                    Intrinsics.checkNotNullParameter(videoId, "videoId");
                    Intrinsics.checkNotNullParameter(md5, "md5");
                    Intent intent = new Intent(previous, (Class<?>) VideoPlayActivity.class);
                    intent.putExtra("play_addr_string", playAddrString);
                    intent.putExtra("cover_image_string", coverImageString);
                    intent.putExtra("loop", zOptBoolean);
                    intent.putExtra("video_id", videoId);
                    intent.putExtra("video_md5", md5);
                    intent.putExtra("enter_from", strOptString2);
                    intent.putExtra("video_type", strOptString);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(previous, intent, 2020);
                }
            }
        };
        baseCommonJavaMethod.attach(weakReference);
        dMTJsBridge.registerJavaMethod("playVideo", baseCommonJavaMethod);
        dMTJsBridge.registerJavaMethod("openHalfDialog", new BaseCommonJavaMethod(weakReference, iesJsBridge) { // from class: X.0hXA
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = weakReference;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r13, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r14) {
                /*
                    r12 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.ref.WeakReference<android.content.Context> r0 = r12.a
                    r5 = 0
                    if (r0 == 0) goto L15
                    java.lang.Object r5 = r0.get()
                    android.content.Context r5 = (android.content.Context) r5
                L15:
                    java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                    android.app.Activity r5 = (android.app.Activity) r5
                    com.google.gson.JsonParser r1 = new com.google.gson.JsonParser
                    r1.<init>()
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r13)
                    com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.parse(r1, r0)
                    com.google.gson.JsonObject r2 = r0.getAsJsonObject()
                    java.lang.String r0 = "height"
                    com.google.gson.JsonElement r0 = r2.get(r0)
                    int r0 = r0.getAsInt()
                    int r6 = com.ss.android.ugc.aweme.base.utils.UnitUtils.csspx2px(r5, r0)
                    java.lang.String r0 = "schema"
                    com.google.gson.JsonElement r0 = r2.get(r0)
                    java.lang.String r7 = r0.getAsString()
                    java.lang.String r0 = "getAsString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                    java.lang.String r0 = "borderRadius"
                    com.google.gson.JsonElement r1 = r2.get(r0)
                    if (r1 == 0) goto L79
                    boolean r0 = r1.isJsonNull()
                    if (r0 != 0) goto L79
                    int r0 = r1.getAsInt()
                    int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.csspx2px(r5, r0)
                L60:
                    float r8 = (float) r0
                    r9 = 1
                    java.lang.String r0 = "bgColor"
                    com.google.gson.JsonElement r1 = r2.get(r0)
                    if (r1 == 0) goto L80
                    boolean r0 = r1.isJsonNull()
                    if (r0 != 0) goto L80
                    java.lang.String r0 = r1.getAsString()
                    int r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                    goto L81
                L79:
                    r0 = 4620693217682128896(0x4020000000000000, double:8.0)
                    int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                    goto L60
                L80:
                    r10 = -1
                L81:
                    java.lang.String r0 = "animation_type"
                    com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.UnsupportedOperationException -> L94
                    if (r0 == 0) goto La3
                    int r0 = r0.getAsInt()     // Catch: java.lang.UnsupportedOperationException -> L94
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.UnsupportedOperationException -> L94
                    if (r0 == 0) goto La3
                    goto La5
                L94:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.fe.met.ope157"
                    java.lang.String r2 = "ganity"
                    java.lang.String r1 = "java/lang/UnsupportedOperationException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                La3:
                    r11 = 0
                    goto La9
                La5:
                    int r11 = r0.intValue()
                La9:
                    com.ss.android.ugc.aweme.commerce.profile.UserDataDialog r4 = new com.ss.android.ugc.aweme.commerce.profile.UserDataDialog
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1211930hXA.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        });
        dMTJsBridge.registerJavaMethod("closeHalfDialog", new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0cqD
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                EventBusWrapper.post(new C1016600cS7(jSONObject));
            }
        });
        dMTJsBridge.registerJavaMethod("appSetting", new C1350250l8G(iesJsBridge));
        dMTJsBridge.registerJavaMethod("rebindPhoneSucceed", new IJavaMethod(weakReference) { // from class: X.0L1n
            public final WeakReference<Context> a;

            {
                this.a = weakReference;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(final JsMsg jsMsg, JSONObject jSONObject) {
                final Context contextLIZJ = C537890KwS.LIZJ(this.a);
                if (contextLIZJ != null) {
                    final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0VUH
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message message) {
                            JSONObject jSONObject2;
                            if (message.what == 0) {
                                Object obj = message.obj;
                                if (obj instanceof User) {
                                    AccountProxyService.userService().updateCurUser((User) message.obj, "rebind_phone_succeed_js_method");
                                } else if (obj instanceof UserResponse) {
                                    AccountProxyService.userService().updateCurUser(((UserResponse) message.obj).getUser(), "rebind_phone_succeed_js_method");
                                }
                                JsMsg jsMsg2 = jsMsg;
                                if (jsMsg2 != null && (jSONObject2 = jsMsg2.params) != null && jSONObject2.optInt("target") == 1) {
                                    C540480L1n c540480L1n = this.f2337t;
                                    Context context = contextLIZJ;
                                    c540480L1n.getClass();
                                    Intent intent = new Intent(context, (Class<?>) SettingAccountAndSafetyActivity.class);
                                    intent.putExtra("KEY_EXTRA_REFRESH_USER_INFO", true);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                                    return;
                                }
                                C540480L1n c540480L1n2 = this.f2337t;
                                Context context2 = contextLIZJ;
                                c540480L1n2.getClass();
                                Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context2);
                                mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
                                mainActivityIntent.putExtra("route_cid", "RebindPhoneSuccessEventMethod_gotoMainActivity");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, mainActivityIntent);
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "RebindPhoneSuccessEventMethod_call_handler");
                    C19512111Fk.LIZIZ.queryProfileResponseWithDoubleId(transmitHandler, AccountProxyService.userService().getCurUserId(), AccountProxyService.userService().getCurSecUserId(), null, 0, -1);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("checkInstalledApps", new IJavaMethod(weakReference) { // from class: X.0KwT
            public final WeakReference<Context> a;

            {
                this.a = weakReference;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                JSONArray jSONArray = new JSONArray();
                Context contextLIZJ = C537890KwS.LIZJ(this.a);
                JSONObject jSONObject2 = jsMsg.params;
                if (jSONObject2 != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("app_ids");
                    if (jSONArrayOptJSONArray.length() > 0) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (!TextUtils.isEmpty(strOptString) && ToolUtils.isInstalledApp(contextLIZJ, strOptString)) {
                                jSONArray.put(strOptString);
                            }
                        }
                    }
                }
                jSONObject.put("code", 0);
                jSONObject.put("response", jSONArray);
            }
        });
        dMTJsBridge.registerJavaMethod("thirdPartyAuth", new C0VTH(weakReference, iesJsBridge));
        dMTJsBridge.registerJavaMethod("downloadCardAD", new C16NV(weakReference, iesJsBridge));
        dMTJsBridge.registerJavaMethod("withdrawVerify", new WithDrawVerifyMethod(weakReference, dMTJsBridge));
        C1551950qNa c1551950qNa = new C1551950qNa(iesJsBridge);
        c1551950qNa.attach(weakReference);
        dMTJsBridge.registerJavaMethod("updateAppVersion", c1551950qNa);
        dMTJsBridge.registerJavaMethod("calendar", calendarJsMethod);
        dMTJsBridge.registerJavaMethod("openSms", new IJavaMethod(weakReference) { // from class: X.0Vvu
            public final WeakReference<Context> a;

            {
                Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                this.a = weakReference;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
            /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void call(com.bytedance.ies.web.jsbridge.JsMsg r6, org.json.JSONObject r7) {
                /*
                    r5 = this;
                    r4 = 0
                    if (r6 == 0) goto L59
                    org.json.JSONObject r1 = r6.params
                    if (r1 == 0) goto L59
                    java.lang.String r0 = "phone_number"
                    java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)
                Ld:
                    org.json.JSONObject r1 = r6.params
                    if (r1 == 0) goto L17
                    java.lang.String r0 = "sms_content"
                    java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)
                L17:
                    java.lang.ref.WeakReference<android.content.Context> r0 = r5.a
                    java.lang.Object r3 = r0.get()
                    android.content.Context r3 = (android.content.Context) r3
                    if (r3 == 0) goto L6d
                    boolean r1 = android.text.TextUtils.isEmpty(r2)
                    java.lang.String r0 = "smsto:"
                    if (r1 != 0) goto L54
                    java.lang.String r0 = O.O.C(r0, r2)
                    android.net.Uri r1 = android.net.Uri.parse(r0)
                L31:
                    android.content.Intent r2 = new android.content.Intent
                    java.lang.String r0 = "android.intent.action.SENDTO"
                    r2.<init>(r0, r1)
                    java.lang.String r1 = android.provider.Telephony.Sms.getDefaultSmsPackage(r3)
                    java.lang.String r0 = "sms_body"
                    r2.putExtra(r0, r4)
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 != 0) goto L4a
                    r2.setPackage(r1)
                L4a:
                    boolean r0 = r3 instanceof android.app.Activity
                    if (r0 != 0) goto L5d
                    r0 = 268435456(0x10000000, float:2.5243549E-29)
                    r2.addFlags(r0)
                    goto L5d
                L54:
                    android.net.Uri r1 = android.net.Uri.parse(r0)
                    goto L31
                L59:
                    r2 = r4
                    if (r6 == 0) goto L17
                    goto Ld
                L5d:
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r2)     // Catch: android.content.ActivityNotFoundException -> L61
                    return
                L61:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.web.j.ope152"
                    java.lang.String r2 = "shtsms"
                    java.lang.String r1 = "android/content/ActivityNotFoundException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L6d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C817830Vvu.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
            }
        });
        dMTJsBridge.registerJavaMethod("isSmsAvailable", new BaseCommonJavaMethod(weakReference, iesJsBridge) { // from class: X.0Kep
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = weakReference;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                PackageManager packageManager;
                Context context = this.a.get();
                if (context != null && (packageManager = context.getPackageManager()) != null && packageManager.hasSystemFeature("android.hardware.telephony")) {
                    if (iReturn != null) {
                        iReturn.onSuccess(new JSONObject());
                    }
                } else {
                    if (iReturn == null) {
                        return;
                    }
                    iReturn.onFailed(-1, "Phone does not have available SMS app");
                }
            }
        });
        C1347040l35 c1347040l35 = new C1347040l35(iesJsBridge);
        c1347040l35.attach(weakReference);
        dMTJsBridge.registerJavaMethod("openDouyinCutsameFn", c1347040l35);
        dMTJsBridge.registerJavaMethod("shakeShakeSwitch", new BaseCommonJavaMethod() { // from class: X.0Vsx
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    return;
                }
                Keva.getRepo("shake_shake").storeBoolean("shake_shake_switch_on", JSONObjectProtectorUtils.getBoolean(jSONObject, "shake_shake_switch_on"));
            }
        });
    }
}
