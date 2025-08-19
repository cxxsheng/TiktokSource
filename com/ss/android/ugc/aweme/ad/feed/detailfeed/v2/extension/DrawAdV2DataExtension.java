package com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension;

import X.C0M0H;
import X.C19O5;
import X.C19O6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.DrawLoadMoreStrategyAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DrawAdV2DataExtension extends AbsDrawAdV2DataExtension {
    public static final C19O6 Companion = new Object() { // from class: X.19O6
    };
    public String contextTrace;
    public final C0M0H dataConfig = super.getDetailDataConfig();
    public final Lazy drawAdRewardVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 101));
    public boolean enableLoadMore = true;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2DataExtension", f = "DrawAdV2DataExtension.kt", i = {0, 0, 0, 0, 0}, l = {52}, m = "requestAweme", n = {"this", "isLoadMore", "pullType", "preSendCount", "beginRequestTime"}, s = {"L$0", "Z$0", "I$0", "I$1", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2DataExtension$requestAweme$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public long J$0;
        public Object L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DrawAdV2DataExtension.this.requestAweme(false, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        return this.dataConfig;
    }

    private final C19O5 getDrawAdRewardVM() {
        return (C19O5) this.drawAdRewardVM$delegate.getValue();
    }

    private final void tryUpdateDataConfig(int i) {
        if (i >= 0) {
            this.dataConfig.LIZIZ = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setContextTrace(String str) {
        if (AwemeRawAdExtensions.LJIIZILJ(str)) {
            ((AdDetailFeedParam) getFeedParam()).setContextTrace(str);
            this.contextTrace = str;
        }
    }

    private final boolean shouldLoadMore(ArrayList<Aweme> arrayList) {
        long jLongValue;
        JSONObject logExtraJSONObject;
        Object objCreateFailure;
        Integer numValueOf = Integer.valueOf(arrayList.size());
        if (numValueOf.intValue() <= 0) {
            return false;
        }
        int iIntValue = numValueOf.intValue();
        Iterator<Aweme> it = arrayList.iterator();
        long j = 0;
        while (it.hasNext()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(it.next());
            if (awemeRawAdLIZIZ != null && (logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject()) != null) {
                try {
                    objCreateFailure = Long.valueOf(JSONObjectProtectorUtils.getLong(logExtraJSONObject, "pigeonNum"));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.det2.v2.ext1.dra34", "shouldLoadMore", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = 0L;
                }
                jLongValue = ((Number) objCreateFailure).longValue();
            } else {
                jLongValue = 0;
            }
            j += jLongValue;
        }
        double d = (j / iIntValue) / 100000.0d;
        Lazy lazy = DrawLoadMoreStrategyAb.LIZ;
        if (d >= ((Number) DrawLoadMoreStrategyAb.LIZ.getValue()).doubleValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e9  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion] */
    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object requestAweme(boolean r27, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2DataExtension.requestAweme(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
