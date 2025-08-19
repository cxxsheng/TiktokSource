package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3112000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public int i6;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3112000_9 aLambdaS0S3112000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S3112000_9.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S3112000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S3112000_9.l3));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S3112000_9.l3));
        int i = 1;
        if (aLambdaS0S3112000_9.i6 + aLambdaS0S3112000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S3112000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S3112000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S3112000_9.s1);
        creativeMobEvent.appendParam("is_subtitle", "0");
        creativeMobEvent.appendParam("to_status", aLambdaS0S3112000_9.s2);
        creativeMobEvent.appendParam("change_method", aLambdaS0S3112000_9.s0);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S3112000_9.z4 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3112000_9 aLambdaS0S3112000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S3112000_9.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S3112000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S3112000_9.l3));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S3112000_9.l3));
        int i = 1;
        if (aLambdaS0S3112000_9.i6 + aLambdaS0S3112000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S3112000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S3112000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S3112000_9.s0);
        creativeMobEvent.appendParam("is_subtitle", "0");
        creativeMobEvent.appendParam("text_template_id", aLambdaS0S3112000_9.s2);
        creativeMobEvent.appendParam("template_tab", aLambdaS0S3112000_9.s1);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S3112000_9.z4 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3112000_9 aLambdaS0S3112000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S3112000_9.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S3112000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S3112000_9.l3));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S3112000_9.l3));
        int i = 1;
        if (aLambdaS0S3112000_9.i6 + aLambdaS0S3112000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S3112000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S3112000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S3112000_9.s0);
        creativeMobEvent.appendParam("is_subtitle", "0");
        creativeMobEvent.appendParam("text_template_id", aLambdaS0S3112000_9.s2);
        creativeMobEvent.appendParam("template_tab", aLambdaS0S3112000_9.s1);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S3112000_9.z4 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S3112000_9(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, int r4, int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, int r10) {
        /*
            r2 = this;
            r2.$t = r10
            if (r10 == 0) goto L18
            r1 = r2
            r1.l3 = r3
            r1.i6 = r4
            r1.i5 = r5
            r1.s0 = r6
            r1.s2 = r7
            r1.s1 = r8
            r1.z4 = r9
            r0 = 1
        L14:
            r1.<init>(r0)
            return
        L18:
            r1 = r2
            r1.l3 = r3
            r1.i6 = r4
            r1.i5 = r5
            r1.s1 = r6
            r1.s2 = r7
            r1.s0 = r8
            r1.z4 = r9
            r0 = 1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S3112000_9.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, int, int, java.lang.String, java.lang.String, java.lang.String, boolean, int):void");
    }
}
