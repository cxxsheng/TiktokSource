package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C0M67;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1486205l3;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C399000Fdv;
import X.C553070Lfq;
import X.C553100Lft;
import X.C553310LgE;
import X.C553340LgH;
import X.C553440LgR;
import X.C553460LgT;
import X.C553540Lgb;
import X.InterfaceC1847080y3b;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class WallpaperSettingActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int j = 0;
    public RecyclerView e;
    public TextView f;
    public String g;
    public String h;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 475));
    public final CompositeDisposable i = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "WallpaperSettingActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.i.clear();
        EventBusWrapper.unregister(this);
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

    public final void Y3() {
        C553460LgT.LIZLLL();
        C553460LgT.LIZJ();
        MediaChooseParameters mediaChooseParameters = new MediaChooseParameters(1);
        mediaChooseParameters.setScene(4);
        mediaChooseParameters.setSupportMultiSelect(false);
        mediaChooseParameters.setStartClickTime(System.currentTimeMillis());
        mediaChooseParameters.setFromConversationId(this.g);
        C0M67.LIZ(this, mediaChooseParameters, 1);
        C1848800y6N.LJIIJ("WallpaperSettingActivity#realEnterChoosePhoto");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.wallpapersettingpage.WallpaperSettingActivity", "com_ss_android_ugc_aweme_im_business_wallpapersettingpage_WallpaperSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.wallpapersettingpage.WallpaperSettingActivity", "com_ss_android_ugc_aweme_im_business_wallpapersettingpage_WallpaperSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C399000Fdv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            finish();
        }
    }

    public final void X3(List<C553100Lft> list) {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
            C553340LgH c553340LgH = new C553340LgH();
            int iLIZLLL = c553340LgH.LIZLLL();
            recyclerView.addItemDecoration(c553340LgH);
            recyclerView.setAdapter(new C553070Lfq(list, C553540Lgb.LIZ(C1723450uqC.LIZ().LJII(this.g)), iLIZLLL, (iLIZLLL * 16) / 9, null, new ALambdaS1000S0100000_13(this, 12)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        List<C553100Lft> listLJJLIIIJLJLI;
        int i;
        String string;
        int i2;
        String name = WallpaperSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1633);
        EventBusWrapper.register(this);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        C1486205l3.LIZ(this);
        Intent intent = getIntent();
        this.g = intent.getStringExtra("conversation_id");
        this.h = intent.getStringExtra("enter_from");
        if (TextUtils.isEmpty(this.g)) {
            finish();
        }
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImTextTitleBar) value).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0LgB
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 170));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        } else {
            recyclerView = null;
        }
        this.e = recyclerView;
        View viewFindViewById2 = findViewById(R.id.zsq);
        if (WallpaperSetHelper.LIZ(this.g)) {
            Intrinsics.checkNotNull(viewFindViewById2);
            C1707880uR5.LJFF(viewFindViewById2);
            boolean zLLLIIIL = ConversationExtKt.LLLIIIL(C1723450uqC.LIZ().LJII(this.g));
            TextView textView = (TextView) findViewById(R.id._3c7_res_0x7f0abed7);
            if (textView != null) {
                if (zLLLIIIL) {
                    i2 = R.string.__res_0x7f113aa6;
                } else {
                    i2 = R.string.__res_0x7f113d12;
                }
                textView.setText(i2);
            } else {
                textView = null;
            }
            this.f = textView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS50S0100000_13(this, 171));
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
            if (conversationLJII == null) {
                string = "";
            } else {
                Object[] objArr = new Object[1];
                if (conversationLJII.isGroupChat()) {
                    i = R.string.__res_0x7f114ced;
                } else {
                    i = R.string.__res_0x7f114cfb;
                }
                objArr[0] = getString(i);
                string = getString(R.string.__res_0x7f114cfe, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            TextView textView2 = (TextView) findViewById(R.id._3c3_res_0x7f0abed3);
            if (textView2 != null) {
                textView2.setText(string);
            }
        } else {
            Intrinsics.checkNotNull(viewFindViewById2);
            C1707880uR5.LIZLLL(viewFindViewById2);
            View viewFindViewById3 = findViewById(R.id._4np_res_0x7f0ac6d0);
            if (viewFindViewById3 != null) {
                C1707880uR5.LIZLLL(viewFindViewById3);
            }
        }
        RecommendWallpaperResponse recommendWallpaperResponseLIZ = C553310LgE.LIZ();
        if (recommendWallpaperResponseLIZ != null && (listLJJLIIIJLJLI = recommendWallpaperResponseLIZ.LJJLIIIJLJLI()) != null && listLJJLIIIJLJLI.size() > 1) {
            IMLog.i("ChatWallpaperSettingAct", "??ylq fetchDataWithCache hit cache");
            X3(listLJJLIIIJLJLI);
        }
        ChatWallpaperApi.LIZ.getClass();
        Disposable disposableSubscribe = C553440LgR.LIZ().fetchRecommendWallpapers(null).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(recommendWallpaperResponseLIZ, this, 89), 69), new AConsumerS100S0100000_13((Function1) AFLambdaS365S0000000_12.get$arr$(370), 69));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.i.add(disposableSubscribe);
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.g);
        if (conversationLJII2 != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", this.h);
            if (conversationLJII2.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            if (conversationLJII2.isGroupChat()) {
                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII2);
                if (strLJJIJIIJIL == null) {
                    strLJJIJIIJIL = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                c1849320y7D.LJJIFFI("group_type", strLJJIJIIJIL);
            }
            C1866710yZG.LJFF("show_chat_background_setting", c1849320y7D.builder());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WallpaperSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("WallpaperSettingActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1001) {
            if (i2 == -1) {
                setResult(-1);
                finish();
            }
        } else if (i == 2001 && i2 == -1) {
            setResult(-1);
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
