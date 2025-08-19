package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.IFaceCheckBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.IWxPayBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes25.dex */
public final class CJAnnieBizManager {
    public static final CJAnnieBizManager LIZ = new CJAnnieBizManager();
    public static final Map<String, Class<? extends IBizExtension>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("weixin", IWxPayBizExtension.class), TuplesKt.to("face_verify", IFaceCheckBizExtension.class));
}
