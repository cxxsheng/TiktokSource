package com.ss.android.ugc.aweme.following.qa.ask;

import X.C1681130tjw;
import X.C841060WsH;
import X.C841120WsN;
import X.C841130WsO;
import X.RunnableC841090WsK;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class QuestionAskDialog extends DuxBasicPanelFragment {
    public static final C841120WsN Companion = new C841120WsN();
    public Long askedUserId;
    public String awemeId;
    public C841060WsH content;
    public String enterFrom;
    public boolean hasJumpRecord;
    public String previousPage;
    public Integer source;

    @JvmStatic
    public static final QuestionAskDialog newInstance(Long l, Integer num, String str, String str2, String str3) {
        Companion.getClass();
        return C841120WsN.LIZ(l, num, str, str2, str3);
    }

    public final Long getAskedUserId() {
        return this.askedUserId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final C841060WsH getContent() {
        return this.content;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Integer getSource() {
        return this.source;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final void configKeyBoardLayout() {
        ViewTreeObserver viewTreeObserver;
        C841060WsH c841060WsH = this.content;
        if (c841060WsH != null && (viewTreeObserver = c841060WsH.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Ws4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Window window;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Rect rect = new Rect();
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                        try {
                            int height = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0).getHeight() - rect.bottom;
                            if (height > 0) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.scrollTo(0, height);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.scrollTo(0, 0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.ask.QuestionAskDialog$configKeyBoardLayout$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
    }

    public final void mobCancel() {
        String string;
        if (!this.hasJumpRecord) {
            String str = this.enterFrom;
            Long l = this.askedUserId;
            Boolean boolValueOf = null;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            C841060WsH c841060WsH = this.content;
            if (c841060WsH != null) {
                boolValueOf = Boolean.valueOf(c841060WsH.getHasInputText());
            }
            C1681130tjw.LIZ(boolValueOf, Boolean.FALSE, str, string);
        }
    }

    public final void setAskedUserId(Long l) {
        this.askedUserId = l;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setContent(C841060WsH c841060WsH) {
        this.content = c841060WsH;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    @Subscribe
    public final void onEvent(VideoPublishEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        Integer numValueOf;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Long lValueOf = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        this.enterFrom = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("previous_page");
        } else {
            string2 = null;
        }
        this.previousPage = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("outer_aweme_uid");
        } else {
            string3 = null;
        }
        this.awemeId = string3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            numValueOf = Integer.valueOf(arguments4.getInt("source"));
        } else {
            numValueOf = null;
        }
        this.source = numValueOf;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            lValueOf = Long.valueOf(arguments5.getLong("asked_user_id"));
        }
        this.askedUserId = lValueOf;
        EventBusWrapper.register(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C841130WsO c841130WsO = new C841130WsO(contextRequireContext);
        c841130WsO.LJIIL = this.enterFrom;
        String string4 = contextRequireContext.getString(R.string.__res_0x7f113256);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        C841130WsO.LJFF(c841130WsO, string4);
        c841130WsO.setOnCloseClickListener(new ACListenerS42S0100000_4(this, 296));
        setPanelHeader(c841130WsO);
        setOutsideClickListener(new ACListenerS42S0100000_4(this, 297));
        setAdaptNavBarColor(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final C841060WsH c841060WsH = new C841060WsH(contextRequireContext);
        c841060WsH.setTextQuestionClickCallback(new ALambdaS493S0200000_20(c841060WsH, this, 57));
        c841060WsH.setVideoQuestionClickCallback(new ALambdaS493S0200000_20(this, c841060WsH, 58));
        this.content = c841060WsH;
        if (ViewCompat.isAttachedToWindow(c841060WsH)) {
            TimonTransmit.android_view_View_postDelayed(c841060WsH, new RunnableC841090WsK(c841060WsH, this), 300L);
        } else {
            c841060WsH.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0WsM
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    c841060WsH.removeOnAttachStateChangeListener(this);
                    TimonTransmit.android_view_View_postDelayed(view, new RunnableC841090WsK(view, this), 300L);
                }
            });
        }
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.08gG
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.mobCancel();
            }
        });
        configKeyBoardLayout();
        return this.content;
    }
}
