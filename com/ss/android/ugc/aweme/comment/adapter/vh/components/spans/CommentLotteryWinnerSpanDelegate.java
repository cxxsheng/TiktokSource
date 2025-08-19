package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLotteryWinnerSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentLotteryWinnerSpanDelegate LIZ;

    public static CommentLotteryWinnerSpanDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentLotteryWinnerSpanDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentLotteryWinnerSpanDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        String lotteryId;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!param.LJFF) {
            String str = LotteryManager.LIZ;
            String str2 = param.LJIIIIZZ;
            String str3 = param.LJIIL;
            String str4 = param.LJII;
            boolean zEquals = TextUtils.equals(str3, AccountProxyService.userService().getCurUserId());
            TextExtraStruct textExtraStruct = param.LIZJ;
            if (textExtraStruct != null) {
                lotteryId = textExtraStruct.getLotteryId();
            } else {
                lotteryId = null;
            }
            LotteryManager.LJI(str2, str3, str4, false, true, zEquals, lotteryId);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) throws Resources.NotFoundException {
        Context context;
        String lotteryId;
        String cid;
        String lotteryId2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(param, "param");
        TextExtraStruct textExtraStruct = param.LIZJ;
        CommentTextView commentTextView = param.LIZIZ;
        String lotteryId3 = null;
        if (commentTextView != null && (context = commentTextView.getContext()) != null) {
            String str = LotteryManager.LIZ;
            String str2 = param.LJII;
            if (textExtraStruct != null) {
                lotteryId = textExtraStruct.getLotteryId();
            } else {
                lotteryId = null;
            }
            Comment comment = param.LJ;
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            LotteryManager.LIZJ(context, str2, lotteryId, cid, param.LJIIIIZZ, param.LJFF);
            String str3 = param.LJIIIIZZ;
            String str4 = param.LJIIL;
            String str5 = param.LJII;
            boolean zEquals = TextUtils.equals(str4, AccountProxyService.userService().getCurUserId());
            if (textExtraStruct != null) {
                lotteryId2 = textExtraStruct.getLotteryId();
            } else {
                lotteryId2 = null;
            }
            LotteryManager.LJI(str3, str4, str5, false, false, zEquals, lotteryId2);
            Function4<String, String, TextExtraStruct, String, Unit> function4 = param.LJIILJJIL;
            if (textExtraStruct != null) {
                numValueOf = Integer.valueOf(textExtraStruct.getType());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            if (textExtraStruct != null) {
                lotteryId3 = textExtraStruct.getLotteryId();
            }
            function4.invoke(strValueOf, lotteryId3, textExtraStruct, param.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZLLL(C1042100d7F c1042100d7F, MotionEvent motionEvent) {
        C1042090d7E.LIZIZ(c1042100d7F, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJFF(C1042100d7F c1042100d7F, List<? extends TextExtraStruct> list) {
        C1042090d7E.LIZ(c1042100d7F, list);
    }
}
