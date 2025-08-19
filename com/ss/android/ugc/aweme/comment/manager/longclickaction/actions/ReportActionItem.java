package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1044620dBJ;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReportActionItem extends CommentLongPressItemModel {
    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "report";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f117601);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final int LJIILL() {
        if (LJIJJLI()) {
            return C1044620dBJ.LJJJJLL(R.color.__res_0x7f06103a);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f083013, R.color.TextReverse, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        if (!TextUtils.equals(C1044620dBJ.LJIIIIZZ(this.j.LJIIIIZZ), AccountProxyService.userService().getCurUserId())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0166  */
    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r29) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.ReportActionItem.LJJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
    }
}
