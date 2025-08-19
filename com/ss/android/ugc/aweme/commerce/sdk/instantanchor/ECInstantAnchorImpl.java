package com.ss.android.ugc.aweme.commerce.sdk.instantanchor;

import X.C1025120cfr;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1027860ckH;
import X.C1029030cmA;
import X.C1033390ctC;
import X.C1328480kZ9;
import X.C946520ad5;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.settings.ECInstantAnchorAddressInfoOpt;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS3S1600000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECInstantAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile ECInstantAnchorImpl c;
    public AnchorInfo a;
    public C1029030cmA b;

    public static ECInstantAnchorImpl LIZJ() {
        if (c == null) {
            synchronized (ECInstantAnchorImpl.class) {
                if (c == null) {
                    c = new ECInstantAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE();
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return new InterfaceC21639419fh() { // from class: X.0cmh
            @Override // X.InterfaceC21639419fh
            public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            }

            @Override // X.InterfaceC21639419fh
            public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
                this.a.LJIIIZ(commonAnchorInfo, anchorView, videoItemParams.getAweme(), videoItemParams.getEventType());
            }
        };
    }

    public static Map LIZLLL(View view) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c70244.d157198", pageFinderVia);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZJ(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        if (ABManager.getInstance().getIntValue(true, "ec_instant_anchor_new_ui_enable", 31744, 0) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            InstantAnchorInfoCache.LIZ.remove(aid);
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS855S0100000_24(c1025120cfr, 431));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIIZZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        TypeIntrinsics.asMutableCollection(InstantAnchorInfoCache.LIZLLL).remove(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        String aid;
        C1029030cmA c1029030cmA;
        String aid2;
        String extra;
        AnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AnchorInfo anchorInfoLIZJ = InstantAnchorInfoCache.LIZJ(aid);
        this.a = anchorInfoLIZJ;
        if (anchorInfoLIZJ == null) {
            if (aweme != null) {
                anchorInfo = aweme.getAnchorInfo();
            } else {
                anchorInfo = null;
            }
            this.a = anchorInfo;
        }
        AnchorInfo anchorInfo2 = this.a;
        if (anchorInfo2 != null && (extra = anchorInfo2.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cmn
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ins12.eci2", "oancbi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            c1029030cmA = null;
        }
        this.b = c1029030cmA;
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            InstantAnchorInfoCache.LIZLLL.add(aid2);
        }
    }

    public final void LJIIIZ(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, View view, Aweme aweme, String str) {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String strLJFF;
        Long lLJI;
        String str2;
        String requestId;
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = str;
        String logExtra = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LIZLLL(view);
        C1029030cmA c1029030cmA = this.b;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.b;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE());
        C1029030cmA c1029030cmA3 = this.b;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA4 = this.b;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
        if (anchorTextInfo == null || (str2 = anchorTextInfo.content) == null) {
            str2 = "";
        }
        c1027860ckH.LJJIJIIJIL = str2;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        AnchorInfo anchorInfo = this.a;
        if (anchorInfo != null) {
            logExtra = anchorInfo.getLogExtra();
        }
        c1027860ckH.LJLJJL = logExtra;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135 A[Catch: Exception -> 0x014f, TryCatch #0 {Exception -> 0x014f, blocks: (B:45:0x00ea, B:49:0x00f2, B:50:0x00f6, B:54:0x00fe, B:55:0x0102, B:59:0x010a, B:61:0x0110, B:63:0x0116, B:64:0x0120, B:66:0x0126, B:67:0x012a, B:69:0x0135, B:70:0x0139, B:72:0x0140, B:73:0x0144, B:44:0x00e6), top: B:127:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0140 A[Catch: Exception -> 0x014f, TryCatch #0 {Exception -> 0x014f, blocks: (B:45:0x00ea, B:49:0x00f2, B:50:0x00f6, B:54:0x00fe, B:55:0x0102, B:59:0x010a, B:61:0x0110, B:63:0x0116, B:64:0x0120, B:66:0x0126, B:67:0x012a, B:69:0x0135, B:70:0x0139, B:72:0x0140, B:73:0x0144, B:44:0x00e6), top: B:127:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cc  */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(android.view.View r21, com.ss.android.ugc.aweme.feed.model.VideoItemParams r22, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r23, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.instantanchor.ECInstantAnchorImpl.LJFF(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) throws JSONException {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        Long lLJI;
        String aid2;
        String authorUid2;
        Integer numValueOf2;
        String strLJ2;
        String strLJIIIIZZ2;
        String requestId2;
        String strLJFF2;
        Long lLJI2;
        Integer numLIZ;
        String str;
        AnchorInfo anchorInfo;
        String extra;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        String str2;
        String strOptString;
        JSONObject jSONObjectOrNull;
        InterfaceC21562519Ka interfaceC21562519Ka;
        C1033390ctC c1033390ctCLLLIIII;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        ALog.d("ECInstantAnchorImpl", "ec instant anchor show");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = eventType;
        String aid3 = null;
        c1029030cmA = null;
        c1029030cmA = null;
        c1029030cmA = null;
        C1029030cmA c1029030cmA = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LIZLLL(anchorView);
        C1029030cmA c1029030cmA2 = this.b;
        if (c1029030cmA2 != null) {
            strLJ = c1029030cmA2.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA3 = this.b;
        if (c1029030cmA3 != null) {
            strLJIIIIZZ = c1029030cmA3.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.EC_INSTANT_ANCHOR;
        c1027860ckH.LJJJJIZL = Integer.valueOf(anchorBusinessType.getTYPE());
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA4 = this.b;
        if (c1029030cmA4 != null) {
            strLJFF = c1029030cmA4.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA5 = this.b;
        if (c1029030cmA5 != null) {
            lLJI = c1029030cmA5.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
        ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH2 = new C1027860ckH();
        c1027860ckH2.LJ = eventType;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        c1027860ckH2.LJFF = aid2;
        if (aweme != null) {
            authorUid2 = aweme.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        c1027860ckH2.LJI = authorUid2;
        if (aweme != null) {
            numValueOf2 = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        c1027860ckH2.LJIILLIIL = numValueOf2;
        c1027860ckH2.LJLILLLLZI = LIZLLL(anchorView);
        C1029030cmA c1029030cmA6 = this.b;
        if (c1029030cmA6 != null) {
            strLJ2 = c1029030cmA6.LJ();
        } else {
            strLJ2 = null;
        }
        c1027860ckH2.LJJII = strLJ2;
        C1029030cmA c1029030cmA7 = this.b;
        if (c1029030cmA7 != null) {
            strLJIIIIZZ2 = c1029030cmA7.LJIIIIZZ();
        } else {
            strLJIIIIZZ2 = null;
        }
        c1027860ckH2.LJLIL = strLJIIIIZZ2;
        c1027860ckH2.LJJJJIZL = Integer.valueOf(anchorBusinessType.getTYPE());
        if (aweme != null) {
            requestId2 = aweme.getRequestId();
        } else {
            requestId2 = null;
        }
        c1027860ckH2.LJJLIIIJ = requestId2;
        c1027860ckH2.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA8 = this.b;
        if (c1029030cmA8 != null) {
            strLJFF2 = c1029030cmA8.LJFF();
        } else {
            strLJFF2 = null;
        }
        c1027860ckH2.LJIIJJI = strLJFF2;
        C1029030cmA c1029030cmA9 = this.b;
        if (c1029030cmA9 != null) {
            lLJI2 = c1029030cmA9.LJI();
        } else {
            lLJI2 = null;
        }
        c1027860ckH2.LJIIL = lLJI2;
        iCommerceServiceLIZIZ2.logCommerceEvents("rd_check_product_entrance_show", c1027860ckH2);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) != null && (c1033390ctCLLLIIII = interfaceC21562519Ka.LLLIIII()) != null && c1033390ctCLLLIIII.LIZ) {
            LJIIIZ(commonAnchorInfo, anchorView, aweme, eventType);
        }
        if (((Boolean) ECInstantAnchorAddressInfoOpt.LIZ.getValue()).booleanValue()) {
            ALambdaS3S1600000_1 aLambdaS3S1600000_1 = new ALambdaS3S1600000_1(this, videoItemParams, commonAnchorInfo, mUiModuleBusinessScene, anchorView, aweme, eventType, 0);
            ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 429);
            if (aweme != null && (commonAnchorStruct2 = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null && (str2 = commonAnchorBasicInfoStruct2.extra) != null && (strOptString = C1027390cjW.LIZLLL(str2).optString("real_address")) != null && C1027390cjW.LIZ(strOptString) && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strOptString)) != null) {
                IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                if (iAddressService != null) {
                    iAddressService.setAddress(jSONObjectOrNull, 1, true, new IResultCallback() { // from class: X.0cmi
                        @Override // com.bytedance.android.shopping.api.address.IResultCallback
                        public final void onSuccess(JSONObject jSONObject) {
                            ALog.i("InstantAnchorInfoCache", "address from recommend, setAddress success");
                        }

                        @Override // com.bytedance.android.shopping.api.address.IResultCallback
                        public final void onFailed(int i, String str3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("address from recommend, setAddress failed, fail msg ");
                            sb.append(str3);
                            ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
                        }
                    }, null);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("address from recommend is null, extra is ");
            if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                str = commonAnchorBasicInfoStruct.extra;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(' ');
            ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cml
                    }.getType());
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ins4.ins11", "updateInstantAnchorV2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            InstantAnchorInfoCache.LIZ(anchorView, c1029030cmA, aweme, aLambdaS855S0100000_24, aLambdaS3S1600000_1);
            return;
        }
        C1029030cmA c1029030cmA10 = this.b;
        if (c1029030cmA10 == null || (numLIZ = c1029030cmA10.LIZ()) == null || numLIZ.intValue() != 1) {
            return;
        }
        if (aweme != null) {
            aid3 = aweme.getAid();
        }
        if (InstantAnchorInfoCache.LIZJ(aid3) != null) {
            return;
        }
        InstantAnchorInfoCache.LJ(aweme, anchorView, new ALambdaS3S1600000_1(this, videoItemParams, commonAnchorInfo, mUiModuleBusinessScene, anchorView, aweme, eventType, 1), new ALambdaS855S0100000_24(this, 430));
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }

    public final void LJIIIIZZ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, View view, Aweme aweme, String str) {
        String aid;
        String extra;
        C1029030cmA c1029030cmA;
        String aid2;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        Long lLJI;
        String logExtra;
        String strRelease;
        List<String> listLJIIIZ;
        List<String> listLJIIIZ2;
        String extra2;
        String str2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AnchorInfo anchorInfoLIZJ = InstantAnchorInfoCache.LIZJ(aid);
        if (anchorInfoLIZJ != null) {
            this.a = anchorInfoLIZJ;
            ALog.i("ECInstantAnchorImpl", "update anchor info from cache");
        }
        AnchorInfo anchorInfo = this.a;
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null && extra.length() != 0) {
            AnchorInfo anchorInfo2 = this.a;
            if (anchorInfo2 != null && (extra2 = anchorInfo2.getExtra()) != null) {
                try {
                    c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra2, new TypeToken<C1029030cmA>() { // from class: X.0cmm
                    }.getType());
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ins12.eci2", "hanciu", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            } else {
                c1029030cmA = null;
            }
            this.b = c1029030cmA;
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = str;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            c1027860ckH.LJFF = aid2;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1027860ckH.LJI = authorUid;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1027860ckH.LJIILLIIL = numValueOf;
            c1027860ckH.LJLILLLLZI = LIZLLL(view);
            C1029030cmA c1029030cmA2 = this.b;
            if (c1029030cmA2 != null) {
                strLJ = c1029030cmA2.LJ();
            } else {
                strLJ = null;
            }
            c1027860ckH.LJJII = strLJ;
            C1029030cmA c1029030cmA3 = this.b;
            if (c1029030cmA3 != null) {
                strLJIIIIZZ = c1029030cmA3.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            c1027860ckH.LJLIL = strLJIIIIZZ;
            c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE());
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            c1027860ckH.LJJLIIIJ = requestId;
            c1027860ckH.LJJIIJ = "video_cart_tag";
            C1029030cmA c1029030cmA4 = this.b;
            if (c1029030cmA4 != null) {
                strLJFF = c1029030cmA4.LJFF();
            } else {
                strLJFF = null;
            }
            c1027860ckH.LJIIJJI = strLJFF;
            C1029030cmA c1029030cmA5 = this.b;
            if (c1029030cmA5 != null) {
                lLJI = c1029030cmA5.LJI();
            } else {
                lLJI = null;
            }
            c1027860ckH.LJIIL = lLJI;
            AnchorInfo anchorInfo3 = this.a;
            if (anchorInfo3 != null) {
                logExtra = anchorInfo3.getLogExtra();
            } else {
                logExtra = null;
            }
            c1027860ckH.LJLJJL = logExtra;
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_with_subpid", c1027860ckH);
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr == null) {
                return;
            }
            AnchorInfo anchorInfo4 = this.a;
            if (anchorInfo4 != null) {
                strRelease = anchorInfo4.getSubDesc();
            } else {
                strRelease = null;
            }
            if (TextUtils.isEmpty(strRelease)) {
                C1029030cmA c1029030cmA6 = this.b;
                if (c1029030cmA6 != null && (listLJIIIZ2 = c1029030cmA6.LJIIIZ()) != null) {
                    strRelease = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIIZ2);
                } else {
                    strRelease = null;
                }
                C1029030cmA c1029030cmA7 = this.b;
                if (c1029030cmA7 != null && (listLJIIIZ = c1029030cmA7.LJIIIZ()) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIIZ, 1);
                }
                if (!TextUtils.isEmpty(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(" | ");
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            if (TextUtils.isEmpty(strRelease)) {
                return;
            }
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
            if (anchorTextInfo == null) {
                anchorTextInfo = new AnchorTextInfo();
            }
            anchorTextInfo.content = strRelease;
            ALog.i("ECInstantAnchorImpl", "锚点信息更新成功");
            InterfaceC21562519Ka interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class);
            if (interfaceC21562519Ka != null) {
                interfaceC21562519Ka.LJLIIL(anchorTextInfo, false);
                return;
            }
            return;
        }
        ALog.e("ECInstantAnchorImpl", "extra is empty, update failed");
    }
}
