package com.ss.android.ugc.aweme.dsp.playlist.addsong;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2187571Aci;
import X.C2187871AdC;
import X.C2190321Ah9;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistAddSongActivity extends AbstractActivityC2192071Ajy {
    public static final /* synthetic */ int j = 0;
    public String g;
    public PublishPlaylistAnchorInfo h;
    public FeedAnchorPlaylistVideoCreatePageReportData i;

    static {
        new C2187571Aci();
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010023);
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.add29.MusicPlaylistAddSongActivity", "com_ss_android_ugc_aweme_dsp_playlist_addsong_MusicPlaylistAddSongActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.add29.MusicPlaylistAddSongActivity", "com_ss_android_ugc_aweme_dsp_playlist_addsong_MusicPlaylistAddSongActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfoLIZ;
        Fragment c2187871AdC;
        MobParam mobParam;
        String enterMethod;
        String strIsEmpty;
        String enterFrom;
        String name = MusicPlaylistAddSongActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d0);
        this.h = (PublishPlaylistAnchorInfo) getIntent().getParcelableExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO");
        this.i = (FeedAnchorPlaylistVideoCreatePageReportData) getIntent().getParcelableExtra("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO");
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        this.g = getIntent().getStringExtra("playlist_id");
        int intExtra = getIntent().getIntExtra("playlist_category", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("EXTRA_KEY_FROM_PUBLISHER", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("mini_luna", false);
        int intExtra2 = getIntent().getIntExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", 0);
        String str = this.g;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        PageContext pageContext = this.c;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.h;
        if (publishPlaylistAnchorInfo != null) {
            publishPlaylistAnchorInfoLIZ = publishPlaylistAnchorInfo.LIZ();
        } else {
            publishPlaylistAnchorInfoLIZ = null;
        }
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = this.i;
        if (booleanExtra) {
            c2187871AdC = new C2187871AdC();
        } else {
            c2187871AdC = new PlaylistAddSongFragment() { // from class: X.1Aef
                @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/dsp/playlist/addsong/MusicPlaylistAddSongFragment";
                }

                @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "MusicPlaylistAddSongFragment";
                }

                @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
                public final int layoutId() {
                    return R.layout.__res_0x7f0d2411;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment
                public final void HV() {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }

                {
                    MiniLunaPage.Companion.getClass();
                    new Page(null, MiniLunaPage.PLAYLIST_ADD_SONG, null);
                }
            };
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("playlist_id", str);
        bundle2.putInt("playlist_category", intExtra);
        bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        bundle2.putParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", publishPlaylistAnchorInfoLIZ);
        bundle2.putParcelable("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO", feedAnchorPlaylistVideoCreatePageReportData);
        bundle2.putBoolean("mini_luna", booleanExtra2);
        bundle2.putInt("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", intExtra2);
        c2187871AdC.setArguments(bundle2);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ixm, c2187871AdC);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        PageContext pageContext2 = this.c;
        if (pageContext2 != null) {
            mobParam = pageContext2.c;
        } else {
            mobParam = null;
        }
        String str3 = this.g;
        if (str3 != null) {
            str2 = str3;
        }
        if (mobParam != null) {
            enterMethod = mobParam.getEnterMethod();
            strIsEmpty = mobParam.isEmpty();
            enterFrom = mobParam.getEnterFrom();
        } else {
            enterMethod = null;
            strIsEmpty = null;
            enterFrom = null;
        }
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo2 = this.h;
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData2 = this.i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("is_empty", strIsEmpty);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo2);
        if (feedAnchorPlaylistVideoCreatePageReportData2 != null) {
            String str4 = feedAnchorPlaylistVideoCreatePageReportData2.a;
            if (str4 != null) {
                eventMapBuilderNewBuilder.appendParam("from_item_id", str4);
            }
            String str5 = feedAnchorPlaylistVideoCreatePageReportData2.b;
            if (str5 != null) {
                eventMapBuilderNewBuilder.appendParam("from_playlist_id", str5);
            }
            String str6 = feedAnchorPlaylistVideoCreatePageReportData2.c;
            if (str6 != null) {
                eventMapBuilderNewBuilder.appendParam("from_author_id", str6);
            }
            Long l = feedAnchorPlaylistVideoCreatePageReportData2.f;
            if (l != null) {
                eventMapBuilderNewBuilder.appendParam("num_of_playlist", String.valueOf(l.longValue()));
            }
            String str7 = feedAnchorPlaylistVideoCreatePageReportData2.g;
            if (str7 != null) {
                eventMapBuilderNewBuilder.appendParam("is_music_target", str7);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_add_song", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logEnterAddSong", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
        setOnActivityResultListener(100, new AmeSSActivity.IOnActivityResultListener() { // from class: X.1Acm
            @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == -1) {
                    this.a.setResult(-1);
                    this.a.finish();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistAddSongActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
