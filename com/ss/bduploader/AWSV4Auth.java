package com.ss.bduploader;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class AWSV4Auth {
    public static String MAC_ALGORITHM = "HmacSHA256";
    public static final char[] hexArray;
    public static Mac mMacInstance;
    public static MessageDigest mMessageDigest;
    public String accessKeyID;
    public TreeMap<String, String> awsHeaders;
    public boolean awsHeadersHasTimestamp;
    public String canonicalURI;
    public String currentDate;
    public boolean debug;
    public String httpMethodName;
    public String payload;
    public TreeMap<String, ArrayList<String>> queryParameters;
    public String regionName;
    public String secretAccessKey;
    public String serviceName;
    public String strSignedHeader;
    public String xAmzDate;

    public static class Builder {
        public String accessKeyID;
        public TreeMap<String, String> awsHeaders;
        public String canonicalURI;
        public boolean debug;
        public String httpMethodName;
        public String payload;
        public TreeMap<String, ArrayList<String>> queryParameters;
        public String regionName;
        public String secretAccessKey;
        public String serviceName;

        public Builder debug() {
            this.debug = true;
            return this;
        }

        public AWSV4Auth build() {
            return new AWSV4Auth(this);
        }

        public Builder awsHeaders(TreeMap<String, String> treeMap) {
            this.awsHeaders = treeMap;
            return this;
        }

        public Builder canonicalURI(String str) {
            this.canonicalURI = str;
            return this;
        }

        public Builder httpMethodName(String str) {
            this.httpMethodName = str;
            return this;
        }

        public Builder payload(String str) {
            this.payload = str;
            return this;
        }

        public Builder queryParameters(TreeMap<String, ArrayList<String>> treeMap) {
            this.queryParameters = treeMap;
            return this;
        }

        public Builder regionName(String str) {
            this.regionName = str;
            return this;
        }

        public Builder serviceName(String str) {
            this.serviceName = str;
            return this;
        }

        public Builder(String str, String str2) {
            this.accessKeyID = str;
            this.secretAccessKey = str2;
        }
    }

    public AWSV4Auth() {
    }

    private String getTimeStamp() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date());
    }

    static {
        try {
            mMacInstance = Mac.getInstance("HmacSHA256");
            mMessageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.AWSV4Auth", "<clinit>", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
        }
        hexArray = "0123456789ABCDEF".toCharArray();
    }

    private String findTimestampFromHeaderCaseInsensitive() {
        TreeMap<String, String> treeMap = this.awsHeaders;
        if (treeMap != null && !treeMap.isEmpty()) {
            for (Map.Entry<String, String> entry : this.awsHeaders.entrySet()) {
                if (entry.getKey().toLowerCase().equals("x-amz-date")) {
                    return entry.getValue();
                }
            }
            return null;
        }
        return null;
    }

    public Map<String, String> getHeaders() {
        String strCalculateSignature = calculateSignature(prepareStringToSign(prepareCanonicalRequest()));
        if (strCalculateSignature != null) {
            HashMap map = new HashMap(0);
            for (Map.Entry<String, String> entry : this.awsHeaders.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            map.put("Authorization", buildAuthorizationString(strCalculateSignature));
            if (this.debug) {
                PrintStream printStream = System.out;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("##Signature:\n");
                sb.append(strCalculateSignature);
                printStream.println(StringBuilderCache.release(sb));
                System.out.println("##Header:");
                for (Map.Entry entry2 : map.entrySet()) {
                    PrintStream printStream2 = System.out;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) entry2.getKey());
                    sb2.append(" = ");
                    sb2.append((String) entry2.getValue());
                    printStream2.println(StringBuilderCache.release(sb2));
                }
                System.out.println("================================");
            }
            return map;
        }
        if (this.debug) {
            PrintStream printStream3 = System.out;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("##Signature:\n");
            sb3.append(strCalculateSignature);
            printStream3.println(StringBuilderCache.release(sb3));
            return null;
        }
        return null;
    }

    private String prepareCanonicalRequest() {
        String str;
        String str2 = "";
        StringBuilder sb = new StringBuilder("");
        sb.append(this.httpMethodName);
        sb.append("\n");
        String str3 = this.canonicalURI;
        if (str3 != null && !str3.trim().isEmpty()) {
            str = this.canonicalURI;
        } else {
            str = "/";
        }
        this.canonicalURI = str;
        sb.append(str);
        sb.append("\n");
        StringBuilder sb2 = new StringBuilder("");
        TreeMap<String, ArrayList<String>> treeMap = this.queryParameters;
        if (treeMap != null && !treeMap.isEmpty()) {
            for (Map.Entry<String, ArrayList<String>> entry : this.queryParameters.entrySet()) {
                String key = entry.getKey();
                ArrayList<String> value = entry.getValue();
                for (int i = 0; i < value.size(); i++) {
                    sb2.append(key);
                    sb2.append("=");
                    sb2.append(encodeParameter(value.get(i)));
                    sb2.append("&");
                }
            }
            sb2.deleteCharAt(sb2.lastIndexOf("&"));
            sb2.append("\n");
        } else {
            sb2.append("\n");
        }
        sb.append((CharSequence) sb2);
        StringBuilder sb3 = new StringBuilder("");
        TreeMap<String, String> treeMap2 = this.awsHeaders;
        if (treeMap2 != null && !treeMap2.isEmpty()) {
            TreeMap treeMap3 = new TreeMap();
            for (Map.Entry<String, String> entry2 : this.awsHeaders.entrySet()) {
                treeMap3.put(entry2.getKey().toLowerCase(), entry2.getValue().trim());
            }
            for (Map.Entry entry3 : treeMap3.entrySet()) {
                String lowerCase = ((String) entry3.getKey()).toLowerCase();
                String strTrim = ((String) entry3.getValue()).trim();
                sb3.append(lowerCase);
                sb3.append(";");
                sb.append(lowerCase);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(strTrim);
                sb.append("\n");
            }
            sb.append("\n");
        } else {
            sb.append("\n");
        }
        String strSubstring = sb3.substring(0, sb3.length() - 1);
        this.strSignedHeader = strSubstring;
        sb.append(strSubstring);
        sb.append("\n");
        String str4 = this.payload;
        if (str4 != null) {
            str2 = str4;
        }
        this.payload = str2;
        sb.append(generateHex(str2));
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("##Canonical Request:\n");
            sb4.append(sb.toString());
            printStream.println(StringBuilderCache.release(sb4));
        }
        return sb.toString();
    }

    private String getDateFromTimeStamp(String str) {
        if (str != null && str.length() >= 8) {
            return str.substring(0, 8);
        }
        return null;
    }

    private String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = hexArray;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr).toLowerCase();
    }

    private String calculateSignature(String str) {
        try {
            return bytesToHex(SHA256UseMac(getSignatureKey(this.secretAccessKey, this.currentDate, this.regionName, this.serviceName), str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.AWSV4Auth", "calculateSignature", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private String encodeParameter(String str) {
        try {
            str = URLEncoder.encode(str, "UTF-8").replace("+", "%20").replace("*", "%2A").replace("%7E", Constants.WAVE_SEPARATOR);
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.AWSV4Auth", "encodeParameter", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static synchronized String generateHex(String str) {
        try {
            mMessageDigest.update(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.AWSV4Auth", "generateHex", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return null;
        }
        return String.format("%064x", new BigInteger(1, mMessageDigest.digest()));
    }

    public AWSV4Auth(Builder builder) {
        this.accessKeyID = builder.accessKeyID;
        this.secretAccessKey = builder.secretAccessKey;
        this.regionName = builder.regionName;
        this.serviceName = builder.serviceName;
        this.httpMethodName = builder.httpMethodName;
        this.canonicalURI = builder.canonicalURI;
        this.queryParameters = builder.queryParameters;
        TreeMap<String, String> treeMap = builder.awsHeaders;
        this.awsHeaders = treeMap;
        this.payload = builder.payload;
        this.debug = builder.debug;
        if (treeMap == null) {
            this.awsHeaders = new TreeMap<>();
        }
        String strFindTimestampFromHeaderCaseInsensitive = findTimestampFromHeaderCaseInsensitive();
        this.xAmzDate = strFindTimestampFromHeaderCaseInsensitive;
        if (strFindTimestampFromHeaderCaseInsensitive == null) {
            String timeStamp = getTimeStamp();
            this.xAmzDate = timeStamp;
            this.awsHeaders.put("x-amz-date", timeStamp);
        } else {
            this.awsHeadersHasTimestamp = true;
        }
        this.currentDate = getDateFromTimeStamp(this.xAmzDate);
    }

    private String buildAuthorizationString(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AWS4-HMAC-SHA256 Credential=");
        sb.append(this.accessKeyID);
        sb.append("/");
        sb.append(this.currentDate);
        sb.append("/");
        sb.append(this.regionName);
        sb.append("/");
        sb.append(this.serviceName);
        sb.append("/");
        sb.append("aws4_request");
        sb.append(",SignedHeaders=");
        sb.append(this.strSignedHeader);
        sb.append(",Signature=");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    private String prepareStringToSign(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AWS4-HMAC-SHA256\n");
        sb.append(this.xAmzDate);
        sb.append("\n");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(this.currentDate);
        sb2.append("/");
        sb2.append(this.regionName);
        sb2.append("/");
        sb2.append(this.serviceName);
        sb2.append("/");
        sb2.append("aws4_request");
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(generateHex(str));
        String strRelease3 = StringBuilderCache.release(sb3);
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("##String to sign:\n");
            sb4.append(strRelease3);
            printStream.println(StringBuilderCache.release(sb4));
        }
        return strRelease3;
    }

    public static synchronized byte[] SHA256UseMac(byte[] bArr, String str) {
        mMacInstance.init(new SecretKeySpec(bArr, MAC_ALGORITHM));
        return mMacInstance.doFinal(str.getBytes("UTF8"));
    }

    public static synchronized byte[] getSignatureKey(String str, String str2, String str3, String str4) {
        StringBuilder sb;
        sb = StringBuilderCache.get();
        sb.append("AWS4");
        sb.append(str);
        return SHA256UseMac(SHA256UseMac(SHA256UseMac(SHA256UseMac(StringBuilderCache.release(sb).getBytes("UTF8"), str2), str3), str4), "aws4_request");
    }
}
