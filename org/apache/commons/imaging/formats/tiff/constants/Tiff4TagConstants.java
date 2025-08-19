package org.apache.commons.imaging.formats.tiff.constants;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfo;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoShort;

/* loaded from: classes41.dex */
public final class Tiff4TagConstants {
    public static final List<TagInfo> ALL_TIFF_4_TAGS;
    public static final TagInfoShort TIFF_TAG_COLOR_RESPONSE_UNIT;

    static {
        TagInfoShort tagInfoShort = new TagInfoShort("ColorResponseUnit", 300, TiffDirectoryType.TIFF_DIRECTORY_ROOT);
        TIFF_TAG_COLOR_RESPONSE_UNIT = tagInfoShort;
        ALL_TIFF_4_TAGS = Collections.unmodifiableList(Arrays.asList(tagInfoShort));
    }
}
