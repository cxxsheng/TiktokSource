package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.AbstractC1309630k4k;
import X.AbstractC1311060k73;
import X.C1298460jmj;
import X.C1309370k4K;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C2203208dP;
import X.InterfaceC1309030k3m;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AlbumEntranceViewProvider extends AbstractC1311060k73 {
    public Triple<String, String, String> LIZLLL;

    @Override // X.AbstractC1311060k73
    public final void LJ() {
    }

    @Override // X.AbstractC1311060k73
    public final void LJI() {
        LJIIIIZZ("teen_album_show");
    }

    @Override // X.AbstractC1311060k73
    public final void LIZJ() {
        super.LIZJ();
        View view = this.LIZIZ;
        if (view != null) {
            C2203208dP.LIZ(view, C2203208dP.LIZJ(AFLambdaS386S0000000_28.get$arr$(161)));
        }
    }

    @Override // X.AbstractC1311060k73
    public final boolean LJII() {
        String first;
        Triple<String, String, String> triple = this.LIZLLL;
        if (triple != null) {
            first = triple.getFirst();
        } else {
            first = null;
        }
        return StringUtilsKt.isNonNullOrEmpty(first);
    }

    @Override // X.AbstractC1311060k73
    public final boolean LIZ() {
        Triple<String, String, String> triple;
        TeenBottomBar teenBottomBar;
        String schema;
        Aweme aweme = this.LIZ.d;
        if (aweme != null && (teenBottomBar = aweme.teenBottomBar) != null && (schema = teenBottomBar.getSchema()) != null) {
            try {
                Uri uri = Uri.parse(schema);
                triple = new Triple<>(uri.getQueryParameter("album_id"), uri.getQueryParameter(MiPushMessage.KEY_TITLE), uri.getQueryParameter("source"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.alb6", "paalbi", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            triple = null;
        }
        this.LIZLLL = triple;
        return super.LIZ();
    }

    @Override // X.AbstractC1311060k73
    public final void LIZLLL() {
        long curPosition;
        String str;
        String schema;
        TeenBottomBar teenBottomBar;
        HashMap<String, String> extraMob;
        LJIIIIZZ("teen_album_click");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
            return;
        }
        InterfaceC1309030k3m interfaceC1309030k3m = this.LIZ.h;
        if (interfaceC1309030k3m != null) {
            curPosition = interfaceC1309030k3m.getCurPosition();
        } else {
            curPosition = 0;
        }
        MobParams mobParams = this.LIZ.g;
        if (mobParams == null || (extraMob = mobParams.getExtraMob()) == null || (str = extraMob.get("enter_position")) == null) {
            str = "";
        }
        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
        c1311270k7OLJFF.LIZIZ = "Feed";
        c1311270k7OLJFF.LIZJ = "Album";
        c1311270k7OLJFF.LJIIJJI = 0;
        AbstractC1309630k4k abstractC1309630k4k = this.LIZ;
        Context context = abstractC1309630k4k.b;
        Aweme aweme = abstractC1309630k4k.d;
        if (aweme != null && (teenBottomBar = aweme.teenBottomBar) != null) {
            schema = teenBottomBar.getSchema();
        } else {
            schema = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
        smartRouteBuildRoute.withParam("enter_from", this.LIZ.f);
        smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
        smartRouteBuildRoute.withParam("entrance_progress", curPosition / 1000);
        smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", this.LIZ.f), TuplesKt.to("enter_position", str), TuplesKt.to("enter_method", "click_entrance_in_video_detail")));
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractC1311060k73
    public final void LJFF(boolean z) {
        if (z) {
            LJIIIIZZ("teen_album_show");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumEntranceViewProvider(AbstractC1309630k4k widgetView) {
        super(widgetView);
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
    }

    public final void LJIIIIZZ(String str) {
        String str2;
        HashMap<String, String> extraMob;
        String first;
        String second;
        String str3;
        String strLIZ;
        HashMap<String, String> mobParams;
        String str4;
        Object tag = this.LIZ.c.getTag(R.id.z7b);
        String third = null;
        if (!(tag instanceof String) || (str2 = (String) tag) == null) {
            str2 = "album_in_video_detail";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MobParams mobParams2 = this.LIZ.g;
        if (mobParams2 != null) {
            extraMob = mobParams2.getExtraMob();
        } else {
            extraMob = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMob);
        eventMapBuilderNewBuilder.appendParam("event_page", this.LIZ.f);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f);
        Triple<String, String, String> triple = this.LIZLLL;
        if (triple != null) {
            first = triple.getFirst();
        } else {
            first = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", first);
        Triple<String, String, String> triple2 = this.LIZLLL;
        if (triple2 != null) {
            second = triple2.getSecond();
        } else {
            second = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_title", second);
        Triple<String, String, String> triple3 = this.LIZLLL;
        if (triple3 != null) {
            third = triple3.getThird();
        }
        if (Intrinsics.areEqual("2", third)) {
            str3 = "xigua";
        } else {
            str3 = "aweme";
        }
        eventMapBuilderNewBuilder.appendParam("source", str3);
        eventMapBuilderNewBuilder.appendParam("show_type", str2);
        Aweme aweme = this.LIZ.d;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && (str4 = mobParams.get("enter_method")) != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        }
        Aweme aweme2 = this.LIZ.d;
        if (aweme2 != null && (strLIZ = C1309370k4K.LIZ(aweme2, "search_attach_info")) != null) {
            eventMapBuilderNewBuilder.appendParam("search_attach_info", strLIZ);
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent(str, mapBuilder);
    }
}
