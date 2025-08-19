package com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui;

import X.C1319504zG;
import X.C1707880uR5;
import X.C1722330uoO;
import X.C1728220uxt;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1746930vS4;
import X.C1832830xgc;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1918770zvE;
import X.C1E4Q;
import X.C1E5D;
import X.C20548215Lx;
import X.InterfaceC1216840hf5;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS653S0100000_49;
import Y.AUListenerS0S0116003_49;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.IMASRSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.AudioBubbleView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class AudioUI extends RipsUI<AudioLogic, C1746930vS4> implements AudioUiApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final InterfaceC1715960ue7 actionParam;
    public int actualTextHeight;
    public int asrErrorCode;
    public long asrStartTime;
    public final Lazy audioBubbleCircleMargin$delegate;
    public final Lazy audioBubbleCircleMarginKeyboardShow$delegate;
    public final Lazy audioBubbleHorizontalMargin$delegate;
    public ViewGroup audioBubbleRoot;
    public DmtEditText audioBubbleText;
    public AudioBubbleView audioBubbleView;
    public final Map<Integer, Integer> audioHeightMap;
    public final Lazy audioLayoutKeyboardMargin$delegate;
    public AudioRecordAnimView audioRecordAnimView;
    public FrameLayout audioRoot;
    public final Lazy bubbleBGColor$delegate;
    public final Lazy bubbleTextWatcher$delegate;
    public final StringBuilder bubbleTextWithNoSuffix;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public final Context context;
    public final Lazy enableASRViewMemoryOpt$delegate;
    public final Lazy enableContinuousRecordFix$delegate;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public boolean hasStartPanelHideAnim;
    public boolean hasStartPanelOpenAnim;
    public final Lazy initMaxTextHeight$delegate;
    public int initTextHeight;
    public final ReadOnlyProperty inputLogicApi$delegate;
    public boolean isASRFinish;
    public boolean isASRStart;
    public boolean isRecording;
    public final Lazy keyboardStateHelper$delegate;
    public DuxImageView languageIV;
    public String lastInfo;
    public int lastLineCount;
    public ViewTreeObserver.OnGlobalLayoutListener listener;
    public final StringBuilder loadingSuffix;
    public int maxTextHeight;
    public boolean pageDestroyed;
    public final ReadOnlyProperty panelApi$delegate;
    public long recordDuration;
    public final SessionInfo sessionInfo;
    public final Lazy uiContext$delegate;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 m855getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cae;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        m855getActionParam();
        return null;
    }

    private final int getAudioBubbleCircleMargin() {
        return ((Number) this.audioBubbleCircleMargin$delegate.getValue()).intValue();
    }

    private final int getAudioBubbleCircleMarginKeyboardShow() {
        return ((Number) this.audioBubbleCircleMarginKeyboardShow$delegate.getValue()).intValue();
    }

    private final int getAudioLayoutKeyboardMargin() {
        return ((Number) this.audioLayoutKeyboardMargin$delegate.getValue()).intValue();
    }

    private final int getBubbleBGColor() {
        return ((Number) this.bubbleBGColor$delegate.getValue()).intValue();
    }

    private final C1E4Q getBubbleTextWatcher() {
        return (C1E4Q) this.bubbleTextWatcher$delegate.getValue();
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final int getInitMaxTextHeight() {
        return ((Number) this.initMaxTextHeight$delegate.getValue()).intValue();
    }

    private final InputLogicApi getInputLogicApi() {
        return (InputLogicApi) this.inputLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final int getAudioBubbleHorizontalMargin() {
        return ((Number) this.audioBubbleHorizontalMargin$delegate.getValue()).intValue();
    }

    public final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final boolean getEnableASRViewMemoryOpt() {
        return ((Boolean) this.enableASRViewMemoryOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableContinuousRecordFix() {
        return ((Boolean) this.enableContinuousRecordFix$delegate.getValue()).booleanValue();
    }

    public final C1832830xgc getKeyboardStateHelper() {
        return (C1832830xgc) this.keyboardStateHelper$delegate.getValue();
    }

    public final Context getUiContext() {
        return (Context) this.uiContext$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1746930vS4 initialState() {
        return new C1746930vS4();
    }

    private final void removeListeners2() {
        ViewTreeObserver viewTreeObserver;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getRootView().getViewTreeObserver(), this.listener);
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null && (viewTreeObserver = dmtEditText.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public boolean isSlideUpASRState() {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            IMLog.i(String.valueOf(audioRecordAnimView.g));
            return audioRecordAnimView.g;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public boolean isSlideUpReleaseState() {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            IMLog.i(String.valueOf(audioRecordAnimView.f));
            return audioRecordAnimView.f;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        removeListeners2();
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null) {
            dmtEditText.removeTextChangedListener(getBubbleTextWatcher());
        }
        getKeyboardStateHelper().LIZIZ();
        this.listener = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void notifyAlready60s() {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            IMLog.i("already 60s");
            if (audioRecordAnimView.b) {
                if (!audioRecordAnimView.d) {
                    audioRecordAnimView.f = false;
                }
                audioRecordAnimView.d = false;
                audioRecordAnimView.LJIILIIL();
                if (audioRecordAnimView.e) {
                    audioRecordAnimView.LJII();
                    audioRecordAnimView.LJI();
                } else {
                    audioRecordAnimView.LJIIIIZZ();
                }
            }
        }
    }

    public final void updateTextMaxHeight() {
        Integer numValueOf;
        ViewGroup viewGroup = this.audioBubbleRoot;
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(IMExtKt.getBottomMargin(viewGroup));
        } else {
            numValueOf = null;
        }
        this.maxTextHeight = getTextMaxHeight(numValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update text maxHeight, ");
        sb.append(this.maxTextHeight);
        IMLog.i(StringBuilderCache.release(sb));
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null) {
            dmtEditText.setMaxHeight(this.maxTextHeight);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AudioUI.class, "inputLogicApi", "getInputLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AudioUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AudioUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void exitRecord() {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            if (audioRecordAnimView.b) {
                audioRecordAnimView.f = true;
                audioRecordAnimView.LJIILIIL();
                audioRecordAnimView.LJIIIIZZ();
            }
            Context context = audioRecordAnimView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message(audioRecordAnimView.getContext().getString(R.string.__res_0x7f113b58));
            duxAlertDialogBuilder.title(audioRecordAnimView.getContext().getString(R.string.__res_0x7f113b57));
            duxAlertDialogBuilder.verticalButton();
            String string = audioRecordAnimView.getContext().getString(R.string.__res_0x7f114284);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }

    public final void resetToASRLoadingState() {
        FrameLayout.LayoutParams layoutParams;
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null) {
            dmtEditText.setText(Editable.Factory.getInstance().newEditable(""));
        }
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.LJIIJ();
        }
        DmtEditText dmtEditText2 = this.audioBubbleText;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (dmtEditText2 != null) {
            ViewGroup.LayoutParams layoutParams3 = dmtEditText2.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null && layoutParams.gravity == 17) {
                DmtEditText dmtEditText3 = this.audioBubbleText;
                if (dmtEditText3 != null && (layoutParams2 = dmtEditText3.getLayoutParams()) != null) {
                    layoutParams2.width = -1;
                }
                DmtEditText dmtEditText4 = this.audioBubbleText;
                if (dmtEditText4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditText4, layoutParams2);
                }
                DmtEditText dmtEditText5 = this.audioBubbleText;
                if (dmtEditText5 != null) {
                    ViewExtensionKt.LIZLLL(dmtEditText5, 16);
                }
            }
        }
        AudioBubbleView audioBubbleView = this.audioBubbleView;
        if (audioBubbleView != null) {
            audioBubbleView.g = getBubbleBGColor();
            audioBubbleView.invalidate();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void showTooShortError() {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            IMLog.i("too short error");
            if (!audioRecordAnimView.f) {
                C1745020vOz.LJIIIIZZ(audioRecordAnimView.getContext(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b62), 0, 12);
                audioRecordAnimView.D4 = true;
                ValueAnimator valueAnimator = audioRecordAnimView.A4;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = audioRecordAnimView.B4;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ((ArrayList) audioRecordAnimView.o4).clear();
                audioRecordAnimView.setCurRunningAnim(0);
                audioRecordAnimView.LJIIIIZZ();
            }
        }
    }

    private final void addListener2() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (this.listener == null) {
            this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1E4t
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() throws Resources.NotFoundException {
                    AudioUI audioUI = this.a;
                    AudioRecordAnimView audioRecordAnimView = audioUI.audioRecordAnimView;
                    if (audioRecordAnimView != null) {
                        int height = audioUI.getRootView().getHeight();
                        IMLog.i(String.valueOf(height));
                        float f = height;
                        int iLJIJI = 0;
                        if (audioRecordAnimView.x2 != f) {
                            audioRecordAnimView.x2 = f;
                            Context context = audioRecordAnimView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
                            if (chatScreenSizeLogic != null) {
                                iLJIJI = chatScreenSizeLogic.LJIJI();
                            }
                            audioRecordAnimView.LIZJ(iLJIJI, true);
                            if (audioRecordAnimView.getVisibility() == 0) {
                                audioRecordAnimView.invalidate();
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getRootView().getViewTreeObserver(), this.a.listener);
                }
            };
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getRootView().getViewTreeObserver(), this.listener);
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null && (viewTreeObserver2 = dmtEditText.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.globalLayoutListener);
        }
        final View rootView = getRootView();
        if (!ViewCompat.isAttachedToWindow(rootView)) {
            if (this.listener != null) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "remove global layout listener for rootView", null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getRootView().getViewTreeObserver(), this.listener);
                this.listener = null;
            }
            getKeyboardStateHelper().LIZIZ();
        } else {
            rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1E4z
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    rootView.removeOnAttachStateChangeListener(this);
                    if (this.listener != null) {
                        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "remove global layout listener for rootView", null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.getRootView().getViewTreeObserver(), this.listener);
                        this.listener = null;
                    }
                    this.getKeyboardStateHelper().LIZIZ();
                }
            });
        }
        final DmtEditText dmtEditText2 = this.audioBubbleText;
        if (dmtEditText2 != null) {
            if (!ViewCompat.isAttachedToWindow(dmtEditText2)) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "remove global layout listener for audioBubbleText", null);
                DmtEditText dmtEditText3 = this.audioBubbleText;
                if (dmtEditText3 != null && (viewTreeObserver = dmtEditText3.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
                }
            } else {
                dmtEditText2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1E50
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                        ViewTreeObserver viewTreeObserver3;
                        dmtEditText2.removeOnAttachStateChangeListener(this);
                        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "remove global layout listener for audioBubbleText", null);
                        DmtEditText dmtEditText4 = this.audioBubbleText;
                        if (dmtEditText4 != null && (viewTreeObserver3 = dmtEditText4.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver3, this.globalLayoutListener);
                        }
                    }
                });
            }
        }
        if (this.sessionInfo.isInPadMode()) {
            ((LiveData) getChatScreenSizeLogic().e.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319504zG(new ALambdaS933S0100000_49(this, 162)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeBubbleViewHeight() {
        /*
            r4 = this;
            com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r4.audioBubbleText
            if (r0 == 0) goto L6d
            int r3 = r0.getHeight()
            if (r3 <= 0) goto L6e
            com.ss.android.ugc.aweme.im.widget.AudioBubbleView r0 = r4.audioBubbleView
            if (r0 == 0) goto L6b
            int r0 = r0.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L1e
            int r0 = r2.intValue()
            if (r0 == r3) goto L38
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "change bubble view, "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            com.ss.android.ugc.aweme.im.widget.AudioBubbleView r0 = r4.audioBubbleView
            if (r0 == 0) goto L38
            com.bytedance.im.sugar.input.IMViewExtKt.LIZIZ(r0, r3)
        L38:
            com.ss.android.ugc.aweme.im.widget.AudioBubbleView r0 = r4.audioBubbleView
            if (r0 == 0) goto L3f
            X.C1707880uR5.LJFF(r0)
        L3f:
            int r0 = r4.initTextHeight
            if (r0 != 0) goto L45
            r4.initTextHeight = r3
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeHeight: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", bubbleViewHeight: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", initTextHeight: "
            r1.append(r0)
            int r0 = r4.initTextHeight
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            return
        L6b:
            r2 = 0
            goto L1e
        L6d:
            r3 = -1
        L6e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not satisfy, changeHeight: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI.changeBubbleViewHeight():void");
    }

    public final void closeAudioRoot() {
        ViewGroup viewGroup;
        float circleASRConfirmRy;
        float f;
        int bottomMargin;
        int maxHeight;
        int height;
        boolean z;
        IMLog.i("onClosed");
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            float panelHeight = audioRecordAnimView.getPanelHeight();
            if (panelHeight > 0.0f && !this.hasStartPanelHideAnim && (viewGroup = this.audioBubbleRoot) != null && ViewExtensionsKt.isVisibile(viewGroup)) {
                this.hasStartPanelHideAnim = true;
                AudioRecordAnimView audioRecordAnimView2 = this.audioRecordAnimView;
                if (audioRecordAnimView2 != null) {
                    circleASRConfirmRy = audioRecordAnimView2.getCircleASRConfirmRy();
                } else {
                    circleASRConfirmRy = 0.0f;
                }
                AudioRecordAnimView audioRecordAnimView3 = this.audioRecordAnimView;
                if (audioRecordAnimView3 != null) {
                    f = ((audioRecordAnimView3.x2 - audioRecordAnimView3.o3) - 0.0f) - AudioRecordAnimView.W4;
                } else {
                    f = 0.0f;
                }
                ViewGroup viewGroup2 = this.audioBubbleRoot;
                if (viewGroup2 != null) {
                    bottomMargin = IMExtKt.getBottomMargin(viewGroup2);
                } else {
                    bottomMargin = 0;
                }
                int audioBubbleRootBottomMargin = getAudioBubbleRootBottomMargin(f, 0.0f);
                DmtEditText dmtEditText = this.audioBubbleText;
                if (dmtEditText != null) {
                    maxHeight = dmtEditText.getMaxHeight();
                } else {
                    maxHeight = 0;
                }
                final int textMaxHeight = getTextMaxHeight(Integer.valueOf(audioBubbleRootBottomMargin));
                DmtEditText dmtEditText2 = this.audioBubbleText;
                if (dmtEditText2 != null) {
                    height = dmtEditText2.getHeight();
                } else {
                    height = 0;
                }
                int iMin = Math.min(textMaxHeight, this.actualTextHeight);
                if (iMin > height) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actualTextHeight ");
                sb.append(this.actualTextHeight);
                sb.append(" currentMaxTextHeight ");
                sb.append(maxHeight);
                sb.append(" endMaxTextHeight ");
                sb.append(textMaxHeight);
                sb.append(" currentTextHeight ");
                sb.append(height);
                sb.append(" endTextHeight ");
                sb.append(iMin);
                sb.append(" change panel height: ");
                sb.append(panelHeight);
                sb.append(", margin: ");
                sb.append(bottomMargin);
                IMLog.i(StringBuilderCache.release(sb));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(100L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0116003_49(this, panelHeight, circleASRConfirmRy, f, bottomMargin, audioBubbleRootBottomMargin, z, maxHeight, textMaxHeight, height, iMin, 0));
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E4x
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        DmtEditText dmtEditText3 = this.a.audioBubbleText;
                        if (dmtEditText3 != null) {
                            dmtEditText3.clearFocus();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update text maxHeight, ");
                        sb2.append(textMaxHeight);
                        IMLog.i(StringBuilderCache.release(sb2));
                        AudioUI audioUI = this.a;
                        int i = textMaxHeight;
                        audioUI.maxTextHeight = i;
                        DmtEditText dmtEditText4 = audioUI.audioBubbleText;
                        if (dmtEditText4 != null) {
                            dmtEditText4.setMaxHeight(i);
                        }
                        final AudioUI audioUI2 = this.a;
                        audioUI2.hasStartPanelHideAnim = false;
                        AudioRecordAnimView audioRecordAnimView4 = audioUI2.audioRecordAnimView;
                        if (audioRecordAnimView4 != null) {
                            TimonTransmit.android_view_View_post(audioRecordAnimView4, new Runnable() { // from class: X.1E4u
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws Resources.NotFoundException {
                                    int iLJIJI;
                                    ChatScreenSizeLogic chatScreenSizeLogic = audioUI2.getChatScreenSizeLogic();
                                    if (chatScreenSizeLogic != null) {
                                        iLJIJI = chatScreenSizeLogic.LJIJI();
                                    } else {
                                        iLJIJI = 0;
                                    }
                                    AudioRecordAnimView audioRecordAnimView5 = audioUI2.audioRecordAnimView;
                                    if (audioRecordAnimView5 != null) {
                                        audioRecordAnimView5.LIZJ(iLJIJI, false);
                                    }
                                }
                            });
                        }
                    }
                });
                valueAnimatorOfFloat.start();
            }
        }
    }

    public final void onTextChanged() {
        int height;
        int lineHeight;
        int lineCount;
        int i;
        int iIntValue;
        updateTextMaxHeight();
        AudioBubbleView audioBubbleView = this.audioBubbleView;
        boolean z = false;
        if (audioBubbleView != null) {
            height = audioBubbleView.getHeight();
        } else {
            height = 0;
        }
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null) {
            lineHeight = dmtEditText.getLineHeight();
        } else {
            lineHeight = 0;
        }
        DmtEditText dmtEditText2 = this.audioBubbleText;
        if (dmtEditText2 != null) {
            lineCount = dmtEditText2.getLineCount();
        } else {
            lineCount = 0;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1, lineCount);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lineHeight: ");
        sb.append(lineHeight);
        sb.append(", bubbleViewHeight: ");
        sb.append(height);
        sb.append(", lineCount: ");
        sb.append(iCoerceAtLeast);
        sb.append(", lastLineCount: ");
        sb.append(this.lastLineCount);
        sb.append(", maxTextHeight: ");
        sb.append(this.maxTextHeight);
        IMLog.i(StringBuilderCache.release(sb));
        int i2 = ((iCoerceAtLeast - this.lastLineCount) * lineHeight) + height;
        while (i2 > this.maxTextHeight) {
            i2 -= lineHeight;
            z = true;
        }
        if (z) {
            this.maxTextHeight = i2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update text maxHeight, ");
            sb2.append(this.maxTextHeight);
            IMLog.i(StringBuilderCache.release(sb2));
            DmtEditText dmtEditText3 = this.audioBubbleText;
            if (dmtEditText3 != null) {
                dmtEditText3.setMaxHeight(this.maxTextHeight);
            }
        }
        if (this.actualTextHeight == 0) {
            this.actualTextHeight = height;
        }
        int i3 = this.lastLineCount;
        if (iCoerceAtLeast > i3) {
            i = this.actualTextHeight + ((iCoerceAtLeast - i3) * lineHeight);
        } else if (iCoerceAtLeast < i3) {
            i = this.actualTextHeight - ((i3 - iCoerceAtLeast) * lineHeight);
        } else {
            i = this.actualTextHeight;
        }
        this.actualTextHeight = i;
        if (height > 0 && lineHeight > 0 && iCoerceAtLeast > i3 && i2 != height) {
            Integer num = this.audioHeightMap.get(Integer.valueOf(iCoerceAtLeast));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = UserPublishActiveness.INVALID_VALUE;
            }
            if (i2 <= iIntValue) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("update bubble height, ");
                sb3.append(i2);
                IMLog.i(StringBuilderCache.release(sb3));
                AudioBubbleView audioBubbleView2 = this.audioBubbleView;
                if (audioBubbleView2 != null) {
                    IMViewExtKt.LIZIZ(audioBubbleView2, i2);
                }
                this.audioHeightMap.put(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(i2));
            }
        }
        this.lastLineCount = iCoerceAtLeast;
    }

    public final void resetASRDataState() {
        ViewGroup.LayoutParams layoutParams;
        float circleASRRx;
        boolean z = true;
        this.isRecording = true;
        this.asrErrorCode = 0;
        this.isASRFinish = false;
        FrameLayout frameLayout = this.audioRoot;
        if (frameLayout != null) {
            C1707880uR5.LJFF(frameLayout);
        }
        ViewGroup viewGroup = this.audioBubbleRoot;
        if (viewGroup != null) {
            C1707880uR5.LIZLLL(viewGroup);
        }
        AudioBubbleView audioBubbleView = this.audioBubbleView;
        if (audioBubbleView != null) {
            C1707880uR5.LIZLLL(audioBubbleView);
        }
        AudioBubbleView audioBubbleView2 = this.audioBubbleView;
        if (audioBubbleView2 != null) {
            audioBubbleView2.g = getBubbleBGColor();
            audioBubbleView2.invalidate();
        }
        DuxImageView duxImageView = this.languageIV;
        if (duxImageView != null) {
            C1707880uR5.LIZLLL(duxImageView);
        }
        this.lastLineCount = 1;
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null) {
            layoutParams = dmtEditText.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
        } else {
            layoutParams = null;
        }
        DmtEditText dmtEditText2 = this.audioBubbleText;
        if (dmtEditText2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditText2, layoutParams);
        }
        this.lastInfo = "";
        AudioBubbleView audioBubbleView3 = this.audioBubbleView;
        if (audioBubbleView3 != null) {
            AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
            if (audioRecordAnimView != null) {
                circleASRRx = audioRecordAnimView.getCircleASRRx();
            } else {
                circleASRRx = 0.0f;
            }
            audioBubbleView3.f = circleASRRx - getAudioBubbleHorizontalMargin();
        }
        ViewGroup viewGroup2 = this.audioBubbleRoot;
        if (viewGroup2 != null) {
            IMViewExtKt.setBottomMargin(viewGroup2, getAudioBubbleRootBottomMargin(false));
        }
        StringBuilder sb = this.loadingSuffix;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.bubbleTextWithNoSuffix;
        sb2.delete(0, sb2.length());
        this.audioHeightMap.clear();
        this.actualTextHeight = 0;
        this.maxTextHeight = 0;
        AudioRecordAnimView audioRecordAnimView2 = this.audioRecordAnimView;
        if (audioRecordAnimView2 != null) {
            if (audioRecordAnimView2.getPanelHeight() <= 0.0f) {
                z = false;
            }
            audioRecordAnimView2.setHasOpenKeyboard(z);
        }
    }

    public final void updateLoadingSuffix() {
        int length;
        Editable editableDelete;
        Editable text;
        Editable text2;
        if (this.isASRStart && !this.isASRFinish) {
            DmtEditText dmtEditText = this.audioBubbleText;
            int length2 = 0;
            if (dmtEditText != null && !dmtEditText.isShown()) {
                IMLog.i("audioBubbleText not shown");
                return;
            }
            int length3 = this.loadingSuffix.length();
            DmtEditText dmtEditText2 = this.audioBubbleText;
            if (dmtEditText2 != null && (text2 = dmtEditText2.getText()) != null) {
                length = text2.length();
            } else {
                length = 0;
            }
            if (length >= length3) {
                StringBuilder sb = this.bubbleTextWithNoSuffix;
                sb.delete(0, sb.length());
                StringBuilder sb2 = this.bubbleTextWithNoSuffix;
                DmtEditText dmtEditText3 = this.audioBubbleText;
                if (dmtEditText3 != null && (text = dmtEditText3.getText()) != null) {
                    editableDelete = text.delete(length - length3, length);
                } else {
                    editableDelete = null;
                }
                sb2.append((CharSequence) editableDelete);
            }
            if (length3 < 3) {
                this.loadingSuffix.append(".");
            } else {
                this.loadingSuffix.delete(1, length3);
            }
            DmtEditText dmtEditText4 = this.audioBubbleText;
            if (dmtEditText4 != null) {
                Editable.Factory factory = Editable.Factory.getInstance();
                StringBuilder sb3 = this.bubbleTextWithNoSuffix;
                sb3.append((CharSequence) this.loadingSuffix);
                dmtEditText4.setText(factory.newEditable(sb3));
            }
            DmtEditText dmtEditText5 = this.audioBubbleText;
            if (dmtEditText5 != null) {
                Editable text3 = dmtEditText5.getText();
                if (text3 != null) {
                    length2 = text3.length();
                }
                dmtEditText5.setSelection(length2);
            }
            ThreadUtils.LIZJ((long) (IMASRSetting.LIZ().LJFF() * 1000), new Runnable() { // from class: X.1E52
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.updateLoadingSuffix();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setCountDownFrom10s(long j) throws Resources.NotFoundException {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setCountDownFrom10s(j);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setVisibility(int i) {
        getMyView().setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void setVolumeLevel(float f) {
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setVolumeLevel(f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    public final int getAudioBubbleRootBottomMargin(boolean z) {
        float circleRy;
        int audioBubbleCircleMargin;
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            float usableScreenHeight = audioRecordAnimView.getUsableScreenHeight();
            if (z) {
                circleRy = audioRecordAnimView.getCircleASRConfirmRy();
            } else {
                circleRy = audioRecordAnimView.getCircleRy();
            }
            float circleRadiusRed = (usableScreenHeight - circleRy) + audioRecordAnimView.getCircleRadiusRed();
            if (z && audioRecordAnimView.getPanelHeight() > 0.0f) {
                audioBubbleCircleMargin = getAudioBubbleCircleMarginKeyboardShow();
            } else {
                audioBubbleCircleMargin = getAudioBubbleCircleMargin();
            }
            return (int) (circleRadiusRed + audioBubbleCircleMargin);
        }
        return 0;
    }

    public final void mobStartRecordFrom(String str) {
        String str2;
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("conversation_id", this.sessionInfo.getConversationId());
        String singleChatFromUserId = this.sessionInfo.getSingleChatFromUserId();
        if (singleChatFromUserId != null) {
            map.put("user_id", singleChatFromUserId);
        }
        if (this.sessionInfo.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        map.put("chat_type", str2);
        C1866710yZG.LJFF("chat_audio_bar_record", map);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.a9m);
        this.audioRecordAnimView = audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setListener(new C1E5D() { // from class: X.1E4y
                @Override // X.C1E5D
                public final Long LIZ() {
                    return this.LIZ.getLogic().getRecordingTime();
                }

                @Override // X.C1E5D
                public final void LIZIZ() {
                    LJII();
                    this.LIZ.getLogic().resetRecord();
                }

                @Override // X.C1E5D
                public final void LJI() throws Resources.NotFoundException {
                    AudioUI audioUI = this.LIZ;
                    int i = audioUI.asrErrorCode;
                    if (i != 0) {
                        audioUI.onSpeechRecognize(audioUI.lastInfo, true, i);
                    }
                }

                @Override // X.C1E5D
                public final boolean LIZJ() {
                    boolean zSendVoice = this.LIZ.getLogic().sendVoice();
                    if (zSendVoice) {
                        LJII();
                    }
                    return zSendVoice;
                }

                @Override // X.C1E5D
                public final void LIZLLL() {
                    AudioUI audioUI = this.LIZ;
                    audioUI.isASRStart = false;
                    ViewGroup viewGroup = audioUI.audioBubbleRoot;
                    if (viewGroup != null) {
                        C1707880uR5.LJ(viewGroup);
                    }
                    this.LIZ.getLogic().stopASR();
                }

                @Override // X.C1E5D
                public final String LJIIIZ() {
                    Editable text;
                    if (this.LIZ.lastInfo.length() == 0) {
                        return "";
                    }
                    DmtEditText dmtEditText = this.LIZ.audioBubbleText;
                    if (dmtEditText != null) {
                        text = dmtEditText.getText();
                    } else {
                        text = null;
                    }
                    return String.valueOf(text);
                }

                @Override // X.C1E5D
                public final void LJFF() {
                    float circleASRSendRx;
                    AudioUI audioUI = this.LIZ;
                    AudioBubbleView audioBubbleView = audioUI.audioBubbleView;
                    if (audioBubbleView != null) {
                        AudioRecordAnimView audioRecordAnimView2 = audioUI.audioRecordAnimView;
                        if (audioRecordAnimView2 != null) {
                            circleASRSendRx = audioRecordAnimView2.getCircleASRSendRx();
                        } else {
                            circleASRSendRx = 0.0f;
                        }
                        audioBubbleView.f = circleASRSendRx - this.LIZ.getAudioBubbleHorizontalMargin();
                        audioBubbleView.invalidate();
                    }
                    AudioUI audioUI2 = this.LIZ;
                    ViewGroup viewGroup = audioUI2.audioBubbleRoot;
                    if (viewGroup != null) {
                        IMViewExtKt.setBottomMargin(viewGroup, audioUI2.getAudioBubbleRootBottomMargin(true));
                    }
                    this.LIZ.updateTextMaxHeight();
                }

                @Override // X.C1E5D
                public final boolean LJIIJ() {
                    Editable text;
                    String string;
                    DmtEditText dmtEditText = this.LIZ.audioBubbleText;
                    if (dmtEditText != null && (text = dmtEditText.getText()) != null && (string = text.toString()) != null) {
                        boolean zSendASRResult = this.LIZ.getLogic().sendASRResult(string);
                        if (zSendASRResult) {
                            LJII();
                        }
                        return zSendASRResult;
                    }
                    return false;
                }

                @Override // X.C1E5D
                public final void stopRecord() {
                    long jLongValue;
                    AudioUI audioUI = this.LIZ;
                    Long recordingTime = audioUI.getLogic().getRecordingTime();
                    if (recordingTime != null) {
                        jLongValue = recordingTime.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    audioUI.recordDuration = jLongValue;
                    AudioUI audioUI2 = this.LIZ;
                    audioUI2.isRecording = false;
                    audioUI2.getLogic().stopRecord();
                }

                @Override // X.C1E5D
                public final void LJ() {
                    this.LIZ.asrStartTime = SystemClock.uptimeMillis();
                    AudioUI audioUI = this.LIZ;
                    audioUI.isASRStart = true;
                    DmtEditText dmtEditText = audioUI.audioBubbleText;
                    if (dmtEditText != null) {
                        dmtEditText.setEnabled(false);
                    }
                    FrameLayout frameLayout = this.LIZ.audioRoot;
                    if (frameLayout != null) {
                        C1707880uR5.LJFF(frameLayout);
                    }
                    ViewGroup viewGroup = this.LIZ.audioBubbleRoot;
                    if (viewGroup != null) {
                        C1707880uR5.LJFF(viewGroup);
                    }
                    this.LIZ.getLogic().startASR();
                    final AudioUI audioUI2 = this.LIZ;
                    DmtEditText dmtEditText2 = audioUI2.audioBubbleText;
                    if (dmtEditText2 != null) {
                        TimonTransmit.android_view_View_post(dmtEditText2, new Runnable() { // from class: X.1E48
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                audioUI2.changeBubbleViewHeight();
                            }
                        });
                    }
                    this.LIZ.updateLoadingSuffix();
                }

                @Override // X.C1E5D
                public final void LJII() {
                    ViewGroup.LayoutParams layoutParams;
                    AudioRecordAnimView audioRecordAnimView2;
                    FrameLayout frameLayout;
                    AudioUI audioUI = this.LIZ;
                    audioUI.isASRStart = false;
                    audioUI.getLogic().stopASR();
                    if (this.LIZ.getEnableContinuousRecordFix()) {
                        AudioUI audioUI2 = this.LIZ;
                        if (!audioUI2.isRecording && (frameLayout = audioUI2.audioRoot) != null) {
                            C1707880uR5.LJ(frameLayout);
                        }
                    } else {
                        FrameLayout frameLayout2 = this.LIZ.audioRoot;
                        if (frameLayout2 != null) {
                            C1707880uR5.LJ(frameLayout2);
                        }
                    }
                    DmtEditText dmtEditText = this.LIZ.audioBubbleText;
                    if (dmtEditText != null) {
                        dmtEditText.setText(Editable.Factory.getInstance().newEditable(""));
                    }
                    DmtEditText dmtEditText2 = this.LIZ.audioBubbleText;
                    if (dmtEditText2 != null) {
                        layoutParams = dmtEditText2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = -1;
                        }
                    } else {
                        layoutParams = null;
                    }
                    DmtEditText dmtEditText3 = this.LIZ.audioBubbleText;
                    if (dmtEditText3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditText3, layoutParams);
                    }
                    DmtEditText dmtEditText4 = this.LIZ.audioBubbleText;
                    if (dmtEditText4 != null) {
                        ViewExtensionKt.LIZLLL(dmtEditText4, 16);
                    }
                    final AudioUI audioUI3 = this.LIZ;
                    DmtEditText dmtEditText5 = audioUI3.audioBubbleText;
                    if (dmtEditText5 != null) {
                        TimonTransmit.android_view_View_post(dmtEditText5, new Runnable() { // from class: X.1E51
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                FrameLayout frameLayout3;
                                if (audioUI3.getEnableContinuousRecordFix()) {
                                    AudioUI audioUI4 = audioUI3;
                                    if (!audioUI4.isRecording && (frameLayout3 = audioUI4.audioRoot) != null) {
                                        C1707880uR5.LIZLLL(frameLayout3);
                                    }
                                } else {
                                    FrameLayout frameLayout4 = audioUI3.audioRoot;
                                    if (frameLayout4 != null) {
                                        C1707880uR5.LIZLLL(frameLayout4);
                                    }
                                }
                                ViewGroup viewGroup = audioUI3.audioBubbleRoot;
                                if (viewGroup != null) {
                                    C1707880uR5.LIZLLL(viewGroup);
                                }
                            }
                        });
                    }
                    if (this.LIZ.getEnableASRViewMemoryOpt() && (audioRecordAnimView2 = this.LIZ.audioRecordAnimView) != null) {
                        audioRecordAnimView2.LJIIIZ();
                    }
                }

                @Override // X.C1E5D
                public final void LJIIIIZZ(int i) {
                    AudioBubbleView audioBubbleView = this.LIZ.audioBubbleView;
                    if (audioBubbleView != null) {
                        audioBubbleView.g = i;
                        audioBubbleView.invalidate();
                    }
                }

                @Override // X.C1E5D
                public final void LJIIJJI(String bpeaCert, String str) {
                    Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
                    this.LIZ.resetASRDataState();
                    this.LIZ.getLogic().starRecord(bpeaCert);
                    this.LIZ.mobStartRecordFrom(str);
                }
            });
        }
        initAudioASR(myView);
        addListener2();
    }

    private final int getTextMaxHeight(Integer num) {
        int lineHeight;
        int iIntValue;
        int arrowPadding;
        int height;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(getRootView(), iArr);
        DmtEditText dmtEditText = this.audioBubbleText;
        int bottomMargin = 0;
        if (dmtEditText != null) {
            lineHeight = dmtEditText.getLineHeight();
        } else {
            lineHeight = 0;
        }
        int initMaxTextHeight = getInitMaxTextHeight();
        int height2 = getRootView().getHeight() + iArr[1];
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = height2 - iIntValue;
        AudioBubbleView audioBubbleView = this.audioBubbleView;
        if (audioBubbleView != null) {
            arrowPadding = audioBubbleView.getArrowPadding();
        } else {
            arrowPadding = 0;
        }
        int i2 = i - (arrowPadding * 2);
        DuxImageView duxImageView = this.languageIV;
        if (duxImageView != null) {
            height = duxImageView.getHeight();
        } else {
            height = 0;
        }
        int i3 = i2 - height;
        DuxImageView duxImageView2 = this.languageIV;
        if (duxImageView2 != null) {
            bottomMargin = IMExtKt.getBottomMargin(duxImageView2);
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(initMaxTextHeight, i3 - bottomMargin);
        return iCoerceAtMost - ((iCoerceAtMost - this.initTextHeight) % lineHeight);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onSpeechEngineStop(int i) {
        long jUptimeMillis;
        int i2;
        if (this.asrStartTime == 0) {
            jUptimeMillis = -1;
        } else {
            jUptimeMillis = SystemClock.uptimeMillis() - this.asrStartTime;
        }
        if (i != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long j = this.recordDuration;
        if (j > 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i2, "status");
            c1849320y7D.LJIL(i, "error_code");
            c1849320y7D.LJIJJLI(j, "record_duration");
            if (jUptimeMillis > 0) {
                c1849320y7D.LJIJJLI(jUptimeMillis, "trans_duration");
                c1849320y7D.LJIJJLI((long) (((jUptimeMillis * 1.0d) / j) * 1000), "trans_duration_per_second");
            }
            C1866710yZG.LJFF("im_audio_trans_tech", c1849320y7D.builder());
        }
    }

    private final void initAudioASR(View view) {
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(audioRecordAnimView, new ATListenerS653S0100000_49(this, 10));
        }
        this.audioRoot = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.audioBubbleRoot = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a7y);
        this.audioBubbleView = (AudioBubbleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a70);
        DmtEditText dmtEditText = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a7z);
        this.audioBubbleText = dmtEditText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(getBubbleTextWatcher());
        }
        ViewGroup viewGroup = this.audioBubbleRoot;
        if (viewGroup != null) {
            IMViewExtKt.LIZJ(viewGroup, getAudioBubbleHorizontalMargin());
            IMViewExtKt.LJIIIIZZ(viewGroup, getAudioBubbleHorizontalMargin());
        }
        Context context = (Context) getInjectionAware().get(Context.class, null);
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        C1832830xgc keyboardStateHelper = getKeyboardStateHelper();
        keyboardStateHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        keyboardStateHelper.LIZ = context;
        keyboardStateHelper.LIZ(view, window, new InterfaceC1216840hf5() { // from class: X.1E53
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
                this.LIZ.closeAudioRoot();
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(int i) {
                this.LIZ.openAudioRoot(i);
            }
        });
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9g);
        this.languageIV = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2362));
        }
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.1E54
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view2) {
                if (i == -1) {
                    this.a.closeAudioRoot();
                }
            }
        });
    }

    public final void openAudioRoot(int i) {
        float panelHeight;
        ViewGroup viewGroup;
        float circleASRConfirmRy;
        float f;
        int bottomMargin;
        int maxHeight;
        int height;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOpened, keyboardHeight: ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            panelHeight = audioRecordAnimView.getPanelHeight();
        } else {
            panelHeight = 0.0f;
        }
        if (panelHeight == 0.0f && !this.hasStartPanelOpenAnim && (viewGroup = this.audioBubbleRoot) != null && ViewExtensionsKt.isVisibile(viewGroup)) {
            this.hasStartPanelOpenAnim = true;
            float f2 = i;
            AudioRecordAnimView audioRecordAnimView2 = this.audioRecordAnimView;
            if (audioRecordAnimView2 != null) {
                circleASRConfirmRy = audioRecordAnimView2.getCircleASRConfirmRy();
            } else {
                circleASRConfirmRy = 0.0f;
            }
            AudioRecordAnimView audioRecordAnimView3 = this.audioRecordAnimView;
            if (audioRecordAnimView3 != null) {
                float f3 = audioRecordAnimView3.x2;
                float f4 = (f3 - audioRecordAnimView3.o3) - f2;
                if (f2 > 0.0f) {
                    f = (f3 - f2) - AudioRecordAnimView.Y4;
                } else {
                    f = f4 - AudioRecordAnimView.W4;
                }
            } else {
                f = 0.0f;
            }
            ViewGroup viewGroup2 = this.audioBubbleRoot;
            if (viewGroup2 != null) {
                bottomMargin = IMExtKt.getBottomMargin(viewGroup2);
            } else {
                bottomMargin = 0;
            }
            int audioBubbleRootBottomMargin = getAudioBubbleRootBottomMargin(f, f2);
            DmtEditText dmtEditText = this.audioBubbleText;
            if (dmtEditText != null) {
                maxHeight = dmtEditText.getMaxHeight();
            } else {
                maxHeight = 0;
            }
            final int textMaxHeight = getTextMaxHeight(Integer.valueOf(audioBubbleRootBottomMargin));
            DmtEditText dmtEditText2 = this.audioBubbleText;
            if (dmtEditText2 != null) {
                height = dmtEditText2.getHeight();
            } else {
                height = 0;
            }
            int iMin = Math.min(textMaxHeight, this.actualTextHeight);
            if (iMin < height) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("actualTextHeight ");
            sb2.append(this.actualTextHeight);
            sb2.append(" currentMaxTextHeight ");
            sb2.append(maxHeight);
            sb2.append(" endMaxTextHeight ");
            sb2.append(textMaxHeight);
            sb2.append(" currentTextHeight ");
            sb2.append(height);
            sb2.append(" endTextHeight ");
            sb2.append(iMin);
            sb2.append(" change panel height: ");
            sb2.append(panelHeight);
            sb2.append(", margin: ");
            sb2.append(bottomMargin);
            IMLog.i(StringBuilderCache.release(sb2));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(100L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0116003_49(this, f2, circleASRConfirmRy, f, bottomMargin, audioBubbleRootBottomMargin, z, maxHeight, textMaxHeight, height, iMin, 1));
            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E4w
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    AudioRecordAnimView audioRecordAnimView4 = this.a.audioRecordAnimView;
                    if (audioRecordAnimView4 != null) {
                        audioRecordAnimView4.setHasOpenKeyboard(true);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    DmtEditText dmtEditText3 = this.a.audioBubbleText;
                    if (dmtEditText3 != null) {
                        dmtEditText3.requestFocus();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("update text maxHeight, ");
                    sb3.append(textMaxHeight);
                    IMLog.i(StringBuilderCache.release(sb3));
                    AudioUI audioUI = this.a;
                    int i2 = textMaxHeight;
                    audioUI.maxTextHeight = i2;
                    DmtEditText dmtEditText4 = audioUI.audioBubbleText;
                    if (dmtEditText4 != null) {
                        dmtEditText4.setMaxHeight(i2);
                    }
                    final AudioUI audioUI2 = this.a;
                    audioUI2.hasStartPanelOpenAnim = false;
                    AudioRecordAnimView audioRecordAnimView4 = audioUI2.audioRecordAnimView;
                    if (audioRecordAnimView4 != null) {
                        TimonTransmit.android_view_View_post(audioRecordAnimView4, new Runnable() { // from class: X.1E4v
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                int iLJIJI;
                                ChatScreenSizeLogic chatScreenSizeLogic = audioUI2.getChatScreenSizeLogic();
                                if (chatScreenSizeLogic != null) {
                                    iLJIJI = chatScreenSizeLogic.LJIJI();
                                } else {
                                    iLJIJI = 0;
                                }
                                AudioRecordAnimView audioRecordAnimView5 = audioUI2.audioRecordAnimView;
                                if (audioRecordAnimView5 != null) {
                                    audioRecordAnimView5.LIZJ(iLJIJI, false);
                                }
                            }
                        });
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void showLanguageDialog(View view) {
        FragmentManager supportFragmentManager;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final List<C1918770zvE> listLIZLLL = IMASRSetting.LIZ().LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (true) {
            int i = 13;
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, ((C1918770zvE) it.next()).LIZIZ(), 0 == true ? 1 : 0, i));
            }
        }
        ChatRoomKevaConfig.Companion.getClass();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, CollectionsKt___CollectionsKt.indexOf((List<? extends C1918770zvE>) listLIZLLL, C20548215Lx.LIZ().getSelectASRLanguage()));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxSingleSelectionPanelView duxSingleSelectionPanelView = new DuxSingleSelectionPanelView(0, 62, context, null, null, false, false);
        duxSingleSelectionPanelView.setItems(arrayList);
        duxSingleSelectionPanelView.select(iCoerceAtLeast);
        duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.1E46
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
            public final void onItemSelected(DuxSelectionPanelItemView view2, int i2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                ChatRoomKevaConfig.Companion.getClass();
                C1918770zvE selectASRLanguage = C20548215Lx.LIZ().getSelectASRLanguage();
                C1918770zvE c1918770zvE = listLIZLLL.get(i2);
                if (Intrinsics.areEqual(c1918770zvE, selectASRLanguage)) {
                    DuxBasicPanel duxBasicPanel = objectRef.element;
                    if (duxBasicPanel != null) {
                        duxBasicPanel.dismiss();
                        return;
                    }
                    return;
                }
                DmtEditText dmtEditText = this.audioBubbleText;
                if (dmtEditText != null) {
                    dmtEditText.setEnabled(false);
                }
                this.resetToASRLoadingState();
                AudioLogic logic = this.getLogic();
                String strLIZ = c1918770zvE.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                logic.changeLanguage(strLIZ);
                C20548215Lx.LIZ().setSelectASRLanguage(c1918770zvE);
                DuxBasicPanel duxBasicPanel2 = objectRef.element;
                if (duxBasicPanel2 == null) {
                    return;
                }
                duxBasicPanel2.dismiss();
            }
        });
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context2);
        if (fragmentActivityAsFragmentActivity != null && (supportFragmentManager = fragmentActivityAsFragmentActivity.getSupportFragmentManager()) != null) {
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context3, null, null, false, false, 30, null);
            String string = view.getContext().getString(R.string.__res_0x7f113b67);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, null, 6, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 2363));
            builder.header(basicPanelDefaultHeader);
            builder.content(duxSingleSelectionPanelView);
            builder.useToneBg(true);
            ?? Build = builder.build();
            objectRef.element = Build;
            FragmentManager fragmentManagerLIZJ = C1728220uxt.LIZJ(this, 13);
            if (fragmentManagerLIZJ != null) {
                supportFragmentManager = fragmentManagerLIZJ;
            }
            Build.show(supportFragmentManager, "");
        }
    }

    private final int getAudioBubbleRootBottomMargin(float f, float f2) {
        int audioBubbleCircleMargin;
        AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
        if (audioRecordAnimView != null) {
            float usableScreenHeight = (audioRecordAnimView.getUsableScreenHeight() - f) + audioRecordAnimView.getCircleRadiusRed();
            if (f2 > 0.0f) {
                audioBubbleCircleMargin = getAudioBubbleCircleMarginKeyboardShow();
            } else {
                audioBubbleCircleMargin = getAudioBubbleCircleMargin();
            }
            return (int) (usableScreenHeight + audioBubbleCircleMargin);
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.inputLogicApi$delegate = getInjectionAware().LJI(this, InputLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.audioBubbleHorizontalMargin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 342));
        this.audioLayoutKeyboardMargin$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(585));
        this.audioBubbleCircleMargin$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(583));
        this.audioBubbleCircleMarginKeyboardShow$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(584));
        this.bubbleBGColor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 155));
        this.keyboardStateHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(329));
        this.lastLineCount = 1;
        this.uiContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 158));
        this.initMaxTextHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 157));
        this.lastInfo = "";
        this.loadingSuffix = new StringBuilder("");
        this.bubbleTextWithNoSuffix = new StringBuilder("");
        this.audioHeightMap = new LinkedHashMap();
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.enableASRViewMemoryOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(410));
        this.enableContinuousRecordFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(226));
        this.bubbleTextWatcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 156));
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1E47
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
                this.a.changeBubbleViewHeight();
            }
        };
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onSpeechRecognize(String info, boolean z, int i) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        int length;
        boolean z2;
        String string;
        ViewGroup.LayoutParams layoutParams;
        Editable text;
        String string2;
        int length2;
        Editable text2;
        Intrinsics.checkNotNullParameter(info, "info");
        DmtEditText dmtEditText = this.audioBubbleText;
        if (dmtEditText != null && dmtEditText.getVisibility() == 0 && (frameLayout = this.audioRoot) != null && frameLayout.getVisibility() == 0) {
            this.asrErrorCode = i;
            DmtEditText dmtEditText2 = this.audioBubbleText;
            if (dmtEditText2 != null && (text2 = dmtEditText2.getText()) != null) {
                length = text2.length();
                if (length > 0 && info.length() == 0) {
                    IMLog.i("no info, use last info");
                    info = this.lastInfo;
                }
            } else {
                length = 0;
            }
            this.lastInfo = info;
            boolean zHasChangeLanguage = getLogic().hasChangeLanguage();
            if (!this.isRecording && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFinish: ");
            sb.append(z);
            sb.append(", realFinish: ");
            sb.append(z2);
            IMLog.i(StringBuilderCache.release(sb));
            if (z2) {
                string = "";
            } else {
                string = this.loadingSuffix.toString();
                Intrinsics.checkNotNull(string);
            }
            if ((info.length() <= 0 || info.length() + IMASRSetting.LIZ().LJII() + string.length() < length) && !zHasChangeLanguage) {
                IMLog.i("info length not satisfy");
            } else {
                IMLog.i("set new text, hasChangeLanguage: " + zHasChangeLanguage);
                DmtEditText dmtEditText3 = this.audioBubbleText;
                if (dmtEditText3 != null) {
                    dmtEditText3.setText(Editable.Factory.getInstance().newEditable(info + string));
                }
                DmtEditText dmtEditText4 = this.audioBubbleText;
                if (dmtEditText4 != null) {
                    Editable text3 = dmtEditText4.getText();
                    if (text3 != null) {
                        length2 = text3.length();
                    } else {
                        length2 = 0;
                    }
                    dmtEditText4.setSelection(length2);
                }
            }
            if (z2) {
                this.isASRFinish = true;
                AudioRecordAnimView audioRecordAnimView = this.audioRecordAnimView;
                if (audioRecordAnimView != null) {
                    audioRecordAnimView.LIZ();
                }
                DmtEditText dmtEditText5 = this.audioBubbleText;
                if ((dmtEditText5 != null && (text = dmtEditText5.getText()) != null && (string2 = text.toString()) != null && string2.length() == 0) || this.lastInfo.length() == 0) {
                    DmtEditText dmtEditText6 = this.audioBubbleText;
                    if (dmtEditText6 != null) {
                        layoutParams = dmtEditText6.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = -2;
                        }
                    } else {
                        layoutParams = null;
                    }
                    DmtEditText dmtEditText7 = this.audioBubbleText;
                    if (dmtEditText7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditText7, layoutParams);
                    }
                    DmtEditText dmtEditText8 = this.audioBubbleText;
                    if (dmtEditText8 != null) {
                        ViewExtensionKt.LIZLLL(dmtEditText8, 17);
                    }
                    DmtEditText dmtEditText9 = this.audioBubbleText;
                    if (dmtEditText9 != null) {
                        dmtEditText9.setText(Editable.Factory.getInstance().newEditable(this.context.getString(R.string.__res_0x7f113b68)));
                    }
                } else {
                    DmtEditText dmtEditText10 = this.audioBubbleText;
                    if (dmtEditText10 != null) {
                        dmtEditText10.setEnabled(true);
                    }
                }
                DuxImageView duxImageView = this.languageIV;
                if (duxImageView != null) {
                    C1707880uR5.LJFF(duxImageView);
                    return;
                }
                return;
            }
            return;
        }
        IMLog.i("audioBubbleText not shown");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi
    public void onTouch(View view, MotionEvent motionEvent, float f, float f2, float f3, String str) throws Resources.NotFoundException {
        Integer numValueOf;
        AudioRecordAnimView audioRecordAnimView;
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
        sb.append(", ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (motionEvent != null && (audioRecordAnimView = this.audioRecordAnimView) != null) {
            if (motionEvent.getAction() == 0) {
                audioRecordAnimView.setVisibility(0);
            }
            float panelHeight = audioRecordAnimView.getPanelHeight();
            if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
                audioRecordAnimView.LJFF(view, motionEvent, f, f2 + UIUtils.getStatusBarHeight(audioRecordAnimView.getContext()), f3, getRootView().getHeight(), str);
            } else {
                audioRecordAnimView.LJFF(view, motionEvent, f, f2, f3, getRootView().getHeight(), str);
            }
            InputLogicApi inputLogicApi = getInputLogicApi();
            if (inputLogicApi != null) {
                inputLogicApi.onChannelClick(5);
            }
            if (f3 != panelHeight) {
                ViewGroup viewGroup = this.audioBubbleRoot;
                if (viewGroup != null) {
                    IMViewExtKt.setBottomMargin(viewGroup, getAudioBubbleRootBottomMargin(false));
                }
                updateTextMaxHeight();
            }
        }
    }
}
