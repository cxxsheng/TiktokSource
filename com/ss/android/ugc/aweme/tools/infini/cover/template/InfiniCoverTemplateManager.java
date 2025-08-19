package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0TRM;
import X.C0U9I;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C765500Tth;
import X.InterfaceC771610U8m;
import Y.AConsumerS105S0100000_18;
import android.os.Build;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniCoverTemplateManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String category, String str, boolean z, boolean z2, String str2, InterfaceC771610U8m listener) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z2) {
            if (z) {
                str3 = "videocover_template";
            } else {
                str3 = "videocover_template_pc";
            }
        } else {
            str3 = "picture_cover_template";
        }
        String str5 = C0U9I.LIZ;
        C0U9I.LIZ();
        String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        String str6 = Build.VERSION.RELEASE;
        String strLIZJ = C765500Tth.LIZJ();
        String str7 = Build.MODEL;
        C2268221DjV.LIZ().getApplicationService().getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
        boolean zLJIJI = C0TRM.LJIJI();
        String str8 = ProfileManager.VERSION;
        if (!zLJIJI) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = CollectionsKt__CollectionsKt.arrayListOf(category).toString();
        if (!C0TRM.LJIJI()) {
            str8 = "0";
        }
        TemplateRequestModel templateRequestModel = new TemplateRequestModel("79.0.0", "loki", str3, str5, BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList, string, category, strLIZIZ, "cn", str6, strLIZJ, str7, "android", serverDeviceId, Integer.valueOf(iLIZ), str, str4, false, false, false, null, "cn", null, str2, null, str8, jCurrentTimeMillis, false);
        if (str2 != null) {
            C2268221DjV.LIZ().LJIIJ();
            AppCoverGenericTemplateService.LIZ.LJIJ(Long.parseLong(category), templateRequestModel, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(listener, 536), 53), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(listener, 537), 53));
        } else {
            C2268221DjV.LIZ().LJIIJ();
            AppCoverGenericTemplateService.LIZ.LJIJI(Long.parseLong(category), templateRequestModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(listener, 538), 53), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(listener, 539), 53));
        }
    }
}
