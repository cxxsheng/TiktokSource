package com.ss.android.ugc.aweme.payment.feedrefresh.business.normal;

import X.C0G0D;
import X.C1681230tk6;
import X.C1693080u3D;
import X.C1693190u3O;
import X.C1693640u47;
import X.C1693980u4f;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class NormalPaymentRefreshComponent extends AbsPaymentRefreshComponent {
    public final Lazy N;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NormalPaymentRefreshComponent";
    }

    @Override // X.C0LUL
    public final C1681230tk6 LJJIIJZLJL() {
        return (C1681230tk6) this.N.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLILIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme)) {
            return false;
        }
        return true;
    }

    @Override // X.C0LUL
    public final boolean LJIIL() {
        String aid;
        Aweme currentAweme = getCurrentAweme();
        Boolean boolValueOf = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            boolValueOf = Boolean.valueOf(C1693080u3D.LJIJ(currentAweme2));
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            return PaidContentStatusMap.INSTANCE.getPaidVip();
        }
        return PaidContentStatusMap.INSTANCE.containInPaidSingleVideo(aid);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme) || !this.j.LJIIIIZZ(getCurrentAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLD(C1693980u4f c1693980u4f) {
        String aid;
        if (c1693980u4f != null && c1693980u4f.LIZJ == VideoType.AWEME.getType()) {
            String str = c1693980u4f.LIZ;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                super.LLD(c1693980u4f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLFZ(C1693640u47 c1693640u47) {
        String aid;
        if (c1693640u47 != null && Intrinsics.areEqual(c1693640u47.LJ, String.valueOf(LJJLIIJ().hashCode())) && c1693640u47.LIZJ == VideoType.AWEME.getType() && (c1693640u47.LIZLLL == OrderType.SINGLE_VIDEO.getType() || c1693640u47.LIZLLL == OrderType.OPEN_VIP.getType())) {
            String str = c1693640u47.LIZIZ;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                super.LLFZ(c1693640u47);
            }
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLI(C1693640u47 c1693640u47) {
        VideoItemParams videoItemParams;
        if (c1693640u47 != null && Intrinsics.areEqual(c1693640u47.LJ, String.valueOf(LJJLIIJ().hashCode())) && c1693640u47.LIZJ == VideoType.AWEME.getType()) {
            String aid = null;
            if (!Intrinsics.areEqual(c1693640u47.LJI, Boolean.TRUE)) {
                Disposable disposable = PaymentMonitor.LIZ;
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    videoItemParams = currentViewHolderP.getVideoItemParams();
                } else {
                    videoItemParams = null;
                }
                PaymentMonitor.LJIIL(null, videoItemParams, c1693640u47, null);
                FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                if (fragmentActivityLJJLIIJ != null) {
                    DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
                }
            }
            if (c1693640u47.LIZLLL == OrderType.SINGLE_VIDEO.getType() || c1693640u47.LIZLLL == OrderType.OPEN_VIP.getType()) {
                String str = c1693640u47.LIZIZ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    aid = currentAweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    super.LLI(c1693640u47);
                }
            }
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            int i = c1693640u47.LIZLLL;
            String str2 = c1693640u47.LIZIZ;
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LJIIJ(i, str2, null, null, null);
            if (c1693640u47.LIZLLL == OrderType.OPEN_VIP.getType()) {
                PaidContentStatusMap.LJII();
                PaidContentStatusMap.LJFF = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Boolean boolValueOf;
        FragmentActivity nullableActivity;
        List<ItemEntRightDetail> list;
        List<ItemEntRightDetail> list2;
        boolean z;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        ItemEntRightInfo itemEntRightInfo = currentAweme.entRightInfo;
        Boolean boolValueOf2 = null;
        boolean z2 = true;
        if (itemEntRightInfo != null && (list2 = itemEntRightInfo.entRights) != null) {
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } else {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((ItemEntRightDetail) it.next()).rightType == EntRightType.CHARGE.getValue()) {
                        z = true;
                        break;
                    }
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            boolValueOf = null;
        }
        ItemEntRightInfo itemEntRightInfo2 = currentAweme.entRightInfo;
        if (itemEntRightInfo2 != null && (list = itemEntRightInfo2.entRights) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                z2 = false;
                boolValueOf2 = Boolean.valueOf(z2);
            } else {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((ItemEntRightDetail) it2.next()).rightType == EntRightType.IAP_VIP_MEMBER.getValue()) {
                        break;
                    }
                }
                z2 = false;
                boolValueOf2 = Boolean.valueOf(z2);
            }
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool) && Intrinsics.areEqual(boolValueOf2, bool) && (nullableActivity = getNullableActivity()) != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            String string = nullableActivity.getString(R.string.__res_0x7f116654);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxToastV2.LJFF(nullableActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalPaymentRefreshComponent(InterfaceC1659530tB6 feedContext, C1693190u3O factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 764));
    }
}
