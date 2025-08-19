package org.apache.commons.imaging.formats.tiff.fieldtypes;

import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeFloat extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (tiffField.getCount() == 1) {
            return Float.valueOf(ByteConversions.toFloat(byteArrayValue, tiffField.getByteOrder()));
        }
        return ByteConversions.toFloats(byteArrayValue, tiffField.getByteOrder());
    }

    public FieldTypeFloat(int i, String str) {
        super(i, str, 4);
    }
}
