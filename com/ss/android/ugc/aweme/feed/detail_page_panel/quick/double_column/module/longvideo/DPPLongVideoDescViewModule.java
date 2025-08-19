package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.longvideo;

import X.C098S;
import X.C1225190hsY;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DPPLongVideoDescViewModule extends DetailPagePanelAbsModule {
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPLongVideoDescViewModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225190hsY() { // from class: X.098L
            /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x004b A[PHI: r1
              0x004b: PHI (r1v3 java.lang.String) = (r1v5 java.lang.String), (r1v6 java.lang.String) binds: [B:17:0x0049, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v7 */
            /* JADX WARN: Type inference failed for: r1v8 */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v4 */
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v6 */
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJIL(android.view.View r8, com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    super.LJJJIL(r8, r9)
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
                    X.0cfr r0 = r0.feedItemFragment
                    if (r0 == 0) goto L78
                    androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                    if (r0 == 0) goto L78
                    com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r7.getQuery()
                    r0 = 2131373564(0x7f0a2dfc, float:1.8367223E38)
                    com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
                    android.view.View r5 = r0.LJJIJL()
                    com.ss.android.ugc.aweme.views.MentionTextView r5 = (com.ss.android.ugc.aweme.views.MentionTextView) r5
                    if (r5 == 0) goto L78
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
                    if (r4 == 0) goto L78
                    kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                    r6.<init>()
                    java.lang.String r3 = ""
                    r6.element = r3
                    com.ss.ugc.aweme.LVideoBriefStruct r2 = r4.lvideoBrief
                    if (r2 == 0) goto L48
                    com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r2.episodeInfo
                    if (r0 == 0) goto L48
                    java.lang.String r1 = r0.title
                    if (r1 != 0) goto L4b
                L48:
                    r1 = r3
                    if (r2 == 0) goto L54
                L4b:
                    com.ss.ugc.aweme.AlbumInfoStruct r0 = r2.albumInfo
                    if (r0 == 0) goto L54
                    java.lang.String r0 = r0.subTitle
                    if (r0 == 0) goto L54
                    r3 = r0
                L54:
                    int r0 = r1.length()
                    r2 = 0
                    if (r0 <= 0) goto L79
                    r6.element = r1
                L5d:
                    T r0 = r6.element
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L82
                    java.util.List r0 = r4.getTextExtra()
                    if (r0 == 0) goto L73
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L82
                L73:
                    r0 = 8
                    r5.setVisibility(r0)
                L78:
                    return
                L79:
                    int r0 = r3.length()
                    if (r0 <= 0) goto L5d
                    r6.element = r3
                    goto L5d
                L82:
                    X.09Ah r0 = X.C2369521HiV.LIZJ
                    int r0 = r0.LIZJ()
                    r5.setTextColor(r0)
                    r5.setVisibility(r2)
                    r0 = 0
                    kotlin.jvm.internal.ALambdaS127S0400000_4 r3 = new kotlin.jvm.internal.ALambdaS127S0400000_4
                    r8 = 1
                    r3.<init>(r4, r5, r6, r7, r8)
                    com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r0, r2, r2, r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C098L.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    public DPPLongVideoDescViewModule() {
        super(R.id.gf_);
        this.b = R.id.gf_;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C098S.LIZ(Boolean.valueOf(params.f9845m))) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d085b);
            return viewStub;
        }
        return new View(context);
    }
}
