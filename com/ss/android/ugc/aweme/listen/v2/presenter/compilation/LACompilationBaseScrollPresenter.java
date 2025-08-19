package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.AnonymousClass0916;
import X.C08JY;
import X.C097U;
import X.C097V;
import X.C0YTR;
import X.C0YTW;
import X.C0YTX;
import X.C1355390lGY;
import X.C1670660tT3;
import X.C1B8C;
import X.C20139313kK;
import X.C20140813kZ;
import X.C20196713ta;
import X.C20199013tx;
import X.C2203921B7j;
import X.C2279508pi;
import X.C565650M0i;
import X.C836750WlK;
import X.InterfaceC20197313tg;
import X.InterfaceC20197413th;
import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder;
import com.ss.android.ugc.aweme.listen.v2.adpter.LACompilationAdapter;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeViewPagerSnapHelper;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.LACoverContainer;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class LACompilationBaseScrollPresenter extends ListenAwemeBasePresenter implements C1B8C {
    public ViewPager2 i;
    public DmtLoadingLayout j;
    public DmtLoadingLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f10981m;
    public Runnable n;
    public Toast o;
    public float p;
    public final C08JY q;
    public InterfaceC20197313tg r;
    public C0YTR s;

    /* renamed from: t, reason: collision with root package name */
    public final C20196713ta f10982t;
    public final Lazy u;
    public final AObjectS177S0100000_40 v;
    public final AObjectS177S0100000_40 w;

    @Override // X.C1B8C
    public final int E10() {
        return 6;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int HP0() {
        return 6;
    }

    public ViewPager2.PageTransformer k0() {
        return this.q;
    }

    public float m0() {
        return this.p;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null && (aVar = compilationFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.q;
        }
        return false;
    }

    @Override // X.C1B8C
    public final void Uk1() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null) {
            compilationFlow.sl1(null);
        }
    }

    @Override // X.C1B8C
    public final void Wq0() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null) {
            compilationFlow.rl1(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null) {
            n0(listenFeedCompilationItem.l, false);
        }
        InterfaceC20197313tg interfaceC20197313tg = this.r;
        if (interfaceC20197313tg != null) {
            interfaceC20197313tg.LIZ();
        }
        f0();
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void c0() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null) {
            n0(listenFeedCompilationItem.l, false);
        }
        ViewPager2 viewPager2 = this.i;
        if (viewPager2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewPager2, this.n);
        }
    }

    public void d0() {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n39);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            p0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.13tf
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.a.p0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            });
        }
    }

    @Override // X.C1B8C
    public final boolean z01() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null && (aVar = compilationFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.r;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null && (aVar = compilationFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        CompilationFlow compilationFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null && (aVar = compilationFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.f) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        MutableLiveData<PlayingItemInfo> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        super.onUnBind();
        Toast toast = this.o;
        if (toast != null) {
            toast.cancel();
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
        if (listenAwemeFragmentVMU2 != null && (mutableLiveData2 = listenAwemeFragmentVMU2.n) != null) {
            mutableLiveData2.removeObserver(this.v);
        }
        if (BgPlayWithHaveCopyrightConfig.LIZ() && (listenAwemeFragmentVMU = U()) != null && (mutableLiveData = listenAwemeFragmentVMU.f) != null) {
            mutableLiveData.removeObserver(this.w);
        }
    }

    public final void f0() {
        Aweme aweme;
        final Fragment fragment;
        ViewPager2 viewPager2;
        C1355390lGY c1355390lGYV;
        MutableLiveData<Boolean> mutableLiveData;
        C20140813kZ c20140813kZ = this.b;
        if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null && !C1670660tT3.LIZ(aweme) && (fragment = getFragment()) != null && (viewPager2 = this.i) != null && fragment.isAdded() && (c1355390lGYV = V()) != null && (mutableLiveData = c1355390lGYV.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            TimonTransmit.android_view_View_removeCallbacks(viewPager2, this.n);
            Toast toast = this.o;
            if (toast != null) {
                toast.cancel();
            }
            if (this.s != null) {
                Toast toastMakeText = Toast.makeText(fragment.getContext(), "当前视频无声音，已自动跳过", 1);
                if (toastMakeText != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                    this.o = toastMakeText;
                }
                Runnable runnable = new Runnable() { // from class: X.13kO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme2;
                        LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter;
                        C20140813kZ c20140813kZ2;
                        ListenAwemeNewPlayer listenAwemeNewPlayerX;
                        if (!fragment.isAdded()) {
                            return;
                        }
                        C20140813kZ c20140813kZ3 = this.b;
                        if (c20140813kZ3 != null) {
                            aweme2 = c20140813kZ3.getAweme();
                        } else {
                            aweme2 = null;
                        }
                        if (C1670660tT3.LIZ(aweme2)) {
                            if (fragment.isResumed() && (c20140813kZ2 = (lACompilationBaseScrollPresenter = this).b) != null && (listenAwemeNewPlayerX = lACompilationBaseScrollPresenter.X()) != null) {
                                listenAwemeNewPlayerX.LJJIFFI(new C20139313kK(c20140813kZ2, PlayMethod.DEFAULT, false));
                                return;
                            }
                            return;
                        }
                        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = this.X();
                        if (listenAwemeNewPlayerX2 != null) {
                            listenAwemeNewPlayerX2.LJIJJLI(PlayMethod.AUTO);
                        }
                    }
                };
                this.n = runnable;
                TimonTransmit.android_view_View_postDelayed(viewPager2, runnable, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    public final class CoverViewPagerSizeAdapter implements InterfaceC20197313tg {
        public final ViewPager2 LIZ;
        public final Lazy LIZIZ;
        public final /* synthetic */ LACompilationBaseScrollPresenter LIZJ;

        @Override // X.InterfaceC20197313tg
        public final void LIZ() {
            int width;
            View viewViewNullable;
            View viewViewNullable2;
            View viewViewNullable3;
            View viewViewNullable4;
            View viewViewNullable5;
            View viewViewNullable6;
            if (this.LIZ.getWidth() > 0 && this.LIZ.getHeight() > 0) {
                int height = this.LIZ.getHeight();
                float height2 = this.LIZ.getHeight() * 0.75f;
                if (this.LIZ.getWidth() - height2 < ((Number) this.LIZIZ.getValue()).intValue()) {
                    width = this.LIZ.getWidth() - ((Number) this.LIZIZ.getValue()).intValue();
                } else {
                    width = (int) height2;
                }
                LIZIZ((int) (width / 0.75f), width);
                LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this.LIZJ;
                if (lACompilationBaseScrollPresenter.l != null) {
                    if (PadCommonServiceImpl.LIZJ().isPad()) {
                        int iMin = Math.min(((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 4) / 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels / 2);
                        if (iMin < height) {
                            int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(height - iMin));
                            Query queryFind = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_1_res_0x7f0ac430);
                            if (queryFind != null && (viewViewNullable6 = queryFind.viewNullable()) != null) {
                                ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable6, null, Integer.valueOf((iLIZ / 4) + 84));
                            }
                            Query queryFind2 = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_2_res_0x7f0ac431);
                            if (queryFind2 != null && (viewViewNullable5 = queryFind2.viewNullable()) != null) {
                                ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable5, null, Integer.valueOf((iLIZ / 4) + 40));
                            }
                            Query queryFind3 = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_3_res_0x7f0ac432);
                            if (queryFind3 != null && (viewViewNullable4 = queryFind3.viewNullable()) != null) {
                                ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable4, null, Integer.valueOf((iLIZ / 2) + 80));
                            }
                            LIZIZ(iMin, (int) (iMin * 0.75f));
                            return;
                        }
                        return;
                    }
                    if (C565650M0i.LIZIZ()) {
                        return;
                    }
                    int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
                    float f = BalanceExecutionNormalLow.ID;
                    int iRoundToInt = ((i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 4) / 3;
                    if (iRoundToInt >= height) {
                        return;
                    }
                    int iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(height - iRoundToInt));
                    Query queryFind4 = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_1_res_0x7f0ac430);
                    if (queryFind4 != null && (viewViewNullable3 = queryFind4.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable3, null, Integer.valueOf((iLIZ2 / 4) + 60));
                    }
                    Query queryFind5 = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_2_res_0x7f0ac431);
                    if (queryFind5 != null && (viewViewNullable2 = queryFind5.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable2, null, Integer.valueOf((iLIZ2 / 4) + 16));
                    }
                    Query queryFind6 = lACompilationBaseScrollPresenter.getQuery().find(R.id._3_3_res_0x7f0ac432);
                    if (queryFind6 != null && (viewViewNullable = queryFind6.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable, null, Integer.valueOf((iLIZ2 / 2) + 32));
                    }
                    LIZIZ(iRoundToInt, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        }

        public CoverViewPagerSizeAdapter(LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter, ViewPager2 vp) {
            Intrinsics.checkNotNullParameter(vp, "vp");
            this.LIZJ = lACompilationBaseScrollPresenter;
            this.LIZ = vp;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(643));
            LIZ();
            vp.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.13tj
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                        this.a.LIZ();
                    }
                }
            });
        }

        public final void LIZIZ(int i, int i2) {
            LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this.LIZJ;
            View view = lACompilationBaseScrollPresenter.l;
            if (view != null) {
                int width = (this.LIZ.getWidth() - i2) / 2;
                this.LIZ.setPadding(i2, 0, i2, 0);
                view.getLayoutParams().height = i;
                ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i2 * 3;
                }
                this.LIZ.requestLayout();
                RecyclerView recyclerViewLIZJ = C0YTW.LIZJ(this.LIZ);
                if (recyclerViewLIZJ == null) {
                    return;
                }
                this.LIZ.setTouchDelegate(new C836750WlK(new Rect(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight()), recyclerViewLIZJ));
                DmtLoadingLayout dmtLoadingLayout = lACompilationBaseScrollPresenter.j;
                if (dmtLoadingLayout != null) {
                    ViewGroup.LayoutParams layoutParams2 = dmtLoadingLayout.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = width;
                    }
                    dmtLoadingLayout.requestLayout();
                }
                DmtLoadingLayout dmtLoadingLayout2 = lACompilationBaseScrollPresenter.k;
                if (dmtLoadingLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = dmtLoadingLayout2.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = width;
                    }
                    dmtLoadingLayout2.requestLayout();
                }
            }
        }
    }

    public void o0(float f) {
        this.p = f;
    }

    public InterfaceC20197313tg i0(ViewPager2 vp) {
        Intrinsics.checkNotNullParameter(vp, "vp");
        return new CoverViewPagerSizeAdapter(this, vp);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.08JY] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.13ta] */
    public LACompilationBaseScrollPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10981m = -1;
        this.p = 0.3f;
        this.q = new ViewPager2.PageTransformer() { // from class: X.08JY
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View page, float f) {
                float f2;
                Intrinsics.checkNotNullParameter(page, "page");
                if (f > 0.0f) {
                    f2 = 1.0f - f;
                } else {
                    f2 = f + 1.0f;
                }
                float f3 = (f2 * 0.26f) + 0.74f;
                page.setScaleX(f3);
                page.setScaleY(f3);
                page.setPivotX(page.getWidth() / 2.0f);
                page.setPivotY(page.getHeight() / 2.0f);
                page.setAlpha(this.LIZ.m0() + ((1 - this.LIZ.m0()) * (1.0f - Math.min(Math.abs(f), 1.0f))));
            }
        };
        this.f10982t = new InterfaceC20197413th() { // from class: X.13ta
            @Override // X.InterfaceC20197413th
            public final void LIZ() {
                ListenFeedCompilationItem listenFeedCompilationItem;
                CompilationFlow compilationFlow;
                LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this.LIZ;
                lACompilationBaseScrollPresenter.f10981m = 0;
                C20140813kZ c20140813kZ = lACompilationBaseScrollPresenter.b;
                if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null) {
                    compilationFlow.sl1(null);
                }
            }

            @Override // X.InterfaceC20197413th
            public final void LIZIZ() {
                ListenFeedCompilationItem listenFeedCompilationItem;
                CompilationFlow compilationFlow;
                LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this.LIZ;
                lACompilationBaseScrollPresenter.f10981m = 1;
                C20140813kZ c20140813kZ = lACompilationBaseScrollPresenter.b;
                if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null && (compilationFlow = listenFeedCompilationItem.i) != null) {
                    compilationFlow.rl1(null);
                }
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 175));
        this.v = new AObjectS177S0100000_40(this, 63);
        this.w = new AObjectS177S0100000_40(this, 62);
    }

    public final void e0(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        int i2 = this.f10981m;
        if (i2 != 0) {
            if (i2 != 1) {
                DmtLoadingLayout dmtLoadingLayout = this.k;
                if (dmtLoadingLayout != null) {
                    dmtLoadingLayout.setVisibility(8);
                }
                DmtLoadingLayout dmtLoadingLayout2 = this.j;
                if (dmtLoadingLayout2 != null) {
                    dmtLoadingLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            DmtLoadingLayout dmtLoadingLayout3 = this.j;
            if (dmtLoadingLayout3 == null) {
                return;
            }
            dmtLoadingLayout3.setVisibility(i);
            return;
        }
        DmtLoadingLayout dmtLoadingLayout4 = this.k;
        if (dmtLoadingLayout4 == null) {
            return;
        }
        dmtLoadingLayout4.setVisibility(i);
    }

    public final void p0(View view) {
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight());
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            float f = listenAwemeFragmentVMU.k;
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0YTR, androidx.recyclerview.widget.RecyclerView$Adapter, com.ss.android.ugc.aweme.listen.v2.adpter.LACompilationAdapter] */
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) throws IllegalAccessException, IllegalArgumentException {
        final ViewPager2 viewPager2;
        final ViewPager2 viewPager22;
        long j;
        MutableLiveData<PlayingItemInfo> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        MutableLiveData<PlayingItemInfo> mutableLiveData2;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView recyclerViewLIZJ;
        Object obj;
        RecyclerView recyclerView;
        PagerSnapHelper pagerSnapHelper;
        MixStatisStruct mixStatisStruct;
        RecyclerView.RecycledViewPool recycledViewPool2;
        MutableLiveData<Float> mutableLiveData3;
        if (!(c20140813kZ instanceof ListenFeedCompilationItem)) {
            return;
        }
        final ListenFeedCompilationItem listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ;
        CompilationFlow compilationFlow = listenFeedCompilationItem.i;
        if (compilationFlow != null && ((ArrayList) compilationFlow.nl1()).size() < 2) {
            BaseDataFlowViewModel<T, K> baseDataFlowViewModel = BaseDataFlowViewModel.this;
            if (baseDataFlowViewModel.q || baseDataFlowViewModel.r) {
                compilationFlow.qU(null);
            }
        }
        final Fragment fragment = getFragment();
        if (fragment == null || (viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n34)) == 0 || (viewPager22 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n4s)) == null) {
            return;
        }
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n38);
        if (dmtLoadingLayout != null) {
            this.j = dmtLoadingLayout;
            dmtLoadingLayout.setStartAnimationAfterAttach(true);
            dmtLoadingLayout.setWeakInfoShow(false);
        }
        DmtLoadingLayout dmtLoadingLayout2 = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n37);
        if (dmtLoadingLayout2 != null) {
            this.k = dmtLoadingLayout2;
            dmtLoadingLayout2.setStartAnimationAfterAttach(true);
            dmtLoadingLayout2.setWeakInfoShow(false);
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n3__res_0x7f0a5e39);
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (mutableLiveData3 = listenAwemeFragmentVMU.n) != null) {
            mutableLiveData3.observe(fragment, this.v);
        }
        if (ListenAwemeABKt.LIZ()) {
            d0();
        }
        this.i = viewPager2;
        final RecyclerView recyclerViewLIZJ2 = C0YTW.LIZJ(viewPager2);
        if (recyclerViewLIZJ2 == null) {
            return;
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
        if (listenAwemeFragmentVMU2 != null && (recycledViewPool2 = (RecyclerView.RecycledViewPool) listenAwemeFragmentVMU2.h.getValue()) != null) {
            recyclerViewLIZJ2.setRecycledViewPool(recycledViewPool2);
        }
        C0YTW.LIZ(recyclerViewLIZJ2, new Function4<Integer, Integer, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter$onBind$4$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
                num.intValue();
                num2.intValue();
                num3.intValue();
                num4.intValue();
                recyclerViewLIZJ2.scrollToPosition(viewPager2.getCurrentItem());
                final RecyclerView recyclerView2 = recyclerViewLIZJ2;
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0zOL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView2.requestLayout();
                    }
                });
                return Unit.INSTANCE;
            }
        });
        this.r = i0(viewPager2);
        viewPager2.setOffscreenPageLimit(1);
        ?? r11 = new LACompilationAdapter<C097U>(listenFeedCompilationItem, fragment) { // from class: X.0YTR
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                C097U holder = (C097U) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.j2();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                Aweme aweme;
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.g, i);
                if (orNull == CoverPlaceHolder.FIRST) {
                    return 1;
                }
                if (orNull == CoverPlaceHolder.LAST) {
                    return 2;
                }
                if ((orNull instanceof Aweme) && (aweme = (Aweme) orNull) != null && C0YTS.LIZIZ(aweme)) {
                    return 3;
                }
                return 0;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(listenFeedCompilationItem, fragment);
                Intrinsics.checkNotNullParameter(listenFeedCompilationItem, "item");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C097U holder = (C097U) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Aweme aweme = null;
                if (holder instanceof C0YTP) {
                    C0YTP c0ytp = (C0YTP) holder;
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.g, i);
                    if (orNull instanceof Aweme) {
                        aweme = (Aweme) orNull;
                    }
                    c0ytp.k2(this.e, aweme);
                    return;
                }
                if (holder instanceof C097T) {
                    C097T c097t = (C097T) holder;
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.g, i);
                    if (orNull2 instanceof Aweme) {
                        aweme = (Aweme) orNull2;
                    }
                    c097t.bind(aweme);
                    return;
                }
                if (!(holder instanceof C832910Wf8)) {
                    return;
                }
                C832910Wf8 c832910Wf8 = (C832910Wf8) holder;
                Fragment f = this.e;
                c832910Wf8.getClass();
                Intrinsics.checkNotNullParameter(f, "f");
                c832910Wf8.c = f;
                if (!f.isAdded()) {
                    return;
                }
                ((C0YTX) new ViewModelProvider(f).get(C0YTX.class)).b.observeForever(c832910Wf8.d);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21b1, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C097T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21b1, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C0YTP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0YTQ
                        public final LACoverContainer g;

                        @Override // X.C0YTP
                        public final void m2() {
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "v");
                            LACoverContainer lACoverContainer = (LACoverContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n35);
                            lACoverContainer.setExpectedContentRatio(Float.valueOf(0.75f));
                            this.g = lACoverContainer;
                        }

                        @Override // X.C0YTP
                        public final void k2(Fragment f, Aweme aweme) {
                            Video video;
                            float fCoerceAtLeast;
                            View view;
                            View view2;
                            Intrinsics.checkNotNullParameter(f, "f");
                            super.k2(f, aweme);
                            if (aweme != null && (video = aweme.getVideo()) != null) {
                                int width = video.getWidth();
                                Video video2 = aweme.getVideo();
                                if (video2 != null) {
                                    int height = video2.getHeight();
                                    if (width < height) {
                                        fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(width / height, 0.75f);
                                    } else {
                                        fCoerceAtLeast = width / height;
                                    }
                                    LACoverContainer lACoverContainer = this.g;
                                    if (lACoverContainer != null) {
                                        lACoverContainer.setExpectedContentRatio(Float.valueOf(fCoerceAtLeast));
                                    }
                                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
                                    if (videoSurfaceHolderImpl != null && (view = videoSurfaceHolderImpl.getView()) != null) {
                                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                        if (layoutParams != null) {
                                            layoutParams.width = -1;
                                            layoutParams.height = -1;
                                        }
                                        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.c;
                                        if (videoSurfaceHolderImpl2 != null && (view2 = videoSurfaceHolderImpl2.getView()) != null && width < height && width / height < 0.75f) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view2.getViewTreeObserver(), new ViewTreeObserverOnPreDrawListenerC540960L3j(view2, width, height));
                                        }
                                        view.requestLayout();
                                    }
                                }
                            }
                        }
                    };
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21b3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C832910Wf8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }
        };
        MixStruct mixInfo = listenFeedCompilationItem.f10978m.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            j = mixStatisStruct.currentEpisode;
        } else {
            j = -1;
        }
        this.s = r11;
        viewPager2.setAdapter(r11);
        Integer numValueOf = Integer.valueOf(r11.LLLLIL(j));
        if (numValueOf.intValue() >= 0) {
            viewPager2.setCurrentItem(numValueOf.intValue(), false);
        }
        viewPager2.setPageTransformer(k0());
        C2203921B7j.LIZ(recyclerViewLIZJ2, this);
        recyclerViewLIZJ2.setOverScrollMode(2);
        recyclerViewLIZJ2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.13tb
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                MutableLiveData<Integer> mutableLiveData4;
                MutableLiveData<Integer> mutableLiveData5;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            viewPager22.endFakeDrag();
                            return;
                        }
                        return;
                    }
                    viewPager22.beginFakeDrag();
                    LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this;
                    lACompilationBaseScrollPresenter.f10981m = -1;
                    C0YTX c0ytx = (C0YTX) lACompilationBaseScrollPresenter.u.getValue();
                    if (c0ytx != null && (mutableLiveData5 = c0ytx.b) != null) {
                        mutableLiveData5.setValue(Integer.valueOf(this.f10981m));
                    }
                    this.e0(false);
                    return;
                }
                viewPager22.endFakeDrag();
                if (viewPager22.getCurrentItem() != viewPager2.getCurrentItem()) {
                    viewPager22.setCurrentItem(viewPager2.getCurrentItem(), false);
                }
                C0YTX c0ytx2 = (C0YTX) this.u.getValue();
                if (c0ytx2 != null && (mutableLiveData4 = c0ytx2.b) != null) {
                    mutableLiveData4.setValue(Integer.valueOf(this.f10981m));
                }
                this.e0(true);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Integer numValueOf2 = Integer.valueOf(recyclerViewLIZJ2.getWidth());
                if (numValueOf2.intValue() > 0) {
                    float fIntValue = numValueOf2.intValue();
                    viewPager22.fakeDragBy(((-i) * r2.getWidth()) / fIntValue);
                }
            }
        });
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.13tc
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                long j2;
                MixStruct mixInfo2;
                MixStatisStruct mixStatisStruct2;
                C0YTR c0ytr = this.a.s;
                if (c0ytr != null) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(c0ytr.g, i);
                    if (orNull != null && (orNull instanceof Aweme) && (mixInfo2 = ((Aweme) orNull).getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
                        j2 = mixStatisStruct2.currentEpisode;
                    } else {
                        j2 = -1;
                    }
                    Long lValueOf = Long.valueOf(j2);
                    if (lValueOf.longValue() > 0) {
                        LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = this.a;
                        lACompilationBaseScrollPresenter.n0(lValueOf.longValue(), true);
                        lACompilationBaseScrollPresenter.f0();
                    }
                }
            }
        });
        C0YTR c0ytr = this.s;
        if (c0ytr != null) {
            ListenAwemeViewPagerSnapHelper listenAwemeViewPagerSnapHelper = new ListenAwemeViewPagerSnapHelper(viewPager2, c0ytr, this.f10982t);
            try {
                Lazy<Field> lazy = ListenAwemeViewPagerSnapHelper.LIZLLL;
                Field value = lazy.getValue();
                if (value != null) {
                    obj = value.get(listenAwemeViewPagerSnapHelper.LIZ);
                } else {
                    obj = null;
                }
                if ((obj instanceof PagerSnapHelper) && (pagerSnapHelper = (PagerSnapHelper) obj) != null) {
                    pagerSnapHelper.attachToRecyclerView(null);
                }
                Field value2 = lazy.getValue();
                if (value2 != null) {
                    value2.set(listenAwemeViewPagerSnapHelper.LIZ, listenAwemeViewPagerSnapHelper);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(listenAwemeViewPagerSnapHelper.LIZ, 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    listenAwemeViewPagerSnapHelper.attachToRecyclerView(recyclerView);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.uti.lis16", "injtvpag1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU3 = U();
        if (listenAwemeFragmentVMU3 != null && (recycledViewPool = (RecyclerView.RecycledViewPool) listenAwemeFragmentVMU3.i.getValue()) != null && (recyclerViewLIZJ = C0YTW.LIZJ(viewPager22)) != null) {
            recyclerViewLIZJ.setRecycledViewPool(recycledViewPool);
        }
        viewPager22.setPageTransformer(new C20199013tx(viewPager22));
        viewPager22.setUserInputEnabled(false);
        viewPager22.setAdapter(new LACompilationAdapter<C097V>(listenFeedCompilationItem, fragment) { // from class: X.0917
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                return CollectionsKt___CollectionsKt.getOrNull(this.g, i) instanceof CoverPlaceHolder ? 1 : 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                AnonymousClass0916 anonymousClass0916;
                AppCompatImageView appCompatImageView;
                C097V holder = (C097V) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((holder instanceof AnonymousClass0916) && (anonymousClass0916 = (AnonymousClass0916) holder) != null) {
                    Job job = JobKt.getJob(anonymousClass0916.b);
                    if (job.isActive()) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    View view = anonymousClass0916.itemView;
                    if ((view instanceof DuxImageView) && (appCompatImageView = (AppCompatImageView) view) != null) {
                        appCompatImageView.setImageDrawable(null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(listenFeedCompilationItem, fragment);
                Intrinsics.checkNotNullParameter(listenFeedCompilationItem, "item");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new RecyclerView.LayoutParams(-1, -1));
                duxImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                if (i == 0) {
                    return new AnonymousClass0916(duxImageView);
                }
                return new C097V(duxImageView);
            }

            /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2] */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                final AnonymousClass0916 anonymousClass0916;
                Aweme aweme;
                Video video;
                UrlModel cover;
                C097V holder = (C097V) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((holder instanceof AnonymousClass0916) && (anonymousClass0916 = (AnonymousClass0916) holder) != null) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.g, i);
                    if (orNull instanceof Aweme) {
                        aweme = (Aweme) orNull;
                    } else {
                        aweme = null;
                    }
                    Job job = JobKt.getJob(anonymousClass0916.b);
                    if (!job.isActive()) {
                        job = null;
                    }
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    anonymousClass0916.b = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
                    anonymousClass0916.c = new AnonymousClass0914() { // from class: com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            DuxImageView duxImageView;
                            if (bitmap == null) {
                                return;
                            }
                            AnonymousClass0916 anonymousClass09162 = anonymousClass0916;
                            View view = anonymousClass09162.itemView;
                            if (!(view instanceof DuxImageView) || (duxImageView = (DuxImageView) view) == null) {
                                return;
                            }
                            BuildersKt__Builders_commonKt.launch$default(anonymousClass09162, null, null, new LACompilationGaussVH$bind$2$onCompleted$1(bitmap, duxImageView, null), 3, null);
                        }
                    };
                    if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(cover.getUri(), cover.getUrlList()));
                        lightenImageRequestBuilderLoad.with(anonymousClass0916.itemView.getContext());
                        lightenImageRequestBuilderLoad.loadBitmap(anonymousClass0916.c);
                    }
                }
            }
        });
        viewPager22.setOffscreenPageLimit(1);
        viewPager22.setCurrentItem(viewPager2.getCurrentItem());
        CompilationFlow compilationFlow2 = listenFeedCompilationItem.i;
        if (compilationFlow2 != null) {
            compilationFlow2.ol1().observe(fragment, new C2279508pi(new ALambdaS513S0200000_40(viewPager2, viewPager22, 34)));
            BaseDataFlowViewModel.this.f.observe(fragment, new C2279508pi(new ALambdaS924S0100000_40(this, 164)));
            BaseDataFlowViewModel.this.e.observe(fragment, new C2279508pi(new ALambdaS924S0100000_40(this, 165)));
        }
        if (BgPlayWithHaveCopyrightConfig.LIZ()) {
            ListenAwemeFragmentVM listenAwemeFragmentVMU4 = U();
            if (listenAwemeFragmentVMU4 != null && (mutableLiveData2 = listenAwemeFragmentVMU4.f) != null) {
                mutableLiveData2.observeForever(this.w);
            }
        } else {
            ListenAwemeFragmentVM listenAwemeFragmentVMU5 = U();
            if (listenAwemeFragmentVMU5 != null && (mutableLiveData = listenAwemeFragmentVMU5.f) != null) {
                mutableLiveData.observe(fragment, new C2279508pi(new ALambdaS513S0200000_40(c20140813kZ, this, 35)));
            }
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU6 = U();
        if (listenAwemeFragmentVMU6 != null && (nextLiveData = listenAwemeFragmentVMU6.g) != null) {
            nextLiveData.observe(fragment, new C2279508pi(new ALambdaS924S0100000_40(this, 166)));
        }
    }

    public final void n0(long j, boolean z) {
        ListenFeedCompilationItem listenFeedCompilationItem;
        Integer numValueOf;
        int iIntValue;
        C1355390lGY c1355390lGYV;
        MutableLiveData<Boolean> mutableLiveData;
        PlayMethod playMethod;
        C20140813kZ c20140813kZ = this.b;
        if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null) {
            long j2 = listenFeedCompilationItem.k;
            long j3 = j - j2;
            if (j != j2) {
                listenFeedCompilationItem.LIZJ(j);
            }
            if (z && (c1355390lGYV = V()) != null && (mutableLiveData = c1355390lGYV.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                if (j3 < 0) {
                    playMethod = PlayMethod.COMPILATION_SLIDE_LEFT;
                } else if (j3 > 0) {
                    playMethod = PlayMethod.COMPILATION_SLIDE_RIGHT;
                } else {
                    playMethod = PlayMethod.SLIDE;
                }
                ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
                if (listenAwemeNewPlayerX != null) {
                    listenAwemeNewPlayerX.LJJIFFI(new C20139313kK(listenFeedCompilationItem, playMethod, false));
                }
            }
            ViewPager2 viewPager2 = this.i;
            if (viewPager2 == null) {
                return;
            }
            C0YTR c0ytr = this.s;
            if (c0ytr != null && (iIntValue = (numValueOf = Integer.valueOf(c0ytr.LLLLIL(j))).intValue()) >= 0 && iIntValue != viewPager2.getCurrentItem()) {
                viewPager2.setCurrentItem(numValueOf.intValue());
            }
            C0YTX c0ytx = (C0YTX) this.u.getValue();
            if (c0ytx != null) {
                Long value = c0ytx.a.getValue();
                if (value == null || value.longValue() != j) {
                    c0ytx.a.setValue(Long.valueOf(j));
                }
            }
        }
    }
}
