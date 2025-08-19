package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C262380A9x;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILiveplaysHonorInfoFlexImpl extends FlexModelBase<ILiveplaysHonorInfo> implements ILiveplaysHonorInfo, C07WH {
    public final String body;
    public final int duration;
    public final int honorScene;
    public final int honorType;
    public final long playEndTimestamp;

    public ILiveplaysHonorInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILiveplaysHonorInfo.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo
    public String getBody() {
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        return (String) dataNode.get(C262380A9x.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo
    public int getDuration() {
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        return ((Integer) dataNode.get(C262380A9x.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo
    public int getHonorScene() {
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        return ((Integer) dataNode.get(C262380A9x.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo
    public int getHonorType() {
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        return ((Integer) dataNode.get(C262380A9x.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo
    public long getPlayEndTimestamp() {
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        return ((Long) dataNode.get(C262380A9x.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILiveplaysHonorInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILiveplaysHonorInfo.Companion.getClass();
        dataNode.initWith(reader, C262380A9x.LJI);
    }
}
