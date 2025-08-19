package com.ss.android.ugc.aweme.shortvideo.dylite.theme;

import X.AbstractC2274651Dts;
import X.C0GDR;
import X.C0R14;
import X.C0R2J;
import X.C0R2L;
import X.C0R2M;
import X.C0R2S;
import X.C0ROC;
import X.C1496380ovx;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2316561FfH;
import X.C2316661FfR;
import X.C2316971Ffw;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680640Qg7;
import X.C681330QhE;
import X.C682030QiM;
import X.C685850QoW;
import X.C690470Qvy;
import X.C692300Qyv;
import X.C699860RQn;
import X.C700060RRh;
import X.C701110RVi;
import X.C708970Rki;
import X.C739390Ssg;
import X.C841800WtT;
import X.HandlerC285110Azi;
import X.InterfaceC2276231DwQ;
import X.InterfaceC383470Ety;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC681350QhG;
import X.InterfaceC684500QmL;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC691960QyN;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS350S0200000_16;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.property.LitePreferences;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeTabLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CategoryEffect;
import com.ss.ugc.effectplatform.model.net.PanelInfoWithOneEffectData;
import com.ss.ugc.effectplatform.model.net.PanelInfoWithOneEffectResponse;
import com.ss.ugc.effectplatform.model.net.UrlStruct;
import com.ss.ugc.effectplatform.model.net.VideoInfo;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS19S2200000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ThemeTabLogicComponent extends LogicComponent<C0R2M> implements C0R2M, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final LitePreferences d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C685850QoW j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C681330QhE f12401m;
    public final C680150QfK n;
    public final C680640Qg7 o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final Lazy r;
    public final HandlerC285110Azi s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12402t;
    public List<? extends EffectCategoryModel> u;
    public String v;
    public Effect w;
    public final C0R2L x;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.C0R2M
    public final MutableLiveData<C0R2S> UF() {
        return (MutableLiveData) this.r.getValue();
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.h.getValue(this, y[3]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.p.getValue(this, y[10]);
    }

    public final InterfaceC689590QuY s0() {
        return (InterfaceC689590QuY) this.e.getValue(this, y[0]);
    }

    public final InterfaceC690730QwO t0() {
        return (InterfaceC690730QwO) this.n.getValue(this, y[8]);
    }

    public final InterfaceC688630Qt0 u0() {
        return (InterfaceC688630Qt0) this.o.getValue(this, y[9]);
    }

    @Override // X.C0R2M
    public final boolean getThemeMode() {
        return Intrinsics.areEqual(((LiveData) this.f12402t.getValue()).getValue(), Boolean.TRUE);
    }

    public final void D0() {
        C0ROC c0rocA;
        MutableLiveData mutableLiveDataGT;
        DyLiteParams dyLiteParams;
        InterfaceC688630Qt0 interfaceC688630Qt0U0 = u0();
        if (interfaceC688630Qt0U0 != null && (c0rocA = interfaceC688630Qt0U0.A()) != null && (mutableLiveDataGT = c0rocA.gT()) != null && mutableLiveDataGT.getValue() != 0 && (dyLiteParams = getShortVideoContext().x6) != null) {
            dyLiteParams.setThemeName("");
        }
    }

    @Override // X.C0R2M
    public final void LJLIL() {
        EffectPlatform effectPlatform;
        this.x.LLJJL(CommonUiState.LOADING);
        EffectManager effectManager = ((C0GDR) this.q.getValue(this, y[11])).getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            final Integer numValueOf = Integer.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn() ? 1 : 0);
            IEffectPlatformBaseListener<PanelInfoWithOneEffectData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<PanelInfoWithOneEffectData>() { // from class: X.0R2e
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(PanelInfoWithOneEffectData panelInfoWithOneEffectData) {
                    String str;
                    String str2;
                    String extra;
                    UrlStruct urlStruct;
                    List<String> list;
                    UrlStruct urlStruct2;
                    List<String> list2;
                    PanelInfoWithOneEffectData response = panelInfoWithOneEffectData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (this.LIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        List<? extends EffectCategoryModel> list3 = response.category_list;
                        if (list3 != null && !list3.isEmpty()) {
                            ThemeTabLogicComponent themeTabLogicComponent = this.LIZ;
                            themeTabLogicComponent.u = response.category_list;
                            themeTabLogicComponent.x.LLJJL(CommonUiState.NONE);
                            if (C0R2J.LIZ()) {
                                ThemeTabLogicComponent themeTabLogicComponent2 = this.LIZ;
                                themeTabLogicComponent2.getClass();
                                ArrayList arrayList = new ArrayList();
                                List<? extends EffectCategoryModel> list4 = response.category_list;
                                if (list4 != null) {
                                    Iterator<T> it = list4.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(new C693520R2d((EffectCategoryModel) it.next()));
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    themeTabLogicComponent2.x.LLJJJIL(arrayList);
                                    return;
                                }
                                return;
                            }
                            ThemeTabLogicComponent themeTabLogicComponent3 = this.LIZ;
                            themeTabLogicComponent3.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            List<? extends EffectCategoryModel> list5 = response.category_list;
                            if (list5 != null) {
                                for (EffectCategoryModel effectCategoryModel : list5) {
                                    List<CategoryEffect> list6 = response.category_effect_list;
                                    if (list6 != null) {
                                        for (CategoryEffect categoryEffect : list6) {
                                            if (Intrinsics.areEqual(effectCategoryModel.getKey(), categoryEffect.category_key)) {
                                                String key = effectCategoryModel.getKey();
                                                Effect effect = categoryEffect.effects;
                                                String strLIZLLL = C699860RQn.LIZLLL(effectCategoryModel.getExtra(), "theme_title");
                                                VideoInfo videoInfo = categoryEffect.video_info;
                                                if (videoInfo != null && (urlStruct2 = videoInfo.Cover) != null && (list2 = urlStruct2.UrlList) != null) {
                                                    str = list2.get(0);
                                                } else {
                                                    str = null;
                                                }
                                                VideoInfo videoInfo2 = categoryEffect.video_info;
                                                if (videoInfo2 != null && (urlStruct = videoInfo2.PlayAddr) != null && (list = urlStruct.UrlList) != null) {
                                                    str2 = list.get(0);
                                                } else {
                                                    str2 = null;
                                                }
                                                String name = effectCategoryModel.getName();
                                                Effect effect2 = categoryEffect.effects;
                                                if (effect2 != null) {
                                                    extra = effect2.getExtra();
                                                } else {
                                                    extra = null;
                                                }
                                                arrayList2.add(new C0R2S(key, effect, strLIZLLL, str, str2, name, C699860RQn.LIZLLL(extra, "video_id"), 96));
                                            }
                                        }
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                themeTabLogicComponent3.x.LLJJJIL(arrayList2);
                                themeTabLogicComponent3.UF().setValue(arrayList2.get(0));
                                return;
                            }
                            return;
                        }
                        this.LIZ.x.LLJJL(CommonUiState.ERROR);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(PanelInfoWithOneEffectData panelInfoWithOneEffectData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    ThemeTabLogicComponent themeTabLogicComponent = this.LIZ;
                    if (themeTabLogicComponent.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        themeTabLogicComponent.x.LLJJL(CommonUiState.ERROR);
                        C1G59.LJI(C530450KkS.LIZIZ, exception.toString());
                    }
                }
            };
            final boolean zLIZ = C0R2J.LIZ();
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<PanelInfoWithOneEffectData, PanelInfoWithOneEffectResponse>(effectConfig, strLIZ, numValueOf, zLIZ) { // from class: X.1FgQ
                    public final EffectConfig LJIILLIIL;
                    public final String LJIIZILJ;
                    public final String LJIJ;
                    public final Integer LJIJI;
                    public final Map<String, String> LJIJJ;
                    public final boolean LJIJJLI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        String str;
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ.put("panel", this.LJIIZILJ);
                        String str2 = this.LJIJ;
                        if (str2 != null) {
                            mapLIZ.put("spec_category", str2);
                        }
                        Integer num = this.LJIJI;
                        if (num != null) {
                            mapLIZ.put("need_personal_recommend", String.valueOf(num.intValue()));
                        }
                        String str3 = this.LJIILLIIL.LJJIIJZLJL;
                        if (str3 != null) {
                            mapLIZ.put("test_status", str3);
                        }
                        Map<String, String> map = this.LJIJJ;
                        if (map != null) {
                            mapLIZ.putAll(map);
                        }
                        HTTPMethod hTTPMethod = HTTPMethod.GET;
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) this.LJIILLIIL.LJJIIZI);
                        sb.append((Object) this.LJIILLIIL.LIZ);
                        if (this.LJIJJLI) {
                            str = "/panel/info/theme";
                        } else {
                            str = "/panel/info/one";
                        }
                        sb.append(str);
                        return new NetRequest(C423000GbX.LIZ(mapLIZ, sb.toString()), null, hTTPMethod, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PanelInfoWithOneEffectResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("FetchPanelInfoWithOneEffectTask", strStringPlus, null);
                        super.LJIILL(str, str2, exceptionResult);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = "default";
                        this.LJIJ = "theme";
                        this.LJIJI = numValueOf;
                        this.LJIJJ = null;
                        this.LJIJJLI = zLIZ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                        PanelInfoWithOneEffectResponse result = (PanelInfoWithOneEffectResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(result, "result");
                        PanelInfoWithOneEffectData data = result.getData();
                        if (data != null) {
                            ArrayList arrayList = new ArrayList();
                            Effect effect = data.front_effect;
                            if (effect != null) {
                                arrayList.add(effect);
                            }
                            Effect effect2 = data.rear_effect;
                            if (effect2 != null) {
                                arrayList.add(effect2);
                            }
                            List<CategoryEffect> list = data.category_effect_list;
                            if (list != null) {
                                for (CategoryEffect categoryEffect : list) {
                                    List<? extends Effect> list2 = categoryEffect.bind_effects;
                                    if (list2 != null) {
                                        arrayList.addAll(list2);
                                    }
                                    List<? extends Effect> list3 = categoryEffect.collection;
                                    if (list3 != null) {
                                        arrayList.addAll(list3);
                                    }
                                    Effect effect3 = categoryEffect.effects;
                                    if (effect3 != null) {
                                        arrayList.add(effect3);
                                    }
                                }
                            }
                            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                            String str = this.LJIILLIIL.LJIIIZ;
                            String str2 = this.LJIIZILJ;
                            c2314821FcT.getClass();
                            C2314821FcT.LIZLLL(str, str2, arrayList);
                            if (this.LJIILLIIL.LJIJJ == 2) {
                                C2314821FcT.LJIIIIZZ(data.url_prefix, arrayList);
                            }
                            super.LJIIZILJ(j, j2, j3, result);
                        }
                    }
                });
            }
        }
    }

    public final void x0() {
        InterfaceC688810QtI interfaceC688810QtIIH0;
        C690470Qvy c690470QvyU1;
        C692300Qyv<AVMusic> c692300Qyv;
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) findReadyComponent(this, InterfaceC685810QoS.class);
        Effect currentEffect = null;
        if (interfaceC688630Qt0 != null && (interfaceC700130RRoB = interfaceC688630Qt0.B()) != null) {
            currentEffect = interfaceC700130RRoB.getCurrentEffect();
        }
        if ((C699860RQn.LJIJJ(currentEffect) || C699860RQn.LJIL(currentEffect) || (currentEffect != null && interfaceC685810QoS != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null && (c690470QvyU1 = interfaceC688810QtIIH0.u1()) != null && (c692300Qyv = c690470QvyU1.LJI) != null && c692300Qyv.getValue() != null)) && interfaceC688630Qt0 != null) {
            Intrinsics.checkNotNull(currentEffect);
            interfaceC688630Qt0.Ch(currentEffect);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThemeTabLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "maskApiComponent", "getMaskApiComponent()Lcom/ss/android/ugc/gamora/recorder/mask/MaskApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ThemeTabLogicComponent.class, "effectPlatform", "getEffectPlatform()Lcom/ss/android/ugc/tools/effectplatform/api/IEffectPlatformPrimitive;", 0);
        Reflection.property1(propertyReference1Impl12);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, this.x, "ThemeBottomChildScene");
        if (this.c.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 464));
        }
        if (this.c.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 465));
        }
        this.s.post(new Runnable() { // from class: X.0R2E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJLIL();
            }
        });
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            interfaceC689590QuYS0.R0().LJ(new AObjectS350S0200000_16(this, interfaceC689590QuYS0, 19));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.g.getValue(this, y[2]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().LIZIZ(new AObjectS350S0200000_16(this, interfaceC687510QrC, 20));
        }
        C682030QiM.LIZIZ(this.a).LLJJJ(this, new InterfaceC2276231DwQ() { // from class: X.0R2B
            @Override // X.InterfaceC2276231DwQ
            public final boolean onBackPressed() {
                ThemeTabLogicComponent themeTabLogicComponent = this.a;
                return Intrinsics.areEqual(((InterfaceC692890Qzs) themeTabLogicComponent.i.getValue(themeTabLogicComponent, ThemeTabLogicComponent.y[4])).isRecording().getValue(), Boolean.TRUE);
            }
        });
    }

    @Override // X.C0R2M
    public final void wx0() {
        final Effect effect;
        final InterfaceC679930Qey interfaceC679930QeyLIZ;
        final C0R2S value = UF().getValue();
        if (value == null || (effect = value.LIZIZ) == null) {
            return;
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_concept_shoot", new ALambdaS489S0200000_16(shortVideoContext, value, 184));
        final boolean[] zArr = {false};
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(zArr, 463);
        if (C2274291DtI.LJ(this).isFinishing()) {
            interfaceC679930QeyLIZ = null;
        } else {
            Activity activityLJ = C2274291DtI.LJ(this);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f11542a);
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(aLambdaS847S0100000_16, 3902);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1521, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U0 = u0();
        if (interfaceC688630Qt0U0 != null) {
            C700060RRh.LIZIZ(interfaceC688630Qt0U0, effect.getEffect_id(), null, true, new IFetchEffectListListener() { // from class: X.0R2A
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112a80, C2274291DtI.LJ(this));
                    ThemeTabLogicComponent themeTabLogicComponent = this;
                    InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                    themeTabLogicComponent.getClass();
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v11 */
                /* JADX WARN: Type inference failed for: r2v7 */
                /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<? extends EffectCategoryModel> list2;
                    int i;
                    int i2;
                    ?? r2;
                    String str;
                    InterfaceC688810QtI interfaceC688810QtIIH0;
                    C0ROC c0rocA;
                    InterfaceC688630Qt0 interfaceC688630Qt0U02;
                    List<? extends EffectCategoryModel> list3;
                    String str2;
                    List<Effect> list4 = list;
                    if (!zArr[0]) {
                        ThemeTabLogicComponent themeTabLogicComponent = this;
                        InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                        themeTabLogicComponent.getClass();
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) this.c.LJIILIIL(null, InterfaceC688630Qt0.class);
                        if (interfaceC688630Qt0 != null) {
                            interfaceC688630Qt0.XH0();
                        }
                        ThemeTabLogicComponent themeTabLogicComponent2 = this;
                        LiveData liveData = (LiveData) themeTabLogicComponent2.f12402t.getValue();
                        Boolean bool = Boolean.TRUE;
                        liveData.setValue(bool);
                        DyLiteParams dyLiteParams = themeTabLogicComponent2.getShortVideoContext().x6;
                        if (dyLiteParams != null) {
                            dyLiteParams.setThemeRecord(bool);
                        }
                        this.getShortVideoContext().x2 = 15;
                        InterfaceC689590QuY interfaceC689590QuYS0 = this.s0();
                        if (interfaceC689590QuYS0 != null) {
                            interfaceC689590QuYS0.E6(0, C739390Ssg.LIZJ(R.string.__res_0x7f117443));
                            interfaceC689590QuYS0.Z4(C739390Ssg.LIZJ(R.string.__res_0x7f11742f));
                        }
                        ThemeTabLogicComponent themeTabLogicComponent3 = this;
                        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) themeTabLogicComponent3.g.getValue(themeTabLogicComponent3, ThemeTabLogicComponent.y[2]);
                        if (interfaceC687510QrC != null) {
                            interfaceC687510QrC.pG(0, CameraShootMode.SHOOT_MODE_QUICK, true);
                        }
                        ThemeTabLogicComponent themeTabLogicComponent4 = this;
                        if (themeTabLogicComponent4.getThemeMode()) {
                            list2 = themeTabLogicComponent4.u;
                        } else {
                            list2 = null;
                        }
                        if (list2 != null && !list2.isEmpty()) {
                            ThemeTabLogicComponent themeTabLogicComponent5 = this;
                            if (themeTabLogicComponent5.getThemeMode()) {
                                list3 = themeTabLogicComponent5.u;
                            } else {
                                list3 = null;
                            }
                            Intrinsics.checkNotNull(list3);
                            i = 1;
                            int i3 = 0;
                            for (EffectCategoryModel effectCategoryModel : list3) {
                                i3++;
                                C0R2S value2 = this.UF().getValue();
                                if (value2 != null) {
                                    str2 = value2.LIZ;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(str2, effectCategoryModel.getKey())) {
                                    i = i3;
                                }
                            }
                        } else {
                            i = 1;
                        }
                        this.z0(true);
                        if (list4 != null && (interfaceC688630Qt0U02 = this.u0()) != null) {
                            i2 = i;
                            r2 = 1;
                            C700060RRh.LJFF(interfaceC688630Qt0U02, list4, true, true, null, i, null, null, false, null, null, 16344);
                        } else {
                            i2 = i;
                            r2 = 1;
                        }
                        InterfaceC688630Qt0 interfaceC688630Qt0U03 = this.u0();
                        if (interfaceC688630Qt0U03 != null && (c0rocA = interfaceC688630Qt0U03.A()) != 0) {
                            c0rocA.Q0(i2, r2);
                        }
                        this.t0().Uf(effect.getHint());
                        ThemeTabLogicComponent themeTabLogicComponent6 = this;
                        Effect effect2 = effect;
                        themeTabLogicComponent6.w = effect2;
                        List<String> music = effect2.getMusic();
                        if (music != null && !music.isEmpty()) {
                            List<String> music2 = effect.getMusic();
                            if (music2 != null) {
                                str = music2.get(0);
                            } else {
                                str = null;
                            }
                        } else {
                            str = "";
                        }
                        ShortVideoContext shortVideoContext2 = this.getShortVideoContext();
                        C0R2S c0r2s = value;
                        String propId = effect.getEffect_id();
                        Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
                        Intrinsics.checkNotNullParameter(propId, "propId");
                        if (c0r2s != null) {
                            CreativeMonitorExperiment.LJII("enter_concept_shoot_page", new ALambdaS19S2200000_16(shortVideoContext2, c0r2s, propId, str, 0));
                        }
                        ThemeTabLogicComponent themeTabLogicComponent7 = this;
                        C680150QfK c680150QfK = themeTabLogicComponent7.k;
                        KProperty<?>[] kPropertyArr = ThemeTabLogicComponent.y;
                        ((InterfaceC684500QmL) c680150QfK.getValue(themeTabLogicComponent7, kPropertyArr[6])).VT0(r2, false, r2);
                        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.l.getValue();
                        if (interfaceC685810QoS != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
                            interfaceC688810QtIIH0.LIZ(Boolean.TRUE, null, null);
                        }
                        ThemeTabLogicComponent themeTabLogicComponent8 = this;
                        InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) themeTabLogicComponent8.f12401m.getValue(themeTabLogicComponent8, kPropertyArr[7]);
                        if (interfaceC681350QhG != 0) {
                            interfaceC681350QhG.Q51(r2);
                        }
                        this.getCameraApiComponent().CL(false);
                        this.getCameraApiComponent().CO0(C1496380ovx.LIZ("bpea-camera_tools_dylite_theme_tab_duet_enter_open"), true);
                        InterfaceC689590QuY interfaceC689590QuYS02 = this.s0();
                        if (interfaceC689590QuYS02 != null) {
                            interfaceC689590QuYS02.n7(false);
                        }
                        ThemeTabLogicComponent themeTabLogicComponent9 = this;
                        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) themeTabLogicComponent9.f.getValue(themeTabLogicComponent9, kPropertyArr[r2]);
                        if (interfaceC685800QoR != null) {
                            interfaceC685800QoR.eo(false);
                        }
                        ThemeTabLogicComponent themeTabLogicComponent10 = this;
                        ((InterfaceC692890Qzs) themeTabLogicComponent10.i.getValue(themeTabLogicComponent10, kPropertyArr[4])).tw0(C685650QoC.class);
                        this.getCameraApiComponent().NM0(0);
                        ThemeTabLogicComponent themeTabLogicComponent11 = this;
                        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) themeTabLogicComponent11.j.getValue(themeTabLogicComponent11, kPropertyArr[5]);
                        if (interfaceC690940Qwj != null) {
                            interfaceC690940Qwj.VZ("record");
                        }
                        ThemeTabLogicComponent themeTabLogicComponent12 = this;
                        ((InterfaceC684500QmL) themeTabLogicComponent12.k.getValue(themeTabLogicComponent12, kPropertyArr[6])).Yj0(r2);
                        this.t0().Lg();
                        this.t0().R7(1001, false);
                        this.t0().s9(r2);
                        ThemeTabLogicComponent themeTabLogicComponent13 = this;
                        ((InterfaceC692890Qzs) themeTabLogicComponent13.i.getValue(themeTabLogicComponent13, kPropertyArr[4])).uv0(new C692560QzL(this.getShortVideoContext().b.b));
                    }
                }
            });
        }
    }

    public final boolean exit() {
        boolean z;
        C0ROC c0rocA;
        int iLIZJ;
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC700130RRo interfaceC700130RRoB2;
        int iLIZJ2;
        InterfaceC700130RRo interfaceC700130RRoB3;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC691960QyN interfaceC691960QyNZ;
        C0ROC c0rocA2;
        if (!getShortVideoContext().LJJIZ()) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U0 = u0();
        if (interfaceC688630Qt0U0 != null && interfaceC688630Qt0U0.Zm0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC688630Qt0 interfaceC688630Qt0U02 = u0();
            if (interfaceC688630Qt0U02 != null && (c0rocA2 = interfaceC688630Qt0U02.A()) != null) {
                c0rocA2.hide();
            }
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U03 = u0();
        if (interfaceC688630Qt0U03 != null) {
            StickerCoreApiExtensionsKt.LIZIZ(interfaceC688630Qt0U03);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U04 = u0();
        if (interfaceC688630Qt0U04 != null && (interfaceC691960QyNZ = interfaceC688630Qt0U04.z()) != null) {
            interfaceC691960QyNZ.LJFF(C708970Rki.LIZ(null, null, null, 7));
        }
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.l.getValue();
        if (interfaceC685810QoS != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
            interfaceC688810QtIIH0.LIZ(Boolean.FALSE, null, null);
        }
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            interfaceC689590QuYS0.E6(0, C739390Ssg.LIZJ(R.string.__res_0x7f117451));
        }
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = y;
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.pG(0, CameraShootMode.SHOOT_MODE_LITE_THEME, true);
        }
        LiveData liveData = (LiveData) this.f12402t.getValue();
        Boolean bool = Boolean.FALSE;
        liveData.setValue(bool);
        DyLiteParams dyLiteParams = getShortVideoContext().x6;
        if (dyLiteParams != null) {
            dyLiteParams.setThemeRecord(bool);
        }
        z0(false);
        ((InterfaceC684500QmL) this.k.getValue(this, kPropertyArr[6])).VT0(false, false, true);
        InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) this.f12401m.getValue(this, kPropertyArr[7]);
        if (interfaceC681350QhG != null) {
            interfaceC681350QhG.Q51(false);
        }
        A0(true, true, null, null);
        D0();
        getCameraApiComponent().HL(C1496380ovx.LIZ("bpea-camera_tools_dylite_theme_tab_exit_release"), true);
        getCameraApiComponent().CL(true);
        InterfaceC688630Qt0 interfaceC688630Qt0U05 = u0();
        if (interfaceC688630Qt0U05 != null && (interfaceC700130RRoB2 = interfaceC688630Qt0U05.B()) != null) {
            InterfaceC688630Qt0 interfaceC688630Qt0U06 = u0();
            if (interfaceC688630Qt0U06 != null && (interfaceC700130RRoB3 = interfaceC688630Qt0U06.B()) != null) {
                iLIZJ2 = C701110RVi.LIZJ(interfaceC700130RRoB3);
            } else {
                iLIZJ2 = 0;
            }
            interfaceC700130RRoB2.LJJJJI(iLIZJ2);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U07 = u0();
        if (interfaceC688630Qt0U07 != null && (c0rocA = interfaceC688630Qt0U07.A()) != null) {
            InterfaceC688630Qt0 interfaceC688630Qt0U08 = u0();
            if (interfaceC688630Qt0U08 != null && (interfaceC700130RRoB = interfaceC688630Qt0U08.B()) != null) {
                iLIZJ = C701110RVi.LIZJ(interfaceC700130RRoB);
            } else {
                iLIZJ = 0;
            }
            c0rocA.Q0(iLIZJ, false);
        }
        return true;
    }

    public final void z0(boolean z) {
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC700130RRo interfaceC700130RRoB2;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        InterfaceC700130RRo interfaceC700130RRoB3;
        if (!z) {
            InterfaceC688630Qt0 interfaceC688630Qt0U0 = u0();
            if (interfaceC688630Qt0U0 != null && (interfaceC700130RRoB3 = interfaceC688630Qt0U0.B()) != null) {
                interfaceC700130RRoB3.LJJ(null);
            }
            t0().ti();
        } else {
            InterfaceC688630Qt0 interfaceC688630Qt0U02 = u0();
            if (interfaceC688630Qt0U02 != null && (interfaceC700130RRoB = interfaceC688630Qt0U02.B()) != null) {
                interfaceC700130RRoB.LJJ(this.u);
            }
        }
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            interfaceC689590QuYS0.Q6(z);
            interfaceC689590QuYS0.LJJJLIIL(!z);
        }
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.f.getValue(this, y[1]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.LJJJLIIL(!z);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0U03 = u0();
        if (interfaceC688630Qt0U03 != null && (interfaceC700130RRoB2 = interfaceC688630Qt0U03.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB2.LJJIJIIJIL()) != null) {
            IStickerRepository.DefaultImpls.fetchPanelInfo$default(iStickerRepositoryLJJIJIIJIL, new StickerPanelInfoFetcherRequest(null, 0, false, false, false, false, false, false, false, false, false, false, false, false, 131071), null, 2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.0R2F] */
    public ThemeTabLogicComponent(ObjectContainer diContainer, C0R14 parentScene) {
        C0R2L c0r2l;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id._0ga_res_0x7f0aac63;
        this.c = diContainer;
        C841800WtT c841800WtT = new C841800WtT(0);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        this.d = (LitePreferences) c841800WtT.LIZ(applicationLIZIZ, LitePreferences.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.j = new C685850QoW(diContainer);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.l = GamoraAlsExtKt.LIZIZ(this, InterfaceC685810QoS.class);
        this.f12401m = new C681330QhE(diContainer);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.o = new C680640Qg7(diContainer);
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = C680170QfM.LIZ(diContainer, C0GDR.class);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(506));
        new MutableLiveData();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "ThemeTabLogicComponent_<init>_safeHandler");
        this.s = handlerC285110Azi;
        this.f12402t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(909));
        if (C0R2J.LIZ()) {
            c0r2l = new NewThemeContentChildScene(new InterfaceC2276231DwQ() { // from class: X.0R2F
                @Override // X.InterfaceC2276231DwQ
                public final boolean onBackPressed() {
                    return this.a.exit();
                }
            }, diContainer);
        } else {
            c0r2l = new C0R2L(new InterfaceC2276231DwQ() { // from class: X.0R2G
                @Override // X.InterfaceC2276231DwQ
                public final boolean onBackPressed() {
                    return this.a.exit();
                }
            }, diContainer);
        }
        this.x = c0r2l;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0(boolean r13, boolean r14, com.ss.android.ugc.aweme.shortvideo.AVMusic r15, java.lang.String r16) {
        /*
            r12 = this;
            r7 = 0
            r4 = r15
            if (r13 != 0) goto L5e
            if (r4 == 0) goto L6f
            java.lang.String r0 = r4.getMusicId()
        La:
            r12.v = r0
            kotlin.Lazy r0 = r12.l
            java.lang.Object r0 = r0.getValue()
            X.0QoS r0 = (X.InterfaceC685810QoS) r0
            r5 = r16
            if (r0 == 0) goto L23
            X.0QtI r1 = r0.IH0()
            if (r1 == 0) goto L23
            java.lang.String r0 = "theme_panel"
            r1.A7(r13, r0, r4, r5)
        L23:
            com.ss.android.ugc.aweme.music.model.AVChooseMusicResult$Companion r1 = com.ss.android.ugc.aweme.music.model.AVChooseMusicResult.Companion
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)
            java.lang.String r3 = "theme_panel"
            r6 = 0
            if (r4 == 0) goto L36
            int r0 = r4.getPresenterDuration()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L36:
            r8 = -1
            r10 = 0
            r11 = 1
            r1.getClass()
            com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r1 = com.ss.android.ugc.aweme.music.model.AVChooseMusicResult.Companion.LIZIZ(r2, r3, r4, r5, r6, r7, r8, r10, r11)
            kotlin.Lazy r0 = r12.l
            java.lang.Object r0 = r0.getValue()
            X.0QoS r0 = (X.InterfaceC685810QoS) r0
            if (r0 == 0) goto L54
            X.0QtI r0 = r0.IH0()
            if (r0 == 0) goto L54
            r0.xe(r1)
        L54:
            boolean r0 = r1.isCancelCurrentMusic()
            if (r0 != 0) goto L5d
            r12.x0()
        L5d:
            return
        L5e:
            java.lang.String r1 = r12.v
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r12.getShortVideoContext()
            java.lang.String r0 = r0.d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6f
            if (r14 != 0) goto L6f
            return
        L6f:
            r0 = r7
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeTabLogicComponent.A0(boolean, boolean, com.ss.android.ugc.aweme.shortvideo.AVMusic, java.lang.String):void");
    }
}
