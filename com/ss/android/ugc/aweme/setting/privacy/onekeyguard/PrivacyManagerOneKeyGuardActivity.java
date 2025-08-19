package com.ss.android.ugc.aweme.setting.privacy.onekeyguard;

import X.C0G0B;
import X.C0W02;
import X.C0W28;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C205139158s;
import X.C511570Jv6;
import X.C778950UaI;
import X.C820340Vzx;
import X.C820360Vzz;
import X.InterfaceC817150Vuo;
import X.InterfaceC820350Vzy;
import X.RunnableC530770Kky;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity;
import com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyManagerOneKeyGuardActivity extends AmeSSActivity implements View.OnClickListener {
    public Map<Integer, View> a = new LinkedHashMap();
    public final List<View> b = new ArrayList();
    public final List<C778950UaI> c;
    public final Lazy d;
    public C820340Vzx e;
    public boolean f;
    public InterfaceC820350Vzy g;
    public final Lazy h;
    public final Lazy i;
    public final RunnableC530770Kky j;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Lazy lazy = PrivacyOneKeyGuardModel.LIZ;
        PrivacyOneKeyGuardModel.LIZJ = null;
        Y3();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void Y3() {
        QmiHandler.removeCallbacks2((Handler) this.h.getValue(), this.j);
        if (!isFinishing() && !isDestroyed() && ((Dialog) this.i.getValue()).isShowing()) {
            ((Dialog) this.i.getValue()).dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.pri.onekeyguard.PrivacyManagerOneKeyGuardActivity", "com_ss_android_ugc_aweme_setting_privacy_onekeyguard_PrivacyManagerOneKeyGuardActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.pri.onekeyguard.PrivacyManagerOneKeyGuardActivity", "com_ss_android_ugc_aweme_setting_privacy_onekeyguard_PrivacyManagerOneKeyGuardActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Kky] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrivacyManagerOneKeyGuardActivity() {
        /*
            r4 = this;
            r4.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.b = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardConfigSettings.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0Vzz r0 = (X.C820360Vzz) r0
            java.util.List r0 = r0.LIZJ()
            if (r0 == 0) goto L49
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0UaI r0 = (X.C778950UaI) r0
            java.lang.String r0 = r0.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L28
            r3.add(r1)
            goto L28
        L43:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L4b
        L49:
            java.util.List<X.0UaI> r3 = com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardConfigSettings.LIZ
        L4b:
            r4.c = r3
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            kotlin.jvm.internal.ALambdaS850S0100000_19 r1 = new kotlin.jvm.internal.ALambdaS850S0100000_19
            r0 = 559(0x22f, float:7.83E-43)
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r2, r1)
            r4.d = r0
            com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity$loadingHandler$2 r0 = new com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity$loadingHandler$2
            r0.<init>()
            com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity$loadingHandler$2 r0 = (com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity$loadingHandler$2) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r4.h = r0
            kotlin.jvm.internal.ALambdaS850S0100000_19 r1 = new kotlin.jvm.internal.ALambdaS850S0100000_19
            r0 = 560(0x230, float:7.85E-43)
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.i = r0
            X.0Kky r0 = new X.0Kky
            r0.<init>()
            r4.j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyManagerOneKeyGuardActivity.<init>():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyManagerOneKeyGuardActivity.class.getName());
            X3(this, view);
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

    public void com_ss_android_ugc_aweme_setting_privacy_onekeyguard_PrivacyManagerOneKeyGuardActivity__onClick$___twin___(View view) {
        final boolean z;
        Disposable disposable;
        if (view == null || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            DuxToast.showText(this, R.string.__res_0x7f116bbd);
            return;
        }
        if (this.e == null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
            C0W28.LIZ((String) this.d.getValue(), "modifyshieldbutton");
            return;
        }
        C778950UaI c778950UaI = (C778950UaI) CollectionsKt___CollectionsKt.getOrNull(this.c, ((ArrayList) this.b).indexOf(view));
        if (c778950UaI == null) {
            return;
        }
        if (c778950UaI.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        final int iLIZIZ = c778950UaI.LIZIZ();
        if (!this.f) {
            this.f = true;
            ((Handler) this.h.getValue()).postDelayed(this.j, 1000L);
            this.g = new InterfaceC820350Vzy() { // from class: X.0W00
                @Override // X.InterfaceC820350Vzy
                public final void onComplete() {
                    if (!this.LIZ.isFinishing() && !this.LIZ.isDestroyed()) {
                        PrivacyManagerOneKeyGuardActivity privacyManagerOneKeyGuardActivity = this.LIZ;
                        privacyManagerOneKeyGuardActivity.f = false;
                        privacyManagerOneKeyGuardActivity.Y3();
                    }
                }
            };
            Lazy lazy = PrivacyOneKeyGuardModel.LIZ;
            InterfaceC820350Vzy interfaceC820350Vzy = this.g;
            Disposable disposable2 = PrivacyOneKeyGuardModel.LIZIZ;
            if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = PrivacyOneKeyGuardModel.LIZIZ) != null) {
                disposable.dispose();
            }
            PrivacyOneKeyGuardModel.LIZJ = new WeakReference<>(interfaceC820350Vzy);
            PrivacyOneKeyGuardModel.LIZIZ = C0G0B.LIZ(((PrivacyOneKeyGuardModel.PrivacyOneKeyGuardApi) PrivacyOneKeyGuardModel.LIZ.getValue()).modifyShieldButton(iLIZIZ, 6, z)).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel$modifyOneKeyGuardStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    String strLJFF;
                    InterfaceC820350Vzy interfaceC820350Vzy2;
                    WeakReference<InterfaceC820350Vzy> weakReference = PrivacyOneKeyGuardModel.LIZJ;
                    if (weakReference != null && (interfaceC820350Vzy2 = weakReference.get()) != null) {
                        interfaceC820350Vzy2.onComplete();
                    }
                    Lazy<MutableLiveData<Integer>> lazy2 = PrivacySettingViewModel.i;
                    C820340Vzx c820340Vzx = (C820340Vzx) C0W02.LIZIZ().getValue();
                    C820340Vzx c820340Vzx2 = new C820340Vzx(6, z, iLIZIZ);
                    C0W02.LIZIZ().setValue(c820340Vzx2);
                    if (c820340Vzx != null) {
                        strLJFF = c820340Vzx.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    String strLJFF2 = c820340Vzx2.LJFF();
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("enter_from", "privacy_setting");
                    if (strLJFF == null) {
                        strLJFF = "";
                    }
                    pairArr[1] = TuplesKt.to("from_status", strLJFF);
                    if (strLJFF2 == null) {
                        strLJFF2 = "";
                    }
                    pairArr[2] = TuplesKt.to("to_status", strLJFF2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("select_privacy_one_switch", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel", "com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel", "mobStatusChange", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    return Unit.INSTANCE;
                }
            }, 208), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(461), 208));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String strLIZIZ;
        ButtonTitleBar buttonTitleBar;
        ViewGroup.LayoutParams layoutParams;
        String name = PrivacyManagerOneKeyGuardActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3277);
        int i = 0;
        overridePendingTransition(R.anim.slide_in_right, 0);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setTitle(getString(R.string.__res_0x7f117e2d));
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0W01
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.finish();
                }
            });
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.xyp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        ((ArrayList) this.b).clear();
        Iterator<C778950UaI> it = this.c.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            C778950UaI next = it.next();
            Intrinsics.checkNotNull(viewGroup);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d3329, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mdz);
            if (textView != null) {
                String strLIZ = next.LIZ();
                if (strLIZ != null) {
                    str = strLIZ;
                }
                textView.setText(str);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            ((ArrayList) this.b).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060291);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0601c0);
        }
        TextView textView2 = (TextView) findViewById(R.id.si2);
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView3 = (TextView) findViewById(R.id.si1);
        if (textView3 != null) {
            textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        boolean zLJJII = C205139158s.LIZIZ.LJJII();
        Z3(null, zLJJII);
        if (!zLJJII ? (strLIZIZ = ((C820360Vzz) PrivacyOneKeyGuardConfigSettings.LIZJ.getValue()).LIZIZ()) != null : (strLIZIZ = ((C820360Vzz) PrivacyOneKeyGuardConfigSettings.LIZJ.getValue()).LIZ()) != null) {
            str = strLIZIZ;
        }
        TextView textView4 = (TextView) findViewById(R.id.si1);
        if (textView4 != null) {
            textView4.setText(str);
            CharSequence text = textView4.getText();
            if (text == null || text.length() == 0) {
                i = 8;
            }
            textView4.setVisibility(i);
        }
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        C0W02.LIZIZ().observe(this, new C511570Jv6(new ALambdaS903S0100000_19(this, 581)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PrivacyManagerOneKeyGuardActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(PrivacyManagerOneKeyGuardActivity privacyManagerOneKeyGuardActivity, View view) {
        String simpleName;
        privacyManagerOneKeyGuardActivity.com_ss_android_ugc_aweme_setting_privacy_onekeyguard_PrivacyManagerOneKeyGuardActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyManagerOneKeyGuardActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.pri.onekeyguard.PrivacyManagerOneKeyGuardActivity", "com_ss_android_ugc_aweme_setting_privacy_onekeyguard_PrivacyManagerOneKeyGuardActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void Z3(String str, boolean z) {
        String strLJ;
        if (!z ? (strLJ = ((C820360Vzz) PrivacyOneKeyGuardConfigSettings.LIZJ.getValue()).LJ()) == null : (strLJ = ((C820360Vzz) PrivacyOneKeyGuardConfigSettings.LIZJ.getValue()).LIZLLL()) == null) {
            strLJ = "";
        }
        TextView textView = (TextView) findViewById(R.id.si2);
        if (textView != null) {
            int i = 0;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append((char) 65292);
                sb.append(strLJ);
                strLJ = StringBuilderCache.release(sb);
            }
            textView.setText(strLJ);
            CharSequence text = textView.getText();
            if (text == null || text.length() == 0) {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }
}
