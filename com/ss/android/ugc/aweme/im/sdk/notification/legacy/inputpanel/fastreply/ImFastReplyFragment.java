package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply;

import X.AbstractC1846960y3P;
import X.C0UTZ;
import X.C1435805cv;
import X.C1733670v6g;
import X.C1733690v6i;
import X.C1740710vI2;
import X.C1831300xe9;
import X.C1848140y5J;
import X.C1848160y5L;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1733720v6l;
import X.InterfaceC1828370xZQ;
import X.InterfaceC1848130y5I;
import X.InterfaceC1848400y5j;
import X.InterfaceC2269361DlL;
import X.ViewTreeObserverOnGlobalLayoutListenerC2283031EHq;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS73S0100000_36;
import Y.AContinuationS681S0100000_36;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.push.Scene;
import com.bd.im.model.IIMContact;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyKeyboardSwitchFix;
import com.ss.android.ugc.aweme.im.service.event.ImFastReplyDialogEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class ImFastReplyFragment extends DialogFragment implements InterfaceC1733720v6l, SceneInterface {
    public static final C1848140y5J Companion = new C1848140y5J();
    public static final String TAG = "ImFastReplyFragment";
    public static LruCache<String, String> draftCacheMap = new LruCache<>(50);
    public static boolean isReplyShowing;
    public C1733670v6g baseInputTopEmojiView;
    public String draftText;
    public InterfaceC1848130y5I iFastReplyAdapter;
    public InputEditPanel inputEditPanel;
    public boolean isSending;
    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq keyboardFakePopupWindow;
    public C1831300xe9 pushReplyInputView;
    public View rootView;
    public final Lazy switchEmojiPanel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 665));
    public final Lazy momentNotesItemId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 664));
    public final Lazy isFromMomentNotes$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 663));
    public final Lazy pushGuideController$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(601));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/notification/legacy/inputpanel/fastreply/ImFastReplyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImFastReplyFragment";
    }

    public void onSendBigEmoji(BaseEmoji messageText) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
    }

    public static final boolean isReplyShowing() {
        Companion.getClass();
        return isReplyShowing;
    }

    public final void cleanDraft() {
        this.draftText = "";
        saveDraft();
    }

    private final String getMomentNotesItemId() {
        return (String) this.momentNotesItemId$delegate.getValue();
    }

    private final boolean getSwitchEmojiPanel() {
        return ((Boolean) this.switchEmojiPanel$delegate.getValue()).booleanValue();
    }

    private final boolean isFromMomentNotes() {
        return ((Boolean) this.isFromMomentNotes$delegate.getValue()).booleanValue();
    }

    public final InterfaceC1848400y5j getPushGuideController() {
        return (InterfaceC1848400y5j) this.pushGuideController$delegate.getValue();
    }

    @Override // X.InterfaceC1733720v6l
    public boolean shouldBlockSendMessage() {
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I == null || !interfaceC1848130y5I.LJ()) {
            return false;
        }
        return true;
    }

    public final void dismissDialog() {
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.LJIIIZ(this.inputEditPanel, new ALambdaS867S0100000_36(this, 659));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InputEditPanel inputEditPanel = this.inputEditPanel;
        if (inputEditPanel != null) {
            inputEditPanel.onPause();
        }
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.onPause();
        }
        dismissDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.onResume();
        }
        InputEditPanel inputEditPanel = this.inputEditPanel;
        if (inputEditPanel != null) {
            inputEditPanel.onResume();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        EventBusWrapper.post(new ImFastReplyDialogEvent(true, getMomentNotesItemId()));
        super.onStart();
    }

    public final void saveDraft() {
        InterfaceC1848130y5I interfaceC1848130y5I;
        String strLJII;
        if (this.draftText != null && (interfaceC1848130y5I = this.iFastReplyAdapter) != null && (strLJII = interfaceC1848130y5I.LJII()) != null) {
            draftCacheMap.put(strLJII, this.draftText);
        }
    }

    private final boolean shouldShowReplyFriendsOpenPush() {
        InterfaceC1848130y5I interfaceC1848130y5I;
        IIMContact iIMContactLJIILIIL;
        if (getPushGuideController() == null || (interfaceC1848130y5I = this.iFastReplyAdapter) == null || !interfaceC1848130y5I.LJIILL()) {
            return false;
        }
        InterfaceC1848130y5I interfaceC1848130y5I2 = this.iFastReplyAdapter;
        IMUser iMUser = null;
        if (interfaceC1848130y5I2 != null) {
            iIMContactLJIILIIL = interfaceC1848130y5I2.LJIILIIL();
        } else {
            iIMContactLJIILIIL = null;
        }
        if (iIMContactLJIILIIL instanceof IMUser) {
            iMUser = (IMUser) iIMContactLJIILIIL;
        }
        InterfaceC1848400y5j pushGuideController = getPushGuideController();
        if (pushGuideController == null || !pushGuideController.LIZ(iMUser)) {
            return false;
        }
        return true;
    }

    public final void updateInputEmojiViewImage() {
        FadeImageView fadeImageViewLJFF;
        FadeImageView fadeImageViewLJFF2;
        if (isFromMomentNotes()) {
            C1831300xe9 c1831300xe9 = this.pushReplyInputView;
            if (c1831300xe9 != null && (fadeImageViewLJFF2 = c1831300xe9.LJFF()) != null) {
                fadeImageViewLJFF2.setImageResource(R.drawable.im_ic_sticker_ui_opt);
                return;
            }
            return;
        }
        C1831300xe9 c1831300xe92 = this.pushReplyInputView;
        if (c1831300xe92 == null || (fadeImageViewLJFF = c1831300xe92.LJFF()) == null) {
            return;
        }
        fadeImageViewLJFF.setImageResource(R.drawable.im_push_reply_ic_message_emoji_gray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment$initListener$delayRunnable$1] */
    private final void initListener() {
        final ImFastReplyFragment$initListener$delayRunnable$1 imFastReplyFragment$initListener$delayRunnable$1;
        FadeImageView fadeImageView;
        FadeImageView fadeImageViewLJFF;
        View view = this.rootView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 508));
        }
        C1733670v6g c1733670v6g = this.baseInputTopEmojiView;
        if (c1733670v6g != null) {
            c1733670v6g.LJ = this;
        }
        C1831300xe9 c1831300xe9 = this.pushReplyInputView;
        if (c1831300xe9 != null && (fadeImageViewLJFF = c1831300xe9.LJFF()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageViewLJFF, new ACListenerS40S0100000_2(this, 2850));
        }
        C1831300xe9 c1831300xe92 = this.pushReplyInputView;
        if (c1831300xe92 != null && (fadeImageView = c1831300xe92.LJFF) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView, new ACListenerS73S0100000_36(this, 47));
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        if (ImFastReplyKeyboardSwitchFix.LIZIZ) {
            imFastReplyFragment$initListener$delayRunnable$1 = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment$initListener$delayRunnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImFastReplyFragment imFastReplyFragment = this.a;
                    InterfaceC1848130y5I interfaceC1848130y5I = imFastReplyFragment.iFastReplyAdapter;
                    if (interfaceC1848130y5I != null) {
                        interfaceC1848130y5I.LIZLLL(imFastReplyFragment.inputEditPanel, new ALambdaS867S0100000_36(imFastReplyFragment, 661));
                    }
                    InterfaceC1848130y5I interfaceC1848130y5I2 = this.a.iFastReplyAdapter;
                    if (interfaceC1848130y5I2 != null) {
                        interfaceC1848130y5I2.LJIIZILJ();
                    }
                }
            };
        } else {
            imFastReplyFragment$initListener$delayRunnable$1 = null;
        }
        InputEditPanel inputEditPanel = this.inputEditPanel;
        if (inputEditPanel != null) {
            inputEditPanel.setOnKeyboardStateChangeListener(new InterfaceC1828370xZQ() { // from class: X.0y5H
                @Override // X.InterfaceC1828370xZQ
                public final void LIZIZ() {
                    InterfaceC1848130y5I interfaceC1848130y5I = this.LIZ.iFastReplyAdapter;
                    if (interfaceC1848130y5I != null) {
                        interfaceC1848130y5I.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LIZJ() {
                    InterfaceC1848130y5I interfaceC1848130y5I = this.LIZ.iFastReplyAdapter;
                    if (interfaceC1848130y5I != null) {
                        interfaceC1848130y5I.LJIJJ();
                    }
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LIZLLL() {
                    FadeImageView fadeImageViewLJFF2;
                    FadeImageView fadeImageViewLJFF3;
                    C1831300xe9 c1831300xe93 = this.LIZ.pushReplyInputView;
                    if (c1831300xe93 != null && (fadeImageViewLJFF3 = c1831300xe93.LJFF()) != null) {
                        fadeImageViewLJFF3.setImageResource(R.drawable.im_push_message_keyboard_gray);
                    }
                    C1831300xe9 c1831300xe94 = this.LIZ.pushReplyInputView;
                    if (c1831300xe94 != null && (fadeImageViewLJFF2 = c1831300xe94.LJFF()) != null) {
                        fadeImageViewLJFF2.setContentDescription(this.LIZ.getString(R.string.__res_0x7f113ab6));
                    }
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LJFF() {
                    FadeImageView fadeImageViewLJFF2;
                    if (ImFastReplyKeyboardSwitchFix.LIZIZ) {
                        longRef.element = System.currentTimeMillis();
                        Runnable runnable = imFastReplyFragment$initListener$delayRunnable$1;
                        if (runnable != null) {
                            C580930Mjg.LIZ(runnable);
                        }
                    }
                    booleanRef.element = true;
                    this.LIZ.updateInputEmojiViewImage();
                    C1831300xe9 c1831300xe93 = this.LIZ.pushReplyInputView;
                    if (c1831300xe93 != null && (fadeImageViewLJFF2 = c1831300xe93.LJFF()) != null) {
                        fadeImageViewLJFF2.setContentDescription(this.LIZ.getString(R.string.__res_0x7f113a9b));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
                @Override // X.InterfaceC1828370xZQ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ() {
                    /*
                        r6 = this;
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r4
                        boolean r0 = r0.element
                        if (r0 == 0) goto L32
                        java.lang.Runnable r0 = r3
                        if (r0 == 0) goto L3e
                        long r4 = java.lang.System.currentTimeMillis()
                        kotlin.jvm.internal.Ref$LongRef r0 = r2
                        long r0 = r0.element
                        long r4 = r4 - r0
                        kotlin.Lazy r3 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyKeyboardSwitchFix.LIZ
                        java.lang.Object r0 = r3.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        long r1 = r0.longValue()
                        int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L3e
                        java.lang.Runnable r2 = r3
                        java.lang.Object r0 = r3.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        long r0 = r0.longValue()
                        X.C580930Mjg.LIZJ(r2, r0)
                    L32:
                        kotlin.jvm.internal.Ref$BooleanRef r1 = r4
                        r0 = 0
                        r1.element = r0
                        kotlin.jvm.internal.Ref$LongRef r2 = r2
                        r0 = 0
                        r2.element = r0
                        return
                    L3e:
                        com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment r4 = r6.LIZ
                        X.0y5I r3 = r4.iFastReplyAdapter
                        if (r3 == 0) goto L50
                        com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel r2 = r4.inputEditPanel
                        kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
                        r0 = 660(0x294, float:9.25E-43)
                        r1.<init>(r4, r0)
                        r3.LIZLLL(r2, r1)
                    L50:
                        com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment r0 = r6.LIZ
                        X.0y5I r0 = r0.iFastReplyAdapter
                        if (r0 == 0) goto L32
                        r0.LJIIZILJ()
                        goto L32
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1848120y5H.LJ():void");
                }

                @Override // X.InterfaceC1828370xZQ
                public final void onTextChange(String str) {
                    ImFastReplyFragment imFastReplyFragment = this.LIZ;
                    imFastReplyFragment.tryUpdateDiggAndSendView(str, imFastReplyFragment.pushReplyInputView);
                    ImFastReplyFragment imFastReplyFragment2 = this.LIZ;
                    if (imFastReplyFragment2.isSending) {
                        return;
                    }
                    imFastReplyFragment2.tryShowClearBtn(str, imFastReplyFragment2.pushReplyInputView);
                    ImFastReplyFragment imFastReplyFragment3 = this.LIZ;
                    imFastReplyFragment3.draftText = str;
                    imFastReplyFragment3.showStaticEmoji(str);
                }
            });
        }
    }

    private final void tryShowReplyFriendsOpenPushDialog() {
        ViewGroup viewGroup;
        String enterFrom;
        if (shouldShowReplyFriendsOpenPush()) {
            View view = this.rootView;
            if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1_)) != null) {
                Context context = getContext();
                if (context == null) {
                    IMLog iMLog = IMLog.LIZ;
                    return;
                }
                InterfaceC1848400y5j pushGuideController = getPushGuideController();
                if (pushGuideController != null) {
                    Scene scene = Scene.VideoReplyInputBox;
                    InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
                    if (interfaceC1848130y5I != null) {
                        enterFrom = interfaceC1848130y5I.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    pushGuideController.LIZIZ(new C0UTZ(scene, enterFrom), new ALambdaS351S0300000_36(this, context, viewGroup, 5));
                    return;
                }
                return;
            }
            IMLog iMLog2 = IMLog.LIZ;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
        super.onDestroy();
        InputEditPanel inputEditPanel = this.inputEditPanel;
        if (inputEditPanel != null) {
            inputEditPanel.onDestroy();
        }
        this.inputEditPanel = null;
        C1733670v6g c1733670v6g = this.baseInputTopEmojiView;
        if (c1733670v6g != null) {
            ObjectAnimator objectAnimator = c1733670v6g.LIZIZ;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = c1733670v6g.LIZJ;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
        }
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.LJIIJJI(getActivity());
        }
        isReplyShowing = false;
        InterfaceC1848400y5j pushGuideController = getPushGuideController();
        if (pushGuideController != null) {
            pushGuideController.dismiss();
        }
        if (getSwitchEmojiPanel() && (viewTreeObserverOnGlobalLayoutListenerC2283031EHq = this.keyboardFakePopupWindow) != null) {
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
        }
    }

    private final void initView() {
        ViewGroup viewGroup;
        C1831300xe9 c1831300xe9;
        boolean z;
        MeasureLinearLayout measureLinearLayout;
        MeasureLinearLayout measureLinearLayout2;
        InputEditPanel inputEditPanel;
        C1733690v6i c1733690v6i;
        EditText editTextLIZLLL;
        EditText editTextLIZLLL2;
        String strLJII;
        C1831300xe9 c1831300xe92;
        FadeImageView fadeImageView;
        MeasureLinearLayout measureLinearLayout3;
        MeasureLinearLayout measureLinearLayout4;
        View view = this.rootView;
        String str = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u92);
        } else {
            viewGroup = null;
        }
        View view2 = this.rootView;
        if (view2 != null && (measureLinearLayout4 = (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u9s)) != null) {
            c1831300xe9 = new C1831300xe9(measureLinearLayout4);
        } else {
            c1831300xe9 = null;
        }
        this.pushReplyInputView = c1831300xe9;
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.LJIIIIZZ(new ALambdaS867S0100000_36(this, 662));
        }
        InterfaceC1848130y5I interfaceC1848130y5I2 = this.iFastReplyAdapter;
        int length = 0;
        if (interfaceC1848130y5I2 != null && interfaceC1848130y5I2.canReply()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1831300xe9 c1831300xe93 = this.pushReplyInputView;
            if (c1831300xe93 != null) {
                inputEditPanel = new InputEditPanel(c1831300xe93, this, getSwitchEmojiPanel());
            } else {
                inputEditPanel = null;
            }
            this.inputEditPanel = inputEditPanel;
            InterfaceC1848130y5I interfaceC1848130y5I3 = this.iFastReplyAdapter;
            if (interfaceC1848130y5I3 != null) {
                interfaceC1848130y5I3.LJFF(inputEditPanel);
            }
            View view3 = this.rootView;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0x4_res_0x7f0aaf42);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                c1733690v6i = new C1733690v6i(viewGroup);
            } else {
                c1733690v6i = null;
            }
            this.baseInputTopEmojiView = c1733690v6i;
            C1831300xe9 c1831300xe94 = this.pushReplyInputView;
            if (c1831300xe94 != null && (measureLinearLayout3 = c1831300xe94.LIZ) != null) {
                measureLinearLayout3.setVisibility(0);
            }
            InterfaceC1848130y5I interfaceC1848130y5I4 = this.iFastReplyAdapter;
            if (interfaceC1848130y5I4 != null && interfaceC1848130y5I4.LJIIL() && (c1831300xe92 = this.pushReplyInputView) != null && (fadeImageView = c1831300xe92.LJFF) != null) {
                fadeImageView.setVisibility(0);
            }
            InterfaceC1848130y5I interfaceC1848130y5I5 = this.iFastReplyAdapter;
            if (interfaceC1848130y5I5 != null && (strLJII = interfaceC1848130y5I5.LJII()) != null) {
                str = draftCacheMap.get(strLJII);
            }
            if (TextUtils.isEmpty(str)) {
                C1831300xe9 c1831300xe95 = this.pushReplyInputView;
                if (c1831300xe95 != null && (editTextLIZLLL2 = c1831300xe95.LIZLLL()) != null) {
                    editTextLIZLLL2.setHint(getString(R.string.__res_0x7f113b95));
                }
            } else {
                C1831300xe9 c1831300xe96 = this.pushReplyInputView;
                if (c1831300xe96 != null && (editTextLIZLLL = c1831300xe96.LIZLLL()) != null) {
                    editTextLIZLLL.setText(str);
                    if (str != null) {
                        length = str.length();
                    }
                    editTextLIZLLL.setSelection(length);
                }
            }
            directShowStaticEmoji(str);
        } else {
            C1831300xe9 c1831300xe97 = this.pushReplyInputView;
            if (c1831300xe97 != null && (measureLinearLayout2 = c1831300xe97.LIZ) != null) {
                measureLinearLayout2.setVisibility(8);
            }
            C1831300xe9 c1831300xe98 = this.pushReplyInputView;
            if (c1831300xe98 != null && (measureLinearLayout = c1831300xe98.LIZ) != null) {
                measureLinearLayout.setVisibility(8);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        if (getSwitchEmojiPanel() && getContext() != null && this.rootView != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view4 = this.rootView;
            Intrinsics.checkNotNull(view4);
            ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = new ViewTreeObserverOnGlobalLayoutListenerC2283031EHq(contextRequireContext, view4);
            this.keyboardFakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.j = new InterfaceC2269361DlL() { // from class: X.0y4E
                @Override // X.InterfaceC2269361DlL
                public final void onClosed() {
                    InputEditPanel inputEditPanel2 = this.LIZ.inputEditPanel;
                    if (inputEditPanel2 != null) {
                        inputEditPanel2.updateSoftKeyboardState(false, KeyboardUtils.getKeyBoardHeightInPx());
                    }
                }

                @Override // X.InterfaceC2269361DlL
                public final void onOpened(int i) {
                    InputEditPanel inputEditPanel2 = this.LIZ.inputEditPanel;
                    if (inputEditPanel2 != null) {
                        inputEditPanel2.updateSoftKeyboardState(true, i);
                    }
                }
            };
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZJ();
        }
    }

    public static final void setReplyShowing(boolean z) {
        Companion.getClass();
        isReplyShowing = z;
    }

    public final void setAdapter(InterfaceC1848130y5I adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.iFastReplyAdapter = adapter;
    }

    public void onSendBySchema(C1848160y5L fastData) {
        Intrinsics.checkNotNullParameter(fastData, "fastData");
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.LJIILJJIL(fastData);
        }
        dismissDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EventBusWrapper.post(new ImFastReplyDialogEvent(false, getMomentNotesItemId()));
        super.onDismiss(dialog);
    }

    public final void showStaticEmoji(String str) {
        if (TextUtils.isEmpty(str)) {
            C1733670v6g c1733670v6g = this.baseInputTopEmojiView;
            if (c1733670v6g != null) {
                c1733670v6g.LIZJ();
                return;
            }
            return;
        }
        C1733670v6g c1733670v6g2 = this.baseInputTopEmojiView;
        if (c1733670v6g2 != null) {
            c1733670v6g2.LIZ();
        }
        InterfaceC1848400y5j pushGuideController = getPushGuideController();
        if (pushGuideController == null) {
            return;
        }
        pushGuideController.dismiss();
    }

    private final void directShowStaticEmoji(String str) {
        if (TextUtils.isEmpty(str)) {
            C1733670v6g c1733670v6g = this.baseInputTopEmojiView;
            if (c1733670v6g != null && c1733670v6g.LIZIZ()) {
                c1733670v6g.LIZ.setVisibility(0);
                return;
            }
            return;
        }
        C1733670v6g c1733670v6g2 = this.baseInputTopEmojiView;
        if (c1733670v6g2 != null) {
            c1733670v6g2.LIZ.setVisibility(8);
        }
        InterfaceC1848400y5j pushGuideController = getPushGuideController();
        if (pushGuideController == null) {
            return;
        }
        pushGuideController.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1208f7);
        if (this.iFastReplyAdapter == null) {
            dismissAllowingStateLoss();
        }
        isReplyShowing = true;
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null) {
            interfaceC1848130y5I.onCreate();
        }
        InterfaceC1848130y5I interfaceC1848130y5I2 = this.iFastReplyAdapter;
        if (interfaceC1848130y5I2 != null) {
            interfaceC1848130y5I2.LJIJ(getActivity());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            getArguments();
            if (getSwitchEmojiPanel()) {
                window.setSoftInputMode(48);
            } else {
                window.setSoftInputMode(16);
            }
            window.setGravity(80);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    @Override // X.InterfaceC1733720v6l
    public void onSendStaticEmoji(String messageText) {
        Task<Boolean> taskLJIJI;
        Task<TContinuationResult> taskContinueWith;
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        if (!meetSendingCondition(messageText)) {
            return;
        }
        this.isSending = true;
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null && (taskLJIJI = interfaceC1848130y5I.LJIJI(messageText)) != null && Intrinsics.areEqual(taskLJIJI.getResult(), Boolean.TRUE) && (taskContinueWith = taskLJIJI.continueWith(new AContinuationS681S0100000_36(this, 24), Task.UI_THREAD_EXECUTOR)) != 0) {
            taskContinueWith.continueWith(new AContinuationS681S0100000_36(this, 25));
        }
    }

    private final boolean meetSendingCondition(String str) {
        int i;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            UIUtils.displayToast(getContext(), R.string.__res_0x7f1144df);
            return false;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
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
        if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString())) {
            UIUtils.displayToast(getContext(), R.string.__res_0x7f1144e0);
            return false;
        }
        if (this.isSending) {
            return false;
        }
        return true;
    }

    public final void logReplyFriendOpenPush(String eventType) {
        String enterFrom;
        String showReason = PermissionScene.SCENE_VIDEO_REPLY_INPUT_BOX.getScene();
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I == null || (enterFrom = interfaceC1848130y5I.getEnterFrom()) == null) {
            enterFrom = "";
        }
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("event_type", eventType);
        c1849320y7D.LJJIFFI("selection_type", "only_friend");
        c1849320y7D.LJJIFFI("show_reason", showReason);
        c1849320y7D.LJJIFFI("guide_type", "banner");
        C1866710yZG.LJFF("out_app_notify_guide", c1849320y7D.builder());
    }

    public final void tryShowClearBtn(String str, C1831300xe9 c1831300xe9) {
        FadeImageView fadeImageView;
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        int i = 0;
        if (interfaceC1848130y5I != null && interfaceC1848130y5I.LJIIL() && c1831300xe9 != null && (fadeImageView = c1831300xe9.LJFF) != null) {
            if (TextUtils.isEmpty(str)) {
                i = 8;
            }
            fadeImageView.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1733720v6l
    public void onSendNorlmalMsg(String messageText, Map<String, String> map) {
        Task<Boolean> taskLJIIJ;
        Task<TContinuationResult> taskContinueWith;
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        if (!meetSendingCondition(messageText)) {
            return;
        }
        this.isSending = true;
        InterfaceC1848130y5I interfaceC1848130y5I = this.iFastReplyAdapter;
        if (interfaceC1848130y5I != null && (taskLJIIJ = interfaceC1848130y5I.LJIIJ(messageText, map)) != null && Intrinsics.areEqual(taskLJIIJ.getResult(), Boolean.TRUE) && (taskContinueWith = taskLJIIJ.continueWith(new AContinuationS681S0100000_36(this, 22), Task.UI_THREAD_EXECUTOR)) != 0) {
            taskContinueWith.continueWith(new AContinuationS681S0100000_36(this, 23));
        }
    }

    public final void tryUpdateDiggAndSendView(String str, C1831300xe9 c1831300xe9) {
        int i;
        if (!isFromMomentNotes()) {
            return;
        }
        int i2 = 8;
        if (c1831300xe9 != null) {
            ImageView imageViewLIZIZ = c1831300xe9.LIZIZ();
            if (imageViewLIZIZ != null) {
                if (TextUtils.isEmpty(str)) {
                    i = 8;
                } else {
                    i = 0;
                }
                imageViewLIZIZ.setVisibility(i);
            }
            FadeImageView fadeImageView = c1831300xe9.LJI;
            if (fadeImageView != null) {
                if (TextUtils.isEmpty(str)) {
                    i2 = 0;
                }
                fadeImageView.setVisibility(i2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC1848130y5I interfaceC1848130y5I;
        LayoutInflater layoutInflaterCloneInContext;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (layoutInflaterCloneInContext = inflater.cloneInContext(ZoomUtils.LJIILJJIL(activity, new AbstractC1846960y3P() { // from class: X.0y3V
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                return new C1846730y32(fontMode);
            }
        }))) != null) {
            inflater = layoutInflaterCloneInContext;
        }
        InterfaceC1848130y5I interfaceC1848130y5I2 = this.iFastReplyAdapter;
        if (interfaceC1848130y5I2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, interfaceC1848130y5I2.getLayoutId(), viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        tryShowReplyFriendsOpenPushDialog();
        initView();
        initListener();
        View view = this.rootView;
        if (view != null && (interfaceC1848130y5I = this.iFastReplyAdapter) != null) {
            interfaceC1848130y5I.LIZ(view);
        }
        View view2 = this.rootView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d12));
        sb.append(", ");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view2, StringBuilderCache.release(sb));
        return this.rootView;
    }
}
