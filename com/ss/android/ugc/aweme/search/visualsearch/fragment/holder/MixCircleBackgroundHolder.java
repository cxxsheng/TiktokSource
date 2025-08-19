package com.ss.android.ugc.aweme.search.visualsearch.fragment.holder;

import X.C1190370gyO;
import X.C1195150h66;
import X.C1195710h70;
import X.C1195720h71;
import X.C1748690vUu;
import X.C511010JuC;
import X.InterfaceC1195850h7E;
import X.InterfaceC1195860h7F;
import X.InterfaceC2152508Oq;
import Y.AObserverS256S0100000_26;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchCircleRequestDelay;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchDrawCircleEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultDrawCircleWithDragAction;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultDrawCircleWithMoveAction;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextAreaThreshold;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class MixCircleBackgroundHolder extends ScrollBackgroundHolder {
    public DrawCircleView LJJIJLIJ;
    public boolean LJJIL;
    public Function0<Unit> LJJIZ;
    public C1190370gyO LJJJ;
    public final String LJJIJIIJIL = "a1128.b4329.c750559.d845121";
    public final String LJJIJIL = "a1128.b4329.c750559.d928804";
    public final String LJJIJL = "a1128.b4329.c750559.d560993";
    public final Lazy LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(944));
    public final AObserverS256S0100000_26 LJJJIL = new AObserverS256S0100000_26(this, 98);
    public final AObserverS256S0100000_26 LJJJJ = new AObserverS256S0100000_26(this, 96);
    public final AObserverS256S0100000_26 LJJJJI = new AObserverS256S0100000_26(this, 97);

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void detach() {
        super.detach();
        RelativeLayout relativeLayout = this.LIZLLL;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout, this.LJJIJLIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        RelativeLayout relativeLayout = this.LIZLLL;
        ImageView imageView = this.LJ;
        DrawCircleView drawCircleView = this.LJJIJLIJ;
        if (relativeLayout != null && imageView != null && drawCircleView != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5, imageView.getId());
            layoutParams.addRule(6, imageView.getId());
            layoutParams.addRule(7, imageView.getId());
            layoutParams.addRule(8, imageView.getId());
            relativeLayout.addView(drawCircleView, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void onDestroy() {
        String enterFromSecond;
        NextLiveData<Boolean> nextLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveDataIl1;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        DrawCircleView drawCircleView = this.LJJIJLIJ;
        if (drawCircleView != null) {
            drawCircleView.K.removeAllListeners();
            drawCircleView.K.cancel();
        }
        if (VSearchResultTextEnable.LIZ()) {
            String[] strArr = VSearchResultTextBlackList.LIZ;
            VisualSearchViewModel visualSearchViewModel = this.LJIILIIL;
            if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                enterFromSecond = value.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            if (VSearchResultTextBlackList.LIZ(enterFromSecond)) {
                VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
                if (visualSearchResultViewModel != null && (mutableLiveDataIl1 = visualSearchResultViewModel.il1(this.LIZIZ)) != null) {
                    mutableLiveDataIl1.removeObserver(this.LJJJIL);
                }
                VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
                if (visualSearchResultViewModel2 != null && (mutableLiveData = visualSearchResultViewModel2.fl1("vision_general").LJIIIIZZ) != null) {
                    mutableLiveData.removeObserver(this.LJJJJI);
                }
                VisualSearchViewModel visualSearchViewModel2 = this.LJIILIIL;
                if (visualSearchViewModel2 != null && (nextLiveData = visualSearchViewModel2.r) != null) {
                    nextLiveData.removeObserver(this.LJJJJ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LJJIZ = block;
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIJI(boolean z) {
        DrawCircleView drawCircleView = this.LJJIJLIJ;
        if (drawCircleView != null) {
            drawCircleView.setNeedAnim(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILLIIL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        DrawCircleView drawCircleView = this.LJJIJLIJ;
        if (drawCircleView != null) {
            drawCircleView.setBitmap(bitmap);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIZILJ(int i) {
        List<RectF> listGl1;
        DrawCircleView drawCircleView;
        super.LJIIZILJ(i);
        DrawCircleView drawCircleView2 = this.LJJIJLIJ;
        if (drawCircleView2 != null) {
            drawCircleView2.LJ(null);
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null && (listGl1 = visualSearchResultViewModel.gl1(this.LIZIZ)) != null) {
            int i2 = 0;
            for (Object obj : listGl1) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF = (RectF) obj;
                if (i2 == i && (drawCircleView = this.LJJIJLIJ) != null) {
                    drawCircleView.LJ(rectF);
                }
                i2 = i3;
            }
        }
    }

    public final void LJJIFFI(ArrayList<C1195150h66> arrayList) {
        DrawCircleView drawCircleView;
        ArrayList<RectF> arrayList2;
        if (C1748690vUu.LIZIZ(arrayList) && (drawCircleView = this.LJJIJLIJ) != null) {
            if (arrayList != null) {
                arrayList2 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<C1195150h66> it = arrayList.iterator();
                while (it.hasNext()) {
                    C1195710h70 c1195710h70LIZIZ = it.next().LIZIZ();
                    Intrinsics.checkNotNull(c1195710h70LIZIZ);
                    arrayList2.add(drawCircleView.LJII(c1195710h70LIZIZ.LJIIIZ()));
                }
            } else {
                arrayList2 = null;
            }
            Intrinsics.checkNotNull(arrayList2, "null cannot be cast to non-null type java.util.ArrayList<android.graphics.RectF>");
            drawCircleView.setTextAreaForAll(arrayList2);
            drawCircleView.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Float, ArrayList<C1195150h66>> LJIJJLI(RectF rectF) {
        MutableLiveData mutableLiveDataIl1;
        ArrayList arrayList;
        RectF rectFLJIIIZ;
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        RectF rectFLJIIIZ2 = null;
        if (visualSearchResultViewModel == null || (mutableLiveDataIl1 = visualSearchResultViewModel.il1(this.LIZIZ)) == null || (arrayList = (ArrayList) mutableLiveDataIl1.getValue()) == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        float fLJIJJ = 0.0f;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1195150h66 c1195150h66 = (C1195150h66) next;
            C1195710h70 c1195710h70LIZIZ = c1195150h66.LIZIZ();
            if (c1195710h70LIZIZ != null) {
                rectFLJIIIZ2 = c1195710h70LIZIZ.LJIIIZ();
            }
            if (LJIJJ(rectF, rectFLJIIIZ2) != 0.0f) {
                if (i2 == -1 || i2 > i) {
                    i2 = i;
                }
                if (i3 == -1 || i3 < i) {
                    i3 = i;
                }
            }
            C1195710h70 c1195710h70LIZIZ2 = c1195150h66.LIZIZ();
            if (c1195710h70LIZIZ2 != null) {
                rectFLJIIIZ = c1195710h70LIZIZ2.LJIIIZ();
            } else {
                rectFLJIIIZ = null;
            }
            fLJIJJ += LJIJJ(rectF, rectFLJIIIZ);
            i = i4;
            rectFLJIIIZ2 = null;
        }
        if (i2 != -1 && i3 != -1) {
            List listSubList = arrayList.subList(i2, i3 + 1);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            Iterator it2 = listSubList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
        }
        return new Pair<>(Float.valueOf(fLJIJJ / (rectF.width() * rectF.height())), arrayList2);
    }

    public static float LJIJJ(RectF rectF, RectF rectF2) {
        if (rectF2 == null) {
            return 0.0f;
        }
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(rectF.left, rectF2.left);
        float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(rectF.top, rectF2.top);
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(rectF.right, rectF2.right);
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(rectF.bottom, rectF2.bottom);
        if (fCoerceAtLeast >= fCoerceAtMost || fCoerceAtLeast2 >= fCoerceAtMost2) {
            return 0.0f;
        }
        return (fCoerceAtMost - fCoerceAtLeast) * (fCoerceAtMost2 - fCoerceAtLeast2);
    }

    public final void LJIL(String content, String btmContent) {
        String enterFrom;
        String strYk1;
        String str;
        String strKl1;
        String value;
        String strKl12;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(btmContent, "btmContent");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VisualSearchViewModel visualSearchViewModel = this.LJIILIIL;
        String str2 = null;
        if (visualSearchViewModel != null) {
            enterFrom = visualSearchViewModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        VisualSearchViewModel visualSearchViewModel2 = this.LJIILIIL;
        if (visualSearchViewModel2 != null) {
            strYk1 = visualSearchViewModel2.Yk1();
        } else {
            strYk1 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_second", strYk1);
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null) {
            str = visualSearchResultViewModel.j;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
        if (visualSearchResultViewModel2 != null) {
            strKl1 = visualSearchResultViewModel2.kl1(this.LIZIZ);
        } else {
            strKl1 = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", strKl1);
        VisualSearchResultViewModel visualSearchResultViewModel3 = this.LJIILJJIL;
        if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        eventMapBuilderNewBuilder.appendParam("raw_pic", value);
        eventMapBuilderNewBuilder.appendParam("btm", btmContent);
        VisualSearchResultViewModel visualSearchResultViewModel4 = this.LJIILJJIL;
        if (visualSearchResultViewModel4 != null) {
            strKl12 = visualSearchResultViewModel4.kl1(this.LIZIZ);
        } else {
            strKl12 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", strKl12);
        eventMapBuilderNewBuilder.appendParam("bubble_content", content);
        if (Intrinsics.areEqual(content, "copy")) {
            eventMapBuilderNewBuilder.appendParam("rank", -1);
            VisualSearchResultViewModel visualSearchResultViewModel5 = this.LJIILJJIL;
            if (visualSearchResultViewModel5 != null) {
                str2 = visualSearchResultViewModel5.u;
            }
            eventMapBuilderNewBuilder.appendParam("search_result_id", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("text_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder", "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder", "mobBubbleClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0h66, X.0h6O] */
    public final void LJJI(String str, RectF rectF) {
        int iIntValue;
        ArrayList arrayList;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        List<C1195150h66> value;
        Integer numLl1;
        NextLiveData<Boolean> nextLiveData;
        VisualSearchViewModel visualSearchViewModel = this.LJIILIIL;
        if (visualSearchViewModel != null && (nextLiveData = visualSearchViewModel.r) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        if (rectF == null) {
            return;
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
        if (visualSearchResultViewModel != null) {
            visualSearchResultViewModel.j = str;
        }
        String str2 = null;
        if (this.LJJIL) {
            VisualSearchViewModel visualSearchViewModel2 = this.LJIILIIL;
            if (visualSearchViewModel2 != null) {
                if (Intrinsics.areEqual(str, "user_draw_circle")) {
                    str2 = "draw";
                } else if (Intrinsics.areEqual(str, "user_draw_click")) {
                    str2 = "click";
                }
                visualSearchViewModel2.o = str2;
            }
            if (Intrinsics.areEqual(str, "user_draw_circle")) {
                VisualSearchViewModel visualSearchViewModel3 = this.LJIILIIL;
                if (visualSearchViewModel3 != null) {
                    ?? r1 = new C1195150h66() { // from class: X.0h6O
                    };
                    r1.LJII(C1195720h71.LIZ(rectF));
                    visualSearchViewModel3.f12218m = r1;
                }
            } else {
                VisualSearchViewModel visualSearchViewModel4 = this.LJIILIIL;
                if (visualSearchViewModel4 != null) {
                    visualSearchViewModel4.n = 1;
                }
                DrawCircleView drawCircleView = this.LJJIJLIJ;
                if (drawCircleView != null) {
                    drawCircleView.setSkipPopupOnece(false);
                }
            }
            Function0<Unit> function0 = this.LJJIZ;
            if (function0 != null) {
                function0.invoke();
            }
            C1190370gyO c1190370gyO = this.LJJJ;
            if (c1190370gyO != null) {
                c1190370gyO.LIZ();
                return;
            }
            return;
        }
        VisualSearchViewModel visualSearchViewModel5 = this.LJIILIIL;
        if (visualSearchViewModel5 != null) {
            visualSearchViewModel5.j = null;
        }
        if (visualSearchResultViewModel != null && (numLl1 = visualSearchResultViewModel.ll1(this.LIZIZ)) != null) {
            iIntValue = numLl1.intValue();
        } else {
            iIntValue = 0;
        }
        C1195150h66 c1195150h66 = new C1195150h66();
        c1195150h66.LJII(C1195720h71.LIZ(rectF));
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
        if (visualSearchResultViewModel2 != null && (mutableLiveDataHl1 = visualSearchResultViewModel2.hl1(this.LIZIZ)) != null && (value = mutableLiveDataHl1.getValue()) != null) {
            arrayList = new ArrayList(value);
        } else {
            arrayList = new ArrayList();
        }
        if (iIntValue < arrayList.size()) {
            arrayList.set(iIntValue, c1195150h66);
        } else {
            arrayList.add(c1195150h66);
        }
        VisualSearchResultViewModel visualSearchResultViewModel3 = this.LJIILJJIL;
        if (visualSearchResultViewModel3 != null) {
            visualSearchResultViewModel3.sl1(this.LIZIZ, true, false, arrayList);
        }
        VisualSearchResultViewModel visualSearchResultViewModel4 = this.LJIILJJIL;
        if (visualSearchResultViewModel4 != null) {
            visualSearchResultViewModel4.ql1(Integer.valueOf(iIntValue), this.LIZIZ);
        }
        VisualSearchViewModel visualSearchViewModel6 = this.LJIILIIL;
        if (visualSearchViewModel6 != null && (nextLiveDataZk1 = visualSearchViewModel6.Zk1()) != null) {
            nextLiveDataZk1.setValue(VisualResultState.NORMAL);
        }
    }

    public final void LJJ(String str, String enterMethod, boolean z) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        NextLiveData<Boolean> nextLiveData2;
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (z) {
            VisualSearchViewModel visualSearchViewModel = this.LJIILIIL;
            if (visualSearchViewModel != null && (nextLiveData2 = visualSearchViewModel.r) != null) {
                nextLiveData2.setValue(Boolean.FALSE);
            }
            VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
            if (visualSearchResultViewModel != null) {
                visualSearchResultViewModel.j = enterMethod;
            }
            if (this.LJJIL) {
                VisualSearchViewModel visualSearchViewModel2 = this.LJIILIIL;
                if (visualSearchViewModel2 != null) {
                    visualSearchViewModel2.o = "choose_text";
                    visualSearchViewModel2.j = str;
                }
                if (visualSearchResultViewModel != null) {
                    String tabType = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(tabType, "tabType");
                    if (Intrinsics.areEqual(tabType, "vision_general")) {
                        visualSearchResultViewModel.fl1(tabType).LJII.setValue(str);
                    }
                }
                C1190370gyO c1190370gyO = this.LJJJ;
                if (c1190370gyO != null) {
                    c1190370gyO.LIZ();
                }
            } else {
                VisualSearchViewModel visualSearchViewModel3 = this.LJIILIIL;
                if (visualSearchViewModel3 != null) {
                    visualSearchViewModel3.j = str;
                }
                if (visualSearchResultViewModel != null) {
                    String tabType2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(tabType2, "tabType");
                    if (Intrinsics.areEqual(tabType2, "vision_general")) {
                        visualSearchResultViewModel.fl1(tabType2).LJII.setValue(str);
                    }
                }
            }
        }
        VisualSearchViewModel visualSearchViewModel4 = this.LJIILIIL;
        if (visualSearchViewModel4 != null && (nextLiveDataZk1 = visualSearchViewModel4.Zk1()) != null) {
            nextLiveDataZk1.setValue(VisualResultState.OCR_SEARCH);
        }
        DrawCircleView drawCircleView = this.LJJIJLIJ;
        if (drawCircleView != null) {
            drawCircleView.setupPopupType(DrawCircleView.PopupType.COPY);
        }
        VisualSearchViewModel visualSearchViewModel5 = this.LJIILIIL;
        if (visualSearchViewModel5 != null && (nextLiveData = visualSearchViewModel5.r) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILL(Fragment fragment, RelativeLayout relativeLayout, ImageView imageView) {
        String enterFromSecond;
        MutableLiveData mutableLiveDataIl1;
        MutableLiveData mutableLiveDataIl12;
        NextLiveData<Boolean> nextLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        ArrayList<C1195150h66> arrayList;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        LiveData liveData;
        LiveData liveData2;
        Boolean bool;
        String enterFromSecond2;
        String enterFromSecond3;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value2;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (relativeLayout == null || imageView == null) {
            return;
        }
        super.LJIILL(fragment, relativeLayout, imageView);
        final FragmentActivity activity = fragment.getActivity();
        ArrayList arrayList2 = null;
        if (activity != null) {
            DrawCircleView drawCircleView = new DrawCircleView(activity);
            Lazy lazy = VisualSearchUpgrade.LIZ;
            VisualSearchViewModel visualSearchViewModel = this.LJIILIIL;
            if (visualSearchViewModel != null && (nextLiveDataAl13 = visualSearchViewModel.al1()) != null && (value3 = nextLiveDataAl13.getValue()) != null) {
                enterFromSecond2 = value3.getEnterFromSecond();
            } else {
                enterFromSecond2 = null;
            }
            if (!VisualSearchUpgrade.LIZ(enterFromSecond2)) {
                drawCircleView.setEnableBorderAction(((Boolean) VSearchResultDrawCircleWithDragAction.LIZ.getValue()).booleanValue());
                drawCircleView.setEnableRectMoveAction(((Boolean) VSearchResultDrawCircleWithMoveAction.LIZ.getValue()).booleanValue());
            }
            this.LJJIJLIJ = drawCircleView;
            final long jLongValue = ((Number) VSearchCircleRequestDelay.LIZ.getValue()).longValue();
            drawCircleView.setDrawListener(new InterfaceC1195860h7F() { // from class: X.0h73
                @Override // X.InterfaceC1195860h7F
                public final void LIZIZ() {
                    VisualSearchResultViewModel visualSearchResultViewModel = this.LIZ.LJIILJJIL;
                    if (visualSearchResultViewModel != null) {
                        visualSearchResultViewModel.v = true;
                    }
                }

                @Override // X.InterfaceC1195860h7F
                public final void LIZJ(RectF rectF) {
                    int iIntValue;
                    RectF rectFLJ;
                    final RectF rectFLJIIIIZZ;
                    MutableLiveData<String> mutableLiveData2;
                    Integer numLl1;
                    MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                    VisualSearchResultViewModel visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel != null && (numLl1 = visualSearchResultViewModel.ll1(mixCircleBackgroundHolder.LIZIZ)) != null) {
                        iIntValue = numLl1.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    DrawCircleView drawCircleView2 = this.LIZ.LJJIJLIJ;
                    String value4 = null;
                    if (drawCircleView2 != null && (rectFLJ = drawCircleView2.LJ(rectF)) != null) {
                        final MixCircleBackgroundHolder mixCircleBackgroundHolder2 = this.LIZ;
                        long j = jLongValue;
                        DrawCircleView drawCircleView3 = mixCircleBackgroundHolder2.LJJIJLIJ;
                        if (drawCircleView3 != null) {
                            rectFLJIIIIZZ = drawCircleView3.LJIIIIZZ(rectFLJ);
                        } else {
                            rectFLJIIIIZZ = null;
                        }
                        VisualSearchResultViewModel visualSearchResultViewModel2 = mixCircleBackgroundHolder2.LJIILJJIL;
                        if (visualSearchResultViewModel2 != null) {
                            visualSearchResultViewModel2.ul1(new CountDownTimer(j, j, new C1141020fgn() { // from class: X.0h74
                                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                public final void onFinish() {
                                    RectF rectF2 = rectFLJIIIIZZ;
                                    if (rectF2 != null) {
                                        mixCircleBackgroundHolder2.LJJI("user_draw_click", rectF2);
                                    }
                                }
                            }));
                        }
                        VisualSearchViewModel visualSearchViewModel2 = mixCircleBackgroundHolder2.LJIILIIL;
                        VisualSearchResultViewModel visualSearchResultViewModel3 = mixCircleBackgroundHolder2.LJIILJJIL;
                        if (visualSearchResultViewModel3 != null && (mutableLiveData2 = visualSearchResultViewModel3.d) != null) {
                            value4 = mutableLiveData2.getValue();
                        }
                        C1195430h6Y.LIZ(visualSearchViewModel2, value4, iIntValue, ProfileManager.VERSION, C1195720h71.LIZJ(rectFLJIIIIZZ), "click_dot");
                    }
                }

                @Override // X.InterfaceC1195860h7F
                public final void LIZ(final String str, final RectF rectF) {
                    int iIntValue;
                    String value4;
                    MutableLiveData<String> mutableLiveData2;
                    Integer numLl1;
                    final MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                    mixCircleBackgroundHolder.LJJIIJZLJL = rectF;
                    long j = jLongValue;
                    VisualSearchResultViewModel visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel != null && (numLl1 = visualSearchResultViewModel.ll1(mixCircleBackgroundHolder.LIZIZ)) != null) {
                        iIntValue = numLl1.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    VisualSearchResultViewModel visualSearchResultViewModel2 = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel2 != null) {
                        visualSearchResultViewModel2.bl1();
                    }
                    VisualSearchResultViewModel visualSearchResultViewModel3 = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel3 != null) {
                        visualSearchResultViewModel3.ul1(new CountDownTimer(j, j, new C1141020fgn() { // from class: X.0h75
                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onFinish() {
                                MixCircleBackgroundHolder mixCircleBackgroundHolder2 = mixCircleBackgroundHolder;
                                RectF rectF2 = rectF;
                                String str2 = str;
                                if (str2 == null) {
                                    str2 = "user_draw_circle";
                                }
                                mixCircleBackgroundHolder2.LJJI(str2, rectF2);
                            }
                        }));
                    }
                    VisualSearchViewModel visualSearchViewModel2 = mixCircleBackgroundHolder.LJIILIIL;
                    VisualSearchResultViewModel visualSearchResultViewModel4 = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel4 != null && (mutableLiveData2 = visualSearchResultViewModel4.d) != null) {
                        value4 = mutableLiveData2.getValue();
                    } else {
                        value4 = null;
                    }
                    C1195430h6Y.LIZ(visualSearchViewModel2, value4, iIntValue, ProfileManager.VERSION, C1195720h71.LIZJ(rectF), "click_dot");
                }

                @Override // X.InterfaceC1195860h7F
                public final RectF LIZLLL(PointF point, RectF originRect) {
                    C1195150h66 c1195150h66Ml1;
                    Intrinsics.checkNotNullParameter(point, "point");
                    Intrinsics.checkNotNullParameter(originRect, "originRect");
                    MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                    DrawCircleView drawCircleView2 = mixCircleBackgroundHolder.LJJIJLIJ;
                    RectF rectFLJIIIZ = null;
                    if (drawCircleView2 == null) {
                        return null;
                    }
                    RectF rectF = new RectF(drawCircleView2.getX(), drawCircleView2.getY(), drawCircleView2.getWidth(), drawCircleView2.getHeight());
                    VisualSearchResultViewModel visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel != null) {
                        visualSearchResultViewModel.bl1();
                    }
                    VisualSearchResultViewModel visualSearchResultViewModel2 = mixCircleBackgroundHolder.LJIILJJIL;
                    if (visualSearchResultViewModel2 != null && (c1195150h66Ml1 = visualSearchResultViewModel2.ml1(mixCircleBackgroundHolder.LIZIZ, point, new RectF(rectF), originRect)) != null) {
                        C1195710h70 c1195710h70LIZIZ = c1195150h66Ml1.LIZIZ();
                        if (c1195710h70LIZIZ != null) {
                            rectFLJIIIZ = c1195710h70LIZIZ.LJIIIZ();
                        }
                        return new RectF(rectFLJIIIZ);
                    }
                    return new RectF(point.x / rectF.width(), point.y / rectF.height(), point.x / rectF.width(), point.y / rectF.height());
                }
            });
            if (VSearchResultTextEnable.LIZ()) {
                String[] strArr = VSearchResultTextBlackList.LIZ;
                VisualSearchViewModel visualSearchViewModel2 = this.LJIILIIL;
                if (visualSearchViewModel2 != null && (nextLiveDataAl12 = visualSearchViewModel2.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    enterFromSecond3 = value2.getEnterFromSecond();
                } else {
                    enterFromSecond3 = null;
                }
                if (VSearchResultTextBlackList.LIZ(enterFromSecond3)) {
                    final float fFloatValue = ((Number) VSearchResultTextAreaThreshold.LIZ.getValue()).floatValue();
                    drawCircleView.setOcrListener(new InterfaceC1195850h7E() { // from class: X.0h76
                        @Override // X.InterfaceC1195850h7E
                        public final boolean LIZLLL(RectF rect) {
                            Intrinsics.checkNotNullParameter(rect, "rect");
                            Pair<Float, ArrayList<C1195150h66>> pairLJIJJLI = this.LIZ.LJIJJLI(rect);
                            if (pairLJIJJLI == null) {
                                return false;
                            }
                            MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                            FragmentActivity fragmentActivity = activity;
                            if (((Keva) mixCircleBackgroundHolder.LJJJI.getValue()).getBoolean("v_search_result_textarea_debug", false)) {
                                ToastUtils toastUtils = ToastUtils.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("面积 = ");
                                sb.append(pairLJIJJLI.getFirst().floatValue());
                                toastUtils.showToast(fragmentActivity, StringBuilderCache.release(sb), 0);
                            }
                            if (pairLJIJJLI.getFirst().floatValue() <= 0.05d) {
                                return false;
                            }
                            return true;
                        }

                        @Override // X.InterfaceC1195850h7E
                        public final List<RectF> LIZIZ(RectF rect) {
                            NextLiveData<Boolean> nextLiveData2;
                            Intrinsics.checkNotNullParameter(rect, "rect");
                            VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                            if (visualSearchViewModel3 != null && (nextLiveData2 = visualSearchViewModel3.r) != null) {
                                nextLiveData2.setValue(Boolean.FALSE);
                            }
                            Pair<Float, ArrayList<C1195150h66>> pairLJIJJLI = this.LIZ.LJIJJLI(rect);
                            if (pairLJIJJLI != null) {
                                MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                                FragmentActivity fragmentActivity = activity;
                                if (((Keva) mixCircleBackgroundHolder.LJJJI.getValue()).getBoolean("v_search_result_textarea_debug", false)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("面积 = ");
                                    sb.append(pairLJIJJLI.getFirst().floatValue());
                                    toastUtils.showToast(fragmentActivity, StringBuilderCache.release(sb), 0);
                                }
                                String strRelease = "";
                                for (C1195150h66 c1195150h66 : pairLJIJJLI.getSecond()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(c1195150h66.LIZLLL());
                                    sb2.append(' ');
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                                mixCircleBackgroundHolder.LJJ(StringsKt__StringsKt.trim((CharSequence) strRelease).toString(), "user_draw_bubble_text", true);
                                ArrayList<C1195150h66> second = pairLJIJJLI.getSecond();
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
                                Iterator<T> it = second.iterator();
                                while (it.hasNext()) {
                                    C1195710h70 c1195710h70LIZIZ = ((C1195150h66) it.next()).LIZIZ();
                                    Intrinsics.checkNotNull(c1195710h70LIZIZ);
                                    arrayList3.add(c1195710h70LIZIZ.LJIIIZ());
                                }
                                return arrayList3;
                            }
                            return null;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1195850h7E
                        public final RectF LJ(PointF point) {
                            MutableLiveData mutableLiveDataIl13;
                            ArrayList arrayList3;
                            RectF rectFLJIIIZ;
                            NextLiveData<Boolean> nextLiveData2;
                            Intrinsics.checkNotNullParameter(point, "point");
                            VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                            if (visualSearchViewModel3 != null && (nextLiveData2 = visualSearchViewModel3.r) != null) {
                                nextLiveData2.setValue(Boolean.FALSE);
                            }
                            MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                            if (mixCircleBackgroundHolder.LJJIJLIJ != null) {
                                PointF pointF = new PointF(point.x / r3.getWidth(), point.y / r3.getHeight());
                                VisualSearchResultViewModel visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL;
                                if (visualSearchResultViewModel != null && (mutableLiveDataIl13 = visualSearchResultViewModel.il1(mixCircleBackgroundHolder.LIZIZ)) != null && (arrayList3 = (ArrayList) mutableLiveDataIl13.getValue()) != null && !arrayList3.isEmpty()) {
                                    Iterator it = arrayList3.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                        C1195150h66 c1195150h66 = (C1195150h66) next;
                                        C1195710h70 c1195710h70LIZIZ = c1195150h66.LIZIZ();
                                        if (c1195710h70LIZIZ != null && (rectFLJIIIZ = c1195710h70LIZIZ.LJIIIZ()) != null && rectFLJIIIZ.contains(pointF.x, pointF.y)) {
                                            mixCircleBackgroundHolder.LJJ(c1195150h66.LIZLLL(), "user_draw_click_text", true);
                                            C1195710h70 c1195710h70LIZIZ2 = c1195150h66.LIZIZ();
                                            Intrinsics.checkNotNull(c1195710h70LIZIZ2);
                                            return c1195710h70LIZIZ2.LJIIIZ();
                                        }
                                    }
                                }
                                DrawCircleView drawCircleView2 = mixCircleBackgroundHolder.LJJIJLIJ;
                                if (drawCircleView2 != null) {
                                    drawCircleView2.setupPopupType(DrawCircleView.PopupType.NONE);
                                }
                            }
                            return null;
                        }

                        @Override // X.InterfaceC1195850h7E
                        public final List LIZ(String str, RectF rectF) {
                            VisualSearchResultViewModel visualSearchResultViewModel;
                            DrawCircleView drawCircleView2;
                            MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
                            List<C1195150h66> value4;
                            NextLiveData<Boolean> nextLiveData2;
                            VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                            if (visualSearchViewModel3 != null && (nextLiveData2 = visualSearchViewModel3.r) != null) {
                                nextLiveData2.setValue(Boolean.FALSE);
                            }
                            Pair<Float, ArrayList<C1195150h66>> pairLJIJJLI = this.LIZ.LJIJJLI(rectF);
                            if (pairLJIJJLI != null) {
                                MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                                FragmentActivity fragmentActivity = activity;
                                float f = fFloatValue;
                                if (((Keva) mixCircleBackgroundHolder.LJJJI.getValue()).getBoolean("v_search_result_textarea_debug", false)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("面积 = ");
                                    sb.append(pairLJIJJLI.getFirst().floatValue());
                                    toastUtils.showToast(fragmentActivity, StringBuilderCache.release(sb), 0);
                                }
                                if (pairLJIJJLI.getFirst().floatValue() > f) {
                                    String strRelease = "";
                                    for (C1195150h66 c1195150h66 : pairLJIJJLI.getSecond()) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strRelease);
                                        sb2.append(c1195150h66.LIZLLL());
                                        sb2.append(' ');
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                    String string = StringsKt__StringsKt.trim((CharSequence) strRelease).toString();
                                    if (str == null) {
                                        str = "user_draw_circle_text";
                                    }
                                    mixCircleBackgroundHolder.LJJ(string, str, true);
                                    ArrayList<C1195150h66> second = pairLJIJJLI.getSecond();
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
                                    Iterator<T> it = second.iterator();
                                    while (it.hasNext()) {
                                        C1195710h70 c1195710h70LIZIZ = ((C1195150h66) it.next()).LIZIZ();
                                        Intrinsics.checkNotNull(c1195710h70LIZIZ);
                                        arrayList3.add(c1195710h70LIZIZ.LJIIIZ());
                                    }
                                    return arrayList3;
                                }
                                if (pairLJIJJLI.getFirst().floatValue() > 0.05d && (((visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL) == null || (mutableLiveDataHl1 = visualSearchResultViewModel.hl1(mixCircleBackgroundHolder.LIZIZ)) == null || (value4 = mutableLiveDataHl1.getValue()) == null || value4.isEmpty()) && (drawCircleView2 = mixCircleBackgroundHolder.LJJIJLIJ) != null)) {
                                    drawCircleView2.setupPopupType(DrawCircleView.PopupType.ALERT);
                                }
                            }
                            return null;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1195850h7E
                        public final void LIZJ(int i, int i2) {
                            String enterFrom;
                            String strYk1;
                            String str;
                            String strKl1;
                            String value4;
                            MutableLiveData<String> mutableLiveData2;
                            MutableLiveData mutableLiveDataIl13;
                            ArrayList arrayList3;
                            String str2;
                            NextLiveData<Boolean> nextLiveData2;
                            VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                            if (visualSearchViewModel3 != null && (nextLiveData2 = visualSearchViewModel3.r) != null) {
                                nextLiveData2.setValue(Boolean.FALSE);
                            }
                            MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                            VisualSearchResultViewModel visualSearchResultViewModel = mixCircleBackgroundHolder.LJIILJJIL;
                            String strKl12 = null;
                            if (visualSearchResultViewModel != null && (mutableLiveDataIl13 = visualSearchResultViewModel.il1(mixCircleBackgroundHolder.LIZIZ)) != null && (arrayList3 = (ArrayList) mutableLiveDataIl13.getValue()) != null) {
                                MixCircleBackgroundHolder mixCircleBackgroundHolder2 = this.LIZ;
                                if (C1748690vUu.LIZIZ(arrayList3) && i >= 0) {
                                    List<C1195150h66> listSubList = arrayList3.subList(i, i2 + 1);
                                    Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                                    String strRelease = "";
                                    for (C1195150h66 c1195150h66 : listSubList) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(strRelease);
                                        sb.append(c1195150h66.LIZLLL());
                                        sb.append(' ');
                                        strRelease = StringBuilderCache.release(sb);
                                    }
                                    VisualSearchResultViewModel visualSearchResultViewModel2 = mixCircleBackgroundHolder2.LJIILJJIL;
                                    if (visualSearchResultViewModel2 != null) {
                                        str2 = visualSearchResultViewModel2.r;
                                    } else {
                                        str2 = null;
                                    }
                                    mixCircleBackgroundHolder2.LJJ(StringsKt__StringsKt.trim((CharSequence) strRelease).toString(), "user_draw_drag_text", !Intrinsics.areEqual(str2, StringsKt__StringsKt.trim((CharSequence) strRelease).toString()));
                                }
                            }
                            MixCircleBackgroundHolder mixCircleBackgroundHolder3 = this.LIZ;
                            mixCircleBackgroundHolder3.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            VisualSearchViewModel visualSearchViewModel4 = mixCircleBackgroundHolder3.LJIILIIL;
                            if (visualSearchViewModel4 != null) {
                                enterFrom = visualSearchViewModel4.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                            VisualSearchViewModel visualSearchViewModel5 = mixCircleBackgroundHolder3.LJIILIIL;
                            if (visualSearchViewModel5 != null) {
                                strYk1 = visualSearchViewModel5.Yk1();
                            } else {
                                strYk1 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from_second", strYk1);
                            VisualSearchResultViewModel visualSearchResultViewModel3 = mixCircleBackgroundHolder3.LJIILJJIL;
                            if (visualSearchResultViewModel3 != null) {
                                str = visualSearchResultViewModel3.j;
                            } else {
                                str = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_method", str);
                            VisualSearchResultViewModel visualSearchResultViewModel4 = mixCircleBackgroundHolder3.LJIILJJIL;
                            if (visualSearchResultViewModel4 != null) {
                                strKl1 = visualSearchResultViewModel4.kl1(mixCircleBackgroundHolder3.LIZIZ);
                            } else {
                                strKl1 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("impr_id", strKl1);
                            VisualSearchResultViewModel visualSearchResultViewModel5 = mixCircleBackgroundHolder3.LJIILJJIL;
                            if (visualSearchResultViewModel5 != null && (mutableLiveData2 = visualSearchResultViewModel5.d) != null) {
                                value4 = mutableLiveData2.getValue();
                            } else {
                                value4 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("raw_pic", value4);
                            VisualSearchResultViewModel visualSearchResultViewModel6 = mixCircleBackgroundHolder3.LJIILJJIL;
                            if (visualSearchResultViewModel6 != null) {
                                strKl12 = visualSearchResultViewModel6.kl1(mixCircleBackgroundHolder3.LIZIZ);
                            }
                            eventMapBuilderNewBuilder.appendParam("search_id", strKl12);
                            eventMapBuilderNewBuilder.appendParam("btm", mixCircleBackgroundHolder3.LJJIJIIJIL);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("arrow_drag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder", "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder", "mobCursorDrag", "()V", "0");
                        }
                    });
                    DrawCircleView drawCircleView2 = this.LJJIJLIJ;
                    if (drawCircleView2 != null) {
                        drawCircleView2.setPopupAction(new InterfaceC2152508Oq() { // from class: X.0h79
                            @Override // X.InterfaceC2152508Oq
                            public final void copy() {
                                String str;
                                VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                                if (visualSearchViewModel3 == null || (str = visualSearchViewModel3.j) == null) {
                                    str = "";
                                }
                                C1476605jV.LIZ("vision", activity, str);
                                DmtToast.makeNeutralToast(activity, "文本已复制", 0).show();
                                MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                                mixCircleBackgroundHolder.LJIL("copy", mixCircleBackgroundHolder.LJJIJL);
                            }

                            @Override // X.InterfaceC2152508Oq
                            public final void LIZ() {
                                List<RectF> listLIZIZ;
                                DrawCircleView drawCircleView3 = this.LIZ.LJJIJLIJ;
                                if (drawCircleView3 != null) {
                                    InterfaceC1195850h7E interfaceC1195850h7E = drawCircleView3.b2;
                                    if (interfaceC1195850h7E != null) {
                                        listLIZIZ = interfaceC1195850h7E.LIZIZ(drawCircleView3.LJIIIIZZ(drawCircleView3.u));
                                    } else {
                                        listLIZIZ = null;
                                    }
                                    drawCircleView3.T = true;
                                    if (listLIZIZ != null) {
                                        Iterator<T> it = listLIZIZ.iterator();
                                        while (it.hasNext()) {
                                            drawCircleView3.P1.add(drawCircleView3.LJII((RectF) it.next()));
                                        }
                                    }
                                    drawCircleView3.LJIIJJI();
                                }
                                MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                                mixCircleBackgroundHolder.LJIL("choose_text", mixCircleBackgroundHolder.LJJIJIL);
                            }

                            @Override // X.InterfaceC2152508Oq
                            public final void show(String content) {
                                String str;
                                String enterFrom;
                                String strYk1;
                                String str2;
                                String strKl1;
                                String value4;
                                MutableLiveData<String> mutableLiveData2;
                                Intrinsics.checkNotNullParameter(content, "content");
                                if (Intrinsics.areEqual(content, "choose_text")) {
                                    str = this.LIZ.LJJIJIL;
                                } else {
                                    str = this.LIZ.LJJIJL;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                VisualSearchViewModel visualSearchViewModel3 = this.LIZ.LJIILIIL;
                                String strKl12 = null;
                                if (visualSearchViewModel3 != null) {
                                    enterFrom = visualSearchViewModel3.getEnterFrom();
                                } else {
                                    enterFrom = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                                VisualSearchViewModel visualSearchViewModel4 = this.LIZ.LJIILIIL;
                                if (visualSearchViewModel4 != null) {
                                    strYk1 = visualSearchViewModel4.Yk1();
                                } else {
                                    strYk1 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from_second", strYk1);
                                VisualSearchResultViewModel visualSearchResultViewModel = this.LIZ.LJIILJJIL;
                                if (visualSearchResultViewModel != null) {
                                    str2 = visualSearchResultViewModel.j;
                                } else {
                                    str2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                                MixCircleBackgroundHolder mixCircleBackgroundHolder = this.LIZ;
                                VisualSearchResultViewModel visualSearchResultViewModel2 = mixCircleBackgroundHolder.LJIILJJIL;
                                if (visualSearchResultViewModel2 != null) {
                                    strKl1 = visualSearchResultViewModel2.kl1(mixCircleBackgroundHolder.LIZIZ);
                                } else {
                                    strKl1 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("impr_id", strKl1);
                                VisualSearchResultViewModel visualSearchResultViewModel3 = this.LIZ.LJIILJJIL;
                                if (visualSearchResultViewModel3 != null && (mutableLiveData2 = visualSearchResultViewModel3.d) != null) {
                                    value4 = mutableLiveData2.getValue();
                                } else {
                                    value4 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("raw_pic", value4);
                                MixCircleBackgroundHolder mixCircleBackgroundHolder2 = this.LIZ;
                                VisualSearchResultViewModel visualSearchResultViewModel4 = mixCircleBackgroundHolder2.LJIILJJIL;
                                if (visualSearchResultViewModel4 != null) {
                                    strKl12 = visualSearchResultViewModel4.kl1(mixCircleBackgroundHolder2.LIZIZ);
                                }
                                eventMapBuilderNewBuilder.appendParam("search_id", strKl12);
                                eventMapBuilderNewBuilder.appendParam("bubble_content", content);
                                eventMapBuilderNewBuilder.appendParam("btm", str);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("text_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder", "com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder$initRectView$3", "show", "(Ljava/lang/String;)V", "0");
                            }
                        });
                    }
                }
            }
            if (VSearchDrawCircleEnable.LIZ()) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(drawCircleView.getResources(), R.drawable.__res_0x7f087422);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                drawCircleView.setFingerImage(bitmapDecodeResource);
            }
        }
        boolean zBooleanValue = false;
        LJIJI(false);
        VisualSearchViewModel visualSearchViewModel3 = this.LJIILIIL;
        if (visualSearchViewModel3 != null && (liveData2 = (LiveData) visualSearchViewModel3.p.getValue()) != null && (bool = (Boolean) liveData2.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.LJJIL = zBooleanValue;
        DrawCircleView drawCircleView3 = this.LJJIJLIJ;
        if (drawCircleView3 != null) {
            drawCircleView3.y2 = zBooleanValue;
        }
        FragmentActivity activity2 = fragment.getActivity();
        if (this.LJJIL && activity2 != null) {
            DrawCircleView drawCircleView4 = this.LJJIJLIJ;
            if (drawCircleView4 != null) {
                drawCircleView4.setSkipPopupOnece(true);
            }
            VisualSearchViewModel visualSearchViewModel4 = this.LJIILIIL;
            if (visualSearchViewModel4 != null && (liveData = (LiveData) visualSearchViewModel4.p.getValue()) != null) {
                liveData.observe(activity2, new C511010JuC(new ALambdaS910S0100000_26(this, 643)));
            }
            this.LJJJ = new C1190370gyO(fragment, activity2, this.LJJIZ, new ALambdaS857S0100000_26(this, 1042));
        }
        if (VSearchResultTextEnable.LIZ()) {
            String[] strArr2 = VSearchResultTextBlackList.LIZ;
            VisualSearchViewModel visualSearchViewModel5 = this.LJIILIIL;
            if (visualSearchViewModel5 != null && (nextLiveDataAl1 = visualSearchViewModel5.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                enterFromSecond = value.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            if (VSearchResultTextBlackList.LIZ(enterFromSecond)) {
                VisualSearchResultViewModel visualSearchResultViewModel = this.LJIILJJIL;
                if (visualSearchResultViewModel != null) {
                    mutableLiveDataIl1 = visualSearchResultViewModel.il1(this.LIZIZ);
                    if (mutableLiveDataIl1 != null) {
                        arrayList2 = (ArrayList) mutableLiveDataIl1.getValue();
                    }
                } else {
                    mutableLiveDataIl1 = null;
                }
                if (C1748690vUu.LIZIZ(arrayList2)) {
                    if (mutableLiveDataIl1 != null && (arrayList = (ArrayList) mutableLiveDataIl1.getValue()) != null) {
                        LJJIFFI(arrayList);
                    }
                } else {
                    VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
                    if (visualSearchResultViewModel2 != null && (mutableLiveDataIl12 = visualSearchResultViewModel2.il1(this.LIZIZ)) != null) {
                        mutableLiveDataIl12.observe(fragment.getViewLifecycleOwner(), this.LJJJIL);
                    }
                }
                VisualSearchResultViewModel visualSearchResultViewModel3 = this.LJIILJJIL;
                if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.fl1("vision_general").LJIIIIZZ) != null) {
                    mutableLiveData.observe(fragment.getViewLifecycleOwner(), this.LJJJJI);
                }
                VisualSearchViewModel visualSearchViewModel6 = this.LJIILIIL;
                if (visualSearchViewModel6 != null && (nextLiveData = visualSearchViewModel6.r) != null) {
                    nextLiveData.observe(fragment.getViewLifecycleOwner(), this.LJJJJ);
                }
            }
        }
    }
}
