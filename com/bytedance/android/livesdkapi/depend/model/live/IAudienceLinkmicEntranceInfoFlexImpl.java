package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C2584009xj;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAudienceLinkmicEntranceInfoFlexImpl extends FlexModelBase<IAudienceLinkmicEntranceInfo> implements IAudienceLinkmicEntranceInfo, C07WH {
    public final String text;

    public IAudienceLinkmicEntranceInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAudienceLinkmicEntranceInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAudienceLinkmicEntranceInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IAudienceLinkmicEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2584009xj.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAudienceLinkmicEntranceInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAudienceLinkmicEntranceInfo.Companion.getClass();
        dataNode.initWith(reader, C2584009xj.LIZJ);
    }
}
