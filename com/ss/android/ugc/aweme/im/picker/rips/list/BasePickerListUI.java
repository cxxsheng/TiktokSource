package com.ss.android.ugc.aweme.im.picker.rips.list;

import X.C0MQK;
import X.C0MQQ;
import X.C0MQR;
import X.C0MR2;
import X.C0MR6;
import X.C0MR7;
import X.C1363380lTR;
import X.C1748690vUu;
import X.C1841180xu5;
import X.C1841760xv1;
import X.C1841790xv4;
import X.C1842120xvb;
import X.C2192008bb;
import X.C2288408r9;
import X.C572430MQk;
import X.C572460MQn;
import X.C572480MQp;
import X.C572530MQu;
import X.C572540MQv;
import X.C572580MQz;
import X.InterfaceC1334190kiM;
import X.InterfaceC1728110uxi;
import X.InterfaceC2191808bZ;
import X.InterfaceC572390MQg;
import X.InterfaceC572470MQo;
import X.InterfaceC572560MQx;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.rips.container.root.PickerRootUIApi;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.im.picker.rips.list.index.IndexView;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchBarApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public abstract class BasePickerListUI extends RipsUI<BasePickerListLogic, C0MQQ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C0MR7 adapter;
    public final ReadOnlyProperty editApi$delegate;
    public C572580MQz headerDecoration;
    public C572540MQv headerViewCache;
    public TextView indexLetterTv;
    public List<C2192008bb> indexList;
    public IndexView indexView;
    public final C1841180xu5 params;
    public RecyclerView recyclerView;
    public final ReadOnlyProperty rootApi$delegate;
    public DmtStatusView statusView;

    public C572430MQk getPageStyleParams() {
        return null;
    }

    public abstract boolean hasIndexView();

    public abstract boolean hasTopPlace();

    public abstract void initStatusView();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1745;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C0MR7 getAdapter() {
        return this.adapter;
    }

    public final C1841180xu5 getParams() {
        return this.params;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final DmtStatusView getStatusView() {
        return this.statusView;
    }

    private final C572430MQk getStyleParams() {
        return getPageStyleParams();
    }

    private final PickerRootUIApi getRootApi() {
        return (PickerRootUIApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void initCustomStyle() {
        initDialogMargin();
        initDialogRVBg();
        initRVDecoration();
    }

    public final PickerSearchBarApi getEditApi() {
        return (PickerSearchBarApi) this.editApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public boolean hasHeadView() {
        if (this.params.LJIIIIZZ.LIZJ != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0MQQ initialState() {
        return new C0MQQ(0);
    }

    private final void initDialogMargin() {
        RectF rectF;
        C572430MQk styleParams = getStyleParams();
        if (styleParams != null && (rectF = styleParams.LIZJ) != null) {
            IMViewExtKt.LIZLLL(this.recyclerView, (int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
    }

    private final void initDialogRVBg() {
        Drawable drawable;
        RecyclerView recyclerView;
        C572430MQk styleParams = getStyleParams();
        if (styleParams != null && (drawable = styleParams.LIZIZ) != null && (recyclerView = this.recyclerView) != null) {
            recyclerView.setBackground(drawable);
        }
    }

    private final void initRVDecoration() {
        RecyclerView.ItemDecoration itemDecoration;
        RecyclerView recyclerView;
        C572430MQk styleParams = getStyleParams();
        if (styleParams != null && (itemDecoration = styleParams.LIZ) != null && (recyclerView = this.recyclerView) != null) {
            recyclerView.addItemDecoration(itemDecoration);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasePickerListUI.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/root/PickerRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BasePickerListUI.class, "editApi", "getEditApi()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void initView() {
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.recycler_view);
        this.indexView = (IndexView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.lqd);
        this.indexLetterTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.lqa);
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.uje);
    }

    private final void loadMoreEmpty() {
        C0MR6 c0mr6 = this.params.LJIIIIZZ.LIZLLL;
        if (c0mr6 != null && c0mr6.LIZ) {
            C0MR7 c0mr7 = this.adapter;
            if (c0mr7 != null) {
                c0mr7.setShowFooter(true);
            }
            C0MR7 c0mr72 = this.adapter;
            if (c0mr72 != null) {
                c0mr72.LLLLLLLLLL();
                return;
            }
            return;
        }
        C0MR7 c0mr73 = this.adapter;
        if (c0mr73 == null) {
            return;
        }
        c0mr73.setShowFooter(false);
    }

    private final void initIndexView() {
        if (!hasIndexView()) {
            IndexView indexView = this.indexView;
            if (indexView != null) {
                indexView.setVisibility(8);
            }
            TextView textView = this.indexLetterTv;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        IndexView indexView2 = this.indexView;
        if (indexView2 != null) {
            indexView2.setVisibility(0);
        }
        TextView textView2 = this.indexLetterTv;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            final Context contextLJIIIIZZ = getRipsContext().LJIIIIZZ();
            recyclerView.addOnScrollListener(new C1363380lTR(contextLJIIIIZZ) { // from class: X.0MQl
                @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    IndexView indexView3;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i);
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition >= 0 && (indexView3 = this.b.indexView) != null) {
                        indexView3.setRecycleViewPos(iFindFirstVisibleItemPosition);
                    }
                }
            });
        }
        IndexView indexView3 = this.indexView;
        if (indexView3 != null) {
            indexView3.setOnIndexTouchListener(new InterfaceC2191808bZ() { // from class: X.08ku
                @Override // X.InterfaceC2191808bZ
                public final void LIZ(C2192008bb indexResult, int i) {
                    RecyclerView.LayoutManager layoutManager;
                    Intrinsics.checkNotNullParameter(indexResult, "indexResult");
                    IndexView indexView4 = this.LIZ.indexView;
                    int i2 = 0;
                    if (indexView4 != null) {
                        int i3 = 0;
                        while (i2 < ((ArrayList) indexView4.d).size() && i2 < i) {
                            i3 += ((C2192008bb) ((ArrayList) indexView4.d).get(i2)).LIZJ;
                            i2++;
                        }
                        i2 = i3;
                    }
                    RecyclerView recyclerView2 = this.LIZ.getRecyclerView();
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i2, UExKt.LIZIZ(-8));
                }
            });
        }
        IndexView indexView4 = this.indexView;
        if (indexView4 != null) {
            indexView4.setIndexLetterTv(this.indexLetterTv);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0MQb] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0MQg, X.0MQv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0MR0] */
    private final void initRecyclerHeader() {
        boolean zLIZLLL;
        if (hasHeadView()) {
            C0MQR c0mqr = this.params.LJIIIIZZ.LIZJ;
            if (c0mqr != null) {
                c0mqr.LIZ(getRootApi().pickerContext());
            }
            final ?? r5 = new InterfaceC572560MQx() { // from class: X.0MR0
                @Override // X.InterfaceC572560MQx
                public final boolean LIZ(RecyclerView recyclerView) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        return ((LinearLayoutManager) layoutManager).getReverseLayout();
                    }
                    throw new IllegalStateException("StickyListHeadersDecoration can only be used with a LinearLayoutManager.");
                }

                @Override // X.InterfaceC572560MQx
                public final int LIZIZ(RecyclerView recyclerView) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        return ((LinearLayoutManager) layoutManager).getOrientation();
                    }
                    throw new IllegalStateException("StickyListHeadersDecoration can only be used with a LinearLayoutManager.");
                }
            };
            final C0MR7 c0mr7 = this.adapter;
            ?? r1 = new InterfaceC572390MQg(c0mr7, r5) { // from class: X.0MQv
                public final InterfaceC572550MQw LIZ;
                public final HashMap<String, RecyclerView.ViewHolder> LIZIZ = new HashMap<>();
                public final InterfaceC572560MQx LIZJ;

                @Override // X.InterfaceC572390MQg
                public final RecyclerView.ViewHolder LIZIZ(String str) {
                    return this.LIZIZ.get(str);
                }

                {
                    this.LIZ = c0mr7;
                    this.LIZJ = r5;
                }

                @Override // X.InterfaceC572390MQg
                public final View LIZ(RecyclerView recyclerView, int i) {
                    int iMakeMeasureSpec;
                    int iMakeMeasureSpec2;
                    String strLJIIJJI = this.LIZ.LJIIJJI(i);
                    if (TextUtils.isEmpty(strLJIIJJI)) {
                        return null;
                    }
                    RecyclerView.ViewHolder viewHolderLLLF = this.LIZIZ.get(strLJIIJJI);
                    if (viewHolderLLLF == null) {
                        viewHolderLLLF = this.LIZ.LLLF(recyclerView, strLJIIJJI);
                        this.LIZ.LJIJJ(i, viewHolderLLLF);
                        View view = viewHolderLLLF.itemView;
                        if (view.getLayoutParams() == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
                        }
                        if (this.LIZJ.LIZIZ(recyclerView) == 1) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0);
                        } else {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 0);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824);
                        }
                        view.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
                        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        this.LIZIZ.put(strLJIIJJI, viewHolderLLLF);
                    }
                    return viewHolderLLLF.itemView;
                }
            };
            this.headerViewCache = r1;
            C0MR7 c0mr72 = this.adapter;
            if (c0mr72 != null) {
                Intrinsics.checkNotNull(r1);
                c0mr72.C = r1;
            }
            C0MR7 c0mr73 = this.adapter;
            Intrinsics.checkNotNull(c0mr73);
            C572460MQn c572460MQn = new C572460MQn();
            C572530MQu c572530MQu = new C572530MQu(r5);
            C572540MQv c572540MQv = this.headerViewCache;
            Intrinsics.checkNotNull(c572540MQv);
            C0MQR c0mqr2 = this.params.LJIIIIZZ.LIZJ;
            if (c0mqr2 != null) {
                zLIZLLL = c0mqr2.LIZLLL();
            } else {
                zLIZLLL = true;
            }
            C572580MQz c572580MQz = new C572580MQz(c0mr73, r5, c572460MQn, c572530MQu, c572540MQv, zLIZLLL);
            this.headerDecoration = c572580MQz;
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                Intrinsics.checkNotNull(c572580MQz);
                recyclerView.addOnItemTouchListener(new C0MR2(recyclerView, c572580MQz, new InterfaceC572470MQo() { // from class: X.0MQb
                    @Override // X.InterfaceC572470MQo
                    public final void LIZ(View header, int i, Rect headerRect, String headerId, MotionEvent event) {
                        C572330MQa c572330MQa;
                        C0MQR c0mqr3;
                        Intrinsics.checkNotNullParameter(header, "header");
                        Intrinsics.checkNotNullParameter(headerRect, "headerRect");
                        Intrinsics.checkNotNullParameter(headerId, "headerId");
                        Intrinsics.checkNotNullParameter(event, "event");
                        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PickerListUI setOnHeaderClickListener position:");
                        sb.append(i);
                        sb.append(", headerId:");
                        sb.append(headerId);
                        String strRelease = StringBuilderCache.release(sb);
                        RecyclerView.ViewHolder viewHolderLIZIZ = null;
                        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
                        C0MR7 adapter = this.LIZ.getAdapter();
                        if (adapter != null) {
                            C0MQN headInfo = this.LIZ.getLogic().getHeadInfo(headerId);
                            Intrinsics.checkNotNullParameter(headInfo, "headInfo");
                            InterfaceC572390MQg interfaceC572390MQg = adapter.C;
                            if (interfaceC572390MQg != null) {
                                viewHolderLIZIZ = interfaceC572390MQg.LIZIZ(headerId);
                            }
                            if ((viewHolderLIZIZ instanceof C572330MQa) && (c572330MQa = (C572330MQa) viewHolderLIZIZ) != null) {
                                C0MQR c0mqr4 = c572330MQa.b;
                                if (c0mqr4 != null && c0mqr4.LIZIZ() != null) {
                                    InterfaceC572350MQc interfaceC572350MQcLIZIZ = c572330MQa.b.LIZIZ();
                                    if (interfaceC572350MQcLIZIZ != null) {
                                        interfaceC572350MQcLIZIZ.LIZIZ(headInfo, event, headerRect);
                                        return;
                                    }
                                    return;
                                }
                                float x = event.getX() - headerRect.left;
                                float y = event.getY() - headerRect.top;
                                if (c572330MQa.e.getVisibility() != 0 || x < c572330MQa.e.getLeft() || x > c572330MQa.e.getRight() || x < c572330MQa.e.getTop() || y > c572330MQa.e.getBottom() || (c0mqr3 = c572330MQa.b) == null) {
                                    return;
                                }
                                Context context = c572330MQa.a.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                c0mqr3.LIZJ(context, headInfo);
                            }
                        }
                    }
                }));
                C572580MQz c572580MQz2 = this.headerDecoration;
                Intrinsics.checkNotNull(c572580MQz2);
                recyclerView.addItemDecoration(c572580MQz2);
            }
        }
    }

    public void initObserver() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288408r9(new ALambdaS897S0100000_13(this, 484)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI.initObserver.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0MQQ) obj).e;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288408r9(new ALambdaS897S0100000_13(this, 485)));
    }

    private final void initRecyclerView() {
        final View view;
        C0MR7 c0mr7;
        C1841760xv1 c1841760xv1;
        IMLog2.LJIIJ(IMModuleTag.PICKER, "PickerListUI initRecyclerView", null);
        RecyclerView recyclerView = this.recyclerView;
        boolean z = false;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new FrameLayout.LayoutParams(-1, -1));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            final Context context = recyclerView.getContext();
            recyclerView.addOnScrollListener(new C1363380lTR(context) { // from class: X.0MQm
                @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i);
                    if (i == 1) {
                        this.b.getEditApi().reset();
                    }
                }
            });
        }
        Context context2 = (Context) getInjectionAware().get(Context.class, null);
        C1841180xu5 c1841180xu5 = this.params;
        if (hasTopPlace() && ((c1841760xv1 = this.params.LJIIIIZZ.LIZ) == null || !c1841760xv1.LIZIZ)) {
            z = true;
        }
        C0MR7 c0mr72 = new C0MR7(context2, c1841180xu5, z, getRootApi().pickerContext());
        this.adapter = c0mr72;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c0mr72);
        }
        getLogic().setAdapter(this.adapter);
        C0MR6 c0mr6 = this.params.LJIIIIZZ.LIZLLL;
        if (c0mr6 != null && (view = c0mr6.LIZIZ) != null && (c0mr7 = this.adapter) != null) {
            c0mr7.h = new InterfaceC1334190kiM() { // from class: X.0MQj
                @Override // X.InterfaceC1334190kiM
                public final TextView LIZIZ(View view2) {
                    return null;
                }

                @Override // X.InterfaceC1334190kiM
                public final Integer LIZJ() {
                    C0MR6 c0mr62 = this.getParams().LJIIIIZZ.LIZLLL;
                    if (c0mr62 != null) {
                        return c0mr62.LIZJ;
                    }
                    return null;
                }

                @Override // X.InterfaceC1334190kiM
                public final View LIZ(ViewGroup viewGroup) {
                    if (view.getParent() != null) {
                        ViewParent parent = view.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                    }
                    return view;
                }
            };
        }
    }

    public final void setAdapter(C0MR7 c0mr7) {
        this.adapter = c0mr7;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setStatusView(DmtStatusView dmtStatusView) {
        this.statusView = dmtStatusView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        initRecyclerView();
        initRecyclerHeader();
        initIndexView();
        initStatusView();
        initObserver();
        initCustomStyle();
    }

    public final void refreshIndexView(List<C2192008bb> list) {
        this.indexList = list;
        if (list == null) {
            IndexView indexView = this.indexView;
            if (indexView != null) {
                indexView.setVisibility(8);
                return;
            }
            return;
        }
        IndexView indexView2 = this.indexView;
        if (indexView2 != null) {
            indexView2.setVisibility(0);
        }
        IndexView indexView3 = this.indexView;
        if (indexView3 != null) {
            indexView3.setIndexList(list);
        }
        IndexView indexView4 = this.indexView;
        if (indexView4 == null) {
            return;
        }
        indexView4.setCurrentIndex(0);
    }

    private final void showStatusView(boolean z) {
        if (z) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(0);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            IndexView indexView = this.indexView;
            if (indexView != null) {
                indexView.setVisibility(8);
            }
            TextView textView = this.indexLetterTv;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        if (!hasIndexView() && this.indexList == null) {
            IndexView indexView2 = this.indexView;
            if (indexView2 != null) {
                indexView2.setVisibility(8);
            }
            TextView textView2 = this.indexLetterTv;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        IndexView indexView3 = this.indexView;
        if (indexView3 != null) {
            indexView3.setVisibility(0);
        }
        TextView textView3 = this.indexLetterTv;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(0);
    }

    public final void refreshStatusView(DataLoadStatus dataLoadStatus) {
        C1841790xv4 c1841790xv4;
        C572480MQp c572480MQp;
        Function1<? super View, Unit> function1;
        List<C1842120xvb> list;
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshStatusView status ");
        sb.append(dataLoadStatus);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        switch (C0MQK.LIZ[dataLoadStatus.ordinal()]) {
            case 1:
                showStatusView(true);
                DmtStatusView dmtStatusView = this.statusView;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                    return;
                }
                return;
            case 2:
                showStatusView(true);
                DmtStatusView dmtStatusView2 = this.statusView;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showError(false);
                    return;
                }
                return;
            case 3:
                C0MQQ value = getUiState().getValue();
                if (value != null && (list = value.b) != null && C1748690vUu.LIZIZ(list)) {
                    showStatusView(false);
                    C0MQQ value2 = getUiState().getValue();
                    if (value2 != null && value2.c) {
                        C0MR7 c0mr7 = this.adapter;
                        if (c0mr7 != null) {
                            c0mr7.setShowFooter(true);
                        }
                        C0MR7 c0mr72 = this.adapter;
                        if (c0mr72 != null) {
                            c0mr72.resetLoadMoreState();
                            return;
                        }
                        return;
                    }
                    loadMoreEmpty();
                    return;
                }
                showStatusView(true);
                DmtStatusView dmtStatusView3 = this.statusView;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.showEmpty();
                }
                DmtStatusView dmtStatusView4 = this.statusView;
                if (dmtStatusView4 != null && (c1841790xv4 = this.params.LJII) != null && (c572480MQp = c1841790xv4.LIZ) != null && (function1 = c572480MQp.LIZJ) != null) {
                    function1.invoke(dmtStatusView4);
                }
                C0MR7 c0mr73 = this.adapter;
                if (c0mr73 != null) {
                    c0mr73.setShowFooter(false);
                    return;
                }
                return;
            case 4:
                showStatusView(false);
                C0MR7 c0mr74 = this.adapter;
                if (c0mr74 != null) {
                    c0mr74.setShowFooter(true);
                }
                C0MR7 c0mr75 = this.adapter;
                if (c0mr75 != null) {
                    c0mr75.showLoadMoreLoading();
                    return;
                }
                return;
            case 5:
                showStatusView(false);
                loadMoreEmpty();
                return;
            case 6:
                showStatusView(false);
                C0MQQ value3 = getUiState().getValue();
                if (value3 != null && value3.c) {
                    C0MR7 c0mr76 = this.adapter;
                    if (c0mr76 != null) {
                        c0mr76.setShowFooter(true);
                    }
                    C0MR7 c0mr77 = this.adapter;
                    if (c0mr77 != null) {
                        c0mr77.resetLoadMoreState();
                        return;
                    }
                    return;
                }
                loadMoreEmpty();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePickerListUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.params = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, PickerRootUIApi.class, null);
        this.editApi$delegate = getInjectionAware().LJIIIZ(this, PickerSearchBarApi.class, null);
    }
}
