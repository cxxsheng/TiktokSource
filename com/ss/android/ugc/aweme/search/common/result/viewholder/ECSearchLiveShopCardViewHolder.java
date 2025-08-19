package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C1B0H;
import X.C2226908hE;
import X.InterfaceC1992507kW;
import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveInnerShopInfo;
import com.ss.android.ugc.aweme.discover.model.LiveInnerWindowInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.TagInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.common.view.ECSearchLiveShopFlagShipRateView;
import com.ss.android.ugc.aweme.search.common.view.ECSearchLiveTalentWindowView;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ECSearchLiveShopCardViewHolder extends RecyclerView.ViewHolder implements ICommonSearchViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12069m = 0;
    public final View a;
    public final ViewGroup b;
    public final SmartImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final ECSearchLiveShopFlagShipRateView f;
    public final SmartImageView g;
    public final ECSearchLiveTalentWindowView h;
    public SearchAggregateCommodity i;
    public ECSearchMobParam j;
    public ECSearchParam k;
    public ItemMobParam l;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    public final String W0() {
        SearchAggregateCommodity searchAggregateCommodity = this.i;
        if (searchAggregateCommodity == null) {
            return "";
        }
        int liveInnerShopCardType = searchAggregateCommodity.getLiveInnerShopCardType();
        if (liveInnerShopCardType != 1 && liveInnerShopCardType != 2) {
            if (liveInnerShopCardType != 3) {
                return "";
            }
            return "window_card";
        }
        return "shop_card";
    }

    public final Map<String, Object> i2() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c604572.d56113", pageFinderVia);
    }

    public final String j2() {
        LiveInnerShopInfo liveInnerShopInfo;
        SearchAggregateCommodity searchAggregateCommodity;
        LiveInnerWindowInfo liveInnerWindowInfo;
        SearchAggregateCommodity searchAggregateCommodity2 = this.i;
        if (searchAggregateCommodity2 == null) {
            return null;
        }
        int liveInnerShopCardType = searchAggregateCommodity2.getLiveInnerShopCardType();
        if (liveInnerShopCardType != 1 && liveInnerShopCardType != 2) {
            if (liveInnerShopCardType != 3 || (searchAggregateCommodity = this.i) == null || (liveInnerWindowInfo = searchAggregateCommodity.getLiveInnerWindowInfo()) == null) {
                return null;
            }
            return liveInnerWindowInfo.getAuthorId();
        }
        SearchAggregateCommodity searchAggregateCommodity3 = this.i;
        if (searchAggregateCommodity3 == null || (liveInnerShopInfo = searchAggregateCommodity3.getLiveInnerShopInfo()) == null) {
            return null;
        }
        return liveInnerShopInfo.getShopId();
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        LogPbBean logPbBean;
        String str;
        String str2;
        String string;
        String str3;
        Integer numValueOf;
        Set<Map.Entry<String, Object>> setEntrySet;
        Set<Map.Entry<String, Object>> setEntrySet2;
        ShowStoreEntranceMobEvent showStoreEntranceMobEvent = new ShowStoreEntranceMobEvent();
        showStoreEntranceMobEvent.LJJJJI("live_search_result_shop_card");
        showStoreEntranceMobEvent.LJJJJJL(W0());
        showStoreEntranceMobEvent.LJJIFFI(j2());
        showStoreEntranceMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", InterfaceC1992507kW.LIZ);
        Map<String, Object> mapI2 = i2();
        if (mapI2 != null && (setEntrySet2 = mapI2.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                showStoreEntranceMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        showStoreEntranceMobEvent.post();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(this.l);
        Gson gson = new Gson();
        ECSearchMobParam eCSearchMobParam = this.j;
        String str4 = null;
        if (eCSearchMobParam != null) {
            logPbBean = eCSearchMobParam.LJFF;
        } else {
            logPbBean = null;
        }
        searchResultShowMobEvent.LJJLIIIJL(GsonProtectorUtils.toJson(gson, logPbBean));
        ECSearchMobParam eCSearchMobParam2 = this.j;
        if (eCSearchMobParam2 != null) {
            str = eCSearchMobParam2.LJ;
        } else {
            str = null;
        }
        searchResultShowMobEvent.LJJLIIIJ(str);
        ECSearchMobParam eCSearchMobParam3 = this.j;
        if (eCSearchMobParam3 != null) {
            str2 = eCSearchMobParam3.LIZLLL;
        } else {
            str2 = null;
        }
        searchResultShowMobEvent.LJJLL(str2);
        SearchAggregateCommodity searchAggregateCommodity = this.i;
        if (searchAggregateCommodity != null) {
            string = Long.valueOf(searchAggregateCommodity.getDocId()).toString();
        } else {
            string = null;
        }
        searchResultShowMobEvent.LJLI(string);
        ECSearchMobParam eCSearchMobParam4 = this.j;
        if (eCSearchMobParam4 != null) {
            str3 = eCSearchMobParam4.LIZ;
        } else {
            str3 = null;
        }
        searchResultShowMobEvent.LJJZ(str3);
        ECSearchMobParam eCSearchMobParam5 = this.j;
        if (eCSearchMobParam5 != null) {
            numValueOf = Integer.valueOf(eCSearchMobParam5.LJII);
        } else {
            numValueOf = null;
        }
        searchResultShowMobEvent.LJJLIIJ(numValueOf);
        searchResultShowMobEvent.LJZ(W0());
        searchResultShowMobEvent.LJLZ("ec_result");
        ECSearchMobParam eCSearchMobParam6 = this.j;
        if (eCSearchMobParam6 != null) {
            str4 = eCSearchMobParam6.LIZJ;
        }
        searchResultShowMobEvent.LJJIJIIJI(str4);
        Map<String, Object> mapI22 = i2();
        if (mapI22 != null && (setEntrySet = mapI22.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                searchResultShowMobEvent.LIZLLL((String) entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        searchResultShowMobEvent.post();
    }

    public final void k2(String str) {
        String authorId;
        LogPbBean logPbBean;
        String str2;
        String str3;
        String string;
        String str4;
        Integer numValueOf;
        Set<Map.Entry<String, Object>> setEntrySet;
        Set<Map.Entry<String, Object>> setEntrySet2;
        String str5;
        String string2;
        String str6;
        if (str != null && str.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            String str7 = null;
            try {
                ECSearchMobParam eCSearchMobParam = this.j;
                String str8 = "";
                if (eCSearchMobParam == null || (str5 = eCSearchMobParam.LIZLLL) == null) {
                    str5 = "";
                }
                jSONObject.putOpt("search_id", str5);
                SearchAggregateCommodity searchAggregateCommodity = this.i;
                if (searchAggregateCommodity != null) {
                    string2 = Long.valueOf(searchAggregateCommodity.getDocId()).toString();
                } else {
                    string2 = null;
                }
                jSONObject.putOpt("search_result_id", string2);
                ECSearchMobParam eCSearchMobParam2 = this.j;
                if (eCSearchMobParam2 != null && (str6 = eCSearchMobParam2.LIZJ) != null) {
                    str8 = str6;
                }
                jSONObject.putOpt("previous_page", str8);
                jSONObject.putOpt("search_jump", ProfileManager.VERSION);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.vie.ecs66", "geseap", "java/lang/Exception", ProfileManager.VERSION);
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.itemView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("search_params", jSONObject);
            ECSearchParam eCSearchParam = this.k;
            if (eCSearchParam != null) {
                authorId = eCSearchParam.getAuthorId();
            } else {
                authorId = null;
            }
            bcmParams.put("author_id", authorId);
            SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
            if (searchBcmServiceLIZJ != null) {
                searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
            }
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c604572.d56113", pageFinderVia, bcmParams);
            ClickStoreEntranceMobEvent clickStoreEntranceMobEvent = new ClickStoreEntranceMobEvent();
            clickStoreEntranceMobEvent.LJJJJI("live_search_result_shop_card");
            clickStoreEntranceMobEvent.LJJJJJL(W0());
            clickStoreEntranceMobEvent.LJJIFFI(j2());
            clickStoreEntranceMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", InterfaceC1992507kW.LIZ);
            Map<String, Object> mapI2 = i2();
            if (mapI2 != null && (setEntrySet2 = mapI2.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    clickStoreEntranceMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            clickStoreEntranceMobEvent.post();
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(this.l);
            Gson gson = new Gson();
            ECSearchMobParam eCSearchMobParam3 = this.j;
            if (eCSearchMobParam3 != null) {
                logPbBean = eCSearchMobParam3.LJFF;
            } else {
                logPbBean = null;
            }
            searchResultClickMobEvent.LJJLIIIJL(GsonProtectorUtils.toJson(gson, logPbBean));
            ECSearchMobParam eCSearchMobParam4 = this.j;
            if (eCSearchMobParam4 != null) {
                str2 = eCSearchMobParam4.LJ;
            } else {
                str2 = null;
            }
            searchResultClickMobEvent.LJJLIIIJ(str2);
            ECSearchMobParam eCSearchMobParam5 = this.j;
            if (eCSearchMobParam5 != null) {
                str3 = eCSearchMobParam5.LIZLLL;
            } else {
                str3 = null;
            }
            searchResultClickMobEvent.LJJLL(str3);
            SearchAggregateCommodity searchAggregateCommodity2 = this.i;
            if (searchAggregateCommodity2 != null) {
                string = Long.valueOf(searchAggregateCommodity2.getDocId()).toString();
            } else {
                string = null;
            }
            searchResultClickMobEvent.LJLI(string);
            ECSearchMobParam eCSearchMobParam6 = this.j;
            if (eCSearchMobParam6 != null) {
                str4 = eCSearchMobParam6.LIZ;
            } else {
                str4 = null;
            }
            searchResultClickMobEvent.LJJZ(str4);
            ECSearchMobParam eCSearchMobParam7 = this.j;
            if (eCSearchMobParam7 != null) {
                numValueOf = Integer.valueOf(eCSearchMobParam7.LJII);
            } else {
                numValueOf = null;
            }
            searchResultClickMobEvent.LJJLIIJ(numValueOf);
            searchResultClickMobEvent.LJLLI("0");
            searchResultClickMobEvent.LJZ(W0());
            searchResultClickMobEvent.LJLZ("ec_result");
            ECSearchMobParam eCSearchMobParam8 = this.j;
            if (eCSearchMobParam8 != null) {
                str7 = eCSearchMobParam8.LIZJ;
            }
            searchResultClickMobEvent.LJJIJIIJI(str7);
            Map<String, Object> mapI22 = i2();
            if (mapI22 != null && (setEntrySet = mapI22.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    searchResultClickMobEvent.LIZLLL((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
            searchResultClickMobEvent.post();
            Context context = this.itemView.getContext();
            C1B0H c1b0h = new C1B0H(str);
            c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
            SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
        }
    }

    public final void h2(String str, SmartImageView smartImageView) {
        if (smartImageView != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str, CollectionsKt__CollectionsJVMKt.listOf(str)));
            lightenImageRequestBuilderLoad.callerId("ECSearchLiveShopCardViewHolder");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchLiveShopCardViewHolder(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = view;
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_1_res_0x7f0a65e7);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ir_res_0x7f0aacc7);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hrq);
        this.f = (ECSearchLiveShopFlagShipRateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i9s);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0m);
        this.h = (ECSearchLiveTalentWindowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z03);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String enterFromSecond;
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        this.j = param;
        this.k = eCSearchParam;
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJIIIZ(param.LIZJ);
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LJJJJJ = param.LJIILIIL;
        String str = param.LJIIL;
        if (str == null) {
            str = "";
        }
        itemMobParam.LJJJJIZL = str;
        itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 171);
        this.l = itemMobParam;
        String strW0 = W0();
        Intrinsics.checkNotNullParameter(strW0, "<set-?>");
        itemMobParam.LJJIIZI = strW0;
        ItemMobParam itemMobParam2 = this.l;
        if (itemMobParam2 != null) {
            itemMobParam2.LJJLIIIIJ = "ec_result";
        }
        String commonSearchInfo = null;
        if (itemMobParam2 != null) {
            if (eCSearchParam != null) {
                authorId = eCSearchParam.getAuthorId();
            } else {
                authorId = null;
            }
            itemMobParam2.LJJLIIIJILLIZJL = authorId;
        }
        ItemMobParam itemMobParam3 = this.l;
        if (itemMobParam3 != null) {
            if (eCSearchParam != null) {
                enterFromSecond = eCSearchParam.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            itemMobParam3.LJJLIIIJJI = enterFromSecond;
        }
        ItemMobParam itemMobParam4 = this.l;
        if (itemMobParam4 != null) {
            if (eCSearchParam != null) {
                commonSearchInfo = eCSearchParam.getCommonSearchInfo();
            }
            itemMobParam4.LJJLL = commonSearchInfo;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        boolean z;
        String avatarUrl;
        String avatarUrl2;
        String avatarUrl3;
        TagInfo xzgTag;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.i = commodity;
        int iIntValue = 0;
        if (commodity.getLiveInnerShopCardType() == 2) {
            z = true;
        } else {
            z = false;
        }
        String authorName = null;
        if (z) {
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView = this.f;
            if (eCSearchLiveShopFlagShipRateView != null) {
                eCSearchLiveShopFlagShipRateView.setVisibility(8);
            }
            ECSearchLiveTalentWindowView eCSearchLiveTalentWindowView = this.h;
            if (eCSearchLiveTalentWindowView != null) {
                eCSearchLiveTalentWindowView.setVisibility(8);
            }
            LiveInnerShopInfo liveInnerShopInfo = commodity.getLiveInnerShopInfo();
            SmartImageView smartImageView = this.c;
            if (liveInnerShopInfo != null) {
                avatarUrl3 = liveInnerShopInfo.getAvatarUrl();
            } else {
                avatarUrl3 = null;
            }
            h2(avatarUrl3, smartImageView);
            DuxTextView duxTextView = this.d;
            if (duxTextView != null) {
                if (liveInnerShopInfo != null) {
                    authorName = liveInnerShopInfo.getShopName();
                }
                duxTextView.setText(authorName);
            }
            DuxTextView duxTextView2 = this.e;
            if (duxTextView2 != null) {
                duxTextView2.setText("进店");
            }
            View view = this.a;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS17S0200000_3(this, liveInnerShopInfo, 88));
            }
            if (liveInnerShopInfo != null && (xzgTag = liveInnerShopInfo.getXzgTag()) != null) {
                SmartImageView smartImageView2 = this.g;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
                h2(xzgTag.getIcon(), this.g);
                Integer width = xzgTag.getWidth();
                Integer height = xzgTag.getHeight();
                ALambdaS958S0100000_21 aLambdaS958S0100000_21 = new ALambdaS958S0100000_21(this, 46);
                if (height != null && height.intValue() != 0) {
                    float fIntValue = 14.0f / height.intValue();
                    if (width != null) {
                        iIntValue = width.intValue();
                    }
                    aLambdaS958S0100000_21.invoke(Integer.valueOf(UnitExtKt.getDp2px(fIntValue * iIntValue)), Integer.valueOf(UnitExtKt.getDp2px(14.0f)));
                    return;
                }
                aLambdaS958S0100000_21.invoke(0, 0);
                return;
            }
            SmartImageView smartImageView3 = this.g;
            if (smartImageView3 == null) {
                return;
            }
            smartImageView3.setVisibility(8);
            return;
        }
        if (commodity.getLiveInnerShopCardType() == 1) {
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            SmartImageView smartImageView4 = this.g;
            if (smartImageView4 != null) {
                smartImageView4.setVisibility(8);
            }
            ECSearchLiveTalentWindowView eCSearchLiveTalentWindowView2 = this.h;
            if (eCSearchLiveTalentWindowView2 != null) {
                eCSearchLiveTalentWindowView2.setVisibility(8);
            }
            LiveInnerShopInfo liveInnerShopInfo2 = commodity.getLiveInnerShopInfo();
            SmartImageView smartImageView5 = this.c;
            if (liveInnerShopInfo2 != null) {
                avatarUrl2 = liveInnerShopInfo2.getAvatarUrl();
            } else {
                avatarUrl2 = null;
            }
            h2(avatarUrl2, smartImageView5);
            DuxTextView duxTextView3 = this.d;
            if (duxTextView3 != null) {
                if (liveInnerShopInfo2 != null) {
                    authorName = liveInnerShopInfo2.getShopName();
                }
                duxTextView3.setText(authorName);
            }
            DuxTextView duxTextView4 = this.e;
            if (duxTextView4 != null) {
                duxTextView4.setText("进店");
            }
            View view2 = this.a;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0200000_3(this, liveInnerShopInfo2, 87));
            }
            if (liveInnerShopInfo2 == null) {
                ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView2 = this.f;
                if (eCSearchLiveShopFlagShipRateView2 == null) {
                    return;
                }
                eCSearchLiveShopFlagShipRateView2.setVisibility(8);
                return;
            }
            ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView3 = this.f;
            if (eCSearchLiveShopFlagShipRateView3 != null) {
                eCSearchLiveShopFlagShipRateView3.setVisibility(0);
            }
            ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView4 = this.f;
            if (eCSearchLiveShopFlagShipRateView4 == null) {
                return;
            }
            eCSearchLiveShopFlagShipRateView4.E1(liveInnerShopInfo2);
            return;
        }
        if (commodity.getLiveInnerShopCardType() == 3) {
            ViewGroup viewGroup3 = this.b;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            SmartImageView smartImageView6 = this.g;
            if (smartImageView6 != null) {
                smartImageView6.setVisibility(8);
            }
            ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView5 = this.f;
            if (eCSearchLiveShopFlagShipRateView5 != null) {
                eCSearchLiveShopFlagShipRateView5.setVisibility(8);
            }
            LiveInnerWindowInfo liveInnerWindowInfo = commodity.getLiveInnerWindowInfo();
            SmartImageView smartImageView7 = this.c;
            if (liveInnerWindowInfo != null) {
                avatarUrl = liveInnerWindowInfo.getAvatarUrl();
            } else {
                avatarUrl = null;
            }
            h2(avatarUrl, smartImageView7);
            DuxTextView duxTextView5 = this.d;
            if (duxTextView5 != null) {
                if (liveInnerWindowInfo != null) {
                    authorName = liveInnerWindowInfo.getAuthorName();
                }
                duxTextView5.setText(authorName);
            }
            DuxTextView duxTextView6 = this.e;
            if (duxTextView6 != null) {
                duxTextView6.setText("逛橱窗");
            }
            View view3 = this.a;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS17S0200000_3(this, liveInnerWindowInfo, 89));
            }
            if (liveInnerWindowInfo == null) {
                ECSearchLiveTalentWindowView eCSearchLiveTalentWindowView3 = this.h;
                if (eCSearchLiveTalentWindowView3 == null) {
                    return;
                }
                eCSearchLiveTalentWindowView3.setVisibility(8);
                return;
            }
            ECSearchLiveTalentWindowView eCSearchLiveTalentWindowView4 = this.h;
            if (eCSearchLiveTalentWindowView4 != null) {
                eCSearchLiveTalentWindowView4.setVisibility(0);
            }
            ECSearchLiveTalentWindowView eCSearchLiveTalentWindowView5 = this.h;
            if (eCSearchLiveTalentWindowView5 == null) {
                return;
            }
            eCSearchLiveTalentWindowView5.D1(liveInnerWindowInfo);
            return;
        }
        ViewGroup viewGroup4 = this.b;
        if (viewGroup4 == null) {
            return;
        }
        viewGroup4.setVisibility(8);
    }
}
