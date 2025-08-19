package com.ss.android.ugc.aweme.miniapp.utils;

import X.C0XNL;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppFollowRelation;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.HostProcessBridge;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniAppShareUtils {
    public static void LIZ(final Activity activity, final String str, final long j, final BdpHostMethodCallback bdpHostMethodCallback) {
        final JSONObject jSONObject = new JSONObject();
        final IBaseLibDepend baseLibDepend = MiniAppService.inst().getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.boltsCall(0L, new CallInBackgroundCallback() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback
                public final Object onResult(TaskModel taskModel) throws JSONException {
                    try {
                        return baseLibDepend.getFollowRelation(str, j);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppShareUtils$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        try {
                            JSONObject jSONObject2 = jSONObject;
                            jSONObject2.put("status_msg", "get_relation_api_fail");
                            jSONObject2.put("status_code", "failed");
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.ut.MiniAppShareUtils$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                            AppBrandLogger.stacktrace(5, "TMA_MiniAppShareUtils", e.getStackTrace());
                        }
                        bdpHostMethodCallback.onResponse(BdpHostMethodResult.Builder.createOk(jSONObject).build());
                        return null;
                    }
                }
            }, new ContinueCallback() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.2
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback
                public final Object onResult(TaskModel taskModel) throws JSONException {
                    if (taskModel.getResult() != null) {
                        final MicroAppFollowRelation microAppFollowRelation = (MicroAppFollowRelation) taskModel.getResult();
                        if (microAppFollowRelation != null && microAppFollowRelation.status_code == 0 && !microAppFollowRelation.isFriend() && !taskModel.isFaulted) {
                            Activity activity2 = activity;
                            final long j2 = j;
                            IBaseLibDepend baseLibDepend2 = MiniAppService.inst().getBaseLibDepend();
                            if (baseLibDepend2 != null) {
                                baseLibDepend2.showMutualFollowUserDialog(activity2, microAppFollowRelation, j2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.3
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, getClass().getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                                        String simpleName;
                                        anonymousClass3.getClass();
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("final_status", "cancel");
                                        HostProcessBridge.logEvent("click_mp_follow_dialog", new JSONObject(eventMapBuilderNewBuilder.builder()));
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(anonymousClass3.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppShareUtils$3", "com_ss_android_ugc_aweme_miniapp_utils_MiniAppShareUtils$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                }, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.4
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, getClass().getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                                        String simpleName;
                                        anonymousClass4.getClass();
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("final_status", "confirm");
                                        HostProcessBridge.logEvent("click_mp_follow_dialog", new JSONObject(eventMapBuilderNewBuilder.builder()));
                                        final long fromUserId = microAppFollowRelation.getFromUserId();
                                        final long j3 = j2;
                                        final IBaseLibDepend baseLibDepend3 = MiniAppService.inst().getBaseLibDepend();
                                        if (baseLibDepend3 != null) {
                                            baseLibDepend3.boltsCall(0L, new CallInBackgroundCallback() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.5
                                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback
                                                public final Object onResult(TaskModel taskModel2) {
                                                    try {
                                                        baseLibDepend3.mutualFollowUser(fromUserId, j3);
                                                        return null;
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppShareUtils$5", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                                        AppBrandLogger.stacktrace(5, "TMA_MiniAppShareUtils", e.getStackTrace());
                                                        return null;
                                                    }
                                                }
                                            }, new ContinueCallback() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils.6
                                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback
                                                public final Object onResult(TaskModel taskModel2) {
                                                    return null;
                                                }
                                            }, false);
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(anonymousClass4.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppShareUtils$4", "com_ss_android_ugc_aweme_miniapp_utils_MiniAppShareUtils$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                            HostProcessBridge.logEvent("show_mp_follow_dialog", new JSONObject(EventMapBuilder.newBuilder().builder()));
                            return null;
                        }
                        try {
                            JSONObject jSONObject2 = jSONObject;
                            jSONObject2.put("status_msg", "already_friends");
                            jSONObject2.put("status_code", "failed");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.MiniAppShareUtils$2", "ores", "org/json/JSONException", ProfileManager.VERSION);
                            AppBrandLogger.stacktrace(5, "TMA_MiniAppShareUtils", e.getStackTrace());
                        }
                        bdpHostMethodCallback.onResponse(BdpHostMethodResult.Builder.createOk(jSONObject).build());
                        return null;
                    }
                    return null;
                }
            }, true);
        }
    }
}
