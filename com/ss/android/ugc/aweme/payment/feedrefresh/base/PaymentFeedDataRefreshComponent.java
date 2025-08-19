package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1692790u2k;
import X.InterfaceC1659530tB6;
import X.InterfaceC1692830u2o;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PaymentFeedDataRefreshComponent;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentFeedDataRefreshComponent extends AbsFeedComponent {
    public final String j;
    public final C1692790u2k k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PaymentFeedDataRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            iPaymentServiceLJIILJJIL.LJFF(this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u2k] */
    public PaymentFeedDataRefreshComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "PaymentFeedDataRefreshComponent";
        this.k = new InterfaceC1692830u2o() { // from class: X.0u2k
            @Override // X.InterfaceC1692830u2o
            public final String getEnterFrom() {
                String eventType = feedContext.getFeedParamP().getEventType();
                if (eventType == null) {
                    return "";
                }
                return eventType;
            }

            @Override // X.InterfaceC1692830u2o
            public final void LIZ(List<? extends Aweme> paidData) {
                long j;
                InterfaceC2264641Ddj interfaceC2264641Ddj;
                SeriesStatsStruct seriesStatsStruct;
                String aid;
                String aid2;
                Intrinsics.checkNotNullParameter(paidData, "paidData");
                PaymentFeedDataRefreshComponent paymentFeedDataRefreshComponent = this.LIZ;
                paymentFeedDataRefreshComponent.getClass();
                for (Aweme aweme : paidData) {
                    int awemePosition = paymentFeedDataRefreshComponent.a.feedDataContext().getAwemePosition(aweme.getAid());
                    Aweme item = paymentFeedDataRefreshComponent.a.feedDataContext().getItem(awemePosition);
                    Object objValueOf = null;
                    if (paymentFeedDataRefreshComponent.h) {
                        if (item != null) {
                            aid = item.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme currentAweme = paymentFeedDataRefreshComponent.getCurrentAweme();
                        if (currentAweme != null) {
                            aid2 = currentAweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (!TextUtils.equals(aid, aid2)) {
                        }
                    }
                    if (!C1692510u2I.LIZIZ(item) && awemePosition >= 0) {
                        String str = paymentFeedDataRefreshComponent.j;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(paymentFeedDataRefreshComponent.getEventType());
                        sb.append("][");
                        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                            j = seriesStatsStruct.currentEpisode;
                        } else {
                            j = -1;
                        }
                        sb.append(j);
                        sb.append("]replaceAweme ");
                        sb.append(Log.getStackTraceString(new Throwable()));
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (paymentFeedDataRefreshComponent.getFragment() instanceof InterfaceC1972907hM) {
                            ReplaceResult replaceResultLJIILJJIL = paymentFeedDataRefreshComponent.a.feedDataContext().LJIILJJIL("feed_refresh", aweme, awemePosition);
                            String str2 = paymentFeedDataRefreshComponent.j;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("IReplaceItemListener replaceItem success: ");
                            if (replaceResultLJIILJJIL != null) {
                                objValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                            }
                            sb2.append(objValueOf);
                            ALog.i(str2, StringBuilderCache.release(sb2));
                            AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
                        } else if (paymentFeedDataRefreshComponent.getFragment() instanceof InterfaceC1688750twE) {
                            ActivityResultCaller fragment = paymentFeedDataRefreshComponent.getFragment();
                            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.IDetailPageFragment");
                            IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
                            if ((iBaseListFragmentPanelR2 instanceof InterfaceC2264641Ddj) && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) iBaseListFragmentPanelR2) != null) {
                                objValueOf = Boolean.valueOf(interfaceC2264641Ddj.R8(awemePosition, aweme));
                            }
                            String str3 = paymentFeedDataRefreshComponent.j;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("replaceDetailItems success: ");
                            sb3.append(objValueOf);
                            ALog.i(str3, StringBuilderCache.release(sb3));
                            AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
                        }
                    }
                }
            }

            @Override // X.InterfaceC1692830u2o
            public final List<String> LIZIZ(C1692860u2r refreshParam) {
                String str;
                String str2;
                AlbumInfoStruct albumInfoStruct;
                AlbumInfoStruct albumInfoStruct2;
                Object next;
                Intrinsics.checkNotNullParameter(refreshParam, "refreshParam");
                PaymentFeedDataRefreshComponent paymentFeedDataRefreshComponent = this.LIZ;
                paymentFeedDataRefreshComponent.getClass();
                ArrayList arrayList = new ArrayList();
                List<Aweme> listV3 = paymentFeedDataRefreshComponent.a.feedDataContext().v3();
                int i = refreshParam.LIZIZ;
                if (i == 0) {
                    for (String str3 : refreshParam.LIZLLL) {
                        Iterator<T> it = listV3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (TextUtils.equals(((Aweme) next).getAid(), str3)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Aweme aweme = (Aweme) next;
                        if (aweme != null && !C1692510u2I.LIZIZ(aweme) && !PaymentStatusUtils.INSTANCE.isAwemeInLimitedFree(aweme)) {
                            arrayList.add(str3);
                        }
                    }
                } else if (i == 1) {
                    for (Aweme aweme2 : listV3) {
                        if (C1693080u3D.LJIILL(aweme2) && !C1693090u3E.LJJ(aweme2)) {
                            String aid = aweme2.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            arrayList.add(aid);
                        }
                    }
                } else if (i == 2 && !TextUtils.isEmpty(refreshParam.LIZJ)) {
                    for (Aweme aweme3 : listV3) {
                        LVideoBriefStruct lVideoBriefStruct = aweme3.lvideoBrief;
                        if (lVideoBriefStruct != null && (albumInfoStruct2 = lVideoBriefStruct.albumInfo) != null) {
                            str = albumInfoStruct2.albumId;
                        } else {
                            str = null;
                        }
                        if (TextUtils.equals(str, refreshParam.LIZJ)) {
                            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
                            if (paymentStatusUtils.LJ(aweme3) && !paymentStatusUtils.hasAwemePaid(aweme3)) {
                                String aid2 = aweme3.getAid();
                                if (aid2 == null) {
                                    aid2 = "";
                                }
                                arrayList.add(aid2);
                            }
                        }
                        LVideoBriefStruct lVideoBriefStruct2 = aweme3.lvideoBrief;
                        if (lVideoBriefStruct2 != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                            str2 = albumInfoStruct.albumId;
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.equals(str2, refreshParam.LIZJ) && C1693080u3D.LJIILIIL(aweme3) && !C1693090u3E.LJIJI(aweme3)) {
                            String aid3 = aweme3.getAid();
                            if (aid3 == null) {
                                aid3 = "";
                            }
                            arrayList.add(aid3);
                        }
                    }
                }
                return arrayList;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        IPaymentService iPaymentServiceLJIILJJIL;
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet") && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
            iPaymentServiceLJIILJJIL.LJIIJ(this.k);
        }
    }
}
