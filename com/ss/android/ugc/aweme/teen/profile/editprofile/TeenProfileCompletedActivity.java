package com.ss.android.ugc.aweme.teen.profile.editprofile;

import X.AbstractActivityC1514205pZ;
import X.C05PQ;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S1100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.NonRecurrNumberPicker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenProfileCompletedActivity extends AbstractActivityC1514205pZ {
    public Map<Integer, View> w = new LinkedHashMap();

    @Override // X.AbstractActivityC1514205pZ
    public final int B4() {
        return 1;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final boolean a4(boolean z, boolean z2) {
        return z && z2;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final int getLayout() {
        return R.layout.__res_0x7f0d36b5;
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View k4() {
        return _$_findCachedViewById(R.id.z9c);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View n4() {
        return _$_findCachedViewById(R.id.fb3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X4("drag");
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View q4() {
        return _$_findCachedViewById(R.id.j2f);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final View t4() {
        return _$_findCachedViewById(R.id.b_e_res_0x7f0a1325);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final NonRecurrNumberPicker H4() {
        return (NonRecurrNumberPicker) _$_findCachedViewById(R.id.z6w);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final TextView h4() {
        return (TextView) _$_findCachedViewById(R.id._9c_res_0x7f0a05db);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final TextView l4() {
        return (TextView) _$_findCachedViewById(R.id.yyd);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final ImageView r4() {
        return (ImageView) _$_findCachedViewById(R.id.z9e);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final NonRecurrNumberPicker w4() {
        return (NonRecurrNumberPicker) _$_findCachedViewById(R.id.z6v);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC1514205pZ, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.TeenProfileCompletedActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileCompletedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void L4() {
        UiExtKt.LJ(_$_findCachedViewById(R.id.ub3), AFLambdaS354S0000000_2.get$arr$(173));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z_i_res_0x7f0aaad7);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 4169));
        }
        NumberPicker numberPicker = (NumberPicker) _$_findCachedViewById(R.id.z6w);
        if (numberPicker != null) {
            numberPicker.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
            numberPicker.invalidate();
        }
        NumberPicker numberPicker2 = (NumberPicker) _$_findCachedViewById(R.id.z6v);
        if (numberPicker2 != null) {
            numberPicker2.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
            numberPicker2.invalidate();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.w == null) {
            this.w = new LinkedHashMap();
        }
        View viewFindViewById = this.w.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.w.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void X4(String str) {
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f118986);
        builder.setPositiveTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
        builder.setMessage(R.string.__res_0x7f118985);
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.05pX
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("if_back", 1);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_profile_collection_cancel_check", mapBuilder);
            }
        });
        builder.setPositiveButton(R.string.__res_0x7f118984, new DialogInterface.OnClickListener() { // from class: X.05pY
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("if_back", 1);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_profile_collection_cancel_check", mapBuilder);
            }
        });
        builder.setNegativeButton(R.string.__res_0x7f118983, new ACListenerS66S1100000_2(this, str, 2));
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        Intrinsics.checkNotNullExpressionValue(dialogShowDmtDialog, "showDmtDialog(...)");
        C05PQ.LIZ(dialogShowDmtDialog);
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void V4(int i) {
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (zIsNightMode) {
                        ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f085e50);
                        ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f085e58);
                    } else {
                        ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f0815fd);
                        ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f081600);
                    }
                    ((TextView) _$_findCachedViewById(R.id.b_g_res_0x7f0a1327)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
                    ((TextView) _$_findCachedViewById(R.id.j2h)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
                    return;
                }
                return;
            }
            if (zIsNightMode) {
                ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f085e51);
                ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f085e57);
            } else {
                ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f0815fe);
                ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f0815ff);
            }
            ((TextView) _$_findCachedViewById(R.id.b_g_res_0x7f0a1327)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
            ((TextView) _$_findCachedViewById(R.id.j2h)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
            return;
        }
        if (zIsNightMode) {
            ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f085e50);
            ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f085e57);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.b_f_res_0x7f0a1326)).setImageResource(R.drawable.__res_0x7f0815fd);
            ((ImageView) _$_findCachedViewById(R.id.j2g)).setImageResource(R.drawable.__res_0x7f0815ff);
        }
        ((TextView) _$_findCachedViewById(R.id.b_g_res_0x7f0a1327)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
        ((TextView) _$_findCachedViewById(R.id.j2h)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
    }

    @Override // X.AbstractActivityC1514205pZ
    public final void N4(boolean z, boolean z2) {
        if (!z) {
            if (!z2) {
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f1189de).show();
                return;
            } else {
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f1189a7).show();
                return;
            }
        }
        if (z2) {
            return;
        }
        DmtToast.makeNeutralToast(this, R.string.__res_0x7f1189a6).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCompletedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
