package com.ss.android.ugc.aweme.ad.feed.bottombar;

import X.C14L0;
import X.C21577819Px;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomSearchBarModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomSearchBarModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    public FeedBottomSearchBarModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.AD_RELATED_SEARCH.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedKtAsyncPresenter() { // from class: X.19ME
            public C19MC q;
            public final C19MF r = new C19MI() { // from class: X.19MF
                @Override // X.C19MI
                public final Aweme getAweme() {
                    return LJJIJLIJ();
                }

                @Override // X.C19MI
                public final String getEventType() {
                    return this.LIZ.h;
                }

                @Override // X.C19MI
                public final VideoItemParams getVideoItemParams() {
                    return LJJIZ();
                }
            };

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJIL() {
                C19MC c19mc = this.q;
                if (c19mc != null) {
                    c19mc.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJL() {
                C19MC c19mc = this.q;
                if (c19mc != null) {
                    c19mc.LIZIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
                C19MC c19mc = this.q;
                if (c19mc != null) {
                    c19mc.LIZLLL();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ)) != null && awemeRawAdLIZIZ.getSearchAfterPushingEnable() == 1) {
                    this.q = new FeedSearchAfterPushingPresenter(getQuery(), getQContext(), getView(), this.r);
                } else {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.relatedSearchBar != null) {
                        this.q = new C19MD(getQuery(), getQContext(), getView(), this.r);
                    }
                }
                C19MC c19mc = this.q;
                if (c19mc != null) {
                    c19mc.LJ(qModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                C19MC c19mc = this.q;
                if (c19mc != null) {
                    c19mc.LIZJ(view, qModel);
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) LargeFontEnable.LIZ.getValue()).booleanValue()) {
            return C14L0.LIZ(context, R.layout.__res_0x7f0d07c3);
        }
        return C14L0.LIZ(context, R.layout.__res_0x7f0d07c2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme r6, com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L25
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L25:
            r2.getCallResult()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L37
            int r0 = r0.getSearchAfterPushingEnable()
            if (r0 != r3) goto L37
            return r4
        L37:
            int r0 = r8.hashCode()
            switch(r0) {
                case -1482672230: goto L53;
                case -1271119582: goto L5c;
                case 809483594: goto L4a;
                case 1691937916: goto L41;
                default: goto L3e;
            }
        L3e:
            r4 = 8
        L40:
            return r4
        L41:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L64
            goto L3e
        L4a:
            java.lang.String r0 = "others_homepage"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L64
            goto L3e
        L53:
            java.lang.String r0 = "collection_video"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L64
            goto L3e
        L5c:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L3e
        L64:
            com.ss.android.ugc.aweme.DetailFeedManager r0 = com.ss.android.ugc.aweme.DetailFeedManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.DetailFeedService r1 = com.ss.android.ugc.aweme.DetailFeedManager.LIZ()
            android.content.Context r0 = r5.b
            boolean r2 = r1.isTopSearchBarShown(r0, r8)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            com.ss.ugc.aweme.RelatedSearchBarStruct r0 = r6.relatedSearchBar
            if (r0 == 0) goto L3e
            if (r2 != 0) goto L3e
            if (r1 == 0) goto L40
            boolean r0 = r1.isHardAd()
            if (r0 != r3) goto L40
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.bottombar.FeedBottomSearchBarModule.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):int");
    }
}
