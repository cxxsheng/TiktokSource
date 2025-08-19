package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import X.C0XH2;
import X.C1694890u68;
import X.C2376509Cu;
import X.InterfaceC849330XDk;
import Y.AObjectS144S0100000_4;
import Y.AObjectS158S0100000_20;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.MixFragmentRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import com.ss.android.ugc.aweme.ml.video.ab.LandscapeMixSegmentExperiment;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes14.dex */
public final class LandscapeMixPanelFragment extends LandscapeBaseListDataFragment {
    public Function1<? super MixStruct, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11110m;
    public InterfaceC849330XDk n;

    @Override // X.InterfaceC2376409Ct
    public final String T3() {
        return "mix_panel";
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/split/fragment/LandscapeMixPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeMixPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final boolean pH() {
        return this.f11110m;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment
    public final QUIModule vV() {
        return new MixFragmentRootModule();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final QListDataSource getDataSource() {
        InterfaceC849330XDk interfaceC849330XDk = this.n;
        if (interfaceC849330XDk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixDataSource");
            return null;
        }
        return interfaceC849330XDk;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final C0XH2<Integer> o() {
        return uV().getEzPagingState();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final void OR() {
        this.f11110m = false;
        uV().l.setValue(uV().k.getValue());
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final void tryLoadMore() {
        if (LandscapeMixSegmentExperiment.LIZ() && uV().hasNext()) {
            EzListViewModel.loadMore$default(uV(), false, 0, 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final void x0() {
        if (LandscapeMixSegmentExperiment.LIZ() && uV().hasPre()) {
            EzListViewModel.loadLatest$default(uV(), false, 0, 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment
    public final void initVM() {
        uV().observeLoadSuccess(new AnonymousClass1(null));
        super.initVM();
        uV().f.observe(this, new AObjectS144S0100000_4(this, 169));
        ((LandscapeActivityVM) this.h.getValue()).V0.observe(this, new AObjectS158S0100000_20(this, 54), true);
        uV().k.observe(this, new AObjectS158S0100000_20(this, 55));
        uV().enableCleanState(LandscapeMixSegmentExperiment.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment
    public final EzPagingSource<Integer, QModel> wV() {
        Aweme aweme;
        long j;
        MixStatisStruct mixStatisStruct;
        LandscapeFeedItem landscapeFeedItem = this.f;
        MixLandscapeDataSource mixLandscapeDataSource = null;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null) {
            return null;
        }
        IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
        String mixId = aweme.getMixId();
        Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
        MixStruct mixInfo = aweme.getMixInfo();
        MixStruct mixInfo2 = aweme.getMixInfo();
        if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
            j = mixStatisStruct.currentEpisode;
        } else {
            j = 1;
        }
        MixLandscapeDataSource mixLandscapeDataSourceLIZ = iMixDataServiceLIZJ.LIZ(mixId, mixInfo, j, CollectionsKt__CollectionsJVMKt.listOf(aweme), new ALambdaS904S0100000_20(this, 245));
        this.n = mixLandscapeDataSourceLIZ;
        if (mixLandscapeDataSourceLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixDataSource");
        } else {
            mixLandscapeDataSource = mixLandscapeDataSourceLIZ;
        }
        return new EzPagingSourceAdapter(mixLandscapeDataSource);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeMixPanelFragment$initVM$1", f = "LandscapeMixPanelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeMixPanelFragment$initVM$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<EzPagingEvent.Success<LandscapeFeedItem>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LandscapeMixPanelFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EzPagingEvent.Success<LandscapeFeedItem> success, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String authorUid;
            String aid;
            String aid2;
            Aweme aweme;
            Aweme aweme2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List data = ((EzPagingEvent.Success) this.L$0).getData();
                LandscapeMixPanelFragment landscapeMixPanelFragment = LandscapeMixPanelFragment.this;
                Iterator it = data.iterator();
                while (true) {
                    authorUid = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) it.next();
                    LandscapeFeedItem landscapeFeedItem2 = landscapeMixPanelFragment.f;
                    if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    landscapeFeedItem.setFeedGroupId(aid2);
                    LandscapeFeedItem landscapeFeedItem3 = landscapeMixPanelFragment.f;
                    if (landscapeFeedItem3 != null && (aweme = landscapeFeedItem3.getAweme()) != null) {
                        authorUid = aweme.getAuthorUid();
                    }
                    landscapeFeedItem.setFeedAuthorId(authorUid);
                    landscapeFeedItem.setCompilationPlayScene("compilation_play_out");
                }
                LandscapeFeedItem landscapeFeedItem4 = LandscapeMixPanelFragment.this.f;
                if (landscapeFeedItem4 != null) {
                    Aweme aweme3 = landscapeFeedItem4.getAweme();
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    landscapeFeedItem4.setFeedGroupId(aid);
                }
                LandscapeFeedItem landscapeFeedItem5 = LandscapeMixPanelFragment.this.f;
                if (landscapeFeedItem5 != null) {
                    Aweme aweme4 = landscapeFeedItem5.getAweme();
                    if (aweme4 != null) {
                        authorUid = aweme4.getAuthorUid();
                    }
                    landscapeFeedItem5.setFeedAuthorId(authorUid);
                }
                LandscapeFeedItem landscapeFeedItem6 = LandscapeMixPanelFragment.this.f;
                if (landscapeFeedItem6 != null) {
                    landscapeFeedItem6.setCompilationPlayScene("compilation_play_out");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, X.InterfaceC2376409Ct
    public final void Fz(List items, C2376509Cu mixPreStateBean) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(mixPreStateBean, "mixPreStateBean");
        if (!LandscapeMixSegmentExperiment.LIZ()) {
            return;
        }
        uV().cancelPreJob();
        uV().f2431m.setValue(Boolean.FALSE);
        C0XH2<Integer> c0xh2 = mixPreStateBean.LIZJ;
        if (c0xh2 != null) {
            uV().setEzPagingState(c0xh2);
        }
        List<LandscapeFeedItem> data = uV().getData().getData();
        if (LandscapeMixSegmentExperiment.LIZ()) {
            if (items.isEmpty() || data == null || data.isEmpty() || items.size() != data.size() || !Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(items), CollectionsKt___CollectionsKt.first((List) data)) || !Intrinsics.areEqual(CollectionsKt___CollectionsKt.last(items), CollectionsKt___CollectionsKt.last((List) data))) {
                uV().n.setValue(mixPreStateBean);
                InterfaceC849330XDk interfaceC849330XDk = this.n;
                if (interfaceC849330XDk == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixDataSource");
                    interfaceC849330XDk = null;
                }
                interfaceC849330XDk.LIZ(C1694890u68.LJFF(((LandscapeFeedItem) CollectionsKt___CollectionsKt.first(items)).getAweme()), C1694890u68.LJFF(((LandscapeFeedItem) CollectionsKt___CollectionsKt.last(items)).getAweme()));
                uV().getData().LJ(items, new IntRange(0, uV().getData().size() - 1));
            }
        }
    }
}
