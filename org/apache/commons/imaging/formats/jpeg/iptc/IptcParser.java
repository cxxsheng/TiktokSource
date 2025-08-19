package org.apache.commons.imaging.formats.jpeg.iptc;

import java.nio.ByteOrder;
import java.util.logging.Logger;
import org.apache.commons.imaging.common.BinaryConstant;
import org.apache.commons.imaging.common.BinaryFileParser;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.common.ByteConversions;
import org.apache.commons.imaging.formats.jpeg.JpegConstants;

/* loaded from: classes41.dex */
public class IptcParser extends BinaryFileParser {
    public static final Logger LOGGER = Logger.getLogger(IptcParser.class.getName());
    public static final ByteOrder APP13_BYTE_ORDER = ByteOrder.BIG_ENDIAN;

    public IptcParser() {
        setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    public boolean isPhotoshopJpegSegment(byte[] bArr) {
        BinaryConstant binaryConstant = JpegConstants.PHOTOSHOP_IDENTIFICATION_STRING;
        if (!BinaryFunctions.startsWith(bArr, binaryConstant)) {
            return false;
        }
        int size = binaryConstant.size();
        if (size + 4 > bArr.length || ByteConversions.toInt(bArr, size, APP13_BYTE_ORDER) != JpegConstants.CONST_8BIM) {
            return false;
        }
        return true;
    }
}
