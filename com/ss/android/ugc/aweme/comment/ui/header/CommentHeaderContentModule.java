package com.ss.android.ugc.aweme.comment.ui.header;

import X.C1035300cwH;
import X.C1038350d1C;
import X.C1039560d39;
import X.C1041180d5l;
import X.C1042100d7F;
import X.C1042140d7J;
import X.C1CNU;
import X.C800202xh;
import X.C846490X2m;
import X.InterfaceC1041080d5b;
import X.InterfaceC1041170d5k;
import X.InterfaceC1042280d7X;
import X.InterfaceC374110Ees;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.os.Trace;
import android.text.StaticLayout;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentBigFontSpaceConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentTextExtendAnimationFixSettings;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.comment.ui.header.CommentHeaderContentModule;
import com.ss.android.ugc.aweme.comment.util.CommentFoldAnimationUtil;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentHeaderContentModule extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public CommentTextView e;
    public int f;
    public final int g;
    public final int h;
    public Comment i;

    public final void LJJIIJ() {
        boolean z;
        boolean z2;
        Comment comment;
        CommentViewHolderParam commentViewHolderParam;
        final CommentTextView commentTextView = this.e;
        if (commentTextView != null) {
            final int height = commentTextView.getHeight();
            Comment comment2 = this.i;
            if (comment2 != null && (commentViewHolderParam = comment2.getCommentViewHolderParam()) != null) {
                commentViewHolderParam.setFolded(Boolean.FALSE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(this, 370));
            }
            LJJIJIIJI(this.i);
            if (((Boolean) CommentTextExtendAnimationFixSettings.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(commentTextView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1N
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(commentTextView.getViewTreeObserver(), this);
                        CommentHeaderContentModule commentHeaderContentModule = this;
                        CommentTextView commentTextView2 = commentTextView;
                        commentHeaderContentModule.LJJIJ(commentTextView2, height, commentTextView2.getMeasuredHeight(), false);
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076900e1N.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                });
                return;
            }
            String strLJI = null;
            if (CommentHelper.LJI(this.i) && ((comment = this.i) == null || comment.getEmoji() == null)) {
                z = true;
            } else {
                z = false;
            }
            Comment comment3 = this.i;
            if (comment3 != null && comment3.isVisitorFirstCmt()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Comment comment4 = this.i;
            if (comment4 != null) {
                strLJI = C1042140d7J.LJI(comment4, false, z, z2, false);
            }
            StaticLayout staticLayoutLIZ = C1CNU.LIZ(this.i, commentTextView, strLJI, UIUtils.getScreenWidth(LJJ()) - UnitUtils.dp2px(this.g + this.h), 15.0f);
            if (staticLayoutLIZ == null) {
                return;
            }
            LJJIJ(commentTextView, height, staticLayoutLIZ.getHeight(), true);
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) throws Resources.NotFoundException {
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        Comment comment = s.LIZ;
        this.i = comment;
        LJJIJIIJI(comment);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentHeaderContentModule(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.g = 60;
        this.h = 16;
    }

    public static void LJJIIJZLJL(CommentHeaderContentModule commentHeaderContentModule) {
        CommentViewHolderParam commentViewHolderParam;
        if (commentHeaderContentModule.e != null) {
            Comment comment = commentHeaderContentModule.i;
            if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
                commentViewHolderParam.setFolded(Boolean.TRUE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(commentHeaderContentModule, 367));
            }
            commentHeaderContentModule.LJJIJIIJI(commentHeaderContentModule.i);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        int lineHeight;
        ViewGroup.LayoutParams layoutParams;
        Float lineHeight2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        CommentTextView commentTextView = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        this.e = commentTextView;
        if (commentTextView != null) {
            commentTextView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(15.0f, UGCMonitor.EVENT_COMMENT));
            commentTextView.setSpanSize(LargeFontModeService.LIZ().getSpecialPxSize(15.0f, UGCMonitor.EVENT_COMMENT));
        }
        if (commentTextView != null) {
            lineHeight = commentTextView.getLineHeight();
        } else {
            lineHeight = 0;
        }
        this.f = lineHeight;
        float fFloatValue = 1.3f;
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            if (commentTextView != null) {
                CommentBigFontSpaceConfig commentBigFontSpaceConfig = C1039560d39.LIZ;
                if (commentBigFontSpaceConfig != null && (lineHeight2 = commentBigFontSpaceConfig.getLineHeight()) != null) {
                    fFloatValue = lineHeight2.floatValue();
                }
                commentTextView.setLineSpacing(0.0f, RangesKt___RangesKt.coerceAtLeast(fFloatValue, 1.1f));
            }
        } else if (commentTextView != null) {
            commentTextView.setLineSpacing(0.0f, 1.3f);
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (commentTextView != null) {
            layoutParams = commentTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = Constants.LJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commentTextView, layoutParams);
        }
        if (commentTextView != null) {
            RtlHelperKt.adjustRtlInList(commentTextView);
            commentTextView.setBreakStrategy(0);
            layoutParams2 = commentTextView.getLayoutParams();
        }
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams3 = commentTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = UnitUtils.dp2px(16);
            commentTextView.requestLayout();
        } else if (commentTextView == null) {
            return;
        }
        commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJ(), R.color.TextPrimary));
    }

    public final void LJJIJIIJI(Comment comment) throws Resources.NotFoundException {
        String text;
        final String strLJI;
        CommentTextView commentTextView;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24;
        CommentTextView commentTextView2;
        ViewGroup.LayoutParams layoutParams;
        if (comment != null) {
            text = comment.getText();
        } else {
            text = null;
        }
        new C1041180d5l(comment, text, this.e, UIUtils.getScreenWidth(LJJ()) - UnitUtils.dp2px(this.g + this.h), null, false, false, 0, false, null, 1792).LIZIZ(false);
        if (comment != null) {
            strLJI = C1042140d7J.LJI(comment, false, false, false, false);
        } else {
            strLJI = null;
        }
        CommentTextView commentTextView3 = this.e;
        if (commentTextView3 != null) {
            commentTextView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJI)) {
            CommentTextView commentTextView4 = this.e;
            if (commentTextView4 != null) {
                commentTextView4.setText(strLJI);
            }
            CommentTextView commentTextView5 = this.e;
            if (commentTextView5 != null && (layoutParams = commentTextView5.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
            CommentTextView commentTextView6 = this.e;
            if (commentTextView6 != null) {
                commentTextView6.requestLayout();
            }
            CommentTextView commentTextView7 = this.e;
            if (commentTextView7 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(commentTextView7) > 0 && (commentTextView2 = this.e) != null) {
                commentTextView2.setScrollY(0);
            }
            CommentTextView commentTextView8 = this.e;
            if (commentTextView8 != null) {
                commentTextView8.setVisibility(0);
            }
            C846490X2m.LIZ(this.e, CommentColorMode.MODE_LIGHT, this.f);
        } else {
            CommentTextView commentTextView9 = this.e;
            if (commentTextView9 != null) {
                commentTextView9.setVisibility(8);
            }
        }
        CommentTextView commentTextView10 = this.e;
        if (commentTextView10 != null) {
            commentTextView10.setImportantForAccessibility(2);
        }
        if (comment != null) {
            CommentTextView commentTextView11 = this.e;
            if (commentTextView11 != null) {
                commentTextView11.setOutSetSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJ(), R.color.__res_0x7f0601f4));
            }
            CommentTextView commentTextView12 = this.e;
            if (commentTextView12 != null) {
                commentTextView12.setSpanClickListener(new CommentTextView.OnSpanClickListener() { // from class: X.0d5K
                    @Override // com.ss.android.ugc.aweme.view.CommentTextView.OnSpanClickListener
                    public final void onClick(View view, TextExtraStruct textExtraStruct) {
                        CommentHeaderContentModule commentHeaderContentModule = this.LIZ;
                        String str = strLJI;
                        commentHeaderContentModule.getClass();
                        if (textExtraStruct != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("click span type: ");
                            sb.append(textExtraStruct.getType());
                            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
                            commentLoggerBuilderLIZIZ.LIZLLL = "ContentComponent";
                            commentLoggerBuilderLIZIZ.LIZLLL();
                            ICommentSpanDelegate iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType());
                            if (iCommentSpanDelegateLIZ != null) {
                                iCommentSpanDelegateLIZ.LIZJ(commentHeaderContentModule.LJJIIZI(textExtraStruct, str));
                            }
                        }
                    }
                });
            }
            CommentTextView commentTextView13 = this.e;
            if (commentTextView13 != null) {
                commentTextView13.setOnSpanLongClickListener(new InterfaceC1041080d5b() { // from class: X.0d5P
                    @Override // X.InterfaceC1041080d5b
                    public final void LIZ(TextExtraStruct textExtraStruct) {
                        ICommentSpanDelegate iCommentSpanDelegateLIZ;
                        CommentHeaderContentModule commentHeaderContentModule = this.LIZ;
                        String str = strLJI;
                        commentHeaderContentModule.getClass();
                        if (textExtraStruct != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType())) != null) {
                            iCommentSpanDelegateLIZ.LJ(commentHeaderContentModule.LJJIIZI(textExtraStruct, str));
                        }
                    }
                });
            }
            CommentTextView commentTextView14 = this.e;
            if (commentTextView14 != null) {
                commentTextView14.setSpanTouchListener(new InterfaceC1041170d5k() { // from class: X.0d5N
                    @Override // X.InterfaceC1041170d5k
                    public void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
                        ICommentSpanDelegate iCommentSpanDelegateLIZ;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Intrinsics.checkNotNullParameter(event, "event");
                        CommentHeaderContentModule commentHeaderContentModule = this.a;
                        String str = strLJI;
                        commentHeaderContentModule.getClass();
                        if (textExtraStruct != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType())) != null) {
                            iCommentSpanDelegateLIZ.LIZLLL(commentHeaderContentModule.LJJIIZI(textExtraStruct, str), event);
                        }
                    }
                });
            }
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                Boolean boolIsFolded = commentViewHolderParam.isFolded();
                if (Intrinsics.areEqual(boolIsFolded, Boolean.TRUE)) {
                    aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 368);
                } else if (Intrinsics.areEqual(boolIsFolded, Boolean.FALSE)) {
                    aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 369);
                } else {
                    aLambdaS855S0100000_24 = null;
                }
                commentViewHolderParam.setOnSpanClick(aLambdaS855S0100000_24);
            }
            List<TextExtraStruct> structs = C1042140d7J.LJIIIZ(comment, true, false, CommentColorMode.MODE_LIGHT, false, null, false, C1042140d7J.LIZ);
            CommentTextView commentTextView15 = this.e;
            if (commentTextView15 != null) {
                commentTextView15.setSpanShowListener(new InterfaceC1042280d7X() { // from class: X.0d5O
                    @Override // X.InterfaceC1042280d7X
                    public final void LIZ(TextExtraStruct textExtraStruct) {
                        ICommentSpanDelegate iCommentSpanDelegateLIZ;
                        CommentHeaderContentModule commentHeaderContentModule = this.LIZ;
                        String str = strLJI;
                        commentHeaderContentModule.getClass();
                        if (textExtraStruct != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType())) != null) {
                            iCommentSpanDelegateLIZ.LIZ(commentHeaderContentModule.LJJIIZI(textExtraStruct, str));
                        }
                    }
                });
            }
            Intrinsics.checkNotNullParameter(structs, "structs");
            Iterator it = ((ArrayList) structs).iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                ICommentSpanDelegate iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType());
                if (iCommentSpanDelegateLIZ != null) {
                    iCommentSpanDelegateLIZ.LIZIZ(LJJIIZI(textExtraStruct, strLJI));
                }
            }
            C1042100d7F c1042100d7FLJJIIZI = LJJIIZI(null, strLJI);
            Collection<ICommentSpanDelegate> collectionValues = BaseContentComponent.LJIIL.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (ICommentSpanDelegate iCommentSpanDelegate : collectionValues) {
                if (iCommentSpanDelegate != null) {
                    iCommentSpanDelegate.LJFF(c1042100d7FLJJIIZI, structs);
                }
            }
            CommentTextView commentTextView16 = this.e;
            if (commentTextView16 != null) {
                CommentDependService.Companion.getClass();
                commentTextView16.setTextExtraList(structs, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
            }
            CommentTextView commentTextView17 = this.e;
            if (commentTextView17 != null && commentTextView17.getHasClickSpan() && (commentTextView = this.e) != null) {
                commentTextView.setImportantForAccessibility(1);
            }
        }
    }

    public final C1042100d7F LJJIIZI(TextExtraStruct textExtraStruct, String str) {
        View view = this.d;
        Intrinsics.checkNotNull(view);
        return new C1042100d7F(view, this.e, textExtraStruct, str, this.i, false, null, null, null, null, false, null, null, (CommentHeaderContentModule$makeSpanDelegateParam$1) new Function4<String, String, TextExtraStruct, String, Unit>() { // from class: com.ss.android.ugc.aweme.comment.ui.header.CommentHeaderContentModule$makeSpanDelegateParam$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, TextExtraStruct textExtraStruct2, String str4) {
                String type = str2;
                Intrinsics.checkNotNullParameter(type, "type");
                return Unit.INSTANCE;
            }
        }, null, null, null, 245696);
    }

    public final Animator LJJIJ(final CommentTextView commentTextView, int i, int i2, final boolean z) {
        FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
        Lazy lazy = CommentFoldAnimationUtil.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(CommentFoldAnimationUtil.LIZ(commentTextView, i, i2, new AnimatorListenerAdapter() { // from class: X.0d3E
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                commentTextView.setClickable(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                commentTextView.setClickable(true);
                TimonTransmit.android_animation_Animator_removeListener(animation, this);
                if (z) {
                    CommentTextView commentTextView2 = this.e;
                    if (commentTextView2 != null && (layoutParams = commentTextView2.getLayoutParams()) != null) {
                        layoutParams.height = -2;
                    }
                    CommentTextView commentTextView3 = this.e;
                    if (commentTextView3 != null) {
                        commentTextView3.requestLayout();
                    }
                }
            }
        }));
        feedLongDescAnimator.getClass();
        return FeedLongDescAnimator.LIZ(listListOf, null);
    }
}
