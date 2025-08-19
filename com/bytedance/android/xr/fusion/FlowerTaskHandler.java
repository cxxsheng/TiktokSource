package com.bytedance.android.xr.fusion;

import X.C1817500xHt;
import X.C1817510xHu;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.FlowerTaskModel;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.fusion.HuolongguoFeedLiveTaskRefreshSetting;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class FlowerTaskHandler {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(Context context) {
        String strLIZIZ;
        String enterFrom;
        String str;
        XrEvnModel xrEvnModel;
        FlowerTaskModel flowerTaskModel;
        XrFlowerTaskParam xrFlowerTaskParam;
        String taskToken;
        String strValueOf;
        XrEvnModel xrEvnModel2;
        FlowerTaskModel flowerTaskModel2;
        XrEvnModel xrEvnModel3;
        FlowerTaskModel flowerTaskModel3;
        XrFlowerTaskParam xrFlowerTaskParam2;
        XrEvnModel xrEvnModel4;
        FlowerTaskModel flowerTaskModel4;
        XrEvnModel xrEvnModel5;
        FlowerTaskModel flowerTaskModel5;
        XrEvnModel xrEvnModel6;
        XrEvnModel xrEvnModel7;
        FlowerTaskModel flowerTaskModel6;
        XrFlowerTaskParam xrFlowerTaskParam3;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.__res_0x7f11ba72);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        String taskExtra = null;
        if (xrRoomInfoLIZJ == null || (xrEvnModel7 = xrRoomInfoLIZJ.LJI) == null || (flowerTaskModel6 = xrEvnModel7.getFlowerTaskModel()) == null || (xrFlowerTaskParam3 = flowerTaskModel6.LIZIZ) == null || (strLIZIZ = xrFlowerTaskParam3.getTaskToast()) == null) {
            strLIZIZ = XrCallingTaskSettings.LIZIZ();
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            string = strLIZIZ;
        }
        XrToast xrToast = XrToast.a;
        ToastType toastType = ToastType.TYPE_NORMAL;
        xrToast.getClass();
        XrToast.LIZJ(null, string, toastType, null);
        XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ2 != null && (xrEvnModel6 = xrRoomInfoLIZJ2.LJI) != null) {
            enterFrom = xrEvnModel6.getEnterFrom();
        } else {
            enterFrom = null;
        }
        XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ3 != null && (xrEvnModel5 = xrRoomInfoLIZJ3.LJI) != null && (flowerTaskModel5 = xrEvnModel5.getFlowerTaskModel()) != null && flowerTaskModel5.LJ()) {
            str = "video_with_friends";
        } else {
            str = "watch_videos_together";
        }
        String str2 = C1817500xHt.LIZ;
        JSONObject jSONObject = new JSONObject();
        if (enterFrom != null) {
            try {
                jSONObject.put("enter_from", enterFrom);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lflo2tafin1e", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("task_name", str);
        jSONObject.put("status", ProfileManager.VERSION);
        C1817500xHt.LJJIIZI("sf_task_result_toast", jSONObject);
        C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ4 != null && (xrEvnModel = xrRoomInfoLIZJ4.LJI) != null && (flowerTaskModel = xrEvnModel.getFlowerTaskModel()) != null && (xrFlowerTaskParam = flowerTaskModel.LIZIZ) != null && (taskToken = xrFlowerTaskParam.getTaskToken()) != null) {
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel4 = xrRoomInfoLIZJ5.LJI) != null && (flowerTaskModel4 = xrEvnModel4.getFlowerTaskModel()) != null) {
                XrFlowerTaskParam xrFlowerTaskParam4 = flowerTaskModel4.LIZIZ;
                if (xrFlowerTaskParam4 == null || (strValueOf = xrFlowerTaskParam4.getTaskUniqueId()) == null) {
                    strValueOf = String.valueOf(System.currentTimeMillis());
                }
            } else {
                strValueOf = null;
            }
            XrRoomInfo xrRoomInfoLIZJ6 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ6 != null && (xrEvnModel3 = xrRoomInfoLIZJ6.LJI) != null && (flowerTaskModel3 = xrEvnModel3.getFlowerTaskModel()) != null && (xrFlowerTaskParam2 = flowerTaskModel3.LIZIZ) != null) {
                taskExtra = xrFlowerTaskParam2.getTaskExtra();
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            XrRoomInfo xrRoomInfoLIZJ7 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ7 != null && (xrEvnModel2 = xrRoomInfoLIZJ7.LJI) != null && (flowerTaskModel2 = xrEvnModel2.getFlowerTaskModel()) != null && flowerTaskModel2.LIZIZ()) {
                XrtcHostInquireServiceImpl.LIZ().LJIJ(taskToken, taskExtra, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.xr.fusion.FlowerTaskHandler$handleTaskFinish$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str3) throws JSONException {
                        String str4;
                        String str5;
                        XrEvnModel xrEvnModel8;
                        FlowerTaskModel flowerTaskModel7;
                        boolean zBooleanValue = bool.booleanValue();
                        String str6 = str3;
                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                        if (str6 == null) {
                            str6 = "";
                        }
                        if (zBooleanValue) {
                            str4 = ProfileManager.VERSION;
                        } else {
                            str4 = "0";
                        }
                        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                        C1817510xHu c1817510xHu3 = C1817510xHu.LIZ;
                        String strLIZIZ2 = C1817510xHu.LIZIZ();
                        XrRoomInfo xrRoomInfoLIZJ8 = C1817510xHu.LIZJ();
                        if (xrRoomInfoLIZJ8 != null && (xrEvnModel8 = xrRoomInfoLIZJ8.LJI) != null && (flowerTaskModel7 = xrEvnModel8.getFlowerTaskModel()) != null && flowerTaskModel7.LJ()) {
                            str5 = "video_call";
                        } else {
                            str5 = "feed_share";
                        }
                        XrRtcMonitorHelper.LJIILL(str6, str4, iElapsedRealtime, strLIZIZ2, str5);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            HashMap map = new HashMap();
            map.put("token", taskToken);
            map.put("unique_id", strValueOf);
            TaskServiceImpl.LJJII().LJJIFFI(map, new IUploadCallback() { // from class: X.0x9v
                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                public final void LIZ(Integer num, List list, List list2, boolean z) throws JSONException {
                    String str3;
                    String str4;
                    XrEvnModel xrEvnModel8;
                    FlowerTaskModel flowerTaskModel7;
                    if (((Boolean) HuolongguoFeedLiveTaskRefreshSetting.LIZ.getValue()).booleanValue()) {
                        Event event = new Event("do_action_success", System.currentTimeMillis(), null);
                        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", "native_dialog")));
                        EventCenter.enqueueEvent(event);
                    }
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    if (z) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    C1817510xHu c1817510xHu3 = C1817510xHu.LIZ;
                    String strLIZIZ2 = C1817510xHu.LIZIZ();
                    XrRoomInfo xrRoomInfoLIZJ8 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ8 != null && (xrEvnModel8 = xrRoomInfoLIZJ8.LJI) != null && (flowerTaskModel7 = xrEvnModel8.getFlowerTaskModel()) != null && flowerTaskModel7.LJ()) {
                        str4 = "video_call";
                    } else {
                        str4 = "feed_share";
                    }
                    XrRtcMonitorHelper.LJIILL("", str3, iElapsedRealtime, strLIZIZ2, str4);
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str3) {
                    IUploadCallback.DefaultImpls.uploadTaskResult2(this, z, list, list2, num, str3);
                }
            }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
        }
    }
}
