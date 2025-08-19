package kotlin.jvm.internal;

import X.C1015810cQq;
import X.C1015880cQx;
import X.C1897960zNf;
import X.C1898110zNu;
import X.C1906080zal;
import X.C1909400zg7;
import X.C1916460zrV;
import X.C1916490zrY;
import X.C1IWJ;
import X.C2226408h9;
import X.InterfaceC1909320zfz;
import X.InterfaceC835660WjZ;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Corners;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView;
import com.bytedance.locallife.poi.newdetail.widget.PoiInDoorBottomBar;
import com.bytedance.locallife.tempo2.view.TempoImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS136S0101000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(int i, PoiUgcCommentHeaderView poiUgcCommentHeaderView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = poiUgcCommentHeaderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(int i, PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = poiUgcSameUserRateFoldedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(int i, ChapterDetail chapterDetail, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = chapterDetail;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        super/*android.widget.ImageView*/.setVisibility(aLambdaS136S0101000_37.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        C1015810cQq with = (C1015810cQq) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        PoiDetailTagDitoView poiDetailTagDitoView = (PoiDetailTagDitoView) aLambdaS136S0101000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c7138.d");
        sb.append(aLambdaS136S0101000_37.i1);
        sb.append("_tab");
        C1015810cQq.LIZ(with, poiDetailTagDitoView, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        C1015810cQq with = (C1015810cQq) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        C1916460zrV c1916460zrV = (C1916460zrV) aLambdaS136S0101000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c7138.d");
        sb.append(aLambdaS136S0101000_37.i1);
        sb.append("_tab");
        C1015810cQq.LIZ(with, c1916460zrV, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff")});
        shapeDrawable.corners(new ALambdaS136S0101000_37((C1909400zg7) aLambdaS136S0101000_37.l0, aLambdaS136S0101000_37.i1, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setTopLeft(UIUtils.dip2Px(((C1909400zg7) aLambdaS136S0101000_37.l0).getContext(), aLambdaS136S0101000_37.i1));
        corners.setTopRight(UIUtils.dip2Px(((C1909400zg7) aLambdaS136S0101000_37.l0).getContext(), aLambdaS136S0101000_37.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(new ALambdaS136S0101000_37((C1909400zg7) aLambdaS136S0101000_37.l0, aLambdaS136S0101000_37.i1, 11));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setSolidColor(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        Integer numValueOf = Integer.valueOf(aLambdaS136S0101000_37.i1);
        ChapterDetail chapterDetail = (ChapterDetail) aLambdaS136S0101000_37.l0;
        Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
        return C1898110zNu.LIZ(postState, false, null, null, null, new UIEvent(new Pair(numValueOf, new C1897960zNf(chapterDetail, false))), null, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        ((List) aLambdaS136S0101000_37.l0).set(aLambdaS136S0101000_37.i1, dst);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark java list[index]  = ");
        sb.append((String) ((List) aLambdaS136S0101000_37.l0).get(aLambdaS136S0101000_37.i1));
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(C1906080zal.LIZIZ(12));
        shapeDrawable.stroke(new ALambdaS50S0001000_37(aLambdaS136S0101000_37.i1, 1));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiInDoorBottomBar) aLambdaS136S0101000_37.l0).getContext(), R.color.__res_0x7f060226));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView = (com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aLambdaS136S0101000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c7138.d");
        sb.append(aLambdaS136S0101000_37.i1);
        sb.append("_tab");
        C1015880cQx.LIZ(with, poiDetailTagDitoView, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        C1916490zrY c1916490zrY = (C1916490zrY) aLambdaS136S0101000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c7138.d");
        sb.append(aLambdaS136S0101000_37.i1);
        sb.append("_tab");
        C1015880cQx.LIZ(with, c1916490zrY, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        int i = aLambdaS136S0101000_37.i1;
        shapeDrawable.setColors(new int[]{i, i});
        shapeDrawable.corners(new ALambdaS921S0100000_37((PoiUgcCommentHeaderView) aLambdaS136S0101000_37.l0, 395));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        float fLIZLLL;
        C1IWJ c1iwj;
        InterfaceC835660WjZ shapeDrawable = (InterfaceC835660WjZ) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(aLambdaS136S0101000_37.i1);
        Context context = ((PoiUgcSameUserRateFoldedView) aLambdaS136S0101000_37.l0).getContext();
        C2226408h9 c2226408h9 = ((PoiUgcSameUserRateFoldedView) aLambdaS136S0101000_37.l0).A;
        if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
            fLIZLLL = c1iwj.LIZLLL();
        } else {
            fLIZLLL = 6.0f;
        }
        shapeDrawable.setCornerRadius(com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        float fLIZLLL;
        C1IWJ c1iwj;
        InterfaceC835660WjZ shapeDrawable = (InterfaceC835660WjZ) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(aLambdaS136S0101000_37.i1);
        Context context = ((PoiUgcSameUserRateFoldedView) aLambdaS136S0101000_37.l0).getContext();
        C2226408h9 c2226408h9 = ((PoiUgcSameUserRateFoldedView) aLambdaS136S0101000_37.l0).A;
        if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
            fLIZLLL = c1iwj.LIZLLL();
        } else {
            fLIZLLL = 6.0f;
        }
        shapeDrawable.setCornerRadius(com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(context, fLIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS136S0101000_37 aLambdaS136S0101000_37, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setTopLeft(UIUtils.dip2Px(((C1909400zg7) aLambdaS136S0101000_37.l0).getContext(), aLambdaS136S0101000_37.i1));
        corners.setTopRight(UIUtils.dip2Px(((C1909400zg7) aLambdaS136S0101000_37.l0).getContext(), aLambdaS136S0101000_37.i1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(PoiDetailTagDitoView poiDetailTagDitoView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiDetailTagDitoView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(C1909400zg7 c1909400zg7, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1909400zg7;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(C1916490zrY c1916490zrY, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1916490zrY;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(C1916460zrV c1916460zrV, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1916460zrV;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S0101000_37(List list, List<String> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiDetailTagDitoView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(PoiInDoorBottomBar poiInDoorBottomBar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiInDoorBottomBar;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0101000_37(TempoImageView tempoImageView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = tempoImageView;
        this.i1 = i;
    }
}
