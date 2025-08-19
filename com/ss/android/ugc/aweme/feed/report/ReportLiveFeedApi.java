package com.ss.android.ugc.aweme.feed.report;

import X.C304700BqD;
import X.C941030aUE;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.live.Live;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public interface ReportLiveFeedApi {
    public static final C304700BqD LIZ = C304700BqD.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/event_report/")
    Observable<C941030aUE<Object>> roomEventReport(@Field("item_type") int i, @Field("item_id") long j, @Field("event_scene_type") int i2, @Field("room_id") long j2, @Field(MiPushMessage.KEY_EXTRA) String str);

    /* renamed from: com.ss.android.ugc.aweme.feed.report.ReportLiveFeedApi$-CC, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ReportLiveFeedApi getApi() {
            ReportLiveFeedApi.LIZ.getClass();
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(Live.getLiveDomain());
            Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(StringBuilderCache.release(sb)).create(ReportLiveFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (ReportLiveFeedApi) objCreate;
        }
    }
}
