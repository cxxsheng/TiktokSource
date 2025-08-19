package com.bytedance.creativex.mediaimport.preview.internal.main;

import X.C0GR3;
import X.C0GX3;
import X.C0MBO;
import X.C0MBP;
import X.C0MBQ;
import X.C0MBS;
import X.C568450MBc;
import X.InterfaceC546960LQl;
import X.InterfaceC567940M9d;
import X.InterfaceC568000M9j;
import X.InterfaceC568100M9t;
import X.InterfaceC568420MAz;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MaterialAndPreviewCombiner {
    public final Function0<C0MBQ> LIZ;
    public final Function0<InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem>> LIZIZ;
    public final Function0<C0MBP<InterfaceC568000M9j>> LIZJ;
    public final C0GX3 LIZLLL;
    public final Lazy LJ;
    public final C0MBS LJFF;
    public final CompositeDisposable LJI;
    public State LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final void LIZ() {
        LIZIZ(State.MATERIAL_LIST_SHOW, false);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State HIDE;
        public static final State MATERIAL_LIST_SHOW;
        public static final State PREVIEW_SHOW;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("PREVIEW_SHOW", 0);
            PREVIEW_SHOW = state;
            State state2 = new State("MATERIAL_LIST_SHOW", 1);
            MATERIAL_LIST_SHOW = state2;
            State state3 = new State("HIDE", 2);
            HIDE = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZIZ(State state, boolean z) {
        C0MBP c0mbp;
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        State state2 = this.LJII;
        if (state2 == state) {
            return;
        }
        int i = C0MBO.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (state2 == State.PREVIEW_SHOW) {
                    C0MBP c0mbp2 = (C0MBP) this.LJIIJ.getValue();
                    if (c0mbp2 != null) {
                        c0mbp2.exit();
                    }
                    ((C0MBQ) this.LJIIIZ.getValue()).hide();
                }
                if (state2 == State.MATERIAL_LIST_SHOW && !z) {
                    ((C0MBQ) this.LJIIIZ.getValue()).hide();
                }
            }
        } else if (state2 == State.PREVIEW_SHOW) {
            if (!z && (c0mbp = (C0MBP) this.LJIIJ.getValue()) != null) {
                c0mbp.exit();
            }
        } else {
            ((C0MBQ) this.LJIIIZ.getValue()).show();
        }
        this.LJII = state;
        if (!this.LJFF.LIZ) {
            State state3 = State.HIDE;
            if (state2 == state3) {
                C0GX3 c0gx33 = this.LIZLLL;
                if (c0gx33 != null) {
                    c0gx33.LJJLIL((C0GR3) this.LJ.getValue());
                    return;
                }
                return;
            }
            if (state != state3 || (c0gx32 = this.LIZLLL) == null) {
                return;
            }
            c0gx32.LJJIJIIJIL((C0GR3) this.LJ.getValue());
            return;
        }
        State state4 = State.PREVIEW_SHOW;
        if (state2 == state4) {
            C0GX3 c0gx34 = this.LIZLLL;
            if (c0gx34 == null) {
                return;
            }
            c0gx34.LJJIJIIJIL((C0GR3) this.LJ.getValue());
            return;
        }
        if (state != state4 || (c0gx3 = this.LIZLLL) == null) {
            return;
        }
        c0gx3.LJJLIL((C0GR3) this.LJ.getValue());
    }

    public MaterialAndPreviewCombiner(Function0 materialSelectViewProvider, Function0 viewModelProvider, Function0 function0, C0GX3 c0gx3) {
        Intrinsics.checkNotNullParameter(materialSelectViewProvider, "materialSelectViewProvider");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = materialSelectViewProvider;
        this.LIZIZ = viewModelProvider;
        this.LIZJ = function0;
        this.LIZLLL = c0gx3;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 20));
        this.LJFF = new C0MBS();
        this.LJI = new CompositeDisposable();
        this.LJII = State.HIDE;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 19));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 18));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 21));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(InterfaceC568000M9j interfaceC568000M9j, int i, MaterialSelectedState materialSelectedState, InterfaceC546960LQl interfaceC546960LQl) {
        MutableLiveData mutableLiveDataQ71;
        List<InterfaceC568000M9j> listEmptyList;
        IFolderItem iFolderItem;
        List<IGroupItem> listB4;
        IGroupItem iGroupItem;
        List<IGroupItem> listB42;
        IGroupItem iGroupItem2;
        MutableLiveData mutableLiveDataFT0;
        Pair pair;
        int iIndexOf = i;
        if (this.LIZJ != null && this.LJIIJ.getValue() != null) {
            InterfaceC546960LQl interfaceC546960LQl2 = null;
            if (interfaceC546960LQl != null) {
                InterfaceC567940M9d interfaceC567940M9dLIZLLL = ((InterfaceC568100M9t) this.LJIIIIZZ.getValue()).LIZLLL();
                if (interfaceC567940M9dLIZLLL != null && (mutableLiveDataFT0 = interfaceC567940M9dLIZLLL.FT0()) != null && (pair = (Pair) mutableLiveDataFT0.getValue()) != null) {
                    iFolderItem = (IFolderItem) pair.getFirst();
                } else {
                    iFolderItem = null;
                }
                if (this.LJFF.LIZIZ) {
                    if (iFolderItem == null || (listB42 = iFolderItem.B4(interfaceC546960LQl, null)) == null || (iGroupItem2 = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) listB42)) == null || (listEmptyList = iGroupItem2.nw()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                } else if (iFolderItem == null || (listB4 = iFolderItem.B4(BuiltInMaterialType.IMAGE, null)) == null || (iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) listB4)) == null || (listEmptyList = iGroupItem.nw()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                InterfaceC568420MAz interfaceC568420MAzLIZ = ((InterfaceC568100M9t) this.LJIIIIZZ.getValue()).LIZ();
                if (interfaceC568420MAzLIZ == null || (mutableLiveDataQ71 = interfaceC568420MAzLIZ.Q71()) == null) {
                    return;
                } else {
                    listEmptyList = (List) mutableLiveDataQ71.getValue();
                }
            }
            if (listEmptyList != null) {
                boolean z = this.LJFF.LIZIZ;
                if (z) {
                    interfaceC546960LQl2 = interfaceC546960LQl;
                }
                if (interfaceC546960LQl != null && !z) {
                    iIndexOf = listEmptyList.indexOf(interfaceC568000M9j);
                }
                ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(interfaceC546960LQl, this, 6);
                C0MBP c0mbp = (C0MBP) this.LJIIJ.getValue();
                if (c0mbp != null && c0mbp.LIZIZ(new C568450MBc(interfaceC568000M9j, listEmptyList, iIndexOf, materialSelectedState, interfaceC546960LQl2, aLambdaS486S0200000_13))) {
                    LIZIZ(State.PREVIEW_SHOW, false);
                }
            }
        }
    }
}
