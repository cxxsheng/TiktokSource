package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.AbstractC1309630k4k;
import X.AbstractC1311060k73;
import X.C1298460jmj;
import X.C1309370k4K;
import X.C2203208dP;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class WikiViewProvider extends AbstractC1311060k73 {
    public Triple<String, String, String> LIZLLL;

    @Override // X.AbstractC1311060k73
    public final void LJ() {
    }

    @Override // X.AbstractC1311060k73
    public final void LJI() {
        LJIIIIZZ("teen_encyclopedia_entrance_show");
    }

    @Override // X.AbstractC1311060k73
    public final void LIZJ() {
        super.LIZJ();
        View view = this.LIZIZ;
        if (view != null) {
            C2203208dP.LIZ(view, C2203208dP.LIZJ(AFLambdaS386S0000000_28.get$arr$(162)));
        }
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
                triple = new Triple<>(uri.getQueryParameter("point_id"), uri.getQueryParameter("wiki_id"), uri.getQueryParameter("is_new_wiki"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.wik", "pawiki", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            triple = null;
        }
        this.LIZLLL = triple;
        return super.LIZ();
    }

    @Override // X.AbstractC1311060k73
    public final boolean LJII() {
        String first;
        Triple<String, String, String> triple = this.LIZLLL;
        String second = null;
        if (triple != null) {
            first = triple.getFirst();
        } else {
            first = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(first)) {
            Triple<String, String, String> triple2 = this.LIZLLL;
            if (triple2 != null) {
                second = triple2.getSecond();
            }
            if (StringUtilsKt.isNonNullOrEmpty(second)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1311060k73
    public final void LIZLLL() {
        TeenBottomBar teenBottomBar;
        String schema;
        String str;
        LJIIIIZZ("teen_encyclopedia_entrance_click");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11891f).show();
            return;
        }
        Aweme aweme = this.LIZ.d;
        if (aweme != null && (teenBottomBar = aweme.teenBottomBar) != null && (schema = teenBottomBar.getSchema()) != null) {
            Object tag = this.LIZ.c.getTag(R.id.z7c);
            if (!(tag instanceof String) || (str = (String) tag) == null) {
                str = "encyclopedia_in_video_detail";
            }
            Uri uriBuild = Uri.parse(schema).buildUpon().appendQueryParameter("enter_from", this.LIZ.f).appendQueryParameter("show_type", str).build();
            if (uriBuild != null) {
                BulletSdk.INSTANCE.open(this.LIZ.b, uriBuild, null, "default_bid");
            }
        }
    }

    @Override // X.AbstractC1311060k73
    public final void LJFF(boolean z) {
        if (z) {
            LJIIIIZZ("teen_encyclopedia_entrance_show");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WikiViewProvider(AbstractC1309630k4k widgetView) {
        super(widgetView);
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
    }

    public final void LJIIIIZZ(String str) {
        Object objClone;
        HashMap<? extends String, ? extends String> map;
        String str2;
        String first;
        String second;
        String description;
        String third;
        String aid;
        String strLIZ;
        TeenBottomBar teenBottomBar;
        HashMap<String, String> extraMob;
        if (this.LIZLLL == null) {
            return;
        }
        MobParams mobParams = this.LIZ.g;
        String authorUid = null;
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            objClone = extraMob.clone();
        } else {
            objClone = null;
        }
        if (objClone instanceof HashMap) {
            map = (HashMap) objClone;
        } else {
            map = null;
        }
        int i = 1;
        if (map != null && map.containsKey("just_watched_video_show")) {
            map.remove("just_watched_video_show");
        }
        Object tag = this.LIZ.c.getTag(R.id.z7c);
        if (!(tag instanceof String) || (str2 = (String) tag) == null) {
            str2 = "encyclopedia_in_video_detail";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.f);
        Triple<String, String, String> triple = this.LIZLLL;
        if (triple != null) {
            first = triple.getFirst();
        } else {
            first = null;
        }
        eventMapBuilderNewBuilder.appendParam("knowledge_keyword_id", first);
        Triple<String, String, String> triple2 = this.LIZLLL;
        if (triple2 != null) {
            second = triple2.getSecond();
        } else {
            second = null;
        }
        eventMapBuilderNewBuilder.appendParam("pedia_id", second);
        Aweme aweme = this.LIZ.d;
        if (aweme != null && (teenBottomBar = aweme.teenBottomBar) != null) {
            description = teenBottomBar.getDescription();
        } else {
            description = null;
        }
        eventMapBuilderNewBuilder.appendParam("knowledge_keyword_title", description);
        Triple<String, String, String> triple3 = this.LIZLLL;
        if (triple3 != null) {
            third = triple3.getThird();
        } else {
            third = null;
        }
        if (Intrinsics.areEqual("true", third)) {
            i = 2;
        }
        eventMapBuilderNewBuilder.appendParam("encyclopedia_type", i);
        Aweme aweme2 = this.LIZ.d;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = this.LIZ.d;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("show_type", str2);
        Aweme aweme4 = this.LIZ.d;
        if (aweme4 != null && (strLIZ = C1309370k4K.LIZ(aweme4, "search_attach_info")) != null) {
            eventMapBuilderNewBuilder.appendParam("search_attach_info", strLIZ);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent(str, mapBuilder);
    }
}
