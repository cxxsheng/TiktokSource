package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2187561Ach;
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
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz {
    public static final /* synthetic */ int i = 0;
    public MDBaseFragment g;
    public C2191221Aib h;

    static {
        new C2187561Ach();
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        PageContext pageContext;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
        if (!(parcelableExtra instanceof PageContext) || (pageContext = (PageContext) parcelableExtra) == null) {
            return null;
        }
        return pageContext.b;
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        PageContext pageContext;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
        if (!(parcelableExtra instanceof PageContext) || (pageContext = (PageContext) parcelableExtra) == null) {
            return null;
        }
        pageContext.a = "playlist_detail";
        MobParam mobParam = pageContext.c;
        if (mobParam != null) {
            mobParam.setPageName("playlist_detail");
        }
        return pageContext;
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        boolean booleanExtra = getIntent().getBooleanExtra("mini_luna", false);
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib == null) {
            C2191221Aib c2191221Aib2 = new C2191221Aib(booleanExtra);
            this.h = c2191221Aib2;
            return c2191221Aib2;
        }
        return c2191221Aib;
    }

    @Override // X.AbstractActivityC2192071Ajy, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("playlist_id", getIntent().getStringExtra("intent_key_playlist_id"));
        setResult(0, intent);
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

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistDetailActivity", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistDetailActivity", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MDBaseFragment musicPlaylistDetailFragment;
        String name = MusicPlaylistDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C2191221Aib c2191221Aib = this.h;
        if (c2191221Aib != null) {
            c2191221Aib.LIZLLL(this.c);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d3);
        String stringExtra = getIntent().getStringExtra("intent_key_playlist_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        int intExtra = getIntent().getIntExtra("intent_key_playlist_category", 2);
        Serializable serializableExtra = getIntent().getSerializableExtra("intent_key_playlist_info");
        if (!(serializableExtra instanceof SongListInfo)) {
            serializableExtra = null;
        }
        String stringExtra2 = getIntent().getStringExtra("EXTRA_KEY_OWNER_USER_ID");
        int intExtra2 = getIntent().getIntExtra("EXTRA_KEY_FROM_MY_LIBRARY", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("EXTRA_KEY_FROM_PUBLISHER", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("mini_luna", false);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO");
        int intExtra3 = getIntent().getIntExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", 0);
        if (booleanExtra) {
            PageContext pageContext = this.c;
            musicPlaylistDetailFragment = new MusicPlaylistDetailPreviewFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("intent_key_playlist_id", stringExtra);
            bundle2.putInt("intent_key_playlist_category", intExtra);
            bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
            bundle2.putParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", parcelableExtra);
            bundle2.putInt("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", intExtra3);
            if (serializableExtra != null) {
                bundle2.putSerializable("intent_key_playlist_info", serializableExtra);
            }
            bundle2.putBoolean("mini_luna", booleanExtra2);
            musicPlaylistDetailFragment.setArguments(bundle2);
        } else {
            PageContext pageContext2 = this.c;
            musicPlaylistDetailFragment = new MusicPlaylistDetailFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putString("intent_key_playlist_id", stringExtra);
            bundle3.putInt("intent_key_playlist_category", intExtra);
            bundle3.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext2);
            if (serializableExtra != null) {
                bundle3.putSerializable("intent_key_playlist_info", serializableExtra);
            }
            bundle3.putString("EXTRA_KEY_OWNER_USER_ID", stringExtra2);
            bundle3.putInt("EXTRA_KEY_FROM_MY_LIBRARY", intExtra2);
            bundle3.putBoolean("mini_luna", booleanExtra2);
            musicPlaylistDetailFragment.setArguments(bundle3);
        }
        this.g = musicPlaylistDetailFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        MDBaseFragment mDBaseFragment = this.g;
        if (mDBaseFragment != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ixo, mDBaseFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
