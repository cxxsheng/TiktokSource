package com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories;

import X.AbstractC1851800yBD;
import X.C0JZ5;
import X.C1388950m8g;
import X.C1388960m8h;
import X.C1388990m8k;
import X.C1389070m8s;
import X.C16ET;
import X.C1726060uuP;
import X.C1754050vdY;
import X.C1851420yAb;
import X.InterfaceC1851930yBQ;
import com.aweme.im.platform.host.model.memories.IMMemoriesThemeVideoServerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.ab.FlashbackSpecificMemoryShow;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ExtraStruct;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.FlashbackSubtype;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.message2.settings.SettingsFlashbackMoveBackShowCount;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS79S1000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FlashbackIconType extends AbstractC1851800yBD implements InterfaceC1851930yBQ {
    public static final FlashbackIconType LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static final AtomicBoolean LJFF;
    public static final FlashbackIconType LJI;

    @Override // X.AbstractC1851800yBD
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1851800yBD
    public final String LJIIIIZZ(int i, String str) {
        return str;
    }

    @Override // X.AbstractC1851800yBD
    public final String LJIIIZ() {
        return "flash_back";
    }

    @Override // X.AbstractC1851800yBD
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIILIIL(C1851420yAb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.AbstractC1851800yBD
    public final InterfaceC1851930yBQ LJI() {
        return LJI;
    }

    @Override // X.AbstractC1851800yBD
    public final int LJII() {
        return TopWindowType.PastMemory.getType();
    }

    static {
        FlashbackIconType flashbackIconType = new FlashbackIconType();
        LIZJ = flashbackIconType;
        LJFF = new AtomicBoolean();
        LJI = flashbackIconType;
    }

    @Override // X.InterfaceC1851930yBQ
    public final void LIZJ(IconInfo iconInfo) {
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_flashback_entrance", C1388950m8g.LIZ(iconInfo).builder(), "com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType", "com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType", "onIconLongPress", "(Lcom/ss/android/ugc/aweme/im/sdk/relations/core/onlinelist/model/IconInfo;)V", "0");
    }

    @Override // X.InterfaceC1851930yBQ
    public final void LIZ(IconInfo iconInfo) {
        IMemoriesService iMemoriesServiceLIZIZ;
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        LJIILL(iconInfo, true);
        if (C1388990m8k.LIZIZ(iconInfo) == FlashbackSubtype.PROMOTE && (iMemoriesServiceLIZIZ = C0JZ5.LIZIZ()) != null) {
            C1754050vdY.LJ().LJLLJ(TopWindowType.PastMemory.getType(), IMemoriesService.DefaultImpls.getMemoryVersion$default(iMemoriesServiceLIZIZ, null, 1, null));
        }
    }

    @Override // X.AbstractC1851800yBD
    public final void LIZLLL(C1389070m8s params) {
        Map<String, String> mapLJIIJ;
        String str;
        ExtraStruct extraStructLJIIJJI;
        List<IMMemoriesThemeVideoServerInfo> themeVideoInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
        c16etLIZ.LJFF = "smart_router";
        IconInfo iconInfo = params.LIZ;
        if (iconInfo != null && (extraStructLJIIJJI = iconInfo.LJIIJJI()) != null && (themeVideoInfo = extraStructLJIIJJI.getThemeVideoInfo()) != null && !themeVideoInfo.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(themeVideoInfo, 10));
            for (Object obj : themeVideoInfo) {
                GsonUtil.LIZ.getClass();
                arrayList.add(GsonProtectorUtils.toJson(GsonUtil.LIZJ(), obj));
            }
            c16etLIZ.LIZJ.putExtra("topic_list", (String[]) arrayList.toArray(new String[0]));
        }
        IconInfo iconInfo2 = params.LIZ;
        if (iconInfo2 != null && (mapLJIIJ = iconInfo2.LJIIJ()) != null && (str = mapLJIIJ.get("past_memory_mob_title")) != null) {
            c16etLIZ.LJ("past_memory_mob_title", str);
        }
        c16etLIZ.LIZIZ();
    }

    @Override // X.InterfaceC1851930yBQ
    public final void LIZIZ(IconInfo iconInfo) {
        PastMemoryType pastMemoryType;
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        String strLJIJ = iconInfo.LJIJ();
        if (strLJIJ != null) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS79S1000000_28(strLJIJ, 3));
        }
        LJIILL(iconInfo, false);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        int iLJJI = iconInfo.LJJI();
        String strValueOf = String.valueOf(iconInfo.LJJIFFI());
        int iIntValue = ((Number) SettingsFlashbackMoveBackShowCount.LIZ.getValue()).intValue();
        int iLJIILL = c1754050vdYLJ.LJIILL(iLJJI, strValueOf);
        if (iLJIILL < iIntValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(iLJJI));
            sb.append(strValueOf);
            sb.append("key_flashback_daily_show_count");
            c1754050vdYLJ.LIZ.storeString(StringBuilderCache.release(sb), String.format("%d:%d", Integer.valueOf(Calendar.getInstance().get(6)), Integer.valueOf(iLJIILL + 1)));
        }
        if (((Boolean) FlashbackSpecificMemoryShow.LIZ.getValue()).booleanValue()) {
            FlashbackSubtype flashbackSubtypeLIZIZ = C1388990m8k.LIZIZ(iconInfo);
            FlashbackSubtype flashbackSubtype = FlashbackSubtype.SPECIFIC_MEMORY;
            if (flashbackSubtypeLIZIZ == flashbackSubtype) {
                IMemoriesService.DefaultImpls.pastMemoryShowRecord$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService(), flashbackSubtype.getSubtype(), 4, iconInfo.LJJIFFI(), null, 8, null);
            }
        }
        FlashbackSubtype flashbackSubtypeLIZIZ2 = C1388990m8k.LIZIZ(iconInfo);
        if (flashbackSubtypeLIZIZ2 != null) {
            int i = C1388960m8h.LIZ[flashbackSubtypeLIZIZ2.ordinal()];
            if (i != 2) {
                if (i != 5) {
                    if (i == 6) {
                        pastMemoryType = PastMemoryType.PastMemorySubType_THEME_STORY;
                    } else {
                        return;
                    }
                } else {
                    pastMemoryType = PastMemoryType.PastMemorySubType_MILESTONE;
                }
            } else {
                pastMemoryType = PastMemoryType.PastMemorySubType_ANNIVERASARY;
            }
            if (pastMemoryType != null) {
                IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(iconInfo, pastMemoryType, 142));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:246:0x014a, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03a9 A[PHI: r2
      0x03a9: PHI (r2v11 com.ss.android.ugc.aweme.services.social.memories.sharememories.Result) = 
      (r2v14 com.ss.android.ugc.aweme.services.social.memories.sharememories.Result)
      (r2v17 com.ss.android.ugc.aweme.services.social.memories.sharememories.Result)
     binds: [B:121:0x03a7, B:77:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0430 A[PHI: r1
      0x0430: PHI (r1v4 com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo) = 
      (r1v9 com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo)
      (r1v10 com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo)
      (r1v10 com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo)
      (r1v10 com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo)
     binds: [B:143:0x0426, B:200:0x0586, B:202:0x058c, B:121:0x03a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0548 A[PHI: r0
      0x0548: PHI (r0v24 java.lang.String) = (r0v23 java.lang.String), (r0v60 java.lang.String) binds: [B:149:0x0481, B:151:0x0487] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0582  */
    @Override // X.AbstractC1851800yBD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r19) {
        /*
            Method dump skipped, instructions count: 1526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType.LJ(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo):void");
    }

    public static void LJIILL(IconInfo iconInfo, boolean z) {
        String str;
        EventMapBuilder eventMapBuilderLIZ = C1388950m8g.LIZ(iconInfo);
        if (z) {
            str = "flashback_entrance_click";
        } else {
            str = "flashback_entrance_show";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType", "com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType", "mobShowOrClick", "(Lcom/ss/android/ugc/aweme/im/sdk/relations/core/onlinelist/model/IconInfo;Z)V", "0");
    }
}
