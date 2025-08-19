package com.ss.android.ugc.aweme.im.sdk.workbench.detail;

import X.C08QN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C1859830yOA;
import X.C1864320yVP;
import X.C1864340yVR;
import X.C1864350yVS;
import X.C1864370yVU;
import X.C1864470yVe;
import X.C1865190yWo;
import X.C503630JiI;
import X.InterfaceC1860130yOe;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.viewpager.SwipeControlledViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWorkBenchSettingMoreSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.pagerindicator.CustomPageIndicator;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchManager;
import com.ss.android.ugc.aweme.im.sdk.workbench.bridge.WorkBenchNoticeBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.WorkBenchMissionFragment;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class WorkBenchDetailActivity extends BaseImSlideActivity implements InterfaceC1860130yOe {
    public static final /* synthetic */ int l = 0;
    public Integer d;
    public ImageView e;
    public ImageView f;
    public CustomPageIndicator g;
    public SwipeControlledViewPager h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 763));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 762));
    public C1864370yVU k;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "WorkBenchDetailActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        removeBackPressObserver((WorkBenchMissionFragment) this.i.getValue());
        WorkBenchManager workBenchManager = C1859830yOA.LJIIIIZZ().i;
        if (workBenchManager != null) {
            workBenchManager.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        CustomPageIndicator customPageIndicator = this.g;
        if (customPageIndicator != null) {
            customPageIndicator.LIZ();
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.wor2.de.WorkBenchDetailActivity", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_WorkBenchDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.wor2.de.WorkBenchDetailActivity", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_WorkBenchDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1860130yOe
    public final void L20(WorkBenchNoticeBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        C503630JiI.LIZLLL(new ALambdaS867S0100000_36(this, 764));
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [X.0yVS, X.0yVU] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Integer numValueOf;
        int i;
        String strLIZ;
        String name = WorkBenchDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1674);
        this.e = (ImageView) findViewById(R.id.asb);
        this.f = (ImageView) findViewById(R.id.xyd);
        this.g = (CustomPageIndicator) findViewById(R.id._023_res_0x7f0ab00b);
        this.h = (SwipeControlledViewPager) findViewById(R.id._4t0_res_0x7f0ac7cf);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            numValueOf = Integer.valueOf(extras.getInt("card_type"));
        } else {
            numValueOf = null;
        }
        this.d = numValueOf;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            i = 0;
        } else {
            i = 1;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, new Pair(1, this.i.getValue()));
        sparseArray.put(1, new Pair(2, this.j.getValue()));
        addBackPressObserver((WorkBenchMissionFragment) this.i.getValue());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C1865190yWo c1865190yWo = new C1865190yWo(supportFragmentManager, sparseArray, i);
        SwipeControlledViewPager swipeControlledViewPager = this.h;
        if (swipeControlledViewPager != null) {
            swipeControlledViewPager.setAdapter(c1865190yWo);
        }
        CustomPageIndicator customPageIndicator = this.g;
        if (customPageIndicator != null) {
            SwipeControlledViewPager swipeControlledViewPager2 = this.h;
            if (customPageIndicator.b != swipeControlledViewPager2) {
                if (swipeControlledViewPager2.getAdapter() != null) {
                    customPageIndicator.b = swipeControlledViewPager2;
                    swipeControlledViewPager2.addOnPageChangeListener(customPageIndicator);
                    customPageIndicator.LIZ();
                } else {
                    throw new IllegalStateException("ViewPager does not have adapter instance.");
                }
            }
            customPageIndicator.setCurrentItem(i);
            customPageIndicator.LIZIZ(i);
        }
        WorkBenchManager workBenchManager = C1859830yOA.LJIIIIZZ().i;
        if (workBenchManager != null) {
            workBenchManager.LIZ(this);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2933));
        }
        C1435805cv.LIZJ(this.e, "返回");
        final ArrayList arrayList = new ArrayList();
        C1864470yVe[] c1864470yVeArr = (C1864470yVe[]) ImWorkBenchSettingMoreSetting.LIZ.getValue();
        if (c1864470yVeArr != null) {
            for (C1864470yVe c1864470yVe : c1864470yVeArr) {
                C1864320yVP c1864320yVP = new C1864320yVP();
                c1864320yVP.LIZ = R.id.lfa;
                String strLIZJ = c1864470yVe.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c1864320yVP.LIZLLL = strLIZJ;
                c1864320yVP.LJ = R.color.TextPrimary;
                String strLIZLLL = c1864470yVe.LIZLLL();
                c1864320yVP.LJFF = R.id.lfa;
                c1864320yVP.LJI = strLIZLLL;
                if (!PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    strLIZ = c1864470yVe.LIZIZ();
                } else {
                    strLIZ = c1864470yVe.LIZ();
                }
                c1864320yVP.LIZJ = strLIZ;
                arrayList.add(new C1864340yVR(c1864320yVP));
            }
        }
        final Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        ?? r2 = new C1864350yVS(baseContext, arrayList) { // from class: X.0yVU
            public final List<C1864340yVR> LJIIJJI;

            @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
            public final int LJ() {
                return R.layout.__res_0x7f0d1b75;
            }

            @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
            public final C1864460yVd LIZLLL() {
                C1864460yVd c1864460yVd = new C1864460yVd();
                c1864460yVd.LIZ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(20.0f));
                c1864460yVd.LIZIZ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(20.0f));
                c1864460yVd.LIZJ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(2.0f));
                c1864460yVd.LIZLLL = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(184.0f));
                c1864460yVd.LJFF = false;
                return c1864460yVd;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(baseContext, arrayList, 1);
                Intrinsics.checkNotNullParameter(baseContext, "context");
                Intrinsics.checkNotNullParameter(arrayList, "list");
                this.LJIIJJI = arrayList;
            }

            @Override // X.C1864350yVS
            public final void LJIIJ(C1864340yVR itemData, int i2) throws Throwable {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
                View view = this.LIZLLL;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1d0f, viewGroup, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(itemData.LIZ);
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchSettingMorePopWindow.initItemView()");
                Object obj = itemData.LJII;
                if (obj != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(itemData.LJI, obj);
                }
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jsl);
                if (!TextUtils.isEmpty(itemData.LIZJ)) {
                    C555440Ljf c555440Ljf = new C555440Ljf(imageView2);
                    String str = itemData.LIZJ;
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ("cause_WorkBenchSettingMorePopWindow");
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                } else if (itemData.LIZIZ != -1 && imageView2 != null) {
                    imageView2.setImageDrawable(AppCompatResources.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LIZIZ));
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mfm);
                if (textView != null) {
                    textView.setText(itemData.LIZLLL);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LJ));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(itemData.LIZLLL);
                sb.append(", ");
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0100000_4(this, 382));
                new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                LinearLayout linearLayout = this.LIZJ;
                if (linearLayout != null) {
                    linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i2);
                }
            }
        };
        this.k = r2;
        r2.LJIIJ = new C08QN() { // from class: X.0yVa
            @Override // X.C08QN
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Object tag = v.getTag(R.id.lfa);
                if (tag instanceof String) {
                    C1864370yVU c1864370yVU = this.LIZ.k;
                    if (c1864370yVU != null) {
                        c1864370yVU.LIZJ();
                    }
                    C1726060uuP.LIZJ((String) tag, "work_bench_setting", "smart_router");
                }
            }
        };
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setBackground(ContextCompat.getDrawable(getBaseContext(), R.drawable.im_title_bar_right_detail_icon_more));
        }
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS65S0100000_28(this, 45));
        }
        C1435805cv.LIZJ(this.f, "更多");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WorkBenchDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
