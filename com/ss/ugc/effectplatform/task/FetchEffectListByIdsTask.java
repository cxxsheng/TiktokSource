package com.ss.ugc.effectplatform.task;

import X.AbstractC2317351FgY;
import X.C0G8P;
import X.C0G8R;
import X.C0G8S;
import X.C2314561Fc3;
import X.C2314821FcT;
import X.C423000GbX;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class FetchEffectListByIdsTask extends BaseNetworkTask<List<? extends Effect>, EffectListResponse> {
    public final EffectConfig LJIILLIIL;
    public final List<String> LJIIZILJ;
    public final String LJIJ;
    public final Map<String, String> LJIJI;
    public final boolean LJIJJ;
    public final C0G8R LJIJJLI;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIJJI() {
        return 10014;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        String str;
        IJsonConverter iJsonConverter;
        String strConvertObjToJson;
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        Map<String, String> map = this.LJIJI;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        List<String> list = this.LJIIZILJ;
        if (list != null && (iJsonConverter = this.LJIILLIIL.LJIJJLI) != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(list)) != null) {
            if (this.LJIJJ) {
                mapLIZ.put("effect_ids", strConvertObjToJson);
            } else {
                mapLIZ.put("resource_ids", strConvertObjToJson);
            }
        }
        C2314561Fc3.LIZ(mapLIZ);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.LJIILLIIL.LJJIIZI);
        sb.append((Object) this.LJIILLIIL.LIZ);
        if (this.LJIJJ) {
            str = "/v3/effect/list";
        } else {
            str = "/v3/effect/listByResourceId";
        }
        sb.append(str);
        return new NetRequest(C423000GbX.LIZ(mapLIZ, sb.toString()), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult, 106));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        final EffectListResponse result = (EffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        for (Effect effect : result.getEffect_list()) {
            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
        }
        for (Effect effect2 : result.getCollection_list()) {
            effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
        }
        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
        String str = this.LJIILLIIL.LJIIIZ;
        List<Effect> effect_list = result.getEffect_list();
        c2314821FcT.getClass();
        C2314821FcT.LJ(str, effect_list);
        C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getCollection_list());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(result.getEffect_list());
        arrayList.addAll(result.getBind_effects());
        arrayList.addAll(result.getCollection_list());
        if (arrayList.isEmpty()) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, result, 107));
            return;
        }
        if (this.LJIJJ) {
            C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, result.getUrl_prefix());
        }
        this.LJIJJLI.LIZ(arrayList, new C0G8P() { // from class: com.ss.ugc.effectplatform.task.FetchEffectListByIdsTask$onSuccess$4
            @Override // X.C0G8P
            public final void onSuccess() {
                FetchEffectListByIdsTask fetchEffectListByIdsTask = this.LIZ;
                fetchEffectListByIdsTask.LJIIIIZZ(new ALambdaS575S0200000_50(fetchEffectListByIdsTask, result, 109));
            }

            @Override // X.C0G8P
            public final void LIZ(ExceptionResult exceptionResult) {
                Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                FetchEffectListByIdsTask fetchEffectListByIdsTask = this.LIZ;
                fetchEffectListByIdsTask.LJIIIIZZ(new ALambdaS575S0200000_50(fetchEffectListByIdsTask, exceptionResult, 108));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchEffectListByIdsTask(EffectConfig effectConfig, List list, String taskFlag, Map map, boolean z, C0G8S oidHelper) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(oidHelper, "oidHelper");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = list;
        this.LJIJ = taskFlag;
        this.LJIJI = map;
        this.LJIJJ = z;
        this.LJIJJLI = oidHelper;
    }
}
