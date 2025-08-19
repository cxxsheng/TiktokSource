package com.ss.android.ugc.aweme.external.ui;

import X.C543010LBg;
import com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public /* synthetic */ class EditServiceImpl$startEdit$checkResultListener$3 extends FunctionReferenceImpl implements Function1<InternalCheckErrResult, Integer> {
    public EditServiceImpl$startEdit$checkResultListener$3(Object obj) {
        super(1, obj, EditServiceImpl.class, "errCodeConverter", "errCodeConverter(Lcom/ss/android/ugc/aweme/external/ability/InternalCheckErrResult;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(InternalCheckErrResult p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        int i = C543010LBg.LIZ[p0.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i != 3) {
                    i2 = 5;
                    if (i != 4) {
                        if (i != 5) {
                            i2 = 7;
                        } else {
                            i2 = 6;
                        }
                    }
                } else {
                    i2 = 4;
                }
            }
        }
        return Integer.valueOf(i2);
    }
}
