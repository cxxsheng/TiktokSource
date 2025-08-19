package org.apache.commons.imaging.formats.tiff;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.formats.tiff.constants.TiffTagConstants;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfo;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoBytes;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoLong;

/* loaded from: classes41.dex */
public class TiffDirectory extends TiffElement {
    public final List<TiffField> entries;
    public JpegImageData jpegImageData;
    public final long nextDirectoryOffset;
    public TiffImageData tiffImageData;
    public final int type;

    public boolean hasJpegImageData() {
        if (findField(TiffTagConstants.TIFF_TAG_JPEG_INTERCHANGE_FORMAT) != null) {
            return true;
        }
        return false;
    }

    public boolean hasTiffImageData() {
        if (findField(TiffTagConstants.TIFF_TAG_TILE_OFFSETS) != null || findField(TiffTagConstants.TIFF_TAG_STRIP_OFFSETS) != null) {
            return true;
        }
        return false;
    }

    public ImageDataElement getJpegRawImageDataElement() throws ImageReadException {
        TiffField tiffFieldFindField = findField(TiffTagConstants.TIFF_TAG_JPEG_INTERCHANGE_FORMAT);
        TiffField tiffFieldFindField2 = findField(TiffTagConstants.TIFF_TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (tiffFieldFindField != null && tiffFieldFindField2 != null) {
            return new ImageDataElement(tiffFieldFindField.getIntArrayValue()[0], tiffFieldFindField2.getIntArrayValue()[0]);
        }
        throw new ImageReadException("Couldn't find image data.");
    }

    public List<ImageDataElement> getTiffRawImageDataElements() throws ImageReadException {
        TiffField tiffFieldFindField = findField(TiffTagConstants.TIFF_TAG_TILE_OFFSETS);
        TiffField tiffFieldFindField2 = findField(TiffTagConstants.TIFF_TAG_TILE_BYTE_COUNTS);
        TiffField tiffFieldFindField3 = findField(TiffTagConstants.TIFF_TAG_STRIP_OFFSETS);
        TiffField tiffFieldFindField4 = findField(TiffTagConstants.TIFF_TAG_STRIP_BYTE_COUNTS);
        if (tiffFieldFindField != null && tiffFieldFindField2 != null) {
            return getRawImageDataElements(tiffFieldFindField, tiffFieldFindField2);
        }
        if (tiffFieldFindField3 != null && tiffFieldFindField4 != null) {
            return getRawImageDataElements(tiffFieldFindField3, tiffFieldFindField4);
        }
        throw new ImageReadException("Couldn't find image data.");
    }

    public boolean imageDataInStrips() throws ImageReadException {
        TiffField tiffFieldFindField = findField(TiffTagConstants.TIFF_TAG_TILE_OFFSETS);
        TiffField tiffFieldFindField2 = findField(TiffTagConstants.TIFF_TAG_TILE_BYTE_COUNTS);
        TiffField tiffFieldFindField3 = findField(TiffTagConstants.TIFF_TAG_STRIP_OFFSETS);
        TiffField tiffFieldFindField4 = findField(TiffTagConstants.TIFF_TAG_STRIP_BYTE_COUNTS);
        if (tiffFieldFindField != null && tiffFieldFindField2 != null) {
            return false;
        }
        if (tiffFieldFindField3 != null && tiffFieldFindField4 != null) {
            return true;
        }
        throw new ImageReadException("Couldn't find image data.");
    }

    public void setJpegImageData(JpegImageData jpegImageData) {
        this.jpegImageData = jpegImageData;
    }

    public void setTiffImageData(TiffImageData tiffImageData) {
        this.tiffImageData = tiffImageData;
    }

    public TiffField findField(TagInfo tagInfo) {
        return findField(tagInfo, false);
    }

    public int getFieldValue(TagInfoLong tagInfoLong) throws ImageReadException {
        TiffField tiffFieldFindField = findField(tagInfoLong);
        if (tiffFieldFindField != null) {
            if (tagInfoLong.dataTypes.contains(tiffFieldFindField.getFieldType())) {
                if (tiffFieldFindField.getCount() == 1) {
                    return tagInfoLong.getValue(tiffFieldFindField.getByteOrder(), tiffFieldFindField.getByteArrayValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Field \"");
                sb.append(tagInfoLong.name);
                sb.append("\" has wrong count ");
                sb.append(tiffFieldFindField.getCount());
                throw new ImageReadException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Required field \"");
            sb2.append(tagInfoLong.name);
            sb2.append("\" has incorrect type ");
            sb2.append(tiffFieldFindField.getFieldType().getName());
            throw new ImageReadException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Required field \"");
        sb3.append(tagInfoLong.name);
        sb3.append("\" is missing");
        throw new ImageReadException(StringBuilderCache.release(sb3));
    }

    public static final class ImageDataElement extends TiffElement {
        public ImageDataElement(long j, int i) {
            super(j, i);
        }
    }

    public TiffField findField(TagInfo tagInfo, boolean z) throws ImageReadException {
        List<TiffField> list = this.entries;
        if (list == null) {
            return null;
        }
        for (TiffField tiffField : list) {
            if (tiffField.getTag() == tagInfo.tag) {
                return tiffField;
            }
        }
        if (!z) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing expected field: ");
        sb.append(tagInfo.getDescription());
        throw new ImageReadException(StringBuilderCache.release(sb));
    }

    private List<ImageDataElement> getRawImageDataElements(TiffField tiffField, TiffField tiffField2) throws ImageReadException {
        int[] intArrayValue = tiffField.getIntArrayValue();
        int[] intArrayValue2 = tiffField2.getIntArrayValue();
        if (intArrayValue.length == intArrayValue2.length) {
            ArrayList arrayList = new ArrayList(intArrayValue.length);
            for (int i = 0; i < intArrayValue.length; i++) {
                arrayList.add(new ImageDataElement(intArrayValue[i], intArrayValue2[i]));
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offsets.length(");
        sb.append(intArrayValue.length);
        sb.append(") != byteCounts.length(");
        sb.append(intArrayValue2.length);
        sb.append(")");
        throw new ImageReadException(StringBuilderCache.release(sb));
    }

    public byte[] getFieldValue(TagInfoBytes tagInfoBytes, boolean z) throws ImageReadException {
        TiffField tiffFieldFindField = findField(tagInfoBytes);
        if (tiffFieldFindField == null) {
            if (!z) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field \"");
            sb.append(tagInfoBytes.name);
            sb.append("\" is missing");
            throw new ImageReadException(StringBuilderCache.release(sb));
        }
        if (!tagInfoBytes.dataTypes.contains(tiffFieldFindField.getFieldType())) {
            if (!z) {
                return null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Required field \"");
            sb2.append(tagInfoBytes.name);
            sb2.append("\" has incorrect type ");
            sb2.append(tiffFieldFindField.getFieldType().getName());
            throw new ImageReadException(StringBuilderCache.release(sb2));
        }
        return tiffFieldFindField.getByteArrayValue();
    }

    public TiffDirectory(int i, List<TiffField> list, long j, long j2) {
        super(j, (list.size() * 12) + 2 + 4);
        this.type = i;
        this.entries = Collections.unmodifiableList(list);
        this.nextDirectoryOffset = j2;
    }
}
