package com.ss.android.ugc.aweme.bigcard.component;

import X.C1023090cca;
import X.C1675320taZ;
import X.C1676920td9;
import X.C1676970tdE;
import X.C1676990tdG;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import X.InterfaceC1676850td2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.bigcard.component.RecUserBigCardFetchCardComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class RecUserBigCardFetchCardComponent implements InterfaceC1676850td2 {
    public static final HashMap<String, ArrayDeque<Aweme>> LIZIZ = new HashMap<>();
    public final InterfaceC1659530tB6 LIZ;

    @Override // X.InterfaceC1676850td2
    public final void LIZ() {
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1676850td2
    public final boolean LJIJJ(Aweme aweme) {
        return false;
    }

    @Override // X.InterfaceC1676850td2
    public final void onActivityCreated() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onAppEnterBackground() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onAttach() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onCreate() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onDetach() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onPageScrolled() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onPageSelected() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onPause() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onResume() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onStart() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onStop() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onViewCreated() {
    }

    @Override // X.InterfaceC1676850td2
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1676850td2
    public final void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIJJI(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIL(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIILJJIL(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIILLIIL(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIZILJ(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIJ(IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIJI(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
    }

    @Override // X.InterfaceC1676850td2
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1676850td2
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1676850td2
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public RecUserBigCardFetchCardComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1676970tdE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final C1676990tdG c1676990tdG = new C1676990tdG(BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2.getBusinessId(), "follow_card", 1);
        final ALambdaS506S0200000_33 aLambdaS506S0200000_33 = new ALambdaS506S0200000_33(this, event, 9);
        AlienCardTemplateManager.LIZ.LJIIIIZZ(BusinessIdModel.RECOMMEND_USER_BIG_CARD.getBusinessId(), this.LIZ, null, new InterfaceC1676670tck() { // from class: X.0tdC
            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                List<Aweme> awemeList;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(result, "result");
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList)) != null) {
                    C1676980tdF.LIZ(aweme, c1676990tdG);
                    aLambdaS506S0200000_33.invoke(aweme);
                } else {
                    this.getClass();
                    RelationLog.i("RecUserBigCardFetchCardComponent", "fetch card, aweme is invalid!");
                    EnsureManager.ensureNotReachHere("fetch card, aweme is invalid!");
                }
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                RecUserBigCardFetchCardComponent recUserBigCardFetchCardComponent = this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch card failed, state=");
                sb.append(result.LIZ);
                sb.append(", message=");
                sb.append(result.LIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                recUserBigCardFetchCardComponent.getClass();
                RelationLog.i("RecUserBigCardFetchCardComponent", strRelease);
            }
        });
    }

    @Override // X.InterfaceC1676850td2
    public void onPreCreateJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1676920td9.onPreCreateJsBroadCastEvent(this, str, jSONObject);
    }
}
