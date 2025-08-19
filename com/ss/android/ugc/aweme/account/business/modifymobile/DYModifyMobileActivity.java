package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C0UII;
import X.C0VHP;
import X.C0X1W;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C619330OAu;
import X.C793530Uxo;
import X.C795810V3o;
import X.C796050V4m;
import X.C796090V4q;
import X.C796440V5z;
import X.C800130VKe;
import X.C800460VLl;
import X.C800980VNl;
import X.C895903Vi;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS93S1100000_19;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformerKt;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.service.IVerificationService;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class DYModifyMobileActivity extends BaseAccountFlowActivity {
    public boolean i;
    public MaybeCallbackObserver q;
    public MaybeCallbackObserver r;
    public Map<Integer, View> g = new LinkedHashMap();
    public final boolean h = true;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(222));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 157));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 153));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8395m = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 152));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 156));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 151));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 155));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 154));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final boolean h4() {
        return this.h;
    }

    public final Integer t4() {
        return (Integer) this.n.getValue();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (!this.i) {
            C800460VLl.LJIIL(7, 2, null);
        }
        C800130VKe.LIZ(new IBindService.ModifyMobileEvent(this.i));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        MaybeCallbackObserver maybeCallbackObserver;
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        MaybeCallbackObserver maybeCallbackObserver2 = this.q;
        if (maybeCallbackObserver2 != null && !maybeCallbackObserver2.isDisposed()) {
            maybeCallbackObserver2.dispose();
        }
        MaybeCallbackObserver maybeCallbackObserver3 = this.r;
        if (maybeCallbackObserver3 != null && !maybeCallbackObserver3.isDisposed() && (maybeCallbackObserver = this.r) != null) {
            maybeCallbackObserver.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.mod18.DYModifyMobileActivity", "com_ss_android_ugc_aweme_account_business_modifymobile_DYModifyMobileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.mod18.DYModifyMobileActivity", "com_ss_android_ugc_aweme_account_business_modifymobile_DYModifyMobileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onCloseRebindPageEvent(C619330OAu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi != null && Intrinsics.areEqual(c895903Vi.LIZIZ.optString("eventName"), "CHANGE_MOBILE_MANUAL_REVIEW_SUBMIT")) {
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.hkp));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.hkp);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(R.id.hkp), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe
    public final void handleAccountEvent(C800980VNl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C0UII.LIZ[event.LIZ.ordinal()] == 1) {
            C0VHP.LJII(0, 0, Z3(), "");
            finish();
            ((IVerificationService) this.j.getValue()).LIZIZ();
        }
    }

    public final void v4(Bundle bundle) {
        ModifyMobileStep modifyMobileStep;
        Integer numT4;
        Integer numT42;
        Integer numT43;
        C0X1W.LIZ((Dialog) this.l.getValue());
        if (bundle.getBoolean("need_rebind_rules", false)) {
            modifyMobileStep = ModifyMobileStep.ORIGINAL_NUMBER_DETAIL;
        } else if (StringUtilsKt.isNonNullOrEmpty(bundle.getString("ticket")) || (((numT4 = t4()) != null && numT4.intValue() == 1) || (((numT42 = t4()) != null && numT42.intValue() == 3) || ((numT43 = t4()) != null && numT43.intValue() == 4)))) {
            modifyMobileStep = ModifyMobileStep.INPUT_NEW_NUMBER;
        } else {
            modifyMobileStep = ModifyMobileStep.INPUT_ORIGINAL_NUMBER;
        }
        bundle.putInt("current_modify_step", modifyMobileStep.getValue());
        if (StringUtilsKt.isNonNullOrEmpty(bundle.getString("ticket"))) {
            bundle.putString("bind_channel", "change_high");
        }
        W3(C796050V4m.LIZ(modifyMobileStep), bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w4(X.C795420V2b r5) {
        /*
            r4 = this;
            android.content.Intent r0 = r4.getIntent()
            if (r0 == 0) goto Lc
            android.os.Bundle r3 = r0.getExtras()
            if (r3 != 0) goto L11
        Lc:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L11:
            r2 = 1
            if (r5 == 0) goto L7b
            boolean r0 = r5.LIZIZ
            if (r0 != r2) goto L7b
            r0 = 1
        L19:
            java.lang.String r1 = "ticket"
            if (r0 == 0) goto L77
            java.lang.String r0 = r5.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L77
            java.lang.String r0 = r5.LIZ
            r3.putString(r1, r0)
            java.lang.String r0 = "get_ticket_when_init"
            r3.putBoolean(r0, r2)
            kotlin.Lazy r0 = r4.f8395m
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L47
            java.lang.String r1 = "non_mainland_verify_ticket"
            java.lang.String r0 = r5.LIZ
            r3.putString(r1, r0)
        L47:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Env safe: "
            r2.append(r0)
            r1 = 0
            if (r5 == 0) goto L75
            boolean r0 = r5.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L59:
            r2.append(r0)
            java.lang.String r0 = ", ticket: "
            r2.append(r0)
            if (r5 == 0) goto L65
            java.lang.String r1 = r5.LIZ
        L65:
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "DYModifyMobileActivity"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            r4.v4(r3)
            return
        L75:
            r0 = r1
            goto L59
        L77:
            r3.remove(r1)
            goto L47
        L7b:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.modifymobile.DYModifyMobileActivity.w4(X.0V2b):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        boolean z;
        int i;
        int i2;
        Bundle bundle2;
        Object obj;
        if (bundle != null && bundle.containsKey("restart_input_new_phone")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bundle.remove("restart_input_new_phone");
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = new ModifyMobileInputPhoneFragment();
            bundle.putInt("current_modify_step", ModifyMobileStep.INPUT_NEW_NUMBER.getValue());
            C796440V5z.LJIILJJIL = (PhoneNumberUtil.PhoneNumber) C795810V3o.LIZ(this).getValue();
            C795810V3o.LIZ(this).setValue(null);
            W3(modifyMobileInputPhoneFragment, bundle);
            return;
        }
        if (bundle != null) {
            i = bundle.getInt("current_modify_step", -1);
            i2 = bundle.getInt("flow_step", 1);
            bundle2 = bundle;
        } else {
            i = -1;
            i2 = 1;
            bundle2 = new Bundle();
        }
        C796090V4q c796090V4q = ModifyMobileStep.Companion;
        int iIndexOf = ((List) this.s.getValue()).indexOf(Integer.valueOf(i));
        List list = (List) this.s.getValue();
        int i3 = iIndexOf + i2;
        if (i3 >= 0 && i3 < list.size()) {
            obj = list.get(i3);
        } else {
            obj = -1;
        }
        int iIntValue = ((Number) obj).intValue();
        c796090V4q.getClass();
        ModifyMobileStep modifyMobileStep = ModifyMobileStep.map.get(Integer.valueOf(iIntValue));
        if (modifyMobileStep == null) {
            modifyMobileStep = ModifyMobileStep.INPUT_ORIGINAL_NUMBER;
        }
        if (modifyMobileStep == ModifyMobileStep.INPUT_ORIGINAL_NUMBER && (bundle == null || !bundle.getBoolean("need_rebind_rules", false))) {
            DmtToast.makeNegativeToast(this, "出错了, 请重试").show();
            finish();
        }
        bundle2.putInt("current_modify_step", modifyMobileStep.getValue());
        W3(C796050V4m.LIZ(modifyMobileStep), bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
        boolean z;
        boolean z2;
        IGoldBoosterService iGoldBoosterServiceLIZ;
        this.i = true;
        if (bundle != null) {
            z = bundle.getBoolean("is_safe_mobile_modify", false);
            z2 = bundle.getBoolean("is_business_account");
        } else {
            z = false;
            z2 = false;
        }
        if (z2) {
            DuxToast.showText(this, R.string.__res_0x7f115dd8);
        } else if (z) {
            DuxToast.showText(this, R.string.__res_0x7f1108ab);
        } else if (AccountProxyService.userService().isAccountHasSafeMobile()) {
            DuxToast.showText(this, R.string.__res_0x7f113892);
        } else {
            DuxToast.showText(this, R.string.__res_0x7f115dd8);
        }
        PhoneNumberUtil.PhoneNumber phoneNumber = (PhoneNumberUtil.PhoneNumber) C795810V3o.LIZ(this).getValue();
        LoginMethodManager loginMethodManager = LoginMethodManager.LIZ;
        String strLIZLLL = C800460VLl.LIZLLL();
        loginMethodManager.getClass();
        if (strLIZLLL != null && strLIZLLL.length() != 0 && phoneNumber != null) {
            LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS93S1100000_19(phoneNumber, strLIZLLL, 0));
        }
        C0VHP.LJII(0, 0, Z3(), "");
        if (!z && (iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null) {
            iGoldBoosterServiceLIZ.onModifyMobileSuccess();
        }
        finish();
        ((IVerificationService) this.j.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        Integer numT4;
        Intent intent;
        Bundle extras;
        Bundle extras2;
        String name = DYModifyMobileActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        _$_findCachedViewById(R.id.hkp).setBackgroundColor(-1);
        Bundle extras3 = getIntent().getExtras();
        String str = "";
        if (extras3 == null || (string = extras3.getString("enter_from")) == null) {
            string = "";
        }
        if (string.length() == 0 && (extras2 = getIntent().getExtras()) != null) {
            extras2.putString("enter_from", "router");
        }
        Intent intent2 = getIntent();
        if (intent2 != null && !intent2.hasExtra("current_scene") && (intent = getIntent()) != null && (extras = intent.getExtras()) != null) {
            extras.putInt("current_scene", Scene.MODIFY_PHONE.getValue());
        }
        C800130VKe.LIZIZ(this);
        C0X1W.LIZJ((Dialog) this.l.getValue());
        if ((!((Boolean) this.f8395m.getValue()).booleanValue() || ((numT4 = t4()) != null && numT4.intValue() == 2)) && Intrinsics.areEqual(this.o.getValue(), Boolean.FALSE)) {
            String str2 = (String) this.p.getValue();
            if (str2 != null) {
                str = str2;
            }
            Maybe maybeDoOnSuccess = NetworkHelper.LJI(this, "change_mobile_without_old_mobile", "change_mobile_without_old_mobile", str).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 104), 43));
            final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 105);
            this.q = (MaybeCallbackObserver) maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS903S0100000_19) { // from class: X.0UgL
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS903S0100000_19, "function");
                    this.a = aLambdaS903S0100000_19;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).LJIIL();
            return;
        }
        if (Intrinsics.areEqual(this.o.getValue(), Boolean.TRUE)) {
            Scene scene = Scene.MODIFY_PHONE;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Maybe maybeSubscribeOn = Maybe.create(new C793530Uxo(scene)).subscribeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
            Maybe maybeDoOnSuccess2 = MaybeBindLifeCycleTransformerKt.LIZ(maybeSubscribeOn, this).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 106), 43));
            final ALambdaS903S0100000_19 aLambdaS903S0100000_192 = new ALambdaS903S0100000_19(this, 107);
            this.r = (MaybeCallbackObserver) maybeDoOnSuccess2.LJIIJ(new Predicate(aLambdaS903S0100000_192) { // from class: X.0UgL
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS903S0100000_192, "function");
                    this.a = aLambdaS903S0100000_192;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).LJIIL();
            return;
        }
        w4(null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DYModifyMobileActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
