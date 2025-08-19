package com.ss.android.ugc.aweme.dsp.anchor;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14R6;
import X.C2189241AfP;
import X.C2191221Aib;
import X.InterfaceC2192081Ajz;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class FeedCreateMusicPlaylistActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz {
    public static final /* synthetic */ int l = 0;
    public FeedCreateMusicPlaylistFragment g;
    public C2191221Aib h;
    public String i = "";
    public int j;
    public FeedAnchorPlaylistVideoCreatePageReportData k;

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib == null) {
            C2191221Aib c2191221Aib2 = new C2191221Aib(false);
            this.h = c2191221Aib2;
            return c2191221Aib2;
        }
        return c2191221Aib;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib != null) {
            c2191221Aib.LJ();
        }
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "feed_anchor_playlist_video_create_page");
        getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
        return mDPageKeyLIZ;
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

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        MobParam mobParam;
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        PageContext pageContext = new PageContext(mDPageKey, "feed_anchor_playlist_video_create_page");
        DspParam dspParam = this.d;
        PageParam pageParam = null;
        if (dspParam != null) {
            mobParam = dspParam.getMobParam();
        } else {
            mobParam = null;
        }
        pageContext.c = mobParam;
        DspParam dspParam2 = this.d;
        if (dspParam2 != null) {
            pageParam = dspParam2.getPageParam();
        }
        pageContext.d = pageParam;
        return pageContext;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistActivity", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistActivity", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        PageContext pageContext;
        String name = FeedCreateMusicPlaylistActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_CREATE_PLAYLIST_CACHE");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.i = stringExtra;
        this.j = getIntent().getIntExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", 0);
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = (FeedAnchorPlaylistVideoCreatePageReportData) getIntent().getParcelableExtra("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO");
        this.k = feedAnchorPlaylistVideoCreatePageReportData;
        if (feedAnchorPlaylistVideoCreatePageReportData != null && (pageContext = this.c) != null) {
            MobParam mobParam = pageContext.c;
            if (mobParam == null) {
                mobParam = new MobParam();
            }
            mobParam.setQueueName(C2189241AfP.LJIIIZ.LIZ);
            String str2 = feedAnchorPlaylistVideoCreatePageReportData.d;
            if (str2 == null) {
                str2 = "";
            }
            mobParam.setEnterFrom(str2);
            String str3 = feedAnchorPlaylistVideoCreatePageReportData.d;
            if (str3 == null) {
                str3 = "";
            }
            mobParam.setPreviousPage(str3);
            String str4 = feedAnchorPlaylistVideoCreatePageReportData.e;
            if (str4 != null) {
                str = str4;
            }
            mobParam.setEnterMethod(str);
            pageContext.c = mobParam;
        }
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib != null) {
            c2191221Aib.LIZLLL(this.c);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23ca);
        PageContext pageContext2 = this.c;
        String cacheKey = this.i;
        int i = this.j;
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData2 = this.k;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = new FeedCreateMusicPlaylistFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext2);
        bundle2.putString("EXTRA_KEY_CREATE_PLAYLIST_CACHE", cacheKey);
        bundle2.putInt("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", i);
        bundle2.putParcelable("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO", feedAnchorPlaylistVideoCreatePageReportData2);
        feedCreateMusicPlaylistFragment.setArguments(bundle2);
        this.g = feedCreateMusicPlaylistFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment2 = this.g;
        if (feedCreateMusicPlaylistFragment2 != null) {
            fragmentTransactionBeginTransaction.replace(R.id.jix, feedCreateMusicPlaylistFragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FeedCreateMusicPlaylistActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
