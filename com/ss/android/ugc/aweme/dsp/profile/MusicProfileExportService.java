package com.ss.android.ugc.aweme.dsp.profile;

import X.C2196101AqT;
import X.C2197551Aso;
import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicProfileExportService implements IMusicProfileExportService {
    public static volatile MusicProfileExportService LIZ;

    public static MusicProfileExportService LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicProfileExportService.class) {
                if (LIZ == null) {
                    LIZ = new MusicProfileExportService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1AnJ, com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams] */
    public static void LIZJ(String str, String str2, String str3, GuideUseLunaScene guideUseLunaScene, boolean z, C2196101AqT c2196101AqT) {
        String str4;
        C2197551Aso c2197551Aso;
        DiversionDialogTechData diversionDialogTechData;
        HashMap map = new HashMap();
        map.put("user_type", str2);
        map.put("guide_version", "200");
        if (c2196101AqT != null && (c2197551Aso = c2196101AqT.LJI) != null && (diversionDialogTechData = c2197551Aso.LJIILIIL) != null) {
            str4 = diversionDialogTechData.a;
        } else {
            str4 = null;
        }
        GuideUseLunaDialogScene.Companion.getClass();
        ?? r1 = new BaseLunaLaunchLogParams(str3, str, str4, GuideUseLunaDialogScene.ARTIST.getValue(), 0) { // from class: X.1AnJ
            public final String LIZLLL;
            public final String LJ;
            public final String LJFF;
            public final String LJI;
            public final Integer LJII;
            public String LJIIIIZZ;

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final String LIZJ() {
                return this.LJIIIIZZ;
            }

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final String LJ() {
                return this.LJI;
            }

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final Integer LJFF() {
                return this.LJII;
            }

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final String LJI() {
                return this.LJFF;
            }

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final HashMap<String, String> LJIIIIZZ() throws JSONException {
                HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
                mapLJIIIIZZ.put("to_user_id", this.LIZLLL);
                mapLJIIIIZZ.put("artist_id", this.LJ);
                return mapLJIIIIZZ;
            }

            @Override // com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams
            public final void LJII(String str5) {
                this.LJIIIIZZ = str5;
            }

            {
                Intrinsics.checkNotNullParameter(str3, "toUserId");
                Intrinsics.checkNotNullParameter(str, "artistId");
                this.LIZLLL = str3;
                this.LJ = str;
                this.LJFF = str4;
                this.LJI = str;
                this.LJII = num;
                this.LJIIIIZZ = null;
            }
        };
        r1.LIZ(GuideUseLunaUtils.LIZIZ);
        GuideUseLunaUtils.LJIIIIZZ(str, str3, guideUseLunaScene, r1, map, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02af  */
    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileExportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r42, final com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r43, final com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r44, final java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.Integer r49, java.util.List r50, java.lang.String r51, java.lang.String r52, com.ss.android.ugc.aweme.feed.model.Aweme r53, final com.ss.android.ugc.aweme.profile.model.User r54, android.view.View.OnClickListener r55, android.view.View.OnClickListener r56) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.profile.MusicProfileExportService.LIZ(android.content.Context, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.util.List, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, android.view.View$OnClickListener, android.view.View$OnClickListener):void");
    }
}
