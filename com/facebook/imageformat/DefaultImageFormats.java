package com.facebook.imageformat;

import X.C1888680z8h;
import X.C1888720z8l;
import com.GlobalProxyLancet;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.logging.FLog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes32.dex */
public final class DefaultImageFormats {
    public static ImmutableList<ImageFormat> sAllDefaultFormats;
    public static final ImageFormat JPEG = new ImageFormat("JPEG", "jpeg");
    public static final ImageFormat PNG = new ImageFormat("PNG", "png");
    public static final ImageFormat GIF = new ImageFormat("GIF", "gif");
    public static final ImageFormat BMP = new ImageFormat("BMP", "bmp");
    public static final ImageFormat ICO = new ImageFormat("ICO", "ico");
    public static final ImageFormat WEBP_SIMPLE = new ImageFormat("WEBP_SIMPLE", LiveAudienceAvatarConfig.V2);
    public static final ImageFormat WEBP_LOSSLESS = new ImageFormat("WEBP_LOSSLESS", LiveAudienceAvatarConfig.V2);
    public static final ImageFormat WEBP_EXTENDED = new ImageFormat("WEBP_EXTENDED", LiveAudienceAvatarConfig.V2);
    public static final ImageFormat WEBP_EXTENDED_WITH_ALPHA = new ImageFormat("WEBP_EXTENDED_WITH_ALPHA", LiveAudienceAvatarConfig.V2);
    public static final ImageFormat WEBP_ANIMATED = new ImageFormat("WEBP_ANIMATED", LiveAudienceAvatarConfig.V2);
    public static final ImageFormat HEIF = new ImageFormat("HEIF", "heif");
    public static final ImageFormat HEIF_FORMAT = new ImageFormat("HEIF_FORMAT", LiveAudienceAvatarConfig.V1);
    public static final ImageFormat VVIC_FORMAT = new ImageFormat("VVIC_FORMAT", "vvic");
    public static final ImageFormat DNG = new ImageFormat("DNG", "dng");

    public static List<ImageFormat> getDefaultFormats() {
        if (sAllDefaultFormats == null) {
            ArrayList arrayList = new ArrayList(9);
            arrayList.add(JPEG);
            arrayList.add(PNG);
            arrayList.add(GIF);
            arrayList.add(BMP);
            arrayList.add(ICO);
            arrayList.add(WEBP_SIMPLE);
            arrayList.add(WEBP_LOSSLESS);
            arrayList.add(WEBP_EXTENDED);
            arrayList.add(WEBP_EXTENDED_WITH_ALPHA);
            arrayList.add(WEBP_ANIMATED);
            arrayList.add(HEIF);
            sAllDefaultFormats = ImmutableList.copyOf((List) arrayList);
        }
        return sAllDefaultFormats;
    }

    public static boolean isAvifOrAvis(ImageFormat imageFormat) {
        if (!isAvifFormat(imageFormat) && !isAvifFormatAnimated(imageFormat)) {
            return false;
        }
        return true;
    }

    public static boolean isHeifFormatAnimated(ImageFormat imageFormat) {
        ImageFormat imageFormatLIZIZ = C1888680z8h.LIZIZ();
        if (imageFormatLIZIZ == null || imageFormat != imageFormatLIZIZ) {
            return false;
        }
        return true;
    }

    public static boolean isWebpFormat(ImageFormat imageFormat) {
        if (!isStaticWebpFormat(imageFormat) && imageFormat != WEBP_ANIMATED) {
            return false;
        }
        return true;
    }

    public static boolean isStaticWebpFormat(ImageFormat imageFormat) {
        if (imageFormat != WEBP_SIMPLE && imageFormat != WEBP_LOSSLESS && imageFormat != WEBP_EXTENDED && imageFormat != WEBP_EXTENDED_WITH_ALPHA) {
            return false;
        }
        return true;
    }

    public static boolean isAvifFormat(ImageFormat imageFormat) {
        ImageFormat imageFormat2 = C1888720z8l.LIZIZ;
        if (imageFormat2 == null) {
            Class cls = C1888720z8l.LIZ;
            if (cls == null) {
                imageFormat2 = ImageFormat.UNKNOWN;
            } else {
                try {
                    C1888720z8l.LIZIZ = (ImageFormat) cls.getDeclaredField("AVIF_FORMAT").get(null);
                } catch (IllegalAccessException unused) {
                    FLog.e("AvifFormatUtil", "IllegalAccessException happened when invoke getAvifFormat");
                } catch (NoSuchFieldException unused2) {
                    FLog.e("AvifFormatUtil", "No AVIF_FORMAT field In AvifDecoder");
                } catch (Throwable unused3) {
                    FLog.e("AvifFormatUtil", "Exception happened when invoke getAvifFormat");
                }
                imageFormat2 = C1888720z8l.LIZIZ;
            }
        }
        if (imageFormat == imageFormat2) {
            return true;
        }
        return false;
    }

    public static boolean isAvifFormatAnimated(ImageFormat imageFormat) {
        ImageFormat imageFormat2 = C1888720z8l.LIZJ;
        if (imageFormat2 == null) {
            Class cls = C1888720z8l.LIZ;
            if (cls == null) {
                imageFormat2 = ImageFormat.UNKNOWN;
            } else {
                try {
                    C1888720z8l.LIZJ = (ImageFormat) cls.getDeclaredField("AVIF_FORMAT_ANIMATED").get(null);
                } catch (IllegalAccessException unused) {
                    FLog.e("AvifFormatUtil", "IllegalAccessException happened when invoke getAvifFormatAnimated");
                } catch (NoSuchFieldException unused2) {
                    FLog.e("AvifFormatUtil", "No AVIF_FORMAT_ANIMATED field In AvifDecoder");
                } catch (Throwable unused3) {
                    FLog.e("AvifFormatUtil", "Exception happened when invoke getAvifFormatAnimated");
                }
                imageFormat2 = C1888720z8l.LIZJ;
            }
        }
        if (imageFormat == imageFormat2) {
            return true;
        }
        return false;
    }

    public static boolean isHeifFormat(ImageFormat imageFormat) {
        ImageFormat imageFormat2 = C1888680z8h.LIZJ;
        if (imageFormat2 == null) {
            Class cls = C1888680z8h.LIZIZ;
            imageFormat2 = null;
            if (cls != null) {
                try {
                    C1888680z8h.LIZJ = (ImageFormat) cls.getDeclaredField("HEIF_FORMAT").get(null);
                } catch (IllegalAccessException e) {
                    FLog.e("HeifFormatUtil", "HeifFormat init ", e);
                } catch (NoSuchFieldException e2) {
                    FLog.e("HeifFormatUtil", "HeifFormat init ", e2);
                } catch (Exception e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                imageFormat2 = C1888680z8h.LIZJ;
            }
        }
        if (imageFormat2 == null || imageFormat != imageFormat2) {
            return false;
        }
        return true;
    }

    public static boolean isVvifFormat(ImageFormat imageFormat) {
        ImageFormat imageFormat2 = C1888680z8h.LIZLLL;
        if (imageFormat2 == null) {
            Class cls = C1888680z8h.LIZIZ;
            imageFormat2 = null;
            if (cls != null) {
                try {
                    C1888680z8h.LIZLLL = (ImageFormat) cls.getDeclaredField("VVIC_FORMAT").get(null);
                } catch (IllegalAccessException e) {
                    FLog.e("HeifFormatUtil", "VvifFormat init ", e);
                } catch (NoSuchFieldException e2) {
                    FLog.e("HeifFormatUtil", "VvifFormat init ", e2);
                } catch (Exception e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                imageFormat2 = C1888680z8h.LIZLLL;
            }
        }
        if (imageFormat2 == null || imageFormat != imageFormat2) {
            return false;
        }
        return true;
    }
}
