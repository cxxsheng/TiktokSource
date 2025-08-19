package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import O.O;
import X.C03IS;
import X.C0BRW;
import X.C1303190juM;
import X.C1657080t79;
import X.C1657820t8L;
import X.C1660370tCS;
import X.C1660380tCT;
import X.C1660430tCY;
import X.C1660490tCe;
import X.C1662030tF8;
import X.InterfaceC1660360tCR;
import X.InterfaceC1660390tCU;
import X.InterfaceC1660400tCV;
import X.InterfaceC1660450tCa;
import X.InterfaceC20076613aD;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.slides.experiment.SlidesClipLoadMoreThresholdSettings;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesClipsType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.ugc.aweme.ClipPagingStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class HorizonSlidesPresenter extends BaseCommonHorizonPresenter implements InterfaceC1660450tCa {
    public final C1662030tF8 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1657080t79 f7711m;
    public final InterfaceC1660390tCU n;

    @Override // X.InterfaceC1660450tCa
    public final void onFailed() {
    }

    @Override // X.InterfaceC1660450tCa
    public final void onSucceed() {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        this.n.onClear();
    }

    public final void LJJIJIIJI(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizonSlidesPresenter EF:");
        sb.append(getParams().LIZIZ().LJJJ);
        sb.append(" | ");
        sb.append(str);
        sb.append(" | aid:");
        Aweme aweme = getParams().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" ~SCQ");
        ALog.i("slides_clip", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        List<ImageUrlStruct> list;
        InterfaceC1660400tCV interfaceC1660400tCVLJIIIIZZ;
        C1657080t79 c1657080t79;
        C1657820t8L<Boolean> c1657820t8L;
        Aweme aweme;
        ClipPagingStruct clipPagingStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C1660490tCe.LJII(getParams().getAweme())) {
            return;
        }
        this.n.bind(model.getAweme());
        Aweme aweme2 = model.getAweme();
        if (aweme2 != null) {
            list = aweme2.images;
        } else {
            list = null;
        }
        List<? extends InterfaceC20076613aD> listLIZ = C1660490tCe.LIZ(list);
        if (listLIZ.isEmpty() && (aweme = getParams().getAweme()) != null && (clipPagingStruct = aweme.clipPaging) != null && clipPagingStruct.hasMore) {
            LJJIJIIJI("onBind call loadMore");
            this.n.LIZ(this);
        } else {
            InterfaceC1660360tCR interfaceC1660360tCR = getParams().LJJ;
            if (interfaceC1660360tCR != null && (interfaceC1660400tCVLJIIIIZZ = interfaceC1660360tCR.LJIIIIZZ()) != null) {
                interfaceC1660400tCVLJIIIIZZ.LJFF(listLIZ);
            }
        }
        LifecycleOwner lifecycleOwner = getParams().LIZ;
        if (lifecycleOwner != null && (c1657080t79 = this.f7711m) != null && (c1657820t8L = c1657080t79.f) != null) {
            c1657820t8L.LIZJ(lifecycleOwner, new C03IS(new ALambdaS917S0100000_33(this, 55)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonSlidesPresenter(CommonHorizonParams params) {
        Object objCreateFailure;
        int i;
        ClipPagingStruct clipPagingStruct;
        ClipPagingStruct clipPagingStruct2;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.sli.hor17", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.l = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
        LifecycleOwner lifecycleOwner3 = params.LIZ;
        this.f7711m = C1303190juM.LIZ(lifecycleOwner3 instanceof Fragment ? (Fragment) lifecycleOwner3 : null);
        C1660370tCS c1660370tCS = new C1660370tCS(SlidesClipsType.CLIPS_REPO);
        c1660370tCS.LIZIZ = params.getAweme();
        params.LIZIZ();
        params.getEventType();
        Aweme aweme = params.getAweme();
        int i2 = 0;
        if (aweme != null && (clipPagingStruct2 = aweme.clipPaging) != null) {
            i = clipPagingStruct2.direct;
        } else {
            i = 0;
        }
        c1660370tCS.LIZLLL = i;
        Aweme aweme2 = params.getAweme();
        if (aweme2 != null && (clipPagingStruct = aweme2.clipPaging) != null) {
            i2 = clipPagingStruct.nextCursor;
        }
        c1660370tCS.LIZJ = i2;
        this.n = C1660430tCY.LIZ(c1660370tCS);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int size;
        List<ImageUrlStruct> list;
        ClipPagingStruct clipPagingStruct;
        Aweme aweme;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        super.onPageSelected(i);
        if (!C1660490tCe.LJII(getParams().getAweme())) {
            return;
        }
        if (C1660490tCe.LJFF(getParams().getAweme(), i) && ((aweme = getParams().getAweme()) == null || (list2 = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || imageUrlStruct.video == null)) {
            LJJIJIIJI("onPageSelected video is null to loadMore, when in video clip");
            this.n.LIZ(this);
        }
        Aweme aweme2 = getParams().getAweme();
        if (aweme2 != null && (clipPagingStruct = aweme2.clipPaging) != null && clipPagingStruct.direct == 0) {
            if (getCommonHorizonItemViewModel().getCurrentPosition() < 15 - SlidesClipLoadMoreThresholdSettings.LIZ()) {
                return;
            }
        } else {
            int currentPosition = getCommonHorizonItemViewModel().getCurrentPosition();
            Aweme aweme3 = getParams().getAweme();
            if (aweme3 != null && (list = aweme3.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (currentPosition > (size - 15) + SlidesClipLoadMoreThresholdSettings.LIZ()) {
                return;
            }
        }
        this.n.LIZ(this);
    }

    @Override // X.InterfaceC1660450tCa
    public final void onResult(List<? extends InterfaceC20076613aD> playList) {
        InterfaceC1660400tCV interfaceC1660400tCVLJIIIIZZ;
        HorizonParams horizonParams;
        IHorizonView iHorizonView;
        HorizonStruct horizonStruct;
        Intrinsics.checkNotNullParameter(playList, "playList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult playList?.size: ");
        sb.append(Integer.valueOf(playList.size()));
        LJJIJIIJI(StringBuilderCache.release(sb));
        CommonHorizonModel commonHorizonModel = getParams().LJIJ;
        if (commonHorizonModel != null) {
            for (HorizonStruct horizonStruct2 : commonHorizonModel.LIZJ()) {
                if (horizonStruct2.updateModel() && (horizonParams = commonHorizonModel.LIZ) != null && (iHorizonView = horizonParams.LJIIIZ) != null) {
                    HandyViewPager handyViewPager = iHorizonView.getHandyViewPager();
                    Iterator<Integer> it = RangesKt___RangesKt.until(0, handyViewPager.getChildCount()).iterator();
                    while (it.hasNext()) {
                        View childAt = handyViewPager.getChildAt(((IntIterator) it).nextInt());
                        Intrinsics.checkNotNullExpressionValue(childAt, "viewPager.getChildAt(index)");
                        HorizonPagerAdapter.Holder childViewHolder = iHorizonView.getChildViewHolder(childAt);
                        if (childViewHolder != null) {
                            horizonStruct = childViewHolder.g;
                        } else {
                            horizonStruct = null;
                        }
                        if (Intrinsics.areEqual(horizonStruct, horizonStruct2)) {
                            ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) C1660380tCT.class);
                            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                            C1660380tCT c1660380tCT = (C1660380tCT) viewModel;
                            Unit value = Unit.INSTANCE;
                            c1660380tCT.getClass();
                            Intrinsics.checkNotNullParameter(value, "value");
                            c1660380tCT.a.LJI(value);
                        }
                    }
                }
            }
        }
        InterfaceC1660360tCR interfaceC1660360tCR = getParams().LJJ;
        if (interfaceC1660360tCR != null && (interfaceC1660400tCVLJIIIIZZ = interfaceC1660360tCR.LJIIIIZZ()) != null) {
            interfaceC1660400tCVLJIIIIZZ.LJ(playList);
        }
        ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
        if (commonHorizonView != null) {
            HandyViewPager handyViewPager2 = commonHorizonView.getHandyViewPager();
            int childCount = handyViewPager2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = handyViewPager2.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                HorizonPagerAdapter.Holder childViewHolder2 = commonHorizonView.getChildViewHolder(childAt2);
                if (childViewHolder2 != null) {
                    ViewModel viewModel2 = new ViewModelProvider(childViewHolder2.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                    Intrinsics.checkNotNullExpressionValue(viewModel2, "ViewModelProvider(innerOwner).get(VM::class.java)");
                    HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel2;
                    if (holderAbilityVM != null) {
                        Unit value2 = Unit.INSTANCE;
                        holderAbilityVM.Zk1(false, value2);
                        Intrinsics.checkNotNullParameter(value2, "value");
                        holderAbilityVM.g.LJI(value2);
                    }
                }
            }
        }
        IPlayerContext playerContext = getParams().getPlayerContext();
        if (playerContext != null && playerContext.isPlaying()) {
            C1662030tF8 c1662030tF8 = this.l;
            Boolean bool = Boolean.FALSE;
            c1662030tF8.al1(true, new Triple(0L, bool, bool));
        }
    }
}
