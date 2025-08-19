package kotlin.jvm.internal;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.android.bst.api.ext.ExtKt;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS48S2000000_50 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S2000000_50 aLambdaS48S2000000_50) throws IOException {
        FileManager fileManager = FileManager.LIZ;
        String str = aLambdaS48S2000000_50.s1;
        String str2 = aLambdaS48S2000000_50.s0;
        fileManager.getClass();
        FileManager.LJIJI(str, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S2000000_50 aLambdaS48S2000000_50) {
        ExtKt.LIZJ("SettingsManager", new ALambdaS881S0100000_50(aLambdaS48S2000000_50, 21));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S2000000_50 aLambdaS48S2000000_50) {
        ExtKt.LIZJ("SettingsManager", new ALambdaS881S0100000_50(aLambdaS48S2000000_50, 22));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2000000_50(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
