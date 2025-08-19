package com.ss.android.ugc.aweme.comment.widgets.header;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C1028800cln;
import X.C1029030cmA;
import X.C1031970cqu;
import X.C1052020dNF;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.comment.abtest.ECInstantCommentBuryingOptAB;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS80S0100100_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class InstantCommentAnchorImpl implements ICommentAnchorService {
    public static volatile InstantCommentAnchorImpl LIZIZ;
    public C1029030cmA LIZ;

    public static InstantCommentAnchorImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (InstantCommentAnchorImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new InstantCommentAnchorImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.EC_INSTANT_ANCHOR;
    }

    public final Aweme LJIIJJI(C1031970cqu serviceParam) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            return C1052020dNF.LIZIZ(commentRoot);
        }
        return null;
    }

    public final Map<String, Object> LJIIL(C1031970cqu c1031970cqu) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(c1031970cqu.LJFF);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c88666.d18172", pageFinderVia);
    }

    public final String LJIILIIL(C1031970cqu serviceParam) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null) {
            return null;
        }
        return videoCommentPageParam.getEventType();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZLLL(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZJ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        Object next;
        String str;
        String strLJIILIIL;
        String strLJ;
        String strLJIIIIZZ;
        Integer numValueOf;
        String strLJFF;
        Long lLJI;
        String strJoinToString$default;
        List<String> listLJIIIZ;
        String strLJIILIIL2;
        String strLJ2;
        String strLJIIIIZZ2;
        String strLJFF2;
        Long lLJI2;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Aweme awemeLJIIJJI = LJIIJJI(serviceParam);
        C1029030cmA c1029030cmA = null;
        if (awemeLJIIJJI != null && (strLJIILIIL2 = LJIILIIL(serviceParam)) != null && ((Boolean) ECInstantCommentBuryingOptAB.LIZ.getValue()).booleanValue()) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = strLJIILIIL2;
            c1027860ckH.LJFF = awemeLJIIJJI.getAid();
            c1027860ckH.LJI = awemeLJIIJJI.getAuthorUid();
            c1027860ckH.LJIILLIIL = Integer.valueOf(awemeLJIIJJI.getFollowStatus());
            c1027860ckH.LJLILLLLZI = LJIIL(serviceParam);
            C1029030cmA c1029030cmA2 = this.LIZ;
            if (c1029030cmA2 != null) {
                strLJ2 = c1029030cmA2.LJ();
            } else {
                strLJ2 = null;
            }
            c1027860ckH.LJJII = strLJ2;
            C1029030cmA c1029030cmA3 = this.LIZ;
            if (c1029030cmA3 != null) {
                strLJIIIIZZ2 = c1029030cmA3.LJIIIIZZ();
            } else {
                strLJIIIIZZ2 = null;
            }
            c1027860ckH.LJLIL = strLJIIIIZZ2;
            c1027860ckH.LJJJJIZL = 13057;
            c1027860ckH.LJJLIIIJ = awemeLJIIJJI.getRequestId();
            c1027860ckH.LJJIIJ = "comment_cart_tag";
            C1029030cmA c1029030cmA4 = this.LIZ;
            if (c1029030cmA4 != null) {
                strLJFF2 = c1029030cmA4.LJFF();
            } else {
                strLJFF2 = null;
            }
            c1027860ckH.LJIIJJI = strLJFF2;
            C1029030cmA c1029030cmA5 = this.LIZ;
            if (c1029030cmA5 != null) {
                lLJI2 = c1029030cmA5.LJI();
            } else {
                lLJI2 = null;
            }
            c1027860ckH.LJIIL = lLJI2;
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
        }
        Aweme awemeLJIIJJI2 = LJIIJJI(serviceParam);
        if (awemeLJIIJJI2 != null && (strLJIILIIL = LJIILIIL(serviceParam)) != null) {
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH2 = new C1027860ckH();
            c1027860ckH2.LJ = strLJIILIIL;
            c1027860ckH2.LJFF = awemeLJIIJJI2.getAid();
            c1027860ckH2.LJI = awemeLJIIJJI2.getAuthorUid();
            c1027860ckH2.LJIILLIIL = Integer.valueOf(awemeLJIIJJI2.getFollowStatus());
            c1027860ckH2.LJLILLLLZI = LJIIL(serviceParam);
            C1029030cmA c1029030cmA6 = this.LIZ;
            if (c1029030cmA6 != null) {
                strLJ = c1029030cmA6.LJ();
            } else {
                strLJ = null;
            }
            c1027860ckH2.LJJII = strLJ;
            C1029030cmA c1029030cmA7 = this.LIZ;
            if (c1029030cmA7 != null) {
                strLJIIIIZZ = c1029030cmA7.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            c1027860ckH2.LJLIL = strLJIIIIZZ;
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
            } else {
                numValueOf = null;
            }
            c1027860ckH2.LJJJJIZL = numValueOf;
            C1029030cmA c1029030cmA8 = this.LIZ;
            if (c1029030cmA8 != null) {
                strLJFF = c1029030cmA8.LJFF();
            } else {
                strLJFF = null;
            }
            c1027860ckH2.LJIIJJI = strLJFF;
            c1027860ckH2.LJJIIJ = "comment_cart_tag";
            C1029030cmA c1029030cmA9 = this.LIZ;
            if (c1029030cmA9 != null) {
                lLJI = c1029030cmA9.LJI();
            } else {
                lLJI = null;
            }
            c1027860ckH2.LJIIL = lLJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            C1029030cmA c1029030cmA10 = this.LIZ;
            if (c1029030cmA10 != null && (listLJIIIZ = c1029030cmA10.LJIIIZ()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            sb.append(strJoinToString$default);
            sb.append(']');
            c1027860ckH2.LJJIJIIJIL = StringBuilderCache.release(sb);
            c1027860ckH2.LJJLIIIJ = awemeLJIIJJI2.getRequestId();
            iCommerceServiceLIZIZ2.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH2);
        }
        List<AnchorSceneInfo> list = anchorInfo.anchorSceneInfoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorSceneInfo) next).sceneType == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
            if (anchorSceneInfo != null && (str = anchorSceneInfo.extra) != null) {
                try {
                    c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<C1029030cmA>() { // from class: X.0clo
                    }.getType());
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.ins16", "oancs", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        }
        this.LIZ = c1029030cmA;
        C1028800cln.LJ(serviceParam, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) throws JSONException {
        Context context;
        String strLJIILIIL;
        String openUrl;
        int adType;
        String strLJ;
        Long creativeId;
        String strLJIILIIL2;
        String strLJ2;
        String strLJIIIIZZ;
        Integer type;
        String strLJFF;
        Long lLJI;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        Aweme awemeLJIIJJI = LJIIJJI(serviceParam);
        if (awemeLJIIJJI == null || (context = serviceParam.LIZIZ) == null || (strLJIILIIL = LJIILIIL(serviceParam)) == null) {
            return false;
        }
        AnchorInfo instantAnchorInfoCache = C1027220cjF.LIZIZ().getInstantAnchorInfoCache(awemeLJIIJJI.getAid());
        if (instantAnchorInfoCache == null) {
            instantAnchorInfoCache = awemeLJIIJJI.getAnchorInfo();
        }
        Aweme awemeLJIIJJI2 = LJIIJJI(serviceParam);
        String strLJIIIIZZ2 = null;
        if (awemeLJIIJJI2 != null && (strLJIILIIL2 = LJIILIIL(serviceParam)) != null) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = strLJIILIIL2;
            c1027860ckH.LJFF = awemeLJIIJJI2.getAid();
            c1027860ckH.LJI = awemeLJIIJJI2.getAuthorUid();
            c1027860ckH.LJIILLIIL = Integer.valueOf(awemeLJIIJJI2.getFollowStatus());
            c1027860ckH.LJLILLLLZI = LJIIL(serviceParam);
            C1029030cmA c1029030cmA = this.LIZ;
            if (c1029030cmA != null) {
                strLJ2 = c1029030cmA.LJ();
            } else {
                strLJ2 = null;
            }
            c1027860ckH.LJJII = strLJ2;
            C1029030cmA c1029030cmA2 = this.LIZ;
            if (c1029030cmA2 != null) {
                strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            c1027860ckH.LJLIL = strLJIIIIZZ;
            if (instantAnchorInfoCache != null) {
                type = instantAnchorInfoCache.getType();
            } else {
                type = null;
            }
            c1027860ckH.LJJJJIZL = type;
            c1027860ckH.LJJLIIIJ = awemeLJIIJJI2.getRequestId();
            c1027860ckH.LJJIIJ = "comment_cart_tag";
            C1029030cmA c1029030cmA3 = this.LIZ;
            if (c1029030cmA3 != null) {
                strLJFF = c1029030cmA3.LJFF();
            } else {
                strLJFF = null;
            }
            c1027860ckH.LJIIJJI = strLJFF;
            C1029030cmA c1029030cmA4 = this.LIZ;
            if (c1029030cmA4 != null) {
                lLJI = c1029030cmA4.LJI();
            } else {
                lLJI = null;
            }
            c1027860ckH.LJIIL = lLJI;
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckH);
        }
        if (instantAnchorInfoCache != null && (openUrl = instantAnchorInfoCache.getOpenUrl()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(serviceParam.LJFF);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88666.d18172", pageFinderVia, null);
            if (strCreateJumpSourceBtmToken != null) {
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("group_id", awemeLJIIJJI.getAid());
                jSONObject.put("request_id", awemeLJIIJJI.getRequestId());
                jSONObject.put("author_id", awemeLJIIJJI.getAuthorUid());
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI);
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                    new ALambdaS80S0100100_24(jSONObject, creativeId.longValue(), 1);
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI);
                if (awemeRawAdLIZIZ2 != null) {
                    adType = awemeRawAdLIZIZ2.getAdType();
                } else {
                    adType = 0;
                }
                jSONObject.put("ad_type", String.valueOf(adType));
                C1029030cmA c1029030cmA5 = this.LIZ;
                if (c1029030cmA5 != null) {
                    strLJ = c1029030cmA5.LJ();
                } else {
                    strLJ = null;
                }
                jSONObject.put("product_id", strLJ);
                C1029030cmA c1029030cmA6 = this.LIZ;
                if (c1029030cmA6 != null) {
                    strLJIIIIZZ2 = c1029030cmA6.LJIIIIZZ();
                }
                jSONObject.put("sub_product_id", strLJIIIIZZ2);
                jSONObject.put("chnid", strLJIILIIL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.ins16", "oanccl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("video_guide_instant", jSONObject);
                jSONObject2.put("enter_from_merge", strLJIILIIL);
                jSONObject2.put("enter_method", "comment_cart_tag");
                jSONObject2.put("content_type", UGCMonitor.TYPE_VIDEO);
                jSONObject2.put("action_type", "click");
                jSONObject2.put("entrance_location", "video_anchor_store");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.wid.he.ins16", "oanccl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
            builderBuildUpon.appendQueryParameter("cart_pass_through", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
            return true;
        }
        return true;
    }
}
