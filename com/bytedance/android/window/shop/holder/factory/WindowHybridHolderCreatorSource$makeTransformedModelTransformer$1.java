package com.bytedance.android.window.shop.holder.factory;

import X.C0NJW;
import X.C0NJX;
import X.C0NPE;
import X.C606740NkD;
import X.C606960NkZ;
import com.bytedance.android.ec.hybrid.list.ability.ModelTransformer;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS190S1100000_14;

/* loaded from: classes7.dex */
public final class WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1 implements ModelTransformer {
    public final Gson LIZ = new Gson();
    public final /* synthetic */ Class<? extends Object> LIZIZ;
    public final /* synthetic */ Function1<Object, C0NPE> LIZJ;

    public final C0NPE LIZ(String str) {
        Object objLIZIZ;
        C0NPE c0npeInvoke;
        int iIntValue;
        C606960NkZ c606960NkZ = (C606960NkZ) GsonProtectorUtils.fromJson(this.LIZ, str, C606960NkZ.class);
        if (c606960NkZ == null || (objLIZIZ = c606960NkZ.LIZIZ(this.LIZIZ)) == null || (c0npeInvoke = this.LIZJ.invoke(objLIZIZ)) == null) {
            return null;
        }
        WindowDataMapper.LIZLLL(c606960NkZ, c0npeInvoke);
        C0NJX c0njxLIZLLL = c606960NkZ.LIZLLL();
        if (c0njxLIZLLL != null) {
            Integer numLIZJ = c0njxLIZLLL.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            c0npeInvoke.b = C0NJW.LIZ(c0njxLIZLLL, iIntValue);
        }
        return c0npeInvoke;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.ModelTransformer
    public final Object modelTransform(String str) {
        if (str == null) {
            return null;
        }
        if (((Boolean) WindowConstDef.LIZJ.getValue()).booleanValue()) {
            return new C606740NkD(new ALambdaS190S1100000_14(this, str, 33));
        }
        return LIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1(Class<? extends Object> cls, Function1<Object, ? extends C0NPE> function1) {
        this.LIZIZ = cls;
        this.LIZJ = function1;
    }
}
