package org.apache.commons.imaging.formats.tiff.taginfos;

import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfoSRational extends TagInfo {
    public TagInfoSRational(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.SRATIONAL, 1, tiffDirectoryType);
    }
}
