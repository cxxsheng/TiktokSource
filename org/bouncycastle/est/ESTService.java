package org.bouncycastle.est;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.est.CsrAttrs;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cmc.CMCException;
import org.bouncycastle.cmc.SimplePKIResponse;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.PKCS10CertificationRequestBuilder;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.encoders.Base64;

/* loaded from: classes41.dex */
public class ESTService {
    public static final Set<String> illegalParts;
    public static final Pattern pathInValid;
    public final ESTClientProvider clientProvider;
    public final String server;

    static {
        HashSet hashSet = new HashSet();
        illegalParts = hashSet;
        hashSet.add("cacerts");
        hashSet.add("simpleenroll");
        hashSet.add("simplereenroll");
        hashSet.add("fullcmc");
        hashSet.add("serverkeygen");
        hashSet.add("csrattrs");
        pathInValid = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[0-9a-zA-Z_\\-.~!$&'()*+,;:=]+");
    }

    public ESTService(String str, String str2, ESTClientProvider eSTClientProvider) throws Exception {
        String strRelease;
        String strVerifyServer = verifyServer(str);
        if (str2 != null) {
            String strVerifyLabel = verifyLabel(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(strVerifyServer);
            sb.append("/.well-known/est/");
            sb.append(strVerifyLabel);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(strVerifyServer);
            sb2.append("/.well-known/est");
            strRelease = StringBuilderCache.release(sb2);
        }
        this.server = strRelease;
        this.clientProvider = eSTClientProvider;
    }

    public static X509CertificateHolder[] storeToArray(Store<X509CertificateHolder> store) {
        return storeToArray(store, null);
    }

    public static X509CertificateHolder[] storeToArray(Store<X509CertificateHolder> store, Selector<X509CertificateHolder> selector) {
        Collection<X509CertificateHolder> matches = store.getMatches(selector);
        return (X509CertificateHolder[]) matches.toArray(new X509CertificateHolder[matches.size()]);
    }

    private String verifyLabel(String str) {
        while (str.endsWith("/") && str.length() > 0) {
            str = str.substring(0, str.length() - 1);
        }
        while (str.startsWith("/") && str.length() > 0) {
            str = str.substring(1);
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("Label set but after trimming '/' is not zero length string.");
        }
        if (!pathInValid.matcher(str).matches()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Server path ");
            sb.append(str);
            sb.append(" contains invalid characters");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (!illegalParts.contains(str)) {
            return str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Label ");
        sb2.append(str);
        sb2.append(" is a reserved path segment.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    private String verifyServer(String str) throws Exception {
        while (str.endsWith("/") && str.length() > 0) {
            try {
                str = str.substring(0, str.length() - 1);
            } catch (Exception e) {
                if (e instanceof IllegalArgumentException) {
                    throw e;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Scheme and host is invalid: ");
                sb.append(e.getMessage());
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }
        if (str.contains("://")) {
            throw new IllegalArgumentException("Server contains scheme, must only be <dnsname/ipaddress>:port, https:// will be added arbitrarily.");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str);
        URL url = new URL(StringBuilderCache.release(sb2));
        if (url.getPath().length() == 0 || url.getPath().equals("/")) {
            return str;
        }
        throw new IllegalArgumentException("Server contains path, must only be <dnsname/ipaddress>:port, a path of '/.well-known/est/<label>' will be added arbitrarily.");
    }

    public String annotateRequest(byte[] bArr) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        int length = 0;
        do {
            int i = length + 48;
            if (i < bArr.length) {
                printWriter.print(Base64.toBase64String(bArr, length, 48));
                length = i;
            } else {
                printWriter.print(Base64.toBase64String(bArr, length, bArr.length - length));
                length = bArr.length;
            }
            printWriter.print('\n');
        } while (length < bArr.length);
        printWriter.flush();
        return stringWriter.toString();
    }

    public CACertsResponse getCACerts() throws Exception {
        Store<X509CertificateHolder> certificates;
        Store<X509CRLHolder> cRLs;
        String strRelease;
        ESTResponse eSTResponse = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.server);
            sb.append("/cacerts");
            URL url = new URL(StringBuilderCache.release(sb));
            ESTClient eSTClientMakeClient = this.clientProvider.makeClient();
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder("GET", url);
            eSTRequestBuilder.withClient(eSTClientMakeClient);
            ESTRequest eSTRequestBuild = eSTRequestBuilder.build();
            ESTResponse eSTResponseDoRequest = eSTClientMakeClient.doRequest(eSTRequestBuild);
            try {
                if (eSTResponseDoRequest.getStatusCode() == 200) {
                    if (!"application/pkcs7-mime".equals(eSTResponseDoRequest.getHeaders().getFirstValue("Content-Type"))) {
                        if (eSTResponseDoRequest.getHeaders().getFirstValue("Content-Type") != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" got ");
                            sb2.append(eSTResponseDoRequest.getHeaders().getFirstValue("Content-Type"));
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            strRelease = " but was not present.";
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Response : ");
                        sb3.append(url.toString());
                        sb3.append("Expecting application/pkcs7-mime ");
                        sb3.append(strRelease);
                        throw new ESTException(StringBuilderCache.release(sb3), null, eSTResponseDoRequest.getStatusCode(), eSTResponseDoRequest.getInputStream());
                    }
                    try {
                        if (eSTResponseDoRequest.getContentLength() == null || eSTResponseDoRequest.getContentLength().longValue() <= 0) {
                            certificates = null;
                            cRLs = null;
                        } else {
                            SimplePKIResponse simplePKIResponse = new SimplePKIResponse(ContentInfo.getInstance((ASN1Sequence) new ASN1InputStream(eSTResponseDoRequest.getInputStream()).readObject()));
                            certificates = simplePKIResponse.getCertificates();
                            cRLs = simplePKIResponse.getCRLs();
                        }
                    } catch (Throwable th) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Decoding CACerts: ");
                        sb4.append(url.toString());
                        sb4.append(" ");
                        sb4.append(th.getMessage());
                        throw new ESTException(StringBuilderCache.release(sb4), th, eSTResponseDoRequest.getStatusCode(), eSTResponseDoRequest.getInputStream());
                    }
                } else {
                    if (eSTResponseDoRequest.getStatusCode() != 204) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Get CACerts: ");
                        sb5.append(url.toString());
                        throw new ESTException(StringBuilderCache.release(sb5), null, eSTResponseDoRequest.getStatusCode(), eSTResponseDoRequest.getInputStream());
                    }
                    certificates = null;
                    cRLs = null;
                }
                CACertsResponse cACertsResponse = new CACertsResponse(certificates, cRLs, eSTRequestBuild, eSTResponseDoRequest.getSource(), this.clientProvider.isTrusted());
                try {
                    eSTResponseDoRequest.close();
                    return cACertsResponse;
                } catch (Exception e) {
                    if (e instanceof ESTException) {
                        throw e;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Get CACerts: ");
                    sb6.append(url.toString());
                    throw new ESTException(StringBuilderCache.release(sb6), e, eSTResponseDoRequest.getStatusCode(), null);
                }
            } catch (Throwable th2) {
                th = th2;
                eSTResponse = eSTResponseDoRequest;
                try {
                    if (th instanceof ESTException) {
                        throw th;
                    }
                    throw new ESTException(th.getMessage(), th);
                } catch (Throwable th3) {
                    if (eSTResponse != null) {
                        try {
                            eSTResponse.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public CSRRequestResponse getCSRAttributes() throws Exception {
        ESTResponse eSTResponseDoRequest;
        URL url;
        ESTRequest eSTRequestBuild;
        CSRAttributesResponse cSRAttributesResponse;
        if (!this.clientProvider.isTrusted()) {
            throw new IllegalStateException("No trust anchors.");
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.server);
            sb.append("/csrattrs");
            url = new URL(StringBuilderCache.release(sb));
            ESTClient eSTClientMakeClient = this.clientProvider.makeClient();
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder("GET", url);
            eSTRequestBuilder.withClient(eSTClientMakeClient);
            eSTRequestBuild = eSTRequestBuilder.build();
            eSTResponseDoRequest = eSTClientMakeClient.doRequest(eSTRequestBuild);
        } catch (Throwable th) {
            th = th;
            eSTResponseDoRequest = null;
        }
        try {
            int statusCode = eSTResponseDoRequest.getStatusCode();
            try {
                if (statusCode == 200) {
                    try {
                        if (eSTResponseDoRequest.getContentLength() != null && eSTResponseDoRequest.getContentLength().longValue() > 0) {
                            cSRAttributesResponse = new CSRAttributesResponse(CsrAttrs.getInstance(ASN1Sequence.getInstance(new ASN1InputStream(eSTResponseDoRequest.getInputStream()).readObject())));
                        }
                        eSTResponseDoRequest.close();
                        return new CSRRequestResponse(cSRAttributesResponse, eSTResponseDoRequest.getSource());
                    } catch (Throwable th2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Decoding CACerts: ");
                        sb2.append(url.toString());
                        sb2.append(" ");
                        sb2.append(th2.getMessage());
                        throw new ESTException(StringBuilderCache.release(sb2), th2, eSTResponseDoRequest.getStatusCode(), eSTResponseDoRequest.getInputStream());
                    }
                }
                if (statusCode != 204 && statusCode != 404) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CSR Attribute request: ");
                    sb3.append(eSTRequestBuild.getURL().toString());
                    throw new ESTException(StringBuilderCache.release(sb3), null, eSTResponseDoRequest.getStatusCode(), eSTResponseDoRequest.getInputStream());
                }
                eSTResponseDoRequest.close();
                return new CSRRequestResponse(cSRAttributesResponse, eSTResponseDoRequest.getSource());
            } catch (Exception e) {
                if (e instanceof ESTException) {
                    throw e;
                }
                throw new ESTException(e.getMessage(), e, eSTResponseDoRequest.getStatusCode(), null);
            }
            cSRAttributesResponse = null;
        } catch (Throwable th3) {
            th = th3;
            try {
                if (th instanceof ESTException) {
                    throw th;
                }
                throw new ESTException(th.getMessage(), th);
            } catch (Throwable th4) {
                if (eSTResponseDoRequest != null) {
                    try {
                        eSTResponseDoRequest.close();
                    } catch (Exception unused) {
                    }
                }
                throw th4;
            }
        }
    }

    public EnrollmentResponse handleEnrollResponse(ESTResponse eSTResponse) throws ESTException {
        long time;
        ESTRequest originalRequest = eSTResponse.getOriginalRequest();
        Throwable th = null;
        if (eSTResponse.getStatusCode() != 202) {
            if (eSTResponse.getStatusCode() == 200) {
                try {
                    return new EnrollmentResponse(new SimplePKIResponse(ContentInfo.getInstance(new ASN1InputStream(eSTResponse.getInputStream()).readObject())).getCertificates(), -1L, null, eSTResponse.getSource());
                } catch (CMCException e) {
                    throw new ESTException(e.getMessage(), e.getCause());
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Simple Enroll: ");
            sb.append(originalRequest.getURL().toString());
            throw new ESTException(StringBuilderCache.release(sb), null, eSTResponse.getStatusCode(), eSTResponse.getInputStream());
        }
        String header = eSTResponse.getHeader("Retry-After");
        try {
            if (header == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Got Status 202 but not Retry-After header from: ");
                sb2.append(originalRequest.getURL().toString());
                throw new ESTException(StringBuilderCache.release(sb2));
            }
            try {
                time = System.currentTimeMillis() + (Long.parseLong(header) * 1000);
            } catch (NumberFormatException unused) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                time = simpleDateFormat.parse(header).getTime();
            }
            th = null;
            return new EnrollmentResponse(null, time, originalRequest, eSTResponse.getSource());
        } catch (Exception e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Unable to parse Retry-After header:");
            sb3.append(originalRequest.getURL().toString());
            sb3.append(" ");
            sb3.append(e2.getMessage());
            throw new ESTException(StringBuilderCache.release(sb3), th, eSTResponse.getStatusCode(), eSTResponse.getInputStream());
        }
    }

    public EnrollmentResponse simpleEnroll(EnrollmentResponse enrollmentResponse) throws IOException {
        if (!this.clientProvider.isTrusted()) {
            throw new IllegalStateException("No trust anchors.");
        }
        ESTResponse eSTResponseDoRequest = null;
        try {
            ESTClient eSTClientMakeClient = this.clientProvider.makeClient();
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder(enrollmentResponse.getRequestToRetry());
            eSTRequestBuilder.withClient(eSTClientMakeClient);
            eSTResponseDoRequest = eSTClientMakeClient.doRequest(eSTRequestBuilder.build());
            return handleEnrollResponse(eSTResponseDoRequest);
        } catch (Throwable th) {
            try {
                if (th instanceof ESTException) {
                    throw th;
                }
                throw new ESTException(th.getMessage(), th);
            } finally {
                if (eSTResponseDoRequest != null) {
                    eSTResponseDoRequest.close();
                }
            }
        }
    }

    public EnrollmentResponse simpleEnroll(boolean z, PKCS10CertificationRequest pKCS10CertificationRequest, ESTAuth eSTAuth) throws IOException {
        if (!this.clientProvider.isTrusted()) {
            throw new IllegalStateException("No trust anchors.");
        }
        ESTResponse eSTResponseDoRequest = null;
        try {
            byte[] bytes = annotateRequest(pKCS10CertificationRequest.getEncoded()).getBytes();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.server);
            sb.append(z ? "/simplereenroll" : "/simpleenroll");
            URL url = new URL(StringBuilderCache.release(sb));
            ESTClient eSTClientMakeClient = this.clientProvider.makeClient();
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder("POST", url);
            eSTRequestBuilder.withData(bytes);
            eSTRequestBuilder.withClient(eSTClientMakeClient);
            eSTRequestBuilder.addHeader("Content-Type", "application/pkcs10");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(bytes.length);
            eSTRequestBuilder.addHeader("Content-Length", StringBuilderCache.release(sb2));
            eSTRequestBuilder.addHeader("Content-Transfer-Encoding", "base64");
            if (eSTAuth != null) {
                eSTAuth.applyAuth(eSTRequestBuilder);
            }
            eSTResponseDoRequest = eSTClientMakeClient.doRequest(eSTRequestBuilder.build());
            return handleEnrollResponse(eSTResponseDoRequest);
        } catch (Throwable th) {
            try {
                if (th instanceof ESTException) {
                    throw th;
                }
                throw new ESTException(th.getMessage(), th);
            } finally {
                if (eSTResponseDoRequest != null) {
                    eSTResponseDoRequest.close();
                }
            }
        }
    }

    public EnrollmentResponse simpleEnrollPoP(boolean z, final PKCS10CertificationRequestBuilder pKCS10CertificationRequestBuilder, final ContentSigner contentSigner, ESTAuth eSTAuth) throws IOException {
        if (!this.clientProvider.isTrusted()) {
            throw new IllegalStateException("No trust anchors.");
        }
        ESTResponse eSTResponseDoRequest = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.server);
            sb.append(z ? "/simplereenroll" : "/simpleenroll");
            URL url = new URL(StringBuilderCache.release(sb));
            ESTClient eSTClientMakeClient = this.clientProvider.makeClient();
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder("POST", url);
            eSTRequestBuilder.withClient(eSTClientMakeClient);
            eSTRequestBuilder.withConnectionListener(new ESTSourceConnectionListener() { // from class: org.bouncycastle.est.ESTService.1
                @Override // org.bouncycastle.est.ESTSourceConnectionListener
                public ESTRequest onConnection(Source source, ESTRequest eSTRequest) throws IOException {
                    if (source instanceof TLSUniqueProvider) {
                        TLSUniqueProvider tLSUniqueProvider = (TLSUniqueProvider) source;
                        if (tLSUniqueProvider.isTLSUniqueAvailable()) {
                            PKCS10CertificationRequestBuilder pKCS10CertificationRequestBuilder2 = new PKCS10CertificationRequestBuilder(pKCS10CertificationRequestBuilder);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            pKCS10CertificationRequestBuilder2.setAttribute(PKCSObjectIdentifiers.pkcs_9_at_challengePassword, new DERPrintableString(Base64.toBase64String(tLSUniqueProvider.getTLSUnique())));
                            byteArrayOutputStream.write(ESTService.this.annotateRequest(pKCS10CertificationRequestBuilder2.build(contentSigner).getEncoded()).getBytes());
                            byteArrayOutputStream.flush();
                            ESTRequestBuilder eSTRequestBuilder2 = new ESTRequestBuilder(eSTRequest);
                            eSTRequestBuilder2.withData(byteArrayOutputStream.toByteArray());
                            eSTRequestBuilder2.setHeader("Content-Type", "application/pkcs10");
                            eSTRequestBuilder2.setHeader("Content-Transfer-Encoding", "base64");
                            eSTRequestBuilder2.setHeader("Content-Length", Long.toString(byteArrayOutputStream.size()));
                            return eSTRequestBuilder2.build();
                        }
                    }
                    throw new IOException("Source does not supply TLS unique.");
                }
            });
            if (eSTAuth != null) {
                eSTAuth.applyAuth(eSTRequestBuilder);
            }
            eSTResponseDoRequest = eSTClientMakeClient.doRequest(eSTRequestBuilder.build());
            return handleEnrollResponse(eSTResponseDoRequest);
        } catch (Throwable th) {
            try {
                if (th instanceof ESTException) {
                    throw th;
                }
                throw new ESTException(th.getMessage(), th);
            } finally {
                if (eSTResponseDoRequest != null) {
                    eSTResponseDoRequest.close();
                }
            }
        }
    }
}
