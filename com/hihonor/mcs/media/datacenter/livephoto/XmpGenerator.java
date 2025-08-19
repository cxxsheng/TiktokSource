package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import X.C1A34;
import X.C21742819wN;
import X.C2375931Hsq;
import X.C2375991Hsw;
import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.mcs.media.datacenter.livephoto.XmpInfo;
import java.util.List;

/* loaded from: classes41.dex */
public class XmpGenerator {
    public static C1A34 registry;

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

    public static C1A32 removeMotionPhotoXmpMeta(C1A32 c1a32, XmpInfo xmpInfo) {
        if (c1a32 == null) {
            return null;
        }
        try {
            c1a32.LJIJ(0, "http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
            c1a32.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
            c1a32.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
            updateXmpMeta(c1a32, xmpInfo.getItemList());
        } catch (XMPException unused) {
        }
        return c1a32;
    }

    public static C1A32 updateXmpMeta(C1A32 c1a32, XmpInfo xmpInfo) {
        if (c1a32 == null) {
            return null;
        }
        try {
            c1a32.LJIJ(Integer.valueOf(xmpInfo.getMotionPhoto()), "http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
            c1a32.LJIJ(Integer.valueOf(xmpInfo.getMotionPhotoVersion()), "http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
            c1a32.LJIJ(Long.valueOf(xmpInfo.getMotionPhotoPresentationTimestampUs()), "http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
            c1a32.LJIJ(Long.valueOf(xmpInfo.getVideoStartUs()), "http://ns.google.com/photos/1.0/camera/", "MotionPhotoVideoTrimStartUs");
            c1a32.LJIJ(Long.valueOf(xmpInfo.getVideoEndUs()), "http://ns.google.com/photos/1.0/camera/", "MotionPhotoVideoTrimEndUs");
            updateXmpMeta(c1a32, xmpInfo.getItemList());
        } catch (XMPException unused) {
        }
        return c1a32;
    }

    public static C1A32 updateXmpMeta(C1A32 c1a32, List<XmpInfo.ContainerItem> list) {
        if (list != null) {
            for (int iLJJIFFI = c1a32.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Container:Directory"); iLJJIFFI > 0; iLJJIFFI--) {
                c1a32.LJIJI(iLJJIFFI, "http://ns.google.com/photos/1.0/container/", "Container:Directory");
            }
            int i = 0;
            while (i < list.size()) {
                XmpInfo.ContainerItem containerItem = list.get(i);
                i++;
                C2375991Hsw c2375991Hsw = new C2375991Hsw();
                c2375991Hsw.LJI(1024, true);
                c1a32.LJJIIJZLJL("Container:Directory", c2375991Hsw, null);
                C2375991Hsw c2375991Hsw2 = new C2375991Hsw();
                c2375991Hsw2.LJI(256, true);
                c1a32.LJJIJ(i, c2375991Hsw2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Container:Directory[");
                sb.append(i);
                sb.append("]/Container:Item");
                String strRelease = StringBuilderCache.release(sb);
                c1a32.LJJJZ(strRelease, "Item:Mime", containerItem.getMimeType());
                c1a32.LJJJZ(strRelease, "Item:Semantic", containerItem.getSemantic());
                c1a32.LJJJZ(strRelease, "Item:Length", String.valueOf(containerItem.getLength()));
                c1a32.LJJJZ(strRelease, "Item:Padding", String.valueOf(containerItem.getPadding()));
            }
        }
        return c1a32;
    }
}
