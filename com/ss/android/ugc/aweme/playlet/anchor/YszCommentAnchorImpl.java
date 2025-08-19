package com.ss.android.ugc.aweme.playlet.anchor;

import X.C1028800cln;
import X.C1031970cqu;
import X.C1033380ctB;
import X.C1052020dNF;
import X.C625602Pj;
import X.InterfaceC1028780cll;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class YszCommentAnchorImpl implements ICommentAnchorService {
    public static volatile YszCommentAnchorImpl LIZ;

    public static YszCommentAnchorImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (YszCommentAnchorImpl.class) {
                if (LIZ == null) {
                    LIZ = new YszCommentAnchorImpl();
                }
            }
        }
        return LIZ;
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
        return CommentAnchorType.YSZ_ANCHOR_TYPE;
    }

    public static HashMap LJIIL(CommonAnchorStruct commonAnchorStruct) {
        String str;
        String str2;
        String str3;
        String str4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str5;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorTextInfo anchorTextInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorTextInfo anchorTextInfo2;
        List<AnchorSceneInfo> list;
        AnchorSceneInfo anchorSceneInfo;
        AnchorTextInfo anchorTextInfo3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        AnchorTextInfo anchorTextInfo4;
        HashMap map = new HashMap();
        String str6 = "";
        if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct.basicInfo) == null || (anchorTextInfo4 = commonAnchorBasicInfoStruct4.suffix) == null || (str = anchorTextInfo4.content) == null) {
            str = "";
        }
        map.put("anchor_title_sub_tag", str);
        if (commonAnchorStruct == null || (list = commonAnchorStruct.anchorSceneInfoList) == null || (anchorSceneInfo = list.get(0)) == null || (anchorTextInfo3 = anchorSceneInfo.subDesc) == null || (str2 = anchorTextInfo3.content) == null) {
            str2 = "";
        }
        map.put("anchor_sub_title", str2);
        map.put("anchor_type", "entertainment");
        if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) == null || (str3 = anchorTextInfo2.content) == null) {
            str3 = "";
        }
        map.put("ysz_name", str3);
        if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) == null || (anchorTextInfo = commonAnchorBasicInfoStruct2.title) == null || (str4 = anchorTextInfo.content) == null) {
            str4 = "";
        }
        map.put("ysz_type", str4);
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str5 = commonAnchorBasicInfoStruct.id) != null) {
            str6 = str5;
        }
        map.put("ysz_cid", str6);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZLLL(serviceParam, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIL(anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIL(anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        HashMap<String, String> mapLJIIJ = LJIIJ(serviceParam, anchorInfo);
        mapLJIIJ.put("enter_from", "comment_panel_top_anchor");
        mapLJIIJ.put("enter_position", "comment_panel_top_anchor");
        return mapLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        String str;
        AnchorAction anchorAction;
        AnchorAction anchorAction2;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorAction2 = commonAnchorBasicInfoStruct.action) != null) {
            str = anchorAction2.schema;
        } else {
            str = null;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "previous_page")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("previous_page", "comment_panel");
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        Uri.Builder builderBuildUpon = uriBuild.buildUpon();
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct2 != null && (anchorAction = commonAnchorBasicInfoStruct2.action) != null) {
            anchorAction.schema = builderBuildUpon.toString();
        }
    }

    public static HashMap LJIIJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        Aweme awemeLIZIZ;
        String strJoin;
        String aid;
        String str;
        String str2;
        String str3;
        String str4;
        AnchorTextInfo anchorTextInfo;
        AnchorTextInfo anchorTextInfo2;
        String strLIZJ;
        C625602Pj c625602PjLIZ;
        List<String> listLIZ;
        C625602Pj c625602PjLIZ2;
        String str5 = "";
        HashMap map = new HashMap();
        CommentRoot<?> commentRoot = c1031970cqu.LIZ;
        String str6 = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        map.put("previous_page", "comment_panel");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct != null) {
            str6 = commonAnchorBasicInfoStruct.extra;
        }
        try {
            C1033380ctB c1033380ctB = (C1033380ctB) GsonUtil.fromJson(str6, C1033380ctB.class);
            ArrayList arrayList = new ArrayList();
            if (c1033380ctB == null || (c625602PjLIZ2 = c1033380ctB.LIZ()) == null || (strLIZJ = c625602PjLIZ2.LIZJ()) == null) {
                strLIZJ = "";
            }
            arrayList.add(strLIZJ);
            if (c1033380ctB != null && (c625602PjLIZ = c1033380ctB.LIZ()) != null && (listLIZ = c625602PjLIZ.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            }
            strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
            Intrinsics.checkNotNull(strJoin);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.an.ysz1", "glabte", "java/lang/Exception", ProfileManager.VERSION);
            strJoin = "";
        }
        map.put("label", strJoin);
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct2 == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct2.desc) == null || (str = anchorTextInfo2.content) == null) {
            str = "";
        }
        map.put("ysz_name", str);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct3 == null || (anchorTextInfo = commonAnchorBasicInfoStruct3.title) == null || (str2 = anchorTextInfo.content) == null) {
            str2 = "";
        }
        map.put("ysz_type", str2);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4 = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct4 == null || (str3 = commonAnchorBasicInfoStruct4.id) == null) {
            str3 = "";
        }
        map.put("ysz_cid", str3);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct5 = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct5 != null && (str4 = commonAnchorBasicInfoStruct5.id) != null) {
            str5 = str4;
        }
        map.put("anchor_id", str5);
        map.put("enter_method", "click_comment");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LJ(serviceParam, anchorInfo);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LJIIJ(serviceParam, anchorInfo));
        eventMapBuilderNewBuilder.appendParam("enter_from", "comment_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_ip_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.anchor.YszCommentAnchorImpl", "com.ss.android.ugc.aweme.playlet.anchor.YszCommentAnchorImpl", "logPanelAnchorShow", "(Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorServiceParam;Lcom/ss/ugc/aweme/CommonAnchorStruct;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LJIIJ(serviceParam, anchorInfo));
        eventMapBuilderNewBuilder.appendParam("enter_from", "comment_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_ip_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.anchor.YszCommentAnchorImpl", "com.ss.android.ugc.aweme.playlet.anchor.YszCommentAnchorImpl", "logPanelAnchorClick", "(Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorServiceParam;Lcom/ss/ugc/aweme/CommonAnchorStruct;)V", "0");
        return false;
    }
}
