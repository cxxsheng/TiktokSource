package com.ss.android.ugc.aweme.base;

import X.C0H0W;
import X.C0WXP;
import X.C0XMC;
import X.C0XME;
import X.C1210520hUt;
import X.C1254810ieK;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadChannelNovelActivity;
import com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting;
import com.ss.android.ugc.aweme.setting.DisableAudioManagerHelper;
import com.ss.android.ugc.aweme.setting.DouyinDayNightSwitch;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public abstract class AwemeBaseActivity extends AppCompatActivity {
    public C0H0W a;
    public Intent c;
    public C1210520hUt d;
    public int b = -1;
    public final C0XMC e = new C0XMC();

    public boolean useImmerseMode() {
        return !(this instanceof PadChannelNovelActivity);
    }

    public int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060703);
    }

    public void setStatusBarColor() {
        getWindow().setStatusBarColor(getStatusBarColor());
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent != null && !SmartRouter.isSmartIntent(intent)) {
            Intent intentSmartIntent = SmartRouter.smartIntent(intent);
            setIntent(intentSmartIntent);
            return intentSmartIntent;
        }
        return intent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<C0XME> sparseArray = this.e.LIZ;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        C0H0W c0h0w = this.a;
        Intrinsics.checkNotNull(c0h0w);
        localBroadcastManager.unregisterReceiver(c0h0w);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (TiktokSkinHelper.needUpdateSkin(this, this.b) == 1) {
            recreate();
        }
        super.onStart();
        this.b = TiktokSkinHelper.currentLocalSkin();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.awe108", "com_ss_android_ugc_aweme_base_AwemeBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void windowLightNavigationBarApi26() {
        if (Build.VERSION.SDK_INT == 26) {
            Window window = getWindow();
            TypedValue typedValue = new TypedValue();
            boolean z = true;
            getTheme().resolveAttribute(R.attr.__res_0x7f040f3c, typedValue, true);
            if (typedValue.data == 0) {
                z = false;
            }
            Intrinsics.checkNotNull(window);
            NavigationBarUtil.setLightNavigationBarColor(window, z);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Intent intent = this.c;
        if (C0WXP.LIZLLL(intent, DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting())) {
            if (intent != null && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(C0WXP.LIZ(intent, this, DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting()));
            }
            this.c = null;
        }
        if (!DisableAudioManagerHelper.isOpen()) {
            if (this.d == null) {
                this.d = new C1210520hUt(this);
            }
            C1210520hUt c1210520hUt = this.d;
            if (c1210520hUt != null) {
                c1210520hUt.LIZIZ(this);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        this.c = intent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        if (useImmerseMode()) {
            setStatusBarColor();
        }
        windowLightNavigationBarApi26();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        try {
            super.setTheme(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.awe108", "sethe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        com_ss_android_ugc_aweme_base_AwemeBaseActivity__onCreate$___twin___(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        if (useImmerseMode()) {
            setStatusBarColor();
        }
        windowLightNavigationBarApi26();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0H0W] */
    public void com_ss_android_ugc_aweme_base_AwemeBaseActivity__onCreate$___twin___(Bundle bundle) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super.onCreate(bundle);
        this.c = getIntent();
        this.a = new BroadcastReceiver() { // from class: X.0H0W
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (!this.LIZ.isFinishing()) {
                    this.LIZ.finish();
                }
            }
        };
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        C0H0W c0h0w = this.a;
        Intrinsics.checkNotNull(c0h0w);
        localBroadcastManager.registerReceiver(c0h0w, new IntentFilter("com.ss.android.common.app.action.exit_app"));
        C0XMC c0xmc = this.e;
        c0xmc.getClass();
        c0xmc.LIZ = new SparseArray<>();
        this.b = !TiktokSkinHelper.isNightMode() ? 1 : 0;
        DouyinDayNightSwitch douyinDayNightSwitch = DouyinDayNightSwitch.INSTANCE;
        if (douyinDayNightSwitch.getDayNightMode() == douyinDayNightSwitch.getNIGHT_MODE() && (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary)) != -15329245) {
            HashMap map = new HashMap();
            map.put("bg_primary", Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            map.put("current_page", Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
            map.put("uiMode", Integer.valueOf(getResources().getConfiguration().uiMode));
            TerminalMonitor.monitorStatusRate("douyin_show_error_day", 1, new JSONObject(map));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        C0XME c0xme;
        C0XME c0xme2;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        C0XMC c0xmc = this.e;
        SparseArray<C0XME> sparseArray = c0xmc.LIZ;
        if (sparseArray != null && sparseArray.get(i) != null) {
            SparseArray<C0XME> sparseArray2 = c0xmc.LIZ;
            if (sparseArray2 != null && (c0xme2 = sparseArray2.get(i)) != null) {
                c0xme2.LIZ();
            }
        } else {
            SparseArray<C0XME> sparseArray3 = c0xmc.LIZ;
            if (sparseArray3 != null && (c0xme = sparseArray3.get(1001)) != null) {
                c0xme.LIZ();
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
