package com.bytedance.minigame.nativegame.decompress;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* loaded from: classes3.dex */
public class DeflaterUtils {
    public static String TAG = "DeflaterUtils";

    public static String unzipString(String str) {
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 1);
        Inflater inflater = new Inflater();
        inflater.setInput(bArrDecode);
        byte[] bArr = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
        while (!inflater.finished()) {
            try {
                try {
                    byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
                } catch (DataFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.nat.dec2.def24", "unzstr", "java/util/zip/DataFormatException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    inflater.end();
                    return null;
                }
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        }
        inflater.end();
        return byteArrayOutputStream.toString();
    }

    public static String zipString(String str) {
        if (str == null) {
            return null;
        }
        try {
            Gson gsonCreate = new GsonBuilder().create();
            Map map = (Map) gsonCreate.fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.bytedance.minigame.nativegame.decompress.DeflaterUtils.1
            }.getType());
            trimJson(map);
            String json = gsonCreate.toJson(map);
            Deflater deflater = new Deflater(9);
            deflater.setInput(json.getBytes());
            deflater.finish();
            byte[] bArr = new byte[2048];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
            }
            deflater.end();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dec2.def24", "zstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void trimJson(Map<String, Object> map) {
        if (map != null && map.size() != 0) {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Object> next = it.next();
                if (next.getValue() == null) {
                    it.remove();
                } else if ((next.getValue() instanceof String) && TextUtils.isEmpty((String) next.getValue())) {
                    it.remove();
                } else if (next.getValue() instanceof Double) {
                    if (((Double) next.getValue()).doubleValue() == 0.0d) {
                        it.remove();
                    } else {
                        next.setValue(Long.valueOf((long) ((Double) next.getValue()).doubleValue()));
                    }
                } else if (next.getValue() instanceof ArrayList) {
                    if (((ArrayList) next.getValue()).isEmpty()) {
                        it.remove();
                    } else {
                        Iterator it2 = ((ArrayList) next.getValue()).iterator();
                        while (it2.hasNext()) {
                            trimJson((Map) it2.next());
                        }
                    }
                }
            }
        }
    }
}
