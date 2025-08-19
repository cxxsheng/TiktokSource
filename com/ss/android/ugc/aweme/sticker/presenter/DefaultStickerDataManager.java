package com.ss.android.ugc.aweme.sticker.presenter;

import X.C0G6J;
import X.C0G77;
import X.C0G7Y;
import X.C0GDR;
import X.C0R66;
import X.C0RTQ;
import X.C0RVB;
import X.C0RVP;
import X.C431710Gpa;
import X.C431760Gpf;
import X.C431770Gpg;
import X.C700680RTr;
import X.C701120RVj;
import X.C701480RWt;
import X.C707150Rhm;
import X.C771930U9s;
import X.InterfaceC431510GpG;
import X.InterfaceC431780Gph;
import X.InterfaceC431800Gpj;
import X.InterfaceC431810Gpk;
import X.InterfaceC700130RRo;
import X.InterfaceC700690RTs;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.download.DownloadStickerAndHintIconCombiner;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.StickerDownloaderExtensionKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.utils.StickerTools;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultStickerDataManager implements InterfaceC700130RRo, ByteXGenericLifecycleObserver {
    public final C0G77 a;
    public final C0RVB b;
    public final InterfaceC431800Gpj c;
    public final C701480RWt d;
    public boolean e;
    public final CompositeDisposable f;
    public InterfaceC431810Gpk g;
    public List<? extends EffectCategoryModel> h;
    public final IStickerRepository i;
    public final boolean j;
    public int k;
    public Effect l;

    /* renamed from: m, reason: collision with root package name */
    public long f12792m;
    public boolean n;
    public final String o;
    public final String p;
    public final Pair<String, String> q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f12793t;
    public boolean u;
    public EffectCategoryModel v;
    public final Map<String, List<Integer>> w;
    public final Lazy x;
    public boolean y;

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void LJI() {
        this.e = true;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJII() {
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJIJIIJI() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final boolean LJII() {
        return this.e;
    }

    @Override // X.InterfaceC700130RRo
    public final Pair<String, String> LJIIIZ() {
        return this.q;
    }

    @Override // X.InterfaceC700130RRo
    public final int LJIIL() {
        return this.k;
    }

    @Override // X.InterfaceC700130RRo
    public final String LJIILJJIL() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long LJIILL() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final int LJIJI() {
        return this.f12793t;
    }

    @Override // X.InterfaceC700130RRo
    public final List<EffectCategoryModel> LJJIFFI() {
        return this.h;
    }

    @Override // X.InterfaceC700130RRo
    public final boolean LJJIIJZLJL() {
        return this.n;
    }

    @Override // X.InterfaceC700130RRo
    public final Effect LJJIIZI() {
        return this.l;
    }

    @Override // X.InterfaceC700130RRo
    public final boolean LJJIJ() {
        return this.j;
    }

    @Override // X.InterfaceC700130RRo
    public final IStickerRepository LJJIJIIJIL() {
        return this.i;
    }

    @Override // X.InterfaceC700130RRo
    public final String LJJJI() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final boolean T1() {
        return this.u;
    }

    @Override // X.InterfaceC700130RRo
    public final C0G77 getConfigure() {
        return this.a;
    }

    @Override // X.InterfaceC700130RRo
    public final EffectCategoryModel getCurrentCategoryModel() {
        return this.v;
    }

    @Override // X.InterfaceC700130RRo
    public final C701480RWt getDownloadConfig() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long getEffectIconClickTime() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long getShowStartTime() {
        return this.f12792m;
    }

    @Override // X.InterfaceC700130RRo
    public final Map<String, List<Integer>> getSubTitleIndexList() {
        return this.w;
    }

    @Override // X.InterfaceC700130RRo
    public final C0RVB stickerChanges() {
        return this.b;
    }

    @Override // X.InterfaceC700130RRo
    public final C0GDR LJIIIIZZ() {
        return this.i.LJIIIIZZ();
    }

    @Override // X.InterfaceC700130RRo
    public final boolean LJIIJ() {
        return this.a.LJIILL;
    }

    @Override // X.InterfaceC700130RRo
    public final Effect LJJJJ() {
        return this.b.LJIIIZ();
    }

    @Override // X.InterfaceC700130RRo
    public final Effect getCurrentEffect() {
        return this.b.LJIIZILJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC700130RRo
    public final Effect LJJJJIZL() {
        return (Effect) this.b.LJIJJ().getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.y) {
            return;
        }
        this.y = true;
        this.i.invalidate();
        this.f.clear();
    }

    @Override // X.InterfaceC700130RRo
    public final void LJIIJJI(Effect effect) {
        this.l = effect;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void LJIILLIIL(int i) {
        this.f12793t = i;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJ(List<? extends EffectCategoryModel> list) {
        this.h = list;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJIII(C0RTQ c0rtq) {
        this.g = c0rtq;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void LJJIIZ(boolean z) {
        this.u = false;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJJ(EffectCategoryModel effectCategoryModel) {
        this.v = effectCategoryModel;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJJIL(boolean z) {
        this.n = z;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJJJI(int i) {
        this.k = i;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setEffectIconClickTime(long j) {
        this.r = j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setEffectTabClickTime(long j) {
        this.s = j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setShowStartTime(long j) {
        this.f12792m = j;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJIJJLI(C0G7Y pinRequest) {
        Intrinsics.checkNotNullParameter(pinRequest, "pinRequest");
        this.i.LIZJ().LIZIZ(pinRequest);
    }

    @Override // X.InterfaceC431810Gpk
    public final boolean LJJIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC431810Gpk interfaceC431810Gpk = this.g;
        if (interfaceC431810Gpk != null) {
            return interfaceC431810Gpk.LJJIZ(effect);
        }
        return false;
    }

    @Override // X.InterfaceC700130RRo
    public final void LIZLLL(Effect effect) {
        if (effect != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                IGenericTemplateResourceDownloader iGenericTemplateResourceDownloaderLJJII = this.i.LJJII();
                if (iGenericTemplateResourceDownloaderLJJII != null) {
                    iGenericTemplateResourceDownloaderLJJII.LIZJ(effect);
                    return;
                }
                return;
            }
            this.i.LJJIIJZLJL().LIZLLL(effect);
        }
    }

    @Override // X.InterfaceC700130RRo
    public final boolean isGenericTemplateReady(GenericTemplate genericTemplate) {
        IGenericTemplateResourceDownloader iGenericTemplateResourceDownloaderLJJII;
        Boolean boolValueOf;
        if (genericTemplate != null && (iGenericTemplateResourceDownloaderLJJII = this.i.LJJII()) != null && (boolValueOf = Boolean.valueOf(iGenericTemplateResourceDownloaderLJJII.isGenericTemplateReady(genericTemplate))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC700130RRo
    public final void LJFF(C431710Gpa effectModel, C707150Rhm c707150Rhm) {
        Intrinsics.checkNotNullParameter(effectModel, "effectModel");
        this.i.LJJIIJZLJL().LJFF(effectModel, c707150Rhm);
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJIJL(ImageEffect imageEffect, C771930U9s c771930U9s) {
        InterfaceC431780Gph interfaceC431780GphLJIILIIL;
        if (imageEffect != null && (interfaceC431780GphLJIILIIL = this.i.LJIILIIL()) != null) {
            interfaceC431780GphLJIILIIL.LIZ(imageEffect, c771930U9s);
        }
    }

    @Override // X.InterfaceC700130RRo
    public final void LJJIL(GenericTemplate genericTemplate, IFetchEffectListener iFetchEffectListener) {
        IGenericTemplateResourceDownloader iGenericTemplateResourceDownloaderLJJII;
        if (genericTemplate != null && (iGenericTemplateResourceDownloaderLJJII = this.i.LJJII()) != null) {
            iGenericTemplateResourceDownloaderLJJII.LIZ(genericTemplate, iFetchEffectListener);
        }
    }

    @Override // X.InterfaceC700130RRo
    public final void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener) {
        if (effect != null) {
            this.i.LJJIIJZLJL().fetchEffect(effect, iFetchEffectListener);
        }
    }

    @Override // X.C0RVJ
    public final void LJIILIIL(C701120RVj request, C0RVP c0rvp) {
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC431780Gph interfaceC431780GphLJIILIIL = this.i.LJIILIIL();
        if (interfaceC431780GphLJIILIIL != null) {
            interfaceC431780GphLJIILIIL.LIZIZ(request.LIZ, (InterfaceC431510GpG) c0rvp);
        }
    }

    @Override // X.InterfaceC431810Gpk
    public final void LJIJ(Effect effect, InterfaceC700690RTs onUpdate) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC431810Gpk interfaceC431810Gpk = this.g;
        if (interfaceC431810Gpk != null) {
            interfaceC431810Gpk.LJIJ(effect, onUpdate);
        } else {
            onUpdate.LLLLL();
        }
    }

    @Override // X.C0RVJ
    public final void LJJI(C701120RVj request, C0RVP c0rvp) {
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        IGenericTemplateResourceDownloader iGenericTemplateResourceDownloaderLJJII = this.i.LJJII();
        if (iGenericTemplateResourceDownloaderLJJII != null) {
            Effect effect = request.LIZ;
            C700680RTr c700680RTr = request.LIZJ;
            if (c700680RTr != null) {
                z = c700680RTr.LJIIIZ;
            } else {
                z = false;
            }
            iGenericTemplateResourceDownloaderLJJII.LIZIZ(effect, c0rvp, z, false);
        }
    }

    @Override // X.C0RVJ
    public final void LJIL(C701120RVj key, C0RVP c0rvp) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Effect effect = key.LIZ;
        IStickerDownloader iStickerDownloaderLJIJI = this.i.LJIJI();
        boolean zLIZ = this.i.LJIIJ().LIZ(effect);
        if (c0rvp != null) {
            Integer numValueOf = null;
            if (zLIZ && (str = this.a.LJIILLIIL) != null && str.length() != 0 && StickerTools.LIZ.isDownLoadIgnored(effect, zLIZ, iStickerDownloaderLJIJI, false) && C431770Gpg.LIZIZ(effect) && (c0rvp instanceof InterfaceC431510GpG)) {
                ((InterfaceC431510GpG) c0rvp).LJIIIZ(effect);
                InterfaceC431800Gpj interfaceC431800Gpj = this.c;
                if (interfaceC431800Gpj != null) {
                    long jElapsed = Stopwatch.createStarted().elapsed(TimeUnit.MILLISECONDS);
                    C700680RTr c700680RTr = key.LIZJ;
                    if (c700680RTr != null) {
                        numValueOf = Integer.valueOf(c700680RTr.LIZIZ);
                    }
                    interfaceC431800Gpj.LIZ(jElapsed, numValueOf, effect, zLIZ ? 1 : 0);
                    return;
                }
                return;
            }
            this.a.LJIIL.invoke(effect);
            C700680RTr c700680RTr2 = key.LIZJ;
            if (c700680RTr2 != null) {
                numValueOf = Integer.valueOf(c700680RTr2.LIZIZ);
            }
            C431760Gpf c431760Gpf = new C431760Gpf(zLIZ ? 1 : 0, numValueOf, c0rvp, this.c, this.a.LJIILIIL);
            C700680RTr c700680RTr3 = key.LIZJ;
            C0G77 c0g77 = this.a;
            DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = new DownloadStickerAndHintIconCombiner(zLIZ, iStickerDownloaderLJIJI, c700680RTr3, c0g77.LJIIIIZZ, c0g77.LJJIJIIJI, c0g77.LJJI, c0g77.LJJIFFI);
            downloadStickerAndHintIconCombiner.setCheckHintIconOnMain(this.a.LJIIJ);
            downloadStickerAndHintIconCombiner.setOptiCheckHintIcon(this.a.LJIIJJI);
            CompositeDisposable compositeDisposableLIZIZ = downloadStickerAndHintIconCombiner.LIZIZ(effect, c431760Gpf);
            if (compositeDisposableLIZIZ != null) {
                this.f.add(compositeDisposableLIZIZ);
                return;
            }
            return;
        }
        if (zLIZ && StickerTools.LIZ.isDownLoadIgnored(effect, zLIZ, iStickerDownloaderLJIJI, false) && C431770Gpg.LIZIZ(effect)) {
            return;
        }
        StickerDownloaderExtensionKt.LIZ(iStickerDownloaderLJIJI, effect, key.LIZIZ, false, key.LIZJ);
    }

    @Override // X.InterfaceC700130RRo
    public final void LIZ(List<String> effectIds, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.i.LJJIIJZLJL().LIZ(effectIds, map, iFetchEffectListByIdsListener);
    }

    @Override // X.InterfaceC700130RRo
    public final void LIZJ(List effectIds, boolean z, Map map, IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.i.LJJIIJZLJL().LIZIZ(effectIds, z, map, iFetchEffectListListener);
    }

    public DefaultStickerDataManager(AppCompatActivity activity, ObjectContainer objectContainer, C0G77 configure, C0G6J stickerRepositoryFactory, C0RVB stickerState, InterfaceC431800Gpj interfaceC431800Gpj, C701480RWt c701480RWt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerRepositoryFactory, "stickerRepositoryFactory");
        Intrinsics.checkNotNullParameter(stickerState, "stickerState");
        this.a = configure;
        this.b = stickerState;
        this.c = interfaceC431800Gpj;
        this.d = c701480RWt;
        this.f = new CompositeDisposable();
        this.i = stickerRepositoryFactory.create();
        if (objectContainer == null) {
            activity.getLifecycle().addObserver(this);
        } else {
            C0R66.LJIIIIZZ(objectContainer, activity).getLifecycle().addObserver(this);
        }
        this.j = true;
        this.k = -1;
        this.f12792m = -1L;
        this.n = true;
        this.o = "";
        this.p = "";
        this.q = new Pair<>("", "");
        this.r = -1L;
        this.s = -1L;
        this.u = true;
        this.w = new LinkedHashMap();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 250));
    }
}
