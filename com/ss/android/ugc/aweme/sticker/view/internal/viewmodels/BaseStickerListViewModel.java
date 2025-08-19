package com.ss.android.ugc.aweme.sticker.view.internal.viewmodels;

import X.C03UO;
import X.C0RVP;
import X.C0RW2;
import X.C693630R2o;
import X.C699860RQn;
import X.C701110RVi;
import X.C701120RVj;
import X.C702950Rb0;
import X.C708940Rkf;
import X.C708960Rkh;
import X.C708970Rki;
import X.C709000Rkl;
import X.InterfaceC1825220xUL;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC700690RTs;
import X.InterfaceC708930Rke;
import X.InterfaceC708950Rkg;
import X.InterfaceC709010Rkm;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.repository.api.DownloadState;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class BaseStickerListViewModel extends HumbleViewModel implements InterfaceC1825220xUL<Effect> {
    public final InterfaceC700130RRo a;
    public final InterfaceC691960QyN b;
    public final InterfaceC708930Rke c;
    public final InterfaceC708950Rkg d;
    public final MutableLiveData<List<Effect>> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Effect> g;
    public final MutableLiveData<Unit> h;
    public final MutableLiveData<CommonUiState> i;
    public final MutableLiveData<C693630R2o<Effect>> j;
    public final C708940Rkf k;
    public final Lazy l;

    public abstract List<Effect> Yk1(C709000Rkl<Effect> c709000Rkl, int i);

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData AC() {
        return this.h;
    }

    @Override // X.InterfaceC1825220xUL
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.i;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData Y40() {
        return this.f;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData ax() {
        return this.j;
    }

    @Override // X.InterfaceC1825220xUL
    public LiveData<List<Effect>> getListData() {
        return this.e;
    }

    public final MutableLiveData<List<Effect>> getListDataInternal() {
        return this.e;
    }

    public final InterfaceC700130RRo getStickerDataManager() {
        return this.a;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData ji1() {
        return this.g;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public InterfaceC709010Rkm<Effect> Zk1() {
        return new C03UO();
    }

    @Override // X.InterfaceC1825220xUL
    public final LiveData<C702950Rb0<Effect>> fK() {
        return this.d.LIZIZ();
    }

    @Override // X.InterfaceC1825220xUL
    public final int Zg(Effect effect) {
        return ((InterfaceC709010Rkm) this.l.getValue()).Zg(effect);
    }

    public Pair<CommonDataState, Integer> getStateOrUnknown(Effect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.d.LIZJ(data, false);
    }

    public void requestSelectSticker(C709000Rkl<Effect> request) {
        boolean z;
        List<Effect> listEmptyList;
        Intrinsics.checkNotNullParameter(request, "request");
        Effect effect = request.LIZ;
        int i = request.LIZIZ;
        int i2 = request.LIZJ;
        boolean z2 = request.LIZLLL;
        boolean z3 = request.LJ;
        boolean z4 = request.LJFF;
        Bundle bundle = request.LJI;
        InterfaceC700690RTs interfaceC700690RTs = request.LJII;
        Function0<Unit> function0 = request.LJIIIIZZ;
        Function0<Unit> function02 = request.LJIIIZ;
        if (C699860RQn.LJIIJJI(this.a.getCurrentEffect())) {
            return;
        }
        boolean zIsCurrentEffectInUse = isCurrentEffectInUse(effect, z3);
        if (z2) {
            z = zIsCurrentEffectInUse;
        } else {
            z = false;
        }
        this.a.stickerChanges().LJIIIIZZ(new C0RW2(effect, i2, i, z, z3, 32));
        if (zIsCurrentEffectInUse && !z3) {
            if (z2) {
                if (function0 != null) {
                    function0.invoke();
                }
                this.b.LJFF(C708970Rki.LIZLLL(effect, i, RequestSource.UI_CLICK, bundle));
                return;
            }
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo = this.a;
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        IStickerDownloader iStickerDownloaderLJIJI = interfaceC700130RRo.LJJIJIIJIL().LJIJI();
        Intrinsics.checkNotNullParameter(iStickerDownloaderLJIJI, "<this>");
        Pair<DownloadState, Boolean> pairLIZLLL = iStickerDownloaderLJIJI.LIZLLL(new C701120RVj(effect, false, null, 6));
        if (pairLIZLLL != null) {
            DownloadState first = pairLIZLLL.getFirst();
            boolean zBooleanValue = pairLIZLLL.getSecond().booleanValue();
            if ((first == DownloadState.PENDING || first == DownloadState.START) && zBooleanValue) {
                return;
            }
        }
        if (function02 != null) {
            function02.invoke();
        }
        this.c.updateTag(effect, C708960Rkh.LIZ);
        InterfaceC691960QyN interfaceC691960QyN = this.b;
        RequestSource requestSource = RequestSource.UI_CLICK;
        if (z4) {
            listEmptyList = Yk1(request, this.a.getConfigure().LJ);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        interfaceC691960QyN.LJFF(C708970Rki.LIZIZ(effect, i, requestSource, listEmptyList, bundle, this.k, interfaceC700690RTs, i2, null, false, false, false, this.a.getDownloadConfig(), 1920));
    }

    @Override // X.InterfaceC1825220xUL
    public final Pair Uz0(Effect effect, boolean z) {
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.d.LIZJ(data, z);
    }

    public boolean isCurrentEffectInUse(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!z) {
            return C701110RVi.LJII(this.a, effect);
        }
        return C701110RVi.LJI(this.a, effect);
    }

    public final void al1(Effect effect, CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(state, "state");
        this.d.LIZ(new C702950Rb0<>(effect, state, num, null), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Rkf] */
    public BaseStickerListViewModel(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler, InterfaceC708950Rkg stickerStatesStore) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(stickerStatesStore, "stickerStatesStore");
        this.a = stickerDataManager;
        this.b = clickController;
        this.c = tagHandler;
        this.d = stickerStatesStore;
        this.e = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.TRUE);
        this.f = mutableLiveData;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new C0RVP() { // from class: X.0Rkf
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.al1(effect, CommonDataState.DOWNLOADING, null);
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.al1(effect, CommonDataState.DOWNLOAD_SUCCESS, null);
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.al1(effect, CommonDataState.DOWNLOADING, Integer.valueOf(i));
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.al1(effect, CommonDataState.DOWNLOAD_FAILED, null);
                this.a.j.setValue(new C693630R2o<>(effect));
            }
        };
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 898));
    }
}
