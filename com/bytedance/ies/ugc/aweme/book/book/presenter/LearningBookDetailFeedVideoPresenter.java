package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AbstractC19254210Ef;
import X.C10F0;
import X.C10F1;
import X.C192275103y;
import X.C19256110Ey;
import X.C19450310wU;
import X.C1ADL;
import X.C2180481AFf;
import X.C414070G5i;
import X.C422190GaE;
import X.InterfaceC2180601AFr;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.fluent.FluentBuilder;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher;
import com.bytedance.ies.ugc.aweme.book.book.model.VideoResponse;
import com.bytedance.ies.ugc.aweme.book.book.optimize.BookRequestManager;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailFeedVideoPresenter extends AbstractC19254210Ef {
    public final Object b;
    public final C414070G5i c;
    public final LearningBookDetailViewModel d;
    public RecyclerView e;
    public C2180481AFf<Aweme, C414070G5i, C192275103y> f;
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 24));
    public final C19450310wU i = new IDetailFeedListener() { // from class: X.10wU
        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
        public final void onExit() {
            IDetailFeedListener.DefaultImpls.onExit(this);
        }

        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
        public final void LJLIIL(Aweme aweme) {
            IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
        }

        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
        public final void O1(DetailDataEvent detailDataEvent) {
            IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
        }

        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
        public final void LJIIJ(Aweme aweme) {
            Integer numValueOf;
            C0M4D c0m4d;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C2180481AFf<Aweme, C414070G5i, C192275103y> c2180481AFf = this.a.f;
            if (c2180481AFf != null && (numValueOf = Integer.valueOf(c2180481AFf.indexOf(aweme))) != null && numValueOf.intValue() != -1) {
                RecyclerView recyclerView = this.a.e;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                Object layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof C0M4D) && (c0m4d = (C0M4D) layoutManager) != null) {
                    c0m4d.scrollToPositionWithOffset(numValueOf.intValue(), 0);
                }
            }
        }
    };

    public final C19256110Ey a0() {
        return (C19256110Ey) this.h.getValue();
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.103x] */
    @Override // X.C10FX
    public final void W() {
        final BookDetailParams bookDetailParamsZk1;
        final BookRequestManager bookRequestManager;
        Disposable disposableLJIIIIZZ;
        BookDetailParams bookDetailParamsZk12;
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.oki).view();
        this.e = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setNestedScrollingEnabled(true);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setItemAnimator(null);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        int i = 0;
        recyclerView4.setMotionEventSplittingEnabled(false);
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        recyclerView5.setLayoutManager(new WrapStaggeredGridLayoutManager(3));
        RecyclerView recyclerView6 = this.e;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        recyclerView6.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05SS
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 1.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 1.0f);
                int i2 = childAdapterPosition % 3;
                if (i2 == 0) {
                    if (childAdapterPosition == 0) {
                        outRect.set(0, 0, iDip2Px, iDip2Px2);
                        return;
                    } else {
                        outRect.set(0, iDip2Px, iDip2Px, iDip2Px2);
                        return;
                    }
                }
                if (i2 == 1) {
                    if (childAdapterPosition == 1) {
                        outRect.set(iDip2Px, 0, iDip2Px, iDip2Px2);
                        return;
                    } else {
                        outRect.set(iDip2Px, iDip2Px, iDip2Px, iDip2Px2);
                        return;
                    }
                }
                if (i2 != 2) {
                    return;
                }
                if (childAdapterPosition == 2) {
                    outRect.set(iDip2Px, 0, 0, iDip2Px2);
                } else {
                    outRect.set(iDip2Px, iDip2Px, 0, iDip2Px2);
                }
            }
        });
        final C414070G5i c414070G5i = this.c;
        LearningBookDetailViewModel learningBookDetailViewModel = this.d;
        if (learningBookDetailViewModel != null) {
            bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
        } else {
            bookDetailParamsZk1 = null;
        }
        LearningBookDetailViewModel learningBookDetailViewModel2 = this.d;
        if (learningBookDetailViewModel2 != null) {
            bookRequestManager = (BookRequestManager) learningBookDetailViewModel2.h.getValue();
        } else {
            bookRequestManager = null;
        }
        ?? r6 = new InterfaceC2180601AFr<Aweme, C414070G5i, C192275103y>(c414070G5i, bookDetailParamsZk1, bookRequestManager) { // from class: X.103x
            public C414070G5i LIZ;
            public final BookDetailParams LIZIZ;
            public final BookRequestManager LIZJ;

            @Override // X.InterfaceC2180601AFr
            public final void LIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // X.InterfaceC2180601AFr
            public final List<Aweme> convert(C414070G5i c414070G5i2) {
                List<Aweme> listLIZLLL;
                C414070G5i c414070G5i3 = c414070G5i2;
                if (c414070G5i3 == null || (listLIZLLL = c414070G5i3.LIZLLL()) == null) {
                    return new ArrayList();
                }
                return listLIZLLL;
            }

            @Override // X.InterfaceC2180601AFr
            public final void LIZJ(RequestType requestType, Object obj) {
                Intrinsics.checkNotNullParameter(this, "this");
                Intrinsics.checkNotNullParameter(requestType, "requestType");
            }

            @Override // X.InterfaceC2180601AFr
            public final C192275103y LIZLLL(RequestType requestType, Object obj) {
                String strLIZJ;
                String bookId;
                String bookId2;
                C414070G5i c414070G5i2 = (C414070G5i) obj;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                int i2 = C192276103z.LIZ[requestType.ordinal()];
                int iIntValue = 0;
                String str = "";
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3 && c414070G5i2 != null && c414070G5i2.LIZ()) {
                        String strLIZJ2 = c414070G5i2.LIZJ();
                        if (strLIZJ2 == null) {
                            strLIZJ2 = "";
                        }
                        Integer numLIZIZ = c414070G5i2.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue = numLIZIZ.intValue();
                        }
                        BookDetailParams bookDetailParams = this.LIZIZ;
                        if (bookDetailParams != null && (bookId2 = bookDetailParams.getBookId()) != null) {
                            str = bookId2;
                        }
                        return new C192275103y(strLIZJ2, iIntValue, 12, str);
                    }
                    return null;
                }
                C414070G5i c414070G5i3 = this.LIZ;
                if (c414070G5i3 == null || (strLIZJ = c414070G5i3.LIZJ()) == null) {
                    strLIZJ = "";
                }
                BookDetailParams bookDetailParams2 = this.LIZIZ;
                if (bookDetailParams2 != null && (bookId = bookDetailParams2.getBookId()) != null) {
                    str = bookId;
                }
                return new C192275103y(strLIZJ, 0, 6, str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2180601AFr
            public final C414070G5i LIZIZ(RequestType requestType, Object obj) {
                Observable<C09I5<VideoResponse>> observableLIZIZ;
                C09I5<VideoResponse> c09i5BlockingFirst;
                VideoResponse videoResponse;
                int size;
                List<Aweme> listLIZLLL;
                int size2;
                List<Aweme> listLIZLLL2;
                C192275103y c192275103y = (C192275103y) obj;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Object objCreateFailure = null;
                if (c192275103y != null) {
                    int i2 = C192276103z.LIZ[requestType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                try {
                                    VideoResponse videoResponse2 = (VideoResponse) LearningBookDetailApiFetcher.LJ(c192275103y.LIZ, c192275103y.LIZIZ, c192275103y.LIZJ, c192275103y.LIZLLL).get();
                                    if (videoResponse2 != null) {
                                        C414070G5i c414070G5iLJJLIIIJLJLI = videoResponse2.LJJLIIIJLJLI();
                                        if (c414070G5iLJJLIIIJLJLI != null) {
                                            c414070G5iLJJLIIIJLJLI.LJ(videoResponse2.getLogPB());
                                        }
                                        objCreateFailure = videoResponse2.LJJLIIIJLJLI();
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.rep.lea9", "ore", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                C10EN.LIZJ("homepage_learn", "load_more", !Result.m1873isSuccessimpl(objCreateFailure) ? 1 : 0, Result.m1869exceptionOrNullimpl(objCreateFailure));
                                ResultKt.throwOnFailure(objCreateFailure);
                                C414070G5i c414070G5i2 = (C414070G5i) objCreateFailure;
                                C10EN.LJ(0, false);
                                return c414070G5i2;
                            }
                        } else {
                            VideoResponse videoResponse3 = (VideoResponse) LearningBookDetailApiFetcher.LJ(c192275103y.LIZ, 0, c192275103y.LIZJ, c192275103y.LIZLLL).get();
                            if (videoResponse3 != null) {
                                C414070G5i c414070G5iLJJLIIIJLJLI2 = videoResponse3.LJJLIIIJLJLI();
                                if (c414070G5iLJJLIIIJLJLI2 != null) {
                                    c414070G5iLJJLIIIJLJLI2.LJ(videoResponse3.getLogPB());
                                }
                                return videoResponse3.LJJLIIIJLJLI();
                            }
                        }
                    } else {
                        C414070G5i c414070G5i3 = this.LIZ;
                        if (c414070G5i3 != null && c414070G5i3.LIZLLL() != null) {
                            C414070G5i c414070G5i4 = this.LIZ;
                            this.LIZ = null;
                            if (c414070G5i4 != null && (listLIZLLL2 = c414070G5i4.LIZLLL()) != null) {
                                size2 = listLIZLLL2.size();
                            } else {
                                size2 = 0;
                            }
                            C192272103v.LJIIJJI = Math.min(C192272103v.LJIIJJI, size2);
                            if (size2 <= 0) {
                                C192272103v.LJIILLIIL = false;
                            }
                            return c414070G5i4;
                        }
                        C105Y.LIZ(this, "VideoFeedRepository preload");
                        BookRequestManager bookRequestManager2 = this.LIZJ;
                        if (bookRequestManager2 != null && (observableLIZIZ = bookRequestManager2.LIZIZ()) != null && (c09i5BlockingFirst = observableLIZIZ.blockingFirst()) != null && (videoResponse = (VideoResponse) C192257103g.LIZIZ(c09i5BlockingFirst)) != null) {
                            C414070G5i c414070G5iLJJLIIIJLJLI3 = videoResponse.LJJLIIIJLJLI();
                            if (c414070G5iLJJLIIIJLJLI3 != null) {
                                c414070G5iLJJLIIIJLJLI3.LJ(videoResponse.getLogPB());
                            }
                            C414070G5i c414070G5iLJJLIIIJLJLI4 = videoResponse.LJJLIIIJLJLI();
                            if (c414070G5iLJJLIIIJLJLI4 != null && (listLIZLLL = c414070G5iLJJLIIIJLJLI4.LIZLLL()) != null) {
                                size = listLIZLLL.size();
                            } else {
                                size = 0;
                            }
                            C192272103v.LJIIJJI = Math.min(C192272103v.LJIIJJI, size);
                            if (size <= 0) {
                                C192272103v.LJIILLIIL = false;
                            }
                            return videoResponse.LJJLIIIJLJLI();
                        }
                    }
                }
                return null;
            }

            {
                this.LIZ = c414070G5i;
                this.LIZIZ = bookDetailParamsZk1;
                this.LIZJ = bookRequestManager;
            }
        };
        RecyclerView recyclerView7 = this.e;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView7 = null;
        }
        Intrinsics.checkNotNullParameter(recyclerView7, "recyclerView");
        FluentBuilder fluentBuilder = new FluentBuilder(recyclerView7, r6);
        Fragment lifecycleOwner = getFragment();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        fluentBuilder.LIZJ = lifecycleOwner;
        fluentBuilder.LJ = 12;
        fluentBuilder.LJFF = 12;
        LearningBookDetailViewModel learningBookDetailViewModel3 = this.d;
        if (learningBookDetailViewModel3 != null && (bookDetailParamsZk12 = learningBookDetailViewModel3.Zk1()) != null) {
            bookDetailParamsZk12.getFromGroupId();
        }
        ((ArrayList) fluentBuilder.LJI).add(new C422190GaE());
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 34);
        C10F0 c10f0 = new C10F0();
        aLambdaS922S0100000_38.invoke(c10f0);
        fluentBuilder.LIZLLL = new C10F1<>(c10f0.LIZ, c10f0.LIZIZ, c10f0.LIZJ);
        C2180481AFf<Aweme, C414070G5i, C192275103y> c2180481AFfLIZ = fluentBuilder.LIZ();
        this.f = c2180481AFfLIZ;
        PublishSubject<C1ADL<C192275103y>> publishSubject = c2180481AFfLIZ.LIZLLL.LIZ;
        if (publishSubject != null) {
            final AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(23);
            Observable<C1ADL<C192275103y>> observableFilter = publishSubject.filter(new Predicate(aFLambdaS396S0000000_38) { // from class: X.10F2
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS396S0000000_38, "function");
                    this.a = aFLambdaS396S0000000_38;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableLJIIIIZZ = CommonUtilsKt.LJIIIIZZ(observableFilter, AFLambdaS396S0000000_38.get$arr$(24))) != null) {
                T(disposableLJIIIIZZ);
            }
        }
        LearningBookDetailViewModel learningBookDetailViewModel4 = this.d;
        if (learningBookDetailViewModel4 != null && learningBookDetailViewModel4.e >= 0) {
            if (learningBookDetailViewModel4 != null) {
                i = learningBookDetailViewModel4.e;
            }
            this.g.postValue(Integer.valueOf(i));
        }
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("book_detail");
        RecyclerView recyclerView8 = this.e;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView8;
        }
        fpsMonitorCreate.startRecyclerView(recyclerView2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.10wU] */
    public LearningBookDetailFeedVideoPresenter(Object obj, C414070G5i c414070G5i, LearningBookDetailViewModel learningBookDetailViewModel) {
        this.b = obj;
        this.c = c414070G5i;
        this.d = learningBookDetailViewModel;
    }
}
