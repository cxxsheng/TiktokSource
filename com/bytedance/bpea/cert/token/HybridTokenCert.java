package com.bytedance.bpea.cert.token;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.BaseCert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.cert.token.session.SessionChecker;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HybridTokenCert extends BaseCert {
    public static final Companion Companion = new Companion();
    public ApiContext apiContext;
    public String apiSessionId;
    public PageContext pageContext;
    public String pageSessionId;
    public final String token;

    private Object[] getObjects() {
        return new Object[]{this.token};
    }

    @JvmStatic
    public static final HybridTokenCert with(String str) {
        return Companion.with(str);
    }

    public final HybridTokenCert copy(String str) {
        return new HybridTokenCert(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HybridTokenCert) {
            return CheckNpe.checkEqual(((HybridTokenCert) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.bytedance.bpea.basics.BaseCert
    public String toString() {
        return CheckNpe.toStringFormat("HybridTokenCert:%s", getObjects());
    }

    public final String getToken() {
        return this.token;
    }

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public HashMap<String, Object> customInfo() {
        HashMap<String, Object> map = new HashMap<>();
        Map<String, Object> mapCustomInfo = super.customInfo();
        if (mapCustomInfo != null) {
            for (Map.Entry<String, Object> entry : mapCustomInfo.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        ApiContext apiContext = this.apiContext;
        if (apiContext != null) {
            map.put("api_name", apiContext.getApiName());
            map.put("api_namespace", apiContext.getNamespace());
            map.put("api_module", apiContext.getModule());
            map.put("api_type", apiContext.getApiType());
        }
        PageContext pageContext = this.pageContext;
        if (pageContext != null) {
            map.put("page_id", pageContext.getFormattedIdentifier());
            map.put("page_type", pageContext.getType().getStr());
        }
        map.put("api_session", this.apiSessionId);
        map.put("page_session", this.pageSessionId);
        return map;
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public final HybridTokenCert with(String str) {
            return new HybridTokenCert(str);
        }
    }

    public HybridTokenCert(String str) {
        super(str, "HybridTokenCert");
        this.token = str;
    }

    public final HybridTokenCert apiContext(ApiContext apiContext) {
        this.apiContext = apiContext;
        this.apiSessionId = apiContext.getSession();
        return this;
    }

    public final HybridTokenCert pageContext(PageContext pageContext) {
        this.pageContext = pageContext;
        this.pageSessionId = pageContext.getSession();
        return this;
    }

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public void validate(CertContext certContext) throws BPEAException {
        super.validate(certContext);
        if (!SessionChecker.INSTANCE.getEnableSessionCheck()) {
            HashMap<String, Object> mapCustomInfo = customInfo();
            mapCustomInfo.put("context_validation", "pass");
            attachCustomInfo(mapCustomInfo);
            return;
        }
        HybridValidationResult hybridValidationResultDoHybridValidate = doHybridValidate(certContext);
        HashMap<String, Object> mapCustomInfo2 = customInfo();
        mapCustomInfo2.put("context_validation", hybridValidationResultDoHybridValidate.getResult());
        super.attachCustomInfo(mapCustomInfo2);
        if (Intrinsics.areEqual(hybridValidationResultDoHybridValidate.getResult(), "fail")) {
            int errorCode = hybridValidationResultDoHybridValidate.getErrorCode();
            String errorMsg = hybridValidationResultDoHybridValidate.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            throw new BPEAException(errorCode, errorMsg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8 A[PHI: r6
      0x00a8: PHI (r6v2 com.bytedance.bpea.cert.token.PageContext) = (r6v0 com.bytedance.bpea.cert.token.PageContext), (r6v3 com.bytedance.bpea.cert.token.PageContext) binds: [B:37:0x009f, B:40:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.bpea.cert.token.HybridValidationResult doHybridValidate(com.bytedance.bpea.basics.CertContext r8) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bpea.cert.token.HybridTokenCert.doHybridValidate(com.bytedance.bpea.basics.CertContext):com.bytedance.bpea.cert.token.HybridValidationResult");
    }
}
