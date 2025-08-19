package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo;

import X.C047S;
import X.C04DP;
import X.C0BM0;
import X.C1027390cjW;
import X.C1065310dig;
import X.C1067630dmQ;
import X.C1067640dmR;
import X.C1067650dmS;
import X.C1067700dmX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C202616149r;
import X.C21629419e5;
import X.C2278408pX;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS8S0200000_24;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParams;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.widget.FixedHeadView;
import com.ss.android.ugc.aweme.commerce.sdk.widget.CommerceSwipeRefreshLayout;
import com.ss.android.ugc.aweme.commerce.sdk.widget.ECLoadMoreStatusView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class KolVideoDoubleListActivity extends AbsActivity {
    public static final /* synthetic */ int n = 0;
    public CommerceSwipeRefreshLayout b;
    public RecyclerView c;
    public ECLoadMoreStatusView d;
    public View e;
    public View f;
    public View g;
    public C202616149r h;
    public ImmersionBar i;
    public KolVideoParams j;
    public boolean l;
    public final ViewModelLazy a = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ECKolVideoDoubleListVM.class), new ALambdaS855S0100000_24((FragmentActivity) this, 423), AFLambdaS322S0000000_24.get$arr$(ReportExperiment.MASK_REPORT));
    public boolean k = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9058m = true;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    public final ECKolVideoDoubleListVM W3() {
        return (ECKolVideoDoubleListVM) this.a.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.i;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.f9058m) {
            this.f9058m = false;
            C1067640dmR.LIZ(new C1067700dmX("enter_kol_video_page"), this);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.eck.KolVideoDoubleListActivity", "com_ss_android_ugc_aweme_commerce_sdk_eckolvideo_KolVideoDoubleListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.eck.KolVideoDoubleListActivity", "com_ss_android_ugc_aweme_commerce_sdk_eckolvideo_KolVideoDoubleListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            StatusBarUtil.LIZLLL(getWindow());
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            this.i = immersionBarWith;
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        List<Aweme> second;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            Object obj = event.LIZIZ;
            if (obj instanceof String) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                Aweme awemeById = AwemeService.LJIJI().getAwemeById((String) obj);
                if (awemeById != null) {
                    ECKolVideoDoubleListVM eCKolVideoDoubleListVMW3 = W3();
                    eCKolVideoDoubleListVMW3.getClass();
                    Pair<Boolean, List<Aweme>> value = eCKolVideoDoubleListVMW3.a.getValue();
                    Object obj2 = null;
                    if (value != null && (second = value.getSecond()) != null) {
                        Iterator<T> it = second.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Aweme) next).getAid(), awemeById.getAid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Aweme aweme = (Aweme) next;
                        if (aweme != null) {
                            C1067630dmQ.LIZIZ(aweme, awemeById);
                        }
                    }
                    C202616149r c202616149r = this.h;
                    if (c202616149r != null) {
                        Iterator it2 = ((ArrayList) c202616149r.d).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((Aweme) next2).getAid(), awemeById.getAid())) {
                                obj2 = next2;
                                break;
                            }
                        }
                        Aweme aweme2 = (Aweme) obj2;
                        if (aweme2 != null) {
                            C1067630dmQ.LIZIZ(aweme2, awemeById);
                            c202616149r.notifyItemChanged(((ArrayList) c202616149r.d).indexOf(aweme2));
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        KolVideoParams kolVideoParams;
        Iterator<String> itKeys;
        String name = KolVideoDoubleListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("kol_param");
        ECLoadMoreStatusView eCLoadMoreStatusView = null;
        if (serializableExtra instanceof KolVideoParams) {
            kolVideoParams = (KolVideoParams) serializableExtra;
        } else {
            kolVideoParams = null;
        }
        this.j = kolVideoParams;
        overridePendingTransition(R.anim.__res_0x7f0100b5, R.anim.__res_0x7f0100b6);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d075b);
        View viewFindViewById = findViewById(R.id.g0u);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = (CommerceSwipeRefreshLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.g0t);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.gwv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (ECLoadMoreStatusView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.eel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.e = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.g0o);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.f = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.gww);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.g = viewFindViewById6;
        CommerceSwipeRefreshLayout commerceSwipeRefreshLayout = this.b;
        if (commerceSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            commerceSwipeRefreshLayout = null;
        }
        int iLIZ = C047S.LIZ(210);
        int iLIZ2 = C047S.LIZ(20);
        FixedHeadView fixedHeadView = commerceSwipeRefreshLayout.c;
        if (fixedHeadView != null) {
            fixedHeadView.E1(iLIZ, iLIZ2);
        }
        int iLIZ3 = C047S.LIZ(12);
        int iLIZ4 = C047S.LIZ(12);
        FixedHeadView fixedHeadView2 = commerceSwipeRefreshLayout.c;
        if (fixedHeadView2 != null) {
            fixedHeadView2.D1(iLIZ3, iLIZ4);
        }
        commerceSwipeRefreshLayout.setOnRefreshListener(new ALambdaS835S0100000_4(this, 165));
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshBtn");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 196));
        View view2 = this.f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new C04DP() { // from class: X.0dmW
            {
                super(0);
            }

            @Override // X.C04DP
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.c.finish();
            }
        });
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        recyclerView.addItemDecoration(new C0BM0(new KolVideoDoubleListActivity$initView$4$1(C0BM0.g)));
        recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(recyclerView, this, 5));
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        this.h = new C202616149r(this, recyclerView2, W3());
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.h);
        ECKolVideoDoubleListVM eCKolVideoDoubleListVMW3 = W3();
        eCKolVideoDoubleListVMW3.a.observe(this, new C2278408pX(new ALambdaS908S0100000_24(this, 344)));
        eCKolVideoDoubleListVMW3.d.observe(this, new C2278408pX(new ALambdaS908S0100000_24(this, 345)));
        eCKolVideoDoubleListVMW3.c.observe(this, new C2278408pX(new ALambdaS908S0100000_24(this, 346)));
        KolVideoParams kolVideoParams2 = this.j;
        if (kolVideoParams2 != null) {
            ECKolVideoDoubleListVM eCKolVideoDoubleListVMW32 = W3();
            eCKolVideoDoubleListVMW32.getClass();
            eCKolVideoDoubleListVMW32.i = kolVideoParams2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dedup_item_id_list", kolVideoParams2.getDetailVideoId());
            jSONObject.put("is_shop_bind", kolVideoParams2.isShopBind());
            eCKolVideoDoubleListVMW32.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            W3().Zk1(true);
            ECLoadMoreStatusView eCLoadMoreStatusView2 = this.d;
            if (eCLoadMoreStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                eCLoadMoreStatusView2 = null;
            }
            eCLoadMoreStatusView2.setLottieFileName("commerce_anim_loading_lottie.json");
            ECLoadMoreStatusView eCLoadMoreStatusView3 = this.d;
            if (eCLoadMoreStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                eCLoadMoreStatusView = eCLoadMoreStatusView3;
            }
            eCLoadMoreStatusView.showECLoading();
        }
        KolVideoParams kolVideoParams3 = this.j;
        if (kolVideoParams3 != null) {
            C1067650dmS c1067650dmS = new C1067650dmS();
            JSONObject jSONObjectLJ = C1027390cjW.LJ(kolVideoParams3.getTracker());
            if (jSONObjectLJ != null && (itKeys = jSONObjectLJ.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (Intrinsics.areEqual("entrance_info", next)) {
                        c1067650dmS.LIZIZ = jSONObjectLJ.optString(next);
                    }
                    Intrinsics.checkNotNull(next);
                    C1067650dmS.LIZ(c1067650dmS, next, jSONObjectLJ.optString(next));
                }
            }
            C1067650dmS.LIZ(c1067650dmS, "page_name", "kol_video_page");
            C1065310dig.LIZ(this, c1067650dmS);
        }
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), KolVideoDoubleListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
