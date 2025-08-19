package com.ss.android.ugc.gamora.recorder.sticker.extention;

import X.C0G7D;
import X.C0GZ1;
import X.C408280Fst;
import X.C413310G2k;
import X.C680150QfK;
import X.C680170QfM;
import X.C925940a5t;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC697230RGk;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import java.util.List;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class CategoryExtLogicComponent extends LogicComponent<C0G7D> implements C0G7D, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final MutableLiveData<LiveDataWrapper<EffectListResponse>> b;
    public final InterfaceC697230RGk c;
    public Disposable d;
    public final C680150QfK e;
    public final CategoryExtStickerEditor f;
    public final CategoryExtLogicComponent g;
    public final MutableLiveData h;

    @Override // X.C0G7D
    public final LiveData<LiveDataWrapper<EffectListResponse>> WM() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CategoryExtLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.c.B().LJJIJIIJIL().LJIIIZ().LJIJ(false, true, null, true, null, false).observe(this, new C0GZ1(new ALambdaS893S0100000_9(this, 1167)));
    }

    @Override // X.C0G7D
    public final void vN(List<String> effectIds) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Single<EffectListResponse> singleLJIILL = this.f.LJIILL(effectIds);
        if (singleLJIILL != null) {
            C925940a5t c925940a5t = Functions.LIZLLL;
            disposableSubscribe = singleLJIILL.subscribe(c925940a5t, c925940a5t);
        } else {
            disposableSubscribe = null;
        }
        this.d = disposableSubscribe;
        this.f.e.observe(this, new C0GZ1(new ALambdaS893S0100000_9(this, 1168)));
    }

    public CategoryExtLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        MutableLiveData<LiveDataWrapper<EffectListResponse>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) diContainer.LJII(null, InterfaceC697230RGk.class);
        this.c = interfaceC697230RGk;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = new CategoryExtStickerEditor(new C413310G2k(interfaceC697230RGk.B(), new C408280Fst(0, new ALambdaS893S0100000_9(this, 1166), true, 3)));
        this.g = this;
        this.h = mutableLiveData;
    }
}
