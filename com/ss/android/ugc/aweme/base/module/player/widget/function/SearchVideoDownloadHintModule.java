package com.ss.android.ugc.aweme.base.module.player.widget.function;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoDownloadHintModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoDownloadHintModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xid
            public View i;
            public DmtTextView j;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                String anchorMessage;
                AnchorInfo anchorInfo;
                Intrinsics.checkNotNullParameter(model, "model");
                this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jrj);
                this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jri);
                Aweme aweme = model.f8617m;
                if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (anchorMessage = anchorInfo.getAnchorMessage()) == null) {
                    anchorMessage = "";
                }
                if (anchorMessage.length() == 0) {
                    View view = this.i;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view2 = this.i;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                DmtTextView dmtTextView = this.j;
                if (dmtTextView == null) {
                    return;
                }
                dmtTextView.setText(anchorMessage);
            }
        };
    }

    public SearchVideoDownloadHintModule() {
        super(null, 0, null, null, 15);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.base.SearchCardParams
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.base.SearchCardParams r6 = (com.ss.android.ugc.aweme.base.SearchCardParams) r6
        L6:
            r4 = 8
            if (r6 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.f8617m
            if (r3 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r3.getAnchorInfo()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getAnchorMessage()
            if (r0 == 0) goto L3e
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto L3e
        L21:
            java.lang.String r2 = "search_video_bottom_bar_above"
            if (r0 == 0) goto L42
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchVideoDownloadHintModule entryVisibility: Visible， desc: "
            r1.append(r0)
            java.lang.String r0 = r3.getDesc()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r2, r0)
            r4 = 0
        L3d:
            return r4
        L3e:
            r0 = 0
            goto L21
        L40:
            r6 = 0
            goto L6
        L42:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchVideoDownloadHintModule entryVisibility: GONE， desc: "
            r1.append(r0)
            java.lang.String r0 = r3.getDesc()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r2, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoDownloadHintModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30f5);
    }
}
