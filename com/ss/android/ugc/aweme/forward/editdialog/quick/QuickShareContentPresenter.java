package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C0WV8;
import X.C1656140t5d;
import X.C1677660teL;
import X.C2238281CcJ;
import X.C2238381CcT;
import X.C2238431CcY;
import X.C2238531Cci;
import X.C2279108pe;
import X.C763260Tq5;
import X.InterfaceC1186190gre;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186170grc;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareContentPresenter;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogState;
import com.ss.android.ugc.aweme.forward.view.EmojiPanelView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class QuickShareContentPresenter extends C2238531Cci {
    public static int q;
    public FrameLayout g;
    public View h;
    public IEmojiChoosePanel i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public EmojiPanelView f10252m;
    public ViewTreeObserverOnGlobalLayoutListenerC1186170grc n;
    public boolean o;
    public boolean p = true;

    @Override // X.C2238531Cci
    public final void unBind() {
        Activity activity;
        ViewTreeObserverOnGlobalLayoutListenerC1186170grc viewTreeObserverOnGlobalLayoutListenerC1186170grc = this.n;
        if (viewTreeObserverOnGlobalLayoutListenerC1186170grc != null) {
            viewTreeObserverOnGlobalLayoutListenerC1186170grc.e = 0;
            viewTreeObserverOnGlobalLayoutListenerC1186170grc.d = false;
            QmiHandler.removeMessages2(viewTreeObserverOnGlobalLayoutListenerC1186170grc.g, viewTreeObserverOnGlobalLayoutListenerC1186170grc.i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1186170grc.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1186170grc);
            Context context = viewTreeObserverOnGlobalLayoutListenerC1186170grc.a;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1186170grc);
            }
        }
        C1677660teL.LIZ("qsd", "unBind");
    }

    public final void V() {
        MutableLiveData<ContentState> mutableLiveData;
        Function0<? extends EditText> function0;
        EditText editTextInvoke;
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (function0 = c2238431CcY.g) != null && (editTextInvoke = function0.invoke()) != null) {
            KeyboardUtils.dismissKeyboard(editTextInvoke);
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(4);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 98));
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.start();
        }
        C2238431CcY c2238431CcY2 = this.f;
        if (c2238431CcY2 != null && (mutableLiveData = c2238431CcY2.e) != null) {
            mutableLiveData.postValue(ContentState.NOTHING);
        }
    }

    public final void U(int i) {
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<ContentState> mutableLiveData;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.height = i;
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            C2238431CcY c2238431CcY = this.f;
            if (c2238431CcY != null && (mutableLiveData = c2238431CcY.e) != null) {
                mutableLiveData.postValue(ContentState.KEYBOARD);
            }
        }
    }

    @Override // X.C2238531Cci
    public final void observeVM(Fragment fragment) {
        MutableLiveData<DialogState> mutableLiveData;
        MutableLiveData<C2238381CcT> mutableLiveData2;
        MutableLiveData<C2238281CcJ> mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (mutableLiveData3 = c2238431CcY.d) != null) {
            mutableLiveData3.observe(fragment, new C2279108pe(new ALambdaS932S0100000_48(this, 140)));
        }
        C2238431CcY c2238431CcY2 = this.f;
        if (c2238431CcY2 != null && (mutableLiveData2 = c2238431CcY2.f) != null) {
            mutableLiveData2.observe(fragment, new C2279108pe(new ALambdaS932S0100000_48(this, 141)));
        }
        C2238431CcY c2238431CcY3 = this.f;
        if (c2238431CcY3 != null && (mutableLiveData = c2238431CcY3.a) != null) {
            mutableLiveData.observe(fragment, new C2279108pe(new ALambdaS932S0100000_48(this, 142)));
        }
    }

    @Override // X.C2238531Cci
    public final void initView(View rootView) {
        EditText editTextInvoke;
        View viewFindViewById;
        EmojiPanelView emojiPanelView;
        View view;
        C1656140t5d c1656140t5d;
        C763260Tq5 c763260Tq5;
        Function0<? extends EditText> function0;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hl9);
        C2238431CcY c2238431CcY = this.f;
        View view2 = null;
        if (c2238431CcY != null && (function0 = c2238431CcY.g) != null) {
            editTextInvoke = function0.invoke();
        } else {
            editTextInvoke = null;
        }
        this.f10252m = new EmojiPanelView(editTextInvoke, AFLambdaS381S0000000_23.get$arr$(216));
        int keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
        int i = q;
        if (i > 0) {
            keyBoardHeightInPx = i;
        }
        if (keyBoardHeightInPx > 0 && (c1656140t5d = this.c) != null && (c763260Tq5 = c1656140t5d.b) != null && c763260Tq5.LJIIJJI) {
            U(keyBoardHeightInPx);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null && (emojiPanelView = this.f10252m) != null) {
            EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(3);
            emojiChooseParamsBuild.buildSmallEmojis();
            emojiChooseParamsBuild.setLightDarkMode(true);
            emojiChooseParamsBuild.setLandscape(false);
            EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
            emojiChooseParams.enableSmallEmojiSendBtn = false;
            emojiChooseParams.isEnableEmojiTabLayout = false;
            emojiChooseParams.canModifyDarkColor = true;
            EmojiChooseParams emojiChooseParamsBuild2 = emojiChooseParamsBuild.build();
            emojiChooseParamsBuild2.showLastEmoji = true;
            IEmojiChoosePanel emojiChoosePanel = EmojiServiceProxy.get().getEmojiChoosePanel(7, emojiPanelView, frameLayout, emojiChooseParamsBuild2);
            this.i = emojiChoosePanel;
            if (emojiChoosePanel != null) {
                view = emojiChoosePanel.getView();
            } else {
                view = null;
            }
            this.h = view;
            if (view != null) {
                view.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 != null) {
                IEmojiChoosePanel iEmojiChoosePanel = this.i;
                if (iEmojiChoosePanel != null) {
                    view2 = iEmojiChoosePanel.getView();
                }
                frameLayout2.addView(view2);
            }
        }
        Activity activityLIZ = C0WV8.LIZ(this.d);
        if (activityLIZ != null && (viewFindViewById = activityLIZ.findViewById(android.R.id.content)) != null) {
            ViewTreeObserverOnGlobalLayoutListenerC1186170grc viewTreeObserverOnGlobalLayoutListenerC1186170grc = new ViewTreeObserverOnGlobalLayoutListenerC1186170grc(activityLIZ, viewFindViewById);
            viewTreeObserverOnGlobalLayoutListenerC1186170grc.h = new InterfaceC1186190gre() { // from class: X.1CcZ
                @Override // X.InterfaceC1186190gre
                public final void onClosed() {
                    QuickShareContentPresenter quickShareContentPresenter = this.LIZ;
                    if (quickShareContentPresenter.p) {
                        quickShareContentPresenter.o = true;
                    }
                    quickShareContentPresenter.k = false;
                    if (!quickShareContentPresenter.l) {
                        quickShareContentPresenter.V();
                    }
                }

                @Override // X.InterfaceC1186190gre
                public final void onOpened(int i2) {
                    QuickShareContentPresenter quickShareContentPresenter = this.LIZ;
                    quickShareContentPresenter.o = false;
                    if (i2 > 0) {
                        quickShareContentPresenter.j = i2;
                        QuickShareContentPresenter.q = i2;
                        quickShareContentPresenter.k = true;
                        quickShareContentPresenter.l = false;
                        quickShareContentPresenter.U(i2);
                    }
                }
            };
            this.n = viewTreeObserverOnGlobalLayoutListenerC1186170grc;
            final ViewTreeObserverOnGlobalLayoutListenerC1186170grc viewTreeObserverOnGlobalLayoutListenerC1186170grc2 = this.n;
            if (viewTreeObserverOnGlobalLayoutListenerC1186170grc2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1186170grc2.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1186170grc2);
                TimonTransmit.android_view_View_post(viewTreeObserverOnGlobalLayoutListenerC1186170grc2.b, new Runnable() { // from class: X.0grf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewTreeObserverOnGlobalLayoutListenerC1186170grc viewTreeObserverOnGlobalLayoutListenerC1186170grc3 = viewTreeObserverOnGlobalLayoutListenerC1186170grc2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1186170grc3, viewTreeObserverOnGlobalLayoutListenerC1186170grc3.b, 0, 0, 0);
                    }
                });
            }
        }
    }
}
