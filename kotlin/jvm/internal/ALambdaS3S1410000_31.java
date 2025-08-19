package kotlin.jvm.internal;

import X.AbstractC1535220pwb;
import X.C1509950pHq;
import X.C1535100pwP;
import X.C1535730pxQ;
import X.InterfaceC1510010pHw;
import android.content.Context;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS3S1410000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1410000_31 aLambdaS3S1410000_31, Object obj) {
        C1535730pxQ c1535730pxQLJJIJL;
        C1535100pwP createFullScreenFragmentHolder = (C1535100pwP) obj;
        Intrinsics.checkNotNullParameter(createFullScreenFragmentHolder, "$this$createFullScreenFragmentHolder");
        String str = aLambdaS3S1410000_31.s0;
        createFullScreenFragmentHolder.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        createFullScreenFragmentHolder.LIZIZ = str;
        createFullScreenFragmentHolder.LIZIZ(((UIShowConfig) aLambdaS3S1410000_31.l3).getBundle());
        Context activity = (Context) aLambdaS3S1410000_31.l4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        createFullScreenFragmentHolder.LIZ = activity;
        AbstractC1535220pwb abstractC1535220pwb = (AbstractC1535220pwb) aLambdaS3S1410000_31.l1;
        if (abstractC1535220pwb != null) {
            createFullScreenFragmentHolder.LJFF = abstractC1535220pwb;
        }
        IAnnieXLifecycleConfigService iAnnieXLifecycleConfigService = (IAnnieXLifecycleConfigService) aLambdaS3S1410000_31.l2;
        if (iAnnieXLifecycleConfigService != null && (c1535730pxQLJJIJL = iAnnieXLifecycleConfigService.LJJIJL()) != null) {
            createFullScreenFragmentHolder.LJIIJ = c1535730pxQLJJIJL;
        }
        createFullScreenFragmentHolder.LJIIJJI = aLambdaS3S1410000_31.z5;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS3S1410000_31 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S1410000_31.invoke$1(kotlin.jvm.internal.ALambdaS3S1410000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1410000_31(String str, UIShowConfig uIShowConfig, Context context, AbstractC1535220pwb abstractC1535220pwb, IAnnieXLifecycleConfigService iAnnieXLifecycleConfigService, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = uIShowConfig;
        this.l4 = context;
        this.l1 = abstractC1535220pwb;
        this.l2 = iAnnieXLifecycleConfigService;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1410000_31(boolean z, boolean z2, JSONObject jSONObject, C1509950pHq c1509950pHq, Map<String, ? extends Object> map, InterfaceC1510010pHw interfaceC1510010pHw, String str) {
        super(1);
        this.$t = str;
        this.z5 = z;
        this.l3 = z2;
        this.l4 = jSONObject;
        this.l2 = c1509950pHq;
        this.l1 = map;
        this.s0 = interfaceC1510010pHw;
    }
}
