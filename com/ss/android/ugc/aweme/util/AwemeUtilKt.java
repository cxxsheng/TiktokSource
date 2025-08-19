package com.ss.android.ugc.aweme.util;

import X.C1339690krE;
import X.C21629519e6;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SimpleShopSeedingModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.MvInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AwemeUtilKt {
    public static final String LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.publishWay == 1) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final boolean isFromNotes(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.publishWay == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (C21629519e6.LJJJLIIL(aweme) && aweme.isNewTextMode == 1) {
            return true;
        }
        return false;
    }

    public static final String LIZ(Aweme aweme) {
        String str;
        boolean z;
        UserCertInfo userCertInfoFromJsonString;
        Integer numIsBizAccount;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        User author = aweme.getAuthor();
        if (author != null) {
            str = author.accountCertInfo;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str)) == null || (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) == null || numIsBizAccount.intValue() != 1) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static final String LIZIZ(Aweme aweme) {
        List<MvInfo> list;
        MvInfo mvInfo;
        List<String> list2;
        if (aweme == null || (list = aweme.mvInfo) == null || (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (list2 = mvInfo.features) == null) {
            return null;
        }
        return CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final String LJ(Aweme aweme) {
        List<MvInfo> list;
        MvInfo mvInfo;
        if (aweme == null || (list = aweme.mvInfo) == null || (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            return null;
        }
        C1339690krE c1339690krE = C1339690krE.LIZ;
        int i = mvInfo.mvType;
        boolean z = mvInfo.isImageTemplate;
        int i2 = aweme.isDynamicTemplate;
        c1339690krE.getClass();
        if (MobMvTypeUnifiedSwitch.LIZ()) {
            return C1339690krE.LIZLLL(i, z, Integer.valueOf(i2));
        }
        return C1339690krE.LIZIZ(i2, Integer.valueOf(i));
    }

    public static final String LJI(Aweme aweme) {
        boolean z;
        Object objCreateFailure;
        if (aweme == null) {
            return "";
        }
        List<ImageUrlStruct> list = aweme.images;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            objCreateFailure = LJII(aweme.images);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.awe20", "gpicrat1par", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String LJIIJ(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        InteractStickerStruct interactStickerStruct;
        Integer numValueOf;
        if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null && (interactStickerStruct = (InteractStickerStruct) CollectionsKt___CollectionsKt.getOrNull(interactStickerStructs, 0)) != null && (numValueOf = Integer.valueOf(interactStickerStruct.getType())) != null) {
            if (numValueOf.intValue() == 16) {
                return "video_reply";
            }
            if (numValueOf.intValue() == 4 || numValueOf.intValue() == 17) {
                return "comment_reply";
            }
        }
        return "";
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        if (aweme != null && aweme.getInteractStickerStructs() != null) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            Intrinsics.checkNotNull(interactStickerStructs);
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                Intrinsics.checkNotNullExpressionValue(interactStickerStruct, "next(...)");
                if (interactStickerStruct.getType() == 11) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<ImageUrlStruct> list = aweme.images;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            for (ImageUrlStruct imageUrlStruct : list) {
                if (imageUrlStruct.templateType == 14 && StringExtKt.isNotNullOrEmpty(imageUrlStruct.imageTemplateId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String LIZJ(Aweme aweme) {
        String extra;
        String str = null;
        if (aweme == null) {
            return null;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String strOptString = new JSONObject(extra).optString("mv_id");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    return strOptString;
                }
                if (!StringExtKt.isNotNullOrEmpty(aweme.getUploadMiscInfoStruct().mvThemeId)) {
                    return null;
                }
                str = aweme.getUploadMiscInfoStruct().mvThemeId;
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.awe20", "gmvid", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }

    public static final String LIZLLL(Aweme aweme) {
        boolean z;
        String str;
        String str2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        MvInfo mvInfo;
        if (aweme == null) {
            return null;
        }
        List<MvInfo> list = aweme.mvInfo;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String str3 = aweme.getUploadMiscInfoStruct().commonBusinessMobJson;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    List<MvInfo> list2 = aweme.mvInfo;
                    if (list2 != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                        str = mvInfo.id;
                    } else {
                        str = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str) && (str2 = aweme.getUploadMiscInfoStruct().commonBusinessMobJson) != null && (jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("template_info")) != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString = jSONObjectOptJSONObject2.optString("provider");
                        } else {
                            strOptString = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                            return strOptString;
                        }
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.awe20", "gmvpro8", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return null;
    }

    public static final String LJII(List<ImageUrlStruct> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i = ((ImageUrlStruct) it.next()).height;
                if (i > 0) {
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r0.width / i)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    arrayList.add(str);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return "";
    }

    public static final SimpleShopSeedingModel LJIIIIZZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        Integer type;
        String extra;
        String extra2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getAnchorInfo() != null && (anchorInfo = aweme.getAnchorInfo()) != null && anchorInfo.getType() != null && (anchorInfo2 = aweme.getAnchorInfo()) != null && (type = anchorInfo2.getType()) != null && type.intValue() == 7) {
            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
            if (anchorInfo3 != null) {
                extra = anchorInfo3.getExtra();
            } else {
                extra = null;
            }
            if (!TextUtils.isEmpty(extra)) {
                try {
                    Gson gson = new Gson();
                    AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
                    if (anchorInfo4 != null) {
                        extra2 = anchorInfo4.getExtra();
                    } else {
                        extra2 = null;
                    }
                    List list = (List) gson.fromJson(extra2, new TypeToken<List<? extends SimpleShopSeedingModel>>() { // from class: X.08BH
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        return (SimpleShopSeedingModel) list.get(0);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.awe20", "gsimsho1see1mod", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return null;
    }

    public static final String LJIIIZ(Aweme aweme) {
        LiveNoticeStruct liveNoticeStruct;
        if (aweme != null && LJIIJJI(aweme)) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            Intrinsics.checkNotNull(interactStickerStructs);
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                Intrinsics.checkNotNullExpressionValue(interactStickerStruct, "next(...)");
                InteractStickerStruct interactStickerStruct2 = interactStickerStruct;
                if (interactStickerStruct2.getType() == 11 && (liveNoticeStruct = interactStickerStruct2.getLiveNoticeStruct()) != null) {
                    int status = liveNoticeStruct.getStatus();
                    if (status != 2) {
                        if (status != 3) {
                            if (status != 4) {
                                return "trailer";
                            }
                            return "overdue";
                        }
                        return "finish";
                    }
                    return "live";
                }
            }
        }
        return "";
    }
}
