package com.ss.android.ugc.aweme.im.business.chat.root;

import X.ActivityC1738430vEM;
import X.C1254810ieK;
import X.C16ET;
import X.C1714610ubw;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1727210uwG;
import X.C1730050v0q;
import X.C1737730vDE;
import X.C1737750vDG;
import X.C1737760vDH;
import X.C1738670vEk;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1837020xnN;
import X.C1D5H;
import X.C20433714qi;
import X.C558270LoE;
import X.InterfaceC1731420v33;
import X.InterfaceC1737570vCy;
import X.InterfaceC1845690y1M;
import Y.AObjectS513S0100000_34;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.mlbbpage.SharePopDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.IntentWrapper;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackageBuilder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ChatRoomActivity extends ActivityC1738430vEM implements ActivityStack.OnAppBackGroundListener {
    public static final /* synthetic */ int n = 0;
    public boolean h;
    public boolean i;
    public Dialog j;
    public boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public View f10510m;

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public String pageTag() {
        return "chat_room";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C1754270vdu.LJI().LJIIIZ(true);
    }

    public ChatRoomActivity() {
        this.l = "ChatRoomActivity";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatRoomActivity");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        this.l = strRelease;
        IMLog.LIZIZ(strRelease, "ChatRoomActivity()");
        PlatformAbility.LIZIZ.getHostEnv().LJFF();
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.k && ActivityStack.getTopActivity() == this && ActivityStack.getPreviousActivity() == null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://main", "chat_room");
            c16etLIZ.LIZJ.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
            c16etLIZ.LIZJ.addFlags(67108864);
            c16etLIZ.LIZIZ();
        }
        C1738670vEk c1738670vEk = C1738670vEk.a;
        C1738670vEk.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        Dialog dialog = this.j;
        if (dialog != null && dialog.isShowing()) {
            C1754270vdu.LIZ().getProxy().sendShareOverEvent(getClass().getSimpleName(), 3);
            this.j.dismiss();
            this.j = null;
        }
        C1754270vdu.LJI().LJIIIZ(false);
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IMLog.i(this.l, "onDestroy");
        super.onDestroy();
        ActivityStack.removeAppBackGroundListener(this);
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        IntentWrapper.c.evictAll();
        PlatformAbility.LIZIZ.getAdQuickCommon().onLeaveConvertPage(hashCode());
        C1D5H.LIZIZ.LIZJ();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        IMLog.LIZIZ(this.l, "onPause");
        super.onPause();
        if (this.f != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append("");
            ImPerfMonitor.LJFF(StringBuilderCache.release(sb), this.f.getConversationId());
        }
        ImMemoryMonitor.LIZLLL = -1L;
        PlatformAbility.LIZIZ.getAdQuickCommon().onConvertPagePause(hashCode());
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        IMLog.LIZIZ(this.l, "onStop");
        super.onStop();
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.getScene() == 24) {
            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
            chatRoomEvent.LIZ = "event_stay_page";
            EventBusWrapper.post(chatRoomEvent);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.cha58", "com_ss_android_ugc_aweme_im_business_chat_root_ChatRoomActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStatusBarColor() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r2.f
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.getConversationId()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = X.C1722330uoO.LIZ(r0, r1)
            if (r0 != 0) goto L22
        L10:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIILJJIL()
            if (r0 != 0) goto L22
            boolean r0 = X.C1720520ulT.LIZJ
            if (r0 == 0) goto L1e
            r2.modifyStatusBarColor()
            return
        L1e:
            super.setStatusBarColor()
            return
        L22:
            com.gyf.barlibrary.ImmersionBar r1 = com.gyf.barlibrary.ImmersionBar.with(r2)
            r1.transparentStatusBar()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            r0 = r0 ^ 1
            r1.statusBarDarkFont(r0)
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity.setStatusBarColor():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        IMLog.LIZIZ(this.l, "onResume");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onResume();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (this.f != null) {
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "ChatRoomActivity_onResume", this.f.getConversationId());
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "ChatRoomActivity_onResume_All", this.f.getConversationId());
        }
        PlatformAbility.LIZIZ.getAdQuickCommon().onConvertPageResume(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SessionInfo sessionInfo;
        ShareFromThirdPartModel thirdPartModel;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C1737750vDG.LIZ();
        IMLog.LIZIZ(this.l, "onStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!isFinishing() && (sessionInfo = this.f) != null && !this.i && (thirdPartModel = sessionInfo.getThirdPartModel()) != null) {
            String thirdDialogExtra = thirdPartModel.getThirdDialogExtra();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            if (thirdDialogExtra != null) {
                try {
                    JSONObject jSONObject = new JSONObject(thirdDialogExtra);
                    IMGameSharePackageBuilder iMGameSharePackageBuilder = new IMGameSharePackageBuilder();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("invite_share_biz_extra");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    iMGameSharePackageBuilder.LJIIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    iMGameSharePackageBuilder.LJIIJ.putBundle("invite_share_biz_extra", (Bundle) iMGameSharePackageBuilder.LJIILIIL.getValue());
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extras");
                    if (jSONObjectOptJSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                    }
                    iMGameSharePackageBuilder.LJIIJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    String strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    iMGameSharePackageBuilder.LJI(strOptString);
                    String strOptString2 = jSONObject.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    iMGameSharePackageBuilder.LJII(strOptString2);
                    String strOptString3 = jSONObject.optString("itemType");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    iMGameSharePackageBuilder.itemType(strOptString3);
                    String strOptString4 = jSONObject.optString("urlV2");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    iMGameSharePackageBuilder.getClass();
                    iMGameSharePackageBuilder.LJFF = strOptString4;
                    String strOptString5 = jSONObject.optString("urlV2Version");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    iMGameSharePackageBuilder.LJI = strOptString5;
                    String strOptString6 = jSONObject.optString("isLocal");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    iMGameSharePackageBuilder.LJII = strOptString6;
                    iMGameSharePackageBuilder.LJIIJJI = jSONObject.optBoolean("isFeedLiveShare");
                    String strOptString7 = jSONObject.optString("distanceKm");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    iMGameSharePackageBuilder.LJIIIIZZ = strOptString7;
                    SharePackage sharePackage = new SharePackage(iMGameSharePackageBuilder);
                    this.h = true;
                    this.i = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SharePopDialog(this, sharePackage, this.f.getSingleChatFromUser(), new InterfaceC1731420v33() { // from class: X.0vEP
                        @Override // X.InterfaceC1731420v33
                        public final void onResult(Object obj) {
                            this.LIZ.h = false;
                        }
                    }));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sha.mo.img16", "fj", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e(e);
                }
            }
        }
        super.onStart();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C1737750vDG.LIZIZ();
        if (this.f != null) {
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "ChatRoomActivity_onStart", this.f.getConversationId());
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "ChatRoomActivity_onStart_All", this.f.getConversationId());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        this.f10510m = view;
        view.setFitsSystemWindows(false);
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String str = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNewIntent intent=");
        sb.append(intent);
        IMLog.e(str, StringBuilderCache.release(sb));
        super.onNewIntent(intent);
        if (this.f != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNewIntent");
            sb2.append(hashCode());
            ImPerfMonitor.LJIIJ(StringBuilderCache.release(sb2), this.f.getConversationId());
        }
    }

    public static int c4(Conversation conversation) {
        String conversationId;
        if (conversation != null && !conversation.isLocal()) {
            int iLIZLLL = ((C20433714qi) C1730050v0q.LIZ()).LIZLLL(conversation.getConversationId(), true, null, conversation.getConversationShortId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadMessage, serialId:");
            sb.append(iLIZLLL);
            IMLog.i("ChatRoomActivity", StringBuilderCache.release(sb));
            return iLIZLLL;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preloadMessage, conversation invalid: ");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = "null";
        }
        sb2.append(conversationId);
        IMLog.e("ChatRoomActivity", StringBuilderCache.release(sb2));
        return 0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C558270LoE c558270LoE) {
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.isSameConversation(c558270LoE.LIZ)) {
            SessionInfo sessionInfo2 = this.f;
            if (sessionInfo2 != null && sessionInfo2.getFromHalfScreen()) {
                return;
            }
            if (!c558270LoE.LIZIZ && !ABIMExperienceOptPart1.LJIILJJIL()) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.reset();
                immersionBarWith.autoStatusBarDarkModeEnable(true);
                if (C1720520ulT.LIZJ) {
                    modifyStatusBarColor(immersionBarWith);
                } else {
                    immersionBarWith.statusBarColor(R.color.BGPrimary);
                }
                immersionBarWith.init();
                C1727210uwG.LIZJ(this, getWindow());
                return;
            }
            View view = this.f10510m;
            if (view == null) {
                return;
            }
            view.setFitsSystemWindows(false);
            this.f10510m.setPadding(0, 0, 0, 0);
            ViewCompat.setOnApplyWindowInsetsListener(this.f10510m, new OnApplyWindowInsetsListener() { // from class: X.0vEN
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    ChatRoomActivity chatRoomActivity = this.a;
                    View view3 = chatRoomActivity.f10510m;
                    view3.setPadding(view3.getPaddingLeft(), 0, chatRoomActivity.f10510m.getPaddingRight(), chatRoomActivity.f10510m.getPaddingBottom());
                    return windowInsetsCompat;
                }
            });
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
            immersionBarWith2.reset();
            immersionBarWith2.transparentStatusBar();
            immersionBarWith2.statusBarDarkFont(true ^ PlatformAbility.LIZIZ.getApplication().isNightMode());
            immersionBarWith2.init();
        }
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C1714610ubw c1714610ubw) {
        ThirdShareParamsStub thirdShareParamsStubLJIIL;
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.isSameConversation(c1714610ubw.LIZ)) {
            IMLog.i(this.l, "showShareCompleteTipsDialog");
            if (this.f.fromThirdShare() && !isFinishing() && !this.h && !this.k) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1845690y1M openPlatform = platformAbility.getOpenPlatform();
                ShareFromThirdPartModel thirdPartModel = this.f.getThirdPartModel();
                if (thirdPartModel == null) {
                    thirdShareParamsStubLJIIL = null;
                } else {
                    thirdShareParamsStubLJIIL = platformAbility.getOpenPlatform().LJIIL(thirdPartModel);
                }
                this.j = openPlatform.LJ(this, thirdShareParamsStubLJIIL);
                this.k = true;
            }
        }
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJFF();
        super.onCreate(bundle);
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null) {
            String conversationId = sessionInfo.getConversationId();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1737730vDE c1737730vDE = ImPerfMonitor.LJIJ(conversationId).LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                c1737730vDE.LJ = jCurrentTimeMillis;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ActivityStack.addAppBackGroundListener(this);
        SessionInfo sessionInfo2 = this.f;
        if (sessionInfo2 != null && sessionInfo2.getRightSlideIn()) {
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        } else {
            overridePendingTransition(R.anim.__res_0x7f01019f, R.anim.slide_out_left);
        }
        getWindow().setSoftInputMode(48);
        new C1837020xnN(getSupportFragmentManager(), getLifecycle());
        if (!C1754050vdY.LJ().LJJL() && this.f != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WatchBallMatchEnable() = ");
            sb.append(C1754050vdY.LJ().LJJL());
            IMLog.i(StringBuilderCache.release(sb));
            if (ConversationExtKt.LJLLL(C1723450uqC.LIZ().LJII(this.f.getConversationId()))) {
                C1754050vdY.LJ().LIZ.storeBoolean("key_watch_ball_match", true);
            }
        }
        InterfaceC1737570vCy interfaceC1737570vCyLJI = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getOuterPushService().LJI();
        if (interfaceC1737570vCyLJI != null) {
            ((C1737760vDH) interfaceC1737570vCyLJI).LIZ();
        }
        if (this.f != null) {
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "ChatRoomActivity_onCreate", this.f.getConversationId());
            ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "ChatRoomActivity_onCreate_All", this.f.getConversationId());
            new AObjectS513S0100000_34(this, 2);
        }
        platformAbility.getAdQuickCommon().onEnterConvertPage(hashCode());
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02de  */
    /* JADX WARN: Type inference failed for: r0v52, types: [androidx.fragment.app.Fragment] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a4(android.content.Context r13, com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r14, final com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r15) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity.a4(android.content.Context, com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):android.content.Intent");
    }
}
