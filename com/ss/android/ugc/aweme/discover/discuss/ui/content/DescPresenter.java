package com.ss.android.ugc.aweme.discover.discuss.ui.content;

import X.C0Y2V;
import X.C0YCE;
import X.C1CNV;
import X.InterfaceC863880Xnz;
import X.ViewOnTouchListenerC1210960hVb;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.discover.absettings.TopicCommentDescMaxLinesAB;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentFoldAnimationUtil;
import com.ss.android.ugc.aweme.discover.widget.SearchCommentTextView;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class DescPresenter extends C0Y2V<InterfaceC863880Xnz> {
    public static final int g;
    public SearchCommentTextView c;
    public boolean d;
    public Function1<? super View, Unit> e;
    public Function1<? super String, Unit> f;

    static {
        Lazy lazy = TopicCommentDescMaxLinesAB.LIZ;
        g = ((Number) TopicCommentDescMaxLinesAB.LIZ.getValue()).intValue();
    }

    public final int W() {
        int i;
        if (this.d) {
            i = 16;
        } else {
            i = 24;
        }
        return UIUtils.getScreenWidth(getView().getContext()) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
    }

    @Override // X.C0Y2V
    public final void U() {
        final SearchCommentTextView searchCommentTextView = (SearchCommentTextView) getQuery().find(R.id.tv_desc).viewNullable();
        if (searchCommentTextView != null) {
            RtlHelperKt.adjustRtlInList(searchCommentTextView);
            searchCommentTextView.setBreakStrategy(0);
            searchCommentTextView.setMaxLines(g);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchCommentTextView, new ViewOnTouchListenerC1210960hVb());
            searchCommentTextView.setMovementMethod(LinkMovementMethod.getInstance());
            final MovementMethod movementMethod = searchCommentTextView.getMovementMethod();
            if (movementMethod != null) {
                searchCommentTextView.setMovementMethod(new MovementMethod(searchCommentTextView, movementMethod) { // from class: X.1Epv
                    public final MovementMethod LIZ;
                    public final /* synthetic */ SearchCommentTextView LIZIZ;

                    @Override // android.text.method.MovementMethod
                    public final boolean canSelectArbitrarily() {
                        return this.LIZ.canSelectArbitrarily();
                    }

                    @Override // android.text.method.MovementMethod
                    public final void initialize(TextView textView, Spannable spannable) {
                        this.LIZ.initialize(textView, spannable);
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onGenericMotionEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
                        return this.LIZ.onGenericMotionEvent(textView, spannable, motionEvent);
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onKeyDown(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
                        return this.LIZ.onKeyDown(textView, spannable, i, keyEvent);
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onKeyOther(TextView textView, Spannable spannable, KeyEvent keyEvent) {
                        return this.LIZ.onKeyOther(textView, spannable, keyEvent);
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onKeyUp(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
                        return this.LIZ.onKeyUp(textView, spannable, i, keyEvent);
                    }

                    @Override // android.text.method.MovementMethod
                    public final void onTakeFocus(TextView textView, Spannable spannable, int i) {
                        this.LIZ.onTakeFocus(textView, spannable, i);
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onTrackballEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
                        return this.LIZ.onTrackballEvent(textView, spannable, motionEvent);
                    }

                    {
                        Intrinsics.checkNotNullParameter(movementMethod, "movementMethod");
                        this.LIZ = movementMethod;
                    }

                    @Override // android.text.method.MovementMethod
                    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
                        this.LIZIZ.w = this.LIZ.onTouchEvent(textView, spannable, motionEvent);
                        return this.LIZIZ.w;
                    }
                });
            }
        } else {
            searchCommentTextView = null;
        }
        this.c = searchCommentTextView;
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        Comment comment;
        InterfaceC863880Xnz interfaceC863880Xnz = (InterfaceC863880Xnz) qModel;
        if (interfaceC863880Xnz instanceof C0YCE) {
            this.d = false;
        } else {
            this.d = true;
        }
        if (interfaceC863880Xnz != null) {
            comment = interfaceC863880Xnz.getComment();
        } else {
            comment = null;
        }
        SearchCommentTextView searchCommentTextView = this.c;
        if (searchCommentTextView != null) {
            if (comment == null) {
                searchCommentTextView.setVisibility(8);
                return;
            }
            searchCommentTextView.setVisibility(0);
            comment.setCommentViewHolderParam(new CommentViewHolderParam(null));
            X(comment);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchCommentTextView, new ACListenerS40S0100000_2(this, 1850));
        }
    }

    public final void V(Comment comment) {
        Object obj;
        final SearchCommentTextView searchCommentTextView = this.c;
        if (searchCommentTextView != null) {
            int height = searchCommentTextView.getHeight();
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            commentViewHolderParam.setFolded(Boolean.FALSE);
            commentViewHolderParam.setOnSpanClick(new ALambdaS549S0200000_24(this, comment, 56));
            X(comment);
            StaticLayout staticLayoutLIZ = C1CNV.LIZ(comment, searchCommentTextView, comment.getText(), W());
            if (staticLayoutLIZ != null) {
                int height2 = staticLayoutLIZ.getHeight();
                FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
                Lazy lazy = CommentFoldAnimationUtil.LIZ;
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0d5t
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        searchCommentTextView.setClickable(true);
                        TimonTransmit.android_animation_Animator_removeListener(animation, this);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        searchCommentTextView.setClickable(false);
                    }
                };
                if (height == height2) {
                    Object value = CommentFoldAnimationUtil.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-emptyAnimator>(...)");
                    obj = value;
                } else {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, height2);
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(searchCommentTextView, 77));
                    if (valueAnimatorOfInt.isRunning()) {
                        valueAnimatorOfInt.cancel();
                    }
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListenerAdapter);
                    obj = valueAnimatorOfInt;
                }
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(obj);
                feedLongDescAnimator.getClass();
                FeedLongDescAnimator.LIZ(listListOf, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(final com.ss.android.ugc.aweme.comment.model.Comment r18) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.ui.content.DescPresenter.X(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }
}
