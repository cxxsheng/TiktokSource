package com.ss.android.ugc.aweme.dsp.social;

import X.C2196091AqS;
import X.C2196101AqT;
import X.C2196331Aqq;
import X.C2196381Aqv;
import X.C2196401Aqx;
import X.C2197541Asn;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicSocialExportServiceImpl implements IMusicSocialExportService {
    public static volatile MusicSocialExportServiceImpl LIZ;

    public static MusicSocialExportServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicSocialExportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicSocialExportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04d0 A[PHI: r3
      0x04d0: PHI (r3v9 java.lang.String) = (r3v6 java.lang.String), (r3v10 java.lang.String) binds: [B:189:0x04ce, B:187:0x04ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04dc A[PHI: r3
      0x04dc: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v9 java.lang.String), (r3v9 java.lang.String) binds: [B:189:0x04ce, B:191:0x04d4, B:193:0x04da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0551 A[PHI: r40
      0x0551: PHI (r40v9 java.lang.String) = (r40v0 java.lang.String), (r40v10 java.lang.String) binds: [B:220:0x054f, B:218:0x054b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0557 A[PHI: r40
      0x0557: PHI (r40v8 java.lang.String) = (r40v0 java.lang.String), (r40v9 java.lang.String) binds: [B:220:0x054f, B:222:0x0555] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0585 A[PHI: r84
      0x0585: PHI (r84v4 java.lang.String) = (r84v0 java.lang.String), (r84v5 java.lang.String) binds: [B:234:0x0583, B:232:0x057f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x058b A[PHI: r84
      0x058b: PHI (r84v3 java.lang.String) = (r84v0 java.lang.String), (r84v4 java.lang.String) binds: [B:234:0x0583, B:236:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0660 A[PHI: r63
      0x0660: PHI (r63v4 java.lang.String) = (r63v0 java.lang.String), (r63v5 java.lang.String) binds: [B:272:0x065e, B:270:0x065a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0666 A[PHI: r63
      0x0666: PHI (r63v3 java.lang.String) = (r63v0 java.lang.String), (r63v4 java.lang.String) binds: [B:272:0x065e, B:274:0x0664] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0740 A[PHI: r39
      0x0740: PHI (r39v4 java.lang.String) = (r39v1 java.lang.String), (r39v5 java.lang.String) binds: [B:294:0x073e, B:292:0x073a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0746 A[PHI: r39
      0x0746: PHI (r39v3 java.lang.String) = (r39v1 java.lang.String), (r39v4 java.lang.String) binds: [B:294:0x073e, B:296:0x0744] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07a3 A[PHI: r44
      0x07a3: PHI (r44v7 java.lang.String) = (r44v5 java.lang.String), (r44v8 java.lang.String) binds: [B:311:0x076a, B:309:0x0766] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f8  */
    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialExportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot r94, java.lang.String r95, android.content.Context r96, final com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r97) {
        /*
            Method dump skipped, instructions count: 2223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.social.MusicSocialExportServiceImpl.LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot, java.lang.String, android.content.Context, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene):void");
    }

    public static void LIZJ(String str, String str2, GuideUseLunaScene guideUseLunaScene, Integer num, Long l, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap map, boolean z, C2196101AqT c2196101AqT) {
        String str3;
        String value;
        int i;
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
            guideUseLunaUtils.LJIILL(str, guideUseLunaScene, num, l, c2196401Aqx, map, z, AFLambdaS356S0000000_4.get$arr$(251));
            return;
        }
        if (str == null) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
            return;
        }
        if (c2196101AqT != null && (c2197541Asn3 = c2196101AqT.LJFF) != null && (diversionDialogTechData = c2197541Asn3.LJIJJ) != null) {
            str3 = diversionDialogTechData.a;
        } else {
            str3 = null;
        }
        c2196381Aqv.LJFF = str3;
        if (c2196101AqT == null || (c2197541Asn2 = c2196101AqT.LJFF) == null || (c2196331Aqq = c2197541Asn2.LJIILJJIL) == null || (value = c2196331Aqq.LJ) == null) {
            GuideUseLunaDialogScene.Companion.getClass();
            value = GuideUseLunaDialogScene.COMMENT.getValue();
        }
        c2196381Aqv.LJI = value;
        if (c2196101AqT != null && (c2197541Asn = c2196101AqT.LJFF) != null) {
            i = c2197541Asn.LJIILIIL;
        } else {
            i = 0;
        }
        c2196381Aqv.LJII = Integer.valueOf(i);
        HashMap mapLIZ = C2196091AqS.LIZ(map, c2196101AqT);
        c2196381Aqv.LIZ(GuideUseLunaUtils.LIZIZ);
        GuideUseLunaUtils.LIZ.LJFF(guideUseLunaScene, c2196381Aqv, num, l, str, null, null, null, mapLIZ, null, null, AFLambdaS356S0000000_4.get$arr$(252), z);
    }
}
