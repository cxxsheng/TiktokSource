package com.ss.android.ugc.aweme.shortvideo.shootmode.photo;

import X.AbstractC21647719h2;
import X.AbstractC2274651Dts;
import X.AbstractC678440QcZ;
import X.C0R23;
import X.C0R84;
import X.C0R8D;
import X.C2268221DjV;
import X.C565630M0g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683750Ql8;
import X.C683780QlB;
import X.C687530QrE;
import X.C690140QvR;
import X.C694390R5m;
import X.C739390Ssg;
import X.InterfaceC1759540vmP;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC428000Gjb;
import X.InterfaceC678450Qca;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC685630QoA;
import X.InterfaceC685810QoS;
import X.InterfaceC686860Qq9;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import X.InterfaceC690800QwV;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC694670R6o;
import Y.AObjectS350S0200000_16;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCamera;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownComponent;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PhotoShootModeComponent extends BaseShootModeComponent<InterfaceC678450Qca> implements InterfaceC678450Qca {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Lazy A;
    public final C680160QfL B;
    public final Lazy C;
    public final ObjectContainer c;
    public final CameraShootMode d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Lazy i;
    public final C680150QfK j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12541m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C683780QlB p;
    public C0R84 q;
    public final Lazy r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f12542t;
    public final C680160QfL u;
    public InterfaceC428000Gjb v;
    public final C680150QfK w;
    public final C680160QfL x;
    public long y;
    public final Lazy z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    public final InterfaceC692890Qzs A0() {
        return (InterfaceC692890Qzs) this.w.getValue(this, D[12]);
    }

    public final InterfaceC690730QwO B0() {
        return (InterfaceC690730QwO) this.l.getValue(this, D[4]);
    }

    public final RecordRatioApiComponent D0() {
        return (RecordRatioApiComponent) this.g.getValue(this, D[1]);
    }

    public final InterfaceC688630Qt0 E0() {
        return (InterfaceC688630Qt0) this.n.getValue(this, D[6]);
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.h.getValue(this, D[2]);
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.j.getValue(this, D[3]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f.getValue(this, D[0]);
    }

    public final InterfaceC690940Qwj u0() {
        return (InterfaceC690940Qwj) this.f12542t.getValue(this, D[10]);
    }

    public final C0R23 x0() {
        return (C0R23) this.s.getValue(this, D[9]);
    }

    public final InterfaceC685810QoS z0() {
        return (InterfaceC685810QoS) this.p.getValue(this, D[8]);
    }

    @Override // X.InterfaceC678450Qca
    public final void hideLoading() {
        InterfaceC428000Gjb interfaceC428000Gjb;
        InterfaceC428000Gjb interfaceC428000Gjb2 = this.v;
        if (interfaceC428000Gjb2 != null && interfaceC428000Gjb2.isShowing() && (interfaceC428000Gjb = this.v) != null) {
            interfaceC428000Gjb.dismiss();
        }
    }

    public final C0R84 F0() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C0R84 c0r84 = new C0R84(activity, (LifecycleOwner) this.c.LJII(null, LifecycleOwner.class), getShortVideoContext().F, (IMediaController) this.C.getValue(), (ICameraController) this.k.getValue(), new C0R8D() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent$initPhotoModule$1
            /* JADX WARN: Removed duplicated region for block: B:118:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
            @Override // X.C0R8D
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C0R8G r21, java.lang.String r22) {
                /*
                    Method dump skipped, instructions count: 858
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent$initPhotoModule$1.LIZ(X.0R8G, java.lang.String):void");
            }
        }, 0);
        c0r84.j = getShortVideoContext();
        return c0r84;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl nextFlowControl;
        super.onDestroy();
        getShortVideoContext().v1 = false;
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            Object objLJII = this.c.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            if (((InterfaceC419010GOi) objLJII).B41(InterfaceC683350QkU.class) != null) {
                Iterator it = ((List) this.r.getValue()).iterator();
                while (it.hasNext()) {
                    C2268221DjV.LIZ().LJL().LIZJ(((AbstractC678440QcZ) it.next()).getActionTag());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl nextFlowControl;
        super.onCreate();
        if (getShortVideoContext().C2 == CameraShootMode.SHOOT_MODE_PHOTO) {
            FragmentActivity activity = getActivity();
            if (C683750Ql8.LIZ(getShortVideoContext()) && !CreativePermissionManager.LIZLLL(32, getActivity()) && activity != null) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11670e, getActivity());
            }
        }
        C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 664));
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 638));
        if (this.c.LIZLLL(InterfaceC690800QwV.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC690800QwV.class, new ALambdaS900S0100000_16(this, 637));
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity2);
            abstractC21647719h2LIZ.ul1(getActivity(), new AObjectS350S0200000_16(this, abstractC21647719h2LIZ, 28));
        }
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            whenReady(this, InterfaceC683350QkU.class, new ALambdaS900S0100000_16(this, 639));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PhotoShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PhotoShootModeComponent.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PhotoShootModeComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PhotoShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PhotoShootModeComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PhotoShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PhotoShootModeComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PhotoShootModeComponent.class, "countdownApi", "getCountdownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PhotoShootModeComponent.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PhotoShootModeComponent.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PhotoShootModeComponent.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(PhotoShootModeComponent.class, "preMusicApiComponent", "getPreMusicApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/mvtemplate/choosemedia/music/AlbumPreMusicComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(PhotoShootModeComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(PhotoShootModeComponent.class, "creationXBizRecordApi", "getCreationXBizRecordApi()Lcom/ss/android/ugc/aweme/shortvideo/xbiz/ICreationXBizRecordApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(PhotoShootModeComponent.class, "recordToolBarRootApi", "getRecordToolBarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl15);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        String uiTag;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        CameraShootMode cameraShootMode = switchEvent.LIZ;
        if (cameraShootMode != null) {
            uiTag = cameraShootMode.getUiTag();
        } else {
            uiTag = null;
        }
        String uiTag2 = switchEvent.LIZIZ.getUiTag();
        C694390R5m c694390R5m = (C694390R5m) this.i.getValue();
        c694390R5m.b.put("photo_mode", Boolean.FALSE);
        boolean z = false;
        if (!getShortVideoContext().u1) {
            getShortVideoContext().v1 = false;
        }
        if ((Intrinsics.areEqual(uiTag, C739390Ssg.LIZJ(R.string.__res_0x7f117445)) && Intrinsics.areEqual(uiTag2, C739390Ssg.LIZJ(R.string.__res_0x7f117446))) || (Intrinsics.areEqual(uiTag2, C739390Ssg.LIZJ(R.string.__res_0x7f117446)) && Intrinsics.areEqual(uiTag, C739390Ssg.LIZJ(R.string.__res_0x7f117445)))) {
            z = true;
        }
        whenReady(this, InterfaceC685240QnX.class, new ALambdaS86S0110000_16(this, z, 25));
        if (this.c.LIZLLL(InterfaceC685630QoA.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC685630QoA.class, new ALambdaS67S1000000_16(uiTag2, 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x017b  */
    @Override // X.InterfaceC687500QrB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZIIL(X.C687530QrE r10) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent.LLLZIIL(X.0QrE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2<? super InterfaceC687510QrC, ? super InterfaceC687500QrB, Unit> registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = shootMode;
        this.e = registerShootMode;
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.h = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(parentScene, this, 72));
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 663));
        this.l = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.f12541m = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.o = C680170QfM.LIZIZ(diContainer, CountDownComponent.class);
        this.p = new C683780QlB(diContainer);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 684));
        this.s = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.f12542t = C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        this.u = C680170QfM.LIZIZ(diContainer, AlbumPreMusicComponent.class);
        this.w = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.x = C680170QfM.LIZIZ(diContainer, InterfaceC694670R6o.class);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 685));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 681));
        this.B = C680170QfM.LIZIZ(diContainer, InterfaceC686860Qq9.class);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 682));
    }

    public final void I0(boolean z, String str, float f, boolean z2, boolean z3, int i) {
        C0R84 c0r84 = null;
        if (z) {
            C0R84 c0r842 = this.q;
            if (c0r842 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoModule");
            } else {
                c0r84 = c0r842;
            }
            c0r84.LIZJ(str, f, z2, z3, new InterfaceC1759540vmP() { // from class: X.0QtS
                @Override // X.InterfaceC1759540vmP
                public final void LIZ(HashMap<String, String> infoMap) {
                    Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                    InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.LIZ.c.LJIILIIL(null, InterfaceC692890Qzs.class);
                    if (interfaceC692890Qzs != null) {
                        interfaceC692890Qzs.xR0(infoMap);
                    }
                }
            }, i);
            return;
        }
        C0R84 c0r843 = this.q;
        if (c0r843 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoModule");
        } else {
            c0r84 = c0r843;
        }
        c0r84.LJ(str, z2, z3, new InterfaceC1759540vmP() { // from class: X.0QtT
            @Override // X.InterfaceC1759540vmP
            public final void LIZ(HashMap<String, String> infoMap) {
                Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.LIZ.c.LJIILIIL(null, InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs != null) {
                    interfaceC692890Qzs.xR0(infoMap);
                }
            }
        }, i);
    }
}
