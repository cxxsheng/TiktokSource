package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C1273204rn;
import X.C16ET;
import X.C1754620veT;
import X.C1837840xoh;
import X.C1849440y7P;
import X.C1849460y7R;
import X.C1D8O;
import X.C1DE0;
import X.C2256591DDy;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS423S0100000_36;
import Y.AContinuationS316S0200000_36;
import Y.AContinuationS73S0400000_36;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipSchema extends BaseSessionAction {
    public static final C1837840xoh Companion = new C1837840xoh();
    public static SessionInfo mSessionInfo;
    public boolean showGameCallEntrance;

    /* loaded from: classes23.dex */
    public static abstract class InnerAdaptDialog extends BaseBottomShareDialog implements C1D8O {
        @Override // X.InterfaceC2256481DDn
        public void executePadAdaptOperation() {
        }

        @Override // X.C1D8O
        public float getPadAdaptContentPaddingTop() {
            return 6.0f;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // X.InterfaceC2256481DDn
        public C2256591DDy getPadAdaptDialogConfig() {
            return C1273204rn.LIZ();
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostPause() {
            if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
                super.onHostPause();
            }
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        public void onHostResume() {
            if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
                super.onHostResume();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerAdaptDialog(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    private final Task<Boolean> canShowVideoCall(final SessionInfo sessionInfo) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        boolean z = true;
        if (sessionInfo.isSingleChat()) {
            RtcChatCallHelper.LIZLLL(sessionInfo, 1, new Callback() { // from class: X.0xok
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) throws NumberFormatException {
                    boolean z2;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zLIZJ = RtcChatCallHelper.LIZJ(sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId(), "VoipSchema_canShowVideoCall");
                    if (zBooleanValue && zLIZJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    taskCompletionSource.trySetResult(Boolean.valueOf(z2));
                }
            });
        } else if (sessionInfo.isGroupChat()) {
            if (sessionInfo.groupDisableVoipEntranceReason() != NoEntranceReason.ENABLE) {
                z = false;
            }
            taskCompletionSource.trySetResult(Boolean.valueOf(z));
        }
        Task<Boolean> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public final boolean canShowAudioCall(SessionInfo sessionInfo) {
        if (sessionInfo.isSingleChat()) {
            return RtcChatCallHelper.LIZ(sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId(), "VoipSchema_canShowAudioCall");
        }
        if (sessionInfo.isGroupChat() && sessionInfo.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void isSupportGameEntrance(final com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r5) {
        /*
            r4 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager.LIZJ(r5)
            r3 = 1
            if (r0 == 0) goto L10
            X.0xoj r0 = new X.0xoj
            r0.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZLLL(r5, r3, r0)
        Lf:
            return
        L10:
            if (r5 == 0) goto Lf
            boolean r0 = r5.isGroupChat()
            if (r0 != r3) goto Lf
            com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason r1 = r5.groupDisableVoipEntranceReason()
            com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason r0 = com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason.ENABLE
            if (r1 != r0) goto L3d
            r2 = 1
        L21:
            if (r1 != r0) goto L3b
            r1 = 1
        L24:
            int r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LJ()
            if (r0 != 0) goto L30
            if (r1 != 0) goto L34
        L2c:
            r3 = 0
        L2d:
            r4.showGameCallEntrance = r3
            return
        L30:
            if (r0 != r3) goto L2c
            if (r2 == 0) goto L2c
        L34:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZIZ()
            if (r0 == 0) goto L2c
            goto L2d
        L3b:
            r1 = 0
            goto L24
        L3d:
            r2 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.isSupportGameEntrance(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    private final void confirmDialog(final Context context, final Function0<Unit> function0) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InnerAdaptDialog(context) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema$confirmDialog$bottomSheetDialog$1
            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public int getContentResId() {
                return R.layout.__res_0x7f0d1a86;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.InnerAdaptDialog, X.InterfaceC2256481DDn
            public void executePadAdaptOperation() {
                View viewFindViewById = findViewById(R.id.b5b);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = findViewById(R.id.space);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.InnerAdaptDialog, X.InterfaceC2256481DDn
            public C2256591DDy getPadAdaptDialogConfig() {
                return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4091);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public void initView() {
                View viewFindViewById = findViewById(R.id.tic);
                if (viewFindViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(function0, this, 697));
                }
                View viewFindViewById2 = findViewById(R.id.b5b);
                if (viewFindViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2679));
                }
            }

            {
                int iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1208c9, true);
            }
        });
    }

    public final Task<Integer> determineVoipResult(Context context, C1849440y7P c1849440y7P) {
        int i;
        if (c1849440y7P.LJIIIIZZ == null) {
            IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
            if (c1849440y7P.LJFF) {
                i = R.style.__res_0x7f12089f;
            } else {
                i = R.style.__res_0x7f1208c9;
            }
            return new VoipBottomSheetDialog(c1849440y7P, context, iPadCustomViewServiceLIZIZ.LJIIIIZZ(i, true)).showWithTask();
        }
        Task<Integer> taskCall = Task.call(new ACallableS423S0100000_36(c1849440y7P, 10));
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        return taskCall;
    }

    public final Task<Object> doAudioCall(Uri uri, Bundle bundle) {
        String string = new Uri.Builder().scheme(uri.getScheme()).path("//im/audio_invoke").query(uri.getQuery()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C16ET c16etLIZ = C1849460y7R.LIZ(string);
        c16etLIZ.LIZLLL(bundle);
        Task<Object> taskContinueWithTask = C1849460y7R.LIZJ(c16etLIZ).continueWithTask(new Continuation() { // from class: X.0JdY
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.getResult() != null) {
                    return Task.forResult(2);
                }
                return Task.forError(task.getError());
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    public final Task<Object> doVideoCall(Uri uri, Bundle bundle) {
        String string = new Uri.Builder().scheme(uri.getScheme()).path("//im/video_invoke").query(uri.getQuery()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C16ET c16etLIZ = C1849460y7R.LIZ(string);
        c16etLIZ.LIZLLL(bundle);
        Task<Object> taskContinueWithTask = C1849460y7R.LIZJ(c16etLIZ).continueWithTask(new Continuation() { // from class: X.0JdZ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.getResult() != null) {
                    return Task.forResult(2);
                }
                return Task.forError(task.getError());
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction, X.InterfaceC1726190uuc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isSupport(java.lang.String r7, X.C1726000uuJ r8) {
        /*
            r6 = this;
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            android.net.Uri r1 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "initial_action"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L41
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L35
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L41
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L41
            if (r8 == 0) goto L33
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r8.LIZ
        L27:
            com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.mSessionInfo = r0
            if (r8 == 0) goto L2d
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r5 = r8.LIZ
        L2d:
            r6.isSupportGameEntrance(r5)
            boolean r0 = r6.showGameCallEntrance
            return r0
        L33:
            r0 = r5
            goto L27
        L35:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.cha.sky3.sc.voi7"
            java.lang.String r2 = "issup"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L41:
            if (r8 == 0) goto L67
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r8.LIZ
            if (r0 == 0) goto L4d
            java.lang.String r1 = r0.getSingleChatFromUserId()
            if (r1 != 0) goto L55
        L4d:
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r8.LIZIZ
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.getUid()
        L55:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r8.LIZ
            if (r0 == 0) goto L5d
            java.lang.String r5 = r0.getConversationId()
        L5d:
            X.0xoh r0 = com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.Companion
            r0.getClass()
            boolean r0 = X.C1837840xoh.LIZ(r7, r1, r5)
            return r0
        L67:
            r1 = r5
            if (r8 == 0) goto L5d
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema.isSupport(java.lang.String, X.0uuJ):boolean");
    }

    private final Task<C1849440y7P> buildVoipParams(Uri uri, final SessionInfo sessionInfo, Bundle bundle) {
        final String string = bundle.getString("confirm_tip");
        final String string2 = bundle.getString("video_icon_url");
        final boolean z = bundle.getBoolean("enable_audio", true);
        final boolean z2 = bundle.getBoolean("enable_video", true);
        final boolean z3 = bundle.getBoolean("transparent", false);
        final String string3 = bundle.getString("entrance_key", "");
        String string4 = bundle.getString("voip_type", null);
        final String string5 = bundle.getString("enter_from");
        if (string4 != null) {
            Task<C1849440y7P> taskForResult = Task.forResult(new C1849440y7P(sessionInfo, false, false, string, string2, z3, string3, string5, string4, 6));
            Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
            return taskForResult;
        }
        Task taskContinueWith = canShowVideoCall(sessionInfo).continueWith(new Continuation() { // from class: X.0y7Q
            @Override // bolts.Continuation
            public final Object then(Task task) {
                boolean z4;
                boolean z5;
                SessionInfo sessionInfo2 = sessionInfo;
                if (((Boolean) task.getResult()).booleanValue() && z2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z && this.canShowAudioCall(sessionInfo)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new C1849440y7P(sessionInfo2, z4, z5, string, string2, z3, string3, string5, null, 256);
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction
    public Task<Object> doAction(Context context, String schema, SessionInfo sessionInfo, Bundle extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Uri uri = Uri.parse(schema);
        Integer numValueOf = null;
        try {
            String queryParameter = Uri.parse(schema).getQueryParameter("initial_action");
            if (queryParameter != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.sc.voi7", "doact", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            confirmDialog(context, new ALambdaS559S0200000_34(context, new XrMobParams("", XrMobEnterMethod.ACTION_BAR.getValue(), null, null), 77));
            Intrinsics.checkNotNull(uri);
            Task<Object> taskOnSuccessTask = buildVoipParams(uri, sessionInfo, extra).continueWithTask(new AContinuationS316S0200000_36(this, context, 1)).onSuccessTask(new Continuation() { // from class: X.0JdW
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return Task.forResult(0);
                }
            });
            Intrinsics.checkNotNullExpressionValue(taskOnSuccessTask, "onSuccessTask(...)");
            return taskOnSuccessTask;
        }
        Intrinsics.checkNotNull(uri);
        Task<Object> taskOnSuccessTask2 = buildVoipParams(uri, sessionInfo, extra).continueWithTask(new AContinuationS316S0200000_36(this, context, 2)).onSuccessTask(new AContinuationS73S0400000_36(this, sessionInfo, extra, uri, 2));
        Intrinsics.checkNotNullExpressionValue(taskOnSuccessTask2, "onSuccessTask(...)");
        return taskOnSuccessTask2;
    }

    public final void logChatVideoCallClick(String str, boolean z, String str2, String str3, String str4, String str5) {
        long jLJ;
        String str6;
        if (z) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(str);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("conversation_id", str);
        if (z) {
            str6 = "group";
        } else {
            str6 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str6);
        if (jLJ > 0) {
            eventMapBuilderNewBuilder.appendParam("to_user_id", jLJ);
        }
        eventMapBuilderNewBuilder.appendParam("click_from", str3);
        eventMapBuilderNewBuilder.appendParam("media_type", str2);
        eventMapBuilderNewBuilder.appendParam("is_online", str4);
        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_video_call_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema", "com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema", "logChatVideoCallClick", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
