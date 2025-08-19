package com.ss.android.ugc.aweme.profile.cardentry.cardmanage;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1229990i0I;
import X.InterfaceC19417010r7;
import X.RunnableC19416910r6;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryManageActivity extends AmeSSActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 533));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 532));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 528));
    public boolean d;
    public boolean e;
    public boolean f;
    public List<? extends Fragment> g;
    public List<String> h;
    public String i;
    public String j;
    public String k;

    public final DuxTabLayout Y3() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTabLayout) value;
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws Throwable {
        InterfaceC19417010r7 interfaceC19417010r7;
        List<? extends Fragment> list = this.g;
        if (list == null) {
            super.onBackPressed();
            return;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, Y3().getSelectedTabPosition());
        if (orNull instanceof InterfaceC19417010r7) {
            interfaceC19417010r7 = (InterfaceC19417010r7) orNull;
        } else {
            interfaceC19417010r7 = null;
        }
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 531);
        if (interfaceC19417010r7 != null) {
            interfaceC19417010r7.pF(new RunnableC19416910r6(aLambdaS869S0100000_38), "back_press");
        } else {
            aLambdaS869S0100000_38.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.cardmanage.CardEntryManageActivity", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_CardEntryManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.car1.cardmanage.CardEntryManageActivity", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_CardEntryManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean booleanExtra;
        boolean booleanExtra2;
        boolean z;
        boolean z2;
        boolean z3;
        String stringExtra;
        String stringExtra2;
        boolean z4;
        final List<? extends Fragment> listMutableListOf;
        final List<String> listMutableListOf2;
        CardEntriesInfoV3 serviceInfo;
        List<CardEntry> defaultOrderCards;
        String stringExtra3;
        Intent intent;
        Intent intent2;
        String name = CardEntryManageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a08);
        if (TiktokSkinHelper.isNightMode()) {
            getWindow().setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004)));
        } else {
            getWindow().setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary)));
        }
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.transparent));
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        Intent intent3 = getIntent();
        if (intent3 != null) {
            booleanExtra = intent3.getBooleanExtra("only_service", false);
        } else {
            booleanExtra = false;
        }
        this.d = booleanExtra;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            booleanExtra2 = intent4.getBooleanExtra("editable_function", false);
        } else {
            booleanExtra2 = false;
        }
        this.f = booleanExtra2;
        if (this.d || ((intent2 = getIntent()) != null && intent2.getIntExtra("only_service", -1) == 1)) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (this.f || ((intent = getIntent()) != null && intent.getIntExtra("is_editing", -1) == 1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        Intent intent5 = getIntent();
        if (intent5 != null && intent5.getIntExtra("only_function", -1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e = z3;
        if (this.d && z3) {
            this.d = false;
            this.e = false;
        }
        Intent intent6 = getIntent();
        String str = "";
        if (intent6 == null || (stringExtra = intent6.getStringExtra("enter_method")) == null) {
            stringExtra = "";
        }
        this.i = stringExtra;
        Intent intent7 = getIntent();
        if (intent7 == null || (stringExtra2 = intent7.getStringExtra("entrance_type")) == null) {
            stringExtra2 = "";
        }
        this.j = stringExtra2;
        Intent intent8 = getIntent();
        if (intent8 != null && (stringExtra3 = intent8.getStringExtra("entrance_sub_type")) != null) {
            str = stringExtra3;
        }
        this.k = str;
        if (this.d) {
            CardEntryServiceManagePage cardEntryServiceManagePage = new CardEntryServiceManagePage();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("editable", this.f);
            bundle2.putString("enter_method", this.i);
            bundle2.putString("entrance_type", this.j);
            bundle2.putString("entrance_sub_type", this.k);
            cardEntryServiceManagePage.setArguments(bundle2);
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(cardEntryServiceManagePage);
            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("服务挂件");
            Y3().setSelectedTabIndicatorHeight(0);
        } else {
            ExpandCardInfo expandCardInfo = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
            if (expandCardInfo != null && (serviceInfo = expandCardInfo.getServiceInfo()) != null && (defaultOrderCards = serviceInfo.getDefaultOrderCards()) != null && !defaultOrderCards.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4 && !this.e) {
                CardEntryFunctionManagePage cardEntryFunctionManagePage = new CardEntryFunctionManagePage();
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("editable", this.f);
                bundle3.putString("enter_method", this.i);
                bundle3.putString("entrance_type", this.j);
                bundle3.putString("entrance_sub_type", this.k);
                cardEntryFunctionManagePage.setArguments(bundle3);
                CardEntryServiceManagePage cardEntryServiceManagePage2 = new CardEntryServiceManagePage();
                Bundle bundle4 = new Bundle();
                bundle4.putString("enter_method", this.i);
                bundle4.putString("entrance_type", this.j);
                bundle4.putString("entrance_sub_type", this.k);
                cardEntryServiceManagePage2.setArguments(bundle4);
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(cardEntryFunctionManagePage, cardEntryServiceManagePage2);
                listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("我的功能", "服务挂件");
            } else {
                CardEntryFunctionManagePage cardEntryFunctionManagePage2 = new CardEntryFunctionManagePage();
                Bundle bundle5 = new Bundle();
                bundle5.putBoolean("editable", this.f);
                bundle5.putString("enter_method", this.i);
                bundle5.putString("entrance_type", this.j);
                bundle5.putString("entrance_sub_type", this.k);
                cardEntryFunctionManagePage2.setArguments(bundle5);
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(cardEntryFunctionManagePage2);
                listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("我的功能");
                Y3().setSelectedTabIndicatorHeight(0);
            }
        }
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, (View) value, new ALambdaS511S0200000_38((List) listMutableListOf, (List<? extends Fragment>) this, (CardEntryManageActivity) 106));
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ((ViewPager) value2).setAdapter(new FragmentPagerAdapter(supportFragmentManager, listMutableListOf, listMutableListOf2) { // from class: X.0Ax5
            public final List<Fragment> a;
            public final List<String> b;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return this.b.get(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(supportFragmentManager);
                Intrinsics.checkNotNullParameter(supportFragmentManager, "fm");
                Intrinsics.checkNotNullParameter(listMutableListOf, "fragmentList");
                Intrinsics.checkNotNullParameter(listMutableListOf2, "titleList");
                this.a = listMutableListOf;
                this.b = listMutableListOf2;
            }
        });
        DuxTabLayout duxTabLayoutY3 = Y3();
        Object value3 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        duxTabLayoutY3.setupWithViewPager((ViewPager) value3);
        Y3().setOnTabClickListener(new InterfaceC1229990i0I() { // from class: com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageActivity$initView$6
            @Override // X.InterfaceC1229990i0I
            public final void LIZ(DuxTabLayout.Tab tab) throws Throwable {
                InterfaceC19417010r7 interfaceC19417010r7;
                if (tab.getPosition() == this.Y3().getSelectedTabPosition()) {
                    return;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(listMutableListOf, this.Y3().getSelectedTabPosition());
                if (orNull instanceof InterfaceC19417010r7) {
                    interfaceC19417010r7 = (InterfaceC19417010r7) orNull;
                } else {
                    interfaceC19417010r7 = null;
                }
                ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(tab, 530);
                if (interfaceC19417010r7 != null) {
                    interfaceC19417010r7.pF(new RunnableC19416910r6(aLambdaS869S0100000_38), "");
                } else {
                    aLambdaS869S0100000_38.invoke();
                }
            }
        });
        this.g = listMutableListOf;
        this.h = listMutableListOf2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CardEntryManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
