package com.tencent.wcdb.compat;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes37.dex */
public class SQLiteCipherSpec {
    public static final String[] HMAC_ALGO_MAPPING = {"HMAC_SHA1", "HMAC_SHA256", "HMAC_SHA512"};
    public static final String[] PBKDF2_ALGO_MAPPING = {"PBKDF2_HMAC_SHA1", "PBKDF2_HMAC_SHA256", "PBKDF2_HMAC_SHA512"};
    public int cipherVersion;
    public int hmacAlgorithm;
    public boolean hmacEnabled;
    public int kdfAlgorithm;
    public int kdfIteration;
    public int pageSize;

    public SQLiteCipherSpec() {
        this.hmacEnabled = true;
        this.hmacAlgorithm = -1;
        this.kdfAlgorithm = -1;
        this.pageSize = 4096;
    }

    public SQLiteCipherSpec setPageSize(int i) {
        this.pageSize = i;
        return this;
    }

    public SQLiteCipherSpec setHmacAlgorithm(int i) {
        if (this.hmacAlgorithm != i) {
            this.hmacAlgorithm = i;
            this.cipherVersion = -1;
        }
        return this;
    }

    public SQLiteCipherSpec setKDFIteration(int i) {
        if (this.kdfIteration != i) {
            this.kdfIteration = i;
            this.cipherVersion = -1;
        }
        return this;
    }

    public SQLiteCipherSpec setKdfAlgorithm(int i) {
        if (this.kdfAlgorithm != i) {
            this.kdfAlgorithm = i;
            this.cipherVersion = -1;
        }
        return this;
    }

    public SQLiteCipherSpec withHMACEnabled(boolean z) {
        if (this.hmacEnabled != z) {
            this.hmacEnabled = z;
            this.cipherVersion = -1;
        }
        return this;
    }

    public SQLiteCipherSpec(SQLiteCipherSpec sQLiteCipherSpec) {
        this.hmacEnabled = true;
        this.hmacAlgorithm = -1;
        this.kdfAlgorithm = -1;
        this.pageSize = 4096;
        this.kdfIteration = sQLiteCipherSpec.kdfIteration;
        this.hmacEnabled = sQLiteCipherSpec.hmacEnabled;
        this.hmacAlgorithm = sQLiteCipherSpec.hmacAlgorithm;
        this.kdfAlgorithm = sQLiteCipherSpec.kdfAlgorithm;
        this.cipherVersion = sQLiteCipherSpec.cipherVersion;
        this.pageSize = sQLiteCipherSpec.pageSize;
    }

    public SQLiteCipherSpec setSQLCipherVersion(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.cipherVersion = 4;
                        this.hmacEnabled = true;
                        this.kdfIteration = 256000;
                        this.hmacAlgorithm = 2;
                        this.kdfAlgorithm = 2;
                        return this;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported SQLCipher version: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                this.cipherVersion = 3;
                this.hmacEnabled = true;
                this.kdfIteration = 64000;
                this.hmacAlgorithm = 0;
                this.kdfAlgorithm = 0;
                return this;
            }
            this.cipherVersion = 2;
            this.hmacEnabled = true;
            this.kdfIteration = ReportExperiment.REPORT_RANDOM_MAX;
            this.hmacAlgorithm = 0;
            this.kdfAlgorithm = 0;
            return this;
        }
        this.cipherVersion = 1;
        this.hmacEnabled = false;
        this.kdfIteration = ReportExperiment.REPORT_RANDOM_MAX;
        this.hmacAlgorithm = 0;
        this.kdfAlgorithm = 0;
        return this;
    }
}
