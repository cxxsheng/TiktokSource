package com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments;

import X.C1004270c8E;
import X.C1009140cG5;
import X.C1009220cGD;
import X.C1232270i3y;
import X.C1686450tsW;
import X.C1701930uHU;
import X.C1B52;
import X.C1B54;
import X.C2008607n7;
import X.C21331418Td;
import X.C374230Ef4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class PadLongVideoFullScreenFragment extends FullScreenFeedFragment {
    public final Lazy L = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1B54.class), new ALambdaS838S0100000_7((Fragment) this, 1079), null);
    public boolean M = true;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.InterfaceC994480bsR
    public final String f1() {
        return "PadLongVideoFullScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/channel/pad/v2/fragments/PadLongVideoFullScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadLongVideoFullScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z
    public final BaseListPresenter GV() {
        return new C1009140cG5();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment
    /* renamed from: WV */
    public final C1004270c8E GV() {
        return new C1009140cG5();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.InterfaceC928370a9o
    public final void onLoadMore() {
        this.M = false;
        ((C1B52) this.L.getValue()).dl1(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        this.M = true;
        ((C1B52) this.L.getValue()).el1(PullType.REFRESH, "slide", false, false);
        return false;
    }

    @Subscribe
    public final void onHolderClick(C2008607n7 clickPos) {
        Intrinsics.checkNotNullParameter(clickPos, "clickPos");
        XV().setCurrentItem(clickPos.LIZ - 1, false);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadLongVideoFullScreenFragment$onViewCreated$3", f = "PadLongVideoFullScreenFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadLongVideoFullScreenFragment$onViewCreated$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<List<? extends C2Model>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = PadLongVideoFullScreenFragment.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends C2Model> list, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Aweme aweme;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<C2Model> list = (List) this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state change  feed changed  size = ");
                sb.append(list.size());
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (C1686450tsW.LIZ((C2Model) obj2) != null) {
                            arrayList.add(obj2);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("state change  playable card size ");
                    sb2.append(arrayList.size());
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        C2Model c2Model = (C2Model) obj3;
                        if ((c2Model instanceof MLChannelStaticCardModel) && c2Model != null) {
                            arrayList2.add(obj3);
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("state change  static card size ");
                    sb3.append(arrayList2.size());
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
                    PageMonitor.LIZ(null);
                    ArrayList arrayList3 = new ArrayList();
                    for (C2Model c2Model2 : list) {
                        if (c2Model2 instanceof MLChannelStaticCardModel) {
                            aweme = ((MLChannelStaticCardModel) c2Model2).a;
                        } else if (c2Model2 instanceof MLChannelPlayableCardModel) {
                            aweme = ((MLChannelPlayableCardModel) c2Model2).a;
                        }
                        if (aweme != null) {
                            Boxing.boxBoolean(arrayList3.add(aweme));
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        PadLongVideoFullScreenFragment.this.XV().showLoadEmpty();
                    } else {
                        PadLongVideoFullScreenFragment padLongVideoFullScreenFragment = PadLongVideoFullScreenFragment.this;
                        if (padLongVideoFullScreenFragment.M) {
                            padLongVideoFullScreenFragment.M = false;
                            padLongVideoFullScreenFragment.XV().onRefreshResult(arrayList3, true);
                        } else {
                            padLongVideoFullScreenFragment.XV().onLoadMoreResult(arrayList3, true);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        XV().showLoading();
        C1009220cGD c1009220cGDXV = XV();
        C1232270i3y c1232270i3y = new C1232270i3y();
        c1232270i3y.LIZ = true;
        c1009220cGDXV.l = c1232270i3y;
        QStateViewModel qStateViewModel = (QStateViewModel) this.L.getValue();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C374230Ef4.LIZ(qStateViewModel, fragmentActivityRequireActivity, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadLongVideoFullScreenFragment.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1701930uHU) obj).LIZJ;
            }
        }, new AnonymousClass3(null));
    }
}
