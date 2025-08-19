package com.ss.android.ugc.aweme.discover.ui;

import X.AbstractC1321560kNz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321550kNy;
import X.C1321580kO1;
import X.C1344240kyZ;
import X.InterfaceC1344270kyc;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes22.dex */
public class SearchEffectPropsListActivity extends AmeSSActivity implements InterfaceC1512505pI, Observer<C1321550kNy<AbstractC1321560kNz>> {
    public C1344240kyZ a;
    public C1321580kO1 b;
    public boolean c;
    public String d;
    public TextTitleBar e;
    public View f;
    public String g;
    public String h;

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String str = this.d;
        if (str != null) {
            C1321580kO1 c1321580kO1 = this.b;
            boolean z = this.c;
            c1321580kO1.Yk1(this.a.getBasicItemCount(), str, this.g, z);
            this.a.showLoadMoreLoading();
        }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.SearchEffectPropsListActivity", "com_ss_android_ugc_aweme_discover_ui_SearchEffectPropsListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.ui.SearchEffectPropsListActivity", "com_ss_android_ugc_aweme_discover_ui_SearchEffectPropsListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1321550kNy c1321550kNy = (C1321550kNy) obj;
        this.a.resetLoadMoreState();
        this.f.setVisibility(8);
        if (c1321550kNy != null) {
            if (c1321550kNy.LIZ) {
                AbstractC1321560kNz abstractC1321560kNz = (AbstractC1321560kNz) c1321550kNy.LIZIZ;
                if (abstractC1321560kNz != null) {
                    String strLIZIZ = abstractC1321560kNz.LIZIZ();
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        this.e.setTitle(strLIZIZ);
                    }
                    List<InterfaceC1344270kyc> listLIZ = abstractC1321560kNz.LIZ();
                    if (listLIZ != null && !listLIZ.isEmpty()) {
                        this.a.addData(listLIZ);
                        if (listLIZ.size() < 15) {
                            this.a.LLLLLLLLLL();
                            return;
                        }
                        return;
                    }
                }
                this.a.LLLLLLLLLL();
                return;
            }
            this.a.LLLLLLZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ec4);
        this.b = (C1321580kO1) ViewModelProviders.of(this).get(C1321580kO1.class);
        this.e = (TextTitleBar) findViewById(R.id.title_bar);
        Intent intent = getIntent();
        boolean z = true;
        if (!intent.hasExtra("SEARCH_EFFECT_PROPS_IS_PHOTO_TEMPLATE") && !intent.hasExtra("SEARCH_EFFECT_PROPS_KEYWORD") && !intent.hasExtra("SEARCH_EFFECT_PROPS_ALA_SRC")) {
            if (intent.getIntExtra("type", 0) != 1) {
                z = false;
            }
            this.c = z;
            this.d = intent.getStringExtra("keyword");
            this.g = intent.getStringExtra("alasrc");
            this.h = intent.getStringExtra("logextra");
        } else {
            this.c = intent.getBooleanExtra("SEARCH_EFFECT_PROPS_IS_PHOTO_TEMPLATE", false);
            this.d = intent.getStringExtra("SEARCH_EFFECT_PROPS_KEYWORD");
            this.g = intent.getStringExtra("SEARCH_EFFECT_PROPS_ALA_SRC");
        }
        if (!this.c) {
            this.e.setTitle(R.string.__res_0x7f117156);
        } else {
            this.e.setTitle(R.string.__res_0x7f11671c);
        }
        String str = this.d;
        if (str != null) {
            this.b.Yk1(0, str, this.g, this.c);
        }
        C1321580kO1 c1321580kO1 = this.b;
        if (this.c) {
            c1321580kO1.b.observe(this, this);
        } else {
            c1321580kO1.a.observe(this, this);
        }
        this.e.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kO0
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        C1344240kyZ c1344240kyZ = new C1344240kyZ();
        this.a = c1344240kyZ;
        c1344240kyZ.A = this.h;
        recyclerView.setAdapter(c1344240kyZ);
        C1344240kyZ c1344240kyZ2 = this.a;
        c1344240kyZ2.o = this;
        c1344240kyZ2.LLLLLJIL(R.string.__res_0x7f11226e);
        View viewInflate = ((ViewStub) findViewById(R.id.gba)).inflate();
        this.f = viewInflate;
        viewInflate.setVisibility(0);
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
