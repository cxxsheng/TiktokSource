package com.ss.android.ugc.aweme.teen.search.ui;

import X.C086B;
import X.C0B6B;
import X.C1254790ieI;
import X.C1298460jmj;
import X.C1865307Ce;
import X.C1901760zTn;
import X.C2227551C0g;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS651S0100000_47;
import Y.AUListenerS212S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.base.utils.BaseBottomSheetDialog;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.teen.speech.api.interfaces.AsrListener;
import com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class VoiceInputDialog extends BaseBottomSheetDialog implements AsrListener, Handler.Callback, C0B6B {
    public static final C2227551C0g Companion = new Object() { // from class: X.1C0g
    };
    public float actionDownY;
    public int currentRecordState;
    public Function0<Unit> dismissByTouchOutsideCallback;
    public String guessWord;
    public final Handler handler;
    public boolean hasReport;
    public boolean haveGetLottieFromGecko;
    public long initStartTime;
    public boolean isLongPress;
    public HashMap<String, String> mobMap;
    public final Function1<String, Unit> onAsrResult;
    public long startTime;

    public static /* synthetic */ void getCurrentRecordState$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.teen.base.utils.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d36f4;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void onEngineStop() {
    }

    private final void removeRemindMessages() {
        QmiHandler.removeMessages2(this.handler, 1002);
    }

    public final void cancelCurrent() {
        if (this.currentRecordState != 0) {
            return;
        }
        setCurrentRecordState(3);
        stopRecognize();
    }

    private final void stopRecognize() {
        ((ISpeechService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISpeechService.class))).stopEngine();
        removeRemindMessages();
        QmiHandler.removeMessages2(this.handler, 1003);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.utils.BaseBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        setCurrentRecordState(-1);
        ((ISpeechService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISpeechService.class))).removeListener();
        super.dismiss();
        stopRecognize();
    }

    private final void showRemindWord() {
        String string;
        TextView textView = (TextView) findViewById(R.id.fv3);
        if (this.guessWord.length() > 0) {
            string = UiExtKt.LJI().getString(R.string.__res_0x7f118a2a, this.guessWord);
        } else {
            string = "";
        }
        textView.setText(string);
        UiExtKt.LJJIFFI(findViewById(R.id.fv3), true);
    }

    public final void onEngineStart() {
        setCurrentRecordState(0);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.initStartTime;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_voice_search_init_time", mapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.utils.BaseBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        ((ISpeechService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISpeechService.class))).setListener(this);
        ((ISpeechService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISpeechService.class))).startEngine();
    }

    private final void handleNetworkError() {
        ((TextView) findViewById(R.id.content)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f));
        UiExtKt.LJJIFFI(findViewById(R.id.dvj), true);
        if (this.haveGetLottieFromGecko) {
            UiExtKt.LJJIFFI(findViewById(R.id.t7i), false);
            playAnim$default(this, (LottieAnimationView) findViewById(R.id.bve), false, 2, null);
            C1901760zTn.LIZ((LottieAnimationView) findViewById(R.id.bve), new ALambdaS878S0100000_47(this, 281));
            return;
        }
        UiExtKt.LJJIFFI(findViewById(R.id.t7i), true);
    }

    private final void initInterActiveEvent() {
        UiExtKt.LJIL(findViewById(R.id.dvj), new ALambdaS931S0100000_47(this, 113));
        UiExtKt.LJIL(findViewById(R.id.r_h), new ALambdaS931S0100000_47(this, 114));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(findViewById(R.id.fix), new ATListenerS651S0100000_47(this, 4));
        UiExtKt.LJIL(findViewById(R.id.fix), AFLambdaS399S0000000_41.get$arr$(96));
    }

    private final void stopAllAnim() {
        stopAnim((LottieAnimationView) findViewById(R.id.bvg));
        stopAnim((LottieAnimationView) findViewById(R.id.bvf));
        stopAnim((LottieAnimationView) findViewById(R.id.vpw));
        stopAnim((LottieAnimationView) findViewById(R.id.r_h));
        stopAnim((LottieAnimationView) findViewById(R.id.bve));
        stopAnim((LottieAnimationView) findViewById(R.id.r_g));
    }

    public final void retryInErrorState() {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNeutralToast(getContext(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
            return;
        }
        playAnim$default(this, (LottieAnimationView) findViewById(R.id.r_g), false, 2, null);
        UiExtKt.LJJIFFI(findViewById(R.id.dvj), false);
        UiExtKt.LJJIFFI(findViewById(R.id.r_h), false);
        C1901760zTn.LIZ((LottieAnimationView) findViewById(R.id.r_g), new ALambdaS878S0100000_47(this, 282));
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0390  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initLottieAssets() throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog.initLottieAssets():void");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomSheetDialog baseBottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomSheetDialog baseBottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomSheetDialog);
        C1254790ieI.LIZ(baseBottomSheetDialog);
    }

    private final void stopAnim(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.cancelAnimation();
        UiExtKt.LJJIFFI(lottieAnimationView, false);
    }

    public final void onEngineError(String str) {
        setCurrentRecordState(3);
    }

    public final void setDismissByTouchOutsideCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dismissByTouchOutsideCallback = callback;
    }

    public final void setGuessWord(String guessWord) {
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        this.guessWord = guessWord;
    }

    public final void setMobMap(HashMap<String, String> mobMap) {
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        this.mobMap = mobMap;
    }

    @Override // X.C0B6B
    public void onTouchOutSide(BaseBottomSheetDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Function0<Unit> function0 = this.dismissByTouchOutsideCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomSheetDialog baseBottomSheetDialog) {
        Intrinsics.checkNotNull(baseBottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomSheetDialog baseBottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomSheetDialog);
        }
    }

    public final void onSpeechRecognizeFinish(String str) {
        this.onAsrResult.invoke(getTextFromJson(str));
        C086B.LIZ(SystemClock.elapsedRealtime() - this.startTime, this.mobMap);
        dismiss();
    }

    public final void onSpeechRecognizing(String str) {
        String textFromJson = getTextFromJson(str);
        if (textFromJson.length() > 0) {
            ((TextView) findViewById(R.id.content)).setText(textFromJson);
            removeRemindMessages();
            setCurrentRecordState(1);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomSheetDialog baseBottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomSheetDialog);
        if (baseBottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBottomSheetDialog instanceof BottomSheetDialog) || (baseBottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBottomSheetDialog);
    }

    private final void cancelCurrentAnim(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        stopAnim((LottieAnimationView) findViewById(R.id.r_h));
                        return;
                    }
                    return;
                }
                stopAnim((LottieAnimationView) findViewById(R.id.vpw));
                return;
            }
            stopAnim((LottieAnimationView) findViewById(R.id.bvf));
            return;
        }
        stopAnim((LottieAnimationView) findViewById(R.id.bvg));
    }

    public boolean com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 1002) {
            if (this.currentRecordState != 3) {
                showRemindWord();
            }
        } else if (i == 1003) {
            this.isLongPress = true;
            if (this.currentRecordState == 2) {
                ((TextView) findViewById(R.id.fv3)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a27));
                return true;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.utils.BaseBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws IOException, NumberFormatException {
        setCanDrag(false);
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.dwp), new ACListenerS40S0100000_2(this, 4193));
        setOnTouchOutSideListener(this);
        initLottieAssets();
        initInterActiveEvent();
        this.startTime = SystemClock.elapsedRealtime();
        this.initStartTime = System.currentTimeMillis();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomSheetDialog baseBottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_search_ui_VoiceInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBottomSheetDialog instanceof Dialog) && baseBottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBottomSheetDialog instanceof Dialog) && baseBottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBottomSheetDialog instanceof Dialog) && baseBottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBottomSheetDialog instanceof Dialog) && baseBottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBottomSheetDialog));
        }
    }

    private final String getTextFromJson(String str) {
        int i;
        boolean z;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("result")) {
            String string = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(jSONObject, "result"), 0), "text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int length = string.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            return string.subSequence(i2, length + 1).toString();
        }
        return "";
    }

    public final void retryRecognize(boolean z) {
        String string;
        removeRemindMessages();
        setCurrentRecordState(0);
        ((TextView) findViewById(R.id.content)).setText(getContext().getResources().getString(R.string.__res_0x7f118a26));
        if (z) {
            TextView textView = (TextView) findViewById(R.id.fv3);
            if (this.guessWord.length() > 0) {
                string = UiExtKt.LJI().getString(R.string.__res_0x7f118a2a, this.guessWord);
            } else {
                string = "";
            }
            textView.setText(string);
        }
        ((ISpeechService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISpeechService.class))).startEngine();
        this.initStartTime = 0L;
    }

    public final void setCurrentRecordState(int i) {
        int i2;
        if (i != -1) {
            boolean z = true;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            UiExtKt.LJJIFFI(findViewById(R.id.fv3), false);
                            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                                cancelCurrentAnim(this.currentRecordState);
                                handleNetworkError();
                                this.currentRecordState = i;
                                return;
                            }
                            UiExtKt.LJJIFFI(findViewById(R.id.dvj), true);
                            ((TextView) findViewById(R.id.content)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a25));
                            cancelCurrentAnim(this.currentRecordState);
                            playAnim$default(this, (LottieAnimationView) findViewById(R.id.bve), false, 2, null);
                            if (!this.haveGetLottieFromGecko) {
                                removeRemindMessages();
                                return;
                            } else {
                                C1901760zTn.LIZ((LottieAnimationView) findViewById(R.id.bve), new ALambdaS878S0100000_47(this, 280));
                                removeRemindMessages();
                            }
                        }
                    } else {
                        cancelCurrentAnim(this.currentRecordState);
                        playAnim$default(this, (LottieAnimationView) findViewById(R.id.vpw), false, 2, null);
                        removeRemindMessages();
                    }
                } else {
                    int i3 = this.currentRecordState;
                    if (i3 != 1 && i3 != 2) {
                        TextView textView = (TextView) findViewById(R.id.fv3);
                        if (this.isLongPress) {
                            i2 = R.string.__res_0x7f118a27;
                        } else {
                            i2 = R.string.__res_0x7f118a23;
                        }
                        textView.setText(UiExtKt.LJIILJJIL(i2));
                        UiExtKt.LJJIFFI(findViewById(R.id.fv3), true);
                        cancelCurrentAnim(this.currentRecordState);
                        playAnim$default(this, (LottieAnimationView) findViewById(R.id.bvf), false, 2, null);
                        C1901760zTn.LIZ((LottieAnimationView) findViewById(R.id.bvf), new ALambdaS878S0100000_47(this, 279));
                        removeRemindMessages();
                    } else {
                        removeRemindMessages();
                        return;
                    }
                }
            } else if (this.currentRecordState != 0) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.bvg);
                if (this.currentRecordState != 3) {
                    z = false;
                }
                playAnim(lottieAnimationView, z);
                ((TextView) findViewById(R.id.content)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a26));
                UiExtKt.LJJIFFI(findViewById(R.id.fv3), false);
                UiExtKt.LJJIFFI(findViewById(R.id.dvj), false);
                this.handler.sendEmptyMessageDelayed(1002, 1000L);
                if (this.currentRecordState == 3) {
                    ((LottieAnimationView) findViewById(R.id.bvg)).addAnimatorUpdateListener(new AUListenerS212S0100000_28(this, 27));
                }
            }
        } else {
            stopAllAnim();
            removeRemindMessages();
        }
        this.currentRecordState = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VoiceInputDialog(Context context, Function1<? super String, Unit> onAsrResult) {
        super(context, R.style.__res_0x7f120b46);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAsrResult, "onAsrResult");
        this.onAsrResult = onAsrResult;
        TransmitHandler transmitHandler = new TransmitHandler(this);
        QmiHandler.setName2(transmitHandler, "VoiceInputDialog_<init>_handler");
        this.handler = transmitHandler;
        this.guessWord = "";
        this.currentRecordState = -1;
    }

    private final void playAnim(LottieAnimationView lottieAnimationView, boolean z) {
        if (this.haveGetLottieFromGecko) {
            UiExtKt.LJJIFFI(lottieAnimationView, true);
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.3f, 1.0f);
                alphaAnimation.setDuration(300L);
                lottieAnimationView.setAnimation(alphaAnimation);
                lottieAnimationView.playAnimation();
                return;
            }
            lottieAnimationView.playAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.interfaces.AsrListener
    public void onSpeechMessage(final int i, byte[] bArr, int i2) {
        Intrinsics.checkNotNull(bArr);
        final String str = new String(bArr, Charsets.UTF_8);
        TimonTransmit.android_view_View_post(findViewById(R.id.content), new Runnable() { // from class: X.1C0f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                if (i3 != 1201) {
                    if (i3 != 1204) {
                        switch (i3) {
                            case 1001:
                                this.onEngineStart();
                                break;
                            case 1002:
                                this.onEngineStop();
                                break;
                            case 1003:
                                this.onEngineError(str);
                                break;
                        }
                        return;
                    }
                    this.onSpeechRecognizeFinish(str);
                    return;
                }
                this.onSpeechRecognizing(str);
            }
        });
    }

    public final void mobLottieLoadTime(long j, long j2, int i, int i2) {
        if (this.hasReport) {
            return;
        }
        this.hasReport = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("total_time", j);
        eventMapBuilderNewBuilder.appendParam("data_time", j2);
        eventMapBuilderNewBuilder.appendParam("has_cache", i);
        eventMapBuilderNewBuilder.appendParam("type", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_cache_file_share_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog", "com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog", "mobLottieLoadTime", "(JJII)V", "0");
    }

    public static /* synthetic */ void playAnim$default(VoiceInputDialog voiceInputDialog, LottieAnimationView lottieAnimationView, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        voiceInputDialog.playAnim(lottieAnimationView, z);
    }
}
