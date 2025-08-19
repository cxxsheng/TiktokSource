package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1486205l3;
import X.C231500oA;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeShowActivity extends BaseImSlideActivity {
    public static final RenamedLruCache<Long, Message> h;
    public ShareMergeFragment d;
    public Message e;
    public long f = -1;
    public ShareMergeOpenPath g;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "ShareMergeShowActivity";
    }

    static {
        RenamedLruCache<Long, Message> renamedLruCache;
        if (!C231500oA.LIZIZ) {
            renamedLruCache = null;
        } else {
            renamedLruCache = new RenamedLruCache<>(C231500oA.LIZ);
        }
        h = renamedLruCache;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        RenamedLruCache<Long, Message> renamedLruCache;
        super.onDestroy();
        if (C231500oA.LIZIZ && !isChangingConfigurations() && (renamedLruCache = h) != null) {
            renamedLruCache.remove(Long.valueOf(this.f));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeShowActivity", "com_ss_android_ugc_aweme_im_business_sharemergepage_ShareMergeShowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeShowActivity", "com_ss_android_ugc_aweme_im_business_sharemergepage_ShareMergeShowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ShareMergeOpenPath shareMergeOpenPath;
        Message message;
        String name = ShareMergeShowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1b4a);
        C1486205l3.LIZ(this);
        this.e = (Message) getIntent().getSerializableExtra("msg");
        Serializable serializableExtra = getIntent().getSerializableExtra("share_merge_open_path");
        if (serializableExtra instanceof ShareMergeOpenPath) {
            shareMergeOpenPath = (ShareMergeOpenPath) serializableExtra;
        } else {
            shareMergeOpenPath = null;
        }
        this.g = shareMergeOpenPath;
        boolean z = C231500oA.LIZIZ;
        if (z) {
            long longExtra = getIntent().getLongExtra("msgId", -1L);
            this.f = longExtra;
            RenamedLruCache<Long, Message> renamedLruCache = h;
            if (renamedLruCache != null && (message = renamedLruCache.get(Long.valueOf(longExtra))) != null) {
                this.e = message;
            }
        }
        if (this.e == null) {
            finish();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        ShareMergeFragment shareMergeFragment = (ShareMergeFragment) supportFragmentManager.findFragmentByTag("ShareMergeShowActivity");
        this.d = shareMergeFragment;
        if (shareMergeFragment == null) {
            Message msg = this.e;
            Intrinsics.checkNotNull(msg);
            ShareMergeOpenPath shareMergeOpenPath2 = this.g;
            Intrinsics.checkNotNullParameter(msg, "msg");
            ShareMergeFragment shareMergeFragment2 = new ShareMergeFragment();
            Bundle bundle2 = new Bundle();
            msg.getContent();
            if (z) {
                bundle2.putLong("key_msg_id", msg.getMsgId());
                bundle2.putSerializable("key_msg", msg);
            } else {
                bundle2.putSerializable("key_msg", msg);
            }
            if (shareMergeOpenPath2 != null) {
                bundle2.putSerializable("share_merge_open_path", shareMergeOpenPath2);
            }
            shareMergeFragment2.setArguments(bundle2);
            this.d = shareMergeFragment2;
        }
        ShareMergeFragment shareMergeFragment3 = this.d;
        if (shareMergeFragment3 != null) {
            fragmentTransactionBeginTransaction.replace(R.id.gif, shareMergeFragment3, "ShareMergeShowActivity");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            View viewFindViewById = findViewById(R.id.whj);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(0);
            }
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.reset();
            immersionBarWith.transparentStatusBar();
            immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
            immersionBarWith.init();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShareMergeShowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
