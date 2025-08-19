package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591309yu;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitAudioSubtitleCloseContentFlexImpl extends FlexModelBase<ILinkmicProfitAudioSubtitleCloseContent> implements ILinkmicProfitAudioSubtitleCloseContent, C07WH {
    public final long versionId;

    public ILinkmicProfitAudioSubtitleCloseContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitAudioSubtitleCloseContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleCloseContent
    public long getVersionId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleCloseContent.Companion.getClass();
        return ((Long) dataNode.get(C2591309yu.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitAudioSubtitleCloseContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleCloseContent.Companion.getClass();
        dataNode.initWith(reader, C2591309yu.LIZJ);
    }
}
