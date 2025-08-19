package org.bouncycastle.openssl.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.pkix.jcajce.JcaPKIXIdentity;

/* loaded from: classes41.dex */
public class JcaPKIXIdentityBuilder {
    public JcaPEMKeyConverter keyConverter = new JcaPEMKeyConverter();
    public JcaX509CertificateConverter certConverter = new JcaX509CertificateConverter();

    private void checkFile(File file) throws IOException {
        if (file.canRead()) {
            if (file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unable to open file ");
                sb.append(file.getPath());
                sb.append(" for reading.");
                throw new IOException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to open ");
            sb2.append(file.getPath());
            sb2.append(": it does not exist.");
            throw new FileNotFoundException(StringBuilderCache.release(sb2));
        }
    }

    public JcaPKIXIdentity build(File file, File file2) throws IOException {
        checkFile(file);
        checkFile(file2);
        FileInputStream fileInputStream = new FileInputStream(file);
        FileInputStream fileInputStream2 = new FileInputStream(file2);
        JcaPKIXIdentity jcaPKIXIdentityBuild = build(fileInputStream, fileInputStream2);
        fileInputStream.close();
        fileInputStream2.close();
        return jcaPKIXIdentityBuild;
    }

    public JcaPKIXIdentity build(InputStream inputStream, InputStream inputStream2) throws IOException {
        JcaPEMKeyConverter jcaPEMKeyConverter;
        PrivateKeyInfo privateKeyInfo;
        Object object = new PEMParser(new InputStreamReader(inputStream)).readObject();
        if (object instanceof PEMKeyPair) {
            jcaPEMKeyConverter = this.keyConverter;
            privateKeyInfo = ((PEMKeyPair) object).getPrivateKeyInfo();
        } else {
            if (!(object instanceof PrivateKeyInfo)) {
                throw new IOException("unrecognised private key file");
            }
            jcaPEMKeyConverter = this.keyConverter;
            privateKeyInfo = (PrivateKeyInfo) object;
        }
        PrivateKey privateKey = jcaPEMKeyConverter.getPrivateKey(privateKeyInfo);
        PEMParser pEMParser = new PEMParser(new InputStreamReader(inputStream2));
        ArrayList arrayList = new ArrayList();
        while (true) {
            Object object2 = pEMParser.readObject();
            if (object2 == null) {
                return new JcaPKIXIdentity(privateKey, (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]));
            }
            arrayList.add(this.certConverter.getCertificate((X509CertificateHolder) object2));
        }
    }

    public JcaPKIXIdentityBuilder setProvider(String str) {
        JcaPEMKeyConverter jcaPEMKeyConverter = this.keyConverter;
        jcaPEMKeyConverter.setProvider(str);
        this.keyConverter = jcaPEMKeyConverter;
        JcaX509CertificateConverter jcaX509CertificateConverter = this.certConverter;
        jcaX509CertificateConverter.setProvider(str);
        this.certConverter = jcaX509CertificateConverter;
        return this;
    }

    public JcaPKIXIdentityBuilder setProvider(Provider provider) {
        JcaPEMKeyConverter jcaPEMKeyConverter = this.keyConverter;
        jcaPEMKeyConverter.setProvider(provider);
        this.keyConverter = jcaPEMKeyConverter;
        JcaX509CertificateConverter jcaX509CertificateConverter = this.certConverter;
        jcaX509CertificateConverter.setProvider(provider);
        this.certConverter = jcaX509CertificateConverter;
        return this;
    }
}
