package com.ss.android.ugc.aweme.im.service;

import X.C15LP;
import X.C1919220zvx;
import X.C20553215Nv;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.ab.GuideMayaReverseSetting;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMGuideToMayaServiceImpl implements IIMGuideToMayaService {
    public static volatile IMGuideToMayaServiceImpl LIZ;

    public static IMGuideToMayaServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (IMGuideToMayaServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMGuideToMayaServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final void LIZJ() {
        DefaultFlavorService.LIZIZ().LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final void agreePrivacyPolicy() {
        DefaultFlavorService.LIZIZ().LJJJJJL();
    }

    public static IIMGuideToMayaService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMGuideToMayaService.class, false);
        if (serviceFromMap != null) {
            return (IIMGuideToMayaService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final boolean LIZIZ() {
        GuideMayaHelper.LIZ.getClass();
        boolean z = GuideMayaHelper.LJ;
        GuideMayaHelper.LJ = true;
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAsyncHandleUri: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final void LIZ(Uri uri) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        GuideMayaHelper.LIZ.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deeplink > uri: ");
        sb.append(uri);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Lazy lazy = GuideMayaReverseSetting.LIZIZ;
        if (Intrinsics.areEqual(((C1919220zvx) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            IMLog2.LJIIJ(iMModuleTag, "deeplink > guide reverse, skip", null);
            GuideMayaHelper.LJI("failed", "deeplink", null, "global_reverse");
            return;
        }
        C15LP c15lpLJIIIIZZ = GuideMayaHelper.LJIIIIZZ(uri, "deeplink");
        GuideMayaHelper.LJI("start", "deeplink", c15lpLJIIIIZZ.LJFF(), null);
        String strLJFF = c15lpLJIIIIZZ.LJFF();
        String[] strArrLIZIZ = ((C1919220zvx) lazy.getValue()).LIZIZ();
        if (strArrLIZIZ != null && ArraysKt___ArraysKt.contains(strArrLIZIZ, strLJFF)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deeplink > guide reverse: ");
            sb2.append(c15lpLJIIIIZZ.LJFF());
            sb2.append(", skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            GuideMayaHelper.LJI("failed", "deeplink", c15lpLJIIIIZZ.LJFF(), "source_reverse");
            return;
        }
        if (Intrinsics.areEqual(c15lpLJIIIIZZ.LJI(), "")) {
            IMLog2.LJIIJ(iMModuleTag, "deeplink > target uid is empty, skip", null);
            GuideMayaHelper.LJI("failed", "deeplink", c15lpLJIIIIZZ.LJFF(), "non_target_uid");
            return;
        }
        if (Intrinsics.areEqual(c15lpLJIIIIZZ.LIZIZ(), "")) {
            IMLog2.LJIIJ(iMModuleTag, "deeplink > from app id is empty, skip", null);
            GuideMayaHelper.LJI("failed", "deeplink", c15lpLJIIIIZZ.LJFF(), "non_from_appid");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("deeplink > source : ");
        sb3.append(c15lpLJIIIIZZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        GuideMayaHelper.LIZJ = false;
        GuideMayaHelper.LJII(c15lpLJIIIIZZ.LJFF(), c15lpLJIIIIZZ.LIZIZ(), c15lpLJIIIIZZ.LIZLLL(), Intrinsics.areEqual(PlatformAbility.LIZIZ.getAccount().getCurUserId(), c15lpLJIIIIZZ.LJI()));
        GuideMayaHelper.LIZJ("deeplink", c15lpLJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final boolean LJ(String schema) throws NumberFormatException {
        String strLJFF;
        String strLJFF2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        GuideMayaHelper.LIZ.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zlink > schema: ");
        sb.append(schema);
        String strLJFF3 = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Uri uri = Uri.parse(schema);
        if (!Intrinsics.areEqual(uri.getHost(), "guide_to_duoshan")) {
            IMLog2.LJIIJ(iMModuleTag, "zlink > not guide maya host, skip", null);
            return false;
        }
        Lazy lazy = GuideMayaReverseSetting.LIZIZ;
        if (Intrinsics.areEqual(((C1919220zvx) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            IMLog2.LJIIJ(iMModuleTag, "zlink > guide reverse, skip", null);
            GuideMayaHelper.LJI("failed", "zlink", null, "global_reverse");
            return true;
        }
        if (GuideMayaHelper.LIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("zlink > ");
            C15LP c15lp = GuideMayaHelper.LIZIZ;
            if (c15lp != null) {
                strLIZ = c15lp.LIZ();
            } else {
                strLIZ = null;
            }
            sb2.append(strLIZ);
            sb2.append(" has handle guide maya, skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return true;
        }
        Intrinsics.checkNotNull(uri);
        C15LP c15lpLJIIIIZZ = GuideMayaHelper.LJIIIIZZ(uri, "zlink");
        GuideMayaHelper.LIZIZ = c15lpLJIIIIZZ;
        GuideMayaHelper.LJI("start", "zlink", c15lpLJIIIIZZ.LJFF(), null);
        C15LP c15lp2 = GuideMayaHelper.LIZIZ;
        if (c15lp2 != null) {
            strLJFF = c15lp2.LJFF();
        } else {
            strLJFF = null;
        }
        String[] strArrLIZIZ = ((C1919220zvx) lazy.getValue()).LIZIZ();
        if (strArrLIZIZ != null && ArraysKt___ArraysKt.contains(strArrLIZIZ, strLJFF)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("zlink > guide reverse: ");
            C15LP c15lp3 = GuideMayaHelper.LIZIZ;
            if (c15lp3 != null) {
                strLJFF2 = c15lp3.LJFF();
            } else {
                strLJFF2 = null;
            }
            sb3.append(strLJFF2);
            sb3.append(", skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            C15LP c15lp4 = GuideMayaHelper.LIZIZ;
            if (c15lp4 != null) {
                strLJFF3 = c15lp4.LJFF();
            }
            GuideMayaHelper.LJI("failed", "zlink", strLJFF3, "source_reverse");
            return true;
        }
        GuideMayaHelper.LIZIZ("zlink");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService
    public final void LIZLLL(String str, String str2, String str3) {
        C20553215Nv.LIZIZ.LJIIIZ().LJFF(str, str2, str3);
    }
}
