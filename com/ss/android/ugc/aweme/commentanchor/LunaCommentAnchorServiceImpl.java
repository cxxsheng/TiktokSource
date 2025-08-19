package com.ss.android.ugc.aweme.commentanchor;

import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.dsp.IDspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class LunaCommentAnchorServiceImpl implements ICommentAnchorService {
    public static volatile LunaCommentAnchorServiceImpl LIZ;

    public static LunaCommentAnchorServiceImpl LJIIJ() {
        if (LIZ == null) {
            synchronized (LunaCommentAnchorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LunaCommentAnchorServiceImpl();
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
        return CommentAnchorType.LUNA_ANCHOR_TYPE;
    }

    public LunaCommentAnchorServiceImpl() {
        new LruCache(3);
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
        boolean z;
        String str;
        String str2;
        Object next;
        String str3;
        Object objCreateFailure;
        boolean z2;
        Aweme awemeLIZIZ;
        Music music;
        String string;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        HashMap<String, String> map = new HashMap<>();
        IDspBaseHelper iDspBaseHelper = (IDspBaseHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspBaseHelper.class));
        if (iDspBaseHelper != null && iDspBaseHelper.LJFF(false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_install_luna", str);
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        String str4 = "";
        if (commentRoot == null || (str2 = commentRoot.LIZ) == null) {
            str2 = "";
        }
        map.put("group_id", str2);
        CommentRoot<?> commentRoot2 = serviceParam.LIZ;
        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null && (music = awemeLIZIZ.getMusic()) != null && (string = Long.valueOf(music.getId()).toString()) != null) {
            str4 = string;
        }
        map.put("music_id", str4);
        List<AnchorSceneInfo> list = anchorInfo.anchorSceneInfoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorSceneInfo) next).sceneType == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
            if (anchorSceneInfo != null && (str3 = anchorSceneInfo.extra) != null) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(new JSONObject(str3).optString("comment_params"));
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next2 = itKeys.next();
                            map.put(next2, jSONObject.optString(next2));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com31.lun2", "apclep", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
                    return map;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com31.lun2", "apclep", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        boolean z;
        String str;
        String str2;
        Object next;
        String str3;
        Object objCreateFailure;
        boolean z2;
        Aweme awemeLIZIZ;
        Music music;
        String string;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        HashMap<String, String> map = new HashMap<>();
        IDspBaseHelper iDspBaseHelper = (IDspBaseHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspBaseHelper.class));
        if (iDspBaseHelper != null && iDspBaseHelper.LJFF(false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_install_luna", str);
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        String str4 = "";
        if (commentRoot == null || (str2 = commentRoot.LIZ) == null) {
            str2 = "";
        }
        map.put("group_id", str2);
        CommentRoot<?> commentRoot2 = serviceParam.LIZ;
        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null && (music = awemeLIZIZ.getMusic()) != null && (string = Long.valueOf(music.getId()).toString()) != null) {
            str4 = string;
        }
        map.put("music_id", str4);
        List<AnchorSceneInfo> list = anchorInfo.anchorSceneInfoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorSceneInfo) next).sceneType == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
            if (anchorSceneInfo != null && (str3 = anchorSceneInfo.extra) != null) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(new JSONObject(str3).optString("comment_params"));
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next2 = itKeys.next();
                            map.put(next2, jSONObject.optString(next2));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com31.lun2", "apsep", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
                    return map;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com31.lun2", "apsep", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        return map;
    }

    public static HashMap LJIIJJI(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        boolean z;
        String str;
        String str2;
        String str3;
        Object objCreateFailure;
        boolean z2;
        Unit unit;
        Aweme awemeLIZIZ;
        Music music;
        String string;
        HashMap map = new HashMap();
        IDspBaseHelper iDspBaseHelper = (IDspBaseHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspBaseHelper.class));
        if (iDspBaseHelper != null && iDspBaseHelper.LJFF(false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_install_luna", str);
        CommentRoot<?> commentRoot = c1031970cqu.LIZ;
        String str4 = "";
        if (commentRoot == null || (str2 = commentRoot.LIZ) == null) {
            str2 = "";
        }
        map.put("group_id", str2);
        CommentRoot<?> commentRoot2 = c1031970cqu.LIZ;
        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null && (music = awemeLIZIZ.getMusic()) != null && (string = Long.valueOf(music.getId()).toString()) != null) {
            str4 = string;
        }
        map.put("music_id", str4);
        Object obj = null;
        try {
            String str5 = c1031970cqu.LJ;
            if (str5 != null) {
                JSONObject jSONObject = new JSONObject(str5);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com31.lun2", "gfemp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        List<AnchorSceneInfo> list = commonAnchorStruct.anchorSceneInfoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (((AnchorSceneInfo) next2).sceneType == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    obj = next2;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) obj;
            if (anchorSceneInfo != null && (str3 = anchorSceneInfo.extra) != null) {
                try {
                    try {
                        JSONObject jSONObject2 = new JSONObject(new JSONObject(str3).optString("comment_params"));
                        Iterator<String> itKeys2 = jSONObject2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next3 = itKeys2.next();
                            map.put(next3, jSONObject2.optString(next3));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com31.lun2", "gfemp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
                    return map;
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.com31.lun2", "gfemp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct, boolean z) {
        C1028800cln.LJ(c1031970cqu, commonAnchorStruct);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1031970cqu r10, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag r11, com.ss.ugc.aweme.CommonAnchorStruct r12, X.InterfaceC1028780cll r13) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentanchor.LunaCommentAnchorServiceImpl.LJFF(X.0cqu, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag, com.ss.ugc.aweme.CommonAnchorStruct, X.0cll):boolean");
    }
}
