package com.bytedance.ies.ugc.aweme.learning.page.quickaction;

import X.C0X6E;
import X.C1109150erO;
import X.C1359070lMU;
import X.C1359760lNb;
import X.C1359840lNj;
import X.C1360010lO0;
import Y.AObjectS166S0100000_29;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.model.InterestLabelModel;
import com.bytedance.ies.ugc.aweme.learning.page.XTabInterestSelectionDialogFragment;
import com.bytedance.ies.ugc.aweme.learning.page.view.MaxHeightRecyclerView;
import com.bytedance.ies.ugc.aweme.learning.setting.InterestSelectionDialogConfigFetcher;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InterestLabelPresenter extends QFragmentPresenter {
    public final Lazy a;
    public InterestLabelModel b;
    public DmtTextView c;
    public C1359070lMU d;
    public final List<Integer> e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final C1359840lNj LLJJL() {
        return (C1359840lNj) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestLabelPresenter(XTabInterestSelectionDialogFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 74));
        this.e = new ArrayList();
    }

    public final void LLJL(RecyclerView.LayoutManager layoutManager) {
        List<String> list;
        int iIntValue;
        String str;
        List<String> list2;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
            int[] iArr2 = new int[staggeredGridLayoutManager.getSpanCount()];
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
            int iIntValue2 = 0;
            if (numMinOrNull != null) {
                iIntValue = numMinOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                iIntValue2 = numMaxOrNull.intValue();
            }
            if (iIntValue >= 0 && iIntValue2 >= 0) {
                if (iIntValue <= iIntValue2) {
                    while (true) {
                        if (!((ArrayList) this.e).contains(Integer.valueOf(iIntValue))) {
                            C1359760lNb c1359760lNb = new C1359760lNb("show");
                            C1359070lMU c1359070lMU = this.d;
                            if (c1359070lMU == null || (list2 = c1359070lMU.a) == null || (str = list2.get(iIntValue)) == null) {
                                str = "";
                            }
                            c1359760lNb.LIZJ = str;
                            c1359760lNb.LIZ();
                            ((ArrayList) this.e).add(Integer.valueOf(iIntValue));
                        }
                        if (iIntValue == iIntValue2) {
                            break;
                        } else {
                            iIntValue++;
                        }
                    }
                }
            } else {
                return;
            }
        }
        if (layoutManager instanceof FlexboxLayoutManager) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = flexboxLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = flexboxLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                if (!((ArrayList) this.e).contains(Integer.valueOf(iFindFirstVisibleItemPosition))) {
                    new C1359760lNb("show");
                    C1359070lMU c1359070lMU2 = this.d;
                    if (c1359070lMU2 != null && (list = c1359070lMU2.a) != null) {
                        list.get(iFindFirstVisibleItemPosition);
                    }
                    ((ArrayList) this.e).add(Integer.valueOf(iFindFirstVisibleItemPosition));
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) throws Resources.NotFoundException {
        List<C0X6E> list;
        final ArrayList arrayList;
        List<String> list2;
        List<C0X6E> list3;
        CharSequence text;
        EventBusWrapper.register(this);
        final DmtTextView dmtTextView = (DmtTextView) getQuery().find(R.id.xoh).view();
        this.c = dmtTextView;
        if (dmtTextView != null) {
            C1109150erO c1109150erOLIZ = InterestSelectionDialogConfigFetcher.LIZ();
            if (c1109150erOLIZ == null || (text = c1109150erOLIZ.LIZIZ()) == null) {
                Resources resources = dmtTextView.getResources();
                XTabInterestSelectionDialogFragment.Companion.getClass();
                text = resources.getText(XTabInterestSelectionDialogFragment.DEFAULT_CONFIRM_TEXT);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            }
            dmtTextView.setText(text);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new View.OnClickListener() { // from class: com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter$onBind$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws UnsupportedEncodingException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, InterestLabelPresenter$onBind$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter$onBind$1$1 r11, android.view.View r12) throws java.io.UnsupportedEncodingException {
                    /*
                        Method dump skipped, instructions count: 313
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter$onBind$1$1.LIZ(com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter$onBind$1$1, android.view.View):void");
                }
            });
            dmtTextView.setAlpha(0.5f);
        }
        C1359070lMU c1359070lMU = new C1359070lMU();
        InterestLabelModel interestLabelModel = this.b;
        int i = 0;
        if (interestLabelModel != null && (list3 = interestLabelModel.LIZ) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                String strLIZIZ = ((C0X6E) it.next()).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                arrayList2.add(strLIZIZ);
            }
            List<String> list4 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            Intrinsics.checkNotNullParameter(list4, "list");
            c1359070lMU.a = list4;
            int size = list4.size();
            for (int i2 = 0; i2 < size; i2++) {
                List<Integer> list5 = c1359070lMU.b;
                XTabInterestSelectionDialogFragment.Companion.getClass();
                ((ArrayList) list5).add(Integer.valueOf(XTabInterestSelectionDialogFragment.LABEL_BG_DEFAULT_COLOR));
            }
        }
        this.d = c1359070lMU;
        final MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) getQuery().find(R.id.n6l).view();
        if (maxHeightRecyclerView != null) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(3, 0);
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(maxHeightRecyclerView.getContext());
            if (C1360010lO0.LIZ() == 2) {
                maxHeightRecyclerView.setLayoutManager(flexboxLayoutManager);
                maxHeightRecyclerView.setMaxHeight((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels * 5) / 10);
            } else {
                maxHeightRecyclerView.setLayoutManager(staggeredGridLayoutManager);
            }
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("bottom_space", Integer.valueOf(UnitUtils.dp2px(14.0d)));
            if (C1360010lO0.LIZ() == 1) {
                linkedHashMap.put("right_space", Integer.valueOf(UnitUtils.dp2px(6.0d)));
                linkedHashMap.put("left_for_first_space", Integer.valueOf(UnitUtils.dp2px(20.0d)));
                linkedHashMap.put("right_for_last_space", Integer.valueOf(UnitUtils.dp2px(20.0d)));
            } else {
                linkedHashMap.put("right_space", Integer.valueOf(UnitUtils.dp2px(8.0d)));
            }
            C1359070lMU c1359070lMU2 = this.d;
            if (c1359070lMU2 != null && (list2 = c1359070lMU2.a) != null) {
                arrayList = new ArrayList();
                int[] iArr = {0, 0, 0};
                int[] iArr2 = {0, 0, 0};
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArr);
                    int i4 = 0;
                    while (true) {
                        int i5 = iArr[i4];
                        if (numMinOrNull != null && i5 == numMinOrNull.intValue()) {
                            iArr[i4] = iArr[i4] + 14 + 16 + 6 + 21 + ((list2.get(i3).length() - 3) * 14);
                            iArr2[i4] = i3;
                            break;
                        } else {
                            i4++;
                            if (i4 < 3) {
                            }
                        }
                    }
                }
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArr);
                do {
                    int i6 = iArr[i];
                    if (numMaxOrNull != null && i6 == numMaxOrNull.intValue()) {
                        arrayList.add(Integer.valueOf(iArr2[i]));
                    }
                    i++;
                } while (i < 3);
            } else {
                arrayList = new ArrayList();
            }
            maxHeightRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration(linkedHashMap, arrayList) { // from class: X.0cgi
                public final Map<String, Integer> a;
                public final List<Integer> b;

                {
                    Intrinsics.checkNotNullParameter(linkedHashMap, "spaceValue");
                    Intrinsics.checkNotNullParameter(arrayList, "needRightPaddingPositions");
                    this.a = linkedHashMap;
                    this.b = arrayList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    StaggeredGridLayoutManager staggeredGridLayoutManager2;
                    Integer num;
                    Integer num2;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Integer num3 = this.a.get("top_space");
                    if (num3 != null) {
                        outRect.top = num3.intValue();
                    }
                    Integer num4 = this.a.get("bottom_space");
                    if (num4 != null) {
                        outRect.bottom = num4.intValue();
                    }
                    Integer num5 = this.a.get("left_space");
                    if (num5 != null) {
                        outRect.left = num5.intValue();
                    }
                    Integer num6 = this.a.get("right_space");
                    if (num6 != null) {
                        outRect.right = num6.intValue();
                    }
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) layoutManager) != null && staggeredGridLayoutManager2.getOrientation() == 0) {
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition < staggeredGridLayoutManager2.getSpanCount() && (num2 = this.a.get("left_for_first_space")) != null) {
                            outRect.left = num2.intValue();
                        }
                        if (this.b.contains(Integer.valueOf(childAdapterPosition)) && (num = this.a.get("right_for_last_space")) != null) {
                            outRect.right = num.intValue();
                        }
                    }
                }
            });
            C1359070lMU c1359070lMU3 = this.d;
            if (c1359070lMU3 != null) {
                C1359840lNj listener = LLJJL();
                Intrinsics.checkNotNullParameter(listener, "listener");
                c1359070lMU3.c = listener;
            } else {
                c1359070lMU3 = null;
            }
            maxHeightRecyclerView.setAdapter(c1359070lMU3);
            maxHeightRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0lO1
                public boolean a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i7) {
                    RecyclerView.LayoutManager layoutManager;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i7);
                    if (i7 == 0 && this.a) {
                        new C1359760lNb("slide").LIZ();
                        this.a = false;
                    }
                    if (maxHeightRecyclerView.getVisibility() == 0 && maxHeightRecyclerView.isShown() && maxHeightRecyclerView.getGlobalVisibleRect(new Rect()) && (layoutManager = maxHeightRecyclerView.getLayoutManager()) != null) {
                        this.LLJL(layoutManager);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i7, int i8) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i7, i8);
                    if (!this.a && (Math.abs(i7) > 0 || Math.abs(i8) > 0)) {
                        this.a = true;
                    }
                    RecyclerView.LayoutManager layoutManager = maxHeightRecyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        this.LLJL(layoutManager);
                    }
                }
            });
        }
        LLJJL().a.observe(getFragment(), new AObjectS166S0100000_29(this, 31));
        LLJJL().b.observe(getFragment(), new AObjectS166S0100000_29(this, 32));
        InterestLabelModel interestLabelModel2 = this.b;
        if (interestLabelModel2 != null && (list = interestLabelModel2.LIZ) != null) {
            MutableLiveData<List<Integer>> mutableLiveData = LLJJL().b;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next();
                XTabInterestSelectionDialogFragment.Companion.getClass();
                arrayList3.add(Integer.valueOf(XTabInterestSelectionDialogFragment.LABEL_BG_DEFAULT_COLOR));
            }
            mutableLiveData.setValue(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
        }
    }
}
