package kotlin.jvm.internal;

import X.C761380Tn3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S4100000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S4100000_18 aLambdaS1S4100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS1S4100000_18.l4, creativeMobEvent);
        creativeMobEvent.appendParam("is_note", 1);
        String str = aLambdaS1S4100000_18.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        String str3 = aLambdaS1S4100000_18.s2;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("template_name", str3);
        String str4 = aLambdaS1S4100000_18.s3;
        if (str4 != null) {
            str2 = str4;
        }
        creativeMobEvent.appendParam("template_type", str2);
        creativeMobEvent.appendParam("click_btn_type", aLambdaS1S4100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S4100000_18 aLambdaS1S4100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS1S4100000_18.s2);
        creativeMobEvent.appendParam("changelogs", C761380Tn3.LIZJ(C761380Tn3.LIZ(aLambdaS1S4100000_18.s0, aLambdaS1S4100000_18.s3, (RenderChangeFrom) aLambdaS1S4100000_18.l4, aLambdaS1S4100000_18.s1)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S4100000_18(CreationData creationData, String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l4 = creationData;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.s0 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S4100000_18(String str, String str2, String str3, RenderChangeFrom renderChangeFrom, String str4, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s3 = str3;
        this.l4 = renderChangeFrom;
        this.s1 = str4;
    }
}
