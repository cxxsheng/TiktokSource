package kotlin.jvm.internal;

import android.view.View;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS40S0001000_26 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0001000_26(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0001000_26 aLambdaS40S0001000_26, Object obj) {
        View view = (View) obj;
        if (view != null) {
            view.setTranslationY(aLambdaS40S0001000_26.i0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0001000_26 aLambdaS40S0001000_26, Object obj) {
        View view = (View) obj;
        if (view != null) {
            view.setTranslationY(aLambdaS40S0001000_26.i0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S0001000_26 aLambdaS40S0001000_26, Object obj) {
        boolean z;
        SearchData it = (SearchData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPosition() >= aLambdaS40S0001000_26.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS40S0001000_26 r3, java.lang.Object r4) {
        /*
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
            r2 = 1
            if (r0 == 0) goto L47
            com.google.gson.JsonObject r1 = r0.LIZ()
            if (r1 == 0) goto L47
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L47
            int r1 = r0.getAsInt()
            r0 = 999664(0xf40f0, float:1.400828E-39)
            if (r1 != r0) goto L47
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r4.getBusinessDataItem()
            r1 = 0
            if (r0 == 0) goto L30
            java.lang.Object r1 = r0.getData()
        L30:
            boolean r0 = r1 instanceof X.C1205460hMj
            if (r0 == 0) goto L47
            X.0hMj r1 = (X.C1205460hMj) r1
            if (r1 == 0) goto L47
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r1.LIZ
            if (r0 == 0) goto L47
            int r1 = r0.a
            int r0 = r3.i0
            if (r1 != r0) goto L47
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L47:
            r2 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S0001000_26.invoke$2(kotlin.jvm.internal.ALambdaS40S0001000_26, java.lang.Object):java.lang.Object");
    }
}
