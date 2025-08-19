package com.ss.android.ugc.aweme.payment.feedrefresh.business.mix;

import X.C1681050tjo;
import X.C1681230tk6;
import X.C1692890u2u;
import X.C1693080u3D;
import X.C1693200u3P;
import X.C1693640u47;
import X.C1693810u4O;
import X.C1693930u4a;
import X.C1693960u4d;
import X.C1693980u4f;
import X.C1695390u6w;
import X.C19892812lf;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentMultipleOrderRefresh;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentPreviewAutoOpenPageOptAB;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.PreviewConfig;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixPaymentRefreshComponent extends AbsPaymentRefreshComponent {
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public long f11525O;
    public long P;
    public long Q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MixPaymentRefreshComponent";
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

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme) || !this.j.LJIIIIZZ(getCurrentAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        ContentChargeStruct contentChargeStruct;
        PreviewConfig previewConfig;
        IAwemeService iAwemeServiceLJIJI;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        super.LJIIIZ();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && this.j.LIZLLL(currentAweme) && !this.j.LIZIZ(currentAweme) && (contentChargeStruct = currentAweme.chargeInfo) != null && (previewConfig = contentChargeStruct.previewConfig) != null && Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "compilation_play") && !contentChargeStruct.hasPaid) {
            if (((!previewConfig.isPreview && previewConfig.disableReason != 0) || ((iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.LJ(currentAweme))) && (mixInfo = currentAweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && mixStatisStruct.currentEpisode == 1) {
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    currentViewHolderP.onViewHolderSelected(LJJLIL());
                }
                LLILZLL(currentAweme);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    @Override // X.C0LUL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.getCurrentAweme()
            r1 = 0
            if (r5 == 0) goto L2c
            java.lang.String r4 = r5.getMixId()
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r5.getMixInfo()
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
            if (r0 == 0) goto L2d
            long r2 = r0.currentEpisode
        L17:
            boolean r0 = X.C1693080u3D.LJIJ(r5)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L1f:
            boolean r0 = X.C0G0D.LIZLLL(r1)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap r0 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.INSTANCE
            boolean r0 = r0.getPaidVip()
            return r0
        L2c:
            r4 = r1
        L2d:
            r2 = -1
            if (r5 == 0) goto L1f
            goto L17
        L32:
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap r1 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.INSTANCE
            boolean r0 = r1.containInPaidMultipleVideo(r4, r2)
            if (r0 != 0) goto L42
            boolean r0 = r1.containInPaidAllContent(r4)
            if (r0 != 0) goto L42
            r0 = 0
            return r0
        L42:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.business.mix.MixPaymentRefreshComponent.LJIIL():boolean");
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent
    public final void LLILZIL() {
        BaseListFragmentPanel baseListFragmentPanel;
        MixStatisStruct mixStatisStruct;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && this.j.LIZLLL(currentAweme) && Intrinsics.areEqual(getEventType(), "compilation_play") && FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
            this.f11525O = this.P;
            long j = -1;
            this.P = -1L;
            if (this.j.LJIIJJI(currentAweme) && !LJIIL() && this.j.LJIIIIZZ(currentAweme)) {
                MixStruct mixInfo = currentAweme.getMixInfo();
                if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                    j = mixStatisStruct.currentEpisode;
                }
                boolean z = true;
                if (this.a.feedPlayerContext().LJIJI(currentAweme)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(j);
                    sb.append("]tryResume");
                    LLIILZL(StringBuilderCache.release(sb));
                    this.a.feedPlayerContext().LJJIL(currentAweme);
                } else if (!this.a.feedPlayerContext().LJIJJLI(currentAweme)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(j);
                    sb2.append("]tryPlay");
                    LLIILZL(StringBuilderCache.release(sb2));
                    this.a.feedPlayerContext().LJJIJL(currentAweme, true, this.a.getCurrentViewHolderP());
                }
                if (this.Q != j - 1) {
                    z = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('[');
                sb3.append(j);
                sb3.append("]startPrepare[");
                sb3.append(this.Q);
                sb3.append("]: isUp: ");
                sb3.append(z);
                sb3.append("; videoPlayAction: ");
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                Integer numValueOf = null;
                if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
                    numValueOf = Integer.valueOf(baseListFragmentPanel.getVideoPlayAction());
                }
                sb3.append(numValueOf);
                sb3.append("(down=1)");
                LLIILZL(StringBuilderCache.release(sb3));
                this.a.feedPlayerContext().LJJIIZI(C19892812lf.LJI, z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LJZI(C1681050tjo result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result.LJ, Boolean.TRUE)) {
            return;
        }
        super.LJZI(result);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLD(C1693980u4f c1693980u4f) {
        C1693960u4d c1693960u4d;
        String mixId = null;
        if ((c1693980u4f instanceof C1693960u4d) && (c1693960u4d = (C1693960u4d) c1693980u4f) != null && c1693960u4d.LIZJ == VideoType.MIX.getType()) {
            String str = c1693960u4d.LIZLLL;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                mixId = currentAweme.getMixId();
            }
            if (Intrinsics.areEqual(str, mixId)) {
                super.LLD(c1693980u4f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLII(String str) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        C1692890u2u.LJIIZILJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame, delayPauseAid: ");
        sb.append(C1692890u2u.LJIJ);
        sb.append(", set lastPlayAid: ");
        sb.append(str);
        LLIILZL(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(C1692890u2u.LJIJ, str)) {
            C1692890u2u.LJIILLIIL = true;
            this.a.feedPlayerContext().LJJIJIL(currentAweme, false);
            C1692890u2u.LJIJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void onResumePlay(String str) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        C1692890u2u.LJIIZILJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay, delayPauseAid: ");
        sb.append(C1692890u2u.LJIJ);
        sb.append(", set lastPlayAid: ");
        sb.append(str);
        LLIILZL(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(C1692890u2u.LJIJ, str)) {
            C1692890u2u.LJIILLIIL = true;
            this.a.feedPlayerContext().LJJIJIL(currentAweme, false);
            C1692890u2u.LJIJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLFZ(C1693640u47 c1693640u47) {
        C1693930u4a c1693930u4a;
        String aid;
        String aid2;
        String mixId;
        String aid3 = null;
        if (c1693640u47 instanceof C1693930u4a) {
            c1693930u4a = (C1693930u4a) c1693640u47;
        } else {
            c1693930u4a = null;
        }
        if (c1693930u4a != null) {
            if (Intrinsics.areEqual(c1693930u4a.LJ, String.valueOf(LJJLIIJ().hashCode())) && c1693930u4a.LIZJ == VideoType.MIX.getType()) {
                String str = c1693930u4a.LJIIZILJ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    mixId = currentAweme.getMixId();
                } else {
                    mixId = null;
                }
                if (Intrinsics.areEqual(str, mixId)) {
                    super.LLFZ(c1693640u47);
                }
            }
            if (Intrinsics.areEqual(c1693930u4a.LJ, String.valueOf(LJJLIIJ().hashCode()))) {
                String str2 = c1693930u4a.LIZIZ;
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid = currentAweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str2, aid)) {
                    if (FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
                        LLILZIL();
                    } else if (!FeedPaymentPreviewAutoOpenPageOptAB.LIZ() && C1692890u2u.LJIIIZ.contains(this.a.getFeedParamP().getEventType()) && C1692890u2u.LJIILLIIL) {
                        String str3 = c1693930u4a.LIZIZ;
                        Aweme currentAweme3 = getCurrentAweme();
                        if (currentAweme3 != null) {
                            aid2 = currentAweme3.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(str3, aid2)) {
                            C1692890u2u.LJIILLIIL = false;
                            this.a.feedPlayerContext().LJJIL(getCurrentAweme());
                        }
                    }
                }
            }
            DeliveryResponse deliveryResponseLIZ = C1695390u6w.LIZ(c1693640u47);
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                Aweme currentAweme4 = getCurrentAweme();
                if (currentAweme4 != null) {
                    aid3 = currentAweme4.getAid();
                }
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid3, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LJIIL(deliveryResponseLIZ);
                }
            }
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLI(C1693640u47 c1693640u47) {
        C1693930u4a c1693930u4a;
        String mixId;
        VideoItemParams videoItemParams;
        String aid = null;
        if ((c1693640u47 instanceof C1693930u4a) && (c1693930u4a = (C1693930u4a) c1693640u47) != null) {
            if (Intrinsics.areEqual(c1693930u4a.LJ, String.valueOf(LJJLIIJ().hashCode())) && c1693930u4a.LIZJ == VideoType.MIX.getType()) {
                Boolean bool = c1693930u4a.LJI;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    if (!TextUtils.isEmpty(c1693640u47.LIZIZ)) {
                        Disposable disposable = PaymentMonitor.LIZ;
                        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                        if (currentViewHolderP != null) {
                            videoItemParams = currentViewHolderP.getVideoItemParams();
                        } else {
                            videoItemParams = null;
                        }
                        PaymentMonitor.LJIIL(null, videoItemParams, c1693640u47, null);
                    }
                    FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                    if (fragmentActivityLJJLIIJ != null) {
                        DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
                    }
                }
                String str = c1693930u4a.LJIIZILJ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    mixId = currentAweme.getMixId();
                } else {
                    mixId = null;
                }
                if (Intrinsics.areEqual(str, mixId)) {
                    String eventType = this.a.getFeedParamP().getEventType();
                    if ((!FeedPaymentMultipleOrderRefresh.LIZ() || !C1693810u4O.LIZ(c1693930u4a.LIZLLL) || !Intrinsics.areEqual(eventType, "compilation_play")) && !Intrinsics.areEqual(c1693930u4a.LJI, bool2)) {
                        super.LLI(c1693930u4a);
                    }
                }
                PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                int i = c1693930u4a.LIZLLL;
                String str2 = c1693930u4a.LIZIZ;
                String str3 = c1693930u4a.LJIIZILJ;
                List<Integer> list = c1693930u4a.LJFF;
                paidContentStatusMap.getClass();
                PaidContentStatusMap.LJIIJ(i, str2, str3, null, list);
                if (c1693930u4a.LIZLLL == OrderType.OPEN_VIP.getType()) {
                    PaidContentStatusMap.LJII();
                    PaidContentStatusMap.LJFF = true;
                }
            }
            DeliveryResponse deliveryResponseLIZ = C1695390u6w.LIZ(c1693640u47);
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid = currentAweme2.getAid();
                }
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LJIIL(deliveryResponseLIZ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Long lValueOf;
        Boolean boolValueOf;
        FragmentActivity nullableActivity;
        List<ItemEntRightDetail> list;
        List<ItemEntRightDetail> list2;
        boolean z;
        MixStatisStruct mixStatisStruct;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        MixStruct mixInfo = currentAweme.getMixInfo();
        Boolean boolValueOf2 = null;
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("]onPageSelected");
        LLIILZL(StringBuilderCache.release(sb));
        ItemEntRightInfo itemEntRightInfo = currentAweme.entRightInfo;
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
    public MixPaymentRefreshComponent(InterfaceC1659530tB6 feedContext, C1693200u3P factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 763));
        this.f11525O = -1L;
        this.P = -1L;
        this.Q = -1L;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        long j;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct2;
        if (!super.checkCanPlay(aweme, i)) {
            return false;
        }
        if (!this.j.LIZLLL(aweme)) {
            return true;
        }
        Aweme currentAweme = getCurrentAweme();
        long j2 = -1;
        if (currentAweme != null && (mixInfo2 = currentAweme.getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
            j = mixStatisStruct2.currentEpisode;
        } else {
            j = -1;
        }
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            j2 = mixStatisStruct.currentEpisode;
        }
        if (Intrinsics.areEqual(getEventType(), "compilation_play") && FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last[");
            sb.append(this.f11525O);
            sb.append("], current[");
            sb.append(this.P);
            sb.append("], realAweme[");
            sb.append(j);
            sb.append("], checkAweme[");
            sb.append(j2);
            sb.append(']');
            LLIILZL(StringBuilderCache.release(sb));
            if (this.f11525O != j && this.j.LJIIJJI(aweme) && !LJIIL() && this.j.LJIIIIZZ(aweme)) {
                this.P = j;
            }
            if (this.P == j) {
                LLIIZ(aweme, "auto open payment page", false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(j);
                sb2.append("]checkCanPlay[");
                sb2.append(j2);
                sb2.append("], ");
                sb2.append(i);
                sb2.append(", false");
                LLIILZL(StringBuilderCache.release(sb2));
                if (j2 != j) {
                    this.Q = j2;
                }
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(j);
            sb3.append("]checkCanPlay[");
            sb3.append(j2);
            sb3.append("], ");
            sb3.append(i);
            sb3.append(", true");
            LLIILZL(StringBuilderCache.release(sb3));
        }
        return true;
    }
}
