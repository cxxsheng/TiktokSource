package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C21078617Tx;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPetMetaFlexImpl extends FlexModelBase<IPetMeta> implements IPetMeta, C07WH {
    public final long petType;

    public IPetMetaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPetMeta.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.IPetMeta
    public long getPetType() {
        FlexDataNode dataNode = getDataNode();
        IPetMeta.Companion.getClass();
        return ((Long) dataNode.get(C21078617Tx.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPetMetaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPetMeta.Companion.getClass();
        dataNode.initWith(reader, C21078617Tx.LIZJ);
    }
}
