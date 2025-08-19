package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces;

import X.C1044620dBJ;
import X.C1050670dL4;
import X.C1052020dNF;
import X.C21629519e6;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentPermissionManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommentPermissionInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPermission extends CommentLongPressItemModel {
    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "comment_permission";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082cc2, R.color.TextReverse, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        CommentPermissionInfo commentPermissionInfo;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.j.LJI);
        CommentControlUtil.LIZ.getClass();
        if (!C21629519e6.LJJJJLL(awemeLIZIZ) || awemeLIZIZ == null || (commentPermissionInfo = awemeLIZIZ.commentPermissionInfo) == null || !commentPermissionInfo.pressEntry || !C1050670dL4.LIZ(this.j.LJIIJJI) || !CommentControlUtil.LJFF(awemeLIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        if (LJIJJLI()) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a78);
        }
        if (LJIJJ()) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a77);
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a37);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        String str;
        super.LJJ(i);
        CommentActionParams commentActionParams = this.j;
        String str2 = commentActionParams.LJIIIZ;
        CommentRoot<?> commentRoot = commentActionParams.LJI;
        String str3 = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "tap_comment");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendClickCommentPermission", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        CommentActionParams commentActionParams2 = this.j;
        CommentRoot<?> commentRoot2 = commentActionParams2.LJI;
        if (commentRoot2 != null) {
            str3 = commentRoot2.LIZ;
        }
        CommentPermissionManager.LIZ(new CommentPermissionParam(str3, commentActionParams2.LJFF, new Pair(commentActionParams2.LJIIIZ, "tap_comment"), null, 0, null, null, 56));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPermission(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
    }
}
