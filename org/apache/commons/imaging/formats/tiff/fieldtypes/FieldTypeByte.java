package org.apache.commons.imaging.formats.tiff.fieldtypes;

import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeByte extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (tiffField.getCount() == 1) {
            return Byte.valueOf(byteArrayValue[0]);
        }
        return byteArrayValue;
    }

    public FieldTypeByte(int i, String str) {
        super(i, str, 1);
    }
}
