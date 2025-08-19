package com.ss.android.ugc.aweme.sticker.repository.internals.favorite;

import X.C0G4W;
import X.C0G4X;
import X.C0G50;
import X.C0G6F;
import X.C0GDR;
import X.C0RQX;
import X.C413980G4z;
import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.jedi.model.repository.SyncExtensions;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.api.FavoriteModifyFrom;
import com.ss.android.ugc.aweme.sticker.repository.cache.DirectUnitLruCache;
import com.ss.android.ugc.aweme.sticker.repository.internals.favorite.DefaultFavoriteStickerEditor;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import io.reactivex.Single;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class DefaultFavoriteStickerEditor extends Repository implements C0G6F {
    public final IFetcher<Unit, C0G4X, C0G4X, List<String>> a;
    public final SimpleFetcher<C0G50, FetchFavoriteListResponse> b;
    public final C0GDR c;
    public final DirectUnitLruCache<FetchFavoriteListResponse> d;
    public final MutableLiveData<LiveDataWrapper<FetchFavoriteListResponse>> e;
    public final MutableLiveData<Boolean> f;

    @Override // X.C0G7E
    public final DefaultFavoriteStickerEditor LJIJJLI() {
        return this;
    }

    @Override // X.C0G6F
    public final void dispose() {
        release();
    }

    @Override // X.C0G7E
    public final void LJIIIIZZ(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    @Override // X.C0G7E
    public final boolean LJIILIIL(String str) {
        FetchFavoriteListResponse direct;
        List<Effect> effects;
        if (str == null || (direct = this.d.getDirect(Unit.INSTANCE)) == null || (effects = direct.getEffects()) == null) {
            return false;
        }
        for (Object obj : effects) {
            if (Intrinsics.areEqual(((Effect) obj).getEffectId(), str)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.C0G7E
    public final boolean LJIIJ(Effect effect) {
        String effect_source_id;
        FetchFavoriteListResponse direct;
        List<Effect> effects;
        if (effect != null) {
            effect_source_id = effect.getEffectId();
        } else {
            effect_source_id = null;
        }
        if (C0RQX.LJIJI(effect)) {
            if (effect != null) {
                effect_source_id = effect.getEffect_source_id();
            } else {
                effect_source_id = null;
            }
        }
        if (effect_source_id == null || (direct = this.d.getDirect(Unit.INSTANCE)) == null || (effects = direct.getEffects()) == null) {
            return false;
        }
        for (Object obj : effects) {
            if (Intrinsics.areEqual(((Effect) obj).getEffectId(), effect_source_id)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJJI(FetchFavoriteListResponse fetchFavoriteListResponse, List<? extends Effect> list) {
        fetchFavoriteListResponse.setEffects(list);
        this.d.put(Unit.INSTANCE, fetchFavoriteListResponse);
        this.e.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, fetchFavoriteListResponse));
    }

    @Override // X.C0G7E
    public final Single<FetchFavoriteListResponse> LJ(boolean z, C0G50 request) {
        IFetcher iFetcherApplyStrategy;
        Intrinsics.checkNotNullParameter(request, "request");
        if (z) {
            iFetcherApplyStrategy = this.b;
        } else {
            iFetcherApplyStrategy = CombineExtensionsKt.withCache(this.b, this.d, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(AFLambdaS422S0000000_9.get$arr$(59));
        }
        Single<FetchFavoriteListResponse> singleDoOnError = Single.fromObservable(iFetcherApplyStrategy.request(request)).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 645), 70)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 646), 70));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public final void LJJ(final Effect effect, boolean z) {
        Object next;
        String effect_source_id;
        String effect_source_id2;
        final FetchFavoriteListResponse direct = this.d.getDirect(Unit.INSTANCE);
        if (direct == null) {
            return;
        }
        final List<? extends Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) direct.getEffects());
        if (z) {
            if (C0RQX.LJIJI(effect) && (effect_source_id2 = effect.getEffect_source_id()) != null && (!StringsKt__StringsKt.isBlank(effect_source_id2))) {
                C0GDR c0gdr = this.c;
                String effect_source_id3 = effect.getEffect_source_id();
                Intrinsics.checkNotNull(effect_source_id3);
                c0gdr.LIZ(CollectionsKt__CollectionsJVMKt.listOf(effect_source_id3), null, new IFetchEffectListByIdsListener(this) { // from class: X.0G51
                    public final /* synthetic */ DefaultFavoriteStickerEditor LIZJ;

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        mutableList.add(0, effect);
                        this.LIZJ.LJJI(direct, mutableList);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectListResponse effectListResponse) {
                        List<Effect> data;
                        EffectListResponse effectListResponse2 = effectListResponse;
                        Effect effect2 = effect;
                        if (effectListResponse2 != null) {
                            data = effectListResponse2.getData();
                        } else {
                            data = null;
                        }
                        if (data != null && !data.isEmpty()) {
                            Intrinsics.checkNotNull(effectListResponse2);
                            effect2 = effectListResponse2.getData().get(0);
                        }
                        mutableList.add(0, effect2);
                        this.LIZJ.LJJI(direct, mutableList);
                    }

                    {
                        this.LIZJ = this;
                    }
                });
                return;
            }
            mutableList.add(0, effect);
            LJJI(direct, mutableList);
            return;
        }
        Iterator<T> it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getEffectId(), effect.getEffectId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final Effect effect2 = (Effect) next;
        if (effect2 == null) {
            effect2 = effect;
        }
        if (C0RQX.LJIJI(effect) && (effect_source_id = effect.getEffect_source_id()) != null && (!StringsKt__StringsKt.isBlank(effect_source_id))) {
            C0GDR c0gdr2 = this.c;
            String effect_source_id4 = effect.getEffect_source_id();
            Intrinsics.checkNotNull(effect_source_id4);
            c0gdr2.LIZ(CollectionsKt__CollectionsJVMKt.listOf(effect_source_id4), null, new IFetchEffectListByIdsListener(this) { // from class: X.0G52
                public final /* synthetic */ DefaultFavoriteStickerEditor LIZJ;

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    mutableList.remove(effect2);
                    this.LIZJ.LJJI(direct, mutableList);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
                
                    r2 = r2;
                 */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse r6) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse r6 = (com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse) r6
                        if (r6 == 0) goto L52
                        java.util.List r0 = r6.getData()
                        r4 = 0
                        if (r0 == 0) goto L52
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L52
                        java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4
                        java.util.Iterator r3 = r0.iterator()
                    L17:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L41
                        java.lang.Object r2 = r3.next()
                        r0 = r2
                        com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
                        java.lang.String r1 = r0.getEffectId()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                        java.util.List r0 = r6.getData()
                        java.lang.Object r0 = r0.get(r4)
                        com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
                        java.lang.String r0 = r0.getEffectId()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L17
                        if (r2 != 0) goto L43
                    L41:
                        com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r2
                    L43:
                        java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4
                        r0.remove(r2)
                        com.ss.android.ugc.aweme.sticker.repository.internals.favorite.DefaultFavoriteStickerEditor r2 = r5.LIZJ
                        com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse r1 = r3
                        java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4
                        r2.LJJI(r1, r0)
                        return
                    L52:
                        com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r2
                        goto L43
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0G52.onSuccess(java.lang.Object):void");
                }

                {
                    this.LIZJ = this;
                }
            });
            return;
        }
        mutableList.remove(effect2);
        LJJI(direct, mutableList);
    }

    public DefaultFavoriteStickerEditor(C0G4W favoriteModifyFetcher, C413980G4z favoriteListFetcher, C0GDR effectPlatform) {
        Intrinsics.checkNotNullParameter(favoriteModifyFetcher, "favoriteModifyFetcher");
        Intrinsics.checkNotNullParameter(favoriteListFetcher, "favoriteListFetcher");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.a = favoriteModifyFetcher;
        this.b = favoriteListFetcher;
        this.c = effectPlatform;
        DirectUnitLruCache<FetchFavoriteListResponse> directUnitLruCache = new DirectUnitLruCache<>();
        this.d = directUnitLruCache;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        SyncExtensions.keySyncTo$default(this, favoriteListFetcher, directUnitLruCache, null, 2, null);
    }

    @Override // X.C0G7E
    public final Single<List<String>> LIZJ(Effect favorite, boolean z, FavoriteModifyFrom from) {
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        Intrinsics.checkNotNullParameter(from, "from");
        Single<List<String>> singleDoOnError = Single.fromObservable(this.a.request(new C0G4X(favorite, !z))).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS39S0210000_9(this, favorite, z, 9), 70)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS39S0210000_9(this, favorite, z, 10), 70));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }
}
