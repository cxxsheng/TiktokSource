package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C264670AIs;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class UITranslationFlexImpl extends FlexModelBase<UITranslation> implements UITranslation, C07WH {
    public Long vertical;

    public UITranslationFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(UITranslation.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.UITranslation
    public Long getVertical() {
        FlexDataNode dataNode = getDataNode();
        UITranslation.Companion.getClass();
        return (Long) dataNode.get(C264670AIs.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.UITranslation
    public void setVertical(Long l) {
        FlexDataNode dataNode = getDataNode();
        UITranslation.Companion.getClass();
        dataNode.set(C264670AIs.LIZIZ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UITranslationFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        UITranslation.Companion.getClass();
        dataNode.initWith(reader, C264670AIs.LIZJ);
    }
}
