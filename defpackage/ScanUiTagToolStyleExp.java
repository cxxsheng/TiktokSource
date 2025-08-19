package defpackage;

import X.C2317371Fga;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("scan_ui_tag_tool_style")
/* loaded from: classes9.dex */
public final class ScanUiTagToolStyleExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(7));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() != 0 && C2317371Fga.LJJIII.LJLJJLL().isEnable()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() != 2 || !C2317371Fga.LJJIII.LJLJJLL().isEnable()) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
