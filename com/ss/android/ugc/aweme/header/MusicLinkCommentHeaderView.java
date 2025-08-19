package com.ss.android.ugc.aweme.header;

import X.C1032050cr2;
import X.C1041280d5v;
import X.C2199171AvQ;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.CommentBarAnchor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.social.IMusicSocialExportService;
import com.ss.android.ugc.aweme.dsp.social.IMusicSocialService;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import com.ss.android.ugc.aweme.dsp.social.MusicSocialExportServiceImpl;
import com.ss.android.ugc.aweme.dsp.social.MusicSocialServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicLinkCommentHeaderView extends AbsCommentHeaderViewExt {
    public final MusicAndSearchTopBarPriority f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10335m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final TopBarBusinessType LJ() {
        return TopBarBusinessType.RELATED_MUSIC;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final int LIZJ() {
        CommentRoot<?> commentRoot;
        double d;
        IMusicSocialService iMusicSocialServiceLJIIIIZZ = MusicSocialServiceImpl.LJIIIIZZ();
        C1032050cr2 c1032050cr2 = this.b;
        if (c1032050cr2 != null) {
            commentRoot = c1032050cr2.LIZ;
        } else {
            commentRoot = null;
        }
        CommentBarAnchor commentBarAnchorLJ = iMusicSocialServiceLJIIIIZZ.LJ(commentRoot);
        if (commentBarAnchorLJ != null && commentBarAnchorLJ.getCommentAnchorType() == 1) {
            d = 54.0d;
        } else {
            d = 45.0d;
        }
        return UnitUtils.dp2px(d);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final boolean LJII(C1032050cr2 c1032050cr2) {
        CommentRoot<?> commentRoot = c1032050cr2.LIZ;
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority = this.f;
        if (commentRoot == null) {
            return false;
        }
        return MusicSocialServiceImpl.LJIIIIZZ().LIZJ(commentRoot, musicAndSearchTopBarPriority);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final void LJFF(View v) {
        IMusicSocialExportService iMusicSocialExportServiceLIZIZ;
        CommentRoot<?> commentRoot;
        Intrinsics.checkNotNullParameter(v, "v");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicSocialExportService.class, false);
        if (serviceFromMap != null) {
            iMusicSocialExportServiceLIZIZ = (IMusicSocialExportService) serviceFromMap;
        } else {
            iMusicSocialExportServiceLIZIZ = MusicSocialExportServiceImpl.LIZIZ();
        }
        C1032050cr2 c1032050cr2 = this.b;
        String eventType = null;
        if (c1032050cr2 != null) {
            commentRoot = c1032050cr2.LIZ;
            VideoCommentPageParam videoCommentPageParam = c1032050cr2.LIZIZ;
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            }
        } else {
            commentRoot = null;
        }
        iMusicSocialExportServiceLIZIZ.LIZ(commentRoot, eventType, v.getContext(), C2199171AvQ.LIZ(GuideUseLunaScene.COMMENT_TOP_BAR));
    }

    public MusicLinkCommentHeaderView(MusicAndSearchTopBarPriority priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.f = priority;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 754));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 752));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 755));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 753));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 751));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 750));
        this.f10335m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 748));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 749));
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt
    public final void LJI(boolean z) {
        Integer numValueOf;
        String enterFrom;
        VideoCommentPageParam videoCommentPageParam;
        CommentRoot<?> commentRoot;
        boolean z2;
        CommentRoot<?> commentRoot2;
        CommentColorMode commentColorModeYk1;
        int iLIZ;
        String string;
        String enterFrom2;
        VideoCommentPageParam videoCommentPageParam2;
        CommentRoot<?> commentRoot3;
        String guideContent;
        String bonusContent;
        CommentColorMode commentColorModeYk12;
        String musicName;
        String string2;
        View view;
        CommentRoot<?> commentRoot4 = null;
        if (z) {
            Integer num = 0;
            if (num != null && (view = this.a) != null) {
                view.setVisibility(num.intValue());
            }
            IMusicSocialService iMusicSocialServiceLJIIIIZZ = MusicSocialServiceImpl.LJIIIIZZ();
            C1032050cr2 c1032050cr2 = this.b;
            if (c1032050cr2 != null) {
                commentRoot = c1032050cr2.LIZ;
            } else {
                commentRoot = null;
            }
            CommentBarAnchor commentBarAnchorLJ = iMusicSocialServiceLJIIIIZZ.LJ(commentRoot);
            if (commentBarAnchorLJ != null && commentBarAnchorLJ.getCommentAnchorType() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                View view2 = (View) this.g.getValue();
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = (View) this.k.getValue();
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                IMusicSocialService iMusicSocialServiceLJIIIIZZ2 = MusicSocialServiceImpl.LJIIIIZZ();
                C1032050cr2 c1032050cr22 = this.b;
                if (c1032050cr22 != null) {
                    commentRoot3 = c1032050cr22.LIZ;
                } else {
                    commentRoot3 = null;
                }
                CommentBarAnchor commentBarAnchorLJ2 = iMusicSocialServiceLJIIIIZZ2.LJ(commentRoot3);
                TextView textView = (TextView) this.l.getValue();
                if (textView != null) {
                    if (commentBarAnchorLJ2 == null || (string2 = commentBarAnchorLJ2.getPreTitle()) == null) {
                        Context context = this.c;
                        if (context != null) {
                            string2 = context.getString(R.string.__res_0x7f110a2a);
                        } else {
                            string2 = null;
                        }
                    }
                    textView.setText(string2);
                }
                TextView textView2 = (TextView) this.f10335m.getValue();
                String strRelease = "";
                if (textView2 != null) {
                    if (commentBarAnchorLJ2 == null || (musicName = commentBarAnchorLJ2.getMusicName()) == null) {
                        musicName = "";
                    }
                    textView2.setText(musicName);
                }
                if (commentBarAnchorLJ2 != null) {
                    String bonusContent2 = commentBarAnchorLJ2.getBonusContent();
                    if (bonusContent2 != null && bonusContent2.length() > 0) {
                        strRelease = bonusContent2;
                    }
                    guideContent = commentBarAnchorLJ2.getGuideContent();
                    bonusContent = commentBarAnchorLJ2.getBonusContent();
                } else {
                    guideContent = null;
                    bonusContent = null;
                }
                if (StringExtKt.isNotNullOrEmpty(bonusContent)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append((char) 183);
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                if (guideContent == null) {
                    guideContent = "点击去听完整版";
                }
                sb2.append(guideContent);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (strRelease2.length() == 0) {
                    TextView textView3 = (TextView) this.n.getValue();
                    if (textView3 != null) {
                        textView3.setText(strRelease2);
                    }
                } else {
                    TextView textView4 = (TextView) this.n.getValue();
                    if (textView4 != null) {
                        textView4.setText(strRelease2);
                    }
                }
                Context context2 = this.c;
                if (context2 instanceof FragmentActivity) {
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context2);
                    if (commentColorViewModelLIZIZ == null || (commentColorModeYk12 = commentColorViewModelLIZIZ.Yk1()) == null) {
                        commentColorModeYk12 = CommentColorMode.MODE_LIGHT;
                    }
                    TextView textView5 = (TextView) this.l.getValue();
                    if (textView5 != null) {
                        Context context3 = this.c;
                        Intrinsics.checkNotNull(context3);
                        textView5.setTextColor(CommentColorUtil.LIZ(context3, R.color.TextPrimary, commentColorModeYk12));
                    }
                    TextView textView6 = (TextView) this.f10335m.getValue();
                    if (textView6 != null) {
                        Context context4 = this.c;
                        Intrinsics.checkNotNull(context4);
                        textView6.setTextColor(CommentColorUtil.LIZ(context4, R.color.TextPrimary, commentColorModeYk12));
                    }
                    TextView textView7 = (TextView) this.n.getValue();
                    if (textView7 != null) {
                        Context context5 = this.c;
                        Intrinsics.checkNotNull(context5);
                        textView7.setTextColor(CommentColorUtil.LIZ(context5, R.color.__res_0x7f060198, commentColorModeYk12));
                    }
                }
            } else {
                View view4 = (View) this.k.getValue();
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                View view5 = (View) this.g.getValue();
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                IMusicSocialService iMusicSocialServiceLJIIIIZZ3 = MusicSocialServiceImpl.LJIIIIZZ();
                C1032050cr2 c1032050cr23 = this.b;
                if (c1032050cr23 != null) {
                    commentRoot2 = c1032050cr23.LIZ;
                } else {
                    commentRoot2 = null;
                }
                CommentBarAnchor commentBarAnchorLJ3 = iMusicSocialServiceLJIIIIZZ3.LJ(commentRoot2);
                TextView textView8 = (TextView) this.i.getValue();
                if (textView8 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    if (commentBarAnchorLJ3 == null || (string = commentBarAnchorLJ3.getPreTitle()) == null) {
                        Context context6 = this.c;
                        if (context6 != null) {
                            string = context6.getString(R.string.__res_0x7f110a2b);
                        } else {
                            string = null;
                        }
                    }
                    sb3.append(string);
                    sb3.append(": ");
                    textView8.setText(StringBuilderCache.release(sb3));
                }
                TextView textView9 = (TextView) this.j.getValue();
                if (textView9 != null) {
                    textView9.setText(MusicSocialServiceImpl.LJIIIIZZ().LJII(commentBarAnchorLJ3));
                }
                Context context7 = this.c;
                if (context7 instanceof FragmentActivity) {
                    Intrinsics.checkNotNull(context7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    CommentColorViewModel commentColorViewModelLIZIZ2 = C1041280d5v.LIZIZ((FragmentActivity) context7);
                    if (commentColorViewModelLIZIZ2 == null || (commentColorModeYk1 = commentColorViewModelLIZIZ2.Yk1()) == null) {
                        commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                    }
                    ImageView imageView = (ImageView) this.h.getValue();
                    if (imageView != null) {
                        Context context8 = this.c;
                        Intrinsics.checkNotNull(context8);
                        imageView.setImageDrawable(CommentColorUtil.LIZIZ(context8, R.drawable.__res_0x7f08085c, commentColorModeYk1));
                    }
                    TextView textView10 = (TextView) this.i.getValue();
                    if (textView10 != null) {
                        Context context9 = this.c;
                        Intrinsics.checkNotNull(context9);
                        textView10.setTextColor(CommentColorUtil.LIZ(context9, R.color.TextSecondary, commentColorModeYk1));
                    }
                    TextView textView11 = (TextView) this.j.getValue();
                    if (textView11 != null) {
                        if (commentColorModeYk1 == CommentColorMode.MODE_DARK) {
                            Context context10 = this.c;
                            Intrinsics.checkNotNull(context10);
                            iLIZ = CommentColorUtil.LIZ(context10, R.color.__res_0x7f060111, commentColorModeYk1);
                        } else {
                            Context context11 = this.c;
                            Intrinsics.checkNotNull(context11);
                            iLIZ = CommentColorUtil.LIZ(context11, R.color.__res_0x7f0601f4, commentColorModeYk1);
                        }
                        textView11.setTextColor(iLIZ);
                    }
                }
            }
            IMusicSocialService iMusicSocialServiceLJIIIIZZ4 = MusicSocialServiceImpl.LJIIIIZZ();
            C1032050cr2 c1032050cr24 = this.b;
            if (c1032050cr24 != null && (videoCommentPageParam2 = c1032050cr24.LIZIZ) != null) {
                enterFrom2 = videoCommentPageParam2.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            C1032050cr2 c1032050cr25 = this.b;
            if (c1032050cr25 != null) {
                commentRoot4 = c1032050cr25.LIZ;
            }
            iMusicSocialServiceLJIIIIZZ4.LIZLLL(commentRoot4, enterFrom2);
            return;
        }
        View view6 = this.a;
        if (view6 == null || (numValueOf = Integer.valueOf(view6.getVisibility())) == null || numValueOf.intValue() != 0) {
            return;
        }
        IMusicSocialService iMusicSocialServiceLJIIIIZZ5 = MusicSocialServiceImpl.LJIIIIZZ();
        C1032050cr2 c1032050cr26 = this.b;
        if (c1032050cr26 != null && (videoCommentPageParam = c1032050cr26.LIZIZ) != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1032050cr2 c1032050cr27 = this.b;
        if (c1032050cr27 != null) {
            commentRoot4 = c1032050cr27.LIZ;
        }
        iMusicSocialServiceLJIIIIZZ5.LIZLLL(commentRoot4, enterFrom);
    }
}
