package com.ss.android.ugc.aweme.im.group.impl.business.join.router;

import X.AbstractActivityC1297010jkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1837050xnQ;
import X.C1837060xnR;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupApplyTrackFix2Setting;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ConfirmEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ThirdEnterGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.IMTeenModeDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupJoinDialogActivity extends AbstractActivityC1297010jkO {
    public static Consumer<Boolean> b;
    public BaseEnterGroupDialogFragment a;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BaseEnterGroupDialogFragment baseEnterGroupDialogFragment = this.a;
        if (baseEnterGroupDialogFragment != null) {
            baseEnterGroupDialogFragment.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.jo.ro.gro43", "com_ss_android_ugc_aweme_im_group_impl_business_join_router_GroupJoinDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.jo.ro.gro43", "com_ss_android_ugc_aweme_im_group_impl_business_join_router_GroupJoinDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        HashMap map;
        ThirdEnterGroupDialog thirdEnterGroupDialog;
        ThirdEnterGroupDialog thirdEnterGroupDialog2;
        String stringExtra;
        String str;
        IMEnterGroupDialog iMEnterGroupDialog;
        SerializableMap serializableMap;
        DialogFragment iMTeenModeDialogFragment;
        String name = GroupJoinDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163e);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Consumer<Boolean> consumer = null;
        map = null;
        map = null;
        Map<String, String> map2 = null;
        if (platformAbility.getSecurityCompliance().isTeenModeON()) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("TeenModeDialogFragment");
            if (!(fragmentFindFragmentByTag instanceof IMTeenModeDialogFragment) || (iMTeenModeDialogFragment = (DialogFragment) fragmentFindFragmentByTag) == null) {
                iMTeenModeDialogFragment = new IMTeenModeDialogFragment();
            }
            iMTeenModeDialogFragment.show(getSupportFragmentManager(), "TeenModeDialogFragment");
            return;
        }
        if (!platformAbility.getAccount().isLogin()) {
            IMLog.i("用户未登录");
            finish();
            return;
        }
        String str2 = "";
        if (getIntent().getIntExtra("show_dialog_type", 0) == 1) {
            overridePendingTransition(0, 0);
            String stringExtra2 = getIntent().getStringExtra("ticket");
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = getIntent().getStringExtra("biz_ext_key");
            }
            int intExtra = getIntent().getIntExtra("secret_type", 0);
            int intExtra2 = getIntent().getIntExtra("source_type", 0);
            String stringExtra3 = getIntent().getStringExtra("sec_uid");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            String stringExtra4 = getIntent().getStringExtra("enter_from");
            String stringExtra5 = getIntent().getStringExtra("cid");
            String stringExtra6 = getIntent().getStringExtra("inflow_type");
            if (IMGroupApplyTrackFix2Setting.LIZ()) {
                Serializable serializableExtra = getIntent().getSerializableExtra("group_apply_mob_param");
                if ((serializableExtra instanceof SerializableMap) && (serializableMap = (SerializableMap) serializableExtra) != null) {
                    map2 = serializableMap.getMap();
                }
                stringExtra = getIntent().getStringExtra("enter_method");
                str = stringExtra4;
            } else {
                stringExtra = null;
                str = null;
            }
            if ("share_link_h5".equals(stringExtra4)) {
                str = "link";
                stringExtra = "click_share_link_h5";
            } else {
                String stringExtra7 = getIntent().getStringExtra("group_apply_enter_method");
                if (stringExtra7 != null) {
                    stringExtra = stringExtra7;
                }
                String stringExtra8 = getIntent().getStringExtra("group_apply_enter_from");
                if (stringExtra8 != null) {
                    str = stringExtra8;
                }
            }
            C1837060xnR c1837060xnR = new C1837060xnR();
            c1837060xnR.LIZ.LIZLLL = stringExtra2;
            c1837060xnR.LIZ(stringExtra3);
            c1837060xnR.LIZ.LIZ = stringExtra5;
            Integer numValueOf = Integer.valueOf(intExtra);
            C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
            c1837050xnQ.LIZJ = numValueOf;
            c1837050xnQ.LJJI = intExtra2;
            c1837050xnQ.LJIIZILJ = stringExtra4;
            c1837050xnQ.LJJJJJ = stringExtra6;
            c1837050xnQ.LJJJ = str;
            c1837050xnQ.LJJIZ = stringExtra;
            String stringExtra9 = getIntent().getStringExtra("token_type");
            if (stringExtra9 != null) {
                str2 = stringExtra9;
            }
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("token_type", str2));
            C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
            c1837050xnQ2.LJIIIIZZ = mapMapOf;
            c1837050xnQ2.LJIIJ = map2;
            ConfirmEnterGroupDialog.Companion.getClass();
            ConfirmEnterGroupDialog confirmEnterGroupDialog = new ConfirmEnterGroupDialog();
            this.a = confirmEnterGroupDialog;
            confirmEnterGroupDialog.setDismissCallBack(new ALambdaS867S0100000_36(this, 323));
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (supportFragmentManager == null) {
                return;
            }
            BaseEnterGroupDialogFragment baseEnterGroupDialogFragment = this.a;
            if (!(baseEnterGroupDialogFragment instanceof ConfirmEnterGroupDialog) || (iMEnterGroupDialog = (IMEnterGroupDialog) baseEnterGroupDialogFragment) == null) {
                return;
            }
            iMEnterGroupDialog.showDialog(supportFragmentManager, "ConfirmEnterGroupDialog", c1837050xnQ2);
            return;
        }
        Integer numValueOf2 = Integer.valueOf(getIntent().getIntExtra("source_type", -1));
        String stringExtra10 = getIntent().getStringExtra("biz_ext_key");
        Serializable serializableExtra2 = getIntent().getSerializableExtra("params_ext_key");
        if (serializableExtra2 instanceof HashMap) {
            map = (HashMap) serializableExtra2;
        } else {
            map = null;
        }
        String stringExtra11 = getIntent().getStringExtra("enter_from");
        if (stringExtra11 != null) {
            str2 = stringExtra11;
        }
        if (getIntent().getBooleanExtra("with_callback_key", false)) {
            consumer = b;
        }
        String stringExtra12 = getIntent().getStringExtra("inflow_type");
        if (!TextUtils.isEmpty(stringExtra10) && numValueOf2 != null) {
            C1837050xnQ c1837050xnQ3 = new C1837060xnR().LIZ;
            c1837050xnQ3.LIZJ = numValueOf2;
            c1837050xnQ3.LIZLLL = stringExtra10;
            c1837050xnQ3.LJIIIIZZ = map;
            c1837050xnQ3.LJIIZILJ = str2;
            c1837050xnQ3.LJJJJJ = stringExtra12;
            ThirdEnterGroupDialog.Companion.getClass();
            ThirdEnterGroupDialog thirdEnterGroupDialog3 = new ThirdEnterGroupDialog();
            this.a = thirdEnterGroupDialog3;
            thirdEnterGroupDialog3.setSuccessAddGroupCallBack(consumer);
            BaseEnterGroupDialogFragment baseEnterGroupDialogFragment2 = this.a;
            if ((baseEnterGroupDialogFragment2 instanceof ThirdEnterGroupDialog) && (thirdEnterGroupDialog2 = (ThirdEnterGroupDialog) baseEnterGroupDialogFragment2) != null) {
                thirdEnterGroupDialog2.setDismissCallBack(new ALambdaS867S0100000_36(this, 322));
            }
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            BaseEnterGroupDialogFragment baseEnterGroupDialogFragment3 = this.a;
            if (!(baseEnterGroupDialogFragment3 instanceof ThirdEnterGroupDialog) || (thirdEnterGroupDialog = (ThirdEnterGroupDialog) baseEnterGroupDialogFragment3) == null) {
                return;
            }
            Intrinsics.checkNotNull(supportFragmentManager2);
            thirdEnterGroupDialog.showDialog(supportFragmentManager2, "ThirdEnterGroupDialog", c1837050xnQ3);
            return;
        }
        IMLog.LIZIZ("GroupJoinDialogActivity", "bizExt or sourceType is null");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupJoinDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
