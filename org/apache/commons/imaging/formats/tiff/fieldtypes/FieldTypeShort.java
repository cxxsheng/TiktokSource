package org.apache.commons.imaging.formats.tiff.fieldtypes;

import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeShort extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (tiffField.getCount() == 1) {
            return Short.valueOf(ByteConversions.toShort(byteArrayValue, tiffField.getByteOrder()));
        }
        return ByteConversions.toShorts(byteArrayValue, tiffField.getByteOrder());
    }

    public FieldTypeShort(int i, String str) {
        super(i, str, 2);
    }
}
