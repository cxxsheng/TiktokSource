package kotlin.jvm.internal;

import X.C1225610htE;
import X.C1225670htK;
import X.C2139408Jp;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS51S0210000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0210000_26 aLambdaS51S0210000_26, Object obj) {
        String first;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        Pair<String, Boolean> value;
        ?? r4 = (DetailPagePanelLifecycle) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS51S0210000_26.l0;
        Intrinsics.checkNotNull(r4);
        objectRef.element = r4;
        if (r4 == DetailPagePanelLifecycle.HIDING) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPFollowTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.a) != null && (value = qArchLiveData.getValue()) != null) {
                first = value.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, "click_client_up") && !aLambdaS51S0210000_26.z2) {
                ((DPPFollowTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJLIIIIJ(false, false);
            }
            ((DPPFollowTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJLL(false);
        }
        if (r4 == DetailPagePanelLifecycle.RESUME) {
            DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter = (DPPFollowTitleBarPresenter) aLambdaS51S0210000_26.l1;
            if (dPPFollowTitleBarPresenter.B) {
                dPPFollowTitleBarPresenter.LJJJLL(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0210000_26 aLambdaS51S0210000_26, Object obj) {
        View view;
        Integer num = (Integer) obj;
        if (!aLambdaS51S0210000_26.z2) {
            DPPSCTitleBarPresenter dPPSCTitleBarPresenter = (DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            View view2 = dPPSCTitleBarPresenter.getView();
            if (iIntValue != 3) {
                if (iIntValue != 4) {
                    if (iIntValue == 5) {
                        if (view2 != null) {
                            view2.setAlpha(0.0f);
                        }
                        dPPSCTitleBarPresenter.LJJJZ(false);
                        dPPSCTitleBarPresenter.LJJJLL(DPPSCTitleBarPresenter.y);
                    }
                } else {
                    FrameLayout frameLayout = dPPSCTitleBarPresenter.u;
                    if (frameLayout != null) {
                        frameLayout.setAlpha(1.0f);
                    }
                    FrameLayout frameLayout2 = dPPSCTitleBarPresenter.u;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(0);
                    }
                    dPPSCTitleBarPresenter.LJJJZ(false);
                    dPPSCTitleBarPresenter.LJJJLL(DPPSCTitleBarPresenter.y);
                }
            } else {
                if (view2 != null) {
                    view2.setVisibility(0);
                    view2.setAlpha(1.0f);
                }
                FrameLayout frameLayout3 = dPPSCTitleBarPresenter.u;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                dPPSCTitleBarPresenter.LJJJLL(0);
                dPPSCTitleBarPresenter.LJJJZ(true);
            }
        } else if (num != null && num.intValue() == 5 && (view = (View) aLambdaS51S0210000_26.l0) != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S0210000_26 aLambdaS51S0210000_26, Object obj) {
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = ((C2139408Jp) aLambdaS51S0210000_26.l0).LIZ;
        if (i != 1) {
            if (i != 4 && i != 10 && i != 12) {
                if (i == 20 && aLambdaS51S0210000_26.z2) {
                    SearchLongBarComponent searchLongBarComponent = (SearchLongBarComponent) aLambdaS51S0210000_26.l1;
                    searchLongBarComponent.y = searchLongBarComponent.x;
                    searchLongBarComponent.o = 0L;
                    int iLJJLIL = searchLongBarComponent.LJJLIL();
                    it.g = iLJJLIL;
                    EventBusWrapper.postSticky(new C1225670htK(iLJJLIL));
                }
            } else if (!aLambdaS51S0210000_26.z2) {
                it.getClass();
                EventBusWrapper.postSticky(new C1225670htK(-1));
                EventBusWrapper.postSticky(new C1225610htE(-1));
            }
        } else if (aLambdaS51S0210000_26.z2) {
            ((SearchLongBarComponent) aLambdaS51S0210000_26.l1).o = 0L;
            it.g = 0;
            EventBusWrapper.postSticky(new C1225670htK(0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS51S0210000_26 aLambdaS51S0210000_26, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        VideoSearchTagPresenter videoSearchTagPresenter = (VideoSearchTagPresenter) aLambdaS51S0210000_26.l1;
        videoSearchTagPresenter.b = false;
        if (!zBooleanValue || videoSearchTagPresenter.o0(false, aLambdaS51S0210000_26.z2)) {
            VideoSearchTagPresenter videoSearchTagPresenter2 = (VideoSearchTagPresenter) aLambdaS51S0210000_26.l1;
            List<SearchTagView> list = videoSearchTagPresenter2.i;
            if (list != null) {
                FrameLayout frameLayout = (FrameLayout) aLambdaS51S0210000_26.l0;
                for (SearchTagView searchTagView : list) {
                    frameLayout.addView(searchTagView);
                    FrameLayout frameLayout2 = videoSearchTagPresenter2.g;
                    if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
                        searchTagView.LJI();
                    }
                    searchTagView.LJFF(Float.valueOf(videoSearchTagPresenter2.h));
                }
            }
            ((VideoSearchTagPresenter) aLambdaS51S0210000_26.l1).n0();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S0210000_26 aLambdaS51S0210000_26, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        String first;
        Animator animator;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        Pair<String, Boolean> value;
        ?? r9 = (DetailPagePanelLifecycle) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS51S0210000_26.l0;
        Intrinsics.checkNotNull(r9);
        objectRef.element = r9;
        if (r9 == DetailPagePanelLifecycle.HIDING) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.a) != null && (value = qArchLiveData2.getValue()) != null) {
                first = value.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, "click_client_up") && !aLambdaS51S0210000_26.z2) {
                DPPSCTitleBarPresenter dPPSCTitleBarPresenter = (DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1;
                if (dPPSCTitleBarPresenter.getView().getAlpha() != 0.0f && dPPSCTitleBarPresenter.getView().getVisibility() == 0 && ((animator = dPPSCTitleBarPresenter.v) == null || !animator.isRunning())) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dPPSCTitleBarPresenter.getView(), (Property<View, Float>) View.ALPHA, dPPSCTitleBarPresenter.getView().getAlpha(), 0.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    dPPSCTitleBarPresenter.v = objectAnimatorOfFloat;
                }
            }
            ((DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJZ(false);
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = ((DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.o) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && r9 == DetailPagePanelLifecycle.RESUME) {
            ((DPPSCTitleBarPresenter) aLambdaS51S0210000_26.l1).LJJJZ(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0210000_26(Ref.ObjectRef objectRef, Ref.ObjectRef<DetailPagePanelLifecycle> objectRef2, DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.z2 = dPPFollowTitleBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0210000_26(C2139408Jp c2139408Jp, boolean z, SearchLongBarComponent searchLongBarComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2139408Jp;
        this.z2 = z;
        this.l1 = searchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0210000_26(VideoSearchTagPresenter videoSearchTagPresenter, boolean z, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoSearchTagPresenter;
        this.z2 = z;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0210000_26(Ref.ObjectRef objectRef, Ref.ObjectRef<DetailPagePanelLifecycle> objectRef2, DPPSCTitleBarPresenter dPPSCTitleBarPresenter, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.z2 = dPPSCTitleBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0210000_26(boolean z, DPPSCTitleBarPresenter dPPSCTitleBarPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = dPPSCTitleBarPresenter;
        this.l0 = view;
    }
}
