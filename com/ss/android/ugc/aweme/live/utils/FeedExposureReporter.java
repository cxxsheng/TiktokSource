package com.ss.android.ugc.aweme.live.utils;

import Y.AConsumerS109S0100000_22;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.api.IFeedReportUplinkApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedExposureReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(952));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0T82] */
    public static void LIZIZ(final long j, final String enterFrom) {
        Observable<Unit> observableSubscribeOn;
        Observable<Unit> observableObserveOn;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IFeedReportUplinkApi iFeedReportUplinkApi = (IFeedReportUplinkApi) LIZ.getValue();
        if (iFeedReportUplinkApi != 0) {
            final String str = "live_cell";
            Observable<Unit> observableReportExposure = iFeedReportUplinkApi.reportExposure(new Object(j, enterFrom, str) { // from class: X.0T82

                @SerializedName("room_id")
                public long LIZ;

                @SerializedName("enter_from")
                public String LIZIZ;

                @SerializedName("enter_method")
                public String LIZJ;

                {
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(str, "enterMethod");
                    this.LIZ = j;
                    this.LIZIZ = enterFrom;
                    this.LIZJ = str;
                }
            });
            if (observableReportExposure != null && (observableSubscribeOn = observableReportExposure.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(239), 236), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(ReportExperiment.MASK_REPORT), 236));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.03WQ] */
    public static void LIZ(long j, long j2, final String enterFrom, long j3, boolean z) {
        Observable<Unit> observableSubscribeOn;
        Observable<Unit> observableObserveOn;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IFeedReportUplinkApi iFeedReportUplinkApi = (IFeedReportUplinkApi) LIZ.getValue();
        if (iFeedReportUplinkApi != 0) {
            final Long lValueOf = Long.valueOf(j);
            final Long lValueOf2 = Long.valueOf(j2);
            final Long lValueOf3 = Long.valueOf(j3);
            final String str = "live_cell";
            Observable<Unit> observableReportBrowse = iFeedReportUplinkApi.reportBrowse(new Object(lValueOf, lValueOf2, lValueOf3, enterFrom, str) { // from class: X.03WQ

                @SerializedName("room_id")
                public Long LIZ;

                @SerializedName("type")
                public Long LIZIZ;

                @SerializedName("duration")
                public Long LIZJ;

                @SerializedName("enter_from")
                public String LIZLLL;

                @SerializedName("enter_method")
                public String LJ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C03WQ)) {
                        return false;
                    }
                    C03WQ c03wq = (C03WQ) obj;
                    return Intrinsics.areEqual(this.LIZ, c03wq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03wq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03wq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03wq.LIZLLL) && Intrinsics.areEqual(this.LJ, c03wq.LJ);
                }

                public final int hashCode() {
                    Long l = this.LIZ;
                    int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
                    Long l2 = this.LIZIZ;
                    int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
                    Long l3 = this.LIZJ;
                    int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
                    String str2 = this.LIZLLL;
                    int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.LJ;
                    return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FeedBrowseInfo(roomId=");
                    sb.append(this.LIZ);
                    sb.append(", type=");
                    sb.append(this.LIZIZ);
                    sb.append(", duration=");
                    sb.append(this.LIZJ);
                    sb.append(", enterFrom=");
                    sb.append(this.LIZLLL);
                    sb.append(", enterMethod=");
                    sb.append(this.LJ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = lValueOf;
                    this.LIZIZ = lValueOf2;
                    this.LIZJ = lValueOf3;
                    this.LIZLLL = enterFrom;
                    this.LJ = str;
                }
            }, z);
            if (observableReportBrowse != null && (observableSubscribeOn = observableReportBrowse.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(237), 236), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(238), 236));
            }
        }
    }
}
