package com.dragon.reader.lib.util.exfunction;

import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PageExKt {
    public static final int getAllLinesSize(List<? extends IDragonPage> list) {
        int size = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                size += ((IDragonPage) it.next()).getLineList().size();
            }
        }
        return size;
    }

    public static final List<IDragonLine> LIZ(List<? extends IDragonPage> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(CollectionsKt___CollectionsJvmKt.filterIsInstance(((IDragonPage) it.next()).getLineList(), AbsMarkingLine.class));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static final <R extends IDragonLine> List<R> getAllLines(List<? extends IDragonPage> list, Class<R> cls) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(CollectionsKt___CollectionsJvmKt.filterIsInstance(((IDragonPage) it.next()).getLineList(), cls));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static final String LIZIZ(List<? extends IDragonPage> list, Function1<? super AbsMarkingLine, Boolean> function1) {
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Iterator<IDragonLine> it2 = ((IDragonPage) it.next()).getLineList().iterator();
                while (it2.hasNext()) {
                    IDragonLine next = it2.next();
                    if ((next instanceof AbsMarkingLine) && (function1 == null || function1.invoke(next).booleanValue())) {
                        sb.append(((AbsMarkingLine) next).getText().getText());
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
            return string;
        }
        return "";
    }
}
