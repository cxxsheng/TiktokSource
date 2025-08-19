package com.ss.avframework.livestreamv2.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.filter.FindContourInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ZlibCompressUtils {
    public static String SEI_HEAD_APP_DATA = "APDT";
    public static String SEI_HEAD_MATTING_DATA = "MATN";
    public static String TAG = "ZlibCompressUtils";
    public static int seiUncompressSceneCDN = 2;
    public static int seiUncompressSceneLiveCore = 0;
    public static int seiUncompressSceneMediaSdk = 1;

    public static byte charToByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    public static int getInt8bits(ByteBuffer byteBuffer) {
        return byteBuffer.get() & 255;
    }

    public static int getInt16bits(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() & 65535;
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr != null && bArr.length > 0) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return null;
    }

    public static byte[] compress(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        deflater.finish();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public static byte[] hexStringToBytes(String str) {
        if (str != null && !str.equals("")) {
            String upperCase = str.toUpperCase();
            int length = upperCase.length() / 2;
            char[] charArray = upperCase.toCharArray();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (charToByte(charArray[i2 + 1]) | (charToByte(charArray[i2]) << 4));
            }
            return bArr;
        }
        return null;
    }

    public static boolean isContourInfo(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        if (byteBuffer.capacity() < 4) {
            return false;
        }
        byteBuffer.get(bArr, 0, 4);
        byteBuffer.position(0);
        if (!SEI_HEAD_MATTING_DATA.equals(new String(bArr))) {
            return false;
        }
        return true;
    }

    public static byte[] unCompress(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        Inflater inflater = new Inflater();
        inflater.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        byte[] bArr2 = new byte[4096];
        while (!inflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public static FindContourInfo getContourInfoFromString(String str) {
        String string;
        String string2;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                string = "";
            } else {
                string = JSONObjectProtectorUtils.getString(jSONObject, "data");
            }
            if (!jSONObject.has("interact_id")) {
                string2 = "";
            } else {
                string2 = JSONObjectProtectorUtils.getString(jSONObject, "interact_id");
            }
            if (string == "") {
                return null;
            }
            byte[] bArrHexStringToBytes = hexStringToBytes(string);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrHexStringToBytes.length);
            byteBufferAllocateDirect.put(bArrHexStringToBytes);
            byteBufferAllocateDirect.position(0);
            FindContourInfo contourInfoFromByteBuffer = getContourInfoFromByteBuffer(byteBufferAllocateDirect);
            if (contourInfoFromByteBuffer != null) {
                contourInfoFromByteBuffer.mInteractId = string2;
            }
            return contourInfoFromByteBuffer;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.ZlibCompressUtils", "getContourInfoFromString", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static FindContourInfo getContourInfoFromByteBuffer(ByteBuffer byteBuffer) {
        int int16bits;
        int int16bits2;
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        byteBuffer.position(0);
        if (iRemaining < 4) {
            return null;
        }
        byte[] bArr2 = new byte[4];
        int i = 0;
        do {
            bArr2[i] = bArr[i];
            i++;
        } while (i < 4);
        String str = new String(bArr2);
        if (!str.equals(SEI_HEAD_APP_DATA) && !str.equals(SEI_HEAD_MATTING_DATA)) {
            return null;
        }
        int i2 = iRemaining - 4;
        byte[] bArr3 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr3[i3] = bArr[i3 + 4];
        }
        byte[] bArrUnCompress = new byte[4096];
        try {
            bArrUnCompress = unCompress(bArr3);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.ZlibCompressUtils", "getContourInfoFromByteBuffer", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (DataFormatException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.ZlibCompressUtils", "getContourInfoFromByteBuffer", "java/util/zip/DataFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrUnCompress.length).order(ByteOrder.nativeOrder());
        byteBufferOrder.put(bArrUnCompress);
        byteBufferOrder.flip();
        FindContourInfo findContourInfo = new FindContourInfo();
        int int8bits = getInt8bits(byteBufferOrder);
        if (int8bits != 1) {
            return null;
        }
        int int16bits3 = getInt16bits(byteBufferOrder);
        int int16bits4 = getInt16bits(byteBufferOrder);
        int int16bits5 = getInt16bits(byteBufferOrder);
        String strRelease = "";
        for (int i4 = 0; i4 < int16bits5; i4++) {
            char c = (char) byteBufferOrder.get();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(c);
            strRelease = StringBuilderCache.release(sb);
        }
        int int8bits2 = getInt8bits(byteBufferOrder);
        int int16bits6 = getInt16bits(byteBufferOrder);
        if (int16bits6 == 4 && (int8bits2 == seiUncompressSceneLiveCore || int8bits2 == seiUncompressSceneMediaSdk)) {
            int int16bits7 = getInt16bits(byteBufferOrder);
            int int16bits8 = getInt16bits(byteBufferOrder);
            findContourInfo.mAdaptedVideoWidth = int16bits7;
            findContourInfo.mAdaptedVideoHeight = int16bits8;
        } else {
            for (int i5 = 0; i5 < int16bits6; i5++) {
                getInt8bits(byteBufferOrder);
            }
        }
        int int8bits3 = getInt8bits(byteBufferOrder);
        findContourInfo.mVersion = int8bits;
        findContourInfo.mWidth = int16bits3;
        findContourInfo.mHeight = int16bits4;
        findContourInfo.mInteractId = strRelease;
        findContourInfo.mScene = int8bits2;
        findContourInfo.mExtraSize = int16bits6;
        findContourInfo.mContourItemSize = int8bits3;
        for (int i6 = 0; i6 < int8bits3; i6++) {
            int int16bits9 = getInt16bits(byteBufferOrder);
            FindContourInfo.ContourItem contourItem = new FindContourInfo.ContourItem();
            contourItem.counts = int16bits9;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < int16bits9; i9++) {
                if (i9 == 0) {
                    int16bits = getInt16bits(byteBufferOrder);
                    int16bits2 = getInt16bits(byteBufferOrder);
                } else {
                    int16bits = byteBufferOrder.getShort();
                    int16bits2 = byteBufferOrder.getShort();
                }
                FindContourInfo.ContourPoint contourPoint = new FindContourInfo.ContourPoint();
                if (i9 == 0) {
                    i7 = int16bits;
                    i8 = int16bits2;
                } else {
                    i7 += int16bits;
                    i8 += int16bits2;
                }
                contourPoint.x = i7;
                contourPoint.y = i8;
                contourItem.pointsList.add(contourPoint);
            }
            findContourInfo.contourItemsList.add(contourItem);
        }
        return findContourInfo;
    }
}
