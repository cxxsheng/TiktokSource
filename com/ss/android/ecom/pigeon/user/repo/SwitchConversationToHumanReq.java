package com.ss.android.ecom.pigeon.user.repo;

import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SwitchConversationToHumanReq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchConversationToHumanReq(IConversationBCModel pigeonConversation, Map<String, String> extMap) {
        this(pigeonConversation.getPigeonBizType(), pigeonConversation.getBizConversationId(), pigeonConversation.getPigeonShopId(), MapsKt__MapsKt.toMutableMap(extMap));
        Intrinsics.checkNotNullParameter(pigeonConversation, "pigeonConversation");
        Intrinsics.checkNotNullParameter(extMap, "extMap");
    }

    public SwitchConversationToHumanReq(String pigeonBizType, String str, String str2, Map<String, String> extMap) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(extMap, "extMap");
        this.LIZ = pigeonBizType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = extMap;
    }
}
