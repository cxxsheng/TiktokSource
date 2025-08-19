package kotlin.jvm.internal;

import X.C0WPI;
import X.C0XO9;
import X.RunnableC859260XgX;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.view.ui.case_.OscarCaseListActivity;
import com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.AdditionalInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment;
import com.ss.android.ugc.aweme.live.multitab.MultiTabGuideUtils;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ALambdaS124S0101000_20 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        C0WPI c0wpi = (C0WPI) aLambdaS124S0101000_20.l0;
        if (c0wpi != null) {
            c0wpi.onStatusChanged(aLambdaS124S0101000_20.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        BaseFollowingCategoryItemView view = (BaseFollowingCategoryItemView) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setParams((C0XO9) aLambdaS124S0101000_20.l0);
        view.setOrder(aLambdaS124S0101000_20.i1 + 1);
        view.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        ((MultiTabGuideUtils) aLambdaS124S0101000_20.l0).LIZIZ().c.setValue(Integer.valueOf(aLambdaS124S0101000_20.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDownloadPlayerRankStatus curStatus: ");
        sb.append(aLambdaS124S0101000_20.i1);
        sb.append(", error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("GameCPService", StringBuilderCache.release(sb));
        C0WPI c0wpi = (C0WPI) aLambdaS124S0101000_20.l0;
        if (c0wpi != null) {
            c0wpi.onStatusChanged(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        return Boolean.valueOf(((File) obj).getName().equals(((OscarCaseListActivity.AnonymousClass3) aLambdaS124S0101000_20.l0).LIZ.b.get(aLambdaS124S0101000_20.i1).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS124S0101000_20 aLambdaS124S0101000_20, Object obj) {
        AdditionalInfoStruct additionalInfoStruct = (AdditionalInfoStruct) obj;
        if (additionalInfoStruct == null || !Intrinsics.areEqual(additionalInfoStruct.getShowLoading(), Boolean.TRUE)) {
            HotSearchViewPointFragment hotSearchViewPointFragment = (HotSearchViewPointFragment) aLambdaS124S0101000_20.l0;
            if (!hotSearchViewPointFragment.l) {
                int i = aLambdaS124S0101000_20.i1;
                RecyclerView recyclerView = hotSearchViewPointFragment.c;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new RunnableC859260XgX(hotSearchViewPointFragment, i));
                }
                ((HotSearchViewPointFragment) aLambdaS124S0101000_20.l0).l = true;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(C0XO9 c0xo9, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0xo9;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(HotSearchViewPointFragment hotSearchViewPointFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSearchViewPointFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(C0WPI c0wpi, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0wpi;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(MultiTabGuideUtils multiTabGuideUtils, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = multiTabGuideUtils;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(OscarCaseListActivity.AnonymousClass3 anonymousClass3, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = anonymousClass3;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0101000_20(int i, C0WPI c0wpi, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0wpi;
    }
}
