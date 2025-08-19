package com.bytedance.android.shopping.store.search.activity;

import X.ActivityC612490NtU;
import X.C0D5C;
import X.C0E4T;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C612360NtH;
import X.C612450NtQ;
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
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.search.module.ShopSearchGroupModule;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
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
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class ECShopSearchActivity extends ActivityC612490NtU implements QViewModelOwner {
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

    public final ShopSearchViewModel W3() {
        return (ShopSearchViewModel) this.e.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.c.unbind(ShopSearchGroupModule.class);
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

    public ECShopSearchActivity() {
        super(0);
        this.c = new QUIManager();
        this.e = ActivityViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ShopSearchViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((FragmentActivity) this, LivePhotoEditExperiments.DEFAULT), (Function0<Unit>) 501), new ALambdaS845S0100000_14(this, 502));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (Intrinsics.areEqual(W3().k.getValue(), Boolean.TRUE)) {
            W3().k.setValue(Boolean.FALSE);
            return;
        }
        W3().i = false;
        super.onBackPressed();
        finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        super.onPause();
        ShopSearchViewModel shopSearchViewModelW3 = W3();
        shopSearchViewModelW3.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C612360NtH c612360NtH = new C612360NtH();
        c612360NtH.a = Long.valueOf(jElapsedRealtime - shopSearchViewModelW3.j);
        if (shopSearchViewModelW3.i) {
            str = "other";
        } else {
            str = "initiative";
        }
        c612360NtH.b = str;
        c612360NtH.c = shopSearchViewModelW3.c.getAuthorId();
        c612360NtH.d = shopSearchViewModelW3.c.getEnterFrom();
        c612360NtH.post(null, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ShopSearchViewModel shopSearchViewModelW3 = W3();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        shopSearchViewModelW3.Yk1(applicationContext);
        ShopSearchViewModel shopSearchViewModelW32 = W3();
        shopSearchViewModelW32.getClass();
        shopSearchViewModelW32.j = SystemClock.elapsedRealtime();
    }

    @Override // X.ActivityC612490NtU, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.sea.act.ECShopSearchActivity", "com_bytedance_android_shopping_store_search_activity_ECShopSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.sea.act.ECShopSearchActivity", "com_bytedance_android_shopping_store_search_activity_ECShopSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initPage() {
        String word;
        String str;
        SearchSuggestWord searchSuggestWord;
        this.d = true;
        ShopSearchViewModel shopSearchViewModelW3 = W3();
        Pair<String, String>[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("store_type", "shop");
        pairArr[1] = TuplesKt.to("author_id", W3().c.getStoreAccountParam().getUserId());
        pairArr[2] = TuplesKt.to("shop_id", W3().c.getShopId());
        List<SearchSuggestWord> searchSuggestWords = W3().c.getSearchSuggestWords();
        if (searchSuggestWords != null && (searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) searchSuggestWords)) != null) {
            word = searchSuggestWord.getWord();
        } else {
            word = null;
        }
        pairArr[3] = TuplesKt.to("icon_content", word);
        Integer followStatus = W3().c.getFollowStatus();
        if (followStatus != null && followStatus.intValue() == -1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("follow_status", str);
        pairArr[5] = TuplesKt.to("entrance_info", W3().c.getEntranceInfo());
        pairArr[6] = TuplesKt.to("page_name", W3().c.getPageName());
        pairArr[7] = TuplesKt.to("words_content", W3().c.getSearchHint());
        shopSearchViewModelW3.doEventAction("search_process_page_show", pairArr);
        QUIManager qUIManager = this.c;
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentView");
            viewGroup = null;
        }
        qUIManager.init(new ShopSearchGroupModule(viewGroup), this);
        this.c.bind(ShopSearchGroupModule.class, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = ECShopSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b8121", getIntent().getStringExtra("source_btm_token"));
        C0E4T.LIZIZ("ec_perf_duration_shop_search");
        C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search", "initial");
        super.onCreate(bundle);
        ShopSearchViewModel shopSearchViewModelW3 = W3();
        Serializable serializableExtra = getIntent().getSerializableExtra("search_param");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.bytedance.android.shopping.store.search.router.ECShopSearchParam");
        ECShopSearchParam eCShopSearchParam = (ECShopSearchParam) serializableExtra;
        shopSearchViewModelW3.getClass();
        Intrinsics.checkNotNullParameter(eCShopSearchParam, "<set-?>");
        shopSearchViewModelW3.c = eCShopSearchParam;
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            ShopSearchViewModel shopSearchViewModelW32 = W3();
            String currentSecUserId = eCUserService.getCurrentSecUserId();
            shopSearchViewModelW32.getClass();
            Intrinsics.checkNotNullParameter(currentSecUserId, "<set-?>");
            shopSearchViewModelW32.b = currentSecUserId;
            ShopSearchViewModel shopSearchViewModelW33 = W3();
            String shopId = W3().c.getShopId();
            shopSearchViewModelW33.getClass();
            Intrinsics.checkNotNullParameter(shopId, "<set-?>");
            shopSearchViewModelW33.a = shopId;
        }
        ViewGroup viewGroup = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d0f3b, null, false);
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
        if (W3().c.getEnableHideFloatLive()) {
            C0D5C.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECShopSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ECShopSearchActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 != 10) {
            if (i2 == 11) {
                if (!this.d) {
                    initPage();
                }
                W3().e.setValue("");
                W3().l.LIZIZ = 1;
                ((ArrayList) W3().l.LIZJ).clear();
            }
        } else {
            if (!this.d) {
                initPage();
            }
            W3().l.LIZIZ = 1;
            ((ArrayList) W3().l.LIZJ).clear();
            C612450NtQ c612450NtQ = W3().l;
            int intExtra = 3;
            if (intent != null) {
                intExtra = intent.getIntExtra("sug_enter_type", 3);
            }
            c612450NtQ.LJI = intExtra;
            ShopSearchViewModel shopSearchViewModelW3 = W3();
            long longExtra = 0;
            if (intent != null) {
                longExtra = intent.getLongExtra("sug_gap_time", 0L);
            }
            shopSearchViewModelW3.o = longExtra;
        }
        SceneContextTracker.pop(zPush);
    }
}
