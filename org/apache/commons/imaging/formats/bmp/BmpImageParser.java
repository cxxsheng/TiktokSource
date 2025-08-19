package org.apache.commons.imaging.formats.bmp;

import java.nio.ByteOrder;
import java.util.Map;
import java.util.logging.Logger;
import org.apache.commons.imaging.ImageFormat;
import org.apache.commons.imaging.ImageFormats;
import org.apache.commons.imaging.ImageParser;
import org.apache.commons.imaging.common.bytesource.ByteSource;

/* loaded from: classes41.dex */
public class BmpImageParser extends ImageParser {
    public static final Logger LOGGER = Logger.getLogger(BmpImageParser.class.getName());
    public static final String[] ACCEPTED_EXTENSIONS = {".bmp"};
    public static final byte[] BMP_HEADER_SIGNATURE = {66, 77};

    @Override // org.apache.commons.imaging.ImageParser
    public String getXmpXml(ByteSource byteSource, Map<String, Object> map) {
        return null;
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String[] getAcceptedExtensions() {
        return ACCEPTED_EXTENSIONS;
    }

    public BmpImageParser() {
        super.setByteOrder(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // org.apache.commons.imaging.ImageParser
    public ImageFormat[] getAcceptedTypes() {
        return new ImageFormat[]{ImageFormats.BMP};
    }
}
