package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1044620dBJ;
import X.C1050670dL4;
import X.C1052990dOo;
import X.C1065530dj2;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class SaveImageActionItem extends CommentLongPressItemModel {

    /* renamed from: m, reason: collision with root package name */
    public final CommentActionParams f8998m;

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "save_image";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a5e);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082b4c, R.color.TextReverse, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        Comment comment;
        VideoCommentPageParam videoCommentPageParam;
        CommentActionParams commentActionParams = this.j;
        if (commentActionParams.LJIIZILJ) {
            return C1044620dBJ.LJIL(this.f8998m.LJIILL, commentActionParams.LJIIIIZZ);
        }
        if (!C1044620dBJ.LJIL(this.f8998m.LJIILL, commentActionParams.LJIIIIZZ) || (((comment = this.j.LJIIIIZZ) != null && comment.getCommentType() == 0) || (((videoCommentPageParam = this.j.LJIIL) == null || !videoCommentPageParam.isInFlow()) && !C1065530dj2.LIZ() && !C1050670dL4.LIZ(this.j.LJIIJJI)))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        Boolean boolValueOf;
        String uid;
        String uid2;
        String str;
        String cid;
        String str2;
        User user;
        User userLIZIZ;
        User user2;
        super.LJJ(i);
        CommentActionParams commentActionParams = this.j;
        String str3 = commentActionParams.LJIIIZ;
        CommentRoot<?> commentRoot = commentActionParams.LJI;
        Comment comment = commentActionParams.LJIIIIZZ;
        VideoCommentPageParam videoCommentPageParam = commentActionParams.LJIIL;
        String uid3 = null;
        if (videoCommentPageParam != null) {
            boolValueOf = Boolean.valueOf(videoCommentPageParam.isInFlow());
        } else {
            boolValueOf = null;
        }
        C1052990dOo c1052990dOo = new C1052990dOo(str3, commentRoot, comment, boolValueOf);
        Comment comment2 = c1052990dOo.LIZJ;
        if (comment2 != null && (user2 = comment2.getUser()) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        boolean zEquals$default = StringsKt__StringsJVMKt.equals$default(uid, AccountProxyService.userService().getCurUserId(), false, 2, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1052990dOo.LIZ);
        CommentRoot<?> commentRoot2 = c1052990dOo.LIZIZ;
        if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            uid2 = userLIZIZ.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid2);
        CommentRoot<?> commentRoot3 = c1052990dOo.LIZIZ;
        if (commentRoot3 != null) {
            str = commentRoot3.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        CommentRoot<?> commentRoot4 = c1052990dOo.LIZIZ;
        if (commentRoot4 != null) {
            commentRoot4.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(c1052990dOo.LIZIZ));
        Comment comment3 = c1052990dOo.LIZJ;
        if (comment3 != null) {
            cid = comment3.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        Comment comment4 = c1052990dOo.LIZJ;
        if (comment4 != null && (user = comment4.getUser()) != null) {
            uid3 = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid3);
        eventMapBuilderNewBuilder.appendParam("is_comment_author", zEquals$default ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("icon_position", c1052990dOo.LIZLLL);
        if (Intrinsics.areEqual(c1052990dOo.LIZLLL, "long_press")) {
            if (Intrinsics.areEqual(c1052990dOo.LJ, Boolean.TRUE)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_pic_inflow", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_image_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobSaveImageCommentClick", "(Lcom/ss/android/ugc/aweme/comment/statistics/SaveImageCommentMobParams;)V", ProfileManager.VERSION);
        UGFileUtilsKt.doWithStoragePermission(this.j.LJFF, TokenCert.Companion.with("bpea-comment_save_image_to_album"), new ALambdaS855S0100000_24(this, 333));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveImageActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f8998m = actionParams;
    }
}
