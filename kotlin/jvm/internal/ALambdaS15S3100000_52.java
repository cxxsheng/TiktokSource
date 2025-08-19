package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS15S3100000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S3100000_52 aLambdaS15S3100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS15S3100000_52.l3);
        creativeMobEvent.appendParam("album_tab_name", aLambdaS15S3100000_52.s0);
        creativeMobEvent.appendParam("content_type", aLambdaS15S3100000_52.s1);
        creativeMobEvent.appendParam("tab_name", aLambdaS15S3100000_52.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S3100000_52 aLambdaS15S3100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS15S3100000_52.l3);
        creativeMobEvent.appendParam("album_tab_name", aLambdaS15S3100000_52.s0);
        creativeMobEvent.appendParam("content_type", aLambdaS15S3100000_52.s1);
        creativeMobEvent.appendParam("tab_name", aLambdaS15S3100000_52.s2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S3100000_52(ECommerceTrackData eCommerceTrackData, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = eCommerceTrackData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
