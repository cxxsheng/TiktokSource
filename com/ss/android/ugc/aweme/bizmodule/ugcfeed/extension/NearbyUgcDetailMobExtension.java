package com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension;

import X.C03B7;
import X.C0M2M;
import X.C161B;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NearbyUgcDetailMobExtension extends DetailFeedMobExtension<DetailFeedParam> implements C0M2M {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam;
        String hotName;
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ;
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ2;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.provideViewHolderParams(trackParams, aweme, viewHolder);
        PARAM feedParam = getFeedParam();
        String extra = null;
        if ((feedParam instanceof NearbyUgcDetailFeedParam) && (nearbyUgcDetailFeedParam = (NearbyUgcDetailFeedParam) feedParam) != null) {
            trackParams.LIZJ(nearbyUgcDetailFeedParam.getEnterFrom(), "enter_from", false, "default");
            if (aweme != null && (nearbyHotRankPoiStructLIZIZ2 = C161B.LIZIZ(aweme)) != null) {
                hotName = nearbyHotRankPoiStructLIZIZ2.getHotName();
            } else {
                hotName = null;
            }
            trackParams.LIZJ(hotName, "cityhotspot_name", false, "default");
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(nearbyUgcDetailFeedParam.getTrackerData(), new TypeToken<Map<String, ? extends String>>() { // from class: X.01ma
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    trackParams.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailMobExtension", "pro12vholp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Gson gson = GsonUtil.getGson();
                if (aweme != null && (nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ(aweme)) != null) {
                    extra = nearbyHotRankPoiStructLIZIZ.getExtra();
                }
                Object objFromJson2 = gson.fromJson(extra, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mb
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                for (Map.Entry entry2 : ((Map) objFromJson2).entrySet()) {
                    trackParams.LIZJ(entry2.getValue(), (String) entry2.getKey(), false, "default");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailMobExtension", "pro12vholp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }
}
