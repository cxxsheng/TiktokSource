package com.ss.android.ugc.aweme.listen.v2.util;

import X.AbstractC20195513tO;
import X.AbstractC20195913tS;
import X.C08QB;
import X.C0WGS;
import X.C1326500kVx;
import X.C1348760l5r;
import X.C1349410l6u;
import X.C1400400mR9;
import X.C20139313kK;
import X.C20139813kP;
import X.C20140813kZ;
import X.C20174813q3;
import X.C20195313tM;
import X.C20195413tN;
import X.C2203921B7j;
import X.C554340Lht;
import X.C554370Lhw;
import X.C559490LqC;
import X.C616760O0x;
import X.C616780O0z;
import X.C815630VsM;
import X.C815860Vsj;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS433S0200000_28;
import Y.ADListenerS712S0100000_28;
import Y.AObjectS57S0400000_40;
import Y.AObjectS92S0200000_40;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes36.dex */
public final class ListenAwemePanelKt {
    public static final String LIZ(C20140813kZ c20140813kZ, EntranceParam entranceParam) {
        if (c20140813kZ instanceof ListenFeedCompilationItem) {
            return C815630VsM.LIZIZ("compilation_play");
        }
        if (entranceParam != null) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_homepage", "douyinselect_homepage_my_tab"}).contains(entranceParam.a)) {
                C815860Vsj c815860Vsj = C815630VsM.LIZ;
                return C815630VsM.LIZIZ(entranceParam.p);
            }
            C815860Vsj c815860Vsj2 = C815630VsM.LIZ;
            return C815630VsM.LIZIZ(entranceParam.a);
        }
        return "播放列表";
    }

    public static final DuxBasicPanel LIZIZ(DuxBasicPanel.Builder builder, Context context, String title) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060121);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        basicPanelDefaultHeader.LJFF(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, title, null, Boolean.TRUE, 2, null);
        basicPanelDefaultHeader.setForceSupportSwipeToClose(true);
        basicPanelDefaultHeader.setTitleColor(ExtKt.LIZ(R.color.TextPrimary));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(basicPanelDefaultHeader.LJIILIIL, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription("关闭");
        }
        if (TiktokSkinHelper.isNightMode()) {
            basicPanelDefaultHeader.LJIIIZ();
        } else {
            basicPanelDefaultHeader.switchToBlackIconStyle();
        }
        builder.header(basicPanelDefaultHeader);
        BasicPanelHeader basicPanelHeader = null;
        builder.adaptNavBarColor(true, null);
        builder.LJIIIIZZ = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        final DuxBasicPanel duxBasicPanelBuild = builder.build();
        BasicPanelHeader basicPanelHeader2 = builder.LIZLLL;
        if (basicPanelHeader2 != null) {
            if (basicPanelHeader2 instanceof BasicPanelDefaultHeader) {
                basicPanelHeader = basicPanelHeader2;
            }
            BasicPanelDefaultHeader basicPanelDefaultHeader2 = (BasicPanelDefaultHeader) basicPanelHeader;
            if (basicPanelDefaultHeader2 != null) {
                basicPanelDefaultHeader2.setOnCloseClickListener(new ACListenerS40S0100000_2(duxBasicPanelBuild, 3025));
            }
        }
        View view = builder.LJ;
        if (view != null) {
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        duxBasicPanelBuild.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dqo
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart(lifecycleOwner);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart(LifecycleOwner owner) {
                FrameLayout bottomSheet;
                Intrinsics.checkNotNullParameter(owner, "owner");
                Dialog dialog = duxBasicPanelBuild.getDialog();
                if (dialog != null) {
                    if (!(dialog instanceof DuxBasePanelDialog)) {
                        dialog = null;
                    }
                    BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog;
                    if (bottomSheetDialog != null && (bottomSheet = bottomSheetDialog.getBottomSheet()) != null) {
                        bottomSheet.setBackground(null);
                    }
                }
                duxBasicPanelBuild.getLifecycle().removeObserver(this);
            }
        });
        return duxBasicPanelBuild;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [com.ss.android.ugc.aweme.listen.v2.presenter.control.list.play.ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1] */
    public static final DuxBasicPanel LIZJ(DuxBasicPanel.Builder builder, Context context, String title, ListenAwemeNewPlayer listenAwemeNewPlayer, C1400400mR9 c1400400mR9, final C20174813q3 c20174813q3, View.OnClickListener onClickListener) {
        AudioPlayMode value;
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        MutableLiveData<AudioPlayMode> mutableLiveData;
        View view;
        SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        ListenAwemeFragmentVM listenAwemeFragmentVM2;
        MutableLiveData<AudioPlayMode> mutableLiveData2;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060121);
        C20195313tM c20195313tM = new C20195313tM(context);
        ALambdaS513S0200000_40 aLambdaS513S0200000_40 = new ALambdaS513S0200000_40(c1400400mR9, c20195313tM, 37);
        c20195313tM.LJII.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        c20195313tM.LJIIIIZZ.setText(title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20195313tM.LJII, onClickListener);
        if ((c1400400mR9 == null || (value = c1400400mR9.f) == null) && (listenAwemeNewPlayer == null || (listenAwemeFragmentVM = listenAwemeNewPlayer.LJII) == null || (mutableLiveData = listenAwemeFragmentVM.r) == null || (value = mutableLiveData.getValue()) == null)) {
            value = AudioPlayMode.PLAY_IN_ORDER;
        }
        c20195313tM.LJFF(value);
        if (listenAwemeNewPlayer != null && (listenAwemeFragmentVM2 = listenAwemeNewPlayer.LJII) != null && (mutableLiveData2 = listenAwemeFragmentVM2.r) != null) {
            mutableLiveData2.observeForever(new C1348760l5r(aLambdaS513S0200000_40));
        }
        builder.LJIIJJI = new ADListenerS433S0200000_28(listenAwemeNewPlayer, aLambdaS513S0200000_40, 2);
        c20195313tM.setForceSupportSwipeToClose(true);
        c20195313tM.LJIIIIZZ.setTextColor(ExtKt.LIZ(R.color.TextPrimary));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20195313tM.LJII, R.id.tv_title);
        if (textView != null) {
            ListenAwemeCommonExtKt.LJI(textView, null, null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20195313tM.LJII, R.id.nbe);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, null);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20195313tM.LJII, R.id._2wr_res_0x7f0abba0);
        if (textView2 != null) {
            ListenAwemeCommonExtKt.LJI(textView2, null, null);
        }
        builder.header(c20195313tM);
        builder.adaptNavBarColor(true, null);
        builder.LJIIIIZZ = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        final DuxBasicPanel duxBasicPanelBuild = builder.build();
        boolean z = c20195313tM instanceof BasicPanelDefaultHeader;
        Object obj = c20195313tM;
        if (!z) {
            obj = null;
        }
        BasicPanelDefaultHeader basicPanelDefaultHeader = (BasicPanelDefaultHeader) obj;
        if (basicPanelDefaultHeader != null) {
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(duxBasicPanelBuild, 3026));
        }
        View view2 = builder.LJ;
        if (view2 != null) {
            view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        LifecycleObserver lifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0dqp
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart(lifecycleOwner);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart(LifecycleOwner owner) {
                FrameLayout bottomSheet;
                Intrinsics.checkNotNullParameter(owner, "owner");
                Dialog dialog = duxBasicPanelBuild.getDialog();
                if (dialog != null) {
                    if (!(dialog instanceof DuxBasePanelDialog)) {
                        dialog = null;
                    }
                    BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog;
                    if (bottomSheetDialog != null && (bottomSheet = bottomSheetDialog.getBottomSheet()) != null) {
                        bottomSheet.setBackground(null);
                    }
                }
                duxBasicPanelBuild.getLifecycle().removeObserver(this);
            }
        };
        C0WGS c0wgs = new C0WGS();
        duxBasicPanelBuild.setOnDismissListener(c0wgs);
        duxBasicPanelBuild.getLifecycle().addObserver(lifecycleObserver);
        if (c20174813q3 != null && (view = builder.LJ) != null && (smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ozd)) != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ozc)) != null) {
            final C20195413tN c20195413tN = new C20195413tN(c20174813q3.b, new C08QB() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.control.list.play.ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1
                @Override // X.C08QB
                public final void LIZ(C20140813kZ item, C1349410l6u viewHolder) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    ItemTouchHelper itemTouchHelper = c20174813q3.c;
                    if (itemTouchHelper != null) {
                        itemTouchHelper.startDrag(viewHolder);
                    }
                    C559490LqC.LIZIZ(30L);
                }

                @Override // X.C08QB
                public final void LIZIZ(final C20140813kZ item, final C1326500kVx viewHolder) {
                    AbstractC20195513tO abstractC20195513tO;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    if (viewHolder.h) {
                        return;
                    }
                    ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20174813q3.f;
                    if (listenAwemeFragmentVM3 != null && (abstractC20195513tO = listenAwemeFragmentVM3.c) != null && ((ArrayList) abstractC20195513tO.nl1()).size() <= 1) {
                        return;
                    }
                    viewHolder.h = true;
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    final C20174813q3 c20174813q32 = c20174813q3;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    duxActionSheetBuilder.addHighlightAction("删除", new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.control.list.play.ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1$onLongClick$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(View view3, DialogFragment dialogFragment) {
                            AbstractC20195513tO abstractC20195513tO2;
                            View view4 = view3;
                            DialogFragment dialog = dialogFragment;
                            Intrinsics.checkNotNullParameter(view4, "view");
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            ListenAwemeFragmentVM listenAwemeFragmentVM4 = c20174813q32.f;
                            if (listenAwemeFragmentVM4 != null) {
                                C20139813kP.LJII(listenAwemeFragmentVM4, item);
                            }
                            ListenAwemeFragmentVM listenAwemeFragmentVM5 = c20174813q32.f;
                            if (listenAwemeFragmentVM5 != null && (abstractC20195513tO2 = listenAwemeFragmentVM5.c) != null) {
                                int adapterPosition = viewHolder.getAdapterPosition();
                                C554370Lhw<C20140813kZ> value2 = abstractC20195513tO2.ol1().getValue();
                                if (value2 != null) {
                                    value2.LIZIZ(new C554340Lht(adapterPosition), "flow_reset");
                                }
                                abstractC20195513tO2.tl1();
                            }
                            dialog.dismiss();
                            return Unit.INSTANCE;
                        }
                    });
                    DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                    duxActionSheetBuild.addOnDismissListener(new ADListenerS712S0100000_28(viewHolder, 16));
                    try {
                        duxActionSheetBuild.show(c20174813q3.b.LIZ.getParentFragmentManager(), (String) null);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.pre.con7.lis.pla10.ListenAwemePlaylistVM$initPlayingListPanelContent$adapter$1", "oloncl", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // X.C08QB
                public final void LIZJ(C20140813kZ item, C1326500kVx viewHolder) {
                    AbstractC20195513tO abstractC20195513tO;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    if (viewHolder.h) {
                        return;
                    }
                    ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20174813q3.f;
                    if (listenAwemeFragmentVM3 != null && (abstractC20195513tO = listenAwemeFragmentVM3.c) != null && ((ArrayList) abstractC20195513tO.nl1()).size() <= 1) {
                        return;
                    }
                    viewHolder.h = true;
                    ItemTouchHelper itemTouchHelper = c20174813q3.c;
                    if (itemTouchHelper != null && itemTouchHelper.f5098m.hasSwipeFlag(itemTouchHelper.r, viewHolder) && viewHolder.itemView.getParent() == itemTouchHelper.r) {
                        VelocityTracker velocityTracker = itemTouchHelper.f5099t;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        itemTouchHelper.f5099t = VelocityTracker.obtain();
                        itemTouchHelper.i = 0.0f;
                        itemTouchHelper.h = 0.0f;
                        itemTouchHelper.LJIIL(1, viewHolder);
                    }
                }

                @Override // X.C08QB
                public final void LIZLLL(C20140813kZ item, View view3) {
                    Long lValueOf;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    ListenAwemeNewPlayer listenAwemeNewPlayer2 = c20174813q3.b;
                    if (listenAwemeNewPlayer2 != null) {
                        listenAwemeNewPlayer2.LJJIFFI(new C20139313kK(item, PlayMethod.CLICK, false));
                    }
                    ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20174813q3.f;
                    if (listenAwemeFragmentVM3 != null) {
                        int iIndexOf = ((ArrayList) listenAwemeFragmentVM3.c.nl1()).indexOf(item);
                        Long lValueOf2 = null;
                        EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVM3, null);
                        eventMapBuilderLJIIIZ.appendParam("index", iIndexOf + 1);
                        if (!Intrinsics.areEqual(item, listenAwemeFragmentVM3.Yk1())) {
                            eventMapBuilderLJIIIZ.appendParam("group_id", item.getAweme().getAid());
                            eventMapBuilderLJIIIZ.appendParam("author_id", item.getAweme().getAuthorUid());
                            eventMapBuilderLJIIIZ.appendParam("is_recommend", item.LIZ());
                            MixStruct mixInfo = item.getAweme().getMixInfo();
                            if (mixInfo != null) {
                                eventMapBuilderLJIIIZ.appendParam("compilation_id", mixInfo.mixId);
                                MixStatisStruct mixStatisStruct = mixInfo.statis;
                                if (mixStatisStruct != null) {
                                    lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
                                } else {
                                    lValueOf = null;
                                }
                                eventMapBuilderLJIIIZ.appendParam("compilation_order", String.valueOf(lValueOf));
                                MixStatisStruct mixStatisStruct2 = mixInfo.statis;
                                if (mixStatisStruct2 != null) {
                                    lValueOf2 = Long.valueOf(mixStatisStruct2.updatedToEpisode);
                                }
                                eventMapBuilderLJIIIZ.appendParam("compilation_all", String.valueOf(lValueOf2));
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_listen_list", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenListChooseEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/datasource/ListenFeedItem;I)V", ProfileManager.VERSION);
                    }
                    duxBasicPanelBuild.dismissAllowingStateLoss();
                }
            }, c20174813q3.f, recyclerView);
            ((ArrayList) LocalAddPlayingListCacheManager.LIZJ).add(c20195413tN);
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            recyclerView.setAdapter(c20195413tN);
            C2203921B7j.LIZ(recyclerView, c20174813q3);
            if (c20174813q3.c == null) {
                c20174813q3.c = new ItemTouchHelper(new AbstractC20195913tS<C1326500kVx>(c20195413tN) { // from class: X.13tT
                    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                    public final boolean isItemViewSwipeEnabled() {
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                    public final boolean isLongPressDragEnabled() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new ItemTouchHelper.Callback(c20195413tN) { // from class: X.13tS
                            public final InterfaceC20195813tR<T> LIZJ;

                            {
                                Intrinsics.checkNotNullParameter(c20195413tN, "mAdapter");
                                this.LIZJ = c20195413tN;
                            }

                            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                                this.LIZJ.LLLLII(viewHolder.getAdapterPosition(), viewHolder);
                            }

                            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                            public final void clearView(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                                this.LIZJ.LLILLIZIL(viewHolder);
                                super.clearView(recyclerView2, viewHolder);
                            }

                            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                            public final boolean onMove(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                                Intrinsics.checkNotNullParameter(target, "target");
                                this.LIZJ.LLLILZLLLI(viewHolder, viewHolder.getAdapterPosition(), target.getAdapterPosition());
                                return true;
                            }
                        };
                        Intrinsics.checkNotNullParameter(c20195413tN, "mAdapter");
                    }

                    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                    public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        return ItemTouchHelper.Callback.makeMovementFlags(3, 4);
                    }

                    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                    public final int interpolateOutOfBoundsScroll(RecyclerView recyclerView2, int i, int i2, int i3, long j) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        return RangesKt___RangesKt.coerceIn(super.interpolateOutOfBoundsScroll(recyclerView2, i, i2, i3, j) * 5, -40, 40);
                    }
                });
            }
            ItemTouchHelper itemTouchHelper = c20174813q3.c;
            if (itemTouchHelper != null) {
                itemTouchHelper.attachToRecyclerView(recyclerView);
            }
            c20174813q3.d = false;
            final AObjectS92S0200000_40 aObjectS92S0200000_40 = new AObjectS92S0200000_40(smartRefreshLayout, c20174813q3, 13);
            final AObjectS92S0200000_40 aObjectS92S0200000_402 = new AObjectS92S0200000_40(smartRefreshLayout, c20174813q3, 12);
            final AObjectS92S0200000_40 aObjectS92S0200000_403 = new AObjectS92S0200000_40(smartRefreshLayout, c20174813q3, 11);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            smartRefreshLayout.LIZ(new C616780O0z(context2));
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            smartRefreshLayout.LJJIII(new C616760O0x(context3), -2);
            AbstractC20195513tO abstractC20195513tO = c20174813q3.f.c;
            if (!abstractC20195513tO.a.LIZ && !abstractC20195513tO.w.LIZIZ()) {
                smartRefreshLayout.setEnableRefresh(false);
            } else {
                smartRefreshLayout.setEnableRefresh(true);
                smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.13q4
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        EntranceParam entranceParam;
                        String str;
                        EntranceParam entranceParam2;
                        String str2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        c20174813q3.e = SystemClock.elapsedRealtime();
                        String str3 = "";
                        if (c20174813q3.f.c.w.LIZIZ()) {
                            AbstractC20195513tO abstractC20195513tO2 = c20174813q3.f.c;
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("enter_from", "listen_video");
                            pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
                            ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20174813q3.f;
                            if (listenAwemeFragmentVM3 != null && (entranceParam2 = listenAwemeFragmentVM3.a) != null && (str2 = entranceParam2.s) != null) {
                                str3 = str2;
                            }
                            pairArr[2] = TuplesKt.to("previous_page", str3);
                            abstractC20195513tO2.sl1(MapsKt__MapsKt.hashMapOf(pairArr));
                            return;
                        }
                        AbstractC20195513tO abstractC20195513tO3 = c20174813q3.f.c;
                        Pair[] pairArr2 = new Pair[3];
                        pairArr2[0] = TuplesKt.to("enter_from", "listen_video");
                        pairArr2[1] = TuplesKt.to("listen_biz_type", "listen_list");
                        ListenAwemeFragmentVM listenAwemeFragmentVM4 = c20174813q3.f;
                        if (listenAwemeFragmentVM4 != null && (entranceParam = listenAwemeFragmentVM4.a) != null && (str = entranceParam.s) != null) {
                            str3 = str;
                        }
                        pairArr2[2] = TuplesKt.to("previous_page", str3);
                        abstractC20195513tO3.qU(MapsKt__MapsKt.hashMapOf(pairArr2));
                    }
                };
                AbstractC20195513tO abstractC20195513tO2 = c20174813q3.f.c;
                if (abstractC20195513tO2.a.LIZ) {
                    BaseDataFlowViewModel.this.c.observe(c20174813q3.b.LIZ, aObjectS92S0200000_40);
                }
                if (c20174813q3.f.c.w.LIZIZ()) {
                    c20174813q3.f.c.w.LIZJ.observe(c20174813q3.b.LIZ, aObjectS92S0200000_402);
                }
            }
            if (c20174813q3.f.c.w.LIZ()) {
                smartRefreshLayout.LIZIZ(true);
                smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.13q5
                    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                    public final void onLoadMore(RefreshLayout it) {
                        String str;
                        EntranceParam entranceParam;
                        Intrinsics.checkNotNullParameter(it, "it");
                        c20174813q3.e = SystemClock.elapsedRealtime();
                        AbstractC20195513tO abstractC20195513tO3 = c20174813q3.f.c;
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("enter_from", "listen_video");
                        pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
                        ListenAwemeFragmentVM listenAwemeFragmentVM3 = c20174813q3.f;
                        if (listenAwemeFragmentVM3 == null || (entranceParam = listenAwemeFragmentVM3.a) == null || (str = entranceParam.s) == null) {
                            str = "";
                        }
                        pairArr[2] = TuplesKt.to("previous_page", str);
                        abstractC20195513tO3.rl1(MapsKt__MapsKt.hashMapOf(pairArr));
                    }
                });
                c20174813q3.f.c.w.LIZIZ.observe(c20174813q3.b.LIZ, aObjectS92S0200000_403);
            } else {
                smartRefreshLayout.LIZIZ(false);
            }
            final AObjectS57S0400000_40 aObjectS57S0400000_40 = new AObjectS57S0400000_40(recyclerView, smartRefreshLayout, c20195413tN, c20174813q3, 1);
            c20174813q3.f.c.ol1().observe(c20174813q3.b.LIZ, aObjectS57S0400000_40);
            final AObjectS57S0400000_40 aObjectS57S0400000_402 = new AObjectS57S0400000_40(recyclerView, smartRefreshLayout, c20195413tN, c20174813q3, 2);
            BaseDataFlowViewModel.this.s.observe(c20174813q3.b.LIZ, aObjectS57S0400000_402);
            ((ArrayList) c0wgs.a).add(new DialogInterface.OnDismissListener() { // from class: X.13tG
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C20195413tN listener = c20195413tN;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    ((ArrayList) LocalAddPlayingListCacheManager.LIZJ).remove(listener);
                    BaseDataFlowViewModel.this.c.removeObserver(aObjectS92S0200000_40);
                    c20174813q3.f.c.w.LIZJ.removeObserver(aObjectS92S0200000_402);
                    c20174813q3.f.c.w.LIZIZ.removeObserver(aObjectS92S0200000_403);
                    c20174813q3.f.c.ol1().removeObserver(aObjectS57S0400000_40);
                    BaseDataFlowViewModel.this.s.removeObserver(aObjectS57S0400000_402);
                }
            });
        }
        return duxBasicPanelBuild;
    }
}
