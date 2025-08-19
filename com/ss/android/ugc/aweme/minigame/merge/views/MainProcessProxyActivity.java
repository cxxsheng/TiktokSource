package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1807390x1a;
import X.C1810020x5p;
import X.C1810030x5q;
import X.C1810070x5u;
import X.C1810090x5w;
import X.C1838710xq6;
import X.C486280IvP;
import X.C491450J8y;
import X.C764900Tsj;
import X.C775080ULv;
import X.InterfaceC502390JgI;
import Y.ADListenerS717S0100000_35;
import Y.AObjectS514S0100000_35;
import Y.ARunnableS371S0100000_35;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.view.ImmersedStatusBarHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.hostmethod.open.OpenPlatformMethodManager;
import com.ss.android.ugc.aweme.miniapp.im.BdpAuthPrivateMsgImpl;
import com.ss.android.ugc.aweme.miniapp.social.InvitePanelCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppUtils;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.MiniAppShareState;
import com.ss.android.ugc.aweme.minigame.merge.social.AwemeGroupPermissionCallbackProcessor;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.model.event.VideoPublishResponseExtra;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.appbrandimpl.MiniAppRedundantServiceImpl;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.BaseNavBarUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MainProcessProxyActivity extends FragmentActivity {
    public static int p;
    public int a;
    public AsyncIpcHandler b;
    public Dialog d;
    public String e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public String j;
    public String k;
    public boolean l;
    public boolean c = true;

    /* renamed from: m, reason: collision with root package name */
    public final Object f11265m = new Object();
    public volatile boolean n = false;
    public final C1807390x1a o = new OnMicroShareEventListener() { // from class: X.0x1a
        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogClick(String str, String str2) {
            OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogHide(String str) {
            OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogShow(String str) {
            OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onFail(String str, List list) {
            onFail(str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onCancel(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onCancel", str);
            if (this.LIZ.b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", false);
                bundle.putBoolean("proxy_cancel", true);
                bundle.putString("proxy_final_result", str);
                this.LIZ.b.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 18));
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onFail(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onFail", str);
            if (this.LIZ.b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", false);
                bundle.putString("proxy_final_result", str);
                this.LIZ.b.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 18));
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onSuccess(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onSuccess", str);
            if (this.LIZ.b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                bundle.putString("proxy_final_result", str);
                this.LIZ.b.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 18));
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onItemClick(String str, boolean z) {
            BdpLogger.i("MainProcessProxyActivity", "onItemClick", str, Boolean.valueOf(z));
            if (this.LIZ.b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                bundle.putBoolean("isItemClick", true);
                bundle.putString("proxy_final_result", str);
                bundle.putBoolean("canCallback", z);
                this.LIZ.b.callback(bundle);
            }
            if (!Objects.equals(str, "chat_mergeIM")) {
                BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 18));
            }
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onSuccess(String str, List<Object> list) {
            BdpLogger.i("MainProcessProxyActivity", "onSuccess", str, list);
            if (this.LIZ.b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str);
                JSONObject jSONObjectMapAnyToShareResult = ContactShareHelper.INSTANCE.mapAnyToShareResult(list);
                if (jSONObjectMapAnyToShareResult.length() > 0) {
                    Iterator<String> itKeys = jSONObjectMapAnyToShareResult.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JsonUtils.safePutObj(jSONObjectSafeToJsonObj, next, jSONObjectMapAnyToShareResult.opt(next));
                    }
                }
                bundle.putString("proxy_final_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                if (list != null) {
                    bundle.putInt("proxy_event_extra", list.size());
                    for (int i = 0; i < list.size(); i++) {
                        IMContact iMContact = (IMContact) list.get(i);
                        iMContact.getDisplayAvatar();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("proxy_event_extra");
                        sb.append(i);
                        bundle.putSerializable(StringBuilderCache.release(sb), iMContact);
                    }
                }
                this.LIZ.b.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 18));
        }
    };

    /* JADX WARN: Type inference failed for: r12v10, types: [X.0Tsk] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String stringExtra;
        IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin;
        boolean z;
        JSONObject jSONObject;
        String strOptString;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.a = getIntent().getIntExtra("proxy_type", 0);
        this.e = getIntent().getStringExtra("micro_app_id");
        this.f = getIntent().getStringExtra("client_key");
        this.i = getIntent().getBooleanExtra("is_from_game", false);
        this.j = getIntent().getStringExtra("creation_id");
        this.l = getIntent().getBooleanExtra("isHalfPage", false);
        long longExtra = getIntent().getLongExtra("call_time", System.currentTimeMillis());
        if (bundle != null) {
            int i = bundle.getInt("proxy_type");
            String string = bundle.getString("from_app_id");
            String string2 = bundle.getString("creationId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSaveInstanceState not null,maybe recreate, savedProxyType = ");
            sb.append(i);
            sb.append(" savedFromAppId = ");
            sb.append(string);
            sb.append(" savedCreationId = ");
            sb.append(string2);
            BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - longExtra > 1000) {
                this.e = string;
                this.j = string2;
                this.a = i;
                BdpLogger.i("MainProcessProxyActivity", "mostly recreate from publish page,try finish it ");
                finish();
                return;
            }
        }
        try {
            configWindow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.vie3.mai3", "com_ss_android_ugc_aweme_minigame_merge_views_MainProcessProxyActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MainProcessProxyActivity", th);
        }
        final IMiniGameBaseLibDepend baseLibDepend = MiniGameService.inst().getBaseLibDepend();
        if (baseLibDepend != null) {
            p++;
            baseLibDepend.register("video_publish", new EventBusCallback() { // from class: X.0x5l
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback
                public void onEvent(MpCommonEvent mpCommonEvent) throws JSONException {
                    boolean z2;
                    String str;
                    if (this.LIZIZ.b != null) {
                        C1810020x5p.LIZ(mpCommonEvent);
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                        Serializable extra = mpCommonEvent.getExtra();
                        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        if (extra instanceof MpCommonEvent.VideoPublishExtra) {
                            MpCommonEvent.VideoPublishExtra videoPublishExtra = (MpCommonEvent.VideoPublishExtra) extra;
                            String usedStickerId = videoPublishExtra.getUsedStickerId();
                            String shareBgmId = videoPublishExtra.getShareBgmId();
                            int shareBgmResultStatusCode = videoPublishExtra.getShareBgmResultStatusCode();
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                if (!TextUtils.isEmpty(shareBgmId)) {
                                    jSONObject2.put("shareWithBgmId", shareBgmId);
                                }
                                jSONObject2.put("shareWithShareBgmStatusCode", shareBgmResultStatusCode);
                                if (usedStickerId != null && (str = this.LIZIZ.k) != null && usedStickerId.contains(str)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                jSONObject2.put("shareWithStickId", z2);
                                jSONObject2.put("extra_privateType", videoPublishExtra.getIsPrivateShare());
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                bundle2.putString("extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.MainProcessProxyActivity$1", "oe", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onEvent_publishResult: usedStickerId=");
                            sb2.append(usedStickerId);
                            sb2.append(", shareStickerId=");
                            sb2.append(this.LIZIZ.k);
                            AppBrandLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb2));
                        }
                        this.LIZIZ.b.callback(bundle2);
                        MainProcessProxyActivity mainProcessProxyActivity = this.LIZIZ;
                        mpCommonEvent.isSuccess();
                        mainProcessProxyActivity.getClass();
                        MainProcessProxyActivity mainProcessProxyActivity2 = this.LIZIZ;
                        int i2 = mainProcessProxyActivity2.a;
                        if (i2 != 2 && i2 != 1 && i2 != 23) {
                            IMiniGameBaseLibDepend baseLibDepend2 = baseLibDepend;
                            Intrinsics.checkNotNullParameter(baseLibDepend2, "baseLibDepend");
                            baseLibDepend2.unregister("video_publish_response");
                        } else {
                            final IMiniGameBaseLibDepend baseLibDepend3 = baseLibDepend;
                            final AsyncIpcHandler asyncIpcHandler = mainProcessProxyActivity2.b;
                            Intrinsics.checkNotNullParameter(baseLibDepend3, "baseLibDepend");
                            baseLibDepend3.register("video_publish_response", new EventBusCallback() { // from class: X.0x5i
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback
                                public final void onEvent(MpCommonEvent mpCommonEvent2) {
                                    if (asyncIpcHandler == null) {
                                        baseLibDepend3.unregister("video_publish_response");
                                        BdpLogger.i("PublishVideoHandler", "handler = null");
                                        return;
                                    }
                                    Serializable extra2 = mpCommonEvent2.getExtra();
                                    if (!(extra2 instanceof VideoPublishResponseExtra)) {
                                        baseLibDepend3.unregister("video_publish_response");
                                        BdpLogger.i("PublishVideoHandler", "extra ClassCastException");
                                        return;
                                    }
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("proxy_publish_response_result", true);
                                    bundle3.putSerializable("extra_publish_response_data", extra2);
                                    bundle3.putString("extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    asyncIpcHandler.callback(bundle3);
                                    baseLibDepend3.unregister("video_publish_response");
                                }
                            });
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onEvent_publishResult: ");
                        sb3.append(mpCommonEvent.isSuccess());
                        AppBrandLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb3));
                    }
                    AppBrandLogger.i("MainProcessProxyActivity", "onEvent_finish");
                }
            });
            int i2 = this.a;
            if (i2 == 1) {
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                this.k = getIntent().getStringExtra("sticker_id");
                ArrayMap<String, C1810070x5u> arrayMap = C1810020x5p.LIZ;
                Intent intent = getIntent();
                String fromAppId = this.e;
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
                C1810020x5p.LIZIZ = baseLibDepend;
                String stringExtra2 = intent.getStringExtra("creation_id");
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = UUID.randomUUID().toString();
                    intent.putExtra("creation_id", stringExtra2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareWithVideoRecord: creationId = ");
                sb2.append(stringExtra2);
                BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb2));
                AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
                if (baseLibDepend.isRecording()) {
                    String string3 = getString(R.string.__res_0x7f1142c8);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    baseLibDepend.miniAppToast(this, string3);
                    if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("proxy_cancel", true);
                        bundle2.putString("extra_data", "there are works being edited");
                        asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle2);
                    }
                    BdpLogger.i("MainProcessProxyActivity", "shareWithVideoRecord return false ,finish");
                    finish();
                    return;
                }
                C1810020x5p.LIZIZ();
                intent.getStringExtra("sticker_id");
                ArrayMap<String, C1810070x5u> arrayMap2 = C1810020x5p.LIZ;
                Intrinsics.checkNotNull(stringExtra2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                MiniAppShareState miniAppShareState = MiniAppShareState.START;
                Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
                arrayMap2.put(stringExtra2, new C1810070x5u(fromAppId, stringExtra2, jCurrentTimeMillis, miniAppShareState, new C1810030x5q(stringExtra2, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
                baseLibDepend.videoRecord(this, intent);
                return;
            }
            if (i2 == 2) {
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                if (Boolean.valueOf(getIntent().getBooleanExtra("share_silent", false)).booleanValue()) {
                    String stringExtra3 = getIntent().getStringExtra("creation_id");
                    String stringExtra4 = getIntent().getStringExtra("shoot_way");
                    try {
                        strOptString = new JSONObject(getIntent().getStringExtra("micro_app_info")).optString(MiPushMessage.KEY_EXTRA);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.mai3", "shareSilent", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("shareSilent e = ");
                        sb3.append(e.getMessage());
                        z = false;
                        BdpLogger.e("MainProcessProxyActivity", StringBuilderCache.release(sb3));
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject = new JSONObject(strOptString);
                        z = false;
                        C764900Tsj.LIZ(this, getIntent().getStringExtra(MiniGameService.inst().getConstantDepend().getAVIntentExtraFilePath()), stringExtra4, stringExtra3, jSONObject, getIntent(), getIntent().getBooleanExtra("is_micro_game", z), new InterfaceC502390JgI() { // from class: X.0Tsk
                        });
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("proxy_result", true);
                        this.b.callback(bundle3);
                        finish();
                        return;
                    }
                    z = false;
                    jSONObject = null;
                    C764900Tsj.LIZ(this, getIntent().getStringExtra(MiniGameService.inst().getConstantDepend().getAVIntentExtraFilePath()), stringExtra4, stringExtra3, jSONObject, getIntent(), getIntent().getBooleanExtra("is_micro_game", z), new InterfaceC502390JgI() { // from class: X.0Tsk
                    });
                    Bundle bundle32 = new Bundle();
                    bundle32.putBoolean("proxy_result", true);
                    this.b.callback(bundle32);
                    finish();
                    return;
                }
                ArrayMap<String, C1810070x5u> arrayMap3 = C1810020x5p.LIZ;
                Intent intent2 = getIntent();
                String fromAppId2 = this.e;
                Intrinsics.checkNotNullParameter(intent2, "intent");
                Intrinsics.checkNotNullParameter(fromAppId2, "fromAppId");
                C1810020x5p.LIZIZ = baseLibDepend;
                String stringExtra5 = intent2.getStringExtra("creation_id");
                if (TextUtils.isEmpty(stringExtra5)) {
                    stringExtra5 = UUID.randomUUID().toString();
                    intent2.putExtra("creation_id", stringExtra5);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("shareWithVideoCut: creationId = ");
                sb4.append(stringExtra5);
                BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb4));
                AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2 = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent2);
                if (baseLibDepend.isRecording()) {
                    String string4 = getString(R.string.__res_0x7f1142c8);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    baseLibDepend.miniAppToast(this, string4);
                    if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2 != null) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putBoolean("proxy_cancel", true);
                        bundle4.putString("extra_data", "there are works being edited");
                        asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2.callback(bundle4);
                    }
                    BdpLogger.i("MainProcessProxyActivity", "shareWithVideoCut return false ,finish");
                    finish();
                    return;
                }
                C1810020x5p.LIZIZ();
                intent2.getStringExtra("sticker_id");
                ArrayMap<String, C1810070x5u> arrayMap4 = C1810020x5p.LIZ;
                Intrinsics.checkNotNull(stringExtra5);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                MiniAppShareState miniAppShareState2 = MiniAppShareState.START;
                Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2);
                arrayMap4.put(stringExtra5, new C1810070x5u(fromAppId2, stringExtra5, jCurrentTimeMillis2, miniAppShareState2, new C1810030x5q(stringExtra5, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2)));
                baseLibDepend.videoCut(this, intent2);
                return;
            }
            if (i2 == 3) {
                final String stringExtra6 = getIntent().getStringExtra("micro_app_schema");
                final String stringExtra7 = getIntent().getStringExtra("enter_from");
                Bundle bundle5 = new Bundle();
                bundle5.putParcelable("share_package", getIntent().getParcelableExtra("share_package"));
                bundle5.putBoolean("is_landScape", getIntent().getBooleanExtra("is_landScape", false));
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                IMiniGameBaseLibDepend baseLibDepend2 = MiniGameService.inst().getBaseLibDepend();
                if (baseLibDepend2 == null) {
                    return;
                }
                baseLibDepend2.enterChooseContact(this, bundle5, new MpResultCallback() { // from class: X.0x5f
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                    public final void onCallBack(MpCommonEvent mpCommonEvent) {
                        if ("doLogin".equals(mpCommonEvent.getType())) {
                            MiniAppUtils.mobLoginStatus(stringExtra6, stringExtra7, "mp_login_success");
                            if (MiniAppUtils.isMinAppAvailable(this.LIZJ, stringExtra6)) {
                                C491450J8y.LJI(this.LIZJ, BdpApiUtils.getAppId(stringExtra6));
                                MiniAppUtils.updateMicroRecord(stringExtra6);
                            }
                        }
                        if (this.LIZJ.b != null) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                            this.LIZJ.b.callback(bundle6);
                        }
                        this.LIZJ.finish();
                    }
                });
                return;
            }
            if (i2 == 6) {
                if (ContextCompat.checkSelfPermission(this, "android.permission.READ_CONTACTS") == 0) {
                    W3(null, true);
                    return;
                }
                Dialog douyinContactDialog = baseLibDepend.getDouyinContactDialog(this, new AObjectS514S0100000_35(this, 1), new AObjectS514S0100000_35(this, 2));
                this.d = douyinContactDialog;
                if (douyinContactDialog == null) {
                    W3(null, false);
                    return;
                } else {
                    douyinContactDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0x67
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            this.a.W3(dialogInterface, false);
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.d);
                    return;
                }
            }
            if (i2 == 7) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("videoCutSameProxy() called with: baseLibDepend = [");
                sb5.append(baseLibDepend);
                sb5.append("]");
                BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb5));
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                if (TextUtils.isEmpty(this.j)) {
                    this.j = UUID.randomUUID().toString();
                    getIntent().putExtra("creation_id", this.j);
                }
                ArrayMap<String, C1810070x5u> arrayMap5 = C1810020x5p.LIZ;
                Intent intent3 = getIntent();
                String fromAppId3 = this.e;
                final boolean z2 = this.i;
                Intrinsics.checkNotNullParameter(intent3, "intent");
                Intrinsics.checkNotNullParameter(fromAppId3, "fromAppId");
                final AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3 = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent3);
                if (baseLibDepend.isRecording()) {
                    String string5 = getString(R.string.__res_0x7f1142c8);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    baseLibDepend.miniAppToast(this, string5);
                    if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3 != null) {
                        Bundle bundle6 = new Bundle();
                        bundle6.putBoolean("proxy_cancel", true);
                        bundle6.putString("extra_data", "there are works being edited");
                        asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3.callback(bundle6);
                    }
                    BdpLogger.i("MainProcessProxyActivity", "shareWithVideoCutSame return false ,finish");
                    finish();
                    return;
                }
                C1810020x5p.LIZIZ = baseLibDepend;
                String stringExtra8 = intent3.getStringExtra("creation_id");
                if (TextUtils.isEmpty(stringExtra8)) {
                    stringExtra8 = UUID.randomUUID().toString();
                    intent3.putExtra("creation_id", stringExtra8);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("shareWithVideoCutSame: creationId = ");
                sb6.append(stringExtra8);
                BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb6));
                ArrayMap<String, C1810070x5u> arrayMap6 = C1810020x5p.LIZ;
                Intrinsics.checkNotNull(stringExtra8);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                MiniAppShareState miniAppShareState3 = MiniAppShareState.START;
                Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3);
                arrayMap6.put(stringExtra8, new C1810070x5u(fromAppId3, stringExtra8, jCurrentTimeMillis3, miniAppShareState3, new C1810030x5q(stringExtra8, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3)));
                C1810020x5p.LIZIZ();
                baseLibDepend.cutSame(this, intent3, new MpResultCallback() { // from class: X.0x5j
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                    public final void onCallBack(MpCommonEvent mpCommonEvent) {
                        Bundle bundle7 = new Bundle();
                        bundle7.putBoolean("proxy_result_silent_clip", mpCommonEvent.isSuccess());
                        bundle7.putString("proxy_result_detail", mpCommonEvent.getMessage());
                        bundle7.putInt("proxy_result_code", mpCommonEvent.getCode());
                        asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent3.callback(bundle7);
                        if (!mpCommonEvent.isSuccess()) {
                            TextUtils.equals(mpCommonEvent.getType(), "to_mv_detail");
                        }
                        if (!mpCommonEvent.isSuccess() && z2) {
                            this.finish();
                        }
                        if (Intrinsics.areEqual("OfgException", mpCommonEvent.getType())) {
                            this.finish();
                        }
                    }
                });
                return;
            }
            if (i2 != 10) {
                if (i2 == 11) {
                    try {
                        HashMap map = (HashMap) getIntent().getSerializableExtra("social_game_info");
                        HashMap map2 = (HashMap) getIntent().getSerializableExtra("social_panel_config_info");
                        IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                        this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                        if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2 != null) {
                            ISocialInviteDepend socialInviteDepend = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2.getSocialInviteDepend();
                            if (socialInviteDepend != null) {
                                socialInviteDepend.showInvitePanel(this, map, map2, new OnInvitePanelCallback() { // from class: X.0x66
                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onInviteClick() {
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onShow() {
                                        InvitePanelCallbackProcessor.INSTANCE.onShow(this.LIZ.b);
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onClose(int i3) {
                                        InvitePanelCallbackProcessor.INSTANCE.onClose(this.LIZ.b, i3);
                                        this.LIZ.finish();
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onError(String str) {
                                        InvitePanelCallbackProcessor.INSTANCE.onError(this.LIZ.b, str);
                                        this.LIZ.finish();
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onInviteFail(String str) {
                                        InvitePanelCallbackProcessor.INSTANCE.onInviteFail(this.LIZ.b, str);
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                                    public final void onInviteSuccess(JSONObject jSONObject2) {
                                        InvitePanelCallbackProcessor.INSTANCE.onInviteSuccess(this.LIZ.b, jSONObject2);
                                    }
                                });
                                return;
                            } else {
                                InvitePanelCallbackProcessor.INSTANCE.onError(this.b, "host impl error");
                                finish();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mi.me.vie3.mai3", "sinv3pan", "java/lang/Throwable", ProfileManager.VERSION);
                        InvitePanelCallbackProcessor.INSTANCE.onError(this.b, th2.getMessage());
                        finish();
                        return;
                    }
                }
                if (i2 == 12) {
                    this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    Bundle bundle7 = new Bundle();
                    if (baseLibDepend.isRecording()) {
                        bundle7.putBoolean("proxy_result", false);
                        baseLibDepend.miniAppToast(this, getString(R.string.__res_0x7f1142c8));
                        finish();
                    } else if (MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).openAdOpenUrl((Context) this, getIntent().getStringExtra("schema"), false)) {
                        bundle7.putBoolean("proxy_result", true);
                    } else {
                        bundle7.putBoolean("proxy_result", false);
                        finish();
                    }
                    this.b.callback(bundle7);
                    return;
                }
                if (i2 == 13) {
                    IMergeMiniGameGardenTaskDepend gardenTaskDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getGardenTaskDepend();
                    if (gardenTaskDepend == null) {
                        return;
                    }
                    gardenTaskDepend.openRecommendFriends(this, new IMergeMiniGameGardenTaskDepend.OnGardenDialogDismissListener() { // from class: X.0x1e
                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend.OnGardenDialogDismissListener
                        public final void onDismiss(boolean z3, String str) {
                            MainProcessProxyActivity mainProcessProxyActivity = this.LIZ;
                            if (mainProcessProxyActivity.b == null) {
                                mainProcessProxyActivity.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(mainProcessProxyActivity.getIntent());
                            }
                            if (mainProcessProxyActivity.b != null) {
                                Bundle bundle8 = new Bundle();
                                bundle8.putBoolean("proxy_result", z3);
                                bundle8.putString("proxy_result_detail", str);
                                mainProcessProxyActivity.b.callback(bundle8);
                            }
                            mainProcessProxyActivity.finish();
                        }
                    });
                    return;
                }
                if (i2 != 14) {
                    if (i2 == 15) {
                        ArrayMap<String, C1810070x5u> arrayMap7 = C1810020x5p.LIZ;
                        Intent intent4 = getIntent();
                        String fromAppId4 = this.e;
                        Intrinsics.checkNotNullParameter(intent4, "intent");
                        Intrinsics.checkNotNullParameter(fromAppId4, "fromAppId");
                        C1810020x5p.LIZIZ = baseLibDepend;
                        String stringExtra9 = intent4.getStringExtra("creation_id");
                        if (TextUtils.isEmpty(stringExtra9)) {
                            stringExtra9 = UUID.randomUUID().toString();
                            intent4.putExtra("creation_id", stringExtra9);
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("uploadVideoComposer: creationId = ");
                        sb7.append(stringExtra9);
                        BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb7));
                        final AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4 = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent4);
                        if (baseLibDepend.isRecording()) {
                            String string6 = getString(R.string.__res_0x7f1142c8);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            baseLibDepend.miniAppToast(this, string6);
                            if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4 != null) {
                                Bundle bundle8 = new Bundle();
                                bundle8.putBoolean("proxy_cancel", true);
                                bundle8.putString("extra_data", "there are works being edited");
                                asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4.callback(bundle8);
                            }
                            BdpLogger.i("MainProcessProxyActivity", "videoCutComposerProxy return false ,finish");
                            finish();
                            return;
                        }
                        C1810020x5p.LIZIZ();
                        ArrayMap<String, C1810070x5u> arrayMap8 = C1810020x5p.LIZ;
                        Intrinsics.checkNotNull(stringExtra9);
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        MiniAppShareState miniAppShareState4 = MiniAppShareState.START;
                        Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4);
                        arrayMap8.put(stringExtra9, new C1810070x5u(fromAppId4, stringExtra9, jCurrentTimeMillis4, miniAppShareState4, new C1810030x5q(stringExtra9, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4)));
                        baseLibDepend.videoComposer(this, intent4, new OnMpActivityResult() { // from class: X.0x68
                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                            public final void onResultOK() {
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                            public final void onResultCancelled(Bundle bundle9) {
                                AsyncIpcHandler asyncIpcHandler = asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent4;
                                if (asyncIpcHandler != null) {
                                    asyncIpcHandler.callback(bundle9);
                                }
                            }
                        }, fromAppId4);
                        return;
                    }
                    if (i2 != 16) {
                        if (i2 == 17) {
                            try {
                                String stringExtra10 = getIntent().getStringExtra("sec_uid");
                                IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin3 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                                if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin3 != null) {
                                    IMiniGameEProjectDepend eProjectDepend = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin3.getEProjectDepend();
                                    if (eProjectDepend == null) {
                                        finish();
                                        return;
                                    } else {
                                        eProjectDepend.followAwemeUser(stringExtra10, new MiniGameFollowAwemeUserHostCallback() { // from class: X.0x5z
                                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                                            public final void onFollowFail() {
                                                C460810HvQ.LIZ(this.LIZ.b, 3);
                                                this.LIZ.finish();
                                            }

                                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                                            public final void onInvlidUid() {
                                                C460810HvQ.LIZ(this.LIZ.b, 1);
                                                this.LIZ.finish();
                                            }

                                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                                            public final void onUserQueryFail() {
                                                C460810HvQ.LIZ(this.LIZ.b, 2);
                                                this.LIZ.finish();
                                            }

                                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                                            public final void onSuccess() {
                                                AsyncIpcHandler asyncIpcHandler = this.LIZ.b;
                                                Bundle bundle9 = new Bundle();
                                                bundle9.putString("result", "success");
                                                if (asyncIpcHandler != null) {
                                                    asyncIpcHandler.callback(bundle9);
                                                }
                                                this.LIZ.finish();
                                            }
                                        });
                                        return;
                                    }
                                }
                                finish();
                                return;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.mi.me.vie3.mai3", "folawus", "java/lang/Throwable", ProfileManager.VERSION);
                                finish();
                                return;
                            }
                        }
                        if (i2 == 18) {
                            try {
                                stringExtra = getIntent().getStringExtra("sec_uid");
                                iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            try {
                                if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin != null) {
                                    IMiniGameEProjectDepend eProjectDepend2 = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin.getEProjectDepend();
                                    if (eProjectDepend2 == null) {
                                        finish();
                                        return;
                                    } else {
                                        eProjectDepend2.showMiniGameUserInfoDialog(stringExtra, this, new IMiniGameDialogFailCallback() { // from class: X.0x69
                                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback
                                            public final void onOpenFail() {
                                                this.LIZ.finish();
                                            }
                                        }, new DialogInterface.OnShowListener() { // from class: X.0x1d
                                            @Override // android.content.DialogInterface.OnShowListener
                                            public final void onShow(DialogInterface dialogInterface) {
                                                MainProcessProxyActivity mainProcessProxyActivity = this.a;
                                                mainProcessProxyActivity.getClass();
                                                AsyncIpcHandler asyncIpcHandler = mainProcessProxyActivity.b;
                                                Bundle bundle9 = new Bundle();
                                                bundle9.putString("result", "show");
                                                if (asyncIpcHandler != null) {
                                                    asyncIpcHandler.callback(bundle9);
                                                }
                                            }
                                        }, new ADListenerS717S0100000_35(this, 3));
                                        return;
                                    }
                                }
                                finish();
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.vie3.mai3", "sprocar", "java/lang/Throwable", ProfileManager.VERSION);
                                finish();
                                return;
                            }
                        }
                        if (i2 == 19) {
                            String str = this.f;
                            if (this.b == null) {
                                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                            }
                            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).showAuth(this, str, new BdpAwemeService.AuthResultCallBack() { // from class: X.0x5x
                                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.AuthResultCallBack
                                public final void onUserAuthorized(String code) {
                                    AsyncIpcHandler asyncIpcHandler = this.LIZ.b;
                                    if (asyncIpcHandler != null) {
                                        AwemeGroupPermissionCallbackProcessor.INSTANCE.getClass();
                                        Intrinsics.checkNotNullParameter(code, "code");
                                        Bundle bundle9 = new Bundle();
                                        bundle9.putString("result", "success");
                                        bundle9.putString("code", code);
                                        asyncIpcHandler.callback(bundle9);
                                    }
                                    this.LIZ.finish();
                                }

                                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.AuthResultCallBack
                                public final void onUserDenied(boolean z3) {
                                    AsyncIpcHandler asyncIpcHandler = this.LIZ.b;
                                    if (asyncIpcHandler != null) {
                                        AwemeGroupPermissionCallbackProcessor.INSTANCE.getClass();
                                        Bundle bundle9 = new Bundle();
                                        bundle9.putString("result", "denied");
                                        bundle9.putBoolean("is_cancel", z3);
                                        asyncIpcHandler.callback(bundle9);
                                    }
                                    this.LIZ.finish();
                                }
                            });
                            return;
                        }
                        if (i2 == 20) {
                            if (this.l) {
                                EventBusWrapper.register(this);
                            }
                            String stringExtra11 = getIntent().getStringExtra("schema");
                            if (stringExtra11 != null) {
                                try {
                                    this.g = Uri.parse(stringExtra11).getQueryParameter("enter_from");
                                    this.h = Uri.parse(stringExtra11).getQueryParameter("cid");
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.vie3.mai3", "jogr", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("enterFrom:");
                            sb8.append(this.g);
                            sb8.append(", cid:");
                            sb8.append(this.h);
                            BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb8));
                            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(this, stringExtra11);
                            return;
                        }
                        if (i2 == 22) {
                            final String stringExtra12 = getIntent().getStringExtra("micro_app_schema");
                            final String stringExtra13 = getIntent().getStringExtra("enter_from");
                            Bundle bundle9 = new Bundle();
                            bundle9.putParcelable("share_package", getIntent().getParcelableExtra("share_package"));
                            this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                            baseLibDepend.enterChooseContactDialog(this, bundle9, new MpResultCallback() { // from class: X.0x5g
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                                public final void onCallBack(MpCommonEvent mpCommonEvent) {
                                    String str2;
                                    if ("doLogin".equals(mpCommonEvent.getType())) {
                                        String str3 = stringExtra12;
                                        String str4 = stringExtra13;
                                        IMonitorDepend monitorDepend = MiniGameService.inst().getMonitorDepend();
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("mp_id", MiniGameUtils.getAppId(str3));
                                        if (MiniGameUtils.isMicroAppSchema(str3)) {
                                            str2 = "micro_app";
                                        } else {
                                            str2 = "micro_game";
                                        }
                                        eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
                                        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                                        monitorDepend.onEventV3("mp_login_success", eventMapBuilderNewBuilder.builder());
                                        if (C489070Izu.LIZ(this.LIZJ, stringExtra12)) {
                                            C491450J8y.LJI(this.LIZJ, MiniGameUtils.getAppId(stringExtra12));
                                        }
                                    }
                                    if (!"OfgException".equals(mpCommonEvent.getType())) {
                                        if (this.LIZJ.b != null) {
                                            Bundle bundle10 = new Bundle();
                                            bundle10.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                                            bundle10.putSerializable("invite_callback_key", mpCommonEvent.getExtra());
                                            bundle10.putSerializable("selected_contact", mpCommonEvent.getSelectedContact());
                                            bundle10.putSerializable("conversation_ids", mpCommonEvent.getConversationIds());
                                            this.LIZJ.b.callback(bundle10);
                                        }
                                    } else if (this.LIZJ.b != null) {
                                        Bundle bundle11 = new Bundle();
                                        bundle11.putBoolean("proxy_result", false);
                                        bundle11.putSerializable("selected_contact", mpCommonEvent.getSelectedContact());
                                        bundle11.putSerializable("conversation_ids", mpCommonEvent.getConversationIds());
                                        this.LIZJ.b.callback(bundle11);
                                    }
                                    this.LIZJ.finish();
                                }
                            });
                            return;
                        }
                        if (i2 == 21) {
                            Bundle bundle10 = new Bundle();
                            bundle10.putParcelable("share_package", getIntent().getParcelableExtra("share_package"));
                            this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                            baseLibDepend.sendMessage(this, bundle10, new MpResultCallback() { // from class: X.0x5h
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                                public final void onCallBack(MpCommonEvent mpCommonEvent) {
                                    if (this.LIZ.b != null) {
                                        Bundle bundle11 = new Bundle();
                                        bundle11.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                                        bundle11.putString("proxy_result_detail", mpCommonEvent.getMessage());
                                        bundle11.putSerializable("selected_contact", mpCommonEvent.getSelectedContact());
                                        bundle11.putSerializable("conversation_ids", mpCommonEvent.getConversationIds());
                                        this.LIZ.b.callback(bundle11);
                                    }
                                    this.LIZ.finish();
                                }
                            });
                            return;
                        }
                        if (i2 != 23) {
                            if (i2 == 25) {
                                Bundle bundle11 = new Bundle();
                                bundle11.putInt("msg_type", getIntent().getIntExtra("msg_type", 110));
                                bundle11.putString("msg_content", getIntent().getStringExtra("msg_content"));
                                bundle11.putString("conversation_id", getIntent().getStringExtra("conversation_id"));
                                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                                baseLibDepend.sendMessageDirectly(this, bundle11, new MpResultCallback() { // from class: X.0x5n
                                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                                    public final void onCallBack(MpCommonEvent mpCommonEvent) {
                                        if (this.LIZ.b != null) {
                                            Bundle bundle12 = new Bundle();
                                            bundle12.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                                            bundle12.putString("proxy_result_detail", mpCommonEvent.getMessage());
                                            this.LIZ.b.callback(bundle12);
                                        }
                                        BdpPool.postMain(100L, new ARunnableS371S0100000_35(this.LIZ, 17));
                                    }
                                });
                                return;
                            }
                            if (i2 != 24) {
                                if (i2 != 26) {
                                    if (i2 == 27) {
                                        Y3();
                                        return;
                                    } else {
                                        if (i2 == 28) {
                                            X3();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                                IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                                if (routerDepend == null) {
                                    AsyncIpcHandler asyncIpcHandler = this.b;
                                    if (asyncIpcHandler != null) {
                                        asyncIpcHandler.callback(null);
                                    }
                                    finish();
                                    return;
                                }
                                routerDepend.joinUnionGroup(this, getIntent().getStringExtra("cid"), getIntent().getStringExtra("mob_ext"), getIntent().getIntExtra("secret_type", -1), getIntent().getStringExtra("enter_method"), getIntent().getStringExtra("enter_from"), getIntent().getIntExtra("source_type", -1), new BdpImGroupService.JoinUnionGroupListener() { // from class: X.0x1l
                                    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                                    public final void onDismiss() {
                                        this.LIZ.finish();
                                    }

                                    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                                    public final void onCancel() {
                                        if (this.LIZ.b != null) {
                                            BdpLogger.i("MainProcessProxyActivity", "joinUnionGroup cancel");
                                            Bundle bundle12 = new Bundle();
                                            bundle12.putBoolean("proxy_result", true);
                                            bundle12.putString("status", "cancel");
                                            this.LIZ.b.callback(bundle12);
                                        }
                                    }

                                    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                                    public final void onSuccess() {
                                        if (this.LIZ.b != null) {
                                            BdpLogger.i("MainProcessProxyActivity", "joinUnionGroup success");
                                            Bundle bundle12 = new Bundle();
                                            bundle12.putBoolean("proxy_result", true);
                                            bundle12.putString("status", "success");
                                            this.LIZ.b.callback(bundle12);
                                        }
                                    }

                                    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                                    public final void onFailed(int i3, int i4, String str2, String str3) {
                                        if (this.LIZ.b != null) {
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("joinUnionGroup fail: errorNo=");
                                            sb9.append(i3);
                                            sb9.append(" errorCode=");
                                            sb9.append(i4);
                                            sb9.append(" errorType=");
                                            sb9.append(str2);
                                            sb9.append(" errMsg=");
                                            sb9.append(str3);
                                            BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb9));
                                            Bundle bundle12 = new Bundle();
                                            bundle12.putBoolean("proxy_result", true);
                                            bundle12.putString("status", "failed");
                                            bundle12.putInt("errorNo", i3);
                                            bundle12.putInt("errorCode", i4);
                                            bundle12.putString("errorType", str2);
                                            bundle12.putString(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                                            this.LIZ.b.callback(bundle12);
                                        }
                                    }
                                });
                                return;
                            }
                            this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                            IMiniGameRouterDepend routerDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
                            if (routerDepend2 == null) {
                                AsyncIpcHandler asyncIpcHandler2 = this.b;
                                if (asyncIpcHandler2 != null) {
                                    asyncIpcHandler2.callback(null);
                                }
                                finish();
                                return;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                String stringExtra14 = getIntent().getStringExtra("origin_conversation_id");
                                if (stringExtra14 != null) {
                                    jSONObject2.put("origin_conversation_id", stringExtra14);
                                }
                                jSONObject2.put("use_team_invitation_style", getIntent().getBooleanExtra("use_team_invitation_style", false));
                                String stringExtra15 = getIntent().getStringExtra("share_image_path");
                                if (stringExtra15 != null) {
                                    jSONObject2.put("share_image_path", stringExtra15);
                                }
                                jSONObject2.put("is_landScape", getIntent().getBooleanExtra("is_landScape", false));
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mi.me.vie3.mai3", "openShareDialog", "org/json/JSONException", ProfileManager.VERSION);
                                BdpLogger.e("MainProcessProxyActivity", e3);
                            }
                            routerDepend2.openGameShareDialog(this, jSONObject2, this.o);
                            return;
                        }
                        this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                        if (!baseLibDepend.isRecording()) {
                            Intent intent5 = getIntent();
                            if (intent5 == null) {
                                AppBrandLogger.e("MainProcessProxyActivity", "videoRecordProxy(): no intent found");
                                finish();
                                return;
                            } else {
                                baseLibDepend.pictureRecord(this, intent5, new MpResultCallback() { // from class: X.0x5k
                                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                                    public final void onCallBack(MpCommonEvent mpCommonEvent) {
                                        if (this.LIZ.b != null) {
                                            Bundle bundle12 = new Bundle();
                                            bundle12.putInt("proxy_result_code", mpCommonEvent.getCode());
                                            bundle12.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                                            bundle12.putString("proxy_result_detail", mpCommonEvent.getMessage());
                                            this.LIZ.b.callback(bundle12);
                                        }
                                        this.LIZ.finish();
                                    }
                                });
                                return;
                            }
                        }
                        baseLibDepend.miniAppToast(this, getString(R.string.__res_0x7f1142c8));
                        if (this.b != null) {
                            Bundle bundle12 = new Bundle();
                            bundle12.putInt("proxy_result_code", 21115);
                            bundle12.putBoolean("proxy_result", false);
                            bundle12.putString("proxy_result_detail", "recording");
                            this.b.callback(bundle12);
                        }
                        finish();
                        return;
                    }
                    this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    try {
                        IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin4 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                        if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin4 == null || iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin4.getRouterDepend() == null) {
                            BdpLogger.e("MainProcessProxyActivity", "miniAppDependService or getRouterDepend  is null");
                            OpenPlatformMethodManager.INSTANCE.onResponse(this.b, false, 20001, "Unknown", null);
                            finish();
                            return;
                        }
                        String stringExtra16 = getIntent().getStringExtra("open_extra");
                        String stringExtra17 = getIntent().getStringExtra("open_platform_method");
                        if (getIntent().getBooleanExtra("need_host_callback", true)) {
                            iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin4.getRouterDepend().callOpenPlatformMethod(this, stringExtra17, stringExtra16, new OpenPlatformMethodListener() { // from class: X.0x3M
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener
                                public final void onResult(boolean z3, int i3, String str2, JSONObject jSONObject3) {
                                    OpenPlatformMethodManager.INSTANCE.onResponse(this.LIZ.b, z3, i3, str2, jSONObject3);
                                    this.LIZ.finish();
                                }
                            });
                            return;
                        }
                        iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin4.getRouterDepend().callOpenPlatformMethod(this, stringExtra17, stringExtra16, null);
                        OpenPlatformMethodManager.INSTANCE.onResponse(this.b, true, 20000, "Success", null);
                        finish();
                        return;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mi.me.vie3.mai3", "caloppla1met", "java/lang/Exception", ProfileManager.VERSION);
                        OpenPlatformMethodManager.INSTANCE.onResponse(this.b, false, 20001, "Unknown", null);
                        finish();
                        return;
                    }
                }
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                try {
                    BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest = (BdpDouYinOpenAuthRequest) new Gson().fromJson(getIntent().getStringExtra("open_auth_request"), BdpDouYinOpenAuthRequest.class);
                    if (bdpDouYinOpenAuthRequest == null) {
                        BdpAuthPrivateMsgImpl.Companion.onFail(this.b, -1, "param error");
                        finish();
                        return;
                    } else {
                        MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend().showDouYinOpenAuthHalf(this, bdpDouYinOpenAuthRequest, new ShowDouYinOpenAuthListener() { // from class: X.0x3N
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
                            public final void onFail(int i3, String str2) {
                                BdpAuthPrivateMsgImpl.Companion.onFail(this.LIZ.b, i3, str2);
                                this.LIZ.finish();
                            }

                            @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
                            public final void onSuccess(String str2, String str3, boolean z3) {
                                BdpAuthPrivateMsgImpl.Companion.onSuccess(this.LIZ.b, str2, str3, z3);
                                this.LIZ.finish();
                            }
                        });
                        return;
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.mi.me.vie3.mai3", "sdouyinopaut1hal", "java/lang/Exception", ProfileManager.VERSION);
                    BdpAuthPrivateMsgImpl.Companion.onFail(this.b, -1, "internal error");
                    finish();
                    return;
                }
            }
            try {
                this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                int intExtra = getIntent().getIntExtra("card", -1);
                IRouterDepend routerDepend3 = MiniAppService.inst().getRouterDepend();
                if (routerDepend3 == null) {
                    return;
                }
                routerDepend3.showIncentiveCard(this, intExtra, new IncentiveCardResultListener() { // from class: X.0x1c
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener
                    public final void onResult(int i3, int i4) {
                        Bundle bundle13 = new Bundle();
                        bundle13.putInt("followState", i3);
                        bundle13.putInt("followCount", i4);
                        this.LIZ.b.callback(bundle13);
                        this.LIZ.onActivityResult(14, 1, null);
                        this.LIZ.finish();
                    }
                });
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.mi.me.vie3.mai3", "sinccar", "java/lang/Exception", ProfileManager.VERSION);
                onActivityResult(14, 1, null);
                finish();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        BdpLogger.i("MainProcessProxyActivity", "onBackPressed", Log.getStackTraceString(new Throwable()));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        BdpLogger.i("MainProcessProxyActivity", "onPause");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.vie3.mai3", "com_ss_android_ugc_aweme_minigame_merge_views_MainProcessProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mi.me.vie3.mai3", "com_ss_android_ugc_aweme_minigame_merge_views_MainProcessProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
        IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend == null) {
            AsyncIpcHandler asyncIpcHandler = this.b;
            if (asyncIpcHandler != null) {
                asyncIpcHandler.callback(null);
            }
            finish();
            return;
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "share_screenshot_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get share screenshot info=");
        sb.append(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
        BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.putString("_param_for_special", "micro_game");
        routerDepend.openGameScreenshotShareDialog(this, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra, this.o);
    }

    public final void Y3() {
        IIMDepend iMDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getIMDepend();
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
        this.b = asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent;
        if (iMDepend == null) {
            if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(null);
            }
            finish();
            return;
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "contactList");
        ArrayList arrayList = new ArrayList();
        int intExtra = getIntent().getIntExtra("contactListSize", 0);
        for (int i = 0; i < intExtra; i++) {
            arrayList.add(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getSerializable(String.valueOf(i)));
        }
        iMDepend.sendImMessage(this, getIntent().getStringExtra("message"), getIntent().getStringExtra("enter_from"), arrayList, (GlobalMicroAppParams.MicroShareInfo) getIntent().getParcelableExtra("extra_data"), new C1838710xq6(0), this.o);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IMiniGameBaseLibDepend baseLibDepend;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creationId = ");
        sb.append(this.j);
        BdpLogger.i("MainProcessProxyActivity", "onDestroy, fromAppId = ", this.e, StringBuilderCache.release(sb));
        EventBusWrapper.unregister(this);
        int i = p - 1;
        p = i;
        if (i == 0 && (baseLibDepend = MiniGameService.inst().getBaseLibDepend()) != null) {
            baseLibDepend.unregister("video_publish");
            AppBrandLogger.i("MainProcessProxyActivity", "onDestroy_unregister");
        }
        if (!TextUtils.isEmpty(this.e)) {
            C486280IvP.LJFF(this.e);
            this.e = null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        MiniAppShareState miniAppShareState;
        int i;
        C1810030x5q c1810030x5q;
        super.finish();
        BdpLogger.i("MainProcessProxyActivity", "finish, fromAppId", this.e, Log.getStackTraceString(new Throwable()));
        if (!TextUtils.isEmpty(this.j)) {
            ArrayMap<String, C1810070x5u> arrayMap = C1810020x5p.LIZ;
            String str = this.j;
            if (str != null) {
                ArrayMap<String, C1810070x5u> arrayMap2 = C1810020x5p.LIZ;
                C1810070x5u c1810070x5u = arrayMap2.get(str);
                if (c1810070x5u != null) {
                    c1810070x5u.LIZLLL = true;
                }
                C1810070x5u c1810070x5u2 = arrayMap2.get(str);
                if (c1810070x5u2 != null && (miniAppShareState = c1810070x5u2.LJ) != null && ((i = C775080ULv.LIZ[miniAppShareState.ordinal()]) == 1 || i == 2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onProxyActivityFinishCall , not publish result ,callback cancel ");
                    sb.append(str);
                    BdpLogger.i("MiniAppShareProxy", StringBuilderCache.release(sb));
                    C1810070x5u c1810070x5u3 = arrayMap2.get(str);
                    if (c1810070x5u3 != null && (c1810030x5q = c1810070x5u3.LJFF) != null) {
                        c1810030x5q.LIZ(new C1810090x5w(str, false, true, null));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(arrayMap2, str);
                }
            }
        }
        if (!TextUtils.isEmpty(this.e)) {
            C486280IvP.LJFF(this.e);
            this.e = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        BdpLogger.i("MainProcessProxyActivity", "onResume");
        super.onResume();
        if (this.c) {
            this.c = false;
            return;
        }
        this.c = true;
        if (isFinishing()) {
            return;
        }
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 12) {
                                if (i != 13) {
                                    if (i != 15) {
                                        if (i != 20) {
                                            if (i != 23) {
                                                return;
                                            }
                                        } else {
                                            if (!this.l) {
                                                finish();
                                            }
                                            BdpLogger.i("MainProcessProxyActivity", "onResume_join_group_proxy");
                                            return;
                                        }
                                    } else {
                                        BdpLogger.i("MainProcessProxyActivity", "onResume_videoCut_composer_finish");
                                        finish();
                                        return;
                                    }
                                } else {
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_recommend_finish");
                                    finish();
                                    return;
                                }
                            } else {
                                BdpLogger.i("MainProcessProxyActivity", "onResume_live__finish");
                                finish();
                                return;
                            }
                        }
                    } else {
                        W3(this.d, false);
                        finish();
                        return;
                    }
                } else {
                    BdpLogger.i("MainProcessProxyActivity", "onResume_im_finish");
                    finish();
                    return;
                }
            }
            BdpLogger.i("MainProcessProxyActivity", "onResume_videoCut_finish");
            finish();
            return;
        }
        BdpLogger.i("MainProcessProxyActivity", "onResume_videoRecord_finish");
        finish();
    }

    public final void configWindow() {
        final String stringExtra = getIntent().getStringExtra("snapshot_file_path");
        if (stringExtra != null) {
            if (this.i) {
                requestWindowFeature(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
                getWindow().setSoftInputMode(16);
                if (DevicesUtil.hasNotchInScreen(this)) {
                    DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    WindowManager.LayoutParams attributes = getWindow().getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    getWindow().setAttributes(attributes);
                }
                BaseNavBarUtils.hideNavigation(this);
                C491450J8y.LJIIIIZZ(this);
            } else {
                ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
                immersedStatusBarHelper.setup(true);
                immersedStatusBarHelper.setUseLightStatusBarInternal(true);
            }
            setTheme(R.style.microapp_i_open_schema_activity);
            if (getIntent().getBooleanExtra("is_landScape", false)) {
                UIUtils.setActivityOrientation(this, 0);
            } else {
                UIUtils.setActivityOrientation(this, 1);
            }
            FrameLayout frameLayout = new FrameLayout(this);
            final View view = new View(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
            frameLayout.addView(view);
            BdpLogger.i("MainProcessProxyActivity", "use snapshotFilePath from intent");
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x5t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final MainProcessProxyActivity mainProcessProxyActivity = this.c;
                    final View view2 = view;
                    String str = stringExtra;
                    mainProcessProxyActivity.getClass();
                    try {
                        BdpLogger.i("MainProcessProxyActivity", "generateSnapShotView");
                        final Bitmap bitmapFromFile = SnapshotManager.getBitmapFromFile(str, true);
                        if (bitmapFromFile != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(mainProcessProxyActivity.getResources(), bitmapFromFile);
                            BdpLogger.i("MainProcessProxyActivity", "generate snapshot");
                            ThreadUtil.runOnUIThreadAtFront(new Runnable() { // from class: X.0ezp
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    BdpLogger.i("MainProcessProxyActivity", "set snapshot view");
                                    int width = bitmapFromFile.getWidth();
                                    int height = bitmapFromFile.getHeight();
                                    if (mainProcessProxyActivity.i) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(width, height));
                                    }
                                    view2.setBackground(bitmapDrawable);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.vie3.mai3", "gesnasho6v", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("MainProcessProxyActivity", "generateSnapShotView", th);
                    }
                    synchronized (mainProcessProxyActivity.f11265m) {
                        mainProcessProxyActivity.n = true;
                        mainProcessProxyActivity.f11265m.notifyAll();
                    }
                }
            });
            BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot");
            synchronized (this.f11265m) {
                if (!this.n) {
                    BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot begin wait");
                    try {
                        this.f11265m.wait(1000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.mai3", "wafosn", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e("MainProcessProxyActivity", "waitForSnapshot", e);
                    }
                    BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot end wait");
                }
            }
            return;
        }
        overridePendingTransition(0, 0);
        Window window = getWindow();
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.x = 0;
        attributes2.y = 0;
        attributes2.height = 20;
        attributes2.width = 20;
        window.setAttributes(attributes2);
    }

    @Subscribe
    public void onEvent(CloseHalfChatEvent closeHalfChatEvent) {
        String enterFrom = closeHalfChatEvent.getEnterFrom();
        String sessionId = closeHalfChatEvent.getSessionId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent, enterFrom:");
        sb.append(enterFrom);
        sb.append(", sessionId:");
        sb.append(sessionId);
        BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb));
        if (sessionId != null && sessionId.equals(this.h) && enterFrom != null && enterFrom.equals(this.g)) {
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState, save fromAppId = ");
        sb.append(this.e);
        sb.append(" creationId = ");
        sb.append(this.j);
        BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
        bundle.putInt("proxy_type", this.a);
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("from_app_id", this.e);
        }
        if (!TextUtils.isEmpty(this.j)) {
            bundle.putString("creationId", this.j);
        }
    }

    public final void W3(DialogInterface dialogInterface, boolean z) {
        if (this.b == null) {
            this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
        }
        if (this.b != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("proxy_result", z);
            this.b.callback(bundle);
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        boolean z = false;
        if (1 == i && strArr.length > 0 && TextUtils.equals("android.permission.READ_CONTACTS", strArr[0])) {
            if (iArr[0] == 0) {
                z = true;
            }
            W3(null, z);
            return;
        }
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(-1111707862);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "androidx/fragment/app/FragmentActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
