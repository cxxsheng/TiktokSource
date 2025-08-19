package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415630GBi;
import X.InterfaceC415570GBc;
import X.InterfaceC415580GBd;
import X.InterfaceC415610GBg;
import X.InterfaceC415660GBl;
import X.InterfaceC415770GBw;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PreConnectAbility implements IPreConnectAbility {
    public static final PreConnectAbility LIZ = new PreConnectAbility();

    @Override // com.bytedance.android.shopping.api.preconnect.IPreConnectAbility
    public final InterfaceC415660GBl LIZ() {
        return (InterfaceC415660GBl) PreConnectServiceKt.LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "log"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r3 == 0) goto L19
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " | "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r1 != 0) goto L1b
        L19:
            java.lang.String r1 = ""
        L1b:
            java.lang.String r0 = "PreConnectHandler"
            java.lang.String r0 = r0.concat(r1)
            com.ss.android.ugc.aweme.utils.Logger.d(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZIZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.bytedance.android.shopping.api.preconnect.IPreConnectModel.LaunchType r6, kotlin.coroutines.Continuation<? super java.lang.String[]> r7) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZLLL(com.bytedance.android.shopping.api.preconnect.IPreConnectModel$LaunchType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static InterfaceC415570GBc LIZJ(Lifecycle lifecycle, final String host, final IPreConnectModel.LaunchType launchType, final long j, InterfaceC415770GBw interfaceC415770GBw) {
        InterfaceC415580GBd interfaceC415580GBd;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        if (j > 0) {
            return new InterfaceC415610GBg(j, host, launchType) { // from class: X.0GBj
                public final long LIZ;
                public final String LIZIZ;
                public final IPreConnectModel.LaunchType LIZJ;

                public final Object[] LIZIZ() {
                    return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C415640GBj) {
                        return CheckNpe.checkEqual(((C415640GBj) obj).LIZIZ(), LIZIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("PreConnectDataTimeModel:%s,%s,%s", LIZIZ());
                }

                @Override // X.InterfaceC415570GBc
                public final IPreConnectModel.LaunchType LIZ() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC415610GBg
                public final long getDuration() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC415570GBc
                public final String getHost() {
                    return this.LIZIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(launchType, "launch");
                    this.LIZ = j;
                    this.LIZIZ = host;
                    this.LIZJ = launchType;
                }
            };
        }
        if (lifecycle != null) {
            if (interfaceC415770GBw instanceof InterfaceC415580GBd) {
                interfaceC415580GBd = (InterfaceC415580GBd) interfaceC415770GBw;
            } else {
                interfaceC415580GBd = null;
            }
            return new C415630GBi(lifecycle, host, launchType, interfaceC415580GBd);
        }
        return new InterfaceC415570GBc(host, launchType) { // from class: X.0GBk
            public final String LIZ;
            public final IPreConnectModel.LaunchType LIZIZ;

            public final Object[] LIZIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C415650GBk) {
                    return CheckNpe.checkEqual(((C415650GBk) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("PreConnectDataModel:%s,%s", LIZIZ());
            }

            @Override // X.InterfaceC415570GBc
            public final IPreConnectModel.LaunchType LIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC415570GBc
            public final String getHost() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(launchType, "launch");
                this.LIZ = host;
                this.LIZIZ = launchType;
            }
        };
    }
}
