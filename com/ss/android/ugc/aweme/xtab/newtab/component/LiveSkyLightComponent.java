package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC931660aF7;
import X.AbstractC933230aHe;
import X.AbstractRunnableC939990aSY;
import X.C1621630sBy;
import X.C1690660tzJ;
import X.C374220Ef3;
import X.C384700Evx;
import X.C513360Jxz;
import X.C855730Xaq;
import X.C904480ZTn;
import X.C931490aEq;
import X.C931600aF1;
import X.C931670aF8;
import X.C931680aF9;
import X.C931830aFO;
import X.C931860aFR;
import X.C931970aFc;
import X.C932210aG0;
import X.C932530aGW;
import X.C932890aH6;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC931710aFC;
import X.InterfaceC931810aFM;
import X.InterfaceC931920aFX;
import X.InterfaceC932330aGC;
import X.RunnableC931740aFF;
import Y.AObjectS160S0100000_22;
import Y.ASListenerS13S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSkyLightTopLabelSetting;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.LiveTabCommonLayoutManager;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightAnimHelper;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveSkylightLiveStateHelper;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui.LiveTabCommonRecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes16.dex */
public final class LiveSkyLightComponent extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public FrameLayout e;
    public LiveTabCommonRecyclerView f;
    public C931670aF8 g;
    public LiveTabCommonLayoutManager h;
    public final C931680aF9 i;
    public final List<C931600aF1> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C931830aFO f13748m;
    public FrameLayout n;
    public C931860aFR o;
    public FrameLayout p;
    public DuxTextView q;
    public DuxTextView r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13749t;
    public final C384700Evx u;
    public boolean v;

    public final LiveSkylightLiveStateHelper LJIJ() {
        return (LiveSkylightLiveStateHelper) this.s.getValue();
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        this.l = true;
        LiveMainTabSkyLightAnimHelper.LIZIZ();
        LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
        if (liveSkylightLiveStateHelperLJIJ != null) {
            liveSkylightLiveStateHelperLJIJ.LIZLLL();
        }
    }

    public final void LJIJJ() {
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (!this.f13749t) {
            return;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (C932210aG0.LIZIZ(zBooleanValue)) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            HashMap map = new HashMap();
            map.put("module_name", "my_program_live_cover");
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_show", map);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        ((ArrayList) this.i.LIZ).clear();
        C931830aFO c931830aFO = this.f13748m;
        if (c931830aFO != null) {
            c931830aFO.dispose();
        }
        LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
        if (liveSkylightLiveStateHelperLJIJ != null) {
            liveSkylightLiveStateHelperLJIJ.LIZLLL();
            ((ArrayList) liveSkylightLiveStateHelperLJIJ.LJIIIIZZ).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0aFt] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0aDI, X.0aFO, com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider, java.lang.Object] */
    public final void LJIL() {
        final LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        if (LiveTabPerformanceOptSetting.LIZ(32) && (liveTabCommonRecyclerView = this.f) != null && this.g != null && this.f13748m == null) {
            Intrinsics.checkNotNull(liveTabCommonRecyclerView);
            final C931670aF8 adapter = this.g;
            Intrinsics.checkNotNull(adapter);
            int iLIZLLL = LiveTabPerformanceOptSetting.LIZIZ().LIZLLL();
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            liveTabCommonRecyclerView.getRecycledViewPool().setMaxRecycledViews(1, iLIZLLL);
            final ?? r0 = new InterfaceC932330aGC() { // from class: X.0aFt
                @Override // X.InterfaceC932330aGC
                public final RecyclerView.ViewHolder LIZ(int i) {
                    if (1 == i) {
                        return adapter.createViewHolder(liveTabCommonRecyclerView, i);
                    }
                    return null;
                }

                @Override // X.InterfaceC932330aGC
                public final void LIZIZ(int i, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRelease, type:");
                    sb.append(i);
                    sb.append(", viewHolder:");
                    sb.append(viewHolder);
                    C932530aGW.LIZ("LiveTabMultiTabViewHolderProvider", StringBuilderCache.release(sb));
                    liveTabCommonRecyclerView.getRecycledViewPool().putRecycledView(viewHolder);
                }
            };
            ?? r3 = new AbsLiveTabViewHolderPreloadProvider(r0) { // from class: X.0aFO
                @Override // X.InterfaceC930530aDI
                public final String LLJLLIL() {
                    return "LiveTabSkyLightViewHolderProvider";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r0);
                    Intrinsics.checkNotNullParameter(r0, "preloadHelper");
                }
            };
            r3.LIZIZ(new C931970aFc(1, iLIZLLL));
            this.f13748m = r3;
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreloadProvider ");
            sb.append((Object) r3);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            C931670aF8 c931670aF8 = this.g;
            if (c931670aF8 != null) {
                c931670aF8.e = r3;
            }
            r3.LIZ();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (C932210aG0.LIZLLL() && this.l) {
            this.l = false;
            MainThreadPostUtils.LIZIZ(new RunnableC931740aFF(this));
            LJIJJLI(false);
            LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
            if (liveSkylightLiveStateHelperLJIJ != null && (liveTabFeedCommonViewModelLIZ = liveSkylightLiveStateHelperLJIJ.LIZ.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                liveSkylightLiveStateHelperLJIJ.LIZJ();
                C932530aGW.LIZIZ(liveSkylightLiveStateHelperLJIJ.LIZIZ, "start probe on resume");
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        this.l = true;
        LiveMainTabSkyLightAnimHelper.LIZIZ();
        LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
        if (liveSkylightLiveStateHelperLJIJ != null) {
            liveSkylightLiveStateHelperLJIJ.LIZLLL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSkyLightComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "LiveSkyLightComponent";
        C931680aF9 c931680aF9 = new C931680aF9();
        c931680aF9.LIZIZ(new InterfaceC931710aFC() { // from class: X.0aEz
            @Override // X.InterfaceC931710aFC
            public final void priority() {
            }

            @Override // X.InterfaceC931710aFC
            public final LiveSkyLightBizType LLJLLIL() {
                return LiveSkyLightBizType.LIVING;
            }

            @Override // X.InterfaceC931710aFC
            public final AbstractC931660aF7 LIZ(int i, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C931540aEv.n;
                return C931560aEx.LIZ(parent);
            }
        });
        c931680aF9.LIZIZ(new InterfaceC931710aFC() { // from class: X.0aEy
            @Override // X.InterfaceC931710aFC
            public final void priority() {
            }

            @Override // X.InterfaceC931710aFC
            public final LiveSkyLightBizType LLJLLIL() {
                return LiveSkyLightBizType.FAKE;
            }

            @Override // X.InterfaceC931710aFC
            public final AbstractC931660aF7 LIZ(int i, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C931540aEv.n;
                C931540aEv c931540aEvLIZ = C931560aEx.LIZ(parent);
                c931540aEvLIZ.itemView.setVisibility(4);
                return c931540aEvLIZ;
            }
        });
        c931680aF9.LIZIZ(new InterfaceC931710aFC() { // from class: X.0aEu
            @Override // X.InterfaceC931710aFC
            public final void priority() {
            }

            @Override // X.InterfaceC931710aFC
            public final LiveSkyLightBizType LLJLLIL() {
                return LiveSkyLightBizType.HISTORY_RECORD;
            }

            @Override // X.InterfaceC931710aFC
            public final AbstractC931660aF7 LIZ(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C931490aEq.f;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d23a7, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C931490aEq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        this.i = c931680aF9;
        this.j = new ArrayList();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 810));
        this.u = (C384700Evx) LiveTabSkyLightTopLabelSetting.LIZIZ.getValue();
        this.v = C855730Xaq.LIZJ.LIZ(0, "key_view_live_history_permission") == 1;
    }

    public final void LJIJI(C932890aH6 c932890aH6) {
        String strLIZ;
        if (this.u.LIZJ() && c932890aH6 != null) {
            UIUtils.setViewVisibility(this.p, 0);
            DuxTextView duxTextView = this.q;
            if (duxTextView != null) {
                List<FeedItem> list = c932890aH6.LIZ;
                if (list != null && list.isEmpty()) {
                    duxTextView.setTypeface(duxTextView.getTypeface(), 0);
                } else {
                    duxTextView.setTypeface(duxTextView.getTypeface(), 1);
                }
            }
            DuxTextView duxTextView2 = this.q;
            if (duxTextView2 != null) {
                List<FeedItem> list2 = c932890aH6.LIZ;
                if (list2 != null && list2.isEmpty()) {
                    strLIZ = this.u.LIZIZ();
                } else if (C855730Xaq.LIZJ.LIZ(0, "key_view_live_history_permission") == 1) {
                    strLIZ = this.u.LIZLLL();
                } else {
                    strLIZ = this.u.LIZ();
                }
                duxTextView2.setText(strLIZ);
            }
            C933440aHz c933440aHzLIZJ = LIZJ();
            if (c933440aHzLIZJ != null) {
                c933440aHzLIZJ.withState(new ALambdaS495S0200000_22(this, c932890aH6, NitaOptAB.OPEN_ALL));
            }
        }
    }

    public final void LJIJJLI(boolean z) {
        int iFindFirstVisibleItemPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager = this.h;
        int iFindLastVisibleItemPosition = -1;
        if (liveTabCommonLayoutManager != null) {
            iFindFirstVisibleItemPosition = liveTabCommonLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.h;
        if (liveTabCommonLayoutManager2 != null) {
            iFindLastVisibleItemPosition = liveTabCommonLayoutManager2.findLastVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.f;
            if (liveTabCommonRecyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = liveTabCommonRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((z || !(viewHolderFindViewHolderForAdapterPosition instanceof C931490aEq)) && (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC931660aF7)) {
                ((AbstractC931660aF7) viewHolderFindViewHolderForAdapterPosition).onCellShow();
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.l) {
            boolean z = false;
            this.l = false;
            MainThreadPostUtils.LIZIZ(new RunnableC931740aFF(this));
            LJIJJLI(true);
            LJIJJ();
            LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
            if (liveSkylightLiveStateHelperLJIJ != null && (liveTabFeedCommonViewModelLIZ = liveSkylightLiveStateHelperLJIJ.LIZ.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                liveSkylightLiveStateHelperLJIJ.LIZJ();
                C932530aGW.LIZIZ(liveSkylightLiveStateHelperLJIJ.LIZIZ, "start probe on handleResumeP");
            }
            if (c1690660tzJ != null) {
                if ((c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) && this.u.LIZJ()) {
                    if (C855730Xaq.LIZJ.LIZ(0, "key_view_live_history_permission") == 1) {
                        z = true;
                    }
                    if (z != this.v) {
                        this.v = z;
                        C933440aHz c933440aHzLIZJ = LIZJ();
                        if (c933440aHzLIZJ != null) {
                            c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this, 709));
                        }
                    }
                    if (this.u.LIZJ()) {
                        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                        LiveChannelLogger.LJIIIIZZ("my_history_live_top");
                    }
                }
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) throws Throwable {
        LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        Context context;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        LiveData liveData;
        InterfaceC931810aFM interfaceC931810aFM;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        C904480ZTn<Boolean> c904480ZTn;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_4_res_0x7f0a65ea);
        this.e = frameLayout3;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout3.getContext()), R.layout.__res_0x7f0d23a5, frameLayout3, true);
        }
        FrameLayout frameLayout4 = this.e;
        if (frameLayout4 != null && (liveTabCommonRecyclerView = (LiveTabCommonRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.o_5_res_0x7f0a65eb)) != null) {
            liveTabCommonRecyclerView.setCommonVM(LIZLLL());
        } else {
            liveTabCommonRecyclerView = null;
        }
        this.f = liveTabCommonRecyclerView;
        LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = LJIJ();
        if (liveSkylightLiveStateHelperLJIJ != null) {
            liveSkylightLiveStateHelperLJIJ.LJFF = this.f;
        }
        this.g = new C931670aF8(this.c, this.i);
        LiveTabCommonRecyclerView liveTabCommonRecyclerView2 = this.f;
        if (liveTabCommonRecyclerView2 == null || (context = liveTabCommonRecyclerView2.getContext()) == null) {
            context = view.getContext();
        }
        this.h = new LiveTabCommonLayoutManager(context);
        LiveTabCommonRecyclerView liveTabCommonRecyclerView3 = this.f;
        if (liveTabCommonRecyclerView3 != null) {
            liveTabCommonRecyclerView3.setAdapter(this.g);
            liveTabCommonRecyclerView3.setLayoutManager(this.h);
            liveTabCommonRecyclerView3.setHorizontalFadingEdgeEnabled(true);
            liveTabCommonRecyclerView3.setFadingEdgeLength(C1621630sBy.LIZJ(10.0f));
        }
        FrameLayout frameLayout5 = this.e;
        if (frameLayout5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.a23);
        } else {
            frameLayout = null;
        }
        this.n = frameLayout;
        FrameLayout frameLayout6 = this.e;
        if (frameLayout6 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id._0vi_res_0x7f0aaed9);
        } else {
            frameLayout2 = null;
        }
        this.p = frameLayout2;
        FrameLayout frameLayout7 = this.e;
        if (frameLayout7 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout7, R.id.sh4);
        } else {
            duxTextView = null;
        }
        this.q = duxTextView;
        FrameLayout frameLayout8 = this.e;
        if (frameLayout8 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout8, R.id.history_record_title_tv);
        } else {
            duxTextView2 = null;
        }
        this.r = duxTextView2;
        if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LJ()) {
            LJIL();
        } else {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (liveData = (LiveData) liveTabFeedCommonViewModelLIZLLL2.B.getValue()) != null && (interfaceC931810aFM = (InterfaceC931810aFM) liveData.getValue()) != null) {
                interfaceC931810aFM.LIZ(new AbstractRunnableC939990aSY() { // from class: X.0aFK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.d.LJIL();
                    }

                    {
                        super("paster");
                    }
                });
            }
        }
        LiveTabCommonRecyclerView liveTabCommonRecyclerView4 = this.f;
        if (liveTabCommonRecyclerView4 != null) {
            liveTabCommonRecyclerView4.addOnScrollListener(new ASListenerS13S0100000_22(this, 3));
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent$observeData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJII;
                }
            }, new LiveSkyLightComponent$observeData$2(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIILIIL;
                }
            }, new LiveSkyLightComponent$observeData$4(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.e) != null) {
            mutableLiveData.observe(LJ(), new AObjectS160S0100000_22(this, 260));
        }
        LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ2 = LJIJ();
        if (liveSkylightLiveStateHelperLJIJ2 != null) {
            liveSkylightLiveStateHelperLJIJ2.LIZIZ();
        }
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LJI() && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (c904480ZTn = liveTabFeedCommonViewModelLIZLLL.d) != null) {
            c904480ZTn.observe(LJ(), new C513360Jxz(new ALambdaS906S0100000_22(this, 710)));
        }
    }
}
