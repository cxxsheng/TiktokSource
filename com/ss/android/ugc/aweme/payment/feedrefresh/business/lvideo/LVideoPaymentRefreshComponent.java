package com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo;

import X.C1681230tk6;
import X.C1693080u3D;
import X.C1693170u3M;
import X.C1693220u3R;
import X.C1693640u47;
import X.C1693890u4W;
import X.C1693950u4c;
import X.C1693980u4f;
import X.C1695730u7U;
import X.InterfaceC1659530tB6;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class LVideoPaymentRefreshComponent extends AbsPaymentRefreshComponent {
    public final Lazy N;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LVideoPaymentRefreshComponent";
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[PHI: r4
      0x004b: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String), (r4v3 java.lang.String) binds: [B:3:0x0005, B:5:0x000d, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0LUL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.getCurrentAweme()
            r4 = 0
            if (r5 == 0) goto L4b
            java.lang.String r4 = X.C1695730u7U.LJIIZILJ(r5)
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r5.lvideoBrief
            if (r0 == 0) goto L4b
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L4b
            int r0 = r0.rank
        L15:
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap r3 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.INSTANCE
            long r0 = (long) r0
            boolean r0 = r3.containInPaidMultipleVideo(r4, r0)
            r2 = 1
            if (r0 != 0) goto L4a
            boolean r0 = r3.containInPaidAllContent(r4)
            if (r0 != 0) goto L4a
            java.lang.String r0 = X.C1695730u7U.LJIIL(r5)
            boolean r0 = r3.containInPaidAllContent(r0)
            if (r0 != 0) goto L4a
            if (r5 == 0) goto L4d
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r5.entertainmentProductInfo
            if (r0 == 0) goto L4d
            java.lang.String r1 = r0.productIdStr
            if (r1 == 0) goto L4d
            int r0 = r1.length()
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.LJII()
            java.util.HashSet<java.lang.String> r0 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.LJ
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L4d
        L4a:
            return r2
        L4b:
            r0 = -1
            goto L15
        L4d:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshComponent.LJIIL():boolean");
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLD(C1693980u4f c1693980u4f) {
        C1693950u4c c1693950u4c;
        String strLJIIZILJ = null;
        if ((c1693980u4f instanceof C1693950u4c) && (c1693950u4c = (C1693950u4c) c1693980u4f) != null && c1693950u4c.LIZJ == VideoType.LONG_VIDEO.getType()) {
            String str = c1693950u4c.LIZLLL;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(currentAweme);
            }
            if (Intrinsics.areEqual(str, strLJIIZILJ) && Intrinsics.areEqual(c1693950u4c.LIZIZ, String.valueOf(LJJLIIJ().hashCode()))) {
                ILongVideoPlusService.LIZ.getClass();
                ILongVideoPlusService.Companion.LIZ().LJJIJ(LJJLIIJ(), new ALambdaS844S0100000_13(this, 648));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLFZ(C1693640u47 c1693640u47) {
        C1693890u4W c1693890u4W;
        String strLJIIZILJ = null;
        if ((c1693640u47 instanceof C1693890u4W) && (c1693890u4W = (C1693890u4W) c1693640u47) != null && c1693890u4W.LIZJ == VideoType.LONG_VIDEO.getType() && Intrinsics.areEqual(c1693890u4W.LJ, String.valueOf(LJJLIIJ().hashCode()))) {
            Aweme currentAweme = getCurrentAweme();
            String str = c1693890u4W.LJIIZILJ;
            if (currentAweme != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(currentAweme);
            }
            if (Intrinsics.areEqual(str, strLJIIZILJ)) {
                if (VideoHighLightIdsKt.LIZ(currentAweme) != null && currentAweme != null) {
                    c1693890u4W.LIZIZ = currentAweme.getAid();
                }
                super.LLFZ(c1693640u47);
            }
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            if (!ILongVideoPlusService.Companion.LIZ().LJIILIIL(currentAweme) && C1695730u7U.LJJJJ(currentAweme).length() > 0) {
                DuxToastV2.INSTANCE.LJFF(LJJLIIJ(), new DuxToastContent.DuxToastTextContent("已通过观影券自动解锁免费观看权限"), null, new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 3000, false, false, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLI(C1693640u47 c1693640u47) {
        C1693890u4W c1693890u4W;
        String strLJIIZILJ;
        VideoItemParams videoItemParams;
        String strLJIIZILJ2 = null;
        if ((c1693640u47 instanceof C1693890u4W) && (c1693890u4W = (C1693890u4W) c1693640u47) != null) {
            if (!Intrinsics.areEqual(c1693890u4W.LJI, Boolean.TRUE)) {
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
            if (c1693890u4W.LIZJ == VideoType.LONG_VIDEO.getType() && Intrinsics.areEqual(c1693890u4W.LJ, String.valueOf(LJJLIIJ().hashCode()))) {
                Aweme currentAweme = getCurrentAweme();
                String str = c1693890u4W.LJIIZILJ;
                if (currentAweme != null) {
                    strLJIIZILJ = C1695730u7U.LJIIZILJ(currentAweme);
                } else {
                    strLJIIZILJ = null;
                }
                if (Intrinsics.areEqual(str, strLJIIZILJ) || c1693890u4W.LIZLLL == OrderType.LONG_VIDEO_VIP.getType()) {
                    PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                    int i = c1693890u4W.LIZLLL;
                    String str2 = c1693890u4W.LIZIZ;
                    String str3 = c1693890u4W.LJIIZILJ;
                    List<Integer> list = c1693890u4W.LJFF;
                    String str4 = c1693890u4W.LJIIL;
                    paidContentStatusMap.getClass();
                    PaidContentStatusMap.LJIIJ(i, str2, str3, str4, list);
                    VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(currentAweme);
                    if (videoHighLightIdsLIZ != null && currentAweme != null) {
                        C1693220u3R.LIZJ(currentAweme, Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentAweme)), videoHighLightIdsLIZ.getParentAid());
                        c1693890u4W.LIZIZ = currentAweme.getAid();
                    }
                    ILongVideoPlusService.LIZ.getClass();
                    ILongVideoPlusService.Companion.LIZ().LJJIJ(LJJLIIJ(), new ALambdaS558S0200000_33(this, c1693640u47, 67));
                }
                String str5 = c1693890u4W.LJIIZILJ;
                if (currentAweme != null) {
                    strLJIIZILJ2 = C1695730u7U.LJIIZILJ(currentAweme);
                }
                if (Intrinsics.areEqual(str5, strLJIIZILJ2) && C1695730u7U.LJIIL(currentAweme).length() > 0) {
                    PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
                    int type = OrderType.ALL_CONTENT.getType();
                    String strLJIIL = C1695730u7U.LJIIL(currentAweme);
                    paidContentStatusMap2.getClass();
                    PaidContentStatusMap.LJIIJ(type, null, strLJIIL, null, null);
                }
                C1693890u4W c1693890u4W2 = (C1693890u4W) c1693640u47;
                if (!Intrinsics.areEqual(getEventType(), "homepage_hot") && c1693890u4W2.LJIJ != null) {
                    EventCenter.enqueueEvent(new Event("lvideo.did.pay.event", System.currentTimeMillis(), c1693890u4W2.LJIJ));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVideoPaymentRefreshComponent(InterfaceC1659530tB6 feedContext, C1693170u3M factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 762));
    }
}
