package com.ss.android.ugc.aweme.comment.aiclone;

import X.C0XNL;
import X.C1317804yz;
import X.C1317904z0;
import X.C566010M1s;
import X.InterfaceC566040M1v;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AiReplyInfoGuideDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    public static final C566010M1s Companion = new C566010M1s();
    public String authorId;
    public Comment comment;
    public String enterFrom;
    public String groupId;
    public boolean isLandscape;
    public InterfaceC566040M1v mListener;
    public final int portraitPeekHeight = UnitUtils.dp2px(221.0d);
    public final int horizontalPeekHeight = UnitUtils.dp2px(196.0d);

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Bundle bundle, InterfaceC566040M1v interfaceC566040M1v) {
        Companion.getClass();
        C566010M1s.LIZ(fragmentManager, bundle, interfaceC566040M1v);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    @JvmStatic
    public static final AiReplyInfoGuideDialog newInstance() {
        Companion.getClass();
        return new AiReplyInfoGuideDialog();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        mobAction("show", null);
        setPeekHeight();
    }

    private final void initData() {
        Serializable serializable;
        Comment comment;
        String string;
        String string2;
        boolean z;
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable(UGCMonitor.EVENT_COMMENT);
        } else {
            serializable = null;
        }
        if (serializable instanceof Comment) {
            comment = (Comment) serializable;
        } else {
            comment = null;
        }
        this.comment = comment;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("group_id");
        } else {
            string = null;
        }
        this.groupId = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("author_id");
        } else {
            string2 = null;
        }
        this.authorId = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("enter_from");
        }
        this.enterFrom = string3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z = arguments5.getBoolean("is_landscapte");
        } else {
            z = false;
        }
        this.isLandscape = z;
    }

    private final void setPeekHeight() {
        int measuredHeight;
        Resources resources;
        Configuration configuration;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.abp)) == null || (measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight()) == 0) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                measuredHeight = this.horizontalPeekHeight;
            } else {
                measuredHeight = this.portraitPeekHeight;
            }
        }
        View view3 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(measuredHeight);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = measuredHeight;
        }
        View view4 = getView();
        if (view4 != null) {
            view4.requestLayout();
        }
    }

    public final void setListener(InterfaceC566040M1v listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120646);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mListener = null;
    }

    @JvmStatic
    public static final void dismissDialog(FragmentManager fragmentManager) {
        DialogFragment dialogFragment;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ai_reply_info_guide");
        if ((fragmentFindFragmentByTag instanceof AiReplyInfoGuideDialog) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
            dialogFragment.dismiss();
        }
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public final void enterNoticeDetailPage(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        SmartRouter.buildRoute(getContext(), "https://sf3-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin_agreement/16e81d3b-ee6e-48bc-9812-77cc5579f61b.html?hide_bar=1").open();
    }

    public final void enterOtherProfilePage(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        InterfaceC566040M1v interfaceC566040M1v = this.mListener;
        if (interfaceC566040M1v != null) {
            interfaceC566040M1v.LIZ();
        }
        mobAction("click", "nickname");
        dismissAllowingStateLoss();
    }

    private final SpannableString buildNoticeDetailString(final FragmentActivity fragmentActivity) {
        String string = fragmentActivity.getString(R.string.__res_0x7f11091e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(fragmentActivity.getString(R.string.__res_0x7f11091d));
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan() { // from class: com.ss.android.ugc.aweme.comment.aiclone.AiReplyInfoGuideDialog$buildNoticeDetailString$span$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060103, CommentColorMode.MODE_LIGHT));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                this.a.enterNoticeDetailPage(fragmentActivity);
                this.a.mobAction("click", "url");
                this.a.dismissAllowingStateLoss();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("");
            }
        }, string.length(), strRelease.length(), 17);
        return spannableString;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0M1u
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0M1t
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    public void com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() != R.id.ssn && numValueOf.intValue() != R.id.v9__res_0x7f0a9185) {
                if (numValueOf.intValue() == R.id.c_x_res_0x7f0a19ab) {
                    mobAction("click", "x");
                    dismissAllowingStateLoss();
                    return;
                } else {
                    if (numValueOf.intValue() != R.id.button) {
                        return;
                    }
                    mobAction("click", "button");
                    dismissAllowingStateLoss();
                    return;
                }
            }
            mobAction("click", "other");
            dismissAllowingStateLoss();
        }
    }

    private final void initView(View view) {
        String nickname;
        User user;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button), this);
        if (getActivity() != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fxj);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Comment comment = this.comment;
            if (comment == null || (user = comment.getUser()) == null || (nickname = user.getNickname()) == null) {
                nickname = "";
            }
            textView.setText(buildInfoString(activity, nickname));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb3);
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            textView2.setText(buildNoticeDetailString(activity2));
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        float fDp2px = UnitUtils.dp2px(20);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.abp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c1317904z0LIZ.LIZ(R.color.BGReverse);
            c1317904z0LIZ.LIZIZ(fDp2px, fDp2px, 0.0f, 0.0f);
            c1317904z0LIZ.LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AiReplyInfoGuideDialog aiReplyInfoGuideDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aiReplyInfoGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, aiReplyInfoGuideDialog.getClass().getName());
            com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aiReplyInfoGuideDialog, view);
        }
    }

    private final SpannableString buildInfoString(final FragmentActivity fragmentActivity, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(' ');
        sb2.append(fragmentActivity.getString(R.string.__res_0x7f11091b));
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan() { // from class: com.ss.android.ugc.aweme.comment.aiclone.AiReplyInfoGuideDialog$buildInfoString$span$1
            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                this.a.enterOtherProfilePage(fragmentActivity);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060103, CommentColorMode.MODE_LIGHT));
                ds.setUnderlineText(false);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("");
            }
        }, 0, strRelease.length(), 17);
        return spannableString;
    }

    public static void com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AiReplyInfoGuideDialog aiReplyInfoGuideDialog, View view) {
        String simpleName;
        aiReplyInfoGuideDialog.com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aiReplyInfoGuideDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aic15.AiReplyInfoGuideDialog", "com_ss_android_ugc_aweme_comment_aiclone_AiReplyInfoGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void mobAction(String str, String str2) {
        String cid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("author_id", this.authorId);
        eventMapBuilderNewBuilder.appendParam("is_author", Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), this.authorId) ? 1 : 0);
        Comment comment = this.comment;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("click_position", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_comment_explanation", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.aiclone.AiReplyInfoGuideDialog", "com.ss.android.ugc.aweme.comment.aiclone.AiReplyInfoGuideDialog", "mobAction", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0401, viewGroup, false);
    }
}
