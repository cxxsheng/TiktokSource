package com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2;

import X.C1298460jmj;
import X.C1304650jwi;
import X.C1305280jxj;
import X.C1308410k2m;
import X.C1308570k32;
import X.C1313470kAw;
import X.C1972707hK;
import X.C874400YBv;
import X.C882420Ycn;
import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommendC2Card extends AbsCard {
    public static long f;
    public static final /* synthetic */ int g = 0;
    public final C1304650jwi d;
    public final C1305280jxj e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d364a;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1313470kAw;
    }

    public TeenRecommendC2Card(C1304650jwi teenFeedVM, C1305280jxj detailPositionRecord) {
        Intrinsics.checkNotNullParameter(teenFeedVM, "teenFeedVM");
        Intrinsics.checkNotNullParameter(detailPositionRecord, "detailPositionRecord");
        this.d = teenFeedVM;
        this.e = detailPositionRecord;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        C2Model mCurrentData;
        C1313470kAw c1313470kAw;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        String str = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        } else {
            mCurrentData = null;
        }
        if ((mCurrentData instanceof C1313470kAw) && (c1313470kAw = (C1313470kAw) mCurrentData) != null && (aweme = c1313470kAw.a) != null) {
            int layoutPosition = c2ItemViewHolder.getLayoutPosition();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_homepage_square");
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("square_content_type", C1308410k2m.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("show_order", layoutPosition + 1);
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("req_cnt");
            }
            eventMapBuilderNewBuilder.appendParam("req_cnt", str);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_square_show", mapBuilder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r29, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r30) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2.TeenRecommendC2Card.onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }

    public static void LIZLLL(View view, C2ItemViewHolder c2ItemViewHolder, Aweme aweme, String str) {
        Boolean boolLIZIZ;
        String secUid;
        String uid;
        String uid2;
        String requestId;
        String requestId2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int minorSubscribeStatus = 0;
        if (jElapsedRealtime > 0 && jElapsedRealtime - f < 1200) {
            return;
        }
        f = jElapsedRealtime;
        if (view != null && (boolLIZIZ = UiExtKt.LIZIZ(view)) != null) {
            boolLIZIZ.booleanValue();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c2ItemViewHolder.itemView.getContext(), "//teen_mode_only/author_profile");
            smartRouteBuildRoute.withParam("enter_from", "teen_homepage_square");
            User author = aweme.getAuthor();
            String str2 = null;
            if (author != null) {
                secUid = author.getSecUid();
            } else {
                secUid = null;
            }
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("user", (Serializable) aweme.getAuthor());
            int layoutPosition = c2ItemViewHolder.getLayoutPosition();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_homepage_square");
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                minorSubscribeStatus = author2.getMinorSubscribeStatus();
            }
            eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                uid = author3.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            User author4 = aweme.getAuthor();
            if (author4 != null) {
                uid2 = author4.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
            User author5 = aweme.getAuthor();
            if (author5 != null) {
                requestId = author5.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            User author6 = aweme.getAuthor();
            if (author6 != null) {
                requestId2 = author6.getRequestId();
            } else {
                requestId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("square_content_type", C1308410k2m.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("show_order", layoutPosition + 1);
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str2 = mobParams.get("req_cnt");
            }
            eventMapBuilderNewBuilder.appendParam("req_cnt", str2);
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            smartRouteBuildRoute.withParam("mob_map", new HashMap(eventMapBuilderNewBuilder.builder()));
            smartRouteBuildRoute.open();
        }
    }

    public static void LJ(ImageView imageView, TextView textView, Aweme aweme, boolean z, long j) {
        String string;
        if (z) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082cfc);
                imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55")));
            }
        } else if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f082d01);
            imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextSecondary)));
        }
        if (textView != null) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (!C1308570k32.LIZIZ(aweme) && j > 0) {
                string = C874400YBv.LIZ(j);
            } else {
                string = UiExtKt.LJI().getString(R.string.__res_0x7f118880);
                Intrinsics.checkNotNull(string);
            }
            textView.setText(string);
        }
    }
}
