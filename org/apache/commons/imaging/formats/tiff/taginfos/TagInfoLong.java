package org.apache.commons.imaging.formats.tiff.taginfos;

import java.nio.ByteOrder;
import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoLong extends TagInfo {
    public int getValue(ByteOrder byteOrder, byte[] bArr) {
        return ByteConversions.toInt(bArr, byteOrder);
    }

    public TagInfoLong(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.LONG, 1, tiffDirectoryType);
    }

    public TagInfoLong(String str, int i, TiffDirectoryType tiffDirectoryType, boolean z) {
        super(str, i, FieldType.LONG, 1, tiffDirectoryType, z);
    }
}
