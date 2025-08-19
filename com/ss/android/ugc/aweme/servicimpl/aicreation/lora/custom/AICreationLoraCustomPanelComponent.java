package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.AbstractC2274651Dts;
import X.C0GFA;
import X.C0GHN;
import X.C0GIK;
import X.C0GOH;
import X.C0GOI;
import X.C0GOJ;
import X.C0GOK;
import X.C0GOM;
import X.C0GQU;
import X.C0GR1;
import X.C0GR4;
import X.C0GVN;
import X.C0GX3;
import X.C0HQ8;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C417570GIu;
import X.C421110GWk;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import Y.AComparatorS63S0000000_9;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.property.AICreationLoraShowRecommendKeywordsByGender;
import com.ss.android.ugc.aweme.property.ToolAIGCLoraSupportSyncEffectWhiteList;
import com.ss.android.ugc.aweme.property.ToolsAIGCUGCLoraSupportSync;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class AICreationLoraCustomPanelComponent extends UIStateComponent<C0GOM, C0GOH, C0GOJ> implements C0GOM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;
    public AICreationLoraCustomBusinessReEnterOriginalParams j;
    public final AICreationLoraCustomPanelComponent$selectedLocalRefImageListener$1 k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GOH> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 134);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GOJ> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 136);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, l[2]);
    }

    public final AICreationLoraCustomBusinessParams s0() {
        return (AICreationLoraCustomBusinessParams) this.f.getValue(this, l[1]);
    }

    public final C0GQU t0() {
        return (C0GQU) this.h.getValue(this, l[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
            c0gx3.X(this.k);
        }
        EventBus.getDefault().unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationLoraCustomPanelComponent.class, "panelConfig", "getPanelConfig()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationPanelConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationLoraCustomPanelComponent.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraCustomBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationLoraCustomPanelComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AICreationLoraCustomPanelComponent.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationCreateMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            int r3 = r0.LJ
            boolean r0 = com.ss.android.ugc.aweme.property.AICreationLoraShowRecommendKeywordsByGender.LIZ()
            r2 = 1
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            java.lang.Integer r1 = r0.LJIIL
            if (r1 == 0) goto L4d
            int r0 = r1.intValue()
            if (r0 != 0) goto L3a
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            java.util.List<java.util.List<java.lang.String>> r0 = r0.LIZLLL
            int r0 = r0.size()
        L2b:
            int r2 = r3 + 1
            if (r2 != r0) goto L30
            r2 = 0
        L30:
            kotlin.jvm.internal.ALambdaS24S0001000_9 r1 = new kotlin.jvm.internal.ALambdaS24S0001000_9
            r0 = 1
            r1.<init>(r2, r0)
            r4.setState(r1)
            return
        L3a:
            int r0 = r1.intValue()
            if (r0 != r2) goto L4d
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            java.util.List<java.util.List<java.lang.String>> r0 = r0.LIZJ
            int r0 = r0.size()
            goto L2b
        L4d:
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            java.util.List<java.util.List<java.lang.String>> r0 = r0.LIZIZ
            int r0 = r0.size()
            goto L2b
        L5a:
            java.lang.Object r0 = r4.getState()
            X.0GOH r0 = (X.C0GOH) r0
            java.util.List<java.util.List<java.lang.String>> r0 = r0.LIZIZ
            int r0 = r0.size()
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent.A0():void");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C0GX3 c0gx3;
        super.onCreate();
        EventBus.getDefault().register(this);
        this.a.add(this.b, (Scene) this.d.getValue(), "AICreationCustomLoraPanelComponent");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationLoraCustomPanelComponent$fetchRecommendKeywords$1(this, null), 3, null);
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS0 = s0();
        if (aICreationLoraCustomBusinessParamsS0 != null && aICreationLoraCustomBusinessParamsS0.a != null) {
            z0();
            if (AICreationLoraShowRecommendKeywordsByGender.LIZ()) {
                setState(new ALambdaS893S0100000_9(this, 386));
            }
        } else {
            LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.AiLoraCustomPanel, new C0GFA() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$fetchLoraMultiPortrait$1
                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                    AiPortraitModelStruct model;
                    if (aiProfileModelResponse != null && (model = aiProfileModelResponse.getModel()) != null && model.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                        this.LIZ.setState(new ALambdaS893S0100000_9(aiProfileModelResponse, 382));
                        this.LIZ.z0();
                    } else {
                        this.LIZ.setState(AFLambdaS362S0000000_9.get$arr$(231));
                    }
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.LIZ.setState(new ALambdaS893S0100000_9(data, 383));
                    if (AICreationLoraShowRecommendKeywordsByGender.LIZ()) {
                        this.LIZ.setState(new ALambdaS893S0100000_9(data, 384));
                    }
                }
            });
        }
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
            c0gx3.LLIIZ(this.k);
        }
    }

    public final void z0() {
        boolean z;
        AiProfileModelResponse aiProfileModelResponse;
        AiPortraitModelStruct model;
        String modeIdImpl;
        UrlStruct coverImpl;
        List<String> urlListImpl;
        Effect effect;
        AiProfileModelResponse aiProfileModelResponse2;
        AiProfileModelResponse aiProfileModelResponse3;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS0 = s0();
        if (aICreationLoraCustomBusinessParamsS0 != null && (aiProfileModelResponse3 = aICreationLoraCustomBusinessParamsS0.a) != null && C0GHN.LIZ(aiProfileModelResponse3)) {
            z = true;
        } else {
            z = false;
        }
        String effectId = null;
        if (z || ((aiProfileModelResponse2 = getState().LJFF) != null && C0GHN.LIZ(aiProfileModelResponse2))) {
            if (!ToolsAIGCUGCLoraSupportSync.LIZ()) {
                List listLIZ = ToolAIGCLoraSupportSyncEffectWhiteList.LIZ();
                AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS02 = s0();
                if (aICreationLoraCustomBusinessParamsS02 != null && (effect = aICreationLoraCustomBusinessParamsS02.f) != null) {
                    effectId = effect.getEffectId();
                }
                if (!CollectionsKt___CollectionsKt.contains(listLIZ, effectId)) {
                    return;
                }
            }
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS03 = s0();
            if (((aICreationLoraCustomBusinessParamsS03 != null && (aiProfileModelResponse = aICreationLoraCustomBusinessParamsS03.a) != null) || (aiProfileModelResponse = getState().LJFF) != null) && (model = aiProfileModelResponse.getModel()) != null && (modeIdImpl = model.getModeIdImpl()) != null) {
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ((String) this.i.getValue(), DraftResourceType.ROOT);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ailora-");
                sb.append(modeIdImpl);
                sb.append(".png");
                String strRelease = StringBuilderCache.release(sb);
                AICreationLoraPreDownloader.LIZ.getClass();
                String strLJI = AICreationLoraPreDownloader.LJI(modeIdImpl);
                if (strLJI != null && strLJI.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append(strRelease);
                    C0HQ8.LIZ(strLJI, StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZIZ);
                    sb3.append(strRelease);
                    StringBuilderCache.release(sb3);
                    return;
                }
                AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
                if (model2 == null || (coverImpl = model2.getCoverImpl()) == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || urlListImpl.isEmpty()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationLoraCustomPanelComponent$preloadLoraImage$1(urlListImpl, strLIZIZ, strRelease, this, null), 3, null);
            }
        }
    }

    public static List x0(JSONArray jSONArray) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(JSONArrayProtectorUtils.getJSONObject(jSONArray, ((IntIterator) it).nextInt()), "one_page_keyword_list");
            IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, jSONArray2.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2, 10));
            Iterator<Integer> it2 = intRangeUntil2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(JSONArrayProtectorUtils.getString(jSONArray2, ((IntIterator) it2).nextInt()));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        IABTestService iABTestServiceAbTestService;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.isSupportMultiLoraPortraitManager()) {
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoraMultiPortraitChangeEvent eventType is ");
            sb.append(event.LIZ);
            ToolsLogUtil.i(c0gik, "AICreationCustomLoraPanelComponent", StringBuilderCache.release(sb));
            if (event instanceof C417570GIu) {
                setState(new ALambdaS893S0100000_9(event, 387));
                return;
            }
            if (event instanceof C0GOI) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, event, 24));
                if (!AICreationLoraShowRecommendKeywordsByGender.LIZ()) {
                    return;
                }
                AiPortraitModelStruct aiPortraitModelStruct = ((C0GOI) event).LIZIZ;
                if (aiPortraitModelStruct != null) {
                    numValueOf = Integer.valueOf(aiPortraitModelStruct.getModelUserTypeImpl());
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual(numValueOf, getState().LJIIL)) {
                    return;
                }
                setState(new ALambdaS893S0100000_9(event, 388));
                A0();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$selectedLocalRefImageListener$1] */
    public AICreationLoraCustomPanelComponent(ObjectContainer diContainer, C0GVN parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 135));
        this.e = C680170QfM.LIZ(diContainer, C0GR1.class);
        this.f = C680170QfM.LIZIZ(diContainer, AICreationLoraCustomBusinessParams.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, C0GQU.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 133));
        this.k = new C0GR4() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$selectedLocalRefImageListener$1
            @Override // X.C0GR4
            public final boolean onActivityResult(int i, int i2, Intent intent) {
                ArrayList parcelableArrayListExtra;
                if (i == 202 && i2 == 203) {
                    Integer numValueOf = null;
                    if (intent != null) {
                        parcelableArrayListExtra = intent.getParcelableArrayListExtra("ai_creation_lora_ref_img_check_result");
                    } else {
                        parcelableArrayListExtra = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onActivityResult: ");
                    if (parcelableArrayListExtra != null) {
                        numValueOf = Integer.valueOf(parcelableArrayListExtra.size());
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent = this.a;
                    aICreationLoraCustomPanelComponent.setState(new ALambdaS482S0200000_9(parcelableArrayListExtra, (ArrayList<AICreationCheckResult>) aICreationLoraCustomPanelComponent, (AICreationLoraCustomPanelComponent) 69));
                    return true;
                }
                return false;
            }
        };
    }

    public static final boolean u0(List<C421110GWk> list, List<C421110GWk> list2) {
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS63S0000000_9(4));
        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list2, new AComparatorS63S0000000_9(5));
        if (listSortedWith.size() != listSortedWith2.size()) {
            return true;
        }
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            C421110GWk c421110GWk = (C421110GWk) listSortedWith.get(i);
            Object obj = listSortedWith2.get(i);
            c421110GWk.getClass();
            if (obj instanceof C421110GWk) {
                C421110GWk c421110GWk2 = (C421110GWk) obj;
                if (c421110GWk2.LIZ == c421110GWk.LIZ && Intrinsics.areEqual(c421110GWk2.LIZIZ, c421110GWk.LIZIZ)) {
                }
            }
            return true;
        }
        return false;
    }
}
