package org.apache.commons.imaging.formats.psd;

import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class PsdImageContents {
    public static final Logger LOGGER = Logger.getLogger(PsdImageContents.class.getName());
    public final int ColorModeDataLength;
    public final int Compression;
    public final int ImageResourcesLength;
    public final int LayerAndMaskDataLength;
    public final PsdHeaderInfo header;

    public PsdImageContents(PsdHeaderInfo psdHeaderInfo, int i, int i2, int i3, int i4) {
        this.header = psdHeaderInfo;
        this.ColorModeDataLength = i;
        this.ImageResourcesLength = i2;
        this.LayerAndMaskDataLength = i3;
        this.Compression = i4;
    }
}
