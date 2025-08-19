package com.bytedance.android.marketing.sdk.impl.actions;

import X.AbstractC2339191Gag;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ActionRegister extends AbstractC2339191Gag {
    @Override // X.AbstractC2339191Gag
    public final String LIZ() {
        return "ecom.marketing.register";
    }

    @Override // X.AbstractC2339191Gag
    public final void LIZIZ() {
    }

    /* loaded from: classes13.dex */
    public static final class RegisterParams {

        @SerializedName("bizParams")
        public final Map<String, Object> bizParams;

        @SerializedName("enterFrom")
        public final String enterFrom;

        @SerializedName("pageName")
        public final String pageName;

        public final RegisterParams copy(String str, String str2, Map<String, ? extends Object> map) {
            return new RegisterParams(str, str2, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterParams)) {
                return false;
            }
            RegisterParams registerParams = (RegisterParams) obj;
            return Intrinsics.areEqual(this.pageName, registerParams.pageName) && Intrinsics.areEqual(this.enterFrom, registerParams.enterFrom) && Intrinsics.areEqual(this.bizParams, registerParams.bizParams);
        }

        public int hashCode() {
            String str = this.pageName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.enterFrom;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, Object> map = this.bizParams;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RegisterParams(pageName=");
            sb.append(this.pageName);
            sb.append(", enterFrom=");
            sb.append(this.enterFrom);
            sb.append(", bizParams=");
            sb.append(this.bizParams);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, Object> getBizParams() {
            return this.bizParams;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public RegisterParams() {
            this(null, null, null);
        }

        public RegisterParams(String str, String str2, Map<String, ? extends Object> map) {
            this.pageName = str;
            this.enterFrom = str2;
            this.bizParams = map;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[PHI: r5
      0x002f: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:10:0x002d, B:8:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC2339191Gag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r12, X.InterfaceC618620O8b r13) {
        /*
            r11 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            super.LIZJ(r12, r13)
            com.google.gson.Gson r0 = X.C496101pk.LIZ
            if (r12 != 0) goto L10
            java.util.Map r12 = kotlin.collections.MapsKt.emptyMap()
        L10:
            java.lang.String r1 = X.C496101pk.LIZLLL(r12)
            java.lang.Class<com.bytedance.android.marketing.sdk.impl.actions.ActionRegister$RegisterParams> r0 = com.bytedance.android.marketing.sdk.impl.actions.ActionRegister.RegisterParams.class
            java.lang.Object r6 = X.C496101pk.LIZ(r1, r0)
            com.bytedance.android.marketing.sdk.impl.actions.ActionRegister$RegisterParams r6 = (com.bytedance.android.marketing.sdk.impl.actions.ActionRegister.RegisterParams) r6
            com.bytedance.android.marketing.sdk.api.ServiceBuilder r3 = new com.bytedance.android.marketing.sdk.api.ServiceBuilder
            r4 = 0
            r3.<init>(r4, r4)
            java.lang.String r7 = ""
            if (r6 == 0) goto L2c
            java.lang.String r5 = r6.getPageName()
            if (r5 != 0) goto L2f
        L2c:
            r5 = r7
            if (r6 == 0) goto L36
        L2f:
            java.lang.String r0 = r6.getEnterFrom()
            if (r0 == 0) goto L36
            r7 = r0
        L36:
            com.bytedance.android.ec.host.api.alog.IECHostALogService r0 = X.C2339241Gal.LIZ
            java.lang.String r10 = r11.LIZ
            java.lang.String r9 = r11.LIZIZ
            java.lang.String r8 = r11.LIZJ
            long r0 = r11.LJFF
            java.lang.String r2 = "[REGISTER]"
            X.C2339241Gal.LIZLLL(r2)
            X.C2339241Gal.LIZJ(r0, r10, r9, r8)
            r3.LJIIJJI = r5
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.LJIIL
            java.lang.String r0 = "page_name"
            r1.put(r0, r5)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.LJIIL
            java.lang.String r0 = "enter_from"
            r1.put(r0, r7)
            java.lang.String r2 = r11.LIZ
            java.lang.String r1 = r11.LIZIZ
            java.lang.String r0 = "ecom.marketing.register"
            X.C2339041GaR.LIZLLL(r2, r1, r0, r5, r7)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.LJIIL
            if (r6 == 0) goto L6b
            java.util.Map r0 = r6.getBizParams()
            if (r0 != 0) goto L6f
        L6b:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L6f:
            r1.putAll(r0)
            android.app.Activity r1 = X.C616710O0s.LIZJ()
            if (r1 == 0) goto La7
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r3.LJ = r0
        L7f:
            com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2 r2 = new com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2
            r2.<init>()
            kotlin.jvm.internal.ALambdaS951S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS951S0100000_14
            r0 = 31
            r1.<init>(r13, r0)
            r2.LJ(r3, r1)
            java.util.Map<java.lang.String, X.1GaW> r0 = com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter.LIZ
            java.lang.String r0 = r11.LIZJ
            X.1GaW r3 = com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter.LIZ(r0)
            com.bytedance.android.marketing.sdk.impl.data.TrackData r2 = r3.LJIIIIZZ
            long r0 = r11.LJFF
            r2.setTRegisterTime(r0)
            com.bytedance.android.marketing.sdk.impl.data.TrackData r2 = r3.LJIIIIZZ
            long r0 = java.lang.System.currentTimeMillis()
            r2.setTRegisterAction(r0)
            return
        La7:
            r3.LJ = r4
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.marketing.sdk.impl.actions.ActionRegister.LIZJ(java.util.Map, X.0O8b):void");
    }
}
