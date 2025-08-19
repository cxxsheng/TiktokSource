package com.ss.android.ugc.aweme.im.service.service;

import X.C1735050v8u;
import X.C19445210vf;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public interface ILightInteractionService {
    public static final C19445210vf LIZ = C19445210vf.LIZ;

    EntryLightInteractionConf LIZ(String str, String str2, String str3, boolean z);

    String LIZIZ(EntryLightInteractionConf entryLightInteractionConf);

    void LIZJ(C1735050v8u c1735050v8u);

    boolean LIZLLL(String str, String str2);

    void LJ(String str, String str2, boolean z);

    String LJFF(EntryLightInteractionConf entryLightInteractionConf);

    IBusinessData LJI(IMUser iMUser);

    boolean LJII(String str, String str2);

    EntryLightInteractionConf LJIIIIZZ(String str, String str2);

    CharSequence LJIIIZ(EntryLightInteractionConf entryLightInteractionConf, int i);

    /* renamed from: com.ss.android.ugc.aweme.im.service.service.ILightInteractionService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static boolean isSupportScene(String scene) {
            ILightInteractionService.LIZ.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            switch (scene.hashCode()) {
                case 217782876:
                    if (!scene.equals("video_scan_list")) {
                        return false;
                    }
                    return true;
                case 1286759589:
                    if (!scene.equals("profile_visitor_list")) {
                        return false;
                    }
                    return true;
                case 1287012024:
                    if (!scene.equals("video_favourite_list")) {
                        return false;
                    }
                    return true;
                case 1879429506:
                    if (!scene.equals("video_like_list")) {
                        return false;
                    }
                    return true;
                default:
                    return false;
            }
        }
    }
}
