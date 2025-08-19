package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C0TMS;
import X.C2268221DjV;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C733290Siq;
import X.C734710Sl8;
import X.C739020Ss5;
import X.C739220SsP;
import X.C739310SsY;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC733950Sju;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC739530Ssu;
import android.content.Context;
import android.graphics.PointF;
import androidx.lifecycle.LiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingDataSource;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class FlashMobStickerComponent extends LogicComponent<InterfaceC739320SsZ> implements InterfaceC739320SsZ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C739220SsP b;
    public final String c;
    public final FlashMobStickerComponent d;
    public final Lazy e;
    public final Lazy f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final int j;

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanApply() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanFetch() {
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC739320SsZ
    public final int getType() {
        return this.j;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC739320SsZ
    public final boolean Ar0() {
        return u0().LJJII(this.j);
    }

    @Override // X.InterfaceC739320SsZ
    public final C734710Sl8 LJJIIZI() {
        return u0().LJJIIZI();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.g.getValue(this, k[0]);
    }

    public final InterfaceC739180SsL t0() {
        return (InterfaceC739180SsL) this.e.getValue();
    }

    public final InterfaceC733950Sju u0() {
        return this.b.LIZ.invoke();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashMobStickerComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingAllData(MaterialBindingResponse materialBindingResponse) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingAllData(this, materialBindingResponse);
    }

    @Override // X.InterfaceC739320SsZ
    public final void hy0(C739020Ss5 c739020Ss5) {
        u0().LJIIZILJ(c739020Ss5);
        ((IEditDataDelegate) this.h.getValue()).getShortVideoContext().getEditReportModel().setFlashMobStruct(null);
        InterfaceC739180SsL interfaceC739180SsLT0 = t0();
        if (interfaceC739180SsLT0 != null) {
            interfaceC739180SsLT0.xQ0(null);
        }
    }

    public FlashMobStickerComponent(ObjectContainer diContainer) {
        C739220SsP c739220SsP = new C739220SsP(new ALambdaS848S0100000_17(diContainer, 1171));
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = c739220SsP;
        this.c = "FlashMobStickerComponent";
        this.d = this;
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC739180SsL.class);
        this.f = GamoraAlsExtKt.LIZIZ(this, InterfaceC739530Ssu.class);
        this.g = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1173));
        C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1172));
        this.j = 24;
    }

    @Override // X.InterfaceC739320SsZ
    public final C739020Ss5 ch1(C739020Ss5 sticker, FlashMobInfoStruct flashMobInfoStruct) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(flashMobInfoStruct, "flashMobInfoStruct");
        sticker.M.setBizModel(flashMobInfoStruct);
        sticker.LJJJJJL().LJJIIJ();
        return sticker;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<BaseSticker> listLJJIIJZLJL = u0().LJJIIJZLJL(this.j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C739020Ss5) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C739310SsY.LIZ((C739020Ss5) it.next(), sizeConfig, coordinateConfig, jy()));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<BaseSticker> listLJJIIJZLJL = u0().LJJIIJZLJL(this.j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C739020Ss5) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C739310SsY.LIZ((C739020Ss5) it.next(), sizeConfig, coordinateConfig, jy()));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC739320SsZ
    public final C739020Ss5 Hg0(Context context, FlashMobInfoStruct flashMobInfoStruct, Function1 config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flashMobInfoStruct, "flashMobInfoStruct");
        Intrinsics.checkNotNullParameter(config, "config");
        if (flashMobInfoStruct.type == 2) {
            C743850Szs.LIZJ.LJIIJ("add yd memory sticker");
        } else {
            ((IEditDataDelegate) this.h.getValue()).LJLLILLLL().LJ();
        }
        FlashMobStickerModel flashMobStickerModel = new FlashMobStickerModel(new C733290Siq(0.0f, 0.35f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -3, 2047), flashMobInfoStruct);
        C733290Siq c733290Siq = (C733290Siq) config.invoke(C733290Siq.LIZ(flashMobStickerModel.getUiConfig(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, false, false, -16777217, 2046));
        C739020Ss5 c739020Ss5 = new C739020Ss5(context, this.j, new FlashMobStickerModel(c733290Siq, flashMobStickerModel.getBizModel()), (FlashMobStickerCallback) this.i.getValue(), u0().LJJIIZI());
        if (!c733290Siq.LJJ) {
            c739020Ss5.N.setVisible(false);
        }
        u0().LJIJ(c739020Ss5);
        c739020Ss5.g = u0().LJJIIZI();
        return c739020Ss5;
    }

    public final C739020Ss5 s0(Context context, InteractStickerStruct struct, String str, Function1<? super C733290Siq, C733290Siq> config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(config, "config");
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(struct);
        if (normalTrackTimeStampLJ == null) {
            normalTrackTimeStampLJ = new NormalTrackTimeStamp();
        }
        FlashMobInfoStruct flashMobInfoStruct = struct.flashMobInfo;
        Intrinsics.checkNotNull(flashMobInfoStruct);
        C739020Ss5 c739020Ss5Hg0 = Hg0(context, flashMobInfoStruct, new ALambdaS95S0400000_17(normalTrackTimeStampLJ, this, context, flashMobInfoStruct, 19));
        InterfaceC739180SsL interfaceC739180SsLT0 = t0();
        if (interfaceC739180SsLT0 != null) {
            interfaceC739180SsLT0.xQ0(c739020Ss5Hg0);
        }
        jy().LIZLLL().getShortVideoContext().getEditReportModel().setFlashMobStruct(struct);
        return c739020Ss5Hg0;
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
        C739020Ss5 value;
        LiveData<C739020Ss5> liveDataKp0;
        FlashMobInfoStruct flashMobInfoStruct;
        String str3;
        LiveData<C739020Ss5> liveDataKp02;
        C739020Ss5 value2;
        String str4;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && (str3 = flashMobInfoStruct.text) != null && str3.length() != 0) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            ToolsLogUtil.d(c418520GMl, "[FlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, 新增/更新贴纸");
            InterfaceC739180SsL interfaceC739180SsLT0 = t0();
            if (interfaceC739180SsLT0 != null && (liveDataKp02 = interfaceC739180SsLT0.Kp0()) != null && (value2 = liveDataKp02.getValue()) != null) {
                InterfaceC739530Ssu interfaceC739530Ssu = (InterfaceC739530Ssu) this.f.getValue();
                if (interfaceC739530Ssu != null) {
                    interfaceC739530Ssu.VS0(interactStickerStruct);
                }
                FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct2 != null && (str4 = flashMobInfoStruct2.text) != null && str4.length() != 0) {
                    InterfaceC739530Ssu interfaceC739530Ssu2 = (InterfaceC739530Ssu) this.f.getValue();
                    if (interfaceC739530Ssu2 != null) {
                        interfaceC739530Ssu2.pL0(value2, str4, Integer.valueOf(value2.M.getBizModel().type), new ALambdaS848S0100000_17(value2, 1174));
                    }
                    ToolsLogUtil.d(c418520GMl, "[FlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, reason: 更新已有挑战");
                    return;
                }
                ToolsLogUtil.d(c418520GMl, "[FlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, newTitle is null");
                return;
            }
            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            s0(applicationContext, interactStickerStruct, null, AFLambdaS373S0000000_17.get$arr$(325));
            ToolsLogUtil.d(c418520GMl, "[FlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, 新增挑战");
            return;
        }
        InterfaceC733950Sju interfaceC733950SjuU0 = u0();
        InterfaceC739180SsL interfaceC739180SsLT02 = t0();
        if (interfaceC739180SsLT02 != null && (liveDataKp0 = interfaceC739180SsLT02.Kp0()) != null) {
            value = liveDataKp0.getValue();
        } else {
            value = null;
        }
        interfaceC733950SjuU0.LJJIL(value, 2);
        ((IEditDataDelegate) this.h.getValue()).getShortVideoContext().getEditReportModel().setFlashMobStruct(null);
        InterfaceC739180SsL interfaceC739180SsLT03 = t0();
        if (interfaceC739180SsLT03 != null) {
            interfaceC739180SsLT03.xQ0(null);
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[FlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, text is null, 删除贴纸");
    }
}
