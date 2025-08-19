package com.bytedance.creativex.mediaimport.repository.internal.cache;

import X.C0M7H;
import X.InterfaceC567640M7z;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.IDataIterator;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultMaterialItemDisposableIterator extends AtomicBoolean implements InterfaceC567640M7z<InterfaceC568000M9j> {
    public final Function0<List<InterfaceC568000M9j>> materialListProvider;

    public final Function0<List<InterfaceC568000M9j>> getMaterialListProvider() {
        return this.materialListProvider;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public boolean hasNext() {
        return get();
    }

    public int getPosition() {
        int size;
        if (get()) {
            synchronized (C0M7H.LIZ) {
                size = ((ArrayList) C0M7H.LIZIZ).size();
            }
            return size - 1;
        }
        return 0;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public Single<List<InterfaceC568000M9j>> next(int i) {
        return IDataIterator.DefaultImpls.LIZ(this, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultMaterialItemDisposableIterator(Function0<? extends List<? extends InterfaceC568000M9j>> materialListProvider) {
        super(false);
        Intrinsics.checkNotNullParameter(materialListProvider, "materialListProvider");
        this.materialListProvider = materialListProvider;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public Single<Pair<List<InterfaceC568000M9j>, Unit>> nextWithExtra(int i) {
        if (compareAndSet(false, true)) {
            Single<Pair<List<InterfaceC568000M9j>, Unit>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0IEn
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Pair<List<InterfaceC568000M9j>, Unit>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    List<InterfaceC568000M9j> listInvoke = this.LIZ.getMaterialListProvider().invoke();
                    C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AlbumKit, DefaultMaterialItemDisposableIterator hit cache size-> ");
                    sb.append(listInvoke.size());
                    c0i35LIZIZ.d(StringBuilderCache.release(sb));
                    emitter.onSuccess(TuplesKt.to(listInvoke, Unit.INSTANCE));
                }
            });
            Intrinsics.checkNotNull(singleCreate);
            return singleCreate;
        }
        Single<Pair<List<InterfaceC568000M9j>, Unit>> singleJust = Single.just(TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE));
        Intrinsics.checkNotNull(singleJust);
        return singleJust;
    }
}
