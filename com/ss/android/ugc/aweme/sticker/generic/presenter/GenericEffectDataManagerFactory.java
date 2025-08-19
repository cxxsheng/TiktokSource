package com.ss.android.ugc.aweme.sticker.generic.presenter;

import X.C0G77;
import X.C0RW3;
import X.C415760GBv;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.bean.TemplateStickerState;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.ClickGenericEffectEvent;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class GenericEffectDataManagerFactory {
    public final AppCompatActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final C0G77 LIZJ;
    public final IGenericEffectRepository LIZLLL;
    public final IGenericEffectSource LJ;
    public final C0RW3 LJFF;

    public IGenericEffectDataManager create() {
        return new C415760GBv(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJFF, this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0RW3] */
    public GenericEffectDataManagerFactory(AppCompatActivity activity, LifecycleOwner lifecycleOwner, C0G77 configure, IGenericEffectRepository repository, IGenericEffectSource dataSource) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = configure;
        this.LIZLLL = repository;
        this.LJ = dataSource;
        this.LJFF = new IGenericEffectState() { // from class: X.0RW3
            public final MutableLiveData<GenericEffectPanelModel> LIZ = new MutableLiveData<>();
            public final MutableLiveData<C0RW6> LIZIZ;
            public final MutableLiveData<Triple<GenericEffectPanelModel, CommonDataState, Integer>> LIZJ;
            public final MutableLiveData<ClickGenericEffectEvent> LIZLLL;
            public final MutableLiveData<GenericEffectPanelModel> LJ;
            public final MutableLiveData<Unit> LJFF;
            public final MutableLiveData<Pair<GenericEffectPanelModel, Integer>> LJI;
            public final C0RW8<C366101No> LJII;
            public final MutableLiveData<C700330RSi> LJIIIIZZ;
            public final MutableLiveData LJIIIZ;

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LIZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LIZIZ() {
                return this.LJ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LIZLLL() {
                return this.LJIIIIZZ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LJFF() {
                return this.LJIIIZ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LJIIIZ() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final MutableLiveData LJIIJ() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void LIZJ() {
                this.LJFF.setValue(Unit.INSTANCE);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void LJ() {
                this.LJI.setValue(null);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void refresh() {
                Triple<GenericEffectPanelModel, CommonDataState, Integer> tripleCopy$default;
                MutableLiveData<Triple<GenericEffectPanelModel, CommonDataState, Integer>> mutableLiveData = this.LIZJ;
                Triple<GenericEffectPanelModel, CommonDataState, Integer> value = mutableLiveData.getValue();
                if (value != null) {
                    tripleCopy$default = Triple.copy$default(value, null, null, null, 7, null);
                } else {
                    tripleCopy$default = null;
                }
                mutableLiveData.setValue(tripleCopy$default);
            }

            {
                new MutableLiveData();
                this.LIZIZ = new MutableLiveData<>();
                this.LIZJ = new MutableLiveData<>();
                this.LIZLLL = new MutableLiveData<>();
                this.LJ = new MutableLiveData<>();
                this.LJFF = new MutableLiveData<>();
                MutableLiveData<Pair<GenericEffectPanelModel, Integer>> mutableLiveData = new MutableLiveData<>();
                this.LJI = mutableLiveData;
                this.LJII = new C0RW8<>();
                this.LJIIIIZZ = new MutableLiveData<>();
                this.LJIIIZ = mutableLiveData;
                new TemplateStickerState(new MutableLiveData(), new MutableLiveData());
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void LJI(C700330RSi session) {
                Intrinsics.checkNotNullParameter(session, "session");
                this.LJIIIIZZ.setValue(session);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void LJIIIIZZ(C0G8Q c0g8q) {
                if (c0g8q == null) {
                    this.LJ.setValue(null);
                } else {
                    this.LJ.setValue(c0g8q);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void clickSticker(ClickGenericEffectEvent clickGenericEffectEvent) {
                this.LIZLLL.setValue(clickGenericEffectEvent);
                if (clickGenericEffectEvent != null && !clickGenericEffectEvent.LJ) {
                    this.LJII.setValue(new C366101No(clickGenericEffectEvent.LIZIZ, clickGenericEffectEvent.LJFF));
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void useStickerInternal(GenericEffectPanelModel genericEffectPanelModel) {
                GenericEffectPanelModel genericEffectPanelModel2;
                this.LIZ.setValue(genericEffectPanelModel);
                C0RW6 value = this.LIZIZ.getValue();
                if (value != null) {
                    genericEffectPanelModel2 = value.LIZIZ;
                } else {
                    genericEffectPanelModel2 = null;
                }
                this.LIZIZ.setValue(new C0RW6(genericEffectPanelModel2, genericEffectPanelModel));
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void LJII(GenericEffectPanelModel effect, int i) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                this.LJI.setValue(TuplesKt.to(effect, Integer.valueOf(i)));
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState
            public final void updateEffectState(GenericEffectPanelModel effect, CommonDataState state, Integer num) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(state, "state");
                this.LIZJ.setValue(new Triple<>(effect, state, num));
            }
        };
    }
}
