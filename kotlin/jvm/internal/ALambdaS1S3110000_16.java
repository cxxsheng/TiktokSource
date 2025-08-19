package kotlin.jvm.internal;

import X.C1391640mD1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS1S3110000_16 extends Lambda implements Function1 {
    public final int $t;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3110000_16 aLambdaS1S3110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (!aLambdaS1S3110000_16.z4) {
            creativeMobEvent.appendParam("error_msg", aLambdaS1S3110000_16.s2);
            creativeMobEvent.appendParam("error_code", aLambdaS1S3110000_16.s1);
        }
        if (aLambdaS1S3110000_16.z4) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("code", str);
        creativeMobEvent.appendParam("effect_id", ((C1391640mD1) aLambdaS1S3110000_16.l3).LIZ.getEffectId());
        creativeMobEvent.appendParam("effect_name", ((C1391640mD1) aLambdaS1S3110000_16.l3).LIZ.getName());
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) ((C1391640mD1) aLambdaS1S3110000_16.l3).LIZ.getFileUrl().getUrlList());
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("download_url", str2);
        creativeMobEvent.appendParam("duration", aLambdaS1S3110000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3110000_16 aLambdaS1S3110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reality_type", aLambdaS1S3110000_16.s1), TuplesKt.to("reality_tag_name", aLambdaS1S3110000_16.s0), TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("is_edit_page", String.valueOf(aLambdaS1S3110000_16.z4)), TuplesKt.to("reality_id", ScanMobHelper.LJI));
        boolean z = aLambdaS1S3110000_16.z4;
        Boolean bool = (Boolean) aLambdaS1S3110000_16.l3;
        String str2 = aLambdaS1S3110000_16.s2;
        if (!z) {
            mapMutableMapOf.put("duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LIZJ));
        }
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapMutableMapOf.put("has_pic", str);
        }
        if (str2 != null) {
            mapMutableMapOf.put("tab_name", str2);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3110000_16(String str, String str2, boolean z, Boolean bool, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.z4 = z;
        this.l3 = bool;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3110000_16(boolean z, String str, String str2, C1391640mD1 c1391640mD1, String str3, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.s2 = str;
        this.s1 = str2;
        this.l3 = c1391640mD1;
        this.s0 = str3;
    }
}
