package com.ss.android.ugc.aweme.localize.data.database.wcdb;

import X.C20445214sZ;
import X.C377670Ekc;
import X.C377810Ekq;
import X.C377820Ekr;
import X.C377910El0;
import X.C378200ElT;
import X.C381810ErI;
import X.InterfaceC377640EkZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Expression;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class WCDBTableDao<E> implements InterfaceC377640EkZ<E> {
    public final Database LIZ;
    public final String LIZIZ;
    public final TableBinding<E> LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC377640EkZ
    public final String LJII() {
        return "real";
    }

    @Override // X.InterfaceC377640EkZ
    public final String tableName() {
        return this.LIZIZ;
    }

    public final Table<E> LJIIJ() {
        return (Table) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC377640EkZ
    public final String LJIIIIZZ() {
        Field<E>[] fieldArrAllBindingFields = this.LIZJ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields, "allBindingFields(...)");
        for (Field<E> field : fieldArrAllBindingFields) {
            if (field.isPrimaryKey()) {
                String name = field.getName();
                if (name != null) {
                    return name;
                }
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LIZ(C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C377670Ekc<Unit> c377670EkcLJIIL = LJIIL(new ALambdaS282S0300000_8(whereExpression, (C377810Ekq) this, objectRef, (Ref.ObjectRef<Expression>) 41));
        LJIIIZ(c377670EkcLJIIL, "delete", (Expression) objectRef.element);
        return c377670EkcLJIIL;
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LIZIZ(List<? extends E> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return LJIIL(new ALambdaS533S0200000_8(this, items, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc LIZJ(C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C377670Ekc c377670EkcLJIIL = LJIIL(new ALambdaS282S0300000_8(whereExpression, (C377810Ekq) this, objectRef, (Ref.ObjectRef<Expression>) 42));
        LJIIIZ(c377670EkcLJIIL, "queryRow", (Expression) objectRef.element);
        return c377670EkcLJIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Integer> LIZLLL(C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C377670Ekc<Integer> c377670EkcLJIIL = LJIIL(new ALambdaS282S0300000_8(whereExpression, (C377810Ekq) this, objectRef, (Ref.ObjectRef<Expression>) 40));
        LJIIIZ(c377670EkcLJIIL, "count", (Expression) objectRef.element);
        return c377670EkcLJIIL;
    }

    public static C377670Ekc LJIIL(Function0 function0) {
        Object objCreateFailure;
        try {
            objCreateFailure = function0.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.dat.dat1.wc.WCDBTableDao", "safeExecute", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return C377820Ekr.LIZIZ(objCreateFailure);
        }
        return C377820Ekr.LIZ(C20445214sZ.LIZ(Result.m1869exceptionOrNullimpl(objCreateFailure)));
    }

    public final int LJIIJJI(Expression expression) {
        Field<E>[] fieldArrAllBindingFields = this.LIZJ.allBindingFields();
        Intrinsics.checkNotNullExpressionValue(fieldArrAllBindingFields, "allBindingFields(...)");
        for (Field<E> field : fieldArrAllBindingFields) {
            if (field.isPrimaryKey()) {
                Select<E> selectPrepareSelect = LJIIJ().prepareSelect();
                selectPrepareSelect.select(field);
                if (expression != null) {
                    selectPrepareSelect.where(expression);
                }
                return selectPrepareSelect.allObjects().size();
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc LJ(List columns, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C377670Ekc c377670EkcLJIIL = LJIIL(new ALambdaS129S0400000_8(columns, (List<String>) whereExpression, (C377810Ekq) this, (WCDBTableDao<Object>) objectRef, (Ref.ObjectRef<Expression>) 2));
        LJIIIZ(c377670EkcLJIIL, "queryColumns", (Expression) objectRef.element);
        return c377670EkcLJIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LJFF(C377910El0 columnValue, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(columnValue, "columnValue");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C377670Ekc<Unit> c377670EkcLJIIL = LJIIL(new ALambdaS129S0400000_8(columnValue, (C377910El0) whereExpression, (C377810Ekq) this, objectRef, (Ref.ObjectRef<Expression>) 3));
        LJIIIZ(c377670EkcLJIIL, "updateColumn", (Expression) objectRef.element);
        return c377670EkcLJIIL;
    }

    public WCDBTableDao(Database db, String tableName, TableBinding<E> tableBinding) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(tableBinding, "tableBinding");
        this.LIZ = db;
        this.LIZIZ = tableName;
        this.LIZJ = tableBinding;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 319));
    }

    public static void LJIIIZ(C377670Ekc c377670Ekc, String str, Expression expression) {
        String description;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("-> ");
        if (expression != null) {
            description = expression.getDescription();
        } else {
            description = null;
        }
        sb.append(description);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c377670Ekc.LIZJ = strRelease;
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LJI(List<C378200ElT> values, List<String> columns, C377810Ekq whereExpression) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                arrayList.add(C381810ErI.LIZLLL((C378200ElT) it.next()));
            }
            objCreateFailure = (Value[]) arrayList.toArray(new Value[0]);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.dat.dat1.wc.WCDBTableDao", "updateRow", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("value transfer failed, ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            return C377820Ekr.LIZ(new LocalizeDbException(StringBuilderCache.release(sb), 0));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Value[] valueArr = (Value[]) objCreateFailure;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(columns, 10));
        Iterator<T> it2 = columns.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Column((String) it2.next()));
        }
        Column[] columnArr = (Column[]) arrayList2.toArray(new Column[0]);
        if (valueArr != null && valueArr.length == columns.size()) {
            return LJIIL(new ALambdaS129S0400000_8(whereExpression, (C377810Ekq) this, valueArr, (Value[]) columnArr, (Column[]) 4));
        }
        return C377820Ekr.LIZ(new LocalizeDbException("value size not equal column size", 0));
    }
}
