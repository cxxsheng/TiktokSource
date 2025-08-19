package com.ss.android.ugc.aweme.miniluna.util;

import X.C12Y1;
import X.C2191661AjJ;
import X.C2192401AkV;
import X.C2196031AqM;
import X.C2196041AqN;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.dsp.common.utils.LunaUserStatus;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.settings.IDspMusicSettings;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS29S0410000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class DiversionEntranceUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, java.lang.String] */
    @JvmStatic
    public static final C12Y1 LIZ(DiversionEntranceParam diversionEntranceParam, DiversionBottomBarAction action, boolean z, boolean z2) {
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene;
        String str;
        T t2;
        T t3;
        Boolean bool;
        int i;
        T t4;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene2;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene3;
        Intrinsics.checkNotNullParameter(action, "action");
        IDspMusicSettings iDspMusicSettingsLJIIJ = DspMusicSettings.LJIIJ();
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene4 = null;
        if (diversionEntranceParam != null) {
            showFeedDiversionBottomBarScene = diversionEntranceParam.d;
        } else {
            showFeedDiversionBottomBarScene = null;
        }
        C2196041AqN c2196041AqNLIZJ = iDspMusicSettingsLJIIJ.LIZJ(showFeedDiversionBottomBarScene);
        if (c2196041AqNLIZJ != null) {
            if (action == DiversionBottomBarAction.UserInfoArrived) {
                return null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = c2196041AqNLIZJ.LJI();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = c2196041AqNLIZJ.LIZJ();
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef3.element = c2196041AqNLIZJ.LJII();
            objectRef4.element = c2196041AqNLIZJ.LIZLLL();
            if (diversionEntranceParam != null) {
                showFeedDiversionBottomBarScene2 = diversionEntranceParam.d;
            } else {
                showFeedDiversionBottomBarScene2 = null;
            }
            if (showFeedDiversionBottomBarScene2 != ShowFeedDiversionBottomBarScene.RECOMMEND) {
                if (diversionEntranceParam != null) {
                    showFeedDiversionBottomBarScene3 = diversionEntranceParam.d;
                } else {
                    showFeedDiversionBottomBarScene3 = null;
                }
                if (showFeedDiversionBottomBarScene3 != ShowFeedDiversionBottomBarScene.DAILY_PLAYLIST) {
                    if (diversionEntranceParam != null) {
                        showFeedDiversionBottomBarScene4 = diversionEntranceParam.d;
                    }
                    if (showFeedDiversionBottomBarScene4 != ShowFeedDiversionBottomBarScene.FEED_SOCIAL_RELATION_PLAYLIST) {
                        C2192401AkV.LIZ(new ALambdaS29S0410000_46(z2, (boolean) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<String>) objectRef4, (Ref.ObjectRef<String>) objectRef3, (Ref.ObjectRef<String>) 0), null);
                    }
                }
            }
            if (action != DiversionBottomBarAction.MusicChange && action != DiversionBottomBarAction.VipStatusChanged) {
                return new C12Y1((String) objectRef.element, (String) objectRef2.element, (String) objectRef3.element, (String) objectRef4.element);
            }
            objectRef.element = c2196041AqNLIZJ.LJ();
            objectRef2.element = c2196041AqNLIZJ.LIZ();
            objectRef3.element = c2196041AqNLIZJ.LJFF();
            ?? LIZIZ = c2196041AqNLIZJ.LIZIZ();
            objectRef4.element = LIZIZ;
            return new C12Y1((String) objectRef.element, (String) objectRef2.element, (String) objectRef3.element, LIZIZ);
        }
        Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        objectRef5.element = "打开汽水听完整版";
        String str2 = "去听完整版";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "下载汽水听完整版";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str = "去听完整版";
        } else {
            str = "去汽水听完整版";
        }
        Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t2 = "下载听完整版";
        } else {
            DownloadComplianceKeysButtonTextChange.LIZIZ();
            t2 = "去听完整版";
        }
        objectRef6.element = t2;
        Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t3 = "下载听完整版";
        } else {
            DownloadComplianceKeysButtonTextChange.LIZIZ();
            t3 = str2;
        }
        objectRef7.element = t3;
        boolean z3 = false;
        if ((action == DiversionBottomBarAction.Init || action == DiversionBottomBarAction.FirstMusicArrived) && (bool = (Boolean) C2192401AkV.LIZ(AFLambdaS344S0000000_46.get$arr$(382), null)) != null && bool.booleanValue()) {
            z3 = true;
        }
        if ((!z || z3) && z2) {
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            Lazy<VipRefresher> lazy = VipRefresher.f;
            LunaUserStatus lunaUserStatusLJFF = C2191661AjJ.LIZ().LJFF();
            if (lunaUserStatusLJFF == null) {
                i = -1;
            } else {
                i = C2196031AqM.LIZ[lunaUserStatusLJFF.ordinal()];
            }
            if (i != 1) {
                t4 = str;
                if (i == 2) {
                    if (C2191661AjJ.LIZ().LJIIIIZZ()) {
                        objectRef7.element = "去听高清音质版";
                        t4 = "去汽水内体验高清音质版 ";
                    } else {
                        objectRef7.element = "仅试听，去听完整版";
                        t4 = "VIP歌曲仅支持试听，打开汽水听";
                    }
                }
            } else {
                objectRef7.element = "仅试听，去听完整版";
                t4 = "歌曲仅支持试听，去汽水听完整版 ";
            }
            objectRef8.element = t4;
            C2192401AkV.LIZ(new ALambdaS29S0410000_46(z2, (boolean) objectRef8, (Ref.ObjectRef<String>) objectRef5, (Ref.ObjectRef<String>) objectRef7, (Ref.ObjectRef<String>) objectRef6, (Ref.ObjectRef<String>) 1), null);
            return new C12Y1((String) objectRef5.element, (String) objectRef8.element, (String) objectRef6.element, (String) objectRef7.element);
        }
        return new C12Y1((String) objectRef5.element, str, (String) objectRef6.element, (String) objectRef7.element);
    }
}
