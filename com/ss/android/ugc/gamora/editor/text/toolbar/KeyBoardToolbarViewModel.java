package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C0R30;
import X.C680150QfK;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC680210QfQ;
import X.InterfaceC719620S4n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS6S3000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class KeyBoardToolbarViewModel extends JediViewModel<KeyBoardToolbarState> implements InterfaceC719620S4n, InterfaceC680210QfQ, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final Lifecycle b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final MutableLiveData<Integer> e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.InterfaceC719620S4n
    public final MutableLiveData<Integer> DR() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // X.InterfaceC719620S4n
    public final C692300Qyv<Boolean> FN0() {
        return (C692300Qyv) this.f.getValue();
    }

    @Override // X.InterfaceC719620S4n
    public final void Fs() {
        setState(AFLambdaS387S0000000_29.get$arr$(438));
    }

    public final VideoPublishEditModel Zk1() {
        return (VideoPublishEditModel) this.c.getValue(this, h[0]);
    }

    @Override // X.InterfaceC719620S4n
    public final boolean pR0() {
        Object value = ((C689040Qtf) this.g.getValue()).getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KeyBoardToolbarViewModel.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(KeyBoardToolbarViewModel.class, "keva", "getKeva()Lcom/bytedance/keva/Keva;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        boolean enableSetShowInProfile;
        EditOriginTextModel originTextModel = Zk1().getOriginTextModel();
        if (originTextModel != null) {
            enableSetShowInProfile = originTextModel.getEnableSetShowInProfile();
        } else {
            enableSetShowInProfile = false;
        }
        boolean z = !Zk1().getEditPermissionModel().getShouldHideInMyWorks();
        if (enableSetShowInProfile) {
            z = ((Keva) this.d.getValue(this, h[1])).getBoolean("custom_origin_text_publish_to_editor", z);
            Zk1().getEditPermissionModel().setShouldHideInMyWorks(!z);
        }
        EditOriginTextModel originTextModel2 = Zk1().getOriginTextModel();
        if (originTextModel2 != null) {
            originTextModel2.setMobLaunchShowInProfileState(z);
        }
        return new KeyBoardToolbarState(new C0R30(), null, null, null, null, enableSetShowInProfile, z, null);
    }

    @Override // X.InterfaceC719620S4n
    public final void Lo0(boolean z) {
        setState(new ALambdaS37S0010000_29(z, 31));
    }

    @Override // X.InterfaceC719620S4n
    public final void sr0(final int i, final String str) {
        setState(new Function1<KeyBoardToolbarState, KeyBoardToolbarState>() { // from class: com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$showInteractView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ KeyBoardToolbarState invoke(KeyBoardToolbarState keyBoardToolbarState) {
                KeyBoardToolbarState setState = keyBoardToolbarState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.ui, setState.curBg, setState.toolbarVisible, new JediPairEvent<>(TuplesKt.to(Integer.valueOf(i), str)), setState.hideInteractView, setState.enableSetShowInProfile, setState.showInProfile, setState.bgData);
            }
        });
    }

    public KeyBoardToolbarViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = C680170QfM.LIZ(diContainer, Keva.class);
        this.e = new MutableLiveData<>();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(766));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(767));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(java.util.List<java.lang.String> r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$downloadByIds$1
            if (r0 == 0) goto L59
            r5 = r8
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$downloadByIds$1 r5 = (com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$downloadByIds$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L59
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L5f
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r0 = r2.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r7
            r5.label = r1
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r3.<init>(r0, r1)
            r3.initCancellability()
            kotlin.Lazy r0 = com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper.LIZ
            com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType r2 = com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType.DOMREADY
            X.0G9c r1 = new X.0G9c
            r1.<init>()
            r0 = 0
            com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper.LIZIZ(r7, r2, r0, r1)
            java.lang.Object r2 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L56
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L56:
            if (r2 != r4) goto L22
            return r4
        L59:
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$downloadByIds$1 r5 = new com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel$downloadByIds$1
            r5.<init>(r6, r8)
            goto L12
        L5f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel.Yk1(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC719620S4n
    public final void Md1(String str, String str2, String str3) {
        setState(new ALambdaS6S3000000_29(str, str2, str3, 1));
    }
}
