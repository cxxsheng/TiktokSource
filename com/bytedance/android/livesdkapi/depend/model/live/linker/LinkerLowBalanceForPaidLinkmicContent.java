package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkerLowBalanceForPaidLinkmicContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerLowBalanceForPaidLinkmicContent extends FlexModelBase<ILinkerLowBalanceForPaidLinkmicContent> implements ILinkerLowBalanceForPaidLinkmicContent {

    @SerializedName("toast")
    public String toast;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent
    public String getToast() {
        return this.toast;
    }

    public LinkerLowBalanceForPaidLinkmicContent() {
        super(ILinkerLowBalanceForPaidLinkmicContent.class);
    }
}
