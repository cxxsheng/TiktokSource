package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591209yt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitAudioSubtitleCheckInContentFlexImpl extends FlexModelBase<ILinkmicProfitAudioSubtitleCheckInContent> implements ILinkmicProfitAudioSubtitleCheckInContent, C07WH {
    public final long versionId;

    public ILinkmicProfitAudioSubtitleCheckInContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitAudioSubtitleCheckInContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleCheckInContent
    public long getVersionId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleCheckInContent.Companion.getClass();
        return ((Long) dataNode.get(C2591209yt.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitAudioSubtitleCheckInContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitAudioSubtitleCheckInContent.Companion.getClass();
        dataNode.initWith(reader, C2591209yt.LIZJ);
    }
}
