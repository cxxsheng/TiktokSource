package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591409yv;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicGiftRecipientContentFlexImpl extends FlexModelBase<ILinkmicGiftRecipientContent> implements ILinkmicGiftRecipientContent, C07WH {
    public final String _giftRecipientOpenId;
    public final long _giftRecipientUserId;
    public final Map<String, String> extra;
    public final int reason;

    public ILinkmicGiftRecipientContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicGiftRecipientContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContent
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkmicGiftRecipientContent.Companion.getClass();
        return (Map) dataNode.get(C2591409yv.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContent
    public int getReason() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGiftRecipientContent.Companion.getClass();
        return ((Integer) dataNode.get(C2591409yv.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContent
    public String get_giftRecipientOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGiftRecipientContent.Companion.getClass();
        return (String) dataNode.get(C2591409yv.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContent
    public long get_giftRecipientUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGiftRecipientContent.Companion.getClass();
        return ((Long) dataNode.get(C2591409yv.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGiftRecipientContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicGiftRecipientContent.Companion.getClass();
        dataNode.initWith(reader, C2591409yv.LJFF);
    }
}
