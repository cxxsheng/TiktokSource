package com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage;

import X.AbstractC2194381Anh;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2192451Aka;
import X.C2192731Al2;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.InterfaceC2191971Ajo;
import X.InterfaceC2193831Amo;
import X.InterfaceC2199061AvF;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.ui.TitleBarView;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaSubPlayerFragment;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicDspSubPlayerActivity extends CommonSinglePlayerActivity implements InterfaceC2199061AvF {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f9637m;
    public StayDspPlayerEvent j;
    public String k;
    public boolean l;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        f9637m = false;
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        DspPlaylist dspPlaylistLJIILIIL;
        super.finish();
        C2192451Aka c2192451Aka = new C2192451Aka() { // from class: X.1AiX
        };
        AbstractC2194381Anh abstractC2194381AnhD4 = d4();
        if (abstractC2194381AnhD4 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhD4.LJIILIIL()) != null) {
            dspPlaylistLJIILIIL.LJIIJJI();
        }
        EventBusWrapper.post(c2192451Aka);
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        f9637m = true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final AbstractC2194381Anh d4() {
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            if (Intrinsics.areEqual(this.k, "TYPE_CONTROLLER_MAIN")) {
                C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
                if (c2191221AibLIZLLL != null) {
                    return c2191221AibLIZLLL.LIZ;
                }
                return null;
            }
            C2191221Aib c2191221AibLIZLLL2 = C2191621AjF.LIZLLL(mDPageKey);
            if (c2191221AibLIZLLL2 != null) {
                return c2191221AibLIZLLL2.LIZIZ;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final void l4() {
        Serializable serializableExtra;
        StayDspPlayerEvent stayDspPlayerEvent;
        super.l4();
        Intent intent = getIntent();
        String stringExtra = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("stay_dsp_player");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof StayDspPlayerEvent) {
            stayDspPlayerEvent = (StayDspPlayerEvent) serializableExtra;
        } else {
            stayDspPlayerEvent = null;
        }
        this.j = stayDspPlayerEvent;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra = intent2.getStringExtra("KEY_PLAY_CONTROLLER_TYPE");
        }
        this.k = stringExtra;
        Intent intent3 = getIntent();
        boolean z = false;
        if (intent3 != null && intent3.getBooleanExtra("mini_luna", false)) {
            z = true;
        }
        this.l = z;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        C2192731Al2 c2192731Al2;
        InterfaceC2191971Ajo interfaceC2191971Ajo;
        StayDspPlayerEvent stayDspPlayerEvent = this.j;
        if (stayDspPlayerEvent != null) {
            stayDspPlayerEvent.setPageDuration(SystemClock.elapsedRealtime() - this.a);
        }
        MusicLoggerUtil.LJJLIIIJLJLI(this.j);
        super.onDestroy();
        AbstractC2194381Anh abstractC2194381AnhD4 = d4();
        if ((abstractC2194381AnhD4 instanceof C2192731Al2) && (c2192731Al2 = (C2192731Al2) abstractC2194381AnhD4) != null && (interfaceC2191971Ajo = c2192731Al2.c) != null) {
            ServiceCenter.LIZ.LIZIZ(c2192731Al2.a, InterfaceC2191971Ajo.class, interfaceC2191971Ajo);
        }
        AbstractC2194381Anh abstractC2194381AnhD42 = d4();
        if (abstractC2194381AnhD42 != null) {
            abstractC2194381AnhD42.LJJIJIIJI(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla9.singlepage.sub1.MusicDspSubPlayerActivity", "com_ss_android_ugc_aweme_dsp_playpage_singlepage_subpage_MusicDspSubPlayerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla9.singlepage.sub1.MusicDspSubPlayerActivity", "com_ss_android_ugc_aweme_dsp_playpage_singlepage_subpage_MusicDspSubPlayerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity
    public final MDBaseFragment k4() {
        MDBaseFragment mDSubPlayerFragment;
        if (this.l) {
            PageContext pageContext = this.c;
            String str = this.k;
            mDSubPlayerFragment = new MDLunaSubPlayerFragment(new InterfaceC2193831Amo() { // from class: X.1Ajm
                @Override // X.InterfaceC2193831Amo
                public final void onEnter() {
                    TitleBarView titleBarView = this.LIZ.h;
                    if (titleBarView != null) {
                        titleBarView.setVisibility(4);
                    }
                }

                @Override // X.InterfaceC2193831Amo
                public final void onExit() {
                    TitleBarView titleBarView = this.LIZ.h;
                    if (titleBarView != null) {
                        titleBarView.setVisibility(0);
                    }
                }
            });
            mDSubPlayerFragment.setArguments(new Bundle());
            Bundle arguments = mDSubPlayerFragment.getArguments();
            if (arguments != null) {
                arguments.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
            }
            Bundle arguments2 = mDSubPlayerFragment.getArguments();
            if (arguments2 != null) {
                arguments2.putString("KEY_PLAY_CONTROLLER_TYPE", str);
            }
        } else {
            PageContext pageContext2 = this.c;
            String str2 = this.k;
            mDSubPlayerFragment = new MDSubPlayerFragment();
            mDSubPlayerFragment.setArguments(new Bundle());
            Bundle arguments3 = mDSubPlayerFragment.getArguments();
            if (arguments3 != null) {
                arguments3.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext2);
            }
            Bundle arguments4 = mDSubPlayerFragment.getArguments();
            if (arguments4 != null) {
                arguments4.putString("KEY_PLAY_CONTROLLER_TYPE", str2);
                return mDSubPlayerFragment;
            }
        }
        return mDSubPlayerFragment;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.singlepage.CommonSinglePlayerActivity, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C2192731Al2 c2192731Al2;
        String name = MusicDspSubPlayerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        AbstractC2194381Anh abstractC2194381AnhD4 = d4();
        if ((abstractC2194381AnhD4 instanceof C2192731Al2) && (c2192731Al2 = (C2192731Al2) abstractC2194381AnhD4) != null && c2192731Al2.c != null) {
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = c2192731Al2.a;
            serviceCenter.getClass();
            ServiceCenter.LJFF(InterfaceC2191971Ajo.class, str);
        }
        AbstractC2194381Anh abstractC2194381AnhD42 = d4();
        if (abstractC2194381AnhD42 != null) {
            abstractC2194381AnhD42.LJJIJIIJI(false);
        }
        c4(this.i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicDspSubPlayerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
