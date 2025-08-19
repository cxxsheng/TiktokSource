package com.ss.android.ugc.aweme.feed.multi_device_resume.network;

import X.C407590Frm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeHttpClient {
    public static final MultiDeviceResumeHttpClient LIZ = new MultiDeviceResumeHttpClient();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(303));

    public interface MRDApi {
        @GET("/aweme/v1/multicast/query/")
        Object queryResumeTask(@Header("x-tt-request-tag") String str, Continuation<? super C407590Frm> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/multicast/record/")
        Object recordResumeTask(@Field("item_id") String str, @Field("item_type") Integer num, @Field("play_progress") long j, @Field("to_client") int i, @Field("record_type") int i2, @Field("enter_from") int i3, @Field("point_data") String str2, @Field("live_continue") int i4, @Field("anchor_id") String str3, @Field("room_schema") String str4, Continuation<? super C407590Frm> continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, org.json.JSONObject] */
    public static Object LIZ(String str, String str2, String str3, String str4, Continuation continuation) {
        String strLIZ;
        String strLIZ2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str5 = str2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str5 != null) {
            try {
                ?? jSONObject = new JSONObject(str5);
                jSONObject.put("version_code", AppContextManager.INSTANCE.getBussinessVersionName());
                jSONObject.put("push_system", "android");
                objectRef.element = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.n.MultiDeviceResumeHttpClient", "recordLiveTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        MRDApi mRDApi = (MRDApi) value;
        Integer numBoxInt = Boxing.boxInt(101);
        JSONObject jSONObject2 = (JSONObject) objectRef.element;
        if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
            str5 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } else if (str5 == null) {
            str5 = "";
        }
        if (str4 != null && (strLIZ2 = IMExtKt.LIZ(str4, "version_code", AppContextManager.INSTANCE.getBussinessVersionName())) != null) {
            strLIZ = IMExtKt.LIZ(strLIZ2, "push_system", "android");
        } else {
            strLIZ = null;
        }
        return mRDApi.recordResumeTask(str, numBoxInt, 0L, 0, 2, 1, str5, 1, str3, strLIZ, continuation);
    }

    public static Object LIZIZ(Aweme aweme, long j, int i, int i2, Integer num, String str, Continuation continuation) {
        int iLJI;
        String str2 = str;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        String aid = aweme.getAid();
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme);
        if (videoHighLightIdsLIZ != null) {
            aid = videoHighLightIdsLIZ.getParentAid();
        }
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        MRDApi mRDApi = (MRDApi) value;
        Integer numBoxInt = Boxing.boxInt(aweme.getAwemeType());
        if (num != null) {
            iLJI = num.intValue();
        } else {
            iLJI = MultiDeviceResumeUtils.LJI(z);
        }
        if (str2 == null) {
            str2 = "";
        }
        return mRDApi.recordResumeTask(aid, numBoxInt, j, iLJI, i, i2, str2, 0, null, null, continuation);
    }
}
