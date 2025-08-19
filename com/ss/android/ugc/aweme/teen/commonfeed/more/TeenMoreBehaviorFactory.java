package com.ss.android.ugc.aweme.teen.commonfeed.more;

import X.C0XUE;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1308640k39;
import X.C1308860k3V;
import X.C1309020k3l;
import X.C1309730k4u;
import X.C1311940k8T;
import X.C1972707hK;
import X.C2271808oT;
import X.C2272208oX;
import X.C882420Ycn;
import X.C965540b7l;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.experiment.VideoReportSchemaReplace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.actionapi.TeenAwemeActionApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS7S0111000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class TeenMoreBehaviorFactory {
    public final TeenClickMoreFragment LIZ;
    public final C1309020k3l LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<C1309730k4u> LIZJ() {
        C1309730k4u c1309730k4u;
        float fFloatValue;
        int i;
        int i2;
        String string;
        int i3;
        int i4;
        ArrayList<String> arrayList = this.LIZIZ.LIZ;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            switch (next.hashCode()) {
                case -934521548:
                    if (!next.equals("report")) {
                        break;
                    } else {
                        String string2 = this.LIZ.getString(R.string.__res_0x7f118aa2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1309730k4u = new C1309730k4u(string2, "report", R.color.TextReverse2, R.drawable.__res_0x7f085de5, new ALambdaS912S0100000_28(this, 423));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 3059573:
                    if (!next.equals("copy") || !C1308640k39.LIZ()) {
                        break;
                    } else {
                        String string3 = this.LIZ.getString(R.string.__res_0x7f11889b);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        c1309730k4u = new C1309730k4u(string3, "copy", R.color.TextReverse2, R.drawable.__res_0x7f085dd7, new ALambdaS912S0100000_28(this, 421));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 93832333:
                    if (!next.equals("block")) {
                        break;
                    } else {
                        User user = this.LIZIZ.LIZJ;
                        if (user != null && !ModelExtKt.LJII(user)) {
                            String string4 = this.LIZ.getString(R.string.__res_0x7f118807);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            c1309730k4u = new C1309730k4u(string4, "block", R.color.TextReverse2, R.drawable.__res_0x7f085dd5, new ALambdaS912S0100000_28(this, 419));
                        } else {
                            String string5 = this.LIZ.getString(R.string.__res_0x7f118a67);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            c1309730k4u = new C1309730k4u(string5, "block", R.color.TextReverse2, R.drawable.__res_0x7f085deb, new ALambdaS912S0100000_28(this, 420));
                        }
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                    break;
                case 632182828:
                    if (!next.equals("speed_play")) {
                        break;
                    } else {
                        Float fLIZ = C2272208oX.LIZ(this.LIZ.getContext());
                        if (fLIZ != null) {
                            fFloatValue = fLIZ.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        boolean z = !ModelExtKt.LIZLLL(fFloatValue, 1.0f);
                        if (z) {
                            i = R.color.__res_0x7f060156;
                        } else {
                            i = R.color.TextReverse2;
                        }
                        if (z) {
                            i2 = R.drawable.__res_0x7f085de7;
                        } else {
                            i2 = R.drawable.__res_0x7f085de6;
                        }
                        c1309730k4u = new C1309730k4u(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188a0), "speed_play", i, i2, new ALambdaS888S0100000_4(this, 722));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 1661180868:
                    if (!next.equals("auto_play")) {
                        break;
                    } else {
                        boolean zAreEqual = Intrinsics.areEqual(C1308860k3V.LIZ.getValue(), Boolean.TRUE);
                        if (zAreEqual) {
                            string = this.LIZ.getString(R.string.__res_0x7f118899);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            i3 = R.drawable.__res_0x7f085dd9;
                            i4 = R.string.__res_0x7f11889c;
                        } else {
                            string = this.LIZ.getString(R.string.__res_0x7f11889d);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            i3 = R.drawable.__res_0x7f085ddd;
                            i4 = R.string.__res_0x7f11889e;
                        }
                        c1309730k4u = new C1309730k4u(string, "auto_play", R.color.TextReverse2, i3, new ALambdaS7S0111000_28(zAreEqual, this, i4, 1));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 1671642405:
                    if (!next.equals("dislike")) {
                        break;
                    } else {
                        String string6 = this.LIZ.getString(R.string.__res_0x7f118a73);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        c1309730k4u = new C1309730k4u(string6, "dislike", R.color.TextReverse2, R.drawable.__res_0x7f085dda, new ALambdaS912S0100000_28(this, 422));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
            }
        }
        return arrayList2;
    }

    public static void LJ(int i) {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(i)).show();
    }

    public final void LIZ(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        TeenAwemeActionApi.RetrofitApi retrofitApi = TeenAwemeActionApi.LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        TeenAwemeActionApi.LIZ.disLikeAweme(aid, new HashMap()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, aweme, 89), 108), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(596), 108));
        LIZLLL("teen_dislike");
    }

    public final void LIZIZ(Aweme aweme) {
        String str;
        String str2;
        HashMap<String, String> extraMob;
        if (aweme == null) {
            return;
        }
        C1309020k3l c1309020k3l = this.LIZIZ;
        TeenBaseFeedPanel.r = c1309020k3l.LIZLLL;
        TeenBaseFeedPanel.s = c1309020k3l.LJII;
        MobParams mobParams = c1309020k3l.LJFF;
        if (mobParams == null || (extraMob = mobParams.getExtraMob()) == null || (str = extraMob.get("is_fullscreen")) == null) {
            str = ProfileManager.VERSION;
        }
        TeenBaseFeedPanel.f12909t = str;
        FragmentActivity activity = this.LIZ.getActivity();
        String authorUid = aweme.getAuthorUid();
        C1309020k3l c1309020k3l2 = this.LIZIZ;
        String enterFrom = c1309020k3l2.LIZLLL;
        String enterMethod = c1309020k3l2.LJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (activity != null) {
            if (!NetworkUtils.isNetworkAvailable(activity)) {
                DmtToast.makeNeutralToast(UiExtKt.LJI(), R.string.__res_0x7f11891f).show();
            } else {
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                if (!c1305620jyH.hasLogin()) {
                    c1305620jyH.showLogin(activity, enterFrom, "report", null, null);
                } else {
                    String strLIZ = C1311940k8T.LIZ(aweme);
                    if (VideoReportSchemaReplace.LIZ() && ((strLIZ.equals("images") || strLIZ.equals(UGCMonitor.TYPE_VIDEO)) && (enterMethod.equals("long_press") || enterMethod.equals("click_share_button")))) {
                        if (enterMethod.equals("long_press")) {
                            str2 = "longpress";
                        } else {
                            str2 = "share";
                        }
                        Uri.Builder builderBuildUpon = Uri.parse("sslocal://annie_redirect?entry=works_report").buildUpon();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("object_id=");
                        sb.append(aweme.getAid());
                        sb.append("&owner_id=");
                        sb.append(authorUid);
                        sb.append("&report_type=");
                        sb.append(strLIZ);
                        sb.append("&report_is_teen=1&event_params=");
                        sb.append(FormatExtensionKtKt.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", str2))));
                        sb.append('}');
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, builderBuildUpon.appendQueryParameter("url_query", StringBuilderCache.release(sb)).build().toString());
                        smartRouteBuildRoute.withParam("show_load_dialog", false);
                        smartRouteBuildRoute.withParam("hide_nav_bar", true);
                        String string = activity.getResources().getString(R.color.reverse_bgContainer);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        smartRouteBuildRoute.withParam("status_bar_color", StringsKt__StringsJVMKt.replace$default(string, "#", "", false, 4, (Object) null));
                        smartRouteBuildRoute.open();
                    } else {
                        String strLIZ2 = C965540b7l.LIZ().LIZ();
                        if (strLIZ2 == null) {
                            strLIZ2 = "https://api.amemv.com/falcon/douyin_falcon/report/";
                        }
                        Uri uri = Uri.parse(strLIZ2);
                        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).appendQueryParameter("object_id", aweme.getAid());
                        if (authorUid == null) {
                            authorUid = "";
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("owner_id", authorUid).appendQueryParameter("report_type", C1311940k8T.LIZ(aweme)).appendQueryParameter("report_is_teen", ProfileManager.VERSION);
                        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, "//webview");
                        smartRouteBuildRoute2.withParam(builderAppendQueryParameter2.build());
                        smartRouteBuildRoute2.withParam("show_load_dialog", false);
                        smartRouteBuildRoute2.withParam("hide_nav_bar", true);
                        String string2 = activity.getResources().getString(R.color.reverse_bgContainer);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        smartRouteBuildRoute2.withParam("status_bar_color", StringsKt__StringsJVMKt.replace$default(string2, "#", "", false, 4, (Object) null));
                        smartRouteBuildRoute2.open();
                    }
                }
            }
        }
        LIZLLL("teen_report");
    }

    public final void LIZLLL(String str) {
        String str2;
        String requestId;
        String requestId2;
        String authorUid;
        String aid;
        String hotId;
        String title;
        HashMap<? extends String, ? extends String> extraMob;
        Object objValueOf;
        String str3;
        HashMap<String, String> mobParams;
        TeenHotSpot teenHotSpot;
        TeenHotSpot teenHotSpot2;
        HashMap<String, String> extraMob2;
        MobParams mobParams2 = this.LIZIZ.LJFF;
        if (mobParams2 == null || (extraMob2 = mobParams2.getExtraMob()) == null || (str2 = extraMob2.get("is_fullscreen")) == null) {
            str2 = ProfileManager.VERSION;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.LIZIZ.LIZIZ;
        HashMap<? extends String, ? extends String> extraMob3 = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme2 = this.LIZIZ.LIZIZ;
        if (aweme2 != null) {
            requestId2 = aweme2.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ.LIZLLL);
        Aweme aweme3 = this.LIZIZ.LIZIZ;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme4 = this.LIZIZ.LIZIZ;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme5 = this.LIZIZ.LIZIZ;
        if (aweme5 != null && (teenHotSpot2 = aweme5.teenHotSpot) != null) {
            hotId = teenHotSpot2.getHotId();
        } else {
            hotId = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
        Aweme aweme6 = this.LIZIZ.LIZIZ;
        if (aweme6 != null && (teenHotSpot = aweme6.teenHotSpot) != null) {
            title = teenHotSpot.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_name", title);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", str2);
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.LIZLLL.getValue()) ? 1 : 0);
        MobParams mobParams3 = this.LIZIZ.LJFF;
        if (mobParams3 != null) {
            extraMob = mobParams3.getExtraMob();
        } else {
            extraMob = null;
        }
        eventMapBuilderNewBuilder.appendParam(extraMob);
        Aweme aweme7 = this.LIZIZ.LIZIZ;
        if (aweme7 != null) {
            objValueOf = Integer.valueOf(aweme7.getAwemeType());
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        Aweme aweme8 = this.LIZIZ.LIZIZ;
        if (aweme8 != null && (mobParams = aweme8.getMobParams()) != null) {
            str3 = mobParams.get("inner_rank");
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("inner_rank", str3);
        if (Intrinsics.areEqual(str, "teen_dislike")) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            eventMapBuilderNewBuilder.appendParam("enter_method", this.LIZIZ.LJ);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent(str, mapBuilder);
            return;
        }
        if (!Intrinsics.areEqual(str, "teen_report")) {
            return;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1298460jmj c1298460jmj2 = C1298460jmj.LIZ;
        MobParams mobParams4 = this.LIZIZ.LJFF;
        if (mobParams4 != null) {
            extraMob3 = mobParams4.getExtraMob();
        }
        eventMapBuilderNewBuilder.appendParam(extraMob3);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LIZIZ.LJ);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        c1298460jmj2.onEvent(str, mapBuilder2);
    }

    public TeenMoreBehaviorFactory(TeenClickMoreFragment fragment, C1309020k3l data) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = fragment;
        this.LIZIZ = data;
        this.LIZJ = C0XUE.LIZJ(C2271808oT.class, new ALambdaS859S0100000_28(this, 734));
        this.LIZLLL = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 733));
    }
}
