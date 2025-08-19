package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1044620dBJ;
import X.C1047100dFJ;
import X.InterfaceC1050660dL3;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeleteActionItem extends CommentLongPressItemModel {
    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "delete";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11230c);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f62, R.color.TextReverse, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        boolean zLJ;
        boolean z;
        boolean z2;
        boolean zLJII = C1047100dFJ.LJII(this.j.LJI);
        String curUserId = AccountProxyService.userService().getCurUserId();
        CommentRoot<?> commentRoot = this.j.LJI;
        if (commentRoot != null) {
            zLJ = commentRoot.LJ();
        } else {
            zLJ = false;
        }
        boolean zEquals = TextUtils.equals(C1044620dBJ.LJIIIIZZ(this.j.LJIIIIZZ), curUserId);
        CommentActionParams commentActionParams = this.j;
        boolean z3 = commentActionParams.LJIILIIL;
        Comment comment = commentActionParams.LJIIIIZZ;
        if (comment != null && comment.getCommentType() == 228) {
            z = true;
        } else {
            z = false;
        }
        Comment comment2 = this.j.LJIIIIZZ;
        if (comment2 != null && comment2.getCommentType() == 304) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (zLJII) {
            return false;
        }
        if ((!zLJ && !zEquals) || z3 || z || z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        InterfaceC1050660dL3 interfaceC1050660dL3LIZIZ;
        super.LJJ(i);
        InterfaceC1050680dL5 interfaceC1050680dL5 = this.k;
        if (interfaceC1050680dL5 != null && (interfaceC1050660dL3LIZIZ = interfaceC1050680dL5.LIZIZ("delete", null)) != null) {
            interfaceC1050660dL3LIZIZ.LIZ(i, this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
    }
}
