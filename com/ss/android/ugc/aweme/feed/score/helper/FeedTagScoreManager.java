package com.ss.android.ugc.aweme.feed.score.helper;

import X.C03RD;
import X.C03RG;
import X.C03RK;
import X.C8214032r;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.score.ab.FeedTagScoreConfig;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedTagScoreManager implements C03RG, C03RD {
    public static Aweme b;
    public static int c;
    public static int d;
    public static final FeedTagScoreManager a = new FeedTagScoreManager();
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(512));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    @Override // X.C03RD
    public final boolean LJIL() {
        return false;
    }

    public final boolean LJFF() {
        return ((Boolean) e.getValue()).booleanValue();
    }

    @Override // X.C03RG
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (b == null) {
            b = aweme;
        }
    }

    @Override // X.C03RG
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (b == null) {
            b = aweme;
        }
    }

    @Override // X.C03RG
    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (b == null) {
            b = aweme;
        }
    }

    @Override // X.C03RG
    public final void LJ(Aweme aweme) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJFF()) {
            return;
        }
        if (b != null) {
            float fIntValue = ((c - ((Number) FeedTagScoreConfig.LIZLLL.getValue()).intValue()) * 1.0f) / ((Number) FeedTagScoreConfig.LJFF.getValue()).intValue();
            Aweme aweme2 = b;
            Intrinsics.checkNotNull(aweme2);
            List<VideoTagStruct> list = aweme2.videoTag;
            if (list != null) {
                for (VideoTagStruct videoTagStruct : list) {
                    Lazy lazy = g;
                    Float f2 = (Float) ((Map) lazy.getValue()).get(Long.valueOf(videoTagStruct.tagId));
                    if (f2 != null) {
                        Integer num = (Integer) ((Map) f.getValue()).get(Long.valueOf(videoTagStruct.tagId));
                        if (num == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = d - num.intValue();
                        }
                        ((Map) lazy.getValue()).put(Long.valueOf(videoTagStruct.tagId), Float.valueOf(FeedTagScoreConfig.LIZ().LIZ() * fIntValue));
                        FeedTagScoreConfig.LIZ().getClass();
                        Math.pow(FeedTagScoreConfig.LIZ().LIZJ(), iIntValue);
                        f2.floatValue();
                    } else {
                        ((Map) lazy.getValue()).put(Long.valueOf(videoTagStruct.tagId), Float.valueOf(fIntValue));
                    }
                    ((Map) f.getValue()).put(Long.valueOf(videoTagStruct.tagId), Integer.valueOf(d));
                }
            }
        }
        d++;
        c = 0;
        b = aweme;
    }

    @Override // X.C03RG
    public final void LIZJ(Aweme aweme, FeedPlayProgressParam feedPlayProgressParam) {
        C8214032r.LIZ(aweme, feedPlayProgressParam);
    }

    @Override // X.C03RD
    public void onMiscEvent(String str, JSONObject jSONObject) {
        C03RK.onMiscEvent(this, str, jSONObject);
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJFF() || jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || !StringExtKt.isNotNullOrEmpty(strOptString)) {
            return false;
        }
        return true;
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        String strOptString;
        Aweme aweme;
        Map<String, Integer> mapLIZLLL;
        Integer num;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJFF() && event.length() != 0 && jSONObject != null && (strOptString = jSONObject.optString("group_id")) != null && strOptString.length() != 0 && (aweme = b) != null) {
            Intrinsics.checkNotNull(aweme);
            if (TextUtils.equals(aweme.getAid(), strOptString) && (mapLIZLLL = FeedTagScoreConfig.LIZ().LIZLLL()) != null && (num = mapLIZLLL.get(event)) != null) {
                c += num.intValue();
            }
        }
    }

    @Override // X.C03RD
    public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
        C03RK.onEvent(this, str, str2, str3, j, j2, str4);
    }
}
