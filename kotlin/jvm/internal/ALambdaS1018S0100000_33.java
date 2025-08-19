package kotlin.jvm.internal;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.horizon.adapter.HorizonProviderConfig;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.image.ImageHolderAbility;
import com.bytedance.android.horizon.holder.video.VideoHolderAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes28.dex */
public class ALambdaS1018S0100000_33 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1018S0100000_33(CommonHorizonConfig.Builder builder, int i) {
        super(3);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1018S0100000_33(SegmentPresenter segmentPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = segmentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1018S0100000_33(ALambdaS917S0100000_33 aLambdaS917S0100000_33, int i) {
        super(3);
        this.$t = i;
        this.l0 = aLambdaS917S0100000_33;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1018S0100000_33(LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = landscapeMLVideoMidAdsPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1018S0100000_33(FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = feedMLVideoMidAdsBottomGroupPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter = (LandscapeMLVideoMidAdsPresenter) aLambdaS1018S0100000_33.l0;
        landscapeMLVideoMidAdsPresenter.B = (Aweme) obj;
        landscapeMLVideoMidAdsPresenter.E = (View) obj2;
        landscapeMLVideoMidAdsPresenter.F = (View) obj3;
        landscapeMLVideoMidAdsPresenter.LLLIILIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter = (FeedMLVideoMidAdsBottomGroupPresenter) aLambdaS1018S0100000_33.l0;
        feedMLVideoMidAdsBottomGroupPresenter.s = (Aweme) obj;
        feedMLVideoMidAdsBottomGroupPresenter.f11130t = (View) obj2;
        feedMLVideoMidAdsBottomGroupPresenter.r = (View) obj3;
        feedMLVideoMidAdsBottomGroupPresenter.V();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        boolean zLIZ;
        HorizonStruct data = (HorizonStruct) obj;
        ((Number) obj2).intValue();
        HorizonParams params = (HorizonParams) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        ImageHolderAbility imageHolderAbility = ((HorizonProviderConfig) ((ALambdaS917S0100000_33) aLambdaS1018S0100000_33.l0).l0).LIZJ;
        if (imageHolderAbility != null) {
            zLIZ = imageHolderAbility.LIZ(data, params);
        } else if (data.getPhotoModel() != null) {
            zLIZ = true;
        } else {
            zLIZ = false;
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        boolean zLIZ;
        HorizonStruct data = (HorizonStruct) obj;
        ((Number) obj2).intValue();
        HorizonParams params = (HorizonParams) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        VideoHolderAbility videoHolderAbility = ((HorizonProviderConfig) ((ALambdaS917S0100000_33) aLambdaS1018S0100000_33.l0).l0).LIZIZ;
        if (videoHolderAbility != null) {
            zLIZ = videoHolderAbility.LIZ(data, params);
        } else if (data.getVideoModel() != null) {
            zLIZ = true;
        } else {
            zLIZ = false;
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        boolean zCheckCanSharp;
        int iIntValue = ((Number) obj).intValue();
        HorizonStruct horizonStruct = (HorizonStruct) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                zCheckCanSharp = false;
            } else {
                zCheckCanSharp = ((CommonHorizonConfig.Builder) aLambdaS1018S0100000_33.l0).checkCanSR(horizonStruct);
            }
        } else {
            zCheckCanSharp = ((CommonHorizonConfig.Builder) aLambdaS1018S0100000_33.l0).checkCanSharp(horizonStruct, zBooleanValue);
        }
        return Boolean.valueOf(zCheckCanSharp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1018S0100000_33 aLambdaS1018S0100000_33, Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z4 = false;
        if (target instanceof RecyclerView) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            SegmentPresenter segmentPresenter = (SegmentPresenter) aLambdaS1018S0100000_33.l0;
            if (segmentPresenter.LJIIL == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i = segmentPresenter.LIZJ.k;
            if ((z || z2 || !z3) && i != 1 && i != 2 && !segmentPresenter.LIZIZ.LIZ.isDetail()) {
                z4 = true;
            }
        }
        return Boolean.valueOf(z4);
    }
}
