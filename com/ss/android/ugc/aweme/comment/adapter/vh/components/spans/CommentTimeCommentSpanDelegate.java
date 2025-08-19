package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import X.C1042120d7H;
import X.C1042130d7I;
import X.C1044620dBJ;
import X.C1045080dC3;
import X.C1052020dNF;
import X.C1054680dRX;
import X.C1068710doA;
import X.InterfaceC1039280d2h;
import X.InterfaceC1052840dOZ;
import android.content.Context;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.experiment.TimeCommentExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentTimeCommentSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentTimeCommentSpanDelegate LIZ;

    public static CommentTimeCommentSpanDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentTimeCommentSpanDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentTimeCommentSpanDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 18;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) {
        CommentTextView commentTextView;
        Context context;
        TextExtraStruct textExtraStruct;
        int iIntValue;
        String aid;
        String cid;
        float f;
        ImmerseFullWrapper immerseFullWrapperAV;
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        Aweme awemeLIZIZ;
        Aweme awemeLIZIZ2;
        Integer num;
        Intrinsics.checkNotNullParameter(param, "param");
        String str = param.LIZLLL;
        if (str == null || (commentTextView = param.LIZIZ) == null || (context = commentTextView.getContext()) == null || (textExtraStruct = param.LIZJ) == null) {
            return;
        }
        if (C1068710doA.LIZIZ()) {
            DuxToast.showText(context, R.string.__res_0x7f110959);
            return;
        }
        String string = str.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString();
        CommentRoot<?> commentRoot = param.LJI;
        if (commentRoot != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot)) != null && (num = awemeLIZIZ2.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTimeSpanClick,aid=");
        CommentRoot<?> commentRoot2 = param.LJI;
        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",cid=");
        Comment comment = param.LJ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        sb.append(cid);
        String strRelease = StringBuilderCache.release(sb);
        Set<Integer> set = C1042120d7H.LIZ;
        if (C1042120d7H.LIZ(Integer.valueOf(iIntValue), string, strRelease)) {
            long jLIZIZ = C1042120d7H.LIZIZ(string, "") * 1000;
            if (iIntValue == 0) {
                f = 0.0f;
            } else {
                f = (jLIZIZ * 100.0f) / iIntValue;
            }
            VideoCommentPageParam videoCommentPageParam = param.LJIILL;
            if (videoCommentPageParam != null && (commentHostAwemePlayerDelegate = videoCommentPageParam.getCommentHostAwemePlayerDelegate()) != null) {
                commentHostAwemePlayerDelegate.seek(f);
            }
            CommentListPageFragment commentListPageFragmentLIZIZ = CommentListPageRouter.LIZIZ(context);
            if (commentListPageFragmentLIZIZ != null && (immerseFullWrapperAV = commentListPageFragmentLIZIZ.AV()) != null && immerseFullWrapperAV.LJFF) {
                ImmerseFullWrapper.LJ(immerseFullWrapperAV, Boolean.FALSE, null, 6);
            }
            C1054680dRX.LJI(param.LJ, param.LJI, param.LJIIIIZZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        CommentTextView commentTextView;
        Context context;
        int length;
        String aid;
        String cid;
        CharSequence charSequenceSubSequence;
        Integer num;
        Boolean boolValueOf;
        Context context2;
        Fragment fragment;
        int i;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        TextExtraStruct textExtraStruct = param.LIZJ;
        if (textExtraStruct != null && (commentTextView = param.LIZIZ) != null && (context = commentTextView.getContext()) != null) {
            String str = param.LIZLLL;
            CommentRoot<?> commentRoot = param.LJI;
            Aweme awemeLIZIZ2 = null;
            textExtraStruct.setCustomSpan(null);
            boolean z = false;
            textExtraStruct.setClickable(false);
            if (textExtraStruct.getStart() >= 0) {
                int end = textExtraStruct.getEnd();
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                if (end <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setTimeCommentSpan,aid=");
                    Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot);
                    if (awemeLIZIZ3 != null) {
                        aid = awemeLIZIZ3.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(",cid=");
                    Comment comment = param.LJ;
                    if (comment != null) {
                        cid = comment.getCid();
                    } else {
                        cid = null;
                    }
                    sb.append(cid);
                    String strRelease = StringBuilderCache.release(sb);
                    Set<Integer> set = C1042120d7H.LIZ;
                    if (str != null) {
                        charSequenceSubSequence = str.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd());
                    } else {
                        charSequenceSubSequence = null;
                    }
                    String strValueOf = String.valueOf(charSequenceSubSequence);
                    if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
                        num = awemeLIZIZ.duration;
                    } else {
                        num = null;
                    }
                    if (!C1042120d7H.LIZ(num, strValueOf, strRelease)) {
                        return;
                    }
                    VideoCommentPageParam videoCommentPageParam = param.LJIILL;
                    if (videoCommentPageParam != null) {
                        boolValueOf = Boolean.valueOf(videoCommentPageParam.getCanShowTimeComment());
                    } else {
                        boolValueOf = null;
                    }
                    InterfaceC1039280d2h interfaceC1039280d2h = param.LJIILLIIL;
                    if (interfaceC1039280d2h != null) {
                        context2 = interfaceC1039280d2h.getContext();
                    } else {
                        context2 = null;
                    }
                    InterfaceC1039280d2h interfaceC1039280d2h2 = param.LJIILLIIL;
                    if (interfaceC1039280d2h2 != null) {
                        fragment = interfaceC1039280d2h2.getFragment();
                    } else {
                        fragment = null;
                    }
                    CommentRoot<?> commentRoot2 = param.LJI;
                    if (commentRoot2 != null) {
                        awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2);
                    }
                    if (TimeCommentExp.LIZ() && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && awemeLIZIZ2 != null && C1042120d7H.LIZ.contains(Integer.valueOf(awemeLIZIZ2.getAwemeType())) && !C1045080dC3.LIZ(context2) && !(fragment instanceof ReplyTreeListFragment) && !C1044620dBJ.LJJJ(awemeLIZIZ2) && !awemeLIZIZ2.isStory()) {
                        textExtraStruct.setClickable(true);
                        if (!param.LJIIJ) {
                            i = R.color.__res_0x7f0601f4;
                        } else {
                            i = R.color.Secondary;
                        }
                        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                        if (((Number) TimeCommentExp.LIZ.getValue()).intValue() == 2) {
                            z = true;
                        }
                        textExtraStruct.setCustomSpan(new C1042130d7I(numValueOf, z));
                    }
                }
            }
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
