package ms.bd.c;

import O.O;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class x0 extends RuntimeException {
    public x0(String str, String[] strArr, String[] strArr2) {
        super(O.C("Could not find '", str, "'. Looked for: ", Arrays.toString(strArr), ", but only found: ", Arrays.toString(strArr2), "."));
    }
}
