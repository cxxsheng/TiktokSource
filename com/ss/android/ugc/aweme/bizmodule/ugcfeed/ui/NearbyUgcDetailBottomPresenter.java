package com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui;

import X.C0M0N;
import X.C0M2M;
import X.C14HE;
import X.C2179651ACa;
import X.C920003bv;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailBizType;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.RankInfoStruct;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes49.dex */
public final class NearbyUgcDetailBottomPresenter extends C0M0N implements C0M2M {
    public FrameLayout b;
    public ConstraintLayout c;
    public ConstraintLayout d;
    public ConstraintLayout e;
    public ConstraintLayout f;
    public SmartImageView g;
    public SmartImageView h;
    public DuxTextView i;
    public DuxImageView j;
    public ConstraintLayout k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f8764m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyUgcDetailBottomPresenter(IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011f  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r16) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        super.onFirstBind(qModel);
        this.b = (FrameLayout) getQuery().find(R.id.r0l).viewNullable();
        this.c = (ConstraintLayout) getQuery().find(R.id.r1m).viewNullable();
        this.d = (ConstraintLayout) getQuery().find(R.id.r1n).viewNullable();
        this.e = (ConstraintLayout) getQuery().find(R.id.r1p).viewNullable();
        this.f = (ConstraintLayout) getQuery().find(R.id.r1r).viewNullable();
        this.h = (SmartImageView) getQuery().find(R.id.r1q).viewNullable();
        this.g = (SmartImageView) getQuery().find(R.id.r1s).viewNullable();
        this.i = (DuxTextView) getQuery().find(R.id.r1u).viewNullable();
        this.j = (DuxImageView) getQuery().find(R.id.r11).viewNullable();
        this.k = (ConstraintLayout) getQuery().find(R.id.r1w).viewNullable();
        this.l = (DuxTextView) getQuery().find(R.id.r1v).viewNullable();
        FrameLayout frameLayout = this.b;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getDetailFeedContext().getActivity();
            c14he.getClass();
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(activity), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public final void U(NearbyHotRankPoiStruct nearbyHotRankPoiStruct, Aweme aweme) {
        NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam;
        NearbyUgcDetailBizType bizType;
        UrlModel rankIcon;
        if (nearbyHotRankPoiStruct.getPoiUrl() != null) {
            FrescoHelper.LIZJ(this.g, nearbyHotRankPoiStruct.getPoiUrl());
        } else {
            SmartImageView smartImageView = this.g;
            if (smartImageView != null) {
                smartImageView.setActualImageResource(R.color.__res_0x7f060727);
            }
        }
        RankInfoStruct rankInfo = nearbyHotRankPoiStruct.getRankInfo();
        String rankEntranceName = null;
        if (rankInfo != null && rankInfo.getRankIcon() != null) {
            SmartImageView smartImageView2 = this.h;
            RankInfoStruct rankInfo2 = nearbyHotRankPoiStruct.getRankInfo();
            if (rankInfo2 != null) {
                rankIcon = rankInfo2.getRankIcon();
            } else {
                rankIcon = null;
            }
            FrescoHelper.LIZJ(smartImageView2, rankIcon);
        } else {
            SmartImageView smartImageView3 = this.h;
            if (smartImageView3 != null) {
                smartImageView3.setActualImageResource(R.drawable.__res_0x7f084a98);
            }
        }
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            duxTextView.setText(nearbyHotRankPoiStruct.getPoiName());
        }
        DetailFeedParam feedParam = getFeedParam();
        if ((feedParam instanceof NearbyUgcDetailFeedParam) && (nearbyUgcDetailFeedParam = (NearbyUgcDetailFeedParam) feedParam) != null && (bizType = nearbyUgcDetailFeedParam.getBizType()) != null) {
            int i = C2179651ACa.LIZ[bizType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ConstraintLayout constraintLayout = this.d;
                    if (constraintLayout != null) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, constraintLayout, new ALambdaS524S0200000_52(this, aweme, 17));
                    }
                    ConstraintLayout constraintLayout2 = this.k;
                    if (constraintLayout2 != null) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, constraintLayout2, new ALambdaS274S0300000_52(nearbyHotRankPoiStruct, this, aweme, 6));
                    }
                    DuxImageView duxImageView = this.j;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = this.k;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(0);
                    }
                    DuxTextView duxTextView2 = this.l;
                    if (duxTextView2 != null) {
                        RankInfoStruct rankInfo3 = nearbyHotRankPoiStruct.getRankInfo();
                        if (rankInfo3 != null) {
                            rankEntranceName = rankInfo3.getRankEntranceName();
                        }
                        duxTextView2.setText(rankEntranceName);
                    }
                    ConstraintLayout constraintLayout4 = this.e;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout5 = this.d;
            if (constraintLayout5 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, constraintLayout5, new ALambdaS524S0200000_52(this, aweme, 15));
            }
            DuxImageView duxImageView2 = this.j;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
            }
            ConstraintLayout constraintLayout6 = this.k;
            if (constraintLayout6 != null) {
                constraintLayout6.setVisibility(8);
            }
            ConstraintLayout constraintLayout7 = this.e;
            if (constraintLayout7 != null) {
                constraintLayout7.setVisibility(0);
            }
            ConstraintLayout constraintLayout8 = this.e;
            if (constraintLayout8 == null) {
                return;
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, constraintLayout8, new ALambdaS524S0200000_52(this, aweme, 16));
        }
    }
}
