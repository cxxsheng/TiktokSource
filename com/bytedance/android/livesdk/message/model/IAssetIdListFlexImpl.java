package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C262280A9n;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAssetIdListFlexImpl extends FlexModelBase<IAssetIdList> implements IAssetIdList, C07WH {
    public final List<Long> ids;

    public IAssetIdListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAssetIdList.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetIdList
    public List<Long> getIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IAssetIdList.Companion.getClass();
        return (List) dataNode.get(C262280A9n.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAssetIdListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAssetIdList.Companion.getClass();
        dataNode.initWith(reader, C262280A9n.LIZJ);
    }
}
