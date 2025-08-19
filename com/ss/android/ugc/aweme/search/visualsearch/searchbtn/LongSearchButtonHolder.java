package com.ss.android.ugc.aweme.search.visualsearch.searchbtn;

import X.AbstractC1194640h5H;
import X.AbstractC1199580hDF;
import X.C1190320gyJ;
import X.C1194650h5I;
import X.C1194670h5K;
import X.C1194680h5L;
import X.C1194690h5M;
import X.C1194790h5W;
import X.C1218180hhF;
import X.C850710XIs;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.divider.DuxDivider;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.ui.RoundCornerImageView;
import com.ss.android.ugc.aweme.search.visualsearch.SearchButtonStyle;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextSearchBoxPHExp;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.BoxSuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LongSearchButtonHolder extends AbstractC1194640h5H {
    public SearchBtnStatus LJII;
    public LinearLayout LJIIIIZZ;
    public final RelativeLayout.LayoutParams LJIIIZ;
    public VisualSearchViewModel LJIIJ;
    public final C1194690h5M LJIIJJI;
    public RoundCornerImageView LJIIL;
    public DuxTextView LJIILIIL;
    public DuxDivider LJIILJJIL;
    public DuxTextView LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final Lazy LJIJ;
    public final int LJIJI;
    public final Lazy LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public final int LJJI;
    public final int LJJIFFI;
    public final double LJJII;
    public final double LJJIII;
    public final AObjectS164S0100000_26 LJJIIJ;
    public final C1190320gyJ LJJIIJZLJL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchBtnStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchBtnStatus[] $VALUES;
        public static final SearchBtnStatus LONG;
        public static final SearchBtnStatus LONG_NO_IMG;
        public static final SearchBtnStatus LONG_WITH_PROGRESS;
        public static final SearchBtnStatus SHORT;

        public static EnumEntries<SearchBtnStatus> getEntries() {
            return $ENTRIES;
        }

        public static SearchBtnStatus[] values() {
            return (SearchBtnStatus[]) $VALUES.clone();
        }

        static {
            SearchBtnStatus searchBtnStatus = new SearchBtnStatus("SHORT", 0);
            SHORT = searchBtnStatus;
            SearchBtnStatus searchBtnStatus2 = new SearchBtnStatus("LONG_WITH_PROGRESS", 1);
            LONG_WITH_PROGRESS = searchBtnStatus2;
            SearchBtnStatus searchBtnStatus3 = new SearchBtnStatus("LONG", 2);
            LONG = searchBtnStatus3;
            SearchBtnStatus searchBtnStatus4 = new SearchBtnStatus("LONG_NO_IMG", 3);
            LONG_NO_IMG = searchBtnStatus4;
            SearchBtnStatus[] searchBtnStatusArr = {searchBtnStatus, searchBtnStatus2, searchBtnStatus3, searchBtnStatus4};
            $VALUES = searchBtnStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchBtnStatusArr);
        }

        public static SearchBtnStatus valueOf(String str) {
            return (SearchBtnStatus) Enum.valueOf(SearchBtnStatus.class, str);
        }

        public SearchBtnStatus(String str, int i) {
        }
    }

    public final int LJII() {
        return ((Number) this.LJIJ.getValue()).intValue();
    }

    @Override // X.AbstractC1194640h5H, X.InterfaceC1190330gyK
    public final SearchButtonStyle LIZIZ() {
        SearchBtnStatus searchBtnStatus = this.LJII;
        if (searchBtnStatus != SearchBtnStatus.LONG && searchBtnStatus != SearchBtnStatus.LONG_WITH_PROGRESS) {
            int i = C1194670h5K.LIZ;
            if (C1194670h5K.LIZIZ) {
                return SearchButtonStyle.ICON_INPUT;
            }
            return SearchButtonStyle.ICON;
        }
        return SearchButtonStyle.PIC_INPUT;
    }

    public final MutableLiveData<BoxSuggestWord> LJIIIIZZ() {
        VisualSearchResultViewModel visualSearchResultViewModel = this.LJFF;
        if (visualSearchResultViewModel != null) {
            String tabType = this.LIZ;
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            return visualSearchResultViewModel.fl1(tabType).LJIIJ;
        }
        return null;
    }

    public final void LJIIIZ() {
        VisualSearchBehavior<?> visualSearchBehavior;
        if ((C1194670h5K.LIZJ || C1194670h5K.LIZIZ) && (visualSearchBehavior = this.LJ) != null && visualSearchBehavior.k == 3) {
            LJIIJ(SearchBtnStatus.LONG_WITH_PROGRESS, 1.0f);
        } else {
            LJIIJ(SearchBtnStatus.SHORT, 1.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ() {
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData<Bitmap> mutableLiveData;
        Bitmap value;
        Bitmap bitmapLJFF;
        RoundCornerImageView roundCornerImageView;
        BaseSelectorViewHolder baseSelectorViewHolder;
        int iIntValue;
        MutableLiveData mutableLiveDataDl1;
        Integer num;
        RecyclerView recyclerView = this.LIZLLL;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (recyclerView != null) {
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJFF;
            if (visualSearchResultViewModel2 != null && (mutableLiveDataDl1 = visualSearchResultViewModel2.dl1(this.LIZ)) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
        }
        if ((((viewHolderFindViewHolderForAdapterPosition instanceof BaseSelectorViewHolder) && (baseSelectorViewHolder = (BaseSelectorViewHolder) viewHolderFindViewHolderForAdapterPosition) != null && (bitmapLJFF = baseSelectorViewHolder.j2()) != null) || ((visualSearchResultViewModel = this.LJFF) != null && (mutableLiveData = visualSearchResultViewModel.b) != null && (value = mutableLiveData.getValue()) != null && (bitmapLJFF = C1218180hhF.LJFF((int) C850710XIs.LIZIZ(56), (int) C850710XIs.LIZIZ(56), value)) != null)) && (roundCornerImageView = this.LJIIL) != null) {
            roundCornerImageView.setImageBitmap(bitmapLJFF);
        }
    }

    @Override // X.InterfaceC1190330gyK
    public final void detach() {
        NextLiveData<VisualResultState> nextLiveDataZk1;
        C1194690h5M c1194690h5M;
        VisualSearchBehavior<?> visualSearchBehavior = this.LJ;
        if (visualSearchBehavior != null && (c1194690h5M = this.LJIIJJI) != null) {
            ((ArrayList) visualSearchBehavior.s).remove(c1194690h5M);
        }
        if (this.LJII != SearchBtnStatus.SHORT) {
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(0);
            }
            LinearLayout linearLayout = this.LJIIIIZZ;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        VisualSearchViewModel visualSearchViewModel = this.LJIIJ;
        if (visualSearchViewModel != null && (nextLiveDataZk1 = visualSearchViewModel.Zk1()) != null) {
            nextLiveDataZk1.removeObserver(this.LJJIIJ);
        }
        MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ = LJIIIIZZ();
        if (mutableLiveDataLJIIIIZZ != null) {
            mutableLiveDataLJIIIIZZ.removeObserver(this.LJJIIJZLJL);
        }
    }

    public final void LJFF(float f) {
        SearchBtnStatus searchBtnStatus = this.LJII;
        if (searchBtnStatus != SearchBtnStatus.LONG && searchBtnStatus != SearchBtnStatus.LONG_NO_IMG) {
            if (f > 0.0f) {
                LJIIJ(SearchBtnStatus.LONG_WITH_PROGRESS, f);
            } else {
                LJIIJ(SearchBtnStatus.SHORT, 1.0f);
            }
        }
    }

    @Override // X.AbstractC1194640h5H
    public final void LIZJ(VisualSearchResultMainFragment fragment) {
        float f;
        VisualSearchBehavior<?> visualSearchBehavior;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        VisualSearchViewModel visualSearchViewModel = this.LJIIJ;
        if (visualSearchViewModel != null && (nextLiveDataZk1 = visualSearchViewModel.Zk1()) != null) {
            nextLiveDataZk1.observe(fragment, this.LJJIIJ, true);
        }
        VisualSearchBehavior<?> visualSearchBehavior2 = this.LJ;
        if (visualSearchBehavior2 != null) {
            if (visualSearchBehavior2.k == 3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            LJFF(f);
            if ((C1194670h5K.LIZJ || C1194670h5K.LIZIZ) && this.LJII != SearchBtnStatus.LONG && (visualSearchBehavior = this.LJ) != null) {
                visualSearchBehavior.LJFF(this.LJIIJJI);
            }
        }
    }

    public final GradientDrawable LJI(float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        int i = C1194670h5K.LIZ;
        if (C1194670h5K.LIZIZ && Build.VERSION.SDK_INT >= 26) {
            Color colorValueOf = Color.valueOf(1.0f, 1.0f, 1.0f, (float) ((this.LJJII + (f * this.LJJIII)) / 255));
            Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
            gradientDrawable.setColor(colorValueOf.toArgb());
        } else {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        }
        float f2 = this.LJJI - (f * this.LJJIFFI);
        gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
        return gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0h5M] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0gyJ] */
    public LongSearchButtonHolder(final String tabType) {
        float fLIZIZ;
        int i;
        super(tabType);
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LJII = SearchBtnStatus.SHORT;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C850710XIs.LIZIZ(0), (int) C850710XIs.LIZIZ(28));
        layoutParams.addRule(15);
        layoutParams.addRule(21);
        layoutParams.setMarginEnd((int) C850710XIs.LIZIZ(12));
        this.LJIIIZ = layoutParams;
        this.LJIIJJI = new AbstractC1199580hDF() { // from class: X.0h5M
            @Override // X.AbstractC1199580hDF
            public final void LIZIZ(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC1199580hDF
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.LIZ.LJFF(f);
            }
        };
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(891));
        boolean z = C1194670h5K.LIZIZ;
        if (z) {
            fLIZIZ = C850710XIs.LIZIZ(92);
        } else {
            fLIZIZ = C850710XIs.LIZIZ(28);
        }
        this.LJIJI = (int) fLIZIZ;
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1050));
        int iLIZIZ = (int) C850710XIs.LIZIZ(36);
        this.LJIJJLI = iLIZIZ;
        int iLIZIZ2 = (int) C850710XIs.LIZIZ(z ? 40 : 28);
        this.LJIL = iLIZIZ2;
        this.LJJ = iLIZIZ - iLIZIZ2;
        int iLIZIZ3 = (int) C850710XIs.LIZIZ(10);
        if (z) {
            i = 24;
        } else {
            i = 14;
        }
        int iLIZIZ4 = (int) C850710XIs.LIZIZ(i);
        this.LJJI = iLIZIZ4;
        this.LJJIFFI = iLIZIZ4 - iLIZIZ3;
        this.LJJII = 86.7d;
        this.LJJIII = 255 - 86.7d;
        this.LJJIIJ = new AObjectS164S0100000_26(this, 198);
        this.LJJIIJZLJL = new Observer() { // from class: X.0gyJ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String strKl1;
                String str;
                String value;
                MutableLiveData<String> mutableLiveData;
                BoxSuggestWord boxSuggestWord = (BoxSuggestWord) obj;
                if (boxSuggestWord != null) {
                    DuxTextView duxTextView = this.a.LJIILIIL;
                    if (duxTextView != null) {
                        duxTextView.setText(boxSuggestWord.getText());
                    }
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LLIIL("visual_default_search");
                    trendingWordsShowMobEvent.LLIIIZ(boxSuggestWord.getText());
                    trendingWordsShowMobEvent.LJJIJIL(boxSuggestWord.getId());
                    VisualSearchResultViewModel visualSearchResultViewModel = this.a.LJFF;
                    String strEl1 = null;
                    if (visualSearchResultViewModel != null) {
                        strKl1 = visualSearchResultViewModel.kl1(tabType);
                    } else {
                        strKl1 = null;
                    }
                    trendingWordsShowMobEvent.LJJLL(strKl1);
                    trendingWordsShowMobEvent.LJZI("general_search_scan");
                    VisualSearchResultViewModel visualSearchResultViewModel2 = this.a.LJFF;
                    if (visualSearchResultViewModel2 != null) {
                        String tabType2 = tabType;
                        Intrinsics.checkNotNullParameter(tabType2, "tabType");
                        str = visualSearchResultViewModel2.fl1(tabType2).LJIIJJI;
                    } else {
                        str = null;
                    }
                    trendingWordsShowMobEvent.LJJZ(str);
                    Pair[] pairArr = new Pair[2];
                    VisualSearchResultViewModel visualSearchResultViewModel3 = this.a.LJFF;
                    if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    pairArr[0] = TuplesKt.to("raw_pic", value);
                    VisualSearchResultViewModel visualSearchResultViewModel4 = this.a.LJFF;
                    if (visualSearchResultViewModel4 != null) {
                        strEl1 = visualSearchResultViewModel4.el1(tabType);
                    }
                    pairArr[1] = TuplesKt.to("search_coord", strEl1);
                    trendingWordsShowMobEvent.appendExtraParams(MapsKt__MapsKt.mapOf(pairArr));
                    trendingWordsShowMobEvent.post();
                    return;
                }
                DuxTextView duxTextView2 = this.a.LJIILIIL;
                if (duxTextView2 == null) {
                    return;
                }
                duxTextView2.setText((String) SearchVisionDynamicTextSearchBoxPHExp.LIZ.getValue());
            }
        };
    }

    public final void LJIIJ(SearchBtnStatus searchBtnStatus, float f) {
        MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ;
        String text;
        BoxSuggestWord value;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        this.LJII = searchBtnStatus;
        int i = C1194650h5I.LIZ[searchBtnStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                String str = null;
                if (i != 3) {
                    if (i == 4) {
                        View view = this.LIZJ;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        RecyclerView recyclerView = this.LIZLLL;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                        }
                        LinearLayout linearLayout = this.LJIIIIZZ;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.LJIIIIZZ;
                        if (linearLayout2 != null && (layoutParams6 = linearLayout2.getLayoutParams()) != null) {
                            layoutParams6.width = LJII();
                        }
                        LinearLayout linearLayout3 = this.LJIIIIZZ;
                        if (linearLayout3 != null && (layoutParams5 = linearLayout3.getLayoutParams()) != null) {
                            layoutParams5.height = this.LJIJJLI;
                        }
                        LinearLayout linearLayout4 = this.LJIIIIZZ;
                        if (linearLayout4 != null) {
                            linearLayout4.setBackground(LJI(1.0f));
                        }
                        RoundCornerImageView roundCornerImageView = this.LJIIL;
                        if (roundCornerImageView != null) {
                            roundCornerImageView.setVisibility(8);
                        }
                        DuxTextView duxTextView = this.LJIILIIL;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        DuxDivider duxDivider = this.LJIILJJIL;
                        if (duxDivider != null) {
                            duxDivider.setVisibility(0);
                        }
                        DuxTextView duxTextView2 = this.LJIILL;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                        }
                        DuxTextView duxTextView3 = this.LJIILIIL;
                        if (duxTextView3 != null) {
                            VisualSearchViewModel visualSearchViewModel = this.LJIIJ;
                            if (visualSearchViewModel != null) {
                                str = visualSearchViewModel.j;
                            }
                            duxTextView3.setText(str);
                        }
                        DuxTextView duxTextView4 = this.LJIILIIL;
                        if (duxTextView4 != null) {
                            duxTextView4.setTextColor(this.LJIIZILJ);
                        }
                        MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ2 = LJIIIIZZ();
                        if (mutableLiveDataLJIIIIZZ2 != null) {
                            mutableLiveDataLJIIIIZZ2.removeObserver(this.LJJIIJZLJL);
                        }
                        LinearLayout linearLayout5 = this.LJIIIIZZ;
                        if (linearLayout5 != null) {
                            linearLayout5.requestLayout();
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                View view2 = this.LIZJ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                RecyclerView recyclerView2 = this.LIZLLL;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(8);
                }
                LinearLayout linearLayout6 = this.LJIIIIZZ;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                LinearLayout linearLayout7 = this.LJIIIIZZ;
                if (linearLayout7 != null && (layoutParams4 = linearLayout7.getLayoutParams()) != null) {
                    layoutParams4.width = LJII();
                }
                LinearLayout linearLayout8 = this.LJIIIIZZ;
                if (linearLayout8 != null && (layoutParams3 = linearLayout8.getLayoutParams()) != null) {
                    layoutParams3.height = this.LJIJJLI;
                }
                LinearLayout linearLayout9 = this.LJIIIIZZ;
                if (linearLayout9 != null) {
                    linearLayout9.setBackground(LJI(1.0f));
                }
                RoundCornerImageView roundCornerImageView2 = this.LJIIL;
                if (roundCornerImageView2 != null) {
                    roundCornerImageView2.setVisibility(0);
                }
                DuxTextView duxTextView5 = this.LJIILIIL;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(0);
                }
                DuxDivider duxDivider2 = this.LJIILJJIL;
                if (duxDivider2 != null) {
                    duxDivider2.setVisibility(0);
                }
                DuxTextView duxTextView6 = this.LJIILL;
                if (duxTextView6 != null) {
                    duxTextView6.setVisibility(0);
                }
                DuxTextView duxTextView7 = this.LJIILIIL;
                if (duxTextView7 != null) {
                    VisualSearchViewModel visualSearchViewModel2 = this.LJIIJ;
                    if (visualSearchViewModel2 != null) {
                        str = visualSearchViewModel2.j;
                    }
                    duxTextView7.setText(str);
                }
                DuxTextView duxTextView8 = this.LJIILIIL;
                if (duxTextView8 != null) {
                    duxTextView8.setTextColor(this.LJIIZILJ);
                }
                LJ();
                MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ3 = LJIIIIZZ();
                if (mutableLiveDataLJIIIIZZ3 != null) {
                    mutableLiveDataLJIIIIZZ3.removeObserver(this.LJJIIJZLJL);
                }
                LinearLayout linearLayout10 = this.LJIIIIZZ;
                if (linearLayout10 == null) {
                    return;
                }
                linearLayout10.requestLayout();
                return;
            }
            View view3 = this.LIZJ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            RecyclerView recyclerView3 = this.LIZLLL;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            LinearLayout linearLayout11 = this.LJIIIIZZ;
            if (linearLayout11 != null) {
                linearLayout11.setVisibility(0);
            }
            LinearLayout linearLayout12 = this.LJIIIIZZ;
            if (linearLayout12 != null && (layoutParams2 = linearLayout12.getLayoutParams()) != null) {
                layoutParams2.width = (int) (this.LJIJI + (((Number) this.LJIJJ.getValue()).intValue() * f));
            }
            LinearLayout linearLayout13 = this.LJIIIIZZ;
            if (linearLayout13 != null && (layoutParams = linearLayout13.getLayoutParams()) != null) {
                layoutParams.height = (int) (this.LJIL + (this.LJJ * f));
            }
            LinearLayout linearLayout14 = this.LJIIIIZZ;
            if (linearLayout14 != null) {
                linearLayout14.setBackground(LJI(f));
            }
            if (f < 1.0f) {
                RoundCornerImageView roundCornerImageView3 = this.LJIIL;
                if (roundCornerImageView3 != null) {
                    roundCornerImageView3.setVisibility(8);
                }
                DuxTextView duxTextView9 = this.LJIILIIL;
                if (duxTextView9 != null) {
                    duxTextView9.setVisibility(8);
                }
                DuxDivider duxDivider3 = this.LJIILJJIL;
                if (duxDivider3 != null) {
                    duxDivider3.setVisibility(8);
                }
                DuxTextView duxTextView10 = this.LJIILL;
                if (duxTextView10 != null) {
                    duxTextView10.setVisibility(8);
                }
                MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ4 = LJIIIIZZ();
                if (mutableLiveDataLJIIIIZZ4 != null) {
                    mutableLiveDataLJIIIIZZ4.removeObserver(this.LJJIIJZLJL);
                }
            } else {
                RoundCornerImageView roundCornerImageView4 = this.LJIIL;
                if (roundCornerImageView4 != null) {
                    roundCornerImageView4.setVisibility(0);
                }
                DuxTextView duxTextView11 = this.LJIILIIL;
                if (duxTextView11 != null) {
                    duxTextView11.setVisibility(0);
                }
                DuxDivider duxDivider4 = this.LJIILJJIL;
                if (duxDivider4 != null) {
                    duxDivider4.setVisibility(0);
                }
                DuxTextView duxTextView12 = this.LJIILL;
                if (duxTextView12 != null) {
                    duxTextView12.setVisibility(0);
                }
                DuxTextView duxTextView13 = this.LJIILIIL;
                if (duxTextView13 != null) {
                    MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ5 = LJIIIIZZ();
                    if (mutableLiveDataLJIIIIZZ5 == null || (value = mutableLiveDataLJIIIIZZ5.getValue()) == null || (text = value.getText()) == null) {
                        text = (String) SearchVisionDynamicTextSearchBoxPHExp.LIZ.getValue();
                    }
                    duxTextView13.setText(text);
                }
                LJ();
                DuxTextView duxTextView14 = this.LJIILIIL;
                if (duxTextView14 != null) {
                    duxTextView14.setTextColor(this.LJIILLIIL);
                }
                Fragment fragment = this.LJI;
                if (fragment != null && (mutableLiveDataLJIIIIZZ = LJIIIIZZ()) != null) {
                    mutableLiveDataLJIIIIZZ.observe(fragment, this.LJJIIJZLJL);
                }
            }
            LinearLayout linearLayout15 = this.LJIIIIZZ;
            if (linearLayout15 == null) {
                return;
            }
            linearLayout15.requestLayout();
            return;
        }
        View view4 = this.LIZJ;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        RecyclerView recyclerView4 = this.LIZLLL;
        if (recyclerView4 != null) {
            recyclerView4.setVisibility(0);
        }
        LinearLayout linearLayout16 = this.LJIIIIZZ;
        if (linearLayout16 != null) {
            linearLayout16.setVisibility(8);
        }
        MutableLiveData<BoxSuggestWord> mutableLiveDataLJIIIIZZ6 = LJIIIIZZ();
        if (mutableLiveDataLJIIIIZZ6 == null) {
            return;
        }
        mutableLiveDataLJIIIIZZ6.removeObserver(this.LJJIIJZLJL);
    }

    @Override // X.AbstractC1194640h5H
    public final void LIZLLL(VisualSearchResultMainFragment fragment, View view, RecyclerView recyclerView, VisualSearchBehavior visualSearchBehavior, FragmentActivity activity, ACListenerS63S0100000_26 searchBtnClickListener, ACListenerS63S0100000_26 searchTextBtnClickListener) {
        LinearLayout linearLayout;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchBtnClickListener, "searchBtnClickListener");
        Intrinsics.checkNotNullParameter(searchTextBtnClickListener, "searchTextBtnClickListener");
        super.LIZLLL(fragment, view, recyclerView, visualSearchBehavior, activity, searchBtnClickListener, searchTextBtnClickListener);
        this.LJIIJ = C1194790h5W.LIZ(activity);
        LinearLayout linearLayout2 = null;
        ViewParent parent = null;
        linearLayout2 = null;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d44df, (ViewGroup) null);
        if ((viewInflate instanceof LinearLayout) && (linearLayout = (LinearLayout) viewInflate) != null) {
            this.LJIIL = (RoundCornerImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._4xy_res_0x7f0ac86d);
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._4x2_res_0x7f0ac871);
            if (duxTextView != null) {
                duxTextView.setMaxWidth(LJII() - ((int) C850710XIs.LIZIZ(50)));
            } else {
                duxTextView = null;
            }
            this.LJIILIIL = duxTextView;
            if (C1194680h5L.LIZ()) {
                this.LJIILJJIL = (DuxDivider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._4x0_res_0x7f0ac86f);
                DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._4x1_res_0x7f0ac870);
                this.LJIILL = duxTextView2;
                if (duxTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, searchTextBtnClickListener);
                }
            }
            if (view != null) {
                parent = view.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.addView(linearLayout, this.LJIIIZ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, searchBtnClickListener);
            linearLayout2 = linearLayout;
        }
        this.LJIIIIZZ = linearLayout2;
        LJIIIZ();
    }
}
