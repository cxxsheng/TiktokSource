package org.apache.commons.imaging.formats.tiff.taginfos;

import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoDouble extends TagInfo {
    public TagInfoDouble(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.DOUBLE, 1, tiffDirectoryType);
    }
}
