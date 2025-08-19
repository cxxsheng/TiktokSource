package kotlin.jvm.internal;

import X.C16FD;
import X.C16FJ;
import X.C16FK;
import X.C16FT;
import X.C16FU;
import X.C16FX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.model.OperationType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS26S1201000_42 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S1201000_42 aLambdaS26S1201000_42, Object obj) throws JSONException {
        String str;
        String str2;
        ((CommentTabUgcFlowFeedView) aLambdaS26S1201000_42.l2).LJJLIIJ(aLambdaS26S1201000_42.i3, null, aLambdaS26S1201000_42.s0, true, true);
        if (Intrinsics.areEqual(aLambdaS26S1201000_42.s0, "pic")) {
            str = "native_rate_preview_picture";
        } else {
            str = "native_rate_list_feed_comments";
        }
        CopyOnWriteArrayList<C16FU> copyOnWriteArrayList = C16FK.LIZ;
        C16FX c16fx = new C16FX();
        int i = aLambdaS26S1201000_42.i3;
        PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) aLambdaS26S1201000_42.l1;
        CommentTabUgcFlowFeedView commentTabUgcFlowFeedView = (CommentTabUgcFlowFeedView) aLambdaS26S1201000_42.l2;
        c16fx.LIZ = "poi_like_rate";
        C16FJ c16fj = new C16FJ();
        c16fj.LIZ(str);
        c16fj.LIZJ = C16FT.LIZ(Integer.valueOf(i));
        String strValueOf = String.valueOf(poiUgcFeedItem.getItemId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c16fj.LIZIZ = strValueOf;
        c16fj.LIZLLL = String.valueOf(poiUgcFeedItem.getDiggedCount());
        PoiBundle poiBundle = commentTabUgcFlowFeedView.w;
        if (poiBundle != null) {
            str2 = poiBundle.enterId;
        } else {
            str2 = null;
        }
        c16fj.LJFF = str2;
        c16fj.LIZIZ(str2);
        c16fx.LIZIZ = c16fj;
        C16FK.LIZ(c16fx);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1201000_42 aLambdaS26S1201000_42, Object obj) {
        String str;
        int iOrdinal;
        DmtToast.makeNeutralToast(((PoiUgcFlowFeedView) aLambdaS26S1201000_42.l2).getContext(), R.string.__res_0x7f11133f).show();
        int i = aLambdaS26S1201000_42.i3;
        PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) aLambdaS26S1201000_42.l1;
        try {
            if (i == 1 || i == 2) {
                iOrdinal = OperationType.DIGG_RELATED.ordinal();
            } else {
                iOrdinal = OperationType.BURY_RELATED.ordinal();
            }
            EventBusWrapper.post(new C16FD(iOrdinal, poiUgcFeedItem));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.u.PoiUgcFlowFeedView$requestUgcItemDiggOrBuryOpt$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        int i2 = aLambdaS26S1201000_42.i3;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                str = "";
            } else {
                str = "click_poi_comment_dislike_fail";
            }
        } else {
            str = "click_poi_comment_like_fail";
        }
        ((PoiUgcFlowFeedView) aLambdaS26S1201000_42.l2).LJL(i2, str, aLambdaS26S1201000_42.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1201000_42(CommentTabUgcFlowFeedView commentTabUgcFlowFeedView, int i, String str, PoiUgcFeedItem poiUgcFeedItem, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = commentTabUgcFlowFeedView;
        this.i3 = i;
        this.s0 = str;
        this.l1 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1201000_42(PoiUgcFlowFeedView poiUgcFlowFeedView, int i, String str, PoiUgcFeedItem poiUgcFeedItem, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = poiUgcFlowFeedView;
        this.i3 = i;
        this.s0 = str;
        this.l1 = poiUgcFeedItem;
    }
}
