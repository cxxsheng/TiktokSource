package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C1210230hUQ;
import android.view.ViewGroup;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiShareQrChannelModel extends QrCodeShareChannelModel {
    public final Map<String, String> A;
    public final Map<String, String> B;
    public final PageFinder C;
    public final C1210230hUQ D;
    public int E;
    public final Function0<String> x;
    public final AiShareInfoPresenter y;
    public final ViewGroup z;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.share.QrCodeShareChannelModel, X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return SearchAiShareQrChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.E = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiShareQrChannelModel(Function0<String> getSelectedResult, AiShareInfoPresenter shareInfoRepo, ViewGroup viewGroup, ShareQrCodeParams shareQrCodeParams, Map<String, String> map, Map<String, String> map2, PageFinder pageFinder, C1210230hUQ c1210230hUQ) {
        super(shareQrCodeParams);
        Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
        Intrinsics.checkNotNullParameter(shareInfoRepo, "shareInfoRepo");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.x = getSelectedResult;
        this.y = shareInfoRepo;
        this.z = viewGroup;
        this.A = map;
        this.B = map2;
        this.C = pageFinder;
        this.D = c1210230hUQ;
        this.E = ChannelUiKey.COMMON_HOR_TYPE_V2.getKey();
    }
}
