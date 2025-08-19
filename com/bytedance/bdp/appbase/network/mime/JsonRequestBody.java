package com.bytedance.bdp.appbase.network.mime;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class JsonRequestBody extends ByteArrayRequestBody {
    /* JADX WARN: Illegal instructions before constructor call */
    public JsonRequestBody(JSONObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(content);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "content.toString()");
        super("application/json; charset=UTF-8", bdpRequestHelper.convertToBytes(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), null);
    }
}
