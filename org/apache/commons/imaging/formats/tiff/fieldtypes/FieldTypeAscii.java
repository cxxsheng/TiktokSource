package org.apache.commons.imaging.formats.tiff.fieldtypes;

import java.nio.charset.StandardCharsets;
import org.apache.commons.imaging.formats.tiff.TiffField;

/* loaded from: classes41.dex */
public class FieldTypeAscii extends FieldType {
    @Override // org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType
    public Object getValue(TiffField tiffField) {
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        int i = 1;
        for (int i2 = 0; i2 < byteArrayValue.length - 1; i2++) {
            if (byteArrayValue[i2] == 0) {
                i++;
            }
        }
        String[] strArr = new String[i];
        strArr[0] = "";
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < byteArrayValue.length; i5++) {
            if (byteArrayValue[i5] == 0) {
                strArr[i4] = new String(byteArrayValue, i3, i5 - i3, StandardCharsets.UTF_8);
                i3 = i5 + 1;
                i4++;
            }
        }
        if (i3 < byteArrayValue.length) {
            strArr[i4] = new String(byteArrayValue, i3, byteArrayValue.length - i3, StandardCharsets.UTF_8);
        }
        if (i == 1) {
            return strArr[0];
        }
        return strArr;
    }

    public FieldTypeAscii(int i, String str) {
        super(i, str, 1);
    }
}
