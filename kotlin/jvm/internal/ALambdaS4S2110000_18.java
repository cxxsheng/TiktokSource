package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS4S2110000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2110000_18 aLambdaS4S2110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS4S2110000_18.l2, creativeMobEvent);
        String str = aLambdaS4S2110000_18.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("name", str);
        String str3 = aLambdaS4S2110000_18.s0;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("effect_id", str2);
        creativeMobEvent.appendParam("is_pixel_template", aLambdaS4S2110000_18.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2110000_18 aLambdaS4S2110000_18, Object obj) {
        Object objValueOf;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS4S2110000_18.s0);
        PublicationExamineConfig publicationExamineConfig = (PublicationExamineConfig) aLambdaS4S2110000_18.l2;
        if (publicationExamineConfig != null) {
            objValueOf = Integer.valueOf(publicationExamineConfig.getItemType());
        } else {
            objValueOf = "-2";
        }
        creativeMobEvent.appendParam("type", objValueOf);
        creativeMobEvent.appendParam("error_msg", aLambdaS4S2110000_18.s1);
        if (aLambdaS4S2110000_18.z3) {
            i = 1;
        } else {
            i = 2;
        }
        creativeMobEvent.appendParam("is_success", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2110000_18 aLambdaS4S2110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS4S2110000_18.l2).LIZ();
        eventMapBuilderLIZ.appendParam("is_sync_permitted", aLambdaS4S2110000_18.z3 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("popup_type", aLambdaS4S2110000_18.s1);
        eventMapBuilderLIZ.appendParam("ai_chapter_auto_application_to_status", aLambdaS4S2110000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS4S2110000_18 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r3
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode r0 = r0.getMode()
            if (r0 == 0) goto L4d
            int[] r1 = X.C0T7H.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L4a
            r0 = 2
            if (r1 == r0) goto L47
            r0 = 3
            if (r1 != r0) goto L4d
            java.lang.String r1 = "multi"
        L26:
            java.lang.String r0 = "pack_type"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "produce_method"
            java.lang.String r0 = r2.s1
            r3.appendParam(r1, r0)
            boolean r0 = r2.z3
            int r1 = com.ss.android.ugc.aweme.utils.ObjectExtKt.toInt(r0)
            java.lang.String r0 = "is_success"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "fail_reason"
            java.lang.String r0 = r2.s0
            r3.appendParam(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            java.lang.String r1 = "image"
            goto L26
        L4a:
            java.lang.String r1 = "video"
            goto L26
        L4d:
            java.lang.String r1 = "none"
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S2110000_18.invoke$3(kotlin.jvm.internal.ALambdaS4S2110000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2110000_18(String str, PublicationExamineConfig publicationExamineConfig, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = publicationExamineConfig;
        this.s1 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2110000_18(InfiniPackData infiniPackData, String str, boolean z, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniPackData;
        this.s1 = str;
        this.z3 = z;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2110000_18(ChapterMob chapterMob, boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = chapterMob;
        this.z3 = z;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2110000_18(CreationData creationData, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }
}
