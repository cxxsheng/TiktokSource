package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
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
public class LinkerLockPositionContentFlexImpl extends FlexModelBase<LinkerLockPositionContent> implements LinkerLockPositionContent, C07WH {
    public List<? extends LinkmicPositionItem> lockedPositions;

    public LinkerLockPositionContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerLockPositionContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent
    public List<LinkmicPositionItem> getLockedPositions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        LinkerLockPositionContent.Companion.getClass();
        return (List) dataNode.get(LinkerLockPositionContent.Companion.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent
    public void setLockedPositions(List<? extends LinkmicPositionItem> list) {
        FlexDataNode dataNode = getDataNode();
        LinkerLockPositionContent.Companion.getClass();
        dataNode.set(LinkerLockPositionContent.Companion.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerLockPositionContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkerLockPositionContent.Companion.getClass();
        dataNode.initWith(reader, LinkerLockPositionContent.Companion.LIZJ);
    }
}
