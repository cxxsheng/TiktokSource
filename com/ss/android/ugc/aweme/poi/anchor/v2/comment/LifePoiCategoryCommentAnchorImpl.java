package com.ss.android.ugc.aweme.poi.anchor.v2.comment;

import X.C1028800cln;
import X.C1029780cnN;
import X.C1031970cqu;
import X.C1354850lFg;
import X.C207682168n;
import X.C207688168t;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifePoiCategoryCommentAnchorImpl implements ICommentAnchorService {
    public static volatile LifePoiCategoryCommentAnchorImpl LIZ;

    public static LifePoiCategoryCommentAnchorImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (LifePoiCategoryCommentAnchorImpl.class) {
                if (LIZ == null) {
                    LIZ = new LifePoiCategoryCommentAnchorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.POI_CATEGORY_ANCHOR_TYPE;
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
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam, anchorInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIIJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObjectLJI = PoiMobUtilsV2.LJI(C1029780cnN.LIZIZ(c1031970cqu));
        if (jSONObjectLJI == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        try {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                str = commonAnchorBasicInfoStruct.tracerInfo;
            } else {
                str = null;
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.com4.lif4", "apancp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        Activity activity;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LJ(serviceParam, anchorInfo);
        PoiTradeGoodsLifeComment poiTradeGoodsLifeCommentLIZ = C1029780cnN.LIZ(anchorInfo);
        if (poiTradeGoodsLifeCommentLIZ == null) {
            return;
        }
        Aweme awemeLIZIZ = C1029780cnN.LIZIZ(serviceParam);
        String strLIZJ = C1029780cnN.LIZJ(serviceParam);
        C207688168t c207688168t = new C207688168t("life_comment_entrance_show");
        Context context = serviceParam.LIZIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        c207688168t.LJFF(new C1354850lFg(activity, awemeLIZIZ, strLIZJ));
        c207688168t.LJFF(new C207682168n(awemeLIZIZ, strLIZJ, AnchorType.Category, poiTradeGoodsLifeCommentLIZ, null, null, null, Boolean.TRUE, 496));
        c207688168t.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:62:0x013e, B:64:0x0147, B:65:0x014f), top: B:111:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e1  */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1031970cqu r26, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag r27, com.ss.ugc.aweme.CommonAnchorStruct r28, X.InterfaceC1028780cll r29) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCategoryCommentAnchorImpl.LJFF(X.0cqu, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag, com.ss.ugc.aweme.CommonAnchorStruct, X.0cll):boolean");
    }
}
