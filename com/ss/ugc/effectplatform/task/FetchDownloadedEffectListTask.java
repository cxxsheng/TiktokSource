package com.ss.ugc.effectplatform.task;

import X.C1020003s3;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchDownloadedEffectListTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 481));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        String strQueryToValue;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        if (C1020003s3.LIZIZ(this.LJIIJ)) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10007), 101));
            return;
        }
        EffectChannelResponse effectChannelResponse = new EffectChannelResponse(null, null, null, null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), new ArrayList(), new ArrayList());
        InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        if (interfaceC2315181Fd32 != null && (strQueryToValue = interfaceC2315181Fd32.queryToValue(C2317171FgG.LJIIJ(this.LJIIIZ.LJFF, this.LJIIJ))) != null) {
            try {
                IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
                if (iJsonConverter != null) {
                    EffectChannelModel effectChannelModel = (EffectChannelModel) iJsonConverter.LIZ.convertJsonToObj(strQueryToValue, EffectChannelModel.class);
                    if (effectChannelModel != null && effectChannelModel.checkValued()) {
                        List<Effect> effect_list = effectChannelModel.getEffect_list();
                        ArrayList arrayList = new ArrayList();
                        if (effect_list != null && (interfaceC2315181Fd3 = this.LJIIIZ.LJJIII.LIZ) != null) {
                            for (Effect effect : effect_list) {
                                if (interfaceC2315181Fd3.has(effect.getId())) {
                                    arrayList.add(effect);
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            LJIIIIZZ(new ALambdaS575S0200000_50(this, new EffectChannelResponse(this.LJIIJ, null, null, null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), new ArrayList(), new ArrayList()), 102));
                            return;
                        }
                        effectChannelResponse.setAll_category_effects(arrayList);
                        List<EffectCategoryModel> category_list = effectChannelModel.getCategory_list();
                        ArrayList arrayList2 = new ArrayList();
                        for (EffectCategoryModel effectCategoryModel : category_list) {
                            if (effectCategoryModel.checkValued()) {
                                String id = effectCategoryModel.getId();
                                String name = effectCategoryModel.getName();
                                String key = effectCategoryModel.getKey();
                                List<String> effects = effectCategoryModel.getEffects();
                                ArrayList arrayList3 = new ArrayList();
                                if (effects != null) {
                                    for (String str : effects) {
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            Effect effect2 = (Effect) it.next();
                                            if (Intrinsics.areEqual(str, effect2.getEffect_id())) {
                                                arrayList3.add(effect2);
                                            }
                                        }
                                    }
                                }
                                EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse(id, name, key, null, null, null, null, arrayList3, effectCategoryModel.getTags(), effectCategoryModel.getTags_updated_at(), new ArrayList(), false, null);
                                effectCategoryResponse.setCollection_effect(effectChannelModel.getCollection_list());
                                effectCategoryResponse.set_default(effectCategoryModel.is_default());
                                effectCategoryResponse.setExtra(effectCategoryModel.getExtra());
                                arrayList2.add(effectCategoryResponse);
                            }
                        }
                        effectChannelResponse.setCategory_responses(arrayList2);
                        effectChannelResponse.setPanel(this.LJIIJ);
                        effectChannelResponse.setPanel_model(effectChannelModel.getPanel_model());
                        LJIIIIZZ(new ALambdaS575S0200000_50(this, effectChannelResponse, 102));
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchDownloadedEffectListTask", "getCachedChannelModel", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", e);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchDownloadedEffectListTask", strStringPlus, null);
            }
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 101));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchDownloadedEffectListTask(EffectConfig effectConfig, String str, String taskFlag) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = str;
        this.LJIIJJI = taskFlag;
    }
}
