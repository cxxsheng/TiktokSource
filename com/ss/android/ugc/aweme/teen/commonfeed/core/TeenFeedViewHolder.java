package com.ss.android.ugc.aweme.teen.commonfeed.core;

import X.AbstractC1309620k4j;
import X.AbstractC1309630k4k;
import X.C09ET;
import X.C1295300jhd;
import X.C1305620jyH;
import X.C1308400k2l;
import X.C1308490k2u;
import X.C1308570k32;
import X.C1308580k33;
import X.C1308590k34;
import X.C1308640k39;
import X.C1308710k3G;
import X.C1308740k3J;
import X.C1308770k3M;
import X.C1308860k3V;
import X.C1308890k3Y;
import X.C1309020k3l;
import X.C1310410k60;
import X.C1312150k8o;
import X.C1318760kJT;
import X.C14HE;
import X.C2201408d7;
import X.C470490IQi;
import X.C874400YBv;
import X.C920003bv;
import X.InterfaceC1304780jwv;
import X.InterfaceC1312030k8c;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import Y.AComparatorS81S0000000_28;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import com.ss.android.ugc.aweme.teen.base.ui.shape.ShapeButton;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverConfigure;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenLongPressEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.module.TeenFeedDescModule;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.ProgressRelatedGuideHelper;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS172S0101000_28;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public class TeenFeedViewHolder extends TeenBaseFeedViewHolder {
    public final AObjectS165S0100000_28 C1;
    public final FrameLayout H0;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final LikeLayout f12913J;
    public final ConstraintLayout K;
    public final LinearLayout L;
    public final View L0;
    public final DmtTextView M;
    public final ImageView N;

    /* renamed from: O, reason: collision with root package name */
    public final View f12914O;
    public final View P;
    public final View P0;
    public final View Q;
    public final ViewGroup R;
    public final FrameLayout S;
    public final TeenMultiSegmentMaskView T;
    public final LinearLayout U;
    public final DmtTextView V;
    public final ShapeButton V0;
    public final DmtTextView W;

    /* renamed from: X, reason: collision with root package name */
    public final DmtTextView f12915X;

    /* renamed from: Y, reason: collision with root package name */
    public final View f12916Y;
    public final View Z;
    public final View b1;
    public TeenPopoverHelper g1;
    public TeenFeedDescModule p1;
    public WidgetManager u1;
    public C2201408d7 v1;
    public C1312150k8o x1;
    public final C1308580k33 y1;

    public void LJJIIJ() {
    }

    public int LJJIIZI() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final int LJIILJJIL() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final boolean LJIJJ() {
        if (this.I == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LIZIZ() {
        super.LIZIZ();
        UiExtKt.LJIILL(this.K);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LIZLLL() {
        super.LIZLLL();
        C1312150k8o c1312150k8o = this.x1;
        if (c1312150k8o != null) {
            c1312150k8o.LIZ();
        }
        MutableLiveData<Boolean> mutableLiveData = C1308860k3V.LIZ;
        C1308860k3V.LIZLLL = false;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LJFF() {
        super.LJFF();
        UiExtKt.LJJIFFI(this.K, true);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final List<View> LJIIJJI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.H0, this.Z, this.f12916Y});
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final C1308740k3J LJIIL() {
        String aid;
        String enterFrom = this.c.getEnterFrom();
        boolean z = this.F;
        Aweme aweme = this.x;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        return new C1308740k3J(enterFrom, 0, z ? 1 : 0, aid);
    }

    public final boolean LJJIJIIJIL() {
        Integer num;
        Aweme aweme = this.x;
        if (aweme == null || (num = aweme.horizontalType) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final void LJJIJL() {
        C1308490k2u c1308490k2u;
        AbstractC1309620k4j abstractC1309620k4j = this.E;
        if ((abstractC1309620k4j instanceof C1308490k2u) && (c1308490k2u = (C1308490k2u) abstractC1309620k4j) != null) {
            c1308490k2u.l = true;
            c1308490k2u.LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void handlePageResume() {
        C1312150k8o c1312150k8o;
        super.handlePageResume();
        if (LJJIJIIJIL() && (c1312150k8o = this.x1) != null) {
            C1312150k8o.LIZIZ(c1312150k8o);
        }
    }

    public final boolean LJJIJIIJI() {
        User author;
        Aweme aweme;
        User author2;
        Aweme aweme2 = this.x;
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        } else {
            author = null;
        }
        if (author == null || ((aweme = this.x) != null && (author2 = aweme.getAuthor()) != null && author2.getAuthorSourceType() == 2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public void unBind() {
        super.unBind();
        EventBusWrapper.unregister(this);
        C1308580k33 c1308580k33 = this.y1;
        c1308580k33.a = null;
        c1308580k33.b = null;
        c1308580k33.d = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f12913J);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.H0);
        this.H0.setVisibility(8);
        this.Z.setVisibility(0);
        this.U.setVisibility(0);
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.cl1("seek_bar_visibility", this.C1);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LIZJ() {
        TeenSeekBarWidgetView teenSeekBarWidgetView;
        super.LIZJ();
        int i = this.I;
        if (i == 0 || i == 3) {
            C920003bv.LIZ.getClass();
            boolean zLJJI = C14HE.LJJI();
            AbstractC1309620k4j abstractC1309620k4j = this.E;
            if ((abstractC1309620k4j instanceof C1308490k2u) && abstractC1309620k4j != null) {
                boolean z = !zLJJI;
                AbstractC1309630k4k abstractC1309630k4k = abstractC1309620k4j.h;
                if ((abstractC1309630k4k instanceof TeenSeekBarWidgetView) && (teenSeekBarWidgetView = (TeenSeekBarWidgetView) abstractC1309630k4k) != null) {
                    if (z) {
                        View view = teenSeekBarWidgetView.C;
                        if (view != null) {
                            view.setBackgroundColor(UiExtKt.LJII(R.color.ConstBGInverse));
                            return;
                        }
                        return;
                    }
                    View view2 = teenSeekBarWidgetView.C;
                    if (view2 == null) {
                        return;
                    }
                    view2.setBackground(null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final boolean LJII() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 5, 51, 6, 7, 10, 11, 12, 13}).contains(Integer.valueOf(this.I));
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final String LJIILLIIL() {
        int i = this.I;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    if (i != 51) {
                                        switch (i) {
                                            case 10:
                                                return "like_page";
                                            case 11:
                                                return "collect_page";
                                            case 12:
                                                return "operation_creation_detail";
                                            case 13:
                                                return "recommend_square_detail";
                                            default:
                                                return "unknown";
                                        }
                                    }
                                    return "author_page";
                                }
                                return "species_pedia_page";
                            }
                            return "groot_page";
                        }
                        return "author_page";
                    }
                    return "hot_spot";
                }
                return "homepage_subscribe";
            }
            return this.c.getQualityMob().get("video_sub_tag");
        }
        return "homepage_recommend";
    }

    public final boolean LJJIJ() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 3, 5, 51, 10, 11}).contains(Integer.valueOf(this.I));
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public void onViewHolderUnSelected() {
        Fragment fragmentFindFragmentByTag;
        C1308490k2u c1308490k2u;
        DialogFragment dialogFragment;
        super.onViewHolderUnSelected();
        C1312150k8o c1312150k8o = this.x1;
        if (c1312150k8o != null) {
            c1312150k8o.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.H0);
        this.H0.setVisibility(8);
        this.Z.setVisibility(0);
        this.U.setVisibility(0);
        FragmentManager fragmentManager = this.b.getFragmentManager();
        TeenFeedDescModule teenFeedDescModule = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("AwemeMore");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        AbstractC1309620k4j abstractC1309620k4j = this.E;
        if ((abstractC1309620k4j instanceof C1308490k2u) && (c1308490k2u = (C1308490k2u) abstractC1309620k4j) != null) {
            c1308490k2u.l = false;
        }
        TeenFeedDescModule teenFeedDescModule2 = this.p1;
        if (teenFeedDescModule2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
        } else {
            teenFeedDescModule = teenFeedDescModule2;
        }
        teenFeedDescModule.LJIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final void LJJII(boolean z) {
        C1312150k8o c1312150k8o = this.x1;
        if (c1312150k8o != null) {
            c1312150k8o.LIZLLL = true;
            c1312150k8o.LJ = true;
        }
        super.LJJII(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLongClickGuideEvent(TeenLongPressEvent eventTeen) {
        Intrinsics.checkNotNullParameter(eventTeen, "eventTeen");
        if (this.I == 0 && LJIJJLI()) {
            LJJIJLIJ("long_press");
        }
    }

    public static String LJJIIZ(Aweme aweme) {
        if (aweme != null && !C1308570k32.LIZIZ(aweme)) {
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                long shareCount = statistics.getShareCount();
                if (shareCount > 0) {
                    return C874400YBv.LIZ(shareCount);
                }
            }
            return UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b2);
        }
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b2);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final void LJIJ(MotionEvent motionEvent) {
        float rawX;
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(1, "digg_aweme");
        }
        if (C1305620jyH.LIZIZ.hasLogin()) {
            LikeLayout likeLayout = this.f12913J;
            float rawY = 0.0f;
            if (motionEvent != null) {
                rawX = motionEvent.getRawX();
                rawY = motionEvent.getRawY();
            } else {
                rawX = 0.0f;
            }
            likeLayout.LIZ(rawX, rawY);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        String albumId;
        Aweme aweme;
        TeenAlbumInfo teenAlbumInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = this.x;
        if (aweme2 != null && (teenAlbumInfo = aweme2.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        if (Intrinsics.areEqual(albumId, event.LIZ.getAlbumId()) && (aweme = this.x) != null) {
            aweme.teenAlbumInfo = event.LIZ;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        String authorUid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.I == 0) {
            Aweme aweme = this.x;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(authorUid, event.getUid()) && !event.getSubscribe()) {
                this.f12915X.setVisibility(8);
            }
        }
    }

    public final void LJJIL(int i) {
        this.S.setVisibility(i);
        this.U.setVisibility(i);
        this.f12914O.setVisibility(i);
        this.P.setVisibility(i);
        this.L.setVisibility(i);
        this.Z.setVisibility(i);
        this.Q.setVisibility(i);
        if (i == 8) {
            this.V0.setVisibility(i);
        }
        if (TeenEnableAutoPlayExperiment.LIZJ && C1295300jhd.LIZ() && LJJIJ()) {
            this.b1.setVisibility(i);
        } else {
            this.b1.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareBubbleGuideEvent(C470490IQi eventTeen) {
        String aid;
        Intrinsics.checkNotNullParameter(eventTeen, "eventTeen");
        if (this.I == 0) {
            String str = eventTeen.LIZ;
            Aweme aweme = this.x;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                int iDip2Px = (int) UIUtils.dip2Px(this.b.getActivity(), 10.0f);
                TeenPopoverConfigure.Builder builder = new TeenPopoverConfigure.Builder();
                builder.LIZ = this.b.getActivity();
                String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b3);
                if (strLJIILJJIL == null) {
                    strLJIILJJIL = "";
                }
                builder.LJI = strLJIILJJIL;
                builder.LIZIZ = this.N;
                builder.LIZLLL = -iDip2Px;
                builder.LIZJ = 3;
                new TeenPopoverHelper(new TeenPopoverConfigure(builder), 300).LIZIZ();
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onShareEvent(C1308770k3M event) {
        String aid;
        long shareCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.x;
        if (aweme == null) {
            return;
        }
        Aweme aweme2 = event.LIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aweme.getAid())) {
            AwemeStatistics statistics2 = aweme.getStatistics();
            if (statistics2 != null) {
                Aweme aweme3 = event.LIZ;
                if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                    shareCount = statistics.getShareCount();
                } else {
                    shareCount = 1;
                }
                statistics2.setShareCount(shareCount);
            }
            this.M.setText(LJJIIZ(aweme));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(java.lang.String r11) {
        /*
            r10 = this;
            androidx.fragment.app.Fragment r1 = r10.b
            boolean r0 = r1 instanceof X.AbstractC1306010jyu
            r2 = 0
            if (r0 == 0) goto Lbf
            X.0jyu r1 = (X.AbstractC1306010jyu) r1
            if (r1 == 0) goto Lbf
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel r0 = r1.HV()
            if (r0 == 0) goto Lbf
            X.0jvr r3 = r0.LLIIJI()
            if (r3 == 0) goto Lc0
            long r0 = r3.LIZIZ()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L1f:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter r3 = (com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter) r3
            if (r3 == 0) goto L33
            java.util.HashMap<java.lang.String, java.lang.Boolean> r0 = r3.LJIIJ
            r0.clear()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LJII
            if (r0 == 0) goto L33
            r3.LIZLLL(r0)
        L33:
            java.lang.String r3 = "teen_landscape_click"
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r10.x
            com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams r5 = r10.c
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenVideoPlayerManager r0 = r10.A
            X.0k2t r0 = r0.a
            long r0 = r0.getCurPosition()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r7 = r11
            X.C09EX.LIZ(r3, r4, r5, r6, r7, r8, r9)
            X.0jyd r0 = r10.LJIILIIL()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto Lbd
            X.0k2t r0 = r0.a
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r0.getPlayState()
            if (r0 == 0) goto Lbd
            boolean r0 = r0.isPaused()
            if (r0 != r4) goto Lbd
            android.graphics.Bitmap r1 = r10.o
            if (r1 != 0) goto L73
            android.widget.FrameLayout r0 = r10.j
            android.graphics.Bitmap r1 = X.C1310410k60.LIZIZ(r0)
        L73:
            X.0jyd r0 = r10.LJIILIIL()
            if (r0 == 0) goto L7b
            X.0k2t r2 = r0.a
        L7b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.x
            X.0k59 r0 = X.C1310410k60.LIZ(r2, r0, r4, r1)
            X.C1305870jyg.LIZIZ = r0
            androidx.fragment.app.Fragment r0 = r10.b
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto Lbb
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto Lbb
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto Lbb
            int r1 = r0.orientation
            r0 = 2
            if (r1 != r0) goto Lbb
        L9c:
            androidx.fragment.app.Fragment r0 = r10.b
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            java.lang.String r0 = "//teen_mode_only/landscape_play"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams r1 = r10.c
            java.lang.String r0 = "extra_mob"
            r2.withParam(r0, r1)
            java.lang.String r0 = "bundle_orientation_landscape"
            r2.withParam(r0, r4)
            r2.withAnimation(r3, r3)
            r2.open()
            return
        Lbb:
            r4 = 0
            goto L9c
        Lbd:
            r1 = r2
            goto L73
        Lbf:
            r3 = r2
        Lc0:
            r8 = r2
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder.LJJIJIL(java.lang.String):void");
    }

    public final void LJJIJLIJ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (this.b.getFragmentManager() == null) {
            return;
        }
        TeenClickMoreFragment teenClickMoreFragment = new TeenClickMoreFragment();
        teenClickMoreFragment.getData().LIZIZ = this.x;
        C1309020k3l data = teenClickMoreFragment.getData();
        String enterFrom = this.c.getEnterFrom();
        data.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "<set-?>");
        data.LIZLLL = enterFrom;
        C1309020k3l data2 = teenClickMoreFragment.getData();
        data2.getClass();
        data2.LJ = enterMethod;
        C1309020k3l data3 = teenClickMoreFragment.getData();
        ArrayList<String> arrayList = new ArrayList<>();
        if (C1308640k39.LIZ() && !LJJIJIIJI()) {
            arrayList.add("download");
            arrayList.add("copy");
        }
        Aweme aweme = this.x;
        if (aweme == null || aweme.getAwemeType() != 68) {
            arrayList.add("speed_play");
        }
        int i = this.I;
        if (i == 0 || i == 4 || i == 13) {
            arrayList.add("dislike");
        }
        arrayList.add("report");
        if (TeenEnableAutoPlayExperiment.LIZJ) {
            if (LJJIJ()) {
                arrayList.add("auto_play");
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS81S0000000_28(7));
        }
        data3.LIZ = arrayList;
        teenClickMoreFragment.getData().LJFF = new MobParams("", this.c.getExtraMob(), new HashMap());
        teenClickMoreFragment.getData().LJIIIIZZ = true;
        teenClickMoreFragment.setLayoutCenter(LJJIJIIJI());
        teenClickMoreFragment.setFromFragment(this.b);
        FragmentManager fragmentManagerRequireFragmentManager = this.b.requireFragmentManager();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerRequireFragmentManager, "requireFragmentManager(...)");
        teenClickMoreFragment.show(fragmentManagerRequireFragmentManager, "AwemeMore");
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "feed_share_panel_show");
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public void onViewHolderSelected(int i) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        InterfaceC1304780jwv interfaceC1304780jwv;
        super.onViewHolderSelected(i);
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS172S0101000_28(this, i, 5), AFLambdaS326S0000000_28.get$arr$(554));
        Fragment fragment = this.b;
        if (fragment instanceof TeenAmeBaseFragment) {
            teenAmeBaseFragment = (TeenAmeBaseFragment) fragment;
        } else {
            teenAmeBaseFragment = null;
        }
        if (teenAmeBaseFragment != null && teenAmeBaseFragment.d) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 712), AFLambdaS326S0000000_28.get$arr$(555));
            Aweme aweme = this.x;
            if (aweme == null) {
                return;
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL = LJIILL();
            String strLIZJ = C1310410k60.LIZJ(aweme);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (!C1308590k34.LIZIZ(teenSharedVideoStateVMLJIILL, strLIZJ)) {
                LJJI(0L, LJIILLIIL(), true);
            } else {
                LJJII(false);
            }
            if (LJII()) {
                ActivityResultCaller activityResultCaller = this.b;
                if ((activityResultCaller instanceof InterfaceC1304780jwv) && (interfaceC1304780jwv = (InterfaceC1304780jwv) activityResultCaller) != null) {
                    interfaceC1304780jwv.vR(this.x);
                }
            }
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 713), AFLambdaS326S0000000_28.get$arr$(556));
            return;
        }
        this.D = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void toggleAutoPlayGuideEvent(C1308710k3G event) {
        DuxPopover duxPopover;
        DuxPopover duxPopover2;
        Intrinsics.checkNotNullParameter(event, "event");
        C2201408d7 c2201408d7 = this.v1;
        if (c2201408d7 != null && (duxPopover2 = c2201408d7.j) != null && duxPopover2.isShowing()) {
            return;
        }
        if (event.LIZ) {
            if (!LJIJJ() || !UiExtKt.LJIIZILJ(this.b1)) {
                return;
            }
            int iDip2Px = (int) UIUtils.dip2Px(this.b.getActivity(), 8.0f);
            TeenPopoverConfigure.Builder builder = new TeenPopoverConfigure.Builder();
            builder.LIZ = this.b.getActivity();
            String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f11885d);
            if (strLJIILJJIL == null) {
                strLJIILJJIL = "";
            }
            builder.LJI = strLJIILJJIL;
            builder.LIZIZ = this.b1;
            builder.LIZLLL = -iDip2Px;
            builder.LIZJ = 3;
            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
            builder.getClass();
            TeenPopoverHelper teenPopoverHelper = new TeenPopoverHelper(new TeenPopoverConfigure(builder), 400);
            this.g1 = teenPopoverHelper;
            teenPopoverHelper.LIZIZ();
            C1308890k3Y.LIZ = true;
            Task.callInBackground(new Callable() { // from class: X.0k3X
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Keva keva = C1308900k3Z.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("has_shown_auto_play_guide_pop");
                    sb.append(C1308900k3Z.LIZ());
                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        TeenPopoverHelper teenPopoverHelper2 = this.g1;
        if (teenPopoverHelper2 == null || (duxPopover = teenPopoverHelper2.LIZJ) == null || !duxPopover.isShowing()) {
            return;
        }
        TeenPopoverHelper teenPopoverHelper3 = this.g1;
        if (teenPopoverHelper3 != null) {
            TeenPopoverHelper.dismiss$default(teenPopoverHelper3, false, 1, null);
        }
        C1308890k3Y.LIZ = true;
        Task.callInBackground(new Callable() { // from class: X.0k3X
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Keva keva = C1308900k3Z.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has_shown_auto_play_guide_pop");
                sb.append(C1308900k3Z.LIZ());
                keva.storeBoolean(StringBuilderCache.release(sb), true);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIIJZLJL(boolean z, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            if (z) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    ((View) entry.getKey()).setVisibility(0);
                }
            } else if (((View) entry.getKey()).getVisibility() == 0) {
                ((View) entry.getKey()).setVisibility(8);
                map.put(entry.getKey(), Boolean.TRUE);
            } else {
                map.put(entry.getKey(), Boolean.FALSE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public void bind(Aweme aweme, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        User author;
        super.bind(aweme, i);
        C1308580k33 c1308580k33 = this.y1;
        Fragment fragment = this.b;
        C1318760kJT c1318760kJT = this.z;
        c1308580k33.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        c1308580k33.a = aweme;
        c1308580k33.b = fragment;
        c1308580k33.d = c1318760kJT;
        EventBusWrapper.register(this);
        if (C1308640k39.LIZ() && !LJJIJIIJI()) {
            this.N.setImageResource(R.drawable.__res_0x7f085dcb);
            this.M.setText(LJJIIZ(aweme));
        } else {
            this.N.setImageResource(R.drawable.__res_0x7f085dc4);
            this.M.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f11889a));
        }
        if (aweme != null) {
            ViewGroup.LayoutParams layoutParams = this.U.getLayoutParams();
            String nickname = null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (!C1308570k32.LIZIZ(aweme) && !TextUtils.isEmpty(aweme.getDesc())) {
                TeenLaunchTaskUtils.LIZIZ(new ALambdaS302S0300000_28(this, aweme, marginLayoutParams, 13), AFLambdaS326S0000000_28.get$arr$(553));
            } else {
                this.S.setVisibility(8);
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = UnitUtils.dp2px(12.0d);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.U, marginLayoutParams);
            }
            if (this.I == 0 && (author = aweme.getAuthor()) != null && author.getMinorSubscribeStatus() == 1) {
                this.f12915X.setVisibility(0);
            } else {
                this.f12915X.setVisibility(8);
            }
            User author2 = aweme.getAuthor();
            if (author2 != null && author2.getNickname() != null) {
                this.V.setVisibility(0);
                DmtTextView dmtTextView = this.V;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    nickname = author3.getNickname();
                }
                sb.append(nickname);
                dmtTextView.setText(StringBuilderCache.release(sb));
            } else {
                this.V.setVisibility(8);
            }
            TeenBottomBar teenBottomBar = aweme.teenBottomBar;
            if (teenBottomBar != null && teenBottomBar.getBarType() == 3) {
                this.T.setTranslationY(UnitUtils.dp2px(18));
            } else {
                this.T.setTranslationY(0.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.V, new ACListenerS18S0200000_4(this, aweme, 339));
        }
        C1318760kJT c1318760kJT2 = this.z;
        if (c1318760kJT2 != null) {
            c1318760kJT2.al1("seek_bar_visibility", this.C1, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenFeedViewHolder(View itemView, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper, int i) {
        super(itemView, fragment, mobParams, feedAdaptationHelper, i);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        this.I = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f12913J = (LikeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.K = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.L = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.M = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.N = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f12914O = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.Q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bh2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.R = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.S = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        TeenMultiSegmentMaskView teenMultiSegmentMaskView = (TeenMultiSegmentMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.T = teenMultiSegmentMaskView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.U = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.V = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.W = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.f12915X = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.f12916Y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.Z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.H0 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.igz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.L0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.P0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.thn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.V0 = (ShapeButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ig0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.b1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        this.y1 = new C1308580k33();
        if (C1308640k39.LIZ()) {
            this.l.setListener(new InterfaceC1312030k8c() { // from class: X.0k30
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    TeenFeedViewHolder teenFeedViewHolder = this.LIZ;
                    teenFeedViewHolder.LJJIJLIJ("long_press");
                    ProgressRelatedGuideHelper.LIZ("share_press");
                    UiExtKt.LJIJJ(teenFeedViewHolder.l);
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 542));
        this.p1 = new TeenFeedDescModule(R.id.ig7, teenMultiSegmentMaskView);
        Context context = this.b.getContext();
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            TeenFeedDescModule teenFeedDescModule = this.p1;
            if (teenFeedDescModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
                teenFeedDescModule = null;
            }
            frameLayout.addView(teenFeedDescModule.onCreateView(context, frameLayout));
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 710), AFLambdaS326S0000000_28.get$arr$(552));
        this.C1 = new AObjectS165S0100000_28(this, 130);
    }
}
