package com.ss.avframework.codec;

import com.ss.avframework.engine.AudioDecoder;
import com.ss.avframework.engine.AudioDecoderFactory;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class DefaultAudioDecoderFactory extends AudioDecoderFactory {
    private native void nativeCreate();

    private native AudioDecoder nativeDefaultCreateAudioDecoder(String str, boolean z);

    @Override // com.ss.avframework.engine.AudioDecoderFactory
    public String GetSupportedFormats() {
        return "audio_type=audio/faac";
    }

    public DefaultAudioDecoderFactory() {
        nativeCreate();
    }

    @Override // com.ss.avframework.engine.AudioDecoderFactory
    public AudioDecoder CreateAudioDecoder(String str, boolean z) {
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
        if (str2.equalsIgnoreCase("audio/faac")) {
            return nativeDefaultCreateAudioDecoder(str, z);
        }
        return null;
    }
}
