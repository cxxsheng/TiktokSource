package com.ss.android.ugc.aweme.aggregation.event;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultiSectionSlideEvent extends CommonMetricsEvent<MultiSectionSlideEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public int LJJJZ;
    public int LJJL;
    public int LJJLI;
    public int LJJLIIIIJ;
    public String LJJLIIIJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJJJJZ;
        if (str != null) {
            LIZLLL("enter_from", str);
        }
        String str2 = this.LJJJJZI;
        if (str2 != null) {
            LIZLLL("enter_method", str2);
        }
        String str3 = this.LJJJLIIL;
        if (str3 != null) {
            LIZLLL("author_id", str3);
        }
        String str4 = this.LJJJLL;
        if (str4 != null) {
            LIZLLL("to_group_id", str4);
        }
        String str5 = this.LJJJLZIJ;
        if (str5 != null) {
            LIZLLL("from_group_id", str5);
        }
        LIZLLL("from_position", String.valueOf(this.LJJJZ));
        LIZLLL("to_position", String.valueOf(this.LJJL));
        LIZLLL("aweme_type", String.valueOf(this.LJJLI));
        LIZLLL("pinch_zoom", String.valueOf(this.LJJLIIIIJ));
        String str6 = this.LJJLIIIJ;
        if (str6 != null) {
            LIZLLL("previous_page", str6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSectionSlideEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJJJJZ = "";
        this.LJJJJZI = "";
        this.LJJJLIIL = "";
        this.LJJJLL = "";
        this.LJJJLZIJ = "";
        this.LJJLIIIJ = "";
    }
}
