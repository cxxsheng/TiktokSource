package kotlin.jvm.internal;

import X.C15NB;
import X.C15NM;
import X.C1723450uqC;
import X.C20551015Mz;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.publish.PublishAnchorExtensionMobServiceImpl;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class ALambdaS15S2300000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S2300000_42 aLambdaS15S2300000_42, Object obj) {
        String contentSource;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ExtensionMisc) aLambdaS15S2300000_42.l2).getMobParam().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((ExtensionMisc) aLambdaS15S2300000_42.l2).getMobParam().getShootWay());
        creativeMobEvent.appendParam("content_type", ((ExtensionMisc) aLambdaS15S2300000_42.l2).getContentType());
        IExtensionEditModelDelegate modelDelegate = ((ExtensionMisc) aLambdaS15S2300000_42.l2).getModelDelegate();
        if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        creativeMobEvent.appendParam("label_type", (Integer) aLambdaS15S2300000_42.l3);
        creativeMobEvent.appendParam("enter_from", aLambdaS15S2300000_42.s1);
        PublishAnchorExtensionMobServiceImpl publishAnchorExtensionMobServiceImpl = (PublishAnchorExtensionMobServiceImpl) aLambdaS15S2300000_42.l4;
        String str = aLambdaS15S2300000_42.s0;
        publishAnchorExtensionMobServiceImpl.getClass();
        PublishAnchorExtensionMobServiceImpl.LIZ(str, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S2300000_42 aLambdaS15S2300000_42, Object obj) {
        boolean z;
        boolean z2;
        C15NB it = (C15NB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C15NM.LIZIZ(it, (StreakUIConfigParams) aLambdaS15S2300000_42.l4, aLambdaS15S2300000_42.s1));
        sb.append(' ');
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        spannableStringBuilder.clearSpans();
        List listLIZLLL = C15NM.LIZLLL(it, (StreakUIConfigParams) aLambdaS15S2300000_42.l4, aLambdaS15S2300000_42.s1);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C15NM.LIZJ(it, (StreakUIConfigParams) aLambdaS15S2300000_42.l4, (Context) aLambdaS15S2300000_42.l3)), 0, spannableStringBuilder.length(), 33);
        StreakUIConfigParams streakUIConfigParams = (StreakUIConfigParams) aLambdaS15S2300000_42.l4;
        Iterator it2 = ((ArrayList) listLIZLLL).iterator();
        Integer numValueOf = null;
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next(), "label")) {
                if (streakUIConfigParams != null && streakUIConfigParams.isOnlyWhiteBg()) {
                    numValueOf = Integer.valueOf(R.drawable.im_streak_label_only_white_background);
                } else {
                    numValueOf = Integer.valueOf(R.drawable.im_streak_label_background);
                }
            }
        }
        if (it.b > 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS15S2300000_42.s0);
            Map<String, Map<String, Long>> map = C20551015Mz.LIZ;
            String str = it.c;
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                z = true;
            } else {
                z = false;
            }
            if (it.a.getState() == StreakState.RECOVER.getState()) {
                z2 = true;
            } else {
                z2 = false;
            }
            C20551015Mz.LIZIZ("inner_push", str, z, z2, aLambdaS15S2300000_42.s0, C15NM.LIZIZ(it, (StreakUIConfigParams) aLambdaS15S2300000_42.l4, aLambdaS15S2300000_42.s1), it.b, it.p);
        }
        Function3 function3 = (Function3) aLambdaS15S2300000_42.l2;
        if (function3 != null) {
            function3.invoke(C15NM.LIZ(it), spannableStringBuilder, numValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S2300000_42(ExtensionMisc extensionMisc, Integer num, String str, PublishAnchorExtensionMobServiceImpl publishAnchorExtensionMobServiceImpl, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = extensionMisc;
        this.l3 = num;
        this.s1 = str;
        this.l4 = publishAnchorExtensionMobServiceImpl;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S2300000_42(StreakUIConfigParams streakUIConfigParams, StreakUIConfigParams streakUIConfigParams2, String str, Context context, String str2, Function3<? super String, ? super SpannableStringBuilder, ? super Integer, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l4 = streakUIConfigParams;
        this.s1 = streakUIConfigParams2;
        this.l3 = str;
        this.s0 = context;
        this.l2 = str2;
    }
}
