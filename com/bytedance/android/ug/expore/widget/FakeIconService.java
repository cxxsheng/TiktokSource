package com.bytedance.android.ug.expore.widget;

import com.example.ug.explore.api.widget.IFakeIconService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;

/* loaded from: classes12.dex */
public final class FakeIconService implements IFakeIconService {
    public static boolean LIZ = true;
    public static volatile FakeIconService LIZIZ;

    public static FakeIconService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FakeIconService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FakeIconService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.example.ug.explore.api.widget.IFakeIconService
    public final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (!LIZ) {
                return false;
            }
            LIZ = false;
            return true;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
