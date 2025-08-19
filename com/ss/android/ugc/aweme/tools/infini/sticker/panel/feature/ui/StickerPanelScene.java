package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.AbstractC2260801DUd;
import X.C05U6;
import X.C1365670lX8;
import X.C1379070lsk;
import X.C1380020luH;
import X.C1380030luI;
import X.C1380230luc;
import X.C1380350luo;
import X.C1380360lup;
import X.C1380390lus;
import X.C1380820lvZ;
import X.C1473905j4;
import X.C567970M9g;
import X.InterfaceC1380590lvC;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS116S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.SearchStickerListAdapter;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1014S0100000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class StickerPanelScene extends UIScene<C1380390lus, C1380030luI> {
    public final MutableLiveData<Integer> A;
    public final boolean a;
    public SearchStickerListAdapter q;
    public final BehaviorSubject<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final Flowable<String> f13483t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;
    public final CompositeDisposable b = new CompositeDisposable();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1081));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1074));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1090));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1087));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1089));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1075));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1086));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1080));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1091));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1082));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13482m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1083));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1073));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1072));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1084));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1085));

    public final View LLJJIJIL() {
        return (View) this.n.getValue();
    }

    public final LinearLayout LLJJJ() {
        return (LinearLayout) this.d.getValue();
    }

    public final int LLJJJIL() {
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            return viewPager.getCurrentItem();
        }
        return 0;
    }

    public final EditText LLJLIL() {
        return (EditText) this.f13482m.getValue();
    }

    public final RecyclerView LLJLLIL() {
        return (RecyclerView) this.p.getValue();
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.e.getValue();
    }

    public final void hideKeyboard() {
        EditText editTextLLJLIL = LLJLIL();
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1365670lX8.LIZ(activity, editTextLLJLIL);
    }

    public final SmartImageView LLJJIJIIJIL() {
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        SmartImageView smartImageView = new SmartImageView(activity);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) UIUtils.dip2Px(26.0f), (int) UIUtils.dip2Px(26.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, marginLayoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(8.0f);
        marginLayoutParams.setMargins(0, iDip2Px, 0, iDip2Px);
        return smartImageView;
    }

    public final void LLJLLL() {
        View view = (View) this.j.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) this.z.getValue();
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.e = false;
        }
        View view2 = (View) this.y.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C1379070lsk c1379070lsk;
        super.onDestroyView();
        getUiActions().LJIIJ.invoke();
        if (!this.b.isDisposed()) {
            this.b.dispose();
        }
        ViewPager viewPager = getViewPager();
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        if ((adapter instanceof C1379070lsk) && (c1379070lsk = (C1379070lsk) adapter) != null) {
            c1379070lsk.g.clear();
        }
    }

    public final void LLLFF() {
        RecyclerView.LayoutManager layoutManager;
        View view = (View) this.u.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.j.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.h.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = (View) this.i.getValue();
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = (View) this.o.getValue();
        if (view5 != null) {
            view5.setVisibility(0);
        }
        RecyclerView recyclerViewLLJLLIL = LLJLLIL();
        if (recyclerViewLLJLLIL != null && (layoutManager = recyclerViewLLJLLIL.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(0);
        }
        SearchStickerListAdapter searchStickerListAdapter = this.q;
        if (searchStickerListAdapter != null) {
            searchStickerListAdapter.d = false;
            searchStickerListAdapter.LLLLIL();
        }
        SearchStickerListAdapter searchStickerListAdapter2 = this.q;
        if (searchStickerListAdapter2 != null) {
            searchStickerListAdapter2.e = false;
            searchStickerListAdapter2.LLLLIL();
        }
        View view6 = (View) this.l.getValue();
        if (view6 != null) {
            view6.setVisibility(0);
        }
        EditText editTextLLJLIL = LLJLIL();
        if (editTextLLJLIL != null) {
            editTextLLJLIL.requestFocus();
        }
        EditText editTextLLJLIL2 = LLJLIL();
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1365670lX8.LIZIZ(activity, editTextLLJLIL2);
    }

    public final void LLL(boolean z) {
        int i;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.c.getValue();
        if (coordinatorLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            coordinatorLayout.setVisibility(i);
        }
        getUiActions().LIZJ.invoke(Boolean.valueOf(z));
    }

    public final InfoStickerListView LLJJL(String listId) {
        PagerAdapter adapter;
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C1379070lsk c1379070lsk = (C1379070lsk) adapter;
        if (c1379070lsk == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(listId, "listId");
        for (Map.Entry<Integer, View> entry : c1379070lsk.g.entrySet()) {
            if (entry.getValue() instanceof InfoStickerListView) {
                View value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView");
                if (Intrinsics.areEqual(((InfoStickerListView) value).getId(), listId)) {
                    View value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView");
                    return (InfoStickerListView) value2;
                }
            }
        }
        return null;
    }

    public final void LLLII(ArrayList<InfoStickerItem> stickers) {
        PagerAdapter adapter;
        MyStickerListView myStickerListViewLJJI;
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1379070lsk) && (myStickerListViewLJJI = ((C1379070lsk) adapter).LJJI()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickers, 10));
            Iterator<InfoStickerItem> it = stickers.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1380230luc(it.next()));
            }
            ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList);
            if (arrayListLIZ == null) {
                arrayListLIZ = new ArrayList();
            }
            MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = myStickerListViewLJJI.k;
            if (myStickerRecyclerViewAdapter != null) {
                myStickerRecyclerViewAdapter.b.size();
                myStickerRecyclerViewAdapter.b.clear();
                myStickerRecyclerViewAdapter.b.addAll(arrayListLIZ);
                myStickerRecyclerViewAdapter.notifyDataSetChanged();
            }
        }
    }

    public StickerPanelScene(boolean z) {
        this.a = z;
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.s = behaviorSubjectCreate;
        this.f13483t = behaviorSubjectCreate.toFlowable(BackpressureStrategy.LATEST);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1077));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1088));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1076));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1071));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1079));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1078));
        this.A = new MutableLiveData<>();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        CoordinatorLayout.LayoutParams layoutParams;
        super.onActivityCreated(bundle);
        LLL(false);
        LinearLayout linearLayoutLLJJJ = LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setVisibility(8);
        }
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(findViewById(R.id.lu4));
        viewPagerBottomSheetBehaviorFrom.setPeekHeight(0);
        viewPagerBottomSheetBehaviorFrom.setHideable(false);
        LinearLayout linearLayoutLLJJJ2 = LLJJJ();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (linearLayoutLLJJJ2 != null) {
            layoutParams2 = linearLayoutLLJJJ2.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setBehavior(viewPagerBottomSheetBehaviorFrom);
        }
        viewPagerBottomSheetBehaviorFrom.setupViewPager(getViewPager());
        viewPagerBottomSheetBehaviorFrom.setState(3);
        viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0luX
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.getUiActions().LJIILLIIL.invoke();
                            return;
                        }
                        return;
                    }
                    this.LIZ.getUiActions().LJIILLIIL.invoke();
                    return;
                }
                this.LIZ.hideKeyboard();
            }
        });
        View view = (View) this.g.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4287));
        }
        EditText editTextLLJLIL = LLJLIL();
        if (editTextLLJLIL != null) {
            editTextLLJLIL.addTextChangedListener(new TextWatcher() { // from class: X.0luz
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    Editable text;
                    StickerPanelScene stickerPanelScene = this.a;
                    BehaviorSubject<String> behaviorSubject = stickerPanelScene.s;
                    EditText editTextLLJLIL2 = stickerPanelScene.LLJLIL();
                    if (editTextLLJLIL2 == null || (text = editTextLLJLIL2.getText()) == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    behaviorSubject.onNext(string);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (charSequence != null) {
                        StickerPanelScene stickerPanelScene = this.a;
                        if (charSequence.length() > 0) {
                            View viewLLJJIJIL = stickerPanelScene.LLJJIJIL();
                            if (viewLLJJIJIL != null) {
                                viewLLJJIJIL.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        View viewLLJJIJIL2 = stickerPanelScene.LLJJIJIL();
                        if (viewLLJJIJIL2 == null) {
                            return;
                        }
                        viewLLJJIJIL2.setVisibility(4);
                    }
                }
            });
        }
        EditText editTextLLJLIL2 = LLJLIL();
        if (editTextLLJLIL2 != null) {
            editTextLLJLIL2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0lv9
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return i == 3;
                }
            });
        }
        View viewLLJJIJIL = LLJJIJIL();
        if (viewLLJJIJIL != null) {
            C1473905j4.LIZIZ(viewLLJJIJIL);
        }
        View viewLLJJIJIL2 = LLJJIJIL();
        if (viewLLJJIJIL2 != null) {
            viewLLJJIJIL2.setContentDescription(getString(R.string.__res_0x7f110130));
        }
        View view2 = (View) this.o.getValue();
        if (view2 != null) {
            C1473905j4.LIZIZ(view2);
        }
        C05U6.LIZ(LLJJIJIL());
        C05U6.LIZ((View) this.o.getValue());
        View viewLLJJIJIL3 = LLJJIJIL();
        if (viewLLJJIJIL3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJJIJIL3, new ACListenerS40S0100000_2(this, 4284));
        }
        View view3 = (View) this.o.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4285));
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.q = new SearchStickerListAdapter(resources, new ALambdaS1014S0100000_29(this, 7), (C1380360lup) this.r.getValue());
        RecyclerView recyclerViewLLJLLIL = LLJLLIL();
        if (recyclerViewLLJLLIL != null) {
            recyclerViewLLJLLIL.setAdapter(this.q);
            new C1380820lvZ(recyclerViewLLJLLIL, new InterfaceC1380590lvC() { // from class: X.0luu
                @Override // X.InterfaceC1380590lvC
                public final void LIZ(int i) {
                    String id;
                    ArrayList<C1380200luZ> arrayList;
                    C1380200luZ c1380200luZ;
                    InfoStickerEffect infoStickerEffect;
                    Function2<Integer, String, Unit> function2 = this.LIZ.getUiActions().LJIIIIZZ;
                    Integer numValueOf = Integer.valueOf(i);
                    SearchStickerListAdapter searchStickerListAdapter = this.LIZ.q;
                    if (searchStickerListAdapter != null && (arrayList = searchStickerListAdapter.c) != null && (c1380200luZ = (C1380200luZ) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null && (infoStickerEffect = c1380200luZ.LIZ) != null) {
                        id = infoStickerEffect.getId();
                    } else {
                        id = null;
                    }
                    function2.invoke(numValueOf, id);
                }
            });
        }
        RecyclerView recyclerViewLLJLLIL2 = LLJLLIL();
        if (recyclerViewLLJLLIL2 != null) {
            recyclerViewLLJLLIL2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0Qea
                public final int a;

                {
                    this.a = Math.max(0, (int) (((ScreenUtils.getScreenWidth(this.b.getActivity() == null ? C2268221DjV.LIZIZ() : r0) - UIUtils.dip2Px(24.0f)) - (UIUtils.dip2Px(75.5f) * 4)) / 3));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view4);
                    SearchStickerListAdapter searchStickerListAdapter = this.b.q;
                    if (searchStickerListAdapter != null && searchStickerListAdapter.e) {
                        childAdapterPosition--;
                    }
                    int i = childAdapterPosition % 4;
                    int i2 = this.a;
                    outRect.left = (i * i2) / 4;
                    outRect.right = i2 - (((i + 1) * i2) / 4);
                }
            });
        }
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(activity, 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lv5
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                SearchStickerListAdapter searchStickerListAdapter = this.LIZ.q;
                if (searchStickerListAdapter != null && searchStickerListAdapter.getItemViewType(i) == 2) {
                    return 4;
                }
                SearchStickerListAdapter searchStickerListAdapter2 = this.LIZ.q;
                if (searchStickerListAdapter2 == null || searchStickerListAdapter2.getItemViewType(i) != 3) {
                    return 1;
                }
                return 4;
            }
        });
        RecyclerView recyclerViewLLJLLIL3 = LLJLLIL();
        if (recyclerViewLLJLLIL3 != null) {
            recyclerViewLLJLLIL3.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerViewLLJLLIL4 = LLJLLIL();
        if (recyclerViewLLJLLIL4 != null) {
            recyclerViewLLJLLIL4.addOnScrollListener(new ASListenerS19S0100000_29(this, 19));
        }
        EditText editTextLLJLIL3 = LLJLIL();
        if (editTextLLJLIL3 != null) {
            editTextLLJLIL3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0lue
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z) {
                    if (z) {
                        this.a.getUiActions().LJ.invoke();
                    }
                }
            });
        }
        this.b.add(this.f13483t.LJII(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1019), 141)));
        TextView textView = (TextView) this.v.getValue();
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11b48d);
        }
        TextView textView2 = (TextView) this.w.getValue();
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f11b489);
        }
        TextView textView3 = (TextView) this.x.getValue();
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11b495);
        }
        View view4 = (View) this.x.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 4283));
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 1026), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1027), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1028), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1029), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1130), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1020), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 1021), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 1022), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 1023), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1024), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene$observeUIState$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1380390lus) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1025), 2, null);
        getUiActions().LJI.invoke();
    }

    public final void LLJZIJLIL(CustomStickerList customStickerList, ArrayList<InfoStickerItem> lruStickers) {
        PagerAdapter adapter;
        final MyStickerListView myStickerListViewLJJI;
        ArrayList<CustomStickerWrapper> arrayList;
        Intrinsics.checkNotNullParameter(lruStickers, "lruStickers");
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C1379070lsk c1379070lsk = (C1379070lsk) adapter;
        if (c1379070lsk != null && (myStickerListViewLJJI = c1379070lsk.LJJI()) != null) {
            final ArrayList<C1380230luc> lruStickers2 = C1380020luH.LIZ(lruStickers);
            Intrinsics.checkNotNullParameter(lruStickers2, "lruStickers");
            GridLayoutManager gridLayoutManager = new GridLayoutManager(myStickerListViewLJJI.getContext(), myStickerListViewLJJI.b);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lv3
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (i == 0) {
                        return 4;
                    }
                    if ((!lruStickers2.isEmpty()) && i == lruStickers2.size() + 1) {
                        return 4;
                    }
                    return 1;
                }
            });
            myStickerListViewLJJI.getRv().setLayoutManager(gridLayoutManager);
            if (customStickerList == null || (arrayList = customStickerList.getStickerList()) == null) {
                arrayList = new ArrayList<>();
            }
            myStickerListViewLJJI.k = new MyStickerListView.MyStickerRecyclerViewAdapter(myStickerListViewLJJI, arrayList, lruStickers2);
            new C1380820lvZ(myStickerListViewLJJI.getRv(), new C1380350luo(myStickerListViewLJJI));
            myStickerListViewLJJI.getRv().setAdapter(myStickerListViewLJJI.k);
            myStickerListViewLJJI.getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0lun
                public final int a;

                {
                    int screenWidth = ScreenUtils.getScreenWidth(this.b.getContext());
                    Context context = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float fDip2Px = UIUtils.dip2Px(context, 24.0f);
                    Context context2 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    this.a = Math.max(0, (int) (((screenWidth - fDip2Px) - (UIUtils.dip2Px(context2, 75.5f) * 4)) / 3));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int size;
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (this.b.getRv().getAdapter() instanceof MyStickerListView.MyStickerRecyclerViewAdapter) {
                        RecyclerView.Adapter adapter2 = this.b.getRv().getAdapter();
                        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter");
                        size = ((MyStickerListView.MyStickerRecyclerViewAdapter) adapter2).b.size();
                    } else {
                        size = 0;
                    }
                    if (childAdapterPosition == 0) {
                        return;
                    }
                    if (size > 0) {
                        if (childAdapterPosition == size + 1) {
                            return;
                        }
                        if (childAdapterPosition <= size) {
                            i = (childAdapterPosition - 1) % 4;
                        } else {
                            i = ((childAdapterPosition - 2) - size) % 4;
                        }
                    } else {
                        i = (childAdapterPosition - 1) % 4;
                    }
                    int i2 = this.a;
                    outRect.left = (i * i2) / 4;
                    outRect.right = i2 - (((i + 1) * i2) / 4);
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc5, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
