package com.ss.android.ugc.aweme.music.fullsong.service;

import X.C2196091AqS;
import X.C2196101AqT;
import X.C2196331Aqq;
import X.C2196381Aqv;
import X.C2196401Aqx;
import X.C2197541Asn;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2ExportService;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUserLunaV2ExportServiceImpl implements IGuideUserLunaV2ExportService {
    public static volatile GuideUserLunaV2ExportServiceImpl LIZ;

    public static GuideUserLunaV2ExportServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GuideUserLunaV2ExportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GuideUserLunaV2ExportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public GuideUserLunaV2ExportServiceImpl() {
        DspMusicSettings.LJIIJ().LJFF();
    }

    public static String LIZJ(Music music) {
        List<String> urlList;
        List<String> urlList2;
        String str;
        List<String> urlList3;
        String str2;
        UrlModel coverMedium = music.getCoverMedium();
        if (coverMedium != null && (urlList3 = coverMedium.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) != null && str2.length() > 0) {
            return str2;
        }
        UrlModel coverLarge = music.getCoverLarge();
        if (coverLarge != null && (urlList2 = coverLarge.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null && str.length() > 0) {
            return str;
        }
        UrlModel coverThumb = music.getCoverThumb();
        if (coverThumb == null || (urlList = coverThumb.getUrlList()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
    }

    public static void LIZLLL(String str, String str2, GuideUseLunaScene guideUseLunaScene, Integer num, Long l, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap map, boolean z, C2196101AqT c2196101AqT) {
        String str3;
        String str4;
        String str5;
        C2197541Asn c2197541Asn;
        C2197541Asn c2197541Asn2;
        C2196331Aqq c2196331Aqq;
        C2197541Asn c2197541Asn3;
        DiversionDialogTechData diversionDialogTechData;
        if (Intrinsics.areEqual(str2, NetMediaType.MV.getServerValue())) {
            if (str == null) {
                UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
                return;
            }
            GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
            c2196401Aqx.LIZ(GuideUseLunaUtils.LIZIZ);
            guideUseLunaUtils.LJIILL(str, guideUseLunaScene, num, l, c2196401Aqx, map, z, AFLambdaS356S0000000_4.get$arr$(449));
            return;
        }
        if (c2196101AqT == null || (str3 = c2196101AqT.LIZ) == null) {
            if (str == null) {
                UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
                return;
            }
            str3 = str;
        }
        Integer numValueOf = null;
        if (c2196101AqT != null && (c2197541Asn3 = c2196101AqT.LJFF) != null && (diversionDialogTechData = c2197541Asn3.LJIJJ) != null) {
            str4 = diversionDialogTechData.a;
        } else {
            str4 = null;
        }
        c2196381Aqv.LJFF = str4;
        if (c2196101AqT != null && (c2197541Asn2 = c2196101AqT.LJFF) != null && (c2196331Aqq = c2197541Asn2.LJIILJJIL) != null) {
            str5 = c2196331Aqq.LJ;
        } else {
            str5 = null;
        }
        c2196381Aqv.LJI = str5;
        if (c2196101AqT != null && (c2197541Asn = c2196101AqT.LJFF) != null) {
            numValueOf = Integer.valueOf(c2197541Asn.LJIILIIL);
        }
        c2196381Aqv.LJII = numValueOf;
        HashMap mapLIZ = C2196091AqS.LIZ(map, c2196101AqT);
        c2196381Aqv.LIZ(GuideUseLunaUtils.LIZIZ);
        GuideUseLunaUtils.LIZ.LJFF(guideUseLunaScene, c2196381Aqv, num, l, str3, null, null, null, mapLIZ, null, null, AFLambdaS356S0000000_4.get$arr$(450), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x042c A[PHI: r17
      0x042c: PHI (r17v8 java.lang.String) = (r17v7 java.lang.String), (r17v10 java.lang.String) binds: [B:178:0x0428, B:156:0x037c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020d  */
    @Override // com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2ExportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2197541Asn LIZ(com.ss.android.ugc.aweme.music.model.Music r71, java.lang.String r72, java.lang.String r73, java.lang.String r74, java.util.List<java.lang.String> r75, X.C1348590l5a r76, java.lang.Integer r77, java.lang.Long r78, java.lang.String r79, java.util.HashMap<java.lang.String, java.lang.String> r80, android.content.Context r81, boolean r82, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r83, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r84, java.lang.String r85, X.C2196311Aqo r86, X.C1345790l14 r87, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r88) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.fullsong.service.GuideUserLunaV2ExportServiceImpl.LIZ(com.ss.android.ugc.aweme.music.model.Music, java.lang.String, java.lang.String, java.lang.String, java.util.List, X.0l5a, java.lang.Integer, java.lang.Long, java.lang.String, java.util.HashMap, android.content.Context, boolean, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, java.lang.String, X.1Aqo, X.0l14, kotlin.jvm.functions.Function1):X.1Asn");
    }
}
