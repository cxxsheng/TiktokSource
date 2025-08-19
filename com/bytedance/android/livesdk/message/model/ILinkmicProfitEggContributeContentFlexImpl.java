package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2425609Vr;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitEggContributeContentFlexImpl extends FlexModelBase<ILinkmicProfitEggContributeContent> implements ILinkmicProfitEggContributeContent, C07WH {
    public String eggId;
    public long score;
    public String teamId;

    public ILinkmicProfitEggContributeContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitEggContributeContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public String getEggId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        return (String) dataNode.get(C2425609Vr.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        return ((Long) dataNode.get(C2425609Vr.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public String getTeamId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        return (String) dataNode.get(C2425609Vr.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitEggContributeContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        dataNode.initWith(reader, C2425609Vr.LJ);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public void setEggId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        dataNode.set(C2425609Vr.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public void setScore(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        dataNode.set(C2425609Vr.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggContributeContent
    public void setTeamId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitEggContributeContent.Companion.getClass();
        dataNode.set(C2425609Vr.LIZLLL, value);
    }
}
