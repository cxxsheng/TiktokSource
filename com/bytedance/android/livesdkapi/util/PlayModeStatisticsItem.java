package com.bytedance.android.livesdkapi.util;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PlayModeStatisticsItem extends StatisticsItem {
    public final int LIZLLL;

    public final int getPlaymode() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayModeStatisticsItem(int i, String type, List<BehaviorSubject<Long>> concernList, CompositeDisposable diposable) {
        super(type, concernList, diposable);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(concernList, "concernList");
        Intrinsics.checkNotNullParameter(diposable, "diposable");
        this.LIZLLL = i;
    }
}
