package com.ss.android.ugc.vcd.migration;

import X.C0BEB;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2192108bc;
import X.C3241017k;
import X.C808410Vgi;
import X.InterfaceC808540Vgv;
import X.InterfaceC817150Vuo;
import Y.AObjectS157S0100000_19;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.ui.DashedLineView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.vcd.VcdCallbackManager;
import com.ss.android.ugc.vcd.migration.MigrationFlowActivity;
import com.ss.android.ugc.vcd.migration.MigrationSuccessActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MigrationFlowActivity extends AmeActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f14106m = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 357));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 356));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 355));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 611));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 713));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 610));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 609));
    public boolean i = true;
    public int j = -1;
    public final List<String> k = new ArrayList();
    public final C808410Vgi l = new InterfaceC808540Vgv() { // from class: X.0Vgi
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC808540Vgv
        public final void onSuccess() {
            String stringExtra = this.LIZ.getIntent().getStringExtra("enter_from");
            if (!TextUtils.isEmpty(stringExtra)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra);
                eventMapBuilderNewBuilder.appendParam("account_status", 3);
                TrackerAttributionWrapper.LIZJ("vcd_account_auth_success", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity$authorizeCallback$1", "onSuccess", "()V", "0", eventMapBuilderNewBuilder.builder());
            }
            if (((ArrayList) this.LIZ.k).contains("fans")) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", (String) C0BE8.LIZ(this.LIZ).getValue());
                TrackerAttributionWrapper.LIZJ("vcd_fans_page_success", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity$authorizeCallback$1", "onSuccess", "()V", "0", eventMapBuilderNewBuilder2.builder());
            }
            if (((ArrayList) this.LIZ.k).contains("relation")) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from", (String) C0BE8.LIZ(this.LIZ).getValue());
                TrackerAttributionWrapper.LIZJ("vcd_relation_page_success", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity", "com.ss.android.ugc.vcd.migration.MigrationFlowActivity$authorizeCallback$1", "onSuccess", "()V", "0", eventMapBuilderNewBuilder3.builder());
            }
            C0X1W.LIZ((Dialog) this.LIZ.g.getValue());
            VcdCallbackManager.LIZJ();
            this.LIZ.finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, new Intent(this.LIZ, (Class<?>) MigrationSuccessActivity.class));
        }

        @Override // X.InterfaceC808540Vgv
        public final void onFailed(final int i, final String str) {
            C0X1W.LIZ((Dialog) this.LIZ.g.getValue());
            Handler handler = (Handler) this.LIZ.e.getValue();
            final MigrationFlowActivity migrationFlowActivity = this.LIZ;
            handler.postDelayed(new Runnable() { // from class: X.07q2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MigrationFlowActivity migrationFlowActivity2 = migrationFlowActivity;
                    Integer numValueOf = Integer.valueOf(i);
                    String string = str;
                    if (numValueOf == null || numValueOf.intValue() < 0 || string == null || string.length() == 0) {
                        string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.network_unavailable);
                        Intrinsics.checkNotNull(string);
                    }
                    DmtToast.makeNegativeToast(migrationFlowActivity2, string).show();
                }
            }, 250L);
            Lazy lazy = VcdCallbackManager.LIZ;
            if (str == null) {
                str = "";
            }
            VcdCallbackManager.LIZIZ(i, str);
        }
    };

    public final C2192108bc[] Z3() {
        return (C2192108bc[]) this.f.getValue();
    }

    public final View X3() {
        ImageView imageView = new ImageView(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
        imageView.setImageResource(R.drawable.__res_0x7f087427);
        return imageView;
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() <= 1) {
            finish();
        } else {
            if (!isActive()) {
                return;
            }
            int i = this.j - 1;
            this.j = i;
            c4(i);
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.vc.mig.MigrationFlowActivity", "com_ss_android_ugc_vcd_migration_MigrationFlowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.vc.mig.MigrationFlowActivity", "com_ss_android_ugc_vcd_migration_MigrationFlowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void d4(int i) {
        Set<Integer> set = C3241017k.LIZ;
        if (set.contains(Integer.valueOf(i)) && i < ((DmtTextView[]) this.h.getValue()).length) {
            int size = set.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 == i) {
                    ((DmtTextView[]) this.h.getValue())[i2].setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f061a99));
                    ViewExtensionFunctionsKt.setBold(((DmtTextView[]) this.h.getValue())[i2], true, false);
                } else {
                    ((DmtTextView[]) this.h.getValue())[i2].setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06174f));
                    ViewExtensionFunctionsKt.setBold(((DmtTextView[]) this.h.getValue())[i2], false, false);
                }
            }
        }
    }

    public final void a4(Bundle bundle) {
        int i;
        int i2;
        Fragment c0beb;
        if (bundle != null) {
            i = bundle.getInt("next_step");
        } else {
            i = 0;
        }
        if (bundle != null) {
            i2 = bundle.getInt("curr_step");
        } else {
            i2 = -1;
        }
        this.j = i2;
        if (bundle != null) {
            bundle.putInt("curr_step", i);
            bundle.remove("next_step");
        }
        c4(i);
        Integer numValueOf = Integer.valueOf(i);
        if (CollectionsKt___CollectionsKt.contains(C3241017k.LIZ, numValueOf)) {
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    c0beb = new StopSyncFragment();
                } else if (numValueOf.intValue() == 1) {
                    c0beb = new AuthHotsoonFragment();
                } else if (numValueOf.intValue() == 2) {
                    c0beb = new C0BEB();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                c0beb.setArguments(bundle);
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                if (!this.i) {
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                }
                fragmentTransactionBeginTransaction.replace(R.id.q_d, c0beb, "");
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.j = i;
                this.i = false;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot create Fragment, unknown step ");
            sb.append(numValueOf);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot create Fragment, unknown step ");
        sb2.append(numValueOf);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MigrationFlowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4424);
        getWindow().setStatusBarColor(-1);
        ViewUtils.LJIIIZ(this);
        ((TextTitleBar) _$_findCachedViewById(R.id.q_s)).getBackBtn().setImageResource(R.drawable.__res_0x7f087359);
        ((TextTitleBar) _$_findCachedViewById(R.id.q_s)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Vgu
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        ((LiveData) this.b.getValue()).observe(this, new AObjectS157S0100000_19(this, 105));
        ((LiveData) this.c.getValue()).observe(this, new AObjectS157S0100000_19(this, 106));
        ((LiveData) this.d.getValue()).setValue(getIntent().getStringExtra("enter_from"));
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
            extras.putInt("next_step", 0);
        }
        a4(extras);
    }

    public final void c4(int i) {
        if (C3241017k.LIZ.contains(Integer.valueOf(i)) && i < Z3().length) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Y3(X3(), (ViewGroup) _$_findCachedViewById(R.id.q_j));
                        Y3(X3(), (ViewGroup) _$_findCachedViewById(R.id.q_k));
                        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.q_l);
                        C2192108bc c2192108bc = Z3()[2];
                        c2192108bc.setCircleColor(R.color.__res_0x7f061a99);
                        c2192108bc.setTextColor(R.color.__res_0x7f061a99);
                        Y3(c2192108bc, viewGroup);
                        ((DashedLineView) _$_findCachedViewById(R.id.q_e)).LIZ(R.color.__res_0x7f06069b, false);
                        ((DashedLineView) _$_findCachedViewById(R.id.q_f)).LIZ(R.color.__res_0x7f061a99, true);
                        d4(i);
                        return;
                    }
                    return;
                }
                Y3(X3(), (ViewGroup) _$_findCachedViewById(R.id.q_j));
                ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.q_k);
                C2192108bc c2192108bc2 = Z3()[1];
                c2192108bc2.setCircleColor(R.color.__res_0x7f061a99);
                c2192108bc2.setTextColor(R.color.__res_0x7f061a99);
                Y3(c2192108bc2, viewGroup2);
                ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.q_l);
                C2192108bc c2192108bc3 = Z3()[2];
                c2192108bc3.setCircleColor(R.color.__res_0x7f06174f);
                c2192108bc3.setTextColor(R.color.__res_0x7f06174f);
                Y3(c2192108bc3, viewGroup3);
                ((DashedLineView) _$_findCachedViewById(R.id.q_e)).LIZ(R.color.__res_0x7f061a99, true);
                ((DashedLineView) _$_findCachedViewById(R.id.q_f)).LIZ(R.color.__res_0x7f060d9d, true);
                d4(i);
                return;
            }
            ViewGroup viewGroup4 = (ViewGroup) _$_findCachedViewById(R.id.q_j);
            C2192108bc c2192108bc4 = Z3()[0];
            c2192108bc4.setCircleColor(R.color.__res_0x7f061a99);
            c2192108bc4.setTextColor(R.color.__res_0x7f061a99);
            Y3(c2192108bc4, viewGroup4);
            ViewGroup viewGroup5 = (ViewGroup) _$_findCachedViewById(R.id.q_k);
            C2192108bc c2192108bc5 = Z3()[1];
            c2192108bc5.setCircleColor(R.color.__res_0x7f06174f);
            c2192108bc5.setTextColor(R.color.__res_0x7f06174f);
            Y3(c2192108bc5, viewGroup5);
            ViewGroup viewGroup6 = (ViewGroup) _$_findCachedViewById(R.id.q_l);
            C2192108bc c2192108bc6 = Z3()[2];
            c2192108bc6.setCircleColor(R.color.__res_0x7f06174f);
            c2192108bc6.setTextColor(R.color.__res_0x7f06174f);
            Y3(c2192108bc6, viewGroup6);
            ((DashedLineView) _$_findCachedViewById(R.id.q_e)).LIZ(R.color.__res_0x7f060d9d, true);
            ((DashedLineView) _$_findCachedViewById(R.id.q_f)).LIZ(R.color.__res_0x7f060d9d, true);
            d4(i);
        }
    }

    public static void Y3(View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
        }
        if (viewGroup.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        viewGroup.addView(view);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MigrationFlowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
