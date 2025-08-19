package com.ss.android.ugc.aweme.closefriends.widget;

import X.C0LWM;
import X.C1119750f8U;
import X.C1119880f8h;
import X.C1119950f8o;
import X.C1119970f8q;
import X.C1119980f8r;
import X.C464620I3t;
import X.C689430QuI;
import X.C8284035j;
import Y.AConsumerS110S0100000_23;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.facebook.drawee.drawable.RoundedBitmapDrawable;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.closefriends.widget.exeception.IgnoreUpdateWidgetException;
import com.ss.android.ugc.aweme.closefriends.widget.exeception.UpdateWidgetToEmptyException;
import com.ss.android.ugc.aweme.closefriends.widget.utils.CloseFriendsWidgetManagerDefaultServiceImpl;
import com.ss.android.ugc.aweme.closefriends.widget.utils.ICloseFriendsWidgetManagerService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes19.dex */
public final class CloseFriendsWidgetManager {
    public static boolean LJ;
    public static long LJI;
    public static final Set<Integer> LJIIIIZZ;
    public static String LJIIIZ;
    public static Disposable LJIIJ;
    public static final CloseFriendsWidgetManager$appBgListener$1 LJIIJJI;
    public static final Function0<String> LJIIL;
    public static final CloseFriendsWidgetManager LIZ = new CloseFriendsWidgetManager();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C1119750f8U(CoroutineExceptionHandler.Key)));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(178));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(179));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(180));
    public static String LJII = "";

    public static Keva LIZ() {
        return (Keva) LJFF.getValue();
    }

    public static void LJFF() {
        Keva kevaLIZ = LIZ();
        Set<Integer> set = LJIIIIZZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        kevaLIZ.storeStringSet("widgetIDsKey", CollectionsKt___CollectionsKt.toSet(arrayList));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$appBgListener$1] */
    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LJIIIIZZ = linkedHashSet;
        LJIIJJI = new ActivityStack.OnAppBackGroundListener() { // from class: com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$appBgListener$1
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                CloseFriendsWidgetManager.LIZ.getClass();
                Disposable disposable = CloseFriendsWidgetManager.LJIIJ;
                if (disposable != null) {
                    disposable.dispose();
                }
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                CloseFriendsWidgetManager closeFriendsWidgetManager = CloseFriendsWidgetManager.LIZ;
                Disposable disposableSubscribe = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(187), 43));
                closeFriendsWidgetManager.getClass();
                CloseFriendsWidgetManager.LJIIJ = disposableSubscribe;
            }
        };
        try {
            if (CloseFriendsSettings.LIZ().getEnableLoadWidgetStoreWhenInit()) {
                linkedHashSet.clear();
                Set<String> stringSet = LIZ().getStringSet("widgetIDsKey", new LinkedHashSet());
                Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stringSet, 10));
                for (String str : stringSet) {
                    Intrinsics.checkNotNull(str);
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
                LJIIIIZZ.addAll(arrayList);
            }
            ActivityStack.addAppBackGroundListener(LJIIJJI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.w.clo14", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            LIZ.getClass();
            LIZ().erase("widgetIDsKey");
        }
        LJIIL = AFLambdaS321S0000000_23.get$arr$(401);
    }

    public static boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !LIZIZ(context).isEmpty();
    }

    public static Set LIZIZ(Context context) {
        int[] iArrLIZJ = LIZJ(context, true);
        int[] iArrLIZJ2 = LIZJ(context, false);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(ArraysKt___ArraysKt.toList(iArrLIZJ));
        linkedHashSet.addAll(ArraysKt___ArraysKt.toList(iArrLIZJ2));
        return linkedHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            long r3 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJI
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            java.lang.String r7 = "widgetVersionKey"
            if (r0 != 0) goto L19
            com.bytedance.keva.Keva r0 = LIZ()
            long r0 = r0.getLong(r7, r1)
            com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJI = r0
        L19:
            long r4 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJI
            com.bytedance.ies.ugc.appcontext.AppContextManager r3 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            long r1 = r3.getVersionCode()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            java.lang.String r5 = "widgetUserKey"
            if (r0 != 0) goto Lb2
            java.lang.String r0 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJII
            java.lang.String r1 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L40
            com.bytedance.keva.Keva r0 = LIZ()
            java.lang.String r1 = r0.getString(r5, r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJII = r1
        L40:
            java.lang.String r1 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJII
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb2
            r6 = 0
        L55:
            long r1 = r3.getVersionCode()
            long r3 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJI
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L66
            com.bytedance.keva.Keva r0 = LIZ()
            r0.storeLong(r7, r1)
        L66:
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r0 = "getCurUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L86
            com.bytedance.keva.Keva r0 = LIZ()
            r0.storeString(r5, r1)
        L86:
            com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetPeriodSynchro r4 = new com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetPeriodSynchro
            r4.<init>()
            java.lang.String r3 = "widget_update_last_time_window"
            r2 = 0
            java.lang.String r1 = "setWidgetUpdateWindow update"
            java.lang.String r0 = "CloseFriendsWidgetPeriodSynchro"
            if (r6 == 0) goto Lb4
            X.C1119880f8h.LIZ(r0, r1, r2)
            kotlin.Lazy r0 = r4.LIZ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            long r0 = java.lang.System.currentTimeMillis()
            r2.storeLong(r3, r0)
            java.util.Set r0 = LIZIZ(r9)
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            LJII(r8, r9, r0)
            return
        Lb2:
            r6 = 1
            goto L55
        Lb4:
            X.C1119880f8h.LIZ(r0, r1, r2)
            kotlin.Lazy r0 = r4.LIZ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            long r0 = java.lang.System.currentTimeMillis()
            r2.storeLong(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            LJII(r8, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager.LJI(android.content.Context):void");
    }

    public static int[] LIZJ(Context context, boolean z) {
        try {
            if (z) {
                return new int[0];
            }
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey = AppWidgetKey.CLOSE_FRIEND_WIDGET;
            installStatusUtilLIZIZ.getClass();
            return InstallStatusUtil.LJ(context, appWidgetKey);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.w.clo14", "gwidids", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return new int[0];
        }
    }

    public static Intent LJ(Context context, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//aweme/closefriends/splash?gd_label=desktop_");
        AppWidgetKey appWidgetKey = AppWidgetKey.CLOSE_FRIEND_WIDGET;
        sb.append(appWidgetKey.getValue());
        sb.append('_');
        Function0<String> function0 = LJIIL;
        sb.append(function0.invoke());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
        smartRouteBuildRoute.withParam("clickWidgetCategoryKey", "small widget");
        if (z) {
            str = "feed";
        } else {
            str = "camera";
        }
        smartRouteBuildRoute.withParam("enter_type", str);
        smartRouteBuildRoute.withParam("launch_mode", "desktop_widget");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("desktop_");
        sb2.append(appWidgetKey.getValue());
        sb2.append('_');
        sb2.append(function0.invoke());
        smartRouteBuildRoute.withParam("gd_label", StringBuilderCache.release(sb2));
        smartRouteBuildRoute.withParam("is_from_widget", "true");
        smartRouteBuildRoute.withParam("enter_from", "widget");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("closeFriends_");
        sb3.append("small widget");
        smartRouteBuildRoute.withParam("enter_from_widget", StringBuilderCache.release(sb3));
        Intent intentAddFlags = smartRouteBuildRoute.buildIntent().setFlags(268435456).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static void LJIIIIZZ(Context context, List widgetIDs) {
        ?? list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIDs, "widgetIDs");
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager != null) {
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) CloseFriendsWidgetSmallProvider.class));
            if (appWidgetIds == null) {
                appWidgetIds = new int[0];
            }
            if (!widgetIDs.isEmpty()) {
                list = new ArrayList();
                for (Object obj : widgetIDs) {
                    if (ArraysKt___ArraysKt.contains(appWidgetIds, ((Number) obj).intValue())) {
                        list.add(obj);
                    }
                }
            } else {
                list = ArraysKt___ArraysKt.toList(appWidgetIds);
            }
            ?? r1 = StringBuilderCache.get();
            r1.append("EmptyWidgetViewFiller updateWidgetEmptyInternal [");
            r1.append(ArraysKt___ArraysKt.joinToString$default(appWidgetIds, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            r1.append("] ");
            r1.append(list);
            C1119880f8h.LIZIZ(StringBuilderCache.release(r1));
            if (!list.isEmpty()) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                RemoteViews remoteViews = new RemoteViews(appContextManager.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d0015);
                CloseFriendsWidgetManager closeFriendsWidgetManager = LIZ;
                Context applicationContext = appContextManager.getApplicationContext();
                closeFriendsWidgetManager.getClass();
                Intent intentLJ = LJ(applicationContext, false);
                remoteViews.setOnClickPendingIntent(R.id.a7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(appContextManager.getApplicationContext(), intentLJ.hashCode(), intentLJ, 201326592));
                C464620I3t.LJFF(CollectionsKt___CollectionsKt.toIntArray(list), remoteViews);
            }
        }
    }

    public static void LJII(CloseFriendsWidgetManager closeFriendsWidgetManager, final Context context, List list) {
        final String str = "CloseFriendsWidgetManager-refreshWidgetInternal";
        closeFriendsWidgetManager.getClass();
        if (!LIZLLL(context)) {
            C1119880f8h.LIZ("CloseFriendsWidgetManager-refreshWidgetInternal", "no widget installed", null);
            return;
        }
        if (LJ) {
            C1119880f8h.LIZ("CloseFriendsWidgetManager-refreshWidgetInternal", "refreshing", null);
            return;
        }
        LJ = true;
        C1119980f8r.LIZ.onWidgetRefreshEvent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start with ");
        sb.append((Object) null);
        sb.append(", forceUpdateToEmpty=[");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(']');
        C1119880f8h.LIZ("CloseFriendsWidgetManager-refreshWidgetInternal", StringBuilderCache.release(sb), null);
        final boolean z = !list.isEmpty();
        final C0LWM c0lwm = new C0LWM();
        c0lwm.a = null;
        c0lwm.c = LJIIIZ;
        LJIIIZ = null;
        BuildersKt__Builders_commonKt.launch$default(LIZIZ, c0lwm, null, new CloseFriendsWidgetManager$refreshWidgetInternal$job$1("CloseFriendsWidgetManager-refreshWidgetInternal", z, context, list, c0lwm, null), 2, null).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$refreshWidgetInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable cause;
                String str2;
                String str3;
                String str4;
                String str5;
                ICloseFriendsWidgetManagerService iCloseFriendsWidgetManagerServiceLIZIZ;
                String aid;
                Aweme aweme;
                String aid2;
                Aweme aweme2;
                String str6;
                String str7;
                Throwable th2 = th;
                if (th2 instanceof CancellationException) {
                    cause = th2.getCause();
                } else {
                    cause = th2;
                }
                String str8 = str;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invokeOnCompletion cause=");
                sb2.append(cause);
                C1119880f8h.LIZ(str8, StringBuilderCache.release(sb2), th2);
                if (cause instanceof UpdateWidgetToEmptyException) {
                    CloseFriendsWidgetManager closeFriendsWidgetManager2 = CloseFriendsWidgetManager.LIZ;
                    Context context2 = context;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    String message = cause.getMessage();
                    if (message == null) {
                        message = "UpdateWidgetToEmptyException";
                    }
                    new C1119970f8q(message);
                    closeFriendsWidgetManager2.getClass();
                    CloseFriendsWidgetManager.LJIIIIZZ(context2, listEmptyList);
                } else if (cause instanceof IgnoreUpdateWidgetException) {
                    String str9 = str;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("exception ");
                    sb3.append(cause.getMessage());
                    C1119880f8h.LIZ(str9, StringBuilderCache.release(sb3), th2);
                } else {
                    C0LWM c0lwm2 = c0lwm;
                    if (c0lwm2.b != null) {
                        C1119950f8o c1119950f8o = c0lwm2.a;
                        if (c1119950f8o != null) {
                            str2 = c1119950f8o.LIZ;
                        } else {
                            str2 = null;
                        }
                        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                            C1119950f8o c1119950f8o2 = c0lwm2.a;
                            if (c1119950f8o2 != null) {
                                str3 = c1119950f8o2.LIZIZ;
                            } else {
                                str3 = null;
                            }
                            if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                                String str10 = str;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("isEffective: ");
                                sb4.append(c0lwm);
                                C1119880f8h.LIZ(str10, StringBuilderCache.release(sb4), null);
                                CloseFriendsWidgetManager closeFriendsWidgetManager3 = CloseFriendsWidgetManager.LIZ;
                                Context context3 = context;
                                C0LWM c0lwm3 = c0lwm;
                                closeFriendsWidgetManager3.getClass();
                                Bitmap bitmap = c0lwm3.b;
                                if (bitmap != null) {
                                    int[] iArrLIZJ = CloseFriendsWidgetManager.LIZJ(context3, false);
                                    if (iArrLIZJ.length != 0) {
                                        C1119950f8o c1119950f8o3 = c0lwm3.a;
                                        if (c1119950f8o3 != null) {
                                            str4 = c1119950f8o3.LIZ;
                                            str5 = c1119950f8o3.LIZIZ;
                                        } else {
                                            str4 = null;
                                            str5 = null;
                                        }
                                        CloseFriendsWidgetManager.LIZLLL.getValue().getClass();
                                        Intrinsics.checkNotNullParameter(context3, "context");
                                        View viewInflate = LayoutInflater.from(context3).inflate(R.layout.__res_0x7f0d101d, (ViewGroup) null);
                                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsWidgetManagerService.class, false);
                                        if (serviceFromMap != null) {
                                            iCloseFriendsWidgetManagerServiceLIZIZ = (ICloseFriendsWidgetManagerService) serviceFromMap;
                                        } else {
                                            iCloseFriendsWidgetManagerServiceLIZIZ = CloseFriendsWidgetManagerDefaultServiceImpl.LIZIZ();
                                        }
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gcd);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                        iCloseFriendsWidgetManagerServiceLIZIZ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h8q);
                                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h8t);
                                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h8u);
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        textView.setText(str4);
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        textView2.setText(str5);
                                        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(C689430QuI.LIZ(155), 1073741824), View.MeasureSpec.makeMeasureSpec(C689430QuI.LIZ(155), 1073741824));
                                        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getWidth(), viewInflate.getHeight(), Bitmap.Config.ARGB_8888);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        RoundedBitmapDrawable roundedBitmapDrawable = new RoundedBitmapDrawable(context3.getResources(), bitmap);
                                        roundedBitmapDrawable.setRadius(C689430QuI.LIZ(22));
                                        imageView.setImageDrawable(new ScaleTypeDrawable(roundedBitmapDrawable, ScalingUtils.ScaleType.CENTER_CROP) { // from class: X.0f8p
                                            @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
                                            public final int getIntrinsicHeight() {
                                                return C689430QuI.LIZ(155);
                                            }

                                            @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
                                            public final int getIntrinsicWidth() {
                                                return C689430QuI.LIZ(155);
                                            }
                                        });
                                        viewInflate.draw(canvas);
                                        RemoteViews remoteViews = new RemoteViews(context3.getPackageName(), R.layout.__res_0x7f0d0017);
                                        if (Intrinsics.areEqual("small widget", "large widget")) {
                                            remoteViews.setViewVisibility(R.id.h8s, 0);
                                            C1119950f8o c1119950f8o4 = c0lwm3.a;
                                            if (c1119950f8o4 == null || (str6 = c1119950f8o4.LIZ) == null) {
                                                str6 = "";
                                            }
                                            remoteViews.setTextViewText(R.id.h8t, str6);
                                            C1119950f8o c1119950f8o5 = c0lwm3.a;
                                            if (c1119950f8o5 == null || (str7 = c1119950f8o5.LIZIZ) == null) {
                                                str7 = "";
                                            }
                                            remoteViews.setTextViewText(R.id.h8u, str7);
                                            remoteViews.setViewVisibility(R.id.h8p, 8);
                                            remoteViews.setViewVisibility(R.id.h8n, 8);
                                        } else {
                                            remoteViews.setViewVisibility(R.id.gcd, 8);
                                        }
                                        remoteViews.setImageViewBitmap(R.id.a6, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        Intent intentLJ = CloseFriendsWidgetManager.LJ(context3, MomentService.INSTANCE.LJFF());
                                        if (C8284035j.LIZ()) {
                                            C1119950f8o c1119950f8o6 = c0lwm3.a;
                                            if (c1119950f8o6 != null && (aweme2 = c1119950f8o6.LIZLLL) != null) {
                                                aid2 = aweme2.getAid();
                                            } else {
                                                aid2 = null;
                                            }
                                            intentLJ.putExtra("aweme_id", aid2);
                                        } else {
                                            intentLJ.putExtra("aweme_id", c0lwm3.c);
                                        }
                                        C1119950f8o c1119950f8o7 = c0lwm3.a;
                                        if (c1119950f8o7 != null && (aweme = c1119950f8o7.LIZLLL) != null) {
                                            aid = aweme.getAid();
                                        } else {
                                            aid = null;
                                        }
                                        intentLJ.putExtra("from_aweme_id", aid);
                                        remoteViews.setOnClickPendingIntent(R.id.a7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context3, intentLJ.hashCode(), intentLJ, 201326592));
                                        AppWidgetManager.getInstance(context3);
                                        C464620I3t.LJFF(iArrLIZJ, remoteViews);
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("updateWidgetWithAwemeInternal widgetCategory=");
                                        sb5.append("small widget");
                                        sb5.append(" refreshWidgetContext=");
                                        sb5.append(c0lwm3);
                                        sb5.append(",widgetIDs=");
                                        String string = Arrays.toString(iArrLIZJ);
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        sb5.append(string);
                                        C1119880f8h.LIZIZ(StringBuilderCache.release(sb5));
                                        C1119980f8r c1119980f8r = C1119980f8r.LIZ;
                                        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                                        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
                                        boolean zIsLogin = AccountProxyService.get().userService().isLogin();
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("is_teen_mode", zIsTeenModeON ? 1 : 0);
                                        eventMapBuilderNewBuilder.appendParam("is_guest_mode", zIsGuestMode ? 1 : 0);
                                        eventMapBuilderNewBuilder.appendParam("is_login", zIsLogin ? 1 : 0);
                                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                        c1119980f8r.onEvent("close_friends_widget_update_app_widget", mapBuilder);
                                    }
                                }
                            }
                        }
                    }
                }
                String str11 = str;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("end: consumeAbleForceToEmpty=");
                sb6.append(z);
                C1119880f8h.LIZ(str11, StringBuilderCache.release(sb6), null);
                CloseFriendsWidgetManager.LJ = false;
                return Unit.INSTANCE;
            }
        });
    }
}
