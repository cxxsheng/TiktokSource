package com.ss.android.ugc.aweme.search.utils;

import X.C1163990gHq;
import X.C1170370gS8;
import X.C1170600gSV;
import X.C1175810gau;
import X.C1178580gfN;
import X.C1181120gjT;
import X.C331501Ag;
import X.C867820XuL;
import X.C881360Yb5;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "使用components组件中的SearchTool")
/* loaded from: classes15.dex */
public final class SearchTools {
    public static WeakReference<FragmentActivity> LJ;
    public static volatile boolean LJFF;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchTools$application$2) new Function0<Application>() { // from class: com.ss.android.ugc.aweme.search.utils.SearchTools$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            return (Application) applicationContext;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(558));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SearchTools$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.search.utils.SearchTools$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchTools$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(556));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(557));

    public static Application LIZIZ() {
        return (Application) LIZ.getValue();
    }

    public static Handler LJIIJJI() {
        return (Handler) LIZJ.getValue();
    }

    public static FragmentActivity LJIILL() {
        WeakReference<FragmentActivity> weakReference = LJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static boolean LJIJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static float LJIIL() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILargeFontModeService.class));
        if (iLargeFontModeService != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            return fontMode.getFontScale();
        }
        return 1.0f;
    }

    public static int LJIILLIIL() {
        Configuration configuration;
        Resources resources = LIZIZ().getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            return 1;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LJIIZILJ() {
        return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    public static float LJI() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILargeFontModeService.class));
        if (iLargeFontModeService != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            float fontScale = fontMode.getFontScale();
            if (fontScale > 1.15f) {
                return 1.15f;
            }
            return fontScale;
        }
        return 1.0f;
    }

    @JvmStatic
    public static final int LIZ(float f) {
        return (int) ((f * SearchDensityTool.LIZIZ()) + 0.5d);
    }

    public static String LJIILIIL(int i) {
        return LIZIZ().getString(i);
    }

    public static int LJIJJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return LJIJJLI(str, 0);
    }

    public static UrlModel LIZJ(Video video) {
        UrlModel resetCover;
        if (video == null || (resetCover = video.getResetCover()) == null) {
            if (video == null) {
                return null;
            }
            UrlModel intelligentCover = video.getIntelligentCover();
            if (intelligentCover == null) {
                if (video == null) {
                    return null;
                }
                return video.getOriginCover();
            }
            return intelligentCover;
        }
        return resetCover;
    }

    public static TabFeedModel LJ(FragmentActivity fragmentActivity) {
        int iLJJIJIIJIL;
        if (fragmentActivity != null) {
            TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null) {
                iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
            } else {
                iLJJIJIIJIL = -1;
            }
            return tabFeedManagerLIZ.al1(iLJJIJIIJIL);
        }
        return null;
    }

    @JvmStatic
    public static final int LJJ(float f) {
        float fLIZIZ = SearchDensityTool.LIZIZ();
        if (fLIZIZ <= 0.0f) {
            fLIZIZ = 2.0f;
        }
        return (int) ((f / fLIZIZ) + 0.5d);
    }

    public static void LJJIIJZLJL(FragmentActivity activity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<FragmentActivity> weakReference = LJ;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        if (!Intrinsics.areEqual(fragmentActivity, activity)) {
            LJ = new WeakReference<>(activity);
        }
    }

    public static GlobalDoodleConfig LIZLLL(Context context) {
        String str;
        TabFeedModel tabFeedModelLJ;
        if (context == null || !(context instanceof FragmentActivity)) {
            return null;
        }
        if (context instanceof VisualIntermediateActivity) {
            return LJIIJ((FragmentActivity) context, "deconstruct");
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity == null || ((str = ((C867820XuL) ViewModelProviders.of(fragmentActivity).get(C867820XuL.class)).a) == null && ((tabFeedModelLJ = LJ((FragmentActivity) context)) == null || (str = tabFeedModelLJ.tabName) == null))) {
            return null;
        }
        return LJIIJ((FragmentActivity) context, str);
    }

    public static Drawable LJFF(int i) {
        Application context = LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Resources resources = context.getResources();
            if (resources != null) {
                return resources.getDrawable(i);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea51", "gdra1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static float LJII(int i) {
        float fontScale;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILargeFontModeService.class));
        if (iLargeFontModeService != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
            if (fontScale > 1.15f) {
                fontScale = 1.15f;
            }
        } else {
            fontScale = 1.0f;
        }
        return i * SearchDensityTool.LIZIZ() * fontScale;
    }

    public static FragmentActivity LJIIIIZZ(Context context) {
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity;
        if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null) {
            return null;
        }
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        while (c881360Yb5.LIZ()) {
            if ((contextWrapper instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextWrapper) != null) {
                return fragmentActivity;
            }
            Context baseContext = contextWrapper.getBaseContext();
            if (!(baseContext instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) baseContext) == null) {
                break;
            }
        }
        return null;
    }

    public static FragmentActivity LJIIIZ(View view) {
        if (view == null) {
            return null;
        }
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        while (c881360Yb5.LIZ()) {
            FragmentActivity fragmentActivityLJIIIIZZ = LJIIIIZZ(view.getContext());
            if (fragmentActivityLJIIIIZZ != null) {
                return fragmentActivityLJIIIIZZ;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                break;
            }
        }
        return null;
    }

    public static boolean LJJIII(SearchResultActivity activity) throws JSONException, Resources.NotFoundException {
        boolean zLJI;
        SearchResultFragment searchResultFragmentO4;
        C1175810gau c1175810gauVW;
        List<? extends TabFeedModel> list;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C331501Ag.LIZ) {
            return false;
        }
        C1170370gS8 c1170370gS8Cl1 = C1163990gHq.LIZ(activity).cl1();
        if (c1170370gS8Cl1.LIZLLL && (list = c1170370gS8Cl1.LJ) != null && !list.isEmpty()) {
            List<? extends TabFeedModel> list2 = c1170370gS8Cl1.LJ;
            Intrinsics.checkNotNull(list2);
            zLJI = c1170370gS8Cl1.LJI(list2);
            c1170370gS8Cl1.LIZLLL = false;
            c1170370gS8Cl1.LJ = null;
        } else {
            zLJI = false;
        }
        C1181120gjT.LIZLLL("SearchLog", "SearchTools: restoreCurrentTabFeedsIfNeeded");
        if (zLJI && (searchResultFragmentO4 = activity.o4()) != null && (c1175810gauVW = searchResultFragmentO4.VW()) != null) {
            c1175810gauVW.VV(false, false);
        }
        return zLJI;
    }

    public static String LJIILJJIL(int i, Object... objects) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        return LIZIZ().getString(i, Arrays.copyOf(objects, objects.length));
    }

    public static double LJIJI(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            d = Double.parseDouble(str);
            return d;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea51", "padou1", "java/lang/Throwable", ProfileManager.VERSION);
            return d;
        }
    }

    public static int LJIJJLI(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea51", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
            return (int) (LJIJI(str, i) + 0.5d);
        }
    }

    public static void LJJI(SearchResultActivity searchResultActivity, boolean z) {
        C1175810gau c1175810gauVW;
        SearchResultFragment searchResultFragmentO4 = searchResultActivity.o4();
        if (searchResultFragmentO4 != null && (c1175810gauVW = searchResultFragmentO4.VW()) != null && c1175810gauVW.isAdded()) {
            c1175810gauVW.VV(true, z);
        }
    }

    public static void LJJIFFI(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        C1181120gjT.LIZJ("SearchCustomCrash", message, throwable);
        Ensure.ensureNotReachHere(throwable, message);
    }

    public static GlobalDoodleConfig LJIIJ(FragmentActivity context, String tabName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return ((GlobalDoodleViewModel) ViewModelProviders.of(context).get(tabName, GlobalDoodleViewModel.class)).Yk1().getValue();
    }

    public static long LJIL(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea51", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return (int) (LJIJI(str, j) + 0.5d);
        }
    }

    @JvmStatic
    public static final boolean LJJIIJ(SearchResultActivity activity, List<? extends TabFeedModel> tabFeeds, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabFeeds, "tabFeeds");
        boolean zLJI = C1163990gHq.LIZ(activity).cl1().LJI(tabFeeds);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTools: currentTabSize = ");
        sb.append(tabFeeds.size());
        sb.append(' ');
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (zLJI) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJFF = true;
            LJJI(activity, z);
            LJFF = false;
            FilterSettingsModel.LIZ();
            C1170600gSV.LIZ(0, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } else if (LJJIII(activity)) {
            FilterSettingsModel.LIZ();
            return zLJI;
        }
        return zLJI;
    }

    public static void LJJII(String serviceName, JSONObject jSONObject, String str, int i, int i2, JSONObject jSONObject2, int i3) {
        if ((i3 & 2) != 0) {
            jSONObject = null;
        }
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            i = -1;
        }
        if ((i3 & 16) != 0) {
            i2 = -1;
        }
        if ((i3 & 32) != 0) {
            jSONObject2 = null;
        }
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        SearchJson searchJson = SearchJson.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("over position: tabType: ");
        sb.append(str);
        sb.append(", targetPos: ");
        sb.append(i);
        sb.append(", currentPos: ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        searchJson.getClass();
        ApmAgent.monitorEvent(serviceName, jSONObject, SearchJson.LJFF(null, "msg", strRelease), jSONObject2);
    }
}
