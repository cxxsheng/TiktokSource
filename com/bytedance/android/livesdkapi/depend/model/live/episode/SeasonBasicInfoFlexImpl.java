package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C262570AAq;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class SeasonBasicInfoFlexImpl extends FlexModelBase<SeasonBasicInfo> implements SeasonBasicInfo, C07WH {
    public final Integer seasonType;

    public SeasonBasicInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SeasonBasicInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.SeasonBasicInfo
    public Integer getSeasonType() {
        FlexDataNode dataNode = getDataNode();
        SeasonBasicInfo.Companion.getClass();
        return (Integer) dataNode.get(C262570AAq.LIZIZ, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeasonBasicInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SeasonBasicInfo.Companion.getClass();
        dataNode.initWith(reader, C262570AAq.LIZJ);
    }
}
