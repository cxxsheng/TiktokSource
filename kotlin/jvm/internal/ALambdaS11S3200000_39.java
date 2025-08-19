package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorExtension;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ALambdaS11S3200000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public Object l4;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S3200000_39 aLambdaS11S3200000_39) throws JSONException {
        ((GamePromoteAnchorExtension) aLambdaS11S3200000_39.l4).LJ(aLambdaS11S3200000_39.s1, (JSONArray) ((Ref.ObjectRef) aLambdaS11S3200000_39.l3).element, aLambdaS11S3200000_39.s0, aLambdaS11S3200000_39.s2, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S3200000_39 aLambdaS11S3200000_39) throws JSONException {
        ((GamePromoteAnchorExtension) aLambdaS11S3200000_39.l4).LJ(aLambdaS11S3200000_39.s1, (JSONArray) ((Ref.ObjectRef) aLambdaS11S3200000_39.l3).element, aLambdaS11S3200000_39.s0, aLambdaS11S3200000_39.s2, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S3200000_39 aLambdaS11S3200000_39) {
        new ALambdaS71S0200100_39(new Ref.LongRef(), (Ref.LongRef) 500, (long) new ALambdaS11S3200000_39((GamePromoteAnchorExtension) aLambdaS11S3200000_39.l4, aLambdaS11S3200000_39.s1, (Ref.ObjectRef) aLambdaS11S3200000_39.l3, aLambdaS11S3200000_39.s0, aLambdaS11S3200000_39.s2, 1), (Function0<Unit>) 2).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S3200000_39(GamePromoteAnchorExtension gamePromoteAnchorExtension, GamePromoteAnchorExtension gamePromoteAnchorExtension2, String str, Ref.ObjectRef<JSONArray> objectRef, String str2, String str3) {
        super(0);
        this.$t = str3;
        this.l4 = gamePromoteAnchorExtension;
        this.s1 = gamePromoteAnchorExtension2;
        this.l3 = str;
        this.s0 = objectRef;
        this.s2 = str2;
    }
}
