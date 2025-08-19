package com.ss.android.ugc.aweme.base.module.anchor.submodule;

import X.AbstractC871750Y1q;
import X.C0Y1T;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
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
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class AnchorNormalSubPoiModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorNormalSubPoiModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_NORMAL_SUB_MODULE;
    }

    public AnchorNormalSubPoiModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC871750Y1q() { // from class: X.0YAn
            public SmartImageView k;
            public FrameLayout l;

            /* renamed from: m, reason: collision with root package name */
            public ConstraintLayout f2554m;

            @Override // X.AbstractC871750Y1q
            public final void e0() {
                this.f2554m = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.amn);
                this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k7k);
                this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ame);
            }

            /* JADX WARN: Removed duplicated region for block: B:116:0x026b  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0286  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x02a1  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x02d8  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x02e2  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x039c  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x03b7  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x03ba  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x03c1  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x03c4  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x03c7  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x03ca  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x03d9  */
            @Override // X.AbstractC871750Y1q
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void c0() {
                /*
                    Method dump skipped, instructions count: 1161
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C874060YAn.c0():void");
            }

            @Override // X.AbstractC871750Y1q
            public final void d0(Context context) throws JSONException {
                Aweme aweme;
                NormalAnchorInfo normalAnchorInfo;
                String str;
                String poiId;
                String strRelease;
                String uid;
                String str2;
                SearchAnchorStruct searchAnchorStruct;
                SearchAnchorInfo anchorInfo;
                String strInvoke;
                String str3;
                String str4;
                int i;
                SearchAnchorStruct searchAnchorStruct2;
                SearchAnchorInfo anchorInfo2;
                Function1<? super Aweme, String> function1;
                String str5 = "general_search";
                String str6 = "";
                Intrinsics.checkNotNullParameter(context, "context");
                C871780Y1t c871780Y1t = this.i;
                if (c871780Y1t != null && (aweme = c871780Y1t.a) != null) {
                    ItemMobParam itemMobParam = c871780Y1t.b;
                    SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
                    if (searchExtraStruct != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null) {
                        if (itemMobParam != null) {
                            itemMobParam.LJIL = new ALambdaS893S0100000_9(aweme, 101);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (itemMobParam != null) {
                            try {
                                str = itemMobParam.LJIIL;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.an.sub4.anc116", "con6poiseap", "org/json/JSONException", ProfileManager.VERSION);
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
                        if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null && anchorInfo2.getHasDeliveryProduct()) {
                            i = 1;
                        } else {
                            i = 0;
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
                        } else {
                            strRelease = null;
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
                        NormalAnchorInfo.Extra extra2 = normalAnchorInfo.getExtra();
                        if (extra2 != null && Intrinsics.areEqual(extra2.getHasDeliveryProduct(), Boolean.TRUE)) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("top_tab_module_id", 115);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            smartRouteBuildRoute.withParam("forward_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                        smartRouteBuildRoute.open();
                    }
                }
            }
        };
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.NORMAL_SUB_POI_ANCHOR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || normalAnchorInfo.getUiStrongInfo() == null || C0Y1T.LJ(aweme, null)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d3190;
        } else {
            i = R.layout.__res_0x7f0d318f;
        }
        return LJIIZILJ(context, viewGroup, i);
    }
}
