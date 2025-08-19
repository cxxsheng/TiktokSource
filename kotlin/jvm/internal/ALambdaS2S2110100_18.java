package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS2S2110100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2110100_18 aLambdaS2S2110100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS2S2110100_18.l2, creativeMobEvent);
        String str = aLambdaS2S2110100_18.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("name", str);
        String str3 = aLambdaS2S2110100_18.s0;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("effect_id", str2);
        creativeMobEvent.appendParam("duration", aLambdaS2S2110100_18.j4);
        creativeMobEvent.appendParam("is_pixel_template", aLambdaS2S2110100_18.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2110100_18 aLambdaS2S2110100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS2S2110100_18.l2).getExtraData());
        creativeMobEvent.appendParam("tab_name", aLambdaS2S2110100_18.s1);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS2S2110100_18.s0);
        creativeMobEvent.appendParam("loading_duration", aLambdaS2S2110100_18.j4);
        int i = 1;
        if (!aLambdaS2S2110100_18.z3) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_success", i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110100_18(ImageTemplateParams imageTemplateParams, String str, String str2, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = imageTemplateParams;
        this.s1 = str;
        this.s0 = str2;
        this.j4 = j;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110100_18(CreationData creationData, String str, String str2, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.s1 = str;
        this.s0 = str2;
        this.j4 = j;
        this.z3 = z;
    }
}
