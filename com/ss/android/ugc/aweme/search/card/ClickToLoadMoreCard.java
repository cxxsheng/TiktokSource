package com.ss.android.ugc.aweme.search.card;

import X.C0ZHL;
import X.C1IUN;
import X.C777802u5;
import X.C860140Xhx;
import X.C897930Z4i;
import Y.ACListenerS58S0100000_21;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.LoadMoreIconClickEvent;
import com.ss.android.ugc.aweme.search.mob.LoadMoreIconShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ClickToLoadMoreCard extends AbstractCachalotCard<C777802u5> {
    public final ViewGroup e;
    public final Lazy f;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public void LJJLIIIJJIZ(boolean z) {
        BaseSearchMobEvent loadMoreIconClickEvent;
        String enterSearchFrom;
        String searchEnterFromSecond;
        String searchSource;
        String searchId;
        String keyword;
        SearchEnterParam searchEnterParam;
        if (z) {
            loadMoreIconClickEvent = new LoadMoreIconShowEvent();
        } else {
            loadMoreIconClickEvent = new LoadMoreIconClickEvent();
        }
        Object objLIZLLL = getContext().LIZLLL(C0ZHL.class);
        Intrinsics.checkNotNull(objLIZLLL);
        C0ZHL c0zhl = (C0ZHL) objLIZLLL;
        SearchData searchDataLJII = C897930Z4i.LJII(c0zhl);
        SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhl);
        String lastGroupId = null;
        if (searchResultParamLJIIIZ != null && (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        loadMoreIconClickEvent.LJJIJIIJI(enterSearchFrom);
        SearchResultParam searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhl);
        if (searchResultParamLJIIIZ2 != null) {
            searchEnterFromSecond = searchResultParamLJIIIZ2.getSearchEnterFromSecond();
        } else {
            searchEnterFromSecond = null;
        }
        loadMoreIconClickEvent.LJJJLL(searchEnterFromSecond);
        if (searchDataLJII != null) {
            searchSource = searchDataLJII.getSearchSource();
        } else {
            searchSource = null;
        }
        loadMoreIconClickEvent.LJJJLZIJ(searchSource);
        if (searchDataLJII != null) {
            searchId = searchDataLJII.getSearchId();
        } else {
            searchId = null;
        }
        loadMoreIconClickEvent.LJJLL(searchId);
        if (searchDataLJII != null) {
            keyword = searchDataLJII.getKeyword();
        } else {
            keyword = null;
        }
        loadMoreIconClickEvent.LJJZ(keyword);
        if (searchDataLJII != null) {
            lastGroupId = searchDataLJII.getLastGroupId();
        }
        loadMoreIconClickEvent.LJJI("last_group_id", lastGroupId);
        loadMoreIconClickEvent.LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        loadMoreIconClickEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickToLoadMoreCard(ViewGroup parent, CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = parent;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS526S0200000_1(context, this, 47));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        String strLIZ;
        C777802u5 c777802u5 = (C777802u5) obj;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pwj);
        if (c777802u5 != null) {
            strLIZ = c777802u5.LIZ();
        } else {
            strLIZ = null;
        }
        textView.setText(strLIZ);
        textView.setTypeface(Typeface.DEFAULT_BOLD, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS58S0100000_21(this, 70));
        LJJLIIIJJIZ(true);
        if (!C860140Xhx.LIZ()) {
            getView().setBackgroundResource(R.drawable.__res_0x7f08104c);
        }
    }
}
