package com.ss.android.ugc.aweme.emoji.store.store;

import X.AbstractActivityC1297010jkO;
import X.C0BCD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1741020vIX;
import X.C1741860vJt;
import X.C1742260vKX;
import X.C1742300vKb;
import X.C1742560vL1;
import X.C1742570vL2;
import X.C1742600vL5;
import X.C1742740vLJ;
import X.C1742960vLf;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS71S0100000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.EmojiStoreSearchActivity;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS48S0301000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class EmojiStoreActivity extends AbstractActivityC1297010jkO implements InterfaceC1512505pI {
    public static final /* synthetic */ int l = 0;
    public int b;
    public C1742740vLJ f;
    public EmojiChooseParams h;
    public boolean i;
    public boolean j;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 123));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, BuildConfig.VERSION_CODE));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 122));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 124));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(81));

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1742560vL1 c1742560vL1 = (C1742560vL1) this.g.getValue();
        c1742560vL1.el1(c1742560vL1.f, true);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010146);
        ((ListViewModel) this.g.getValue()).cl1(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C1741020vIX.LIZ.LJFF((C1742260vKX) this.k.getValue());
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.i) {
            C1742560vL1 c1742560vL1 = (C1742560vL1) this.g.getValue();
            c1742560vL1.getClass();
            Task.call(new ACallableS421S0100000_34(c1742560vL1, 17), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(c1742560vL1, 13), Task.UI_THREAD_EXECUTOR);
            this.i = false;
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.sto.emo7", "com_ss_android_ugc_aweme_emoji_store_store_EmojiStoreActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.sto.emo7", "com_ss_android_ugc_aweme_emoji_store_store_EmojiStoreActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onStoreEmojiChange(C1741860vJt c1741860vJt) {
        this.i = true;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.emo7", "INVOKESPECIAL_com_ss_android_ugc_aweme_emoji_store_store_EmojiStoreActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity$onCreate$4] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        int callerType;
        boolean z;
        String name = EmojiStoreActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1742570vL2.LIZLLL("enter_emoji_store_perf");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f93);
        overridePendingTransition(R.anim.__res_0x7f010145, 0);
        Bundle extras = getIntent().getExtras();
        EmojiChooseParams emojiChooseParams = null;
        if (extras != null) {
            obj = extras.get("emoji_choose_params");
        } else {
            obj = null;
        }
        if (obj instanceof EmojiChooseParams) {
            emojiChooseParams = (EmojiChooseParams) obj;
        }
        this.h = emojiChooseParams;
        if (emojiChooseParams != null) {
            callerType = emojiChooseParams.getCallerType();
        } else {
            callerType = 0;
        }
        this.b = callerType;
        if (TiktokSkinHelper.isNightMode()) {
            ((EmojiTitleBar) this.c.getValue()).setLeftIcon(R.drawable.__res_0x7f081c30);
        } else {
            ((EmojiTitleBar) this.c.getValue()).setLeftIcon(R.drawable.__res_0x7f081c2f);
        }
        ((EmojiTitleBar) this.c.getValue()).setLeftClickListener(new ACListenerS40S0100000_2(this, 1957));
        ((EmojiTitleBar) this.c.getValue()).setRightIvVisibility(0);
        ((EmojiTitleBar) this.c.getValue()).setRightClickListener(new ACListenerS71S0100000_34(this, 7));
        C1741020vIX c1741020vIX = C1741020vIX.LIZ;
        Object observer = this.k.getValue();
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1741020vIX.LIZLLL.add(observer);
        ((RecyclerView) this.d.getValue()).setLayoutManager(new LinearLayoutManager(this, 1, false));
        int i = this.b;
        ?? r2 = new C0BCD() { // from class: com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity.onCreate.4
            @Override // X.C0BCD
            public final void LIZIZ(int i2, Resources resources) {
            }

            @Override // X.C0BCD
            public final void LJ() {
                EmojiStoreActivity emojiStoreActivity = EmojiStoreActivity.this;
                EmojiChooseParams emojiChooseParams2 = emojiStoreActivity.h;
                C1742570vL2.LJ("enter_store_search_perf");
                Intent intent = new Intent(emojiStoreActivity, (Class<?>) EmojiStoreSearchActivity.class);
                intent.putExtra("emoji_choose_params", emojiChooseParams2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(emojiStoreActivity, intent);
            }

            @Override // X.C0BCD
            public final void LIZJ(Resources resources) {
                boolean z2;
                String chatType;
                String convId;
                boolean zBooleanValue;
                EmojiExtParams emojiExtParams;
                Boolean boolIsGroupChat;
                EmojiExtParams emojiExtParams2;
                EmojiExtParams emojiExtParams3;
                EmojiExtParams emojiExtParams4;
                if (resources != null) {
                    EmojiStoreActivity emojiStoreActivity = EmojiStoreActivity.this;
                    long id = resources.getId();
                    if (emojiStoreActivity.b == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    EmojiChooseParams emojiChooseParams2 = emojiStoreActivity.h;
                    String chatType2 = null;
                    if (emojiChooseParams2 != null && (emojiExtParams4 = emojiChooseParams2.extParams) != null) {
                        chatType = emojiExtParams4.getChatType();
                    } else {
                        chatType = null;
                    }
                    EmojiBusinessMobHelper.LIZJ(id, "emoji_store_list", "single_click", chatType, z2);
                    EmojiChooseParams emojiChooseParams3 = emojiStoreActivity.h;
                    if (emojiChooseParams3 != null && (emojiExtParams3 = emojiChooseParams3.extParams) != null) {
                        convId = emojiExtParams3.getConvId();
                    } else {
                        convId = null;
                    }
                    long id2 = resources.getId();
                    int i2 = emojiStoreActivity.b;
                    EmojiChooseParams emojiChooseParams4 = emojiStoreActivity.h;
                    if (emojiChooseParams4 != null && (emojiExtParams2 = emojiChooseParams4.extParams) != null) {
                        chatType2 = emojiExtParams2.getChatType();
                    }
                    EmojiChooseParams emojiChooseParams5 = emojiStoreActivity.h;
                    if (emojiChooseParams5 != null && (emojiExtParams = emojiChooseParams5.extParams) != null && (boolIsGroupChat = emojiExtParams.isGroupChat()) != null) {
                        zBooleanValue = boolIsGroupChat.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    C1742300vKb.LIZ(i2, id2, emojiStoreActivity, chatType2, convId, zBooleanValue);
                }
            }

            @Override // X.C0BCD
            public final void LIZ(int i2, View v, Emoji emoji) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
            }

            @Override // X.C0BCD
            public final void LIZLLL(Resources resources, int i2, View view) {
                boolean z2;
                int iIntValue;
                Intrinsics.checkNotNullParameter(view, "view");
                if (resources != null) {
                    EmojiStoreActivity emojiStoreActivity = EmojiStoreActivity.this;
                    if (resources.isAdd()) {
                        StoreManager.LJFF(resources, new ALambdaS83S0201000_34(emojiStoreActivity, i2, view, 2));
                        return;
                    }
                    if (emojiStoreActivity.b == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1742740vLJ c1742740vLJ = emojiStoreActivity.f;
                    if (c1742740vLJ != null) {
                        Integer num = ((C1742600vL5) c1742740vLJ.mItems.get(i2)).LIZLLL;
                        if (num != null) {
                            iIntValue = i2 - num.intValue();
                        } else {
                            iIntValue = i2;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    StoreManager.LIZ(new ALambdaS48S0301000_34(emojiStoreActivity, i2, resources, view, 1), emojiStoreActivity, resources, "emoji_store_list", z2, iIntValue);
                }
            }
        };
        RecyclerView recyclerView = (RecyclerView) this.d.getValue();
        EmojiChooseParams emojiChooseParams2 = this.h;
        if (emojiChooseParams2 != null) {
            z = emojiChooseParams2.revenueVipEmoji;
        } else {
            z = false;
        }
        this.f = new C1742740vLJ(i, r2, recyclerView, z);
        ((RecyclerView) this.d.getValue()).setAdapter(this.f);
        C1742740vLJ c1742740vLJ = this.f;
        if (c1742740vLJ != null) {
            c1742740vLJ.o = this;
        }
        C1742570vL2.LIZJ("enter_emoji_store_perf");
        ListViewModel.bl1((ListViewModel) this.g.getValue(), this, C1742960vLf.LIZ(AFLambdaS332S0000000_34.get$arr$(80), new ALambdaS897S0100000_13(this, 139), new ALambdaS971S0100000_34(this, 3)), C1742960vLf.LIZ(new ALambdaS865S0100000_34(this, 120), new ALambdaS918S0100000_34(this, 26), new ALambdaS971S0100000_34(this, 4)), 8);
        C1742560vL1 c1742560vL1 = (C1742560vL1) this.g.getValue();
        c1742560vL1.el1(c1742560vL1.f, false);
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EmojiStoreActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
