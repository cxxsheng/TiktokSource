package kotlin.jvm.internal;

import X.C676260QXt;
import X.C677850Qbc;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import java.util.LinkedHashMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS16S3100000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S3100000_9 aLambdaS16S3100000_9) {
        ((InfiniAILoraPostProcessComponent) aLambdaS16S3100000_9.l3).f.setValue(new Triple<>(aLambdaS16S3100000_9.s1, aLambdaS16S3100000_9.s2, aLambdaS16S3100000_9.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S3100000_9 aLambdaS16S3100000_9) {
        Context context = (Context) aLambdaS16S3100000_9.l3;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((Context) aLambdaS16S3100000_9.l3).getString(R.string.__res_0x7f1187d7);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
        String str = aLambdaS16S3100000_9.s0;
        if (str == null) {
            str = "";
        }
        FailedTaskMob.LIZ(aLambdaS16S3100000_9.s1, aLambdaS16S3100000_9.s2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S3100000_9 aLambdaS16S3100000_9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RecordConfig recordConfig = (RecordConfig) aLambdaS16S3100000_9.l3;
        String str = aLambdaS16S3100000_9.s2;
        String str2 = aLambdaS16S3100000_9.s0;
        String str3 = aLambdaS16S3100000_9.s1;
        linkedHashMap.put("type", "inspire_type");
        String shootway = recordConfig.getShootway();
        if (shootway == null) {
            shootway = "";
        }
        linkedHashMap.put("shoot_way", shootway);
        linkedHashMap.put("mv_id", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("log_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("materialType", str3);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S3100000_9(Context context, String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = context;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S3100000_9(RecordConfig recordConfig, String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = recordConfig;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S3100000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniAILoraPostProcessComponent;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }
}
