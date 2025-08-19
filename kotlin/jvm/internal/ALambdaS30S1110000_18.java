package kotlin.jvm.internal;

import android.content.Context;
import androidx.savedstate.SavedStateRegistry;
import com.ss.android.ugc.gamora.editor.helper.NationalTaskFetcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS30S1110000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S1110000_18 aLambdaS30S1110000_18) {
        NationalTaskFetcher.LIZ((Context) aLambdaS30S1110000_18.l1, aLambdaS30S1110000_18.s0, aLambdaS30S1110000_18.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S1110000_18 aLambdaS30S1110000_18) {
        if (aLambdaS30S1110000_18.z2) {
            SavedStateRegistry savedStateRegistry = (SavedStateRegistry) aLambdaS30S1110000_18.l1;
            String key = aLambdaS30S1110000_18.s0;
            savedStateRegistry.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            savedStateRegistry.LIZ.LIZLLL(key);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1110000_18(boolean z, SavedStateRegistry savedStateRegistry, String str, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = savedStateRegistry;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1110000_18(String str, Context context, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.z2 = z;
    }
}
