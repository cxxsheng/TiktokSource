package com.ss.android.ugc.gamora.recorder.sticker.extention;

import X.C413310G2k;
import X.InterfaceC414400G6p;
import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.jedi.model.repository.SyncExtensions;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.cache.DirectUnitLruCache;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CategoryExtStickerEditor extends Repository implements InterfaceC414400G6p {
    public final SimpleFetcher<List<String>, EffectListResponse> a;
    public final MutableLiveData<LiveDataWrapper<EffectListResponse>> b;
    public final DirectUnitLruCache<EffectListResponse> c;
    public boolean d;
    public final MutableLiveData<LiveDataWrapper<EffectListResponse>> e;

    @Override // X.InterfaceC414400G6p
    public final MutableLiveData LJIIJJI() {
        return this.e;
    }

    public CategoryExtStickerEditor(C413310G2k categoryExtStickerFetcher) {
        Intrinsics.checkNotNullParameter(categoryExtStickerFetcher, "categoryExtStickerFetcher");
        this.a = categoryExtStickerFetcher;
        MutableLiveData<LiveDataWrapper<EffectListResponse>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        DirectUnitLruCache<EffectListResponse> directUnitLruCache = new DirectUnitLruCache<>();
        this.c = directUnitLruCache;
        this.d = true;
        SyncExtensions.keySyncTo$default(this, categoryExtStickerFetcher, directUnitLruCache, null, 2, null);
        this.e = mutableLiveData;
    }

    @Override // X.InterfaceC414400G6p
    public final Single<EffectListResponse> LJIILL(List<String> effectIds) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        if (!this.d) {
            return null;
        }
        this.d = false;
        return Single.fromObservable(CombineExtensionsKt.withCache(this.a, this.c, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(AFLambdaS422S0000000_9.get$arr$(81)).request(effectIds)).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1169), 104)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1170), 104));
    }
}
