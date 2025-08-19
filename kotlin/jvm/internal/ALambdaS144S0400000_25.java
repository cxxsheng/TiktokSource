package kotlin.jvm.internal;

import X.C016Y;
import X.C1103580eiP;
import X.C1103610eiS;
import X.C1103650eiW;
import X.C1104580ek1;
import X.C1104600ek3;
import X.C1116390f34;
import X.C1126450fJI;
import X.C112J;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133220fUD;
import X.C1136690fZo;
import X.C1152410fzA;
import X.C853790XUo;
import X.C856600XcF;
import X.InterfaceC1102450ega;
import X.InterfaceC1116770f3g;
import X.InterfaceC1132230fSc;
import X.InterfaceC518130KDo;
import X.InterfaceC518150KDq;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTask;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskParser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.boxvideo.UgLuckyCatTaskPagePendantTaskShowMethod;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS144S0400000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0400000_25(C856600XcF c856600XcF, DyliteAssistantPopViewTask dyliteAssistantPopViewTask, C112J c112j, C1136690fZo c1136690fZo, int i) {
        super(0);
        this.$t = i;
        this.l2 = c856600XcF;
        this.l3 = dyliteAssistantPopViewTask;
        this.l1 = c112j;
        this.l0 = c1136690fZo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(C1104580ek1 c1104580ek1, C1104580ek1 c1104580ek12, Function1<? super C1104600ek3, Unit> function1, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = c1104580ek1;
        this.l3 = c1104580ek12;
        this.l2 = function1;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(TaskParser taskParser, TaskParser taskParser2, Object obj, Function1<? super ITask, Unit> function1, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = taskParser;
        this.l2 = taskParser2;
        this.l1 = obj;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0400000_25(Function0 function0, C1152410fzA c1152410fzA, XReadableMap xReadableMap, XBridgeMethod.Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l2 = function0;
        this.l3 = c1152410fzA;
        this.l1 = xReadableMap;
        this.l0 = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(final ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        Activity topActivity = LifecycleSDK.getTopActivity();
        Intrinsics.checkExpressionValueIsNotNull(topActivity, "LifecycleSDK.getTopActivity()");
        TimonMedia.withWritePermission(topActivity, "bpea-luckycat_jsb", new TimonMediaCallback<Unit>() { // from class: X.0fzD
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i, Unit unit, String str) {
                if (i == ResultCode.RESULT_OK.getValue()) {
                    C1160410gC4.LIZJ("LuckyDogSaveVideoToPhotosAlbumXBridge", "withWritePermission success");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("withWritePermission fail, code=");
                sb.append(i);
                C1160410gC4.LIZIZ("LuckyDogSaveVideoToPhotosAlbumXBridge", StringBuilderCache.release(sb));
                ALambdaS144S0400000_25 aLambdaS144S0400000_252 = this.LIZ;
                XCoreBridgeMethod.onFailure$default((C1152410fzA) aLambdaS144S0400000_252.l3, (XBridgeMethod.Callback) aLambdaS144S0400000_252.l0, -6, "permission denied", null, 8, null);
            }
        }, (Function0<Unit>) aLambdaS144S0400000_25.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        final UgLuckyCatTaskPagePendantTaskShowMethod ugLuckyCatTaskPagePendantTaskShowMethod = (UgLuckyCatTaskPagePendantTaskShowMethod) aLambdaS144S0400000_25.l3;
        final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS144S0400000_25.l0;
        final InterfaceC518150KDq interfaceC518150KDq = (InterfaceC518150KDq) aLambdaS144S0400000_25.l2;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS144S0400000_25.l1;
        ThreadUtils.LIZJ(1500L, new Runnable() { // from class: X.0fbY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ugLuckyCatTaskPagePendantTaskShowMethod.handle(iBDXBridgeContext, interfaceC518150KDq, completionBlock);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        final Function0 function0 = (Function0) aLambdaS144S0400000_25.l2;
        C1126450fJI c1126450fJI = new C1126450fJI() { // from class: X.0fWr
            public final C1134930fWy LIZ = new InterfaceC1133320fUN() { // from class: X.0fWy
                @Override // X.InterfaceC1133320fUN
                public final void LJFF(int i) {
                }

                @Override // X.InterfaceC1133320fUN
                public final void onFailed() {
                    ALog.i("WatchVideoTaskComponent", "showBubbleExtend onFailed");
                }

                @Override // X.InterfaceC1133320fUN
                public final void LIZIZ(boolean z) {
                    ALog.i("WatchVideoTaskComponent", "showBubbleExtend onAnimationStart");
                }

                @Override // X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                    ALog.i("WatchVideoTaskComponent", "showBubbleExtend onAnimationEnd");
                }
            };

            @Override // X.C1126450fJI, X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                return this.LIZ;
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void onFailed() {
                ALog.i("WatchVideoTaskComponent", "showBubble onFailed");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
                ALog.i("WatchVideoTaskComponent", "showBubble onAnimationStart");
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                ALog.i("WatchVideoTaskComponent", "showBubble onAnimationEnd");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
        C1133220fUD c1133220fUD = (C1133220fUD) aLambdaS144S0400000_25.l1;
        if (c1133220fUD != null) {
            InterfaceC1132230fSc interfaceC1132230fSc = ((WatchVideoTaskComponent) aLambdaS144S0400000_25.l3).f;
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LLLLLZIL((NormalizedExtendData) aLambdaS144S0400000_25.l0, c1133220fUD, false, false, c1126450fJI);
            }
        } else {
            InterfaceC1132230fSc interfaceC1132230fSc2 = ((WatchVideoTaskComponent) aLambdaS144S0400000_25.l3).f;
            if (interfaceC1132230fSc2 != null) {
                interfaceC1132230fSc2.LLLLZ((NormalizedExtendData) aLambdaS144S0400000_25.l0, c1126450fJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aLambdaS144S0400000_25.l3;
        NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS144S0400000_25.l0;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25((Function0) aLambdaS144S0400000_25.l1, (Function0<Unit>) 494);
        watchVideoTaskComponent.getClass();
        MapModeKtxKt.runOnUiThread(watchVideoTaskComponent, 0L, new ALambdaS299S0300000_25(watchVideoTaskComponent, (WatchVideoTaskComponent) normalizedExtendData, (NormalizedExtendData) aLambdaS856S0100000_25, (Function0<Unit>) 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        C1132830fTa.LJ((C1132990fTq) aLambdaS144S0400000_25.l2, null, true);
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null) {
            NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS144S0400000_25.l0;
            final UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aLambdaS144S0400000_25.l3;
            final Function0 function0 = (Function0) aLambdaS144S0400000_25.l1;
            interfaceC1132230fSc.LLLLZ(normalizedExtendData, new C1126450fJI() { // from class: X.0fWZ
                public final C1135000fX5 LIZ = new InterfaceC1133320fUN() { // from class: X.0fX5
                    @Override // X.InterfaceC1133320fUN
                    public final void LJFF(int i) {
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void onFailed() {
                        ALog.i("UploadStrokeTask", "showNormalExtend onFailed");
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZIZ(boolean z) {
                        ALog.i("UploadStrokeTask", "showNormalExtend onAnimationStart");
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        ALog.i("UploadStrokeTask", "showNormalExtend onAnimationEnd");
                    }
                };

                @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                public final InterfaceC1133320fUN LJ() {
                    return this.LIZ;
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void onFailed() {
                    String strLJI;
                    C1134100fVd c1134100fVd = uploadStrokeTaskComponent.c;
                    if (c1134100fVd != null) {
                        strLJI = c1134100fVd.LJI();
                    } else {
                        strLJI = null;
                    }
                    if (!Intrinsics.areEqual(strLJI, "low_vv_swipe_up_task")) {
                        uploadStrokeTaskComponent.h = false;
                    }
                    ALog.i("UploadStrokeTask", "showNormal onFailed");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showNormal onAnimationEnd: ");
                    sb.append(z);
                    ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void LIZIZ(boolean z) {
                    String strLJI;
                    C1134100fVd c1134100fVd = uploadStrokeTaskComponent.c;
                    if (c1134100fVd != null) {
                        strLJI = c1134100fVd.LJI();
                    } else {
                        strLJI = null;
                    }
                    if (!Intrinsics.areEqual(strLJI, "low_vv_swipe_up_task")) {
                        uploadStrokeTaskComponent.LLLIIL();
                    }
                    ALog.i("UploadStrokeTask", "showNormal onAnimationStart");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aLambdaS144S0400000_25.l3;
        C1132990fTq c1132990fTq = (C1132990fTq) aLambdaS144S0400000_25.l2;
        NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS144S0400000_25.l0;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25((Function0) aLambdaS144S0400000_25.l1, (Function0<Unit>) 484);
        uploadStrokeTaskComponent.getClass();
        MapModeKtxKt.runOnUiThread(uploadStrokeTaskComponent, 0L, new ALambdaS144S0400000_25(c1132990fTq, (C1132990fTq) normalizedExtendData, (NormalizedExtendData) uploadStrokeTaskComponent, (UploadStrokeTaskComponent) aLambdaS856S0100000_25, (Function0<Unit>) 8));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[PHI: r1
      0x002b: PHI (r1v2 android.content.Context) = (r1v10 android.content.Context), (r1v11 android.content.Context) binds: [B:3:0x001a, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS144S0400000_25 r10) {
        /*
            X.C1116810f3k.LIZJ()
            java.lang.Object r1 = r10.l1
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r4 = r10.l0
            X.0f34 r4 = (X.C1116390f34) r4
            java.lang.Object r2 = r10.l3
            X.0f3g r2 = (X.InterfaceC1116770f3g) r2
            java.lang.Object r3 = r10.l2
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.example.ug.explore.api.widget.guide.xiaomi.MiOrVivoSysGuideStrategy$Companion$showPermissionPage$dialogListener$1 r7 = new com.example.ug.explore.api.widget.guide.xiaomi.MiOrVivoSysGuideStrategy$Companion$showPermissionPage$dialogListener$1
            r7.<init>()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 != 0) goto L2b
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            if (r1 == 0) goto L28
            boolean r0 = r1.isFinishing()
            if (r0 == 0) goto L2b
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r5 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r5.<init>(r1)
            java.lang.String r1 = r4.LIZJ
            int r0 = r1.length()
            if (r0 != 0) goto L3a
            java.lang.String r1 = "开启系统权限"
        L3a:
            r5.title(r1)
            java.lang.String r1 = r4.LJ
            int r0 = r1.length()
            if (r0 != 0) goto L47
            java.lang.String r1 = "在桌面添加快捷方式，需前往系统设置，为抖音打开「添加桌面快捷方式」权限"
        L47:
            r5.message(r1)
            java.lang.String r6 = r4.LJI
            int r0 = r6.length()
            if (r0 != 0) goto L54
            java.lang.String r6 = "知道了"
        L54:
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder.negativeButton$default(r5, r6, r7, r8, r9, r10)
            java.lang.String r6 = r4.LJFF
            int r0 = r6.length()
            if (r0 != 0) goto L64
            java.lang.String r6 = "去设置"
        L64:
            r10 = r8
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder.positiveButton$default(r5, r6, r7, r8, r9, r10)
            com.bytedance.dux.dialog.base.AbstractDialog r0 = r5.build()
            if (r0 == 0) goto L71
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
        L71:
            if (r2 == 0) goto L28
            r2.LJ(r3)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS144S0400000_25.invoke$1(kotlin.jvm.internal.ALambdaS144S0400000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        ALog.i("DyliteAssistantPopViewTask", "onDismiss is called.");
        ((C856600XcF) aLambdaS144S0400000_25.l2).LIZIZ();
        C853790XUo.LIZIZ("DyliteAssistantPopViewTask", false);
        DyliteAssistantPopViewTask dyliteAssistantPopViewTask = (DyliteAssistantPopViewTask) aLambdaS144S0400000_25.l3;
        FragmentActivity fragmentActivityLIZJ = ((C112J) aLambdaS144S0400000_25.l1).LIZJ();
        C1136690fZo c1136690fZo = (C1136690fZo) aLambdaS144S0400000_25.l0;
        dyliteAssistantPopViewTask.getClass();
        DyliteAssistantPopViewTask.LJFF(fragmentActivityLIZJ, c1136690fZo);
        if (C016Y.LIZ()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_assistant_dismiss", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "mobAssistantDismissEvent$main_frame_release", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        C1103580eiP c1103580eiP;
        long j;
        long jLongValue;
        ALog.i("VideoTaskExecutor", "startTask inner");
        C1103650eiW c1103650eiWLIZIZ = (C1103650eiW) aLambdaS144S0400000_25.l2;
        if (c1103650eiWLIZIZ == null) {
            Gson gson = C1103610eiS.LIZ;
            c1103650eiWLIZIZ = C1103610eiS.LIZIZ((ActionTaskModel) aLambdaS144S0400000_25.l0);
        }
        if (c1103650eiWLIZIZ != null && (c1103580eiP = c1103650eiWLIZIZ.LIZ) != null) {
            if (c1103580eiP.LJII == -1) {
                Long lLIZJ = c1103580eiP.LIZJ.LIZJ();
                if (lLIZJ != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 300;
                }
                j = jLongValue * 1000;
            } else {
                j = c1103580eiP.LJII;
            }
            if (c1103580eiP != null && c1103580eiP.LIZIZ != null && c1103580eiP != null && c1103580eiP.LIZJ != null) {
                VideoTaskHelper videoTaskHelper = new VideoTaskHelper();
                ActionTaskModel actionTaskModel = (ActionTaskModel) aLambdaS144S0400000_25.l0;
                VideoTaskExecutor videoTaskExecutor = (VideoTaskExecutor) aLambdaS144S0400000_25.l3;
                Function1 function1 = (Function1) aLambdaS144S0400000_25.l1;
                videoTaskHelper.LIZLLL(c1103580eiP.LIZIZ, c1103580eiP.LIZJ, new ALambdaS35S0500000_25(actionTaskModel, (ActionTaskModel) videoTaskExecutor, (VideoTaskExecutor) videoTaskHelper, (VideoTaskHelper) c1103580eiP, (C1103580eiP) function1, (Function1<? super Boolean, Unit>) 1), new ALambdaS550S0200000_25(actionTaskModel, (ActionTaskModel) function1, (Function1<? super Boolean, Unit>) 54), j);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS144S0400000_25 aLambdaS144S0400000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task ");
        sb.append((ITask) aLambdaS144S0400000_25.l3);
        sb.append(" lifecycle change from ");
        sb.append((ITask.Lifecycle) aLambdaS144S0400000_25.l2);
        sb.append(" to ");
        sb.append((ITask.Lifecycle) aLambdaS144S0400000_25.l0);
        ALog.d("TaskLifeCycleManager", StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) aLambdaS144S0400000_25.l1).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC1102450ega) it.next()).LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x010f A[Catch: Exception -> 0x016d, TryCatch #0 {Exception -> 0x016d, blocks: (B:5:0x0015, B:7:0x001c, B:9:0x0022, B:11:0x0029, B:13:0x0031, B:16:0x003c, B:18:0x0042, B:19:0x0046, B:21:0x004c, B:22:0x0050, B:24:0x0056, B:25:0x005a, B:27:0x0060, B:28:0x0064, B:30:0x006a, B:31:0x006e, B:15:0x0037, B:32:0x0074, B:34:0x007a, B:41:0x008b, B:44:0x0093, B:46:0x009b, B:48:0x00c1, B:49:0x00e2, B:52:0x00e7, B:54:0x00eb, B:56:0x00f1, B:57:0x00fa, B:59:0x0103, B:61:0x010a, B:62:0x010f, B:64:0x011e, B:65:0x0122, B:67:0x0136, B:68:0x013a, B:70:0x0143, B:72:0x014c, B:74:0x0152, B:76:0x0158, B:78:0x015e), top: B:85:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS144S0400000_25 r13) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS144S0400000_25.invoke$3(kotlin.jvm.internal.ALambdaS144S0400000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0305  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS144S0400000_25 r16) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS144S0400000_25.invoke$6(kotlin.jvm.internal.ALambdaS144S0400000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(WatchVideoTaskComponent watchVideoTaskComponent, WatchVideoTaskComponent watchVideoTaskComponent2, C1132990fTq c1132990fTq, NormalizedExtendData normalizedExtendData, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = watchVideoTaskComponent;
        this.l2 = watchVideoTaskComponent2;
        this.l0 = c1132990fTq;
        this.l1 = normalizedExtendData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(C1103650eiW c1103650eiW, C1103650eiW c1103650eiW2, ActionTaskModel actionTaskModel, VideoTaskExecutor videoTaskExecutor, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = c1103650eiW;
        this.l0 = c1103650eiW2;
        this.l3 = actionTaskModel;
        this.l1 = videoTaskExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(ITask iTask, ITask iTask2, ITask.Lifecycle lifecycle, ITask.Lifecycle lifecycle2, ArrayList<InterfaceC1102450ega> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l3 = iTask;
        this.l2 = iTask2;
        this.l0 = lifecycle;
        this.l1 = lifecycle2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(C1132990fTq c1132990fTq, C1132990fTq c1132990fTq2, NormalizedExtendData normalizedExtendData, UploadStrokeTaskComponent uploadStrokeTaskComponent, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = c1132990fTq;
        this.l0 = c1132990fTq2;
        this.l3 = normalizedExtendData;
        this.l1 = uploadStrokeTaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(UploadStrokeTaskComponent uploadStrokeTaskComponent, UploadStrokeTaskComponent uploadStrokeTaskComponent2, C1132990fTq c1132990fTq, NormalizedExtendData normalizedExtendData, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = uploadStrokeTaskComponent;
        this.l2 = uploadStrokeTaskComponent2;
        this.l0 = c1132990fTq;
        this.l1 = normalizedExtendData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(UgLuckyCatTaskPagePendantTaskShowMethod ugLuckyCatTaskPagePendantTaskShowMethod, UgLuckyCatTaskPagePendantTaskShowMethod ugLuckyCatTaskPagePendantTaskShowMethod2, IBDXBridgeContext iBDXBridgeContext, InterfaceC518150KDq interfaceC518150KDq, CompletionBlock<InterfaceC518130KDo> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.l3 = ugLuckyCatTaskPagePendantTaskShowMethod;
        this.l0 = ugLuckyCatTaskPagePendantTaskShowMethod2;
        this.l2 = iBDXBridgeContext;
        this.l1 = interfaceC518150KDq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0400000_25(C1133220fUD c1133220fUD, C1133220fUD c1133220fUD2, WatchVideoTaskComponent watchVideoTaskComponent, NormalizedExtendData normalizedExtendData, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1133220fUD;
        this.l3 = c1133220fUD2;
        this.l0 = watchVideoTaskComponent;
        this.l2 = normalizedExtendData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0400000_25(Context context, C1116390f34 c1116390f34, InterfaceC1116770f3g interfaceC1116770f3g, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = c1116390f34;
        this.l3 = interfaceC1116770f3g;
        this.l2 = bundle;
    }
}
