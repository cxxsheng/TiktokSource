package com.bytedance.android.shopping.anchorv3.comment.view;

import X.C0DXT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C290830BLi;
import X.C346430DbK;
import X.C359210Dvw;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS30S0100000_42;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.adapter.MeaninglessShrinkCommentAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MeaningLessCommentActivity extends AbsActivity {
    public RecyclerView a;
    public MeaninglessShrinkCommentAdapter b;
    public long d;
    public long e;
    public long f;
    public String h;
    public boolean i;
    public long j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f7009m;
    public boolean o;
    public List<String> p;
    public long r;
    public boolean s;
    public final C0DXT c = C0DXT.LIZ;
    public long g = -1;
    public String n = "";
    public String q = "";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Intrinsics.checkNotNullParameter(this, "context");
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJJLJ(this)) {
            super.onBackPressed();
        }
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.com4.v.MeaningLessCommentActivity", "com_bytedance_android_shopping_anchorv3_comment_view_MeaningLessCommentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.com4.v.MeaningLessCommentActivity", "com_bytedance_android_shopping_anchorv3_comment_view_MeaningLessCommentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        float f;
        String name = MeaningLessCommentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0d6e);
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.yaq);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            C290830BLi c290830BLi = new C290830BLi();
            if (C359210Dvw.LIZ()) {
                f = 8.0f;
            } else {
                f = 4.0f;
            }
            c290830BLi.a = (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
            recyclerView2.addItemDecoration(c290830BLi);
        }
        if (C359210Dvw.LIZ()) {
            findViewById(R.id.evc).setBackgroundColor(ResourceHelper.Companion.getColor(this, R.color.transparent));
        }
        RecyclerView recyclerView3 = this.a;
        Intrinsics.checkNotNull(recyclerView3);
        MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter = new MeaninglessShrinkCommentAdapter(recyclerView3, new CommentViewModel());
        this.b = meaninglessShrinkCommentAdapter;
        RecyclerView recyclerView4 = this.a;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(meaninglessShrinkCommentAdapter);
        }
        MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter2 = this.b;
        if (meaninglessShrinkCommentAdapter2 != null) {
            meaninglessShrinkCommentAdapter2.notifyDataSetChanged();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ee__res_0x7f0a213c), new ACListenerS40S0100000_2(this, 847));
        MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter3 = this.b;
        if (meaninglessShrinkCommentAdapter3 != null) {
            meaninglessShrinkCommentAdapter3.r = new ALambdaS873S0100000_42(this, 18);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.e = extras.getLong("product_id");
            this.f = extras.getLong("stat_id");
            this.g = extras.getLong("tag_id", -1L);
            this.h = extras.getString("sku_request_param");
            this.i = extras.getBoolean("is_shop");
            this.j = extras.getLong("shop_id");
            this.k = extras.getBoolean("need_adapt_addr");
            this.l = extras.getString("perf_mob_key", null);
            this.f7009m = extras.getInt("data_type", 0);
            String string = extras.getString("type", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.n = string;
            this.o = extras.getBoolean("use_new_interface", false);
            this.p = extras.getStringArrayList("sku_spec_name");
            String string2 = extras.getString(MiPushMessage.KEY_EXTRA, "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.q = string2;
            this.r = extras.getLong("tag_version", 0L);
            this.s = extras.getBoolean("from_bff", false);
        }
        MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter4 = this.b;
        if (meaninglessShrinkCommentAdapter4 != null) {
            meaninglessShrinkCommentAdapter4.y = new ALambdaS873S0100000_42(this, 19);
        }
        RecyclerView recyclerView5 = this.a;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS30S0100000_42(this, 1));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MeaningLessCommentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
