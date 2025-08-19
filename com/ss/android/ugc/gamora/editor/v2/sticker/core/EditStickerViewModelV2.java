package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C1776250wDM;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C693740R2z;
import X.C694510R5y;
import X.C707650Ria;
import X.C732860Si9;
import X.C732870SiA;
import X.C733480Sj9;
import X.C737260SpF;
import X.C737280SpH;
import X.C737390SpS;
import X.C737920SqJ;
import X.C759160TjT;
import X.InterfaceC500160Jch;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC737630Spq;
import X.InterfaceC737660Spt;
import X.InterfaceC738070SqY;
import Y.AConsumerS104S0100000_17;
import Y.AFunctionS450S0100000_17;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.listener.ActionType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditStickerViewModelV2 extends JediViewModel<EditStickerStateV2> implements InterfaceC730710Seg, InterfaceC680210QfQ, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final C732860Si9 b;
    public final Lifecycle c;
    public final C680150QfK d;
    public boolean e;
    public boolean f;
    public final Lazy g;
    public Disposable h;
    public final MutableLiveData<Function0<InterfaceC733950Sju>> i;
    public final MutableLiveData<EditStickerGestureInterceptorApi> j;
    public final MutableLiveData<String> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> f13921m;
    public final MutableLiveData<List<String>> n;
    public final C694510R5y<Triple<Float, Float, Float>> o;
    public final Lazy p;
    public final C694510R5y<Boolean> q;

    @Override // X.InterfaceC730710Seg
    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC730710Seg
    public final void hc1() {
        this.e = true;
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<String> B3() {
        return this.k;
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> BT0() {
        return this.f13921m;
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<Function0<InterfaceC733950Sju>> ce() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Boolean> n51() {
        return this.l;
    }

    @Override // X.InterfaceC730710Seg
    public final InterfaceC737140Sp3 hf0() {
        return Yk1();
    }

    @Override // X.InterfaceC730710Seg
    public final void LLZILL() {
        jy().LJIIJJI().tc(true, false, true);
    }

    public final DefaultStickerInnerApiHolder Yk1() {
        return (DefaultStickerInnerApiHolder) this.p.getValue();
    }

    @Override // X.InterfaceC730710Seg
    public final void a2() {
        jy().LJIIJJI().tc(false, false, false);
    }

    @Override // X.InterfaceC730710Seg
    public final void aW0() {
        setState(AFLambdaS373S0000000_17.get$arr$(316));
    }

    @Override // X.InterfaceC730710Seg
    public final void init() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(315));
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.d.getValue(this, r[0]);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditStickerViewModelV2.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC730710Seg
    public final void B71() {
        C732870SiA.LIZ(jy().LIZLLL(), AFLambdaS373S0000000_17.get$arr$(318));
    }

    @Override // X.InterfaceC730710Seg
    public final void Ba1() {
        C732870SiA.LIZ(jy().LIZLLL(), AFLambdaS373S0000000_17.get$arr$(319));
    }

    @Override // X.InterfaceC730710Seg
    public final boolean IT() {
        InterfaceC734140SkD textStickerApi = Yk1().getTextStickerApi();
        if (textStickerApi != null) {
            return textStickerApi.Ke();
        }
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final boolean LJJIJLIJ() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            return interfaceC733950SjuInvoke.LJII();
        }
        return false;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditStickerStateV2(new C693740R2z(), null, null, null, null, null, new C693630R2o(Boolean.valueOf(this.b.LJIIL)));
    }

    @Override // X.InterfaceC730710Seg
    public final void qi1() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJJJZ();
        }
    }

    @Override // X.InterfaceC730710Seg
    public final boolean Ua() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            return interfaceC733950SjuInvoke.LJJI(CollectionsKt__CollectionsJVMKt.listOf(3));
        }
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final boolean ne() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value == null || (interfaceC733950SjuInvoke = value.invoke()) == null || (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) == null || listLJLLI.size() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC730710Seg
    public final boolean M60() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value == null || (interfaceC733950SjuInvoke = value.invoke()) == null || (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C733480Sj9 c733480Sj9 = (C733480Sj9) it.next();
            if (jy().getEditor().LJJIFFI(c733480Sj9.L.LIZIZ.getStickerUuid(), c733480Sj9.j)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void QK() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        InterfaceC733950Sju interfaceC733950SjuInvoke2;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (C737390SpS.LIZ.contains(Integer.valueOf(((BaseSticker) obj).LJJLI()))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BaseSticker baseSticker = (BaseSticker) it.next();
                    Function0<InterfaceC733950Sju> value2 = this.i.getValue();
                    if (value2 != null && (interfaceC733950SjuInvoke2 = value2.invoke()) != null) {
                        interfaceC733950SjuInvoke2.LJIIZILJ(baseSticker);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC730710Seg
    public final boolean oa1() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null) {
            interfaceC733950SjuInvoke = value.invoke();
        } else {
            interfaceC733950SjuInvoke = null;
        }
        if (interfaceC733950SjuInvoke == null) {
            return false;
        }
        if (!this.e && !interfaceC733950SjuInvoke.Qe()) {
            List<BaseSticker> listLJLLI = interfaceC733950SjuInvoke.LJLLI();
            if (!(listLJLLI instanceof Collection) || !listLJLLI.isEmpty()) {
                Iterator<T> it = listLJLLI.iterator();
                while (it.hasNext()) {
                    if (((BaseSticker) it.next()).F) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC730710Seg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C731040SfD OA() {
        /*
            r24 = this;
            java.lang.String r5 = ""
            com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder r1 = r24.Yk1()
            java.lang.Class<X.0Si9> r0 = X.C732860Si9.class
            java.lang.Object r0 = r1.getApiInstance(r0)
            X.0Si9 r0 = (X.C732860Si9) r0
            if (r0 == 0) goto L53
            boolean r1 = r0.LJ
            r0 = 1
            if (r1 != r0) goto L53
        L15:
            r1 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder r0 = r24.Yk1()
            X.0SkD r0 = r0.getTextStickerApi()
            if (r0 == 0) goto L28
            java.util.List r2 = r0.YE(r1, r5)
            if (r2 != 0) goto L2c
        L28:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L2c:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            r3.<init>(r0)
            java.util.Iterator r4 = r2.iterator()
        L3b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r2 = r4.next()
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r2 = (com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2) r2
            int r0 = r2.LJJJIL()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = X.C733560SjH.LIZLLL(r2, r0, r5)
            r3.add(r0)
            goto L3b
        L53:
            r0 = 0
            goto L15
        L55:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L59:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder r0 = r24.Yk1()
            X.0SDz r0 = r0.getInteractCompileApi()
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.sticker.model.InteractStickerData r1 = r0.g00(r5)
        L67:
            com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData r4 = new com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData
            r5 = 0
            r6 = 0
            java.lang.String r7 = ""
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            java.util.LinkedHashSet r22 = new java.util.LinkedHashSet
            r22.<init>()
            java.util.LinkedHashSet r23 = new java.util.LinkedHashSet
            r23.<init>()
            r8 = r5
            r9 = r5
            r11 = r7
            r12 = r5
            r13 = r5
            r14 = r5
            r15 = r5
            r16 = r5
            r17 = r5
            r18 = r5
            r19 = r5
            r20 = r5
            r21 = r5
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder r0 = r24.Yk1()
            X.0SDz r0 = r0.getInteractCompileApi()
            if (r0 == 0) goto L9e
            r0.EB(r4)
        L9e:
            X.0SfD r2 = new X.0SfD
            if (r1 == 0) goto La8
            java.util.List r1 = r1.getPluginStickerStructs()
            if (r1 != 0) goto Lad
        La8:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        Lad:
            java.util.List r0 = r4.getAllProjectStickerStruct()
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerViewModelV2.OA():X.0SfD");
    }

    @Override // X.InterfaceC730710Seg
    public final boolean mx() {
        InterfaceC734140SkD textStickerApi;
        List<TextStickerV2> listBu0;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        if (!M60() && !Ua()) {
            ArrayList<Integer> arrayList = C737390SpS.LIZ;
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it = arrayList.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                if (next.intValue() != 24) {
                    arrayList2.add(next);
                }
            }
            Function0<InterfaceC733950Sju> value = this.i.getValue();
            if ((value == null || (interfaceC733950SjuInvoke = value.invoke()) == null || !interfaceC733950SjuInvoke.LJJI(arrayList2)) && ((textStickerApi = Yk1().getTextStickerApi()) == null || !textStickerApi.nL0())) {
                InterfaceC734140SkD textStickerApi2 = Yk1().getTextStickerApi();
                if (textStickerApi2 != null && (listBu0 = textStickerApi2.Bu0(null)) != null) {
                    if ((listBu0 instanceof Collection) && listBu0.isEmpty()) {
                        return true;
                    }
                    Iterator<T> it2 = listBu0.iterator();
                    while (it2.hasNext()) {
                        if (Zk1((BaseSticker) it2.next())) {
                            return false;
                        }
                    }
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [T, com.ss.android.ugc.aweme.editSticker.model.StickerItemModel] */
    @Override // X.InterfaceC730710Seg
    public final void nK() {
        List<StickerItemModel> list;
        ChallengeCenter challengeCenterLJJIIZ;
        ArrayList<AVChallenge> nonRedundantChallenges;
        CreationParamsConfig creationParamsConfigLIZ;
        InterfaceC737630Spq interfaceC737630SpqLJLZ;
        CreationParamsConfig creationParamsConfigLIZ2;
        if (!this.f && !jy().LIZLLL().LJLLILLLL().LJIJ() && !jy().LIZLLL().LJLLILLLL().LJJIIJ() && !jy().LIZLLL().LJLLILLLL().LJIIJ() && !jy().LIZLLL().LJLLILLLL().tf()) {
            InterfaceC737660Spt interfaceC737660SptLJLJL = jy().LIZLLL().LJLJL();
            if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null && (nonRedundantChallenges = challengeCenterLJJIIZ.getNonRedundantChallenges()) != null) {
                Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
                while (it.hasNext()) {
                    if (it.next().getWithStickerOnEditPage() != 1) {
                        InterfaceC737630Spq interfaceC737630SpqLJLZ2 = jy().LIZLLL().LJLZ();
                        if (interfaceC737630SpqLJLZ2 != null && (creationParamsConfigLIZ = interfaceC737630SpqLJLZ2.LIZ()) != null && creationParamsConfigLIZ.getShouldDisplayHashSticker() && !jy().LIZLLL().LJLLILLLL().LJIL() && ((interfaceC737630SpqLJLZ = jy().LIZLLL().LJLZ()) == null || (creationParamsConfigLIZ2 = interfaceC737630SpqLJLZ.LIZ()) == null || !creationParamsConfigLIZ2.getForceNotDisplayHashSticker())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InfoStickerModel infoStickerModelLJIIIIZZ = jy().LIZLLL().LJZ().LJIIIIZZ(null);
            if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
                Iterator<StickerItemModel> it2 = list.iterator();
                while (it2.hasNext()) {
                    StickerItemModel next = it2.next();
                    if (next.isAnimTimestampSticker()) {
                        objectRef.element = next;
                        it2.remove();
                    }
                }
            }
            if (objectRef.element == 0) {
                return;
            }
            this.f = true;
            Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 19));
            final AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(596);
            Observable observableFilter = observableCreate.filter(new Predicate(aFLambdaS362S0000000_9) { // from class: X.0Spf
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS362S0000000_9, "function");
                    this.a = aFLambdaS362S0000000_9;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            Observable observableCreate2 = Observable.create(new AOSubscribeS762S0100000_9(this, 18));
            final AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(490);
            this.h = Observable.zip(observableFilter, observableCreate2.filter(new Predicate(aFLambdaS353S0000000_1) { // from class: X.0Spf
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "function");
                    this.a = aFLambdaS353S0000000_1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }), new BiFunction() { // from class: X.06u4
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object effect1, Object effect2) {
                    Intrinsics.checkNotNullParameter(effect1, "effect1");
                    Intrinsics.checkNotNullParameter(effect2, "effect2");
                    return TuplesKt.to(effect1, effect2);
                }
            }).map(new AFunctionS450S0100000_17(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 1124), 10)).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<StickerItemModel>) this, (EditStickerViewModelV2) 456), 36), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(317), 36));
        }
    }

    @Override // X.InterfaceC730710Seg
    public final void TP(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        setState(new ALambdaS901S0100000_17(enterParams, 907));
    }

    @Override // X.InterfaceC730710Seg
    public final void ZS0(boolean z) {
        setStateImmediate(new ALambdaS27S0010000_17(z, 29));
    }

    @Override // X.InterfaceC730710Seg
    public final void bO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.k.setValue(url);
    }

    @Override // X.InterfaceC730710Seg
    public final void bp0(boolean z) {
        this.q.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC730710Seg
    public final void oQ(List<String> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.n.setValue(packs);
    }

    @Override // X.InterfaceC730710Seg
    public final void qr0(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 30));
    }

    @Override // X.InterfaceC730710Seg
    public final void xW0(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        setState(new ALambdaS901S0100000_17(params, 908));
    }

    @Override // X.InterfaceC730710Seg
    public final void Ed(BaseSticker baseSticker) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.Ed(baseSticker);
        }
    }

    @Override // X.InterfaceC730710Seg
    public final void k61(int i) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJJJLL();
        }
    }

    public final boolean Zk1(BaseSticker baseSticker) {
        if (baseSticker.LJJJLZIJ() == 0) {
            if (baseSticker.LJJIIZI() != Integer.MAX_VALUE && baseSticker.LJJIIZI() != 0 && baseSticker.LJJIIZI() != -2 && baseSticker.LJJIIZI() != jy().getEditor().LJJLIIIJ(baseSticker.j)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC730710Seg
    public final void Gl0(boolean z) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC733950Sju interfaceC733950SjuInvoke2;
        List<BaseSticker> listLJLLI;
        Function0<InterfaceC733950Sju> value = this.i.getValue();
        ArrayList arrayList = null;
        if (value != null && (interfaceC733950SjuInvoke2 = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke2.LJLLI()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
        }
        if (z) {
            if (arrayList == null) {
                return;
            }
        } else if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((BaseSticker) next).LJJLI() != 3) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        } else {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BaseSticker baseSticker = (BaseSticker) it2.next();
                Function0<InterfaceC733950Sju> value2 = this.i.getValue();
                if (value2 != null && (interfaceC733950SjuInvoke = value2.invoke()) != null) {
                    interfaceC733950SjuInvoke.LJIIZILJ(baseSticker);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    @Override // X.InterfaceC730710Seg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f10(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerViewModelV2.f10(java.lang.String):boolean");
    }

    public EditStickerViewModelV2(ObjectContainer diContainer, C732860Si9 componentConfig, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = componentConfig;
        this.c = lifecycle;
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1102));
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f13921m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new C694510R5y<>();
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(388));
        this.q = new C694510R5y<>();
    }

    @Override // X.InterfaceC730710Seg
    public final void At(final Effect effect, final String str, final StickerMobParams stickerMobParams, final String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        setState(new Function1<EditStickerStateV2, EditStickerStateV2>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerViewModelV2$onStickerChoose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EditStickerStateV2 invoke(EditStickerStateV2 editStickerStateV2) {
                EditStickerStateV2 setState = editStickerStateV2;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.ui, setState.onInit, new C693630R2o<>(new C737280SpH(effect, str, stickerMobParams, str2)), setState.showTextSticker, setState.restoreSticker, setState.showAdvEditorTextSticker, setState.enableTimeLineForTemplate);
            }
        });
    }

    @Override // X.InterfaceC730710Seg
    public final void Aq0(View view, float f, float f2, float f3) {
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        if (view != null || ((value = this.i.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (view = interfaceC733950SjuInvoke.getContainer()) != null)) {
            C707650Ria.LIZ(view, f, f2, f3);
        }
        EditStickerGestureInterceptorApi value2 = this.j.getValue();
        if (value2 != null) {
            value2.Pw(f, f2, f3);
        }
        this.o.LJI(new Triple<>(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
    }

    @Override // X.InterfaceC730710Seg
    public final void i90(Context context, CustomSticker sticker, String path, StickerMobParams stickerMobParams, String str) {
        Boolean boolValueOf;
        int width;
        int height;
        BaseSticker baseStickerF9;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        int width2;
        int height2;
        String str2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(path, "path");
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ2 = jy().LJIIIIZZ();
        C733480Sj9 c733480Sj9Iu0 = null;
        if (interfaceC738070SqYLJIIIIZZ2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ2.LIZIZ());
        } else {
            boolValueOf = null;
        }
        String strRelease = "";
        if (C759160TjT.LIZLLL(boolValueOf)) {
            jy().getEditor().LJII();
            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ3 = jy().LJIIIIZZ();
            if (interfaceC738070SqYLJIIIIZZ3 != null) {
                baseStickerF9 = interfaceC738070SqYLJIIIIZZ3.F9();
            } else {
                baseStickerF9 = null;
            }
            InterfaceC732920SiF infoStickerEditApi = Yk1().getInfoStickerEditApi();
            if (infoStickerEditApi != null) {
                String id = sticker.getId();
                CustomStickerImageModel sticker2 = sticker.getSticker();
                if (sticker2 != null) {
                    width2 = sticker2.getWidth();
                } else {
                    width2 = 0;
                }
                CustomStickerImageModel sticker3 = sticker.getSticker();
                if (sticker3 != null) {
                    height2 = sticker3.getHeight();
                } else {
                    height2 = 0;
                }
                if (str3 == null) {
                    str2 = "";
                } else {
                    str2 = str3;
                }
                if (sticker.isIM() && sticker.getAuthorName().length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("黑罐头©");
                    sb.append(sticker.getAuthorName());
                    strRelease = StringBuilderCache.release(sb);
                }
                c733480Sj9Iu0 = infoStickerEditApi.iu0(context, id, path, width2, height2, stickerMobParams, str2, strRelease);
            }
            jy().getEditor().LJLLLLLL();
            if (baseStickerF9 != null && (baseStickerF9 instanceof C733480Sj9)) {
                jy().getEditor().LJJLIIIJL(str3, ActionType.REPLACE_INFO_STICKER.getNameId());
            } else {
                jy().getEditor().LJJLIIIJL(str3, ActionType.ADD_INFO_STICKER.getNameId());
            }
            if (c733480Sj9Iu0 != null && (interfaceC738070SqYLJIIIIZZ = jy().LJIIIIZZ()) != null) {
                interfaceC738070SqYLJIIIIZZ.h2(c733480Sj9Iu0);
                return;
            }
            return;
        }
        InterfaceC732920SiF infoStickerEditApi2 = Yk1().getInfoStickerEditApi();
        if (infoStickerEditApi2 == null) {
            return;
        }
        String id2 = sticker.getId();
        CustomStickerImageModel sticker4 = sticker.getSticker();
        if (sticker4 != null) {
            width = sticker4.getWidth();
        } else {
            width = 0;
        }
        CustomStickerImageModel sticker5 = sticker.getSticker();
        if (sticker5 != null) {
            height = sticker5.getHeight();
        } else {
            height = 0;
        }
        if (str3 == null) {
            str3 = "";
        }
        if (sticker.isIM() && sticker.getAuthorName().length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("黑罐头©");
            sb2.append(sticker.getAuthorName());
            strRelease = StringBuilderCache.release(sb2);
        }
        infoStickerEditApi2.eX(context, id2, path, width, height, stickerMobParams, str3, strRelease);
    }

    @Override // X.InterfaceC730710Seg
    public final void fb0(float f, float f2, float f3, View view, int i, boolean z) {
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        if (view != null || ((value = this.i.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (view = interfaceC733950SjuInvoke.getContainer()) != null)) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("view: ");
            sb.append(view);
            sb.append(" scale: ");
            sb.append(f);
            sb.append(",  transY: ");
            sb.append(i);
            C1G59.LIZLLL(c1776250wDM, "updateLayoutWithPreviewAnimator", StringBuilderCache.release(sb));
            view.setPivotX(view.getWidth() / 2.0f);
            view.setPivotY(view.getHeight() / 2.0f);
            if (!Float.isNaN(f) && !Float.isInfinite(f)) {
                view.setScaleX(f);
                view.setScaleY(f);
            }
            view.setTranslationY(-i);
            if (z) {
                view.setTranslationX(0.0f);
            }
        }
        EditStickerGestureInterceptorApi value2 = this.j.getValue();
        if (value2 != null) {
            value2.Pw(f, f2, f3);
        }
        this.o.LJI(new Triple<>(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
    }
}
