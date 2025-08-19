package com.bytedance.android.livesdkapi.message;

import X.C07WH;
import X.C0A7A;
import X.C21248617yr;
import X.C2520109nQ;
import X.C261490A6m;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IPublicAreaCommonExtensionExtensionImpl extends ModelExtensionBase<IPublicAreaCommon, IPublicAreaCommonExtension> implements IPublicAreaCommonExtension, C07WH {
    public boolean needFilterDisplay;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IPublicAreaCommonExtensionExtensionImpl(IPublicAreaCommon flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final int getActionType() {
        return getFlexInstance().getActionType();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean getBatchRefresh() {
        return getFlexInstance().getBatchRefresh();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final C2520109nQ getChatMentionInfo() {
        return getFlexInstance().getChatMentionInfo();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean getForbidProfile() {
        return getFlexInstance().getForbidProfile();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final Long getForceInsertionPriority() {
        return getFlexInstance().getForceInsertionPriority();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean getHasTailButton() {
        return getFlexInstance().getHasTailButton();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final HoverInfo getHoverInfo() {
        return getFlexInstance().getHoverInfo();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final int getIndividualPriority() {
        return getFlexInstance().getIndividualPriority();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final Map<String, String> getIndividualStrategyResult() {
        return getFlexInstance().getIndividualStrategyResult();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final Map<String, String> getLightInteractMobParams() {
        return getFlexInstance().getLightInteractMobParams();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final C261490A6m getPersonalizedInfo() {
        return getFlexInstance().getPersonalizedInfo();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean getShouldLogLightInteractMob() {
        return getFlexInstance().getShouldLogLightInteractMob();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final SuffixText getSuffixText() {
        return getFlexInstance().getSuffixText();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final long getSupportPin() {
        return getFlexInstance().getSupportPin();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final Map<String, String> getTrackingParams() {
        return getFlexInstance().getTrackingParams();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final IImageModel getUserLabel() {
        return getFlexInstance().getUserLabel();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean isAiMsg() {
        return getFlexInstance().isAiMsg();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean isFirstAggregateHistoryMessage() {
        return getFlexInstance().isFirstAggregateHistoryMessage();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean isFirstFetchBatchMsg() {
        return getFlexInstance().isFirstFetchBatchMsg();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean isFirstFetchPartialBatchMsg() {
        return getFlexInstance().isFirstFetchPartialBatchMsg();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final boolean isLikeComment() {
        return getFlexInstance().isLikeComment();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final long isSelected() {
        return getFlexInstance().isSelected();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setActionType(int i) {
        getFlexInstance().setActionType(i);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setFirstAggregateHistoryMessage(boolean z) {
        getFlexInstance().setFirstAggregateHistoryMessage(z);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setFirstFetchBatchMsg(boolean z) {
        getFlexInstance().setFirstFetchBatchMsg(z);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setFirstFetchPartialBatchMsg(boolean z) {
        getFlexInstance().setFirstFetchPartialBatchMsg(z);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setForbidProfile(boolean z) {
        getFlexInstance().setForbidProfile(z);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public final void setIndividualPriority(int i) {
        getFlexInstance().setIndividualPriority(i);
    }

    public IPublicAreaCommonExtensionExtensionImpl() {
        this((IPublicAreaCommon) ((FlexModel) C21248617yr.LIZLLL(IPublicAreaCommon.class)));
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommonExtension
    public boolean getNeedFilterDisplay() {
        FlexDataNode dataNode = getDataNode();
        IPublicAreaCommonExtension.Companion.getClass();
        return ((Boolean) dataNode.get(C0A7A.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommonExtension
    public void setNeedFilterDisplay(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IPublicAreaCommonExtension.Companion.getClass();
        dataNode.set(C0A7A.LIZIZ, Boolean.valueOf(z));
    }
}
