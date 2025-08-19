package com.ss.android.ugc.aweme.poi.ugc;

import X.C1002310c54;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1490210om0;
import X.C1510400pIZ;
import X.C167V;
import X.C167Y;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcPageTab;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSelectiveBarParams;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class DitoUgcRateListActivity extends AmeSSActivity {
    public PoiBundle c;
    public long d;
    public View e;
    public List<UgcPageTab> f;
    public UgcListPopupHelper g;
    public String h;
    public DmtTextView i;
    public C167V j;
    public ViewPager k;
    public DmtTabLayout l;

    /* renamed from: m, reason: collision with root package name */
    public int f11754m;
    public UgcSelectiveBarParams o;
    public LinearLayout r;
    public FrameLayout s;
    public Map<Integer, View> a = new LinkedHashMap();
    public String b = "";
    public String n = "";
    public final C1490210om0 p = new C1490210om0();
    public String q = "";

    /* JADX WARN: Removed duplicated region for block: B:103:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04af A[Catch: all -> 0x04c3, TryCatch #1 {all -> 0x04c3, blocks: (B:190:0x04a5, B:192:0x04af, B:195:0x04b9), top: B:412:0x04a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x04f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r64) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        this.b = "system";
    }

    public final String X3() {
        int currentItem;
        List<UgcPageTab> list = this.f;
        if (list != null) {
            ViewPager viewPager = this.k;
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            UgcPageTab ugcPageTab = list.get(currentItem);
            if (ugcPageTab != null) {
                return ugcPageTab.getModuleType();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ThreadPoolHelper.getBackgroundExecutor().execute(new C167Y(this));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.167X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HashMap<String, String> map;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("exit_method", this.a.b);
                PoiBundle poiBundle = this.a.c;
                String moduleType = null;
                if (poiBundle != null) {
                    map = poiBundle.ugcMobParams;
                } else {
                    map = null;
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("exit_poi_comment_page", mapBuilder);
                long time = new Date().getTime();
                DitoUgcRateListActivity ditoUgcRateListActivity = this.a;
                long j = time - ditoUgcRateListActivity.d;
                List<UgcPageTab> list = ditoUgcRateListActivity.f;
                int currentItem = 0;
                if (list != null && (!list.isEmpty())) {
                    DitoUgcRateListActivity ditoUgcRateListActivity2 = this.a;
                    List<UgcPageTab> list2 = ditoUgcRateListActivity2.f;
                    if (list2 != null) {
                        ViewPager viewPager = ditoUgcRateListActivity2.k;
                        if (viewPager != null) {
                            currentItem = viewPager.getCurrentItem();
                        }
                        UgcPageTab ugcPageTab = list2.get(currentItem);
                        if (ugcPageTab != null) {
                            moduleType = ugcPageTab.getModuleType();
                        }
                    }
                } else {
                    moduleType = "";
                }
                ThreadPoolHelper.getBackgroundExecutor().execute(new C08YF(this.a.c, moduleType, String.valueOf(j)));
                DitoUgcRateListActivity ditoUgcRateListActivity3 = this.a;
                ditoUgcRateListActivity3.getClass();
                ThreadPoolHelper.getBackgroundExecutor().execute(new C167Y(ditoUgcRateListActivity3));
            }
        });
        UgcListPopupHelper ugcListPopupHelper = this.g;
        if (ugcListPopupHelper != null) {
            Disposable disposable2 = ugcListPopupHelper.LJIIJJI;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = ugcListPopupHelper.LJIIJJI) != null) {
                disposable.dispose();
            }
            ugcListPopupHelper.LIZ = null;
            ugcListPopupHelper.LJ = null;
            ugcListPopupHelper.LJI = null;
            ugcListPopupHelper.LJIIIIZZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.dit9", "com_ss_android_ugc_aweme_poi_ugc_DitoUgcRateListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.u.dit9", "com_ss_android_ugc_aweme_poi_ugc_DitoUgcRateListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.nsu));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.nsu);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.nsu), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        if (context != null && C1510400pIZ.LIZ() != null) {
            int i = context.getResources().getConfiguration().mcc;
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.mcc = 305627614;
            Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
            Resources resources = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources();
            Configuration configuration2 = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getConfiguration();
            if (configuration2 != null) {
                configuration2.mcc = i;
            } else {
                configuration2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration2, contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getDisplayMetrics());
            Intrinsics.checkNotNull(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
            super.attachBaseContext(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
        } else {
            super.attachBaseContext(context);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DitoUgcRateListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(String str, String str2) {
        String string;
        HashMap<String, String> map;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("module_type", X3());
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("selected_tab")) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("first_landing_tab", string);
        PoiBundle poiBundle = this.c;
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_score", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
