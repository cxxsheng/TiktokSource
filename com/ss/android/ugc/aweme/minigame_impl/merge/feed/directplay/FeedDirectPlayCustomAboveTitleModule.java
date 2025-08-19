package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C818150VwQ;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTCustomContentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCustomAboveTitleModule extends AbsACTCustomContentModule {
    public FeedDirectPlayCardViewModel c;
    public View d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedDirectPlayCustomAboveTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818150VwQ() { // from class: X.0tar
            public boolean a = true;

            @Override // X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                FeedDirectPlayCustomAboveTitleModule feedDirectPlayCustomAboveTitleModule;
                FeedDirectPlayCardViewModel feedDirectPlayCardViewModel;
                QLiveData<Bundle> qLiveData;
                super.observeVM(fragment);
                if (fragment != null && fragment.getActivity() != null && this.a && (feedDirectPlayCardViewModel = (feedDirectPlayCustomAboveTitleModule = this.b).c) != null && (qLiveData = feedDirectPlayCardViewModel.i) != null) {
                    qLiveData.observe(fragment, new AObserverS263S0100000_33(feedDirectPlayCustomAboveTitleModule, 139));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
            @Override // X.C818150VwQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
                /*
                    r4 = this;
                    super.onBindSafe(r5)
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule r1 = r4.b
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel r0 = r1.c
                    if (r0 != 0) goto Lf
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel r0 = X.C1676310tcA.LJIIL()
                    r1.c = r0
                Lf:
                    boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
                    if (r0 == 0) goto L70
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.getAweme()
                    r0 = 0
                    if (r1 == 0) goto L20
                    java.lang.String r0 = r1.getAid()
                L20:
                    X.0tbz r0 = X.C1676310tcA.LJIILL(r0)
                    r3 = 0
                    if (r0 == 0) goto L3c
                    boolean r1 = r0.LIZIZ()
                    r0 = 1
                    if (r1 != r0) goto L3c
                L2e:
                    r2 = 8
                    if (r0 == 0) goto L3e
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule r0 = r4.b
                    android.view.View r0 = r0.d
                    if (r0 == 0) goto L3b
                    r0.setVisibility(r2)
                L3b:
                    return
                L3c:
                    r0 = 0
                    goto L2e
                L3e:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
                    if (r0 == 0) goto L7b
                    com.ss.ugc.aweme.FeedEventCardInfo r0 = r0.feedEventCardInfo
                    if (r0 == 0) goto L7b
                    com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
                    if (r0 == 0) goto L7b
                    java.lang.String r0 = r0.serverData
                    if (r0 == 0) goto L7b
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>(r0)
                    java.lang.String r0 = "game_info"
                    org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)
                    if (r1 == 0) goto L7b
                    java.lang.String r0 = "can_enter_by_click"
                    boolean r0 = r1.optBoolean(r0)
                L63:
                    r4.a = r0
                    if (r0 != 0) goto L71
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule r0 = r4.b
                    android.view.View r0 = r0.d
                    if (r0 == 0) goto L70
                    r0.setVisibility(r2)
                L70:
                    return
                L71:
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule r0 = r4.b
                    android.view.View r0 = r0.d
                    if (r0 == 0) goto L70
                    r0.setVisibility(r3)
                    return
                L7b:
                    r0 = 0
                    goto L63
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1675500tar.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d44a9, viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
