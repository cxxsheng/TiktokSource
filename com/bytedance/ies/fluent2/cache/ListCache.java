package com.bytedance.ies.fluent2.cache;

import X.C1AF4;
import X.C1AFG;
import X.C1AFH;
import X.C1AFJ;
import X.InterfaceC2180411AEy;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS647S0200000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ListCache<V> implements InterfaceC2180411AEy<V> {
    public final Object LIZ;
    public final LogConfig<V> LIZIZ;
    public List<V> LIZJ;
    public Function2<? super List<? extends ChangeEvent<V>>, Object, Boolean> LIZLLL;
    public final C1AFJ<Pair<C1AFH, ChangeEvent<V>>> LJ;
    public final C1AFJ<C1AFH> LJFF;
    public final C1AFJ<Pair<C1AFH, Throwable>> LJI;
    public final String LJII;

    @Override // X.InterfaceC2180411AEy
    public final C1AFJ LIZLLL() {
        return this.LJFF;
    }

    public String LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC2180421AEz
    public final List<V> get() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2180421AEz
    public final int size() {
        return this.LIZJ.size();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size is ");
        sb.append(this.LIZJ.size());
        sb.append(", [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZJ, null, null, null, 0, null, new ALambdaS930S0100000_46(this, 4), 31, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2180411AEy
    public void LJII(Function2<? super List<? extends ChangeEvent<V>>, Object, Boolean> function2) {
        this.LIZLLL = function2;
    }

    @Override // X.InterfaceC2180421AEz
    public final int LJIIIZ(Aweme aweme) {
        return this.LIZJ.indexOf(aweme);
    }

    @Override // X.InterfaceC2180421AEz
    public final V get(int i) {
        return this.LIZJ.get(i);
    }

    @Override // X.InterfaceC2180411AEy
    public final C1AF4<V> LJFF(C1AFH source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C1AFG(new ALambdaS647S0200000_46((ListCache) this, source, (C1AFH) 0));
    }

    public final C1AFJ<ChangeEvent<V>> LJIIJ(Function1<? super C1AFH, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return this.LJ.LIZIZ(new ALambdaS928S0100000_44(filter, (Function1<? super C1AFH, Boolean>) 2)).LIZJ(AFLambdaS403S0000000_44.get$arr$(5));
    }

    public ListCache(LogConfig logConfig) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = null;
        this.LIZIZ = logConfig;
        this.LIZJ = arrayList;
        this.LJ = new C1AFJ<>(false);
        this.LJFF = new C1AFJ<>(false);
        this.LJI = new C1AFJ<>(false);
        this.LJII = "ListCache";
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [V, java.lang.Object] */
    @Override // X.InterfaceC2180421AEz
    public final V LIZIZ(Function1<? super V, Boolean> predict) {
        Intrinsics.checkNotNullParameter(predict, "predict");
        for (V v : this.LIZJ) {
            if (predict.invoke(v).booleanValue()) {
                return v;
            }
        }
        return null;
    }

    public final void LJIILJJIL(ChangeEvent<V> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        if (i == -1) {
            if (event.LIZLLL.size() == 1) {
                int iIndexOf = this.LIZJ.indexOf(event.LIZLLL.get(0));
                event.LIZIZ = iIndexOf;
                this.LIZJ.remove(iIndexOf);
                return;
            }
            this.LIZJ.removeAll(event.LIZLLL);
            return;
        }
        event.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZJ.subList(i, event.LJ + i));
        ListIterator<V> listIterator = this.LIZJ.listIterator(event.LIZIZ);
        for (int i2 = 0; i2 < event.LJ; i2++) {
            listIterator.next();
            listIterator.remove();
        }
    }

    public final void LJIILL(ChangeEvent<V> event, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        event.LIZLLL = new ArrayList(this.LIZJ);
        this.LIZJ.clear();
        if (!items.isEmpty()) {
            this.LIZJ.addAll(items);
        }
    }

    public final void LJIJ(ChangeEvent<V> event, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        int i = event.LIZIZ;
        if (i == -1) {
            for (Object obj : items) {
                int iIndexOf = this.LIZJ.indexOf(obj);
                if (iIndexOf != -1) {
                    this.LIZJ.set(iIndexOf, obj);
                    event.LIZIZ = iIndexOf;
                }
            }
            event.LIZLLL = event.LIZJ;
            return;
        }
        ListIterator<V> listIterator = this.LIZJ.listIterator(i);
        event.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZJ.subList(i, event.LJ + i));
        for (int i2 = 0; i2 < event.LJ; i2++) {
            listIterator.next();
            listIterator.set(items.get(i2));
        }
    }

    public final boolean LJI(List<? extends ChangeEvent<V>> events, C1AFH source) {
        ChangeEvent changeEvent;
        Function1<V, String> function1;
        String string;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(source, "source");
        String string2 = null;
        try {
            changeEvent = null;
            for (ChangeEvent<V> changeEvent2 : events) {
                try {
                    try {
                        int i = changeEvent2.LIZ;
                        List<? extends V> items = changeEvent2.LIZJ;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 4) {
                                    if (i != 8) {
                                        if (i == 16) {
                                            List<V> list = this.LIZJ;
                                            int i2 = changeEvent2.LIZIZ;
                                            List<V> listSubList = list.subList(i2, changeEvent2.LJ + i2);
                                            List list2 = CollectionsKt___CollectionsKt.toList(listSubList);
                                            listSubList.clear();
                                            this.LIZJ.addAll(changeEvent2.LJFF, list2);
                                            source.LIZLLL |= 16;
                                        }
                                    } else {
                                        LJIJ(changeEvent2, items);
                                        source.LIZLLL |= 8;
                                    }
                                } else {
                                    LJIILL(changeEvent2, items);
                                    source.LIZLLL |= 4;
                                }
                            } else {
                                LJIILJJIL(changeEvent2);
                                source.LIZLLL |= 2;
                            }
                        } else {
                            Intrinsics.checkNotNullParameter(items, "items");
                            int size = changeEvent2.LIZIZ;
                            if (size < 0) {
                                size += this.LIZJ.size() + 1;
                            }
                            this.LIZJ.addAll(size, items);
                            source.LIZLLL |= 1;
                        }
                        changeEvent2.LJII = CollectionsKt___CollectionsKt.toList(this.LIZJ);
                        changeEvent = changeEvent2;
                    } catch (Exception e) {
                        e = e;
                        changeEvent = changeEvent2;
                        CatcherTrace.reportThrowable(e, "c.b.ie.flu6.ca.ListCache", "commit$fluent2_release", "java/lang/Exception", ProfileManager.VERSION);
                        LogConfig<V> logConfig = this.LIZIZ;
                        if (logConfig != null) {
                            String strLJIIIIZZ = LJIIIIZZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("数据更新失败 —— ");
                            if (changeEvent != null && ((function1 = this.LIZIZ.LIZ) == null || (string2 = changeEvent.LIZ(function1)) == null)) {
                                string2 = changeEvent.toString();
                            }
                            sb.append((Object) string2);
                            sb.append("，操作来源：");
                            sb.append(source);
                            sb.append("，具体异常: ");
                            sb.append(Log.getStackTraceString(e));
                            logConfig.LIZ(strLJIIIIZZ, StringBuilderCache.release(sb));
                        }
                        this.LJI.LJ(new Pair<>(source, new CacheChangeException(e, changeEvent)));
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            LogConfig<V> logConfig2 = this.LIZIZ;
            if (logConfig2 == null) {
                return true;
            }
            String strLJIIIIZZ2 = LJIIIIZZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("数据更新成功 —— ");
            if (changeEvent == null) {
                string = null;
            } else {
                Function1<V, String> function12 = this.LIZIZ.LIZ;
                if (function12 == null || (string = changeEvent.LIZ(function12)) == null) {
                    string = changeEvent.toString();
                }
            }
            sb2.append((Object) string);
            sb2.append("，操作来源：");
            sb2.append(source);
            logConfig2.LIZ(strLJIIIIZZ2, StringBuilderCache.release(sb2));
            return true;
        } catch (Exception e3) {
            e = e3;
            changeEvent = null;
        }
    }

    public final void LJIJI(List<? extends ChangeEvent<V>> events, Function0<Unit> function0, C1AFH source) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(source, "source");
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            this.LJ.LJ(new Pair<>(source, it.next()));
        }
        this.LJFF.LJ(source);
        if (function0 != null) {
            function0.invoke();
        }
    }
}
