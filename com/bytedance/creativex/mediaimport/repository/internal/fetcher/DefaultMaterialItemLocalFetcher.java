package com.bytedance.creativex.mediaimport.repository.internal.fetcher;

import X.C0I30;
import X.C0I32;
import X.C0I35;
import X.C0IFB;
import X.C0IFC;
import X.C0M96;
import X.C0M9M;
import X.C0M9X;
import X.InterfaceC568000M9j;
import Y.AFunctionS444S0100000_10;
import android.database.Cursor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class DefaultMaterialItemLocalFetcher implements C0M96<InterfaceC568000M9j, C0IFC> {
    public final C0IFB LIZ;
    public final C0I30<InterfaceC568000M9j> LIZIZ;
    public final C0M9M LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C0M96
    public final Observable<Pair<C0IFC, List<InterfaceC568000M9j>>> LIZ(final int i, C0IFC c0ifc) {
        final C0IFC currentCursor = c0ifc;
        Intrinsics.checkNotNullParameter(currentCursor, "currentCursor");
        if (!currentCursor.LIZIZ) {
            Observable<Pair<C0IFC, List<InterfaceC568000M9j>>> observableJust = Observable.just(TuplesKt.to(currentCursor, CollectionsKt__CollectionsKt.emptyList()));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<Pair<C0IFC, List<InterfaceC568000M9j>>> observableDefaultIfEmpty = this.LIZ.LIZ(this.LIZJ).map(new AFunctionS444S0100000_10(new Function1<Cursor, Pair<? extends C0IFC, ? extends List<? extends InterfaceC568000M9j>>>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.fetcher.DefaultMaterialItemLocalFetcher$fetch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends C0IFC, ? extends List<? extends InterfaceC568000M9j>> invoke(Cursor cursor) {
                Cursor actualCursor = cursor;
                Intrinsics.checkNotNullParameter(actualCursor, "actualCursor");
                if (actualCursor.isClosed()) {
                    C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AlbumKit, LocalFetcher ");
                    sb.append(this.this$0.LIZJ.LIZ);
                    sb.append(" cursor is closed");
                    c0i35LIZIZ.i(StringBuilderCache.release(sb));
                    return TuplesKt.to(new C0IFC(currentCursor.LIZ, false), CollectionsKt__CollectionsKt.emptyList());
                }
                int i2 = currentCursor.LIZ;
                Triple tripleLIZ = ((C0I32) this.this$0.LIZLLL.getValue()).LIZ(actualCursor, i, i2);
                Object first = tripleLIZ.getFirst();
                int iIntValue = ((Number) tripleLIZ.getSecond()).intValue();
                C0I35 c0i35LIZIZ2 = C0M9X.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AlbumKit, LocalFetcher increased ");
                sb2.append(iIntValue);
                c0i35LIZIZ2.i(StringBuilderCache.release(sb2));
                return TuplesKt.to(new C0IFC(i2 + iIntValue, true), first);
            }
        }, 0)).defaultIfEmpty(TuplesKt.to(new C0IFC(currentCursor.LIZ, false), CollectionsKt__CollectionsKt.emptyList()));
        Intrinsics.checkNotNullExpressionValue(observableDefaultIfEmpty, "defaultIfEmpty(...)");
        return observableDefaultIfEmpty;
    }

    public DefaultMaterialItemLocalFetcher(C0IFB cursorProvider, C0I30<InterfaceC568000M9j> cursorParserProvider, C0M9M queryParam) {
        Intrinsics.checkNotNullParameter(cursorProvider, "cursorProvider");
        Intrinsics.checkNotNullParameter(cursorParserProvider, "cursorParserProvider");
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        this.LIZ = cursorProvider;
        this.LIZIZ = cursorParserProvider;
        this.LIZJ = queryParam;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 95));
    }
}
