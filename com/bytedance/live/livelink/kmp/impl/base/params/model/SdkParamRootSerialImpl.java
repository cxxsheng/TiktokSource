package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import com.bytedance.live.livelink.kmp.impl.base.params.model.SdkParamRoot;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SdkParamRootSerialImpl extends SerializableObjectBase<SdkParamRoot> implements SdkParamRoot, C07WH {
    public final PushBase pushBase;
    public CachedModelProperty<PushBase> pushBaseDelegate;

    public PushBase getPushBase() {
        return this.pushBaseDelegate.getValue();
    }

    public SdkParamRootSerialImpl() {
        SdkParamRoot.LLLZ.getClass();
        this.pushBaseDelegate = new CachedModelProperty<>(getDataNode(), SdkParamRoot.Companion.LIZIZ, null);
    }
}
