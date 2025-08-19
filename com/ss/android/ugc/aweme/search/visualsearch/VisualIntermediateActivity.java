package com.ss.android.ugc.aweme.search.visualsearch;

import X.C0QLV;
import X.C1189990gxm;
import X.C1190960gzL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1E8I;
import X.C878160YQh;
import X.C968230bC6;
import X.InterfaceC1017790cU2;
import X.InterfaceC1180920gj9;
import X.InterfaceC1189960gxj;
import X.InterfaceC867750XuE;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.ui.RoundSmartImageView;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextEmptyQueryToastExp;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.BoxSuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.LaunchOption;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobType;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextPageState;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VisualIntermediateActivity extends AmeSSActivity implements View.OnKeyListener, C1E8I, C0QLV, InterfaceC867750XuE {
    public static WeakReference<Bitmap> u = new WeakReference<>(null);
    public EditText a;
    public View b;
    public ImageView c;
    public ImageView d;
    public RoundSmartImageView e;
    public View f;
    public View g;
    public ImageView h;
    public VisualTextSearchEnterParams i;
    public boolean o;
    public C1189990gxm p;
    public VisualSearchSugFragment q;
    public TabSearchModuleFeedFragment r;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12196t;
    public long j = System.currentTimeMillis();
    public long k = System.currentTimeMillis();
    public final long l = 300;

    /* renamed from: m, reason: collision with root package name */
    public final long f12195m = 150;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(904));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 60));

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        return (InterfaceC1017790cU2) this.f12196t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        MutableLiveData<VisualTextPageState> mutableLiveData;
        X3("slip_back");
        C1189990gxm c1189990gxm = this.p;
        VisualTextPageState value = null;
        if (c1189990gxm != null && (mutableLiveData = c1189990gxm.e) != null) {
            value = mutableLiveData.getValue();
        }
        if (value == VisualTextPageState.SUG && (visualTextSearchEnterParams = this.i) != null && visualTextSearchEnterParams.getResultPageConfig() != null) {
            C1189990gxm c1189990gxm2 = this.p;
            if (c1189990gxm2 != null) {
                c1189990gxm2.bl1(VisualTextPageState.RESULT);
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIJ(this);
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.i;
        if (visualTextSearchEnterParams != null && visualTextSearchEnterParams.getResultPageConfig() != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LJIIJ(hashCode());
        }
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Lazy lazy = SearchTools.LIZ;
        SearchTools.LJJIIJZLJL(this);
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.i;
        if (visualTextSearchEnterParams != null && visualTextSearchEnterParams.getResultPageConfig() != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LIZJ = hashCode();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis1.VisualIntermediateActivity", "com_ss_android_ugc_aweme_search_visualsearch_VisualIntermediateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis1.VisualIntermediateActivity", "com_ss_android_ugc_aweme_search_visualsearch_VisualIntermediateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public VisualIntermediateActivity() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(903));
        this.f12196t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1023));
    }

    public final void X3(String str) {
        InterfaceC1189960gxj interfaceC1189960gxj;
        C1189990gxm c1189990gxm = this.p;
        if (c1189990gxm != null && (interfaceC1189960gxj = c1189990gxm.g) != null) {
            interfaceC1189960gxj.LJFF(str);
        }
    }

    public static void Z3(View view) {
        if (SearchTools.LJI() >= 1.15f) {
            view.setScaleX(1.15f);
            view.setScaleY(1.15f);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC1180920gj9) this.s.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC1180920gj9) this.s.getValue()).LIZIZ(newBase));
        ((InterfaceC1180920gj9) this.s.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }

    public final void a4(String str) throws JSONException {
        MobType mobType;
        String previousPage;
        String queryType;
        MobParams mobParams;
        String enterFromSecond;
        String enterFrom;
        LaunchOption launchOption;
        MobParams mobParams2;
        String authorId;
        MobParams mobParams3;
        MobParams mobParams4;
        MobParams mobParams5;
        VisualTextPageState value;
        DeconstructEntity deconstructEntityYk1;
        MutableLiveData<VisualTextPageState> mutableLiveData;
        MobParams mobParams6;
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.i;
        String groupId = null;
        if (visualTextSearchEnterParams != null && (mobParams6 = visualTextSearchEnterParams.getMobParams()) != null) {
            mobType = mobParams6.getMobType();
        } else {
            mobType = null;
        }
        if (mobType == MobType.DECONSTRUCT) {
            C1189990gxm c1189990gxm = this.p;
            if (c1189990gxm != null && (mutableLiveData = c1189990gxm.e) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (value == VisualTextPageState.SUG) {
                previousPage = "multi_query_middle_page";
            } else {
                previousPage = "multi_query_result_page_gs";
            }
            C1189990gxm c1189990gxm2 = this.p;
            if (c1189990gxm2 != null && (deconstructEntityYk1 = c1189990gxm2.Yk1()) != null) {
                queryType = deconstructEntityYk1.getQueryType();
            } else {
                queryType = null;
            }
        } else {
            VisualTextSearchEnterParams visualTextSearchEnterParams2 = this.i;
            if (visualTextSearchEnterParams2 == null || (mobParams = visualTextSearchEnterParams2.getMobParams()) == null || (previousPage = mobParams.getPreviousPage()) == null) {
                previousPage = "visual_page";
            }
            queryType = "";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//search");
        VisualTextSearchEnterParams visualTextSearchEnterParams3 = this.i;
        if (visualTextSearchEnterParams3 != null && (mobParams5 = visualTextSearchEnterParams3.getMobParams()) != null) {
            enterFromSecond = mobParams5.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        smartRouteBuildRoute.withParam("enter_from_second", enterFromSecond);
        VisualTextSearchEnterParams visualTextSearchEnterParams4 = this.i;
        if (visualTextSearchEnterParams4 != null && (mobParams4 = visualTextSearchEnterParams4.getMobParams()) != null) {
            enterFrom = mobParams4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        VisualTextSearchEnterParams visualTextSearchEnterParams5 = this.i;
        if (visualTextSearchEnterParams5 != null && (mobParams3 = visualTextSearchEnterParams5.getMobParams()) != null) {
            groupId = mobParams3.getGroupId();
        }
        smartRouteBuildRoute.withParam("group_id", groupId);
        smartRouteBuildRoute.withParam("previous_page", previousPage);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_type", str);
        if (queryType != null) {
            jSONObject.put("previous_page_type", queryType);
        }
        VisualTextSearchEnterParams visualTextSearchEnterParams6 = this.i;
        if (visualTextSearchEnterParams6 != null && (mobParams2 = visualTextSearchEnterParams6.getMobParams()) != null && (authorId = mobParams2.getAuthorId()) != null) {
            jSONObject.put("author_id", authorId);
        }
        smartRouteBuildRoute.withParam("mob_params_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("close_transition", "5");
        smartRouteBuildRoute.open();
        VisualTextSearchEnterParams visualTextSearchEnterParams7 = this.i;
        if (visualTextSearchEnterParams7 != null && (launchOption = visualTextSearchEnterParams7.getLaunchOption()) != null && launchOption.getFinishWhenSwitchSearchPage()) {
            finish();
            return;
        }
        View view = this.g;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x0581  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VisualIntermediateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(String str, Function0<Unit> function0) {
        BoxSuggestWord hintWord;
        boolean z;
        String text;
        String string;
        InterfaceC1189960gxj interfaceC1189960gxj;
        InterfaceC1189960gxj interfaceC1189960gxj2;
        LaunchOption launchOption;
        EditText editText = this.a;
        if (editText != null) {
            KeyboardUtils.dismissKeyboard(editText);
        }
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.i;
        String strLJIILIIL = null;
        if (visualTextSearchEnterParams != null && (launchOption = visualTextSearchEnterParams.getLaunchOption()) != null) {
            hintWord = launchOption.getHintWord();
        } else {
            hintWord = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && StringsKt__StringsKt.trim((CharSequence) str).toString().length() > 0) {
            if (function0 != null) {
                function0.invoke();
            }
            C1189990gxm c1189990gxm = this.p;
            if (c1189990gxm != null) {
                InterfaceC1189960gxj interfaceC1189960gxj3 = c1189990gxm.g;
                if (interfaceC1189960gxj3 != null) {
                    strLJIILIIL = interfaceC1189960gxj3.LJIIIIZZ();
                }
                c1189990gxm.b.setValue(new C968230bC6(str, strLJIILIIL));
                return;
            }
            return;
        }
        if (hintWord != null && (text = hintWord.getText()) != null && (string = StringsKt__StringsKt.trim((CharSequence) text).toString()) != null && string.length() != 0) {
            if (function0 != null) {
                function0.invoke();
            }
            C1189990gxm c1189990gxm2 = this.p;
            if (c1189990gxm2 != null) {
                String text2 = hintWord.getText();
                Intrinsics.checkNotNull(text2);
                C1189990gxm c1189990gxm3 = this.p;
                if (c1189990gxm3 != null && (interfaceC1189960gxj2 = c1189990gxm3.g) != null) {
                    strLJIILIIL = interfaceC1189960gxj2.LJIILIIL();
                }
                c1189990gxm2.b.setValue(new C968230bC6(text2, strLJIILIIL));
            }
            C1189990gxm c1189990gxm4 = this.p;
            if (c1189990gxm4 == null || (interfaceC1189960gxj = c1189990gxm4.g) == null) {
                return;
            }
            interfaceC1189960gxj.LJII(hintWord);
            return;
        }
        EditText editText2 = this.a;
        if (editText2 != null) {
            editText2.setText("");
        }
        DmtToast.makeNeutralToast(this, (String) SearchVisionDynamicTextEmptyQueryToastExp.LIZ.getValue(), 0).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dc  */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKey(android.view.View r9, int r10, android.view.KeyEvent r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }
}
