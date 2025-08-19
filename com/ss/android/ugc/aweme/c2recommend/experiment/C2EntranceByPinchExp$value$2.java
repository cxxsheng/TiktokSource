package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2207101BJp;
import X.ViewOnTouchListenerC1079040e4p;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public /* synthetic */ class C2EntranceByPinchExp$value$2 extends FunctionReferenceImpl implements Function0<C2207101BJp> {
    public C2EntranceByPinchExp$value$2(Object obj) {
        super(0, obj, C2EntranceByPinchExp.class, "getValueAndCheckVersion", "getValueAndCheckVersion()Lcom/ss/android/ugc/aweme/c2recommend/experiment/C2EntranceByPinchExpConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C2207101BJp invoke() {
        this.receiver.getClass();
        ABManager aBManager = ABManager.getInstance();
        C2207101BJp c2207101BJp = C2EntranceByPinchExp.LIZIZ;
        C2207101BJp c2207101BJp2 = (C2207101BJp) aBManager.getValueSafely(true, "pinch_to_c2_feed", 31744, C2207101BJp.class, c2207101BJp);
        if (c2207101BJp2 != null) {
            c2207101BJp = c2207101BJp2;
        }
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        String newVersion = c2207101BJp.LIZJ();
        Intrinsics.checkNotNullParameter(newVersion, "newVersion");
        Keva keva2 = ViewOnTouchListenerC1079040e4p.f2926m;
        if (!Intrinsics.areEqual(keva2.getString("key_exp_version", ""), newVersion)) {
            keva2.clear();
            keva2.storeString("key_exp_version", newVersion);
        }
        return c2207101BJp;
    }
}
