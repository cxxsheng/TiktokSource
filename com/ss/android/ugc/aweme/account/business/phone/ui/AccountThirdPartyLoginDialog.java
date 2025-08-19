package com.ss.android.ugc.aweme.account.business.phone.ui;

import X.AnonymousClass0418;
import X.C0VLW;
import X.C0VO9;
import X.C0X1W;
import X.C0XNL;
import X.C793650Uy0;
import X.C800350VLa;
import X.RunnableC797920VBr;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyVisibleController;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountThirdPartyLoginDialog implements View.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, DialogInterface.OnCancelListener {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final Lazy A;
    public final C0VLW B;
    public final Activity a;
    public final BaseAccountFlowFragment b;
    public final String c;
    public String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final AnonymousClass0418 j;
    public Boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public DmtBottomDialog f8432m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8433t;
    public boolean u;
    public Function0<Unit> v;
    public Function0<Unit> w;
    public final HashMap<String, Function0<Unit>> x;
    public final List<String> y;
    public final List<String> z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AccountThirdPartyLoginDialog.class, "isDataReady", "isDataReady()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        C = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void LIZLLL() {
        BaseAccountLoginFragment baseAccountLoginFragment;
        DuxAccountActionButton duxAccountActionButtonGW;
        Boolean bool = this.k;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            BaseAccountFlowFragment baseAccountFlowFragment = this.b;
            if ((baseAccountFlowFragment instanceof BaseAccountLoginFragment) && (baseAccountLoginFragment = (BaseAccountLoginFragment) baseAccountFlowFragment) != null && (duxAccountActionButtonGW = baseAccountLoginFragment.gW()) != null) {
                duxAccountActionButtonGW.setEnabled(zBooleanValue);
            }
            this.k = null;
        }
    }

    public final void LIZIZ() {
        ThirdPartyVisibleController thirdPartyVisibleController = (ThirdPartyVisibleController) this.l.getValue();
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 291);
        if (thirdPartyVisibleController.LIZJ == null) {
            ((ArrayList) thirdPartyVisibleController.LIZLLL).add(aLambdaS850S0100000_19);
            C0VO9.LIZ(new RunnableC797920VBr(thirdPartyVisibleController));
        }
    }

    public final boolean LIZJ() {
        List<String> list = this.z;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!(!LJ((String) it.next()))) {
                    return false;
                }
            }
        }
        if (this.e || this.h) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        String str;
        DmtBottomDialog dmtBottomDialog;
        if (!getValue(this, C[0]).booleanValue()) {
            this.n = true;
            C0X1W.LIZJ((Dialog) this.A.getValue());
            return;
        }
        if (!this.o) {
            C800350VLa c800350VLa = new C800350VLa(this.a);
            c800350VLa.LJ(R.string.__res_0x7f110cca);
            if (this.f) {
                str = "选择登录方式";
            } else {
                str = "";
            }
            c800350VLa.LIZJ = str;
            boolean z = this.f;
            int iLJIIIIZZ = R.style.__res_0x7f120ccc;
            if (z) {
                iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ccc, true);
            }
            c800350VLa.LJI = iLJIIIIZZ;
            this.x.put("google", new ALambdaS544S0200000_19(this, c800350VLa, 31));
            this.x.put("aweme_v2", new ALambdaS544S0200000_19(this, c800350VLa, 29));
            this.x.put("toutiao", new ALambdaS544S0200000_19(this, c800350VLa, 34));
            this.x.put("qzone_sns", new ALambdaS544S0200000_19(this, c800350VLa, 32));
            this.x.put("weixin", new ALambdaS544S0200000_19(this, c800350VLa, 36));
            this.x.put("sina_weibo", new ALambdaS544S0200000_19(this, c800350VLa, 35));
            this.x.put("email", new ALambdaS544S0200000_19(this, c800350VLa, 30));
            this.x.put("retrieve_account", new ALambdaS544S0200000_19(this, c800350VLa, 33));
            Iterator<T> it = this.z.iterator();
            while (it.hasNext()) {
                Function0<Unit> function0 = this.x.get(it.next());
                if (function0 != null) {
                    function0.invoke();
                }
            }
            if (this.f) {
                dmtBottomDialog = new AccountPadCenterDialog(c800350VLa);
            } else {
                dmtBottomDialog = new DmtBottomDialog(c800350VLa);
            }
            dmtBottomDialog.setOnShowListener(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dmtBottomDialog, this);
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dmtBottomDialog, this);
            this.f8432m = dmtBottomDialog;
            this.o = true;
        }
        C0X1W.LIZJ(this.f8432m);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        if (baseAccountFlowFragment != null) {
            Pair[] pairArr = new Pair[9];
            String str2 = "0";
            pairArr[0] = TuplesKt.to("trigger", "0");
            pairArr[1] = TuplesKt.to("login_suggest_method", this.d);
            if (!this.p) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("qq_is_show", obj);
            if (!this.q) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[3] = TuplesKt.to("weixin_is_show", obj2);
            if (!this.r) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            pairArr[4] = TuplesKt.to("toutiao_is_show", obj3);
            if (!this.s) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("weibo_is_show", obj4);
            if (!this.f8433t || this.i) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            pairArr[6] = TuplesKt.to("email_password_is_show", obj5);
            if (!this.f8433t || !this.i) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            pairArr[7] = TuplesKt.to("email_sms_is_show", obj6);
            if (this.u) {
                str2 = ProfileManager.VERSION;
            }
            pairArr[8] = TuplesKt.to("google_is_show", str2);
            baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog", "com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog", "show", "()V", "0");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Function0<Unit> function0 = this.w;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        LIZLLL();
        Function0<Unit> function0 = this.v;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean LJ(String str) {
        if (Intrinsics.areEqual(str, "google")) {
            return this.g;
        }
        return ((ThirdPartyVisibleController) this.l.getValue()).LIZ(str);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, AccountThirdPartyLoginDialog.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        String enterFrom;
        String enterMethod;
        BaseAccountLoginFragment baseAccountLoginFragment;
        DuxAccountActionButton duxAccountActionButtonGW;
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        if ((baseAccountFlowFragment instanceof BaseAccountLoginFragment) && (baseAccountLoginFragment = (BaseAccountLoginFragment) baseAccountFlowFragment) != null && (duxAccountActionButtonGW = baseAccountLoginFragment.gW()) != null) {
            Boolean boolValueOf = Boolean.valueOf(duxAccountActionButtonGW.isEnabled());
            this.k = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                duxAccountActionButtonGW.setEnabled(false);
            }
        }
        Object value = ((ThirdPartyVisibleController) this.l.getValue()).LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C793650Uy0 c793650Uy0 = (C793650Uy0) value;
        BaseAccountFlowFragment baseAccountFlowFragment2 = this.b;
        if (baseAccountFlowFragment2 != null) {
            enterFrom = baseAccountFlowFragment2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c793650Uy0.getClass();
        c793650Uy0.LJFF("enter_from", enterFrom);
        BaseAccountFlowFragment baseAccountFlowFragment3 = this.b;
        if (baseAccountFlowFragment3 != null) {
            enterMethod = baseAccountFlowFragment3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c793650Uy0.LJFF("enter_method", enterMethod);
        BaseAccountFlowFragment baseAccountFlowFragment4 = this.b;
        if (baseAccountFlowFragment4 != null) {
            Intrinsics.checkNotNull(c793650Uy0);
            baseAccountFlowFragment4.appendCommonParams(c793650Uy0, null);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_platform_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog", "com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog", "onShow", "(Landroid/content/DialogInterface;)V", "0");
    }

    public static void LIZ(AccountThirdPartyLoginDialog accountThirdPartyLoginDialog, View view) {
        Object tag;
        accountThirdPartyLoginDialog.LIZLLL();
        AnonymousClass0418 anonymousClass0418 = accountThirdPartyLoginDialog.j;
        String simpleName = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        anonymousClass0418.LIZ(view, (String) tag);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(accountThirdPartyLoginDialog.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.ui.AccountThirdPartyLoginDialog", "com_ss_android_ugc_aweme_account_business_phone_ui_AccountThirdPartyLoginDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public /* synthetic */ AccountThirdPartyLoginDialog(FragmentActivity fragmentActivity, BaseAccountFlowFragment baseAccountFlowFragment, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThirdPartyClickListener thirdPartyClickListener, int i) {
        this(fragmentActivity, baseAccountFlowFragment, str, str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, false, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? false : z5, thirdPartyClickListener);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0VLW] */
    public AccountThirdPartyLoginDialog(FragmentActivity activity, BaseAccountFlowFragment baseAccountFlowFragment, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, ThirdPartyClickListener clickListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = activity;
        this.b = baseAccountFlowFragment;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z6;
        this.j = clickListener;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 293));
        this.x = new HashMap<>();
        this.y = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"google", "aweme_v2", "toutiao", "qzone_sns", "weixin", "sina_weibo", "email", "retrieve_account"});
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("google", "aweme_v2", "sina_weibo", "weixin", "qzone_sns", "toutiao", "retrieve_account");
        if (z5) {
            listMutableListOf.add(1, "email");
        } else {
            listMutableListOf.add(6, "email");
        }
        this.z = listMutableListOf;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 292));
        this.B = new ObservableProperty<Boolean>(Boolean.FALSE) { // from class: X.0VLW
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool, Boolean bool2) {
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool2.booleanValue();
                bool.booleanValue();
                if (zBooleanValue) {
                    AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this;
                    if (accountThirdPartyLoginDialog.n) {
                        accountThirdPartyLoginDialog.n = false;
                        C0X1W.LIZ((Dialog) accountThirdPartyLoginDialog.A.getValue());
                        this.LJFF();
                    }
                }
            }
        };
    }
}
