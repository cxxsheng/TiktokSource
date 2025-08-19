package com.bytedance.android.livesdkapi.util;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class StatisticsItem {
    public final String LIZ;
    public final List<BehaviorSubject<Long>> LIZIZ;
    public final CompositeDisposable LIZJ;

    public final List<BehaviorSubject<Long>> getConcernList() {
        return this.LIZIZ;
    }

    public final CompositeDisposable getDiposable() {
        return this.LIZJ;
    }

    public final String getType() {
        return this.LIZ;
    }

    public StatisticsItem(String type, List<BehaviorSubject<Long>> concernList, CompositeDisposable diposable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(concernList, "concernList");
        Intrinsics.checkNotNullParameter(diposable, "diposable");
        this.LIZ = type;
        this.LIZIZ = concernList;
        this.LIZJ = diposable;
    }
}
