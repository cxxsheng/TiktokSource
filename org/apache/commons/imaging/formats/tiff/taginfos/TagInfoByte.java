package org.apache.commons.imaging.formats.tiff.taginfos;

import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoByte extends TagInfo {
    public TagInfoByte(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.BYTE, 1, tiffDirectoryType);
    }

    public TagInfoByte(String str, int i, FieldType fieldType, TiffDirectoryType tiffDirectoryType) {
        super(str, i, fieldType, 1, tiffDirectoryType);
    }
}
