package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature;

import X.AbstractC8318036r;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class ShareVideoLogLogicFeatures implements LogLogicFeatures {
    public static ShareVideoLogLogicFeatures LIZIZ() {
        return new ShareVideoLogLogicFeatures();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC8318036r[]{new AbstractC8318036r() { // from class: X.0371
            public final String b = "share_video_success";
            public final AnonymousClass0370 c = new AbstractC8302036b() { // from class: X.0370
            };
            public final String d = "share_to_uid";

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
            public final List<OperatorConfig> LJIIIIZZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("list_combine", null));
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                String strOptString = jSONObject.optString("to_user_id");
                if (strOptString == null || StringsKt__StringsKt.isBlank(strOptString)) {
                    String strOptString2 = jSONObject.optString("conversation_id");
                    if (strOptString2 == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("-1:");
                    sb.append(strOptString2);
                    strOptString = StringBuilderCache.release(sb);
                }
                AnonymousClass0370 anonymousClass0370 = this.c;
                String strOptString3 = jSONObject.optString("enter_from");
                if (strOptString3 == null) {
                    return;
                }
                anonymousClass0370.LIZIZ = strOptString3;
                AnonymousClass0370 anonymousClass03702 = this.c;
                String strOptString4 = jSONObject.optString("group_id");
                if (strOptString4 == null) {
                    return;
                }
                anonymousClass03702.LIZJ = strOptString4;
                ConcurrentLinkedDeque concurrentLinkedDeque = new ConcurrentLinkedDeque();
                concurrentLinkedDeque.add(strOptString);
                this.a.LIZ(concurrentLinkedDeque);
            }
        }, new AbstractC8318036r() { // from class: X.036K
            public final String b = "share_video_success";
            public final C036L c = new AbstractC8302036b() { // from class: X.036L
            };
            public final String d = "share_ts";

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) {
                String strOptString;
                C036L c036l = this.c;
                if (jSONObject != null && (strOptString = jSONObject.optString("enter_from")) != null) {
                    c036l.LIZIZ = strOptString;
                    C036L c036l2 = this.c;
                    String strOptString2 = jSONObject.optString("group_id");
                    if (strOptString2 == null) {
                        return;
                    }
                    c036l2.LIZJ = strOptString2;
                    this.a.LIZ(Long.valueOf(j));
                }
            }
        }});
    }
}
