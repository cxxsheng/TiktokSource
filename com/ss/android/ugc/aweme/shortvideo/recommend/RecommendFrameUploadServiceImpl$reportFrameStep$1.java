package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C019K;
import X.C0SHE;
import X.C0TRM;
import X.C709520Rlb;
import X.C715470RvC;
import X.C731250SfY;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl$reportFrameStep$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $costTime;
    public final /* synthetic */ String $step;
    public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$reportFrameStep$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, long j, String str) {
        super(1);
        this.this$0 = recommendFrameUploadServiceImpl;
        this.$costTime = j;
        this.$step = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        int size;
        C0SHE c0she;
        ArrayList<String> arrayList;
        List<C715470RvC> list;
        String str5;
        C709520Rlb c709520Rlb;
        C709520Rlb c709520Rlb2;
        C709520Rlb c709520Rlb3;
        C709520Rlb c709520Rlb4;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C0SHE c0she2 = this.this$0.LJIIIIZZ;
        String str6 = "";
        if (c0she2 == null || (c709520Rlb4 = c0she2.LIZLLL) == null || (str = c709520Rlb4.LIZ) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("content_type", str);
        C0SHE c0she3 = this.this$0.LJIIIIZZ;
        if (c0she3 == null || (c709520Rlb3 = c0she3.LIZLLL) == null || (str2 = c709520Rlb3.LIZIZ) == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("content_source", str2);
        C0SHE c0she4 = this.this$0.LJIIIIZZ;
        if (c0she4 == null || (c709520Rlb2 = c0she4.LIZLLL) == null || (str3 = c709520Rlb2.LIZJ) == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("enter_from", str3);
        C0SHE c0she5 = this.this$0.LJIIIIZZ;
        if (c0she5 != null && (c709520Rlb = c0she5.LIZLLL) != null) {
            i = c709520Rlb.LIZLLL;
        } else {
            i = -1;
        }
        creativeMobEvent.appendParam("aweme_type", i);
        C731250SfY c731250SfY = this.this$0.LJIIJJI;
        if (c731250SfY == null || (str4 = c731250SfY.LIZIZ) == null) {
            str4 = "";
        }
        creativeMobEvent.appendParam("local_uri", str4);
        C731250SfY c731250SfY2 = this.this$0.LJIIJJI;
        if (c731250SfY2 != null && (str5 = c731250SfY2.LIZ) != null) {
            str6 = str5;
        }
        creativeMobEvent.appendParam("server_uri", str6);
        C0SHE c0she6 = this.this$0.LJIIIIZZ;
        boolean z = false;
        if (c0she6 != null && (list = c0she6.LIZ) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        creativeMobEvent.appendParam("source_media_size", size);
        creativeMobEvent.appendParam("cost_time", this.$costTime);
        creativeMobEvent.appendParam("is_login", Boolean.valueOf(CreativeLoginDSLKt.LJFF()));
        creativeMobEvent.appendParam("frame_count", this.this$0.LIZLLL);
        creativeMobEvent.appendParam("step", this.$step);
        this.this$0.getClass();
        creativeMobEvent.appendParam("is_local_alg", Boolean.valueOf(!C0TRM.LJI()));
        creativeMobEvent.appendParam("zip_size", this.this$0.LJ / 1024);
        if (Intrinsics.areEqual(this.$step, "extract")) {
            if (C019K.LIZ() && (c0she = this.this$0.LJIIIIZZ) != null && (arrayList = c0she.LJI) != null && (!arrayList.isEmpty())) {
                z = true;
            }
            creativeMobEvent.appendParam("reuse_record_frame", Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }
}
