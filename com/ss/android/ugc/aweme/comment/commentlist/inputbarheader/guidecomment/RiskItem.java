package com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.guidecomment;

import X.AbstractC1038810d1w;
import X.C1047690dGG;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.model.RiskModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RiskItem extends AbstractC1038810d1w {
    public final C1047690dGG LIZ;
    public final int LIZIZ;
    public ViewGroup LIZJ;
    public View LIZLLL;
    public CommentConfigStruct LJ;
    public final Lazy LJFF;

    @Override // X.AbstractC1038810d1w
    public final void LJ() {
    }

    @Override // X.AbstractC1038810d1w
    public final void LJFF() {
    }

    @Override // X.AbstractC1038810d1w
    public final void LJI() {
    }

    @Override // X.AbstractC1038810d1w
    public final void LJII() {
    }

    @Override // X.AbstractC1038810d1w
    public final int LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1038810d1w
    public final ViewGroup LIZLLL() {
        View viewInflate = View.inflate(this.LIZ.b, R.layout.__res_0x7f0d04b4, null);
        if (!(viewInflate instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewInflate;
    }

    @Override // X.AbstractC1038810d1w
    public final boolean LIZIZ() {
        Boolean boolValueOf;
        CommentConfigStruct commentConfigStruct;
        CommentConfigStruct commentConfigStruct2;
        VideoCommentPageParam videoCommentPageParam = this.LIZ.h;
        String strLJFF = null;
        if (videoCommentPageParam != null) {
            boolValueOf = Boolean.valueOf(videoCommentPageParam.isSlidesDetail());
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return false;
        }
        RiskModel.Companion companion = RiskModel.Companion;
        FragmentActivity fragmentActivity = this.LIZ.b;
        companion.getClass();
        if (!RiskModel.Companion.LIZ(fragmentActivity).Yk1() || (commentConfigStruct = this.LJ) == null || commentConfigStruct.LIZIZ() != 1 || (commentConfigStruct2 = this.LJ) == null || commentConfigStruct2.LJFF() == null) {
            return false;
        }
        CommentConfigStruct commentConfigStruct3 = this.LJ;
        if (commentConfigStruct3 != null) {
            strLJFF = commentConfigStruct3.LJFF();
        }
        if (TextUtils.equals(strLJFF, "")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiskItem(C1047690dGG cmtContext) {
        super(cmtContext);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.LIZ = cmtContext;
        this.LIZIZ = 101;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 272));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0492  */
    @Override // X.AbstractC1038810d1w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1047690dGG r23, android.view.ViewGroup r24) {
        /*
            Method dump skipped, instructions count: 1435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.guidecomment.RiskItem.LIZ(X.0dGG, android.view.ViewGroup):void");
    }
}
