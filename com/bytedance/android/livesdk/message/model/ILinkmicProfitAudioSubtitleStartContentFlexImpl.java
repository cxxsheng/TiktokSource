package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2530809p9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitAudioSubtitleStartContentFlexImpl extends FlexModelBase<ILinkmicProfitAudioSubtitleStartContent> implements ILinkmicProfitAudioSubtitleStartContent, C07WH {
    public final long versionId;

    public ILinkmicProfitAudioSubtitleStartContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitAudioSubtitleStartContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleStartContent
    public long getVersionId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleStartContent.Companion.getClass();
        return ((Long) dataNode.get(C2530809p9.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitAudioSubtitleStartContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleStartContent.Companion.getClass();
        dataNode.initWith(reader, C2530809p9.LIZJ);
    }
}
