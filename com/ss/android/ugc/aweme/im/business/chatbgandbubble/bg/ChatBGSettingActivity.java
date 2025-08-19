package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg;

import X.C0K1D;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1848800y6N;
import X.C20433414qf;
import X.C548800LXn;
import X.C552350Leg;
import X.C552950Lfe;
import X.C553070Lfq;
import X.C553100Lft;
import X.C553310LgE;
import X.C553330LgG;
import X.C553340LgH;
import X.C553440LgR;
import X.C553460LgT;
import X.C553540Lgb;
import X.C567350M6w;
import X.InterfaceC1847080y3b;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperApi;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS95S1200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatBGSettingActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int h = 0;
    public RecyclerView d;
    public EnterChatBGParams e;
    public Conversation f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(225));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "ChatBGSettingActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.init();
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.chatbgandbubble.bg.ChatBGSettingActivity", "com_ss_android_ugc_aweme_im_business_chatbgandbubble_bg_ChatBGSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.chatbgandbubble.bg.ChatBGSettingActivity", "com_ss_android_ugc_aweme_im_business_chatbgandbubble_bg_ChatBGSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final HashMap<String, String> Y3() {
        String str;
        String str2;
        String str3;
        String conversationId;
        HashMap<String, String> mobext;
        String str4;
        HashMap<String, String> mobext2;
        HashMap<String, String> mobext3;
        HashMap<String, String> mobext4;
        HashMap<String, String> map = new HashMap<>();
        EnterChatBGParams enterChatBGParams = this.e;
        String str5 = "";
        if (enterChatBGParams == null || (mobext4 = enterChatBGParams.getMobext()) == null || (str = mobext4.get("enter_from")) == null) {
            str = "";
        }
        map.put("enter_from", str);
        EnterChatBGParams enterChatBGParams2 = this.e;
        if (enterChatBGParams2 == null || (mobext3 = enterChatBGParams2.getMobext()) == null || (str2 = mobext3.get("chat_type")) == null) {
            str2 = "";
        }
        map.put("chat_type", str2);
        EnterChatBGParams enterChatBGParams3 = this.e;
        if (enterChatBGParams3 == null || (mobext2 = enterChatBGParams3.getMobext()) == null || (str3 = mobext2.get("relation_tag")) == null) {
            str3 = "";
        }
        map.put("relation_tag", str3);
        EnterChatBGParams enterChatBGParams4 = this.e;
        if (enterChatBGParams4 == null || (conversationId = enterChatBGParams4.getConversationId()) == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        EnterChatBGParams enterChatBGParams5 = this.e;
        if (enterChatBGParams5 != null && (mobext = enterChatBGParams5.getMobext()) != null && (str4 = mobext.get("to_user_id")) != null) {
            str5 = str4;
        }
        map.put("to_user_id", str5);
        map.put("page", "customize_page");
        return map;
    }

    public final void Z3() {
        String conversationId;
        C553460LgT.LIZLLL();
        C553460LgT.LIZJ();
        HashMap<String, String> mapY3 = Y3();
        MediaChooseParameters mediaChooseParameters = new MediaChooseParameters(1);
        mediaChooseParameters.setScene(8);
        mediaChooseParameters.setSupportMultiSelect(false);
        mediaChooseParameters.setStartClickTime(System.currentTimeMillis());
        EnterChatBGParams enterChatBGParams = this.e;
        if (enterChatBGParams != null) {
            conversationId = enterChatBGParams.getConversationId();
        } else {
            conversationId = null;
        }
        mediaChooseParameters.setFromConversationId(conversationId);
        mapY3.put("page", "preview_page");
        mediaChooseParameters.setExtraParams(mapY3);
        MediaChooseDialogFragment.Companion.getClass();
        C553330LgG.LIZ(mediaChooseParameters, null).show(getSupportFragmentManager(), "ChatThemeWallpaperSettingDialogFragment");
        C1848800y6N.LJIIJ("WallpaperSettingDialogFragment#realEnterChoosePhoto");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C567350M6w.LIZJ(this, mediaChooseParameters);
    }

    public final void X3(List<C553100Lft> list) {
        String conversationId;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            View rootView = recyclerView.getRootView();
            Intrinsics.checkNotNull(rootView);
            recyclerView.setLayoutManager(new GridLayoutManager(rootView.getContext(), 3));
            C553340LgH c553340LgH = new C553340LgH();
            int iLIZLLL = c553340LgH.LIZLLL();
            int i = (iLIZLLL * 16) / 9;
            recyclerView.addItemDecoration(c553340LgH);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            EnterChatBGParams enterChatBGParams = this.e;
            if (enterChatBGParams != null) {
                conversationId = enterChatBGParams.getConversationId();
            } else {
                conversationId = null;
            }
            recyclerView.setAdapter(new C553070Lfq(list, C553540Lgb.LIZ(c20433414qfLIZ.LJII(conversationId)), iLIZLLL, i, Y3(), new ALambdaS1000S0100000_13(this, 10)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        EnterChatBGParams enterChatBGParams;
        String conversationId;
        MutableLiveData<Boolean> mutableLiveData;
        List<C553100Lft> listLJJLIIIJLJLI;
        String name = ChatBGSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d162f);
        Serializable serializableExtra = getIntent().getSerializableExtra("enterParams");
        String strLIZIZ = null;
        if (serializableExtra instanceof EnterChatBGParams) {
            enterChatBGParams = (EnterChatBGParams) serializableExtra;
        } else {
            enterChatBGParams = null;
        }
        this.e = enterChatBGParams;
        if (enterChatBGParams == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "ChatBGSettingActivity: enterParams is null");
            finish();
            return;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        EnterChatBGParams enterChatBGParams2 = this.e;
        if (enterChatBGParams2 != null) {
            conversationId = enterChatBGParams2.getConversationId();
        } else {
            conversationId = null;
        }
        this.f = c20433414qfLIZ.LJII(conversationId);
        ((ImTextTitleBar) findViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0LgA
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
        View viewFindViewById = findViewById(R.id.jp7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 164));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        } else {
            recyclerView = null;
        }
        this.d = recyclerView;
        C548800LXn c548800LXnLIZ = C552350Leg.LIZ(this.f);
        if (c548800LXnLIZ != null) {
            strLIZIZ = c548800LXnLIZ.LIZIZ();
        }
        RecommendWallpaperResponse recommendWallpaperResponseLIZJ = C553310LgE.LIZJ(strLIZIZ);
        if (recommendWallpaperResponseLIZJ != null && (listLJJLIIIJLJLI = recommendWallpaperResponseLIZJ.LJJLIIIJLJLI()) != null && listLJJLIIIJLJLI.size() > 1) {
            X3(listLJJLIIIJLJLI);
        }
        ChatWallpaperApi.LIZ.getClass();
        C553440LgR.LIZ().fetchRecommendWallpapers(strLIZIZ).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS95S1200000_13(recommendWallpaperResponseLIZJ, this, strLIZIZ, 3), 49), new AConsumerS100S0100000_13((Function1) AFLambdaS365S0000000_12.get$arr$(360), 49));
        ChatBGViewModel chatBGViewModel = (ChatBGViewModel) this.g.getValue();
        if (chatBGViewModel != null && (mutableLiveData = chatBGViewModel.c) != null) {
            mutableLiveData.observe(this, new C0K1D(new ALambdaS897S0100000_13(this, 418)));
        }
        C552950Lfe.LIZIZ(Y3());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChatBGSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
