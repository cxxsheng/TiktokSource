package org.apache.commons.imaging.formats.tiff.taginfos;

import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoSLong extends TagInfo {
    public TagInfoSLong(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.SLONG, 1, tiffDirectoryType);
    }
}
