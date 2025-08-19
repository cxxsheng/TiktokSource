package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C1035520cwd;
import X.C1035830cx8;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentfeed.ScrollableCommentTextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHContentUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedVHContentUIModule extends QUIModule {
    public final CommentFeedFragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHContentUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final CommentFeedFragment commentFeedFragment = this.a;
        return new AbstractC1035510cwc(commentFeedFragment) { // from class: X.0d5m
            @Override // X.AbstractC1035870cxC
            public final boolean Z() {
                return true;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedVHContentUIModule.class;
            }

            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                String text;
                Comment comment = this.g;
                if (comment != null) {
                    text = comment.getText();
                } else {
                    text = null;
                }
                return StringExtKt.isNotNullOrEmpty(text);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commentFeedFragment);
                Intrinsics.checkNotNullParameter(commentFeedFragment, "fragment");
            }

            @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C1035830cx8 c1035830cx8;
                CommentRoot<?> commentRoot;
                final Comment comment;
                VideoCommentPageParam videoCommentPageParam;
                super.onBind(qModel);
                final Aweme aweme = this.h;
                if (aweme == null || (c1035830cx8 = this.d) == null || (commentRoot = c1035830cx8.LJI) == null || (comment = this.g) == null) {
                    return;
                }
                final ScrollableCommentTextView scrollableCommentTextView = (ScrollableCommentTextView) getQuery().find(R.id.wzj).view();
                IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
                if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 1) {
                    ViewGroup.LayoutParams layoutParams = scrollableCommentTextView.getLayoutParams();
                    layoutParams.width -= DuxUnitExtensionKt.dp2px(18);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollableCommentTextView, layoutParams);
                }
                scrollableCommentTextView.setOnScrollListener(new InterfaceC834770Wi8() { // from class: X.0d5o
                    @Override // X.InterfaceC834770Wi8
                    public final void onScrollStart() {
                        C1048920dIF.LIZIZ(comment, aweme.commentFeedOuterAweme, "slide_show_more");
                    }
                });
                ViewCompat.setAccessibilityDelegate(scrollableCommentTextView, new AccessibilityDelegateCompat() { // from class: X.0rF8
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        host.setClickable(false);
                        info.setClickable(false);
                        host.setLongClickable(false);
                        info.setLongClickable(false);
                    }
                });
                if (C1038580d1Z.LIZIZ()) {
                    C1044620dBJ.LJJJJZI(scrollableCommentTextView, -1, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
                } else if (C1059240dYt.LIZ()) {
                    C1044620dBJ.LJJJJZI(scrollableCommentTextView, -1, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 73, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
                }
                C1035830cx8 c1035830cx82 = this.d;
                if (c1035830cx82 != null && (videoCommentPageParam = c1035830cx82.LJIIIIZZ) != null) {
                    CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
                    commentViewHolderParam.setLongComment(null);
                    commentViewHolderParam.LJIIJ(Boolean.TRUE);
                    String text = comment.getText();
                    int i = 0;
                    if (text == null || text.length() == 0) {
                        i = 8;
                    }
                    scrollableCommentTextView.setVisibility(i);
                    final C1041220d5p c1041220d5p = new C1041220d5p(scrollableCommentTextView, comment, commentRoot, videoCommentPageParam);
                    TimonTransmit.android_view_View_post(scrollableCommentTextView, new Runnable() { // from class: X.0d5n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean zBooleanValue;
                            int i2;
                            c1041220d5p.LJIIJ = scrollableCommentTextView.getMeasuredWidth();
                            c1041220d5p.LJIIIZ(true);
                            C1041190d5m c1041190d5m = this;
                            ScrollableCommentTextView scrollableCommentTextView2 = scrollableCommentTextView;
                            Comment comment2 = comment;
                            c1041190d5m.getClass();
                            Boolean boolIsLongComment = comment2.getCommentViewHolderParam().isLongComment();
                            if (boolIsLongComment != null) {
                                zBooleanValue = boolIsLongComment.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            scrollableCommentTextView2.setIsCanScroll(zBooleanValue);
                            Query queryFind = c1041190d5m.getQuery().find(R.id.d_t_res_0x7f0a1fe7);
                            int i3 = 8;
                            if (zBooleanValue) {
                                i2 = 8;
                            } else {
                                i2 = 0;
                            }
                            queryFind.visibility(i2);
                            QUIManager uiManager = getQContext().getUiManager();
                            String text2 = comment.getText();
                            if (text2 != null && text2.length() != 0) {
                                i3 = 0;
                            }
                            uiManager.setVisibility(CommentFeedVHContentUIModule.class, i3);
                        }
                    });
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHContentUIModule(CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1035520cwd c1035520cwd;
        C1035830cx8 c1035830cx8;
        if (qModel instanceof C1035520cwd) {
            c1035520cwd = (C1035520cwd) qModel;
        } else {
            c1035520cwd = null;
        }
        if (c1035520cwd == null || (c1035830cx8 = c1035520cwd.c) == null || !c1035830cx8.LJIIZILJ) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wzj)) == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
