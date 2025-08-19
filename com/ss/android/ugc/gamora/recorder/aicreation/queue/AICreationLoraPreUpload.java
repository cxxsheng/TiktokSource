package com.ss.android.ugc.gamora.recorder.aicreation.queue;

import X.C0GC2;
import X.C1776250wDM;
import X.C1G59;
import X.C532640Knz;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadShortLength;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AICreationLoraPreUpload {
    public static final AICreationLoraPreUpload LIZ = new AICreationLoraPreUpload();
    public static final HashMap<String, String> LIZIZ = new HashMap<>();
    public static final ArrayList<String> LIZJ = new ArrayList<>();
    public static final ArrayList<C532640Knz> LIZLLL = new ArrayList<>();
    public static UploadAIGCConfig LJ;

    public static void LIZ() {
        LIZIZ.clear();
        C1G59.LJII(C1776250wDM.LIZIZ, "ai_creation_async", "lora clearUploadedData");
    }

    public static void LIZIZ() {
        if (!((Boolean) AICreationLoraUploadShortLength.LJI.getValue()).booleanValue()) {
            return;
        }
        Iterator<C532640Knz> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        LIZLLL.clear();
        LIZJ.clear();
    }

    public static void LIZJ(List list) {
        if (((Boolean) AICreationLoraUploadShortLength.LJI.getValue()).booleanValue() && list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                AICreationLoraImageCheckResult aICreationLoraImageCheckResult = (AICreationLoraImageCheckResult) obj;
                if (!LIZIZ.containsKey(aICreationLoraImageCheckResult.d) && !LIZJ.contains(aICreationLoraImageCheckResult.d)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC2(CoroutineExceptionHandler.Key))), null, null, new AICreationLoraPreUpload$preUpload$1(arrayList, null), 3, null);
        }
    }
}
