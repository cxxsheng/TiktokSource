package org.apache.commons.imaging.formats.tiff.fieldtypes;

import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeLong extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (tiffField.getCount() == 1) {
            return Integer.valueOf(ByteConversions.toInt(byteArrayValue, tiffField.getByteOrder()));
        }
        return ByteConversions.toInts(byteArrayValue, tiffField.getByteOrder());
    }

    public FieldTypeLong(int i, String str) {
        super(i, str, 4);
    }
}
