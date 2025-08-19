package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S5100000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S5100000_18 aLambdaS1S5100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS1S5100000_18.l5, creativeMobEvent);
        creativeMobEvent.appendParam("is_note", 1);
        String str = aLambdaS1S5100000_18.s2;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        String str3 = aLambdaS1S5100000_18.s3;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("template_name", str3);
        String str4 = aLambdaS1S5100000_18.s4;
        if (str4 == null) {
            str4 = "";
        }
        creativeMobEvent.appendParam("template_type", str4);
        String str5 = aLambdaS1S5100000_18.s1;
        if (str5 == null) {
            str5 = "";
        }
        creativeMobEvent.appendParam("template_recommend_type", str5);
        String str6 = aLambdaS1S5100000_18.s0;
        if (str6 != null) {
            str2 = str6;
        }
        creativeMobEvent.appendParam("is_cutout_template", str2);
        creativeMobEvent.appendParam("has_multi_photo_template", CreationReviewerExtKt.LLILLIZIL((CreationData) aLambdaS1S5100000_18.l5) ? 1 : 0);
        creativeMobEvent.appendParam("is_aigc_photo_template", CreationReviewerExtKt.LLILLJJLI((CreationData) aLambdaS1S5100000_18.l5) ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S5100000_18 aLambdaS1S5100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS1S5100000_18.l5, creativeMobEvent);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS1S5100000_18.s1);
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS1S5100000_18.l5) ? 1 : 0);
        String str = aLambdaS1S5100000_18.s2;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        String str3 = aLambdaS1S5100000_18.s3;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("template_name", str3);
        String str4 = aLambdaS1S5100000_18.s4;
        if (str4 != null) {
            str2 = str4;
        }
        creativeMobEvent.appendParam("template_type", str2);
        String str5 = aLambdaS1S5100000_18.s0;
        if (str5 == null) {
            str5 = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str5);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S5100000_18(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            if (r9 == 0) goto L16
            r1 = r2
            r1.l5 = r3
            r1.s1 = r4
            r1.s2 = r5
            r1.s3 = r6
            r1.s4 = r7
            r1.s0 = r8
            r0 = 1
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l5 = r3
            r1.s2 = r4
            r1.s3 = r5
            r1.s4 = r6
            r1.s1 = r7
            r1.s0 = r8
            r0 = 1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S5100000_18.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
