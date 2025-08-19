package com.ss.android.ugc.aweme.tools.infini.imagetemplate.business;

import X.C0TRM;
import X.C0U9I;
import X.C189300hM;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C765500Tth;
import X.InterfaceC771610U8m;
import X.InterfaceC771670U8s;
import Y.AConsumerS105S0100000_18;
import android.os.Build;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.NoteStage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.CreateImageMixTemplateRequest;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniNoteTemplateManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(637));

    public static void LIZJ(List list) {
        if (list != null && (!list.isEmpty())) {
            ((ConcurrentHashMap) LIZ.getValue()).put("bj_recommend", list);
        } else {
            ((ConcurrentHashMap) LIZ.getValue()).remove("bj_recommend");
        }
    }

    public static void LIZ(CreationData creationData, String str, InterfaceC771670U8s callback) {
        String str2;
        TemplateRequestModel templateRequestModel;
        String strLIZJ;
        String str3;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zLIZ = CreateImageMixTemplateRequest.LIZ();
        String str4 = ProfileManager.VERSION;
        if (zLIZ) {
            String str5 = C0U9I.LIZ;
            C0U9I.LIZ();
            String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
            String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            String str6 = Build.VERSION.RELEASE;
            if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
                strLIZJ = C765500Tth.LIZJ();
            } else {
                strLIZJ = "default";
            }
            String str7 = Build.MODEL;
            C2268221DjV.LIZ().getApplicationService().getClass();
            String serverDeviceId = TeaAgent.getServerDeviceId();
            int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C0TRM.LJIJI()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            boolean z = !CreationReviewerExtKt.LJIILIIL(creationData);
            boolean z2 = !CreationReviewerExtKt.LJIILJJIL(creationData);
            if (!C0TRM.LJIJI()) {
                str4 = "0";
            }
            templateRequestModel = new TemplateRequestModel("79.0.0", "loki", "picture_template", str5, BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList, null, null, strLIZIZ, "cn", str6, strLIZJ, str7, "android", serverDeviceId, Integer.valueOf(iLIZ), str, str3, false, z, z2, 43201L, "cn", "mix", null, 1, str4, jCurrentTimeMillis, false);
        } else {
            String str8 = C0U9I.LIZ;
            C0U9I.LIZ();
            String strNLETemplateModel_getSupportFeatureList2 = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
            String strLIZIZ2 = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            String str9 = Build.VERSION.RELEASE;
            String strLIZJ2 = C765500Tth.LIZJ();
            String str10 = Build.MODEL;
            C2268221DjV.LIZ().getApplicationService().getClass();
            String serverDeviceId2 = TeaAgent.getServerDeviceId();
            int iLIZ2 = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
            if (!C0TRM.LJIJI()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean z3 = !CreationReviewerExtKt.LJIILIIL(creationData);
            boolean z4 = !CreationReviewerExtKt.LJIILJJIL(creationData);
            if (!C0TRM.LJIJI()) {
                str4 = "0";
            }
            templateRequestModel = new TemplateRequestModel("79.0.0", "loki", "picture_template", str8, BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList2, null, null, strLIZIZ2, "cn", str9, strLIZJ2, str10, "android", serverDeviceId2, Integer.valueOf(iLIZ2), str, str2, false, z3, z4, null, "cn", null, null, null, str4, jCurrentTimeMillis2, false);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJJ(templateRequestModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18(callback, 63), new AConsumerS105S0100000_18(callback, 64));
    }

    public static void LIZIZ(CreationData creationData, String category, String str, String str2, InterfaceC771610U8m listener) {
        String strLIZJ;
        String str3;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str4 = C0U9I.LIZ;
        C0U9I.LIZ();
        String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        String str5 = Build.VERSION.RELEASE;
        if (CreateImageMixTemplateRequest.LIZ()) {
            strLIZJ = "online";
        } else {
            strLIZJ = C765500Tth.LIZJ();
        }
        String str6 = Build.MODEL;
        C2268221DjV.LIZ().getApplicationService().getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
        boolean zLJIJI = C0TRM.LJIJI();
        String str7 = ProfileManager.VERSION;
        if (!zLJIJI) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = CollectionsKt__CollectionsKt.arrayListOf(category).toString();
        boolean z = !CreationReviewerExtKt.LJIILIIL(creationData);
        boolean z2 = !CreationReviewerExtKt.LJIILJJIL(creationData);
        if (!C0TRM.LJIJI()) {
            str7 = "0";
        }
        TemplateRequestModel templateRequestModel = new TemplateRequestModel("79.0.0", "loki", "picture_template", str4, BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList, string, null, strLIZIZ, "cn", str5, strLIZJ, str6, "android", serverDeviceId, Integer.valueOf(iLIZ), str2, str3, false, z, z2, null, "cn", null, null, null, str7, jCurrentTimeMillis, false);
        if (str != null) {
            NoteMobUtils.LJJJJLI(NoteStage.START_LOAD_TEMPLATE_LIST, str, null);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJJI(Long.parseLong(category), templateRequestModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS143S1100000_18(listener, str, 47), 65), new AConsumerS105S0100000_18((Function1) new ALambdaS143S1100000_18(listener, str, 48), 65));
    }
}
