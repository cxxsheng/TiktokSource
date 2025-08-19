package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1037950d0Y;
import X.C0BMF;
import X.C0O3W;
import X.C1035250cwC;
import X.C1035680cwt;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1039470d30;
import X.C1039560d39;
import X.C1039670d3K;
import X.C1041280d5v;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1042100d7F;
import X.C1046170dDo;
import X.C1052960dOl;
import X.C10W6;
import X.C1CNU;
import X.C644350P9a;
import X.C800202xh;
import X.InterfaceC1039280d2h;
import X.InterfaceC1041020d5V;
import X.InterfaceC1041080d5b;
import X.InterfaceC1041170d5k;
import X.InterfaceC1051350dMA;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.os.Trace;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.experiment.CommentBigFontSpaceConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentTextExtendAnimationFixSettings;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentFoldAnimationUtil;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class BaseContentComponent extends AbstractC1037950d0Y {
    public static final HashMap<Integer, ICommentSpanDelegate> LJIIL = new HashMap<>();
    public CommentTextView LJII;
    public CmtModel LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 211));

    public abstract void LIZ();

    public abstract String LJJIFFI();

    public void LJJIIZI(User user, Comment comment) {
    }

    public void LJJIJ(User user, Comment comment) {
    }

    public void LJJIJIIJI(CommentTextView commentTextView) {
    }

    public abstract void LJJIJIL();

    public final void LJJI() {
        VideoCommentPageParam videoCommentPageParamLIZ;
        C644350P9a c644350P9a;
        Comment comment;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        Comment comment3;
        CommentItemViewState commentItemViewState2;
        Comment comment4;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        NotLoginParam notLoginParam;
        InterfaceC1039280d2h interfaceC1039280d2h;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        CommentRoot<?> commentRootLJJIII = null;
        if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
            videoCommentPageParamLIZ = interfaceC1039280d2h.LIZ();
        } else {
            videoCommentPageParamLIZ = null;
        }
        if (videoCommentPageParamLIZ != null && (notLoginParam = videoCommentPageParamLIZ.getNotLoginParam()) != null && notLoginParam.isShowLoginGuide()) {
            C1052960dOl.LJIIIIZZ(LJIIIZ(), "comment_extend_button", videoCommentPageParamLIZ, null);
            C1052960dOl.LJI("点击展开评论后跳转登录面板");
            return;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            c644350P9a = vHSharedDataComponentLIZIZ2.LJIIIIZZ;
        } else {
            c644350P9a = null;
        }
        C1039670d3K.LIZ(c644350P9a);
        final CommentTextView commentTextView = this.LJII;
        if (commentTextView != null) {
            final int height = commentTextView.getHeight();
            LJJIJIL();
            LIZ();
            User userLIZJ = C10W6.LIZJ();
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState4 = c1037960d0Z.LIZ) != null) {
                comment2 = commentItemViewState4.getComment();
            } else {
                comment2 = null;
            }
            LJJIIZI(userLIZJ, comment2);
            if (((Boolean) CommentTextExtendAnimationFixSettings.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(commentTextView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1M
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(commentTextView.getViewTreeObserver(), this);
                        BaseContentComponent baseContentComponent = this;
                        CommentTextView commentTextView2 = commentTextView;
                        baseContentComponent.LJJIIZ(commentTextView2, height, commentTextView2.getMeasuredHeight(), false);
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076890e1M.class.getName());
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
            } else {
                String strLJJIFFI = LJJIFFI();
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState2 = c1037960d0Z2.LIZ) != null) {
                    comment3 = commentItemViewState2.getComment();
                } else {
                    comment3 = null;
                }
                StaticLayout staticLayoutLIZ = C1CNU.LIZ(comment3, commentTextView, strLJJIFFI, LJJII(), 15.0f);
                if (staticLayoutLIZ != null) {
                    LJJIIZ(commentTextView, height, staticLayoutLIZ.getHeight(), true);
                }
            }
            User userLIZJ2 = C10W6.LIZJ();
            C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z3 != null && (commentItemViewState3 = c1037960d0Z3.LIZ) != null) {
                comment4 = commentItemViewState3.getComment();
            } else {
                comment4 = null;
            }
            LJJIJ(userLIZJ2, comment4);
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z4 != null && (commentItemViewState = c1037960d0Z4.LIZ) != null) {
                comment = commentItemViewState.getComment();
            } else {
                comment = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ3.LJJIIZI();
            } else {
                videoCommentPageParamLJJIIZI = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ4 != null) {
                commentRootLJJIII = vHSharedDataComponentLIZIZ4.LJJIII();
            }
            C1035680cwt.LIZ(comment, videoCommentPageParamLJJIIZI, commentRootLJJIII, "unfold");
        }
        LJJ("cell_longtext_unfold_tap");
    }

    public final int LJJII() {
        boolean z;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        CmtModel cmtModel;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C1046170dDo c1046170dDo2;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        C1035250cwC c1035250cwC;
        ViewGroup viewGroup;
        CommentOrientationViewModel commentOrientationViewModel;
        CommentOrientationViewModel commentOrientationViewModel2;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        int measuredWidth = 0;
        if (vHSharedDataComponentLIZIZ2 != null && (commentOrientationViewModel2 = vHSharedDataComponentLIZIZ2.LJIIJJI) != null && commentOrientationViewModel2.dl1()) {
            z = true;
        } else {
            z = false;
        }
        int i = 88;
        if (z || ((vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (commentOrientationViewModel = vHSharedDataComponentLIZIZ.LJIIJJI) != null && commentOrientationViewModel.e)) {
            int iLIZJ = (int) CommentHelper.LIZJ(LJIIIZ(), true);
            List<Integer> list = VHSharedDataComponent.LJIILJJIL;
            if (C1039470d30.LIZJ(LJIIJJI())) {
                i = 61;
            }
            return iLIZJ - UnitUtils.dp2px(i + 16);
        }
        int screenWidth = UIUtils.getScreenWidth(LJIIIZ());
        List<Integer> list2 = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(LJIIJJI())) {
            i = 60;
        }
        int iDp2px = screenWidth - UnitUtils.dp2px(i + 16);
        if (C1039470d30.LIZIZ(LJIIJJI())) {
            CmtModel cmtModel2 = this.LJIIIIZZ;
            if (cmtModel2 != null && (c1046170dDo2 = cmtModel2.a) != null && (mutableLiveData2 = c1046170dDo2.LIZIZ) != null && (value2 = mutableLiveData2.getValue()) != null && value2.intValue() == 1 && (c1035250cwC = (C1035250cwC) LJIIIIZZ(C1035250cwC.class)) != null && (viewGroup = c1035250cwC.LJIIIZ) != null) {
                measuredWidth = viewGroup.getMeasuredWidth();
            }
        } else if (C1039470d30.LIZ(LJIIJJI()) && (cmtModel = this.LJIIIIZZ) != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LIZIZ) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
            measuredWidth = Constants.LJIILL;
        }
        return iDp2px - measuredWidth;
    }

    public final void LJJ(String actionName) {
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        String strLIZ = C0O3W.LIZ(LJIIL());
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        C1041840d6p.LIZ(new C1041850d6q(actionName, strLIZ, commentRootLJJIII, comment, false, 112), null);
    }

    public final void LJJIJIIJIL(final String str) {
        boolean zLIZLLL;
        int i;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ.LJJIIZI()) != null && videoCommentPageParamLJJIIZI.isSlidesDetail()) {
            zLIZLLL = C1041280d5v.LIZLLL(C1041280d5v.LIZJ());
        } else {
            zLIZLLL = C1038390d1G.LIZLLL(this);
        }
        if (!zLIZLLL) {
            i = R.color.__res_0x7f0601f4;
        } else {
            i = R.color.Secondary;
        }
        CommentTextView commentTextView = this.LJII;
        if (commentTextView != null) {
            commentTextView.setOutSetSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), i));
        }
        CommentTextView commentTextView2 = this.LJII;
        if (commentTextView2 != null) {
            commentTextView2.setSpanClickListener(new CommentTextView.OnSpanClickListener() { // from class: X.0d5J
                @Override // com.ss.android.ugc.aweme.view.CommentTextView.OnSpanClickListener
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    C644350P9a c644350P9a;
                    BaseContentComponent baseContentComponent = this.LIZ;
                    String str2 = str;
                    baseContentComponent.getClass();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(baseContentComponent);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        c644350P9a = vHSharedDataComponentLIZIZ2.LJIIIIZZ;
                    } else {
                        c644350P9a = null;
                    }
                    C1039670d3K.LIZ(c644350P9a);
                    VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(baseContentComponent);
                    if ((vHSharedDataComponentLIZIZ3 != null && vHSharedDataComponentLIZIZ3.LJJ(3)) || textExtraStruct == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("click span type: ");
                    sb.append(textExtraStruct.getType());
                    CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
                    commentLoggerBuilderLIZIZ.LIZLLL = "ContentComponent";
                    commentLoggerBuilderLIZIZ.LIZLLL();
                    ICommentSpanDelegate iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType());
                    if (iCommentSpanDelegateLIZ == null) {
                        return;
                    }
                    iCommentSpanDelegateLIZ.LIZJ(baseContentComponent.LJJIIJZLJL(textExtraStruct, str2));
                }
            });
        }
        CommentTextView commentTextView3 = this.LJII;
        if (commentTextView3 != null) {
            commentTextView3.setOnSpanLongClickListener(new InterfaceC1041080d5b() { // from class: X.0d5L
                @Override // X.InterfaceC1041080d5b
                public final void LIZ(TextExtraStruct textExtraStruct) {
                    ICommentSpanDelegate iCommentSpanDelegateLIZ;
                    CommentTextView commentTextView4;
                    BaseContentComponent baseContentComponent = this.LIZ;
                    String str2 = str;
                    baseContentComponent.getClass();
                    C1039820d3Z c1039820d3Z = (C1039820d3Z) baseContentComponent.LJIIIIZZ(C1039820d3Z.class);
                    if (c1039820d3Z != null && c1039820d3Z.LJJI(0) && (commentTextView4 = baseContentComponent.LJII) != null) {
                        commentTextView4.performHapticFeedback(0);
                    }
                    if (textExtraStruct != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType())) != null) {
                        iCommentSpanDelegateLIZ.LJ(baseContentComponent.LJJIIJZLJL(textExtraStruct, str2));
                    }
                }
            });
        }
        CommentTextView commentTextView4 = this.LJII;
        if (commentTextView4 != null) {
            commentTextView4.setSpanTouchListener(new InterfaceC1041170d5k() { // from class: X.0d5M
                @Override // X.InterfaceC1041170d5k
                public void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
                    ICommentSpanDelegate iCommentSpanDelegateLIZ;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Intrinsics.checkNotNullParameter(event, "event");
                    BaseContentComponent baseContentComponent = this.a;
                    String str2 = str;
                    baseContentComponent.getClass();
                    if (textExtraStruct != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType())) != null) {
                        iCommentSpanDelegateLIZ.LIZLLL(baseContentComponent.LJJIIJZLJL(textExtraStruct, str2), event);
                    }
                }
            });
        }
    }

    public final void LJJIII(CommentTextView commentTextView) {
        int lineHeight;
        ViewGroup.LayoutParams layoutParams;
        Float lineHeight2;
        this.LJII = commentTextView;
        if (commentTextView != null) {
            commentTextView.setScrollYChange(new InterfaceC1041020d5V() { // from class: X.0d1V
                @Override // X.InterfaceC1041020d5V
                public final void onChange(int i) {
                    String eventType;
                    String groupId;
                    CommentItemViewState commentItemViewState;
                    VideoCommentPageParam videoCommentPageParamLJJIIZI;
                    VideoCommentPageParam videoCommentPageParamLJJIIZI2;
                    if (i > 0 && this.LIZ.LJIIIZ <= 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("holder is ");
                        sb.append(this.LIZ.LJIIJJI());
                        String strLIZ = null;
                        C1046610dEW c1046610dEW = new C1046610dEW(StringBuilderCache.release(sb), null);
                        BaseContentComponent baseContentComponent = this.LIZ;
                        Map<String, String> map = c1046610dEW.LIZ;
                        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(baseContentComponent);
                        if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ.LJJIIZI()) != null) {
                            eventType = videoCommentPageParamLJJIIZI2.getEventType();
                        } else {
                            eventType = null;
                        }
                        map.put("enter_from", String.valueOf(eventType));
                        Map<String, String> map2 = c1046610dEW.LIZ;
                        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(baseContentComponent);
                        if (vHSharedDataComponentLIZIZ2 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI()) != null) {
                            groupId = videoCommentPageParamLJJIIZI.getGroupId();
                        } else {
                            groupId = null;
                        }
                        map2.put("aid", String.valueOf(groupId));
                        Map<String, String> map3 = c1046610dEW.LIZ;
                        C1037960d0Z c1037960d0Z = (C1037960d0Z) baseContentComponent.LIZLLL;
                        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                            strLIZ = C1043910dAA.LIZ(commentItemViewState);
                        }
                        map3.put("cid", String.valueOf(strLIZ));
                        c1046610dEW.LIZ.put("error_times", String.valueOf(baseContentComponent.LJIIIZ));
                        c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
                        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
                        ReportType reportType = ReportType.NORMAL;
                        c1064290dh2.getClass();
                        C1064290dh2.LIZLLL("commentlogcomment_content_show_error", c1046610dEW, reportType);
                        this.LIZ.LJIIIZ++;
                    }
                }
            });
        }
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJ(commentTextView);
        }
        if (commentTextView != null) {
            commentTextView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(15.0f, UGCMonitor.EVENT_COMMENT));
            commentTextView.setSpanSize(LargeFontModeService.LIZ().getSpecialPxSize(15.0f, UGCMonitor.EVENT_COMMENT));
        }
        if (commentTextView != null) {
            lineHeight = commentTextView.getLineHeight();
        } else {
            lineHeight = 0;
        }
        this.LJIIJ = lineHeight;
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
        LJJIJIIJI(commentTextView);
        if (commentTextView != null) {
            RtlHelperKt.adjustRtlInList(commentTextView);
            commentTextView.setBreakStrategy(0);
        }
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(LJIIJJI())) {
            if (commentTextView != null) {
                layoutParams = commentTextView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = commentTextView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UnitUtils.dp2px(16);
                commentTextView.requestLayout();
            }
        }
        if (C1038390d1G.LJ(this)) {
            if (commentTextView != null) {
                commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.TextPrimary));
            }
        } else {
            if (!C1038390d1G.LIZLLL(this) || commentTextView == null) {
                return;
            }
            commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060095));
        }
    }

    @Override // X.AbstractC1040350d4Q
    public void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        Activity activity = ViewUtils.getActivity(itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJIIIIZZ = C0BMF.LIZ((FragmentActivity) activity);
    }

    public final void LJJIIJ(String str, List structs) {
        Intrinsics.checkNotNullParameter(structs, "structs");
        Iterator it = structs.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            ICommentSpanDelegate iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct.getType());
            if (iCommentSpanDelegateLIZ != null) {
                iCommentSpanDelegateLIZ.LIZIZ(LJJIIJZLJL(textExtraStruct, str));
            }
        }
        C1042100d7F c1042100d7FLJJIIJZLJL = LJJIIJZLJL(null, str);
        Collection<ICommentSpanDelegate> collectionValues = LJIIL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (ICommentSpanDelegate iCommentSpanDelegate : collectionValues) {
            if (iCommentSpanDelegate != null) {
                iCommentSpanDelegate.LJFF(c1042100d7FLJJIIJZLJL, structs);
            }
        }
    }

    public final C1042100d7F LJJIIJZLJL(TextExtraStruct textExtraStruct, String str) {
        Comment comment;
        boolean zLJJIIZ;
        CommentRoot<?> commentRootLJJIII;
        String strLJJIIJZLJL;
        String strLJJIIJ;
        String str2;
        String strLJJIFFI;
        String eventType;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        InterfaceC1039280d2h interfaceC1039280d2h;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        VideoCommentPageParam videoCommentPageParamLJJIIZI3;
        CmtModel cmtModel;
        CommentItemViewState commentItemViewState;
        View itemView = LJIIJJI().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        CommentTextView commentTextView = this.LJII;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        InterfaceC1051350dMA commentTrackNode = null;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null) {
            zLJJIIZ = vHSharedDataComponentLIZIZ.LJJIIZ();
        } else {
            zLJJIIZ = false;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ2.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ3 != null) {
            strLJJIIJZLJL = vHSharedDataComponentLIZIZ3.LJJIIJZLJL();
        } else {
            strLJJIIJZLJL = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null) {
            strLJJIIJ = vHSharedDataComponentLIZIZ4.LJJIIJ();
        } else {
            strLJJIIJ = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ5 != null && (cmtModel = vHSharedDataComponentLIZIZ5.LJIIL) != null) {
            str2 = cmtModel.q;
        } else {
            str2 = null;
        }
        boolean zBooleanValue = ((Boolean) this.LJIIJJI.getValue()).booleanValue();
        VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ6 != null) {
            strLJJIFFI = vHSharedDataComponentLIZIZ6.LJJIFFI();
        } else {
            strLJJIFFI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ7 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ7 != null && (videoCommentPageParamLJJIIZI3 = vHSharedDataComponentLIZIZ7.LJJIIZI()) != null) {
            eventType = videoCommentPageParamLJJIIZI3.getEventType();
        } else {
            eventType = null;
        }
        Function4<String, String, TextExtraStruct, String, Unit> function4 = new Function4<String, String, TextExtraStruct, String, Unit>() { // from class: com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent$makeSpanDelegateParam$1
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r16, java.lang.String r17, com.ss.android.ugc.aweme.model.TextExtraStruct r18, java.lang.String r19) {
                /*
                    r15 = this;
                    r5 = r19
                    r6 = r18
                    r9 = r17
                    r7 = r16
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.String r9 = (java.lang.String) r9
                    com.ss.android.ugc.aweme.model.TextExtraStruct r6 = (com.ss.android.ugc.aweme.model.TextExtraStruct) r6
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent r1 = r15.this$0
                    r1.getClass()
                    r4 = 0
                    if (r6 == 0) goto L94
                    int r3 = r6.getStart()
                    int r2 = r6.getEnd()
                L25:
                    r14 = 0
                    if (r3 < 0) goto L91
                    if (r3 < r2) goto L91
                    if (r5 == 0) goto L8f
                    int r0 = r5.length()
                L30:
                    if (r2 > r0) goto L91
                    if (r5 == 0) goto L8d
                    int r0 = r5.length()
                L38:
                    if (r3 > r0) goto L91
                    if (r5 == 0) goto L8b
                    java.lang.CharSequence r0 = r5.subSequence(r3, r2)
                L40:
                    java.lang.String r10 = java.lang.String.valueOf(r0)
                L44:
                    if (r6 == 0) goto L4a
                    int r4 = r6.getSubtype()
                L4a:
                    X.0dIG r6 = new X.0dIG
                    java.lang.String r8 = java.lang.String.valueOf(r4)
                    com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r1)
                    if (r0 == 0) goto L89
                    java.lang.String r11 = r0.LJJIIJZLJL()
                L5a:
                    com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r1)
                    if (r0 == 0) goto L87
                    java.lang.String r12 = r0.LJJIFFI()
                L64:
                    com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r1)
                    if (r0 == 0) goto L85
                    java.lang.String r13 = r0.LJJIIJ()
                L6e:
                    S extends X.0b0w r0 = r1.LIZLLL
                    X.0d0Z r0 = (X.C1037960d0Z) r0
                    if (r0 == 0) goto L7c
                    com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
                    if (r0 == 0) goto L7c
                    com.ss.android.ugc.aweme.comment.model.Comment r14 = r0.getComment()
                L7c:
                    r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
                    X.C1048920dIF.LIZLLL(r6)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L85:
                    r13 = r14
                    goto L6e
                L87:
                    r12 = r14
                    goto L64
                L89:
                    r11 = r14
                    goto L5a
                L8b:
                    r0 = r14
                    goto L40
                L8d:
                    r0 = 0
                    goto L38
                L8f:
                    r0 = 0
                    goto L30
                L91:
                    java.lang.String r10 = ""
                    goto L44
                L94:
                    r3 = 0
                    r2 = 0
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent$makeSpanDelegateParam$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        VHSharedDataComponent vHSharedDataComponentLIZIZ8 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ8 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ8.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ9 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ9 != null) {
            interfaceC1039280d2h = vHSharedDataComponentLIZIZ9.LJII;
        } else {
            interfaceC1039280d2h = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ10 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ10 != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ10.LJJIIZI()) != null) {
            commentTrackNode = videoCommentPageParamLJJIIZI2.getCommentTrackNode();
        }
        return new C1042100d7F(itemView, commentTextView, textExtraStruct, str, comment, zLJJIIZ, commentRootLJJIII, strLJJIIJZLJL, strLJJIIJ, str2, zBooleanValue, strLJJIFFI, eventType, function4, videoCommentPageParamLJJIIZI, interfaceC1039280d2h, commentTrackNode, 2048);
    }

    public final Animator LJJIIZ(final CommentTextView commentTextView, int i, int i2, final boolean z) {
        FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
        Lazy lazy = CommentFoldAnimationUtil.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(CommentFoldAnimationUtil.LIZ(commentTextView, i, i2, new AnimatorListenerAdapter() { // from class: X.0d3D
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                commentTextView.setClickable(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                C1043750d9u c1043750d9u;
                MutableLiveData<Integer> mutableLiveData;
                Intrinsics.checkNotNullParameter(animation, "animation");
                commentTextView.setClickable(true);
                TimonTransmit.android_animation_Animator_removeListener(animation, this);
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null && (c1043750d9u = vHSharedDataComponentLIZIZ.LJIIJ) != null && (mutableLiveData = c1043750d9u.u) != null) {
                    mutableLiveData.postValue(Integer.valueOf(this.LJIIL().getBottom()));
                }
                if (z) {
                    CommentTextView commentTextView2 = this.LJII;
                    if (commentTextView2 != null && (layoutParams = commentTextView2.getLayoutParams()) != null) {
                        layoutParams.height = -2;
                    }
                    CommentTextView commentTextView3 = this.LJII;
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
