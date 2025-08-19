package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1044620dBJ;
import X.C1052790dOU;
import X.C10W6;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CopyActionItem extends CommentLongPressItemModel {
    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "copy";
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
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082bc3, R.color.TextReverse, getActivity());
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        if (LJIJJLI()) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11094c);
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f111f1f);
    }

    public static Bundle LJJIII() {
        Bundle bundle = new Bundle();
        bundle.putString("reflowtime", "im");
        bundle.putBoolean("support_backflow_self", true);
        bundle.putBoolean("backflow_check_isdeeplink", false);
        bundle.putBoolean("backflow_check_iscanshow", false);
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("group_chat");
        bundle.putStringArrayList("support_backflow_type", arrayList);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        boolean z;
        Comment comment;
        String text;
        Comment comment2;
        String text2;
        Comment comment3;
        String text3;
        Comment comment4;
        String text4;
        if (C1044620dBJ.LJJJJ(this.j.LJIIIIZZ) && (comment4 = this.j.LJIIIIZZ) != null && (text4 = comment4.getText()) != null) {
            text4.length();
        }
        if (C1044620dBJ.LJIJJ(this.j.LJIIIIZZ) != null && (comment3 = this.j.LJIIIIZZ) != null && (text3 = comment3.getText()) != null) {
            text3.length();
        }
        if (C1044620dBJ.LJJIJ(this.j.LJIIIIZZ) && C1044620dBJ.LJJJJLI(this.j.LJIIIIZZ)) {
            z = true;
        } else {
            z = false;
        }
        if (C1044620dBJ.LJJI(this.j.LJIIIIZZ) && (comment2 = this.j.LJIIIIZZ) != null && (text2 = comment2.getText()) != null) {
            text2.length();
        }
        if (z || (comment = this.j.LJIIIIZZ) == null || (text = comment.getText()) == null || text.length() == 0) {
            return false;
        }
        return true;
    }

    public final String LJJIIJ() {
        String uid;
        Comment comment = this.j.LJIIIIZZ;
        String str = "";
        if (comment == null) {
            return "";
        }
        if (C1044620dBJ.LJJIJ(comment)) {
            str = (String) C1052790dOU.LIZJ(comment).getFirst();
        } else {
            String text = comment.getText();
            if (text != null) {
                str = text;
            }
        }
        String string = this.j.LJFF.getString(R.string.__res_0x7f11094e, C10W6.LIZIZ(comment.getUser()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        User user = comment.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (C10W6.LJJ(uid)) {
            if (str.length() == 0) {
                return string;
            }
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r25) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.CopyActionItem.LJJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
    }
}
