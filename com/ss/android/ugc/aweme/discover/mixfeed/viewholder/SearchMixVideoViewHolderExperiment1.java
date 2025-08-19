package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.AbstractC867200XtL;
import X.AbstractC868010Xue;
import X.C085A;
import X.C0G0D;
import X.C0QY6;
import X.C0Y0J;
import X.C0Y0K;
import X.C0Y1T;
import X.C0Y4Z;
import X.C1044620dBJ;
import X.C10838045p;
import X.C1090860eNt;
import X.C1167820gO1;
import X.C1184410gom;
import X.C1192970h2a;
import X.C1697760uAl;
import X.C1699130uCy;
import X.C21629419e5;
import X.C21629519e6;
import X.C860140Xhx;
import X.C860160Xhz;
import X.C861040XjP;
import X.C861580XkH;
import X.C862500Xll;
import X.C864440Xot;
import X.C867210XtM;
import X.C867980Xub;
import X.C868020Xuf;
import X.C868030Xug;
import X.C869900Xxh;
import X.C870870XzG;
import X.C870990XzS;
import X.C877450YNo;
import X.C878950YTi;
import X.C885630Yhy;
import X.C899050Z8q;
import X.C915950Zpm;
import X.InterfaceC2238708j8;
import X.InterfaceC867220XtN;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import Y.ACListenerS34S0200000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumAnchorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleV2MobBugfix;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixLightModeUiUpdateExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixVideoCardUiStyleExperiment;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderOtherOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.widget.SearchHorizontalSlideAlbumLayout;
import com.ss.android.ugc.aweme.discover.widget.SearchNewFlexLayout;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.l;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerify;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerifyV2;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.movie.view.FeedMvTagView;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.abtest.experiment.InteractionSizeExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGeneralTextInfoGovern;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchMixVideoViewHolderExperiment1 extends SearchMixVideoViewHolder implements InterfaceC887490Yky, InterfaceC887450Yku {
    public final SearchPhotoAlbumOptHelper A7;
    public C862500Xll B7;
    public View C7;
    public SearchIntermediateViewModel D7;
    public SearchTabStatusViewModel E7;
    public boolean F7;
    public final AObjectS159S0100000_21 G7;
    public final AObjectS159S0100000_21 H7;
    public final Lazy I7;
    public final Lazy g7;
    public final PaidCover h7;
    public final C867980Xub i7;
    public final Lazy j7;
    public final Lazy k7;
    public final C0Y0K l7;
    public final Lazy m7;
    public final Lazy n7;
    public final C0Y0K o7;
    public final Lazy p7;
    public final C0Y0K q7;
    public final Lazy r7;
    public final Lazy s7;
    public final int t7;
    public final Lazy u7;
    public final View v7;
    public View w7;
    public SearchNewFlexLayout x7;
    public View y7;
    public SearchHorizontalSlideAlbumLayout z7;

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void F2() {
    }

    public int N6() {
        return R.layout.__res_0x7f0d3172;
    }

    public int O6() {
        return R.id.zaj;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void R3(long j) {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void V3() {
    }

    @Override // X.InterfaceC887450Yku
    public IFeedbackEntrance g() {
        return null;
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void onPause() {
        super.onPause();
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    public AbstractC867200XtL M6() {
        return new C878950YTi();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void C2() {
        if (!SearchVideoCardPerformanceOptimize.LIZ()) {
            super.C2();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final boolean C5() {
        return !C861040XjP.LIZ(this.b);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void D2() {
        ViewGroup viewGroup;
        if (!SearchMixVideoViewHolderOtherOptimize.LIZ() && (viewGroup = this.f2482O) != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.g7.getValue();
    }

    public void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public void j4() {
        super.j4();
        this.h7.LJII();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void A2() {
        if (SearchVideoCardPerformanceOptimize.LIZ()) {
            this.Q.setVisibility(8);
        } else {
            super.A2();
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void G2() {
        FrameLayout frameLayout;
        super.G2();
        AvatarImageView avatarImageView = this.l;
        if (avatarImageView != null && avatarImageView.getVisibility() == 8 && (frameLayout = this.j) != null) {
            frameLayout.requestLayout();
        }
        z5();
        P6();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            Lazy lazy = SearchTools.LIZ;
            FragmentActivity fragmentActivityLJIIIZ = SearchTools.LJIIIZ(this.itemView);
            if (fragmentActivityLJIIIZ == null) {
                return SearchTools.LIZIZ();
            }
            return fragmentActivityLJIIIZ;
        }
        return context;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void B3() {
        super.B3();
        if (C861040XjP.LIZ(this.b) && SearchAlbumStyleV2MobBugfix.LIZ()) {
            this.F7 = false;
            if (SearchAlbumStyleAB.LJ()) {
                SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.A7;
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                Aweme aweme = this.b;
                searchPhotoAlbumOptHelper.getClass();
                SearchPhotoAlbumOptHelper.LIZLLL(searchHorizontalSlideAlbumLayout, aweme);
            }
            C862500Xll c862500Xll = this.B7;
            if (c862500Xll != null) {
                c862500Xll.LIZIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void I2() {
        TextView textView = this.A;
        if (textView == null) {
            return;
        }
        int iLIZLLL = C877450YNo.LIZLLL(this.b);
        if (iLIZLLL != 2) {
            if (iLIZLLL != 3) {
                textView.setVisibility(8);
                return;
            }
            String strLJ = C877450YNo.LJ(this.b);
            textView.setVisibility(0);
            textView.setText(strLJ);
            return;
        }
        textView.setVisibility(0);
        textView.setText(R.string.__res_0x7f11b76a);
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void T3() {
        C870990XzS c870990XzS = this.h7.LJIJ;
        if (c870990XzS == null || !c870990XzS.LJII) {
            super.T3();
        }
        int iLJFF = C0Y4Z.LJFF(this.b);
        if (iLJFF != 0) {
            if (iLJFF == 1 || iLJFF == 2) {
                this.h7.LJJJJLL(false);
            }
        } else {
            this.h7.LJJJJZ(false);
        }
        this.i7.LJJJJLL(false);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public void g3() {
        super.g3();
        int iLJFF = C0Y4Z.LJFF(this.b);
        if (iLJFF != 1) {
            if (iLJFF == 2) {
                this.h7.LJJJJZ(false);
            }
        } else if (C1697760uAl.LIZIZ.LJI(this.b)) {
            this.h7.LJFF();
        }
        this.i7.LJJJJZ(false);
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void onResume() {
        super.onResume();
        if (C861040XjP.LIZ(this.b) && this.F7 && SearchAlbumStyleV2MobBugfix.LIZ()) {
            if (SearchAlbumStyleAB.LJ()) {
                SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.A7;
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                Aweme aweme = this.b;
                searchPhotoAlbumOptHelper.getClass();
                SearchPhotoAlbumOptHelper.LJ(searchHorizontalSlideAlbumLayout, aweme);
            }
            C862500Xll c862500Xll = this.B7;
            if (c862500Xll != null) {
                c862500Xll.LIZJ();
            }
        }
    }

    public void K6() {
        if (this.b.isAd()) {
            return;
        }
        if (this.O6) {
            this.n4.setOutlineProvider(new C10838045p(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fd)));
            this.n4.setClipToOutline(true);
        } else {
            this.n4.setOutlineProvider(new C10838045p(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fc)));
            this.n4.setClipToOutline(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC873680Y9b
    public void LJJLI() {
        String desc;
        Long lValueOf;
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        onResume();
        if (SearchPaymentSegmentDistribute.LIZIZ() && C0Y4Z.LJ(this.b)) {
            StringBuilder sb = StringBuilderCache.get();
            Aweme aweme = this.b;
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            sb.append(" contextResume currentPosition:");
            p pVarF3 = f3();
            if (pVarF3 != null && (iPlayerManager2 = pVarF3.LJI) != null) {
                lValueOf = Long.valueOf(iPlayerManager2.getCurrentPosition());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            p pVarF32 = f3();
            if (pVarF32 != null && (iPlayerManager = pVarF32.LJI) != null) {
                C870990XzS c870990XzS = this.h7.LJIJ;
                if (c870990XzS != null) {
                    c870990XzS.LJ(iPlayerManager.getCurrentPosition(), null);
                }
                S6(iPlayerManager.getCurrentPosition(), iPlayerManager.getDuration());
            }
        }
    }

    public void P6() {
        if (this.O6) {
            CircleImageView mAvatarView = this.k;
            Intrinsics.checkNotNullExpressionValue(mAvatarView, "mAvatarView");
            AvatarImageView mAvatarLiveView = this.l;
            Intrinsics.checkNotNullExpressionValue(mAvatarLiveView, "mAvatarLiveView");
            LiveCircleView mAvatarBorderView = this.f2485m;
            Intrinsics.checkNotNullExpressionValue(mAvatarBorderView, "mAvatarBorderView");
            TextView mHeadUserNameView = this.p;
            Intrinsics.checkNotNullExpressionValue(mHeadUserNameView, "mHeadUserNameView");
            G6(mAvatarView, mAvatarLiveView, mAvatarBorderView, mHeadUserNameView, this.o, C864440Xot.LJIIZILJ, C864440Xot.LJIJJLI, R.style.__res_0x7f120606, R.style.__res_0x7f120602);
            return;
        }
        CircleImageView mAvatarView2 = this.k;
        Intrinsics.checkNotNullExpressionValue(mAvatarView2, "mAvatarView");
        AvatarImageView mAvatarLiveView2 = this.l;
        Intrinsics.checkNotNullExpressionValue(mAvatarLiveView2, "mAvatarLiveView");
        LiveCircleView mAvatarBorderView2 = this.f2485m;
        Intrinsics.checkNotNullExpressionValue(mAvatarBorderView2, "mAvatarBorderView");
        TextView mHeadUserNameView2 = this.p;
        Intrinsics.checkNotNullExpressionValue(mHeadUserNameView2, "mHeadUserNameView");
        G6(mAvatarView2, mAvatarLiveView2, mAvatarBorderView2, mHeadUserNameView2, this.o, C864440Xot.LJIILJJIL, C864440Xot.LJIJI, R.style.__res_0x7f120606, R.style.__res_0x7f1207c7);
        z5();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0027 A[PHI: r3
      0x0027: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:19:0x0024, B:8:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R6() {
        /*
            r6 = this;
            boolean r5 = X.C863280Xn1.LIZ
            r4 = 0
            r2 = 1
            if (r5 == 0) goto L23
            int r1 = X.C331401Af.LIZ
            r0 = 2
            if (r1 != r0) goto L23
            r3 = 1
        Lc:
            int r0 = X.C331401Af.LIZ
            if (r0 != r2) goto L27
            r2 = 1
        L11:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.b
            com.ss.android.ugc.aweme.feed.model.search.VideoFullText r0 = r1.videoFullText
            if (r0 == 0) goto L18
            r4 = 1
        L18:
            if (r3 == 0) goto L36
            boolean r0 = X.C0W41.LIZ(r1)
            if (r0 == 0) goto L29
            if (r4 == 0) goto L29
            return
        L23:
            r3 = 0
            if (r5 == 0) goto L27
            goto Lc
        L27:
            r2 = 0
            goto L11
        L29:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            boolean r0 = X.C867210XtM.LIZIZ(r0)
            if (r0 == 0) goto L35
            r6.Q6()
            return
        L35:
            return
        L36:
            if (r2 == 0) goto L42
            boolean r0 = X.C867210XtM.LIZIZ(r1)
            if (r0 == 0) goto L41
            r6.Q6()
        L41:
            return
        L42:
            boolean r0 = X.C867210XtM.LIZIZ(r1)
            if (r0 == 0) goto L41
            r6.Q6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1.R6():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final Rect getLocation() {
        View view;
        if (C861040XjP.LIZ(this.b)) {
            if (SearchAlbumStyleAB.LIZLLL()) {
                view = this.y7;
            } else {
                view = this.z7;
            }
            if (view == null) {
                return super.getLocation();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.T1);
            Rect rect = this.P1;
            if (rect != null) {
                int[] iArr = this.T1;
                int i = iArr[0];
                rect.set(i, iArr[1], view.getWidth() + i, this.T1[1] + view.getHeight());
            }
            Rect mItemViewRect = this.P1;
            Intrinsics.checkNotNullExpressionValue(mItemViewRect, "mItemViewRect");
            return mItemViewRect;
        }
        return super.getLocation();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void s2() {
        float f = 15.0f;
        if (this.O6) {
            this.u.setSpanStyle(0);
            if (SearchMixVideoCardUiStyleExperiment.LIZIZ) {
                f = 16.0f;
            }
            this.u.setSpanSize(UIUtils.sp2px(getContext(), f));
            return;
        }
        this.u.setSpanSize(UIUtils.sp2px(getContext(), 15.0f));
        this.u.setSpanStyle(1);
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.u.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2));
    }

    private final void Q6() {
        float fDip2Px;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4b9_res_0x7f0ac501).getVisibility() == 0) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.od7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ruu);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a29);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.K5, R.id.w6n);
        if (viewGroup != null) {
            Context context = getContext();
            if (context != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    if (this.b.isMultiImage() && C0G0D.LIZIZ(this.b.images).size() > 1) {
                        fDip2Px = UIUtils.dip2Px(context, 20.0f);
                    } else {
                        fDip2Px = UIUtils.dip2Px(context, 8.0f);
                    }
                    layoutParams2.bottomMargin = (int) fDip2Px;
                }
            }
            ((AbstractC867200XtL) this.u7.getValue()).LIZLLL(viewGroup, (View) this.r7.getValue(), this.b, "general_search", new InterfaceC867220XtN() { // from class: X.0XiE
                @Override // X.InterfaceC867220XtN
                public final Bitmap LIZ() {
                    Bitmap bitmapLJFF;
                    SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1 = this.LIZ;
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchMixVideoViewHolderExperiment1.k6;
                    if (searchSlidesPhotosAlbum == null || (bitmapLJFF = searchSlidesPhotosAlbum.LJFF()) == null) {
                        C1660070tBy c1660070tBy = searchMixVideoViewHolderExperiment1.l6;
                        if (c1660070tBy != null) {
                            return c1660070tBy.LJFF();
                        }
                        return null;
                    }
                    return bitmapLJFF;
                }
            }, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void H2() {
        FollowFeedTagLayout2 followFeedTagLayout2;
        ViewGroup.LayoutParams layoutParams;
        FeedMvTagView feedMvTagView;
        Integer numValueOf;
        if ((!SearchVideoCardPerformanceOptimize.LIZ() || !x6()) && !J5() && !C0Y1T.LJFF(this.b)) {
            FollowFeedTagLayout2 followFeedTagLayout22 = null;
            if (SearchMixLightModeUiUpdateExperiment.LIZ()) {
                FollowFeedTagLayout2 followFeedTagLayout23 = this.f2486t;
                if (followFeedTagLayout23 != null) {
                    layoutParams = followFeedTagLayout23.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = this.n4.getLayoutParams().width;
                        layoutParams.height = (int) C085A.LIZIZ(40);
                    }
                } else {
                    layoutParams = null;
                }
                FollowFeedTagLayout2 followFeedTagLayout24 = this.f2486t;
                if (followFeedTagLayout24 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(followFeedTagLayout24, layoutParams);
                }
                FollowFeedTagLayout2 followFeedTagLayout25 = this.f2486t;
                if (followFeedTagLayout25 != null && (feedMvTagView = followFeedTagLayout25.p) != null) {
                    if (layoutParams != null) {
                        numValueOf = Integer.valueOf(layoutParams.width);
                    } else {
                        numValueOf = null;
                    }
                    feedMvTagView.setTagContainer(numValueOf);
                }
            }
            if (SearchVideoCardPerformanceOptimize.LIZ()) {
                FollowFeedTagLayout2 followFeedTagLayout26 = this.f2486t;
                if (followFeedTagLayout26 != null) {
                    followFeedTagLayout26.setVisibility(8);
                }
                if (FollowFeedTagLayout2.LJII(this.b, this.p1)) {
                    return;
                }
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_f_res_0x7f0aa501);
                if (this.O6) {
                    if (viewStub != null) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d1182);
                        View viewInflate = viewStub.inflate();
                        if (viewInflate instanceof FollowFeedTagLayout2) {
                            followFeedTagLayout22 = (FollowFeedTagLayout2) viewInflate;
                        }
                        this.f2486t = followFeedTagLayout22;
                    }
                } else if (viewStub != null) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d1183);
                    View viewInflate2 = viewStub.inflate();
                    if (viewInflate2 instanceof FollowFeedTagLayout2) {
                        followFeedTagLayout22 = (FollowFeedTagLayout2) viewInflate2;
                    }
                    this.f2486t = followFeedTagLayout22;
                }
            } else if (this.O6) {
                FollowFeedTagLayout2 followFeedTagLayout27 = this.f2486t;
                if (followFeedTagLayout27 != null) {
                    followFeedTagLayout27.setVisibility(8);
                }
                this.f2486t = (FollowFeedTagLayout2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jcb);
            } else {
                FollowFeedTagLayout2 followFeedTagLayout28 = this.f2486t;
                if (followFeedTagLayout28 != null) {
                    followFeedTagLayout28.setVisibility(8);
                }
                this.f2486t = (FollowFeedTagLayout2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jca);
            }
            super.H2();
            if (SearchMixLightModeUiUpdateExperiment.LIZ() && (followFeedTagLayout2 = this.f2486t) != null) {
                TimonTransmit.android_view_View_post(followFeedTagLayout2, new Runnable() { // from class: X.0XiG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.f2486t.getHeight() > 0 && this.a.f2486t.getVisibility() == 0) {
                            this.a.z6(true);
                            return;
                        }
                        SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1 = this.a;
                        if (searchMixVideoViewHolderExperiment1.v6) {
                            return;
                        }
                        searchMixVideoViewHolderExperiment1.z6(false);
                    }
                });
                return;
            }
            return;
        }
        FollowFeedTagLayout2 followFeedTagLayout29 = this.f2486t;
        if (followFeedTagLayout29 != null) {
            followFeedTagLayout29.setVisibility(8);
        }
    }

    @Override // X.C868340XvB
    public final void d5() {
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify;
        float fIntValue;
        float fIntValue2;
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify2 = this.Z4;
        if (mixVideoAvatarImageWithVerify2 != null) {
            if (this.O6) {
                if (mixVideoAvatarImageWithVerify2 instanceof MixVideoAvatarImageWithVerifyV2) {
                    return;
                }
            } else if (!(mixVideoAvatarImageWithVerify2 instanceof MixVideoAvatarImageWithVerifyV2)) {
                return;
            }
            mixVideoAvatarImageWithVerify2.setVisibility(8);
        }
        if (this.O6) {
            mixVideoAvatarImageWithVerify = new MixVideoAvatarImageWithVerifyV2(getContext());
        } else {
            mixVideoAvatarImageWithVerify = new MixVideoAvatarImageWithVerify(getContext());
        }
        this.Z4 = mixVideoAvatarImageWithVerify;
        View view = this.i;
        if (view != null && (view instanceof ViewGroup)) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).setClipChildren(false);
        }
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            frameLayout.setClipChildren(false);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Pair<Integer, Integer> pairL4 = l4();
        if (this.O6) {
            fIntValue = 40.0f;
            fIntValue2 = 40.0f;
        } else {
            fIntValue = ((Number) pairL4.first).intValue();
            fIntValue2 = ((Number) pairL4.second).intValue();
        }
        float f = 2;
        layoutParams.leftMargin = (int) ((UIUtils.dip2Px(getContext(), fIntValue) - this.Z4.getVerifyIconSize()) / f);
        layoutParams.topMargin = (int) ((UIUtils.dip2Px(getContext(), fIntValue2) - this.Z4.getVerifyIconSize()) / f);
        FrameLayout frameLayout2 = this.j;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.addView(this.Z4, layoutParams);
    }

    @Override // X.C868340XvB
    public final void f4() {
        boolean z;
        ViewGroup viewGroup;
        if (SearchMixVideoViewHolderContentOptimize.LIZ()) {
            MixStruct mixInfo = this.b.getMixInfo();
            if (mixInfo != null && mixInfo.mixType == 5) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup viewGroup2 = null;
            if (C1699130uCy.LJJII(this.b, true)) {
                if (z) {
                    if (this.A4 == null) {
                        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zaz)).inflate();
                        if (viewInflate instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) viewInflate;
                        }
                        this.A4 = viewGroup2;
                        this.G4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvd);
                        this.Q4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvm);
                        this.I4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvi);
                        this.J4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvj);
                        this.H4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvf);
                    }
                    Context context = getContext();
                    Aweme aweme = this.b;
                    ViewGroup viewGroup3 = this.A4;
                    TextView textView = this.G4;
                    String str = this.p1;
                    Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
                    l.LIZIZ(context, aweme, viewGroup3, textView, str, true, new ALambdaS852S0100000_21(this, 429));
                    ViewGroup viewGroup4 = this.z4;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(8);
                    }
                    if (F4(this.b, this.p1)) {
                        ViewGroup viewGroup5 = this.A4;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(8);
                        }
                    } else {
                        ViewGroup viewGroup6 = this.B4;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(8);
                        }
                    }
                    B4(this.b, Boolean.FALSE, this.p1);
                } else {
                    if (this.z4 == null) {
                        View viewInflate2 = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_8_res_0x7f0aa51f)).inflate();
                        if (viewInflate2 instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) viewInflate2;
                        }
                        this.z4 = viewGroup2;
                        this.C4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rdj);
                        this.P4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.req);
                        this.E4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.p0o);
                        this.F4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rea);
                        this.D4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rd0);
                    }
                    Context context2 = getContext();
                    Aweme aweme2 = this.b;
                    ViewGroup viewGroup7 = this.z4;
                    TextView textView2 = this.C4;
                    String str2 = this.p1;
                    Intrinsics.checkNotNullExpressionValue(str2, "getEventType(...)");
                    l.LIZIZ(context2, aweme2, viewGroup7, textView2, str2, true, new ALambdaS852S0100000_21(this, 430));
                    ViewGroup viewGroup8 = this.A4;
                    if (viewGroup8 != null) {
                        viewGroup8.setVisibility(8);
                    }
                }
                ViewGroup viewGroup9 = this.K4;
                if (viewGroup9 != null) {
                    viewGroup9.setVisibility(8);
                }
                ViewGroup viewGroup10 = this.B4;
                if (viewGroup10 != null) {
                    viewGroup10.setVisibility(8);
                    return;
                }
                return;
            }
            ViewGroup viewGroup11 = this.A4;
            if (viewGroup11 != null) {
                viewGroup11.setVisibility(8);
            }
            ViewGroup viewGroup12 = this.z4;
            if (viewGroup12 != null) {
                viewGroup12.setVisibility(8);
            }
            if (!F4(this.b, this.p1)) {
                if (this.K4 == null) {
                    View viewInflate3 = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zav)).inflate();
                    if (viewInflate3 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) viewInflate3;
                    }
                    this.K4 = viewGroup2;
                    this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vg1);
                    this.R4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vgz);
                    this.L4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vg4);
                    this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vg6);
                    this.O4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vvf);
                }
                ReadingBarHelper.LIZLLL(getContext(), this.b, this.K4, this.L4, this.M4, this.p1, this.f5, Boolean.TRUE, null);
                if (this.K4.getVisibility() != 0 || (viewGroup = this.B4) == null) {
                    return;
                }
                viewGroup.setVisibility(8);
                return;
            }
            ViewGroup viewGroup13 = this.K4;
            if (viewGroup13 == null) {
                return;
            }
            viewGroup13.setVisibility(8);
            return;
        }
        super.f4();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() throws JSONException {
        FollowFeedTagLayout2 followFeedTagLayout2;
        FeedMvTagView feedMvTagView;
        RemoteImageView mMvIcon;
        FeedMvTagView feedMvTagView2;
        LinearLayout mTagContainer;
        FeedMvTagView feedMvTagView3;
        LinearLayout mTagContainer2;
        FeedMvTagView feedMvTagView4;
        DmtTextView mMvName;
        FollowFeedTagLayout2 followFeedTagLayout22;
        FeedMvTagView feedMvTagView5;
        DmtTextView mMvName2;
        FeedMvTagView feedMvTagView6;
        FeedMvTagView feedMvTagView7;
        float f;
        FollowFeedTagLayout2 followFeedTagLayout23;
        FeedMvTagView feedMvTagView8;
        RemoteImageView mMvIcon2;
        FeedMvTagView feedMvTagView9;
        LinearLayout mTagContainer3;
        FeedMvTagView feedMvTagView10;
        LinearLayout mTagContainer4;
        FeedMvTagView feedMvTagView11;
        DmtTextView mMvName3;
        FollowFeedTagLayout2 followFeedTagLayout24;
        FeedMvTagView feedMvTagView12;
        DmtTextView mMvName4;
        FeedMvTagView feedMvTagView13;
        FeedMvTagView feedMvTagView14;
        super.L2();
        ViewCompat.setAccessibilityDelegate((View) this.k7.getValue(), this.l7);
        ViewCompat.setAccessibilityDelegate((View) this.n7.getValue(), this.o7);
        ViewCompat.setAccessibilityDelegate((View) this.p7.getValue(), this.q7);
        ViewGroup viewGroup = this.z4;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            F6(this.z4, this.P4, this.C4, this.E4, this.F4, this.D4);
        }
        ViewGroup viewGroup2 = this.A4;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            F6(this.A4, this.Q4, this.G4, this.I4, this.J4, this.H4);
        }
        ViewGroup viewGroup3 = this.K4;
        if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
            F6(this.K4, this.R4, this.M4, this.L4, this.N4, this.O4);
        }
        View view = this.v7;
        if (this.O6) {
            if (view != null) {
                float f2 = C864440Xot.LJIILLIIL;
                getClass();
                H6(view, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f);
                ImageView imageView = this.w4;
                float f3 = C864440Xot.LIZLLL;
                float f4 = C864440Xot.LJ;
                H6(imageView, f2, f2, f3, f3, f4, f4);
                H6(this.u4, f2, f2, f4, f4, f4, f4);
                H6(this.x4, f2, f2, f3, f3, f4, f4);
            }
        } else if (view != null) {
            float f5 = C864440Xot.LJIJJLI;
            getClass();
            H6(view, f5, f5, 0.0f, 0.0f, 0.0f, 0.0f);
            ImageView imageView2 = this.w4;
            float f6 = C864440Xot.LJIIIIZZ;
            float f7 = C864440Xot.LIZLLL;
            H6(imageView2, f5, f5, f6, f6, f7, f7);
            ImageView imageView3 = this.u4;
            float f8 = C864440Xot.LJIIZILJ;
            H6(imageView3, f8, f8, f7, f7, f7, f7);
            H6(this.x4, f5, f5, f6, f6, f7, f7);
        }
        RemoteImageView mMvIcon3 = null;
        if (this.O6) {
            FollowFeedTagLayout2 followFeedTagLayout25 = this.f2486t;
            if (followFeedTagLayout25 != null && followFeedTagLayout25.getVisibility() == 0 && (followFeedTagLayout23 = this.f2486t) != null && (feedMvTagView8 = followFeedTagLayout23.p) != null && feedMvTagView8.getVisibility() == 0) {
                FollowFeedTagLayout2 followFeedTagLayout26 = this.f2486t;
                if (followFeedTagLayout26 != null && (feedMvTagView14 = followFeedTagLayout26.p) != null) {
                    mMvIcon2 = feedMvTagView14.getMMvIcon();
                } else {
                    mMvIcon2 = null;
                }
                int i = (int) C864440Xot.LJIIJ;
                C1044620dBJ.LJJJZ(mMvIcon2, i);
                FollowFeedTagLayout2 followFeedTagLayout27 = this.f2486t;
                if (followFeedTagLayout27 != null && (feedMvTagView13 = followFeedTagLayout27.p) != null) {
                    mMvIcon3 = feedMvTagView13.getMMvIcon();
                }
                C1044620dBJ.LJJJLL(mMvIcon3, i);
                Context context = getContext();
                if (context != null && (followFeedTagLayout24 = this.f2486t) != null && (feedMvTagView12 = followFeedTagLayout24.p) != null && (mMvName4 = feedMvTagView12.getMMvName()) != null) {
                    mMvName4.setTextAppearance(context, R.style.font_size_24);
                }
                FollowFeedTagLayout2 followFeedTagLayout28 = this.f2486t;
                if (followFeedTagLayout28 != null && (feedMvTagView11 = followFeedTagLayout28.p) != null && (mMvName3 = feedMvTagView11.getMMvName()) != null) {
                    mMvName3.setHeight((int) C864440Xot.LJIIIZ);
                }
                FollowFeedTagLayout2 followFeedTagLayout29 = this.f2486t;
                if (followFeedTagLayout29 != null && (feedMvTagView10 = followFeedTagLayout29.p) != null && (mTagContainer4 = feedMvTagView10.getMTagContainer()) != null) {
                    int i2 = (int) C864440Xot.LIZ;
                    mTagContainer4.setPadding(i2, i2, i2, i2);
                }
                FollowFeedTagLayout2 followFeedTagLayout210 = this.f2486t;
                if (followFeedTagLayout210 != null && (feedMvTagView9 = followFeedTagLayout210.p) != null && (mTagContainer3 = feedMvTagView9.getMTagContainer()) != null) {
                    C1044620dBJ.LJJJLL(mTagContainer3, (int) C864440Xot.LJIIL);
                }
            }
        } else {
            FollowFeedTagLayout2 followFeedTagLayout211 = this.f2486t;
            if (followFeedTagLayout211 != null && followFeedTagLayout211.getVisibility() == 0 && (followFeedTagLayout2 = this.f2486t) != null && (feedMvTagView = followFeedTagLayout2.p) != null && feedMvTagView.getVisibility() == 0) {
                FollowFeedTagLayout2 followFeedTagLayout212 = this.f2486t;
                if (followFeedTagLayout212 != null && (feedMvTagView7 = followFeedTagLayout212.p) != null) {
                    mMvIcon = feedMvTagView7.getMMvIcon();
                } else {
                    mMvIcon = null;
                }
                int i3 = (int) C864440Xot.LJIIJJI;
                C1044620dBJ.LJJJZ(mMvIcon, i3);
                FollowFeedTagLayout2 followFeedTagLayout213 = this.f2486t;
                if (followFeedTagLayout213 != null && (feedMvTagView6 = followFeedTagLayout213.p) != null) {
                    mMvIcon3 = feedMvTagView6.getMMvIcon();
                }
                C1044620dBJ.LJJJLL(mMvIcon3, i3);
                Context context2 = getContext();
                if (context2 != null && (followFeedTagLayout22 = this.f2486t) != null && (feedMvTagView5 = followFeedTagLayout22.p) != null && (mMvName2 = feedMvTagView5.getMMvName()) != null) {
                    mMvName2.setTextAppearance(context2, R.style.__res_0x7f120191);
                }
                FollowFeedTagLayout2 followFeedTagLayout214 = this.f2486t;
                if (followFeedTagLayout214 != null && (feedMvTagView4 = followFeedTagLayout214.p) != null && (mMvName = feedMvTagView4.getMMvName()) != null) {
                    mMvName.setHeight(i3);
                }
                FollowFeedTagLayout2 followFeedTagLayout215 = this.f2486t;
                if (followFeedTagLayout215 != null && (feedMvTagView3 = followFeedTagLayout215.p) != null && (mTagContainer2 = feedMvTagView3.getMTagContainer()) != null) {
                    int i4 = (int) C864440Xot.LIZIZ;
                    mTagContainer2.setPadding(i4, i4, i4, i4);
                }
                FollowFeedTagLayout2 followFeedTagLayout216 = this.f2486t;
                if (followFeedTagLayout216 != null && (feedMvTagView2 = followFeedTagLayout216.p) != null && (mTagContainer = feedMvTagView2.getMTagContainer()) != null) {
                    ViewGroup.LayoutParams layoutParams = mTagContainer.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mTagContainer, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
        }
        if (this.O6) {
            f = 0.0f;
        } else {
            f = 4.0f;
        }
        p2(this.w7, f);
        if (!InteractionSizeExperiment.INSTANCE.isOpen()) {
            k2(this.Z, Boolean.valueOf(this.O6));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onResumePlay(String str) {
        super.onResumePlay(str);
        R6();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void j3(View view) {
        if (!SearchMixVideoViewHolderContentOptimize.LIZ()) {
            super.j3(view);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public SpannableString i2(String str) {
        if (SearchVideoCardPerformanceOptimize.LIZ()) {
            SpannableString spannableStringE3 = e3(str);
            Intrinsics.checkNotNull(spannableStringE3);
            return spannableStringE3;
        }
        SpannableString spannableStringE32 = e3(str);
        Intrinsics.checkNotNull(spannableStringE32);
        return spannableStringE32;
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
        if (C867210XtM.LIZIZ(this.b)) {
            ((AbstractC867200XtL) this.u7.getValue()).LIZ(false);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(this.b)) {
            this.A7.onVideoEvent(this.K5, event, this.x7, this.z7, this.b, this.t5);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void D3(int i) {
        super.D3(i);
        if (C861040XjP.LIZ(this.b) && SearchAlbumStyleV2MobBugfix.LIZ()) {
            this.F7 = true;
            if (SearchAlbumStyleAB.LJ()) {
                SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.A7;
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                Aweme aweme = this.b;
                searchPhotoAlbumOptHelper.getClass();
                SearchPhotoAlbumOptHelper.LJ(searchHorizontalSlideAlbumLayout, aweme);
            }
            C862500Xll c862500Xll = this.B7;
            if (c862500Xll != null) {
                c862500Xll.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public void O4(Aweme aweme) {
        AbstractC868010Xue abstractC868010XueLIZJ = C868020Xuf.LIZJ(aweme);
        if (C0Y4Z.LIZLLL(aweme)) {
            J4(aweme, "unpaid video and unable to preview, do not play.");
        } else if (abstractC868010XueLIZJ instanceof C868030Xug) {
            J4(aweme, "iaaType is IaaType.NotPreview, do not play.");
        } else {
            super.O4(aweme);
        }
        C870990XzS c870990XzS = this.h7.LJIJ;
        if (c870990XzS != null && c870990XzS.LJII && SearchPaymentSegmentDistribute.LIZ()) {
            this.U4.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public void o6(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (C861040XjP.LIZ(this.b)) {
            if (Intrinsics.areEqual(this.y6, "textinfo")) {
                this.A7.LIZ = 0;
                return;
            } else {
                bundle.putInt("photos_position", this.A7.LIZ);
                return;
            }
        }
        super.o6(bundle);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPhotosChangeEvent(C861580XkH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(this.b) && Intrinsics.areEqual(event.LIZIZ, this.b.getAid())) {
            this.A7.onPhotosChangeEvent(this.K5, event, this.z7, this.b, this.t5);
        }
    }

    public final void J6(MusicTimeView musicTimeView) {
        Intrinsics.checkNotNullParameter(musicTimeView, "musicTimeView");
        if (this.O6) {
            ViewGroup.LayoutParams layoutParams = musicTimeView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(21);
            layoutParams2.setMarginEnd(0);
            layoutParams2.addRule(0, R.id.oe4);
            if (C0Y4Z.LJFF(this.b) == 1 && C0Y4Z.LIZLLL(this.b)) {
                layoutParams2.addRule(21);
                layoutParams2.setMarginEnd((int) C085A.LIZIZ(8));
            } else {
                layoutParams2.removeRule(21);
                layoutParams2.setMarginEnd(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(musicTimeView, layoutParams2);
            if (SearchMixVideoCardUiStyleExperiment.LIZIZ) {
                musicTimeView.setTextSize(14.0f);
                return;
            } else {
                if (!SearchMixVideoCardUiStyleExperiment.LIZJ) {
                    return;
                }
                musicTimeView.setTextSize(13.0f);
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams3 = musicTimeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(musicTimeView, layoutParams4);
        musicTimeView.setTextSize(14.0f);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        NextLiveData<TabInfo> nextLiveDataZk1;
        NextLiveData<Integer> nextLiveDataYl1;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        if (C867210XtM.LIZIZ(this.b)) {
            ((AbstractC867200XtL) this.u7.getValue()).LIZ(true);
        }
        C870990XzS c870990XzS = this.h7.LJIJ;
        if (c870990XzS != null) {
            c870990XzS.LIZLLL();
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZIZ(fragmentActivity, this);
        }
        if (SearchAlbumStyleV2MobBugfix.LIZ()) {
            SearchIntermediateViewModel searchIntermediateViewModel = this.D7;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                nextLiveDataYl1.removeObserver(this.G7);
            }
            SearchTabStatusViewModel searchTabStatusViewModel = this.E7;
            if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null) {
                nextLiveDataZk1.removeObserver(this.H7);
            }
        }
        if (C861040XjP.LIZ(this.b)) {
            if (SearchAlbumStyleAB.LJ()) {
                SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.A7;
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                Aweme aweme = this.b;
                searchPhotoAlbumOptHelper.getClass();
                SearchPhotoAlbumOptHelper.LIZLLL(searchHorizontalSlideAlbumLayout, aweme);
            }
            C862500Xll c862500Xll = this.B7;
            if (c862500Xll != null) {
                c862500Xll.LIZIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public void q6(int i) {
        super.q6(i);
        if (this.O6) {
            if (SearchMixVideoCardUiStyleExperiment.LIZIZ) {
                this.u.setTextSize(16.0f);
                this.u.setLineSpacing(13.0f, 1.0f);
            } else if (SearchMixVideoCardUiStyleExperiment.LIZJ) {
                this.u.setTextSize(15.0f);
                this.u.setLineSpacing(10.0f, 1.0f);
            }
        } else {
            this.u.setTextSize(15.0f);
            this.u.setLineSpacing(2.0f, 1.0f);
        }
        if (SearchGeneralTextInfoGovern.LIZ()) {
            this.u.setLineHeight(UnitUtils.dp2px(22.0d));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        FragmentActivity fragmentActivity;
        FragmentActivity activity;
        NextLiveData<TabInfo> nextLiveDataZk1;
        NextLiveData<Integer> nextLiveDataYl1;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C1192970h2a.LIZ(this.K5, new Runnable() { // from class: X.0Xpl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.h7.LJIIIIZZ();
            }
        });
        if (SearchAlbumStyleV2MobBugfix.LIZ()) {
            Fragment fragment = this.O5;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                if (this.D7 == null) {
                    SearchIntermediateViewModel.Companion.getClass();
                    this.D7 = SearchIntermediateViewModel.Companion.LIZIZ(activity);
                }
                if (this.E7 == null) {
                    this.E7 = (SearchTabStatusViewModel) ViewModelProviders.of(activity).get(SearchTabStatusViewModel.class);
                }
                SearchIntermediateViewModel searchIntermediateViewModel = this.D7;
                if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                    nextLiveDataYl1.observe(activity, this.G7);
                }
                SearchTabStatusViewModel searchTabStatusViewModel = this.E7;
                if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null) {
                    nextLiveDataZk1.observe(activity, this.H7);
                }
            }
        } else if (C861040XjP.LIZ(this.b)) {
            if (SearchAlbumStyleAB.LJ()) {
                SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.A7;
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                Aweme aweme = this.b;
                searchPhotoAlbumOptHelper.getClass();
                SearchPhotoAlbumOptHelper.LJ(searchHorizontalSlideAlbumLayout, aweme);
            }
            C862500Xll c862500Xll = this.B7;
            if (c862500Xll != null) {
                c862500Xll.LIZJ();
            }
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZ(fragmentActivity, this);
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View root) {
        int i;
        SearchNewFlexLayout searchNewFlexLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(root, "root");
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30fd);
        o2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.za__res_0x7f0aa548);
        if (viewStub2 != null) {
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d312c);
            viewStub2.inflate();
        }
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.za_);
        if (viewStub3 != null) {
            viewStub3.setLayoutResource(R.layout.__res_0x7f0d31c7);
            viewStub3.inflate();
        }
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_5_res_0x7f0aa4f3);
        viewStub4.setLayoutInflater(c1167820gO1);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d118c);
        o2(12.0f, 0.0f, viewStub4.inflate());
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub5.setLayoutInflater(c1167820gO1);
        viewStub5.setLayoutResource(N6());
        o2(12.0f, 0.0f, viewStub5.inflate());
        ViewStub viewStub6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zag);
        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = null;
        if (viewStub6 != null) {
            viewStub6.setLayoutInflater(c1167820gO1);
        } else {
            viewStub6 = null;
        }
        if (SearchAlbumStyleAB.LIZ() && viewStub6 != null) {
            if (SearchAlbumStyleAB.LIZLLL()) {
                viewStub6.setLayoutResource(R.layout.__res_0x7f0d316f);
                View viewInflate = viewStub6.inflate();
                this.y7 = viewInflate;
                if (viewInflate != null) {
                    searchNewFlexLayout = (SearchNewFlexLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j8v);
                } else {
                    searchNewFlexLayout = null;
                }
                if (!(searchNewFlexLayout instanceof SearchNewFlexLayout)) {
                    searchNewFlexLayout = null;
                }
                this.x7 = searchNewFlexLayout;
                View view = this.y7;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        view.setPadding(marginLayoutParams.leftMargin, view.getPaddingTop(), marginLayoutParams.rightMargin, view.getPaddingBottom());
                        marginLayoutParams.leftMargin = 0;
                        marginLayoutParams.rightMargin = 0;
                        View view2 = this.y7;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS34S0200000_21(view, this, 28));
                    }
                }
                View view3 = this.y7;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            } else {
                viewStub6.setLayoutResource(R.layout.__res_0x7f0d3170);
                View viewInflate2 = viewStub6.inflate();
                if (viewInflate2 instanceof SearchHorizontalSlideAlbumLayout) {
                    searchHorizontalSlideAlbumLayout = (SearchHorizontalSlideAlbumLayout) viewInflate2;
                }
                this.z7 = searchHorizontalSlideAlbumLayout;
                if (searchHorizontalSlideAlbumLayout != null) {
                    searchHorizontalSlideAlbumLayout.setVisibility(8);
                }
            }
        }
        ViewStub viewStub7 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, O6());
        viewStub7.setLayoutInflater(c1167820gO1);
        viewStub7.setLayoutResource(R.layout.__res_0x7f0d1187);
        viewStub7.inflate();
        ViewStub viewStub8 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_d_res_0x7f0aa4ff);
        viewStub8.setLayoutInflater(c1167820gO1);
        if (SearchMixVideoViewHolderOtherOptimize.LIZ()) {
            i = R.layout.__res_0x7f0d11a4;
        } else {
            i = R.layout.__res_0x7f0d117e;
        }
        viewStub8.setLayoutResource(i);
        this.Z = viewStub8.inflate();
        ViewStub viewStub9 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_z_res_0x7f0aa4ec);
        viewStub9.setLayoutInflater(c1167820gO1);
        viewStub9.setLayoutResource(R.layout.__res_0x7f0d1180);
        View viewInflate3 = viewStub9.inflate();
        this.w7 = viewInflate3;
        p2(viewInflate3, 4.0f);
        ViewStub viewStub10 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_n_res_0x7f0aa4e0);
        if (viewStub10 != null) {
            viewStub10.setLayoutInflater(c1167820gO1);
            viewStub10.setLayoutResource(R.layout.__res_0x7f0d312d);
            this.C7 = viewStub10.inflate();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        super.onRenderFirstFrame(str, playerFirstFrameEvent);
        R6();
    }

    public final void S6(long j, long j2) {
        Integer numValueOf;
        int duration;
        MusicTimeView musicTimeView;
        Video video;
        GlobalDoodleConfig globalDoodleConfig = this.P2;
        if (globalDoodleConfig != null && (numValueOf = Integer.valueOf(globalDoodleConfig.displayMusicAnchor)) != null) {
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                Aweme aweme = this.b;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                if (duration > this.t7 * 1000) {
                    if (SearchRequestLayoutOptimize.LIZ() && (musicTimeView = (MusicTimeView) this.s7.getValue()) != null) {
                        musicTimeView.setShouldShieldUnnecessaryRequestLayout(true);
                    }
                    TextView textView = (TextView) this.s7.getValue();
                    if (textView != null) {
                        textView.setText(C0QY6.LIZ((int) (j2 - j)));
                    }
                }
            }
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void k2(View view, Boolean bool) {
        float f;
        float f2;
        int i;
        if (!InteractionSizeExperiment.INSTANCE.isOpen() && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (view != null) {
                m2(16.0f, 16.0f, view);
                view.setPadding(view.getPaddingLeft(), (int) C864440Xot.LJI, view.getPaddingRight(), view.getPaddingBottom());
                f = 32.0f;
            } else {
                f = 0.0f;
            }
            if (C860140Xhx.LIZ()) {
                i = SearchUiQualityUpgradeHelper.LIZ;
            } else {
                if (C899050Z8q.LIZ && C860160Xhz.LIZ) {
                    int fixedScreenWidth = (ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - DimensUtilKt.LIZIZ(Float.valueOf(f))) / 4;
                    f2 = C864440Xot.LJIL;
                    if (fixedScreenWidth < ((int) f2)) {
                        i = -2;
                    }
                } else {
                    f2 = C864440Xot.LJIL;
                }
                i = (int) f2;
            }
            View view2 = this.S;
            ImageView imageView = this.v;
            float f3 = C864440Xot.LJIILIIL;
            TextView textView = this.w;
            Boolean bool2 = Boolean.FALSE;
            j2(view2, i, imageView, f3, textView, 5.0f, bool2);
            j2(this.V, i, this.f2483X, f3, this.f2484Y, 5.0f, bool2);
            j2(this.R, i, this.x, f3, this.y, 5.0f, bool2);
            j2(this.T, i, this.z, f3, this.A, 5.0f, bool2);
            j2(this.f2482O, i, this.L, f3, this.N, 5.0f, bool2);
            return;
        }
        super.k2(view, bool);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final void r5(C1090860eNt panelScene, LongPressDialogMobBean mobBean) {
        Intrinsics.checkNotNullParameter(panelScene, "panelScene");
        Intrinsics.checkNotNullParameter(mobBean, "mobBean");
        if (SearchLongPressPanelExp.LIZ()) {
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            builder.LIZJ(this.b);
            String str = this.p1;
            if (str == null) {
                str = "";
            }
            builder.LJII(str);
            builder.LIZ("search_result_all_cover");
            builder.LJJJLIIL(mobBean);
            Bundle bundle = panelScene.LJII;
            Intrinsics.checkNotNull(bundle);
            builder.LJIIJ(bundle);
            builder.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("is_inner", "0"), TuplesKt.to("search_params", MapsKt__MapsKt.mapOf(TuplesKt.to("search_id", LJJJIL().LJIIL), TuplesKt.to("search_result_id", ((LinkedHashMap) LJJJIL().LJJJIL).get("search_result_id"))))));
            LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
            LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
            LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.STANDARD);
            longPressPanelParamsLIZ.LJIIJ(LongPressPanelSubSceneEnum.SEARCH_OUTER);
            LongPressPanelLauncher.launch(this.O5, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
            return;
        }
        super.r5(panelScene, mobBean);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        boolean z;
        ShortAnswer shortAnswerLIZLLL;
        TextView textView;
        long createTime;
        TextView textView2;
        User author;
        RemoteImageView remoteImageView;
        User author2;
        super.t2(aweme, list, list2, interfaceC868510XvS);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String str = C1184410gom.LIZ(itemView).LJJLIIIJ;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        l3(itemView, str, z);
        K6();
        UrlModel avatarThumb = null;
        this.h7.LIZ(aweme, null);
        this.i7.LJJJJZI(aweme);
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        this.B7 = new C862500Xll(itemView2, new ALambdaS905S0100000_21(this, 68));
        if (C861040XjP.LIZ(aweme)) {
            if (C860140Xhx.LIZ()) {
                if (SearchAlbumAnchorAB.LIZ()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oju);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                } else {
                    ViewGroup viewGroup = this.n4;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            } else {
                ViewGroup viewGroup2 = this.n4;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            ALambdaS597S0200000_21 aLambdaS597S0200000_21 = new ALambdaS597S0200000_21(this, aweme, 4);
            if (SearchAlbumStyleAB.LIZLLL()) {
                View view = this.y7;
                if (view != null) {
                    view.setVisibility(0);
                }
                this.A7.LIZ(this.x7, aweme, getContext(), aLambdaS597S0200000_21);
            } else {
                SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.z7;
                if (searchHorizontalSlideAlbumLayout != null) {
                    searchHorizontalSlideAlbumLayout.setVisibility(0);
                }
                this.A7.LIZIZ(this.z7, aweme, getContext(), aLambdaS597S0200000_21);
            }
            List<Runnable> list3 = this.T2;
            if (list3 != null) {
                ((ArrayList) list3).add(new Runnable() { // from class: X.0XlJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (SearchAlbumStyleAB.LIZLLL()) {
                            SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1 = this.a;
                            SearchNewFlexLayout searchNewFlexLayout = searchMixVideoViewHolderExperiment1.x7;
                            if (searchNewFlexLayout != null) {
                                searchNewFlexLayout.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(searchMixVideoViewHolderExperiment1.getContext()), 1073741824), 0);
                                return;
                            }
                            return;
                        }
                        SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment12 = this.a;
                        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout2 = searchMixVideoViewHolderExperiment12.z7;
                        if (searchHorizontalSlideAlbumLayout2 == null) {
                            return;
                        }
                        searchHorizontalSlideAlbumLayout2.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(searchMixVideoViewHolderExperiment12.getContext()), 1073741824), 0);
                    }
                });
            }
        } else {
            ViewGroup viewGroup3 = this.n4;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            if (SearchAlbumAnchorAB.LIZIZ(aweme)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4cc_res_0x7f0ac508);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w3w);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
                FrameLayout frameLayoutT5 = T5();
                if (frameLayoutT5 != null) {
                    frameLayoutT5.setVisibility(8);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oju);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            View view2 = this.y7;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout2 = this.z7;
            if (searchHorizontalSlideAlbumLayout2 != null) {
                searchHorizontalSlideAlbumLayout2.setVisibility(8);
            }
        }
        if (C21629519e6.LJJJIL(aweme) && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            View view3 = this.C7;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.C7;
            if (view4 != null && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_6_res_0x7f0a1319)) != null) {
                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                    avatarThumb = author2.getAvatarThumb();
                }
                FrescoHelper.LJIIJJI(avatarThumb, remoteImageView);
            }
            View view5 = this.C7;
            if (view5 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.b_5_res_0x7f0a1318)) != null) {
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    textView2.setText(UserNameUtils.LIZIZ(author, ""));
                } else {
                    return;
                }
            }
            View view6 = this.C7;
            if (view6 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.b_3_res_0x7f0a1316)) != null) {
                if (aweme != null) {
                    createTime = aweme.getCreateTime() * 1000;
                } else {
                    createTime = 0;
                }
                textView.setText(C915950Zpm.LIZ(createTime));
                return;
            }
            return;
        }
        View view7 = this.C7;
        if (view7 == null) {
            return;
        }
        view7.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixVideoViewHolderExperiment1(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, SearchRecomWordModel searchRecomWordModel) {
        super(view, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(view, "view");
        this.g7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 435));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.h7 = new PaidCover(itemView, new ALambdaS852S0100000_21(this, 439), null, 4);
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        this.i7 = new C867980Xub(itemView2, new ALambdaS852S0100000_21(this, 436), new ALambdaS852S0100000_21(this, 437), false);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 434));
        this.j7 = lazy;
        this.k7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 433));
        final SearchMixVideoViewHolderMusic searchMixVideoViewHolderMusic = (SearchMixVideoViewHolderMusic) this;
        this.l7 = new C0Y0K(R.string.__res_0x7f11788a, (TextView) lazy.getValue(), new C0Y0J() { // from class: X.0XpT
            @Override // X.C0Y0J
            public final int get() {
                if (searchMixVideoViewHolderMusic.V1.LJFF()) {
                    return R.string.__res_0x7f11788a;
                }
                return R.string.__res_0x7f11788b;
            }
        });
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 432));
        this.m7 = lazy2;
        this.n7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 431));
        this.o7 = new C0Y0K(R.string.__res_0x7f117884, (TextView) lazy2.getValue(), null);
        this.p7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 440));
        this.q7 = new C0Y0K(R.string.__res_0x7f11b76a, this.A, null);
        this.r7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 442));
        this.s7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 438));
        this.t7 = MusicSettings.LIZIZ().LIZ();
        this.u7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 441));
        this.v7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oe4);
        this.A7 = new SearchPhotoAlbumOptHelper();
        this.G7 = new AObjectS159S0100000_21(searchMixVideoViewHolderMusic, 215);
        this.H7 = new AObjectS159S0100000_21(searchMixVideoViewHolderMusic, 216);
        float f = C864440Xot.LIZ;
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            Lazy lazy3 = SearchTool.LIZ;
            FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(getContext());
            if (fragmentActivityLJFF != null) {
                C885630Yhy.LIZ(fragmentActivityLJFF).Yk1(fragmentActivityLJFF, new AObjectS159S0100000_21(searchMixVideoViewHolderMusic, 232));
            }
        }
        this.I7 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(273));
    }

    public final void F6(ViewGroup viewGroup, ViewGroup viewGroup2, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2) {
        Context context;
        if (viewGroup != null) {
            if (this.O6) {
                if (SearchMixVideoCardUiStyleExperiment.LIZIZ) {
                    float f = C864440Xot.LIZ;
                    C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIJJ);
                    if (textView != null) {
                        textView.setTextSize(15.0f);
                    }
                    if (textView2 != null) {
                        textView2.setTextSize(15.0f);
                        m2(4.0f, 0.0f, textView2);
                    }
                    if (imageView != null) {
                        float f2 = C864440Xot.LJIIJJI;
                        C1044620dBJ.LJJJLL(imageView, (int) f2);
                        C1044620dBJ.LJJJZ(imageView, (int) f2);
                        o2(0.0f, 0.0f, imageView);
                    }
                    if (imageView2 != null) {
                        m2(0.0f, 10.0f, imageView2);
                        return;
                    }
                    return;
                }
                if (!SearchMixVideoCardUiStyleExperiment.LIZJ) {
                    return;
                }
                float f3 = C864440Xot.LIZ;
                C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIILL);
                if (viewGroup2 != null) {
                    m2(6.0f, 0.0f, viewGroup2);
                }
                if (textView != null) {
                    textView.setTextSize(13.0f);
                }
                if (textView2 != null) {
                    textView2.setTextSize(13.0f);
                    m2(6.0f, 0.0f, textView2);
                }
                if (imageView != null) {
                    float f4 = C864440Xot.LJIIJ;
                    C1044620dBJ.LJJJLL(imageView, (int) f4);
                    C1044620dBJ.LJJJZ(imageView, (int) f4);
                    o2(0.0f, 0.0f, imageView);
                }
                if (imageView2 == null) {
                    return;
                }
                m2(0.0f, 6.0f, imageView2);
                return;
            }
            float f5 = C864440Xot.LIZ;
            C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIIZILJ);
            if (viewGroup2 != null) {
                m2(10.0f, 0.0f, viewGroup2);
            }
            if (textView != null && (context = getContext()) != null) {
                textView.setTextAppearance(context, R.style.__res_0x7f120602);
            }
            if (textView2 != null) {
                Context context2 = getContext();
                if (context2 != null) {
                    textView2.setTextAppearance(context2, R.style.__res_0x7f120602);
                }
                m2(2.0f, 0.0f, textView2);
            }
            if (imageView != null) {
                float f6 = C864440Xot.LJII;
                C1044620dBJ.LJJJLL(imageView, (int) f6);
                C1044620dBJ.LJJJZ(imageView, (int) f6);
                o2(1.0f, 0.0f, imageView);
            }
            if (imageView2 == null) {
                return;
            }
            m2(0.0f, 16.0f, imageView2);
        }
    }

    public static void H6(View view, float f, float f2, float f3, float f4, float f5, float f6) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) f2;
            layoutParams.height = (int) f;
            view.setPadding((int) f3, (int) f4, (int) f5, (int) f6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void G6(CircleImageView avatarView, AvatarImageView avatarLiveView, LiveCircleView avatarBorderView, TextView headUserNameView, TextView textView, float f, float f2, int i, int i2) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        Intrinsics.checkNotNullParameter(avatarLiveView, "avatarLiveView");
        Intrinsics.checkNotNullParameter(avatarBorderView, "avatarBorderView");
        Intrinsics.checkNotNullParameter(headUserNameView, "headUserNameView");
        int i3 = (int) f;
        int i4 = (int) f2;
        C1044620dBJ.LJJJLL(avatarView, i3);
        C1044620dBJ.LJJJZ(avatarView, i3);
        C1044620dBJ.LJJJLL(avatarLiveView, i3);
        C1044620dBJ.LJJJZ(avatarLiveView, i3);
        C1044620dBJ.LJJJLL(avatarBorderView, i4);
        C1044620dBJ.LJJJZ(avatarBorderView, i4);
        Context context = getContext();
        if (context != null) {
            headUserNameView.setTextAppearance(context, i);
            if (textView != null) {
                textView.setTextAppearance(context, i2);
            }
        }
    }
}
