package com.ss.android.ugc.aweme.im.sdk.chat;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMPlogTypeBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogImageUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogInValidContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBulletContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemImageContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemThinkContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTipsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes29.dex */
public final class PlogMsgUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(608));

    public static Pair LIZ(PlogItemImageContent plogImageContent) {
        Integer orientation;
        Intrinsics.checkNotNullParameter(plogImageContent, "plogImageContent");
        PlogImageUrlModel resourceUrl = plogImageContent.getResourceUrl();
        if (resourceUrl != null) {
            orientation = resourceUrl.getOrientation();
        } else {
            orientation = null;
        }
        if (orientation != null) {
            if (orientation.intValue() == 0) {
                return new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 152, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 203, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            if (orientation.intValue() == 1) {
                return new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 238, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 154, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            if (orientation.intValue() == 2) {
                float f = 152;
                return new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
        }
        return new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 152, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 203, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    public static PlogItemBaseContent LIZIZ(String str, String str2) {
        Object[] objArr;
        Class cls;
        String[] strArr = ABIMPlogTypeBlackListSetting.LIZ;
        if (str == null || ((objArr = (Object[]) ABIMPlogTypeBlackListSetting.LIZIZ.getValue()) != null && ArraysKt___ArraysKt.contains((String[]) objArr, str))) {
            return new PlogInValidContent();
        }
        PlogItemType plogItemType = PlogItemType.INSTANCE;
        try {
            if (Intrinsics.areEqual(str, plogItemType.getTEXT()) || Intrinsics.areEqual(str, plogItemType.getBLOCKQUOTE())) {
                cls = PlogItemTextContent.class;
            } else if (Intrinsics.areEqual(str, plogItemType.getIMAGE())) {
                cls = PlogItemImageContent.class;
            } else if (Intrinsics.areEqual(str, plogItemType.getTIPS())) {
                cls = PlogItemTipsContent.class;
            } else if (Intrinsics.areEqual(str, plogItemType.getBULLET())) {
                cls = PlogItemBulletContent.class;
            } else if (Intrinsics.areEqual(str, plogItemType.getTHINK())) {
                cls = PlogItemThinkContent.class;
            } else {
                return new PlogInValidContent();
            }
            PlogItemBaseContent plogItemBaseContent = (PlogItemBaseContent) GsonUtil.LIZ(str2, cls);
            if (plogItemBaseContent == null) {
                return new PlogInValidContent();
            }
            return plogItemBaseContent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.PlogMsgUtils", "transformPlogContent", "java/lang/Exception", ProfileManager.VERSION);
            return new PlogInValidContent();
        }
    }
}
