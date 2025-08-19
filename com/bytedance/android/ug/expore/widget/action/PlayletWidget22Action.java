package com.bytedance.android.ug.expore.widget.action;

import X.C1113510eyQ;
import X.C398180Fcb;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.action.PlayletWidget22Action;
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
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletWidget22Action extends BaseDesktopWidgetAction {
    public static Disposable g;
    public static Disposable h;
    public static boolean j;
    public static final C1113510eyQ k;
    public static final PlayletWidget22Action f = new PlayletWidget22Action();
    public static final Function0<String> i = AFLambdaS297S0000000_1.get$arr$(35);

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
        return k;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22;
    }

    public final boolean LJJIJL() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eyQ] */
    static {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0eyP
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22);
            }
        }, true);
        k = new C398180Fcb() { // from class: X.0eyQ
            {
                PlayletWidget22Action playletWidget22Action = PlayletWidget22Action.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                PlayletWidget22Action.f.getClass();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22);
                try {
                    String queryParameter = Uri.parse(bundle.getString("origin_schema")).getQueryParameter("playlet_widget_button_name");
                    if (queryParameter == null) {
                        queryParameter = "recommend";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("playlet_widget_type", "playlet_widget_22");
                    eventMapBuilderNewBuilder.appendParam("task_type", "other");
                    eventMapBuilderNewBuilder.appendParam("button_name", queryParameter);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_playlet_widget_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.action.PlayletWidget22Action", "com.bytedance.android.ug.expore.widget.action.PlayletWidget22Action$appWidgetStatusListener$1", "onClick", "(Landroid/content/Context;Landroid/os/Bundle;)V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.act1.PlayletWidget22Action$appWidgetStatusListener$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Observable observableSubscribeOn;
                Observable observableObserveOn;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                PlayletWidget22Action playletWidget22Action = PlayletWidget22Action.f;
                Disposable disposableSubscribe = null;
                if (playletWidget22Action.LJJIJL()) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d2851);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, playletWidget22Action.LJIILLIIL(-1, context, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22, PlayletWidget22Action.LJJIJLIJ(playletWidget22Action, null), "", "widget", PlayletWidget22Action.i.invoke(), null));
                    C464620I3t.LJFF(widgetIds, remoteViews);
                    return;
                }
                Disposable disposable = PlayletWidget22Action.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                PlayletWidget22Action.g = null;
                Observable observableLJIIJJI = PlayletTabService.LJJIJIIJI().LJIIJJI(1, 0, 0L, 0);
                if (observableLJIIJJI != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(context, widgetIds, 2), 8));
                }
                PlayletWidget22Action.g = disposableSubscribe;
            }
        };
    }

    public static String LJJIJLIJ(PlayletWidget22Action playletWidget22Action, Long l) throws JSONException {
        String strRelease;
        if (playletWidget22Action.LJJIJL()) {
            return "aweme://feed";
        }
        String value = AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_name", value);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (PlayletTabService.LJJIJIIJI().LJIJJLI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://land_tab?tabid=homepage_playlet_stream&from=micro_end&extra_params=");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://playlet_center?previous_page=micro_end&install_name=");
            sb2.append(value);
            strRelease = StringBuilderCache.release(sb2);
        }
        String string = Uri.parse(strRelease).buildUpon().appendQueryParameter("aid_list", String.valueOf(l)).appendQueryParameter("playlet_widget_button_name", "recommend").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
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
}
