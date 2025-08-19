package com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2;

import X.C0VSS;
import X.C0XNL;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1308410k2m;
import X.C1308570k32;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1972707hK;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.actionapi.TeenAwemeActionApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LikeClickHandler implements View.OnClickListener {
    public final Aweme a;
    public final int b;
    public final Function3<String, Boolean, Long, Unit> c;
    public final String d;
    public Disposable e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, LikeClickHandler.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(boolean z) {
        long j;
        boolean zLJIIIIZZ = ModelExtKt.LJIIIIZZ(this.a);
        long jDiggCount = ModelExtKt.diggCount(this.a);
        String str = "";
        if (z) {
            Function3<String, Boolean, Long, Unit> function3 = this.c;
            String aid = this.a.getAid();
            if (aid != null) {
                str = aid;
            }
            function3.invoke(str, Boolean.valueOf(zLJIIIIZZ), Long.valueOf(jDiggCount));
            return;
        }
        boolean z2 = !zLJIIIIZZ;
        if (z2) {
            j = jDiggCount + 1;
        } else {
            j = jDiggCount - 1;
        }
        Function3<String, Boolean, Long, Unit> function32 = this.c;
        String aid2 = this.a.getAid();
        if (aid2 != null) {
            str = aid2;
        }
        function32.invoke(str, Boolean.valueOf(z2), Long.valueOf(j));
    }

    public final void LIZJ(int i) {
        String str;
        String hotId;
        String title;
        int minorSubscribeStatus;
        int i2;
        Disposable disposable;
        String str2;
        String hotId2;
        String title2;
        int minorSubscribeStatus2;
        if (i == 1) {
            Aweme aweme = this.a;
            int i3 = this.b;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_homepage_square");
            eventMapBuilderNewBuilder.appendParam("is_teen_mode", Boolean.FALSE);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("square_content_type", C1308410k2m.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("show_order", i3 + 1);
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str2 = mobParams.get("req_cnt");
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("req_cnt", str2);
            eventMapBuilderNewBuilder.appendParam("to_user_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(aweme.getRequestId()));
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId2 = teenHotSpot.getHotId();
            } else {
                hotId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId2);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title2 = teenHotSpot2.getTitle();
            } else {
                title2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_topic_name", title2);
            User author = aweme.getAuthor();
            if (author != null) {
                minorSubscribeStatus2 = author.getMinorSubscribeStatus();
            } else {
                minorSubscribeStatus2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus2));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("like", mapBuilder);
        } else {
            Aweme aweme2 = this.a;
            int i4 = this.b;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            C1298460jmj c1298460jmj2 = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "teen_homepage_square");
            eventMapBuilderNewBuilder2.appendParam("is_teen_mode", Boolean.FALSE);
            eventMapBuilderNewBuilder2.appendParam("group_id", aweme2.getAid());
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme2.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("square_content_type", C1308410k2m.LIZ(aweme2));
            eventMapBuilderNewBuilder2.appendParam("show_order", i4 + 1);
            HashMap<String, String> mobParams2 = aweme2.getMobParams();
            if (mobParams2 != null) {
                str = mobParams2.get("req_cnt");
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder2.appendParam("req_cnt", str);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", aweme2.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("impr_id", aweme2.getRequestId());
            eventMapBuilderNewBuilder2.appendParam("log_pb", C1972707hK.LIZ.LJFF(aweme2.getRequestId()));
            TeenHotSpot teenHotSpot3 = aweme2.teenHotSpot;
            if (teenHotSpot3 != null) {
                hotId = teenHotSpot3.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot4 = aweme2.teenHotSpot;
            if (teenHotSpot4 != null) {
                title = teenHotSpot4.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderNewBuilder2.appendParam("trending_topic_name", title);
            User author2 = aweme2.getAuthor();
            if (author2 != null) {
                minorSubscribeStatus = author2.getMinorSubscribeStatus();
            } else {
                minorSubscribeStatus = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1298460jmj2.onEvent("like_cancel", mapBuilder2);
        }
        int i5 = 0;
        LIZIZ(false);
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.e) != null) {
            disposable.dispose();
        }
        C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        c1311310k7SLIZJ.LIZLLL = i2;
        c1311310k7SLIZJ.LJFF = 1;
        String aid = this.a.getAid();
        if (aid == null) {
            aid = "";
        }
        c1311310k7SLIZJ.LJI = aid;
        if (TextUtils.equals(this.d, "like")) {
            i5 = 3;
        }
        TeenAwemeActionApi.RetrofitApi retrofitApi = TeenAwemeActionApi.LIZ;
        this.e = TeenAwemeActionApi.LIZ.diggAweme(this.a.getAid(), i, i5).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, i, c1311310k7SLIZJ, 7), 122), new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, i, c1311310k7SLIZJ, 8), 122));
    }

    public static void LIZ(LikeClickHandler likeClickHandler, View view) {
        String simpleName;
        likeClickHandler.getClass();
        if (view != null && !NoDoubleClickUtils.LIZ(view, 500L)) {
            if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
                DmtToast.makeNeutralToast(UiExtKt.LJI(), R.string.__res_0x7f11891f).show();
            } else if (C1308570k32.LIZIZ(likeClickHandler.a)) {
                DmtToast.makeNeutralToast(UiExtKt.LJI(), C1308570k32.LIZ(likeClickHandler.a)).show();
            } else {
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                if (!c1305620jyH.hasLogin()) {
                    String string = UiExtKt.LJI().getString(R.string.__res_0x7f115099);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Context context = view.getContext();
                    String str = likeClickHandler.d;
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", string);
                    String aid = likeClickHandler.a.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    c0vss.LIZ.putString("group_id", aid);
                    c0vss.LIZ.putString("impr_id", likeClickHandler.a.getRequestId());
                    c0vss.LIZ.putString("log_pb", C1972707hK.LIZ.LJFF(likeClickHandler.a.getRequestId()));
                    c1305620jyH.showLogin(context, str, "click_like", c0vss.LIZ, new ALambdaS859S0100000_28(likeClickHandler, 891));
                } else {
                    likeClickHandler.LIZJ(!ModelExtKt.LJIIIIZZ(likeClickHandler.a) ? 1 : 0);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(likeClickHandler.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ui.c2.LikeClickHandler", "com_ss_android_ugc_aweme_teen_recommendfeed_ui_c2_LikeClickHandler_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LikeClickHandler(Aweme aweme, int i, Function3<? super String, ? super Boolean, ? super Long, Unit> feedbackAction) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedbackAction, "feedbackAction");
        this.a = aweme;
        this.b = i;
        this.c = feedbackAction;
        this.d = "teen_homepage_square";
    }
}
