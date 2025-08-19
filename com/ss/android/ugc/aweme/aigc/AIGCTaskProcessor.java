package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GF7;
import X.C0GHQ;
import X.C0GI7;
import X.C0GJK;
import X.C1G59;
import X.C416620GFd;
import android.content.Context;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AIGCTaskProcessor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(171));

    public static CoroutineScope LJFF() {
        return (CoroutineScope) LIZ.getValue();
    }

    public static void LIZJ() {
        C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify: cancel aigc task");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    public static List LIZIZ(List list) {
        int i;
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AigcMedia aigcMedia = (AigcMedia) it.next();
                String type = aigcMedia.getType();
                if (Intrinsics.areEqual(type, "image")) {
                    i = i2 + 1;
                    arrayList.add(new LocalAigcResource(AigcMediaEnum.AigcMediaImage, AigcMediaMaterialEnum.AigcMediaMaterialUrl, aigcMedia.getPath(), null, aigcMedia.getExtra(), null, C0GHQ.LJI(aigcMedia), Integer.valueOf(i2)));
                } else if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
                    i = i2 + 1;
                    arrayList.add(new LocalAigcResource(AigcMediaEnum.AigcMediaVideo, AigcMediaMaterialEnum.AigcMediaMaterialUrl, aigcMedia.getPath(), null, aigcMedia.getExtra(), null, C0GHQ.LJI(aigcMedia), Integer.valueOf(i2)));
                }
                i2 = i;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static String LIZ(C416620GFd effectInfo, JSONObject effectParams, Boolean bool) {
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        return C0GI7.LIZ(new AIGCUnifyLocalRequestParams(effectInfo.LIZIZ, effectInfo.LIZ, effectInfo.LIZJ, effectInfo.LIZLLL, false, null, null, null, com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Image.getValue(), null, false, null), effectParams, bool, null, null);
    }

    public static void LJI(Context context, String creationId, String str, AIGCUnifyLocalRequestParams reqParams, JSONObject effectParams, Boolean bool, List list, String str2, AigcRequestMeta aigcRequestMeta, C0GF7 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(LJFF(), null, null, new AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1(reqParams, effectParams, str, str2, list, creationId, bool, null, aigcRequestMeta, callback, context, null), 3, null);
    }

    public static void LIZLLL(Context context, String taskId, String downloadDir, String str, AigcProcessResponse aigcProcessResponse, boolean z, String aigcType, boolean z2, Map map, boolean z3, C0GF6 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(LJFF(), null, null, new AIGCTaskProcessor$dealUnifyServerResponse$1(taskId, downloadDir, str, z, z2, aigcProcessResponse, aigcType, z3, map, callback, context, null), 3, null);
    }

    public static void LJII(Context context, String creationId, String str, String str2, Boolean bool, Boolean bool2, AIGCUnifyLocalRequestParams reqParams, List list, List list2, String str3, AigcRequestMeta aigcRequestMeta, C0GF6 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(LJFF(), null, null, new AIGCTaskProcessor$submitAigcLoraProcessTask$1(reqParams, bool2, str2, str3, list, list2, creationId, bool, str, aigcRequestMeta, callback, context, null), 3, null);
    }

    public static void LJIIIZ(Context context, String creationId, String str, String str2, Boolean bool, Boolean bool2, AIGCUnifyLocalRequestParams reqParams, List list, List list2, String str3, AigcRequestMeta aigcRequestMeta, C0GJK callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(LJFF(), null, null, new AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1(reqParams, bool2, str2, str3, list, list2, creationId, bool, str, aigcRequestMeta, callback, context, null), 3, null);
    }

    public static void LJIIIIZZ(Context context, String downloadDir, C416620GFd effectInfo, boolean z, JSONObject effectParams, Boolean bool, Boolean bool2, SceneParam sceneParam, boolean z2, List list, Long l, Long l2, boolean z3, AigcRequestMeta aigcRequestMeta, String str, AigcRequestOptions aigcRequestOptions, C0GF6 callback, int i) {
        AigcRequestOptions aigcRequestOptions2 = aigcRequestOptions;
        String str2 = str;
        AigcRequestMeta aigcRequestMeta2 = aigcRequestMeta;
        boolean z4 = z3;
        Long l3 = l2;
        Long l4 = l;
        Boolean bool3 = bool;
        boolean z5 = z2;
        SceneParam sceneParam2 = sceneParam;
        Boolean bool4 = bool2;
        if ((i & 32) != 0) {
            bool3 = Boolean.FALSE;
        }
        if ((i & 64) != 0) {
            bool4 = null;
        }
        if ((i & 128) != 0) {
            sceneParam2 = null;
        }
        if ((i & 256) != 0) {
            z5 = false;
        }
        if ((i & 2048) != 0) {
            l4 = null;
        }
        if ((i & 4096) != 0) {
            l3 = null;
        }
        if ((i & 8192) != 0) {
            z4 = false;
        }
        if ((i & 16384) != 0) {
            aigcRequestMeta2 = null;
        }
        if ((32768 & i) != 0) {
            str2 = null;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            aigcRequestOptions2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JobKt__JobKt.cancelChildren$default(LJFF().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(LJFF(), null, null, new AIGCTaskProcessor$submitAigcProcessTask$1(effectInfo, effectParams, bool3, aigcRequestOptions2, str2, list, bool4, z, downloadDir, l4, l3, sceneParam2, z5, aigcRequestMeta2, z4, callback, context, null), 3, null);
    }
}
