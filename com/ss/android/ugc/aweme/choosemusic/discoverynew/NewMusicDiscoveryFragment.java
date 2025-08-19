package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C1234190i74;
import X.C1344750kzO;
import X.C1DMK;
import X.C1DNW;
import X.C1DO0;
import X.C1DO3;
import X.C1DOG;
import X.C1DOR;
import X.C1DOU;
import X.C1DPM;
import X.C1DQ2;
import X.C1DQ8;
import X.C1DQO;
import X.C1DQS;
import X.C1DQW;
import X.C20306014Qt;
import X.C2258881DMt;
import X.C2258941DMz;
import X.C2258981DNd;
import X.C2259071DNm;
import X.C2259101DNp;
import X.C2259481DPb;
import X.C287520B8p;
import X.C288120BAx;
import X.C391070FEw;
import X.C432510Gqs;
import X.C532600Knv;
import X.C901060ZGj;
import X.InterfaceC2259321DOl;
import X.InterfaceC2259511DPe;
import X.InterfaceC2259521DPf;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListRequest;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.choosemusic.utils.MusicInnerVBoost;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.PromotedMusicTagStruct;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.player.StaticMusicPlayerV2;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS368S0300000_48;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes44.dex */
public final class NewMusicDiscoveryFragment extends Fragment implements InterfaceC2259321DOl, C1DQ8, SceneInterface {
    public static final /* synthetic */ int r = 0;
    public ChooseMusicRequest e;
    public RecyclerView f;
    public DoubleBallLoadingDialog g;
    public MusicPlayerV2 l;

    /* renamed from: m, reason: collision with root package name */
    public int f8890m;
    public boolean n;
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(NewMusicDiscoveryVM.class), new ALambdaS857S0100000_26(new ALambdaS879S0100000_48((Fragment) this, 52), 36), null);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 50));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(56));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(57));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(55));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 188));
    public final ChooseMusicDataModel.CurMusicFrom p = ChooseMusicDataModel.CurMusicFrom.Recommend;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 51));

    @Override // X.InterfaceC2259361DOp
    public final void DK() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void F2() {
    }

    @Override // X.C1DP6
    public final void Kh() {
    }

    @Override // X.C1DQ8
    public final void LJJIFFI() {
    }

    @Override // X.C1DQ8
    public final void LJJII() {
    }

    @Override // X.C1DQ8
    public final void LJL() {
    }

    @Override // X.InterfaceC2259361DOp
    public final void Oc() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void UC() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void dismissKeyBoard() {
    }

    @Override // X.InterfaceC2259311DOk
    public final void eP() {
    }

    @Override // X.InterfaceC2259311DOk
    public final boolean enableLocalAudio() {
        return false;
    }

    @Override // X.InterfaceC2259321DOl
    public final void f3(boolean z) {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosemusic/discoverynew/NewMusicDiscoveryFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewMusicDiscoveryFragment";
    }

    @Override // X.C1DQ8
    public final void onPrepared() {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.C1DQ8
    public final void onPlayCompleted() throws Resources.NotFoundException {
        BV(this, true, 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.n = false;
    }

    public final ChooseMusicRapidAdapter uV() {
        return (ChooseMusicRapidAdapter) this.q.getValue();
    }

    public final NewMusicDiscoveryVM zV() {
        return (NewMusicDiscoveryVM) this.c.getValue();
    }

    @Override // X.InterfaceC2259211DOa
    public final ChooseMusicGeneralViewHolder.StyleConfig j() {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig = (ChooseMusicGeneralViewHolder.StyleConfig) this.h.getValue();
        ChooseMusicRequest chooseMusicRequest = this.e;
        boolean z = false;
        if (chooseMusicRequest != null && chooseMusicRequest.getCanCut()) {
            z = true;
        }
        styleConfig.setHasCut(z);
        return styleConfig;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        MusicPlayerV2 musicPlayerV2;
        super.onDestroy();
        if (!this.n && (musicPlayerV2 = this.l) != null) {
            musicPlayerV2.LJII();
        }
        this.l = null;
        ((MusicTrimPanelView) this.k.getValue()).hide();
    }

    @Override // X.C1DQ8
    public final void LJ() throws Resources.NotFoundException {
        MusicBuzModel musicBuzModel = zV().c;
        if (musicBuzModel != null) {
            int i = C2258981DNd.LIZ[zV().d.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = uV().LLLLLILLIL(musicBuzModel);
            if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                chooseMusicGeneralViewHolderLLLLLILLIL.O(false, true);
            }
            uV().n = musicBuzModel;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.onPause();
        if (zV().c != null) {
            NewMusicDiscoveryVM newMusicDiscoveryVMZV = zV();
            MusicBuzModel musicBuzModel = newMusicDiscoveryVMZV.c;
            if (musicBuzModel != null && !Intrinsics.areEqual(newMusicDiscoveryVMZV.e, musicBuzModel)) {
                newMusicDiscoveryVMZV.e = newMusicDiscoveryVMZV.c;
            }
        } else {
            zV();
        }
        BV(this, false, 1);
    }

    @Override // X.InterfaceC2259321DOl
    public final void A(TabBean.TabItem index) {
        Intrinsics.checkNotNullParameter(index, "index");
    }

    @Override // X.InterfaceC2259211DOa
    public final int Hy(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return -1;
    }

    @Override // X.InterfaceC2259361DOp
    public final void Tj(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC2259361DOp
    public final void aV(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // X.InterfaceC2259361DOp
    public final void nO(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zV().g = this.e;
        zV().Yk1();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1", f = "NewMusicDiscoveryFragment.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewMusicDiscoveryFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1", f = "NewMusicDiscoveryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ NewMusicDiscoveryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02261(NewMusicDiscoveryFragment newMusicDiscoveryFragment, Continuation<? super C02261> continuation) {
                super(2, continuation);
                this.this$0 = newMusicDiscoveryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02261 c02261 = new C02261(this.this$0, continuation);
                c02261.L$0 = obj;
                return c02261;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1", f = "NewMusicDiscoveryFragment.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public /* synthetic */ Object L$0;
                public int label;
                public final /* synthetic */ NewMusicDiscoveryFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02271(NewMusicDiscoveryFragment newMusicDiscoveryFragment, Continuation<? super C02271> continuation) {
                    super(2, continuation);
                    this.this$0 = newMusicDiscoveryFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C02271 c02271 = new C02271(this.this$0, continuation);
                    c02271.L$0 = obj;
                    return c02271;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Flow<Pair<C391070FEw, NewMusicDiscoveryRepo.LoadStatus>> flow = this.this$0.zV().b;
                        final NewMusicDiscoveryFragment newMusicDiscoveryFragment = this.this$0;
                        FlowCollector<? super Pair<C391070FEw, NewMusicDiscoveryRepo.LoadStatus>> flowCollector = new FlowCollector() { // from class: X.1CyG
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                Pair pair = (Pair) obj2;
                                int i2 = C0UO7.LIZ[((NewMusicDiscoveryRepo.LoadStatus) pair.getSecond()).ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 == 3) {
                                            if (((C391070FEw) pair.getFirst()).LIZ.isEmpty()) {
                                                Object value = newMusicDiscoveryFragment.o.getValue();
                                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                ((DmtStatusView) value).showError();
                                            } else {
                                                ChooseMusicRapidAdapter chooseMusicRapidAdapterUV = newMusicDiscoveryFragment.uV();
                                                RecyclerView recyclerView = chooseMusicRapidAdapterUV.e;
                                                if (recyclerView != null) {
                                                    C2251901CyH c2251901CyH = chooseMusicRapidAdapterUV.f;
                                                    if (c2251901CyH != null) {
                                                        DmtStatusView dmtStatusView = (DmtStatusView) c2251901CyH.itemView;
                                                        if (!TextUtils.equals(c2251901CyH.b.getText(), c2251901CyH.b.getResources().getString(R.string.__res_0x7f117258))) {
                                                            c2251901CyH.b.setText(R.string.__res_0x7f117258);
                                                        }
                                                        dmtStatusView.showError();
                                                        if (c2251901CyH.a == null) {
                                                            c2251901CyH.a = new C1344910kze(recyclerView, c2251901CyH.c.g);
                                                        }
                                                        c2251901CyH.a.c = true;
                                                    }
                                                    chooseMusicRapidAdapterUV.b = 2;
                                                    IMusicExternalServiceKt.LIZ().LIZJ().LIZ(recyclerView.getContext(), recyclerView.getContext().getString(R.string.__res_0x7f11540f));
                                                }
                                            }
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        try {
                                            newMusicDiscoveryFragment.uV().LLLLLIL(((C391070FEw) pair.getFirst()).LIZ);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1", "emit", "java/lang/Exception", ProfileManager.VERSION);
                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1(newMusicDiscoveryFragment, pair, null), 2, null);
                                        }
                                        Object value2 = newMusicDiscoveryFragment.o.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                        ((DmtStatusView) value2).reset(true);
                                        if (((C391070FEw) pair.getFirst()).LIZIZ) {
                                            newMusicDiscoveryFragment.uV().resetLoadMoreState();
                                        } else {
                                            newMusicDiscoveryFragment.uV().LLLLL();
                                        }
                                    }
                                } else if (((C391070FEw) pair.getFirst()).LIZ.isEmpty()) {
                                    Object value3 = newMusicDiscoveryFragment.o.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                    ((DmtStatusView) value3).showLoading();
                                } else {
                                    newMusicDiscoveryFragment.uV().showLoadMoreLoading();
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (flow.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new C02271(this.this$0, null), 3, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = NewMusicDiscoveryFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.STARTED;
                C02261 c02261 = new C02261(NewMusicDiscoveryFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.LIZIZ(viewLifecycleOwner, state, c02261, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final String vV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258981DNd.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "app_04";
                }
                return "app_03";
            }
            return "app_02";
        }
        return "app_01";
    }

    public final String wV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258981DNd.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "local";
                }
                return "search_song";
            }
            return "favorite_song";
        }
        return "recommend";
    }

    public final String xV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258981DNd.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "local";
                }
                return "search";
            }
            return "favourite";
        }
        return "list";
    }

    public final boolean AV(MusicBuzModel musicBuzModel) {
        MusicBuzModel selectMusic;
        MusicBuzModel selectMusic2;
        Music music;
        ChooseMusicRequest chooseMusicRequest = this.e;
        String mid = null;
        if (chooseMusicRequest != null) {
            selectMusic = chooseMusicRequest.getSelectMusic();
        } else {
            selectMusic = null;
        }
        if (!Intrinsics.areEqual(selectMusic, musicBuzModel)) {
            ChooseMusicRequest chooseMusicRequest2 = this.e;
            if (chooseMusicRequest2 != null && chooseMusicRequest2.getSelectMusic() != null) {
                ChooseMusicRequest chooseMusicRequest3 = this.e;
                if (chooseMusicRequest3 != null && (selectMusic2 = chooseMusicRequest3.getSelectMusic()) != null && (music = selectMusic2.getMusic()) != null) {
                    mid = music.getMid();
                }
                if (Intrinsics.areEqual(mid, musicBuzModel.getMusic().getMid())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2259211DOa
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicRequest chooseMusicRequest = this.e;
        if (chooseMusicRequest != null) {
            if (chooseMusicRequest.isImageEditMode()) {
                return chooseMusicRequest.isImagesEnableCut();
            }
            if (chooseMusicRequest.getCanCut() && !Intrinsics.areEqual(chooseMusicRequest.getNotCutMusicId(), buzModel.getMusic().getMid())) {
                if (buzModel.getPresenterDuration() < chooseMusicRequest.getCutLimit() && buzModel.getDuration() < chooseMusicRequest.getCutLimit()) {
                    return chooseMusicRequest.getSupportManuallySetMusicLoop();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        ChooseMusicRequest chooseMusicRequest;
        MusicPlayerV2 musicPlayerV2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable(ChooseMusicRequest.class.getName());
        }
        if ((serializable instanceof ChooseMusicRequest) && (chooseMusicRequest = (ChooseMusicRequest) serializable) != null) {
            this.e = chooseMusicRequest;
            if (chooseMusicRequest.getHitVolumeFadeOut()) {
                musicPlayerV2 = StaticMusicPlayerV2.LJ;
            } else {
                musicPlayerV2 = new MusicPlayerV2(context, "music_discover");
            }
            this.l = musicPlayerV2;
            if (musicPlayerV2 != null) {
                musicPlayerV2.LJIIIIZZ(this);
                return;
            }
            return;
        }
        EnsureManager.ensureNotReachHere();
        requireActivity().finish();
    }

    @Override // X.InterfaceC2259361DOp
    public final void Ag(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJ(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259211DOa
    public final void C(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIILIIL(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259361DOp
    public final void Dy(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJ(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259211DOa
    public final void H0(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIJ(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.C1DQ8
    public final void LJJIJLIJ(float f, int i) {
        this.f8890m = i;
    }

    @Override // X.InterfaceC2259211DOa
    public final void LLLLIILLL(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIJJI(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259211DOa
    public final void V(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIL(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259311DOk
    public final void YK(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIIZILJ(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void ZT(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIJI(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void jn(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILL(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259361DOp
    public final void mA(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJI(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259361DOp
    public final void ml(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIL(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259311DOk
    public final void mx(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILJJIL(c532600Knv, c1dor);
    }

    @Override // X.C1DP6
    public final void pj(C2259071DNm c2259071DNm, String str) {
        C2258881DMt.LJIIIZ(c2259071DNm, str);
    }

    @Override // X.InterfaceC2259361DOp
    public final void uv(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJLI(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259311DOk
    public final void wE(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIJ(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void x7(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILLIIL(c532600Knv, c1dor);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner).launchWhenCreated(new AnonymousClass1(null));
    }

    @Override // X.InterfaceC2259251DOe
    public final void pP(C1DOG cardBean, C1DOU cardViewHolder) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        if (c2259071DNm != null && (strLIZJ = c2259071DNm.LIZJ()) != null && strLIZJ.length() != 0) {
            String strLIZJ2 = c2259071DNm.LIZJ();
            String str = "";
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            String strLIZLLL = c2259071DNm.LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            C2258941DMz.LIZIZ(this, new MusicListRequest(strLIZJ2, str, c2259071DNm.LJ(), "change_music_page", this.e));
        }
    }

    @Override // X.C1DQ8
    public final void onFailed(int i, String failedMsg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("failed_code", Integer.valueOf(i));
        c20306014Qt.LIZ.put("failed_msg", failedMsg);
        TerminalMonitor.monitorStatusRate("music_choose_load_music_failed_monitor", 1, c20306014Qt.LIZ());
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttplayer_load_music_fail_choose_music failedCode ");
        sb.append(i);
        sb.append(" failedMsg ");
        sb.append(failedMsg);
        ToolsLogUtil.e(c432510Gqs, StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (i == 524289) {
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
            String string = applicationContext.getResources().getString(R.string.__res_0x7f1160d3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC2259521DPfLIZJ.LIZ(applicationContext, string);
        } else {
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ2 = IMusicExternalServiceKt.LIZ().LIZJ();
            String string2 = applicationContext.getResources().getString(R.string.__res_0x7f1160d3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            interfaceC2259521DPfLIZJ2.LIZ(applicationContext, string2);
        }
        BV(this, false, 3);
    }

    @Override // X.InterfaceC2259211DOa
    public final void n0(MusicBuzModel buzModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259211DOa
    public final void sU(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, Integer num) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259211DOa
    public final void yx(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1344750kzO c1344750kzO) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259321DOl
    public final void O5(C1DO0 bannerBean, Banner banner, int i) {
        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
        Intrinsics.checkNotNullParameter(banner, "banner");
        ChooseMusicRequest chooseMusicRequest = this.e;
        if (chooseMusicRequest != null) {
            Context context = getContext();
            ChooseMusicDataModel.CurMusicFrom curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Unknown;
            C1DPM.LIZ(context, banner, i, chooseMusicRequest, "shoot_more_music_page");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C2258941DMz.LIZ(i, i2, intent, new ALambdaS984S0100000_48(this, 9));
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2259321DOl
    public final void vt(C1DO0 bannerBean, Banner banner, int i) {
        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
        Intrinsics.checkNotNullParameter(banner, "banner");
        String bid = banner.getBid();
        Integer numValueOf = Integer.valueOf(i);
        ChooseMusicDataModel.CurMusicFrom curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Unknown;
        C1234190i74.LIZ.LJFF().LJJIJLIJ(numValueOf, "shoot_more_music_page", bid);
    }

    @Override // X.InterfaceC2259251DOe
    public final void E9(MusicBuzModel buzModel, C1DOG cardBean, C1DOU cardViewHolder) {
        String strWV;
        String activityId;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicDataModel.CurMusicFrom curMusicFrom = this.p;
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        String metaSongIdStr = null;
        if (c2259071DNm != null) {
            strWV = c2259071DNm.LIZLLL();
        } else {
            strWV = null;
        }
        if (C2259101DNp.LIZJ(buzModel.getMusic())) {
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            PromotedMusicTagStruct promotedMusicTagStruct = buzModel.getMusic().promotedMusicTag;
            if (promotedMusicTagStruct != null) {
                activityId = promotedMusicTagStruct.getActivityId();
            } else {
                activityId = null;
            }
            if (strWV == null) {
                strWV = wV(curMusicFrom);
            }
            String mid = buzModel.getMusic().getMid();
            PromotedMusicTagStruct promotedMusicTagStruct2 = buzModel.getMusic().promotedMusicTag;
            if (promotedMusicTagStruct2 != null) {
                metaSongIdStr = promotedMusicTagStruct2.getMetaSongIdStr();
            }
            c1dnwLJFF.LJJJI("shoot_more_music_page", activityId, strWV, mid, metaSongIdStr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1277, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04ft
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1199404ft.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1199404ft viewOnClickListenerC1199404ft, View view) {
                String simpleName;
                viewOnClickListenerC1199404ft.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1199404ft.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$initView$1", "com_ss_android_ugc_aweme_choosemusic_discoverynew_NewMusicDiscoveryFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3rv_res_0x7f0ac12d);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2025);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewStub.inflate(), R.id.back_btn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1543));
        C901060ZGj.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wm0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(uV());
        }
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$initView$3
                public final int a = UnitUtils.dp2px(12.0d);
                public final int b = UnitUtils.dp2px(4.0d);
                public final int c = UnitUtils.dp2px(8.0d);
                public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(204));

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int itemViewType = this.e.uV().getItemViewType(parent.getChildAdapterPosition(view));
                    if (itemViewType != 256) {
                        if (itemViewType == 512) {
                            outRect.top = ((Number) this.d.getValue()).intValue();
                            outRect.bottom = ((Number) this.d.getValue()).intValue();
                            return;
                        }
                        return;
                    }
                    outRect.top = this.a;
                    outRect.bottom = this.b;
                    int i = this.c;
                    outRect.left = i;
                    outRect.right = i;
                }
            });
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void BV(NewMusicDiscoveryFragment newMusicDiscoveryFragment, boolean z, int i) throws Resources.NotFoundException {
        Integer numValueOf;
        String strValueOf;
        String enterFrom;
        String creationId;
        Integer numValueOf2;
        int iDuration;
        MusicPlayerV2 musicPlayerV2;
        if ((i & 1) != 0) {
            z = false;
        }
        if (!newMusicDiscoveryFragment.n && (musicPlayerV2 = newMusicDiscoveryFragment.l) != null) {
            musicPlayerV2.LJ();
        }
        NewMusicDiscoveryVM newMusicDiscoveryVMZV = newMusicDiscoveryFragment.zV();
        MusicBuzModel musicBuzModel = newMusicDiscoveryVMZV.c;
        if (musicBuzModel != null) {
            ChooseMusicDataModel.CurMusicFrom curMusicFrom = newMusicDiscoveryVMZV.d;
            if (curMusicFrom != ChooseMusicDataModel.CurMusicFrom.Unknown && curMusicFrom != ChooseMusicDataModel.CurMusicFrom.Search) {
                String strVV = newMusicDiscoveryFragment.vV(curMusicFrom);
                String strWV = newMusicDiscoveryFragment.wV(newMusicDiscoveryVMZV.d);
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                if (z) {
                    MusicPlayerV2 musicPlayerV22 = newMusicDiscoveryFragment.l;
                    if (musicPlayerV22 != null) {
                        C1DQ2 c1dq2 = musicPlayerV22.LIZJ;
                        if (c1dq2 != null) {
                            iDuration = c1dq2.duration();
                        } else {
                            iDuration = 0;
                        }
                        numValueOf2 = Integer.valueOf(iDuration);
                    } else {
                        numValueOf2 = null;
                    }
                    strValueOf = String.valueOf(numValueOf2);
                } else {
                    MusicPlayerV2 musicPlayerV23 = newMusicDiscoveryFragment.l;
                    if (musicPlayerV23 != null) {
                        numValueOf = Integer.valueOf(musicPlayerV23.LIZ());
                    } else {
                        numValueOf = null;
                    }
                    strValueOf = String.valueOf(numValueOf);
                }
                ChooseMusicRequest chooseMusicRequest = newMusicDiscoveryFragment.e;
                if (chooseMusicRequest != null) {
                    enterFrom = chooseMusicRequest.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                String mid = musicBuzModel.getMusic().getMid();
                ChooseMusicRequest chooseMusicRequest2 = newMusicDiscoveryFragment.e;
                if (chooseMusicRequest2 != null) {
                    creationId = chooseMusicRequest2.getCreationId();
                } else {
                    creationId = null;
                }
                c1dnwLJFF.LJJIIZI(strValueOf, "shoot_more_music_page", enterFrom, mid, creationId, strVV, strWV);
            }
            int i2 = C2258981DNd.LIZ[newMusicDiscoveryVMZV.d.ordinal()];
            if (i2 == 1 || i2 == 2) {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = newMusicDiscoveryFragment.uV().LLLLLILLIL(musicBuzModel);
                if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                    chooseMusicGeneralViewHolderLLLLLILLIL.O(false, false);
                }
                newMusicDiscoveryFragment.uV().n = null;
            }
        }
        NewMusicDiscoveryVM newMusicDiscoveryVMZV2 = newMusicDiscoveryFragment.zV();
        ChooseMusicDataModel.CurMusicFrom from = ChooseMusicDataModel.CurMusicFrom.Unknown;
        newMusicDiscoveryVMZV2.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        newMusicDiscoveryVMZV2.c = null;
        newMusicDiscoveryVMZV2.d = from;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2259251DOe
    public final void Pb(final MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) throws Resources.NotFoundException {
        boolean zIsAutoLoop;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicDataModel.CurMusicFrom curMusicFrom = this.p;
        final C1DO3 c1do3 = null;
        Object[] objArr = 0;
        int selectMusicStart = 0;
        BV(this, false, 3);
        ChooseMusicRequest chooseMusicRequest = this.e;
        if (chooseMusicRequest != null) {
            boolean zAreEqual = Intrinsics.areEqual(chooseMusicRequest.getContentType(), "multi_photo");
            String mid = buzModel.getMusic().getMid();
            if (mid == null) {
                mid = "";
            }
            C1234190i74.LIZ.LJFF().LJJIJIL(mid, chooseMusicRequest.getCreationId(), chooseMusicRequest.getShootWay(), chooseMusicRequest.getContentType(), chooseMusicRequest.getContentSource(), "shoot_more_music_page", chooseMusicRequest.getEnterFrom(), vV(curMusicFrom), wV(curMusicFrom), zAreEqual);
        }
        final String strXV = xV(curMusicFrom);
        final ChooseMusicRequest chooseMusicRequest2 = this.e;
        if (chooseMusicRequest2 != null) {
            MusicTrimPanelView musicTrimPanelView = (MusicTrimPanelView) this.k.getValue();
            buzModel.setMusicWaveBean(null);
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            int cutLimit = chooseMusicRequest2.getCutLimit();
            if (AV(buzModel)) {
                selectMusicStart = chooseMusicRequest2.getSelectMusicStart();
            }
            if (AV(buzModel)) {
                zIsAutoLoop = chooseMusicRequest2.isLoopSwitchOn();
            } else {
                zIsAutoLoop = chooseMusicRequest2.isAutoLoop();
            }
            CutMusicParams cutMusicParams = new CutMusicParams(selectMusicStart, zIsAutoLoop, chooseMusicRequest2.getSupportManuallySetMusicLoop(), chooseMusicRequest2.getSupportApplyWholeMusicSwitchOn(), chooseMusicRequest2.isImageEditMode(), chooseMusicRequest2.getImageDurationCutDuration(), chooseMusicRequest2.isApplyWholeMusic());
            ALambdaS368S0300000_48 aLambdaS368S0300000_48 = new ALambdaS368S0300000_48((C1DO3) null, buzModel, chooseMusicRequest2, 0);
            final Object[] objArr2 = objArr == true ? 1 : 0;
            musicTrimPanelView.LJIIIZ(buzModel, viewRequireView, fragmentActivityRequireActivity, cutLimit, cutMusicParams, aLambdaS368S0300000_48, new Function7<Integer, Integer, Boolean, Boolean, Boolean, Long, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$handleCut$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(7);
                }

                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, Long l, Boolean bool4) {
                    C1DQS c1dqsLJIIJ;
                    Object obj;
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    boolean zBooleanValue3 = bool3.booleanValue();
                    long jLongValue = l.longValue();
                    boolean zBooleanValue4 = bool4.booleanValue();
                    C1DO3 c1do32 = c1do3;
                    if (c1do32 != null) {
                        c1do32.LIZ(iIntValue, zBooleanValue);
                    }
                    ChooseMusicDataModel.kl1((ChooseMusicDataModel) this.d.getValue(), buzModel, iIntValue, iIntValue2, zBooleanValue, true, strXV, objArr2, zBooleanValue2, 0, 256);
                    IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
                    if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
                        HashMap map = new HashMap();
                        MusicBuzModel musicBuzModel = buzModel;
                        ChooseMusicRequest chooseMusicRequest3 = chooseMusicRequest2;
                        map.put("enter_from", "video_shoot_page");
                        map.put("music_id", String.valueOf(musicBuzModel.getMusic().getMid()));
                        map.put("creation_id", String.valueOf(chooseMusicRequest3.getCreationId()));
                        map.put("music_edit_duration", String.valueOf(jLongValue));
                        String str = ProfileManager.VERSION;
                        if (!zBooleanValue3) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        map.put("is_edit", obj);
                        map.put("shoot_way", String.valueOf(chooseMusicRequest3.getShootWay()));
                        map.put("content_type", String.valueOf(chooseMusicRequest3.getContentType()));
                        map.put("content_source", String.valueOf(chooseMusicRequest3.getContentSource()));
                        if (!zBooleanValue4) {
                            str = "0";
                        }
                        map.put("is_click_blank_space", str);
                        c1dqsLJIIJ.onEventV3("save_music_clip", map);
                    }
                    return Unit.INSTANCE;
                }
            }, null);
        }
    }

    @Override // X.InterfaceC2259251DOe
    public final void Rr(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        String strLIZLLL;
        String activityId;
        String strWV;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        ChooseMusicDataModel.CurMusicFrom curMusicFrom = this.p;
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        String metaSongIdStr = null;
        if (c2259071DNm != null) {
            strLIZLLL = c2259071DNm.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        ChooseMusicRequest chooseMusicRequest = this.e;
        if (chooseMusicRequest != null) {
            if (!Intrinsics.areEqual("shoot_more_music_page", "search_music")) {
                String strVV = vV(curMusicFrom);
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                String enterFrom = chooseMusicRequest.getEnterFrom();
                String mid = buzModel.getMusic().getMid();
                String creationId = chooseMusicRequest.getCreationId();
                if (strLIZLLL == null) {
                    strWV = wV(curMusicFrom);
                } else {
                    strWV = strLIZLLL;
                }
                c1dnwLJFF.LJJIIJ("shoot_more_music_page", enterFrom, mid, creationId, strVV, strWV, chooseMusicRequest.getZipUri());
            }
            if (C2259101DNp.LIZJ(buzModel.getMusic())) {
                C1DNW c1dnwLJFF2 = C1234190i74.LIZ.LJFF();
                PromotedMusicTagStruct promotedMusicTagStruct = buzModel.getMusic().promotedMusicTag;
                if (promotedMusicTagStruct != null) {
                    activityId = promotedMusicTagStruct.getActivityId();
                } else {
                    activityId = null;
                }
                String mid2 = buzModel.getMusic().getMid();
                PromotedMusicTagStruct promotedMusicTagStruct2 = buzModel.getMusic().promotedMusicTag;
                if (promotedMusicTagStruct2 != null) {
                    metaSongIdStr = promotedMusicTagStruct2.getMetaSongIdStr();
                }
                c1dnwLJFF2.LJIJ("shoot_more_music_page", activityId, strLIZLLL, mid2, metaSongIdStr);
            }
        }
    }

    @Override // X.InterfaceC2259251DOe
    public final void Y5(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        String strLIZLLL;
        boolean z;
        String enterFrom;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        final ChooseMusicDataModel.CurMusicFrom curMusicFrom = this.p;
        C2259071DNm c2259071DNm = cardBean.LIZJ;
        String creationId = null;
        if (c2259071DNm != null) {
            strLIZLLL = c2259071DNm.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        if (C2259481DPb.LIZ((Activity) context)) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            if (C2259481DPb.LIZIZ(buzModel, (Activity) context2)) {
                if (buzModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ChooseMusicRequest chooseMusicRequest = this.e;
                    if (!Intrinsics.areEqual("shoot_more_music_page", "search_music")) {
                        String strVV = vV(curMusicFrom);
                        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                        if (chooseMusicRequest != null) {
                            enterFrom = chooseMusicRequest.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        String mid = buzModel.getMusic().getMid();
                        if (chooseMusicRequest != null) {
                            creationId = chooseMusicRequest.getCreationId();
                        }
                        c1dnwLJFF.LJIJJ("shoot_more_music_page", enterFrom, mid, creationId, strVV, strLIZLLL);
                    }
                    viewHolder.q2(true, true);
                    C2259481DPb.LIZJ(buzModel, 1, new InterfaceC2259511DPe() { // from class: X.1DNY
                        @Override // X.InterfaceC2259511DPe
                        public final void LIZIZ(MusicBuzModel buzModel2) throws Resources.NotFoundException {
                            Intrinsics.checkNotNullParameter(buzModel2, "buzModel");
                            Context context3 = this.LIZ.getContext();
                            if (context3 != null) {
                                C2259481DPb.LJ(context3, true);
                            }
                            MusicListRepository.d.getValue().c = true;
                        }

                        @Override // X.InterfaceC2259511DPe
                        public final void LIZ(MusicBuzModel buzModel2, Throwable throwable) {
                            ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL;
                            Intrinsics.checkNotNullParameter(buzModel2, "buzModel");
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            Context context3 = this.LIZ.getContext();
                            boolean z2 = true;
                            if (context3 != null) {
                                C2259481DPb.LIZLLL(context3, true, throwable);
                            }
                            int i = C2259011DNg.LIZ[curMusicFrom.ordinal()];
                            if ((i != 1 && i != 2) || (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.uV().LLLLLILLIL(buzModel2)) == null) {
                                return;
                            }
                            if (buzModel2.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                                z2 = false;
                            }
                            chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
                        }
                    });
                    return;
                }
                ChooseMusicRequest chooseMusicRequest2 = this.e;
                if (chooseMusicRequest2 != null && !Intrinsics.areEqual("shoot_more_music_page", "search_music")) {
                    C1234190i74.LIZ.LJFF().LJJI("shoot_more_music_page", chooseMusicRequest2.getEnterFrom(), buzModel.getMusic().getMid(), chooseMusicRequest2.getCreationId(), vV(curMusicFrom), wV(curMusicFrom));
                }
                viewHolder.q2(false, true);
                C2259481DPb.LIZJ(buzModel, 0, new InterfaceC2259511DPe() { // from class: X.1DNa
                    @Override // X.InterfaceC2259511DPe
                    public final void LIZIZ(MusicBuzModel buzModel2) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(buzModel2, "buzModel");
                        Context context3 = this.LIZ.getContext();
                        if (context3 != null) {
                            C2259481DPb.LJ(context3, false);
                        }
                    }

                    @Override // X.InterfaceC2259511DPe
                    public final void LIZ(MusicBuzModel buzModel2, Throwable throwable) {
                        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL;
                        Intrinsics.checkNotNullParameter(buzModel2, "buzModel");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        Context context3 = this.LIZ.getContext();
                        if (context3 != null) {
                            C2259481DPb.LIZLLL(context3, false, throwable);
                        }
                        int i = C2259021DNh.LIZ[curMusicFrom.ordinal()];
                        boolean z2 = true;
                        if ((i != 1 && i != 2) || (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.uV().LLLLLILLIL(buzModel2)) == null) {
                            return;
                        }
                        if (buzModel2.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                            z2 = false;
                        }
                        chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    @Override // X.InterfaceC2259251DOe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ab(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r10, com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder r11, X.C1DOG r12, X.C1DOU r13) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "buzModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "cardBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "cardViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r2 = r9.p
            X.1DNm r0 = r12.LIZJ
            r6 = 0
            if (r0 == 0) goto Lf1
            java.lang.String r8 = r0.LIZLLL()
        L1f:
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r9.zV()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r0.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            r3 = 0
            r5 = 1
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r9.zV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r0 = r0.d
            if (r0 != r2) goto L4d
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r2 = r9.zV()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r1 = r2.c
            if (r1 == 0) goto L49
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r2.e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r2.c
            r2.e = r0
        L49:
            BV(r9, r3, r5)
        L4c:
            return
        L4d:
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r9.zV()
            r0.e = r6
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r9.zV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r1 = com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom.Unknown
            r0.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 3
            BV(r9, r3, r0)
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r9.zV()
            r0.getClass()
            java.lang.String r4 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            r0.c = r10
            r0.d = r2
            r11.O(r5, r3)
            java.lang.Integer r0 = r10.getCurPlayTime()
            if (r0 == 0) goto L93
            int r0 = r0.intValue()
            if (r0 != 0) goto Ldb
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r1 = r9.l
            if (r1 == 0) goto L93
            int r0 = r10.getPresenterDuration()
            r1.LJI(r10, r3, r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L91:
            if (r0 != 0) goto L9e
        L93:
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r1 = r9.l
            if (r1 == 0) goto L9e
            int r0 = r10.getPresenterDuration()
            r1.LJI(r10, r3, r0, r3)
        L9e:
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r0 = r9.l
            if (r0 == 0) goto Lab
            X.1DQ2 r1 = r0.LIZJ
            if (r1 == 0) goto Lab
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setVolume(r0, r0)
        Lab:
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest r1 = r9.e
            java.lang.String r3 = "shoot_more_music_page"
            java.lang.String r0 = "search_music"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L4c
            java.lang.String r7 = r9.vV(r2)
            com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService r0 = X.C1234190i74.LIZ
            X.1DNW r2 = r0.LJFF()
            if (r1 == 0) goto Ld9
            java.lang.String r4 = r1.getEnterFrom()
        Lc7:
            com.ss.android.ugc.aweme.music.model.Music r0 = r10.getMusic()
            java.lang.String r5 = r0.getMid()
            if (r1 == 0) goto Ld5
            java.lang.String r6 = r1.getCreationId()
        Ld5:
            r2.LJJJJIZL(r3, r4, r5, r6, r7, r8)
            return
        Ld9:
            r4 = r6
            goto Lc7
        Ldb:
            r10.getPresenterDuration()
            com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r1 = r9.zV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r0 = com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom.Search
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            r1.c = r10
            r1.d = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L91
        Lf1:
            r8 = r6
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment.ab(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder, X.1DOG, X.1DOU):void");
    }

    @Override // X.InterfaceC2259251DOe
    public final void ua(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
        ChooseMusicRequest chooseMusicRequest;
        String docId;
        String listItemId;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
        MusicInnerVBoost.LIZ();
        final ChooseMusicDataModel.CurMusicFrom curMusicFrom = this.p;
        final Map map = null;
        ChooseMusicRequest chooseMusicRequest2 = this.e;
        if (chooseMusicRequest2 != null && chooseMusicRequest2.getHitVolumeFadeOut()) {
            MusicPlayerV2 musicPlayerV2 = this.l;
            if (musicPlayerV2 != null) {
                musicPlayerV2.LJIIIZ();
            }
            this.n = true;
        } else {
            MusicPlayerV2 musicPlayerV22 = this.l;
            if (musicPlayerV22 != null) {
                musicPlayerV22.LJ();
            }
        }
        zV().f = buzModel;
        if (!buzModel.getFromLynx() && (chooseMusicRequest = this.e) != null) {
            String strVV = vV(curMusicFrom);
            String strWV = wV(curMusicFrom);
            String addType = buzModel.getAddType();
            String str = UGCMonitor.TYPE_VIDEO;
            if (Intrinsics.areEqual(addType, UGCMonitor.TYPE_VIDEO)) {
                docId = buzModel.getDocId();
                listItemId = buzModel.getListItemId();
            } else {
                docId = null;
                listItemId = null;
                str = null;
            }
            C1234190i74.LIZ.LJFF().LJIILL("shoot_more_music_page", chooseMusicRequest.getEnterFrom(), buzModel.getMusic().getMid(), chooseMusicRequest.getCreationId(), strVV, strWV, null, null, null, buzModel.getAddType(), docId, listItemId, str);
        }
        if (getContext() != null) {
            C1DQO c1dqo = (C1DQO) this.j.getValue();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            c1dqo.LIZIZ(buzModel, contextRequireContext, true, new C1DQW() { // from class: X.1DNT
                public final /* synthetic */ String LIZLLL = null;

                @Override // X.C1DQW
                public final void onShowLoading() {
                    final NewMusicDiscoveryFragment newMusicDiscoveryFragment = this.LIZ;
                    Context context = newMusicDiscoveryFragment.getContext();
                    if (context != null) {
                        C1343890ky0 c1343890ky0 = DoubleBallLoadingDialog.Companion;
                        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                        InterfaceC1655306Tk interfaceC1655306Tk = new InterfaceC1655306Tk() { // from class: X.1DNl
                            @Override // X.InterfaceC1655306Tk
                            public final void LIZ() {
                                MusicBuzModel musicBuzModel = newMusicDiscoveryFragment.zV().f;
                                if (musicBuzModel != null) {
                                    ((C1DQO) newMusicDiscoveryFragment.j.getValue()).LIZ(musicBuzModel);
                                }
                            }
                        };
                        c1343890ky0.getClass();
                        newMusicDiscoveryFragment.g = C1343890ky0.LIZIZ(context, cancelType, interfaceC1655306Tk);
                    }
                }

                @Override // X.C1DQW
                public final void onProgress(int i) {
                    DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.g;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.setProgress(i);
                    }
                }

                @Override // X.C1DQW
                public final void LIZ(MusicBuzModel buzModel2, String failedMsg) {
                    Intrinsics.checkNotNullParameter(buzModel2, "buzModel");
                    Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                    this.LIZ.zV().f = null;
                    NewMusicDiscoveryFragment newMusicDiscoveryFragment = this.LIZ;
                    DoubleBallLoadingDialog doubleBallLoadingDialog = newMusicDiscoveryFragment.g;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.dismiss();
                    }
                    newMusicDiscoveryFragment.g = null;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
                @Override // X.C1DQW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.String r14, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r15) {
                    /*
                        r13 = this;
                        java.lang.String r0 = "buzModel"
                        r3 = r15
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        java.lang.String r0 = "musicFile"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r0 = r13.LIZ
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryVM r0 = r0.zV()
                        r2 = 0
                        r0.f = r2
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r1 = r13.LIZ
                        com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog r0 = r1.g
                        if (r0 == 0) goto L1d
                        r0.dismiss()
                    L1d:
                        r1.g = r2
                        java.util.Map<java.lang.String, java.lang.Object> r1 = r3
                        if (r1 == 0) goto L31
                        java.lang.String r0 = "music_selected_from"
                        java.lang.Object r8 = r1.get(r0)
                        boolean r0 = r8 instanceof java.lang.String
                        if (r0 == 0) goto L31
                        java.lang.String r8 = (java.lang.String) r8
                        if (r8 != 0) goto L39
                    L31:
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r1 = r13.LIZ
                        com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r0 = r4
                        java.lang.String r8 = r1.xV(r0)
                    L39:
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r0 = r13.LIZ
                        kotlin.Lazy r0 = r0.d
                        java.lang.Object r2 = r0.getValue()
                        com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r2 = (com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel) r2
                        r4 = 0
                        int r5 = r3.getPresenterDuration()
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r0 = r13.LIZ
                        com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest r0 = r0.e
                        if (r0 == 0) goto L64
                        boolean r1 = r0.isAutoLoop()
                        r0 = 1
                        if (r1 != r0) goto L64
                        r6 = 1
                    L56:
                        r7 = 1
                        java.lang.String r9 = r13.LIZLLL
                        com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment r0 = r13.LIZ
                        int r11 = r0.f8890m
                        r12 = 128(0x80, float:1.794E-43)
                        r10 = r4
                        com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.kl1(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                        return
                    L64:
                        r6 = 0
                        goto L56
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1DNT.onSuccess(java.lang.String, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):void");
                }
            });
        }
    }
}
