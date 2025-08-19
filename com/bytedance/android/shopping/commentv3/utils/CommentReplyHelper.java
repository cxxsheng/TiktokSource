package com.bytedance.android.shopping.commentv3.utils;

import X.C1051920dN5;
import X.C1058920dYN;
import X.InterfaceC1051350dMA;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentListConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.TopAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentReplyHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context ctx, final long j, final long j2, boolean z, long j3, List list, final boolean z2, Function1 replyCountObserver, String userName) {
        Activity activity;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        List listEmptyList = list;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(replyCountObserver, "replyCountObserver");
        Intrinsics.checkNotNullParameter(userName, "userName");
        if ((ctx instanceof Activity) && (activity = (Activity) ctx) != null) {
            ICommentController iCommentControllerCreateCommentController = BravoComment.Companion.get().createCommentController();
            String strValueOf = String.valueOf(j);
            C1051920dN5 c1051920dN5 = new C1051920dN5(Long.valueOf(j), null);
            User user = new User();
            if (z) {
                user.setUid(ECUserService.INSTANCE.getCurrentUserId());
            }
            user.setNickname(userName);
            BravoConfig bravoConfig = new BravoConfig("1201", strValueOf, "product_comment_page", user, c1051920dN5, null, null, 96);
            CommentListScene commentListScene = CommentListScene.PRODUCT_EVALUATION;
            CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
            TopAreaConfig topAreaConfig = new TopAreaConfig(2);
            if (j3 <= 0) {
                z3 = true;
                z4 = true;
                z5 = false;
            } else {
                z3 = false;
                z4 = false;
                z5 = true;
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("copy", "delete", "report");
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CommentListConfig commentListConfig = new CommentListConfig(listEmptyList, z3, z4, z5, false, null, true, false, false, false, false, false, true, listMutableListOf, null, 0, false, null, null, null, null, null, null, 0, null, 134196656);
            CommentPublishScene commentPublishScene = CommentPublishScene.PRODUCT_EVALUATION;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            if (z2) {
                i = R.string.__res_0x7f11276c;
            } else {
                i = R.string.__res_0x7f112769;
            }
            ICommentController.DefaultImpls.showCommentPanel$default(iCommentControllerCreateCommentController, activity, bravoConfig, new BravoCommentConfig(commentListScene, j3, topAreaConfig, commentListConfig, new BravoInputConfig(commentPublishScene, null, new InputAreaConfig(true, companion.getString(ctx, i, new Object[0]), CameraPositionSearchWaitTime.DEFAULT, null), new RichEditorConfig(false, false, false, true, false, true, true, true, true, true, null, new ArrayList(), false), new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false), new ExtConfig(false, false, false, false, false, null), new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, true, new IDisableCommentStrategy() { // from class: X.0dYQ
                @Override // com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy
                public final boolean LIZIZ() {
                    return !z2;
                }

                @Override // com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy
                public final String LIZ() {
                    return ResourceHelper.Companion.getString(ctx, R.string.__res_0x7f112769, new Object[0]);
                }
            }, new CompatConfig(null, true, null, null, 32)), new ImagePageConfig(true, false, false, false, new ArrayList(), null), new InterfaceC1051350dMA() { // from class: X.0dRI
                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA SE() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final void nh(final C03B7 params, String eventName) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    final long j4 = j2;
                    final long j5 = j;
                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.commentv3.utils.CommentReplyHelper$fillTrackParamsInternal$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            params.LIZJ("product_detail_page", "product_scene", false, "default");
                            params.LIZJ(Long.valueOf(j4), "product_id", false, "default");
                            params.LIZJ(Long.valueOf(j5), "product_comment_id", false, "default");
                            return Unit.INSTANCE;
                        }
                    });
                    c1060860dbVLIZ.LIZIZ = eventName;
                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.CMT_PIC_BUTTON_CLICK, SupportedCmtTrackChainEvents.CMT_EMOJI_BUTTON_CLICK, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.COMMENT_DURATION, SupportedCmtTrackChainEvents.CLICK_REPLY_ICON, SupportedCmtTrackChainEvents.CLICK_PIC_COMMENT, SupportedCmtTrackChainEvents.SHOW_MORE_REPLY, SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.TAP_COMMENT, SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.CLICK_REPORT, SupportedCmtTrackChainEvents.HIDE_ALL_REPLY, SupportedCmtTrackChainEvents.CLOSE_COMMENT, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.CMT_MENTION_BUTTON_CLICK);
                }
            }, null, commentColorMode, null, 1664), null, 8, null);
            C1058920dYN c1058920dYNLIZIZ = iCommentControllerCreateCommentController.LIZIZ();
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(replyCountObserver, 73);
            c1058920dYNLIZIZ.getClass();
            c1058920dYNLIZIZ.LJI = aLambdaS888S0100000_4;
        }
    }
}
