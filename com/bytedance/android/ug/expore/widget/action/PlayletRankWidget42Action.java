package com.bytedance.android.ug.expore.widget.action;

import X.C0M4O;
import X.C1113540eyT;
import X.C1113550eyU;
import X.C2226908hE;
import X.C398180Fcb;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetStyle;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopListResponse;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopSeries;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS4S0501000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletRankWidget42Action extends BaseDesktopWidgetAction {
    public static Disposable g;
    public static Disposable h;
    public static PlayletDesktopListResponse i;
    public static boolean j;
    public static boolean q;
    public static final C1113540eyT r;
    public static final PlayletRankWidget42Action f = new PlayletRankWidget42Action();
    public static int k = 1;
    public static final List<Integer> l = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3l), Integer.valueOf(R.id.c3q), Integer.valueOf(R.id.c3v), Integer.valueOf(R.id.c30)});

    /* renamed from: m, reason: collision with root package name */
    public static final List<Integer> f7304m = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3j), Integer.valueOf(R.id.c3o), Integer.valueOf(R.id.c3t), Integer.valueOf(R.id.c3y)});
    public static final List<Integer> n = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3n), Integer.valueOf(R.id.c3s), Integer.valueOf(R.id.c3x), Integer.valueOf(R.id.c32)});
    public static final List<Integer> o = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.c3m), Integer.valueOf(R.id.c3r), Integer.valueOf(R.id.c3w), Integer.valueOf(R.id.c31)});
    public static final Function0<String> p = AFLambdaS297S0000000_1.get$arr$(34);

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return r;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42;
    }

    public final boolean LJJIJL() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJJIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [X.0eyT] */
    static {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0eyV
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42);
            }
        }, true);
        DesktopAppServiceImpl.LJIIZILJ().LJI("playlet_desktop_business", C1113550eyU.a);
        r = new C398180Fcb() { // from class: X.0eyT
            {
                PlayletRankWidget42Action playletRankWidget42Action = PlayletRankWidget42Action.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                PlayletRankWidget42Action.f.getClass();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42);
                try {
                    String queryParameter = Uri.parse(bundle.getString("origin_schema")).getQueryParameter("playlet_widget_button_name");
                    if (queryParameter == null) {
                        queryParameter = "recommend";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("playlet_widget_type", "playlet_widget_42");
                    eventMapBuilderNewBuilder.appendParam("task_type", "other");
                    eventMapBuilderNewBuilder.appendParam("button_name", queryParameter);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_playlet_widget_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action", "com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action$appWidgetStatusListener$1", "onClick", "(Landroid/content/Context;Landroid/os/Bundle;)V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.act1.PlayletRankWidget42Action$appWidgetStatusListener$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                int i2;
                Observable observableSubscribeOn;
                Observable observableObserveOn;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                PlayletRankWidget42Action playletRankWidget42Action = PlayletRankWidget42Action.f;
                Disposable disposableSubscribe = null;
                if (playletRankWidget42Action.LJJIJL()) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d2859);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, playletRankWidget42Action.LJIILLIIL(-1, context, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42, playletRankWidget42Action.LJJIL("recommend", null, false), "", "widget", PlayletRankWidget42Action.p.invoke(), null));
                    C464620I3t.LJFF(widgetIds, remoteViews);
                    return;
                }
                Disposable disposable = PlayletRankWidget42Action.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                PlayletRankWidget42Action.g = null;
                Disposable disposable2 = PlayletRankWidget42Action.h;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                PlayletRankWidget42Action.h = null;
                PlayletDesktopListResponse playletDesktopListResponse = PlayletRankWidget42Action.i;
                if (playletDesktopListResponse != null) {
                    observableObserveOn = Observable.just(playletDesktopListResponse);
                } else {
                    IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
                    Lazy lazy = PlayletAppWidgetStyle.LIZ;
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        i2 = 5;
                    } else {
                        i2 = 4;
                    }
                    Observable observableLJIIJJI = iPlayletTabServiceLJJIJIIJI.LJIIJJI(i2, PlayletRankWidget42Action.k, 0L, ((Boolean) lazy.getValue()).booleanValue() ? 1 : 0);
                    if (observableLJIIJJI != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null) {
                        observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
                    }
                    PlayletRankWidget42Action.h = disposableSubscribe;
                }
                if (observableObserveOn != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(context, widgetIds, 1), 7), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(97), 7));
                }
                PlayletRankWidget42Action.h = disposableSubscribe;
            }
        };
    }

    public static boolean LJJJ(List list) {
        if (list != null) {
            for (Object obj : list) {
                if (((PlayletDesktopSeries) obj).isNativeHistoryRecord()) {
                    if (obj != null && ((Boolean) PlayletAppWidgetStyle.LIZ.getValue()).booleanValue()) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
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

    public final String LJJIL(String str, Long l2, boolean z) throws JSONException {
        String strRelease;
        if (LJJIJL()) {
            return "aweme://feed";
        }
        String value = AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42.getValue();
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
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://playlet_center?previous_page=micro_end&install_name=");
            sb2.append(value);
            sb2.append("&with_sky_view_open=");
            sb2.append(z ? 1 : 0);
            strRelease = StringBuilderCache.release(sb2);
        }
        String string = Uri.parse(strRelease).buildUpon().appendQueryParameter("aid_list", String.valueOf(l2)).appendQueryParameter("playlet_widget_button_name", str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJJIJLIJ(Context context, int[] iArr, RemoteViews remoteViews, int i2, PlayletDesktopSeries playletDesktopSeries, SeriesStructV2 seriesStructV2, Bitmap bitmap) {
        String uri;
        UrlModel urlModel = seriesStructV2.coverUrl;
        List<String> urlList = null;
        if (urlModel != null) {
            uri = urlModel.getUri();
        } else {
            uri = null;
        }
        UrlModel urlModel2 = seriesStructV2.coverUrl;
        if (urlModel2 != null) {
            urlList = urlModel2.getUrlList();
        }
        C0M4O.LIZIZ(FunctoolsKt.LIZJ(72), FunctoolsKt.LIZJ(98), FunctoolsKt.LIZJ(10), context, Bitmap.Config.RGB_565, bitmap, null, new C2226908hE(uri, urlList), null).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS4S0501000_25(remoteViews, i2, seriesStructV2, context, playletDesktopSeries, iArr, 1), 7), new AConsumerS112S0100000_25((Function1) new ALambdaS34S0001000_19(i2, 1), 7));
    }
}
