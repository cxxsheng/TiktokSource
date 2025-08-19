package com.ss.android.ugc.aweme.im.business.chat.root.strategy;

import X.C1720080ukl;
import X.C1724200urP;
import X.C1730070v0s;
import X.C1730100v0v;
import X.C1735790vA6;
import X.C1737240vCR;
import X.C1740710vI2;
import X.C1746350vR8;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1865490yXI;
import X.C1866710yZG;
import X.C20437814rN;
import X.C559630LqQ;
import X.C835690Wjc;
import X.C967770bBM;
import X.InterfaceC1237800iCt;
import X.InterfaceC1865560yXP;
import X.InterfaceC559030LpS;
import Y.ACallableS2S3100000_34;
import Y.ACallableS421S0100000_34;
import Y.ACallableS8S2000000_34;
import Y.AConsumerS121S0100000_34;
import bolts.Task;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.AudioEmojiResource;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.ImAIEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMFixChatRoomTopAnrExp;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.abtest.ImEnterPriseGuestActionBarExp;
import com.ss.android.ugc.aweme.im.abtest.StrategyConfigDataParcelOpt;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveRouteSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbMemoryCacheOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSharePanelListRefactorExp;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.EntryLightInteractionListConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FlameAchieveConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.IconConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ImAnimateEmojiResource;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.InteractiveResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.PopupConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SkyLightGroupSort;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyTreeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.VoiceEmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ABAddMateBannerExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS59S0100100_34;
import kotlin.jvm.internal.ALambdaS9S0110100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StrategyConfigManager implements InterfaceC1865560yXP {
    public static final StrategyConfigManager a = new StrategyConfigManager();
    public static Disposable b;
    public static volatile boolean c;
    public static StrategyConfigData d;
    public static final List<String> e;

    public static Function0 LJIJ() {
        return AFLambdaS332S0000000_34.get$arr$(414);
    }

    public final void LJIILJJIL() {
        final AFLambdaS332S0000000_34 aFLambdaS332S0000000_34 = AFLambdaS332S0000000_34.get$arr$(414);
        if (IMOptSubThreadExperiment.INSTANCE.optOtherLogic()) {
            PlatformAbility.LIZIZ.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0vUF
                @Override // X.InterfaceC1237800iCt
                public final TriggerTypeStub triggerType() {
                    return TriggerTypeStub.TASK_BOOT_FINISH;
                }

                @Override // X.InterfaceC1237800iCt
                public final WorkTypeStub type() {
                    return WorkTypeStub.BOOT_FINISH;
                }

                @Override // X.InterfaceC1237800iCt
                public final void run() {
                    aFLambdaS332S0000000_34.invoke();
                }

                @Override // X.InterfaceC1237800iCt
                public final int targetProcess() {
                    C1748310vUI.LIZ();
                    return 233832311;
                }
            });
        } else {
            Task.call(new ACallableS421S0100000_34((Function0) aFLambdaS332S0000000_34, 33), ImThreadManager.LJFF());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        r6.add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIJJI() {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            X.0v0v r7 = new X.0v0v
            r8 = 0
            r1 = r7
            r22 = 0
            r23 = 65535(0xffff, float:9.1834E-41)
            r9 = r8
            r10 = r8
            r11 = r8
            r12 = r8
            r13 = r8
            r14 = r8
            r15 = r8
            r16 = r8
            r17 = r8
            r18 = r8
            r19 = r8
            r20 = r8
            r21 = r8
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            java.lang.String r0 = "common_resources"
            java.util.List r0 = LJFF(r0, r1)
            java.util.Iterator r7 = r0.iterator()
        L2e:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r7.next()
            com.ss.android.ugc.aweme.im.service.model.IBusinessData r1 = (com.ss.android.ugc.aweme.im.service.model.IBusinessData) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig r1 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig) r1
            if (r1 == 0) goto L2e
            java.util.List r0 = r1.LIZ()
            if (r0 == 0) goto L2e
            java.util.Iterator r5 = r0.iterator()
        L4c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources r4 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources) r4
            java.util.Iterator r3 = r6.iterator()
        L5c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources) r0
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = r4.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5c
            if (r2 != 0) goto L4c
        L79:
            r6.add(r4)
            goto L4c
        L7d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJIIJJI():java.util.List");
    }

    public static StrategyConfigData LJIIL() {
        boolean z = true;
        if (Intrinsics.areEqual(AbMemoryCacheOpt.LIZ().LJFF(), Boolean.TRUE)) {
            StrategyConfigDataParcelOpt.LIZ.getClass();
            StrategyConfigData strategyConfigDataLIZ = StrategyConfigDataParcelOpt.LIZ(true);
            if (strategyConfigDataLIZ == null) {
                return (StrategyConfigData) GsonUtil.LJ(StrategyConfigData.class, C1754050vdY.LJ().LJJJJLI("strategy_config_transform"));
            }
            return strategyConfigDataLIZ;
        }
        StrategyConfigDataParcelOpt.LIZ.getClass();
        if (((Number) StrategyConfigDataParcelOpt.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        if (z) {
            StrategyConfigData strategyConfigDataLIZ2 = StrategyConfigDataParcelOpt.LIZ(false);
            if (strategyConfigDataLIZ2 != null) {
                return strategyConfigDataLIZ2;
            }
            return (StrategyConfigData) GsonUtil.LJ(StrategyConfigData.class, C1754050vdY.LJ().LJJJJLI("strategy_config"));
        }
        return (StrategyConfigData) GsonUtil.LJ(StrategyConfigData.class, C1754050vdY.LJ().LJJJJLI("strategy_config"));
    }

    @JvmStatic
    public static final void LJIIZILJ() {
        Object objCreateFailure;
        if (DanmuEmojiSetting.LIZ().getEnablePreloadData() != 1) {
            DanmuEmojiUtil.LJIIL("DanmuEmojiSetting.config.enablePreloadData != 1");
            return;
        }
        DanmuEmoji danmuEmoji = null;
        IBusinessData iBusinessDataLJIIJ = LJIIJ(a, "danmaku_emoji", null, 14);
        if (iBusinessDataLJIIJ instanceof DanmuEmoji) {
            danmuEmoji = (DanmuEmoji) iBusinessDataLJIIJ;
        }
        DanmuEmojiUtil.LJIIL("initDanmuEmojiResource");
        try {
            DanmuEmojiResManager.LIZ.getClass();
            DanmuEmojiResManager.LJ(danmuEmoji);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.str.str18", "indan1emres2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            DanmuEmojiUtil.LIZLLL(thM1869exceptionOrNullimpl);
        }
    }

    public final void LJIILL() {
        Map<String, ImAnimateEmojiResource> mapLJJLJ;
        ImAnimateEmojiResource imAnimateEmojiResource;
        if (ImAnimateEmojiDiskOpt.LIZ() && ABImAnimationSmallEmojiExp.LIZ()) {
            StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
            String configName = null;
            IBusinessData iBusinessDataLJIIJ = LJIIJ(this, "emoji_zip", null, 14);
            if (iBusinessDataLJIIJ != null) {
                configName = iBusinessDataLJIIJ.getConfigName();
            }
            if (strategyConfigDataLJIILIIL != null && (mapLJJLJ = strategyConfigDataLJIILIIL.LJJLJ()) != null && (imAnimateEmojiResource = mapLJJLJ.get(configName)) != null) {
                EmojiServiceProxy.get().getSmallService().LJ(new C967770bBM(imAnimateEmojiResource.LIZIZ(), imAnimateEmojiResource.LIZJ(), imAnimateEmojiResource.LIZLLL(), imAnimateEmojiResource.LIZ()));
            }
        }
    }

    public static StrategyConfigData LJIILIIL() {
        String str;
        if (d == null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StrategyConfigData strategyConfigDataLJIIL = LJIIL();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StrategyConfigDataParcelOpt.LIZ.getClass();
                if (((Number) StrategyConfigDataParcelOpt.LIZIZ.getValue()).intValue() == 1) {
                    str = "parcel";
                } else {
                    str = "gson";
                }
                IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getStrategyConfig parse ");
                sb.append(str);
                sb.append(" cost=");
                sb.append(jCurrentTimeMillis2);
                sb.append("ms config: ");
                sb.append(strategyConfigDataLJIIL);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (!Intrinsics.areEqual(AbMemoryCacheOpt.LIZ().LJFF(), Boolean.TRUE) && strategyConfigDataLJIIL != null) {
                    strategyConfigDataLJIIL.LLJLLIL();
                }
                d = strategyConfigDataLJIIL;
                LJIL(strategyConfigDataLJIIL);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.str.str18", "gstr3con", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
            }
        }
        return d;
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("actionbar");
        arrayList.add("fans_group_operation_config");
        if (((Boolean) SkyLightItemClickExperiment.LIZIZ.getValue()).booleanValue()) {
            arrayList.add("icon_config");
        }
        arrayList.add("interactive_resources");
        arrayList.add("voice_emoji");
        arrayList.add("skylight_function_group_sort");
        if (PlatformAbility.LIZIZ.getProfile().LIZ()) {
            arrayList.add("virtual_image_interaction");
        }
        if (ABImAnimationSmallEmojiExp.LIZ()) {
            arrayList.add("emoji_zip");
        }
        arrayList.add("common_resources");
        arrayList.add("light_interaction_entry");
        if (ImEnterPriseGuestActionBarExp.LIZ()) {
            arrayList.add("enterprise_actionbar");
        }
        arrayList.add("actionbar_diff");
        arrayList.add("answer_trans");
        arrayList.add("service_im_action_bar");
        if (ABServiceAcbSceneUnify.LIZ()) {
            arrayList.add("service_im_action_bar_diff");
        }
        if (ImAIEmojiExp.LIZ()) {
            arrayList.add("ai_emoji_style_conf_v2");
        }
        if (DanmuEmojiSetting.LIZ().getEnableConfigRequest() == 1) {
            arrayList.add("danmaku_emoji");
        }
        if (ABAddMateBannerExp.LIZ()) {
            arrayList.add("conversation_banner");
        }
        arrayList.add("flame_achieve");
        arrayList.add("im_hunter_page_config");
        arrayList.add("pet_elf_task");
        arrayList.add("im_menu");
        arrayList.add("im_menu_diff");
        arrayList.add("plus_panel");
        arrayList.add("plus_panel_diff");
        IMSharePanelListRefactorExp.LIZ.getClass();
        if (IMSharePanelListRefactorExp.LIZ()) {
            arrayList.add("share_list_rule");
        }
        if (ABFeaturePanelExp.LIZ()) {
            arrayList.add("feature_panel_base");
            arrayList.add("feature_panel_diff");
            arrayList.add("feature_panel_breath_animation");
        }
        arrayList.add("share_panel_config");
        if (((Boolean) IMIncentiveRouteSettings.LIZ.getValue()).booleanValue()) {
            arrayList.add("chat_room_route");
        }
        e = arrayList;
    }

    public static boolean LJIJJLI(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"actionbar", "actionbar_diff"}).contains(scene)) {
            return true;
        }
        return false;
    }

    public static void LJIL(StrategyConfigData strategyConfigData) {
        boolean z;
        if (strategyConfigData != null) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            Map<Integer, StrategyIndexNode> mapLJLLLL = strategyConfigData.LJLLLL();
            if (mapLJLLLL != null && !mapLJLLLL.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJI(Boolean.valueOf(z), "is_origin");
            C1866710yZG.LJFF("set_config", c1849320y7D.builder());
        }
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if ((((Number) IMStrategyRetryEnable.LIZ.getValue()).intValue() & 1) > 0 && stateInfo.LIZ == NetworkState.CONNECTED) {
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LJ(this);
            if (LJIILIIL() == null) {
                IMLog2.LIZJ(IMModuleTag.STRATEGY, "fetchConfig retry when network changed");
                LIZ(this, true, null, false, 1, 6);
            }
        }
    }

    public final void LJIJJ(boolean z) {
        String configName;
        Map<String, VoiceEmojiConfig> mapLLIIZ;
        VoiceEmojiConfig voiceEmojiConfig;
        Integer numValueOf;
        String voiceMd5;
        String staticEmojiUrl;
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initOfficialAudioEmojiResource isRemoteData=");
        sb.append(true);
        sb.append(" isColdStartRequest=");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IBusinessData iBusinessDataLJIIJ = LJIIJ(this, "voice_emoji", null, 14);
        if (iBusinessDataLJIIJ != null) {
            configName = iBusinessDataLJIIJ.getConfigName();
        } else {
            configName = null;
        }
        if (strategyConfigDataLJIILIIL != null && (mapLLIIZ = strategyConfigDataLJIILIIL.LLIIZ()) != null && (voiceEmojiConfig = mapLLIIZ.get(configName)) != null) {
            List<AudioEmojiResource> listLIZ = voiceEmojiConfig.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isRemoteData=");
            sb2.append(true);
            sb2.append(",isColdStartRequest=");
            sb2.append(z);
            sb2.append(",resList.size=");
            if (listLIZ != null) {
                numValueOf = Integer.valueOf(listLIZ.size());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb2));
            if (!z && listLIZ != null && !listLIZ.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (AudioEmojiResource audioEmojiResource : listLIZ) {
                    String voiceUrl = audioEmojiResource.getVoiceUrl();
                    if (voiceUrl != null && voiceUrl.length() > 0 && (voiceMd5 = audioEmojiResource.getVoiceMd5()) != null && voiceMd5.length() > 0 && (staticEmojiUrl = audioEmojiResource.getStaticEmojiUrl()) != null && staticEmojiUrl.length() > 0) {
                        AudioEmoji audioEmoji = new AudioEmoji();
                        audioEmoji.setUgc(0);
                        IMUrlModel iMUrlModel = new IMUrlModel((UrlModel) null);
                        iMUrlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(audioEmojiResource.getVoiceUrl()));
                        audioEmoji.setVoiceUrl(iMUrlModel);
                        audioEmoji.setVoiceMd5(audioEmojiResource.getVoiceMd5());
                        Long id = audioEmojiResource.getId();
                        if (id != null) {
                            jLongValue = id.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        audioEmoji.setId(jLongValue);
                        audioEmoji.setDisplayName(audioEmojiResource.getDisplayName());
                        audioEmoji.setAnimateType(audioEmojiResource.getStaticEmojiType());
                        audioEmoji.setHide(Boolean.FALSE);
                        audioEmoji.setStaticType(audioEmojiResource.getStaticEmojiType());
                        Integer width = audioEmojiResource.getWidth();
                        if (width != null) {
                            iIntValue = width.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer height = audioEmojiResource.getHeight();
                        if (height != null) {
                            iIntValue2 = height.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        audioEmoji.setWidth(iIntValue);
                        audioEmoji.setHeight(iIntValue2);
                        audioEmoji.setStaticUrl(C835690Wjc.LIZ(iIntValue, iIntValue2, null, audioEmojiResource.getStaticEmojiUrl()));
                        audioEmoji.setAnimateUrl(C835690Wjc.LIZ(iIntValue, iIntValue2, null, audioEmojiResource.getStaticEmojiUrl()));
                        audioEmoji.setStickerType(20);
                        audioEmoji.setVoiceDuration(audioEmojiResource.getVoiceDuration());
                        audioEmoji.setVoiceFileType(audioEmojiResource.getVoiceFileType());
                        arrayList.add(audioEmoji);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("res is invalid, res=");
                        sb3.append(audioEmojiResource);
                        IMLog.LIZJ(StringBuilderCache.release(sb3));
                    }
                }
                EmojiServiceProxy.get().LJJIJL(arrayList, z);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AudioEmoji audioEmoji2 = (AudioEmoji) it.next();
                    if (!C1735790vA6.LIZJ(audioEmoji2.getVoiceMd5())) {
                        C1746350vR8.LJFF.LIZIZ(audioEmoji2.getVoiceUrl(), audioEmoji2.getVoiceMd5(), C1735790vA6.LIZIZ(), C1735790vA6.LIZ(audioEmoji2.getVoiceMd5(), null), "strategyMgr-load", null);
                    }
                }
            }
        }
    }

    public static IBusinessData LJIIIZ(String scene, C1730100v0v strategyOriginData) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        return LJIIIIZZ(scene, new DefaultStrategyAttrProvider(strategyOriginData));
    }

    public static void LJJIFFI(String scene, String configName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(configName, "configName");
        if (C1724200urP.LIZ && !C1724200urP.LIZIZ.contains(scene)) {
            Task.callInBackground(new ACallableS8S2000000_34(scene, configName, 0));
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene ");
        sb.append(scene);
        sb.append(" decide not to mob because of blackList");
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static IBusinessData LJIIIIZZ(String str, DefaultStrategyAttrProvider defaultStrategyAttrProvider) {
        StrategyTreeInfo strategyTreeInfo;
        Map<Integer, StrategyIndexNode> mapLJLLLL;
        boolean z;
        Map<String, StrategyTreeInfo> mapLLIILII;
        if (!((ArrayList) e).contains(str)) {
            return null;
        }
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        if (strategyConfigDataLJIILIIL != null && (mapLLIILII = strategyConfigDataLJIILIIL.LLIILII()) != null) {
            strategyTreeInfo = mapLLIILII.get(str);
        } else {
            strategyTreeInfo = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StrategyConfigData strategyConfigDataLJIILIIL2 = LJIILIIL();
        if (strategyConfigDataLJIILIIL2 != null) {
            mapLJLLLL = strategyConfigDataLJIILIIL2.LJLLLL();
        } else {
            mapLJLLLL = null;
        }
        String strLIZIZ = new C1730070v0s(str, defaultStrategyAttrProvider, mapLJLLLL).LIZIZ(strategyTreeInfo, null);
        IBusinessData iBusinessDataLJII = LJII(str, strLIZIZ);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1720080ukl.LIZ;
        boolean z2 = true;
        if (strategyTreeInfo == null) {
            z = true;
        } else {
            z = false;
        }
        if (iBusinessDataLJII != null) {
            z2 = false;
        }
        C1720080ukl.LJFF(strLIZIZ, str, String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), z, z2);
        return iBusinessDataLJII;
    }

    public static List LJFF(String scene, C1730100v0v strategyOriginData) {
        StrategyTreeInfo strategyTreeInfo;
        Map<Integer, StrategyIndexNode> mapLJLLLL;
        boolean z;
        Map<String, StrategyTreeInfo> mapLLIILII;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        if (!((ArrayList) e).contains(scene)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        DefaultStrategyAttrProvider defaultStrategyAttrProvider = new DefaultStrategyAttrProvider(strategyOriginData);
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        if (strategyConfigDataLJIILIIL != null && (mapLLIILII = strategyConfigDataLJIILIIL.LLIILII()) != null) {
            strategyTreeInfo = mapLLIILII.get(scene);
        } else {
            strategyTreeInfo = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StrategyConfigData strategyConfigDataLJIILIIL2 = LJIILIIL();
        if (strategyConfigDataLJIILIIL2 != null) {
            mapLJLLLL = strategyConfigDataLJIILIIL2.LJLLLL();
        } else {
            mapLJLLLL = null;
        }
        List<String> listLIZ = new C1730070v0s(scene, defaultStrategyAttrProvider, mapLJLLLL).LIZ(strategyTreeInfo, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            IBusinessData iBusinessDataLJII = LJII(scene, (String) it.next());
            if (iBusinessDataLJII != null) {
                arrayList.add(iBusinessDataLJII);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1720080ukl.LIZ;
        if (strategyTreeInfo == null) {
            z = true;
        } else {
            z = false;
        }
        C1720080ukl.LJFF((String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0), scene, String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), z, false);
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        r5.add(r4);
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILLIIL(boolean r23, boolean r24) {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            X.0v0v r6 = new X.0v0v
            r7 = 0
            r1 = r6
            r21 = 0
            r22 = 65535(0xffff, float:9.1834E-41)
            r8 = r7
            r9 = r7
            r10 = r7
            r11 = r7
            r12 = r7
            r13 = r7
            r14 = r7
            r15 = r7
            r16 = r7
            r17 = r7
            r18 = r7
            r19 = r7
            r20 = r7
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            java.lang.String r0 = "common_resources"
            java.util.List r0 = LJFF(r0, r1)
            java.util.Iterator r7 = r0.iterator()
        L2d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r1 = r7.next()
            com.ss.android.ugc.aweme.im.service.model.IBusinessData r1 = (com.ss.android.ugc.aweme.im.service.model.IBusinessData) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig r1 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.CommonResourceConfig) r1
            if (r1 == 0) goto L2d
            java.util.List r0 = r1.LIZ()
            if (r0 == 0) goto L2d
            java.util.Iterator r6 = r0.iterator()
        L4b:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources r4 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources) r4
            java.util.Iterator r3 = r5.iterator()
        L5b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources) r0
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = r4.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5b
            if (r2 != 0) goto L4b
        L78:
            r5.add(r4)
            goto L4b
        L7c:
            X.0vC2 r0 = com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager.LIZ
            com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager$SceneFrom r0 = com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager.SceneFrom.SCENE_STRATEGY
            java.lang.String r1 = r0.getValue()
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
            r2 = r24
            r3 = r23
            com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager.LIZJ(r1, r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJIILLIIL(boolean, boolean):void");
    }

    public static void LJJIII(StrategyConfigData strategyConfigData, boolean z) {
        String str;
        String str2;
        StrategyConfigData strategyConfigDataLIZ;
        StrategyConfigData strategyConfigData2;
        if (z) {
            str = "strategy_config_transform";
        } else {
            str = "strategy_config";
        }
        if (C1748690vUu.LIZIZ(strategyConfigData.LJLIL()) && !z && (strategyConfigData2 = (StrategyConfigData) GsonUtil.LJ(StrategyConfigData.class, C1754050vdY.LJ().LJJJJLI(str))) != null) {
            LIZJ(strategyConfigData, strategyConfigData2);
        }
        C1754050vdY.LJ().LJLLI(str, GsonUtil.LJIIJJI(strategyConfigData));
        StrategyConfigDataParcelOpt.LIZ.getClass();
        Lazy lazy = StrategyConfigDataParcelOpt.LIZIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            if (C1748690vUu.LIZIZ(strategyConfigData.LJLIL()) && !z && (strategyConfigDataLIZ = StrategyConfigDataParcelOpt.LIZ(z)) != null) {
                LIZJ(strategyConfigData, strategyConfigDataLIZ);
            }
            if (((Number) lazy.getValue()).intValue() != 0) {
                long jLJI = C1740710vI2.LJI();
                IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveData  version: ");
                sb.append(jLJI);
                sb.append(" transform :");
                sb.append(z);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().getUidKeva().storeLong("aweme_version_key", jLJI);
                if (z) {
                    str2 = "aweme_config_data_transform_key";
                } else {
                    str2 = "aweme_config_data_key";
                }
                C1750190vXK.LIZ().getUidKeva().storeBytes(str2, AutoParcelManager.getInstance().parcel(strategyConfigData));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(StrategyConfigData strategyConfigData, StrategyConfigData strategyConfigData2) {
        StrategyTreeInfo strategyTreeInfo;
        Map<String, StrategyTreeInfo> mapLLIILII;
        List<String> listLJLIL = strategyConfigData.LJLIL();
        if (listLJLIL != null) {
            for (String str : listLJLIL) {
                Map<String, StrategyTreeInfo> mapLLIILII2 = strategyConfigData2.LLIILII();
                if (mapLLIILII2 != null && (strategyTreeInfo = mapLLIILII2.get(str)) != null && (mapLLIILII = strategyConfigData.LLIILII()) != null) {
                    mapLLIILII.put(str, strategyTreeInfo);
                }
                Map<String, FlameAchieveConfig> map = null;
                switch (str.hashCode()) {
                    case -2127825642:
                        if (str.equals("danmaku_emoji")) {
                            Map<String, FlameAchieveConfig> mapLJ = LJ(strategyConfigData2, str);
                            if (mapLJ instanceof Map) {
                                map = mapLJ;
                            }
                            strategyConfigData.LLILZLL(map);
                            break;
                        } else {
                            break;
                        }
                    case -1874721219:
                        if (str.equals("share_panel_config")) {
                            Map<String, FlameAchieveConfig> mapLJ2 = LJ(strategyConfigData2, str);
                            if (mapLJ2 instanceof Map) {
                                map = mapLJ2;
                            }
                            strategyConfigData.LLJJLIIIJLLLLLLLZ(map);
                            break;
                        } else {
                            break;
                        }
                    case -1734163225:
                        if (str.equals("actionbar_diff")) {
                            strategyConfigData.LLILL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case -1723918007:
                        if (str.equals("service_im_action_bar_diff")) {
                            Map<String, FlameAchieveConfig> mapLJ3 = LJ(strategyConfigData2, str);
                            if (mapLJ3 instanceof Map) {
                                map = mapLJ3;
                            }
                            strategyConfigData.LLJJJJLIIL(map);
                            break;
                        } else {
                            break;
                        }
                    case -1673084805:
                        if (str.equals("service_im_action_bar")) {
                            Map<String, FlameAchieveConfig> mapLJ4 = LJ(strategyConfigData2, str);
                            if (mapLJ4 instanceof Map) {
                                map = mapLJ4;
                            }
                            strategyConfigData.LLJJJJJIL(map);
                            break;
                        } else {
                            break;
                        }
                    case -1661440133:
                        if (str.equals("skylight_function_group_sort")) {
                            Map<String, SkyLightGroupSort> mapLJ5 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.SkyLightGroupSort>");
                            strategyConfigData.LLJL(mapLJ5);
                            break;
                        } else {
                            break;
                        }
                    case -1500820682:
                        if (str.equals("feed_popup_config")) {
                            Map<String, PopupConf> mapLJ6 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ6, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.PopupConf>");
                            strategyConfigData.LLJILJIL(mapLJ6);
                            break;
                        } else {
                            break;
                        }
                    case -1450398805:
                        if (str.equals("light_interaction_skylight")) {
                            strategyConfigData.LLJJIJI(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case -1410134149:
                        if (str.equals("skylight_function_sort")) {
                            Map<String, SkyLightGroupSort> mapLJ7 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ7, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.SkyLightGroupSort>");
                            strategyConfigData.LLJLIL(mapLJ7);
                            break;
                        } else {
                            break;
                        }
                    case -1066184985:
                        if (str.equals("answer_trans")) {
                            Map<String, AnswerTransList> mapLJ8 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ8, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList>");
                            strategyConfigData.LLIZ(mapLJ8);
                            break;
                        } else {
                            break;
                        }
                    case -950994488:
                        if (str.equals("icon_config")) {
                            Map<String, IconConfig> mapLJ9 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.IconConfig>");
                            strategyConfigData.LLJILLL(mapLJ9);
                            break;
                        } else {
                            break;
                        }
                    case -753515451:
                        if (str.equals("pet_elf_task")) {
                            Map<String, FlameAchieveConfig> mapLJ10 = LJ(strategyConfigData2, str);
                            if (mapLJ10 instanceof Map) {
                                map = mapLJ10;
                            }
                            strategyConfigData.LLJJJJ(map);
                            break;
                        } else {
                            break;
                        }
                    case -646570614:
                        if (str.equals("im_menu_diff")) {
                            Map<String, FlameAchieveConfig> mapLJ11 = LJ(strategyConfigData2, str);
                            if (mapLJ11 instanceof Map) {
                                map = mapLJ11;
                            }
                            strategyConfigData.LLJJIJIL(map);
                            break;
                        } else {
                            break;
                        }
                    case -359136980:
                        if (str.equals("chat_room_route")) {
                            Map<String, FlameAchieveConfig> mapLJ12 = LJ(strategyConfigData2, str);
                            if (mapLJ12 instanceof Map) {
                                map = mapLJ12;
                            }
                            strategyConfigData.LLILLL(map);
                            break;
                        } else {
                            break;
                        }
                    case -175890182:
                        if (str.equals("virtual_image_interaction")) {
                            strategyConfigData.LLJLILLLLZIIL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 149983645:
                        if (str.equals("share_list_rule")) {
                            Map<String, FlameAchieveConfig> mapLJ13 = LJ(strategyConfigData2, str);
                            if (mapLJ13 instanceof Map) {
                                map = mapLJ13;
                            }
                            strategyConfigData.LLJJL(map);
                            break;
                        } else {
                            break;
                        }
                    case 198298141:
                        if (str.equals("actionbar")) {
                            strategyConfigData.LLILIL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 270309113:
                        if (str.equals("voice_emoji")) {
                            strategyConfigData.LLJLL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1010095368:
                        if (str.equals("interactive_resources")) {
                            strategyConfigData.LLJJI(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1116678428:
                        if (str.equals("light_interaction_entry")) {
                            Map<String, EntryLightInteractionListConf> mapLJ14 = LJ(strategyConfigData2, str);
                            Intrinsics.checkNotNull(mapLJ14, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.EntryLightInteractionListConf>");
                            strategyConfigData.LLJJIII(mapLJ14);
                            break;
                        } else {
                            break;
                        }
                    case 1335217070:
                        if (str.equals("im_hunter_page_config")) {
                            Map<String, FlameAchieveConfig> mapLJ15 = LJ(strategyConfigData2, str);
                            if (mapLJ15 instanceof Map) {
                                map = mapLJ15;
                            }
                            strategyConfigData.LLJJ(map);
                            break;
                        } else {
                            break;
                        }
                    case 1339398681:
                        if (str.equals("ai_emoji_style_conf_v2")) {
                            Map<String, FlameAchieveConfig> mapLJ16 = LJ(strategyConfigData2, str);
                            if (mapLJ16 instanceof Map) {
                                map = mapLJ16;
                            }
                            strategyConfigData.LLILLIZIL(map);
                            break;
                        } else {
                            break;
                        }
                    case 1389027103:
                        if (str.equals("plus_panel")) {
                            Map<String, FlameAchieveConfig> mapLJ17 = LJ(strategyConfigData2, str);
                            if (mapLJ17 instanceof Map) {
                                map = mapLJ17;
                            }
                            strategyConfigData.LLJJJIL(map);
                            break;
                        } else {
                            break;
                        }
                    case 1508865705:
                        if (str.equals("feature_panel_breath_animation")) {
                            strategyConfigData.LLJIJIL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1557847317:
                        if (str.equals("feature_panel_base")) {
                            strategyConfigData.LLJ(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1557914185:
                        if (str.equals("feature_panel_diff")) {
                            strategyConfigData.LLJI(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1648498280:
                        if (str.equals("conversation_banner")) {
                            Map<String, FlameAchieveConfig> mapLJ18 = LJ(strategyConfigData2, str);
                            if (mapLJ18 instanceof Map) {
                                map = mapLJ18;
                            }
                            strategyConfigData.LLILZIL(map);
                            break;
                        } else {
                            break;
                        }
                    case 1686762408:
                        if (str.equals("emoji_zip")) {
                            Map<String, FlameAchieveConfig> mapLJ19 = LJ(strategyConfigData2, str);
                            if (mapLJ19 instanceof Map) {
                                map = mapLJ19;
                            }
                            strategyConfigData.LLILLJJLI(map);
                            break;
                        } else {
                            break;
                        }
                    case 1813887185:
                        if (str.equals("common_resources")) {
                            Map<String, FlameAchieveConfig> mapLJ20 = LJ(strategyConfigData2, str);
                            if (mapLJ20 instanceof Map) {
                                map = mapLJ20;
                            }
                            strategyConfigData.LLILZ(map);
                            break;
                        } else {
                            break;
                        }
                    case 1855439417:
                        if (str.equals("fans_group_operation_config")) {
                            strategyConfigData.LLIZLLLIL(LJ(strategyConfigData2, str));
                            break;
                        } else {
                            break;
                        }
                    case 1910265754:
                        if (str.equals("im_menu")) {
                            Map<String, FlameAchieveConfig> mapLJ21 = LJ(strategyConfigData2, str);
                            if (mapLJ21 instanceof Map) {
                                map = mapLJ21;
                            }
                            strategyConfigData.LLJJIJIIJIL(map);
                            break;
                        } else {
                            break;
                        }
                    case 2058992965:
                        if (str.equals("flame_achieve")) {
                            Map<String, FlameAchieveConfig> mapLJ22 = LJ(strategyConfigData2, str);
                            if (mapLJ22 instanceof Map) {
                                map = mapLJ22;
                            }
                            strategyConfigData.LLJILJILJ(map);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public static Map LJ(StrategyConfigData strategyConfigData, String str) {
        switch (str.hashCode()) {
            case -2127825642:
                if (!str.equals("danmaku_emoji") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJZZI();
            case -1874721219:
                if (!str.equals("share_panel_config") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIIL();
            case -1734163225:
                if (!str.equals("actionbar_diff") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLIIIJLLLLLLLZ();
            case -1723918007:
                if (!str.equals("service_im_action_bar_diff") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIIILZ();
            case -1673084805:
                if (!str.equals("service_im_action_bar") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIII();
            case -1661440133:
                if (!str.equals("skylight_function_group_sort") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIJI();
            case -1636269787:
                if (!str.equals("plus_panel_diff") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLI();
            case -1500820682:
                if (!str.equals("feed_popup_config") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJLJ();
            case -1450398805:
                if (!str.equals("light_interaction_skylight") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLD();
            case -1410134149:
                if (!str.equals("skylight_function_sort") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIL();
            case -1195511105:
                if (!str.equals("enterprise_actionbar") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLIIL();
            case -1066184985:
                if (!str.equals("answer_trans") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLILLLLZI();
            case -950994488:
                if (!str.equals("icon_config") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLL();
            case -753515451:
                if (!str.equals("pet_elf_task") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIFFJFJJ();
            case -646570614:
                if (!str.equals("im_menu_diff") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLFF();
            case -359136980:
                if (!str.equals("chat_room_route") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLJLI();
            case -175890182:
                if (!str.equals("virtual_image_interaction") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIILZL();
            case 149983645:
                if (!str.equals("share_list_rule") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIIJ();
            case 198298141:
                if (!str.equals("actionbar") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLIIIJLJLI();
            case 270309113:
                if (!str.equals("voice_emoji") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLIIZ();
            case 1010095368:
                if (!str.equals("interactive_resources") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJZI();
            case 1116678428:
                if (!str.equals("light_interaction_entry") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LL();
            case 1335217070:
                if (!str.equals("im_hunter_page_config") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLLI();
            case 1339398681:
                if (!str.equals("ai_emoji_style_conf_v2") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLIIJ();
            case 1389027103:
                if (!str.equals("plus_panel") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLFFF();
            case 1508865705:
                if (!str.equals("feature_panel_breath_animation") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJL();
            case 1557847317:
                if (!str.equals("feature_panel_base") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJJL();
            case 1557914185:
                if (!str.equals("feature_panel_diff") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJJLL();
            case 1648498280:
                if (!str.equals("conversation_banner") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJZ();
            case 1686762408:
                if (!str.equals("emoji_zip") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLJ();
            case 1813887185:
                if (!str.equals("common_resources") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJJLL();
            case 1855439417:
                if (!str.equals("fans_group_operation_config") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJJI();
            case 1910265754:
                if (!str.equals("im_menu") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LLF();
            case 2058992965:
                if (!str.equals("flame_achieve") || strategyConfigData == null) {
                    return null;
                }
                return strategyConfigData.LJLJLLL();
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011b  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.ugc.aweme.im.service.model.IBusinessData] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.ss.android.ugc.aweme.im.sdk.chat.strategy.InteractiveResourceConfig] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.ss.android.ugc.aweme.im.service.model.IBusinessData] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.IBusinessData LJII(java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJII(java.lang.String, java.lang.String):com.ss.android.ugc.aweme.im.service.model.IBusinessData");
    }

    public static void LJJI(String scene, String str, List list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C1724200urP.LIZ) {
            IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(scene);
            sb.append(" decide not to mob because of blackList");
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Task.callInBackground(new ACallableS2S3100000_34(scene, str, string, list, 1));
    }

    @JvmStatic
    public static final void LJIJI(String str, boolean z, boolean z2) {
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initInteractiveEmoji isRemoteData ");
        sb.append(z);
        sb.append(' ');
        StrategyConfigManager strategyConfigManager = a;
        sb.append(LJIILIIL());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IBusinessData iBusinessDataLJIIJ = LJIIJ(strategyConfigManager, "interactive_resources", null, 14);
        if (iBusinessDataLJIIJ instanceof InteractiveResourceConfig) {
            if (z) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("emoji_id", iBusinessDataLJIIJ.getConfigName());
                C1866710yZG.LJFF("load_interactive_resource", c1849320y7D.builder());
            }
            EmojiServiceProxy.get().LJJIL();
            InteractiveResourceConfig interactiveResourceConfig = (InteractiveResourceConfig) iBusinessDataLJIIJ;
            C1737240vCR.LIZ.LJIILL(z, z2, interactiveResourceConfig.LIZJ(), interactiveResourceConfig.LIZLLL(), interactiveResourceConfig.LIZIZ(), interactiveResourceConfig.LIZ(), str);
        }
    }

    public static Pair LJJII(String scene, C1730100v0v strategyOriginData, boolean z) {
        Map<Integer, StrategyIndexNode> mapLJLLLL;
        Map<String, StrategyTreeInfo> mapLLIILII;
        Map<String, StrategyTreeInfo> mapLLIILII2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        if (!((ArrayList) e).contains(scene)) {
            return new Pair(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        DefaultStrategyAttrProvider defaultStrategyAttrProvider = new DefaultStrategyAttrProvider(strategyOriginData);
        StrategyTreeInfo strategyTreeInfo = null;
        if (strategyConfigDataLJIILIIL != null) {
            mapLJLLLL = strategyConfigDataLJIILIIL.LJLLLL();
        } else {
            mapLJLLLL = null;
        }
        C1730070v0s c1730070v0s = new C1730070v0s(scene, defaultStrategyAttrProvider, mapLJLLLL);
        if (z) {
            if (strategyConfigDataLJIILIIL != null && (mapLLIILII2 = strategyConfigDataLJIILIIL.LLIILII()) != null) {
                strategyTreeInfo = mapLLIILII2.get(scene);
            }
            arrayList2.addAll(c1730070v0s.LIZ(strategyTreeInfo, arrayList));
        } else {
            if (strategyConfigDataLJIILIIL != null && (mapLLIILII = strategyConfigDataLJIILIIL.LLIILII()) != null) {
                strategyTreeInfo = mapLLIILII.get(scene);
            }
            String strLIZIZ = c1730070v0s.LIZIZ(strategyTreeInfo, arrayList);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            arrayList2.add(strLIZIZ);
        }
        return new Pair(arrayList2, arrayList);
    }

    public static IBusinessData LJIIJ(StrategyConfigManager strategyConfigManager, String scene, IMUser iMUser, int i) {
        IMUser iMUser2 = iMUser;
        if ((i & 2) != 0) {
            iMUser2 = null;
        }
        strategyConfigManager.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LJIIIIZZ(scene, new DefaultStrategyAttrProvider(new C1730100v0v(null, iMUser2, null, null, null, null, null, null, null, null, null, null, null, null, false, 65528)));
    }

    public static List LJI(String scene, C1730100v0v strategyOriginData, String attrKey, List checkAttrList) {
        Map<String, StrategyTreeInfo> mapLLIILII;
        StrategyTreeInfo strategyTreeInfo;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        Intrinsics.checkNotNullParameter(attrKey, "attrKey");
        Intrinsics.checkNotNullParameter(checkAttrList, "checkAttrList");
        if (!((ArrayList) e).contains(scene)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        DefaultStrategyAttrProvider defaultStrategyAttrProvider = new DefaultStrategyAttrProvider(strategyOriginData);
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        Map<Integer, StrategyIndexNode> mapLJLLLL = null;
        if (strategyConfigDataLJIILIIL != null) {
            mapLJLLLL = strategyConfigDataLJIILIIL.LJLLLL();
        }
        C1730070v0s c1730070v0s = new C1730070v0s(scene, defaultStrategyAttrProvider, mapLJLLLL);
        StrategyConfigData strategyConfigDataLJIILIIL2 = LJIILIIL();
        if (strategyConfigDataLJIILIIL2 != null && (mapLLIILII = strategyConfigDataLJIILIIL2.LLIILII()) != null && (strategyTreeInfo = mapLLIILII.get(scene)) != null && strategyTreeInfo.LIZIZ() != null) {
            ArrayList arrayList = new ArrayList();
            StrategyNode strategyNodeLIZIZ = strategyTreeInfo.LIZIZ();
            Intrinsics.checkNotNull(strategyNodeLIZIZ);
            c1730070v0s.LJ(arrayList, attrKey, strategyNodeLIZIZ, checkAttrList);
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LJJ(String str, String str2, String str3, String str4) {
        Map<String, Integer> mapLLII;
        StrategyConfigData strategyConfigDataLJIILIIL = LJIILIIL();
        if (strategyConfigDataLJIILIIL != null && (mapLLII = strategyConfigDataLJIILIIL.LLII()) != null) {
            Integer num = mapLLII.get(str);
            String str5 = null;
            if (num != null && num.intValue() == 1) {
                Map<String, String> mapLJJZZIII = strategyConfigDataLJIILIIL.LJJZZIII();
                if (mapLJJZZIII != null) {
                    str5 = mapLJJZZIII.get(str);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("osp_scene", str);
                if (str2 == null) {
                    str2 = "";
                }
                c1849320y7D.LJJIFFI("osp_config_name", str2);
                if (str5 == null) {
                    str5 = "";
                }
                c1849320y7D.LJJIFFI("osp_tag", str5);
                if (str3 == null) {
                    str3 = "";
                }
                c1849320y7D.LJJIFFI("osp_diff_config_name", str3);
                if (str4 == null) {
                    str4 = "";
                }
                c1849320y7D.LJJIFFI("osp_diff_uuid", str4);
                C1866710yZG.LJFF("osp_observability", c1849320y7D.builder());
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(str);
            sb.append(" decide not to mob because of reportToggles");
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    public final void LIZIZ(int i, Function0 function0, boolean z, boolean z2) {
        Disposable disposable;
        List<String> list = e;
        if (list != null && !((ArrayList) list).isEmpty()) {
            if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
                if ((((Number) IMStrategyRetryEnable.LIZ.getValue()).intValue() & 4) <= 0) {
                    IMLog2.LJIIJ(IMModuleTag.STRATEGY, "clear", null);
                    c = false;
                    Disposable disposable2 = b;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    d = null;
                }
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            if (!z && c) {
                if (function0 != null) {
                    function0.invoke();
                }
                LJIJI("cold_launch", true, z2);
                LJIJJ(z2);
                LJIILL();
                LJIIZILJ();
                return;
            }
            Disposable disposable3 = b;
            if (disposable3 != null && !disposable3.isDisposed() && (disposable = b) != null) {
                disposable.dispose();
            }
            IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchConfig request scene ");
            sb.append(list);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            try {
                String strLJIIJJI = GsonUtil.LJIIJJI(list);
                String strLIZ = ImApiDyeHelper.LIZ(z2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                b = ChatRoomApiUtil.LIZ.getStrategyConfig(strLIZ, strLJIIJJI, i).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS9S0110100_34(jCurrentTimeMillis, z2, function0, 0), 67), new AConsumerS121S0100000_34(new ALambdaS59S0100100_34(jCurrentTimeMillis, (long) function0, (Function0<Unit>) 3), 67));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.str.str18", "fetconint1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void LIZ(StrategyConfigManager strategyConfigManager, final boolean z, final Function0 function0, final boolean z2, final int i, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        strategyConfigManager.getClass();
        if (ABIMFixChatRoomTopAnrExp.LIZ()) {
            ImThreadManager.LJFF().execute(new Runnable() { // from class: X.0vA7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
                    boolean z3 = z;
                    strategyConfigManager2.LIZIZ(i, function0, z3, z2);
                }
            });
        } else {
            strategyConfigManager.LIZIZ(i, function0, z, z2);
        }
    }
}
