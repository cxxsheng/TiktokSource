package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import X.C1A34;
import X.C1A35;
import X.C21742819wN;
import X.C2375891Hsm;
import X.C2375931Hsq;
import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Pair;
import com.adobe.xmp.XMPException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.hihonor.mcs.media.datacenter.livephoto.XmpInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public class XmpParser {
    public static C1A34 registry;

    public static String com_hihonor_mcs_media_datacenter_livephoto_XmpParser_501145483_android_media_ExifInterface_getAttribute(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100020, exifInterface)) {
            return exifInterface.getAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100020, exifInterface, objArr)) {
            return exifInterface.getAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(501145483);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100020, "android/media/ExifInterface", "getAttribute", exifInterface, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : exifInterface.getAttribute(str);
    }

    static {
        C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
        registry = c2375931Hsq;
        try {
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/camera/", "GCamera");
            ((C2375931Hsq) registry).LIZLLL("http://ns.google.com/photos/1.0/container/", "Container");
            ((C2375931Hsq) registry).LIZLLL("http://ns.google.com/photos/1.0/container/item/", "Item");
        } catch (XMPException unused) {
        }
    }

    public static Pair<C1A32, XmpInfo> parseFromSection(JpegSection jpegSection) {
        C1A32 xmpMeta = getXmpMeta(jpegSection);
        if (xmpMeta == null) {
            return null;
        }
        return parseMotionPhotoXmpData(xmpMeta);
    }

    public static int getXMPContentEnd(byte[] bArr) {
        int length = bArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i = length - 1;
                if (bArr[length] == 62 && bArr[i] != 63) {
                    return length + 1;
                }
                if (1 > i) {
                    break;
                }
                length = i;
            }
        }
        return bArr.length;
    }

    public static XmpInfo getXmpInfo(InputStream inputStream) {
        Pair<C1A32, XmpInfo> motionPhotoXmpData;
        if (inputStream == null) {
            return null;
        }
        try {
            String strCom_hihonor_mcs_media_datacenter_livephoto_XmpParser_501145483_android_media_ExifInterface_getAttribute = com_hihonor_mcs_media_datacenter_livephoto_XmpParser_501145483_android_media_ExifInterface_getAttribute(new ExifInterface(inputStream), "Xmp");
            if (!TextUtils.isEmpty(strCom_hihonor_mcs_media_datacenter_livephoto_XmpParser_501145483_android_media_ExifInterface_getAttribute) && (motionPhotoXmpData = parseMotionPhotoXmpData(C2375891Hsm.LIZIZ(strCom_hihonor_mcs_media_datacenter_livephoto_XmpParser_501145483_android_media_ExifInterface_getAttribute.getBytes(StandardCharsets.UTF_8)))) != null) {
                return (XmpInfo) motionPhotoXmpData.second;
            }
        } catch (XMPException | IOException unused) {
        }
        return null;
    }

    public static C1A32 getXmpMeta(JpegSection jpegSection) {
        if (!isXmpSection(jpegSection.getData())) {
            return null;
        }
        try {
            int xMPContentEnd = getXMPContentEnd(jpegSection.getData()) - 29;
            byte[] bArr = new byte[xMPContentEnd];
            System.arraycopy(jpegSection.getData(), 29, bArr, 0, xMPContentEnd);
            return C2375891Hsm.LIZIZ(bArr);
        } catch (XMPException unused) {
            return null;
        }
    }

    public static final boolean isXmpSection(byte[] bArr) {
        if (bArr.length >= 29 && bArr.length <= 65502) {
            byte[] bArr2 = new byte[29];
            System.arraycopy(bArr, 0, bArr2, 0, 29);
            if ("http://ns.adobe.com/xap/1.0/\u0000".equalsIgnoreCase(new String(bArr2, Charset.forName("UTF-8")))) {
                return true;
            }
        }
        return false;
    }

    public static Pair<C1A32, XmpInfo> parseMotionPhotoXmpData(C1A32 c1a32) throws NumberFormatException {
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4;
        String strLIZIZ5;
        try {
            XmpInfo xmpInfo = new XmpInfo();
            C1A35 c1a35LJJIJIIJI = c1a32.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
            if (c1a35LJJIJIIJI != null && (strLIZIZ5 = c1a35LJJIJIIJI.LIZIZ()) != null) {
                i = Integer.parseInt(strLIZIZ5);
            } else {
                i = 0;
            }
            C1A35 c1a35LJJIJIIJI2 = c1a32.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
            if (c1a35LJJIJIIJI2 != null && (strLIZIZ4 = c1a35LJJIJIIJI2.LIZIZ()) != null) {
                i2 = Integer.parseInt(strLIZIZ4);
            } else {
                i2 = 0;
            }
            C1A35 c1a35LJJIJIIJI3 = c1a32.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
            if (c1a35LJJIJIIJI3 != null && (strLIZIZ3 = c1a35LJJIJIIJI3.LIZIZ()) != null) {
                j = Long.parseLong(strLIZIZ3);
            } else {
                j = -1;
            }
            C1A35 c1a35LJJIJIIJI4 = c1a32.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVideoTrimStartUs");
            if (c1a35LJJIJIIJI4 != null && (strLIZIZ2 = c1a35LJJIJIIJI4.LIZIZ()) != null) {
                j2 = Long.parseLong(strLIZIZ2);
            } else {
                j2 = 0;
            }
            C1A35 c1a35LJJIJIIJI5 = c1a32.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVideoTrimEndUs");
            if (c1a35LJJIJIIJI5 != null && (strLIZIZ = c1a35LJJIJIIJI5.LIZIZ()) != null) {
                j3 = Long.parseLong(strLIZIZ);
            } else {
                j3 = 1000000;
            }
            xmpInfo.setMotionPhoto(i);
            xmpInfo.setMotionPhotoVersion(i2);
            xmpInfo.setMotionPhotoPresentationTimestampUs(j);
            xmpInfo.setVideoStartUs(j2);
            xmpInfo.setVideoEndUs(j3);
            int iLJJIFFI = c1a32.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Container:Directory");
            if (iLJJIFFI > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < iLJJIFFI; i3++) {
                    XmpInfo.ContainerItem containerItem = parserContainerItem(c1a32, i3);
                    if (containerItem.getMimeType().startsWith(UGCMonitor.TYPE_VIDEO)) {
                        xmpInfo.setMotionPhotoVideoLength(containerItem.getLength());
                    }
                    arrayList.add(containerItem);
                }
                xmpInfo.setItemList(arrayList);
            }
            return new Pair<>(c1a32, xmpInfo);
        } catch (XMPException | NumberFormatException unused) {
            return null;
        }
    }

    public static void setXmpStr(File file, String str) throws IOException {
        if (file == null) {
            return;
        }
        try {
            ExifInterface exifInterface = new ExifInterface(file);
            exifInterface.setAttribute("Xmp", str);
            exifInterface.saveAttributes();
        } catch (IOException unused) {
        }
    }

    public static XmpInfo.ContainerItem parserContainerItem(C1A32 c1a32, int i) throws NumberFormatException {
        String strLIZIZ;
        int i2;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4;
        XmpInfo.ContainerItem containerItem = new XmpInfo.ContainerItem();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Container:Directory[");
            sb.append(i + 1);
            sb.append("]/");
            sb.append("Container:Item");
            String strRelease = StringBuilderCache.release(sb);
            String str = "";
            C1A35 c1a35LJIIL = c1a32.LJIIL(strRelease, "Item:Mime");
            if (c1a35LJIIL == null || (strLIZIZ = c1a35LJIIL.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            containerItem.setMimeType(strLIZIZ);
            C1A35 c1a35LJIIL2 = c1a32.LJIIL(strRelease, "Item:Semantic");
            if (c1a35LJIIL2 != null && (strLIZIZ4 = c1a35LJIIL2.LIZIZ()) != null) {
                str = strLIZIZ4;
            }
            containerItem.setSemantic(str);
            C1A35 c1a35LJIIL3 = c1a32.LJIIL(strRelease, "Item:Length");
            int i3 = 0;
            if (c1a35LJIIL3 != null && (strLIZIZ3 = c1a35LJIIL3.LIZIZ()) != null) {
                i2 = Integer.parseInt(strLIZIZ3);
            } else {
                i2 = 0;
            }
            containerItem.setLength(i2);
            C1A35 c1a35LJIIL4 = c1a32.LJIIL(strRelease, "Item:Padding");
            if (c1a35LJIIL4 != null && (strLIZIZ2 = c1a35LJIIL4.LIZIZ()) != null) {
                i3 = Integer.parseInt(strLIZIZ2);
            }
            containerItem.setPadding(i3);
            return containerItem;
        } catch (XMPException unused) {
            return containerItem;
        }
    }
}
