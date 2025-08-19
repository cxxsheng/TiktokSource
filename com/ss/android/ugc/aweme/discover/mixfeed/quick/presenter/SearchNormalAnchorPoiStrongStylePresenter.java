package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.AbstractC871810Y1w;
import X.C871780Y1t;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchNormalAnchorPoiStrongStylePresenter extends AbstractC871810Y1w {
    public SmartImageView c;
    public FrameLayout d;
    public ConstraintLayout e;
    public final Lazy f;

    @Override // X.AbstractC871810Y1w
    public final void V() {
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.amn);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k7k);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ame);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d7  */
    @Override // X.AbstractC871810Y1w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T() {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchNormalAnchorPoiStrongStylePresenter.T():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNormalAnchorPoiStrongStylePresenter(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 376));
    }

    @Override // X.AbstractC871810Y1w
    public final void U(Context context) throws JSONException {
        Aweme aweme;
        NormalAnchorInfo normalAnchorInfo;
        String str;
        String poiId;
        String uid;
        String str2;
        SearchAnchorStruct searchAnchorStruct;
        SearchAnchorInfo anchorInfo;
        String strInvoke;
        String str3;
        String str4;
        SearchAnchorStruct searchAnchorStruct2;
        SearchAnchorInfo anchorInfo2;
        Function1<? super Aweme, String> function1;
        String str5 = "general_search";
        String str6 = "";
        Intrinsics.checkNotNullParameter(context, "context");
        C871780Y1t c871780Y1t = this.b;
        if (c871780Y1t != null && (aweme = c871780Y1t.a) != null) {
            String strRelease = null;
            ItemMobParam itemMobParam = c871780Y1t.b;
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null) {
                if (itemMobParam != null) {
                    itemMobParam.LJIL = new ALambdaS893S0100000_9(aweme, 138);
                }
                JSONObject jSONObject = new JSONObject();
                if (itemMobParam != null) {
                    try {
                        str = itemMobParam.LJIIL;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.q.pre.sea330", "con6poiseap", "org/json/JSONException", ProfileManager.VERSION);
                    }
                } else {
                    str = null;
                }
                jSONObject.put("search_id", str);
                if (itemMobParam == null || (function1 = itemMobParam.LJIL) == null || (strInvoke = function1.invoke(aweme)) == null) {
                    strInvoke = "";
                }
                jSONObject.put("search_result_id", strInvoke);
                jSONObject.put("enter_method", "click_search_anchor");
                if (itemMobParam == null || (str3 = itemMobParam.LJII) == null) {
                    str3 = "general_search";
                }
                jSONObject.put("enter_from", str3);
                if (itemMobParam != null) {
                    str4 = itemMobParam.LJFF;
                } else {
                    str4 = null;
                }
                jSONObject.put("search_keyword", str4);
                jSONObject.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
                jSONObject.put("is_fullscreen", "0");
                SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
                int i = 0;
                if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null && anchorInfo2.getHasDeliveryProduct()) {
                    i = 1;
                }
                jSONObject.put("has_delivery", i);
                NormalAnchorInfo.Extra extra = normalAnchorInfo.getExtra();
                if (extra != null) {
                    poiId = extra.getPoiId();
                } else {
                    poiId = null;
                }
                SearchExtraStruct searchExtraStruct3 = aweme.getSearchExtraStruct();
                if (searchExtraStruct3 != null && (searchAnchorStruct = searchExtraStruct3.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null) {
                    strRelease = anchorInfo.getPoiUrl();
                }
                if (TextUtils.isEmpty(strRelease)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("//poi/detail/");
                    sb.append(poiId);
                    strRelease = StringBuilderCache.release(sb);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getView().getContext(), strRelease);
                smartRouteBuildRoute.withParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (itemMobParam != null && (str2 = itemMobParam.LJII) != null) {
                    str5 = str2;
                }
                smartRouteBuildRoute.withParam("enter_from", str5);
                smartRouteBuildRoute.withParam("enter_method", "click_label");
                User author = aweme.getAuthor();
                if (author != null && (uid = author.getUid()) != null) {
                    str6 = uid;
                }
                smartRouteBuildRoute.withParam("author_id", str6);
                smartRouteBuildRoute.withParam("group_id", aweme.getAid());
                smartRouteBuildRoute.withParam("item_id", aweme.getAid());
                smartRouteBuildRoute.withParam("id", poiId);
                smartRouteBuildRoute.withParam("track_enter_detail", 1);
                smartRouteBuildRoute.open();
            }
        }
    }
}
