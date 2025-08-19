package com.ss.android.ugc.aweme.comment.lottery;

import X.C0VSS;
import X.C1440650nU4;
import X.C16EO;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LotteryManager {
    public static String LIZ;
    public static String LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF = true;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(187));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(186));

    public static void LIZ(int i) {
        final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Integer.valueOf(i)));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LotteryManager_commentFinishEvent");
        transmitHandler.postDelayed(new Runnable() { // from class: X.08IQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Event event = new Event("relation_lottery_comment_published", System.currentTimeMillis(), null);
                event.setMapParams(mapMapOf);
                EventCenter.enqueueEvent(event);
            }
        }, 500L);
    }

    public static int LIZIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("point_show_time");
        sb.append(AccountProxyService.userService().getCurUserId());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.InterfaceC1049520dJD r5, int r6) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r3 = ""
            if (r5 == 0) goto Le
            java.lang.String r1 = r5.getEnterFrom()
            if (r1 != 0) goto Lf
        Le:
            r1 = r3
        Lf:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "feature_name"
            java.lang.String r0 = "lottery"
            r2.appendParam(r1, r0)
            if (r5 == 0) goto L2f
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r5.getGroup()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZIZ()
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.getUid()
            if (r1 != 0) goto L30
        L2f:
            r1 = r3
        L30:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            if (r5 == 0) goto L42
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r5.getGroup()
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L42
            r3 = r0
        L42:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r3)
            if (r5 == 0) goto L74
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r5.getGroup()
            if (r0 == 0) goto L74
            boolean r0 = r0.LJ()
            r1 = 1
            if (r0 != r1) goto L74
        L56:
            java.lang.String r0 = "is_author"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "feature_status"
            r2.appendParam(r0, r6)
            java.lang.String r0 = "cmt_plus_feature_click"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.comment.lottery.LotteryManager"
            java.lang.String r3 = "com.ss.android.ugc.aweme.comment.lottery.LotteryManager"
            java.lang.String r4 = "mobLotteryItemClick"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/comment/commentinputmanager/ICommentInputManagerProxy;I)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L74:
            r1 = 0
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJFF(X.0dJD, int):void");
    }

    public static void LJ(Context context, String str, String str2) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.__res_0x7f111618);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (str2 == null) {
            str2 = "";
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", string);
        c0vss.LIZ.putString("group_id", str);
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str));
        AccountProxyService.showLogin(context, str2, "lottery_span_click", c0vss.LIZ);
    }

    public static void LIZJ(Context context, String str, String str2, String str3, String str4, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            LJ(context, str, str4);
            return;
        }
        if (z) {
            DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f1109e1)).show();
            return;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://lynxview_popup?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_author_lottery%2Fpages%2Fwinners%2Ftemplate.js&channel=relation_lynx_author_lottery&bundle=pages%2Fwinners%2Ftemplate.js&close_by_gesture=1&close_by_mask=1&hide_nav_bar=1&mask_color=00000080&popup_enter_type=right&enable_font_scale=1&dynamic=1");
        c1440650nU4.LIZLLL("lottery_id", str2);
        c1440650nU4.LIZLLL("comment_id", str3);
        c1440650nU4.LIZLLL("enter_from", str4);
        CommentService.LIZ.getClass();
        int iPx2dip = UIUtils.px2dip(context, CommentServiceImpl.LLLL().LJJLIL(context));
        if (iPx2dip > 0) {
            c1440650nU4.LIZIZ("height", iPx2dip);
        } else {
            c1440650nU4.LIZIZ("height_percent", 73);
        }
        SmartRouter.buildRoute(context, c1440650nU4.LJ()).open();
    }

    public static void LIZLLL(Context context, String str, int i, String str2, String str3, String str4, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            LJ(context, str, str4);
            return;
        }
        if (z) {
            DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f1109e1)).show();
            return;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://lynxview_popup?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_author_lottery%2Fpages%2Fdraw%2Ftemplate.js&channel=relation_lynx_author_lottery&bundle=pages%2Fdraw%2Ftemplate.js&close_by_gesture=1&close_by_mask=1&hide_nav_bar=1&mask_color=00000080&popup_enter_type=bottom&enable_font_scale=1&dynamic=1");
        c1440650nU4.LIZLLL("lottery_id", str2);
        c1440650nU4.LIZLLL("comment_id", str3);
        c1440650nU4.LIZLLL("enter_from", str4);
        if (i == 1) {
            c1440650nU4.LIZIZ("just_comment", i);
        }
        CommentService.LIZ.getClass();
        int iPx2dip = UIUtils.px2dip(context, CommentServiceImpl.LLLL().LJJLIL(context));
        if (iPx2dip > 0) {
            c1440650nU4.LIZIZ("height", iPx2dip);
        } else {
            c1440650nU4.LIZIZ("height_percent", 73);
        }
        SmartRouter.buildRoute(context, c1440650nU4.LJ()).open();
    }

    public static void LJI(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4) {
        String str5;
        String str6;
        if (z) {
            str5 = "cmt_lottery_entrance_";
        } else {
            str5 = "winning_lottery_list_";
        }
        if (z2) {
            str6 = "show";
        } else {
            str6 = "click";
        }
        String strConcat = str5.concat(str6);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_author", z3 ? 1 : 0);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("lottery_id", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.lottery.LotteryManager", "com.ss.android.ugc.aweme.comment.lottery.LotteryManager", "mobLotterySpanShowOrClick", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
