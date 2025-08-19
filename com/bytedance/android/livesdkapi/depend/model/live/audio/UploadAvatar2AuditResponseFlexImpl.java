package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C07WH;
import X.C264360AHn;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class UploadAvatar2AuditResponseFlexImpl extends FlexModelBase<UploadAvatar2AuditResponse> implements UploadAvatar2AuditResponse, C07WH {
    public final long auditId;

    public UploadAvatar2AuditResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(UploadAvatar2AuditResponse.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.UploadAvatar2AuditResponse
    public long getAuditId() {
        FlexDataNode dataNode = getDataNode();
        UploadAvatar2AuditResponse.Companion.getClass();
        return ((Long) dataNode.get(C264360AHn.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadAvatar2AuditResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        UploadAvatar2AuditResponse.Companion.getClass();
        dataNode.initWith(reader, C264360AHn.LIZJ);
    }
}
