package com.ss.android.ugc.aweme.localize.debug;

import X.AbstractC377830Eks;
import X.C374500EfV;
import X.C374520EfX;
import X.C374530EfY;
import X.C376300EiP;
import X.C376620Eiv;
import X.C376760Ej9;
import X.C377360Ek7;
import X.C377780Ekn;
import X.C378200ElT;
import X.C380580EpJ;
import X.InterfaceC376920EjP;
import X.InterfaceC377620EkX;
import com.GlobalProxyLancet;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.model.LocalizeColumns;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public class TableDataLoadVM {
    public final List<String> LIZ = (List) LocalizeColumns.LIZ.getValue();
    public String LIZIZ = "";
    public String LIZJ = "";
    public C374500EfV LIZLLL;
    public Function1<? super C374500EfV, Unit> LJ;
    public Job LJFF;

    public AbstractC377830Eks LIZIZ() {
        return C376300EiP.LIZIZ;
    }

    public TableDataLoadVM() {
        new Gson();
    }

    public void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TableDataLoadVM$load$1(this, null), 2, null);
    }

    public final void LJ(C374500EfV data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = data;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TableDataLoadVM$onDataChange$1(this, data, null), 2, null);
    }

    public final void LJFF(List<C374520EfX> rows) {
        C374500EfV c374500EfV = this.LIZLLL;
        if (c374500EfV != null) {
            List<String> displayColumns = c374500EfV.LIZ;
            List<String> allColumns = c374500EfV.LIZIZ;
            Intrinsics.checkNotNullParameter(displayColumns, "displayColumns");
            Intrinsics.checkNotNullParameter(allColumns, "allColumns");
            Intrinsics.checkNotNullParameter(rows, "rows");
            LJ(new C374500EfV(displayColumns, allColumns, rows));
        }
    }

    public final Object LIZLLL(Continuation<? super Unit> continuation) {
        Field field;
        String name;
        List<String> listEmptyList;
        String string;
        Object obj;
        Lazy lazy = TableConfigHelper.LIZ;
        C376760Ej9 c376760Ej9LJ = TableConfigHelper.LJ(this.LIZIZ);
        if (c376760Ej9LJ == null) {
            return Unit.INSTANCE;
        }
        TableBinding tableBindingLIZ = C380580EpJ.LIZ(c376760Ej9LJ);
        if (tableBindingLIZ == null) {
            Function1<? super C374500EfV, Unit> function1 = this.LJ;
            if (function1 != null) {
                function1.invoke(new C374500EfV(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
            }
            return Unit.INSTANCE;
        }
        InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(this.LIZIZ, OutAbilityKt.LIZ().LIZ());
        if (interfaceC376920EjPLIZ == null) {
            return Unit.INSTANCE;
        }
        Field[] fieldArrAllBindingFields = tableBindingLIZ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields, "allBindingFields(...)");
        int length = fieldArrAllBindingFields.length;
        int i = 0;
        while (true) {
            if (i < length) {
                field = fieldArrAllBindingFields[i];
                if (field.isPrimaryKey()) {
                    break;
                }
                i++;
            } else {
                field = null;
                break;
            }
        }
        if (field == null || (name = field.getName()) == null) {
            name = "";
        }
        this.LIZJ = name;
        Field[] fieldArrAllBindingFields2 = tableBindingLIZ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields2, "allBindingFields(...)");
        int length2 = fieldArrAllBindingFields2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            Field field2 = fieldArrAllBindingFields2[i2];
            if (field2.isPrimaryKey()) {
                field2.getName();
                break;
            }
            i2++;
        }
        Field[] fieldArrAllBindingFields3 = tableBindingLIZ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields3, "allBindingFields(...)");
        ArrayList arrayList = new ArrayList(fieldArrAllBindingFields3.length);
        for (Field field3 : fieldArrAllBindingFields3) {
            arrayList.add(field3.getName());
        }
        List<String> list = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (arrayList.contains(obj2)) {
                arrayList2.add(obj2);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS892S0100000_8(this, 306));
        C374530EfY c374530EfY = c376760Ej9LJ.LJ;
        if (c374530EfY == null || (listEmptyList = c374530EfY.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : mutableList) {
                if (listEmptyList.contains(obj3)) {
                    arrayList3.add(obj3);
                }
            }
            mutableList = arrayList3;
        } else if (mutableList.size() > 7) {
            mutableList = mutableList.subList(0, 7);
        }
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
        mutableList2.addAll(arrayList2);
        Field[] fieldArrAllBindingFields4 = tableBindingLIZ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields4, "allBindingFields(...)");
        int length3 = fieldArrAllBindingFields4.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                break;
            }
            Field field4 = fieldArrAllBindingFields4[i3];
            if (field4.isPrimaryKey()) {
                field4.getName();
                break;
            }
            i3++;
        }
        Field[] fieldArrAllBindingFields5 = tableBindingLIZ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields5, "allBindingFields(...)");
        ArrayList arrayList4 = new ArrayList(fieldArrAllBindingFields5.length);
        for (Field field5 : fieldArrAllBindingFields5) {
            arrayList4.add(field5.getName());
        }
        List<String> list2 = this.LIZ;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list2) {
            if (arrayList4.contains(obj4)) {
                arrayList5.add(obj4);
            }
        }
        List<String> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList3, (Function1) new ALambdaS892S0100000_8(this, 305));
        mutableList3.addAll(arrayList5);
        InterfaceC377620EkX interfaceC377620EkXLJ = interfaceC376920EjPLIZ.LJ();
        AbstractC377830Eks abstractC377830EksLIZIZ = LIZIZ();
        Lazy<Set<String>> lazy2 = StorageOperateParam.LIZLLL;
        List<C377780Ekn> listEmptyList2 = interfaceC377620EkXLJ.LJIIJ(mutableList3, abstractC377830EksLIZIZ, C377360Ek7.LIZIZ(null, "debug")).LIZ;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it = listEmptyList2.iterator();
        while (it.hasNext()) {
            List<C378200ElT> list3 = ((C377780Ekn) it.next()).LIZ;
            if (mutableList3.size() == list3.size()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = "";
                int i4 = 0;
                for (Object obj5 : mutableList3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(list3, i4);
                    if (c378200ElT == null || (obj = c378200ElT.LIZ) == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    if (Intrinsics.areEqual(obj5, this.LIZJ)) {
                        str = string;
                    }
                    linkedHashMap.put(obj5, string);
                    i4 = i5;
                }
                arrayList6.add(new C374520EfX(str, linkedHashMap));
            }
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new TableDataLoadVM$loadSuspend$4(this, new C374500EfV(mutableList2, mutableList3, arrayList6), null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$dropTable$1
            if (r0 == 0) goto L45
            r4 = r7
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$dropTable$1 r4 = (com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$dropTable$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L45
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 != r1) goto L4b
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM r1 = (com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.LJFF(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery r0 = new com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery
            r0.<init>()
            r4.L$0 = r5
            r4.label = r1
            java.lang.Object r0 = com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery.LIZIZ(r0, r6, r4)
            if (r0 != r2) goto L43
            return r2
        L43:
            r1 = r5
            goto L26
        L45:
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$dropTable$1 r4 = new com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$dropTable$1
            r4.<init>(r5, r7)
            goto L12
        L4b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$1
            if (r0 == 0) goto L74
            r7 = r11
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$1 r7 = (com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r8 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L31
            if (r0 == r3) goto L29
            if (r0 != r5) goto L7a
            kotlin.ResultKt.throwOnFailure(r8)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM r2 = (com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            int r0 = r10.length()
            if (r0 != 0) goto L40
            r9.LIZJ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            java.lang.String r2 = r10.toUpperCase()
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$rows$1 r0 = new com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$rows$1
            r0.<init>(r9, r2, r4)
            r7.L$0 = r9
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r8 != r6) goto L5d
            return r6
        L5d:
            r2 = r9
        L5e:
            java.util.List r8 = (java.util.List) r8
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$2 r0 = new com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$2
            r0.<init>(r2, r8, r4)
            r7.L$0 = r4
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r0 != r6) goto L26
            return r6
        L74:
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$1 r7 = new com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$1
            r7.<init>(r9, r11)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM.LJI(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
