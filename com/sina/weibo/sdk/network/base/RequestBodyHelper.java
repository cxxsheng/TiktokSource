package com.sina.weibo.sdk.network.base;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.network.IRequestParam;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class RequestBodyHelper {
    public static String getBoundry() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 1;
        do {
            long jCurrentTimeMillis = System.currentTimeMillis() + i;
            long j = jCurrentTimeMillis % 3;
            if (j == 0) {
                stringBuffer.append(((char) jCurrentTimeMillis) % '\t');
            } else if (j == 1) {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 65));
            } else {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 97));
            }
            i++;
        } while (i < 12);
        return stringBuffer.toString();
    }

    public static boolean isMultipartRequest(IRequestParam iRequestParam) {
        Map<String, IRequestParam.ValuePart<File>> mapFiles = iRequestParam.files();
        Map<String, byte[]> mapByteArrays = iRequestParam.byteArrays();
        if (mapFiles.isEmpty() && mapByteArrays.isEmpty()) {
            return false;
        }
        return true;
    }

    public static byte[] transGzip(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void fillRequestBody(IRequestParam iRequestParam, HttpURLConnection httpURLConnection, String str) throws IOException {
        byte[] byteArray = iRequestParam.getPostBundle().getByteArray("body_byte_array");
        OutputStream outputStream = httpURLConnection.getOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        if (byteArray != null) {
            if (iRequestParam.needGzip()) {
                dataOutputStream.write(transGzip(byteArray));
            } else {
                dataOutputStream.write(byteArray);
            }
        } else if (isMultipartRequest(iRequestParam)) {
            fillMultiBody(dataOutputStream, iRequestParam, str);
        } else {
            Bundle postBundle = iRequestParam.getPostBundle();
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            for (String str2 : postBundle.keySet()) {
                if (z) {
                    z = false;
                } else {
                    sb.append("&");
                }
                try {
                    String strValueOf = String.valueOf(postBundle.get(str2));
                    sb.append(URLEncoder.encode(str2, "UTF-8"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(strValueOf, "UTF-8"));
                } catch (Exception unused) {
                }
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream(dataOutputStream);
            if (iRequestParam.needGzip()) {
                dataOutputStream2.write(transGzip(sb.toString().getBytes("UTF-8")));
            } else {
                dataOutputStream2.write(sb.toString().getBytes("UTF-8"));
            }
            dataOutputStream2.flush();
            dataOutputStream2.close();
        }
        outputStream.flush();
        outputStream.close();
    }

    public static void fillMultiBody(OutputStream outputStream, IRequestParam iRequestParam, String str) throws IOException {
        Bundle postBundle = iRequestParam.getPostBundle();
        for (String str2 : postBundle.keySet()) {
            StringBuilder sb = new StringBuilder(100);
            sb.setLength(0);
            sb.append("--");
            sb.append(str);
            sb.append("\r\n");
            sb.append("Content-Disposition: form-data; name=\"");
            sb.append(str2);
            sb.append("\"");
            sb.append("\r\n");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Content-Type: text/plain;charset:");
            sb2.append("\"UTF-8\"");
            sb2.append("\r\n");
            sb.append(StringBuilderCache.release(sb2));
            sb.append("Content-Transfer-Encoding: 8bit");
            sb.append("\r\n");
            sb.append("\r\n");
            sb.append(String.valueOf(postBundle.get(str2)));
            sb.append("\r\n");
            outputStream.write(sb.toString().getBytes("UTF-8"));
        }
        Map<String, IRequestParam.ValuePart<File>> mapFiles = iRequestParam.files();
        for (String str3 : mapFiles.keySet()) {
            IRequestParam.ValuePart<File> valuePart = mapFiles.get(str3);
            File file = valuePart.value;
            String str4 = valuePart.mimeType;
            StringBuffer stringBuffer = new StringBuffer("--");
            stringBuffer.append(str);
            stringBuffer.append("\r\nContent-Disposition: form-data; name=\"");
            stringBuffer.append(str3);
            stringBuffer.append("\";filename=\"");
            stringBuffer.append(file.getName());
            stringBuffer.append("\"\r\n");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Content-Type: ");
            sb3.append(str4);
            sb3.append(";charset:");
            sb3.append("\"UTF-8\"");
            sb3.append("\r\n");
            stringBuffer.append(StringBuilderCache.release(sb3));
            stringBuffer.append("\r\n");
            outputStream.write(stringBuffer.toString().getBytes("UTF-8"));
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                }
            }
            fileInputStream.close();
            outputStream.write("\r\n".getBytes());
        }
        Map<String, byte[]> mapByteArrays = iRequestParam.byteArrays();
        for (String str5 : mapByteArrays.keySet()) {
            StringBuffer stringBuffer2 = new StringBuffer("--");
            stringBuffer2.append(str);
            stringBuffer2.append("\r\nContent-Disposition: form-data; name=\"");
            stringBuffer2.append(str5);
            stringBuffer2.append("\"\r\n");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Content-Type: text/plain;charset:\"UTF-8\"");
            sb4.append("\r\n");
            stringBuffer2.append(StringBuilderCache.release(sb4));
            stringBuffer2.append("\r\n");
            outputStream.write(stringBuffer2.toString().getBytes());
            outputStream.write(mapByteArrays.get(str5));
            outputStream.write("\r\n".getBytes());
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("--");
        sb5.append(str);
        sb5.append("--");
        sb5.append("\r\n");
        outputStream.write(StringBuilderCache.release(sb5).getBytes());
        outputStream.flush();
        outputStream.close();
    }
}
