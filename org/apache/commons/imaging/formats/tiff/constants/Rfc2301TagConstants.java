package org.apache.commons.imaging.formats.tiff.constants;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfo;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoByte;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoBytes;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoDirectory;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoLong;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoLongs;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoRationals;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoShort;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoShortOrLong;
import org.apache.commons.imaging.formats.tiff.taginfos.TagInfoShorts;

/* loaded from: classes41.dex */
public final class Rfc2301TagConstants {
    public static final List<TagInfo> ALL_RFC_2301_TAGS;
    public static final TagInfoShortOrLong TIFF_TAG_BAD_FAX_LINES;
    public static final TagInfoShort TIFF_TAG_CLEAN_FAX_DATA;
    public static final TagInfoLong TIFF_TAG_CODING_METHODS;
    public static final TagInfoShortOrLong TIFF_TAG_CONSECUTIVE_BAD_FAX_LINES;
    public static final TagInfoRationals TIFF_TAG_DECODE;
    public static final TagInfoShorts TIFF_TAG_DEFAULT_IMAGE_COLOR;
    public static final TagInfoByte TIFF_TAG_FAX_PROFILE;
    public static final TagInfoDirectory TIFF_TAG_GLOBAL_PARAMETERS_IFD;
    public static final TagInfoShortOrLong TIFF_TAG_IMAGE_LAYER;
    public static final TagInfoByte TIFF_TAG_MODE_NUMBER;
    public static final TagInfoLong TIFF_TAG_PROFILE_TYPE;
    public static final TagInfoLongs TIFF_TAG_STRIP_ROW_COUNTS;
    public static final TagInfoBytes TIFF_TAG_VERSION_YEAR;

    static {
        TiffDirectoryType tiffDirectoryType = TiffDirectoryType.EXIF_DIRECTORY_UNKNOWN;
        TagInfoShortOrLong tagInfoShortOrLong = new TagInfoShortOrLong("BadFaxLines", 326, 1, tiffDirectoryType);
        TIFF_TAG_BAD_FAX_LINES = tagInfoShortOrLong;
        TagInfoShort tagInfoShort = new TagInfoShort("CleanFaxData", 327, tiffDirectoryType);
        TIFF_TAG_CLEAN_FAX_DATA = tagInfoShort;
        TagInfoShortOrLong tagInfoShortOrLong2 = new TagInfoShortOrLong("ConsecutiveBadFaxLines", 328, 1, tiffDirectoryType);
        TIFF_TAG_CONSECUTIVE_BAD_FAX_LINES = tagInfoShortOrLong2;
        TagInfoDirectory tagInfoDirectory = new TagInfoDirectory("GlobalParametersIFD", 400, tiffDirectoryType);
        TIFF_TAG_GLOBAL_PARAMETERS_IFD = tagInfoDirectory;
        TagInfoLong tagInfoLong = new TagInfoLong("ProfileType", 401, tiffDirectoryType);
        TIFF_TAG_PROFILE_TYPE = tagInfoLong;
        TagInfoByte tagInfoByte = new TagInfoByte("FaxProfile", 402, tiffDirectoryType);
        TIFF_TAG_FAX_PROFILE = tagInfoByte;
        TagInfoLong tagInfoLong2 = new TagInfoLong("CodingMethods", 403, tiffDirectoryType);
        TIFF_TAG_CODING_METHODS = tagInfoLong2;
        TagInfoBytes tagInfoBytes = new TagInfoBytes("VersionYear", 404, 4, tiffDirectoryType);
        TIFF_TAG_VERSION_YEAR = tagInfoBytes;
        TagInfoByte tagInfoByte2 = new TagInfoByte("ModeNumber", 405, tiffDirectoryType);
        TIFF_TAG_MODE_NUMBER = tagInfoByte2;
        TagInfoRationals tagInfoRationals = new TagInfoRationals("Decode", 433, -1, tiffDirectoryType);
        TIFF_TAG_DECODE = tagInfoRationals;
        TagInfoShorts tagInfoShorts = new TagInfoShorts("DefaultImageColor", 434, -1, tiffDirectoryType);
        TIFF_TAG_DEFAULT_IMAGE_COLOR = tagInfoShorts;
        TagInfoLongs tagInfoLongs = new TagInfoLongs("StripRowCounts", 559, -1, tiffDirectoryType);
        TIFF_TAG_STRIP_ROW_COUNTS = tagInfoLongs;
        TagInfoShortOrLong tagInfoShortOrLong3 = new TagInfoShortOrLong("ImageLayer", 34732, 2, tiffDirectoryType);
        TIFF_TAG_IMAGE_LAYER = tagInfoShortOrLong3;
        ALL_RFC_2301_TAGS = Collections.unmodifiableList(Arrays.asList(tagInfoShortOrLong, tagInfoShort, tagInfoShortOrLong2, tagInfoDirectory, tagInfoLong, tagInfoByte, tagInfoLong2, tagInfoBytes, tagInfoByte2, tagInfoRationals, tagInfoShorts, tagInfoLongs, tagInfoShortOrLong3));
    }
}
