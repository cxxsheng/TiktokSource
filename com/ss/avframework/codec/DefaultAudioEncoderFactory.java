package com.ss.avframework.codec;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioEncoder;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class DefaultAudioEncoderFactory extends AudioEncoderFactory {
    public static final String TAG = DefaultAudioEncoderFactory.class.getName();

    private native AudioEncoder nativeDefaultCreateAudioEncoder(String str, boolean z);

    private native String nativeDefaultGetSupportedFormats();

    @Override // com.ss.avframework.engine.AudioEncoderFactory
    public String GetSupportedFormats() {
        String strGetSupportedFormats = AACHWAudioEncoder.GetSupportedFormats();
        String strNativeDefaultGetSupportedFormats = nativeDefaultGetSupportedFormats();
        if (strNativeDefaultGetSupportedFormats != null && !strNativeDefaultGetSupportedFormats.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strGetSupportedFormats);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(strNativeDefaultGetSupportedFormats);
            return StringBuilderCache.release(sb);
        }
        return strGetSupportedFormats;
    }

    @Override // com.ss.avframework.engine.AudioEncoderFactory
    public AudioEncoder CreateAudioEncoder(String str, boolean z) {
        String str2;
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str3 = strArrSplit[i];
            if (str3.contains("audio_type")) {
                String[] strArrSplit2 = str3.split("=");
                if (strArrSplit2.length > 1) {
                    str2 = strArrSplit2[1];
                }
            } else {
                i++;
            }
        }
        str2 = "";
        if (str2.equalsIgnoreCase("audio/mp4a-latm")) {
            AACHWAudioEncoder aACHWAudioEncoder = new AACHWAudioEncoder();
            if (!aACHWAudioEncoder.setupCodecName()) {
                String str4 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" is not supported on this device.");
                AVLog.ioe(str4, StringBuilderCache.release(sb));
                aACHWAudioEncoder.release();
            } else {
                return aACHWAudioEncoder;
            }
        }
        return nativeDefaultCreateAudioEncoder(str, z);
    }
}
