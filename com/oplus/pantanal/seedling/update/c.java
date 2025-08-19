package com.oplus.pantanal.seedling.update;

import X.C2214691BfM;
import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.pantanal.seedling.util.Logger;
import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class c implements com.oplus.pantanal.seedling.update.a {

    public static final class a {
    }

    public final byte[] LIZ(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) throws JSONException {
        Pair pair;
        Object objFrom;
        Intrinsics.checkNotNullParameter(card, "card");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("timestamp", SystemClock.elapsedRealtimeNanos());
        if (seedlingCardOptions != null && (objFrom = ConvertorFactory.INSTANCE.get(JsonToSeedlingCardOptionsConvertor.class).from(seedlingCardOptions)) != null) {
            jSONObject2.put("options", objFrom);
        }
        Logger logger = Logger.INSTANCE;
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", C2214691BfM.LIZIZ(card) + " options = " + jSONObject2);
        if (jSONObject != null) {
            jSONObject2.put("ui_data", jSONObject);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "dataJson.toString()");
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("buildByteData#card = ", card));
        int length = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length();
        if (length >= 2000) {
            if (length > 20000) {
                logger.e("SEEDLING_SUPPORT_SDK(3000004)", "checkDataSizeAllow error:not allow to post data of size over 20000 Bytes");
            }
            logger.d("StringCompressor", Intrinsics.stringPlus("- enCompress source size is ", Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length())));
            Deflater deflater = new Deflater(9);
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            deflater.setInput(bytes);
            deflater.finish();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
            byte[] bArr = new byte[512];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
            }
            deflater.end();
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 1);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(output.to…ray(), Base64.NO_PADDING)");
            pair = new Pair(strEncodeToString, 1);
        } else {
            logger.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("no need to compress origin source size is ", Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length())));
            pair = new Pair(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 0);
        }
        d dVar = new d(card.getCardId(), ((Number) pair.getSecond()).intValue(), (String) pair.getFirst());
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", "use json to encode");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("cardId", dVar.LIZ);
        jSONObject3.put("data", dVar.LIZIZ);
        jSONObject3.put("compress", dVar.LIZJ);
        jSONObject3.put("forceChangeCardUI", dVar.LIZLLL);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject()\n           …}\n            .toString()");
        return StringsKt__StringsJVMKt.encodeToByteArray(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
    }
}
