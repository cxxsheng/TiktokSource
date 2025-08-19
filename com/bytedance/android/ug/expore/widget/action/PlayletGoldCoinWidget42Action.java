package com.bytedance.android.ug.expore.widget.action;

import X.C1113520eyR;
import X.C1113550eyU;
import X.C398180Fcb;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopUgTaskInfo;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletGoldCoinWidget42Action extends BaseDesktopWidgetAction {
    public static Disposable g;
    public static boolean h;
    public static long j;
    public static boolean p;
    public static final C1113520eyR q;
    public static final PlayletGoldCoinWidget42Action f = new PlayletGoldCoinWidget42Action();
    public static int i = 1;
    public static final List<Integer> k = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3l), Integer.valueOf(R.id.c3q)});
    public static final List<Integer> l = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3j), Integer.valueOf(R.id.c3o)});

    /* renamed from: m, reason: collision with root package name */
    public static final List<Integer> f7303m = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3n), Integer.valueOf(R.id.c3s)});
    public static final List<Integer> n = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3m), Integer.valueOf(R.id.c3r)});
    public static final Function0<String> o = AFLambdaS297S0000000_1.get$arr$(33);

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return 86400000L;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return q;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42;
    }

    public final boolean LJJIJL() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0eyR] */
    static {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0eyS
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42);
            }
        }, true);
        DesktopAppServiceImpl.LJIIZILJ().LJI("playlet_desktop_business", C1113550eyU.a);
        q = new C398180Fcb() { // from class: X.0eyR
            {
                PlayletGoldCoinWidget42Action playletGoldCoinWidget42Action = PlayletGoldCoinWidget42Action.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                String str;
                Intrinsics.checkNotNullParameter(context, "context");
                PlayletGoldCoinWidget42Action.f.getClass();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42);
                try {
                    Uri uri = Uri.parse(bundle.getString("origin_schema"));
                    String queryParameter = uri.getQueryParameter("playlet_widget_button_name");
                    if (queryParameter == null) {
                        queryParameter = "recommend";
                    }
                    String queryParameter2 = uri.getQueryParameter("need_request_ug_task");
                    String str2 = "0";
                    if (queryParameter2 == null) {
                        queryParameter2 = "0";
                    }
                    String queryParameter3 = uri.getQueryParameter("ug_task_id");
                    if (queryParameter3 != null) {
                        str2 = queryParameter3;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("playlet_widget_type", "playlet_widget_42");
                    if (TextUtils.equals(queryParameter2, ProfileManager.VERSION)) {
                        str = "icon_task";
                    } else {
                        str = "other";
                    }
                    eventMapBuilderNewBuilder.appendParam("task_type", str);
                    eventMapBuilderNewBuilder.appendParam("task_id", str2);
                    eventMapBuilderNewBuilder.appendParam("button_name", queryParameter);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_playlet_widget_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action", "com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action$appWidgetStatusListener$1", "onClick", "(Landroid/content/Context;Landroid/os/Bundle;)V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.act1.PlayletGoldCoinWidget42Action$appWidgetStatusListener$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i2, bundle);
                PlayletGoldCoinWidget42Action.j = 0L;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Observable observableSubscribeOn;
                Observable observableObserveOn;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                PlayletGoldCoinWidget42Action playletGoldCoinWidget42Action = PlayletGoldCoinWidget42Action.f;
                Disposable disposableSubscribe = null;
                if (playletGoldCoinWidget42Action.LJJIJL()) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d2855);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, playletGoldCoinWidget42Action.LJIILLIIL(-1, context, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42, playletGoldCoinWidget42Action.LJJIJLIJ(null, false, null, "recommend"), "", "widget", PlayletGoldCoinWidget42Action.o.invoke(), null));
                    C464620I3t.LJFF(widgetIds, remoteViews);
                    return;
                }
                Disposable disposable = PlayletGoldCoinWidget42Action.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                PlayletGoldCoinWidget42Action.g = null;
                if (PlayletGoldCoinWidget42Action.j <= 0) {
                    PlayletGoldCoinWidget42Action.j = System.currentTimeMillis() / 1000;
                }
                Observable observableLJIIJJI = PlayletTabService.LJJIJIIJI().LJIIJJI(2, PlayletGoldCoinWidget42Action.i, PlayletGoldCoinWidget42Action.j, 0);
                if (observableLJIIJJI != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(context, widgetIds, 0), 6), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(96), 6));
                }
                PlayletGoldCoinWidget42Action.g = disposableSubscribe;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                super.LJIIIIZZ(i2, context, bundle, addWidgetType);
                PlayletGoldCoinWidget42Action playletGoldCoinWidget42Action = PlayletGoldCoinWidget42Action.f;
                PlayletGoldCoinWidget42Action.j = System.currentTimeMillis() / 1000;
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        int i3;
        String string;
        Bundle bundle2 = new Bundle();
        String str = "";
        if (bundle != null && (string = bundle.getString("show_from", "")) != null) {
            str = string;
        }
        bundle2.putString("shor_from", str);
        if (bundle != null) {
            i3 = bundle.getInt("enter_from");
        } else {
            i3 = 0;
        }
        bundle2.putInt("enter_from", i3);
        return bundle2;
    }

    public final String LJJIJLIJ(Long l2, boolean z, PlayletDesktopUgTaskInfo playletDesktopUgTaskInfo, String str) throws JSONException {
        String strRelease;
        int i2;
        String taskId;
        if (LJJIJL()) {
            return "aweme://feed";
        }
        String value = AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_name", value);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (PlayletTabService.LJJIJIIJI().LJIJJLI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://land_tab?tabid=homepage_playlet_stream&from=micro_end&extra_params=");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append("&with_sky_view_open=");
            sb.append(z ? 1 : 0);
            sb.append("&need_request_ug_task=");
            if (playletDesktopUgTaskInfo != null && ((Intrinsics.areEqual(playletDesktopUgTaskInfo.getTaskId(), "600869") || Intrinsics.areEqual(playletDesktopUgTaskInfo.getTaskId(), "600870")) && playletDesktopUgTaskInfo.getTaskStatus() < 3)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            sb.append(i2);
            sb.append("&ug_task_id=");
            if (playletDesktopUgTaskInfo == null || (taskId = playletDesktopUgTaskInfo.getTaskId()) == null) {
                taskId = "";
            }
            sb.append(taskId);
            sb.append("&playlet_widget_button_name=");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://playlet_center?previous_page=micro_end&install_name=");
            sb2.append(value);
            sb2.append("&with_sky_view_open=");
            sb2.append(z ? 1 : 0);
            sb2.append("&playlet_widget_button_name=");
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        String string = Uri.parse(strRelease).buildUpon().appendQueryParameter("aid_list", String.valueOf(l2)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
