package com.bytedance.android.window.shop.search.activity;

import X.ActivityC612480NtT;
import X.C0E5M;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C500480JdD;
import X.C609910NpK;
import X.C612350NtG;
import X.C612370NtI;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.arch.viewmodel.ActivityViewModelLazyKt;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.window.base.repository.vo.WindowSearchSuggestWord;
import com.bytedance.android.window.shop.search.module.WindowSearchGroupModule;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECWindowSearchActivity extends ActivityC612480NtT implements QViewModelOwner {
    public static final /* synthetic */ int h = 0;
    public final QUIManager c;
    public boolean d;
    public final Lazy e;
    public ImmersionBar f;
    public ViewGroup g;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final WindowSearchViewModel X3() {
        return (WindowSearchViewModel) this.e.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.c.unbind(WindowSearchGroupModule.class);
        ImmersionBar immersionBar = this.f;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        this.f = immersionBarWith;
        if (immersionBarWith != null) {
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    public ECWindowSearchActivity() {
        super(0);
        this.c = new QUIManager();
        this.e = ActivityViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(WindowSearchViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((FragmentActivity) this, 825), (Function0<Unit>) 826), new ALambdaS845S0100000_14(this, 827));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (Intrinsics.areEqual(X3().j.getValue(), Boolean.TRUE)) {
            X3().j.setValue(Boolean.FALSE);
            return;
        }
        X3().h = false;
        super.onBackPressed();
        finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        super.onPause();
        WindowSearchViewModel windowSearchViewModelX3 = X3();
        windowSearchViewModelX3.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C612350NtG c612350NtG = new C612350NtG();
        c612350NtG.a = Long.valueOf(jElapsedRealtime - windowSearchViewModelX3.i);
        if (windowSearchViewModelX3.h) {
            str = "other";
        } else {
            str = "initiative";
        }
        c612350NtG.b = str;
        String authorId = windowSearchViewModelX3.c.getAuthorId();
        if (authorId == null) {
            authorId = "";
        }
        c612350NtG.c = authorId;
        c612350NtG.d = windowSearchViewModelX3.c.getEnterFrom();
        c612350NtG.post(null, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        WindowSearchViewModel windowSearchViewModelX3 = X3();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        windowSearchViewModelX3.Yk1(applicationContext);
        WindowSearchViewModel windowSearchViewModelX32 = X3();
        windowSearchViewModelX32.getClass();
        windowSearchViewModelX32.i = SystemClock.elapsedRealtime();
    }

    @Override // X.ActivityC612480NtT, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.sea.act.ECWindowSearchActivity", "com_bytedance_android_window_shop_search_activity_ECWindowSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.sea.act.ECWindowSearchActivity", "com_bytedance_android_window_shop_search_activity_ECWindowSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initPage() {
        String word;
        String str;
        WindowSearchSuggestWord windowSearchSuggestWord;
        this.d = true;
        WindowSearchViewModel windowSearchViewModelX3 = X3();
        Pair<String, String>[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("store_type", "window");
        pairArr[1] = TuplesKt.to("author_id", X3().c.getStoreAccountParam().getUserId());
        String shopId = X3().c.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        pairArr[2] = TuplesKt.to("shop_id", shopId);
        List<WindowSearchSuggestWord> searchSuggestWords = X3().c.getSearchSuggestWords();
        if (searchSuggestWords != null && (windowSearchSuggestWord = (WindowSearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) searchSuggestWords)) != null) {
            word = windowSearchSuggestWord.getWord();
        } else {
            word = null;
        }
        pairArr[3] = TuplesKt.to("icon_content", word);
        Integer followStatus = X3().c.getFollowStatus();
        if (followStatus != null && followStatus.intValue() == -1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("follow_status", str);
        pairArr[5] = TuplesKt.to("entrance_info", X3().c.getEntranceInfo());
        pairArr[6] = TuplesKt.to("page_name", X3().c.getPageName());
        windowSearchViewModelX3.doEventAction("search_process_page_show", pairArr);
        QUIManager qUIManager = this.c;
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentView");
            viewGroup = null;
        }
        qUIManager.init(new WindowSearchGroupModule(viewGroup), this);
        this.c.bind(WindowSearchGroupModule.class, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = ECWindowSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b8121", getIntent().getStringExtra("source_btm_token"));
        C500480JdD.LIZ.put("ec_perf_duration_shop_search", C0E5M.LIZ.create("ec_perf_duration_shop_search"));
        C500480JdD.LIZIZ.put("ec_perf_duration_shop_search", new LinkedHashMap());
        C500480JdD.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search", "initial");
        super.onCreate(bundle);
        WindowSearchViewModel windowSearchViewModelX3 = X3();
        Serializable serializableExtra = getIntent().getSerializableExtra("search_param");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.bytedance.android.window.shop.search.router.ECWindowSearchParam");
        ECWindowSearchParam eCWindowSearchParam = (ECWindowSearchParam) serializableExtra;
        windowSearchViewModelX3.getClass();
        Intrinsics.checkNotNullParameter(eCWindowSearchParam, "<set-?>");
        windowSearchViewModelX3.c = eCWindowSearchParam;
        X3().d.setValue(X3().c.getSearchHint());
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            WindowSearchViewModel windowSearchViewModelX32 = X3();
            String currentSecUserId = eCUserService.getCurrentSecUserId();
            windowSearchViewModelX32.getClass();
            Intrinsics.checkNotNullParameter(currentSecUserId, "<set-?>");
            windowSearchViewModelX32.b = currentSecUserId;
            WindowSearchViewModel windowSearchViewModelX33 = X3();
            String authorId = X3().c.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            windowSearchViewModelX33.getClass();
            windowSearchViewModelX33.a = authorId;
        }
        ViewGroup viewGroup = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d0f44, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.g = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentView");
        } else {
            viewGroup = viewGroup2;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewGroup);
        View viewFindViewById = findViewById(R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(viewFindViewById.getContext());
        initPage();
        if (X3().c.getEnableHideFloatLive()) {
            C609910NpK.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECWindowSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ECWindowSearchActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 != 10) {
            if (i2 == 11) {
                if (!this.d) {
                    initPage();
                }
                X3().e.setValue("");
                X3().k.getClass();
                ((ArrayList) X3().k.LIZ).clear();
            }
        } else {
            if (!this.d) {
                initPage();
            }
            X3().k.getClass();
            ((ArrayList) X3().k.LIZ).clear();
            C612370NtI c612370NtI = X3().k;
            if (intent != null) {
                intent.getIntExtra("sug_enter_type", 3);
            }
            c612370NtI.getClass();
            WindowSearchViewModel windowSearchViewModelX3 = X3();
            if (intent != null) {
                intent.getLongExtra("sug_gap_time", 0L);
            }
            windowSearchViewModelX3.getClass();
        }
        SceneContextTracker.pop(zPush);
    }
}
