package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiShareLinkChannelModel extends LinkShareChannelModel {
    public int A;
    public final Function0<String> w;
    public final AiShareInfoPresenter x;
    public final SearchAiShareLinkParams y;
    public final Map<String, String> z;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel, X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return SearchAiShareLinkChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.A = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiShareLinkChannelModel(Function0<String> getSelectedResult, AiShareInfoPresenter shareInfoPresenter, SearchAiShareLinkParams params, Map<String, String> map) {
        super(params);
        Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
        Intrinsics.checkNotNullParameter(shareInfoPresenter, "shareInfoPresenter");
        Intrinsics.checkNotNullParameter(params, "params");
        this.w = getSelectedResult;
        this.x = shareInfoPresenter;
        this.y = params;
        this.z = map;
        this.A = ChannelUiKey.COMMON_HOR_TYPE_V2.getKey();
    }
}
