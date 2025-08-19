package org.apache.commons.imaging.formats.tiff.taginfos;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.formats.tiff.TiffField;
import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldTypeAscii;
import org.apache.commons.imaging.internal.Debug;

/* loaded from: classes41.dex */
public final class TagInfoGpsText extends TagInfo {
    public static final TextEncoding[] TEXT_ENCODINGS;
    public static final TextEncoding TEXT_ENCODING_ASCII;
    public static final TextEncoding TEXT_ENCODING_JIS;
    public static final TextEncoding TEXT_ENCODING_UNDEFINED;
    public static final TextEncoding TEXT_ENCODING_UNICODE_BE;
    public static final TextEncoding TEXT_ENCODING_UNICODE_LE;

    static {
        TextEncoding textEncoding = new TextEncoding(new byte[]{65, 83, 67, 73, 73, 0, 0, 0}, "US-ASCII");
        TEXT_ENCODING_ASCII = textEncoding;
        TextEncoding textEncoding2 = new TextEncoding(new byte[]{74, 73, 83, 0, 0, 0, 0, 0}, "JIS");
        TEXT_ENCODING_JIS = textEncoding2;
        TextEncoding textEncoding3 = new TextEncoding(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16LE");
        TEXT_ENCODING_UNICODE_LE = textEncoding3;
        TextEncoding textEncoding4 = new TextEncoding(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16BE");
        TEXT_ENCODING_UNICODE_BE = textEncoding4;
        TextEncoding textEncoding5 = new TextEncoding(new byte[]{0, 0, 0, 0, 0, 0, 0, 0}, "ISO-8859-1");
        TEXT_ENCODING_UNDEFINED = textEncoding5;
        TEXT_ENCODINGS = new TextEncoding[]{textEncoding, textEncoding2, textEncoding3, textEncoding4, textEncoding5};
    }

    @Override // org.apache.commons.imaging.formats.tiff.taginfos.TagInfo
    public String getValue(TiffField tiffField) throws UnsupportedEncodingException, ImageReadException {
        FieldType fieldType = tiffField.getFieldType();
        FieldTypeAscii fieldTypeAscii = FieldType.ASCII;
        if (fieldType == fieldTypeAscii) {
            Object value = fieldTypeAscii.getValue(tiffField);
            if (value instanceof String) {
                return (String) value;
            }
            if (value instanceof String[]) {
                return ((String[]) value)[0];
            }
            throw new ImageReadException("Unexpected ASCII type decoded");
        }
        if (tiffField.getFieldType() != FieldType.UNDEFINED && tiffField.getFieldType() != FieldType.BYTE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("entry.type: ");
            sb.append(tiffField.getFieldType());
            Debug.debug(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("entry.directoryType: ");
            sb2.append(tiffField.getDirectoryType());
            Debug.debug(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("entry.type: ");
            sb3.append(tiffField.getDescriptionWithoutValue());
            Debug.debug(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("entry.type: ");
            sb4.append(tiffField.getFieldType());
            Debug.debug(StringBuilderCache.release(sb4));
            throw new ImageReadException("GPS text field not encoded as bytes.");
        }
        byte[] byteArrayValue = tiffField.getByteArrayValue();
        if (byteArrayValue.length < 8) {
            return new String(byteArrayValue, StandardCharsets.US_ASCII);
        }
        for (TextEncoding textEncoding : TEXT_ENCODINGS) {
            byte[] bArr = textEncoding.prefix;
            if (BinaryFunctions.compareBytes(byteArrayValue, 0, bArr, 0, bArr.length)) {
                try {
                    byte[] bArr2 = textEncoding.prefix;
                    String str = new String(byteArrayValue, bArr2.length, byteArrayValue.length - bArr2.length, textEncoding.encodingName);
                    byte[] bytes = str.getBytes(textEncoding.encodingName);
                    if (BinaryFunctions.compareBytes(byteArrayValue, textEncoding.prefix.length, bytes, 0, bytes.length)) {
                        return str;
                    }
                } catch (UnsupportedEncodingException e) {
                    throw new ImageReadException(e.getMessage(), e);
                }
            }
        }
        return new String(byteArrayValue, StandardCharsets.US_ASCII);
    }

    public static final class TextEncoding {
        public final String encodingName;
        public final byte[] prefix;

        public TextEncoding(byte[] bArr, String str) {
            this.prefix = bArr;
            this.encodingName = str;
        }
    }

    public TagInfoGpsText(String str, int i, TiffDirectoryType tiffDirectoryType) {
        super(str, i, FieldType.UNDEFINED, -1, tiffDirectoryType);
    }
}
