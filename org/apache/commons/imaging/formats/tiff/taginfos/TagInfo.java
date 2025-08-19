package org.apache.commons.imaging.formats.tiff.taginfos;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.commons.imaging.formats.tiff.TiffField;
import org.apache.commons.imaging.formats.tiff.constants.TiffDirectoryType;
import org.apache.commons.imaging.formats.tiff.fieldtypes.FieldType;

/* loaded from: classes41.dex */
public class TagInfo {
    public final List<FieldType> dataTypes;
    public final TiffDirectoryType directoryType;
    public final boolean isOffset;
    public final int length;
    public final String name;
    public final int tag;

    public String getDescription() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.tag);
        sb.append(" (0x");
        sb.append(Integer.toHexString(this.tag));
        sb.append(": ");
        sb.append(this.name);
        sb.append("): ");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TagInfo. tag: ");
        sb.append(this.tag);
        sb.append(" (0x");
        sb.append(Integer.toHexString(this.tag));
        sb.append(", name: ");
        sb.append(this.name);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public Object getValue(TiffField tiffField) {
        return tiffField.getFieldType().getValue(tiffField);
    }

    public TagInfo(String str, int i, FieldType fieldType, int i2, TiffDirectoryType tiffDirectoryType) {
        this(str, i, (List<FieldType>) Arrays.asList(fieldType), i2, tiffDirectoryType);
    }

    public TagInfo(String str, int i, List<FieldType> list, int i2, TiffDirectoryType tiffDirectoryType) {
        this(str, i, list, i2, tiffDirectoryType, false);
    }

    public TagInfo(String str, int i, FieldType fieldType, int i2, TiffDirectoryType tiffDirectoryType, boolean z) {
        this(str, i, (List<FieldType>) Arrays.asList(fieldType), i2, tiffDirectoryType, z);
    }

    public TagInfo(String str, int i, List<FieldType> list, int i2, TiffDirectoryType tiffDirectoryType, boolean z) {
        this.name = str;
        this.tag = i;
        this.dataTypes = Collections.unmodifiableList(new ArrayList(list));
        this.length = i2;
        this.directoryType = tiffDirectoryType;
        this.isOffset = z;
    }
}
