package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.AbstractC2274651Dts;
import X.C0GNC;
import X.C0GOI;
import X.C0GOK;
import X.C0GQS;
import X.C0GQT;
import X.C0GQU;
import X.C0GQV;
import X.C0GQX;
import X.C0GR4;
import X.C0GR8;
import X.C0GV8;
import X.C0GVO;
import X.C0GX3;
import X.C417570GIu;
import X.C417920GKd;
import X.C418460GMf;
import X.C418580GMr;
import X.C419470GQc;
import X.C419480GQd;
import X.C419500GQf;
import X.C419510GQg;
import X.C419540GQj;
import X.C419570GQm;
import X.C419680GQx;
import X.C421410GXo;
import X.C421750GYw;
import X.C422010GZw;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC419580GQn;
import X.InterfaceC419600GQp;
import X.InterfaceC419630GQs;
import X.InterfaceC419640GQt;
import X.InterfaceC419650GQu;
import X.InterfaceC680210QfQ;
import Y.AObjectS282S0100000_9;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsAlbumImageProcessor;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent extends UIStateComponent<InterfaceC419640GQt, C419500GQf, C419470GQc> implements InterfaceC419640GQt, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12236m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public boolean q;
    public AIGCUgcFusionToolsPageSnapshot r;
    public final AtomicInteger s;

    /* renamed from: t, reason: collision with root package name */
    public final AtomicReference<AigcInspirationStruct> f12237t;
    public final C419540GQj u;
    public final AIGCUgcFusionToolsUIComponent$activityFinishListener$1 v;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C419470GQc> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 114);
    }

    @Override // X.InterfaceC419640GQt
    public final void j00() {
        T0(206);
    }

    public final InterfaceC419580GQn A0() {
        return (InterfaceC419580GQn) this.h.getValue(this, w[4]);
    }

    @Override // X.InterfaceC419640GQt
    public final AIGCUgcFusionToolsAlbumImageProcessor Dv() {
        return (AIGCUgcFusionToolsAlbumImageProcessor) this.n.getValue();
    }

    public final Activity getActivity() {
        return (Activity) this.d.getValue(this, w[0]);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C419500GQf> getDefaultStates() {
        return AFLambdaS305S0000000_9.get$arr$(476);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.i.getValue(this, w[5]);
    }

    public final C0GQV u0() {
        return (C0GQV) this.f.getValue(this, w[2]);
    }

    public final C0GQU z0() {
        return (C0GQU) this.e.getValue(this, w[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (getState().LJIIIIZZ && getState().LJII.getSecond().isEmpty() && getState().LJ != CreateObjectStatus.ONLY_PORTRAIT) {
            u0().Lz();
        }
        this.q = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationCreateMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "dataComponent", "getDataComponent()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/fusion/IAIGCUgcFusionToolsDataApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "imagePreviewApi", "getImagePreviewApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/fusion/IAIGCUgcFusionToolsImagePreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "popoverApi", "getPopoverApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/fusion/IAIGCUgcFusionToolsPopoverApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AIGCUgcFusionToolsUIComponent.class, "businessRouteParams", "getBusinessRouteParams()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationBusinessRouteParams;", 0);
        Reflection.property1(propertyReference1Impl7);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String D0() {
        /*
            r4 = this;
            java.util.concurrent.atomic.AtomicReference<com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct> r0 = r4.f12237t
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct r0 = (com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct) r0
            r3 = 0
            if (r0 == 0) goto L5b
            java.lang.String r2 = r0.getEffectId()
        Lf:
            X.0GQV r0 = r4.u0()
            androidx.lifecycle.MutableLiveData r0 = r0.rA0()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData) r0
            if (r0 == 0) goto L59
            java.lang.String r1 = r0.LJ
        L21:
            X.0GQV r0 = r4.u0()
            androidx.lifecycle.MutableLiveData r0 = r0.rA0()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData) r0
            if (r0 == 0) goto L39
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZLLL
            if (r0 == 0) goto L39
            java.lang.String r3 = r0.getEffectId()
        L39:
            if (r2 == 0) goto L41
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 == 0) goto L4b
        L41:
            if (r1 == 0) goto L57
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L57
            if (r2 == 0) goto L51
        L4b:
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 == 0) goto L56
        L51:
            r2 = r1
        L52:
            if (r2 != 0) goto L56
            java.lang.String r2 = ""
        L56:
            return r2
        L57:
            r2 = r3
            goto L52
        L59:
            r1 = r3
            goto L21
        L5b:
            r2 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent.D0():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean I0() {
        AIGCUgcFusionToolsData.ContentType contentType;
        InterfaceC419650GQu interfaceC419650GQu = getState().LIZ;
        AigcMediaEnum aigcMediaEnum = null;
        if (interfaceC419650GQu != null) {
            contentType = interfaceC419650GQu.getContentType();
        } else {
            contentType = null;
        }
        if (contentType != null || getState().LIZIZ.LIZIZ.length() != 0 || getState().LIZJ != null) {
            return false;
        }
        AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
        if (aIGCUgcFusionToolsPagePresetData != null && aIGCUgcFusionToolsPagePresetData.LJII != null) {
            AigcMediaEnum aigcMediaEnum2 = getState().LIZLLL;
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData2 = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
            if (aIGCUgcFusionToolsPagePresetData2 != null) {
                aigcMediaEnum = aIGCUgcFusionToolsPagePresetData2.LJII;
            }
            if (aigcMediaEnum2 != aigcMediaEnum) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0() {
        boolean zIsNightMode;
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        } else {
            zIsNightMode = true;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) u0().T3().getValue();
        AiPortraitModelListResponse aiPortraitModelListResponse2 = null;
        if (aiPortraitModelListResponse == null) {
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
            if (aIGCUgcFusionToolsPagePresetData != null) {
                aiPortraitModelListResponse = aIGCUgcFusionToolsPagePresetData.LIZIZ;
            } else {
                aiPortraitModelListResponse = null;
            }
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//tools/ai_creation/lora/multi/portrait/switch");
        smartRouteBuildRoute.withParam("force_dark", zIsNightMode);
        smartRouteBuildRoute.withParam("enter_from", "aigc_create_page");
        smartRouteBuildRoute.withParam("shoot_way", "aigc_create_page");
        smartRouteBuildRoute.withParam("ai_entrance", "aigc_role_change");
        if (aiPortraitModelListResponse instanceof Parcelable) {
            aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        }
        smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse2);
        smartRouteBuildRoute.open();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC419630GQs interfaceC419630GQs;
        C0GX3 c0gx3;
        super.onDestroy();
        this.f12236m.getValue().getClass();
        Collection<Deferred<List<String>>> collectionValues = AIGCUgcFusionToolsImageUploader.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        AIGCUgcFusionToolsImageUploader.LIZIZ.clear();
        AIGCUgcFusionToolsImageUploader.LIZJ.clear();
        ComponentCallbacks2 activity = getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.X(this.u);
        }
        ComponentCallbacks2 activity2 = getActivity();
        if ((activity2 instanceof InterfaceC419630GQs) && (interfaceC419630GQs = (InterfaceC419630GQs) activity2) != null) {
            interfaceC419630GQs.y0(this.v);
        }
        EventBus.getDefault().unregister(this);
    }

    public final List<AigcPromptStruct> x0() {
        List<C419680GQx> list = getState().LJIIL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C419680GQx) obj).LIZLLL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C419680GQx c419680GQx = (C419680GQx) it.next();
            arrayList2.add(new AigcPromptStruct(c419680GQx.LIZ, 1, c419680GQx.LIZIZ));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        AIGCUgcFusionToolsPagePresetData.DataType dataType;
        Integer numValueOf;
        String modeIdImpl;
        AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ;
        C419480GQd c419480GQd;
        AiPortraitModelStruct aiPortraitModelStruct;
        AIGCUgcFusionToolsData.ContentType contentType;
        super.onStop();
        AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
        String string = null;
        if (aIGCUgcFusionToolsPagePresetData != null) {
            dataType = aIGCUgcFusionToolsPagePresetData.LIZ;
        } else {
            dataType = null;
        }
        if (dataType != AIGCUgcFusionToolsPagePresetData.DataType.SHOOT_SAME) {
            if (this.q) {
                C0GQX.LIZ(null);
                return;
            }
            Keva keva = C0GQX.LIZ;
            InterfaceC419650GQu interfaceC419650GQu = getState().LIZ;
            if (interfaceC419650GQu != null && (contentType = interfaceC419650GQu.getContentType()) != null) {
                numValueOf = Integer.valueOf(contentType.getValue());
            } else {
                numValueOf = null;
            }
            InterfaceC419650GQu interfaceC419650GQu2 = getState().LIZ;
            if ((interfaceC419650GQu2 instanceof C419480GQd) && (c419480GQd = (C419480GQd) interfaceC419650GQu2) != null && (aiPortraitModelStruct = c419480GQd.a) != null) {
                modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            InterfaceC419650GQu interfaceC419650GQu3 = getState().LIZ;
            if ((interfaceC419650GQu3 instanceof AIGCUgcFusionToolsPageCreateObjectAlbumData) && (aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ = (AIGCUgcFusionToolsPageCreateObjectAlbumData) interfaceC419650GQu3) != null) {
                AIGCUgcFusionToolsAlbumImageProcessor aIGCUgcFusionToolsAlbumImageProcessorDv = Dv();
                String absolutePath = aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ.getPath();
                aIGCUgcFusionToolsAlbumImageProcessorDv.getClass();
                Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
                C0GQS c0gqs = aIGCUgcFusionToolsAlbumImageProcessorDv.LIZIZ.get(absolutePath);
                if (c0gqs != null) {
                    aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ = AIGCUgcFusionToolsPageCreateObjectAlbumData.LIZ(aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ, null, c0gqs.LIZIZ, c0gqs.LIZ, 1023);
                }
            } else {
                aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ = null;
            }
            CharSequence charSequence = getState().LIZIZ.LIZIZ;
            if (!StringsKt__StringsKt.isBlank(charSequence) && charSequence != null) {
                string = charSequence.toString();
            }
            C0GQX.LIZ(new C419510GQg(numValueOf, modeIdImpl, aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ, string, getState().LIZJ, getState().LIZLLL.getValue(), SystemClock.elapsedRealtime(), x0()));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C0GX3 c0gx3;
        InterfaceC419630GQs interfaceC419630GQs;
        super.onCreate();
        this.p = ((C0GV8) this.j.getValue(this, w[6])).LJIIIZ;
        EventBus.getDefault().register(this);
        ComponentCallbacks2 activity = getActivity();
        if ((activity instanceof InterfaceC419630GQs) && (interfaceC419630GQs = (InterfaceC419630GQs) activity) != null) {
            interfaceC419630GQs.A(this.v);
        }
        ComponentCallbacks2 activity2 = getActivity();
        if ((activity2 instanceof C0GX3) && (c0gx3 = (C0GX3) activity2) != null) {
            c0gx3.LLIIZ(this.u);
        }
        this.b.add(this.c, (Scene) this.k.getValue(), "fusion_scene");
        u0().rA0().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 343)));
        u0().MD0().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 345)));
        u0().T3().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 346)));
        u0().zN().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 348)));
        u0().vf1().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 350)));
        A0().gL().observe(this, new AObjectS282S0100000_9(this, 2));
        A0().IX().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 353)));
        u0().cA().observe(this, new C421750GYw(new ALambdaS893S0100000_9(this, 355)));
        AIGCMobUtils.LJJJJLI(z0().LIZIZ, z0().LIZLLL, z0().LIZJ, z0().LJII, z0().LJIIIIZZ, z0().LJIIIZ, z0().LJIIJ);
    }

    public final boolean O0(AIGCUgcFusionToolsPageSnapshot snapshot) {
        if (!P0(snapshot)) {
            return false;
        }
        AigcMediaEnum aigcMediaEnum = getState().LIZLLL;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (snapshot.LIZLLL != aigcMediaEnum) {
            return false;
        }
        return true;
    }

    public final void W0(String str) {
        AIGCMobUtils.LJJJJIZL(getState().LJI.size(), getState().LJII.getSecond().size(), z0().LIZIZ, z0().LIZJ, str);
    }

    public static AIGCUgcFusionToolsPageSnapshot Z0(AigcInspirationStruct aigcInspirationStruct) {
        AIGCUgcFusionToolsData.ContentType contentType;
        List<String> urlListImpl;
        AIGCUgcFusionToolsPageSnapshot.Type type = AIGCUgcFusionToolsPageSnapshot.Type.INSPIRATION;
        InterfaceC419650GQu interfaceC419650GQu = null;
        if (Intrinsics.areEqual(aigcInspirationStruct.getAigcType(), AIType.AIUGCLora.getValue())) {
            contentType = AIGCUgcFusionToolsData.ContentType.Portrait;
        } else {
            contentType = AIGCUgcFusionToolsData.ContentType.Medias;
        }
        AigcMediaEnum resourceType = aigcInspirationStruct.getResourceType();
        LoraUgcPrompt loraUgcPrompt = aigcInspirationStruct.getLoraUgcPrompt();
        List<AigcResource> referenceResourceList = aigcInspirationStruct.getReferenceResourceList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(referenceResourceList, 10));
        for (AigcResource aigcResource : referenceResourceList) {
            AigcRefImageResource.Type type2 = AigcRefImageResource.Type.Remote;
            Integer mediaTypeImpl = aigcResource.getMediaTypeImpl();
            Integer materialTypeImpl = aigcResource.getMaterialTypeImpl();
            String uriImpl = aigcResource.getUriImpl();
            UrlStruct urlImpl = aigcResource.getUrlImpl();
            String binaryDataImpl = aigcResource.getBinaryDataImpl();
            String extraImpl = aigcResource.getExtraImpl();
            UrlStruct cover = aigcInspirationStruct.getCover();
            if (cover != null) {
                urlListImpl = cover.getUrlListImpl();
            } else {
                urlListImpl = null;
            }
            arrayList.add(new AigcRefImageResource(type2, null, new AigcRemoteRefImageResource(false, mediaTypeImpl, materialTypeImpl, uriImpl, urlImpl, binaryDataImpl, extraImpl, urlListImpl)));
        }
        return new AIGCUgcFusionToolsPageSnapshot(type, interfaceC419650GQu, contentType, resourceType, loraUgcPrompt, arrayList, 66);
    }

    public final void E0(AICreationCheckResult aICreationCheckResult) {
        AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ = C418460GMf.LIZ(aICreationCheckResult);
        setState(new ALambdaS893S0100000_9(aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ, 340));
        C0GQV c0gqvU0 = u0();
        InspirationRecommendRequest.Part part = InspirationRecommendRequest.Part.IMAGE;
        C419570GQm c419570GQm = InspirationRecommendRequest.Gender.Companion;
        Integer gender = aICreationCheckResult.getGender();
        c419570GQm.getClass();
        c0gqvU0.dA(new InspirationRecommendRequest(part, C419570GQm.LIZ(gender)));
        u0().js(aIGCUgcFusionToolsPageCreateObjectAlbumDataLIZ, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsUIComponent$handleAlbumImageSelection$2(this, aICreationCheckResult, null), 2, null);
    }

    public final boolean N0(AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData) {
        String strLIZJ;
        LoraUgcPrompt aigcUgcPrompts;
        List<AigcPromptStruct> ugcTextImpl;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ;
        if (aIGCUgcFusionToolsData != null && (aigcUgcPrompts = aIGCUgcFusionToolsData.getAigcUgcPrompts()) != null && (ugcTextImpl = aigcUgcPrompts.getUgcTextImpl()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ugcTextImpl.iterator();
            while (it.hasNext()) {
                String strM808getContentImpl = ((AigcPromptStruct) it.next()).m808getContentImpl();
                if (strM808getContentImpl != null) {
                    arrayList.add(strM808getContentImpl);
                }
            }
            strLIZJ = C421410GXo.LIZJ(arrayList);
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, getState().LIZIZ.LIZIZ.toString())) {
            List<AigcRefImageResource> refImageResources = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ.getRefImageResources();
            if (refImageResources == null) {
                refImageResources = CollectionsKt__CollectionsKt.emptyList();
            }
            if (C0GQT.LIZIZ(refImageResources, getState().LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P0(AIGCUgcFusionToolsPageSnapshot snapshot) {
        AIGCUgcFusionToolsData.ContentType contentType;
        InterfaceC419650GQu interfaceC419650GQu = getState().LIZ;
        AIGCUgcFusionToolsData.ContentType contentType2 = null;
        if (interfaceC419650GQu != null) {
            contentType = interfaceC419650GQu.getContentType();
        } else {
            contentType = null;
        }
        if (contentType != null) {
            InterfaceC419650GQu interfaceC419650GQu2 = getState().LIZ;
            if (interfaceC419650GQu2 != null) {
                contentType2 = interfaceC419650GQu2.getContentType();
            }
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            if (snapshot.LIZJ != contentType2) {
                return false;
            }
        }
        if (C0GQT.LIZ(snapshot, getState().LIZIZ.LIZIZ.toString())) {
            List<AigcRefImageResource> listEmptyList = snapshot.LJFF;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (C0GQT.LIZIZ(listEmptyList, getState().LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Q0(AIGCUgcFusionToolsPageSnapshot snapshot) {
        AIGCUgcFusionToolsData.ContentType contentType;
        InterfaceC419650GQu interfaceC419650GQu = getState().LIZ;
        AIGCUgcFusionToolsData.ContentType contentType2 = null;
        if (interfaceC419650GQu != null) {
            contentType = interfaceC419650GQu.getContentType();
        } else {
            contentType = null;
        }
        if (contentType != null) {
            InterfaceC419650GQu interfaceC419650GQu2 = getState().LIZ;
            if (interfaceC419650GQu2 != null) {
                contentType2 = interfaceC419650GQu2.getContentType();
            }
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            if (snapshot.LIZJ != contentType2) {
                return false;
            }
        }
        if (getState().LIZIZ.LIZIZ.length() == 0 && getState().LIZJ == null) {
            AigcMediaEnum aigcMediaEnum = getState().LIZLLL;
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            if (snapshot.LIZLLL == aigcMediaEnum) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T0(int i) {
        Activity activity = getActivity();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) u0().T3().getValue();
        if (aiPortraitModelListResponse == null) {
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
            if (aIGCUgcFusionToolsPagePresetData != null) {
                aiPortraitModelListResponse = aIGCUgcFusionToolsPagePresetData.LIZIZ;
            } else {
                aiPortraitModelListResponse = null;
            }
        }
        new C422010GZw(C0GNC.LIZ(activity, shortVideoContext, null, null, aiPortraitModelListResponse, "aigc_create_page", new AIGCUgcFusionToolsData(false, AIGCUgcFusionToolsData.Flow.TO_REF_ALBUM, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), "image_reference_click", 2812), new C418580GMr(false, i, null, null, 12)).LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1
            if (r0 == 0) goto Lad
            r6 = r14
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1 r6 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lad
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r4 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            r9 = 0
            if (r0 == 0) goto L8b
            if (r0 != r3) goto Lb4
            java.lang.Object r0 = r6.L$0
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource r0 = (com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L27:
            X.0GMd r4 = (X.C418440GMd) r4
            if (r4 == 0) goto L5b
            java.lang.String r1 = r4.LIZ
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L5b
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r2 = r0.getType()
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r1 = com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource.Type.Local
            if (r2 != r1) goto L5c
            com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource r1 = r0.getLocalResource()
            if (r1 == 0) goto L5c
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r1 = com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource.Type.Remote
            java.lang.String r8 = r4.LIZ
            java.lang.String r11 = r4.LIZJ
            com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r4 = new com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource
            r5 = 0
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r10 = r9
            r12 = r9
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource r9 = r0.copy(r1, r9, r4)
        L5b:
            return r9
        L5c:
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r1 = r0.getType()
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r2 = com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource.Type.Remote
            if (r1 != r2) goto L5b
            com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r1 = r0.getRemoteResource()
            if (r1 == 0) goto L5b
            com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r3 = r0.getRemoteResource()
            if (r3 == 0) goto L84
            java.lang.String r7 = r4.LIZ
            java.lang.String r10 = r4.LIZJ
            boolean r4 = r3.forceUseUrl
            java.lang.Integer r5 = r3.mediaType
            java.lang.Integer r6 = r3.materialType
            com.ss.android.ugc.aweme.share.command.UrlStruct r8 = r3.url
            java.lang.String r9 = r3.binaryData
            java.util.List<java.lang.String> r11 = r3.effectCoverUrlList
            com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r9 = r3.copy(r4, r5, r6, r7, r8, r9, r10, r11)
        L84:
            com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource r1 = r0.localResource
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource r9 = r0.copy(r2, r1, r9)
            return r9
        L8b:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Object r0 = r13.getState()
            X.0GQf r0 = (X.C419500GQf) r0
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource r0 = r0.LIZJ
            if (r0 != 0) goto L99
            return r9
        L99:
            kotlin.Lazy r1 = r13.o
            java.lang.Object r2 = r1.getValue()
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor r2 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor) r2
            r6.L$0 = r0
            r6.label = r3
            r1 = 0
            java.lang.Object r4 = r2.LJII(r0, r1, r6)
            if (r4 != r5) goto L27
            return r5
        Lad:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1 r6 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1
            r6.<init>(r13, r14)
            goto L12
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent.B0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, X.0GQd] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0GOI) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C0GOI c0goi = (C0GOI) event;
            AiPortraitModelStruct aiPortraitModelStruct = c0goi.LIZIZ;
            if (aiPortraitModelStruct != null) {
                objectRef.element = new C419480GQd(aiPortraitModelStruct);
                setState(new ALambdaS893S0100000_9(objectRef, (Ref.ObjectRef<Creation>) 359));
            }
            u0().js((InterfaceC419650GQu) objectRef.element, null);
            C0GQV c0gqvU0 = u0();
            InspirationRecommendRequest.Part part = InspirationRecommendRequest.Part.PORTRAIT;
            C419570GQm c419570GQm = InspirationRecommendRequest.Gender.Companion;
            AiPortraitModelStruct aiPortraitModelStruct2 = c0goi.LIZIZ;
            c419570GQm.getClass();
            c0gqvU0.dA(new InspirationRecommendRequest(part, C419570GQm.LIZIZ(aiPortraitModelStruct2)));
            return;
        }
        if (!(event instanceof C417570GIu)) {
            return;
        }
        C417570GIu c417570GIu = (C417570GIu) event;
        C417920GKd.LJI("FusionToolsPage", "LoraMultiPortraitChangeEvent refresh2");
        InterfaceC419650GQu interfaceC419650GQu = getState().LIZ;
        if (!(interfaceC419650GQu instanceof C419480GQd)) {
            return;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = c417570GIu.LIZIZ;
        if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
            Iterator<T> it = modelListImpl.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), ((C419480GQd) interfaceC419650GQu).a.getModeIdImpl())) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        C417920GKd.LJI("FusionToolsPage", "LoraMultiPortraitChangeEvent current model is not exists.");
        setState(AFLambdaS362S0000000_9.get$arr$(222));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027e  */
    /* JADX WARN: Type inference failed for: r0v94, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t0(kotlin.coroutines.Continuation<? super X.C0GL0> r64) {
        /*
            Method dump skipped, instructions count: 1561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent.t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void X0(int i, String str) {
        Activity activity = getActivity();
        C677850Qbc c677850Qbc = new C677850Qbc();
        if (str == null) {
            str = getActivity().getString(R.string.__res_0x7f1104dd);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        c677850Qbc.LIZ.LIZ = str;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(i, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(String str, boolean z) {
        Activity activity = getActivity();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) u0().T3().getValue();
        if (aiPortraitModelListResponse == null) {
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) u0().rA0().getValue();
            if (aIGCUgcFusionToolsPagePresetData != null) {
                aiPortraitModelListResponse = aIGCUgcFusionToolsPagePresetData.LIZIZ;
            } else {
                aiPortraitModelListResponse = null;
            }
        }
        new C422010GZw(C0GNC.LIZ(activity, shortVideoContext, null, null, aiPortraitModelListResponse, "aigc_create_page", new AIGCUgcFusionToolsData(false, AIGCUgcFusionToolsData.Flow.TO_ALBUM, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), str, 2812), new C418580GMr(z, 0, null, null, 14)).LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0GQj] */
    /* JADX WARN: Type inference failed for: r0v34, types: [com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$activityFinishListener$1] */
    public AIGCUgcFusionToolsUIComponent(ObjectContainer diContainer, C0GVO parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.adv;
        this.d = C680170QfM.LIZ(diContainer, Activity.class);
        this.e = C680170QfM.LIZ(diContainer, C0GQU.class);
        this.f = C680170QfM.LIZ(diContainer, C0GQV.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC419600GQp.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC419580GQn.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZ(diContainer, C0GV8.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 113));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(477));
        this.f12236m = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(478));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 111));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 112));
        this.s = new AtomicInteger(0);
        this.f12237t = new AtomicReference<>();
        this.u = new C0GR4() { // from class: X.0GQj
            @Override // X.C0GR4
            public final boolean onActivityResult(int i, int i2, Intent intent) {
                if (i != 204) {
                    if (i != 206) {
                        return false;
                    }
                    if (intent != null) {
                        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = this.a;
                        ((InterfaceC419600GQp) aIGCUgcFusionToolsUIComponent.g.getValue(aIGCUgcFusionToolsUIComponent, AIGCUgcFusionToolsUIComponent.w[3])).nZ();
                    }
                    return this.a.F0(i2, intent);
                }
                return this.a.F0(i2, intent);
            }
        };
        this.v = new C0GR8() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$activityFinishListener$1
            @Override // X.C0GR8
            public final void onFinish() {
                C417920GKd.LJI("FusionToolsPage", "fusion tools page finish");
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                int length = activityStack.length;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (activityStack[i] instanceof VideoRecordNewActivity) {
                        z = true;
                        break;
                    }
                    i++;
                }
                boolean z2 = !z;
                AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = this.LIZ;
                if (aIGCUgcFusionToolsUIComponent.p && z2) {
                    final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(aIGCUgcFusionToolsUIComponent, 339));
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null) {
                        final AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent2 = this.LIZ;
                        orNull.asyncService("Back2Inspire", new IExternalService.ServiceLoadCallback() { // from class: X.0Gb2
                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onDismiss() {
                                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onFailed() {
                                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onOK() {
                                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onLoad(AsyncAVService service, long j) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                                Activity activity = aIGCUgcFusionToolsUIComponent2.getActivity();
                                CameraComposer camera = creation.getCamera();
                                if (camera == null) {
                                    camera = new CameraComposer(null, null, null, null, null, null, null, null);
                                }
                                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), null, null, null, 896, null);
                            }
                        });
                    }
                }
            }
        };
    }

    public final boolean F0(int i, Intent intent) {
        AICreationCheckResult aICreationCheckResult;
        AiPortraitModelStruct aiPortraitModelStruct;
        AICreationCheckResult aICreationCheckResult2;
        switch (i) {
            case 203:
                if (intent != null && (aICreationCheckResult = (AICreationCheckResult) intent.getParcelableExtra("aigc_ugc_fusion_tools_album_check_res")) != null) {
                    AigcRefImageResource.Type type = AigcRefImageResource.Type.Local;
                    String path = aICreationCheckResult.getPath();
                    int iIntValue = aICreationCheckResult.getFaceCount().intValue();
                    AigcRefImageResource aigcRefImageResource = new AigcRefImageResource(type, new AigcLocalRefImageResource(path, null, aICreationCheckResult.getPetCount(), Integer.valueOf(iIntValue), aICreationCheckResult.getAge(), aICreationCheckResult.getGender(), aICreationCheckResult.getContentUri(), aICreationCheckResult.getContentId()), null);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1(this, aigcRefImageResource, null), 2, null);
                    setState(new ALambdaS893S0100000_9(aigcRefImageResource, 342));
                    AIGCMobUtils.LJJIJ(z0().LIZIZ, z0().LIZJ);
                    return true;
                }
                return true;
            case 204:
            case 206:
                if (intent != null && (aiPortraitModelStruct = (AiPortraitModelStruct) intent.getParcelableExtra("ai_creation_lora_portrait_used_from_album_banner")) != null) {
                    C419480GQd c419480GQd = new C419480GQd(aiPortraitModelStruct);
                    setState(new ALambdaS893S0100000_9(c419480GQd, 341));
                    W0("album_exit");
                    C0GQV c0gqvU0 = u0();
                    InspirationRecommendRequest.Part part = InspirationRecommendRequest.Part.PORTRAIT;
                    InspirationRecommendRequest.Gender.Companion.getClass();
                    c0gqvU0.dA(new InspirationRecommendRequest(part, C419570GQm.LIZIZ(aiPortraitModelStruct)));
                    u0().js(c419480GQd, null);
                    return true;
                }
                return true;
            case 205:
                if (intent != null && (aICreationCheckResult2 = (AICreationCheckResult) intent.getParcelableExtra("aigc_ugc_fusion_tools_album_check_res")) != null) {
                    E0(aICreationCheckResult2);
                    W0("album_exit");
                    return true;
                }
                return true;
            default:
                return false;
        }
    }

    public final void s0(InterfaceC419650GQu interfaceC419650GQu, String str) {
        List listListOf;
        Triple triple;
        AIGCUgcFusionToolsPageSnapshot.Type type = AIGCUgcFusionToolsPageSnapshot.Type.HELPER;
        AIGCUgcFusionToolsData.ContentType contentType = interfaceC419650GQu.getContentType();
        AigcMediaEnum aigcMediaEnum = getState().LIZLLL;
        LoraUgcPrompt loraUgcPrompt = null;
        AigcRefImageResource aigcRefImageResource = getState().LIZJ;
        if (aigcRefImageResource != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(aigcRefImageResource);
        } else {
            listListOf = null;
        }
        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot = new AIGCUgcFusionToolsPageSnapshot(type, interfaceC419650GQu, contentType, aigcMediaEnum, loraUgcPrompt, listListOf, 80);
        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot2 = this.r;
        if (aIGCUgcFusionToolsPageSnapshot2 != null) {
            Boolean boolValueOf = Boolean.valueOf(!Intrinsics.areEqual(aIGCUgcFusionToolsPageSnapshot2.LIZIZ, getState().LIZ));
            Boolean boolValueOf2 = Boolean.valueOf(!C0GQT.LIZ(aIGCUgcFusionToolsPageSnapshot2, getState().LIZIZ.LIZIZ.toString()));
            List<AigcRefImageResource> listEmptyList = aIGCUgcFusionToolsPageSnapshot2.LJFF;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            triple = new Triple(boolValueOf, boolValueOf2, Boolean.valueOf(!C0GQT.LIZIZ(listEmptyList, getState().LIZJ)));
        } else {
            Boolean bool = Boolean.FALSE;
            triple = new Triple(bool, bool, bool);
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2(interfaceC419650GQu, this, aIGCUgcFusionToolsPageSnapshot, str, ((Boolean) triple.getFirst()).booleanValue(), ((Boolean) triple.getSecond()).booleanValue(), ((Boolean) triple.getThird()).booleanValue(), null), 2, null);
    }
}
