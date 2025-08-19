package org.apache.commons.imaging.formats.tiff.taginfos;

import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoRational extends TagInfo {
    public TagInfoRational(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.RATIONAL, 1, tiffDirectoryType);
    }
}
