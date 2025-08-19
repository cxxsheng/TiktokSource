package com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate;

import X.C03WO;
import X.C1732790v5G;
import X.C1736770vBg;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class RealTimeUpdateUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(222));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(221));

    public static float LIZ() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static Object LIZIZ(String str) {
        if (str == null) {
            str = "";
        }
        return C03WO.LIZ.get(str);
    }

    @JvmStatic
    public static final Drawable LIZJ(int i) {
        float[] fArr;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(((Number) LIZIZ.getValue()).intValue());
        if (i != 0) {
            if (i != 2) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, LIZ(), LIZ(), 0.0f, 0.0f};
            }
        } else {
            fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, LIZ(), LIZ()};
        }
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    @JvmStatic
    public static final boolean LJ(Message msg, String aid) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(aid, "aid");
        String strLIZLLL = LIZLLL(msg, aid);
        if (strLIZLLL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZLLL)) != null && intOrNull.intValue() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(UrlModel urlModel, UrlModel urlModel2) {
        String uri;
        if (urlModel == null || urlModel2 == null || (uri = urlModel.getUri()) == null || !uri.equals(urlModel2.getUri())) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(Message msg, String aid) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Map<String, String> localExt = msg.getLocalExt();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("l:aweme_cover_state_");
        sb.append(aid);
        return localExt.get(StringBuilderCache.release(sb));
    }

    public static void LJIIIIZZ(Message msg, String key) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> localExt = msg.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put(key, String.valueOf(jCurrentTimeMillis));
        C1736770vBg.LJJII(msg);
    }

    @JvmStatic
    public static final void LJI(Message message, String type, String id) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId=");
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", ");
        sb.append(type);
        sb.append(":id = ");
        sb.append(id);
        IMLog.i("RealTimeUpdateUtil", StringBuilderCache.release(sb));
    }

    public static void LJII(Message msg, Object obj, String aid) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Map<String, String> localExt = msg.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("l:aweme_cover_state_");
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        C1732790v5G.LIZ.getClass();
        localExt.put(strRelease, String.valueOf(C1732790v5G.LIZ(obj)));
    }
}
