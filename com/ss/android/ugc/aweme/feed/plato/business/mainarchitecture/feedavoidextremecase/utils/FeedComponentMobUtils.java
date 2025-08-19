package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.utils;

import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes28.dex */
public final class FeedComponentMobUtils {
    public static final FeedComponentMobUtils LIZ = new FeedComponentMobUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(316));

    public static boolean LIZ(VideoItemParams videoItemParams) {
        List<TextExtraStruct> textExtra;
        String desc;
        Character orNull;
        Aweme aweme;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            textExtra = aweme.getTextExtra();
        } else {
            textExtra = null;
        }
        if (textExtra == null || textExtra.isEmpty()) {
            return false;
        }
        try {
            Iterator it = new ArrayList(textExtra).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                if (textExtraStruct != null && textExtraStruct.getType() == 0) {
                    DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
                    Aweme aweme2 = videoItemParams.getAweme();
                    descCommonHelper.getClass();
                    if (DescCommonHelper.LJFF(aweme2, textExtraStruct)) {
                        if (textExtraStruct.getSubtype() == 4 && StringUtilKt.isNotNullOrEmpty(textExtraStruct.getUserId())) {
                            String userId = textExtraStruct.getUserId();
                            if (userId == null) {
                                userId = "";
                            }
                            if (!GifImageSpanUtilsKt.isUnLiveFromCache(userId)) {
                                return true;
                            }
                        }
                        Aweme aweme3 = videoItemParams.getAweme();
                        if (aweme3 != null && (desc = aweme3.getDesc()) != null && (orNull = StringsKt___StringsKt.getOrNull(desc, textExtraStruct.getStart())) != null && orNull.charValue() == '@' && (!TextUtils.isEmpty(textExtraStruct.getAwemeId()) || textExtraStruct.getSubtype() == 1 || textExtraStruct.getSubtype() == 2 || textExtraStruct.getSubtype() == 5)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.fee82.ut.fee116", "hacon2lin", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return false;
        }
    }

    public static void LIZIZ(FeedComponentMobUtils feedComponentMobUtils, String msg, VideoItemParams videoItemParams) {
        feedComponentMobUtils.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
