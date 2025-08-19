package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class AsiExtraField implements ZipExtraField, UnixStat, Cloneable {
    public static final ZipShort HEADER_ID = new ZipShort(30062);
    public boolean dirFlag;
    public int gid;
    public int mode;
    public int uid;
    public String link = "";
    public CRC32 crc = new CRC32();

    public int getGroupId() {
        return this.gid;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public String getLinkedFile() {
        return this.link;
    }

    public int getMode() {
        return this.mode;
    }

    public int getUserId() {
        return this.uid;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public byte[] getCentralDirectoryData() {
        return getLocalFileDataData();
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getCentralDirectoryLength() {
        return getLocalFileDataLength();
    }

    public boolean isDirectory() {
        if (this.dirFlag && !isLink()) {
            return true;
        }
        return false;
    }

    public boolean isLink() {
        return !getLinkedFile().isEmpty();
    }

    public Object clone() {
        try {
            AsiExtraField asiExtraField = (AsiExtraField) super.clone();
            asiExtraField.crc = new CRC32();
            return asiExtraField;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.asi", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getLocalFileDataLength() {
        return new ZipShort(getLinkedFile().getBytes().length + 14);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public byte[] getLocalFileDataData() {
        int value = getLocalFileDataLength().getValue() - 4;
        byte[] bArr = new byte[value];
        System.arraycopy(ZipShort.getBytes(getMode()), 0, bArr, 0, 2);
        byte[] bytes = getLinkedFile().getBytes();
        System.arraycopy(ZipLong.getBytes(bytes.length), 0, bArr, 2, 4);
        System.arraycopy(ZipShort.getBytes(getUserId()), 0, bArr, 6, 2);
        System.arraycopy(ZipShort.getBytes(getGroupId()), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.crc.reset();
        this.crc.update(bArr);
        byte[] bArr2 = new byte[value + 4];
        System.arraycopy(ZipLong.getBytes(this.crc.getValue()), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, value);
        return bArr2;
    }

    public void setGroupId(int i) {
        this.gid = i;
    }

    public void setUserId(int i) {
        this.uid = i;
    }

    public void setMode(int i) {
        this.mode = getMode(i);
    }

    public void setDirectory(boolean z) {
        this.dirFlag = z;
        this.mode = getMode(this.mode);
    }

    public void setLinkedFile(String str) {
        this.link = str;
        this.mode = getMode(this.mode);
    }

    public int getMode(int i) {
        int i2;
        if (isLink()) {
            i2 = 40960;
        } else if (isDirectory()) {
            i2 = 16384;
        } else {
            i2 = 32768;
        }
        return (i & 4095) | i2;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        long value = ZipLong.getValue(bArr, i);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        boolean z = false;
        System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.crc.reset();
        this.crc.update(bArr2);
        long value2 = this.crc.getValue();
        if (value == value2) {
            int value3 = ZipShort.getValue(bArr2, 0);
            int value4 = (int) ZipLong.getValue(bArr2, 2);
            if (value4 >= 0 && value4 <= i3 - 10) {
                this.uid = ZipShort.getValue(bArr2, 6);
                this.gid = ZipShort.getValue(bArr2, 8);
                if (value4 == 0) {
                    this.link = "";
                } else {
                    byte[] bArr3 = new byte[value4];
                    System.arraycopy(bArr2, 10, bArr3, 0, value4);
                    this.link = new String(bArr3);
                }
                if ((value3 & 16384) != 0) {
                    z = true;
                }
                setDirectory(z);
                setMode(value3);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad symbolic link name length ");
            sb.append(value4);
            sb.append(" in ASI extra field");
            throw new ZipException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bad CRC checksum ");
        sb2.append(Long.toHexString(value));
        sb2.append(" instead of ");
        sb2.append(Long.toHexString(value2));
        throw new ZipException(StringBuilderCache.release(sb2));
    }
}
