package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C1636010sZA;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class MagicBoxDescriptionKtFlexImpl extends FlexModelBase<MagicBoxDescriptionKt> implements MagicBoxDescriptionKt, C07WH {
    public IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public String text;

    @Override // com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt
    public void setImage(IImageModel iImageModel) {
        this.imageDelegate.setValue(iImageModel);
    }

    public MagicBoxDescriptionKtFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(MagicBoxDescriptionKt.class));
        MagicBoxDescriptionKt.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1636010sZA.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        MagicBoxDescriptionKt.Companion.getClass();
        return (String) dataNode.get(C1636010sZA.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt
    public void setText(String str) {
        FlexDataNode dataNode = getDataNode();
        MagicBoxDescriptionKt.Companion.getClass();
        dataNode.set(C1636010sZA.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicBoxDescriptionKtFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        MagicBoxDescriptionKt.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1636010sZA.LIZIZ, null);
        getDataNode().initWith(reader, C1636010sZA.LIZLLL);
    }
}
