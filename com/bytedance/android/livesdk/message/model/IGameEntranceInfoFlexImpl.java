package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2500509kG;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGameEntranceInfoFlexImpl extends FlexModelBase<IGameEntranceInfo> implements IGameEntranceInfo, C07WH {
    public final String desc;
    public final String extra;
    public final IImageModel icon;
    public CachedModelProperty<IImageModel> iconDelegate;
    public final long interactType;
    public final String title;

    @Override // com.bytedance.android.livesdk.message.model.IGameEntranceInfo
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public IGameEntranceInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGameEntranceInfo.class));
        IGameEntranceInfo.Companion.getClass();
        this.iconDelegate = new CachedModelProperty<>(getDataNode(), C2500509kG.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGameEntranceInfo
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        IGameEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2500509kG.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IGameEntranceInfo
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IGameEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2500509kG.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IGameEntranceInfo
    public long getInteractType() {
        FlexDataNode dataNode = getDataNode();
        IGameEntranceInfo.Companion.getClass();
        return ((Long) dataNode.get(C2500509kG.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IGameEntranceInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IGameEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2500509kG.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGameEntranceInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGameEntranceInfo.Companion.getClass();
        this.iconDelegate = new CachedModelProperty<>(getDataNode(), C2500509kG.LJ, null);
        getDataNode().initWith(reader, C2500509kG.LJI);
    }
}
