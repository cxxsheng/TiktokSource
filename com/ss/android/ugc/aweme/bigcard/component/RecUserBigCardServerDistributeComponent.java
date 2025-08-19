package com.ss.android.ugc.aweme.bigcard.component;

import O.O;
import X.C1023090cca;
import X.C1023810cdk;
import X.C1233690i6G;
import X.C1675320taZ;
import X.C1676920td9;
import X.C1690660tzJ;
import X.C19336010e3;
import X.C19336510e8;
import X.C19337610eJ;
import X.C19337710eK;
import X.C19377810kn;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676850td2;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bigcard.RecUserBigCardData;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserUserObserver;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class RecUserBigCardServerDistributeComponent implements InterfaceC1676850td2 {
    public final InterfaceC1659530tB6 LIZ;
    public Aweme LIZIZ;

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

    public final String LIZLLL() {
        String eventType = this.LIZ.getFeedParamP().getEventType();
        if (eventType == null) {
            return "";
        }
        return eventType;
    }

    @Override // X.InterfaceC1676850td2
    public final void onDestroy() {
        C19336510e8.LIZ.LIZIZ();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1676850td2
    public final void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final void LJI(String str) {
        RelationLog.i("RecUserBigCardServerDistributeComponent", str);
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIL(C1675320taZ cardInfo) {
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

    public static RecUserBigCardData LJ(Aweme aweme) {
        C19336510e8 c19336510e8 = C19336510e8.LIZ;
        return C19336510e8.LIZIZ.get(C19337710eK.LIZJ(aweme));
    }

    public RecUserBigCardServerDistributeComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        EventBusWrapper.register(this);
        new RecUserUserObserver(feedContext.getFragmentP(), new Function1<String, List<? extends User>>() { // from class: com.ss.android.ugc.aweme.bigcard.component.RecUserBigCardServerDistributeComponent$recUserObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends User> invoke(String str) {
                List<Aweme> listLIZJ = this.this$0.LIZJ(str);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    User author = ((Aweme) it.next()).getAuthor();
                    if (author != null) {
                        arrayList.add(author);
                    }
                }
                return arrayList;
            }
        }, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.bigcard.component.RecUserBigCardServerDistributeComponent$recUserObserver$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String uid = str;
                Intrinsics.checkNotNullParameter(uid, "uid");
                RecUserBigCardServerDistributeComponent recUserBigCardServerDistributeComponent = this.this$0;
                List<Aweme> listLIZJ = recUserBigCardServerDistributeComponent.LIZJ(uid);
                RecUserBigCardServerDistributeComponent recUserBigCardServerDistributeComponent2 = this.this$0;
                if (!listLIZJ.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recUserObserver.removeItem: 未 bind 的所有推人 aweme 中有相同 user 的，个数为：");
                    sb.append(listLIZJ.size());
                    recUserBigCardServerDistributeComponent2.LJI(StringBuilderCache.release(sb));
                }
                recUserBigCardServerDistributeComponent.LJIIIIZZ(listLIZJ);
                return Unit.INSTANCE;
            }
        }, AFLambdaS356S0000000_4.get$arr$(185), AFLambdaS336S0000000_38.get$arr$(49), true, false, false, false, false, 960).LIZ();
    }

    public final JsonObject LJII(String str) {
        if (TextUtils.isEmpty(str) || str == null) {
            return null;
        }
        try {
            Gson gson = GsonProvider.CC.get().getGson();
            Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
            Object objFromJson = gson.fromJson(str, JsonObject.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (JsonObject) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.com3.rec124", "parseLoadMoreParams", "java/lang/Exception", ProfileManager.VERSION);
            LJI(O.C("parseLoadMoreParams error ", e.getMessage()));
            return null;
        }
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIIJJI(C1675320taZ cardInfo) throws Throwable {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme == null) {
            return;
        }
        LJI("onCardInsert");
        RecUserBigCardData recUserBigCardDataLJ = LJ(aweme);
        if (recUserBigCardDataLJ != null) {
            recUserBigCardDataLJ.LIZ(recUserBigCardDataLJ.e);
            RecUserBigCardData.LJFF(CollectionsKt___CollectionsKt.toList(recUserBigCardDataLJ.c));
        }
    }

    @Override // X.InterfaceC1676850td2
    public final void LJIILJJIL(C1675320taZ cardInfo) {
        Boolean boolValueOf;
        String str;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardControl: 卡片被管控，isFromFeed=");
        Aweme aweme = cardInfo.LIZIZ;
        String aid = null;
        if (aweme != null && (str = aweme.alienCardSource) != null) {
            boolValueOf = Boolean.valueOf(Intrinsics.areEqual(str, "feed"));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", aid=");
        Aweme aweme2 = cardInfo.LIZIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb.append(aid);
        LJI(StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserBigCardDeleteEvent(C1233690i6G event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZ) && Intrinsics.areEqual(event.LIZ, this.LIZ.getFeedParamP().getEventType()) && this.LIZIZ != null) {
            IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.feedDataContext();
            Aweme aweme = this.LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            iFeedDataContextFeedDataContext.LJIIJ(aid, "rec-card");
        }
    }

    public final void LJIIIIZZ(List<? extends Aweme> list) {
        RecUserUser recUserUserLIZIZ;
        for (Aweme aweme : list) {
            RecUserBigCardData recUserBigCardDataLJ = LJ(aweme);
            if (recUserBigCardDataLJ != null && (recUserUserLIZIZ = recUserBigCardDataLJ.LIZIZ(false)) != null) {
                Aweme awemeM838clone = aweme.m838clone();
                awemeM838clone.setAid(C19337710eK.LIZ(recUserUserLIZIZ.getUid()));
                awemeM838clone.setAuthor(recUserUserLIZIZ);
                EventBusWrapper.post(new C1023810cdk(awemeM838clone, LIZLLL()));
            } else {
                EventBusWrapper.post(new C19377810kn(0, aweme.getAid(), "", LIZLLL(), C19337710eK.LIZJ(aweme)));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserBigCardImpressionEvent(C19337610eJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZJ, this.LIZ.getFeedParamP().getEventType()) || C19336010e3.LIZ()) {
            List<Aweme> listLIZJ = LIZJ(event.LIZIZ);
            if (!listLIZJ.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecUserBigCardImpressionEvent: 未 bind 的所有推人 aweme 中有相同 user 的，个数为：");
                sb.append(listLIZJ.size());
                LJI(StringBuilderCache.release(sb));
            }
            LJIIIIZZ(listLIZJ);
        }
    }

    public final List<Aweme> LIZJ(String str) {
        Aweme aweme;
        List<Aweme> listV3 = this.LIZ.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV3) {
            if (LJFF((Aweme) obj, str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        VerticalViewPager viewPager = this.LIZ.feedViewPagerContext().a.getViewPager();
        if (viewPager != null) {
            for (int childCount = viewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                IFeedViewHolder curViewHolderByPosition = this.LIZ.feedViewPagerContext().a.getCurViewHolderByPosition(childCount);
                if (curViewHolderByPosition != null && (aweme = curViewHolderByPosition.getAweme()) != null && LJFF(aweme, str)) {
                    linkedHashSet.add(C19337710eK.LIZJ(aweme));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!linkedHashSet.contains(C19337710eK.LIZJ((Aweme) next))) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0352 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    @Override // X.InterfaceC1676850td2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.component.RecUserBigCardServerDistributeComponent.LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // X.InterfaceC1676850td2
    public void onPreCreateJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1676920td9.onPreCreateJsBroadCastEvent(this, str, jSONObject);
    }

    public static boolean LJFF(Aweme aweme, String str) {
        String uid;
        User author;
        if (!RelationService.INSTANCE.isRecUserBigCard(aweme) || str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(str, uid)) {
            return false;
        }
        return true;
    }
}
