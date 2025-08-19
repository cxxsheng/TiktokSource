package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1047100dFJ;
import X.C1050670dL4;
import X.C1054440dR9;
import X.C1068710doA;
import X.InterfaceC1049520dJD;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyChangeSetting;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.VideoReplyHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoReplyActionItem extends CommentLongPressItemModel {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8999m;

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "video_reply";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082ff6, R.color.TextReverse, getActivity());
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        if (CommentVideoReplyChangeSetting.LIZ()) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a53);
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a54);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        if (!C1047100dFJ.LJ(this.j.LJI) && !C1047100dFJ.LJII(this.j.LJI) && C1050670dL4.LIZ(this.j.LJIIJJI)) {
            CommentActionParams commentActionParams = this.j;
            if (!commentActionParams.LJIILIIL && VideoReplyHelper.LIZ(commentActionParams.LJI) && !C1068710doA.LIZIZ() && !C1044620dBJ.LJJJJ(this.j.LJIIIIZZ) && C1044620dBJ.LJIJJ(this.j.LJIIIIZZ) == null && !C1044620dBJ.LJJI(this.j.LJIIIIZZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
        CommentActionParams commentActionParams = this.j;
        String str = commentActionParams.LJIIIZ;
        C1054440dR9.LJIIL(commentActionParams.LJIIIIZZ, commentActionParams.LJI, "long_press", str);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        super.LJJ(i);
        ((C1043750d9u) this.f8999m.getValue()).K = this.j.LJIIIIZZ;
        InterfaceC1049520dJD interfaceC1049520dJD = ((C1043750d9u) this.f8999m.getValue()).G;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.Id(this.j.LJIIL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoReplyActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f8999m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 334));
    }
}
