package com.ss.android.ugc.aweme.dsp.playlist.daily;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14R6;
import X.C2191221Aib;
import X.InterfaceC2192081Ajz;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniluna.idl.base.DailyPlaylistInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class DailyPlaylistDetailActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz {
    public static final /* synthetic */ int i = 0;
    public DailyPlayListMiniLunaGuideUseFragment g;
    public C2191221Aib h;

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return this.e;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib == null) {
            C2191221Aib c2191221Aib2 = new C2191221Aib(true);
            this.h = c2191221Aib2;
            return c2191221Aib2;
        }
        return c2191221Aib;
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        MDPageKey mDPageKey = (MDPageKey) getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (mDPageKey == null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "daily_playlist");
            getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            return mDPageKeyLIZ;
        }
        return mDPageKey;
    }

    @Override // X.AbstractActivityC2192071Ajy, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.e) {
            Intent intent = new Intent();
            intent.putExtra("intent_key_is_playing", getIntent().getBooleanExtra("intent_key_is_playing", false));
            setResult(-1, intent);
        }
        super.onBackPressed();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib != null) {
            c2191221Aib.LJ();
        }
        if (this.e) {
            List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
            MusicPlaylistDetailDataSource.LIZIZ();
        }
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
        PageContext pageContext;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
        if (!(parcelableExtra instanceof PageContext)) {
            parcelableExtra = null;
        }
        if (parcelableExtra != null) {
            MDPageKey pageKey = this.b;
            if (pageKey == null) {
                pageKey = T1();
            }
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            pageContext = new PageContext(pageKey, "daily_playlist_detail");
        } else {
            MDPageKey mDPageKeyT1 = this.b;
            if (mDPageKeyT1 == null) {
                mDPageKeyT1 = T1();
            }
            pageContext = new PageContext(mDPageKeyT1, "daily_playlist_detail");
        }
        pageContext.a = "daily_playlist_detail";
        MobParam mobParam = pageContext.c;
        if (mobParam != null) {
            mobParam.setPageName("daily_playlist_detail");
        }
        return pageContext;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.dai4.DailyPlaylistDetailActivity", "com_ss_android_ugc_aweme_dsp_playlist_daily_DailyPlaylistDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.dai4.DailyPlaylistDetailActivity", "com_ss_android_ugc_aweme_dsp_playlist_daily_DailyPlaylistDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        DailyPlaylistInfo dailyPlaylistInfo;
        String colorHexString;
        String colorHexString2;
        String colorHexString3;
        List<NetColour> baseColors;
        NetColour netColour;
        List<NetColour> baseColors2;
        NetColour netColour2;
        List<NetColour> baseColors3;
        NetColour netColour3;
        String name = DailyPlaylistDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib != null) {
            c2191221Aib.LIZLLL(this.c);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23c9);
        String stringExtra = getIntent().getStringExtra("intent_key_playlist_id");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        NetTrackColors netTrackColors = (NetTrackColors) getIntent().getParcelableExtra("intent_key_playlist_color");
        Parcelable parcelableExtra = getIntent().getParcelableExtra("intent_key_daily_playlist_info");
        if (parcelableExtra instanceof DailyPlaylistInfo) {
            dailyPlaylistInfo = (DailyPlaylistInfo) parcelableExtra;
        } else {
            dailyPlaylistInfo = null;
        }
        PageContext pageContext = this.c;
        DailyPlayListMiniLunaGuideUseFragment dailyPlayListMiniLunaGuideUseFragment = new DailyPlayListMiniLunaGuideUseFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        if (dailyPlaylistInfo != null) {
            String date = dailyPlaylistInfo.getDate();
            if (date != null) {
                str = date;
            }
            if (netTrackColors == null || (baseColors3 = netTrackColors.getBaseColors()) == null || (netColour3 = baseColors3.get(1)) == null || (colorHexString = netColour3.getColorHexString()) == null) {
                colorHexString = "#EDFEF6";
            }
            if (netTrackColors == null || (baseColors2 = netTrackColors.getBaseColors()) == null || (netColour2 = baseColors2.get(2)) == null || (colorHexString2 = netColour2.getColorHexString()) == null) {
                colorHexString2 = "#CEEDDE";
            }
            if (netTrackColors == null || (baseColors = netTrackColors.getBaseColors()) == null || (netColour = baseColors.get(4)) == null || (colorHexString3 = netColour.getColorHexString()) == null) {
                colorHexString3 = "#02B55A";
            }
            bundle2.putParcelable("intent_key_header_playlist_info", new MusicCardDailyPlaylistInfo(stringExtra, colorHexString, colorHexString2, colorHexString3, str, 96));
        }
        dailyPlayListMiniLunaGuideUseFragment.setArguments(bundle2);
        this.g = dailyPlayListMiniLunaGuideUseFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        DailyPlayListMiniLunaGuideUseFragment dailyPlayListMiniLunaGuideUseFragment2 = this.g;
        if (dailyPlayListMiniLunaGuideUseFragment2 != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ixk, dailyPlayListMiniLunaGuideUseFragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        StatusBarUtil.setStatusBarColor(this, 0);
        StatusBarUtil.LJ(this, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DailyPlaylistDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
