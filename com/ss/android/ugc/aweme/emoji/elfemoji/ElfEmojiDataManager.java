package com.ss.android.ugc.aweme.emoji.elfemoji;

import X.C0UUV;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1741020vIX;
import X.C1741600vJT;
import X.C1741610vJU;
import X.C1741620vJV;
import X.C1741860vJt;
import X.C1745020vOz;
import X.C1844710xzm;
import X.C20553215Nv;
import X.InterfaceC1741840vJr;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiConfigSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceHandleResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S0300100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ElfEmojiDataManager {
    public static final LinkedHashMap<Long, ElfEmojiResponse> LIZ = new LinkedHashMap<>();
    public static final LinkedHashMap<Long, Long> LIZIZ = new LinkedHashMap<>();

    public static boolean LJII(Integer num) {
        if (num != null && num.intValue() == 23) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJ(com.bytedance.im.core.model.Conversation r6) throws java.lang.NumberFormatException {
        /*
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r6.getCoreInfo()
            if (r0 == 0) goto L22
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L22
            java.lang.String r0 = "a:elf_sticker_version"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L23
            int r0 = r1.length()
            if (r0 == 0) goto L23
            r0 = 0
        L1d:
            r5 = 0
            if (r0 == 0) goto L25
            return r5
        L22:
            r1 = 0
        L23:
            r0 = 1
            goto L1d
        L25:
            long r5 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L2a
            return r5
        L2a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.em.elfemoji.ElfEmojiDataManager"
            java.lang.String r2 = "getNetElfEmojiVersion"
            java.lang.String r1 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_ELF_EMOJI
            java.lang.String r0 = "getNetElfEmojiVersion NumberFormatException"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager.LJ(com.bytedance.im.core.model.Conversation):long");
    }

    public static ElfEmojiResponse LJFF(long j) {
        LinkedHashMap<Long, ElfEmojiResponse> linkedHashMap = LIZ;
        if (linkedHashMap.containsKey(Long.valueOf(j))) {
            return linkedHashMap.get(Long.valueOf(j));
        }
        ElfEmojiResponse elfEmojiResponseLIZJ = new C1741620vJV().LIZJ(j);
        if (elfEmojiResponseLIZJ != null) {
            LIZIZ(j, elfEmojiResponseLIZJ);
            return elfEmojiResponseLIZJ;
        }
        IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "error! diskResponse is null");
        return null;
    }

    public static boolean LJIIIIZZ(long j) {
        long jLongValue;
        IIMInternalService.Companion.getClass();
        Long lLJJLL = C1844710xzm.LIZ().getExperimentService().LJJLL();
        if (lLJJLL != null) {
            jLongValue = lLJJLL.longValue();
        } else {
            jLongValue = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newDefaultVersion=");
        sb.append(jLongValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (j >= jLongValue && j < 100000) {
            return true;
        }
        return false;
    }

    public static boolean LJI(long j) throws NumberFormatException {
        long jLongValue;
        long jLongValue2;
        long jLJ;
        Integer numLJJLIIIJLJLI;
        Integer numLJJLIIIJLJLI2;
        long jLongValue3;
        Long lLJJLIIIJLLLLLLLZ;
        C0UUV c0uuv = (C0UUV) IMElfEmojiConfigSetting.LIZIZ.getValue();
        if (c0uuv == null || !Intrinsics.areEqual(c0uuv.LIZ(), Boolean.TRUE)) {
            return false;
        }
        ElfEmojiResponse elfEmojiResponseLJFF = LJFF(j);
        if (elfEmojiResponseLJFF != null && (lLJJLIIIJLLLLLLLZ = elfEmojiResponseLJFF.LJJLIIIJLLLLLLLZ()) != null) {
            jLongValue = lLJJLIIIJLLLLLLLZ.longValue();
        } else {
            jLongValue = -1;
        }
        Long l = LIZIZ.get(Long.valueOf(j));
        if (l != null) {
            jLongValue2 = l.longValue();
        } else {
            jLongValue2 = -1;
        }
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (conversationLJI != null) {
            jLJ = LJ(conversationLJI);
        } else {
            jLJ = -1;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheVersion:");
        sb.append(jLongValue2);
        sb.append(", extVersion:");
        sb.append(jLJ);
        sb.append(", localVersion:");
        sb.append(jLongValue);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (elfEmojiResponseLJFF != null && (numLJJLIIIJLJLI2 = elfEmojiResponseLJFF.LJJLIIIJLJLI()) != null && numLJJLIIIJLJLI2.intValue() == 0) {
            if (jLongValue != jLJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("local != extVersion, localVersion=");
                sb2.append(jLongValue);
                sb2.append(", extVersion=");
                sb2.append(jLJ);
                sb2.append(", convShortId:");
                sb2.append(j);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return false;
            }
            if (LJIIIIZZ(jLongValue)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("default emoji cache valid,  localVersion:");
                sb3.append(jLongValue);
                sb3.append(", convShortId:");
                sb3.append(j);
                sb3.append(", settingVersion:");
                IIMInternalService.Companion.getClass();
                Long lLJJLL = C1844710xzm.LIZ().getExperimentService().LJJLL();
                if (lLJJLL != null) {
                    jLongValue3 = lLJJLL.longValue();
                } else {
                    jLongValue3 = 0;
                }
                sb3.append(jLongValue3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                return true;
            }
            if (jLongValue == -1 || jLongValue <= 100000 || jLongValue < jLongValue2) {
                return false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("cache valid, cacheVersion:");
            sb4.append(jLongValue2);
            sb4.append(", extVersion:");
            sb4.append(jLJ);
            sb4.append(", localVersion:");
            sb4.append(jLongValue);
            sb4.append(", convShortId:");
            sb4.append(j);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
            return true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("local cache not valid, renderStatus:");
        if (elfEmojiResponseLJFF != null) {
            numLJJLIIIJLJLI = elfEmojiResponseLJFF.LJJLIIIJLJLI();
        } else {
            numLJJLIIIJLJLI = null;
        }
        sb5.append(numLJJLIIIJLJLI);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
        return false;
    }

    public static void LIZIZ(long j, ElfEmojiResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LIZ.put(Long.valueOf(j), response);
        IIMInternalService.Companion.getClass();
        IImMiscService miscService = C1844710xzm.LIZ().getMiscService();
        if (miscService != null) {
            miscService.forceRefreshActionBar();
        }
    }

    public static void LJIIIZ(String str, boolean z) {
        Long lValueOf;
        if (z) {
            EventBusWrapper.post(new C1741860vJt(10000002L, 2));
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII != null && (lValueOf = Long.valueOf(conversationLJII.getConversationShortId())) != null) {
                LIZ.remove(Long.valueOf(lValueOf.longValue()));
                new C1741620vJV();
                C1741620vJV.LIZ(lValueOf);
                return;
            }
            return;
        }
        EventBusWrapper.post(new C1741860vJt(-1L, 4));
    }

    public static void LIZ(final long j, final long j2, final Function1 function1) {
        final C1741610vJU c1741610vJU = new C1741610vJU(null);
        final C1741600vJT c1741600vJT = new C1741600vJT();
        c1741600vJT.LIZIZ = System.currentTimeMillis();
        EmojiApiUtil.LIZIZ.handleResources(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(j2)).toString(), 1, j, CollectionsKt__CollectionsKt.mutableListOf(23).toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<ResourceHandleResponse, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiNetFetcher$addElfEmojiSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResourceHandleResponse resourceHandleResponse) {
                boolean z;
                int iIntValue;
                int iIntValue2;
                ResourceHandleResponse resourceHandleResponse2 = resourceHandleResponse;
                C1741600vJT c1741600vJT2 = c1741600vJT;
                c1741600vJT2.getClass();
                c1741600vJT2.LIZJ = System.currentTimeMillis();
                boolean z2 = true;
                if (resourceHandleResponse2 != null && resourceHandleResponse2.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                int i = -1;
                if (!z) {
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        if (resourceHandleResponse2 != null) {
                            i = resourceHandleResponse2.status_code;
                        }
                        function12.invoke(Integer.valueOf(i));
                    }
                } else if (resourceHandleResponse2.getReachLimit()) {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f112b01, 0, 12);
                    Function1<Integer, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(Integer.valueOf(resourceHandleResponse2.status_code));
                    }
                } else {
                    C1741610vJU c1741610vJU2 = c1741610vJU;
                    long j3 = j2;
                    Function1<Integer, Unit> function14 = function1;
                    c1741610vJU2.getClass();
                    Map<String, ResourceInfo> resourcesConfig = resourceHandleResponse2.getResourcesConfig();
                    if (resourcesConfig == null) {
                        if (function14 != null) {
                            function14.invoke(Integer.valueOf(resourceHandleResponse2.status_code));
                        }
                    } else {
                        for (Map.Entry<String, ResourceInfo> entry : resourcesConfig.entrySet()) {
                            String key = entry.getKey();
                            ResourceInfo value = entry.getValue();
                            Resources resources = new Resources();
                            resources.setId(Long.parseLong(key));
                            resources.setDescription(value.getDesc());
                            resources.setDisplayName(value.getDisplayName());
                            resources.setIconUrl(value.getIconUrl());
                            Integer stickerType = value.getStickerType();
                            if (stickerType != null) {
                                iIntValue = stickerType.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            resources.setStickerType(iIntValue);
                            Integer emojiCount = value.getEmojiCount();
                            if (emojiCount != null) {
                                iIntValue2 = emojiCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            ArrayList arrayList = new ArrayList();
                            for (int i2 = 0; i2 < iIntValue2; i2++) {
                                Emoji emoji = new Emoji();
                                emoji.setId(i2);
                                emoji.setStickerType(23);
                                arrayList.add(emoji);
                            }
                            resources.setStickerList(arrayList);
                            if (Intrinsics.areEqual(key, String.valueOf(j3))) {
                                PlatformAbility.LIZIZ.getAccount().getCurUser().setElfEmojiStatus(1);
                            }
                            C1741020vIX.LIZ.LIZ(resources);
                            resources.setAdd(true);
                        }
                        if (resourcesConfig.keySet().contains(String.valueOf(j3))) {
                            if (function14 != null) {
                                function14.invoke(Integer.valueOf(resourceHandleResponse2.status_code));
                            }
                        } else if (function14 != null) {
                            function14.invoke(-1);
                        }
                    }
                }
                C1741610vJU c1741610vJU3 = c1741610vJU;
                long j4 = j;
                String str = resourceHandleResponse2.message;
                c1741610vJU3.getClass();
                HashMap mapLIZ = C1741610vJU.LIZ(j4, null, null, str);
                mapLIZ.put(Scene.SCENE_SERVICE, "add_elfemoji");
                C1741600vJT c1741600vJT3 = c1741600vJT;
                if (resourceHandleResponse2.status_code != 0) {
                    z2 = false;
                }
                c1741600vJT3.LIZ(resourceHandleResponse2.message, mapLIZ, z2);
                IMLog2.LJIIJ(IMModuleTag.IM_ELF_EMOJI, "request success!", null);
                return Unit.INSTANCE;
            }
        }, 7), new AConsumerS121S0100000_34(new ALambdaS22S0300100_34(c1741600vJT, (C1741600vJT) function1, (Function1<? super Integer, Unit>) c1741610vJU, (C1741610vJU) j, 0L), 7));
    }

    public static boolean LIZLLL(long j, InterfaceC1741840vJr dataProvider, boolean z) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (LJI(j) && !z) {
            LinkedHashMap<Long, ElfEmojiResponse> linkedHashMap = LIZ;
            if (linkedHashMap.containsKey(Long.valueOf(j))) {
                ElfEmojiResponse elfEmojiResponse = linkedHashMap.get(Long.valueOf(j));
                Intrinsics.checkNotNull(elfEmojiResponse);
                dataProvider.LIZIZ(elfEmojiResponse);
                return true;
            }
            ElfEmojiResponse elfEmojiResponseLIZJ = new C1741620vJV().LIZJ(j);
            if (elfEmojiResponseLIZJ != null) {
                dataProvider.LIZIZ(elfEmojiResponseLIZJ);
                LIZIZ(j, elfEmojiResponseLIZJ);
                return true;
            }
            dataProvider.LIZJ(2, j, "disk cache is null");
            return false;
        }
        dataProvider.LIZJ(2, j, "version invalid! cache invalid");
        return false;
    }

    public static void LIZJ(String str, Boolean bool, Boolean bool2, final Function1 function1) {
        if (!IMElfEmojiConfigSetting.LIZ()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (str != null && PlatformAbility.LIZIZ.getAccount().getCurUser().elfEmojiStatus == 1) {
            if (!Intrinsics.areEqual(bool, Boolean.TRUE) && !Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                C20553215Nv.LIZIZ.LJJIJLIJ(str, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager$emojiTabCanShowElfEmoji$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool3) {
                        boolean zBooleanValue = bool3.booleanValue();
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            } else {
                function1.invoke(Boolean.FALSE);
                return;
            }
        }
        function1.invoke(Boolean.FALSE);
    }
}
