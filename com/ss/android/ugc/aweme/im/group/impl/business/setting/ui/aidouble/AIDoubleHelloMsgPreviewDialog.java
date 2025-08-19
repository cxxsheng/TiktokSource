package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FXC;
import X.C1717520ugd;
import X.C1740710vI2;
import X.C20852516c4;
import X.C20853216cB;
import X.C562980Lvp;
import X.C847820X7p;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHelloMsgPreviewDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.utils.GroupAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleHelloMsgPreviewInfo;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AIDoubleHelloMsgPreviewDialog extends BottomSheetDialogFragment {
    public static final C20853216cB Companion = new Object() { // from class: X.16cB
    };
    public TextView actionBtn;
    public View avatarContainer;
    public ImageView avatarIdentityView;
    public ImAvatarImageView avatarView;
    public IMUser botUser;
    public View bottomSheetContentView;
    public Conversation mConversation;
    public AIDoubleHelloMsgPreviewInfo previewInfo;
    public ViewTreeObserver.OnGlobalLayoutListener scrollHeightObserver;
    public NestedScrollView scrollview;
    public final int scrollviewMaxHeight = UExKt.LIZIZ(380);
    public AIDoubleTopicResponse topicResponse;
    public TextView tvContent;
    public TextView tvDesc;
    public TextView tvNickName;
    public TextView tvTitle;

    public final IMUser getBotUser() {
        return this.botUser;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final AIDoubleHelloMsgPreviewInfo getPreviewInfo() {
        return this.previewInfo;
    }

    public final AIDoubleTopicResponse getTopicResponse() {
        return this.topicResponse;
    }

    private final ViewTreeObserver.OnGlobalLayoutListener getHeightObserver() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.scrollHeightObserver;
        if (onGlobalLayoutListener != null) {
            return onGlobalLayoutListener;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16c9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                ViewGroup.LayoutParams layoutParams;
                NestedScrollView nestedScrollView = this.a.scrollview;
                if (nestedScrollView != null) {
                    height = nestedScrollView.getHeight();
                } else {
                    height = 0;
                }
                AIDoubleHelloMsgPreviewDialog aIDoubleHelloMsgPreviewDialog = this.a;
                if (height > aIDoubleHelloMsgPreviewDialog.scrollviewMaxHeight) {
                    NestedScrollView nestedScrollView2 = aIDoubleHelloMsgPreviewDialog.scrollview;
                    if (nestedScrollView2 != null && (layoutParams = nestedScrollView2.getLayoutParams()) != null) {
                        layoutParams.height = this.a.scrollviewMaxHeight;
                    }
                    NestedScrollView nestedScrollView3 = this.a.scrollview;
                    if (nestedScrollView3 != null) {
                        nestedScrollView3.requestLayout();
                    }
                }
            }
        };
        this.scrollHeightObserver = onGlobalLayoutListener2;
        return onGlobalLayoutListener2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        NestedScrollView nestedScrollView = this.scrollview;
        if (nestedScrollView != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, getHeightObserver());
        }
    }

    public final void back2TopicPage() {
        FragmentActivity activity = getActivity();
        Conversation conversation = this.mConversation;
        if (conversation != null && this.botUser != null && this.topicResponse != null && activity != null) {
            C20852516c4 c20852516c4 = AIDoubleTopicDialog.Companion;
            Intrinsics.checkNotNull(conversation);
            IMUser iMUser = this.botUser;
            Intrinsics.checkNotNull(iMUser);
            AIDoubleTopicResponse aIDoubleTopicResponse = this.topicResponse;
            Intrinsics.checkNotNull(aIDoubleTopicResponse);
            c20852516c4.getClass();
            C20852516c4.LIZ(1, conversation, iMUser, aIDoubleTopicResponse).show(activity.getSupportFragmentManager(), "AIDoubleTopicDialog");
        }
    }

    public final void changeGroupAIState() {
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            return;
        }
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = C1740710vI2.LIZJ();
        }
        Intrinsics.checkNotNull(topActivity);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        GroupAIDoubleHelper.LIZ(topActivity, conversationId, true, "chat_setting", "ai_double_hello_msg_preview_dialog", new ALambdaS926S0100000_42(this, 258));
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2616));
        }
    }

    public final void setBotUser(IMUser iMUser) {
        this.botUser = iMUser;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setPreviewInfo(AIDoubleHelloMsgPreviewInfo aIDoubleHelloMsgPreviewInfo) {
        this.previewInfo = aIDoubleHelloMsgPreviewInfo;
    }

    public final void setTopicResponse(AIDoubleTopicResponse aIDoubleTopicResponse) {
        this.topicResponse = aIDoubleTopicResponse;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ActivityStack.getTopActivity() == null) {
            IMLog.LIZJ("chat profile more dialog with null activity, skip");
            dismiss();
            return;
        }
        setStyle(1, R.style.__res_0x7f1208a7);
        setStyle(1, R.style.__res_0x7f1208a7);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = (Conversation) arguments.getSerializable("key_conversation");
            this.previewInfo = (AIDoubleHelloMsgPreviewInfo) arguments.getSerializable("key_content");
            this.botUser = (IMUser) arguments.getSerializable("key_bot_user");
            this.topicResponse = (AIDoubleTopicResponse) arguments.getSerializable("key_topic_response");
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16c6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                BottomSheetBehavior bottomSheetBehaviorFrom;
                this.a.onDialogShow();
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                    bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    bottomSheetBehaviorFrom.setFitToContents(true);
                    bottomSheetBehaviorFrom.setPeekHeight(0);
                    bottomSheetBehaviorFrom.setState(3);
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04mb
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                        this.a.back2TopicPage();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final void bindUI(AIDoubleHelloMsgPreviewInfo aIDoubleHelloMsgPreviewInfo) {
        ImageView imageView;
        ArrayList arrayList;
        String nickname;
        C562980Lvp.LIZ(C1740710vI2.LIZJ(), this.avatarIdentityView);
        ImFrescoHelper.LIZ(this.avatarView, C0FXC.LIZIZ(this.botUser), "AiDouble_hellomsg_preview");
        TextView textView = this.tvNickName;
        if (textView != null) {
            IMUser iMUser = this.botUser;
            if (iMUser == null || (nickname = iMUser.getNickname()) == null) {
                nickname = "";
            }
            textView.setText(nickname);
        }
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = C1740710vI2.LIZJ();
        }
        TextView textView2 = this.tvContent;
        if (textView2 != null) {
            Intrinsics.checkNotNull(topActivity);
            int iLIZ = C847820X7p.LIZ(R.color.__res_0x7f0601f2, topActivity);
            String text = aIDoubleHelloMsgPreviewInfo.getText();
            List<RichTextInfo> richTextInfos = aIDoubleHelloMsgPreviewInfo.getRichTextInfos();
            if (richTextInfos != null && !richTextInfos.isEmpty()) {
                arrayList = new ArrayList(richTextInfos);
            } else {
                arrayList = null;
            }
            textView2.setText(C1717520ugd.LIZIZ(topActivity, iLIZ, text, arrayList));
        }
        TextView textView3 = this.tvContent;
        if (textView3 != null) {
            textView3.setBackgroundResource(R.drawable.im_aidouble_hellomsg_bg);
        }
        TextView textView4 = this.actionBtn;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 2614));
        }
        View view = this.bottomSheetContentView;
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back)) != null) {
            Intrinsics.checkNotNull(topActivity);
            imageView.setImageDrawable(C847820X7p.LIZIZ(topActivity, R.drawable.__res_0x7f081841));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2615));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.mConversation != null && this.previewInfo != null && this.botUser != null && this.topicResponse != null) {
            NestedScrollView nestedScrollView = this.scrollview;
            if (nestedScrollView != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, getHeightObserver());
            }
            AIDoubleHelloMsgPreviewInfo aIDoubleHelloMsgPreviewInfo = this.previewInfo;
            if (aIDoubleHelloMsgPreviewInfo != null) {
                bindUI(aIDoubleHelloMsgPreviewInfo);
                return;
            } else {
                dismissAllowingStateLoss();
                return;
            }
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1706, viewGroup, false);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.tvDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._13__res_0x7f0ab684);
        this.actionBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1lv_res_0x7f0ab39c);
        this.avatarView = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        this.avatarIdentityView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m6d);
        this.avatarContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.avatar_container);
        this.tvNickName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0m);
        this.tvContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_content);
        this.scrollview = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wzn);
        this.bottomSheetContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
