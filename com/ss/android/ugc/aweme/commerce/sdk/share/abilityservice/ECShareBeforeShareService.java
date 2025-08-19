package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice;

import X.C20660015m7;
import X.C20662015mR;
import X.InterfaceC1028550clO;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model.ShoppingBeforeShareDataManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECShareBeforeShareService implements InterfaceC1028550clO {
    public static final Lazy<ECShareBeforeShareService> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(83));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(84));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(85));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(86));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(87));

    @Override // X.InterfaceC1028550clO
    public final boolean LIZIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (!(data instanceof Aweme) || ((C20662015mR) this.LIZ.getValue()) == null) {
                return false;
            }
            return C20662015mR.LIZIZ(data);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.abi4.ecs49", "chiscom7sce", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC1028550clO
    public final void LIZ(final String shareContent, Bundle requestBundle, final SharePackage sharePackage, final Function1<? super SharePackage, Unit> function1) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShoppingBeforeShareDataManager.LIZ(shareContent, requestBundle, sharePackage, new Function2<Boolean, C20660015m7, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService$fetchBeforeShareInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r4, X.C20660015m7 r5) {
                /*
                    r3 = this;
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    r4.booleanValue()
                    X.15m7 r5 = (X.C20660015m7) r5
                    java.lang.String r1 = r2
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -338391123: goto L13;
                        case 3322092: goto L26;
                        case 3529462: goto L39;
                        case 112202875: goto L4c;
                        default: goto L10;
                    }
                L10:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L13:
                    java.lang.String r0 = "showcase"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L10
                    com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService r0 = r3
                    kotlin.Lazy r0 = r0.LIZLLL
                    java.lang.Object r2 = r0.getValue()
                    X.15m3 r2 = (X.C20659615m3) r2
                    goto L5e
                L26:
                    java.lang.String r0 = "live"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L10
                    com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService r0 = r3
                    kotlin.Lazy r0 = r0.LIZIZ
                    java.lang.Object r2 = r0.getValue()
                    X.15mG r2 = (X.C20660915mG) r2
                    goto L5e
                L39:
                    java.lang.String r0 = "shop"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L10
                    com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService r0 = r3
                    kotlin.Lazy r0 = r0.LIZJ
                    java.lang.Object r2 = r0.getValue()
                    X.15m2 r2 = (X.C20659515m2) r2
                    goto L5e
                L4c:
                    java.lang.String r0 = "video"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L10
                    com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService r0 = r3
                    kotlin.Lazy r0 = r0.LIZ
                    java.lang.Object r2 = r0.getValue()
                    X.15mR r2 = (X.C20662015mR) r2
                L5e:
                    if (r2 == 0) goto L10
                    com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = r4
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.sharer.ui.SharePackage, kotlin.Unit> r0 = r5
                    r2.LIZ(r1, r5, r0)
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService$fetchBeforeShareInfo$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }
}
