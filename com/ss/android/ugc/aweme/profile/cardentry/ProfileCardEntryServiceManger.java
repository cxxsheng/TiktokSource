package com.ss.android.ugc.aweme.profile.cardentry;

import X.AbstractC19412610qP;
import X.C1027220cjF;
import X.C10QP;
import X.C10QR;
import X.C10RI;
import X.C10W6;
import X.C110G;
import X.C11A9;
import X.C1301950jsM;
import X.C192373107s;
import X.C19408410pj;
import X.C194839114o;
import X.C194841114q;
import X.C21542219Cf;
import X.C2198411AuC;
import X.C550590Lbq;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import Y.AObjectS327S0100000_38;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.knowledge.api.IKnowledgeService;
import com.bytedance.ies.ugc.aweme.novelapi.entry.INovelEntryService;
import com.bytedance.ies.ugc.aweme.novelapi.entry.NovelEntryServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.IAdProfileService;
import com.ss.android.ugc.aweme.commercialize.profile.impl.AdProfileServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.profile.ExploreStoresEntryService;
import com.ss.android.ugc.aweme.poi.profile.GroupBuyingEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.service.CollectCardEventListener;
import com.ss.android.ugc.aweme.profile.cardentry.service.MySubscriptionService;
import com.ss.android.ugc.aweme.profile.clonex.CloneXServiceImpl;
import com.ss.android.ugc.aweme.profile.clonex.ICloneXService;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbility;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList;
import com.ss.android.ugc.aweme.profile.model.CardEntiesInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileCardEntryServiceManger {
    public static volatile ProfileCardEntryServiceManger LIZLLL;
    public final SparseArray<InterfaceC19407610pb> LIZ = new SparseArray<>();
    public final SparseArray<InterfaceC19407610pb> LIZIZ = new SparseArray<>();
    public final SparseArray<String> LIZJ = new SparseArray<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class CardType {
        public static final /* synthetic */ CardType[] $VALUES;
        public static final CardType BRAND_MISSION;
        public static final CardType BROWSING_HISTORY;
        public static final CardType CAMPUS_CARD_ENTRY;
        public static final CardType CLONE_X;
        public static final CardType COLLECT;
        public static final CardType CREATOR_CENTER;
        public static final CardType DOU_PLUS;
        public static final CardType ENTERPRISE_SERIVE;
        public static final CardType EXPLORE_STORES;
        public static final CardType FANS_TOOL;
        public static final CardType FAN_GROUP;
        public static final CardType FREQUENTLY_VISITED;
        public static final CardType GROUP_BUYING;
        public static final CardType HASH_TAG_LIST;
        public static final CardType KNOWLEDGE;
        public static final CardType LIVE_DYNAMIC;
        public static final CardType MALL_CENTER_ENTRY;
        public static final CardType MERCHANT_WORKDESK;
        public static final CardType MINI_APP;
        public static final CardType MORE_CARD_ENTRY;
        public static final CardType MUSIC_COLLECTION;
        public static final CardType MUSIC_DSP_COLLECTION;
        public static final CardType MY_CONTRACT_CARD_ENTRY;
        public static final CardType MY_SUBSCRIPTION;
        public static final CardType NOVEL;
        public static final CardType OFFICIAL_MICRO_APP;
        public static final CardType OFFLINE_STORE;
        public static final CardType ORDER_CENTER_ENTRY;
        public static final CardType SHOP_ENTRY;
        public static final CardType STAR_ACTIVITY;
        public static final CardType THEATER;
        public static final CardType VIDEO_QA;
        public static final CardType VIP;
        public static final CardType WALLET;
        public static final CardType WATCH_LATER;
        public static final CardType ZHIREN_WORKDESK;
        public final String mobName;
        public final InterfaceC19407610pb service;
        public final int type;

        public int getType() {
            return this.type;
        }

        public static CardType[] values() {
            return (CardType[]) $VALUES.clone();
        }

        static {
            INovelEntryService iNovelEntryServiceLIZIZ;
            IAdProfileService iAdProfileServiceLIZJ;
            ICloneXService iCloneXServiceLJIJJ;
            CardType cardType = new CardType("SHOP_ENTRY", 0, 1, "shop_window", CommerceService.createICommerceServicebyMonsterPlugin(false).getShopWindowCardEntryService());
            SHOP_ENTRY = cardType;
            CardType cardType2 = new CardType("FAN_GROUP", 1, 2, "fans_group", IMProxy.get().getGroupService().LJJJI());
            FAN_GROUP = cardType2;
            CardType cardType3 = new CardType("BRAND_MISSION", 2, 3, "brand_mission", EnterpriseServiceImpl.LJJJJLL().LJJII());
            BRAND_MISSION = cardType3;
            CardType cardType4 = new CardType("HASH_TAG_LIST", 3, 4, "talk_topic", EnterpriseServiceImpl.LJJJJLL().LJIILL());
            HASH_TAG_LIST = cardType4;
            CardType cardType5 = new CardType("STAR_ACTIVITY", 4, 5, "star_gravity", new C194839114o());
            STAR_ACTIVITY = cardType5;
            CardType cardType6 = new CardType("LIVE_DYNAMIC", 5, 6, "live_trend", C11A9.a);
            LIVE_DYNAMIC = cardType6;
            MusicPluginGlueService.LJ().LIZLLL();
            C2198411AuC c2198411AuC = C2198411AuC.a;
            CardType cardType7 = new CardType("MUSIC_COLLECTION", 6, 7, "my_music", c2198411AuC);
            MUSIC_COLLECTION = cardType7;
            CardType cardType8 = new CardType("MALL_CENTER_ENTRY", 7, 8, "store_center", C1027220cjF.LIZIZ().getProfileMallCardEntryService());
            MALL_CENTER_ENTRY = cardType8;
            PoiCreateInstanceImpl.LJJJJIZL().LJJIIJZLJL();
            CardType cardType9 = new CardType("EXPLORE_STORES", 8, 9, "shop_recommend", ExploreStoresEntryService.a);
            EXPLORE_STORES = cardType9;
            CardType cardType10 = new CardType("MINI_APP", 9, 10, "small_program", (InterfaceC19407610pb) MiniAppPlatformServiceImpl.LIZ().getMiniAppCardEntryService());
            MINI_APP = cardType10;
            CardType cardType11 = new CardType("CREATOR_CENTER", 10, 11, "creator_center", new InterfaceC19407610pb() { // from class: X.0y6F
                @Override // X.InterfaceC19407610pb
                public final /* synthetic */ boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC19407610pb
                public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                    if (iProfileCardEntryView != null) {
                        iProfileCardEntryView.LIZJ(c19408410pj);
                    }
                    return new InterfaceC19408910po() { // from class: X.0y6E
                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                            return null;
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                            iProfileCardEntryView2.LIZJ(c19408410pj2);
                        }

                        @Override // X.InterfaceC19408910po
                        public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                            String str;
                            String string;
                            Map<String, Object> map;
                            CardEntry cardEntry;
                            if (c19408410pj2 == null || (cardEntry = c19408410pj2.LIZLLL) == null || (str = cardEntry.gotoUrl) == null) {
                                str = "";
                            }
                            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                            Context context = null;
                            if (c19408410pj2 != null && (map = c19408410pj2.LJ) != null) {
                                string = FormatExtensionKtKt.getString(map, "event_tracking");
                            } else {
                                string = null;
                            }
                            if (StringExtKt.isNotNullOrEmpty(string)) {
                                builderBuildUpon.appendQueryParameter("homepage_banner_insert", string);
                            }
                            String string2 = builderBuildUpon.build().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            if (iProfileCardEntryView2 != null) {
                                context = iProfileCardEntryView2.getContext();
                            }
                            SmartRouter.buildRoute(context, string2).open();
                            return true;
                        }
                    };
                }
            });
            CREATOR_CENTER = cardType11;
            CardType cardType12 = new CardType("ENTERPRISE_SERIVE", 11, 12, "business_account", EnterpriseServiceImpl.LJJJJLL().LJIJ());
            ENTERPRISE_SERIVE = cardType12;
            CardType cardType13 = new CardType("FANS_TOOL", 12, 14, "fans_tool", C1301950jsM.LIZ.LJIIL());
            FANS_TOOL = cardType13;
            ((IKnowledgeService) ServiceManager.get().getService(IKnowledgeService.class)).LIZJ();
            CardType cardType14 = new CardType("KNOWLEDGE", 13, 15, "knowledge", null);
            KNOWLEDGE = cardType14;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelEntryService.class, false);
            if (serviceFromMap != null) {
                iNovelEntryServiceLIZIZ = (INovelEntryService) serviceFromMap;
            } else {
                iNovelEntryServiceLIZIZ = NovelEntryServiceImpl.LIZIZ();
            }
            CardType cardType15 = new CardType("NOVEL", 14, 16, "novel", iNovelEntryServiceLIZIZ.LIZ());
            NOVEL = cardType15;
            CardType cardType16 = new CardType("THEATER", 15, 18, "theater", C10QR.a);
            THEATER = cardType16;
            CardType cardType17 = new CardType("WALLET", 16, 19, "wallet", new InterfaceC19407610pb() { // from class: X.114n
                @Override // X.InterfaceC19407610pb
                public final /* synthetic */ boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC19407610pb
                public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                    if (iProfileCardEntryView != null) {
                        iProfileCardEntryView.LIZJ(c19408410pj);
                    }
                    return new InterfaceC19408910po() { // from class: X.1G0o
                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                            return null;
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                            iProfileCardEntryView2.LIZJ(c19408410pj2);
                        }

                        @Override // X.InterfaceC19408910po
                        public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                            CardEntry cardEntry;
                            if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null && cardEntry.gotoUrl != null && iProfileCardEntryView2 != null && fragmentActivity2 != null) {
                                C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
                                C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
                                SmartRouter.buildRoute(fragmentActivity2, c19408410pj2.LIZLLL.gotoUrl).open();
                                return true;
                            }
                            return false;
                        }
                    };
                }
            });
            WALLET = cardType17;
            MusicPluginGlueService.LJ().LIZLLL();
            CardType cardType18 = new CardType("MUSIC_DSP_COLLECTION", 17, 21, "my_music", c2198411AuC);
            MUSIC_DSP_COLLECTION = cardType18;
            Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IAdProfileService.class, false);
            if (serviceFromMap2 != null) {
                iAdProfileServiceLIZJ = (IAdProfileService) serviceFromMap2;
            } else {
                iAdProfileServiceLIZJ = AdProfileServiceImpl.LIZJ();
            }
            CardType cardType19 = new CardType("DOU_PLUS", 18, 23, "dou_plus", iAdProfileServiceLIZJ.LIZIZ());
            DOU_PLUS = cardType19;
            CardType cardType20 = new CardType("MY_SUBSCRIPTION", 19, 29, "my_subscription", new MySubscriptionService());
            MY_SUBSCRIPTION = cardType20;
            PoiCreateInstanceImpl.LJJJJIZL().LIZLLL();
            CardType cardType21 = new CardType("GROUP_BUYING", 20, 30, "group_buying", GroupBuyingEntryService.a);
            GROUP_BUYING = cardType21;
            PoiCreateInstanceImpl.LJJJJIZL().LJIIZILJ();
            CardType cardType22 = new CardType("OFFLINE_STORE", 21, 31, "offlineStore", C194841114q.a);
            OFFLINE_STORE = cardType22;
            CardType cardType23 = new CardType("OFFICIAL_MICRO_APP", 22, 35, "official_mp", (InterfaceC19407610pb) MiniAppPlatformServiceImpl.LIZ().getOfficialMiniAppCardEntryService());
            OFFICIAL_MICRO_APP = cardType23;
            CardType cardType24 = new CardType("VIDEO_QA", 23, 36, "video_qa", C550590Lbq.LIZ.LJFF());
            VIDEO_QA = cardType24;
            CardType cardType25 = new CardType("VIP", 24, 38, "vip", new C21542219Cf());
            VIP = cardType25;
            CardType cardType26 = new CardType("FREQUENTLY_VISITED", 25, 41, "frequently_visited", FrequentlyVisitedCardEntryService.e.getValue());
            FREQUENTLY_VISITED = cardType26;
            Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(ICloneXService.class, false);
            if (serviceFromMap3 != null) {
                iCloneXServiceLJIJJ = (ICloneXService) serviceFromMap3;
            } else {
                iCloneXServiceLJIJJ = CloneXServiceImpl.LJIJJ();
            }
            CardType cardType27 = new CardType("CLONE_X", 26, 42, "clone_x", iCloneXServiceLJIJJ.LIZLLL());
            CLONE_X = cardType27;
            CardType cardType28 = new CardType("ORDER_CENTER_ENTRY", 27, 45, "order_center", C1027220cjF.LIZIZ().getProfileOrderCardEntryService());
            ORDER_CENTER_ENTRY = cardType28;
            CardType cardType29 = new CardType("BROWSING_HISTORY", 28, 47, "browsing_history", BrowsingHistoryCardEntryService.e.getValue());
            BROWSING_HISTORY = cardType29;
            CardType cardType30 = new CardType("COLLECT", 29, 55, "collect", new InterfaceC19407610pb() { // from class: X.10PC
                @Override // X.InterfaceC19407610pb
                public final /* synthetic */ boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC19407610pb
                public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                    if (iProfileCardEntryView != null) {
                        iProfileCardEntryView.LIZJ(c19408410pj);
                    }
                    return new CollectCardEventListener(new WeakReference(iProfileCardEntryView));
                }
            });
            COLLECT = cardType30;
            CardType cardType31 = new CardType("MORE_CARD_ENTRY", 30, 120, "more_card_entry", MoreCardEntryService.a.getValue());
            MORE_CARD_ENTRY = cardType31;
            PoiCreateInstanceImpl.LJJJJIZL().LJIILL();
            CardType cardType32 = new CardType("ZHIREN_WORKDESK", 31, 122, "zhiren_workdesk", new InterfaceC19407610pb() { // from class: X.10rO
                @Override // X.InterfaceC19407610pb
                public final /* synthetic */ boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC19407610pb
                public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                    if (iProfileCardEntryView != null) {
                        iProfileCardEntryView.LIZJ(c19408410pj);
                    }
                    return new InterfaceC19408910po() { // from class: X.10rN
                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                            return null;
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                            iProfileCardEntryView2.LIZJ(c19408410pj2);
                        }

                        @Override // X.InterfaceC19408910po
                        public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                            String str;
                            Uri uriLIZ;
                            Object obj;
                            Map<String, Object> map;
                            CardEntry cardEntry;
                            if (c19408410pj2 == null || (cardEntry = c19408410pj2.LIZLLL) == null || (str = cardEntry.gotoUrl) == null) {
                                str = "";
                            }
                            Uri uri = Uri.parse(str);
                            Context context = null;
                            if (uri != null) {
                                if (c19408410pj2 != null && (map = c19408410pj2.LJ) != null) {
                                    obj = map.get("PARAM_LIFE");
                                } else {
                                    obj = null;
                                }
                                uriLIZ = C028K.LIZ(true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_params", String.valueOf(obj))), uri);
                            } else {
                                uriLIZ = null;
                            }
                            String strValueOf = String.valueOf(uriLIZ);
                            if (iProfileCardEntryView2 != null) {
                                context = iProfileCardEntryView2.getContext();
                            }
                            SmartRouter.buildRoute(context, strValueOf).open();
                            return true;
                        }
                    };
                }
            });
            ZHIREN_WORKDESK = cardType32;
            CardType cardType33 = new CardType("CAMPUS_CARD_ENTRY", 32, 124, "my_campus", SchoolService.INSTANCE.LIZLLL().LIZJ());
            CAMPUS_CARD_ENTRY = cardType33;
            CardType cardType34 = new CardType("WATCH_LATER", 33, 126, "watch_later", WatchLaterCardEntryService.e.getValue());
            WATCH_LATER = cardType34;
            PoiCreateInstanceImpl.LJJJJIZL().LJJJIL();
            CardType cardType35 = new CardType("MERCHANT_WORKDESK", 34, 128, "merchant_workdesk", C110G.a);
            MERCHANT_WORKDESK = cardType35;
            CardType cardType36 = new CardType("MY_CONTRACT_CARD_ENTRY", 35, 134, "my_contract", new InterfaceC19407610pb() { // from class: X.0y6D
                @Override // X.InterfaceC19407610pb
                public final /* synthetic */ boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC19407610pb
                public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                    if (iProfileCardEntryView != null) {
                        iProfileCardEntryView.LIZJ(c19408410pj);
                    }
                    return new InterfaceC19408910po(c19408410pj) { // from class: X.0y6C
                        public static final HashSet<String> d = new HashSet<>();
                        public String a;
                        public final Keva b;
                        public boolean c;

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                            return null;
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        @Override // X.InterfaceC19408910po
                        public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                        }

                        public final void LJIIJJI() {
                            String str = this.a;
                            if (str != null && !d.contains(C037W.LIZ(str)) && this.b.contains(str)) {
                                this.b.storeLong(str, -1L);
                            }
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                            this.a = null;
                        }

                        public final boolean LIZJ(String str) {
                            if (str == null || str.length() == 0) {
                                return false;
                            }
                            long j = this.b.getLong(str, 0L);
                            if (j != -1) {
                                if (j == 0 || System.currentTimeMillis() - j < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        public final void LJIIIIZZ(String str) {
                            if (str != null && str.length() != 0 && this.b.getLong(str, 0L) == 0) {
                                this.b.clear();
                                d.add(C037W.LIZ(str));
                                this.b.storeLong(str, System.currentTimeMillis());
                            }
                        }

                        {
                            String strValueOf;
                            String string;
                            String str;
                            JSONObject jSONObjectOrNull;
                            Keva repo = Keva.getRepo(C037W.LIZ("my_contract_notice"));
                            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                            this.b = repo;
                            try {
                                CardEntry cardEntry = c19408410pj.LIZLLL;
                                if (cardEntry != null && (str = cardEntry.cardData) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str)) != null) {
                                    string = JSONObjectProtectorUtils.getString(jSONObjectOrNull, "red_point_event");
                                } else {
                                    string = null;
                                }
                                strValueOf = String.valueOf(string);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.se.myc", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                strValueOf = "";
                            }
                            this.a = strValueOf;
                            LJIIJJI();
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                            String strValueOf;
                            String string;
                            String str;
                            JSONObject jSONObjectOrNull;
                            if (iProfileCardEntryView2 != null) {
                                iProfileCardEntryView2.LIZJ(c19408410pj2);
                            }
                            try {
                                CardEntry cardEntry = c19408410pj2.LIZLLL;
                                if (cardEntry != null && (str = cardEntry.cardData) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str)) != null) {
                                    string = JSONObjectProtectorUtils.getString(jSONObjectOrNull, "red_point_event");
                                } else {
                                    string = null;
                                }
                                strValueOf = String.valueOf(string);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.se.myc", "oucarep", "java/lang/Throwable", ProfileManager.VERSION);
                                strValueOf = "";
                            }
                            this.a = strValueOf;
                            LJIIJJI();
                            if (this.c && LIZJ(this.a)) {
                                LJIIIIZZ(this.a);
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LJIILLIIL(true);
                                }
                            }
                        }

                        @Override // X.InterfaceC19408910po
                        public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                            String str = this.a;
                            if (str != null && str.length() != 0) {
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LJIILLIIL(false);
                                }
                                if (LIZJ(str)) {
                                    this.b.storeLong(str, -1L);
                                }
                            }
                            return false;
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                            String str;
                            this.c = z;
                            if (z && (str = this.a) != null && LIZJ(str)) {
                                LJIIIIZZ(str);
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LJIILLIIL(true);
                                }
                            }
                        }

                        @Override // X.InterfaceC19408910po
                        public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                            boolean z3;
                            String str;
                            if (z2 && z) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.c = z3;
                            if (!LIZJ(this.a) && iProfileCardEntryView2 != null) {
                                iProfileCardEntryView2.LJIILLIIL(false);
                            }
                            if (z && z2 && (str = this.a) != null && LIZJ(str)) {
                                LJIIIIZZ(str);
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LJIILLIIL(true);
                                }
                            }
                        }
                    };
                }
            });
            MY_CONTRACT_CARD_ENTRY = cardType36;
            $VALUES = new CardType[]{cardType, cardType2, cardType3, cardType4, cardType5, cardType6, cardType7, cardType8, cardType9, cardType10, cardType11, cardType12, cardType13, cardType14, cardType15, cardType16, cardType17, cardType18, cardType19, cardType20, cardType21, cardType22, cardType23, cardType24, cardType25, cardType26, cardType27, cardType28, cardType29, cardType30, cardType31, cardType32, cardType33, cardType34, cardType35, cardType36};
        }

        public static CardType valueOf(String str) {
            return (CardType) Enum.valueOf(CardType.class, str);
        }

        public CardType(String str, int i, int i2, String str2, InterfaceC19407610pb interfaceC19407610pb) {
            this.type = i2;
            this.mobName = str2;
            this.service = interfaceC19407610pb;
        }
    }

    public enum ServiceCardType {
        HASH_TAG_LIST(4, "talk_topic", EnterpriseServiceImpl.LJJJJLL().LJIILL()),
        SHOP_ENTRY(1, "shop_window", CommerceService.createICommerceServicebyMonsterPlugin(false).getShopWindowCardEntryService()),
        MUSIC_COLLECTION(7, "my_music", C2198411AuC.a);

        public final String mobName;
        public final InterfaceC19407610pb service;
        public final int type;

        public int getType() {
            return this.type;
        }

        static {
            MusicPluginGlueService.LJ().LIZLLL();
        }

        ServiceCardType(int i, String str, InterfaceC19407610pb interfaceC19407610pb) {
            this.type = i;
            this.mobName = str;
            this.service = interfaceC19407610pb;
        }
    }

    public static ProfileCardEntryServiceManger LJFF() {
        if (LIZLLL == null) {
            synchronized (ProfileCardEntryServiceManger.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ProfileCardEntryServiceManger();
                }
            }
        }
        return LIZLLL;
    }

    public ProfileCardEntryServiceManger() {
        for (CardType cardType : CardType.values()) {
            this.LIZ.put(cardType.type, cardType.service);
            this.LIZJ.put(cardType.type, cardType.mobName);
        }
        for (ServiceCardType serviceCardType : ServiceCardType.values()) {
            this.LIZIZ.put(serviceCardType.type, serviceCardType.service);
        }
    }

    public static List LIZ(User user) {
        if (user == null) {
            return null;
        }
        if (C10W6.LJIL(user)) {
            CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
            if (cardEntiesInfo == null || cardEntiesInfo.cardEntries == null) {
                return null;
            }
            return new ArrayList(user.cardEntriesInfo.cardEntries);
        }
        ArrayList arrayList = new ArrayList();
        List<CardEntry> list = user.cardEntries;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static List LIZLLL(User user) {
        ArrayList arrayList = null;
        if (user == null || user.getUserType() == 2) {
            return null;
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS327S0100000_38(user, 11))).booleanValue()) {
            arrayList = new ArrayList();
            CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
            if (cardEntiesInfo != null) {
                arrayList.addAll(C10RI.LIZJ(cardEntiesInfo.cardEntries, cardEntiesInfo.displayCardIds));
            }
        }
        return arrayList;
    }

    public final String LIZIZ(CardEntry cardEntry) {
        if (cardEntry == null) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("cardEntry is null"));
            return "";
        }
        int i = cardEntry.type;
        if (this.LIZJ.get(i) == null) {
            return "";
        }
        return this.LIZJ.get(i);
    }

    public static List LIZJ(User user) {
        ExpandCardInfo expandCardInfo;
        if (user == null || user.getUserType() == 2) {
            return null;
        }
        if (C10W6.LJIL(user) && (expandCardInfo = user.cardEntriesInfoV3) != null) {
            if (expandCardInfo.getFunctionInfo() == null) {
                return null;
            }
            return C10RI.LIZJ(user.cardEntriesInfoV3.getFunctionInfo().getDefaultOrderCards(), user.cardEntriesInfoV3.getFunctionInfo().getDisplayCardIdList());
        }
        if (C10W6.LJIL(user)) {
            ArrayList arrayList = new ArrayList();
            CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
            if (cardEntiesInfo != null) {
                arrayList.addAll(C10RI.LIZJ(cardEntiesInfo.cardEntries, cardEntiesInfo.displayCardIds));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        List<CardEntry> list = user.cardEntries;
        if (list != null) {
            arrayList2.addAll(list);
        }
        return arrayList2;
    }

    public static boolean LJII(int i, User user) {
        List<CardEntry> listLIZ = C192373107s.LIZ(user);
        if (listLIZ == null) {
            return false;
        }
        for (CardEntry cardEntry : listLIZ) {
            if (cardEntry != null && cardEntry.type == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIIIIZZ(int i, User user) {
        List<CardEntry> listLIZIZ = C192373107s.LIZIZ(user);
        if (listLIZIZ == null) {
            return false;
        }
        for (CardEntry cardEntry : listLIZIZ) {
            if (cardEntry != null && cardEntry.type == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJI(int i, C19408410pj c19408410pj) {
        if (this.LIZ.get(i) == null) {
            return false;
        }
        try {
            if (!this.LIZ.get(i).LJIIIIZZ()) {
                return false;
            }
            if (!CardEntryAbilityControlWhiteList.LIZ(CardEntryAbility.HIDE_CARD, i, null, null)) {
                return true;
            }
            PandaLog.LIZLLL("CardEntry", "CardID = " + i + " 能力HIDE_CARD被管控了");
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.pro262", "iscarneerem", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return true;
        }
    }

    public final InterfaceC19408910po LJ(int i, C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        IProfileCardEntryView cardEntryViewImplA = ((AbstractC19412610qP) iProfileCardEntryView).getCardEntryViewImplA();
        if (this.LIZ.get(i) == null) {
            return C10QP.a.LIZJ(c19408410pj, cardEntryViewImplA, fragmentActivity);
        }
        return this.LIZ.get(i).LIZJ(c19408410pj, cardEntryViewImplA, fragmentActivity);
    }
}
