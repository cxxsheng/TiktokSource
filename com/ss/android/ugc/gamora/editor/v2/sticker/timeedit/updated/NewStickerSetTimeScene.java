package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated;

import X.AbstractC735300Sm5;
import X.C05BW;
import X.C0GR3;
import X.C0R1K;
import X.C0S4R;
import X.C1FGX;
import X.C2182321AMh;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C702830Rao;
import X.C706770RhA;
import X.C728010SaK;
import X.C728020SaL;
import X.C728040SaN;
import X.C731450Sfs;
import X.C731840SgV;
import X.C733270Sio;
import X.C733480Sj9;
import X.C733590SjK;
import X.C733600SjL;
import X.C735240Slz;
import X.C735250Sm0;
import X.C735270Sm2;
import X.C735290Sm4;
import X.InterfaceC287890BAa;
import X.InterfaceC288010BAm;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733950Sju;
import X.InterfaceC734580Skv;
import X.InterfaceC734850SlM;
import X.InterfaceC736130SnQ;
import X.InterfaceC736600SoB;
import X.InterfaceC740980SvF;
import Y.AComparatorS70S0000000_17;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.StickerSetTimeState;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.StickerTimeEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.manager.StickerTimeDurationType;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class NewStickerSetTimeScene extends AbstractC735300Sm5 implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer b;
    public FrameLayout c;
    public final Lazy d;
    public BaseSticker e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C735240Slz f13953m;
    public float n;
    public float o;
    public InterfaceC734850SlM p;
    public final C735290Sm4 q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C735270Sm2 f13954t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final EditInfoStickerConfigure LLJJL() {
        return (EditInfoStickerConfigure) this.k.getValue();
    }

    public final IEditDataDelegate LLJLIL() {
        return (IEditDataDelegate) this.f.getValue(this, A[0]);
    }

    public final EditStickerAdaptApi LLJLLIL() {
        return (EditStickerAdaptApi) this.j.getValue(this, A[4]);
    }

    public final InterfaceC732900SiD LLJLLL() {
        return (InterfaceC732900SiD) this.g.getValue(this, A[1]);
    }

    public final IPreviewApiDelegate LLJZIJLIL() {
        return (IPreviewApiDelegate) this.h.getValue(this, A[2]);
    }

    public final StickerSetTimeLayout LLLII() {
        return (StickerSetTimeLayout) this.d.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final InterfaceC733950Sju LLL() {
        return ((InterfaceC732660Shp) this.y.getValue()).M6(LLJJIJIIJIL().LIZ.invoke());
    }

    @Override // X.AbstractC735300Sm5
    public final void onShow() {
        this.p = LLL().LJJIFFI();
        LLL().LJIILJJIL(C733270Sio.LIZ);
    }

    public final C735240Slz LLJJJ() {
        if (this.f13953m == null) {
            float fLJIIIZ = C706770RhA.LJIIIZ(requireActivity()) - C05BW.LIZ(98.0f);
            int iLIZ = (int) C05BW.LIZ(32.0f);
            int i = (int) ((iLIZ / 16.0f) * 9.0f);
            this.f13953m = new C735240Slz(i, iLIZ, (int) (fLJIIIZ % i), (int) Math.ceil(fLJIIIZ / i), fLJIIIZ);
        }
        C735240Slz c735240Slz = this.f13953m;
        Intrinsics.checkNotNull(c735240Slz);
        return c735240Slz;
    }

    public final int LLLIIIIL() {
        return (((C706770RhA.LIZJ(SceneExtensionsKt.LJ(this)) - (((int) UIUtils.dip2Px(SceneExtensionsKt.LJ(this), 210.0f)) + 84)) - C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this))) - C706770RhA.LJFF(SceneExtensionsKt.LJ(this))) - ((int) UIUtils.dip2Px(SceneExtensionsKt.LJ(this), 36.0f));
    }

    @Override // X.AbstractC735300Sm5
    public final void onHide() {
        LLL().LJII();
        if (this.p != null) {
            InterfaceC733950Sju interfaceC733950SjuLLL = LLL();
            InterfaceC734850SlM interfaceC734850SlM = this.p;
            Intrinsics.checkNotNull(interfaceC734850SlM);
            interfaceC733950SjuLLL.LJIILJJIL(interfaceC734850SlM);
            return;
        }
        LLL().LJIILJJIL(C731450Sfs.LIZ);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewStickerSetTimeScene.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewStickerSetTimeScene.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewStickerSetTimeScene.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewStickerSetTimeScene.class, "activityRegistryDelegate", "getActivityRegistryDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IListenableActivityRegistryDelegate;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewStickerSetTimeScene.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final List<BaseSticker> LLJJJIL() {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        int duration = LLJZIJLIL().getDuration();
        Function0<InterfaceC733950Sju> value = LLJLLIL().ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                BaseSticker baseSticker = (BaseSticker) obj;
                if ((!(baseSticker instanceof C733480Sj9) || !((C733480Sj9) baseSticker).Q) && !(baseSticker instanceof TextStickerV2)) {
                    if (baseSticker instanceof C733600SjL) {
                        C733600SjL c733600SjL = (C733600SjL) baseSticker;
                        if (ADVEditorExtKt.LJFF(c733600SjL) || ADVEditorExtKt.LJI(c733600SjL) || C733590SjK.LIZJ(c733600SjL.L.LIZIZ)) {
                        }
                    }
                }
                arrayList.add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!C731840SgV.LIZ((BaseSticker) next) || !ExtensionKt.LJIIJ()) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((BaseSticker) next2).LJJJLZIJ() < duration) {
                    arrayList3.add(next2);
                }
            }
            List<BaseSticker> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS70S0000000_17(39));
            if (listSortedWith != null) {
                return listSortedWith;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static String LLLFF(BaseSticker baseSticker) {
        if (baseSticker instanceof C733480Sj9) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "text";
    }

    public final void LLLILZJ(BaseSticker baseSticker) {
        this.e = baseSticker;
        if (!C0S4R.LIZ()) {
            LLL().Ed(this.e);
            if (baseSticker != null) {
                baseSticker.LLIIJI(true);
            }
        }
        if (C0S4R.LIZ()) {
            LLL().LJJJ(this.e);
        }
        LLLII().LJFF(baseSticker, LLJZIJLIL().getDuration());
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        if (!StickerHelpBoxBtnOpt.LIZ()) {
            if (!z) {
                int i = BaseSticker.H;
                BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                int i2 = BaseSticker.H;
                BaseSticker.I = this.o;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLIIL(BaseSticker baseSticker) {
        VideoCoverDataSource videoCoverDataSource = (VideoCoverDataSource) this.l.getValue();
        videoCoverDataSource.LIZIZ.a.trimHead();
        videoCoverDataSource.LIZIZ().subscribe(videoCoverDataSource.LIZIZ);
        if (baseSticker != 0) {
            baseSticker.LJLIIL();
            baseSticker.LLF(0.0f);
            baseSticker.h = true;
        }
        if (baseSticker instanceof InterfaceC734580Skv) {
            C1FGX c1fgxLIZJ = ((InterfaceC734580Skv) baseSticker).LIZJ();
            LLJLLL().LJJLIIIJJIZ(c1fgxLIZJ.getNleAudioTrackUuid(), c1fgxLIZJ.getAudioTrackFilePath(), baseSticker.j);
        }
        LLLII().LJ(baseSticker);
        MobClickBus.LIZ(new C728040SaN(LLJJL(), LLLFF(baseSticker)));
    }

    public final void LLLILZ(int i) {
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            if (!C0S4R.LIZ()) {
                if (i >= baseSticker.LJJJLZIJ() && (i <= baseSticker.LJJIIZI() || baseSticker.LJJIIZI() == -2)) {
                    baseSticker.LLIIJI(true);
                } else {
                    baseSticker.LJLIIL();
                }
            }
            if (C0S4R.LIZ()) {
                if (i >= baseSticker.LJJJLZIJ() && (i <= baseSticker.LJJIIZI() || baseSticker.LJJIIZI() == -2)) {
                    LLL().LJJJ(this.e);
                } else {
                    LLL().LJJJ(null);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Sm4] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0Sm2] */
    public NewStickerSetTimeScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1314));
        this.f = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.h = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC740980SvF.class);
        this.j = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1307));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1315));
        this.n = 1.0f;
        this.o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.q = new InterfaceC736600SoB() { // from class: X.0Sm4
            @Override // X.InterfaceC736600SoB
            public final void LJLLLLLL() {
            }

            @Override // X.InterfaceC736600SoB
            public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
            }

            @Override // X.InterfaceC736600SoB
            public final void LLJLIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZJ(baseSticker, str);
            }

            @Override // X.InterfaceC736600SoB
            public final void LLLLLJIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZIZ(baseSticker, str);
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1310));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1308));
        this.f13954t = new InterfaceC736600SoB() { // from class: X.0Sm2
            @Override // X.InterfaceC736600SoB
            public final void LJLLLLLL() {
            }

            @Override // X.InterfaceC736600SoB
            public final void LLJLIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZJ(baseSticker, str);
            }

            @Override // X.InterfaceC736600SoB
            public final void LLLLLJIL(BaseSticker baseSticker, String str) {
                C721720SCp.LIZIZ(baseSticker, str);
            }

            @Override // X.InterfaceC736600SoB
            public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                this.a.LLLIIL(baseSticker);
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1313));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1309));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1312));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StickerTimeEditViewModel.class);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 52));
        this.y = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1311));
    }

    public final void LLLIILIL(boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (BaseSticker baseSticker : LLJJJIL()) {
            if ((baseSticker instanceof TextStickerV2) || (baseSticker instanceof C733600SjL)) {
                z2 = true;
            }
            if (baseSticker.E) {
                z3 = true;
            }
        }
        if (z) {
            MobClickBus.LIZ(new C728010SaK(LLJJL(), z2, z3));
        } else {
            MobClickBus.LIZ(new C728020SaL(LLJJL(), z2, z3));
        }
        StickerSetTimeLayout stickerSetTimeLayoutLLLII = LLLII();
        Handler handler = stickerSetTimeLayoutLLLII.getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, stickerSetTimeLayoutLLLII.o);
        }
        if (!z) {
            List<BaseSticker> listLJLLI = LLL().LJLLI();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (((BaseSticker) obj).h) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LLL().LJIIZILJ((BaseSticker) it.next());
            }
        }
        InterfaceC736130SnQ interfaceC736130SnQBd = LLJZIJLIL().Bd();
        if (interfaceC736130SnQBd != null) {
            interfaceC736130SnQBd.LIZ(false);
        }
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
        LLJZIJLIL().Ld(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityLJ.getResources(), R.color.__res_0x7f061be3), C706770RhA.LJIILIIL(fragmentActivityLJ), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 258.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LLLIIIIL() - ((int) UIUtils.dip2Px(fragmentActivityLJ, 36.0f)), AVScreenAdaptPresenter.LIZ.LIZLLL());
        LLJZIJLIL().Kd(IPreviewApiDelegate.GestureStatus.NORMAL);
        Iterator<T> it2 = LLL().LJLLI().iterator();
        while (it2.hasNext()) {
            ((BaseSticker) it2.next()).LJLIIL();
        }
        LLL().LJII();
        LLL().LJJJLIIL();
        if (!z) {
            LLJLLIL().onStickerEvent(this.e, LLJJIJIIJIL().LIZ.invoke(), EditStickerAdaptApi.StickerEventType.SET_TIME);
        }
        ((StickerTimeEditViewModel) this.x.getValue()).Yk1(z);
        ((InterfaceC740980SvF) this.i.getValue(this, A[3])).LJJIJIIJIL((C0GR3) this.w.getValue());
        LLJLLL().LIZ(100);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC735300Sm5
    public final void LLJJIJIL(String previousPack, String curPack) {
        Intrinsics.checkNotNullParameter(previousPack, "previousPack");
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        VideoCoverDataSource videoCoverDataSource = (VideoCoverDataSource) this.l.getValue();
        videoCoverDataSource.LIZIZ.a.trimHead();
        videoCoverDataSource.LIZIZ().subscribe(videoCoverDataSource.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Slt] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0Slu] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.c = frameLayout;
        final ArrayList arrayListLIZIZ = C702830Rao.LIZIZ(LLJLIL().LJLLL().LJI(), false, null, false, 14);
        C735240Slz c735240SlzLLJJJ = LLJJJ();
        C2182321AMh c2182321AMh = new C2182321AMh(arrayListLIZIZ, c735240SlzLLJJJ.LJ);
        c2182321AMh.LIZIZ(1.0f, arrayListLIZIZ);
        C735250Sm0 c735250Sm0 = new C735250Sm0();
        c735250Sm0.LIZ = new int[]{c735240SlzLLJJJ.LIZ, c735240SlzLLJJJ.LIZIZ, c735240SlzLLJJJ.LIZJ};
        c735250Sm0.LJ = (VideoCoverDataSource) this.l.getValue();
        c735250Sm0.LIZIZ = arrayListLIZIZ;
        c735250Sm0.LIZJ = c2182321AMh.LIZIZ;
        c735250Sm0.LIZLLL = 1;
        LLLII().LIZ(new InterfaceC287890BAa() { // from class: X.0Slu
            @Override // X.InterfaceC287890BAa
            public final void LIZIZ() {
                this.LIZ.LLLIILIL(false);
            }

            @Override // X.InterfaceC287890BAa
            public final void onCloseClick() {
                this.LIZ.LLLIILIL(true);
            }

            @Override // X.InterfaceC287890BAa
            public final void onPause() {
                this.LIZ.LLJLLL().pause();
            }

            @Override // X.InterfaceC287890BAa
            public final void onPlay() {
                this.LIZ.LLJLLL().LIZ(100);
            }

            @Override // X.InterfaceC287890BAa
            public final ArrayList<VideoSegment> LJ() {
                return C702830Rao.LIZIZ(this.LIZ.LLJLIL().LJLLL().LJI(), false, null, false, 14);
            }

            @Override // X.InterfaceC287890BAa
            public final int getCurrentTimeStamp() {
                return this.LIZ.LLJLLL().LJLLL(this.LIZ.LLJJIJIIJIL().LIZ.invoke());
            }

            @Override // X.InterfaceC287890BAa
            public final boolean LIZJ() {
                if (this.LIZ.LLJZIJLIL().getDuration() - this.LIZ.LLJLLL().LJLLL(this.LIZ.LLJJIJIIJIL().LIZ.invoke()) >= 3000) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC287890BAa
            public final void LJFF(int i) {
                this.LIZ.LLLILZ(i);
            }

            @Override // X.InterfaceC287890BAa
            public final void LIZ(BaseSticker baseSticker) {
                ((C731900Sgb) this.LIZ.u.getValue()).f = baseSticker;
                this.LIZ.LLLILZJ(baseSticker);
                this.LIZ.getClass();
                MobClickBus.LIZ(new C728050SaO(this.LIZ.LLJJL(), NewStickerSetTimeScene.LLLFF(baseSticker)));
            }

            @Override // X.InterfaceC287890BAa
            public final void LIZLLL(int i) {
                String str;
                if (i == StickerTimeDurationType.THREE_SECONDS.getType()) {
                    int iLJLLL = this.LIZ.LLJLLL().LJLLL(this.LIZ.LLJJIJIIJIL().LIZ.invoke());
                    BaseSticker baseSticker = this.LIZ.e;
                    if (baseSticker != null) {
                        baseSticker.LLIIJLIL(iLJLLL, iLJLLL + 3000);
                    }
                    str = "3s";
                } else if (i == StickerTimeDurationType.PACK.getType()) {
                    int iLJLLL2 = this.LIZ.LLJLLL().LJLLL(this.LIZ.LLJJIJIIJIL().LIZ.invoke());
                    if (arrayListLIZIZ.size() == 1) {
                        NewStickerSetTimeScene newStickerSetTimeScene = this.LIZ;
                        BaseSticker baseSticker2 = newStickerSetTimeScene.e;
                        if (baseSticker2 != null) {
                            baseSticker2.LLIIJLIL(0, newStickerSetTimeScene.LLJZIJLIL().getDuration());
                        }
                    } else {
                        Iterator<VideoSegment> it = arrayListLIZIZ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        long j = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            long j2 = it.next().c + j;
                            long j3 = iLJLLL2;
                            if (j <= j3 && j3 <= j2) {
                                BaseSticker baseSticker3 = this.LIZ.e;
                                if (baseSticker3 != null) {
                                    baseSticker3.LLIIJLIL((int) j, (int) j2);
                                }
                            } else {
                                j = j2;
                            }
                        }
                    }
                    str = "clip";
                } else if (i == StickerTimeDurationType.FULL.getType()) {
                    NewStickerSetTimeScene newStickerSetTimeScene2 = this.LIZ;
                    BaseSticker baseSticker4 = newStickerSetTimeScene2.e;
                    if (baseSticker4 != null) {
                        baseSticker4.LLIIJLIL(0, newStickerSetTimeScene2.LLJZIJLIL().getDuration());
                    }
                    str = "all";
                } else {
                    str = "";
                }
                BaseSticker baseSticker5 = this.LIZ.e;
                if (baseSticker5 != null) {
                    baseSticker5.E = true;
                }
                MobClickBus.LIZ(new C728030SaM(this.LIZ.LLJJL(), NewStickerSetTimeScene.LLLFF(baseSticker5), str));
                NewStickerSetTimeScene newStickerSetTimeScene3 = this.LIZ;
                BaseSticker baseSticker6 = newStickerSetTimeScene3.e;
                if (baseSticker6 != null) {
                    if (C0S4R.LIZ()) {
                        newStickerSetTimeScene3.LLL().LJJJ(baseSticker6);
                    }
                    if (!C0S4R.LIZ()) {
                        baseSticker6.LLIIJI(true);
                    }
                    newStickerSetTimeScene3.LLLII().LJII(baseSticker6, newStickerSetTimeScene3.LLJZIJLIL().getDuration());
                }
            }
        }, new InterfaceC288010BAm() { // from class: X.0Slt
            @Override // X.InterfaceC288010BAm
            public final void LIZIZ(BaseSticker baseSticker) {
                boolean z = true;
                if (baseSticker != null) {
                    baseSticker.E = true;
                }
                if (!(baseSticker instanceof C733480Sj9) || !C732820Si5.LIZIZ((C733480Sj9) baseSticker)) {
                    z = false;
                }
                this.LIZ.getClass();
                String strLLLFF = NewStickerSetTimeScene.LLLFF(baseSticker);
                this.LIZ.LLJJL().LJIILLIIL = baseSticker instanceof InterfaceC734580Skv;
                MobClickBus.LIZ(new C0SXF(this.LIZ.LLJJL(), z, strLLLFF));
            }

            @Override // X.InterfaceC288010BAm
            public final void seekTo(int i) {
                this.LIZ.LLLII().LJI();
                this.LIZ.LLLII().LIZLLL();
                this.LIZ.LLJLLL().LJLZ(i, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LIZ.LLJJIJIIJIL().LIZ.invoke());
                this.LIZ.LLJLLL().pause();
                this.LIZ.LLLILZ(i);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
            @Override // X.InterfaceC288010BAm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.tools.sticker.manager.BaseSticker r10, int r11, int r12) {
                /*
                    r9 = this;
                    r4 = r11
                    if (r10 == 0) goto L25
                    int r0 = r10.LJJJLZIJ()
                    if (r0 != r4) goto L22
                    int r0 = r10.LJJIIZI()
                    if (r0 != r12) goto L22
                Lf:
                    com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene r0 = r9.LIZ
                    com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.StickerSetTimeLayout r1 = r0.LLLII()
                    r1.getClass()
                    com.ss.android.ugc.tools.sticker.manager.StickerTimeDurationType r0 = com.ss.android.ugc.tools.sticker.manager.StickerTimeDurationType.NONE
                    int r0 = r0.getType()
                    r1.setQuickDurationSelected(r0)
                    return
                L22:
                    r10.LLIIJLIL(r4, r12)
                L25:
                    com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene r2 = r9.LIZ
                    r2.getClass()
                    boolean r0 = r10 instanceof com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2
                    if (r0 == 0) goto Lf
                    com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r10 = (com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2) r10
                    X.0SFP r0 = r10.LLIILII()
                    com.ss.android.ugc.tools.sticker.text.TextStickerModel r7 = r0.LIZIZ
                    boolean r0 = r7.getHasReadTextAudio()
                    if (r0 == 0) goto Lf
                    X.0SiD r0 = r2.LLJLLL()
                    X.0Si4 r3 = r0.LJIILL()
                    X.0SiD r1 = r2.LLJLLL()
                    X.0Sm8 r0 = r2.LLJJIJIIJIL()
                    kotlin.jvm.functions.Function0<java.lang.String> r0 = r0.LIZ
                    java.lang.Object r0 = r0.invoke()
                    java.lang.String r0 = (java.lang.String) r0
                    int r0 = r1.LJLLILLLL(r0)
                    long r5 = (long) r0
                    X.0Sm8 r0 = r2.LLJJIJIIJIL()
                    kotlin.jvm.functions.Function0<java.lang.String> r0 = r0.LIZ
                    java.lang.Object r8 = r0.invoke()
                    java.lang.String r8 = (java.lang.String) r8
                    r3.LJIIL(r4, r5, r7, r8)
                    goto Lf
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C735180Slt.LIZ(com.ss.android.ugc.tools.sticker.manager.BaseSticker, int, int):void");
            }
        }, c735250Sm0.LIZ());
        LLLII().LIZIZ(LLJJJIL());
        StickerContainer container = LLL().getContainer();
        if (container != null && container.getMeasuredHeight() > 0) {
            this.n = 1.0f - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 258.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / container.getMeasuredHeight());
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = this.n;
            this.o = fRoundToInt * ((1 + f) - 0.1f);
            C733270Sio.LIZJ = f;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.x.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerSetTimeState) obj).getSelectedView();
            }
        }, null, new ALambdaS954S0100000_17(this, 174), 2, null);
        selectNonNullSubscribe((JediViewModel) this.x.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerSetTimeState) obj).getRegisterGestureInterceptor();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 175));
        selectNonNullSubscribe((JediViewModel) this.x.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.NewStickerSetTimeScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerSetTimeState) obj).getUnregisterGestureInterceptor();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 176));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e55, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
