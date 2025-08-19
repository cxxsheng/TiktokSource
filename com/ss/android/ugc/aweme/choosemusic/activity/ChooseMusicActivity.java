package com.ss.android.ugc.aweme.choosemusic.activity;

import X.AbstractC1228950hyc;
import X.C1234190i74;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1344890kzc;
import X.C1DMC;
import X.C21420018lP;
import X.C305430BrO;
import X.C507970JpI;
import X.C677330Qam;
import X.C901060ZGj;
import X.InterfaceC2258911DMw;
import Y.ACListenerS29S0200000_16;
import Y.AObjectS154S0100000_16;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.choosemusic.activity.ChooseMusicActivity;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPickerDiscoveryRefactor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicActivity extends AppCompatActivity implements C1DMC {
    public DmtTextView a;
    public RelativeLayout b;
    public Type c = Type.Normal;
    public String d;
    public String e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes9.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Lyric;
        public static final Type Normal;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Normal", 0);
            Normal = type;
            Type type2 = new Type("Lyric", 1);
            Lyric = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        KeyboardUtils.dismissKeyboard(this.a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().leave(this, "music_select");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().pause(this, "music_select", this.d, this.e);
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

    @Override // X.C1DMC
    public final InterfaceC2258911DMw LLLLLJIL() {
        ActivityResultCaller activityResultCallerFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
        if (activityResultCallerFindFragmentById instanceof ChooseMusicFragment) {
            return (InterfaceC2258911DMw) activityResultCallerFindFragmentById;
        }
        if (activityResultCallerFindFragmentById instanceof LyricChooseMusicFragment) {
            return (InterfaceC2258911DMw) activityResultCallerFindFragmentById;
        }
        throw new IllegalStateException("no SearchHost");
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().end("tool_performance_open_choose_music_panel", "animation_finished");
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cho.act.ChooseMusicActivity", "com_ss_android_ugc_aweme_choosemusic_activity_ChooseMusicActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cho.act.ChooseMusicActivity", "com_ss_android_ugc_aweme_choosemusic_activity_ChooseMusicActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById instanceof NewMusicDiscoveryFragment) {
            getSupportFragmentManager().popBackStack();
            return;
        }
        if (fragmentFindFragmentById instanceof ChooseMusicFragment) {
            RelativeLayout relativeLayout = this.b;
            if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
                View viewFindViewById = findViewById(R.id.back_btn);
                if (viewFindViewById != null) {
                    viewFindViewById.performClick();
                    return;
                }
                return;
            }
            SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = ((ChooseMusicFragment) fragmentFindFragmentById).B;
            if (searchMusicIntermediateWrapper == null) {
                return;
            }
            searchMusicIntermediateWrapper.LIZ();
            return;
        }
        super.onBackPressed();
        ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) getIntent().getSerializableExtra(ChooseMusicRequest.class.getName());
        if (chooseMusicRequest == null) {
            return;
        }
        W3(chooseMusicRequest, "click_back_key");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iLIZIZ;
        String name = ChooseMusicActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        IExternalService.Companion companion = IExternalService.Companion;
        ViewGroup.LayoutParams layoutParams = null;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideAVPerformance().step("tool_performance_open_choose_music_panel", "choose_music_onCreate");
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideAVPerformance().enter(this, "music_select");
        overridePendingTransition(R.anim.__res_0x7f010248, 0);
        if (bundle != null) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00df);
        final ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) getIntent().getSerializableExtra(ChooseMusicRequest.class.getName());
        ChooseMusicLyricRequest chooseMusicLyricRequest = (ChooseMusicLyricRequest) getIntent().getSerializableExtra(ChooseMusicLyricRequest.class.getName());
        if (chooseMusicRequest != null) {
            this.c = Type.Normal;
            this.d = chooseMusicRequest.getCreationId();
            this.e = chooseMusicRequest.getShootWay();
        } else if (chooseMusicLyricRequest != null) {
            this.c = Type.Lyric;
            this.d = chooseMusicLyricRequest.getCreationId();
            this.e = chooseMusicLyricRequest.getShootWay();
        } else {
            finish();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentById(R.id.hkp) == null) {
            int i = C677330Qam.LIZ[this.c.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    LyricChooseMusicFragment lyricChooseMusicFragment = new LyricChooseMusicFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable(ChooseMusicLyricRequest.class.getName(), chooseMusicLyricRequest);
                    lyricChooseMusicFragment.setArguments(bundle2);
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.add(R.id.hkp, lyricChooseMusicFragment);
                    fragmentTransactionBeginTransaction.commit();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ChooseMusicFragment chooseMusicFragment = new ChooseMusicFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable(ChooseMusicRequest.class.getName(), chooseMusicRequest);
                chooseMusicFragment.setArguments(bundle3);
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.hkp, chooseMusicFragment);
                fragmentTransactionBeginTransaction2.commit();
            }
        }
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.tv_title);
        this.a = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setFontType(FontName.BOLD);
            int i2 = C677330Qam.LIZ[this.c.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    Intrinsics.checkNotNull(chooseMusicLyricRequest);
                    dmtTextView.setText(chooseMusicLyricRequest.getTitle());
                    findViewById(R.id._0m4_res_0x7f0aad74).setBackgroundResource(R.drawable.__res_0x7f080fbd);
                    View viewFindViewById = findViewById(R.id.back_btn);
                    Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
                    ((ImageView) viewFindViewById).setImageResource(R.drawable.__res_0x7f08345c);
                    findViewById(R.id.os__res_0x7f0a62cc).setBackgroundResource(R.drawable.__res_0x7f080aeb);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                    findViewById(R.id.hkp).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D8000000"));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        this.b = (RelativeLayout) findViewById(R.id.title_bar);
        View viewFindViewById2 = findViewById(R.id.back_btn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS29S0200000_16(this, chooseMusicRequest, 30));
        C901060ZGj.LIZ(viewFindViewById2);
        GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "arguments");
        findViewById(R.id.space).setMinimumHeight(ScreenUtils.getStatusBarHeight());
        if (!C1344890kzc.LIZ()) {
            View viewFindViewById3 = findViewById(R.id.h5h);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
            if (layoutParams2 != null) {
                if (MusicPickerDiscoveryRefactor.LIZ()) {
                    iLIZIZ = 0;
                } else {
                    Context context = viewFindViewById3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLIZIZ = (C305430BrO.LIZIZ(context) / 10) - ScreenUtils.getStatusBarHeight();
                }
                layoutParams2.height = iLIZIZ;
                layoutParams = layoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById3, layoutParams);
            viewFindViewById3.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS29S0200000_16(this, chooseMusicRequest, 31));
        }
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(findViewById(R.id.ivt));
        Intrinsics.checkNotNull(viewPagerBottomSheetBehaviorFrom);
        AbstractC1228950hyc abstractC1228950hyc = new AbstractC1228950hyc() { // from class: X.1DNq
            @Override // X.AbstractC1228950hyc
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC1228950hyc
            public final void LIZIZ(View bottomSheet, int i3) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i3 == 5) {
                    ChooseMusicActivity chooseMusicActivity = this.a;
                    chooseMusicActivity.finish();
                    chooseMusicActivity.overridePendingTransition(0, 0);
                    ChooseMusicRequest chooseMusicRequest2 = chooseMusicRequest;
                    if (chooseMusicRequest2 != null) {
                        this.a.W3(chooseMusicRequest2, "slide");
                    }
                }
            }
        };
        ((ArrayList) viewPagerBottomSheetBehaviorFrom.q).clear();
        viewPagerBottomSheetBehaviorFrom.LJFF(abstractC1228950hyc);
        viewPagerBottomSheetBehaviorFrom.setHideable(true);
        viewPagerBottomSheetBehaviorFrom.setPeekHeight(ScreenUtils.getScreenHeight(this) + ScreenUtils.getNavigationBarHeight(this));
        ChooseMusicDataModel chooseMusicDataModelLIZ = C21420018lP.LIZ(this);
        ((LiveData) chooseMusicDataModelLIZ.B.getValue()).observe(this, new AObjectS154S0100000_16(this, 2));
        chooseMusicDataModelLIZ.fl1().observe(this, new C507970JpI(new ALambdaS900S0100000_16(this, 225)));
        chooseMusicDataModelLIZ.jl1().observe(this, new C507970JpI(new ALambdaS932S0100000_48(this, 48)));
    }

    public final void W3(ChooseMusicRequest chooseMusicRequest, String str) {
        C1234190i74.LIZ.LJFF().LJII(chooseMusicRequest.getCreationId(), chooseMusicRequest.getContentType(), chooseMusicRequest.getContentSource(), chooseMusicRequest.getShootWay(), chooseMusicRequest.getEnterFrom(), str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChooseMusicActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        MusicPassThroughResult musicPassThroughResult;
        MusicBuzModel selectMusic;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ChooseMusicActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086) {
            if (i2 == -1 && intent != null) {
                Serializable serializableExtra = intent.getSerializableExtra(MusicPassThroughResult.class.getName());
                if ((serializableExtra instanceof MusicPassThroughResult) && (selectMusic = (musicPassThroughResult = (MusicPassThroughResult) serializableExtra).getSelectMusic()) != null) {
                    Intent intent2 = new Intent();
                    ChooseMusicDResult chooseMusicDResult = new ChooseMusicDResult();
                    chooseMusicDResult.setSelectMusic(selectMusic);
                    chooseMusicDResult.setStartTime(musicPassThroughResult.getStartTime());
                    chooseMusicDResult.setMusicOrigin(musicPassThroughResult.getMusicOrigin());
                    intent2.putExtra(ChooseMusicDResult.class.getName(), chooseMusicDResult);
                    setResult(-1, intent2);
                    finish();
                }
            }
        } else if (i == 2201 && i2 == -1) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
            if ((fragmentFindFragmentById instanceof ChooseMusicFragment) && intent != null && (stringExtra = intent.getStringExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null) {
                ((ChooseMusicFragment) fragmentFindFragmentById).vV(stringExtra);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
