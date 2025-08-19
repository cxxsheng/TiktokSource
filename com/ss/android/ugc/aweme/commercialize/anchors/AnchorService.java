package com.ss.android.ugc.aweme.commercialize.anchors;

import X.AbstractC1080320e6t;
import X.C1069440dpL;
import X.C14BM;
import X.C14BN;
import X.C1541660q6z;
import X.C1550360qL1;
import X.C1550650qLU;
import X.C1553870qQg;
import X.C1554000qQt;
import X.C1554480qRf;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C21286718By;
import X.C21629519e6;
import X.InterfaceC1557730qWu;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.anchors.settings.AdAnchorPopupStyleOptExp;
import com.ss.android.ugc.aweme.commercialize.anchors.settings.AdAnchorPopupStyleOptReverseExp;
import com.ss.android.ugc.aweme.commercialize.anchors.settings.AdAnchorPreloadData;
import com.ss.android.ugc.aweme.commercialize.anchors.settings.FeedAnchorLargeScreenCompatRotateCloseLandPageExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AnchorService implements InterfaceC1557730qWu {
    public static final C21286718By Companion = new Object() { // from class: X.18By
    };

    private final boolean gamePromoteAdIdSwitch() {
        try {
            Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_cooperation_partner_center_ad_id_config", Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
            return ((Boolean) liveSettingValue).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.anc7", "gapro6adidsw", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean canShowAdConvertTag(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AdConvertCommentModel adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme);
        if (adConvertCommentModelLIZ != null) {
            return adConvertCommentModelLIZ.getShowConvertFeedbackTag();
        }
        return false;
    }

    @Override // X.InterfaceC1557730qWu
    public Map<String, Object> getAnchorBridges(Object obj) {
        IESJsBridge iESJsBridge;
        if (obj instanceof IESJsBridge) {
            iESJsBridge = (IESJsBridge) obj;
        } else {
            iESJsBridge = null;
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getAnchorInfo", new C1069440dpL(iESJsBridge)));
    }

    private final String getAnchorId(Aweme aweme) {
        String str;
        String id;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            str = commonAnchorBasicInfoStruct.id;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return id;
    }

    private final String getAnchorInfoExtra(Aweme aweme) {
        String str;
        String extra;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            str = commonAnchorBasicInfoStruct.extra;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            extra = anchorInfo.getExtra();
        } else {
            extra = null;
        }
        if (TextUtils.isEmpty(extra)) {
            return null;
        }
        return extra;
    }

    private final String getAnchorOpenUrl(Aweme aweme) {
        String str;
        String openUrl;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        if (TextUtils.isEmpty(openUrl)) {
            return null;
        }
        return openUrl;
    }

    private final boolean isChattingMessageUri(String str) {
        String host;
        String host2;
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String path = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!StringsKt__StringsJVMKt.equals("chatting", host, true)) {
            if (uri != null) {
                host2 = uri.getHost();
            } else {
                host2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals("chat", host2, true)) {
                return false;
            }
        }
        if (uri != null) {
            path = uri.getPath();
        }
        if (!StringsKt__StringsJVMKt.equals("/message", path, true)) {
            return false;
        }
        return true;
    }

    private final boolean needAppendEnterpriseTabExtraFromSchema(PoiStruct poiStruct, AnchorInfo anchorInfo) {
        String logExtra;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        boolean zAreEqual = false;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && poiAnchorInfoExtra.getBizType() == 1) {
            return true;
        }
        if (anchorInfo == null || (logExtra = anchorInfo.getLogExtra()) == null || logExtra.length() == 0) {
            return false;
        }
        try {
            zAreEqual = Intrinsics.areEqual(new JSONObject(logExtra).optString("params_for_special"), "enterprise");
            return zAreEqual;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.anc7", "neeapent5tabexfsc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zAreEqual;
        }
    }

    public final void handleStartChatResult(Aweme aweme, String str) {
        String id;
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdSourceType() == 1) {
                return;
            }
            Integer numValueOf = null;
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("chat", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
            c19818112ZcLJ.LIZLLL("message_anchor", "refer");
            String groupIdForMob = aweme.getGroupIdForMob();
            String str2 = "";
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            c19818112ZcLJ.LIZJ(authorUid, "author_id");
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (id = anchorInfo.getId()) != null) {
                str2 = id;
            }
            c19818112ZcLJ.LIZJ(str2, "anchor_id");
            c19818112ZcLJ.LIZJ("consult", "anchor_type");
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getStock_type());
            }
            c19818112ZcLJ.LIZJ(numValueOf, "stock_type");
            c19818112ZcLJ.LIZJ(str, "enter_from");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String appendAdParamsForUrl(java.lang.String r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r7 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r0 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r6 = r0.parse(r8)
            if (r6 == 0) goto L8d
            java.lang.String r1 = r6.getAppId()
            java.lang.String r0 = "ttacffda4233d51d45"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8d
            r5 = 0
            if (r9 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r4 == 0) goto L8b
            java.lang.Long r0 = r4.getAdId()
        L26:
            java.lang.String r2 = ""
            if (r0 != 0) goto L81
            r1 = r2
        L2b:
            java.lang.String r0 = "ad_plan_id"
            r3.put(r0, r1)
            if (r9 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
        L36:
            boolean r0 = X.C193I.LJI(r5)
            if (r0 == 0) goto L75
            java.lang.String r1 = "dou_plus"
        L3e:
            java.lang.String r0 = "is_other_channel"
            r3.put(r0, r1)
            if (r4 == 0) goto L4c
            java.lang.String r0 = r4.getCreativeIdStr()
            if (r0 == 0) goto L4c
            r2 = r0
        L4c:
            java.lang.String r0 = "ad_value"
            r3.put(r0, r2)
            java.util.Map r0 = r6.getStartPageQuery()
            if (r0 == 0) goto L5a
            r3.putAll(r0)
        L5a:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder r1 = new com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder
            r1.<init>(r8)
            java.lang.String r0 = r6.getStartPagePath()
            if (r0 == 0) goto L68
            r1.startPageAndQuery(r0, r3)
        L68:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r1.build()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.toSchema()
            if (r0 == 0) goto L8d
            return r0
        L75:
            boolean r0 = X.C193I.LJFF(r9)
            if (r0 == 0) goto L7e
            java.lang.String r1 = "effective_ad"
            goto L3e
        L7e:
            java.lang.String r1 = "natural"
            goto L3e
        L81:
            java.lang.Long r0 = r4.getAdId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            goto L2b
        L8a:
            r4 = r5
        L8b:
            r0 = r5
            goto L26
        L8d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchors.AnchorService.appendAdParamsForUrl(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    @Override // X.InterfaceC1557730qWu
    public void logGamePromoteMonitor(String event, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String id;
        String authorUid;
        String aid;
        String id2;
        String logExtra;
        String creativeIdStr;
        Long adId;
        Object obj;
        Long adId2;
        Integer numValueOf;
        Integer numValueOf2;
        String requestId;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        Intrinsics.checkNotNullParameter(event, "event");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer numValueOf3 = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            String str = "";
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
                id = "";
            }
            linkedHashMap.put("game_id", id);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            linkedHashMap.put("promote_id", authorUid);
            linkedHashMap.put("btn_type", "promote_icon");
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            linkedHashMap.put("video_id", aid);
            if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (id2 = anchorInfo.getId()) == null) {
                id2 = "";
            }
            linkedHashMap.put("video_anchor_id", id2);
            linkedHashMap.put("enter_from_merge", "homepage_hot");
            linkedHashMap.put("is_other_channel", "effective_ad");
            if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                logExtra = "";
            }
            linkedHashMap.put("log_extra", logExtra);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            linkedHashMap.put("value", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adId = awemeRawAdLIZIZ2.getAdId();
            } else {
                adId = null;
            }
            linkedHashMap.put("ad_plan_id", String.valueOf(adId));
            linkedHashMap.put("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme)));
            boolean z = false;
            if (aweme != null && aweme.isAd()) {
                z = true;
            }
            String str2 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_ads", obj);
            if (awemeRawAdLIZIZ != null) {
                adId2 = awemeRawAdLIZIZ.getAdId();
            } else {
                adId2 = null;
            }
            linkedHashMap.put("ad_id", String.valueOf(adId2));
            if (awemeRawAdLIZIZ != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getAdSourceType());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("ad_source_type", String.valueOf(numValueOf));
            if (awemeRawAdLIZIZ != null) {
                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ.getStock_type());
            } else {
                numValueOf2 = null;
            }
            linkedHashMap.put("stock_type", String.valueOf(numValueOf2));
            if (awemeRawAdLIZIZ != null) {
                numValueOf3 = Integer.valueOf(awemeRawAdLIZIZ.getOriginalSystemOrigin());
            }
            linkedHashMap.put("original_system_origin", String.valueOf(numValueOf3));
            if (!CommonAdDataBaseUtils.LJJJJL(aweme)) {
                str2 = "0";
            }
            linkedHashMap.put("if_dou", str2);
            if (aweme != null && (requestId = aweme.getRequestId()) != null) {
                str = requestId;
            }
            linkedHashMap.put("request_id", str);
            gameCPService.LLLLLLLZIL(1, event, linkedHashMap, true);
        }
    }

    private final boolean isGameCpSchema(Activity activity, Aweme aweme, String str) {
        String openUrl;
        String str2 = str;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                openUrl = anchorInfo.getOpenUrl();
            } else {
                openUrl = null;
            }
            if (iLiveOuterServiceLLLLLLIL.LLJJIJI(openUrl)) {
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String anchorOpenUrl = getAnchorOpenUrl(aweme);
                if (anchorOpenUrl == null) {
                    anchorOpenUrl = "";
                }
                String anchorInfoExtra = getAnchorInfoExtra(aweme);
                if (anchorInfoExtra == null) {
                    anchorInfoExtra = "";
                }
                String anchorId = getAnchorId(aweme);
                if (anchorId != null) {
                    str3 = anchorId;
                }
                iLiveOuterServiceLLLLLLIL.LJLJJI(activity, aweme, str2, anchorOpenUrl, anchorInfoExtra, str3, "click_comment", "click_comment_top");
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v87, types: [T, com.ss.android.ugc.aweme.compat.nullable.Observer] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
    /* JADX WARN: Type inference failed for: r1v38 */
    @Override // X.InterfaceC1557730qWu
    public boolean openLynxPage(final Context context, String str, Aweme aweme) {
        final Bundle bundleLIZIZ;
        String str2;
        String extra;
        String strOptString;
        String strOptString2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        final Activity activity;
        Activity activity2;
        C1673830tYA<Boolean> c1673830tYA;
        IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
        ?? r1;
        C14BN c14bnLIZ;
        C1553870qQg c1553870qQgLIZIZ;
        String string = str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null || string == null || string.length() == 0) {
            return false;
        }
        Uri uriBuild = Uri.parse(string);
        if (uriBuild.getBooleanQueryParameter("commerce_anchor", false)) {
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null && (c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(aweme)) != null) {
                bundleLIZIZ = c1553870qQgLIZIZ.LIZIZ();
            } else {
                bundleLIZIZ = null;
            }
            IBridgeMethodProvider iBridgeMethodProvider = new IBridgeMethodProvider() { // from class: X.0pM1
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C1512530pM0(providerFactory));
                    return arrayList;
                }
            };
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerWeakHolder(Aweme.class, aweme);
            JSONObject jSONObject = new JSONObject();
            if (((Boolean) AdAnchorPreloadData.LIZ.getValue()).booleanValue()) {
                try {
                    CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                    if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                        str2 = commonAnchorBasicInfoStruct.extra;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2) && (strOptString2 = new JSONObject(str2).optString("extra_info")) != null && (jSONObject = new JSONObject(strOptString2).optJSONObject("preload_pages")) == null) {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.length() == 0) {
                        AnchorInfo anchorInfo = aweme.getAnchorInfo();
                        if (anchorInfo != null) {
                            extra = anchorInfo.getExtra();
                        } else {
                            extra = null;
                        }
                        if (!TextUtils.isEmpty(extra) && (strOptString = new JSONObject(extra).optString("extra_info")) != null && (jSONObject = new JSONObject(strOptString).optJSONObject("preload_pages")) == null) {
                            jSONObject = new JSONObject();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.anc7", "openLynxPage", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
            }
            boolean booleanQueryParameter = uriBuild.getBooleanQueryParameter("is_phone_big_screen", false);
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            boolean z = context instanceof Activity;
            if (z) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (booleanQueryParameter && activity != null && IPadMultiScreenDelegate.INSTANCE.LJIIJ(activity)) {
                String string2 = uriBuild.buildUpon().appendQueryParameter("fullscreen", ProfileManager.VERSION).appendQueryParameter("is_break_point_container", ProfileManager.VERSION).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C1554480qRf c1554480qRf = new C1554480qRf(new C1554000qQt(null, null, string2), (String) null, (String) null);
                RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(string2, new ContainerFragmentStrategy() { // from class: com.ss.android.ugc.aweme.commercialize.anchors.AnchorService$openLynxPage$builder$1
                    @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Activity getContext() {
                        return activity;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return activity;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
                    public final C1541660q6z getFragmentDelegate() {
                        return new C1541660q6z() { // from class: X.0qLj
                            @Override // X.C1541660q6z
                            public final void LJI(View view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v90);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
                                }
                            }
                        };
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
                    public final void replaceFragment(AbsFragment fragment) {
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Context context2 = context;
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            IPadMultiScreenDelegate.INSTANCE.LJJIJ(fragmentActivity, "ad_anchor_land_page_split_container", 0, new ALambdaS862S0100000_31(fragment, 311));
                        }
                    }
                });
                rifleLoaderBuilderWith.params(bundleLIZIZ);
                rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.16W1
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadSuccess(IKitViewService iKitViewService) {
                        LynxView lynxView;
                        super.onLoadSuccess(iKitViewService);
                        int iLIZ = IECSplitService.LIZ.getInstance().LIZ();
                        View viewRealView = null;
                        if (iKitViewService != null) {
                            viewRealView = iKitViewService.realView();
                        }
                        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                            lynxView.updateScreenMetrics(iLIZ, ScreenUtils.getScreenHeight(context));
                        }
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageUpdate(IKitViewService iKitViewService) {
                        LynxView lynxView;
                        super.onPageUpdate(iKitViewService);
                        int iLIZ = IECSplitService.LIZ.getInstance().LIZ();
                        View viewRealView = null;
                        if (iKitViewService != null) {
                            viewRealView = iKitViewService.realView();
                        }
                        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                            lynxView.updateScreenMetrics(iLIZ, ScreenUtils.getScreenHeight(context));
                        }
                    }
                });
                rifleLoaderBuilderWith.bridgeMethodProvider(iBridgeMethodProvider);
                rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.19KL
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
                    public final void onClosed() {
                        FragmentActivity fragmentActivity;
                        Context context2 = context;
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                            if (Intrinsics.areEqual("ad_anchor_land_page_split_container", iPadMultiScreenDelegate.LJJIIZI(fragmentActivity))) {
                                iPadMultiScreenDelegate.LIZJ(fragmentActivity, true, null, null);
                            }
                        }
                    }
                };
                rifleLoaderBuilderWith.LJ = contextProviderFactory;
                rifleLoaderBuilderWith.LJJIIJZLJL = "commerce_anchor_page";
                rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qKp
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        String host = uri.getHost();
                        String string3 = null;
                        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "anchor", false, 2, (Object) null)) {
                            Bundle bundle = bundleLIZIZ;
                            if (bundle != null) {
                                string3 = bundle.getString("preload_channel_name");
                            }
                            C1569840qqR c1569840qqRLIZ = C1555370qT6.LIZ(string3);
                            if (c1569840qqRLIZ != null) {
                                c1569840qqRLIZ.LJIIIIZZ("anchor_page_opened");
                            }
                        }
                    }
                });
                rifleLoaderBuilderWith.lynxGlobalPropsMap(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preload_pages", jSONObject), TuplesKt.to("show_convert_feedback_tag", Boolean.valueOf(canShowAdConvertTag(aweme)))));
                C1550650qLU c1550650qLU = new C1550650qLU(context);
                c1550650qLU.LJIIJ = rifleLoaderBuilderWith;
                c1550650qLU.LIZJ = bundleLIZIZ;
                c1550650qLU.LIZIZ = string2;
                c1550650qLU.LJ = c1554480qRf;
                IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ != null) {
                    iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
                    return true;
                }
                return true;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(string, "aweme://lynxview_popup", false, 2, null)) {
                final Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(context, 440));
                if (((Boolean) AdAnchorPopupStyleOptReverseExp.LIZ.getValue()).booleanValue() && uriBuild.getBooleanQueryParameter("view_page_with_video_playing", false)) {
                    Intrinsics.checkNotNull(uriBuild);
                    uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uriBuild, "view_page_with_video_playing");
                } else if (((Boolean) AdAnchorPopupStyleOptExp.LIZ.getValue()).booleanValue() && C21629519e6.LJJLIIJ(aweme) && !uriBuild.getBooleanQueryParameter("view_page_with_video_playing", false)) {
                    Intrinsics.checkNotNull(uriBuild);
                    uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uriBuild, "view_page_with_video_playing").buildUpon().appendQueryParameter("view_page_with_video_playing", ProfileManager.VERSION).appendQueryParameter("disable_control_feed_video", ProfileManager.VERSION).build();
                }
                final String queryParameter = uriBuild.getQueryParameter("height_percent");
                final boolean booleanQueryParameter2 = uriBuild.getBooleanQueryParameter("view_page_with_video_playing", false);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                if (z) {
                    activity2 = (Activity) context;
                } else {
                    activity2 = null;
                }
                if (booleanQueryParameter && activity2 != null && ((Boolean) FeedAnchorLargeScreenCompatRotateCloseLandPageExp.LIZ.getValue()).booleanValue() && (iPadCommonServiceDelegate.isPad() || (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 1))) {
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    BreakPointConfig breakPointConfig = new BreakPointConfig(activity2);
                    OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.19KI
                        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                        public final void onChange(BreakPointUpdate breakPointUpdate) {
                            Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                            Ref.ObjectRef<Observer<BreakPointUpdate>> objectRef3 = objectRef2;
                            Observer<BreakPointUpdate> observer = objectRef3.element;
                            if (observer != null) {
                                DuxWindowAdaptManager.INSTANCE.getClass();
                                DuxWindowAdaptManager.LJIJ(observer);
                                objectRef3.element = null;
                            }
                            IRifleContainerPopUpHandler iRifleContainerPopUpHandler = objectRef.element;
                            if (iRifleContainerPopUpHandler != null) {
                                iRifleContainerPopUpHandler.dismiss();
                            }
                            objectRef.element = null;
                        }
                    };
                    duxWindowAdaptManager.getClass();
                    objectRef2.element = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
                }
                if (booleanQueryParameter2) {
                    Intrinsics.checkNotNull(uriBuild);
                    uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uriBuild, "mask_color");
                }
                Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                if (booleanQueryParameter && iPadCommonServiceDelegate.isPad() && !iPadCommonServiceDelegate.LIZIZ()) {
                    builderBuildUpon.appendQueryParameter("is_vertical_pad", ProfileManager.VERSION);
                }
                String string3 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                C1554480qRf c1554480qRf2 = new C1554480qRf(new C1554000qQt(null, null, string3), (String) null, (String) null);
                RifleLoaderBuilder rifleLoaderBuilderWith2 = Rifle.Companion.with(string3, new ContainerPopUpStrategy() { // from class: X.0qjG
                    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return context;
                    }
                });
                rifleLoaderBuilderWith2.params(bundleLIZIZ);
                rifleLoaderBuilderWith2.LJIILL = new OnContainerCloseCallback() { // from class: X.0cx2
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
                    public final void onClosed() {
                        AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                    }
                };
                rifleLoaderBuilderWith2.bridgeMethodProvider(iBridgeMethodProvider);
                rifleLoaderBuilderWith2.LJ = contextProviderFactory;
                rifleLoaderBuilderWith2.LJJIIJZLJL = "commerce_anchor_page";
                rifleLoaderBuilderWith2.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qKq
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        String host = uri.getHost();
                        String string4 = null;
                        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "anchor", false, 2, (Object) null)) {
                            Bundle bundle = bundleLIZIZ;
                            if (bundle != null) {
                                string4 = bundle.getString("preload_channel_name");
                            }
                            C1569840qqR c1569840qqRLIZ = C1555370qT6.LIZ(string4);
                            if (c1569840qqRLIZ != null) {
                                c1569840qqRLIZ.LJIIIIZZ("anchor_page_opened");
                            }
                        }
                    }
                });
                rifleLoaderBuilderWith2.lynxGlobalPropsMap(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preload_pages", jSONObject), TuplesKt.to("show_convert_feedback_tag", Boolean.valueOf(canShowAdConvertTag(aweme)))));
                final Ref.IntRef intRef = new Ref.IntRef();
                C1550650qLU c1550650qLU2 = new C1550650qLU(context);
                c1550650qLU2.LJIIJ = rifleLoaderBuilderWith2;
                c1550650qLU2.LIZJ = bundleLIZIZ;
                c1550650qLU2.LIZIZ = string3;
                c1550650qLU2.LJ = c1554480qRf2;
                AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
                if ((context instanceof FragmentActivity) && (c14bnLIZ = C14BM.LIZ((FragmentActivity) context)) != null) {
                    c1673830tYA = c14bnLIZ.a;
                } else {
                    c1673830tYA = null;
                }
                IAdContainerService iAdContainerServiceLIZIZ2 = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ2 != null) {
                    iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ2.LJIJJLI(c1550650qLU2);
                } else {
                    iRifleContainerHandlerLJIJJLI = null;
                }
                if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerPopUpHandler) {
                    r1 = (IRifleContainerPopUpHandler) iRifleContainerHandlerLJIJJLI;
                } else {
                    r1 = 0;
                }
                objectRef.element = r1;
                if (r1 != 0) {
                    final C1673830tYA<Boolean> c1673830tYA2 = c1673830tYA;
                    r1.show(new AbstractC1080320e6t() { // from class: X.0e6s
                        @Override // X.AbstractC1080320e6t
                        public final BottomSheetBehavior.BottomSheetCallback LIZ() {
                            final boolean z2 = booleanQueryParameter2;
                            final Ref.IntRef intRef2 = intRef;
                            final Lazy<AdFeedPlayerVM> lazy2 = lazy;
                            return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e6r
                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onStateChanged(View bottomSheet, int i) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    if (i == 5) {
                                        AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onSlide(View bottomSheet, float f) {
                                    int i;
                                    QLiveData<Pair<Float, Float>> qLiveData;
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    if (z2 && (i = intRef2.element) > 0 && f <= 0.0f) {
                                        float f2 = i * (f + 1.0f);
                                        AdFeedPlayerVM value = lazy2.getValue();
                                        if (value != null && (qLiveData = value.y) != null) {
                                            qLiveData.postValue(new Pair<>(Float.valueOf(f2), Float.valueOf(intRef2.element)));
                                        }
                                    }
                                }
                            };
                        }

                        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onClose(IBulletUIComponent component) {
                            QLiveData<Boolean> qLiveData;
                            Intrinsics.checkNotNullParameter(component, "component");
                            C1673830tYA<Boolean> c1673830tYA3 = c1673830tYA2;
                            if (c1673830tYA3 != null) {
                                c1673830tYA3.postValue(Boolean.FALSE);
                            }
                            AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                            Ref.ObjectRef<Observer<BreakPointUpdate>> objectRef3 = objectRef2;
                            Observer<BreakPointUpdate> observer = objectRef3.element;
                            if (observer != null) {
                                DuxWindowAdaptManager.INSTANCE.getClass();
                                DuxWindowAdaptManager.LJIJ(observer);
                                objectRef3.element = null;
                            }
                            objectRef.element = null;
                            if (booleanQueryParameter2) {
                                AdFeedPlayerVM value = lazy.getValue();
                                if (value != null && (qLiveData = value.A) != null) {
                                    qLiveData.postValue(Boolean.TRUE);
                                }
                                intRef.element = 0;
                            }
                        }

                        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onOpen(IBulletUIComponent component) {
                            AdFeedPlayerVM value;
                            QLiveData<Float> qLiveData;
                            Integer intOrNull;
                            Intrinsics.checkNotNullParameter(component, "component");
                            C1673830tYA<Boolean> c1673830tYA3 = c1673830tYA2;
                            if (c1673830tYA3 != null) {
                                c1673830tYA3.postValue(Boolean.TRUE);
                            }
                            if (booleanQueryParameter2) {
                                String str3 = queryParameter;
                                if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                                    Ref.IntRef intRef2 = intRef;
                                    Context context2 = context;
                                    intRef2.element = (int) ((intOrNull.intValue() / 100.0f) * (UIUtils.getScreenHeight(context2) - UIUtils.getStatusBarHeight(context2)));
                                }
                                if (intRef.element > 0 && (value = lazy.getValue()) != null && (qLiveData = value.z) != null) {
                                    qLiveData.postValue(Float.valueOf(intRef.element));
                                }
                            }
                        }
                    });
                }
                if (!booleanQueryParameter2) {
                    AnchorsServiceImpl.LIZ().tryPauseVideo("homepage_hot");
                    return true;
                }
                return true;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(string, "aweme://lynxview", false, 2, null)) {
                if (booleanQueryParameter && iPadCommonServiceDelegate.isPad() && !iPadCommonServiceDelegate.LIZIZ()) {
                    string = uriBuild.buildUpon().appendQueryParameter("is_vertical_pad", ProfileManager.VERSION).build().toString();
                }
                Intrinsics.checkNotNull(string);
                C1554480qRf c1554480qRf3 = new C1554480qRf(new C1554000qQt(null, null, string), (String) null, (String) null);
                IAdContainerService iAdContainerServiceLIZIZ3 = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ3 != null) {
                    C1550360qL1 c1550360qL1 = new C1550360qL1(context);
                    c1550360qL1.LJFF = contextProviderFactory;
                    c1550360qL1.LIZIZ = string;
                    c1550360qL1.LIZJ = bundleLIZIZ;
                    c1550360qL1.LJ = c1554480qRf3;
                    c1550360qL1.LIZLLL = "commerce_anchor";
                    c1550360qL1.LJI = iBridgeMethodProvider;
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show_convert_feedback_tag", Boolean.valueOf(canShowAdConvertTag(aweme))));
                    Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
                    c1550360qL1.LJIJI = mapMutableMapOf;
                    iAdContainerServiceLIZIZ3.LJIJJLI(c1550360qL1);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean openProfileWithIM(android.content.Context r87, com.ss.android.ugc.aweme.feed.model.Aweme r88, boolean r89, java.lang.String r90, java.lang.String r91) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchors.AnchorService.openProfileWithIM(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a9 A[RETURN] */
    @Override // X.InterfaceC1557730qWu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openSchema(android.app.Activity r27, com.ss.android.ugc.aweme.feed.model.Aweme r28, java.lang.String r29, java.lang.Boolean r30, java.util.HashMap<java.lang.String, java.lang.String> r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchors.AnchorService.openSchema(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.Boolean, java.util.HashMap):void");
    }
}
