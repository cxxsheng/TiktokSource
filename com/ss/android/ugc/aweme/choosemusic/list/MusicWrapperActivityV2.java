package com.ss.android.ugc.aweme.choosemusic.list;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1344890kzc;
import X.C305430BrO;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPickerDiscoveryRefactor;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicWrapperActivityV2 extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cho.lis.MusicWrapperActivityV2", "com_ss_android_ugc_aweme_choosemusic_list_MusicWrapperActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cho.lis.MusicWrapperActivityV2", "com_ss_android_ugc_aweme_choosemusic_list_MusicWrapperActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        int iLIZIZ;
        if (!C1344890kzc.LIZ()) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.transparent);
            immersionBarWith.statusBarDarkFont(false);
            immersionBarWith.init();
            View viewFindViewById = findViewById(R.id.h5h);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                if (MusicPickerDiscoveryRefactor.LIZ()) {
                    iLIZIZ = 0;
                } else {
                    Context context = viewFindViewById.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLIZIZ = (C305430BrO.LIZIZ(context) / 10) - ScreenUtils.getStatusBarHeight();
                }
                layoutParams.height = iLIZIZ;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
            viewFindViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1545));
            View viewFindViewById2 = findViewById(R.id.hkp);
            viewFindViewById2.setBackground(viewFindViewById2.getResources().getDrawable(R.drawable.__res_0x7f080fbe));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        ChooseMusicRequest chooseMusicRequest;
        String name = MusicWrapperActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d201c);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.white);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Serializable serializableExtra = getIntent().getSerializableExtra(MusicListRequest.class.getName());
        if (serializableExtra != null) {
            W3();
            MusicListFragmentV2 musicListFragmentV2 = new MusicListFragmentV2();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(MusicListRequest.class.getName(), serializableExtra);
            musicListFragmentV2.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.hkp, musicListFragmentV2);
            fragmentTransactionBeginTransaction.commit();
            return;
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra(MusicClassifyRequest.class.getName());
        if (serializableExtra2 != null) {
            W3();
            MusicClassifyFragmentV2 musicClassifyFragmentV2 = new MusicClassifyFragmentV2();
            Bundle bundle3 = new Bundle();
            bundle3.putSerializable(MusicClassifyRequest.class.getName(), serializableExtra2);
            musicClassifyFragmentV2.setArguments(bundle3);
            FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.hkp, musicClassifyFragmentV2);
            fragmentTransactionBeginTransaction2.commit();
            return;
        }
        if (getIntent() == null) {
            return;
        }
        Serializable serializableExtra3 = getIntent().getSerializableExtra(ChooseMusicRequest.class.getName());
        String stringExtra = getIntent().getStringExtra("cid");
        if (stringExtra == null) {
            stringExtra = new String();
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("name");
        if (stringExtra2 == null) {
            stringExtra2 = new String();
        }
        if (serializableExtra3 != null) {
            str = "change_music_page";
        } else {
            str = "scheme";
        }
        if (serializableExtra3 instanceof ChooseMusicRequest) {
            chooseMusicRequest = (ChooseMusicRequest) serializableExtra3;
        } else {
            chooseMusicRequest = null;
        }
        MusicListRequest musicListRequest = new MusicListRequest(stringExtra, stringExtra2, false, str, chooseMusicRequest);
        MusicListFragmentV2 musicListFragmentV22 = new MusicListFragmentV2();
        Bundle bundle4 = new Bundle();
        bundle4.putSerializable(MusicListRequest.class.getName(), musicListRequest);
        musicListFragmentV22.setArguments(bundle4);
        FragmentTransaction fragmentTransactionBeginTransaction3 = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction3.add(R.id.hkp, musicListFragmentV22);
        fragmentTransactionBeginTransaction3.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicWrapperActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("MusicWrapperActivityV2");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && i2 == -1) {
            setResult(-1, intent);
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
