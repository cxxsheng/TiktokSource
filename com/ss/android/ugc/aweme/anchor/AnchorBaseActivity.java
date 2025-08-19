package com.ss.android.ugc.aweme.anchor;

import X.C106W;
import X.C108X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1506205oH;
import X.C16X7;
import X.C19262510Hk;
import X.C19262910Ho;
import X.C19263110Hq;
import X.C19263210Hr;
import X.C19263710Hw;
import X.C19263910Hy;
import X.InterfaceC19263310Hs;
import X.InterfaceC19263810Hx;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorTab;
import com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionListFragment;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorToast;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public class AnchorBaseActivity extends AmeSSActivity implements C106W {
    public ImmersionBar b;
    public C1506205oH c;
    public AnchorSearchFragment d;
    public C19262910Ho e;
    public String f;
    public String g;
    public int h;
    public String i;
    public String j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public AnchorToast f8598m;
    public Map<Integer, View> a = new LinkedHashMap();
    public int n = -1;
    public String o = "";

    @Override // X.C106W
    public final int I() {
        return this.n;
    }

    @Override // X.C106W
    public final String LLILZIL() {
        return this.o;
    }

    @Override // X.C106W
    public final int T() {
        return this.h;
    }

    @Override // X.C106W
    public final boolean c() {
        return this.l;
    }

    @Override // X.C106W
    public final void closeAnchorBaseActivity() {
        finish();
    }

    @Override // X.C106W
    public final String LLILZLL() {
        String str = this.i;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceAppId");
            return null;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f0101d5, R.anim.__res_0x7f0101d6);
    }

    @Override // X.C106W
    public final String getChannel() {
        String str = this.j;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            return null;
        }
        return str;
    }

    @Override // X.C106W
    public final String getCreationId() {
        String str = this.g;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationId");
            return null;
        }
        return str;
    }

    @Override // X.C106W
    public final String getFrom() {
        String str = this.k;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("from");
            return null;
        }
        return str;
    }

    @Override // X.C106W
    public final String getShootWay() {
        String str = this.f;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shootWay");
            return null;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.b;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        this.b = immersionBarWith;
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1506205oH c1506205oH;
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            super.onBackPressed();
            return;
        }
        C1506205oH c1506205oH2 = this.c;
        if (c1506205oH2 != null && c1506205oH2.isVisible() && (c1506205oH = this.c) != null && c1506205oH.f) {
            c1506205oH.uV(false);
        } else {
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.an.AnchorBaseActivity", "com_ss_android_ugc_aweme_anchor_AnchorBaseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.an.AnchorBaseActivity", "com_ss_android_ugc_aweme_anchor_AnchorBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C106W
    public final void openSearchFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (this.d == null) {
            this.d = new AnchorSearchFragment();
        }
        AnchorSearchFragment anchorSearchFragment = this.d;
        if (anchorSearchFragment != null) {
            if (!anchorSearchFragment.isAdded()) {
                fragmentTransactionBeginTransaction.add(R.id.jir, anchorSearchFragment);
            }
            C19262910Ho c19262910Ho = this.e;
            if (c19262910Ho != null) {
                fragmentTransactionBeginTransaction.show(anchorSearchFragment);
                fragmentTransactionBeginTransaction.hide(c19262910Ho);
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // X.C106W
    public final void g0() {
        C19263110Hq c19263110Hq;
        C19262910Ho c19262910Ho = this.e;
        if (c19262910Ho instanceof AnchorSelectionFragment) {
            Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.AnchorSelectionFragment");
            C19263910Hy c19263910Hy = ((AnchorSelectionFragment) c19262910Ho).g;
            if (c19263910Hy != null) {
                ((C108X) c19263910Hy.mModel).LJIILIIL();
                ((InterfaceC19263810Hx) c19263910Hy.mView).Ah(((C108X) c19263910Hy.mModel).LJIIZILJ());
                return;
            }
            return;
        }
        if (!(c19262910Ho instanceof C19262510Hk)) {
            return;
        }
        Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionTabFragment");
        AnchorSelectionListFragment anchorSelectionListFragment = ((C19262510Hk) c19262910Ho).l;
        if (anchorSelectionListFragment == null || (c19263110Hq = (C19263110Hq) anchorSelectionListFragment.j.getValue()) == null) {
            return;
        }
        C108X c108xLJJJIL = c19263110Hq.LIZIZ.LJJJIL();
        if (c108xLJJJIL != null) {
            c108xLJJJIL.LJIILIIL();
        }
        InterfaceC19263310Hs interfaceC19263310Hs = c19263110Hq.LIZ;
        C108X c108xLJJJIL2 = c19263110Hq.LIZIZ.LJJJIL();
        if (c108xLJJJIL2 == null) {
            return;
        }
        interfaceC19263310Hs.Ah(c108xLJJJIL2.LJIIZILJ());
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.status_bar));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.status_bar);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.status_bar), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.C106W
    public final int i(AnchorCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        C19262910Ho c19262910Ho = this.e;
        if (c19262910Ho instanceof AnchorSelectionFragment) {
            Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.AnchorSelectionFragment");
            AnchorSelectionFragment anchorSelectionFragment = (AnchorSelectionFragment) c19262910Ho;
            anchorSelectionFragment.getClass();
            C19263910Hy c19263910Hy = anchorSelectionFragment.g;
            if (c19263910Hy == null) {
                return -1;
            }
            return ((C108X) c19263910Hy.mModel).LJIILL(cell);
        }
        if (!(c19262910Ho instanceof C19262510Hk)) {
            return -1;
        }
        Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionTabFragment");
        C19262510Hk c19262510Hk = (C19262510Hk) c19262910Ho;
        c19262510Hk.getClass();
        C19263210Hr c19263210Hr = c19262510Hk.j;
        c19263210Hr.getClass();
        return ((C108X) c19263210Hr.mModel).LJIILL(cell);
    }

    @Override // X.C106W
    public final boolean LLJLLL(AnchorCell cell) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(cell, "cell");
        C19262910Ho c19262910Ho = this.e;
        if (c19262910Ho instanceof AnchorSelectionFragment) {
            Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.AnchorSelectionFragment");
            AnchorSelectionFragment anchorSelectionFragment = (AnchorSelectionFragment) c19262910Ho;
            anchorSelectionFragment.getClass();
            C19263910Hy c19263910Hy = anchorSelectionFragment.g;
            if (c19263910Hy == null || (boolValueOf = Boolean.valueOf(((C108X) c19263910Hy.mModel).LJIL(cell))) == null) {
                return false;
            }
            return boolValueOf.booleanValue();
        }
        if (!(c19262910Ho instanceof C19262510Hk)) {
            return false;
        }
        Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionTabFragment");
        C19262510Hk c19262510Hk = (C19262510Hk) c19262910Ho;
        c19262510Hk.getClass();
        C19263210Hr c19263210Hr = c19262510Hk.j;
        c19263210Hr.getClass();
        return ((C108X) c19263210Hr.mModel).LJIL(cell);
    }

    @Override // X.C106W
    public final void LLLILZ(AnchorCell cell) {
        C19263110Hq c19263110Hq;
        Intrinsics.checkNotNullParameter(cell, "cell");
        C19262910Ho c19262910Ho = this.e;
        if (c19262910Ho instanceof AnchorSelectionFragment) {
            Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.AnchorSelectionFragment");
            AnchorSelectionFragment anchorSelectionFragment = (AnchorSelectionFragment) c19262910Ho;
            anchorSelectionFragment.getClass();
            C19263910Hy c19263910Hy = anchorSelectionFragment.g;
            if (c19263910Hy != null) {
                ((C108X) c19263910Hy.mModel).LJIIJJI(cell);
                ((InterfaceC19263810Hx) c19263910Hy.mView).Ah(((C108X) c19263910Hy.mModel).LJIIZILJ());
                return;
            }
            return;
        }
        if (!(c19262910Ho instanceof C19262510Hk)) {
            return;
        }
        Intrinsics.checkNotNull(c19262910Ho, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionTabFragment");
        C19262510Hk c19262510Hk = (C19262510Hk) c19262910Ho;
        c19262510Hk.getClass();
        AnchorSelectionListFragment anchorSelectionListFragment = c19262510Hk.l;
        if (anchorSelectionListFragment == null || (c19263110Hq = (C19263110Hq) anchorSelectionListFragment.j.getValue()) == null) {
            return;
        }
        C108X c108xLJJJIL = c19263110Hq.LIZIZ.LJJJIL();
        if (c108xLJJJIL != null) {
            c108xLJJJIL.LJIIJJI(cell);
        }
        InterfaceC19263310Hs interfaceC19263310Hs = c19263110Hq.LIZ;
        C108X c108xLJJJIL2 = c19263110Hq.LIZIZ.LJJJIL();
        if (c108xLJJJIL2 == null) {
            return;
        }
        interfaceC19263310Hs.Ah(c108xLJJJIL2.LJIIZILJ());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void finishCommandFromMiniApp(C16X7 event) {
        C19262510Hk c19262510Hk;
        Intrinsics.checkNotNullParameter(event, "event");
        C19262910Ho c19262910Ho = this.e;
        DmtTabLayout dmtTabLayout = null;
        if ((c19262910Ho instanceof C19262510Hk) && (c19262510Hk = (C19262510Hk) c19262910Ho) != null) {
            DmtTabLayout dmtTabLayout2 = c19262510Hk.g;
            if (dmtTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                dmtTabLayout = dmtTabLayout2;
            }
            int selectedTabPosition = dmtTabLayout.getSelectedTabPosition();
            if (selectedTabPosition >= 0 && selectedTabPosition < ((ArrayList) c19262510Hk.k).size()) {
                c19262510Hk.j.b.storeInt("last_selected_tab_type", ((AnchorTab) ((ArrayList) c19262510Hk.k).get(selectedTabPosition)).LIZIZ());
            }
        }
        event.getClass();
        finish();
    }

    @Override // X.C106W
    public final void i1(ArrayList<AnchorCell> arrayList) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (this.c == null) {
            this.c = new C1506205oH();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("recently_add", arrayList);
            C1506205oH c1506205oH = this.c;
            if (c1506205oH != null) {
                c1506205oH.setArguments(bundle);
            }
        }
        C1506205oH c1506205oH2 = this.c;
        if (c1506205oH2 != null) {
            if (!c1506205oH2.isAdded()) {
                fragmentTransactionBeginTransaction.add(R.id.jir, c1506205oH2);
            }
            C19262910Ho c19262910Ho = this.e;
            if (c19262910Ho != null) {
                fragmentTransactionBeginTransaction.show(c1506205oH2);
                fragmentTransactionBeginTransaction.hide(c19262910Ho);
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        int type;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Integer intOrNull;
        C19262910Ho anchorSelectionFragment;
        final AnchorToast anchorToast;
        int length;
        AnchorBusinessType anchorBusinessType;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00ce);
        String str = "";
        if (getIntent().getData() == null) {
            AnchorBusinessType anchorBusinessType2 = C19262910Ho.d;
            Serializable serializableExtra = getIntent().getSerializableExtra("anchor_type");
            if (!(serializableExtra instanceof AnchorBusinessType) || (anchorBusinessType = (AnchorBusinessType) serializableExtra) == null) {
                anchorBusinessType = AnchorBusinessType.NO_TYPE;
            }
            Intrinsics.checkNotNullParameter(anchorBusinessType, "<set-?>");
            C19262910Ho.d = anchorBusinessType;
            String stringExtra = getIntent().getStringExtra("shoot_way");
            Intrinsics.checkNotNull(stringExtra);
            this.f = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("creation_id");
            Intrinsics.checkNotNull(stringExtra2);
            this.g = stringExtra2;
        } else {
            Uri data = getIntent().getData();
            if (data != null && (queryParameter3 = data.getQueryParameter("business_type")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                type = intOrNull.intValue();
            } else {
                type = AnchorBusinessType.COMMON_TYPE.getTYPE();
            }
            AnchorBusinessType anchorBusinessType3 = C19262910Ho.d;
            AnchorBusinessType anchorBusinessType4 = AnchorBusinessType.COMMON_TYPE;
            anchorBusinessType4.setTYPE(type);
            C19262910Ho.d = anchorBusinessType4;
            String stringExtra3 = getIntent().getStringExtra("shoot_way");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.f = stringExtra3;
            if (stringExtra3.length() == 0) {
                if (data == null || (queryParameter2 = data.getQueryParameter("shoot_way")) == null) {
                    queryParameter2 = "";
                }
                this.f = queryParameter2;
            }
            String stringExtra4 = getIntent().getStringExtra("creation_id");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.g = stringExtra4;
            if (stringExtra4.length() == 0) {
                if (data == null || (queryParameter = data.getQueryParameter("creation_id")) == null) {
                    queryParameter = "";
                }
                this.g = queryParameter;
            }
        }
        this.f8598m = (AnchorToast) getIntent().getParcelableExtra("toast_content");
        this.n = getIntent().getIntExtra("publish_media_type", -1);
        this.h = getIntent().getIntExtra("pai_douyin_test", 0);
        String stringExtra5 = getIntent().getStringExtra("pai_douyin_source_app_id");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.i = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("channel");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.j = stringExtra6;
        String stringExtra7 = getIntent().getStringExtra("from");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.k = stringExtra7;
        this.l = getIntent().getBooleanExtra("is_from_draft", false);
        String stringExtra8 = getIntent().getStringExtra("task_params");
        if (stringExtra8 != null) {
            str = stringExtra8;
        }
        this.o = str;
        C19263710Hw c19263710Hw = new C19263710Hw();
        if (C19262910Ho.d == AnchorBusinessType.GAME && this.f8598m != null && c19263710Hw.LIZ.getInt("game_anchor_dialog_show_count", 0) < 3 && (anchorToast = this.f8598m) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d0b85, null, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_content);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(anchorToast.LIZ());
            sb.append((Object) getResources().getText(R.string.__res_0x7f11343e));
            String strRelease = StringBuilderCache.release(sb);
            SpannableString spannableString = new SpannableString(strRelease);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.10I9
                @Override // android.text.style.ClickableSpan
                public final void onClick(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, anchorToast.LIZIZ());
                    smartRouteBuildRoute.withParam("hide_nav_bar", true);
                    smartRouteBuildRoute.open();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.getResources(), R.color.__res_0x7f0601f4));
                    ds.setUnderlineText(false);
                }
            };
            String strLIZ = anchorToast.LIZ();
            if (strLIZ != null) {
                length = strLIZ.length();
            } else {
                length = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, length, strRelease.length(), 18);
            textView2.setText(spannableString);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setHighlightColor(0);
            textView.setText(getResources().getText(R.string.__res_0x7f11343d));
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builder.setPositiveButton(R.string.__res_0x7f11343c, new DialogInterface.OnClickListener() { // from class: X.10I1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            });
            builder.create().showDmtDialog();
            c19263710Hw.LIZ.storeInt("game_anchor_dialog_show_count", c19263710Hw.LIZ.getInt("game_anchor_dialog_show_count", 0) + 1);
            c19263710Hw.LIZ.getInt("game_anchor_dialog_show_count", 0);
        }
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.status_bar).getLayoutParams();
        layoutParams.height = UIUtils.getStatusBarHeight(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.status_bar), layoutParams);
        EventBusWrapper.register(this);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (this.e == null) {
            if (C19262910Ho.d == AnchorBusinessType.MICRO_APP) {
                anchorSelectionFragment = new C19262510Hk();
            } else {
                anchorSelectionFragment = new AnchorSelectionFragment();
            }
            this.e = anchorSelectionFragment;
        }
        C19262910Ho c19262910Ho = this.e;
        if (c19262910Ho != null) {
            fragmentTransactionBeginTransaction.add(R.id.jir, c19262910Ho);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
