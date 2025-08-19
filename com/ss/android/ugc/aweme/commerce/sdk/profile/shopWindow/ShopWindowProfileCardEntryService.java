package com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow;

import X.AbstractC1028130cki;
import X.C047S;
import X.C0O4A;
import X.C0XZE;
import X.C1008460cEz;
import X.C1027390cjW;
import X.C1030330coG;
import X.C1333960khz;
import X.C1877320yqN;
import X.C19408410pj;
import X.C1G0Y;
import X.C20709615u7;
import X.C2326591FvS;
import X.C2329411G0a;
import X.C2329441G0d;
import X.C964990b6s;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import X.InterfaceC2329451G0e;
import Y.ACallableS224S0000000_31;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.entity.ShopAIData;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ec.window.api.IECWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.profile.ShopUserMessage;
import com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowProfileCardEntryService;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.commerce.service.models.CommerceUser;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EnterpriseTab;
import com.ss.android.ugc.aweme.profile.model.QuickShopInfo;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.UnReadVideoInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ShopWindowProfileCardEntryService implements InterfaceC19407610pb, InterfaceC2329451G0e {
    public IProfileCardEntryView b;
    public C19408410pj c;
    public boolean d;
    public boolean e;
    public Disposable f;
    public boolean g;
    public final Map<IProfileCardEntryView, C1G0Y> a = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(715));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 193));

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public static boolean LJ(C19408410pj c19408410pj) {
        String uid;
        User user;
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        return TextUtils.equals(uid, AccountProxyService.userService().getCurUserId());
    }

    @Override // X.InterfaceC2329451G0e
    public final void LIZ(ShopUserMessage shopUserMessage) {
        boolean z;
        IProfileCardEntryView iProfileCardEntryView = this.b;
        boolean z2 = true;
        if (iProfileCardEntryView != null) {
            if (shopUserMessage.getHasUnread()) {
                z = true;
            } else {
                z = false;
            }
            iProfileCardEntryView.LJIILLIIL(z);
        }
        if (!shopUserMessage.getHasUnread()) {
            z2 = false;
        }
        this.d = z2;
    }

    public final void LJI(C1G0Y c1g0y, final C19408410pj c19408410pj) throws JSONException, UnsupportedEncodingException {
        String title;
        EnterpriseTab enterpriseTab;
        String str = c19408410pj.LIZLLL.gotoUrl;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strDecode = URLDecoder.decode(str, "UTF-8");
        IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
        boolean z = true;
        if (iECStoreService != null && iECStoreService.shouldRefreshShopCache(strDecode)) {
            String str3 = c19408410pj.LIZLLL.gotoUrl;
            if (str3 != null) {
                str2 = str3;
            }
            String strDecode2 = URLDecoder.decode(str2, "UTF-8");
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("follow_count", c19408410pj.LIZJ.getFollowingCount());
            jSONObject.put("sec_shop_id", Uri.parse(strDecode2).getQueryParameter("sec_shop_id"));
            jSONObject.put("ec_shop_ai_scene", "others");
            jSONObject.put("enter_from", c1g0y.LJII);
            Long l = c1g0y.LJJI;
            if (l != null) {
                jSONObject.put("current_page_stay_dur", System.currentTimeMillis() - l.longValue());
            }
            jSONObject.put("flagship_store", c19408410pj.LIZJ.getEnterpriseVerifyReason());
            jSONObject.put("shop_name", c19408410pj.LIZJ.getNickname());
            jSONObject.put("fans_count", c19408410pj.LIZJ.getFansCount());
            if (c19408410pj.LIZJ.getFollowStatus() != 1 && c19408410pj.LIZJ.getFollowStatus() != 2) {
                z = false;
            }
            jSONObject.put("is_follow", z);
            jSONObject.put("like_count", c19408410pj.LIZJ.getTotalFavorited());
            jSONObject.put("has_red_point", c19408410pj.LIZJ.isWithNewGoods());
            jSONObject.put("video_count", c19408410pj.LIZJ.getAwemeCount());
            jSONObject.put("product_count", c1g0y.LIZ);
            jSONObject.put("is_live", c19408410pj.LIZJ.isLive());
            TabSetting tabSetting = c19408410pj.LIZJ.getTabSetting();
            Integer numValueOf = null;
            if (tabSetting != null && (enterpriseTab = tabSetting.getEnterpriseTab()) != null) {
                title = enterpriseTab.getTitle();
            } else {
                title = null;
            }
            jSONObject.put("enterprise_tab", title);
            UnReadVideoInfo unReadVideoInfo = c19408410pj.LIZJ.getUnReadVideoInfo();
            if (unReadVideoInfo != null) {
                numValueOf = Integer.valueOf(unReadVideoInfo.getUnReadCount());
            }
            jSONObject.put("unread_video_count", numValueOf);
            jSONObject.put("pre_product_id", c1g0y.LJIIL);
            jSONObject.put("pre_group_id", c1g0y.LJIILIIL);
            jSONObject.put("pre_room_id", c1g0y.LJIILJJIL);
            jSONObject.put("ip_place", c19408410pj.LIZJ.getIpLocation());
            IPitayaCore.DefaultImpls.runTask$default(PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())), "aweme_store_preload", new PTYTaskData(jSONObject), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowProfileCardEntryService$runAI$1
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(final boolean z2, final PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    JSONObject params;
                    this.this$0.getClass();
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        final ShopAIData shopAIData = new ShopAIData();
                        shopAIData.LJ(Boolean.valueOf(params.optBoolean("do_attribution")));
                        shopAIData.LJIIIIZZ(Boolean.valueOf(params.optBoolean("should_prefetch")));
                        shopAIData.LJIIIZ(Long.valueOf(params.optLong("timestamp")));
                        shopAIData.setValidDur(Integer.valueOf(params.optInt("valid_dur")));
                        shopAIData.LJFF(Integer.valueOf(params.optInt("invalid_sec")));
                        shopAIData.LJII(Integer.valueOf(params.optInt("reinit_valid_dur")));
                        shopAIData.setEnableReinitValid(Boolean.valueOf(params.optBoolean("enable_reinit_valid")));
                        shopAIData.LJI(params.optJSONObject("pty_alg_info"));
                        shopAIData.LIZLLL(Integer.valueOf(params.optInt("code")));
                        if (Intrinsics.areEqual(shopAIData.LIZIZ(), Boolean.TRUE)) {
                            ShopWindowProfileCardEntryService shopWindowProfileCardEntryService = this.this$0;
                            final JSONObject input = jSONObject;
                            shopWindowProfileCardEntryService.getClass();
                            Intrinsics.checkNotNullParameter(input, "input");
                            new C0O4A() { // from class: X.0cvF
                                @Override // X.C0O4A
                                public final void LJ() throws JSONException {
                                    String str4;
                                    String string;
                                    Integer numLIZ;
                                    JSONObject jSONObjectLIZJ;
                                    Iterator<String> itKeys;
                                    Object obj;
                                    ShopAIData shopAIData2;
                                    Integer numLIZ2;
                                    LIZIZ("business", "aweme_store_preload");
                                    if (z2) {
                                        str4 = ProfileManager.VERSION;
                                    } else {
                                        str4 = "0";
                                    }
                                    LIZIZ("success", str4);
                                    if (pTYError != null || (shopAIData2 = shopAIData) == null || (numLIZ2 = shopAIData2.LIZ()) == null || numLIZ2.intValue() != 0) {
                                        PTYError pTYError2 = pTYError;
                                        if (pTYError2 == null || (string = pTYError2.getSummary()) == null) {
                                            ShopAIData shopAIData3 = shopAIData;
                                            if (shopAIData3 != null && (numLIZ = shopAIData3.LIZ()) != null) {
                                                string = numLIZ.toString();
                                            } else {
                                                string = null;
                                            }
                                        }
                                        LIZIZ("error", string);
                                    }
                                    Iterator<String> itKeys2 = input.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                                    JSONObject jSONObject2 = input;
                                    while (itKeys2.hasNext()) {
                                        String next = itKeys2.next();
                                        Intrinsics.checkNotNull(next);
                                        LIZIZ(next, jSONObject2.get(next).toString());
                                    }
                                    ShopAIData shopAIData4 = shopAIData;
                                    if (shopAIData4 != null && (jSONObjectLIZJ = shopAIData4.LIZJ()) != null && (itKeys = jSONObjectLIZJ.keys()) != null) {
                                        ShopAIData shopAIData5 = shopAIData;
                                        while (itKeys.hasNext()) {
                                            String next2 = itKeys.next();
                                            Intrinsics.checkNotNull(next2);
                                            JSONObject jSONObjectLIZJ2 = shopAIData5.LIZJ();
                                            if (jSONObjectLIZJ2 != null) {
                                                obj = jSONObjectLIZJ2.get(next2);
                                            } else {
                                                obj = null;
                                            }
                                            LIZIZ(next2, String.valueOf(obj));
                                        }
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super("ec_pitaya_ai_result");
                                }
                            }.LJI();
                        }
                        if (shopAIData != null) {
                            C19408410pj c19408410pj2 = c19408410pj;
                            IECStoreService iECStoreService2 = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
                            if (iECStoreService2 != null) {
                                iECStoreService2.preFetchShopAPI(c19408410pj2.LIZLLL.gotoUrl, new ShopAPIPreloadConfig(ShopAPIPreloadType.OTHERS_HOMEPAGE_AI_PRELOAD, shopAIData.getShouldPrefetch(), shopAIData.getValidDur(), shopAIData.getInvalidSec(), shopAIData.getReinitValidDur(), shopAIData.getEnableReinitValid()));
                            }
                        }
                    }
                }
            }, 4, null);
        }
    }

    public final void LIZIZ(C1G0Y c1g0y, C19408410pj c19408410pj, FragmentActivity fragmentActivity) {
        User user;
        String quickShopUrl;
        QuickShopInfo quickShopInfo;
        User user2;
        QuickShopInfo quickShopInfo2;
        QuickShopInfo quickShopInfo3;
        LJFF(true, c1g0y, c19408410pj);
        if (LJ(c19408410pj)) {
            String quickShopUrl2 = null;
            if (c19408410pj != null) {
                user = c19408410pj.LIZJ;
            } else {
                user = null;
            }
            if (user != null && (quickShopInfo3 = user.getQuickShopInfo()) != null) {
                quickShopUrl = quickShopInfo3.getQuickShopUrl();
            } else {
                quickShopUrl = null;
            }
            if (!TextUtils.isEmpty(quickShopUrl) && user != null && (quickShopInfo = user.getQuickShopInfo()) != null && quickShopInfo.isWithTextEntry()) {
                if (c19408410pj != null && (user2 = c19408410pj.LIZJ) != null && (quickShopInfo2 = user2.getQuickShopInfo()) != null) {
                    quickShopUrl2 = quickShopInfo2.getQuickShopUrl();
                }
                if (!AdOpenUtilsService.LIZ().openAdOpenUrl(fragmentActivity, quickShopUrl2, true)) {
                    AdOpenUtilsService.LIZ().openAdWebUrl(fragmentActivity, quickShopUrl2, "");
                    return;
                }
                return;
            }
            LIZLLL(c1g0y, c19408410pj, fragmentActivity);
            return;
        }
        Aweme aweme = c1g0y.LJ;
        if (aweme != null && aweme.isAd()) {
            ((IFeedRawAdLogService) this.h.getValue()).LJJLIIIJL(c1g0y.LJ);
        }
        LIZLLL(c1g0y, c19408410pj, fragmentActivity);
    }

    public final void LJII(C1G0Y c1g0y, C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView) {
        User user;
        if (c1g0y == null) {
            return;
        }
        if (LJ(c19408410pj) && !this.g) {
            C20709615u7 c20709615u7 = ((C2329441G0d) this.i.getValue()).a;
            if (c20709615u7 != null) {
                C1008460cEz.LIZIZ().LIZ(c20709615u7.a, new ACallableS224S0000000_31(0), 0);
                return;
            }
            return;
        }
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null && user.isWithNewGoods()) {
            if (iProfileCardEntryView != null) {
                iProfileCardEntryView.LJIILLIIL(true);
            }
            this.d = true;
        } else {
            if (iProfileCardEntryView != null) {
                iProfileCardEntryView.LJIILLIIL(false);
            }
            this.d = false;
        }
    }

    public final void LJFF(boolean z, final C1G0Y c1g0y, final C19408410pj c19408410pj) {
        final String str;
        String str2;
        String str3;
        CardEntry cardEntry;
        String str4;
        Uri uri;
        String queryParameter;
        CardEntry cardEntry2;
        if (c1g0y == null) {
            return;
        }
        if (z) {
            str = "click_store_entrance";
        } else {
            str = "show_store_entrance";
        }
        final JSONObject jSONObjectLJ = null;
        if (c19408410pj != null && (cardEntry2 = c19408410pj.LIZLLL) != null) {
            str2 = cardEntry2.eventParams;
        } else {
            str2 = null;
        }
        final JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(str2);
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null && (str4 = cardEntry.gotoUrl) != null && (uri = Uri.parse(str4)) != null && (queryParameter = uri.getQueryParameter("entrance_info")) != null) {
            jSONObjectLJ = C1027390cjW.LJ(queryParameter);
        }
        AbstractC1028130cki abstractC1028130cki = new AbstractC1028130cki(str) { // from class: X.1G0Z
            @Override // X.AbstractC1028130cki
            public final void LIZIZ() {
                String strOptString;
                String uid;
                String str5;
                String str6;
                String str7;
                String str8;
                CardEntry cardEntry3;
                CardEntry cardEntry4;
                User user;
                C19408410pj c19408410pj2 = c19408410pj;
                C1G0Y c1g0y2 = c1g0y;
                JSONObject jSONObject = jSONObjectLIZLLL;
                ShopWindowProfileCardEntryService shopWindowProfileCardEntryService = this;
                JSONObject jSONObject2 = jSONObjectLJ;
                if (c1g0y2.LIZLLL) {
                    strOptString = "personal_homepage";
                } else {
                    strOptString = jSONObject.optString("entrance_location", "others_homepage");
                }
                C1028120ckh c1028120ckh = InterfaceC1028030ckY.LIZ;
                c1028120ckh.getClass();
                LIZ("entrance_location", strOptString);
                Integer numValueOf = null;
                if (c19408410pj2 != null && (user = c19408410pj2.LIZJ) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                LIZ("author_id", uid);
                if (c19408410pj2 != null && (cardEntry4 = c19408410pj2.LIZLLL) != null) {
                    str5 = cardEntry4.subtitle;
                } else {
                    str5 = null;
                }
                LIZ("notice_name", str5);
                if (c19408410pj2 != null && (cardEntry3 = c19408410pj2.LIZLLL) != null) {
                    str6 = cardEntry3.title;
                } else {
                    str6 = null;
                }
                LIZ("title_name", str6);
                LIZ("entrance_type", "card");
                LIZ("store_type", c1g0y2.LIZIZ);
                LIZ("shop_id", c1g0y2.LIZJ);
                LIZ("product_count", String.valueOf(c1g0y2.LIZ));
                if (c19408410pj2 != null) {
                    numValueOf = Integer.valueOf(c19408410pj2.LIZ + 1);
                }
                LIZ("order", String.valueOf(numValueOf));
                if (shopWindowProfileCardEntryService.d) {
                    str7 = ProfileManager.VERSION;
                } else {
                    str7 = "0";
                }
                LIZ("notice_dot", str7);
                LIZ("store_source_page", c1g0y2.LJIIIZ);
                LIZ("store_source_method", c1g0y2.LJIIJ);
                LIZ("store_group_type", c1g0y2.LJIIJJI);
                LIZ("pre_product_id", c1g0y2.LJIIL);
                LIZ("pre_group_id", c1g0y2.LJIILIIL);
                C2329411G0a c2329411G0a = c1g0y2.LJIJI;
                if (c2329411G0a != null && c2329411G0a.LJFF()) {
                    str8 = "activity";
                } else {
                    str8 = LiveAudienceAvatarConfig.DEFAULT;
                }
                c1028120ckh.getClass();
                LIZ("icon_type", str8);
                C0O4D.LIZ.getClass();
                LIZ("dou_shop_level", jSONObject.optString("dou_shop_level"));
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Intrinsics.checkNotNull(key);
                        String strOptString2 = jSONObject2.optString(key);
                        Intrinsics.checkNotNullParameter(key, "key");
                        InterfaceC1028030ckY.LIZ.getClass();
                        LIZ(key, strOptString2);
                    }
                }
            }
        };
        String str5 = c1g0y.LIZIZ;
        if (!Intrinsics.areEqual(str5, "shop") && Intrinsics.areEqual(str5, "window")) {
            str3 = "c4876.d63882";
        } else {
            str3 = "c4876.d461143";
        }
        PageFinder pageFinderVia = PageFinder.via(this.b);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str3, pageFinderVia).entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                abstractC1028130cki.LIZIZ.put(key, value);
            }
        }
        abstractC1028130cki.LIZJ();
    }

    public static void LIZLLL(C1G0Y c1g0y, C19408410pj c19408410pj, FragmentActivity fragmentActivity) {
        User user;
        String str;
        String str2;
        String queryParameter;
        String str3;
        Object obj;
        String str4;
        CommerceUser commerceUser;
        Map<String, Object> map;
        CardEntry cardEntry;
        CardEntry cardEntry2;
        String str5;
        c1g0y.LIZ(c19408410pj);
        if (c19408410pj != null) {
            user = c19408410pj.LIZJ;
        } else {
            user = null;
        }
        CommerceUser commerceUserLIZLLL = C1030330coG.LIZLLL(user);
        String entranceLocation = "personal_homepage";
        if (c1g0y.LIZLLL) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C964990b6s c964990b6s = new C964990b6s(fragmentActivity, commerceUserLIZLLL, str, LJ(c19408410pj), c1g0y.LJFF);
        C2329411G0a c2329411G0a = c1g0y.LJIJI;
        if (c2329411G0a != null && c2329411G0a.LJFF()) {
            str2 = "activity";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        if (c19408410pj != null && (cardEntry2 = c19408410pj.LIZLLL) != null && (str5 = cardEntry2.gotoUrl) != null) {
            queryParameter = Uri.parse(str5).getQueryParameter("entrance_location");
        } else {
            queryParameter = null;
        }
        if (!c1g0y.LIZLLL) {
            if (!C1027390cjW.LIZ(queryParameter)) {
                entranceLocation = "others_homepage";
            } else {
                Intrinsics.checkNotNull(queryParameter);
                entranceLocation = queryParameter;
            }
        }
        if (c1g0y.LIZLLL) {
            str3 = "click_personal_store";
        } else {
            str3 = "click_others_store";
        }
        String str6 = "";
        if (!LJ(c19408410pj)) {
            if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
                str6 = cardEntry.gotoUrl;
            } else {
                str6 = null;
            }
        }
        String str7 = c1g0y.LJIIIZ;
        String str8 = c1g0y.LJIIJ;
        String str9 = c1g0y.LJIIJJI;
        String str10 = c1g0y.LJIIL;
        String str11 = c1g0y.LJIILIIL;
        String str12 = c1g0y.LJIILJJIL;
        String str13 = c1g0y.LJIILL;
        String str14 = c1g0y.LJIILLIIL;
        String str15 = c1g0y.LJIIZILJ;
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("ecom_share_track_params");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str4 = (String) obj;
        } else {
            str4 = null;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = c1g0y.LJIJJ;
        String str16 = c1g0y.LJIJJLI;
        Map<String, String> map2 = c1g0y.LJIL;
        String str17 = c1g0y.LJJ;
        Map logExtra = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("icon_type", str2));
        Intrinsics.checkNotNullParameter(entranceLocation, "entranceLocation");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Activity activity = c964990b6s.LIZ;
        if (activity != null && (commerceUser = c964990b6s.LIZIZ) != null) {
            boolean z = c964990b6s.LIZLLL;
            if (AccountProxyService.userService().isDMallAccount() && !AccountProxyService.userService().isAccountHasSafeMobile()) {
                DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), R.string.__res_0x7f111866).show();
            }
            if (!z) {
                if (str6 != null) {
                    String queryParameter2 = Uri.parse(str6).getQueryParameter("entrance_info");
                    if (queryParameter2 != null) {
                        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = queryParameter2;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                ExtKt.merge(jSONObject, new JSONObject(queryParameter2), true);
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ro.com380", "gotoGoodShop", "java/lang/Exception", ProfileManager.VERSION);
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                        }
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str6).buildUpon();
                    C1333960khz c1333960khz = C1333960khz.LIZ;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            Intrinsics.checkNotNull(builderBuildUpon);
                            C1333960khz.LIZ(builderBuildUpon, entry.getKey(), entry.getValue());
                        }
                    }
                    Intrinsics.checkNotNull(builderBuildUpon);
                    C1333960khz.LIZ(builderBuildUpon, "entrance_location", entranceLocation);
                    C1333960khz.LIZ(builderBuildUpon, "enter_method", str3);
                    C1333960khz.LIZ(builderBuildUpon, "store_source_page", str7);
                    C1333960khz.LIZ(builderBuildUpon, "store_source_method", str8);
                    C1333960khz.LIZ(builderBuildUpon, "store_group_type", str9);
                    C1333960khz.LIZ(builderBuildUpon, "pre_product_id", str10);
                    C1333960khz.LIZ(builderBuildUpon, "pre_group_id", str11);
                    C1333960khz.LIZ(builderBuildUpon, "pre_room_id", str12);
                    C1333960khz.LIZ(builderBuildUpon, "from_profile", "true");
                    C1333960khz.LIZ(builderBuildUpon, "search_params", str14);
                    C1333960khz.LIZ(builderBuildUpon, "search_jump", str13);
                    C1333960khz.LIZ(builderBuildUpon, "previous_page", str15);
                    C1333960khz.LIZ(builderBuildUpon, "ecom_share_track_params", str4);
                    C1333960khz.LIZ(builderBuildUpon, "entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1333960khz.LIZ(builderBuildUpon, "ecom_json_str", str16);
                    C1333960khz.LIZ(builderBuildUpon, "ecom_pitaya_json_str", str17);
                    for (Map.Entry entry2 : logExtra.entrySet()) {
                        C1333960khz.LIZ(builderBuildUpon, (String) entry2.getKey(), C1027390cjW.LIZIZ((String) entry2.getValue()));
                    }
                    if (C1027390cjW.LIZ(str10)) {
                        C1333960khz.LIZ(builderBuildUpon, "custom_id_type", "4");
                        C1333960khz.LIZ(builderBuildUpon, "custom_ids", str10);
                    }
                    c1333960khz.LIZJ(activity, builderBuildUpon.toString(), null);
                    return;
                }
                return;
            }
            if (!AccountProxyService.userService().isLarkEnterpriseEmployee() && !AccountProxyService.userService().isDouyinCommonEnterpriseAccountType() && !AccountProxyService.userService().isAccountHasSafeMobile() && TextUtils.isEmpty(commerceUser.getBindPhone())) {
                CommerceMainServiceUtil.LIZ().LJII(activity);
            } else {
                CommerceMainServiceUtil.LIZ().LJ(SettingsManager.getInstance().getStringValue("business_eshop_manager", "aweme://lynxview/?channel=fe_lynx_shopwindow&bundle=app%2Ftemplate.js&fallback_url=https%3A%2F%2Falliance.jinritemai.com%2Flynx%2Fpages%2Fshop-window%2Fapp%2Ftemplate%2Findex.html&hide_nav_bar=1&dynamic=1&should_full_screen=1&enter_from=native_profile&status_font_dark=0&loading_bgcolor=ffffff&source=douyin.wspcc&status_bar_color=161823&enable_canvas=1"), new HashMap(), activity);
            }
        }
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(final C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String str;
        boolean z;
        String str2;
        int i;
        CardEntry cardEntry;
        UrlModel urlModel;
        IECWindowService iECWindowService;
        Disposable disposable;
        if (iProfileCardEntryView != null) {
            this.g = Intrinsics.areEqual(c19408410pj.LJ.get("param_current_page"), "my_service");
            int i2 = 0;
            if (!this.a.containsKey(iProfileCardEntryView)) {
                Map<IProfileCardEntryView, C1G0Y> map = this.a;
                final C1G0Y c1g0y = new C1G0Y();
                c1g0y.LIZ(c19408410pj);
                iProfileCardEntryView.post(new Runnable() { // from class: X.0NKX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        new C0NKW().downDefaultStoreChannels();
                    }
                });
                if (!c1g0y.LIZLLL && Intrinsics.areEqual(c1g0y.LIZIZ, "shop")) {
                    Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.1G0b
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException, UnsupportedEncodingException {
                            this.a.LJI(c1g0y, c19408410pj);
                        }
                    });
                    int intValue = ABManager.getInstance().getIntValue(true, "ec_shop_others_stay_duration", 31744, 0);
                    if (intValue > 0) {
                        Disposable disposable2 = this.f;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f) != null) {
                            disposable.dispose();
                        }
                        this.f = Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.1G0c
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException, UnsupportedEncodingException {
                                this.a.LJI(c1g0y, c19408410pj);
                            }
                        }, intValue, TimeUnit.SECONDS);
                    }
                }
                if (!c1g0y.LIZLLL) {
                    if (Intrinsics.areEqual(c1g0y.LIZIZ, "shop")) {
                        IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
                        if (iECStoreService != null) {
                            iECStoreService.onStoreEntranceShow();
                        }
                    } else if (Intrinsics.areEqual(c1g0y.LIZIZ, "window") && (iECWindowService = (IECWindowService) ECSdk.INSTANCE.getService(IECWindowService.class)) != null) {
                        iECWindowService.onStoreEntranceShow();
                    }
                }
                map.put(iProfileCardEntryView, c1g0y);
            }
            this.b = iProfileCardEntryView;
            this.c = c19408410pj;
            this.d = false;
            this.e = false;
            CardEntry cardEntry2 = c19408410pj.LIZLLL;
            if (cardEntry2 != null) {
                str = cardEntry2.cardData;
            } else {
                str = null;
            }
            JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(str);
            List<C2326591FvS> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            String strOptString = jSONObjectLIZLLL.optString("subtitle_resource_list");
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Intrinsics.checkNotNull(strOptString);
                try {
                    Object objFromJson = new Gson().fromJson(strOptString, C2326591FvS[].class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    listEmptyList = ArraysKt___ArraysKt.toList((Object[]) objFromJson);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pr.sho28.sho65", "incarent1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (!listEmptyList.isEmpty() && !this.g) {
                if (TiktokSkinHelper.isNightMode()) {
                    urlModel = c19408410pj.LIZLLL.iconDark;
                } else {
                    urlModel = c19408410pj.LIZLLL.iconLight;
                }
                iProfileCardEntryView.LJI(urlModel);
                iProfileCardEntryView.LJIILJJIL(c19408410pj.LIZLLL.title);
                Context context = iProfileCardEntryView.getContext();
                LinearLayout linearLayout = new LinearLayout(context);
                int i3 = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
                linearLayout.setOrientation(0);
                C0XZE profileLargeFontModeUtil = ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil();
                for (C2326591FvS c2326591FvS : listEmptyList) {
                    Integer numLJFF = c2326591FvS.LJFF();
                    if (numLJFF != null && numLJFF.intValue() == 0) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
                        C1877320yqN c1877320yqNLJ = c2326591FvS.LJ();
                        if (c1877320yqNLJ != null) {
                            layoutParams.setMargins(C047S.LIZ(Integer.valueOf(c1877320yqNLJ.LIZIZ())), C047S.LIZ(Integer.valueOf(c1877320yqNLJ.LIZLLL())), i2, C047S.LIZ(Integer.valueOf(c1877320yqNLJ.LIZ())));
                        }
                        TextView textView = new TextView(context);
                        try {
                            String strLIZ = c2326591FvS.LIZ();
                            if (strLIZ != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('#');
                                sb.append(strLIZ);
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.pr.sho28.sho65", "ccussubtitv", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        textView.setText(c2326591FvS.LJI());
                        textView.setTextSize(0, profileLargeFontModeUtil.LJFF(c2326591FvS.LIZIZ()));
                        linearLayout.addView(textView, layoutParams);
                    } else {
                        Integer numLJFF2 = c2326591FvS.LJFF();
                        if (numLJFF2 != null && numLJFF2.intValue() == 1) {
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(profileLargeFontModeUtil.LJFF(c2326591FvS.LJII()), profileLargeFontModeUtil.LJFF(c2326591FvS.LIZJ()));
                            C1877320yqN c1877320yqNLJ2 = c2326591FvS.LJ();
                            if (c1877320yqNLJ2 != null) {
                                layoutParams2.setMargins(C047S.LIZ(Integer.valueOf(c1877320yqNLJ2.LIZIZ())), C047S.LIZ(Integer.valueOf(c1877320yqNLJ2.LIZLLL())), 0, C047S.LIZ(Integer.valueOf(c1877320yqNLJ2.LIZ())));
                            }
                            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new ViewGroup.LayoutParams(C047S.LIZ(Integer.valueOf(c2326591FvS.LJII())), C047S.LIZ(Integer.valueOf(c2326591FvS.LIZJ()))));
                            FrescoHelper.LJIIIZ(simpleDraweeView, c2326591FvS.LIZLLL(), C047S.LIZ(Integer.valueOf(c2326591FvS.LJII())), C047S.LIZ(Integer.valueOf(c2326591FvS.LIZJ())));
                            linearLayout.addView(simpleDraweeView, layoutParams2);
                        }
                    }
                    i2 = 0;
                    i3 = -2;
                }
                iProfileCardEntryView.setCustomSubTitleView(linearLayout);
            } else {
                iProfileCardEntryView.LIZJ(c19408410pj);
            }
            C19408410pj c19408410pj2 = this.c;
            if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null) {
                str2 = cardEntry.eventParams;
            } else {
                str2 = null;
            }
            String strOptString2 = C1027390cjW.LIZLLL(str2).optString("function_status");
            if (C1027390cjW.LIZ(strOptString2) && !this.g) {
                c19408410pj.LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("function_status", strOptString2));
                if (Intrinsics.areEqual(strOptString2, "goods")) {
                    int iLIZ = C047S.LIZ(1);
                    if (TiktokSkinHelper.isNightMode()) {
                        i = 268435455;
                    } else {
                        i = 135665699;
                    }
                    iProfileCardEntryView.LJIILL(iLIZ, i);
                }
            }
        }
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
        return new InterfaceC19408910po() { // from class: X.1Ay6
            public long a;

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj3, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj3, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj3, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                TypeIntrinsics.asMutableMap(this.b.a).remove(iProfileCardEntryView2);
                ShopWindowProfileCardEntryService shopWindowProfileCardEntryService = this.b;
                shopWindowProfileCardEntryService.b = null;
                shopWindowProfileCardEntryService.c = null;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj3) {
                iProfileCardEntryView2.LIZJ(c19408410pj3);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(X.C19408410pj r18, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r19, androidx.fragment.app.FragmentActivity r20) {
                /*
                    r17 = this;
                    long r3 = java.lang.System.currentTimeMillis()
                    r6 = r17
                    long r0 = r6.a
                    long r3 = r3 - r0
                    r1 = 1000(0x3e8, double:4.94E-321)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    r1 = 1
                    if (r0 >= 0) goto L11
                    return r1
                L11:
                    long r2 = java.lang.System.currentTimeMillis()
                    r6.a = r2
                    com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowProfileCardEntryService r0 = r6.b
                    java.util.Map<com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, X.1G0Y> r0 = r0.a
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    r5 = r19
                    java.lang.Object r4 = r0.get(r5)
                    X.1G0Y r4 = (X.C1G0Y) r4
                    if (r4 == 0) goto L8b
                    com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowProfileCardEntryService r3 = r6.b
                    boolean r0 = r4.LIZLLL
                    r2 = 0
                    r7 = r20
                    r6 = r18
                    if (r0 == 0) goto L58
                    boolean r0 = r3.g
                    if (r0 == 0) goto L85
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowCardClickIntercept.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    if (r0 != r1) goto L85
                    if (r7 == 0) goto L57
                    com.bytedance.dux.toast.DuxToastV2 r6 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                    java.lang.String r8 = "暂不支持预览"
                    r9 = 0
                    r11 = 0
                    r15 = 252(0xfc, float:3.53E-43)
                    r10 = r9
                    r12 = r11
                    r13 = r9
                    r14 = r11
                    r16 = r9
                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                L57:
                    return r1
                L58:
                    if (r6 == 0) goto L7e
                    com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZJ
                    if (r0 == 0) goto L77
                    com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r0.getGeneralPermission()
                    if (r0 == 0) goto L75
                    int r0 = r0.getShopToast()
                    if (r0 != r1) goto L75
                    r0 = 2131826480(0x7f111730, float:1.9285846E38)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r7, r0)
                    r0.show()
                    return r1
                L75:
                    if (r6 == 0) goto L7e
                L77:
                    com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZJ
                    if (r0 == 0) goto L7e
                    r0.setWithNewGoods(r2)
                L7e:
                    r3.LIZIZ(r4, r6, r7)
                    r3.LJII(r4, r6, r5)
                    return r1
                L85:
                    r3.LIZIZ(r4, r6, r7)
                    r3.LJII(r4, r6, r5)
                L8b:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2200831Ay6.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj3, IProfileCardEntryView iProfileCardEntryView2, boolean z2) {
                IProfileCardEntryView.CardAppearance.CardShowingStyle cardShowingStyle;
                C2329411G0a c2329411G0a;
                CardEntry cardEntry3;
                CardEntry cardEntry4;
                IProfileCardEntryView.CardAppearance showingAreaAndStyle;
                if (z2) {
                    ShopWindowProfileCardEntryService shopWindowProfileCardEntryService = this.b;
                    if (!shopWindowProfileCardEntryService.e) {
                        C1G0Y c1g0y2 = (C1G0Y) ((LinkedHashMap) shopWindowProfileCardEntryService.a).get(iProfileCardEntryView2);
                        this.b.LJII(c1g0y2, c19408410pj3, iProfileCardEntryView2);
                        this.b.LJFF(false, c1g0y2, c19408410pj3);
                        this.b.e = true;
                    }
                }
                UrlModel urlModel2 = null;
                if (iProfileCardEntryView2 != null && (showingAreaAndStyle = iProfileCardEntryView2.getShowingAreaAndStyle()) != null) {
                    cardShowingStyle = showingAreaAndStyle.LIZJ;
                } else {
                    cardShowingStyle = null;
                }
                if (cardShowingStyle == IProfileCardEntryView.CardAppearance.CardShowingStyle.LEGACY) {
                    ShopWindowProfileCardEntryService shopWindowProfileCardEntryService2 = this.b;
                    if (!shopWindowProfileCardEntryService2.g) {
                        C19408410pj c19408410pj4 = shopWindowProfileCardEntryService2.c;
                        C1G0Y c1g0y3 = (C1G0Y) ((LinkedHashMap) shopWindowProfileCardEntryService2.a).get(shopWindowProfileCardEntryService2.b);
                        if (c1g0y3 != null) {
                            c2329411G0a = c1g0y3.LJIJI;
                        } else {
                            c2329411G0a = null;
                        }
                        if (shopWindowProfileCardEntryService2.b != null && c2329411G0a != null) {
                            if (TiktokSkinHelper.isNightMode()) {
                                if (c19408410pj4 != null && (cardEntry4 = c19408410pj4.LIZLLL) != null) {
                                    urlModel2 = cardEntry4.iconDark;
                                }
                            } else if (c19408410pj4 != null && (cardEntry3 = c19408410pj4.LIZLLL) != null) {
                                urlModel2 = cardEntry3.iconLight;
                            }
                            String strLIZIZ = c2329411G0a.LIZIZ();
                            boolean zLIZ = c2329411G0a.LIZ();
                            if (Intrinsics.areEqual(strLIZIZ, LiveAudienceAvatarConfig.V2) && (System.currentTimeMillis() - C21420318lS.LIZ > 3600000 || zLIZ)) {
                                IProfileCardEntryView iProfileCardEntryView3 = shopWindowProfileCardEntryService2.b;
                                if (iProfileCardEntryView3 != null) {
                                    iProfileCardEntryView3.LJIILIIL(urlModel2, new C21420218lR(zLIZ));
                                    return;
                                }
                                return;
                            }
                            Drawable drawable = C21420318lS.LIZIZ;
                            if (drawable != null) {
                                IProfileCardEntryView iProfileCardEntryView4 = shopWindowProfileCardEntryService2.b;
                                if (iProfileCardEntryView4 == null) {
                                    return;
                                }
                                iProfileCardEntryView4.setImageDrawable(drawable);
                                return;
                            }
                            IProfileCardEntryView iProfileCardEntryView5 = shopWindowProfileCardEntryService2.b;
                            if (iProfileCardEntryView5 == null) {
                                return;
                            }
                            iProfileCardEntryView5.LJ(urlModel2);
                        }
                    }
                }
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj3, IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3, int i4) {
                Disposable disposable3;
                if (z3) {
                    if (z2) {
                        ShopWindowProfileCardEntryService shopWindowProfileCardEntryService = this.b;
                        shopWindowProfileCardEntryService.b = iProfileCardEntryView2;
                        shopWindowProfileCardEntryService.c = c19408410pj3;
                        C1G0Y c1g0y2 = (C1G0Y) ((LinkedHashMap) shopWindowProfileCardEntryService.a).get(iProfileCardEntryView2);
                        this.b.LJII(c1g0y2, c19408410pj3, iProfileCardEntryView2);
                        this.b.LJFF(false, c1g0y2, c19408410pj3);
                        return;
                    }
                    return;
                }
                Disposable disposable4 = this.b.f;
                if (disposable4 == null || disposable4.isDisposed() || (disposable3 = this.b.f) == null) {
                    return;
                }
                disposable3.dispose();
            }
        };
    }
}
