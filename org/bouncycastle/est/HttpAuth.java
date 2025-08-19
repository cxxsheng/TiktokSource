package org.bouncycastle.est;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Base64;
import org.bouncycastle.util.encoders.Hex;

/* loaded from: classes41.dex */
public class HttpAuth implements ESTAuth {
    public static final DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder = new DefaultDigestAlgorithmIdentifierFinder();
    public static final Set<String> validParts;
    public final DigestCalculatorProvider digestCalculatorProvider;
    public final SecureRandom nonceGenerator;
    public final char[] password;
    public final String realm;
    public final String username;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("realm");
        hashSet.add("nonce");
        hashSet.add("opaque");
        hashSet.add("algorithm");
        hashSet.add("qop");
        validParts = Collections.unmodifiableSet(hashSet);
    }

    public HttpAuth(String str, String str2, char[] cArr) {
        this(str, str2, cArr, null, null);
    }

    public HttpAuth(String str, String str2, char[] cArr, SecureRandom secureRandom, DigestCalculatorProvider digestCalculatorProvider) {
        this.realm = str;
        this.username = str2;
        this.password = cArr;
        this.nonceGenerator = secureRandom;
        this.digestCalculatorProvider = digestCalculatorProvider;
    }

    public HttpAuth(String str, char[] cArr) {
        this(null, str, cArr, null, null);
    }

    public HttpAuth(String str, char[] cArr, SecureRandom secureRandom, DigestCalculatorProvider digestCalculatorProvider) {
        this(null, str, cArr, secureRandom, digestCalculatorProvider);
    }

    private DigestCalculator getDigestCalculator(String str, AlgorithmIdentifier algorithmIdentifier) throws IOException {
        try {
            return this.digestCalculatorProvider.get(algorithmIdentifier);
        } catch (OperatorCreationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot create digest calculator for ");
            sb.append(str);
            sb.append(": ");
            sb.append(e.getMessage());
            throw new IOException(StringBuilderCache.release(sb));
        }
    }

    private AlgorithmIdentifier lookupDigest(String str) {
        if (str.endsWith("-SESS")) {
            str = str.substring(0, str.length() - 5);
        }
        return str.equals("SHA-512-256") ? new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE) : digestAlgorithmIdentifierFinder.find(str);
    }

    private String makeNonce(int i) {
        byte[] bArr = new byte[i];
        this.nonceGenerator.nextBytes(bArr);
        return Hex.toHexString(bArr);
    }

    private void update(OutputStream outputStream, String str) throws IOException {
        outputStream.write(Strings.toUTF8ByteArray(str));
    }

    private void update(OutputStream outputStream, char[] cArr) throws IOException {
        outputStream.write(Strings.toUTF8ByteArray(cArr));
    }

    @Override // org.bouncycastle.est.ESTAuth
    public void applyAuth(ESTRequestBuilder eSTRequestBuilder) {
        eSTRequestBuilder.withHijacker(new ESTHijacker() { // from class: org.bouncycastle.est.HttpAuth.1
            @Override // org.bouncycastle.est.ESTHijacker
            public ESTResponse hijack(ESTRequest eSTRequest, Source source) throws IOException {
                ESTResponse eSTResponse = new ESTResponse(eSTRequest, source);
                if (eSTResponse.getStatusCode() != 401) {
                    return eSTResponse;
                }
                String header = eSTResponse.getHeader("WWW-Authenticate");
                if (header == null) {
                    throw new ESTException("Status of 401 but no WWW-Authenticate header");
                }
                String lowerCase = Strings.toLowerCase(header);
                if (lowerCase.startsWith("digest")) {
                    return HttpAuth.this.doDigestFunction(eSTResponse);
                }
                if (!lowerCase.startsWith("basic")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown auth mode: ");
                    sb.append(lowerCase);
                    throw new ESTException(StringBuilderCache.release(sb));
                }
                eSTResponse.close();
                Map<String, String> mapSplitCSL = HttpUtil.splitCSL("Basic", eSTResponse.getHeader("WWW-Authenticate"));
                String str = HttpAuth.this.realm;
                if (str != null && !str.equals(mapSplitCSL.get("realm"))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Supplied realm '");
                    sb2.append(HttpAuth.this.realm);
                    sb2.append("' does not match server realm '");
                    sb2.append(mapSplitCSL.get("realm"));
                    sb2.append("'");
                    throw new ESTException(StringBuilderCache.release(sb2), null, 401, null);
                }
                ESTRequestBuilder eSTRequestBuilder2 = new ESTRequestBuilder(eSTRequest);
                eSTRequestBuilder2.withHijacker(null);
                String str2 = HttpAuth.this.realm;
                if (str2 != null && str2.length() > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Basic realm=\"");
                    sb3.append(HttpAuth.this.realm);
                    sb3.append("\"");
                    eSTRequestBuilder2.setHeader("WWW-Authenticate", StringBuilderCache.release(sb3));
                }
                if (HttpAuth.this.username.contains(Constants.COLON_SEPARATOR)) {
                    throw new IllegalArgumentException("User must not contain a ':'");
                }
                int length = HttpAuth.this.username.length() + 1;
                HttpAuth httpAuth = HttpAuth.this;
                char[] cArr = new char[length + httpAuth.password.length];
                System.arraycopy(httpAuth.username.toCharArray(), 0, cArr, 0, HttpAuth.this.username.length());
                cArr[HttpAuth.this.username.length()] = ':';
                HttpAuth httpAuth2 = HttpAuth.this;
                System.arraycopy(httpAuth2.password, 0, cArr, httpAuth2.username.length() + 1, HttpAuth.this.password.length);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Basic ");
                sb4.append(Base64.toBase64String(Strings.toByteArray(cArr)));
                eSTRequestBuilder2.setHeader("Authorization", StringBuilderCache.release(sb4));
                ESTResponse eSTResponseDoRequest = eSTRequest.getClient().doRequest(eSTRequestBuilder2.build());
                Arrays.fill(cArr, (char) 0);
                return eSTResponseDoRequest;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.bouncycastle.est.ESTResponse doDigestFunction(org.bouncycastle.est.ESTResponse r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.HttpAuth.doDigestFunction(org.bouncycastle.est.ESTResponse):org.bouncycastle.est.ESTResponse");
    }
}
