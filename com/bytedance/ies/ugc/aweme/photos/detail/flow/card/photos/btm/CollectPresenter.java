package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm;

import X.AbstractC1068610do0;
import X.C1EIE;
import X.InterfaceC1341470ku6;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosOptByReviewAB;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CollectPresenter extends AbstractC1068610do0 implements InterfaceC1341470ku6, C1EIE {
    public View i;
    public DuxImageView j;
    public DuxTextView k;
    public final Lazy l = CommonUtilsKt.LJJIIZ(AFLambdaS326S0000000_28.get$arr$(27));

    /* renamed from: m, reason: collision with root package name */
    public final CollectActionPresenter f7741m = new CollectActionPresenter();
    public int n;
    public long o;
    public boolean p;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        long collectCount;
        if (PhotosOptByReviewAB.LIZ().getFlowPageCollectOpt()) {
            Aweme awemeLJJJI = LJJJI();
            this.n = awemeLJJJI.getCollectStatus();
            AwemeStatistics statistics = awemeLJJJI.getStatistics();
            if (statistics != null) {
                collectCount = statistics.getCollectCount();
            } else {
                collectCount = 0;
            }
            this.o = collectCount;
            boolean z = true;
            if (this.n != 1) {
                z = false;
            }
            LJJJJIZL(z);
        }
        LJJJJI();
        IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = (IAwemeCollectEventDispatcher) this.l.getValue();
        String aid = LJJJI().getAid();
        if (aid == null) {
            aid = "";
        }
        iAwemeCollectEventDispatcher.LIZIZ(aid, this, getOwner());
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.f7741m.appendExtraParam("no_extra_height", Boolean.FALSE);
        this.f7741m.setEnterFrom(LJJIJL().getEventType());
        this.f7741m.setShowUnCollectToast(false);
        this.f7741m.LJJ(this);
        View viewLJJII = LJJII(R.id.pfa);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS18S0200000_4(viewLJJII, this, 54));
        this.i = viewLJJII;
        this.j = (DuxImageView) LJJII(R.id.mrv);
        this.k = (DuxTextView) LJJII(R.id._1yo_res_0x7f0ab5a3);
    }

    public final void LJJJJI() {
        Long lValueOf;
        int i;
        if (PhotosOptByReviewAB.LIZ().getFlowPageCollectOpt()) {
            return;
        }
        Aweme awemeLJJJI = LJJJI();
        DuxImageView duxImageView = this.j;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            duxImageView = null;
        }
        duxImageView.setSelected(awemeLJJJI.isCollected());
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            duxTextView2 = null;
        }
        AwemeStatistics statistics = awemeLJJJI.getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getCollectCount());
        } else {
            lValueOf = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(lValueOf, new ALambdaS855S0100000_24(this, 36)));
        DuxImageView duxImageView2 = this.j;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            duxImageView2 = null;
        }
        if (duxImageView2.isSelected()) {
            i = R.string.__res_0x7f118427;
        } else {
            i = R.string.__res_0x7f118431;
        }
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        view.setContentDescription(context.getString(i, objArr));
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        LJJJJIZL(!this.p);
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Aweme awemeLJJIJLIJ;
        Aweme awemeLJJJI = LJJJI();
        if (awemeLJJJI.isCollected()) {
            awemeLJJJI.setCollectStatus(0);
        } else {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
            awemeLJJJI.setCollectStatus(1);
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (LJJJIL()) {
            awemeLJJIJLIJ = LJJIJLIJ();
        } else {
            awemeLJJIJLIJ = awemeLJJJI;
        }
        iAwemeServiceLJIJI.LJIIJ(awemeLJJJI.getCollectStatus(), awemeLJJIJLIJ);
    }

    public final void LJJJJIZL(boolean z) {
        long j;
        boolean z2;
        int i;
        boolean z3;
        if (!PhotosOptByReviewAB.LIZ().getFlowPageCollectOpt()) {
            return;
        }
        this.p = z;
        DuxImageView duxImageView = this.j;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            duxImageView = null;
        }
        duxImageView.setSelected(z);
        if (z) {
            j = this.o;
            if (this.n == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j++;
            }
        } else {
            j = this.o;
            if (this.n == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                j--;
            }
        }
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            duxTextView2 = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS855S0100000_24(this, 37)));
        if (this.p) {
            i = R.string.__res_0x7f118427;
        } else {
            i = R.string.__res_0x7f118431;
        }
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        view.setContentDescription(context.getString(i, objArr));
    }

    @Override // X.C1EIE
    public final void K(String awemeId, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LJJJJI();
    }
}
