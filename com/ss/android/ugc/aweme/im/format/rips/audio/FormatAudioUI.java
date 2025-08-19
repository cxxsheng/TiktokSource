package com.ss.android.ugc.aweme.im.format.rips.audio;

import X.C1722330uoO;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1746930vS4;
import X.C1E5X;
import X.InterfaceC1728110uxi;
import Y.ATListenerS640S0100000_34;
import android.content.Context;
import android.content.DialogInterface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogicApi;
import com.ss.android.ugc.aweme.im.format.abtest.FixHalfScreenAudioInputUI;
import com.ss.android.ugc.aweme.im.format.abtest.FixOtherTouchableWhenRecording;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioRecordAnimView;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FormatAudioUI extends RipsUI<FormatAudioLogic, C1746930vS4> implements AudioUiApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final String TAG;
    public int actualTextHeight;
    public int asrErrorCode;
    public String asrResult;
    public long asrStartTime;
    public DmtEditText audioBubbleText;
    public final Map<Integer, Integer> audioHeightMap;
    public FormatAudioRecordAnimView audioRecordAnimView;
    public final StringBuilder bubbleTextWithNoSuffix;
    public final Lazy enableASRViewMemoryOpt$delegate;
    public final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public final ReadOnlyProperty inputLogicApi$delegate;
    public boolean isASRFinish;
    public boolean isASRStart;
    public boolean isRecording;
    public String lastInfo;
    public int lastLineCount;
    public ViewTreeObserver.OnGlobalLayoutListener listener;
    public final StringBuilder loadingSuffix;
    public int maxTextHeight;
    public long recordDuration;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public boolean isSlideUpASRState() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1260;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onSpeechEngineStop(int i) {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final InputLogicApi getInputLogicApi() {
        return (InputLogicApi) this.inputLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getEnableASRViewMemoryOpt() {
        return ((Boolean) this.enableASRViewMemoryOpt$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1746930vS4 initialState() {
        return new C1746930vS4();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatAudioUI.class, "inputLogicApi", "getInputLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public boolean isSlideUpReleaseState() {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            IMLog.i(String.valueOf(formatAudioRecordAnimView.d));
            return formatAudioRecordAnimView.d;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void notifyAlready60s() {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            IMLog.i("already 60s");
            if (formatAudioRecordAnimView.a) {
                formatAudioRecordAnimView.c = false;
                formatAudioRecordAnimView.LIZLLL();
                formatAudioRecordAnimView.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        if (this.listener == null) {
            this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0vS2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    FormatAudioUI formatAudioUI = this.a;
                    FormatAudioRecordAnimView formatAudioRecordAnimView = formatAudioUI.audioRecordAnimView;
                    if (formatAudioRecordAnimView != null) {
                        int height = formatAudioUI.getRootView().getHeight();
                        IMLog.i(String.valueOf(height));
                        float f = height;
                        if (formatAudioRecordAnimView.b1 != f) {
                            formatAudioRecordAnimView.b1 = f;
                            FormatAudioRecordAnimView.LIZ(formatAudioRecordAnimView);
                            if (formatAudioRecordAnimView.getVisibility() == 0) {
                                formatAudioRecordAnimView.invalidate();
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getRootView().getViewTreeObserver(), this.a.listener);
                }
            };
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getRootView().getViewTreeObserver(), this.listener);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        ViewTreeObserver viewTreeObserver;
        super.onStop();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getRootView().getViewTreeObserver(), this.listener);
        this.listener = null;
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null && (viewTreeObserver = dmtEditText.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
        }
    }

    public final void resetASRDataState() {
        boolean z = true;
        this.isRecording = true;
        this.asrErrorCode = 0;
        this.isASRFinish = false;
        this.lastLineCount = 1;
        this.lastInfo = "";
        StringBuilder sb = this.loadingSuffix;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.bubbleTextWithNoSuffix;
        sb2.delete(0, sb2.length());
        this.audioHeightMap.clear();
        this.actualTextHeight = 0;
        this.maxTextHeight = 0;
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            if (formatAudioRecordAnimView.getPanelHeight() <= 0.0f) {
                z = false;
            }
            formatAudioRecordAnimView.setHasOpenKeyboard(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void showTooShortError() {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            IMLog.i("too short error");
            if (!formatAudioRecordAnimView.d) {
                C1745020vOz.LJIIIIZZ(formatAudioRecordAnimView.getContext(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b62), 0, 12);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void exitRecord() {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            if (formatAudioRecordAnimView.a) {
                formatAudioRecordAnimView.d = true;
                formatAudioRecordAnimView.LIZLLL();
                formatAudioRecordAnimView.LIZJ();
            }
            Context context = formatAudioRecordAnimView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message(formatAudioRecordAnimView.getContext().getString(R.string.__res_0x7f113b58));
            duxAlertDialogBuilder.title(formatAudioRecordAnimView.getContext().getString(R.string.__res_0x7f113b57));
            duxAlertDialogBuilder.verticalButton();
            String string = formatAudioRecordAnimView.getContext().getString(R.string.__res_0x7f114284);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setCountDownFrom10s(long j) {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            formatAudioRecordAnimView.setCountDownFrom10s(j);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setVisibility(int i) {
        getMyView().setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setVolumeLevel(float f) {
        FormatAudioRecordAnimView formatAudioRecordAnimView = this.audioRecordAnimView;
        if (formatAudioRecordAnimView != null) {
            formatAudioRecordAnimView.setVolumeLevel(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatAudioUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.TAG = "FormatAudioUI";
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputLogicApi$delegate = getInjectionAware().LJI(this, InputLogicApi.class, null);
        this.lastLineCount = 1;
        this.lastInfo = "";
        this.loadingSuffix = new StringBuilder("");
        this.bubbleTextWithNoSuffix = new StringBuilder("");
        this.audioHeightMap = new LinkedHashMap();
        this.enableASRViewMemoryOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(412));
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0vS3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("global layout height: ");
                DmtEditText dmtEditText = this.a.audioBubbleText;
                if (dmtEditText != null) {
                    numValueOf = Integer.valueOf(dmtEditText.getHeight());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog.LIZ(StringBuilderCache.release(sb));
            }
        };
        this.asrResult = "";
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        FormatAudioRecordAnimView formatAudioRecordAnimView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.audioRecordAnimView = (FormatAudioRecordAnimView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.a9o);
        Lazy lazy = FixOtherTouchableWhenRecording.LIZ;
        if (((Boolean) FixOtherTouchableWhenRecording.LIZ.getValue()).booleanValue() && (formatAudioRecordAnimView = this.audioRecordAnimView) != null) {
            formatAudioRecordAnimView.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(formatAudioRecordAnimView, new ATListenerS640S0100000_34(this, 20));
        }
        FormatAudioRecordAnimView formatAudioRecordAnimView2 = this.audioRecordAnimView;
        if (formatAudioRecordAnimView2 != null) {
            formatAudioRecordAnimView2.setListener(new C1E5X() { // from class: X.0uvJ
                @Override // X.C1E5X
                public final Long LIZ() {
                    return this.LIZ.getLogic().getRecordingTime();
                }

                @Override // X.C1E5X
                public final void stopRecord() {
                    long jLongValue;
                    FormatAudioUI formatAudioUI = this.LIZ;
                    Long recordingTime = formatAudioUI.getLogic().getRecordingTime();
                    if (recordingTime != null) {
                        jLongValue = recordingTime.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    formatAudioUI.recordDuration = jLongValue;
                    FormatAudioUI formatAudioUI2 = this.LIZ;
                    formatAudioUI2.isRecording = false;
                    formatAudioUI2.getLogic().stopRecord();
                }

                @Override // X.C1E5X
                public final void LIZIZ(String bpeaCert) {
                    Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
                    this.LIZ.resetASRDataState();
                    EventBusWrapper.post(new C1707680uQl(InterruptSource.StartRecord));
                    this.LIZ.getLogic().starRecord(bpeaCert);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onSpeechRecognize(String info, boolean z, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        if (z) {
            if (!isSlideUpReleaseState()) {
                if (i == 0 && info.length() > 0) {
                    getLogic().sendASRResult(info);
                } else {
                    UIUtils.displayToast((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f1132e3);
                }
            }
            getLogic().stopASR();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onTouch(View view, MotionEvent motionEvent, float f, float f2, float f3, String str) {
        Integer numValueOf;
        FormatAudioRecordAnimView formatAudioRecordAnimView;
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        IMLog.i(StringBuilderCache.release(sb));
        if (motionEvent != null && (formatAudioRecordAnimView = this.audioRecordAnimView) != null) {
            if (motionEvent.getAction() == 0) {
                formatAudioRecordAnimView.setVisibility(0);
            }
            formatAudioRecordAnimView.getPanelHeight();
            if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
                formatAudioRecordAnimView.LIZIZ(view, motionEvent, f, f2 + UIUtils.getStatusBarHeight(formatAudioRecordAnimView.getContext()), f3, getRootView().getHeight());
            } else if (this.sessionInfo.getFromHalfScreen() && ((Boolean) FixHalfScreenAudioInputUI.LIZ.getValue()).booleanValue()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.df5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = getRootView();
                }
                formatAudioRecordAnimView.LIZIZ(view, motionEvent, f, f2 - (getRootView().getHeight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight()), f3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            } else {
                formatAudioRecordAnimView.LIZIZ(view, motionEvent, f, f2, f3, getRootView().getHeight());
            }
            InputLogicApi inputLogicApi = getInputLogicApi();
            if (inputLogicApi != null) {
                inputLogicApi.onChannelClick(5);
            }
        }
    }
}
