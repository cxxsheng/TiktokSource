package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C0G13;
import X.InterfaceC413960G4x;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GenericEffectSource implements IGenericEffectSource {
    public final IGenericEffectRepository LIZ;
    public final GenericEffectPanelInfoData LIZIZ;
    public final Lazy<InterfaceC413960G4x> LIZJ;
    public final Lazy<MutableLiveData<LiveDataWrapper<List<GenericEffectCategoryModel>>>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(782));
    public final Lazy<LinkedHashMap<String, MutableLiveData<LiveDataWrapper<List<GenericEffectPanelModel>>>>> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(781));
    public final CompositeDisposable LJFF;
    public final MutableLiveData<List<GenericEffectCategoryModel>> LJI;
    public final Lazy<MutableLiveData<LiveDataWrapper<?>>> LJII;
    public final Lazy<MutableLiveData<LiveDataWrapper<List<GenericEffectPanelModel>>>> LJIIIIZZ;
    public final Lazy<MutableLiveData<LiveDataWrapper<GenericEffectSearchModel>>> LJIIIZ;
    public final Lazy<MutableLiveData<LiveDataWrapper<C0G13>>> LJIIJ;

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final InterfaceC413960G4x LIZIZ() {
        Lazy<InterfaceC413960G4x> lazy = this.LIZJ;
        if (lazy != null) {
            return lazy.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final LiveData<LiveDataWrapper<C0G13>> LIZJ() {
        return this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final LiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> LJFF() {
        return this.LJIIIIZZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final LiveData<LiveDataWrapper<GenericEffectSearchModel>> LJI() {
        return this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final LiveData<LiveDataWrapper<?>> LJII() {
        return this.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final List<GenericEffectCategoryModel> getCategoryList() {
        return this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final void dispose() {
        this.LJFF.clear();
        Lazy<InterfaceC413960G4x> lazy = this.LIZJ;
        if (lazy != null && lazy.isInitialized()) {
            lazy.getValue().LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    public final List<GenericEffectPanelModel> LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LiveDataWrapper<List<GenericEffectPanelModel>> value = LIZ(key).getValue();
        if (value != null) {
            return value.LIZ;
        }
        return null;
    }

    public final MutableLiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        MutableLiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> mutableLiveData = this.LJ.getValue().get(key);
        if (mutableLiveData == null) {
            MutableLiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> mutableLiveData2 = new MutableLiveData<>();
            this.LJ.getValue().put(key, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.LiveData LJ(boolean r3, boolean r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L46
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>>>> r0 = r2.LIZLLL
            boolean r0 = r0.isInitialized()
            if (r0 == 0) goto L30
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>>>> r0 = r2.LIZLLL
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L30
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>>>> r0 = r2.LIZLLL
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
        L2a:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 == r0) goto L30
            if (r4 == 0) goto L46
        L30:
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>>>> r0 = r2.LIZLLL
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r1.setValue(r0)
            com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository r0 = r2.LIZ
            if (r0 == 0) goto L46
            r0.LJIILIIL()
        L46:
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>>>> r0 = r2.LIZLLL
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            return r0
        L4f:
            r1 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.GenericEffectSource.LJ(boolean, boolean):androidx.lifecycle.LiveData");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.LiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel>>> panelListInfoData(boolean r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.lifecycle.MutableLiveData r3 = r4.LIZ(r6)
            java.lang.Object r0 = r3.getValue()
            r1 = 0
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
        L1a:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 == r0) goto L5f
            r2 = 0
        L1f:
            com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData r0 = r4.LIZIZ
            if (r0 == 0) goto L35
            java.util.HashMap r1 = r0.isCache()
            if (r1 == 0) goto L35
            if (r5 == 0) goto L5d
            if (r2 != 0) goto L5d
            r0 = 1
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.put(r6, r0)
        L35:
            if (r5 == 0) goto L5c
            if (r2 == 0) goto L5c
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r3.setValue(r0)
            com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData r0 = r4.LIZIZ
            if (r0 == 0) goto L55
            java.util.HashMap r2 = r0.getPanelListFetchTime()
            if (r2 == 0) goto L55
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.put(r6, r0)
        L55:
            com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository r0 = r4.LIZ
            if (r0 == 0) goto L5c
            r0.LJIIZILJ(r6)
        L5c:
            return r3
        L5d:
            r0 = 0
            goto L2e
        L5f:
            r2 = 1
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.GenericEffectSource.panelListInfoData(boolean, java.lang.String):androidx.lifecycle.LiveData");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericEffectSource(IGenericEffectRepository iGenericEffectRepository, GenericEffectPanelInfoData genericEffectPanelInfoData, Lazy<? extends InterfaceC413960G4x> lazy) {
        this.LIZ = iGenericEffectRepository;
        this.LIZIZ = genericEffectPanelInfoData;
        this.LIZJ = lazy;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        this.LJI = new MutableLiveData<>();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(783));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(784));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(786));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(785));
        if (iGenericEffectRepository != null) {
            compositeDisposable.add(iGenericEffectRepository.LJIIJJI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(525), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 906), 93)));
            compositeDisposable.add(iGenericEffectRepository.LJIIL().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(527), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 908), 93)));
            compositeDisposable.add(iGenericEffectRepository.LJIILL().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(526), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 907), 93)));
            compositeDisposable.add(iGenericEffectRepository.LJIILLIIL().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(528), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 909), 93)));
            compositeDisposable.add(iGenericEffectRepository.LJI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(530), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 911), 93)));
            compositeDisposable.add(iGenericEffectRepository.LJ().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(529), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 910), 93)));
        }
    }
}
