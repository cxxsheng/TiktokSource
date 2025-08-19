package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability;

import X.AbstractC2204171B8i;
import X.C1230250i0i;
import X.C1231890i3M;
import X.C1BBR;
import X.C2204461B9l;
import X.C2205101BBx;
import X.C2205211BCi;
import X.C2205621BDx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.CardShowMobVM;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobClickPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 184));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 183));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 185));

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        String str;
        String str2;
        String aid;
        String str3;
        NextLiveData<Pair<Aweme, List<Word>>> nextLiveData;
        Pair<Aweme, List<Word>> value;
        Aweme first;
        NextLiveData<Boolean> nextLiveData2;
        super.onCardClick();
        C2205101BBx c2205101BBx = (C2205101BBx) this.a.getValue();
        if (c2205101BBx != null && (nextLiveData2 = c2205101BBx.a) != null) {
            nextLiveData2.setValue(Boolean.TRUE);
        }
        HashMap map = new HashMap();
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ()) {
            C2CardSuggestWordsVM c2CardSuggestWordsVM = (C2CardSuggestWordsVM) C1231890i3M.LIZIZ(C2CardSuggestWordsVM.class, getPageContext().getFragment());
            String aid2 = null;
            if (c2CardSuggestWordsVM != null && (nextLiveData = c2CardSuggestWordsVM.c) != null && (value = nextLiveData.getValue()) != null && (first = value.getFirst()) != null) {
                aid = first.getAid();
            } else {
                aid = null;
            }
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                map.put("token_type", "aweme_querys_after_feed");
                map.put("show_type", "detail_page_return");
                if (c2CardSuggestWordsVM == null || (str3 = c2CardSuggestWordsVM.h) == null) {
                    str3 = "";
                }
                map.put("show_query_list", str3);
            }
        }
        MobEventsKt.LJII(C1BBR.LJ(this), (C2204461B9l) getCardContext().LJII(C2204461B9l.class), map);
        CardShowMobVM cardShowMobVM = (CardShowMobVM) this.b.getValue();
        if (cardShowMobVM != null) {
            cardShowMobVM.Yk1();
        }
        if (this.c.getValue() != null) {
            C2CardContext ctx = getCardContext();
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            C2205211BCi c2205211BCi = (C2205211BCi) ctx.LJII(C2205211BCi.class);
            if (c2205211BCi == null) {
                c2205211BCi = new C2205211BCi(0, 0, false, false, false);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("title_line", c2205211BCi.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("title_word", c2205211BCi.LIZ);
            boolean z = c2205211BCi.LIZJ;
            String str4 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("hashtag_involved", str);
            if (!c2205211BCi.LIZLLL) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("at_involved", str2);
            if (!c2205211BCi.LJ) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_processed", str4);
            C1230250i0i.LIZ(eventMapBuilderNewBuilder, ctx);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_title_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title.TitleViewModel", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title.TitleViewModel", "mobTitleClick", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/card/base/C2CardContext;)V", "0");
        }
    }
}
