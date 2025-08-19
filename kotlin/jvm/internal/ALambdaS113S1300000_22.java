package kotlin.jvm.internal;

import X.AbstractC922680a0d;
import X.C1EWD;
import X.C858630XfW;
import X.C923160a1P;
import X.C928750aAQ;
import X.C940470aTK;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.relax.relaxframework.RxAttributedElementImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class ALambdaS113S1300000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S1300000_22 aLambdaS113S1300000_22, Object obj, Object obj2) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C928750aAQ.LIZLLL((Context) aLambdaS113S1300000_22.l1, (User) aLambdaS113S1300000_22.l3, bundle, (LogPbBean) aLambdaS113S1300000_22.l2, (String) obj2, aLambdaS113S1300000_22.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0ahW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS113S1300000_22 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.String r0 = "resolve"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "reject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r1 = r6.l3
            com.relax.relaxframework.RxAttributedElementImpl r1 = (com.relax.relaxframework.RxAttributedElementImpl) r1
            boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L59
            com.relax.relaxframework.RelaxInstance r0 = r1.LIZJ
            if (r0 == 0) goto L59
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDestroyed()
            if (r0 != 0) goto L59
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            java.lang.Object r4 = r6.l1
            if (r4 == 0) goto L57
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L2f:
            java.lang.Object r0 = r6.l3
            com.relax.relaxframework.RxAttributedElementImpl r0 = (com.relax.relaxframework.RxAttributedElementImpl) r0
            long r1 = r0.LIZ
            java.lang.String r3 = r6.s0
            X.0ahW r5 = new X.0ahW
            r5.<init>()
            java.lang.Object r6 = r6.l2
            if (r6 != 0) goto L53
            java.lang.String r6 = "{\"type\":\"tuple\",\"class\":\"[int32]\",\"fields\":{\"0\":{\"type\":\"primitive\",\"class\":\"int32\"}}}"
        L42:
            X.0ahh r0 = com.relax.relaxframework.RelaxInstance.Companion
            r0.getClass()
            com.relax.relaxframework.RelaxInstance r0 = com.relax.relaxframework.RelaxInstance.currentInstance
            com.relax.runtime.gen.RendererFunction r0 = r0.getRendererFunction()
            r0.LJJJJLL(r1, r3, r4, r5, r6)
        L50:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            goto L42
        L57:
            r4 = r0
            goto L2f
        L59:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "using an invalid ref"
            r2[r1] = r0
            X.C950880ak7.LIZ(r2)
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS113S1300000_22.invoke$0(kotlin.jvm.internal.ALambdaS113S1300000_22, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S1300000_22 aLambdaS113S1300000_22, Object obj, Object obj2) {
        String imprId;
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C923160a1P c923160a1P = new C923160a1P((Context) aLambdaS113S1300000_22.l1, (User) aLambdaS113S1300000_22.l3);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = (String) obj2;
        abstractC922680a0d.LJFF = aLambdaS113S1300000_22.s0;
        LogPbBean logPbBean = (LogPbBean) aLambdaS113S1300000_22.l2;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
        abstractC922680a0d2.LJI = imprId;
        abstractC922680a0d2.LJII = bundle;
        c923160a1P.LIZ(EntranceTag.TAG_PROFILE_RELATION_HEADER);
        LiveOuterService.LLLLLLIL().LJJJLZIJ((Context) aLambdaS113S1300000_22.l1, Long.valueOf(c923160a1P.LIZIZ.LIZ), null, c923160a1P.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS113S1300000_22 aLambdaS113S1300000_22, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String failReason = (String) obj2;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (zBooleanValue) {
            if (((Appointment) aLambdaS113S1300000_22.l2).isReserved.booleanValue()) {
                C858630XfW.LIZIZ("预约成功");
                FeedItem feedItem = (FeedItem) aLambdaS113S1300000_22.l1;
                Context context = ((LiveAnnouncementXtabViewHolder) aLambdaS113S1300000_22.l3).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder = (LiveAnnouncementXtabViewHolder) aLambdaS113S1300000_22.l3;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click_success", C940470aTK.LIZIZ(feedItem, context, liveAnnouncementXtabViewHolder.b, liveAnnouncementXtabViewHolder.c), "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindAction$1$1$1", "invoke", "(ZLjava/lang/String;)V", "0");
            } else {
                C858630XfW.LIZIZ("取消预约成功");
            }
            ((LiveAnnouncementXtabViewHolder) aLambdaS113S1300000_22.l3).p2((FeedItem) aLambdaS113S1300000_22.l1);
        } else {
            C1EWD.LIZJ(6, "LiveXTabSkyLightListView", ((Appointment) aLambdaS113S1300000_22.l2).appointmentId + " subscribe error");
            FeedItem feedItem2 = (FeedItem) aLambdaS113S1300000_22.l1;
            Context context2 = ((LiveAnnouncementXtabViewHolder) aLambdaS113S1300000_22.l3).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder2 = (LiveAnnouncementXtabViewHolder) aLambdaS113S1300000_22.l3;
            HashMap mapLIZIZ = C940470aTK.LIZIZ(feedItem2, context2, liveAnnouncementXtabViewHolder2.b, liveAnnouncementXtabViewHolder2.c);
            mapLIZIZ.put(MiPushCommandMessage.KEY_REASON, failReason);
            mapLIZIZ.put("origin_click_type", aLambdaS113S1300000_22.s0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click_fail", mapLIZIZ, "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder$bindAction$1$1$1", "invoke", "(ZLjava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1300000_22(RxAttributedElementImpl rxAttributedElementImpl, Object obj, String str, Object obj2, int i) {
        super(2);
        this.$t = i;
        this.l3 = rxAttributedElementImpl;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1300000_22(Context context, User user, String str, LogPbBean logPbBean, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l3 = user;
        this.s0 = str;
        this.l2 = logPbBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1300000_22(Appointment appointment, FeedItem feedItem, LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = appointment;
        this.l1 = feedItem;
        this.l3 = liveAnnouncementXtabViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1300000_22(Context context, User user, LogPbBean logPbBean, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l3 = user;
        this.l2 = logPbBean;
        this.s0 = str;
    }
}
