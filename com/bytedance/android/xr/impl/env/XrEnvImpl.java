package com.bytedance.android.xr.impl.env;

import O.O;
import X.C500830Jdm;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.widget.dialog.XrUserInfoDialog;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi;
import com.bytedance.android.xr.xrsdk_api.business.XRSceneEnv$XRScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrEnvImpl implements IXrEnvApi {
    public static final XrEnvImpl LIZ = new XrEnvImpl();
    public static WeakReference<XrUserInfoDialog> LIZIZ;

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final boolean canChatRoomJoinerInvite() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final void destroyChatRoomPersonalDialog() {
        WeakReference<XrUserInfoDialog> weakReference;
        XrUserInfoDialog xrUserInfoDialog;
        WeakReference<XrUserInfoDialog> weakReference2 = LIZIZ;
        if (weakReference2 != null && weakReference2.get() != null && (weakReference = LIZIZ) != null && (xrUserInfoDialog = weakReference.get()) != null) {
            xrUserInfoDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final void refreshChatRoomPersonalDialog() {
        WeakReference<XrUserInfoDialog> weakReference;
        XrUserInfoDialog xrUserInfoDialog;
        WeakReference<XrUserInfoDialog> weakReference2 = LIZIZ;
        if (weakReference2 != null && weakReference2.get() != null && (weakReference = LIZIZ) != null && (xrUserInfoDialog = weakReference.get()) != null) {
            xrUserInfoDialog.initViewAndData();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final void checkInviteActivityFinished() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : ArraysKt___ArraysKt.reversed(activityStack)) {
            if (TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity") || TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.im.sdk.group.GroupMemberSelectActivity")) {
                activity.finish();
            }
            if (activity instanceof XrAvCallActivity) {
                return;
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final Object provideResourceFinder() {
        IExternalService orNull;
        C500830Jdm c500830Jdm = C500830Jdm.LIZ;
        if (!C500830Jdm.LIZ() || (orNull = IExternalService.Companion.getOrNull()) == null) {
            return null;
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        orNull.abilityService().effectService().provideResourceFinder(new IAVEffectService.IAVEffectReadyCallback<IAVEffectService.ResourceFinder>() { // from class: X.0xVS
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(IAVEffectService.ResourceFinder resourceFinder) {
                final IAVEffectService.ResourceFinder resourceFinder2 = resourceFinder;
                if (resourceFinder2 != null) {
                    taskCompletionSource.trySetResult(new IAVEffectService.ResourceFinder() { // from class: X.0xVT
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.ResourceFinder
                        public final long createNativeResourceFinder(long j) {
                            return resourceFinder2.createNativeResourceFinder(j);
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.ResourceFinder
                        public final void release(long j) {
                            resourceFinder2.release(j);
                        }
                    });
                } else {
                    taskCompletionSource.LIZIZ(new RuntimeException("Decompress failed"));
                }
            }
        });
        Task task = taskCompletionSource.getTask();
        try {
            task.waitForCompletion();
            if (task.isFaulted()) {
                ToolsLogUtil.LIZIZ(O.C("So decompress: LiveAppContext, get resource finder wrong,  task error: ", Log.getStackTraceString(task.getError())));
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.im.env.xre13", "pro12res2fin5", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return task.getResult();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final void isBroadcastScene(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null) {
            for (Activity activity : activityStack) {
                if (Intrinsics.areEqual(activity.getClass().getSimpleName(), "LiveBroadcastActivity") || Intrinsics.areEqual(activity.getClass().getSimpleName(), "LiveBgBroadcastActivity") || Intrinsics.areEqual(activity.getClass().getSimpleName(), "TransparentLiveBroadcastActivity")) {
                    Lazy lazy = XrHostInquireUtils.LIZ;
                    XrHostInquireUtils.LIZ().LJI(new ALambdaS920S0100000_36(callback, (Function1<? super Boolean, Unit>) 44));
                    return;
                }
            }
        }
        callback.invoke(Boolean.FALSE);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final XRSceneEnv$XRScene detectCurrentScene(Activity activity) {
        ILiveService liveService;
        ILiveRoomService iLiveRoomServiceRoomService;
        if (activity == null) {
            return XRSceneEnv$XRScene.CUSTOM;
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        if (XrHostUtils.LIZLLL().LIZ(activity)) {
            if (XrHostUtils.LIZLLL().LJ(activity)) {
                return XRSceneEnv$XRScene.DY_LIVE_AUDIENCE;
            }
            return XRSceneEnv$XRScene.DY_VIDEO_DETAIL;
        }
        if (XrHostUtils.LIZLLL().LJIIZILJ(activity)) {
            return XRSceneEnv$XRScene.DY_VIDEO_FEED;
        }
        String simpleName = activity.getClass().getSimpleName();
        if (Intrinsics.areEqual(simpleName, "LiveBroadcastActivity") || Intrinsics.areEqual(simpleName, "TransparentLiveBroadcastActivity") || Intrinsics.areEqual(simpleName, "LiveBgBroadcastActivity") || ((liveService = TTLiveService.getLiveService()) != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null && iLiveRoomServiceRoomService.isStreaming())) {
            return XRSceneEnv$XRScene.DY_LIVE_ANCHOR;
        }
        if (!Intrinsics.areEqual(simpleName, "LivePlayActivity") && !Intrinsics.areEqual(simpleName, "LivePlayActivityV2")) {
            if (Intrinsics.areEqual(simpleName, "FormatPlayActivity")) {
                return XRSceneEnv$XRScene.FORMAT;
            }
            if (!Intrinsics.areEqual(simpleName, "LiveFriendRoomBroadcastActivity") && !Intrinsics.areEqual(simpleName, "LiveFriendRoomGuestActivity")) {
                if (Intrinsics.areEqual(simpleName, "VideoRecordNewActivity")) {
                    return XRSceneEnv$XRScene.DY_SHOOT;
                }
                if (Intrinsics.areEqual(simpleName, "LiveGameActivity")) {
                    return XRSceneEnv$XRScene.DY_XS;
                }
                return XRSceneEnv$XRScene.CUSTOM;
            }
            return XRSceneEnv$XRScene.DY_LIVE_SHORT_VIDEO;
        }
        return XRSceneEnv$XRScene.DY_LIVE_AUDIENCE;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi
    public final Dialog createChatRoomPersonalDialog(Context context, Long l, int i, Boolean bool, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        XrUserInfoDialog xrUserInfoDialog = new XrUserInfoDialog(context, l, i, bool, onClickListener);
        LIZIZ = new WeakReference<>(xrUserInfoDialog);
        return xrUserInfoDialog;
    }
}
