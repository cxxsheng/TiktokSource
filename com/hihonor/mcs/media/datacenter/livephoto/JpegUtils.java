package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import X.C21742819wN;
import X.C2376001Hsx;
import android.util.Pair;
import com.adobe.xmp.XMPException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class JpegUtils {
    public static int findMpfMarkerIndex(List<JpegSection> list) {
        int iFindLastMarkerIndex = findLastMarkerIndex(list, 226);
        if (iFindLastMarkerIndex == -1) {
            iFindLastMarkerIndex = findLastMarkerIndex(list, 225);
        }
        if (iFindLastMarkerIndex == -1) {
            iFindLastMarkerIndex = findLastMarkerIndex(list, 224);
        }
        return iFindLastMarkerIndex + 1;
    }

    public static int findXmpMarkerIndex(List<JpegSection> list) {
        int iFindLastMarkerIndex = findLastMarkerIndex(list, 225);
        if (iFindLastMarkerIndex == -1) {
            iFindLastMarkerIndex = findLastMarkerIndex(list, 224);
        }
        return iFindLastMarkerIndex + 1;
    }

    public static final Pair<C1A32, XmpInfo> getXmpPair(List<JpegSection> list) {
        if (list == null) {
            return null;
        }
        Iterator<JpegSection> it = list.iterator();
        while (it.hasNext()) {
            Pair<C1A32, XmpInfo> fromSection = XmpParser.parseFromSection(it.next());
            if (fromSection != null) {
                return fromSection;
            }
        }
        return null;
    }

    public static int findLastMarkerIndex(List<JpegSection> list, int i) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).getMarker() == i) {
                return size;
            }
        }
        return -1;
    }

    public static void updateMpfPrimaryImageSize(MpfInfo mpfInfo, int i) {
        byte[] data;
        boolean z;
        if (mpfInfo != null && i != 0 && (data = mpfInfo.getData()) != null && data.length != 0) {
            try {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(data);
                byteBufferWrap.position(4);
                byte[] bArr = new byte[4];
                byteBufferWrap.get(bArr, 0, 4);
                if (Arrays.equals(bArr, Constants.LITTLE_ENDIAN_BYTE_ARRAY)) {
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                } else {
                    if (Arrays.equals(bArr, Constants.BIG_ENDIAN_BYTE_ARRAY)) {
                        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                        z = true;
                    }
                    byte[] bArr2 = new byte[4];
                    byteBufferWrap.get(bArr2, 0, 4);
                    int iByteArrayToInt = NumberExt.byteArrayToInt(bArr2, z) + 2 + (byteBufferWrap.getShort() * 12) + 4 + 4;
                    byte[] bArr3 = new byte[4];
                    int i2 = iByteArrayToInt + 4;
                    byteBufferWrap.position(i2);
                    byteBufferWrap.get(bArr3, 0, 4);
                    byte[] byteArray = NumberExt.toByteArray(NumberExt.byteArrayToInt(bArr3, z) + i, byteBufferWrap.order());
                    byteBufferWrap.position(i2);
                    byteBufferWrap.put(byteArray);
                    mpfInfo.setData(byteBufferWrap.array());
                }
                z = false;
                byte[] bArr22 = new byte[4];
                byteBufferWrap.get(bArr22, 0, 4);
                int iByteArrayToInt2 = NumberExt.byteArrayToInt(bArr22, z) + 2 + (byteBufferWrap.getShort() * 12) + 4 + 4;
                byte[] bArr32 = new byte[4];
                int i22 = iByteArrayToInt2 + 4;
                byteBufferWrap.position(i22);
                byteBufferWrap.get(bArr32, 0, 4);
                byte[] byteArray2 = NumberExt.toByteArray(NumberExt.byteArrayToInt(bArr32, z) + i, byteBufferWrap.order());
                byteBufferWrap.position(i22);
                byteBufferWrap.put(byteArray2);
                mpfInfo.setData(byteBufferWrap.array());
            } catch (Exception unused) {
            }
        }
    }

    public static List<JpegSection> updateSectionMpf(List<JpegSection> list, MpfInfo mpfInfo) {
        byte[] data;
        if (list == null || list.size() <= 1 || mpfInfo == null || (data = mpfInfo.getData()) == null || data.length <= 0) {
            return null;
        }
        JpegSection jpegSection = new JpegSection();
        jpegSection.setMarker(226);
        jpegSection.setMarkerLength(data.length + 2);
        jpegSection.setData(data);
        jpegSection.setDataAvlLength(data.length);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getMarker() == 226 && MpfParser.isMpfSection(list.get(i).getData())) {
                list.set(i, jpegSection);
                return list;
            }
        }
        ArrayList arrayList = new ArrayList();
        int iFindMpfMarkerIndex = findMpfMarkerIndex(list);
        arrayList.addAll(list.subList(0, iFindMpfMarkerIndex));
        arrayList.add(jpegSection);
        arrayList.addAll(list.subList(iFindMpfMarkerIndex, list.size()));
        return arrayList;
    }

    public static boolean writeJpegFile(OutputStream outputStream, List<JpegSection> list) throws IOException {
        if (outputStream != null && list != null) {
            try {
                outputStream.write(255);
                outputStream.write(216);
                for (JpegSection jpegSection : list) {
                    outputStream.write(255);
                    outputStream.write(jpegSection.getMarker());
                    int markerLength = jpegSection.getMarkerLength();
                    if (markerLength > 0) {
                        outputStream.write(markerLength >> 8);
                        outputStream.write(markerLength & 255);
                    }
                    outputStream.write(jpegSection.data, 0, jpegSection.getDataAvlLength());
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static Pair<List<JpegSection>, Integer> updateSectionXmp(List<JpegSection> list, C1A32 c1a32) {
        if (list != null && list.size() > 1) {
            try {
                C2376001Hsx c2376001Hsx = new C2376001Hsx();
                c2376001Hsx.LJI(16, true);
                c2376001Hsx.LJI(64, true);
                byte[] bArrLIZ = C21742819wN.LIZ(c1a32, c2376001Hsx);
                if (bArrLIZ == null) {
                    return new Pair<>(null, 0);
                }
                int length = bArrLIZ.length + 29;
                byte[] bArr = new byte[length];
                System.arraycopy("http://ns.adobe.com/xap/1.0/\u0000".getBytes(StandardCharsets.UTF_8), 0, bArr, 0, 29);
                System.arraycopy(bArrLIZ, 0, bArr, 29, bArrLIZ.length);
                JpegSection jpegSection = new JpegSection();
                jpegSection.setMarker(225);
                jpegSection.setMarkerLength(length + 2);
                jpegSection.setData(bArr);
                jpegSection.setDataAvlLength(length);
                int size = list.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    if (list.get(i).getMarker() == 225 && XmpParser.isXmpSection(list.get(i).getData())) {
                        int markerLength = list.get(i).getMarkerLength();
                        list.set(i, jpegSection);
                        return new Pair<>(list, Integer.valueOf(jpegSection.getMarkerLength() - markerLength));
                    }
                    i = i2;
                }
                ArrayList arrayList = new ArrayList();
                int iFindXmpMarkerIndex = findXmpMarkerIndex(list);
                arrayList.addAll(list.subList(0, iFindXmpMarkerIndex));
                arrayList.add(jpegSection);
                arrayList.addAll(list.subList(iFindXmpMarkerIndex, list.size()));
                return new Pair<>(arrayList, Integer.valueOf(jpegSection.getMarkerLength()));
            } catch (XMPException unused) {
                return new Pair<>(null, 0);
            }
        }
        return new Pair<>(null, 0);
    }
}
