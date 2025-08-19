package kotlin.jvm.internal;

import X.C20588815ad;
import X.C20589215ah;
import X.C407550Fri;
import com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS0S2511000_7 extends Lambda implements Function1 {
    public final int $t;
    public int i8;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public boolean z7;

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

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.15ah] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2511000_7 aLambdaS0S2511000_7, Object obj) {
        C407550Fri shareInfoResponseDTO = (C407550Fri) obj;
        Intrinsics.checkNotNullParameter(shareInfoResponseDTO, "shareInfoResponseDTO");
        ((Ref.ObjectRef) aLambdaS0S2511000_7.l2).element = shareInfoResponseDTO.LIZ();
        return ((ECOpenVideoEditorMethod) aLambdaS0S2511000_7.l6).LIZJ(shareInfoResponseDTO, (List) aLambdaS0S2511000_7.l3, aLambdaS0S2511000_7.s1, (String[]) aLambdaS0S2511000_7.l5, (C20588815ad) aLambdaS0S2511000_7.l4, aLambdaS0S2511000_7.z7, aLambdaS0S2511000_7.i8, aLambdaS0S2511000_7.s0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.15ah] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2511000_7 aLambdaS0S2511000_7, Object obj) {
        C407550Fri shareInfoResponseDTO = (C407550Fri) obj;
        Intrinsics.checkNotNullParameter(shareInfoResponseDTO, "shareInfoResponseDTO");
        ((Ref.ObjectRef) aLambdaS0S2511000_7.l2).element = shareInfoResponseDTO.LIZ();
        return ((ECOpenVideoEditorMethod) aLambdaS0S2511000_7.l6).LIZJ(shareInfoResponseDTO, (List) aLambdaS0S2511000_7.l3, aLambdaS0S2511000_7.s1, (String[]) aLambdaS0S2511000_7.l5, (C20588815ad) aLambdaS0S2511000_7.l4, aLambdaS0S2511000_7.z7, aLambdaS0S2511000_7.i8, aLambdaS0S2511000_7.s0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2511000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<C20589215ah> objectRef2, ECOpenVideoEditorMethod eCOpenVideoEditorMethod, List<String> list, String str, String[] strArr, C20588815ad c20588815ad, boolean z, int i, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = objectRef;
        this.l6 = objectRef2;
        this.l3 = eCOpenVideoEditorMethod;
        this.s1 = list;
        this.l5 = str;
        this.l4 = strArr;
        this.z7 = c20588815ad;
        this.i8 = z ? 1 : 0;
        this.s0 = i;
    }
}
