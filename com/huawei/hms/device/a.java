package com.huawei.hms.device;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import com.huawei.hms.utils.IOUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class a {
    public static X509Certificate a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return a(Base64.decode(str));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCert failed : ");
            sb.append(e.getMessage());
            HMSLog.e("X509CertUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static X509Certificate a(byte[] bArr) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
        } catch (CertificateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to get cert: ");
            sb.append(e.getMessage());
            HMSLog.e("X509CertUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static X509Certificate a(Context context) {
        return a(context, "052root");
    }

    public static List<X509Certificate> b(String str) {
        return b(c(str));
    }

    public static boolean a(List<X509Certificate> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (!a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static List<X509Certificate> b(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static List<String> c(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 1) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
            return arrayList;
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to getCertChain: ");
            sb.append(e.getMessage());
            HMSLog.e("X509CertUtil", StringBuilderCache.release(sb));
            return Collections.emptyList();
        }
    }

    public static boolean a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (5 >= keyUsage.length) {
            return false;
        }
        return keyUsage[5];
    }

    public static boolean a(X509Certificate x509Certificate, String str) {
        return b(x509Certificate, "CN", str);
    }

    public static boolean b(X509Certificate x509Certificate, String str) {
        return b(x509Certificate, "OU", str);
    }

    public static String a(String str, String str2) {
        String upperCase = str.toUpperCase(Locale.getDefault());
        new StringBuilder();
        int iIndexOf = upperCase.indexOf(O.C(str2, "="));
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP, iIndexOf);
        if (iIndexOf2 != -1) {
            return str.substring(iIndexOf + str2.length() + 1, iIndexOf2);
        }
        return str.substring(iIndexOf + str2.length() + 1);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006e: MOVE (r6 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:33882222), block:B:39:0x006e */
    public static X509Certificate a(Context context, String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStreamOpen;
        InputStream inputStream2 = null;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        KeyStore keyStore = KeyStore.getInstance("bks");
                        inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                        try {
                            keyStore.load(inputStreamOpen, "".toCharArray());
                            if (!keyStore.containsAlias(str)) {
                                HMSLog.e("X509CertUtil", O.C("Not include alias ", str));
                                IOUtils.closeQuietly(inputStreamOpen);
                                return null;
                            }
                            Certificate certificate = keyStore.getCertificate(str);
                            if (certificate instanceof X509Certificate) {
                                X509Certificate x509Certificate = (X509Certificate) certificate;
                                x509Certificate.checkValidity();
                                IOUtils.closeQuietly(inputStreamOpen);
                                return x509Certificate;
                            }
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (IOException e) {
                            e = e;
                            HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (KeyStoreException e2) {
                            e = e2;
                            HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (NoSuchAlgorithmException e3) {
                            e = e3;
                            HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (CertificateException e4) {
                            e = e4;
                            HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        inputStreamOpen = null;
                        HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (KeyStoreException e6) {
                        e = e6;
                        inputStreamOpen = null;
                        HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (NoSuchAlgorithmException e7) {
                        e = e7;
                        inputStreamOpen = null;
                        HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (CertificateException e8) {
                        e = e8;
                        inputStreamOpen = null;
                        HMSLog.e("X509CertUtil", O.C("exception:", e.getMessage()));
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.closeQuietly(inputStream2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
            }
        }
        HMSLog.e("X509CertUtil", "args are error");
        return null;
    }

    public static boolean a(X509Certificate x509Certificate, List<X509Certificate> list) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        if (list == null || list.size() == 0) {
            return false;
        }
        if (x509Certificate == null) {
            HMSLog.e("X509CertUtil", "rootCert is null,verify failed ");
            return false;
        }
        PublicKey publicKey = x509Certificate.getPublicKey();
        for (X509Certificate x509Certificate2 : list) {
            if (x509Certificate2 != null) {
                try {
                    x509Certificate2.checkValidity();
                    x509Certificate2.verify(publicKey);
                    publicKey = x509Certificate2.getPublicKey();
                } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("verify failed ");
                    sb.append(e.getMessage());
                    HMSLog.e("X509CertUtil", StringBuilderCache.release(sb));
                }
            }
            return false;
        }
        return a(list);
    }

    public static boolean b(X509Certificate x509Certificate, String str, String str2) {
        if (x509Certificate != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str2.equals(a(x509Certificate.getSubjectDN().getName(), str));
        }
        return false;
    }

    public static boolean a(X509Certificate x509Certificate, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        try {
            Signature signature = Signature.getInstance(x509Certificate.getSigAlgName());
            signature.initVerify(x509Certificate.getPublicKey());
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            HMSLog.e("X509CertUtil", O.C("failed checkSignature : ", e.getMessage()));
            return false;
        }
    }

    public static boolean a(X509Certificate x509Certificate, String str, String str2) {
        try {
            return a(x509Certificate, str.getBytes("UTF-8"), Base64.decode(str2));
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            HMSLog.e("X509CertUtil", O.C(" plainText exception: ", e.getMessage()));
            return false;
        }
    }
}
