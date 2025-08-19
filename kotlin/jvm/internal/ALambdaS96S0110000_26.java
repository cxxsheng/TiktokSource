package kotlin.jvm.internal;

import X.C06UG;
import X.C1221030hlq;
import X.C1226630hus;
import X.C1226650huu;
import X.C1226680hux;
import X.C1226700huz;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom.DPPBottomAreaPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.feed.search_article.api.ArticleDetailResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchResultV1Fragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ArticleInfoStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS96S0110000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        DuxPopover duxPopover;
        if (((Boolean) obj).booleanValue()) {
            C1221030hlq c1221030hlq = ((SearchResultFragment) aLambdaS96S0110000_26.l0).r4;
            DuxPopover duxPopover2 = c1221030hlq.LIZIZ;
            if (duxPopover2 != null && duxPopover2.isShowing() && (duxPopover = c1221030hlq.LIZIZ) != null) {
                duxPopover.LJFF();
            }
        } else if (aLambdaS96S0110000_26.z1) {
            ((SearchResultFragment) aLambdaS96S0110000_26.l0).rX();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        Integer num = (Integer) obj;
        if (!aLambdaS96S0110000_26.z1) {
            DPPBottomAreaPresenter dPPBottomAreaPresenter = (DPPBottomAreaPresenter) aLambdaS96S0110000_26.l0;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (iIntValue != 3) {
                if (iIntValue != 4) {
                    dPPBottomAreaPresenter.getClass();
                } else {
                    dPPBottomAreaPresenter.LJJJLL(true, false);
                }
            } else {
                dPPBottomAreaPresenter.LJJJLL(false, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        DetailPagePanelLifecycle value;
        final DPPBottomAreaPresenter dPPBottomAreaPresenter;
        View view;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        if (!aLambdaS96S0110000_26.z1) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPBottomAreaPresenter) aLambdaS96S0110000_26.l0).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.b) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            if (value != DetailPagePanelLifecycle.HIDING && (view = (dPPBottomAreaPresenter = (DPPBottomAreaPresenter) aLambdaS96S0110000_26.l0).s) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hsj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DetailPagePanelLifecycle value2;
                        View view2;
                        int i;
                        float f;
                        DetailPagePanelLayout detailPagePanelLayout;
                        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData2;
                        DPPBottomAreaPresenter dPPBottomAreaPresenter2 = dPPBottomAreaPresenter;
                        DetailPagePanelParams detailPagePanelParams = dPPBottomAreaPresenter2.q;
                        if (detailPagePanelParams != null) {
                            int iLLIILZL = detailPagePanelParams.LLIILZL();
                            View view3 = dPPBottomAreaPresenter2.u;
                            if (view3 != null) {
                                int top = view3.getTop();
                                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = dPPBottomAreaPresenter2.LJJJJZ();
                                DetailPagePanelLayout.DetailPagePanelState state = null;
                                if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ2.b) != null) {
                                    value2 = qArchLiveData2.getValue();
                                } else {
                                    value2 = null;
                                }
                                if (value2 == DetailPagePanelLifecycle.SHOW && (view2 = dPPBottomAreaPresenter2.s) != null && (i = top - iLLIILZL) >= 0) {
                                    float f2 = i;
                                    float f3 = DPPSCTitleBarPresenter.x;
                                    if (f2 > f3) {
                                        f = 1.0f;
                                    } else if (i == 0) {
                                        f = 0.0f;
                                    } else {
                                        f = f2 / f3;
                                    }
                                    DetailPagePanelLayout detailPagePanelLayout2 = dPPBottomAreaPresenter2.f9866t;
                                    if (detailPagePanelLayout2 != null) {
                                        state = detailPagePanelLayout2.getState();
                                    }
                                    if (state != DetailPagePanelLayout.DetailPagePanelState.STATE_DRAGGING || (detailPagePanelLayout = dPPBottomAreaPresenter2.f9866t) == null || !detailPagePanelLayout.T) {
                                        view2.setAlpha(f);
                                    }
                                    if (f == 0.0f) {
                                        dPPBottomAreaPresenter2.LJJJLL(false, false);
                                    } else {
                                        dPPBottomAreaPresenter2.LJJJLL(true, false);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        ImageView imageView;
        float fFloatValue = ((Number) obj).floatValue();
        if (!aLambdaS96S0110000_26.z1 && (imageView = ((ECAISearchEditView) aLambdaS96S0110000_26.l0).A) != null) {
            imageView.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = ((ECAISearchEditView) aLambdaS96S0110000_26.l0).E;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        FragmentActivity activity;
        C06UG c06ug;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS96S0110000_26.z1) {
            if (!((FindSimilarSearchResultFragment) aLambdaS96S0110000_26.l0).handleBackPressed() && (c06ug = ((FindSimilarSearchResultFragment) aLambdaS96S0110000_26.l0).Z) != null) {
                c06ug.back(true);
            }
        } else if (!((FindSimilarSearchResultFragment) aLambdaS96S0110000_26.l0).handleBackPressed() && (activity = ((FindSimilarSearchResultFragment) aLambdaS96S0110000_26.l0).getActivity()) != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        FragmentActivity activity;
        C06UG c06ug;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS96S0110000_26.z1) {
            if (!((FindSimilarSearchResultV1Fragment) aLambdaS96S0110000_26.l0).handleBackPressed() && (c06ug = ((FindSimilarSearchResultV1Fragment) aLambdaS96S0110000_26.l0).K) != null) {
                c06ug.back(true);
            }
        } else if (!((FindSimilarSearchResultV1Fragment) aLambdaS96S0110000_26.l0).handleBackPressed() && (activity = ((FindSimilarSearchResultV1Fragment) aLambdaS96S0110000_26.l0).getActivity()) != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS96S0110000_26 aLambdaS96S0110000_26, Object obj) {
        ArticleInfoStruct articleInfoStruct;
        ArticleDetailResponse articleDetailResponse = (ArticleDetailResponse) obj;
        if (articleDetailResponse.getAweme() == null) {
            final FilterDetail filterDetailLJJLIIIJLJLI = articleDetailResponse.LJJLIIIJLJLI();
            if (filterDetailLJJLIIIJLJLI != null) {
                ((C1226630hus) aLambdaS96S0110000_26.l0).a.setValue(new C1226680hux(filterDetailLJJLIIIJLJLI) { // from class: X.0hut
                    {
                        Intrinsics.checkNotNullParameter(filterDetailLJJLIIIJLJLI, "filterDetail");
                    }
                });
            } else {
                ((C1226630hus) aLambdaS96S0110000_26.l0).a.setValue(new C1226650huu("null aweme"));
            }
        } else {
            C1226630hus c1226630hus = (C1226630hus) aLambdaS96S0110000_26.l0;
            Aweme aweme = c1226630hus.b;
            if (aweme == null || (articleInfoStruct = aweme.articleInfo) == null || articleInfoStruct.hasMore || aLambdaS96S0110000_26.z1) {
                Aweme aweme2 = articleDetailResponse.getAweme();
                Aweme aweme3 = c1226630hus.b;
                if (aweme3 == null) {
                    c1226630hus.b = aweme2;
                } else {
                    aweme3.update(aweme2);
                }
                c1226630hus.a.setValue(C1226700huz.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(boolean z, DPPBottomAreaPresenter dPPBottomAreaPresenter, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = dPPBottomAreaPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(boolean z, FindSimilarSearchResultV1Fragment findSimilarSearchResultV1Fragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = findSimilarSearchResultV1Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(boolean z, ECAISearchEditView eCAISearchEditView, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = eCAISearchEditView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(boolean z, FindSimilarSearchResultFragment findSimilarSearchResultFragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = findSimilarSearchResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(SearchResultFragment searchResultFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0110000_26(C1226630hus c1226630hus, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1226630hus;
        this.z1 = z;
    }
}
