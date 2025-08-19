package kotlin.jvm.internal;

import X.C1223030hp4;
import X.C1696070u82;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.api.StoryFeedResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.preload.FeedFreeBtnPreload;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class ALambdaS31S2000000_33 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S2000000_33 aLambdaS31S2000000_33, Object obj) {
        Lazy lazy = FeedFreeBtnPreload.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source = ");
        sb.append(aLambdaS31S2000000_33.s1);
        sb.append("  aid = ");
        sb.append(aLambdaS31S2000000_33.s0);
        sb.append(" preload free failed ");
        sb.append(((Throwable) obj).getMessage());
        FeedFreeBtnPreload.LIZIZ(StringBuilderCache.release(sb));
        FeedFreeBtnPreload.LIZJ = "";
        FeedFreeBtnPreload.LIZLLL = "";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S2000000_33 aLambdaS31S2000000_33, Object obj) throws JSONException {
        Object rawResponse;
        int statusCode;
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse.ServerTimeExtra serverTimeExtra2;
        Throwable th = (Throwable) obj;
        String str2 = null;
        if (th instanceof ApiServerException) {
            rawResponse = ((ApiServerException) th).getRawResponse();
            statusCode = ((ApiException) th).getErrorCode();
        } else {
            rawResponse = null;
            if (th instanceof CronetIOException) {
                statusCode = ((CronetIOException) th).getStatusCode();
            } else {
                statusCode = 0;
            }
        }
        String str3 = aLambdaS31S2000000_33.s0;
        String str4 = aLambdaS31S2000000_33.s1;
        Integer numValueOf = Integer.valueOf(statusCode);
        boolean z = rawResponse instanceof StoryFeedResponse;
        if (z && (serverTimeExtra2 = ((BaseResponse) rawResponse).extra) != null) {
            str = serverTimeExtra2.logid;
        } else {
            str = null;
        }
        C1223030hp4.LIZIZ(2, str3, numValueOf, "response", str4, str, null);
        String str5 = aLambdaS31S2000000_33.s0;
        String str6 = aLambdaS31S2000000_33.s1;
        Integer numValueOf2 = Integer.valueOf(statusCode);
        if (z && (serverTimeExtra = ((BaseResponse) rawResponse).extra) != null) {
            str2 = serverTimeExtra.logid;
        }
        C1223030hp4.LIZ(2, str5, numValueOf2, "response", str6, str2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S2000000_33 aLambdaS31S2000000_33, Object obj) {
        Aweme aweme;
        String aid;
        FeedFreeBtnPreload.LIZJ = "";
        FeedFreeBtnPreload.LIZLLL = "";
        List<Aweme> list = ((PlayletList) obj).awemeList;
        if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source = ");
            sb.append(aLambdaS31S2000000_33.s1);
            sb.append("  aid = ");
            sb.append(aLambdaS31S2000000_33.s0);
            sb.append(" preload free success");
            FeedFreeBtnPreload.LIZIZ(StringBuilderCache.release(sb));
            FeedFreeBtnPreload.LJ.put(aLambdaS31S2000000_33.s0, new C1696070u82(aweme, aid, aLambdaS31S2000000_33.s1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS31S2000000_33 r15, java.lang.Object r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S2000000_33.invoke$1(kotlin.jvm.internal.ALambdaS31S2000000_33, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS31S2000000_33(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S2000000_33.<init>(java.lang.String, java.lang.String, int):void");
    }
}
