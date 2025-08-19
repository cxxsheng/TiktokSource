package com.ss.android.ugc.aweme.feed.recommend.util;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public final class XiGuaRelativeVideoHelper {
    public static final Lazy<Keva> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(554));
    public final String LIZ;
    public final Context LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public interface ReportReasonService {
        @GET("wFy3")
        Observable<Object> report(@Query("zlink_as_api") String str, @Query("did") String str2, @Query("dy_did") String str3, @Query("dy_gid") String str4, @Query("dy_itemid") String str5, @Query("item_id") String str6, @Query("xg_gid") String str7, @Query("xg_uid") String str8, @Query("enter_from") String str9);
    }

    public XiGuaRelativeVideoHelper(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = str;
        this.LIZIZ = context;
        this.LIZJ = "bottom_bar";
        this.LIZLLL = "related_video";
    }

    public final void LIZ(String str, String str2, boolean z) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.LIZ);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("group_id", str);
        eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "direct_bar");
        eventMapBuilder.appendParam("type", "open");
        eventMapBuilder.appendParam("click_position", str2);
        eventMapBuilder.appendParam("enter_source", "native");
        eventMapBuilder.appendParam("is_unshow", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("micro_app_go_xigua_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper", "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper", "mobClick", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.jvm.functions.Function0):void");
    }
}
