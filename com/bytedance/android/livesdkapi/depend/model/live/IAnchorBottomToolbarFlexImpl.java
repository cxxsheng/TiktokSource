package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C2583909xi;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorBottomToolbarFlexImpl extends FlexModelBase<IAnchorBottomToolbar> implements IAnchorBottomToolbar, C07WH {
    public final IAudienceLinkmicEntranceInfo audienceLinkmicEntrance;
    public NullableCachedModelProperty<IAudienceLinkmicEntranceInfo> audienceLinkmicEntranceDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar
    public IAudienceLinkmicEntranceInfo getAudienceLinkmicEntrance() {
        return this.audienceLinkmicEntranceDelegate.getValue();
    }

    public IAnchorBottomToolbarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorBottomToolbar.class));
        IAnchorBottomToolbar.Companion.getClass();
        this.audienceLinkmicEntranceDelegate = new NullableCachedModelProperty<>(getDataNode(), C2583909xi.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorBottomToolbarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorBottomToolbar.Companion.getClass();
        this.audienceLinkmicEntranceDelegate = new NullableCachedModelProperty<>(getDataNode(), C2583909xi.LIZIZ, null);
        getDataNode().initWith(reader, C2583909xi.LIZJ);
    }
}
