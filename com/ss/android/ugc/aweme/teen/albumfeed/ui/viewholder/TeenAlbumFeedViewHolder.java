package com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder;

import X.AbstractC1309620k4j;
import X.C09EX;
import X.C0G0D;
import X.C1295300jhd;
import X.C1304650jwi;
import X.C1305620jyH;
import X.C1306220jzF;
import X.C1308400k2l;
import X.C1308470k2s;
import X.C1308560k31;
import X.C1308590k34;
import X.C1308620k37;
import X.C1308630k38;
import X.C1308740k3J;
import X.C1309020k3l;
import X.C1309120k3v;
import X.C1310410k60;
import X.C1312150k8o;
import X.C1318760kJT;
import X.C2201908dC;
import X.C2380409Eh;
import X.C903803Yj;
import X.InterfaceC1306680jzz;
import X.InterfaceC1309350k4I;
import X.InterfaceC1312030k8c;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumLandscapeBtnWidgetView;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.module.TeenFeedDescModule;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.ProgressRelatedGuideHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenAlbumFeedViewHolder extends TeenBaseFeedViewHolder implements InterfaceC1306680jzz {
    public C1309120k3v H0;
    public final LikeLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final View f12899J;
    public final FrameLayout K;
    public final FrameLayout L;
    public int L0;
    public final View M;
    public final View N;

    /* renamed from: O, reason: collision with root package name */
    public final View f12900O;
    public TeenFeedDescModule P;
    public final Lazy Q;
    public final Lazy R;
    public final WidgetManager S;
    public final C2380409Eh T;
    public final C1308470k2s U;
    public final C2201908dC V;
    public final C1308560k31 W;

    /* renamed from: X, reason: collision with root package name */
    public final C1308620k37 f12901X;

    /* renamed from: Y, reason: collision with root package name */
    public C1308630k38 f12902Y;
    public TeenDiggWidget Z;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final String LJIILLIIL() {
        return "album_page";
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LIZIZ() {
        super.LIZIZ();
        UiExtKt.LJIILL(this.f12899J);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LJFF() {
        super.LJFF();
        UiExtKt.LJJIFFI(this.f12899J, true);
    }

    public final TeenAlbumActivityVM LJJIIJ() {
        return (TeenAlbumActivityVM) this.Q.getValue();
    }

    @Override // X.InterfaceC1306680jzz
    public final void onPanelClose() {
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "choose_episode_panel_hide");
        }
    }

    @Override // X.InterfaceC1306680jzz
    public final void onPanelShow() {
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "choose_episode_panel_show");
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void unBind() {
        super.unBind();
        EventBusWrapper.unregister(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.I);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void LIZLLL() {
        C1312150k8o c1312150k8o;
        super.LIZLLL();
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = LJJIIJ();
        if (teenAlbumActivityVMLJJIIJ != null && (c1312150k8o = teenAlbumActivityVMLJJIIJ.i) != null) {
            c1312150k8o.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final List<View> LJIIJJI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.K, this.L, this.M});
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
        return new C1308740k3J(enterFrom, 1, z ? 1 : 0, aid);
    }

    public final boolean LJJIIJZLJL() {
        Integer numValueOf;
        Aweme aweme = this.x;
        if (aweme == null) {
            return false;
        }
        Video video = aweme.getVideo();
        Integer numValueOf2 = null;
        if (video != null) {
            numValueOf = Integer.valueOf(video.getWidth());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            numValueOf2 = Integer.valueOf(video2.getHeight());
        }
        if (iLJI <= C0G0D.LJI(numValueOf2)) {
            return false;
        }
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = LJJIIJ();
        if (teenAlbumActivityVMLJJIIJ != null && teenAlbumActivityVMLJJIIJ.c != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void handlePageResume() {
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ;
        C1312150k8o c1312150k8o;
        super.handlePageResume();
        if (LJJIIJZLJL() && (teenAlbumActivityVMLJJIIJ = LJJIIJ()) != null && (c1312150k8o = teenAlbumActivityVMLJJIIJ.i) != null) {
            C1312150k8o.LIZIZ(c1312150k8o);
        }
        int i = this.L0;
        if (i >= 0) {
            onViewHolderSelected(i);
        }
        this.L0 = -1;
        Aweme aweme = this.x;
        if (aweme != null) {
            this.A.LJIIJJI(aweme, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderUnSelected() {
        C1312150k8o c1312150k8o;
        super.onViewHolderUnSelected();
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = LJJIIJ();
        if (teenAlbumActivityVMLJJIIJ != null && (c1312150k8o = teenAlbumActivityVMLJJIIJ.i) != null) {
            c1312150k8o.LIZ();
        }
        C1308470k2s c1308470k2s = this.U;
        TeenFeedDescModule teenFeedDescModule = null;
        c1308470k2s.j = null;
        c1308470k2s.k = false;
        TeenFeedDescModule teenFeedDescModule2 = this.P;
        if (teenFeedDescModule2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
        } else {
            teenFeedDescModule = teenFeedDescModule2;
        }
        teenFeedDescModule.LJIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final void LJIJ(MotionEvent motionEvent) {
        float rawX;
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(1, "digg_aweme");
        }
        if (C1305620jyH.LIZIZ.hasLogin()) {
            LikeLayout likeLayout = this.I;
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

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        boolean z;
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ;
        MutableLiveData<Boolean> mutableLiveData;
        Fragment fragment = this.b;
        if (fragment instanceof TeenAmeBaseFragment) {
            teenAmeBaseFragment = (TeenAmeBaseFragment) fragment;
        } else {
            teenAmeBaseFragment = null;
        }
        if (teenAmeBaseFragment != null) {
            z = teenAmeBaseFragment.d;
        } else {
            z = false;
        }
        if (message != null && message.what == 0 && z && (teenAlbumActivityVMLJJIIJ = LJJIIJ()) != null && (mutableLiveData = teenAlbumActivityVMLJJIIJ.n) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEyeRemindEvent(TeenEyeRemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEyeRemindEvent(event);
        if (event.isShow()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12899J);
            C903803Yj.LIZIZ(arrayList, null).start();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.f12899J);
            C903803Yj.LIZ(arrayList2).start();
            this.A.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final void LJIIJ(Aweme aweme) {
        int iIntValue;
        int height;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.d.getClass();
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = LJJIIJ();
        if (teenAlbumActivityVMLJJIIJ != null && (mutableLiveData = teenAlbumActivityVMLJJIIJ.j) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 1;
        }
        if (iIntValue == 1) {
            VerticalViewPager verticalViewPagerLJIIZILJ = LJIIZILJ();
            if (verticalViewPagerLJIIZILJ != null) {
                height = verticalViewPagerLJIIZILJ.getHeight();
            } else {
                height = 0;
            }
            C1308400k2l c1308400k2l = this.d;
            Context context = this.a.getContext();
            Video video = aweme.getVideo();
            FrameLayout frameLayout = this.j;
            SmartImageView smartImageView = this.k;
            aweme.getOcrLocation();
            c1308400k2l.getClass();
            C1308400k2l.LIZIZ(context, video, frameLayout, smartImageView, height);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.j.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0k0E
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int top = this.a.j.getTop();
                    int height2 = this.a.j.getHeight();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.id6);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.idw);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    AhaUtil.Companion.getClass();
                    int iLIZ = C1865690yXc.LIZ(12.0f);
                    int top2 = top + height2 + iLIZ;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop() < top2) {
                        top2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop() - iLIZ;
                    }
                    if (layoutParams2.topMargin == top2) {
                        return;
                    }
                    layoutParams2.topMargin = top2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                }
            });
        } else {
            C1308400k2l c1308400k2l2 = this.d;
            Context context2 = this.a.getContext();
            Video video2 = aweme.getVideo();
            FrameLayout frameLayout2 = this.j;
            SmartImageView smartImageView2 = this.k;
            aweme.getOcrLocation();
            c1308400k2l2.getClass();
            C1308400k2l.LIZJ(context2, video2, frameLayout2, smartImageView2);
            if (iIntValue != 1) {
                this.k.setBackgroundResource(0);
            }
            ViewUtils.LJIILJJIL(false, this.p, this.q);
            ViewUtils.LJIILJJIL(false, this.r, this.s);
        }
        this.k.setBackgroundResource(R.drawable.__res_0x7f085d99);
        ViewUtils.LJIILJJIL(false, this.p, this.q);
        ViewUtils.LJIILJJIL(false, this.r, this.s);
    }

    public final void LJJIIZ(String str) {
        TeenClickMoreFragment teenClickMoreFragment = new TeenClickMoreFragment();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("speed_play");
        arrayList.add("report");
        teenClickMoreFragment.getData().LIZIZ = this.x;
        C1309020k3l data = teenClickMoreFragment.getData();
        String enterFrom = this.c.getEnterFrom();
        data.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "<set-?>");
        data.LIZLLL = enterFrom;
        C1309020k3l data2 = teenClickMoreFragment.getData();
        data2.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        data2.LJ = str;
        teenClickMoreFragment.getData().LIZ = arrayList;
        teenClickMoreFragment.getData().LJFF = new MobParams("", this.c.getExtraMob(), new HashMap());
        teenClickMoreFragment.getData().LJII = true;
        teenClickMoreFragment.getData().LJIIIIZZ = true;
        teenClickMoreFragment.setLayoutCenter(true);
        FragmentManager fragmentManager = this.b.getFragmentManager();
        Intrinsics.checkNotNull(fragmentManager);
        teenClickMoreFragment.show(fragmentManager, "AwemeMore");
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "feed_share_panel_show");
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderSelected(int i) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        TeenAlbumStatus status;
        Long recordProgress;
        TeenAlbumStatus teenAlbumStatusCopy;
        TeenAlbumInfo teenAlbumInfoCopy;
        TeenAlbumStatus status2;
        TeenAlbumFeedFragment teenAlbumFeedFragment;
        FragmentActivity activity;
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ;
        C1312150k8o c1312150k8o;
        super.onViewHolderSelected(i);
        C1306220jzF c1306220jzF = (C1306220jzF) this.R.getValue();
        boolean z = false;
        if (c1306220jzF != null && c1306220jzF.v) {
            C1306220jzF c1306220jzF2 = (C1306220jzF) this.R.getValue();
            if (c1306220jzF2 != null) {
                c1306220jzF2.v = false;
                return;
            }
            return;
        }
        Fragment fragment = this.b;
        if ((fragment instanceof TeenAmeBaseFragment) && (teenAmeBaseFragment = (TeenAmeBaseFragment) fragment) != null && teenAmeBaseFragment.d) {
            TeenFeedDescModule teenFeedDescModule = this.P;
            if (teenFeedDescModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
                teenFeedDescModule = null;
            }
            teenFeedDescModule.LJIJ(true);
            C1318760kJT c1318760kJT = this.z;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Integer.valueOf(i), "on_page_selected");
            }
            Aweme aweme = this.x;
            if (aweme == null) {
                return;
            }
            if (LJJIIJZLJL() && !C1295300jhd.LIZ()) {
                TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ2 = LJJIIJ();
                if ((teenAlbumActivityVMLJJIIJ2 == null || teenAlbumActivityVMLJJIIJ2.i == null) && (activity = this.b.getActivity()) != null && (teenAlbumActivityVMLJJIIJ = LJJIIJ()) != null) {
                    C1312150k8o c1312150k8o2 = new C1312150k8o(activity);
                    c1312150k8o2.LJIIIZ = new ALambdaS859S0100000_28(this, 689);
                    c1312150k8o2.LJIIIIZZ = new ALambdaS859S0100000_28(this, 690);
                    c1312150k8o2.LJI = new ALambdaS859S0100000_28(this, 691);
                    c1312150k8o2.LJII = new ALambdaS859S0100000_28(this, 692);
                    c1312150k8o2.LJFF = 400L;
                    teenAlbumActivityVMLJJIIJ.i = c1312150k8o2;
                }
                TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ3 = LJJIIJ();
                if (teenAlbumActivityVMLJJIIJ3 != null && (c1312150k8o = teenAlbumActivityVMLJJIIJ3.i) != null) {
                    C1312150k8o.LIZIZ(c1312150k8o);
                }
                C09EX.LIZIZ(aweme, this.c, ProfileManager.VERSION);
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL = LJIILL();
            String strLIZJ = C1310410k60.LIZJ(aweme);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (!C1308590k34.LIZIZ(teenSharedVideoStateVMLJIILL, strLIZJ)) {
                Fragment fragment2 = this.b;
                if ((fragment2 instanceof TeenAlbumFeedFragment) && (teenAlbumFeedFragment = (TeenAlbumFeedFragment) fragment2) != null && teenAlbumFeedFragment.UV()) {
                    z = true;
                }
                TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
                long j = 0;
                if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (recordProgress = status.getRecordProgress()) != null) {
                    long jLongValue = recordProgress.longValue();
                    if (jLongValue > 0) {
                        TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
                        if (teenAlbumInfo2 != null && (status2 = teenAlbumInfo2.getStatus()) != null) {
                            teenAlbumStatusCopy = status2.copy(status2.currentEpisode, status2.recordEpisode, status2.totalEpisode, 0L, status2.playTimes);
                        } else {
                            teenAlbumStatusCopy = null;
                        }
                        TeenAlbumInfo teenAlbumInfo3 = aweme.teenAlbumInfo;
                        if (teenAlbumInfo3 != null) {
                            teenAlbumInfoCopy = teenAlbumInfo3.copy(teenAlbumInfo3.albumId, teenAlbumInfo3.title, teenAlbumInfo3.coverUrlModel, teenAlbumInfo3.autoGenCover, teenAlbumInfo3.dynamicCover, teenAlbumStatusCopy, teenAlbumInfo3.orientation, teenAlbumInfo3.icon, teenAlbumInfo3.source, teenAlbumInfo3.collectStatus, teenAlbumInfo3.ipExtraInfo, teenAlbumInfo3.fakeAlbumType, teenAlbumInfo3.clipCover, teenAlbumInfo3.pageToken);
                        } else {
                            teenAlbumInfoCopy = null;
                        }
                        aweme.teenAlbumInfo = teenAlbumInfoCopy;
                        C1318760kJT c1318760kJT2 = this.z;
                        if (c1318760kJT2 != null) {
                            c1318760kJT2.bl1(null, "on_resume_from_recorded");
                        }
                        j = jLongValue * 1000;
                    }
                }
                LJJI(j, "album_page", z);
            } else {
                LJJII(false);
            }
            this.U.j = new ALambdaS859S0100000_28(this, 694);
            if (!this.F) {
                C1308470k2s c1308470k2s = this.U;
                c1308470k2s.k = true;
                c1308470k2s.LJJ();
                return;
            }
            return;
        }
        this.L0 = i;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        EventBusWrapper.register(this);
        if (aweme != null) {
            TeenFeedDescModule teenFeedDescModule = this.P;
            if (teenFeedDescModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
                teenFeedDescModule = null;
            }
            teenFeedDescModule.LJIIZILJ(this.b, aweme, this.c, this.z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.09Eh] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0k2x] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.08dC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0k31] */
    public TeenAlbumFeedViewHolder(View itemView, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper) {
        MutableLiveData<Integer> mutableLiveData;
        super(itemView, fragment, mobParams, feedAdaptationHelper, 2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.I = (LikeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.id7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f12899J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.idz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.K = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.id5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.id4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.L = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.idt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.M = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.idu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.N = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.id0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.idw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f12900O = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(fragment, 693));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(fragment, 695));
        this.R = lazy;
        WidgetManager widgetManagerOf = WidgetManager.of(fragment, itemView);
        widgetManagerOf.setDataCenter(this.z);
        this.S = widgetManagerOf;
        this.T = new AbstractC1309620k4j() { // from class: X.09Eh
            @Override // X.AbstractC1330370kcC
            public final int LJIILLIIL() {
                return R.layout.__res_0x7f0d3623;
            }

            @Override // X.AbstractC1309620k4j
            public final AbstractC1309630k4k LJIJJLI(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return new TeenAlbumLandscapeBtnWidgetView(view);
            }
        };
        C1308470k2s c1308470k2s = new C1308470k2s(new InterfaceC1309350k4I() { // from class: X.0k2x
            @Override // X.InterfaceC1309350k4I
            public final void LIZ() {
                MutableLiveData<Integer> mutableLiveData2;
                Integer value;
                TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = this.LIZ.LJJIIJ();
                if (teenAlbumActivityVMLJJIIJ != null && (mutableLiveData2 = teenAlbumActivityVMLJJIIJ.j) != null && (value = mutableLiveData2.getValue()) != null && value.intValue() == 1) {
                    this.LIZ.M.setVisibility(0);
                    this.LIZ.f12900O.setVisibility(0);
                }
            }

            @Override // X.InterfaceC1309350k4I
            public final void onStartTrackingTouch() {
                MutableLiveData<Integer> mutableLiveData2;
                Integer value;
                TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = this.LIZ.LJJIIJ();
                if (teenAlbumActivityVMLJJIIJ != null && (mutableLiveData2 = teenAlbumActivityVMLJJIIJ.j) != null && (value = mutableLiveData2.getValue()) != null && value.intValue() == 1) {
                    this.LIZ.M.setVisibility(4);
                    this.LIZ.f12900O.setVisibility(4);
                }
            }
        });
        this.U = c1308470k2s;
        this.V = new AbstractC1309620k4j() { // from class: X.08dC
            @Override // X.AbstractC1330370kcC
            public final int LJIILLIIL() {
                return R.layout.__res_0x7f0d362c;
            }

            @Override // X.AbstractC1309620k4j
            public final AbstractC1309630k4k LJIJJLI(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return new C2201808dB(view);
            }
        };
        final TeenAlbumFeedViewHolder$playControlLandscapeWidget$1 teenAlbumFeedViewHolder$playControlLandscapeWidget$1 = new TeenAlbumFeedViewHolder$playControlLandscapeWidget$1(this);
        this.W = new AbstractC1309620k4j(teenAlbumFeedViewHolder$playControlLandscapeWidget$1) { // from class: X.0k31
            public final Function2<View, MotionEvent, Unit> i;

            @Override // X.AbstractC1330370kcC
            public final int LJIILLIIL() {
                return R.layout.__res_0x7f0d3629;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(teenAlbumFeedViewHolder$playControlLandscapeWidget$1, "doubleClickAction");
                this.i = teenAlbumFeedViewHolder$playControlLandscapeWidget$1;
            }

            @Override // X.AbstractC1309620k4j
            public final AbstractC1309630k4k LJIJJLI(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return new TeenAlbumLandscapePlayControlWidgetView(view, this.i);
            }
        };
        this.f12901X = new C1308620k37((C1304650jwi) lazy.getValue());
        this.L0 = -1;
        this.E = c1308470k2s;
        this.l.setListener(new InterfaceC1312030k8c() { // from class: X.0k2z
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                this.LIZ.LJJIIZ("long_press");
                ProgressRelatedGuideHelper.LIZ("share_press");
                UiExtKt.LJIJJ(this.LIZ.l);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS42S0100000_4(this, 540));
        this.P = new TeenFeedDescModule(R.id.id4, (TeenMultiSegmentMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        Context context = this.b.getContext();
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            TeenFeedDescModule teenFeedDescModule = this.P;
            if (teenFeedDescModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
                teenFeedDescModule = null;
            }
            frameLayout.addView(teenFeedDescModule.onCreateView(context, frameLayout));
        }
        TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = LJJIIJ();
        if (teenAlbumActivityVMLJJIIJ != null && (mutableLiveData = teenAlbumActivityVMLJJIIJ.j) != null) {
            mutableLiveData.observe(this.b.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 128));
        }
        LIZJ();
    }
}
