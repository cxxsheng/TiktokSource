package com.oplus.pantanal.seedling.convertor;

import X.C2214681BfL;
import X.C2214691BfM;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.util.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ByteArrayToCardEventConvertor implements IConvertor<byte[], C2214681BfL> {
    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public byte[] from(C2214681BfL data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("encodeSeedlingCardEvent card=", data.LIZ));
        JSONObject jSONObject = (JSONObject) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardConvertor.class).from(data.LIZ);
        jSONObject.put("action", data.LIZIZ);
        jSONObject.put("param", data.LIZJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObj.toString()");
        return StringsKt__StringsJVMKt.encodeToByteArray(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public C2214681BfL to(byte[] data) throws JSONException {
        JSONObject param;
        Intrinsics.checkNotNullParameter(data, "data");
        Logger logger = Logger.INSTANCE;
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("use json to decode,size = ", Integer.valueOf(data.length)));
        JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
        int iOptInt = jSONObject.optInt("action");
        if (jSONObject.has("param")) {
            param = JSONObjectProtectorUtils.getJSONObject(jSONObject, "param");
        } else {
            param = new JSONObject();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card = ");
        sb.append(jSONObject);
        sb.append("   action = ");
        sb.append(iOptInt);
        sb.append("  decodeSeedlingCardEvent param = ");
        sb.append(iOptInt);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(param, "param");
        C2214691BfM.LJFF(jSONObject, param, "service_id", "card_create_type", "card_size", "seedling_entrance", "page_id", "upk_version_code", "SecondTermTraceContext", "service_instance_id");
        return new C2214681BfL((SeedlingCard) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardConvertor.class).to(jSONObject), iOptInt, param);
    }
}
