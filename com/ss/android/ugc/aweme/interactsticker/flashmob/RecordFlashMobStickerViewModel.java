package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C2325408x7;
import X.C690550Qw6;
import X.C693740R2z;
import X.C694510R5y;
import X.C743770Szk;
import X.InterfaceC2325308x6;
import X.InterfaceC419010GOi;
import X.InterfaceC682780QjZ;
import X.InterfaceC688950QtW;
import android.graphics.PointF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingDataSource;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobEffectBindResponse;
import com.ss.android.ugc.aweme.sticker.flash_mob.InspirationResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class RecordFlashMobStickerViewModel extends JediViewModel<RecordFlashMobStickerState> implements InterfaceC688950QtW, LifecycleOwner {
    public final ShortVideoContext a;
    public final ObjectContainer b;
    public final Lifecycle c;
    public int d;
    public String e;
    public InspirationResponse f;
    public final ArrayList<String> g;
    public final CompositeDisposable h;
    public final Lazy i;
    public final ArrayList<C743770Szk> j;
    public final ArrayList<C743770Szk> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<InteractStickerStruct> f10963m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<PointF[]> q;
    public final Map<String, Job> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, FlashMobEffectBindResponse> f10964t;
    public final MutableLiveData<InteractStickerStruct> u;
    public final C694510R5y<JediUnitEvent> v;

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanApply() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanFetch() {
        return true;
    }

    @Override // X.InterfaceC688950QtW
    public final MutableLiveData Qh1() {
        return this.q;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final void al1() {
        this.v.LJI(new JediUnitEvent());
    }

    @Override // X.InterfaceC688950QtW
    public final void b3() {
        setState(AFLambdaS373S0000000_17.get$arr$(12));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new RecordFlashMobStickerState(new C693740R2z(), null, null, null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.h.dispose();
    }

    @Override // X.InterfaceC688950QtW
    public final void OT() {
        ObjectContainer objectContainer = this.b;
        if (objectContainer != null) {
            Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC682780QjZ.class);
            if (interfaceC682780QjZ != null && interfaceC682780QjZ.Ey0()) {
                return;
            }
        }
        setState(AFLambdaS373S0000000_17.get$arr$(10));
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingAllData(MaterialBindingResponse materialBindingResponse) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingAllData(this, materialBindingResponse);
    }

    @Override // X.InterfaceC688950QtW
    public final void Lf(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Zk1(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel.Zk1(java.lang.String):java.lang.String");
    }

    public final void Yk1(String title, String str, InterfaceC2325308x6 listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.c), Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C2325408x7(CoroutineExceptionHandler.Key, listener)), null, new RecordFlashMobStickerViewModel$getSameFlashMobInfoStruct$2(this, title, str, listener, null), 2, null);
    }

    public RecordFlashMobStickerViewModel(ShortVideoContext shortVideoContext, ObjectContainer objectContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = shortVideoContext;
        this.b = objectContainer;
        this.c = lifecycle;
        this.g = C690550Qw6.LIZ().LIZLLL();
        this.h = new CompositeDisposable();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(59));
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(128));
        this.f10963m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new LinkedHashMap();
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(NitaOptAB.OPEN_ALL));
        this.f10964t = new HashMap<>();
        this.u = new MutableLiveData<>();
        this.v = new C694510R5y<>();
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingEffectApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Effect effect) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingEffectApply(this, str, str2, num, list, effect);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingMusicApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Music music) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingMusicApply(this, str, str2, num, list, music);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingMvApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, MvModel mvModel) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingMvApply(this, str, str2, num, list, mvModel);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingQuickFlashApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, InteractStickerStruct interactStickerStruct) {
        FlashMobInfoStruct flashMobInfoStruct;
        String str3;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && (str3 = flashMobInfoStruct.text) != null && str3.length() != 0) {
            this.f10963m.setValue(interactStickerStruct);
        } else {
            this.f10963m.setValue(new InteractStickerStruct());
        }
    }
}
