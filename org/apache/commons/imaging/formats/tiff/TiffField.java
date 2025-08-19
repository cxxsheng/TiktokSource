package org.apache.commons.imaging.formats.tiff;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Logger;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfo;

/* loaded from: classes41.dex */
public class TiffField {
    public static final Logger LOGGER = Logger.getLogger(TiffField.class.getName());
    public final ByteOrder byteOrder;
    public final long count;
    public final int directoryType;
    public final FieldType fieldType;
    public final long offset;
    public final int sortHint;
    public final int tag;
    public final TagInfo tagInfo;
    public final byte[] value;

    public ByteOrder getByteOrder() {
        return this.byteOrder;
    }

    public long getCount() {
        return this.count;
    }

    public int getDirectoryType() {
        return this.directoryType;
    }

    public FieldType getFieldType() {
        return this.fieldType;
    }

    public int getTag() {
        return this.tag;
    }

    public TagInfo getTagInfo() {
        return this.tagInfo;
    }

    public byte[] getByteArrayValue() {
        return BinaryFunctions.head(this.value, getBytesLength());
    }

    public int getBytesLength() {
        return ((int) this.count) * this.fieldType.getSize();
    }

    public Object getValue() {
        return getTagInfo().getValue(this);
    }

    public String getValueDescription() {
        try {
            return getValueDescription(getValue());
        } catch (ImageReadException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value: ");
            sb.append(e.getMessage());
            return StringBuilderCache.release(sb);
        }
    }

    public String getDescriptionWithoutValue() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTag());
        sb.append(" (0x");
        sb.append(Integer.toHexString(getTag()));
        sb.append(": ");
        sb.append(getTagInfo().name);
        sb.append("): ");
        return StringBuilderCache.release(sb);
    }

    public int getIntValue() throws ImageReadException {
        Object value = getValue();
        if (value != null) {
            return ((Number) value).intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing value: ");
        sb.append(getTagInfo().getDescription());
        throw new ImageReadException(StringBuilderCache.release(sb));
    }

    public int[] getIntArrayValue() throws ImageReadException {
        Object value = getValue();
        int i = 0;
        if (value instanceof Number) {
            return new int[]{((Number) value).intValue()};
        }
        if (value instanceof Number[]) {
            Number[] numberArr = (Number[]) value;
            int[] iArr = new int[numberArr.length];
            while (i < numberArr.length) {
                iArr[i] = numberArr[i].intValue();
                i++;
            }
            return iArr;
        }
        if (value instanceof short[]) {
            short[] sArr = (short[]) value;
            int[] iArr2 = new int[sArr.length];
            while (i < sArr.length) {
                iArr2[i] = 65535 & sArr[i];
                i++;
            }
            return iArr2;
        }
        if (value instanceof int[]) {
            int[] iArr3 = (int[]) value;
            int[] iArr4 = new int[iArr3.length];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            return iArr4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown value: ");
        sb.append(value);
        sb.append(" for: ");
        sb.append(getTagInfo().getDescription());
        throw new ImageReadException(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getTag());
        sb2.append(" (0x");
        sb2.append(Integer.toHexString(getTag()));
        sb2.append(": ");
        sb2.append(getTagInfo().name);
        sb2.append("): ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getValueDescription());
        sb3.append(" (");
        sb3.append(getCount());
        sb3.append(" ");
        sb3.append(getFieldType().getName());
        sb3.append(")");
        sb.append(StringBuilderCache.release(sb3));
        return sb.toString();
    }

    private String getValueDescription(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        if (obj instanceof String) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("'");
            sb.append(obj.toString().trim());
            sb.append("'");
            return StringBuilderCache.release(sb);
        }
        if (obj instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.ENGLISH).format((Date) obj);
        }
        int i = 0;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                if (i >= objArr.length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (i > 50) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("... (");
                    sb3.append(objArr.length);
                    sb3.append(")");
                    sb2.append(StringBuilderCache.release(sb3));
                    break;
                }
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(obj2.toString());
                i++;
            }
            return sb2.toString();
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            StringBuilder sb4 = new StringBuilder();
            while (true) {
                if (i >= sArr.length) {
                    break;
                }
                short s = sArr[i];
                if (i > 50) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("... (");
                    sb5.append(sArr.length);
                    sb5.append(")");
                    sb4.append(StringBuilderCache.release(sb5));
                    break;
                }
                if (i > 0) {
                    sb4.append(", ");
                }
                sb4.append(Short.toString(s));
                i++;
            }
            return sb4.toString();
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            StringBuilder sb6 = new StringBuilder();
            while (true) {
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                if (i > 50) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("... (");
                    sb7.append(iArr.length);
                    sb7.append(")");
                    sb6.append(StringBuilderCache.release(sb7));
                    break;
                }
                if (i > 0) {
                    sb6.append(", ");
                }
                sb6.append(Integer.toString(i2));
                i++;
            }
            return sb6.toString();
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            StringBuilder sb8 = new StringBuilder();
            while (true) {
                if (i >= jArr.length) {
                    break;
                }
                long j = jArr[i];
                if (i > 50) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("... (");
                    sb9.append(jArr.length);
                    sb9.append(")");
                    sb8.append(StringBuilderCache.release(sb9));
                    break;
                }
                if (i > 0) {
                    sb8.append(", ");
                }
                sb8.append(Long.toString(j));
                i++;
            }
            return sb8.toString();
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            StringBuilder sb10 = new StringBuilder();
            while (true) {
                if (i >= dArr.length) {
                    break;
                }
                double d = dArr[i];
                if (i > 50) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("... (");
                    sb11.append(dArr.length);
                    sb11.append(")");
                    sb10.append(StringBuilderCache.release(sb11));
                    break;
                }
                if (i > 0) {
                    sb10.append(", ");
                }
                sb10.append(Double.toString(d));
                i++;
            }
            return sb10.toString();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            StringBuilder sb12 = new StringBuilder();
            while (true) {
                if (i >= bArr.length) {
                    break;
                }
                byte b = bArr[i];
                if (i > 50) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("... (");
                    sb13.append(bArr.length);
                    sb13.append(")");
                    sb12.append(StringBuilderCache.release(sb13));
                    break;
                }
                if (i > 0) {
                    sb12.append(", ");
                }
                sb12.append(Byte.toString(b));
                i++;
            }
            return sb12.toString();
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            StringBuilder sb14 = new StringBuilder();
            while (true) {
                if (i >= cArr.length) {
                    break;
                }
                char c = cArr[i];
                if (i > 50) {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("... (");
                    sb15.append(cArr.length);
                    sb15.append(")");
                    sb14.append(StringBuilderCache.release(sb15));
                    break;
                }
                if (i > 0) {
                    sb14.append(", ");
                }
                sb14.append(Character.toString(c));
                i++;
            }
            return sb14.toString();
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            StringBuilder sb16 = new StringBuilder();
            while (true) {
                if (i >= fArr.length) {
                    break;
                }
                float f = fArr[i];
                if (i > 50) {
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append("... (");
                    sb17.append(fArr.length);
                    sb17.append(")");
                    sb16.append(StringBuilderCache.release(sb17));
                    break;
                }
                if (i > 0) {
                    sb16.append(", ");
                }
                sb16.append(Float.toString(f));
                i++;
            }
            return sb16.toString();
        }
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("Unknown: ");
        sb18.append(obj.getClass().getName());
        return StringBuilderCache.release(sb18);
    }

    public TiffField(int i, int i2, FieldType fieldType, long j, long j2, byte[] bArr, ByteOrder byteOrder, int i3) {
        this.tag = i;
        this.directoryType = i2;
        this.fieldType = fieldType;
        this.count = j;
        this.offset = j2;
        this.value = bArr;
        this.byteOrder = byteOrder;
        this.sortHint = i3;
        this.tagInfo = TiffTags.getTag(i2, i);
    }
}
