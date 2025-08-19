package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.message.model.IMainLinkmicProfitAudioSubtitleStartContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainLinkmicProfitAudioSubtitleStartContentExtensionImpl extends ModelExtensionBase<ILinkmicProfitAudioSubtitleStartContent, IMainLinkmicProfitAudioSubtitleStartContent> implements IMainLinkmicProfitAudioSubtitleStartContent, C07WH {
    public LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus;
    public NullableCachedModelProperty<LinkmicSubtitleSettingStatus> linkmicSubtitleSettingStatusDelegate;

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkmicProfitAudioSubtitleStartContent
    public LinkmicSubtitleSettingStatus getLinkmicSubtitleSettingStatus() {
        return this.linkmicSubtitleSettingStatusDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleStartContent
    public final long getVersionId() {
        return getFlexInstance().getVersionId();
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkmicProfitAudioSubtitleStartContent
    public void setLinkmicSubtitleSettingStatus(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus) {
        this.linkmicSubtitleSettingStatusDelegate.setValue(linkmicSubtitleSettingStatus);
    }

    public IMainLinkmicProfitAudioSubtitleStartContentExtensionImpl() {
        this((ILinkmicProfitAudioSubtitleStartContent) ((FlexModel) C21248617yr.LIZLLL(ILinkmicProfitAudioSubtitleStartContent.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainLinkmicProfitAudioSubtitleStartContentExtensionImpl(ILinkmicProfitAudioSubtitleStartContent flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainLinkmicProfitAudioSubtitleStartContent.Companion.getClass();
        this.linkmicSubtitleSettingStatusDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainLinkmicProfitAudioSubtitleStartContent.Companion.LIZIZ, null);
    }
}
