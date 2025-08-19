package com.ss.android.ugc.aweme.dsp.publish;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14R6;
import X.C2191221Aib;
import X.C543001xJ;
import X.InterfaceC2192081Ajz;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PublishLunaMusicAnchorSelectActivity extends AbstractActivityC2192071Ajy implements InterfaceC2192081Ajz {
    public C2191221Aib g;

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        return c4();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010023);
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        C2191221Aib c2191221Aib = this.g;
        if (c2191221Aib == null) {
            C2191221Aib c2191221Aib2 = new C2191221Aib(true);
            this.g = c2191221Aib2;
            return c2191221Aib2;
        }
        return c2191221Aib;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2191221Aib c2191221Aib = this.g;
        if (c2191221Aib != null) {
            c2191221Aib.LJ();
        }
    }

    public final MDPageKey c4() {
        MDPageKey mDPageKey = (MDPageKey) getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (mDPageKey == null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "publisher_star_single_song");
            getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            return mDPageKeyLIZ;
        }
        return mDPageKey;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pu.pub57", "com_ss_android_ugc_aweme_dsp_publish_PublishLunaMusicAnchorSelectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pu.pub57", "com_ss_android_ugc_aweme_dsp_publish_PublishLunaMusicAnchorSelectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String enterFrom;
        MobParam mobParam;
        MobParam mobParam2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        PageContext pageContext = this.c;
        HashMap<String, String> extra = null;
        if (pageContext != null && (mobParam2 = pageContext.c) != null) {
            enterFrom = mobParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        PageContext pageContext2 = this.c;
        if (pageContext2 != null && (mobParam = pageContext2.c) != null) {
            extra = mobParam.getExtra();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (extra != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C543001xJ.LIZ(extra, eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("star_single_song_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicLogUtils", "com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicLogUtils", "logStarSingleSongPageShow", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        String string;
        HashMap<String, String> extra;
        HashMap<String, String> extra2;
        String string2;
        String string3;
        String string4;
        PageContext pageContext = new PageContext(c4(), "publisher_star_single_song");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("anchor_extra");
        } else {
            string = null;
        }
        MobParam mobParam = pageContext.c;
        if (mobParam != null) {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null || (string4 = extras2.getString("enter_from")) == null) {
                string4 = "";
            }
            mobParam.setEnterFrom(string4);
        }
        MobParam mobParam2 = pageContext.c;
        if (mobParam2 != null) {
            Bundle extras3 = getIntent().getExtras();
            if (extras3 == null || (string3 = extras3.getString("previous_page")) == null) {
                string3 = "";
            }
            mobParam2.setPreviousPage(string3);
        }
        MobParam mobParam3 = pageContext.c;
        if (mobParam3 != null && (extra2 = mobParam3.getExtra()) != null) {
            Bundle extras4 = getIntent().getExtras();
            if (extras4 == null || (string2 = extras4.getString("shoot_way")) == null) {
                string2 = "";
            }
            extra2.put("shoot_way", string2);
        }
        try {
            if (string == null) {
                string = "";
            }
            JSONObject jSONObject = new JSONObject(string);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next).toString());
            }
            MobParam mobParam4 = pageContext.c;
            if (mobParam4 != null && (extra = mobParam4.getExtra()) != null) {
                extra.putAll(map);
            }
            Result.m1866constructorimpl(map);
            return pageContext;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pu.pub57", "cpagcon5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return pageContext;
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objClone;
        Bundle bundle2;
        String name = PublishLunaMusicAnchorSelectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d0);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        PageContext pageContext = this.c;
        Bundle extras = getIntent().getExtras();
        PublishLunaMusicAnchorSelectFragment publishLunaMusicAnchorSelectFragment = new PublishLunaMusicAnchorSelectFragment(0);
        Bundle bundle3 = null;
        if (extras != null) {
            objClone = extras.clone();
        } else {
            objClone = null;
        }
        if ((objClone instanceof Bundle) && (bundle2 = (Bundle) objClone) != null) {
            bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
            bundle3 = bundle2;
        }
        publishLunaMusicAnchorSelectFragment.setArguments(bundle3);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.ixm, publishLunaMusicAnchorSelectFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C2191221Aib c2191221Aib = this.g;
        if (c2191221Aib != null) {
            c2191221Aib.LIZLLL(this.c);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PublishLunaMusicAnchorSelectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
