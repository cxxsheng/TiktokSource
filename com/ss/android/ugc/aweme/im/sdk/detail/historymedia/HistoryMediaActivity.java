package com.ss.android.ugc.aweme.im.sdk.detail.historymedia;

import X.C01J4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1486205l3;
import X.C1723450uqC;
import X.C1846880y3H;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1847080y3b;
import X.InterfaceC559030LpS;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes54.dex */
public final class HistoryMediaActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int f = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public Fragment e;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "HistoryMediaActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.unregister(this);
        }
        EventBusWrapper.post(new C01J4(true));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        if (!IMExperienceOpt.LIZ(6)) {
            super.setStatusBarColor();
            return;
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.de.historymedia.HistoryMediaActivity", "com_ss_android_ugc_aweme_im_sdk_detail_historymedia_HistoryMediaActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.de.historymedia.HistoryMediaActivity", "com_ss_android_ugc_aweme_im_sdk_detail_historymedia_HistoryMediaActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgJumpEvent(ImMsgIndexEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ImEditSaveOptExperiment.LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "PageFinishEvent start ", null);
            finish();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.title_bar));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.title_bar);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(R.id.title_bar), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        final String str3;
        String conversationId;
        ChatMediaFragment chatMediaFragment;
        String name = HistoryMediaActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Conversation conversationLJII = null;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, LayoutInflater.from(ZoomUtils.LJIILJJIL(this, C1846880y3H.LIZ)).inflate(R.layout.__res_0x7f0d1af2, (ViewGroup) null));
        C1486205l3.LIZ(this);
        String stringExtra = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        if (!TextUtils.isEmpty(stringExtra)) {
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setTitle(stringExtra);
        }
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0FbT
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        final boolean z = false;
        EventBusWrapper.post(new C01J4(false));
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.register(this);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("chat_media_fragment");
        this.e = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag == null) {
            String stringExtra2 = getIntent().getStringExtra("conversionId");
            if (stringExtra2 != null) {
                int i = ChatMediaFragment.k;
                int intExtra = getIntent().getIntExtra("allow_msg_type", 1);
                chatMediaFragment = new ChatMediaFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("conversionId", stringExtra2);
                bundle2.putInt("allow_msg_type", intExtra);
                chatMediaFragment.setArguments(bundle2);
            } else {
                chatMediaFragment = null;
            }
            this.e = chatMediaFragment;
        }
        Fragment fragment = this.e;
        if (fragment != null) {
            fragmentTransactionBeginTransaction.replace(R.id.gif, fragment, "chat_media_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        String stringExtra3 = getIntent().getStringExtra("conversionId");
        if (stringExtra3 != null) {
            conversationLJII = C1723450uqC.LIZ().LJII(stringExtra3);
        }
        final String str4 = "";
        if (ImAbNewReportV2Experiment.LIZ()) {
            if (conversationLJII != null && (conversationId = conversationLJII.getConversationId()) != null) {
                str4 = conversationId;
            }
            String stringExtra4 = getIntent().getStringExtra("enter_method");
            if (stringExtra4 != null) {
                int iHashCode = stringExtra4.hashCode();
                if (iHashCode != 818251235) {
                    if (iHashCode == 1543969483 && stringExtra4.equals("search_page_button")) {
                        str3 = "chat_detail_history";
                    }
                } else {
                    stringExtra4.equals("setting_page_cell");
                }
                str3 = "chat_setting";
            } else {
                str3 = "chat_setting";
            }
            Intent intent = getIntent();
            int i2 = ChatMediaFragment.k;
            int intExtra2 = intent.getIntExtra("allow_msg_type", 1);
            if (intExtra2 != 2 && intExtra2 == 3) {
                z = true;
            }
            new IMMobEvent(str4, str3, z) { // from class: X.0FbS
                @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
                public final List<String> LJFF() {
                    if (Intrinsics.areEqual(this.LIZIZ, "chat_setting")) {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_chat_album_cell", "click_share_content_cell"});
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_history_share_content_btn", "click_history_chat_album_btn"});
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    String str5;
                    super("share_or_album_page_show", str3, null, 4);
                    Intrinsics.checkNotNullParameter(str4, "cid");
                    Intrinsics.checkNotNullParameter(str3, "enterFrom");
                    LJ(C1754270vdu.LIZIZ().LJFF(str4));
                    if (z) {
                        if (Intrinsics.areEqual(str3, "chat_setting")) {
                            str5 = "click_share_content_cell";
                        } else {
                            str5 = "click_history_share_content_btn";
                        }
                    } else if (Intrinsics.areEqual(str3, "chat_setting")) {
                        str5 = "click_chat_album_cell";
                    } else {
                        str5 = "click_history_chat_album_btn";
                    }
                    this.LIZJ = str5;
                }
            }.report();
            return;
        }
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            z = true;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Intent intent2 = getIntent();
        int i3 = ChatMediaFragment.k;
        int intExtra3 = intent2.getIntExtra("allow_msg_type", 1);
        if (intExtra3 != 2) {
            if (intExtra3 != 3) {
                str = "all";
            } else {
                str = "share";
            }
        } else {
            str = "chat_album";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("page", str);
        String stringExtra5 = getIntent().getStringExtra("enter_method");
        if (stringExtra5 != null) {
            str4 = stringExtra5;
        }
        c1849320y7D.LJJIFFI("enter_method", str4);
        if (z) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str2);
        if (z) {
            c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
        }
        C1866710yZG.LJFF("share_or_album_page_show", c1849320y7D.builder());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HistoryMediaActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
