package com.ss.android.ugc.aweme.inspire;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public interface InspireLogicApi {
    void LJJIIZ(Function1 function1, String str, Function0 function0);

    void LJJLIIIJILLIZJL(Effect effect, String str);

    void LLIIIJ(List<String> list, Function0<Unit> function0, Function0<Unit> function02);

    void LLJJIJI(String str, String str2, String str3, ICategory iCategory, String str4, String str5);

    AiPortraitModelListResponse LLJJIJIIJIL();

    boolean LLZZJLIL(String str, ICategory iCategory, Effect effect, String str2, String str3, String str4);

    void backToInspire();

    Effect findEffectById(String str);

    Object findTemplateById(String str, boolean z);

    AiProfileModelResponse p0();

    void preloadTemplateStruct(List<String> list, boolean z);
}
