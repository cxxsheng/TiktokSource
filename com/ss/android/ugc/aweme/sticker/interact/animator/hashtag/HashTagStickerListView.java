package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.C08NF;
import X.C0R63;
import X.C0R66;
import X.C0U3A;
import X.C0U3B;
import X.C0U3E;
import X.C0U3G;
import X.C0U3H;
import X.C0U3I;
import X.C0U4F;
import X.C0U4G;
import X.C0U4K;
import X.C0XNL;
import X.C2268221DjV;
import X.C287920BAd;
import X.C738400Sr5;
import X.C770080U2p;
import X.InterfaceC1333920khv;
import X.InterfaceC742220SxF;
import X.InterfaceC744820T3l;
import X.InterfaceC769990U2g;
import X.InterfaceC770090U2q;
import X.InterfaceC770130U2u;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public final class HashTagStickerListView extends FrameLayout implements InterfaceC1333920khv, Observer<AVRecommendHashTagResponse> {
    public StyleRecyclerView a;
    public C287920BAd b;
    public C0U3I c;
    public Function0<? extends C738400Sr5> d;
    public boolean e;
    public boolean f;
    public final List<C0U4F> g;
    public C0U3E<? super C0U4F> h;
    public InterfaceC742220SxF<? super C0U4F> i;
    public InterfaceC744820T3l j;
    public C0U3G k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12779m;
    public InterfaceC770130U2u n;
    public Function0<C0U3A> o;
    public C0U3B p;

    public final C0U3G getOnHashTagCanShowListener() {
        return this.k;
    }

    public final InterfaceC744820T3l getOnHashTagTitleShowListener() {
        return this.j;
    }

    public final boolean getUseDarkStyle() {
        return this.l;
    }

    private final InterfaceC770090U2q getRecommendHashTagViewModel() {
        return (InterfaceC770090U2q) this.f12779m.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZJ()) {
            LIZIZ();
        }
    }

    private final C738400Sr5 getSearchParams() {
        C738400Sr5 c738400Sr5Invoke;
        Function0<? extends C738400Sr5> function0 = this.d;
        if (function0 != null && (c738400Sr5Invoke = function0.invoke()) != null) {
            c738400Sr5Invoke.LJFF = 2;
            return c738400Sr5Invoke;
        }
        return null;
    }

    @Override // X.InterfaceC1333920khv
    public final void LLIIIILZ() {
        StyleRecyclerView styleRecyclerView = this.a;
        if (styleRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
            styleRecyclerView = null;
        }
        styleRecyclerView.scrollToPosition(0);
        this.f = false;
        LIZ(0);
    }

    public final void LIZIZ() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        MutableLiveData<AVRecommendHashTagResponse> mutableLiveData = ((C770080U2p) C0R63.LIZ(this, fragmentActivity, null).get(C770080U2p.class)).a;
        Intrinsics.checkNotNullParameter(fragmentActivity, "default");
        mutableLiveData.observe(C0R66.LIZLLL(this, fragmentActivity), this);
    }

    public final void setCommonMobParams(Function0<C0U3A> function0) {
        this.o = function0;
    }

    public final void setOnHashTagCanShowListener(C0U3G c0u3g) {
        this.k = c0u3g;
    }

    public final void setOnHashTagItemClickListener(C0U3E<? super C0U4F> c0u3e) {
        this.h = c0u3e;
    }

    public final void setOnHashTagItemShowClickListener(InterfaceC742220SxF<? super C0U4F> interfaceC742220SxF) {
        this.i = interfaceC742220SxF;
    }

    public final void setOnHashTagTitleShowListener(InterfaceC744820T3l interfaceC744820T3l) {
        this.j = interfaceC744820T3l;
    }

    public final void setUseDarkStyle(boolean z) {
        this.l = z;
    }

    @Override // X.InterfaceC1333920khv
    public final void Ab(Exception exc) {
        LIZ(1);
    }

    public final void LIZJ(String str) {
        C0U3B c0u3b = this.p;
        if (c0u3b != null && (!c0u3b.LIZJ ? TextUtils.equals(c0u3b.LIZIZ, str) : str == null)) {
            CreativeMonitorExperiment.LJII("tool_performance_text_sticker_recommend_hash_tag_load_duration", new ALambdaS32S0200100_18(SystemClock.elapsedRealtime(), c0u3b, this, 3));
        }
        this.p = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.HashTagStickerListView", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_HashTagStickerListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1333920khv
    public final void Bb(AVSearchChallengeList aVSearchChallengeList) {
        List<C0U4G> items;
        if (aVSearchChallengeList != null) {
            CreativeMonitorExperiment.LJII("search_tag", new ALambdaS135S1100000_9(aVSearchChallengeList.getKeyword(), aVSearchChallengeList.logPb, 48));
        }
        StyleRecyclerView styleRecyclerView = null;
        if (aVSearchChallengeList != null) {
            items = aVSearchChallengeList.getItems();
        } else {
            items = null;
        }
        ((ArrayList) this.g).clear();
        if (items != null && !items.isEmpty()) {
            int size = items.size();
            for (int i = 0; i < size; i++) {
                C0U4G c0u4g = items.get(i);
                List<C0U4F> list = this.g;
                C0U4F c0u4fLIZ = C0U4F.LIZ(c0u4g, false);
                Intrinsics.checkNotNullExpressionValue(c0u4fLIZ, "wrap(...)");
                ((ArrayList) list).add(c0u4fLIZ);
            }
            this.f = true;
            LIZ(3);
        } else {
            LIZ(2);
        }
        StyleRecyclerView styleRecyclerView2 = this.a;
        if (styleRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
        } else {
            styleRecyclerView = styleRecyclerView2;
        }
        styleRecyclerView.scrollToPosition(0);
        if (aVSearchChallengeList != null) {
            LIZJ(aVSearchChallengeList.getKeyword());
        }
    }

    public final void LIZLLL(String str) {
        boolean z;
        if (!this.e) {
            return;
        }
        LLIIIILZ();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC770130U2u interfaceC770130U2u = null;
        if (z) {
            C738400Sr5 searchParams = getSearchParams();
            if (searchParams != null) {
                this.p = new C0U3B(SystemClock.elapsedRealtime(), null);
                InterfaceC770090U2q recommendHashTagViewModel = getRecommendHashTagViewModel();
                if (recommendHashTagViewModel != null) {
                    recommendHashTagViewModel.bb(searchParams);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC770130U2u interfaceC770130U2u2 = this.n;
        if (interfaceC770130U2u2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeSearchPresenter");
        } else {
            interfaceC770130U2u = interfaceC770130U2u2;
        }
        interfaceC770130U2u.LIZ(str, "challenge_create");
        this.p = new C0U3B(SystemClock.elapsedRealtime(), str);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        AVRecommendHashTagResponse aVRecommendHashTagResponseQh;
        if (getContext() != null) {
            if (obj != null) {
                InterfaceC770090U2q recommendHashTagViewModel = getRecommendHashTagViewModel();
                if (recommendHashTagViewModel != null) {
                    aVRecommendHashTagResponseQh = recommendHashTagViewModel.Qh();
                } else {
                    aVRecommendHashTagResponseQh = null;
                }
                if (aVRecommendHashTagResponseQh == null) {
                    LIZ(1);
                    return;
                }
                List<C0U4F> listLIZ = C0U4K.LIZ(aVRecommendHashTagResponseQh);
                if (listLIZ.isEmpty()) {
                    LIZ(2);
                } else {
                    ((ArrayList) this.g).clear();
                    ((ArrayList) this.g).addAll(listLIZ);
                    C0U3I c0u3i = this.c;
                    if (c0u3i == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
                        c0u3i = null;
                    }
                    c0u3i.notifyDataSetChanged();
                    this.f = true;
                    LIZ(3);
                    StyleRecyclerView styleRecyclerView = this.a;
                    if (styleRecyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                        styleRecyclerView = null;
                    }
                    styleRecyclerView.scrollToPosition(0);
                }
            }
            LIZJ(null);
        }
    }

    public final void LIZ(int i) {
        C0U3I c0u3i = this.c;
        RecyclerView.Adapter adapter = null;
        if (c0u3i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
            c0u3i = null;
        }
        c0u3i.d = this.l;
        C287920BAd c287920BAd = this.b;
        if (c287920BAd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
            c287920BAd = null;
        }
        c287920BAd.a = this.l;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StyleRecyclerView styleRecyclerView = this.a;
                        if (styleRecyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                            styleRecyclerView = null;
                        }
                        RecyclerView.Adapter adapter2 = styleRecyclerView.getAdapter();
                        C0U3I c0u3i2 = this.c;
                        if (c0u3i2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
                            c0u3i2 = null;
                        }
                        if (!Intrinsics.areEqual(adapter2, c0u3i2)) {
                            StyleRecyclerView styleRecyclerView2 = this.a;
                            if (styleRecyclerView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                                styleRecyclerView2 = null;
                            }
                            C0U3I c0u3i3 = this.c;
                            if (c0u3i3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
                            } else {
                                adapter = c0u3i3;
                            }
                            styleRecyclerView2.setAdapter(adapter);
                        }
                        C0U3G c0u3g = this.k;
                        if (c0u3g == null || !c0u3g.LJIIIZ()) {
                            setVisibility(0);
                        }
                        InterfaceC744820T3l interfaceC744820T3l = this.j;
                        if (interfaceC744820T3l != null) {
                            interfaceC744820T3l.onShow(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                StyleRecyclerView styleRecyclerView3 = this.a;
                if (styleRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                    styleRecyclerView3 = null;
                }
                RecyclerView.Adapter adapter3 = styleRecyclerView3.getAdapter();
                C287920BAd c287920BAd2 = this.b;
                if (c287920BAd2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
                    c287920BAd2 = null;
                }
                if (!Intrinsics.areEqual(adapter3, c287920BAd2)) {
                    StyleRecyclerView styleRecyclerView4 = this.a;
                    if (styleRecyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                        styleRecyclerView4 = null;
                    }
                    C287920BAd c287920BAd3 = this.b;
                    if (c287920BAd3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
                    } else {
                        adapter = c287920BAd3;
                    }
                    styleRecyclerView4.setAdapter(adapter);
                }
                setVisibility(4);
                InterfaceC744820T3l interfaceC744820T3l2 = this.j;
                if (interfaceC744820T3l2 == null) {
                    return;
                }
                interfaceC744820T3l2.onShow(false);
                return;
            }
            StyleRecyclerView styleRecyclerView5 = this.a;
            if (styleRecyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                styleRecyclerView5 = null;
            }
            RecyclerView.Adapter adapter4 = styleRecyclerView5.getAdapter();
            C287920BAd c287920BAd4 = this.b;
            if (c287920BAd4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
                c287920BAd4 = null;
            }
            if (!Intrinsics.areEqual(adapter4, c287920BAd4)) {
                StyleRecyclerView styleRecyclerView6 = this.a;
                if (styleRecyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                    styleRecyclerView6 = null;
                }
                C287920BAd c287920BAd5 = this.b;
                if (c287920BAd5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
                } else {
                    adapter = c287920BAd5;
                }
                styleRecyclerView6.setAdapter(adapter);
            }
            setVisibility(4);
            InterfaceC744820T3l interfaceC744820T3l3 = this.j;
            if (interfaceC744820T3l3 == null) {
                return;
            }
            interfaceC744820T3l3.onShow(false);
            return;
        }
        StyleRecyclerView styleRecyclerView7 = this.a;
        if (styleRecyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
            styleRecyclerView7 = null;
        }
        RecyclerView.Adapter adapter5 = styleRecyclerView7.getAdapter();
        C287920BAd c287920BAd6 = this.b;
        if (c287920BAd6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
            c287920BAd6 = null;
        }
        if (!Intrinsics.areEqual(adapter5, c287920BAd6)) {
            StyleRecyclerView styleRecyclerView8 = this.a;
            if (styleRecyclerView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
                styleRecyclerView8 = null;
            }
            C287920BAd c287920BAd7 = this.b;
            if (c287920BAd7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingHashTagAdapter");
            } else {
                adapter = c287920BAd7;
            }
            styleRecyclerView8.setAdapter(adapter);
        }
        C0U3G c0u3g2 = this.k;
        if (c0u3g2 == null || !c0u3g2.LJIIIZ()) {
            setVisibility(0);
        }
        InterfaceC744820T3l interfaceC744820T3l4 = this.j;
        if (interfaceC744820T3l4 == null) {
            return;
        }
        interfaceC744820T3l4.onShow(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0U3D] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0U3C] */
    public HashTagStickerListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        this.f12779m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 334));
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1fa3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ki6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = styleRecyclerView;
        StyleRecyclerView styleRecyclerView2 = null;
        if (styleRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
            styleRecyclerView = null;
        }
        final Context context2 = getContext();
        styleRecyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return this.a.f;
            }
        });
        this.b = new C287920BAd();
        this.c = new C0U3I(arrayList, new C08NF() { // from class: X.0U3C
            @Override // X.C08NF
            public final void LIZ(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                C0U3I c0u3i = this.a.c;
                if (c0u3i == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
                    c0u3i = null;
                }
                C0U4F c0u4f = (C0U4F) CollectionsKt___CollectionsKt.getOrNull(c0u3i.a, i);
                C0U3E<? super C0U4F> c0u3e = this.a.h;
                if (c0u3e != null) {
                    c0u3e.LJJII(view, i, c0u4f);
                }
            }
        }, new C0U3H() { // from class: X.0U3D
            @Override // X.C0U3H
            public final void onItemShow(int i) {
                C0U3I c0u3i = this.LIZ.c;
                if (c0u3i == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHashTagAdapter");
                    c0u3i = null;
                }
                C0U4F c0u4f = (C0U4F) CollectionsKt___CollectionsKt.getOrNull(c0u3i.a, i);
                InterfaceC742220SxF<? super C0U4F> interfaceC742220SxF = this.LIZ.i;
                if (interfaceC742220SxF != null) {
                    interfaceC742220SxF.LIZ(i, c0u4f);
                }
            }
        });
        StyleRecyclerView styleRecyclerView3 = this.a;
        if (styleRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagListView");
        } else {
            styleRecyclerView2 = styleRecyclerView3;
        }
        styleRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rj
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        });
        InterfaceC769990U2g challengeService = C2268221DjV.LIZ().getChallengeService();
        if (challengeService == null) {
            this.e = false;
            setVisibility(8);
        } else {
            this.e = true;
            InterfaceC770130U2u interfaceC770130U2uLIZIZ = challengeService.LIZIZ(this);
            Intrinsics.checkNotNullExpressionValue(interfaceC770130U2uLIZIZ, "createChallengeSearchPresenter(...)");
            this.n = interfaceC770130U2uLIZIZ;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZJ()) {
            LIZIZ();
        }
    }
}
