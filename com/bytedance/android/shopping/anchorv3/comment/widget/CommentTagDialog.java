package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0DMN;
import X.C0DMV;
import X.C0XNL;
import X.C15UM;
import X.C359120Dvn;
import X.C359130Dvo;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.promotion.CommentTagInfo;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentTagDialog extends AppCompatDialog implements View.OnClickListener {
    public TextView cancelTv;
    public final CommentNodeVO commentNodeVO;
    public TextView confirmTv;
    public TextView contentTv;
    public final int position;
    public final CommentTagInfo tagInfo;
    public final String tagType;
    public TextView titleTv;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initView() {
        setContentView(R.layout.__res_0x7f0d0c85);
        this.titleTv = (TextView) findViewById(R.id.gtp);
        this.contentTv = (TextView) findViewById(R.id.gto);
        this.confirmTv = (TextView) findViewById(R.id.gtc);
        this.cancelTv = (TextView) findViewById(R.id.gtb);
        TextView textView = this.confirmTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = this.cancelTv;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        setCanceledOnTouchOutside(false);
        TextView textView3 = this.titleTv;
        if (textView3 != null) {
            textView3.setText(this.tagInfo.getTitle());
        }
        TextView textView4 = this.contentTv;
        if (textView4 != null) {
            textView4.setText(this.tagInfo.getContent());
        }
        mobCommentLabelJumpGuidePopShow();
    }

    private final void mobCommentLabelJumpGuidePopShow() {
        CommentNodeVO commentNodeVO = this.commentNodeVO;
        if (commentNodeVO != null) {
            C15UM c15um = C15UM.LIZ;
            Context context = getContext();
            Long lValueOf = Long.valueOf(commentNodeVO.getProductId());
            Long lValueOf2 = Long.valueOf(commentNodeVO.getOrderId());
            Long lValueOf3 = Long.valueOf(commentNodeVO.getId());
            Long lValueOf4 = Long.valueOf(this.position);
            C0DMN.LIZ.getClass();
            String commentModule = C0DMN.LIZLLL;
            String tagType = this.tagType;
            c15um.getClass();
            Intrinsics.checkNotNullParameter(commentModule, "commentModule");
            Intrinsics.checkNotNullParameter(tagType, "tagType");
            C359130Dvo c359130Dvo = new C359130Dvo();
            c359130Dvo.a = lValueOf;
            c359130Dvo.b = lValueOf2;
            c359130Dvo.c = lValueOf3;
            c359130Dvo.d = lValueOf4;
            c359130Dvo.e = commentModule;
            c359130Dvo.f = tagType;
            C0DMV.LIZIZ(c359130Dvo, context, null);
        }
    }

    public void com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog__onClick$___twin___(View view) {
        if (Intrinsics.areEqual(view, this.cancelTv)) {
            dismiss();
            mobCommentLabelJumpGuidePopClick(false);
        } else {
            if (!Intrinsics.areEqual(view, this.confirmTv)) {
                return;
            }
            String schema = this.tagInfo.getSchema();
            if (schema != null) {
                ECRouterService.INSTANCE.openSchema(getContext(), schema);
                dismiss();
            }
            mobCommentLabelJumpGuidePopClick(true);
        }
    }

    private final void mobCommentLabelJumpGuidePopClick(boolean z) {
        String clickArea;
        CommentNodeVO commentNodeVO = this.commentNodeVO;
        if (commentNodeVO != null) {
            C15UM c15um = C15UM.LIZ;
            Context context = getContext();
            Long lValueOf = Long.valueOf(commentNodeVO.getProductId());
            Long lValueOf2 = Long.valueOf(commentNodeVO.getOrderId());
            Long lValueOf3 = Long.valueOf(commentNodeVO.getId());
            Long lValueOf4 = Long.valueOf(this.position);
            C0DMN.LIZ.getClass();
            String commentModule = C0DMN.LIZLLL;
            String tagType = this.tagType;
            if (z) {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                clickArea = companion.getString(context2, R.string.__res_0x7f111e74, new Object[0]);
            } else {
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                clickArea = companion2.getString(context3, R.string.__res_0x7f110fa8, new Object[0]);
            }
            c15um.getClass();
            Intrinsics.checkNotNullParameter(commentModule, "commentModule");
            Intrinsics.checkNotNullParameter(tagType, "tagType");
            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
            C359120Dvn c359120Dvn = new C359120Dvn();
            c359120Dvn.a = lValueOf;
            c359120Dvn.b = lValueOf2;
            c359120Dvn.c = lValueOf3;
            c359120Dvn.d = lValueOf4;
            c359120Dvn.e = commentModule;
            c359120Dvn.f = tagType;
            c359120Dvn.g = clickArea;
            C0DMV.LIZIZ(c359120Dvn, context, null);
        }
    }

    public static void com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CommentTagDialog commentTagDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(commentTagDialog, view);
        } else {
            OperateMonitor.onClick(view, commentTagDialog.getClass().getName());
            com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(commentTagDialog, view);
        }
    }

    public static void com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CommentTagDialog commentTagDialog, View view) {
        String simpleName;
        commentTagDialog.com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(commentTagDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentTagDialog", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentTagDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentTagDialog(Context context, CommentNodeVO commentNodeVO, int i, CommentTagInfo tagInfo, String tagType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        this.commentNodeVO = commentNodeVO;
        this.position = i;
        this.tagInfo = tagInfo;
        this.tagType = tagType;
        initView();
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }
}
