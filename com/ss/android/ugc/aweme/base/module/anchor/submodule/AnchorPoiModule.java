package com.ss.android.ugc.aweme.base.module.anchor.submodule;

import X.C0Y1T;
import X.C850710XIs;
import X.C864710XpK;
import X.C864730XpM;
import X.C864930Xpg;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AnchorPoiModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorPoiModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_SUB_MODULE;
    }

    public AnchorPoiModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C864930Xpg();
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.POI_ANCHOR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || FollowFeedTagLayout2.LJII(aweme, ((SearchCardParams) qModel).getEventType()) || C0Y1T.LJFF(aweme)) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[PHI: r1
      0x0043: PHI (r1v1 boolean) = (r1v0 boolean), (r1v4 boolean) binds: [B:19:0x0040, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.util.Map r6) {
        /*
            r4 = this;
            java.lang.String r0 = "dirtyFields"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r6.get(r5)
            if (r0 != 0) goto L11
            return
        L11:
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r5.getStatus()
            if (r0 == 0) goto L3e
            java.lang.Object r3 = r6.get(r0)
            java.util.Set r3 = (java.util.Set) r3
            r2 = 1
            if (r3 == 0) goto L3e
            java.lang.String r0 = "anchor_info"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L3f
            r1 = 1
        L29:
            java.lang.String r0 = "with_fusion_goods"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L43
        L31:
            if (r1 != 0) goto L35
            if (r2 == 0) goto L3e
        L35:
            com.ss.android.ugc.aweme.base.SearchCardParams r1 = r4.b
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r4.getUiManager()
            X.C0Y5K.LIZIZ(r0, r4, r1)
        L3e:
            return
        L3f:
            r1 = 0
            if (r3 == 0) goto L43
            goto L29
        L43:
            r2 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.anchor.submodule.AnchorPoiModule.LJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30dc);
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            viewLJIIZILJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewLJIIZILJ.getContext(), R.color.__res_0x7f06001d));
            if (viewLJIIZILJ instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) viewLJIIZILJ;
                int childCount = viewGroup2.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
                        C864730XpM.LJII(C864710XpK.LJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        C864730XpM.LJIIIIZZ(C864710XpK.LJIIL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
        } else {
            ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int iLIZIZ = (int) C850710XIs.LIZIZ(16);
                marginLayoutParams.leftMargin = iLIZIZ;
                marginLayoutParams.rightMargin = iLIZIZ;
            }
        }
        return viewLJIIZILJ;
    }
}
