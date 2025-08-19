package com.ss.android.ugc.aweme.comment.aiclone;

import X.C0XNL;
import X.C1317804yz;
import X.C1317904z0;
import X.C838040WnP;
import X.C838050WnQ;
import X.InterfaceC838070WnS;
import android.app.Dialog;
import android.content.DialogInterface;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AIProfileInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AiCloneFormatGuideDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    public static final C838050WnQ Companion = new C838050WnQ();
    public Comment comment;
    public String enterFrom;
    public String groupId;
    public InterfaceC838070WnS mListener;
    public int peekHeight = UnitUtils.dp2px(293.0d);

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Bundle bundle, InterfaceC838070WnS interfaceC838070WnS) {
        Companion.getClass();
        C838050WnQ.LIZ(fragmentManager, bundle, interfaceC838070WnS);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    @JvmStatic
    public static final AiCloneFormatGuideDialog newInstance() {
        Companion.getClass();
        return new AiCloneFormatGuideDialog();
    }

    private final void initData() {
        Serializable serializable;
        Comment comment;
        String string;
        Bundle arguments = getArguments();
        String string2 = null;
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
            string2 = arguments3.getString("enter_from");
        }
        this.enterFrom = string2;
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
        mobShow();
        setPeekHeight();
    }

    private final void mobShow() {
        AIProfileInfo aiProfileInfo;
        String cid;
        String formatId;
        String formatOwnerId;
        User user;
        Comment comment = this.comment;
        String imBotId = null;
        if (comment != null && (user = comment.getUser()) != null) {
            aiProfileInfo = user.getAiProfileInfo();
        } else {
            aiProfileInfo = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", "ai_comment");
        eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
        Comment comment2 = this.comment;
        if (comment2 != null) {
            cid = comment2.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (aiProfileInfo != null) {
            formatId = aiProfileInfo.getFormatId();
        } else {
            formatId = null;
        }
        eventMapBuilderNewBuilder.appendParam("format_id", formatId);
        if (aiProfileInfo != null) {
            formatOwnerId = aiProfileInfo.getFormatOwnerId();
        } else {
            formatOwnerId = null;
        }
        eventMapBuilderNewBuilder.appendParam("format_owner_id", formatOwnerId);
        if (aiProfileInfo != null) {
            imBotId = aiProfileInfo.getImBotId();
        }
        eventMapBuilderNewBuilder.appendParam("format_digital_human_id", imBotId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.aiclone.AiCloneFormatGuideDialog", "com.ss.android.ugc.aweme.comment.aiclone.AiCloneFormatGuideDialog", "mobShow", "()V", "0");
    }

    private final void setPeekHeight() {
        int measuredHeight;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ssn)) != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        this.peekHeight = Math.max(measuredHeight, this.peekHeight);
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
            bottomSheetBehavior.setPeekHeight(this.peekHeight);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.peekHeight;
        }
    }

    public final void setListener(InterfaceC838070WnS listener) {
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
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("jump_to_ai_clone_chat");
        if ((fragmentFindFragmentByTag instanceof AiCloneFormatGuideDialog) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0WnR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Bpb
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

    public void com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog__onClick$___twin___(View view) throws UnsupportedEncodingException {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() != R.id.ssn && numValueOf.intValue() != R.id.v9__res_0x7f0a9185 && numValueOf.intValue() != R.id.c_x_res_0x7f0a19ab) {
                if (numValueOf.intValue() == R.id.button) {
                    jumpToAiCloneChatPage(getActivity(), this.groupId, this.comment, this.enterFrom);
                    dismissAllowingStateLoss();
                    return;
                }
                return;
            }
            dismissAllowingStateLoss();
        }
    }

    private final void initView(View view) {
        String aiCloneName;
        String aiCloneBrief;
        Object orNull;
        User user;
        UrlModel avatarThumb;
        List<String> urlList;
        User user2;
        String nickname;
        User user3;
        AIProfileInfo aiProfileInfo;
        User user4;
        AIProfileInfo aiProfileInfo2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button), this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_5_res_0x7f0a7879);
        Comment comment = this.comment;
        String str = "";
        if (comment == null || (user4 = comment.getUser()) == null || (aiProfileInfo2 = user4.getAiProfileInfo()) == null || (aiCloneName = aiProfileInfo2.getAiCloneName()) == null) {
            aiCloneName = "";
        }
        textView.setText(aiCloneName);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
        Comment comment2 = this.comment;
        if (comment2 == null || (user3 = comment2.getUser()) == null || (aiProfileInfo = user3.getAiProfileInfo()) == null || (aiCloneBrief = aiProfileInfo.getAiCloneBrief()) == null) {
            aiCloneBrief = "";
        }
        textView2.setText(aiCloneBrief);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cr_);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Comment comment3 = this.comment;
        if (comment3 != null && (user2 = comment3.getUser()) != null && (nickname = user2.getNickname()) != null) {
            str = nickname;
        }
        textView3.setText(buildSpannableString(activity, str));
        textView3.setMovementMethod(LinkMovementMethod.getInstance());
        float fDp2px = UnitUtils.dp2px(20);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0rw_res_0x7f0aae34);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c1317904z0LIZ.LIZ(R.color.BGReverse);
            c1317904z0LIZ.LIZIZ(fDp2px, fDp2px, 0.0f, 0.0f);
            c1317904z0LIZ.LIZJ();
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        Comment comment4 = this.comment;
        if (comment4 != null && (user = comment4.getUser()) != null && (avatarThumb = user.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            orNull = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(orNull);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AiCloneFormatGuideDialog aiCloneFormatGuideDialog, View view) throws UnsupportedEncodingException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aiCloneFormatGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, aiCloneFormatGuideDialog.getClass().getName());
            com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aiCloneFormatGuideDialog, view);
        }
    }

    private final SpannableString buildSpannableString(final FragmentActivity fragmentActivity, String str) {
        String string = fragmentActivity.getString(R.string.__res_0x7f110922);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f110923);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append('@');
        sb.append(str);
        sb.append(string2);
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan() { // from class: com.ss.android.ugc.aweme.comment.aiclone.AiCloneFormatGuideDialog$buildSpannableString$span$1
            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public final void onClick(View widget) {
                InterfaceC838070WnS interfaceC838070WnS;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (!NoDoubleClickUtils.isDoubleClick(widget) && (interfaceC838070WnS = this.a.mListener) != null && interfaceC838070WnS.LIZ()) {
                    this.a.dismiss();
                }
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
        }, string.length(), strRelease.length() - string2.length(), 17);
        return spannableString;
    }

    public static void com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AiCloneFormatGuideDialog aiCloneFormatGuideDialog, View view) throws UnsupportedEncodingException {
        String simpleName;
        aiCloneFormatGuideDialog.com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aiCloneFormatGuideDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aic15.AiCloneFormatGuideDialog", "com_ss_android_ugc_aweme_comment_aiclone_AiCloneFormatGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0471, viewGroup, false);
    }

    private final void jumpToAiCloneChatPage(FragmentActivity fragmentActivity, String str, Comment comment, String str2) throws UnsupportedEncodingException {
        String formatId;
        String formatOwnerId;
        String formatDigitalHumanId;
        String imBotId;
        String strEncode;
        User user;
        AIProfileInfo aiProfileInfo;
        if (fragmentActivity == null) {
            return;
        }
        String cid = null;
        if (comment != null && (user = comment.getUser()) != null && (aiProfileInfo = user.getAiProfileInfo()) != null) {
            formatId = aiProfileInfo.getFormatId();
            formatOwnerId = aiProfileInfo.getFormatOwnerId();
            formatDigitalHumanId = aiProfileInfo.getFormatDigitalHumanId();
            imBotId = aiProfileInfo.getImBotId();
        } else {
            formatId = null;
            formatOwnerId = null;
            formatDigitalHumanId = null;
            imBotId = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("group_id", str);
        if (comment != null) {
            cid = comment.getCid();
        }
        linkedHashMap.put("comment_id", cid);
        C838040WnP c838040WnP = new C838040WnP(str2, formatId, formatOwnerId, formatDigitalHumanId, imBotId, linkedHashMap);
        try {
            strEncode = URLEncoder.encode(FormatExtensionKtKt.toJSONString(linkedHashMap), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aic15.ent70", "enaiclo1forpag", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            strEncode = "";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://webcast_format");
        smartRouteBuildRoute.withParam("enter_from", c838040WnP.LIZ);
        smartRouteBuildRoute.withParam("enter_method", c838040WnP.LIZIZ);
        smartRouteBuildRoute.withParam("action_type", c838040WnP.LIZJ);
        smartRouteBuildRoute.withParam("format_id", c838040WnP.LIZLLL);
        smartRouteBuildRoute.withParam("format_owner_id", c838040WnP.LJ);
        smartRouteBuildRoute.withParam("format_digital_human_id", c838040WnP.LJFF);
        smartRouteBuildRoute.withParam("im_bot_id", c838040WnP.LJI);
        smartRouteBuildRoute.withParam("log_extra", strEncode);
        smartRouteBuildRoute.open();
        dismiss();
    }
}
