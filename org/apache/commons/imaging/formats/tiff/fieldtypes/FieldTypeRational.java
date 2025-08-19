package org.apache.commons.imaging.formats.tiff.fieldtypes;

import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeRational extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (tiffField.getCount() == 1) {
            return ByteConversions.toRational(byteArrayValue, tiffField.getByteOrder());
        }
        return ByteConversions.toRationals(byteArrayValue, tiffField.getByteOrder());
    }

    public FieldTypeRational(int i, String str) {
        super(i, str, 8);
    }
}
