package com.ss.android.ugc.aweme.router;

import X.InterfaceC2249151Ctq;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes45.dex */
public final class ChallengeDetailCompatRouterOpen implements InterfaceC2249151Ctq {
    public static final ChallengeDetailCompatRouterOpen a = new ChallengeDetailCompatRouterOpen();

    @Override // X.InterfaceC2249151Ctq
    public final String redirect(String str) {
        Uri uri;
        String queryParameter;
        if (str == null || (queryParameter = (uri = Uri.parse(str)).getQueryParameter("cid")) == null || queryParameter.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://challenge/detail/");
        sb.append(queryParameter);
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(queryParameterNames), AFLambdaS356S0000000_4.get$arr$(549))) {
            builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
