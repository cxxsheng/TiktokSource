package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public final class GeneralPurposeBit implements Cloneable {
    public boolean dataDescriptorFlag;
    public boolean encryptionFlag;
    public boolean languageEncodingFlag;
    public boolean strongEncryptionFlag;

    public boolean usesDataDescriptor() {
        return this.dataDescriptorFlag;
    }

    public boolean usesEncryption() {
        return this.encryptionFlag;
    }

    public boolean usesUTF8ForNames() {
        return this.languageEncodingFlag;
    }

    public byte[] encode() {
        byte[] bArr = new byte[2];
        encode(bArr, 0);
        return bArr;
    }

    public boolean usesStrongEncryption() {
        if (this.encryptionFlag && this.strongEncryptionFlag) {
            return true;
        }
        return false;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.gen46", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new RuntimeException("GeneralPurposeBit is not Cloneable?", e);
        }
    }

    public int hashCode() {
        return (((((((this.encryptionFlag ? 1 : 0) * 17) + (this.strongEncryptionFlag ? 1 : 0)) * 13) + (this.languageEncodingFlag ? 1 : 0)) * 7) + (this.dataDescriptorFlag ? 1 : 0)) * 3;
    }

    public void useDataDescriptor(boolean z) {
        this.dataDescriptorFlag = z;
    }

    public void useEncryption(boolean z) {
        this.encryptionFlag = z;
    }

    public void useUTF8ForNames(boolean z) {
        this.languageEncodingFlag = z;
    }

    public void useStrongEncryption(boolean z) {
        this.strongEncryptionFlag = z;
        if (z) {
            useEncryption(true);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralPurposeBit)) {
            return false;
        }
        GeneralPurposeBit generalPurposeBit = (GeneralPurposeBit) obj;
        if (generalPurposeBit.encryptionFlag != this.encryptionFlag || generalPurposeBit.strongEncryptionFlag != this.strongEncryptionFlag || generalPurposeBit.languageEncodingFlag != this.languageEncodingFlag || generalPurposeBit.dataDescriptorFlag != this.dataDescriptorFlag) {
            return false;
        }
        return true;
    }

    public void encode(byte[] bArr, int i) {
        int i2;
        int i3;
        int i4 = 0;
        if (this.dataDescriptorFlag) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        if (this.languageEncodingFlag) {
            i3 = 2048;
        } else {
            i3 = 0;
        }
        int i5 = i2 | i3 | (this.encryptionFlag ? 1 : 0);
        if (this.strongEncryptionFlag) {
            i4 = 64;
        }
        ZipShort.putShort(i5 | i4, bArr, i);
    }

    public static GeneralPurposeBit parse(byte[] bArr, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int value = ZipShort.getValue(bArr, i);
        GeneralPurposeBit generalPurposeBit = new GeneralPurposeBit();
        boolean z4 = false;
        if ((value & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        generalPurposeBit.useDataDescriptor(z);
        if ((value & 2048) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        generalPurposeBit.useUTF8ForNames(z2);
        if ((value & 64) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        generalPurposeBit.useStrongEncryption(z3);
        if ((value & 1) != 0) {
            z4 = true;
        }
        generalPurposeBit.useEncryption(z4);
        return generalPurposeBit;
    }
}
