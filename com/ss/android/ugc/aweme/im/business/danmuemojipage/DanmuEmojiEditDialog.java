package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import X.C0FF8;
import X.C0UOZ;
import X.C0USW;
import X.C0XDY;
import X.C1709030uSw;
import X.C1720800ulv;
import X.C1723450uqC;
import X.C1731120v2Z;
import X.C1734520v83;
import X.C1736930vBw;
import X.C1739580vGD;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C20548215Lx;
import X.C2244851Cmu;
import X.C2302141Ex7;
import X.C2321691FnY;
import X.C2348651Gpw;
import X.C2348691Gq0;
import X.C2348711Gq2;
import X.C2348771Gq8;
import X.C390301Ww;
import X.C568800MCl;
import X.C806502yi;
import X.InterfaceC1120380f9V;
import X.InterfaceC1123430fEQ;
import X.InterfaceC1877430yqY;
import X.InterfaceC2269361DlL;
import X.InterfaceC2348781Gq9;
import X.InterfaceC559030LpS;
import X.ViewTreeObserverOnGlobalLayoutListenerC2283031EHq;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS1S2100000_8;
import Y.ACallableS395S0100000_8;
import Y.ACallableS7S1100000_13;
import Y.AConsumerS138S0100000_51;
import Y.AContinuationS695S0100000_51;
import Y.AFunctionS482S0100000_51;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.bean.StretchImage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSettingData;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.im.abtest.ABIMDanmuEmojiPreloadSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMDanmuWeakDirtyCheckSetting;
import com.ss.android.ugc.aweme.im.abtest.DanmuEmojiOptSettingData;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.KeyBoardViewModelState;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS30S0300100_51;
import kotlin.jvm.internal.ALambdaS31S1100100_51;
import kotlin.jvm.internal.ALambdaS626S0200000_51;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS8S1300100_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class DanmuEmojiEditDialog extends BottomSheetDialogFragment {
    public static final C1736930vBw Companion = new C1736930vBw();
    public final Lazy backgroundImageList$delegate;
    public final int bottomBtnTranslationY;
    public View bottomDialogView;
    public FrameLayout bottomPlaceHolder;
    public ImageView closeIV;
    public RelativeLayout contentContainer;
    public String conversationId;
    public final Lazy danmuDefaultTextList$delegate;
    public DmtEditText danmuEditView;
    public DanmuEmojiAnimateView danmuEmojiAnimateView;
    public C2348651Gpw danmuEmojiMob;
    public final Lazy danmuEmojiOptSetting$delegate;
    public RecyclerView danmuRV;
    public LinearLayoutManager danmuRVLayoutManager;
    public ImageButton danmuRandomIV;
    public DuxTextView danmuSendBtn;
    public SimpleDraweeView dialogBgImageView;
    public final CompositeDisposable disposables;
    public View editDanmuContainer;
    public View editSendBtn;
    public String enterChatFrom;
    public String enterFrom;
    public String enterMethod;
    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq fakePopupWindow;
    public AnimatorSet finishAnimationSet;
    public final int finishBtnWidth;
    public boolean finishEdit;
    public final Lazy fragmentHeight$delegate;
    public final Lazy fragmentWidth$delegate;
    public boolean hasInitKeyboardListener;
    public final Map<String, Boolean> inputWordCheckMap;
    public boolean isDialogShowing;
    public boolean isFirstEnter;
    public boolean isKeyboardShow;
    public boolean isSendingEmoji;
    public KeyBoardViewModelState keyBoardViewModelState;
    public String lastRandomText;
    public final Lazy maxLength$delegate;
    public boolean needShowLoading;
    public PopupToast popupToast;
    public RotateAnimation randomAnimation;
    public final int randomBtnMarginRight;
    public final Lazy randomTextList$delegate;
    public C2321691FnY rewardTipWidget;
    public ViewGroup rewardTips;
    public FrameLayout rootContainer;
    public final int sendButtonBottomDistance;
    public SessionInfo sessionInfo;
    public String styleId;
    public MangoShareTaskInfo taskInfo;
    public final C2348691Gq0 textWatcher;
    public DuxTextView titleTV;
    public final Lazy toastDelayTime$delegate;
    public View touchOutsideView;
    public final Map<C0UOZ, C2348711Gq2> unloadedEmojiMap;
    public final Set<C0UOZ> unloadingEmojiSet;
    public final Lazy danmuEmojiListAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 246));
    public final Lazy danmuEmojiConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(420));

    @JvmStatic
    public static final DanmuEmojiEditDialog newInstance(String str, String str2, String str3, String str4, DanmuEmojiSettingData danmuEmojiSettingData, SessionInfo sessionInfo, MangoShareTaskInfo mangoShareTaskInfo, String str5) {
        Companion.getClass();
        return C1736930vBw.LIZ(str, str2, str3, str4, danmuEmojiSettingData, sessionInfo, mangoShareTaskInfo, str5);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.hasInitKeyboardListener = false;
    }

    private final List<String> getDanmuDefaultTextList() {
        return (List) this.danmuDefaultTextList$delegate.getValue();
    }

    private final int getToastDelayTime() {
        return ((Number) this.toastDelayTime$delegate.getValue()).intValue();
    }

    public final Context context() {
        Context context = getContext();
        if (context == null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
            return contextLIZJ;
        }
        return context;
    }

    public final List<BackgroundImage> getBackgroundImageList() {
        return (List) this.backgroundImageList$delegate.getValue();
    }

    public final DanmuEmoji getDanmuEmojiConfig() {
        return (DanmuEmoji) this.danmuEmojiConfig$delegate.getValue();
    }

    public final DanmuEmojiListAdapter getDanmuEmojiListAdapter() {
        return (DanmuEmojiListAdapter) this.danmuEmojiListAdapter$delegate.getValue();
    }

    public final DanmuEmojiOptSettingData getDanmuEmojiOptSetting() {
        return (DanmuEmojiOptSettingData) this.danmuEmojiOptSetting$delegate.getValue();
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    public final int getFragmentWidth() {
        return ((Number) this.fragmentWidth$delegate.getValue()).intValue();
    }

    public final int getMaxLength() {
        return ((Number) this.maxLength$delegate.getValue()).intValue();
    }

    public final List<String> getRandomTextList() {
        return (List) this.randomTextList$delegate.getValue();
    }

    public final void initKeyboardListener() {
        KeyboardUtils.LIZ(this, getView(), new C0XDY() { // from class: X.1Gpz
            @Override // X.C0XDY
            public final void onHide() {
                if (!this.LIZ.isKeyboardShow) {
                    return;
                }
                DanmuEmojiUtil.LJIIL("onHide");
                DanmuEmojiEditDialog danmuEmojiEditDialog = this.LIZ;
                danmuEmojiEditDialog.isKeyboardShow = false;
                View view = danmuEmojiEditDialog.bottomDialogView;
                if (view != null) {
                    view.setTranslationY(0.0f);
                }
                DanmuEmojiEditDialog danmuEmojiEditDialog2 = this.LIZ;
                if (danmuEmojiEditDialog2.finishEdit) {
                    danmuEmojiEditDialog2.playDanmuAnimation();
                }
                DmtEditText dmtEditText = this.LIZ.danmuEditView;
                if (dmtEditText != null) {
                    dmtEditText.clearFocus();
                }
                this.LIZ.doFinishAnimation(false);
                ViewGroup viewGroup = this.LIZ.rewardTips;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            }

            @Override // X.C0XDY
            public final void onShow() {
                String string;
                Editable text;
                if (this.LIZ.isKeyboardShow) {
                    return;
                }
                DanmuEmojiUtil.LJIIL("onShow");
                DanmuEmojiAnimateView danmuEmojiAnimateView = this.LIZ.danmuEmojiAnimateView;
                if (danmuEmojiAnimateView != null) {
                    danmuEmojiAnimateView.LIZ();
                }
                DanmuEmojiEditDialog danmuEmojiEditDialog = this.LIZ;
                danmuEmojiEditDialog.isKeyboardShow = true;
                danmuEmojiEditDialog.finishEdit = false;
                View view = danmuEmojiEditDialog.bottomDialogView;
                if (view != null) {
                    view.setTranslationY(danmuEmojiEditDialog.bottomBtnTranslationY);
                }
                DmtEditText dmtEditText = this.LIZ.danmuEditView;
                if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                this.LIZ.doFinishAnimation(!TextUtils.isEmpty(string));
                this.LIZ.logEditBulletComment("click_input_box");
                ViewGroup viewGroup = this.LIZ.rewardTips;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
            }
        });
    }

    public final void playDanmuAnimation() {
        String validDanmuText = getValidDanmuText();
        checkInput(validDanmuText, new ALambdaS175S1100000_51(this, validDanmuText, 4));
    }

    private final String getSaveRootPath() {
        File file = new File(C1900090zR6.LJIILIIL(), "im/danmuemoji/local_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    private final void hideKeyboard() {
        IBinder windowToken;
        Object systemService = C1740710vI2.LIZJ().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        DmtEditText dmtEditText = this.danmuEditView;
        if (dmtEditText != null) {
            windowToken = dmtEditText.getWindowToken();
        } else {
            windowToken = null;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    private final void initFakePopUpWindow() {
        RelativeLayout relativeLayout = this.contentContainer;
        if (relativeLayout != null) {
            ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = new ViewTreeObserverOnGlobalLayoutListenerC2283031EHq(context(), relativeLayout);
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.j = new InterfaceC2269361DlL() { // from class: X.1Gq1
                @Override // X.InterfaceC2269361DlL
                public final void onClosed() {
                    DanmuEmojiUtil.LJIIL("fadeOutKeyboard");
                    this.LIZ.fadeOutKeyboard();
                }

                @Override // X.InterfaceC2269361DlL
                public final void onOpened(int i) {
                    int i2 = DanmuEmojiUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onOpened, keyboardHeight: ");
                    sb.append(i);
                    DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                    if (i > 0) {
                        this.LIZ.fadeInKeyboard(i);
                    }
                }
            };
            this.fakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZJ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        DanmuEmojiAnimateView danmuEmojiAnimateView = this.danmuEmojiAnimateView;
        if (danmuEmojiAnimateView != null) {
            danmuEmojiAnimateView.LIZ();
        }
        DanmuEmojiAnimateView danmuEmojiAnimateView2 = this.danmuEmojiAnimateView;
        if (danmuEmojiAnimateView2 != null) {
            TimonTransmit.android_view_View_post(danmuEmojiAnimateView2, new Runnable() { // from class: X.1Gq3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*androidx.fragment.app.DialogFragment*/.dismiss();
                }
            });
        } else {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        DanmuEmojiAnimateView danmuEmojiAnimateView = this.danmuEmojiAnimateView;
        if (danmuEmojiAnimateView != null) {
            danmuEmojiAnimateView.LIZ();
        }
        DanmuEmojiAnimateView danmuEmojiAnimateView2 = this.danmuEmojiAnimateView;
        if (danmuEmojiAnimateView2 != null) {
            TimonTransmit.android_view_View_post(danmuEmojiAnimateView2, new Runnable() { // from class: X.1Gq4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
                }
            });
        } else {
            super.dismissAllowingStateLoss();
        }
    }

    public final void handleCloseDialog() {
        if (this.isKeyboardShow) {
            hideKeyboard();
            logEditBulletComment("click_to_reback");
        } else {
            logEditBulletComment("click_to_close");
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!getDanmuEmojiOptSetting().getEnableKeyBoardOpt() && !this.hasInitKeyboardListener) {
            this.hasInitKeyboardListener = true;
            initKeyboardListener();
        }
    }

    private final String getValidDanmuText() {
        Editable text;
        String string;
        DmtEditText dmtEditText = this.danmuEditView;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null && (string = text.toString()) != null && StringsKt__StringsKt.trim((CharSequence) string).toString().length() > 0) {
            return string;
        }
        BackgroundImage backgroundImageLLLLIL = getDanmuEmojiListAdapter().LLLLIL();
        if (backgroundImageLLLLIL == null) {
            return null;
        }
        return backgroundImageLLLLIL.getDefaultText();
    }

    private final void logEnterBulletComment() {
        Task.call(new ACallableS395S0100000_8(this, 0), ThreadPoolHelper.getIOExecutor());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logEnterBulletComment enterFrom: ");
        sb.append(this.enterFrom);
        sb.append(", enterMethod: ");
        sb.append(this.enterMethod);
        sb.append(", conversationId: ");
        sb.append(this.conversationId);
        IMLog.i("Mango_Danmu", StringBuilderCache.release(sb));
    }

    public final int danmuEmojiMaxWidth() {
        int fragmentWidth;
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout != null) {
            fragmentWidth = frameLayout.getWidth();
        } else {
            fragmentWidth = getFragmentWidth();
        }
        return fragmentWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 168, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void fadeOutKeyboard() {
        DuxTextView duxTextView = this.danmuSendBtn;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        FrameLayout frameLayout = this.bottomPlaceHolder;
        if (frameLayout != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this, 25));
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.start();
            if (!this.isKeyboardShow) {
                return;
            }
            DanmuEmojiUtil.LJIIL("onHide");
            this.isKeyboardShow = false;
            if (this.finishEdit) {
                playDanmuAnimation();
            }
            DmtEditText dmtEditText = this.danmuEditView;
            if (dmtEditText != null) {
                dmtEditText.clearFocus();
            }
            doFinishAnimation(false);
            ViewGroup viewGroup = this.rewardTips;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
    }

    public final void handleMangoTask() {
        String taskId;
        String taskGroup;
        if (DanmuEmojiSetting.LIZ().getSwitch() == 0) {
            DanmuEmojiUtil.LJIIL("switch = 0");
            return;
        }
        DanmuEmojiUtil.LJIIL("handleMangoTask start");
        InterfaceC1123430fEQ ug = PlatformAbility.LIZIZ.getUg();
        MangoShareTaskInfo mangoShareTaskInfo = this.taskInfo;
        String taskToken = null;
        if (mangoShareTaskInfo != null) {
            taskId = mangoShareTaskInfo.getTaskId();
        } else {
            taskId = null;
        }
        MangoShareTaskInfo mangoShareTaskInfo2 = this.taskInfo;
        if (mangoShareTaskInfo2 != null) {
            taskGroup = mangoShareTaskInfo2.getTaskGroup();
        } else {
            taskGroup = null;
        }
        MangoShareTaskInfo mangoShareTaskInfo3 = this.taskInfo;
        if (mangoShareTaskInfo3 != null) {
            taskToken = mangoShareTaskInfo3.getTaskToken();
        }
        ug.LJII(taskId, taskGroup, taskToken, new InterfaceC1120380f9V() { // from class: X.0uw0
            @Override // X.InterfaceC1120380f9V
            public final void LIZIZ(boolean z, Integer num, String str) {
            }

            @Override // X.InterfaceC1120380f9V
            public final void LIZ(Integer num, List list, boolean z) {
                int i = DanmuEmojiUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMangoTask: ");
                sb.append(z);
                sb.append(' ');
                sb.append(num);
                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
        FragmentActivity activity;
        EventBusWrapper.post(new C0USW(true));
        if (this.keyBoardViewModelState == KeyBoardViewModelState.ADD && (activity = getActivity()) != null) {
            C1734520v83.LIZ(activity).Zk1();
        }
        this.keyBoardViewModelState = KeyBoardViewModelState.DISMISS;
        hideKeyboard();
        DanmuEmojiUtil.LJIIL("onDestroy");
        if (getDanmuEmojiOptSetting().getEnableKeyBoardMemoryLeakOpt() && (viewTreeObserverOnGlobalLayoutListenerC2283031EHq = this.fakePopupWindow) != null) {
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
        }
        super.onDestroy();
        this.disposables.clear();
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2477));
        }
        ChatRoomKevaConfig.Companion.getClass();
        if (!C20548215Lx.LIZ().getHasShowDanmuEmojiAnimation()) {
            this.isFirstEnter = true;
            playDanmuAnimation();
            DanmuEmojiUtil.LJIIL("isFirstEnter, playDanmuAnimation");
        }
        this.isDialogShowing = true;
        DanmuEmojiUtil.LJIIL("onDialogShow");
    }

    public final void playRandomAnimation() {
        int width;
        if (this.danmuRandomIV == null) {
            return;
        }
        RotateAnimation rotateAnimation = this.randomAnimation;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        ImageButton imageButton = this.danmuRandomIV;
        int height = 0;
        if (imageButton != null) {
            width = imageButton.getWidth();
        } else {
            width = 0;
        }
        float f = width / 2.0f;
        ImageButton imageButton2 = this.danmuRandomIV;
        if (imageButton2 != null) {
            height = imageButton2.getHeight();
        }
        RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, 360.0f, f, height / 2.0f);
        this.randomAnimation = rotateAnimation2;
        rotateAnimation2.setFillAfter(true);
        RotateAnimation rotateAnimation3 = this.randomAnimation;
        if (rotateAnimation3 != null) {
            rotateAnimation3.setDuration(250L);
        }
        RotateAnimation rotateAnimation4 = this.randomAnimation;
        if (rotateAnimation4 != null) {
            rotateAnimation4.setAnimationListener(new Animation.AnimationListener() { // from class: X.1Gpy
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    String str;
                    int length;
                    DanmuEmojiEditDialog danmuEmojiEditDialog = this.a;
                    DmtEditText dmtEditText = danmuEmojiEditDialog.danmuEditView;
                    if (dmtEditText != null) {
                        List<String> randomTextList = danmuEmojiEditDialog.getRandomTextList();
                        if (randomTextList != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : randomTextList) {
                                if (!Intrinsics.areEqual(obj, danmuEmojiEditDialog.lastRandomText)) {
                                    arrayList.add(obj);
                                }
                            }
                            str = (String) CollectionsKt___CollectionsKt.random(arrayList, Random.Default);
                        } else {
                            str = null;
                        }
                        int i = DanmuEmojiUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("currentRandomText: ");
                        sb.append(str);
                        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                        if (C1748690vUu.LIZ(str)) {
                            dmtEditText.setText(str);
                        }
                        danmuEmojiEditDialog.lastRandomText = str;
                        Editable text = dmtEditText.getText();
                        if (text != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        dmtEditText.setSelection(length);
                        danmuEmojiEditDialog.logEditBulletComment("click_die");
                        if (!danmuEmojiEditDialog.isKeyboardShow) {
                            danmuEmojiEditDialog.playDanmuAnimation();
                        }
                    }
                }
            });
        }
        ImageButton imageButton3 = this.danmuRandomIV;
        if (imageButton3 != null) {
            imageButton3.startAnimation(this.randomAnimation);
        }
    }

    private final boolean isDisableSendEmoji() {
        Integer num = 22;
        if (this.sessionInfo != null) {
            SessionInfo sessionInfo = this.sessionInfo;
            Intrinsics.checkNotNull(sessionInfo);
            return C1731120v2Z.LJ(num, sessionInfo);
        }
        String str = this.conversationId;
        if (str != null) {
            if (num != null && (num.intValue() == 15 || num.intValue() == 16 || num.intValue() == 12)) {
                return false;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII != null && !conversationLJII.isStranger()) {
                if (conversationLJII.isGroupChat() || conversationLJII.isThreadChat() || conversationLJII.isConsultChat()) {
                    return false;
                }
                if (C1709030uSw.LIZIZ(str) && (C1709030uSw.LIZ & 4) == 4) {
                    return false;
                }
                long jLJ = C1754620veT.LJ(str);
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(str);
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "isSendBigEmojiDisable";
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                if (ConversationExtKt.LLJJJIL(iMUserLJJIFFI)) {
                    return false;
                }
                if (iMUserLJJIFFI != null) {
                    if (iMUserLJJIFFI.getFollowStatus() == 2 || C568800MCl.LJI(iMUserLJJIFFI)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void preUploadDanmuEmoji() {
        String id;
        if (((Boolean) ABIMDanmuEmojiPreloadSetting.LIZ.getValue()).booleanValue()) {
            String validDanmuText = getValidDanmuText();
            BackgroundImage backgroundImageLLLLIL = getDanmuEmojiListAdapter().LLLLIL();
            if (backgroundImageLLLLIL != null) {
                id = backgroundImageLLLLIL.getId();
            } else {
                id = null;
            }
            int i = DanmuEmojiUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preUploadDanmuEmoji, currentStyleId ");
            sb.append(id);
            DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
            if (validDanmuText != null && validDanmuText.length() != 0 && id != null && id.length() != 0) {
                C0UOZ c0uoz = new C0UOZ(validDanmuText, id);
                if (this.unloadingEmojiSet.contains(c0uoz)) {
                    DanmuEmojiUtil.LJIIL("is uploading, return");
                } else {
                    if (this.unloadedEmojiMap.containsKey(c0uoz)) {
                        DanmuEmojiUtil.LJIIL("is uploaded, return");
                        return;
                    }
                    this.unloadingEmojiSet.add(c0uoz);
                    DanmuEmojiUtil.LJIIL("update unloadingEmojiSet");
                    uploadDanmuEmoji("pre_upload", validDanmuText, new ALambdaS626S0200000_51(this, c0uoz, 6), AFLambdaS387S0000000_29.get$arr$(97));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v53, types: [X.1Gq0] */
    public DanmuEmojiEditDialog() {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.finishBtnWidth = iRoundToInt;
        this.randomBtnMarginRight = iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.bottomBtnTranslationY = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 89, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.disposables = new CompositeDisposable();
        this.maxLength$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(421));
        this.inputWordCheckMap = new LinkedHashMap();
        this.randomTextList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 692));
        this.backgroundImageList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 691));
        this.danmuDefaultTextList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 156));
        this.toastDelayTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(422));
        this.keyBoardViewModelState = KeyBoardViewModelState.INIT;
        this.unloadedEmojiMap = new LinkedHashMap();
        this.unloadingEmojiSet = new LinkedHashSet();
        this.fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 247));
        this.fragmentWidth$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 248));
        this.danmuEmojiMob = new C2348651Gpw(null, 8191);
        this.danmuEmojiOptSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(179));
        this.sendButtonBottomDistance = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.textWatcher = new SimpleTextWatcher() { // from class: X.1Gq0
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!this.a.isKeyboardShow) {
                    return;
                }
                this.a.doFinishAnimation(!TextUtils.isEmpty(StringsKt__StringsKt.trim(s)));
            }

            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                DanmuEmojiEditDialog danmuEmojiEditDialog = this.a;
                danmuEmojiEditDialog.checkLength(danmuEmojiEditDialog.danmuEditView, danmuEmojiEditDialog.getMaxLength());
            }
        };
    }

    private final void bindLifecycle(Disposable disposable) {
        this.disposables.add(disposable);
    }

    public final void logPlayBulletComment(String str) {
        Task.call(new ACallableS7S1100000_13(this, str, 1), ThreadPoolHelper.getIOExecutor());
    }

    public final void smoothScrollToCenter(int i) {
        final Context context = context();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1Gq5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        LinearLayoutManager linearLayoutManager = this.danmuRVLayoutManager;
        if (linearLayoutManager != null) {
            linearLayoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    public final void logEditBulletComment(String str) {
        String id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bullet_comment_");
        BackgroundImage backgroundImageLLLLIL = getDanmuEmojiListAdapter().LLLLIL();
        if (backgroundImageLLLLIL != null) {
            id = backgroundImageLLLLIL.getId();
        } else {
            id = null;
        }
        sb.append(id);
        Task.call(new ACallableS1S2100000_8(this, str, StringBuilderCache.release(sb), 1), ThreadPoolHelper.getIOExecutor());
    }

    public final boolean needWeekDirtyCheck(Integer num) {
        Lazy lazy = ABIMDanmuWeakDirtyCheckSetting.LIZ;
        if (((Boolean) ABIMDanmuWeakDirtyCheckSetting.LIZ.getValue()).booleanValue() && num != null) {
            if (num.intValue() == 400 || num.intValue() == 403 || num.intValue() == 404 || num.intValue() == 429 || num.intValue() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        DanmuEmojiUtil.LJIIL("onConfigurationChanged");
        if (getDanmuEmojiOptSetting().getEnableConfigurationChangeOpt() && !this.isDialogShowing) {
            DanmuEmojiUtil.LJIIL("onConfigurationChanged, not show, ignore");
        } else {
            DanmuEmojiUtil.LJIIL("onConfigurationChanged, dismissAllowingStateLoss");
            dismissAllowingStateLoss();
        }
    }

    public final void fadeInKeyboard(int i) {
        ViewGroup.LayoutParams layoutParams;
        Editable text;
        DuxTextView duxTextView = this.danmuSendBtn;
        if (duxTextView != null) {
            duxTextView.setVisibility(4);
        }
        int i2 = i - this.sendButtonBottomDistance;
        int i3 = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finalHeight: ");
        sb.append(i2);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        if (i2 <= 0) {
            return;
        }
        FrameLayout frameLayout = this.bottomPlaceHolder;
        String string = null;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i2;
            }
        } else {
            layoutParams = null;
        }
        FrameLayout frameLayout2 = this.bottomPlaceHolder;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
        if (this.isKeyboardShow) {
            return;
        }
        DanmuEmojiUtil.LJIIL("onShow");
        DanmuEmojiAnimateView danmuEmojiAnimateView = this.danmuEmojiAnimateView;
        if (danmuEmojiAnimateView != null) {
            danmuEmojiAnimateView.LIZ();
        }
        this.isKeyboardShow = true;
        this.finishEdit = false;
        DmtEditText dmtEditText = this.danmuEditView;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
            string = text.toString();
        }
        doFinishAnimation(true ^ TextUtils.isEmpty(string));
        logEditBulletComment("click_input_box");
        ViewGroup viewGroup = this.rewardTips;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        SessionInfo sessionInfo;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.conversationId = arguments.getString("conversation_id");
            this.enterMethod = arguments.getString("enter_method");
            this.enterFrom = arguments.getString("enter_from");
            this.enterChatFrom = arguments.getString("enter_chat_from");
            Serializable serializable = arguments.getSerializable("session_info");
            MangoShareTaskInfo mangoShareTaskInfo = null;
            if (serializable instanceof SessionInfo) {
                sessionInfo = (SessionInfo) serializable;
            } else {
                sessionInfo = null;
            }
            this.sessionInfo = sessionInfo;
            Serializable serializable2 = arguments.getSerializable("task_info");
            if (serializable2 instanceof MangoShareTaskInfo) {
                mangoShareTaskInfo = (MangoShareTaskInfo) serializable2;
            }
            this.taskInfo = mangoShareTaskInfo;
            this.styleId = arguments.getString("style_id");
        }
        EventBusWrapper.post(new C0USW(false));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Gpr
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                int fragmentHeight;
                this.a.bottomDialogView = dialogOnCreateDialog.findViewById(R.id.ehu);
                this.a.touchOutsideView = dialogOnCreateDialog.findViewById(R.id.v9__res_0x7f0a9185);
                this.a.rootContainer = (FrameLayout) dialogOnCreateDialog.findViewById(android.R.id.content);
                this.a.onDialogShow();
                Dialog dialog = dialogOnCreateDialog;
                Integer numValueOf = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final DanmuEmojiEditDialog danmuEmojiEditDialog = this.a;
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        int i = DanmuEmojiUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("peekHeight: ");
                        View view = danmuEmojiEditDialog.touchOutsideView;
                        if (view != null) {
                            numValueOf = Integer.valueOf(view.getHeight());
                        }
                        sb.append(numValueOf);
                        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        View view2 = danmuEmojiEditDialog.touchOutsideView;
                        if (view2 != null) {
                            fragmentHeight = view2.getHeight();
                        } else {
                            fragmentHeight = danmuEmojiEditDialog.getFragmentHeight();
                        }
                        bottomSheetBehaviorFrom.setPeekHeight(fragmentHeight);
                        bottomSheetBehaviorFrom.setState(3);
                        if (danmuEmojiEditDialog.getDanmuEmojiOptSetting().getEnableStateChangeOpt()) {
                            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1Gpp
                                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                                public final void onSlide(View bottomSheet, float f) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                }

                                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                                public final void onStateChanged(View bottomSheet, int i2) {
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    if (i2 == 5) {
                                        danmuEmojiEditDialog.dismissAllowingStateLoss();
                                    }
                                }
                            });
                        }
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            if (getDanmuEmojiOptSetting().getEnableKeyBoardOpt()) {
                window.setSoftInputMode(48);
            } else {
                window.setSoftInputMode(16);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04ng
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.handleCloseDialog();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void sendDanmuEmoji(String str) {
        Task.delay(getToastDelayTime()).continueWith(new AContinuationS695S0100000_51(this, 3), Task.UI_THREAD_EXECUTOR);
        this.needShowLoading = true;
        DanmuEmojiUtil.LJIIL("needShowLoading = true");
        BackgroundImage backgroundImageLLLLIL = getDanmuEmojiListAdapter().LLLLIL();
        String id = null;
        if (backgroundImageLLLLIL != null) {
            id = backgroundImageLLLLIL.getId();
        }
        if (str != null && id != null) {
            C0UOZ c0uoz = new C0UOZ(str, id);
            if (this.unloadedEmojiMap.containsKey(c0uoz)) {
                C2348711Gq2 c2348711Gq2 = this.unloadedEmojiMap.get(c0uoz);
                if (c2348711Gq2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("has uploaded, start sendEmoji, emoji id: ");
                    sb.append(c2348711Gq2.LIZ.getId());
                    DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                    sendEmoji(c2348711Gq2.LIZ, c2348711Gq2.LIZIZ, str);
                    return;
                }
                return;
            }
        }
        DanmuEmojiUtil.LJIIL("has not upload, start uploadDanmuEmoji");
        uploadDanmuEmoji("generation", str, new ALambdaS243S1100000_51(this, str, 5), new ALambdaS935S0100000_51(this, 202));
    }

    public final void doFinishAnimation(final boolean z) {
        int width;
        int iRoundToInt;
        int iRoundToInt2;
        float f;
        int i;
        int i2;
        View view = this.editSendBtn;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        if (z) {
            View view2 = this.editSendBtn;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
        } else if (width < this.finishBtnWidth) {
            return;
        }
        AnimatorSet animatorSet = this.finishAnimationSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = this.finishBtnWidth;
        } else {
            iRoundToInt = this.finishBtnWidth;
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            i = 0;
            i2 = this.randomBtnMarginRight;
        } else {
            f = 1.0f;
            i = this.randomBtnMarginRight;
            i2 = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iRoundToInt, iRoundToInt2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS233S0100000_51(this, 3));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.editSendBtn, (Property<View, Float>) View.ALPHA, f, f2);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS233S0100000_51(this, 4));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(new LinearInterpolator());
        animatorSet2.setDuration(250L);
        animatorSet2.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, valueAnimatorOfInt2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.1Gps
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                View view3;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (view3 = this.editSendBtn) != null) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                View view3;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (view3 = this.editSendBtn) != null) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                View view3;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (view3 = this.editSendBtn) != null) {
                    view3.setVisibility(0);
                }
            }
        });
        this.finishAnimationSet = animatorSet2;
        animatorSet2.start();
    }

    public final void logDanmuEmojiTech(C2348651Gpw danmuEmojiMob) {
        Intrinsics.checkNotNullParameter(danmuEmojiMob, "danmuEmojiMob");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String str = danmuEmojiMob.LIZ;
        if (str != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI(Scene.SCENE_SERVICE, str);
        }
        Integer num = danmuEmojiMob.LIZIZ;
        if (num != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIL(num.intValue(), "status");
        }
        String str2 = danmuEmojiMob.LIZJ;
        if (str2 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("error_stage", str2);
        }
        String str3 = danmuEmojiMob.LIZLLL;
        if (str3 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("error_code", str3);
        }
        Long l = danmuEmojiMob.LJ;
        if (l != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l.longValue(), "valid_content_duration");
        }
        Long l2 = danmuEmojiMob.LJFF;
        if (l2 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l2.longValue(), "create_image_duration");
        }
        Long l3 = danmuEmojiMob.LJI;
        if (l3 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l3.longValue(), "check_md5_duration");
        }
        Long l4 = danmuEmojiMob.LJII;
        if (l4 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l4.longValue(), "upload_duration");
        }
        Long l5 = danmuEmojiMob.LJIIIIZZ;
        if (l5 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l5.longValue(), "create_emoticon_duration");
        }
        Long l6 = danmuEmojiMob.LJIIIZ;
        if (l6 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l6.longValue(), "send_emotion_duration");
        }
        Long l7 = danmuEmojiMob.LJIIJ;
        if (l7 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l7.longValue(), "whole_duration");
        }
        Long l8 = danmuEmojiMob.LJIIJJI;
        if (l8 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l8.longValue(), "req_duration");
        }
        C1866710yZG.LJFF("im_damu_emoji_tech", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
        danmuEmojiMob.LIZ = null;
        danmuEmojiMob.LIZIZ = null;
        danmuEmojiMob.LIZJ = null;
        danmuEmojiMob.LIZLLL = null;
        danmuEmojiMob.LJ = null;
        danmuEmojiMob.LJFF = null;
        danmuEmojiMob.LJI = null;
        danmuEmojiMob.LJII = null;
        danmuEmojiMob.LJIIIIZZ = null;
        danmuEmojiMob.LJIIIZ = null;
        danmuEmojiMob.LJIIJ = null;
        danmuEmojiMob.LJIIL = null;
    }

    public final void sendEmoji(String str) {
        if (this.isSendingEmoji) {
            DanmuEmojiUtil.LJIIL("isSendingEmoji = true， can not send again, return");
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(context())) {
            DuxToast.showText(context(), CommonExtKt.LJIIJJI(R.string.__res_0x7f110466));
            return;
        }
        if (isDisableSendEmoji()) {
            UIUtils.displayToast(context(), R.string.__res_0x7f113ead);
            return;
        }
        logEditBulletComment(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.danmuEmojiMob.LJIIL = Long.valueOf(jCurrentTimeMillis);
        this.danmuEmojiMob.LIZ = "generation";
        String validDanmuText = getValidDanmuText();
        checkInput(validDanmuText, new ALambdaS31S1100100_51(this, jCurrentTimeMillis, validDanmuText, 1));
    }

    public final void showLoadingToast(String tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        Context contextLJ = C1740710vI2.LJ();
        if (contextLJ == null && (contextLJ = getContext()) == null) {
            contextLJ = C1740710vI2.LIZJ();
        }
        View viewInflate = LayoutInflater.from(contextLJ).inflate(R.layout.__res_0x7f0d0c5d, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(contextLJ, viewInflate);
        this.popupToast = popupToast;
        popupToast.allowClickable();
        PopupToast popupToast2 = this.popupToast;
        if (popupToast2 != null) {
            popupToast2.LIZ();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (textView != null) {
            textView.setText(tip);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2476));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        float f = 44;
        ViewExtensionsKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        PopupToast popupToast3 = this.popupToast;
        if (popupToast3 != null) {
            popupToast3.showToast();
        }
    }

    public final void initDanmuEmojiAnimateView(int i, int i2) {
        if (this.danmuEmojiAnimateView == null) {
            this.danmuEmojiAnimateView = new DanmuEmojiAnimateView(context(), null, 6);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, i2);
            marginLayoutParams.topMargin = StatusBarUtils.getStatusBarHeight(context());
            DanmuEmojiAnimateView danmuEmojiAnimateView = this.danmuEmojiAnimateView;
            if (danmuEmojiAnimateView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(danmuEmojiAnimateView, marginLayoutParams);
            }
            FrameLayout frameLayout = this.rootContainer;
            if (frameLayout != null) {
                frameLayout.addView(this.danmuEmojiAnimateView);
            }
        }
    }

    public final void checkLength(EditText editText, int i) {
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text.length() > i) {
            C1745020vOz.LIZJ(context(), CommonExtKt.LJIIL(R.string.__res_0x7f114117, String.valueOf(i)), 12);
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            editText.setText(strSubstring);
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    public final void initDanmuEmojiAnimateViewOpt(int i, int i2) {
        int iRoundToInt;
        if (this.danmuEmojiAnimateView == null) {
            this.danmuEmojiAnimateView = new DanmuEmojiAnimateView(context(), null, 6);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.gravity = 80;
            View view = this.bottomDialogView;
            if (view != null) {
                iRoundToInt = view.getHeight();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 308, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams.bottomMargin = iRoundToInt;
            DanmuEmojiAnimateView danmuEmojiAnimateView = this.danmuEmojiAnimateView;
            if (danmuEmojiAnimateView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(danmuEmojiAnimateView, layoutParams);
            }
            FrameLayout frameLayout = this.rootContainer;
            if (frameLayout != null) {
                frameLayout.addView(this.danmuEmojiAnimateView);
            }
        }
    }

    public final void checkInput(String str, Function1<? super Boolean, Unit> wordCheckCallback) {
        Intrinsics.checkNotNullParameter(wordCheckCallback, "wordCheckCallback");
        if (str != null && str.length() != 0) {
            Boolean bool = this.inputWordCheckMap.get(str);
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                wordCheckCallback.invoke(Boolean.valueOf(zBooleanValue));
                int i = DanmuEmojiUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has checked, result: ");
                sb.append(zBooleanValue);
                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                return;
            }
            List<String> randomTextList = getRandomTextList();
            if (randomTextList != null && randomTextList.contains(str)) {
                wordCheckCallback.invoke(Boolean.TRUE);
                DanmuEmojiUtil.LJIIL("randomTextList contains");
                return;
            }
            List<String> danmuDefaultTextList = getDanmuDefaultTextList();
            if (danmuDefaultTextList != null && danmuDefaultTextList.contains(str)) {
                wordCheckCallback.invoke(Boolean.TRUE);
                DanmuEmojiUtil.LJIIL("danmuDefaultTextList contains");
                return;
            } else {
                if (!NetworkUtils.isNetworkAvailable(context())) {
                    wordCheckCallback.invoke(Boolean.FALSE);
                    DanmuEmojiUtil.LJIIL("no network");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2348651Gpw c2348651Gpw = new C2348651Gpw("dirty_word_check", 8190);
                Disposable disposableSubscribe = EmojiServiceProxy.get().LJJIZ(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS8S1300100_51(this, (DanmuEmojiEditDialog) str, (String) wordCheckCallback, (Function1<? super Boolean, Unit>) c2348651Gpw, (C2348651Gpw) jCurrentTimeMillis, 1L), 33), new AConsumerS138S0100000_51((Function1) new ALambdaS30S0300100_51(jCurrentTimeMillis, (long) this, (DanmuEmojiEditDialog) wordCheckCallback, (Function1<? super Boolean, Unit>) c2348651Gpw, (C2348651Gpw) 0), 33));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                bindLifecycle(disposableSubscribe);
                return;
            }
        }
        wordCheckCallback.invoke(Boolean.FALSE);
        DanmuEmojiUtil.LJIIL("checkWord is empty");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String url;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Object objCreateFailure2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        Conversation conversationLJII;
        String strLJIIJJI;
        StretchImage backgroundImage;
        String strLJIIJJI2;
        String strLJIIJJI3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context(), 0, false);
        this.danmuRVLayoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.danmuRV;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.danmuRV;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ut
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    int size;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i == 0) {
                        outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                    List<BackgroundImage> backgroundImageList = this.a.getBackgroundImageList();
                    if (backgroundImageList != null) {
                        size = backgroundImageList.size();
                    } else {
                        size = 0;
                    }
                    if (i == size - 1) {
                        outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                    float f = -1;
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            });
        }
        DanmuEmojiListAdapter danmuEmojiListAdapter = getDanmuEmojiListAdapter();
        List<BackgroundImage> backgroundImageList = getBackgroundImageList();
        if (backgroundImageList == null) {
            danmuEmojiListAdapter.getClass();
        } else {
            ((List) danmuEmojiListAdapter.b.getValue()).clear();
            ((List) danmuEmojiListAdapter.b.getValue()).addAll(backgroundImageList);
        }
        List<BackgroundImage> backgroundImageList2 = getBackgroundImageList();
        if (backgroundImageList2 != null) {
            Iterator<BackgroundImage> it = backgroundImageList2.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it.next().getId(), this.styleId)) {
                    if (i > 0) {
                        DanmuEmojiListAdapter danmuEmojiListAdapter2 = getDanmuEmojiListAdapter();
                        danmuEmojiListAdapter2.c = i;
                        danmuEmojiListAdapter2.d = false;
                        smoothScrollToCenter(i);
                    }
                } else {
                    i++;
                }
            }
        }
        RecyclerView recyclerView3 = this.danmuRV;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(getDanmuEmojiListAdapter());
        }
        DmtEditText dmtEditText = this.danmuEditView;
        if (dmtEditText != null) {
            dmtEditText.setEnableParseEmoji(false);
        }
        DmtEditText dmtEditText2 = this.danmuEditView;
        if (dmtEditText2 != null) {
            DanmuEmoji danmuEmojiConfig = getDanmuEmojiConfig();
            if (danmuEmojiConfig == null || (strLJIIJJI3 = danmuEmojiConfig.getPlaceholderText()) == null) {
                strLJIIJJI3 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113e3f);
            }
            dmtEditText2.setHint(strLJIIJJI3);
        }
        DmtEditText dmtEditText3 = this.danmuEditView;
        if (dmtEditText3 != null) {
            dmtEditText3.addTextChangedListener(this.textWatcher);
        }
        DmtEditText dmtEditText4 = this.danmuEditView;
        if (dmtEditText4 != null) {
            dmtEditText4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0vFt
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    if (z) {
                        DanmuEmojiEditDialog danmuEmojiEditDialog = this.a;
                        if (danmuEmojiEditDialog.keyBoardViewModelState == KeyBoardViewModelState.INIT) {
                            danmuEmojiEditDialog.keyBoardViewModelState = KeyBoardViewModelState.ADD;
                            FragmentActivity activity = danmuEmojiEditDialog.getActivity();
                            if (activity != null) {
                                C1734520v83.LIZ(activity).Yk1();
                            }
                        }
                    }
                }
            });
        }
        DmtEditText dmtEditText5 = this.danmuEditView;
        if (dmtEditText5 != null) {
            dmtEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JV
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    if (i2 == 4) {
                        DanmuEmojiUtil.LJIIL("IME_ACTION_GO");
                        this.a.sendEmoji("click_inputbox_to_send");
                        return true;
                    }
                    return false;
                }
            });
        }
        ImageButton imageButton = this.danmuRandomIV;
        if (imageButton != null) {
            C1720800ulv.LIZIZ(imageButton);
            ViewExtensionsKt.expandTouchArea(imageButton, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ImageButton imageButton2 = this.danmuRandomIV;
        if (imageButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton2, new ACListenerS16S0200000_2(imageButton2, this, 651));
        }
        DuxTextView duxTextView = this.danmuSendBtn;
        if (duxTextView != null) {
            DanmuEmoji danmuEmojiConfig2 = getDanmuEmojiConfig();
            if (danmuEmojiConfig2 == null || (strLJIIJJI2 = danmuEmojiConfig2.getButtonText()) == null) {
                strLJIIJJI2 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113e40);
            }
            duxTextView.setText(strLJIIJJI2);
        }
        DuxTextView duxTextView2 = this.danmuSendBtn;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, this, 652));
        }
        DuxTextView duxTextView3 = this.danmuSendBtn;
        if (duxTextView3 != null) {
            C1720800ulv.LIZIZ(duxTextView3);
            ViewExtensionsKt.expandTouchArea(duxTextView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (DanmuEmojiSetting.LIZ().getCloseBtnStyle() == 0) {
            ImageView imageView = this.closeIV;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082724);
            }
        } else {
            ImageView imageView2 = this.closeIV;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f082726);
            }
        }
        ImageView imageView3 = this.closeIV;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS16S0200000_2(imageView3, this, 653));
        }
        View view2 = this.editSendBtn;
        if (view2 != null) {
            C1720800ulv.LIZIZ(view2);
            ViewExtensionsKt.expandTouchArea(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view3 = this.editSendBtn;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 654));
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
        SimpleDraweeView simpleDraweeView = this.dialogBgImageView;
        DanmuEmojiResManager danmuEmojiResManager = DanmuEmojiResManager.LIZ;
        DanmuEmoji danmuEmojiConfig3 = getDanmuEmojiConfig();
        if (danmuEmojiConfig3 != null && (backgroundImage = danmuEmojiConfig3.getBackgroundImage()) != null) {
            url = backgroundImage.getUrl();
        } else {
            url = null;
        }
        danmuEmojiResManager.getClass();
        String strLIZIZ = DanmuEmojiResManager.LIZIZ(url);
        InterfaceC1877430yqY interfaceC1877430yqY = new InterfaceC1877430yqY() { // from class: X.0lzS
            @Override // X.InterfaceC1877430yqY
            public final void onNewResult(NinePatchDrawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                DanmuEmojiUtil.LJIIL("loadBg success");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJJJI("bg_img", null, 1, Long.valueOf(jCurrentTimeMillis2));
            }

            @Override // X.InterfaceC1877430yqY
            public final void onFail(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                int i2 = DanmuEmojiUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadBg ");
                sb.append(error);
                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJJJI("bg_img", error, 0, Long.valueOf(jCurrentTimeMillis2));
            }
        };
        imFrescoHelper.getClass();
        ImFrescoHelper.LJJIJIIJIL(simpleDraweeView, strLIZIZ, "im_danmu_emoji_bg_img", interfaceC1877430yqY);
        DuxTextView duxTextView4 = this.titleTV;
        if (duxTextView4 != null) {
            DanmuEmoji danmuEmojiConfig4 = getDanmuEmojiConfig();
            if (danmuEmojiConfig4 == null || (strLJIIJJI = danmuEmojiConfig4.getTitle()) == null) {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113e42);
            }
            duxTextView4.setText(strLJIIJJI);
        }
        DuxTextView duxTextView5 = this.titleTV;
        if (duxTextView5 != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(DanmuEmojiSetting.LIZ().getTitleColor());
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.danmuemojipage.dan3", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF5EA");
            }
            duxTextView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        if (getDanmuEmojiOptSetting().getEnableFontOpt()) {
            DuxTextView duxTextView6 = this.titleTV;
            if (duxTextView6 != null) {
                Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context(), "DouyinSansBold.otf", "dux_typeface");
                if (fontSync == null) {
                    fontSync = Typeface.DEFAULT;
                }
                duxTextView6.setTypeface(fontSync);
            }
        } else {
            DuxFontHelper.INSTANCE.getFont(context(), "DouyinSansBold.otf", new DuxFontHelper.Callback() { // from class: X.1Gpt
                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onFailed(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    int i2 = DanmuEmojiUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get font failed ");
                    sb2.append(e.getMessage());
                    DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onSuccess(Typeface result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    DanmuEmojiUtil.LJIIL("get font success");
                    DuxTextView duxTextView7 = this.LIZ.titleTV;
                    if (duxTextView7 != null) {
                        duxTextView7.setTypeface(result);
                    }
                }
            }, "dux_typeface", 6000L);
        }
        View view4 = this.editDanmuContainer;
        if (view4 != null) {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(DanmuEmojiSetting.LIZ().getInputBGColor());
                objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb2)));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.danmuemojipage.dan3", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            Integer num2 = (Integer) objCreateFailure2;
            if (num2 != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = num2.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
            }
            view4.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        }
        logEnterBulletComment();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8h);
        this.rewardTips = viewGroup;
        if (viewGroup != null && (conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId)) != null) {
            long jLongValue = Long.valueOf(conversationLJII.getConversationShortId()).longValue();
            String str = this.enterFrom;
            if (str == null) {
                str = "";
            }
            C2321691FnY c2321691FnY = new C2321691FnY(viewGroup, "bullet_comment", str);
            this.rewardTipWidget = c2321691FnY;
            c2321691FnY.LIZ(jLongValue, null);
        }
        if (getDanmuEmojiOptSetting().getEnableKeyBoardOpt()) {
            initFakePopUpWindow();
        }
    }

    public final void sendEmoji(final Emoji emoji, final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        this.needShowLoading = false;
        PopupToast popupToast = this.popupToast;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEmoji, needShowLoading = false, popupToast is null: ");
        if (this.popupToast == null) {
            z = true;
        }
        sb.append(z);
        sb.append(", dismiss, localPath: ");
        sb.append(str);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        if (emoji == null) {
            DuxToast.showText(context(), CommonExtKt.LJIIJJI(R.string.__res_0x7f110466));
            DanmuEmojiUtil.LJIIL("emoji is null");
        } else {
            EventBusWrapper.post(new C0USW(true));
            new C2348771Gq8(context(), new InterfaceC2348781Gq9() { // from class: X.0vAH
                /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
                @Override // X.InterfaceC2348781Gq9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void sendMsg() {
                    /*
                        Method dump skipped, instructions count: 348
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1735900vAH.sendMsg():void");
                }
            }).sendMsg();
        }
    }

    public final C2302141Ex7 generateDanmuEmojiBitmapModel(NinePatchDrawable ninePatchDrawable, BackgroundImage backgroundImage, String str) throws Throwable {
        int iHashCode;
        int i = DanmuEmojiUtil.LIZ;
        Context context = context();
        danmuEmojiMaxWidth();
        Bitmap bitmapLJII = DanmuEmojiUtil.LJII(ninePatchDrawable, backgroundImage, str, context, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSaveRootPath());
        sb.append('/');
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        saveBitmapToPath(bitmapLJII, strRelease, Bitmap.CompressFormat.PNG, 100);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("generateDanmuEmojiBitmapModel, savePath: ");
        sb2.append(strRelease);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
        C2302141Ex7 c2302141Ex7 = new C2302141Ex7(bitmapLJII.getWidth(), bitmapLJII.getHeight(), strRelease, str);
        try {
            if (!bitmapLJII.isRecycled()) {
                bitmapLJII.recycle();
                return c2302141Ex7;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.danmuemojipage.dan3", "gedan1embitmod", "java/lang/Exception", ProfileManager.VERSION);
            DanmuEmojiUtil.LIZLLL(e);
        }
        return c2302141Ex7;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getDanmuEmojiOptSetting().getEnableKeyBoardOpt()) {
            i = R.layout.__res_0x7f0d1762;
        } else {
            i = R.layout.__res_0x7f0d1761;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        this.closeIV = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cjk);
        this.titleTV = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vz6);
        this.editDanmuContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfs);
        this.danmuRV = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fok);
        this.danmuEditView = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hft);
        this.danmuRandomIV = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vcm);
        this.danmuSendBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xr7);
        this.editSendBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hhm);
        this.dialogBgImageView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f11);
        this.bottomPlaceHolder = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_z_res_0x7f0a12c1);
        this.contentContainer = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void uploadDanmuEmoji(String str, final String str2, final Function2<? super Emoji, ? super String, Unit> function2, final Function1<? super String, Unit> function1) {
        String url;
        StretchImage staticBackground;
        this.danmuEmojiMob.LIZ = str;
        final BackgroundImage backgroundImageLLLLIL = getDanmuEmojiListAdapter().LLLLIL();
        DanmuEmojiResManager danmuEmojiResManager = DanmuEmojiResManager.LIZ;
        if (backgroundImageLLLLIL != null && (staticBackground = backgroundImageLLLLIL.getStaticBackground()) != null) {
            url = staticBackground.getUrl();
        } else {
            url = null;
        }
        danmuEmojiResManager.getClass();
        String strLIZIZ = DanmuEmojiResManager.LIZIZ(url);
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
        InterfaceC1877430yqY interfaceC1877430yqY = new InterfaceC1877430yqY() { // from class: X.1Gpv
            @Override // X.InterfaceC1877430yqY
            public final void onNewResult(final NinePatchDrawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                DanmuEmojiUtil.LJIIL("staticBackground load success");
                long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                String str3 = C1848800y6N.LIZ;
                C1848800y6N.LJJJI("emoji_bg_img", null, 1, Long.valueOf(jCurrentTimeMillis));
                final DanmuEmojiEditDialog danmuEmojiEditDialog = this;
                final BackgroundImage backgroundImage = backgroundImageLLLLIL;
                final String str4 = str2;
                final Ref.LongRef longRef2 = longRef;
                final Function2<Emoji, String, Unit> function22 = function2;
                final Function1<String, Unit> function12 = function1;
                Task.call(new Callable() { // from class: X.1Gpu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str5 = "";
                        try {
                            final C2302141Ex7 c2302141Ex7GenerateDanmuEmojiBitmapModel = danmuEmojiEditDialog.generateDanmuEmojiBitmapModel(drawable, backgroundImage, str4);
                            danmuEmojiEditDialog.danmuEmojiMob.LJFF = Long.valueOf(System.currentTimeMillis() - longRef2.element);
                            longRef2.element = System.currentTimeMillis();
                            EmojiServiceProxy.get().LJIILLIIL();
                            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
                            final String strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(c2302141Ex7GenerateDanmuEmojiBitmapModel.LIZJ);
                            int i = DanmuEmojiUtil.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("generateMd5ByPath: ");
                            sb.append(strLIZLLL);
                            DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                            if (strLIZLLL != null && strLIZLLL.length() > 0) {
                                EmojiServiceProxy.get().LJIILLIIL();
                                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(strLIZLLL);
                                final DanmuEmojiEditDialog danmuEmojiEditDialog2 = danmuEmojiEditDialog;
                                final Ref.LongRef longRef3 = longRef2;
                                final Function2<Emoji, String, Unit> function23 = function22;
                                final Function1<String, Unit> function13 = function12;
                                c1741480vJH.LJIIJJI("danmaku_emoji", listMutableListOf, new Function1<Map<String, ? extends Emoji>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog$uploadDanmuEmoji$1$onNewResult$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Emoji> map) {
                                        Emoji emoji;
                                        Map<String, ? extends Emoji> map2 = map;
                                        danmuEmojiEditDialog2.danmuEmojiMob.LJI = Long.valueOf(System.currentTimeMillis() - longRef3.element);
                                        if (map2 != null && (emoji = map2.get(strLIZLLL)) != null) {
                                            function23.invoke(emoji, c2302141Ex7GenerateDanmuEmojiBitmapModel.LIZJ);
                                        } else {
                                            danmuEmojiEditDialog2.uploadEmojiImage(c2302141Ex7GenerateDanmuEmojiBitmapModel, strLIZLLL, function23, function13);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                DanmuEmojiEditDialog danmuEmojiEditDialog3 = danmuEmojiEditDialog;
                                if (strLIZLLL == null) {
                                    strLIZLLL = "";
                                }
                                danmuEmojiEditDialog3.uploadEmojiImage(c2302141Ex7GenerateDanmuEmojiBitmapModel, strLIZLLL, function22, function12);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.danmuemojipage.DanmuEmojiEditDialog$uploadDanmuEmoji$1$onNewResult$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            Function1<String, Unit> function14 = function12;
                            String message = th.getMessage();
                            if (message != null) {
                                str5 = message;
                            }
                            function14.invoke(str5);
                        }
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getIOExecutor());
            }

            @Override // X.InterfaceC1877430yqY
            public final void onFail(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                String str3 = C1848800y6N.LIZ;
                C1848800y6N.LJJJI("emoji_bg_img", error, 0, Long.valueOf(jCurrentTimeMillis));
                function1.invoke(error);
                this.danmuEmojiMob.LJFF = Long.valueOf(System.currentTimeMillis() - longRef.element);
                DanmuEmojiEditDialog danmuEmojiEditDialog = this;
                C2348651Gpw c2348651Gpw = danmuEmojiEditDialog.danmuEmojiMob;
                c2348651Gpw.LIZIZ = 0;
                c2348651Gpw.LIZJ = "create_image";
                c2348651Gpw.LIZLLL = error;
                danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
            }
        };
        imFrescoHelper.getClass();
        ImFrescoHelper.LJJIJIIJIL(null, strLIZIZ, "im_danmu_emoji_emoji_bg_img", interfaceC1877430yqY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void saveBitmapToPath(android.graphics.Bitmap r10, java.lang.String r11, android.graphics.Bitmap.CompressFormat r12, int r13) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "sabittpat"
            java.lang.String r3 = "c.s.a.u.aw.i.bu.danmuemojipage.dan3"
            java.lang.String r0 = "bmp"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r8 = 0
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L95
            r7.<init>(r11)     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L95
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
            r10.compress(r12, r13, r1)     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
            r1.flush()     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
            r1.close()     // Catch: java.io.IOException -> L2a
            goto L33
        L2a:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
        L33:
            r7.close()     // Catch: java.io.IOException -> L37
            goto L41
        L37:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
            return
        L41:
            return
        L42:
            r2 = move-exception
            goto L87
        L44:
            r0 = move-exception
            goto L48
        L46:
            r0 = move-exception
            r8 = r1
        L48:
            r1 = r8
            r8 = r7
            goto L4d
        L4b:
            r0 = move-exception
            r1 = r8
        L4d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L72
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r0)     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L62
            r1.close()     // Catch: java.io.IOException -> L59
            goto L62
        L59:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
        L62:
            if (r8 == 0) goto L71
            r8.close()     // Catch: java.io.IOException -> L68
            return
        L68:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
        L71:
            return
        L72:
            r2 = move-exception
            r7 = r8
            goto L76
        L75:
            r2 = move-exception
        L76:
            if (r1 == 0) goto L85
            r1.close()     // Catch: java.io.IOException -> L7c
            goto L85
        L7c:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
        L85:
            if (r7 == 0) goto L96
        L87:
            r7.close()     // Catch: java.io.IOException -> L8b
            throw r2
        L8b:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZLLL(r1)
            throw r2
        L95:
            r2 = move-exception
        L96:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog.saveBitmapToPath(android.graphics.Bitmap, java.lang.String, android.graphics.Bitmap$CompressFormat, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uploadEmojiImage(final C2302141Ex7 c2302141Ex7, final String str, final Function2<? super Emoji, ? super String, Unit> function2, final Function1<? super String, Unit> function1) {
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadEmojiImage: ");
        sb.append(c2302141Ex7);
        sb.append(", hash: ");
        sb.append(str);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final String path = c2302141Ex7.LIZJ;
        int retryCountUploadEmoji = DanmuEmojiSetting.LIZ().getRetryCountUploadEmoji();
        long retryUploadDelay = DanmuEmojiSetting.LIZ().getRetryUploadDelay();
        final boolean z = false;
        Intrinsics.checkNotNullParameter(path, "path");
        final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        Task.call(new Callable() { // from class: X.0vC9
            /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r3
              0x002c: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:3:0x0004, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws java.security.NoSuchAlgorithmException {
                /*
                    r4 = this;
                    java.lang.String r3 = r1
                    boolean r0 = r2
                    if (r0 == 0) goto L2c
                    r0 = 1
                    java.lang.String r3 = X.C1745420vPd.LJIIL(r3, r0)
                    java.lang.String r0 = "getCompressFileName(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                    java.lang.String r2 = r1
                    int r1 = r3
                    int r0 = r4
                    int r1 = X.C1745420vPd.LIZLLL(r1, r0, r2, r3)
                    r0 = 2
                    if (r1 != r0) goto L2c
                    io.reactivex.subjects.BehaviorSubject<java.lang.String> r2 = r5
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "compress error"
                    r1.<init>(r0)
                    r2.onError(r1)
                L29:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L2c:
                    X.0vC8 r1 = new X.0vC8
                    io.reactivex.subjects.BehaviorSubject<java.lang.String> r0 = r5
                    r1.<init>()
                    X.C527190KfC.LIZLLL(r3, r1)
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1737060vC9.call():java.lang.Object");
            }
        }, ImThreadManager.LIZ());
        Observable<T> observableRetryWhen = behaviorSubjectCreate.retryWhen(new C2244851Cmu(retryCountUploadEmoji, retryUploadDelay));
        Intrinsics.checkNotNullExpressionValue(observableRetryWhen, "retryWhen(...)");
        Disposable disposableSubscribe = observableRetryWhen.observeOn(Schedulers.io()).onErrorResumeNext(new AFunctionS482S0100000_51((Function1) new ALambdaS273S0300000_51((Function1) function1, (Function1<? super String, Unit>) this, (DanmuEmojiEditDialog) longRef, (Ref.LongRef) 7), 13)).flatMap(new AFunctionS482S0100000_51((Function1) new Function1<String, ObservableSource<? extends C806502yi>>() { // from class: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog.uploadEmojiImage.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object, java.lang.String] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends C806502yi> invoke(String str2) {
                String it = str2;
                Intrinsics.checkNotNullParameter(it, "it");
                objectRef.element = it;
                this.danmuEmojiMob.LJII = Long.valueOf(System.currentTimeMillis() - longRef.element);
                longRef.element = System.currentTimeMillis();
                int i2 = DanmuEmojiUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadEmojiImage success，uri: ");
                sb2.append(objectRef.element);
                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
                IEmojiService iEmojiService = EmojiServiceProxy.get();
                C2302141Ex7 c2302141Ex72 = c2302141Ex7;
                return iEmojiService.uploadEmoji(new C390301Ww(CollectionsKt__CollectionsKt.mutableListOf(new C1739580vGD(it, 22, c2302141Ex72.LIZLLL, "png", c2302141Ex72.LIZ, c2302141Ex72.LIZIZ, str, "danmaku")), true));
            }
        }, 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C806502yi, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog.uploadEmojiImage.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C806502yi c806502yi) {
                Emoji emoji;
                C806502yi c806502yi2 = c806502yi;
                DanmuEmojiEditDialog.this.danmuEmojiMob.LJIIIIZZ = Long.valueOf(System.currentTimeMillis() - longRef.element);
                int i2 = DanmuEmojiUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stickers size: ");
                Map<String, Emoji> mapLIZ = c806502yi2.LIZ();
                Integer numValueOf = null;
                if (mapLIZ != null) {
                    numValueOf = Integer.valueOf(mapLIZ.size());
                }
                sb2.append(numValueOf);
                sb2.append(", uri: ");
                sb2.append(objectRef.element);
                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
                Map<String, Emoji> mapLIZ2 = c806502yi2.LIZ();
                if (mapLIZ2 != null && (emoji = mapLIZ2.get(objectRef.element)) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("upload sticker success, emoji id: ");
                    sb3.append(emoji.getId());
                    DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb3));
                    function2.invoke(emoji, c2302141Ex7.LIZJ);
                } else {
                    function1.invoke("upload failed: no emoji");
                }
                return Unit.INSTANCE;
            }
        }, 33), new AConsumerS138S0100000_51((Function1) new ALambdaS273S0300000_51((Function1) function1, (Function1<? super String, Unit>) this, (DanmuEmojiEditDialog) longRef, (Ref.LongRef) 8), 33));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bindLifecycle(disposableSubscribe);
    }
}
