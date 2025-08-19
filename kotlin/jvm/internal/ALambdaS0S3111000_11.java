package kotlin.jvm.internal;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.event.Event;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS0S3111000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3111000_11 aLambdaS0S3111000_11) {
        Event.Builder builder = Event.builder("mp_h5_reminder_close_click", null, (SchemaInfo) aLambdaS0S3111000_11.l3, null);
        builder.kv("mp_name", aLambdaS0S3111000_11.s1);
        builder.kv("mp_trust_level", Integer.valueOf(aLambdaS0S3111000_11.i5));
        builder.kv("intercept_task_id", aLambdaS0S3111000_11.s0);
        builder.kv("version", aLambdaS0S3111000_11.s2);
        builder.kv("is_v3", Integer.valueOf(aLambdaS0S3111000_11.z4 ? 1 : 0));
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3111000_11 aLambdaS0S3111000_11) {
        Event.Builder builder = Event.builder("mp_h5_reminder_continue_click", null, (SchemaInfo) aLambdaS0S3111000_11.l3, null);
        builder.kv("mp_name", aLambdaS0S3111000_11.s1);
        builder.kv("mp_trust_level", Integer.valueOf(aLambdaS0S3111000_11.i5));
        builder.kv("intercept_task_id", aLambdaS0S3111000_11.s0);
        builder.kv("version", aLambdaS0S3111000_11.s2);
        builder.kv("is_v3", Integer.valueOf(aLambdaS0S3111000_11.z4 ? 1 : 0));
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3111000_11 aLambdaS0S3111000_11) {
        Event.Builder builder = Event.builder("mp_h5_reminder_show", null, (SchemaInfo) aLambdaS0S3111000_11.l3, null);
        builder.kv("mp_name", aLambdaS0S3111000_11.s1);
        builder.kv("mp_trust_level", Integer.valueOf(aLambdaS0S3111000_11.i5));
        builder.kv("intercept_task_id", aLambdaS0S3111000_11.s0);
        builder.kv("version", aLambdaS0S3111000_11.s2);
        builder.kv("is_v3", Integer.valueOf(aLambdaS0S3111000_11.z4 ? 1 : 0));
        builder.flush();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3111000_11(SchemaInfo schemaInfo, String str, int i, String str2, String str3, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = schemaInfo;
        this.s1 = str;
        this.i5 = i;
        this.s0 = str2;
        this.s2 = str3;
        this.z4 = z;
    }
}
