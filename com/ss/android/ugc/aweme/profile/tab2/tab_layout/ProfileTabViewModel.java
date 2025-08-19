package com.ss.android.ugc.aweme.profile.tab2.tab_layout;

import X.C10HS;
import X.C10SJ;
import X.C10SM;
import X.C373950Eec;
import androidx.lifecycle.ViewModelKt;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ezviewmodel.EzViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS26S1101000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS9S0111000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes33.dex */
public final class ProfileTabViewModel extends EzViewModel<C373950Eec> {
    public C373950Eec b;

    public ProfileTabViewModel() {
        super(new C373950Eec(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void gl1(PagerAdapter pagerAdapter) {
        if (pagerAdapter == null) {
            return;
        }
        setState(new ALambdaS922S0100000_38(pagerAdapter, 751));
    }

    public static String hl1(String str) {
        if (!C10HS.LIZ() || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "w", false, 2, (Object) null)) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace$default(str, "w", "万", false, 4, (Object) null);
    }

    public final int dl1(DmtTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(Zk1().a, tab.getPosition());
        if (c10sj != null) {
            return c10sj.LIZ;
        }
        return -1;
    }

    public final Job el1(Function2<? super List<C10SM>, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return Yk1(this.a.LIZJ, null, new ProfileTabViewModel$onEachDiffResult$1(this, action, null));
    }

    public final int cl1(int i) {
        Iterator<C10SJ> it = Zk1().a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().LIZ != i) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public final void jl1(String contentDesc) {
        Intrinsics.checkNotNullParameter(contentDesc, "contentDesc");
        int iCl1 = cl1(0);
        C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(((C373950Eec) this.a.LIZIZ).a, iCl1);
        if (c10sj != null && !Intrinsics.areEqual(c10sj.LJI, contentDesc)) {
            setState(new ALambdaS26S1101000_38(iCl1, c10sj, contentDesc, 3));
        }
    }

    public final void ll1(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        kl1(cl1(i), text);
    }

    public final void ml1(int i, boolean z) {
        C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(Zk1().a, i);
        if (c10sj != null && c10sj.LIZLLL != z) {
            setState(new ALambdaS9S0111000_38(i, c10sj, z, 0));
        }
    }

    public final void nl1(int i, boolean z) {
        C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(Zk1().a, i);
        if (c10sj != null && c10sj.LIZJ != z) {
            setState(new ALambdaS9S0111000_38(i, c10sj, z, 1));
        }
    }

    public final void kl1(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(((C373950Eec) this.a.LIZIZ).a, i);
        if (c10sj == null) {
            return;
        }
        String strHl1 = hl1(text);
        if (!Intrinsics.areEqual(c10sj.LIZIZ, strHl1)) {
            setState(new ALambdaS26S1101000_38(i, c10sj, strHl1, 4));
        }
    }

    public static List bl1(C373950Eec c373950Eec, C373950Eec newState) {
        int size;
        Object orNull;
        C10SM c10sm;
        DiffType diffType;
        List<C10SJ> list;
        List<C10SJ> list2;
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (c373950Eec != null && (list2 = c373950Eec.a) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        List list3 = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, Math.max(size, newState.a.size())));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (c373950Eec != null && (list = c373950Eec.a) != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
            } else {
                orNull = null;
            }
            C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(newState.a, iIntValue);
            if (orNull == null) {
                c10sm = new C10SM(DiffType.Added, c10sj);
            } else if (c10sj == null) {
                c10sm = new C10SM(DiffType.Deleted, null);
            } else {
                if (Intrinsics.areEqual(orNull, c10sj)) {
                    diffType = DiffType.UnChanged;
                } else {
                    diffType = DiffType.Changed;
                }
                c10sm = new C10SM(diffType, c10sj);
            }
            arrayList.add(c10sm);
        }
        return arrayList;
    }

    public static Job fl1(ProfileTabViewModel profileTabViewModel, KProperty1 prop1, KProperty1 prop2, Function3 action) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(action, "action");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(profileTabViewModel), EmptyCoroutineContext.INSTANCE, null, new ProfileTabViewModel$onEachItemState2$1(profileTabViewModel, prop1, prop2, action, null), 2, null);
    }

    public static void il1(ProfileTabViewModel profileTabViewModel, final int i, String text, final Boolean bool) {
        final Boolean bool2 = null;
        Intrinsics.checkNotNullParameter(text, "text");
        final C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(((C373950Eec) profileTabViewModel.a.LIZIZ).a, i);
        if (c10sj != null) {
            final String strHl1 = hl1(text);
            profileTabViewModel.setState(new Function1<C373950Eec, C373950Eec>() { // from class: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$setStateAtPosition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C373950Eec invoke(C373950Eec c373950Eec) {
                    C10SJ c10sjLIZ;
                    boolean zBooleanValue;
                    boolean zBooleanValue2;
                    boolean zBooleanValue3;
                    C373950Eec setState = c373950Eec;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, setState.a.size()));
                    int i2 = i;
                    C10SJ c10sj2 = c10sj;
                    String str = strHl1;
                    Boolean bool3 = bool2;
                    Boolean bool4 = bool;
                    Boolean bool5 = bool2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (iIntValue == i2) {
                            if (bool3 != null) {
                                zBooleanValue = bool3.booleanValue();
                            } else {
                                zBooleanValue = c10sj2.LIZJ;
                            }
                            if (bool4 != null) {
                                zBooleanValue2 = bool4.booleanValue();
                            } else {
                                zBooleanValue2 = c10sj2.LIZJ;
                            }
                            if (bool5 != null) {
                                zBooleanValue3 = bool5.booleanValue();
                            } else {
                                zBooleanValue3 = c10sj2.LIZJ;
                            }
                            c10sjLIZ = C10SJ.LIZ(c10sj2, 0, str, zBooleanValue, zBooleanValue2, zBooleanValue3, null, 97);
                        } else {
                            c10sjLIZ = setState.a.get(iIntValue);
                        }
                        arrayList.add(c10sjLIZ);
                    }
                    return new C373950Eec(arrayList);
                }
            });
        }
    }
}
