package com.ss.android.ugc.aweme.goldbooster.commontaskcard;

import X.C1138760fd9;
import X.C1146630fpq;
import X.C1146650fps;
import X.C1146670fpu;
import X.C1146680fpv;
import X.C1146700fpx;
import X.C1146710fpy;
import X.C1530330poi;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BubbleInfo;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FeedTaskCardModel {
    public static boolean LJFF;
    public static String LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static final Lazy<Keva> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(283));
    public Disposable LIZIZ;
    public int LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(284));
    public long LIZJ = -1;
    public long LIZLLL = -1;

    public final void LIZ(C1146680fpv data, boolean z) {
        String strValueOf;
        long jLongValue;
        BubbleInfo bubbleInfoLIZ;
        FeedGuideSceneInfo feedGuideSceneInfoLIZLLL;
        String strLJ;
        String strLIZIZ;
        boolean zBooleanValue;
        int iIntValue;
        boolean z2;
        C1146650fps c1146650fpsLIZ;
        Integer numLIZJ;
        Boolean boolLJFF;
        FeedGuideSceneInfo guideSceneInfo;
        Integer guideType;
        String guideData;
        Long lLJI;
        Long lLJII;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            this.LIZJ = System.currentTimeMillis();
        }
        LiveData liveData = (LiveData) this.LIZ.getValue();
        Aweme aweme = new Aweme();
        aweme.setAwemeType(10780);
        C1146650fps c1146650fpsLIZ2 = data.LIZ();
        if (c1146650fpsLIZ2 == null || (strValueOf = c1146650fpsLIZ2.LIZJ()) == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        aweme.setAid(strValueOf);
        FeedEventCardInfo feedEventCardInfo = new FeedEventCardInfo();
        FeedEventCardClientData feedEventCardClientData = new FeedEventCardClientData();
        feedEventCardClientData.setContainerType(4);
        C1146650fps c1146650fpsLIZ3 = data.LIZ();
        long jLongValue2 = 0;
        if (c1146650fpsLIZ3 != null && (lLJII = c1146650fpsLIZ3.LJII()) != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        feedEventCardClientData.setStartTime(jLongValue);
        C1146650fps c1146650fpsLIZ4 = data.LIZ();
        if (c1146650fpsLIZ4 != null && (lLJI = c1146650fpsLIZ4.LJI()) != null) {
            jLongValue2 = lLJI.longValue();
        }
        feedEventCardClientData.setEndTime(jLongValue2);
        C1146650fps c1146650fpsLIZ5 = data.LIZ();
        String strLJ2 = null;
        if (c1146650fpsLIZ5 != null) {
            bubbleInfoLIZ = c1146650fpsLIZ5.LIZ();
        } else {
            bubbleInfoLIZ = null;
        }
        feedEventCardClientData.setBubbleInfo(bubbleInfoLIZ);
        C1146650fps c1146650fpsLIZ6 = data.LIZ();
        if (c1146650fpsLIZ6 != null) {
            feedGuideSceneInfoLIZLLL = c1146650fpsLIZ6.LIZLLL();
        } else {
            feedGuideSceneInfoLIZLLL = null;
        }
        feedEventCardClientData.setGuideSceneInfo(feedGuideSceneInfoLIZLLL);
        int i = 1;
        String str = "";
        if (feedEventCardClientData.getBubbleInfo() == null && (guideSceneInfo = feedEventCardClientData.getGuideSceneInfo()) != null && (guideType = guideSceneInfo.getGuideType()) != null && guideType.intValue() == 1) {
            Gson gson = C1146710fpy.LIZ;
            FeedGuideSceneInfo guideSceneInfo2 = feedEventCardClientData.getGuideSceneInfo();
            if (guideSceneInfo2 == null || (guideData = guideSceneInfo2.getGuideData()) == null) {
                guideData = "";
            }
            feedEventCardClientData.setBubbleInfo((BubbleInfo) C1146710fpy.LIZ(guideData, BubbleInfo.class));
        }
        feedEventCardInfo.clientData = feedEventCardClientData;
        C1146650fps c1146650fpsLIZ7 = data.LIZ();
        if (c1146650fpsLIZ7 != null) {
            strLJ = c1146650fpsLIZ7.LJ();
        } else {
            strLJ = null;
        }
        feedEventCardInfo.schema = strLJ;
        C1146650fps c1146650fpsLIZ8 = data.LIZ();
        if (c1146650fpsLIZ8 != null) {
            strLIZIZ = c1146650fpsLIZ8.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        feedEventCardInfo.feData = strLIZIZ;
        JSONObject jSONObject = new JSONObject();
        C1146650fps c1146650fpsLIZ9 = data.LIZ();
        if (c1146650fpsLIZ9 != null && (boolLJFF = c1146650fpsLIZ9.LJFF()) != null) {
            zBooleanValue = boolLJFF.booleanValue();
        } else {
            zBooleanValue = false;
        }
        jSONObject.put("show_inspire", zBooleanValue);
        feedEventCardInfo.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        aweme.feedEventCardInfo = feedEventCardInfo;
        C1146670fpu c1146670fpuLIZJ = data.LIZJ();
        if (c1146670fpuLIZJ != null && (numLIZJ = c1146670fpuLIZJ.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = -1;
        }
        liveData.postValue(new C1146700fpx(aweme, iIntValue));
        if (ABManager.getInstance().getBooleanValue(true, "feed_card_preload", 31744, false) && (c1146650fpsLIZ = data.LIZ()) != null && c1146650fpsLIZ.LJ() != null) {
            C1146650fps c1146650fpsLIZ10 = data.LIZ();
            if (c1146650fpsLIZ10 != null) {
                strLJ2 = c1146650fpsLIZ10.LJ();
            }
            C1530330poi.LIZJ(strLJ2, new JSONObject(GsonUtil.toJson(data)));
        }
        String strLIZIZ2 = data.LIZIZ();
        if (strLIZIZ2 != null) {
            str = strLIZIZ2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        int i2 = this.LJ;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1146630fpq.LIZ.onFeedTaskCardRequestEvent(str, true, jCurrentTimeMillis, z2, i2, 0, "");
        this.LJ = 0;
        if (LJFF) {
            i = 2;
        }
        C1138760fd9.LIZ(2, "success", Integer.valueOf(i), data.LIZIZ(), null, z, 16);
    }
}
