package com.ss.android.ugc.aweme.im.sdk.csbbox;

import X.AbstractC1861480yQp;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1859830yOA;
import X.C1859880yOF;
import X.C1859930yOK;
import X.C1859940yOL;
import X.C1866710yZG;
import X.C20433614qh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import com.bytedance.im.core.model.csbbox.CSBMessageMeta;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.ICSBBoxService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CSBBoxServiceImpl implements ICSBBoxService {
    public static volatile CSBBoxServiceImpl LIZ;

    public static CSBBoxServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CSBBoxServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CSBBoxServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final boolean enableCSBConversationBox() {
        return IMCSBBoxExp.isEnable();
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void markReadAllCSBConversation() {
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        C1859940yOL.LIZ().getClass();
        C20433614qh.LIZIZ(C1859930yOK.LIZJ).markReadAllCSBConversation();
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void updateCSBConversations(List<CSBConversationMeta> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        C1859940yOL.LIZ().getClass();
        C20433614qh.LIZIZ(C1859930yOK.LIZJ).updateCSBConversations(conversations);
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void updateCSBBoxPinStatus(boolean z) {
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        BizStickTopCommonAbility.LJ("pigeon_csb", z);
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("csb_box");
        if (abstractC1861480yQpLJII != null) {
            ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
            int i = 0;
            if (BizStickTopCommonAbility.LIZIZ("pigeon_csb", false)) {
                i = 50;
            }
            abstractC1861480yQpLJII.i = i;
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("CSBBoxServiceImpl_updateCSBBoxPinStatus", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void deleteCSBConversation(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        C1859940yOL.LIZ().getClass();
        C20433614qh.LIZIZ(C1859930yOK.LIZJ).deleteCSBConversation(conversationId, j);
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void ecomLifeCycleChange(String scene, Long l) {
        Long lValueOf;
        long jLongValue;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!IMCSBBoxExp.getClickClearRead()) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
        pairArr[1] = TuplesKt.to("lastUnreadTime", l);
        IMKevaConfig.Companion.getClass();
        pairArr[2] = TuplesKt.to("lastClearCSBBoxUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()));
        CSBBox cSBBoxLIZ = C1859940yOL.LIZ().LIZ();
        if (cSBBoxLIZ != null) {
            lValueOf = Long.valueOf(cSBBoxLIZ.LJFF());
        } else {
            lValueOf = null;
        }
        pairArr[3] = TuplesKt.to("boxLastUnreadTime", lValueOf);
        IMLog2.LJIIJ(iMModuleTag, "ecom page lifecycle change", MapsKt__MapsKt.mapOf(pairArr));
        long lastClearCSBBoxUnreadTime = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        long lastClearCSBBoxUnreadTime2 = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
        long jLJFF = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        iMKevaConfigLIZ.setLastClearCSBBoxUnreadTime(Math.max(lastClearCSBBoxUnreadTime2, jLongValue));
        IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
        long lastClearCSBBoxUnreadTime3 = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
        CSBBox cSBBoxLIZ2 = C1859940yOL.LIZ().LIZ();
        if (cSBBoxLIZ2 != null) {
            jLJFF = cSBBoxLIZ2.LJFF();
        }
        iMKevaConfigLIZ2.setLastClearCSBBoxUnreadTime(Math.max(lastClearCSBBoxUnreadTime3, jLJFF));
        if (lastClearCSBBoxUnreadTime != C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()) {
            IMLog2.LJIIJ(iMModuleTag, "ecom page lifecycle change, need check and clear dot", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()))));
            C1859880yOF.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void syncCSBConversations(List<CSBConversationMeta> conversations, int i) {
        long jLJFF;
        Long lValueOf;
        Long lValueOf2;
        long j;
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        if (IMCSBBoxExp.getClickClearRead()) {
            IMKevaConfig.Companion.getClass();
            long lastClearCSBBoxUnreadTime = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            long lastClearCSBBoxUnreadTime2 = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
            CSBBox cSBBoxLIZ = C1859940yOL.LIZ().LIZ();
            if (cSBBoxLIZ != null) {
                jLJFF = cSBBoxLIZ.LJFF();
            } else {
                jLJFF = 0;
            }
            iMKevaConfigLIZ.setLastClearCSBBoxUnreadTime(Math.max(lastClearCSBBoxUnreadTime2, jLJFF));
            IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("source", "syncCSBConversations");
            char c = 1;
            pairArr[1] = TuplesKt.to("lastUnreadTime", Long.valueOf(lastClearCSBBoxUnreadTime));
            CSBBox cSBBoxLIZ2 = C1859940yOL.LIZ().LIZ();
            if (cSBBoxLIZ2 != null) {
                lValueOf = Long.valueOf(cSBBoxLIZ2.LJFF());
            } else {
                lValueOf = null;
            }
            pairArr[2] = TuplesKt.to("boxLastUnreadTime", lValueOf);
            IMLog2.LJIIJ(iMModuleTag, "sync last unread time from ecom", MapsKt__MapsKt.mapOf(pairArr));
            for (CSBConversationMeta cSBConversationMeta : conversations) {
                if (cSBConversationMeta.LIZLLL < cSBConversationMeta.LIZJ && cSBConversationMeta.LJ == cSBConversationMeta.LJFF) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.CSBBox;
                    Pair[] pairArr2 = new Pair[2];
                    pairArr2[0] = TuplesKt.to("source", "syncCSBConversations");
                    CSBMessageMeta cSBMessageMeta = cSBConversationMeta.LJII;
                    if (cSBMessageMeta != null) {
                        lValueOf2 = Long.valueOf(cSBMessageMeta.LIZIZ);
                    } else {
                        lValueOf2 = null;
                    }
                    pairArr2[c] = TuplesKt.to("msgCreateTime", lValueOf2);
                    IMLog2.LJIIJ(iMModuleTag2, "sync last unread time, has unread", MapsKt__MapsKt.mapOf(pairArr2));
                    IMKevaConfig.Companion.getClass();
                    IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
                    long lastClearCSBBoxUnreadTime3 = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
                    CSBMessageMeta cSBMessageMeta2 = cSBConversationMeta.LJII;
                    if (cSBMessageMeta2 != null) {
                        j = cSBMessageMeta2.LIZIZ;
                    } else {
                        j = 0;
                    }
                    iMKevaConfigLIZ2.setLastClearCSBBoxUnreadTime(Math.max(lastClearCSBBoxUnreadTime3, j));
                }
                c = 1;
            }
            IMKevaConfig.Companion.getClass();
            if (lastClearCSBBoxUnreadTime != C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()) {
                IMModuleTag iMModuleTag3 = IMModuleTag.CSBBox;
                Pair[] pairArr3 = new Pair[2];
                pairArr3[0] = TuplesKt.to("source", "syncCSBConversations");
                pairArr3[c] = TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()));
                IMLog2.LJIIJ(iMModuleTag3, "sync last unread time from ecom, need check and clear dot", MapsKt__MapsKt.mapOf(pairArr3));
                C1859880yOF.LIZ();
            }
        }
        C1859940yOL.LIZ().getClass();
        C20433614qh.LIZIZ(C1859930yOK.LIZJ).syncCSBConversations(conversations, i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void syncCSBCUnreadCount(int i, String scene, int i2) {
        boolean zLIZIZ;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!IMCSBBoxExp.isEnable()) {
            return;
        }
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("csb_box");
        if (abstractC1861480yQpLJII != null && (abstractC1861480yQpLJII instanceof CSBBoxSessionInteract)) {
            boolean z2 = DemoteExpiredSessionHelper.LIZIZ;
            zLIZIZ = DemoteExpiredSessionHelper.LIZIZ(((CSBBoxSessionInteract) abstractC1861480yQpLJII).l.LJ());
        } else {
            zLIZIZ = false;
        }
        if (Intrinsics.areEqual(scene, "enter")) {
            IMKevaConfig.Companion.getClass();
            if (!C1750190vXK.LIZ().getHasMobCSbBoxSceneEnter()) {
                C1750190vXK.LIZ().setHasMobCSbBoxSceneEnter(true);
                z = true;
            }
            z = false;
        } else {
            if (Intrinsics.areEqual(scene, "list")) {
                IMKevaConfig.Companion.getClass();
                if (!C1750190vXK.LIZ().getHasMobCSbBoxSceneList()) {
                    C1750190vXK.LIZ().setHasMobCSbBoxSceneList(true);
                    z = true;
                }
            }
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncCSBCUnreadCount scene:");
        sb.append(scene);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), MapsKt__MapsKt.mapOf(TuplesKt.to("boxCount", Integer.valueOf(C1859880yOF.LIZJ())), TuplesKt.to("listCount", Integer.valueOf(i)), TuplesKt.to("demotion", Boolean.valueOf(zLIZIZ)), TuplesKt.to("isFirstMob", Boolean.valueOf(z)), TuplesKt.to("steadyState", Integer.valueOf(i2))));
        int iCompare = Intrinsics.compare(C1859880yOF.LIZJ(), i);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("first_mob", str);
        if (!zLIZIZ) {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("demotion", str2);
        c1849320y7D.LJJIFFI("count_compare", String.valueOf(iCompare));
        c1849320y7D.LJJIFFI("steady_state", String.valueOf(i2));
        C1866710yZG.LJFF("csb_box_unread_count", c1849320y7D.builder());
    }
}
