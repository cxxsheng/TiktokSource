package com.ss.byterts.base.utils;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes3.dex */
public class X509Util {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Context applicationContext;
    public static CertificateFactory sCertificateFactory;
    public static X509TrustManagerImplementation sDefaultTrustManager;
    public static boolean sDisableNativeCodeForTest;
    public static boolean sLoadedSystemKeyStore;
    public static File sSystemCertificateDirectory;
    public static KeyStore sSystemKeyStore;
    public static Set<Pair<X500Principal, PublicKey>> sSystemTrustAnchorCache;
    public static KeyStore sTestKeyStore;
    public static X509TrustManagerImplementation sTestTrustManager;
    public static TrustStorageListener sTrustStorageListener;
    public static final Object sLock = new Object();
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public interface Natives {
        void notifyKeyChainChanged();
    }

    public interface X509TrustManagerImplementation {
        List<X509Certificate> checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2);
    }

    public static final class TrustStorageListener extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_ss_byterts_base_utils_X509Util$TrustStorageListener_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_ss_byterts_base_utils_X509Util$TrustStorageListener_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_byterts_base_utils_X509Util$TrustStorageListener_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public TrustStorageListener() {
        }

        public void com_ss_byterts_base_utils_X509Util$TrustStorageListener__onReceive$___twin___(Context context, Intent intent) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (!"android.security.action.KEYCHAIN_CHANGED".equals(intent.getAction()) && !"android.security.action.TRUST_STORE_CHANGED".equals(intent.getAction()) && (!"android.security.action.KEY_ACCESS_CHANGED".equals(intent.getAction()) || intent.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false))) {
                    return;
                }
            } else if (!"android.security.STORAGE_CHANGED".equals(intent.getAction())) {
                return;
            }
            try {
                X509Util.reloadDefaultTrustManager();
            } catch (KeyStoreException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util$TrustStorageListener", "com_ss_byterts_base_utils_X509Util$TrustStorageListener__onReceive$___twin___", "java/security/KeyStoreException", ProfileManager.VERSION);
            } catch (NoSuchAlgorithmException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt18.ba.ut.X509Util$TrustStorageListener", "com_ss_byterts_base_utils_X509Util$TrustStorageListener__onReceive$___twin___", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            } catch (CertificateException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt18.ba.ut.X509Util$TrustStorageListener", "com_ss_byterts_base_utils_X509Util$TrustStorageListener__onReceive$___twin___", "java/security/cert/CertificateException", ProfileManager.VERSION);
            }
        }

        public static void com_ss_byterts_base_utils_X509Util$TrustStorageListener_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(TrustStorageListener trustStorageListener, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_ss_byterts_base_utils_X509Util$TrustStorageListener_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(trustStorageListener, context, intent);
        }

        public static void com_ss_byterts_base_utils_X509Util$TrustStorageListener_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(TrustStorageListener trustStorageListener, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            trustStorageListener.com_ss_byterts_base_utils_X509Util$TrustStorageListener__onReceive$___twin___(context, intent);
        }
    }

    public static void ensureInitialized() {
        synchronized (sLock) {
            ensureInitializedLocked();
        }
    }

    public static void reloadDefaultTrustManager() {
        synchronized (sLock) {
            sDefaultTrustManager = null;
            sSystemTrustAnchorCache = null;
            ensureInitializedLocked();
        }
    }

    public static void reloadTestTrustManager() {
        sTestTrustManager = createTrustManager(sTestKeyStore);
    }

    public static void clearTestRootCertificates() {
        ensureInitialized();
        synchronized (sLock) {
            try {
                sTestKeyStore.load(null);
                reloadTestTrustManager();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util", "clearTestRootCertificates", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static void ensureInitializedLocked() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (sCertificateFactory == null) {
            sCertificateFactory = CertificateFactory.getInstance("X.509");
        }
        if (sDefaultTrustManager == null) {
            sDefaultTrustManager = createTrustManager(null);
        }
        if (!sLoadedSystemKeyStore) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                sSystemKeyStore = keyStore;
                try {
                    keyStore.load(null);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util", "ensureInitializedLocked", "java/io/IOException", ProfileManager.VERSION);
                }
                new StringBuilder();
                sSystemCertificateDirectory = new File(O.C(System.getenv("ANDROID_ROOT"), "/etc/security/cacerts"));
            } catch (KeyStoreException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt18.ba.ut.X509Util", "ensureInitializedLocked", "java/security/KeyStoreException", ProfileManager.VERSION);
            }
            sLoadedSystemKeyStore = true;
        }
        if (sSystemTrustAnchorCache == null) {
            sSystemTrustAnchorCache = new HashSet();
        }
        if (sTestKeyStore == null) {
            KeyStore keyStore2 = KeyStore.getInstance(KeyStore.getDefaultType());
            sTestKeyStore = keyStore2;
            try {
                keyStore2.load(null);
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt18.ba.ut.X509Util", "ensureInitializedLocked", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        if (sTestTrustManager == null) {
            sTestTrustManager = createTrustManager(sTestKeyStore);
        }
        if (sTrustStorageListener == null) {
            sTrustStorageListener = new TrustStorageListener();
            IntentFilter intentFilter = new IntentFilter();
            if (Build.VERSION.SDK_INT >= 26) {
                intentFilter.addAction("android.security.action.KEYCHAIN_CHANGED");
                intentFilter.addAction("android.security.action.KEY_ACCESS_CHANGED");
                intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
            } else {
                intentFilter.addAction("android.security.STORAGE_CHANGED");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, sTrustStorageListener, intentFilter);
        }
    }

    public static void setDisableNativeCodeForTest(boolean z) {
        sDisableNativeCodeForTest = z;
    }

    public static final class X509TrustManagerIceCreamSandwich implements X509TrustManagerImplementation {
        public final X509TrustManager mTrustManager;

        public X509TrustManagerIceCreamSandwich(X509TrustManager x509TrustManager) {
            this.mTrustManager = x509TrustManager;
        }

        @Override // com.ss.byterts.base.utils.X509Util.X509TrustManagerImplementation
        public List<X509Certificate> checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2) throws CertificateException {
            try {
                this.mTrustManager.checkServerTrusted(x509CertificateArr, str);
                return Collections.emptyList();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util$X509TrustManagerIceCreamSandwich", "checkServerTrusted", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw new CertificateException(e);
            }
        }
    }

    public static final class X509TrustManagerJellyBean implements X509TrustManagerImplementation {
        public final X509TrustManagerExtensions mTrustManagerExtensions;

        public X509TrustManagerJellyBean(X509TrustManager x509TrustManager) {
            this.mTrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        }

        @Override // com.ss.byterts.base.utils.X509Util.X509TrustManagerImplementation
        public List<X509Certificate> checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2) throws CertificateException {
            try {
                return this.mTrustManagerExtensions.checkServerTrusted(x509CertificateArr, str, str2);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util$X509TrustManagerJellyBean", "checkServerTrusted", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw new CertificateException(e);
            }
        }
    }

    public static void initializeContext(Context context) {
        if (context != null) {
            applicationContext = context;
            return;
        }
        throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
    }

    public static X509Certificate createCertificateFromBytes(byte[] bArr) {
        ensureInitialized();
        return (X509Certificate) sCertificateFactory.generateCertificate(new ByteArrayInputStream(bArr));
    }

    public static void addTestRootCertificate(byte[] bArr) {
        ensureInitialized();
        X509Certificate x509CertificateCreateCertificateFromBytes = createCertificateFromBytes(bArr);
        synchronized (sLock) {
            KeyStore keyStore = sTestKeyStore;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("root_cert_");
            sb.append(Integer.toString(sTestKeyStore.size()));
            keyStore.setCertificateEntry(StringBuilderCache.release(sb), x509CertificateCreateCertificateFromBytes);
            reloadTestTrustManager();
        }
    }

    public static String hashPrincipal(X500Principal x500Principal) {
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(x500Principal.getEncoded());
        char[] cArr = new char[8];
        int i = 0;
        do {
            int i2 = i * 2;
            char[] cArr2 = HEX_DIGITS;
            byte b = bArrDigest[3 - i];
            cArr[i2] = cArr2[(b >> 4) & 15];
            cArr[i2 + 1] = cArr2[b & 15];
            i++;
        } while (i < 4);
        return new String(cArr);
    }

    public static X509TrustManagerImplementation createTrustManager(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        try {
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    try {
                        return new X509TrustManagerJellyBean((X509TrustManager) trustManager);
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util", "createTrustManager", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        trustManager.getClass();
                    }
                }
            }
            return null;
        } catch (RuntimeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt18.ba.ut.X509Util", "createTrustManager", "java/lang/RuntimeException", ProfileManager.VERSION);
            throw new KeyStoreException(e2);
        }
    }

    public static boolean verifyKeyUsage(X509Certificate x509Certificate) throws CertificateParsingException {
        try {
            List<String> extendedKeyUsage = x509Certificate.getExtendedKeyUsage();
            if (extendedKeyUsage == null) {
                return true;
            }
            for (String str : extendedKeyUsage) {
                if (str.equals("1.3.6.1.5.5.7.3.1") || str.equals("2.5.29.37.0") || str.equals("2.16.840.1.113730.4.1") || str.equals("1.3.6.1.4.1.311.10.3.3")) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util", "verifyKeyUsage", "java/lang/NullPointerException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isKnownRoot(X509Certificate x509Certificate) throws KeyStoreException {
        if (sSystemKeyStore == null) {
            return false;
        }
        Pair<X500Principal, PublicKey> pair = new Pair<>(x509Certificate.getSubjectX500Principal(), x509Certificate.getPublicKey());
        if (sSystemTrustAnchorCache.contains(pair)) {
            return true;
        }
        String strHashPrincipal = hashPrincipal(x509Certificate.getSubjectX500Principal());
        int i = 0;
        while (true) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strHashPrincipal);
            sb.append('.');
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            if (!new File(sSystemCertificateDirectory, strRelease).exists()) {
                return false;
            }
            KeyStore keyStore = sSystemKeyStore;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("system:");
            sb2.append(strRelease);
            Certificate certificate = keyStore.getCertificate(StringBuilderCache.release(sb2));
            if (certificate != null && (certificate instanceof X509Certificate)) {
                X509Certificate x509Certificate2 = (X509Certificate) certificate;
                if (x509Certificate.getSubjectX500Principal().equals(x509Certificate2.getSubjectX500Principal()) && x509Certificate.getPublicKey().equals(x509Certificate2.getPublicKey())) {
                    sSystemTrustAnchorCache.add(pair);
                    return true;
                }
            }
            i++;
        }
    }

    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] bArr, String str, String str2) throws CertificateNotYetValidException, CertificateExpiredException {
        List<X509Certificate> listCheckServerTrusted;
        boolean zIsKnownRoot;
        if (bArr != null && bArr.length != 0 && bArr[0] != null) {
            try {
                ensureInitialized();
                ArrayList arrayList = new ArrayList();
                try {
                    arrayList.add(createCertificateFromBytes(bArr[0]));
                    for (int i = 1; i < bArr.length; i++) {
                        try {
                            arrayList.add(createCertificateFromBytes(bArr[i]));
                        } catch (CertificateException e) {
                            CatcherTrace.reportThrowable(e, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                        }
                    }
                    X509Certificate[] x509CertificateArr = (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
                    try {
                        x509CertificateArr[0].checkValidity();
                        if (!verifyKeyUsage(x509CertificateArr[0])) {
                            return new AndroidCertVerifyResult(-6);
                        }
                        synchronized (sLock) {
                            X509TrustManagerImplementation x509TrustManagerImplementation = sDefaultTrustManager;
                            if (x509TrustManagerImplementation == null) {
                                return new AndroidCertVerifyResult(-1);
                            }
                            try {
                                listCheckServerTrusted = x509TrustManagerImplementation.checkServerTrusted(x509CertificateArr, str, str2);
                            } catch (CertificateException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                                try {
                                    listCheckServerTrusted = sTestTrustManager.checkServerTrusted(x509CertificateArr, str, str2);
                                } catch (CertificateException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                                    return new AndroidCertVerifyResult(-2);
                                }
                            }
                            if (listCheckServerTrusted.size() > 0) {
                                zIsKnownRoot = isKnownRoot(listCheckServerTrusted.get(listCheckServerTrusted.size() - 1));
                            } else {
                                zIsKnownRoot = false;
                            }
                            return new AndroidCertVerifyResult(0, zIsKnownRoot, listCheckServerTrusted);
                        }
                    } catch (CertificateExpiredException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateExpiredException", ProfileManager.VERSION);
                        return new AndroidCertVerifyResult(-3);
                    } catch (CertificateNotYetValidException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateNotYetValidException", ProfileManager.VERSION);
                        return new AndroidCertVerifyResult(-4);
                    } catch (CertificateException e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                        return new AndroidCertVerifyResult(-1);
                    }
                } catch (CertificateException e7) {
                    CatcherTrace.reportThrowable(e7, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                    return new AndroidCertVerifyResult(-5);
                }
            } catch (CertificateException e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt18.ba.ut.X509Util", "verifyServerCertificates", "java/security/cert/CertificateException", ProfileManager.VERSION);
                return new AndroidCertVerifyResult(-1);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=");
        sb.append(Arrays.deepToString(bArr));
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
