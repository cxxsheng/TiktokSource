package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class Zip64ExtendedInformationExtraField implements CentralDirectoryParsingZipExtraField {
    public ZipEightByteInteger compressedSize;
    public ZipLong diskStart;
    public byte[] rawCentralDirectoryData;
    public ZipEightByteInteger relativeHeaderOffset;
    public ZipEightByteInteger size;
    public static final ZipShort HEADER_ID = new ZipShort(1);
    public static final byte[] EMPTY = new byte[0];

    public Zip64ExtendedInformationExtraField() {
    }

    public ZipEightByteInteger getCompressedSize() {
        return this.compressedSize;
    }

    public ZipLong getDiskStartNumber() {
        return this.diskStart;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public ZipEightByteInteger getRelativeHeaderOffset() {
        return this.relativeHeaderOffset;
    }

    public ZipEightByteInteger getSize() {
        return this.size;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getLocalFileDataLength() {
        int i;
        if (this.size != null) {
            i = 16;
        } else {
            i = 0;
        }
        return new ZipShort(i);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public byte[] getLocalFileDataData() {
        if (this.size == null) {
            if (this.compressedSize == null) {
                return EMPTY;
            }
        } else if (this.compressedSize != null) {
            byte[] bArr = new byte[16];
            addSizes(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("Zip64 extended information must contain both size values in the local file header.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public byte[] getCentralDirectoryData() {
        byte[] bArr = new byte[getCentralDirectoryLength().getValue()];
        int iAddSizes = addSizes(bArr);
        ZipEightByteInteger zipEightByteInteger = this.relativeHeaderOffset;
        if (zipEightByteInteger != null) {
            System.arraycopy(zipEightByteInteger.getBytes(), 0, bArr, iAddSizes, 8);
            iAddSizes += 8;
        }
        ZipLong zipLong = this.diskStart;
        if (zipLong != null) {
            System.arraycopy(zipLong.getBytes(), 0, bArr, iAddSizes, 4);
        }
        return bArr;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public ZipShort getCentralDirectoryLength() {
        int i;
        int i2;
        int i3 = 8;
        int i4 = 0;
        if (this.size != null) {
            i = 8;
        } else {
            i = 0;
        }
        if (this.compressedSize != null) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        int i5 = i + i2;
        if (this.relativeHeaderOffset == null) {
            i3 = 0;
        }
        int i6 = i5 + i3;
        if (this.diskStart != null) {
            i4 = 4;
        }
        return new ZipShort(i6 + i4);
    }

    public void setCompressedSize(ZipEightByteInteger zipEightByteInteger) {
        this.compressedSize = zipEightByteInteger;
    }

    public void setDiskStartNumber(ZipLong zipLong) {
        this.diskStart = zipLong;
    }

    public void setRelativeHeaderOffset(ZipEightByteInteger zipEightByteInteger) {
        this.relativeHeaderOffset = zipEightByteInteger;
    }

    public void setSize(ZipEightByteInteger zipEightByteInteger) {
        this.size = zipEightByteInteger;
    }

    private int addSizes(byte[] bArr) {
        int i;
        ZipEightByteInteger zipEightByteInteger = this.size;
        if (zipEightByteInteger != null) {
            System.arraycopy(zipEightByteInteger.getBytes(), 0, bArr, 0, 8);
            i = 8;
        } else {
            i = 0;
        }
        ZipEightByteInteger zipEightByteInteger2 = this.compressedSize;
        if (zipEightByteInteger2 != null) {
            System.arraycopy(zipEightByteInteger2.getBytes(), 0, bArr, i, 8);
            return i + 8;
        }
        return i;
    }

    public Zip64ExtendedInformationExtraField(ZipEightByteInteger zipEightByteInteger, ZipEightByteInteger zipEightByteInteger2) {
        this(zipEightByteInteger, zipEightByteInteger2, null, null);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.CentralDirectoryParsingZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i, int i2) throws ZipException {
        byte[] bArr2 = new byte[i2];
        this.rawCentralDirectoryData = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        if (i2 >= 28) {
            parseFromLocalFileData(bArr, i, i2);
            return;
        }
        if (i2 == 24) {
            this.size = new ZipEightByteInteger(bArr, i);
            int i3 = i + 8;
            this.compressedSize = new ZipEightByteInteger(bArr, i3);
            this.relativeHeaderOffset = new ZipEightByteInteger(bArr, i3 + 8);
            return;
        }
        if (i2 % 8 != 4) {
            return;
        }
        this.diskStart = new ZipLong(bArr, (i + i2) - 4);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 == 0) {
            return;
        }
        if (i2 >= 16) {
            this.size = new ZipEightByteInteger(bArr, i);
            int i3 = i + 8;
            this.compressedSize = new ZipEightByteInteger(bArr, i3);
            int i4 = i3 + 8;
            int i5 = i2 - 16;
            if (i5 >= 8) {
                this.relativeHeaderOffset = new ZipEightByteInteger(bArr, i4);
                i4 += 8;
                i5 -= 8;
            }
            if (i5 >= 4) {
                this.diskStart = new ZipLong(bArr, i4);
                return;
            }
            return;
        }
        throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
    }

    public Zip64ExtendedInformationExtraField(ZipEightByteInteger zipEightByteInteger, ZipEightByteInteger zipEightByteInteger2, ZipEightByteInteger zipEightByteInteger3, ZipLong zipLong) {
        this.size = zipEightByteInteger;
        this.compressedSize = zipEightByteInteger2;
        this.relativeHeaderOffset = zipEightByteInteger3;
        this.diskStart = zipLong;
    }

    public void reparseCentralDirectoryData(boolean z, boolean z2, boolean z3, boolean z4) throws ZipException {
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr = this.rawCentralDirectoryData;
        if (bArr != null) {
            int i5 = 0;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            if (z3) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            if (z4) {
                i4 = 4;
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            if (bArr.length >= i8) {
                if (z) {
                    this.size = new ZipEightByteInteger(this.rawCentralDirectoryData, 0);
                    i5 = 8;
                }
                if (z2) {
                    this.compressedSize = new ZipEightByteInteger(this.rawCentralDirectoryData, i5);
                    i5 += 8;
                }
                if (z3) {
                    this.relativeHeaderOffset = new ZipEightByteInteger(this.rawCentralDirectoryData, i5);
                    i5 += 8;
                }
                if (z4) {
                    this.diskStart = new ZipLong(this.rawCentralDirectoryData, i5);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length ");
            sb.append(i8);
            sb.append(" but is ");
            sb.append(this.rawCentralDirectoryData.length);
            throw new ZipException(StringBuilderCache.release(sb));
        }
    }
}
