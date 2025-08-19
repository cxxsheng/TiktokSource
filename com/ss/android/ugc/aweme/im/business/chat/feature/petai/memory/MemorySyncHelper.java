package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.AbstractC529890KjY;
import X.C02QB;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C444470HOg;
import X.C529510Kiw;
import X.C529720KjH;
import X.C529730KjI;
import X.C529760KjL;
import X.C529780KjN;
import X.C529790KjO;
import X.C529810KjQ;
import X.C529850KjU;
import X.C539460Kyz;
import X.C559630LqQ;
import X.InterfaceC1726040uuN;
import X.InterfaceC525370KcG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIFrontierMessageType;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIFrontierPushMessage;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetMemorySyncMessage;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncSourceDevice;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncTargetDevice;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.security.PetAIEncryptUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okio.ByteString;

/* loaded from: classes5.dex */
public final class MemorySyncHelper {
    public final InterfaceC525370KcG LIZ;
    public final MemoryStorageHelper LIZIZ;
    public final CoroutineScope LIZJ;
    public final MutableSharedFlow<C529720KjH> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$1
            if (r0 == 0) goto L27
            r4 = r6
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 == r2) goto L40
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L27:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$1
            r4.<init>(r5, r6)
            goto L12
        L2d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.flow.MutableSharedFlow<X.0KjH> r1 = r5.LIZLLL
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2 r0 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2
            r0.<init>(r5)
            r4.label = r2
            java.lang.Object r0 = r1.collect(r0, r4)
            if (r0 != r3) goto L43
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
        L43:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJIILIIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIIIIZZ(ChatAIPetMemorySyncMessage chatAIPetMemorySyncMessage) {
        C02QB c02qb;
        String ConvShortID = chatAIPetMemorySyncMessage.ConvShortID;
        Intrinsics.checkNotNullExpressionValue(ConvShortID, "ConvShortID");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ConvShortID);
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            Conversation conversationLJIILJJIL = C1723450uqC.LIZ().LJIILJJIL(jLongValue);
            if (conversationLJIILJJIL == null) {
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleFrontierPushMsg findConversation failed,convShortId=");
                sb.append(jLongValue);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return;
            }
            InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
            String conversationId = conversationLJIILJJIL.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!interfaceC1726040uuNLJIJJLI.LIZJ(conversationId, true)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleFrontierPushMsg not has pet,conversationId=");
                sb2.append(conversationLJIILJJIL.getConversationId());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                String SyncGroupID = chatAIPetMemorySyncMessage.SyncGroupID;
                Intrinsics.checkNotNullExpressionValue(SyncGroupID, "SyncGroupID");
                Long SeqNum = chatAIPetMemorySyncMessage.SeqNum;
                Intrinsics.checkNotNullExpressionValue(SeqNum, "SeqNum");
                LJIIL(8, SeqNum.longValue(), SyncGroupID);
                return;
            }
            String ConvShortID2 = chatAIPetMemorySyncMessage.ConvShortID;
            Intrinsics.checkNotNullExpressionValue(ConvShortID2, "ConvShortID");
            String strLJIIL = this.LIZIZ.LJIIL(ConvShortID2);
            if (strLJIIL == null) {
                IMModuleTag iMModuleTag3 = IMModuleTag.PETAI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleFrontierPushMsg findDecryptKey failed,");
                sb3.append(C529760KjL.LIZJ(chatAIPetMemorySyncMessage));
                IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                InterfaceC525370KcG interfaceC525370KcG = this.LIZ;
                String ConvShortID3 = chatAIPetMemorySyncMessage.ConvShortID;
                Intrinsics.checkNotNullExpressionValue(ConvShortID3, "ConvShortID");
                interfaceC525370KcG.LIZLLL("sync_data", ConvShortID3);
                String SyncGroupID2 = chatAIPetMemorySyncMessage.SyncGroupID;
                Intrinsics.checkNotNullExpressionValue(SyncGroupID2, "SyncGroupID");
                Long SeqNum2 = chatAIPetMemorySyncMessage.SeqNum;
                Intrinsics.checkNotNullExpressionValue(SeqNum2, "SeqNum");
                LJIIL(3, SeqNum2.longValue(), SyncGroupID2);
                return;
            }
            byte[] rawByte = chatAIPetMemorySyncMessage.Data.toByteArray();
            Lazy lazy = PetAIEncryptUtil.LIZ;
            Intrinsics.checkNotNullParameter(rawByte, "rawByte");
            String str = new String(C444470HOg.LIZIZ(PetAIEncryptUtil.LIZIZ(rawByte, new SecretKeySpec(PetAIEncryptUtil.LJFF(strLJIIL), "AES"))), Charsets.UTF_8);
            IMModuleTag iMModuleTag4 = IMModuleTag.PETAI;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("handleFrontierPushMsg ,msg=");
            sb4.append(C529760KjL.LIZJ(chatAIPetMemorySyncMessage));
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            if (chatAIPetMemorySyncMessage.SeqNum.longValue() > PetAIMemorySetting.LIZ().LJIIJ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handleFrontierPushMsg,seqNum is too large,seqNum=");
                sb5.append(chatAIPetMemorySyncMessage.SeqNum);
                IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb5));
                String SyncGroupID3 = chatAIPetMemorySyncMessage.SyncGroupID;
                Intrinsics.checkNotNullExpressionValue(SyncGroupID3, "SyncGroupID");
                Long SeqNum3 = chatAIPetMemorySyncMessage.SeqNum;
                Intrinsics.checkNotNullExpressionValue(SeqNum3, "SeqNum");
                LJIIL(10, SeqNum3.longValue(), SyncGroupID3);
                return;
            }
            String str2 = chatAIPetMemorySyncMessage.Cmd;
            SyncCMD syncCMD = SyncCMD.ASK;
            if (!Intrinsics.areEqual(str2, syncCMD.getValue())) {
                syncCMD = SyncCMD.SYNC;
                if (!Intrinsics.areEqual(str2, syncCMD.getValue())) {
                    syncCMD = SyncCMD.SYNC_ASK;
                    if (!Intrinsics.areEqual(str2, syncCMD.getValue())) {
                        syncCMD = SyncCMD.ACK;
                        if (!Intrinsics.areEqual(str2, syncCMD.getValue())) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("handleFrontierPushMsg cmd is invalid,cmd=");
                            sb6.append(chatAIPetMemorySyncMessage.Cmd);
                            IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb6));
                            return;
                        }
                    }
                }
            }
            int i = C529850KjU.LIZ[syncCMD.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        Object objFromJson = GsonProtectorUtils.fromJson(this.LIZIZ.LIZJ(), str, (Class<Object>) C529810KjQ.class);
                        Intrinsics.checkNotNull(objFromJson);
                        c02qb = (C02QB) objFromJson;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Object objFromJson2 = GsonProtectorUtils.fromJson(this.LIZIZ.LIZJ(), str, (Class<Object>) C529790KjO.class);
                    Intrinsics.checkNotNull(objFromJson2);
                    c02qb = (C02QB) objFromJson2;
                }
            } else {
                Object objFromJson3 = GsonProtectorUtils.fromJson(this.LIZIZ.LIZJ(), str, (Class<Object>) C529780KjN.class);
                Intrinsics.checkNotNull(objFromJson3);
                c02qb = (C02QB) objFromJson3;
            }
            BuildersKt__Builders_commonKt.launch$default(this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemorySyncHelper$handleFrontierPushMsg$1(this, chatAIPetMemorySyncMessage, syncCMD, c02qb, conversationLJIILJJIL, strLJIIL, null), 2, null);
            return;
        }
        IMModuleTag iMModuleTag5 = IMModuleTag.PETAI;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("handleFrontierPushMsg convShortId is invalid, msg=");
        sb7.append(C529760KjL.LIZJ(chatAIPetMemorySyncMessage));
        IMLog2.LIZJ(iMModuleTag5, StringBuilderCache.release(sb7));
    }

    public static List LIZ(final C529720KjH c529720KjH, final C529510Kiw c529510Kiw) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC529890KjY(c529720KjH, c529510Kiw) { // from class: X.0KjK
            @Override // X.AbstractC529890KjY
            public final String LIZ() {
                return Constants.EXTRA_KEY_TOPICS;
            }

            @Override // X.AbstractC529890KjY
            public final C529730KjI LIZIZ(C529810KjQ ackData) {
                C526470Ke2 c526470Ke2LJ;
                boolean z;
                Intrinsics.checkNotNullParameter(ackData, "ackData");
                C529510Kiw c529510Kiw2 = this.LIZIZ;
                C529860KjV c529860KjVLIZLLL = null;
                if (c529510Kiw2 != null) {
                    c526470Ke2LJ = c529510Kiw2.LJ();
                } else {
                    c526470Ke2LJ = null;
                }
                C529880KjX c529880KjXLIZIZ = ackData.LIZIZ();
                if (c529880KjXLIZIZ != null) {
                    c529860KjVLIZLLL = c529880KjXLIZIZ.LIZLLL();
                }
                C529730KjI c529730KjI = new C529730KjI(Constants.EXTRA_KEY_TOPICS);
                C529820KjR c529820KjRLJ = LJ(this.LIZ, c526470Ke2LJ, c529860KjVLIZLLL);
                Integer num = c529820KjRLJ.LJ;
                if (num != null && num.intValue() > 0) {
                    c529730KjI.LJI = Boolean.TRUE;
                }
                Long l = c529820KjRLJ.LJI;
                if (l != null && l.longValue() > 0) {
                    c529730KjI.LJII = Boolean.TRUE;
                }
                Long l2 = c529820KjRLJ.LJFF;
                if (l2 != null && l2.longValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c529730KjI.LJFF = Boolean.valueOf(z);
                return c529730KjI;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
            @Override // X.AbstractC529890KjY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C529730KjI LIZJ(X.C529780KjN r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "askCmdData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    X.0Kiw r0 = r11.LIZIZ
                    r5 = 0
                    if (r0 == 0) goto Le8
                    X.0Ke2 r2 = r0.LJ()
                Le:
                    X.0KjX r0 = r12.LIZIZ()
                    if (r0 == 0) goto Le5
                    X.0KjV r1 = r0.LIZLLL()
                L18:
                    X.0KjI r6 = new X.0KjI
                    java.lang.String r0 = "topics"
                    r6.<init>(r0)
                    X.0KjH r0 = r11.LIZ
                    X.0KjR r4 = LJ(r0, r2, r1)
                    java.lang.Boolean r0 = r4.LIZ
                    java.lang.Boolean r10 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
                    if (r0 == 0) goto L52
                    java.lang.Boolean r0 = r4.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                L3c:
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MemorySyncHelper: handleTopicsAskCMD handleResult="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
                    return r6
                L52:
                    java.lang.Boolean r0 = r4.LIZJ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
                    if (r0 != 0) goto L3c
                    java.lang.Integer r0 = r4.LIZLLL
                    if (r0 == 0) goto L82
                    int r3 = r0.intValue()
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handleTopicsAskCMD algorithmVersionCompare="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r5)
                    if (r3 <= 0) goto L7f
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                    goto L3c
                L7f:
                    if (r3 >= 0) goto L82
                    goto L3c
                L82:
                    java.lang.Integer r0 = r4.LJ
                    r9 = 1
                    if (r0 == 0) goto L9f
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L92
                    r6.LIZIZ = r9
                    r6.LJI = r10
                    goto L3c
                L92:
                    if (r0 >= 0) goto L9f
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    r6.LIZ(r0)
                    r0 = 2
                    r6.LIZIZ = r0
                    r6.LJ = r9
                    goto L3c
                L9f:
                    java.lang.Long r0 = r4.LJFF
                    if (r0 == 0) goto L3c
                    long r7 = r0.longValue()
                    java.lang.Long r0 = r4.LJI
                    if (r0 == 0) goto L3c
                    long r3 = r0.longValue()
                    r1 = 0
                    int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                    if (r0 != 0) goto Lc0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto Ld4
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    r6.LIZ(r0)
                    goto L3c
                Lc0:
                    if (r0 <= 0) goto Ld4
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Lcd
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    r6.LIZ(r0)
                    goto L3c
                Lcd:
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                    goto L3c
                Ld4:
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto Lde
                    r6.LJII = r10
                    r6.LIZIZ = r9
                    goto L3c
                Lde:
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.SYNC
                    r6.LIZ(r0)
                    goto L3c
                Le5:
                    r1 = r5
                    goto L18
                Le8:
                    r2 = r5
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529750KjK.LIZJ(X.0KjN):X.0KjI");
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
            @Override // X.AbstractC529890KjY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C529730KjI LIZLLL(X.C529790KjO r15) {
                /*
                    Method dump skipped, instructions count: 285
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529750KjK.LIZLLL(X.0KjO):X.0KjI");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c529720KjH, c529510Kiw);
                Intrinsics.checkNotNullParameter(c529720KjH, "syncEvent");
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C529820KjR LJ(X.C529720KjH r8, X.C526470Ke2 r9, X.C529860KjV r10) {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529750KjK.LJ(X.0KjH, X.0Ke2, X.0KjV):X.0KjR");
            }
        });
        arrayList.add(new AbstractC529890KjY(c529720KjH, c529510Kiw) { // from class: X.0KjM
            @Override // X.AbstractC529890KjY
            public final String LIZ() {
                return "archives";
            }

            @Override // X.AbstractC529890KjY
            public final C529730KjI LIZIZ(C529810KjQ syncCmd) {
                C529610Kj6 c529610Kj6LIZIZ;
                boolean z;
                Intrinsics.checkNotNullParameter(syncCmd, "syncCmd");
                C529510Kiw c529510Kiw2 = this.LIZIZ;
                C529870KjW c529870KjWLIZIZ = null;
                if (c529510Kiw2 != null) {
                    c529610Kj6LIZIZ = c529510Kiw2.LIZIZ();
                } else {
                    c529610Kj6LIZIZ = null;
                }
                C529880KjX c529880KjXLIZIZ = syncCmd.LIZIZ();
                if (c529880KjXLIZIZ != null) {
                    c529870KjWLIZIZ = c529880KjXLIZIZ.LIZIZ();
                }
                C529730KjI c529730KjI = new C529730KjI("archives");
                C529830KjS c529830KjSLJ = LJ(this.LIZ, c529610Kj6LIZIZ, c529870KjWLIZIZ);
                Integer num = c529830KjSLJ.LJ;
                if (num != null && num.intValue() > 0) {
                    c529730KjI.LJI = Boolean.TRUE;
                }
                Long l = c529830KjSLJ.LJFF;
                if (l != null && l.longValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c529730KjI.LJFF = Boolean.valueOf(z);
                return c529730KjI;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
            @Override // X.AbstractC529890KjY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C529730KjI LIZJ(X.C529780KjN r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "askCmdData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    X.0Kiw r0 = r8.LIZIZ
                    r5 = 0
                    if (r0 == 0) goto Lc5
                    X.0Kj6 r2 = r0.LIZIZ()
                Le:
                    X.0KjX r0 = r9.LIZIZ()
                    if (r0 == 0) goto Lc2
                    X.0KjW r1 = r0.LIZIZ()
                L18:
                    X.0KjI r6 = new X.0KjI
                    java.lang.String r0 = "archives"
                    r6.<init>(r0)
                    X.0KjH r0 = r8.LIZ
                    X.0KjS r7 = LJ(r0, r2, r1)
                    java.lang.Boolean r0 = r7.LIZ
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                    if (r0 == 0) goto L52
                    java.lang.Boolean r0 = r7.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                L3c:
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MemorySyncHelper: handleGenerateArchivesAskCMD handleResult="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
                    return r6
                L52:
                    java.lang.Boolean r0 = r7.LIZJ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                    if (r0 != 0) goto L3c
                    java.lang.Integer r0 = r7.LIZLLL
                    if (r0 == 0) goto L82
                    int r3 = r0.intValue()
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handleGenerateArchivesAskCMD algorithmVersionCompare="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r5)
                    if (r3 <= 0) goto L7f
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                    goto L3c
                L7f:
                    if (r3 >= 0) goto L82
                    goto L3c
                L82:
                    java.lang.Integer r0 = r7.LJ
                    if (r0 == 0) goto L9f
                    int r0 = r0.intValue()
                    r1 = 1
                    if (r0 <= 0) goto L92
                    r6.LIZIZ = r1
                    r6.LJI = r4
                    goto L3c
                L92:
                    if (r0 >= 0) goto L9f
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    r6.LIZ(r0)
                    r0 = 2
                    r6.LIZIZ = r0
                    r6.LJ = r1
                    goto L3c
                L9f:
                    java.lang.Long r0 = r7.LJFF
                    if (r0 == 0) goto L3c
                    long r3 = r0.longValue()
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Lb3
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.SYNC
                    r6.LIZ(r0)
                    goto L3c
                Lb3:
                    if (r0 != 0) goto Lbb
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    r6.LIZ(r0)
                    goto L3c
                Lbb:
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r6.LIZ(r0)
                    goto L3c
                Lc2:
                    r1 = r5
                    goto L18
                Lc5:
                    r2 = r5
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529770KjM.LIZJ(X.0KjN):X.0KjI");
            }

            @Override // X.AbstractC529890KjY
            public final C529730KjI LIZLLL(C529790KjO syncCMDData) {
                C529610Kj6 c529610Kj6LIZIZ;
                C529870KjW c529870KjWLIZIZ;
                C529610Kj6 c529610Kj6LIZIZ2;
                Integer numLJ;
                Intrinsics.checkNotNullParameter(syncCMDData, "syncCMDData");
                C529510Kiw c529510Kiw2 = this.LIZIZ;
                if (c529510Kiw2 != null) {
                    c529610Kj6LIZIZ = c529510Kiw2.LIZIZ();
                } else {
                    c529610Kj6LIZIZ = null;
                }
                C529730KjI c529730KjI = new C529730KjI("archives");
                C529880KjX c529880KjXLIZIZ = syncCMDData.LIZIZ();
                if (c529880KjXLIZIZ != null) {
                    c529870KjWLIZIZ = c529880KjXLIZIZ.LIZIZ();
                } else {
                    c529870KjWLIZIZ = null;
                }
                C529480Kit c529480KitLIZJ = syncCMDData.LIZJ();
                if (c529480KitLIZJ != null) {
                    c529610Kj6LIZIZ2 = c529480KitLIZJ.LIZIZ();
                } else {
                    c529610Kj6LIZIZ2 = null;
                }
                C529830KjS c529830KjSLJ = LJ(this.LIZ, c529610Kj6LIZIZ, c529870KjWLIZIZ);
                Boolean bool = c529830KjSLJ.LIZ;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    c529730KjI.LJIIIZ = c529610Kj6LIZIZ2;
                } else if (!Intrinsics.areEqual(c529830KjSLJ.LIZJ, bool2)) {
                    Integer num = c529830KjSLJ.LIZLLL;
                    if (num != null && num.intValue() == 0) {
                        Integer num2 = c529830KjSLJ.LJ;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            if (c529610Kj6LIZIZ != null && (numLJ = c529610Kj6LIZIZ.LJ()) != null && numLJ.intValue() == -1) {
                                c529730KjI.LJIIIZ = c529610Kj6LIZIZ2;
                            } else if (iIntValue > 0) {
                                IMLog2.LIZJ(IMModuleTag.PETAI, "handleTopicsSyncCMD selfTopics minorVersion is low, illegal state");
                                c529730KjI.LIZIZ = 1;
                                c529730KjI.LJI = bool2;
                            } else {
                                Long l = c529830KjSLJ.LJFF;
                                if (l != null) {
                                    long jLongValue = l.longValue();
                                    if (jLongValue < 0) {
                                        c529730KjI.LIZ(SyncCMD.SYNC);
                                    } else if (jLongValue == 0) {
                                        c529730KjI.LIZ(SyncCMD.ACK);
                                    } else {
                                        c529730KjI.LJIIIZ = c529610Kj6LIZIZ2;
                                    }
                                }
                            }
                        }
                    } else if (syncCMDData.LJ(c529730KjI.LIZ)) {
                        IMLog2.LJIIJ(IMModuleTag.PETAI, "MemorySyncHelper: handleGenerateArchivesSyncCMD force replace data", null);
                        c529730KjI.LJIIIZ = c529610Kj6LIZIZ2;
                    } else if (syncCMDData.LJFF(c529730KjI.LIZ)) {
                        c529730KjI.LIZ(SyncCMD.SYNC);
                        c529730KjI.LIZLLL = true;
                    }
                }
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MemorySyncHelper: handleGenerateArchivesSyncCMD handleResult=");
                sb.append(c529730KjI);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return c529730KjI;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c529720KjH, c529510Kiw);
                Intrinsics.checkNotNullParameter(c529720KjH, "syncEvent");
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C529830KjS LJ(X.C529720KjH r6, X.C529610Kj6 r7, X.C529870KjW r8) {
                /*
                    X.0KjS r5 = new X.0KjS
                    r5.<init>()
                    r3 = 1
                    r1 = 0
                    r2 = -1
                    if (r7 != 0) goto L4f
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r5.LIZ = r0
                    if (r8 == 0) goto L4d
                    java.lang.Integer r0 = r8.LJ()
                    if (r0 == 0) goto L4d
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L4d
                    java.lang.Integer r0 = r8.LIZLLL()
                    if (r0 == 0) goto L4d
                    int r0 = r0.intValue()
                    if (r0 != r3) goto L4d
                L28:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                    r5.LIZIZ = r0
                L2e:
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "MemorySyncHelper: compareGenerateArchives "
                    r1.<init>(r0)
                    java.lang.String r0 = r6.LIZLLL
                    r1.append(r0)
                    java.lang.String r0 = ",handleResult="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = r1.toString()
                    r0 = 0
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
                    return r5
                L4d:
                    r3 = 0
                    goto L28
                L4f:
                    if (r8 == 0) goto Ld2
                    java.lang.Integer r0 = r8.LIZLLL()
                    if (r0 == 0) goto Ld2
                    int r0 = r0.intValue()
                    if (r0 != r3) goto Ld2
                    if (r8 == 0) goto L69
                    java.lang.Integer r0 = r8.LIZIZ()
                    if (r0 == 0) goto L69
                    int r1 = r0.intValue()
                L69:
                    int r1 = r1 - r3
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    r5.LIZLLL = r0
                    if (r1 != 0) goto L2e
                    if (r8 == 0) goto La2
                    java.lang.Integer r0 = r8.LJ()
                    if (r0 == 0) goto La2
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto La2
                    if (r8 == 0) goto La0
                    java.lang.Integer r0 = r8.LJ()
                    if (r0 == 0) goto La0
                    int r1 = r0.intValue()
                L8c:
                    java.lang.Integer r0 = r7.LJ()
                    if (r0 == 0) goto L96
                    int r2 = r0.intValue()
                L96:
                    int r1 = r1 - r2
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    r5.LJ = r0
                    if (r1 == 0) goto La2
                    goto L2e
                La0:
                    r1 = -1
                    goto L8c
                La2:
                    r3 = 0
                    if (r8 == 0) goto Lcf
                    X.0Kj3 r0 = r8.LIZJ()
                    if (r0 == 0) goto Lcf
                    java.lang.Long r0 = r0.LIZLLL()
                    if (r0 == 0) goto Lcf
                    long r1 = r0.longValue()
                Lb6:
                    X.0Kj3 r0 = r7.LIZJ()
                    if (r0 == 0) goto Lc6
                    java.lang.Long r0 = r0.LIZLLL()
                    if (r0 == 0) goto Lc6
                    long r3 = r0.longValue()
                Lc6:
                    long r1 = r1 - r3
                    java.lang.Long r0 = java.lang.Long.valueOf(r1)
                    r5.LJFF = r0
                    goto L2e
                Lcf:
                    r1 = 0
                    goto Lb6
                Ld2:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r5.LIZJ = r0
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529770KjM.LJ(X.0KjH, X.0Kj6, X.0KjW):X.0KjS");
            }
        });
        arrayList.add(new AbstractC529890KjY(c529720KjH, c529510Kiw) { // from class: X.0KjJ
            @Override // X.AbstractC529890KjY
            public final String LIZ() {
                return "custom_archives";
            }

            @Override // X.AbstractC529890KjY
            public final C529730KjI LIZIZ(C529810KjQ syncCmd) {
                C529900KjZ c529900KjZLIZJ;
                boolean z;
                Intrinsics.checkNotNullParameter(syncCmd, "syncCmd");
                C529510Kiw c529510Kiw2 = this.LIZIZ;
                C529800KjP c529800KjPLIZJ = null;
                if (c529510Kiw2 != null) {
                    c529900KjZLIZJ = c529510Kiw2.LIZJ();
                } else {
                    c529900KjZLIZJ = null;
                }
                C529880KjX c529880KjXLIZIZ = syncCmd.LIZIZ();
                if (c529880KjXLIZIZ != null) {
                    c529800KjPLIZJ = c529880KjXLIZIZ.LIZJ();
                }
                C529730KjI c529730KjI = new C529730KjI("custom_archives");
                C529840KjT c529840KjTLJ = LJ(this.LIZ, c529900KjZLIZJ, c529800KjPLIZJ);
                if (c529840KjTLJ.LJ == 0 && c529840KjTLJ.LJFF == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c529730KjI.LJFF = Boolean.valueOf(z);
                return c529730KjI;
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
            @Override // X.AbstractC529890KjY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C529730KjI LIZJ(X.C529780KjN r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "askCmdData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    X.0Kiw r0 = r13.LIZIZ
                    r4 = 0
                    if (r0 == 0) goto L6c
                    X.0KjZ r2 = r0.LIZJ()
                Le:
                    X.0KjX r0 = r14.LIZIZ()
                    if (r0 == 0) goto L6a
                    X.0KjP r1 = r0.LIZJ()
                L18:
                    X.0KjI r5 = new X.0KjI
                    java.lang.String r0 = "custom_archives"
                    r5.<init>(r0)
                    X.0KjH r0 = r13.LIZ
                    X.0KjT r10 = LJ(r0, r2, r1)
                    java.lang.Boolean r0 = r10.LIZ
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L3d
                    java.lang.Boolean r0 = r10.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r5.LIZ(r0)
                L3c:
                    return r5
                L3d:
                    java.lang.Boolean r0 = r10.LIZJ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L3c
                    java.lang.Integer r0 = r10.LIZLLL
                    if (r0 == 0) goto L71
                    int r3 = r0.intValue()
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handleCustomArchivesAskCMD algorithmVersionCompare="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r4)
                    if (r3 <= 0) goto L6e
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    r5.LIZ(r0)
                    return r5
                L6a:
                    r1 = r4
                    goto L18
                L6c:
                    r2 = r4
                    goto Le
                L6e:
                    if (r3 >= 0) goto L71
                    return r5
                L71:
                    long r6 = r10.LJ
                    r11 = 0
                    int r9 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                    r3 = 0
                    if (r9 > 0) goto Ld8
                    long r0 = r10.LJFF
                    int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
                    if (r2 > 0) goto Ld8
                    r8 = 0
                L81:
                    if (r9 < 0) goto L89
                    long r0 = r10.LJFF
                    int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
                    if (r2 >= 0) goto L8a
                L89:
                    r3 = 1
                L8a:
                    r5.LJIIJJI = r6
                    long r0 = r10.LJFF
                    r5.LJIIL = r0
                    if (r8 == 0) goto Lcb
                    if (r3 == 0) goto Ld5
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.SYNC_ASK
                L96:
                    r5.LIZ(r0)
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MemorySyncHelper: handleCustomArchivesAskCMD  "
                    r1.append(r0)
                    X.0KjH r0 = r13.LIZ
                    java.lang.String r0 = r0.LIZLLL
                    r1.append(r0)
                    java.lang.String r0 = ",hasAsk="
                    r1.append(r0)
                    r1.append(r8)
                    java.lang.String r0 = ",hasSync="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ",handleResult="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
                    return r5
                Lcb:
                    if (r3 == 0) goto Ld0
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.SYNC
                    goto L96
                Ld0:
                    if (r8 != 0) goto Ld5
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ACK
                    goto L96
                Ld5:
                    com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r0 = com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD.ASK
                    goto L96
                Ld8:
                    r8 = 1
                    goto L81
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529740KjJ.LIZJ(X.0KjN):X.0KjI");
            }

            @Override // X.AbstractC529890KjY
            public final C529730KjI LIZLLL(C529790KjO syncCMDData) {
                C529900KjZ c529900KjZLIZJ;
                C529800KjP c529800KjPLIZJ;
                C529900KjZ c529900KjZLIZJ2;
                HashMap<String, C529560Kj1> mapLJII;
                Intrinsics.checkNotNullParameter(syncCMDData, "syncCMDData");
                C529510Kiw c529510Kiw2 = this.LIZIZ;
                if (c529510Kiw2 != null) {
                    c529900KjZLIZJ = c529510Kiw2.LIZJ();
                } else {
                    c529900KjZLIZJ = null;
                }
                C529730KjI c529730KjI = new C529730KjI("custom_archives");
                C529880KjX c529880KjXLIZIZ = syncCMDData.LIZIZ();
                if (c529880KjXLIZIZ != null) {
                    c529800KjPLIZJ = c529880KjXLIZIZ.LIZJ();
                } else {
                    c529800KjPLIZJ = null;
                }
                C529480Kit c529480KitLIZJ = syncCMDData.LIZJ();
                if (c529480KitLIZJ != null) {
                    c529900KjZLIZJ2 = c529480KitLIZJ.LIZJ();
                } else {
                    c529900KjZLIZJ2 = null;
                }
                C529840KjT c529840KjTLJ = LJ(this.LIZ, c529900KjZLIZJ, c529800KjPLIZJ);
                if (c529900KjZLIZJ2 != null) {
                    Boolean bool = c529840KjTLJ.LIZ;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        c529730KjI.LJIIJ = c529900KjZLIZJ2;
                    } else if (!Intrinsics.areEqual(c529840KjTLJ.LIZJ, bool2)) {
                        Integer num = c529840KjTLJ.LIZLLL;
                        if (num != null && num.intValue() == 0) {
                            C529900KjZ c529900KjZLIZ = C529910Kja.LIZ();
                            long j = c529840KjTLJ.LJ;
                            c529730KjI.LJIIJJI = j;
                            long j2 = c529840KjTLJ.LJFF;
                            c529730KjI.LJIIL = j2;
                            if (j < 0 || j2 < 0) {
                                c529730KjI.LIZ(SyncCMD.SYNC);
                            }
                            HashMap<String, C529560Kj1> map = new HashMap<>();
                            HashMap<String, C529560Kj1> mapLJII2 = c529900KjZLIZJ2.LJII();
                            if (mapLJII2 != null) {
                                if (c529900KjZLIZJ != null && (mapLJII = c529900KjZLIZJ.LJII()) != null) {
                                    map.putAll(mapLJII);
                                }
                                if (c529840KjTLJ.LJ > 0 && mapLJII2.containsKey(this.LIZ.LJII)) {
                                    String str = this.LIZ.LJII;
                                    C529560Kj1 c529560Kj1 = mapLJII2.get(str);
                                    Intrinsics.checkNotNull(c529560Kj1);
                                    map.put(str, c529560Kj1);
                                }
                                if (c529840KjTLJ.LJFF > 0 && mapLJII2.containsKey(this.LIZ.LJIIJJI)) {
                                    String str2 = this.LIZ.LJIIJJI;
                                    C529560Kj1 c529560Kj12 = mapLJII2.get(str2);
                                    Intrinsics.checkNotNull(c529560Kj12);
                                    map.put(str2, c529560Kj12);
                                }
                                c529900KjZLIZ.LJIIIIZZ(map);
                                c529730KjI.LJIIJ = c529900KjZLIZ;
                            }
                        } else if (syncCMDData.LJ(c529730KjI.LIZ)) {
                            IMLog2.LJIIJ(IMModuleTag.PETAI, "MemorySyncHelper: handleCustomArchivesSyncCMD force replace data", null);
                            c529730KjI.LJIIJ = c529900KjZLIZJ2;
                        } else if (syncCMDData.LJFF(c529730KjI.LIZ)) {
                            c529730KjI.LIZ(SyncCMD.SYNC);
                            c529730KjI.LIZLLL = true;
                        }
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.PETAI, "MemorySyncHelper: handleCustomArchivesSyncCMD handleResult=" + c529730KjI, null);
                return c529730KjI;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c529720KjH, c529510Kiw);
                Intrinsics.checkNotNullParameter(c529720KjH, "syncEvent");
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00e7 A[PHI: r3
              0x00e7: PHI (r3v1 long) = (r3v0 long), (r3v4 long), (r3v4 long) binds: [B:60:0x00e4, B:39:0x0097, B:41:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C529840KjT LJ(X.C529720KjH r12, X.C529900KjZ r13, X.C529800KjP r14) {
                /*
                    X.0KjT r9 = new X.0KjT
                    r9.<init>()
                    r8 = 0
                    r2 = 1
                    r1 = 0
                    if (r13 != 0) goto L4e
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r9.LIZ = r0
                    if (r14 == 0) goto L4c
                    java.util.Map r0 = r14.LIZJ()
                    if (r0 == 0) goto L4c
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L4c
                    java.lang.Integer r0 = r14.LIZLLL()
                    if (r0 == 0) goto L4c
                    int r0 = r0.intValue()
                    if (r0 != r2) goto L4c
                L28:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                    r9.LIZIZ = r0
                L2e:
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "MemorySyncHelper: compareCustomArchives "
                    r1.<init>(r0)
                    java.lang.String r0 = r12.LIZLLL
                    r1.append(r0)
                    java.lang.String r0 = ",handleResult="
                    r1.append(r0)
                    r1.append(r9)
                    java.lang.String r0 = r1.toString()
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r8)
                    return r9
                L4c:
                    r2 = 0
                    goto L28
                L4e:
                    if (r14 == 0) goto Lec
                    java.lang.Integer r0 = r14.LIZLLL()
                    if (r0 == 0) goto Lec
                    int r0 = r0.intValue()
                    if (r0 != r2) goto Lec
                    if (r14 == 0) goto L68
                    java.lang.Integer r0 = r14.LIZIZ()
                    if (r0 == 0) goto L68
                    int r1 = r0.intValue()
                L68:
                    int r1 = r1 - r2
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    r9.LIZLLL = r0
                    if (r1 != 0) goto L2e
                    if (r14 == 0) goto Lea
                    java.util.Map r1 = r14.LIZJ()
                L77:
                    r10 = -1
                    if (r1 == 0) goto Le2
                    java.lang.String r0 = r12.LJII
                    java.lang.Object r0 = r1.get(r0)
                    X.0Kj5 r0 = (X.C529600Kj5) r0
                    if (r0 == 0) goto Le2
                    java.lang.Long r0 = r0.LIZIZ()
                    if (r0 == 0) goto Le2
                    long r3 = r0.longValue()
                L8f:
                    java.lang.String r0 = r12.LJIIJJI
                    java.lang.Object r0 = r1.get(r0)
                    X.0Kj5 r0 = (X.C529600Kj5) r0
                    if (r0 == 0) goto Le7
                    java.lang.Long r0 = r0.LIZIZ()
                    if (r0 == 0) goto Le7
                    long r1 = r0.longValue()
                La3:
                    java.util.HashMap r5 = r13.LJII()
                    if (r5 == 0) goto Ldf
                    java.lang.String r0 = r12.LJII
                    java.lang.Object r0 = r5.get(r0)
                    X.0Kj5 r0 = (X.C529600Kj5) r0
                    if (r0 == 0) goto Ldf
                    java.lang.Long r0 = r0.LIZIZ()
                    if (r0 == 0) goto Ldf
                    long r6 = r0.longValue()
                Lbd:
                    java.util.HashMap r5 = r13.LJII()
                    if (r5 == 0) goto Ld7
                    java.lang.String r0 = r12.LJIIJJI
                    java.lang.Object r0 = r5.get(r0)
                    X.0Kj5 r0 = (X.C529600Kj5) r0
                    if (r0 == 0) goto Ld7
                    java.lang.Long r0 = r0.LIZIZ()
                    if (r0 == 0) goto Ld7
                    long r10 = r0.longValue()
                Ld7:
                    long r3 = r3 - r6
                    r9.LJ = r3
                    long r1 = r1 - r10
                    r9.LJFF = r1
                    goto L2e
                Ldf:
                    r6 = -1
                    goto Lbd
                Le2:
                    r3 = -1
                    if (r1 == 0) goto Le7
                    goto L8f
                Le7:
                    r1 = -1
                    goto La3
                Lea:
                    r1 = r8
                    goto L77
                Lec:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r9.LIZJ = r0
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C529740KjJ.LJ(X.0KjH, X.0KjZ, X.0KjP):X.0KjT");
            }
        });
        return arrayList;
    }

    public final int LIZLLL(List<C529730KjI> list, C529720KjH c529720KjH) {
        Iterator<C529730KjI> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C529730KjI next = it.next();
            if (Intrinsics.areEqual(next.LJI, Boolean.TRUE)) {
                if (next != null) {
                    BuildersKt__Builders_commonKt.launch$default(this.LIZJ, null, null, new MemorySyncHelper$executeHandleEffect$2$1(this, c529720KjH, null), 3, null);
                    return 2;
                }
            }
        }
        for (C529730KjI c529730KjI : list) {
            if (Intrinsics.areEqual(c529730KjI.LJII, Boolean.TRUE)) {
                if (c529730KjI == null) {
                    return 0;
                }
                BuildersKt__Builders_commonKt.launch$default(this.LIZJ, null, null, new MemorySyncHelper$executeHandleEffect$4$1(this, c529720KjH, null), 3, null);
                return 1;
            }
        }
        return 0;
    }

    public final void LJIIIZ(ChatAIFrontierPushMessage chatAIFrontierPushMessage, ByteString byteString) {
        Object objCreateFailure;
        if (chatAIFrontierPushMessage.Type == ChatAIFrontierMessageType.PetMemory) {
            try {
                ChatAIPetMemorySyncMessage chatAIPetMemorySyncMessageDecode = ChatAIPetMemorySyncMessage.ADAPTER.decode(byteString.toByteArray());
                if (chatAIPetMemorySyncMessageDecode != null) {
                    SyncSourceDevice SourceDevice = chatAIPetMemorySyncMessageDecode.SourceDevice;
                    Intrinsics.checkNotNullExpressionValue(SourceDevice, "SourceDevice");
                    String str = SourceDevice.UserID;
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (Intrinsics.areEqual(str, platformAbility.getAccount().getCurUserId()) && Intrinsics.areEqual(SourceDevice.DeviceID, TeaAgent.getServerDeviceId())) {
                        Integer num = SourceDevice.AppID;
                        int appId = platformAbility.getApplication().getAppId();
                        if (num != null && num.intValue() == appId) {
                            IMLog2.LIZ(IMModuleTag.PETAI, "handleFullFrontierData from self return", null);
                            return;
                        }
                    }
                    String ConvShortID = chatAIPetMemorySyncMessageDecode.ConvShortID;
                    Intrinsics.checkNotNullExpressionValue(ConvShortID, "ConvShortID");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ConvShortID);
                    if (longOrNull != null) {
                        long jLongValue = longOrNull.longValue();
                        Long l = chatAIPetMemorySyncMessageDecode.SeqNum;
                        if (l != null && l.longValue() == 0 && Intrinsics.areEqual(chatAIPetMemorySyncMessageDecode.Cmd, SyncCMD.ASK.getValue())) {
                            String SyncGroupID = chatAIPetMemorySyncMessageDecode.SyncGroupID;
                            Intrinsics.checkNotNullExpressionValue(SyncGroupID, "SyncGroupID");
                            LJIIJJI(C539460Kyz.LIZ(), "receive_ask", SyncGroupID);
                        }
                        if (!this.LIZIZ.LJIIIIZZ(jLongValue, true)) {
                            IMLog2.LIZ(IMModuleTag.PETAI, "handleFullFrontierData memoryEnable is disable", null);
                            String SyncGroupID2 = chatAIPetMemorySyncMessageDecode.SyncGroupID;
                            Intrinsics.checkNotNullExpressionValue(SyncGroupID2, "SyncGroupID");
                            Long SeqNum = chatAIPetMemorySyncMessageDecode.SeqNum;
                            Intrinsics.checkNotNullExpressionValue(SeqNum, "SeqNum");
                            LJIIL(7, SeqNum.longValue(), SyncGroupID2);
                            return;
                        }
                        try {
                            LJIIIIZZ(chatAIPetMemorySyncMessageDecode);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemorySyncHelper", "handleFullFrontierData", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            IMLog2.LIZLLL(IMModuleTag.PETAI, "handleFrontierPushMsg failed", thM1869exceptionOrNullimpl);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemorySyncHelper", "handleFullFrontierData", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                IMLog2.LIZLLL(IMModuleTag.PETAI, "handleFullFrontierData decode error", e);
            }
        }
    }

    public MemorySyncHelper(InterfaceC525370KcG manager, MemoryStorageHelper storageHelper, CoroutineScope asyncScope) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(storageHelper, "storageHelper");
        Intrinsics.checkNotNullParameter(asyncScope, "asyncScope");
        this.LIZ = manager;
        this.LIZIZ = storageHelper;
        this.LIZJ = asyncScope;
        this.LIZLLL = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5, null);
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(189));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(188));
    }

    public static void LJIIJJI(long j, String action, String groupId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (PetAIMemorySetting.LIZ().LJIILL() == 1) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("action", action);
            c1849320y7D.LJJIFFI("group_id", groupId);
            c1849320y7D.LJIJJLI(j, "time");
            C1866710yZG.LJFF("petai_memory_sync_reach", c1849320y7D.builder());
        }
    }

    public static void LJIIL(int i, long j, String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (PetAIMemorySetting.LIZ().LJIILL() == 1) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i, "status");
            c1849320y7D.LJJIFFI("group_id", groupId);
            c1849320y7D.LJIJJLI(j, "seq_num");
            C1866710yZG.LJFF("petai_memory_sync_result", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013a  */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(com.bytedance.im.core.model.Conversation r23, X.C0KQP r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJIILJJIL(com.bytedance.im.core.model.Conversation, X.0KQP, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C529720KjH r15, X.C529810KjQ r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJI(X.0KjH, X.0KjQ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fd, code lost:
    
        r0 = java.lang.Math.max(r16, r3);
        r5.put(r8.LJIILJJIL, kotlin.coroutines.jvm.internal.Boxing.boxLong(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x020e, code lost:
    
        if (r0 == r16) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0210, code lost:
    
        r7.LIZIZ.LJIIZILJ(r0, r8.LJIIIZ, r8.LJII);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0221, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8.LJII, r8.LJIIL) != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0223, code lost:
    
        r7.LIZIZ.LJIIZILJ(r0, r8.LJIIIZ, r8.LJIIL);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022c, code lost:
    
        r7.LIZIZ.LJIILLIIL(X.C529760KjL.LIZIZ(), r8.LJIIIZ);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0260 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(X.C529720KjH r21, X.C529780KjN r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJII(X.0KjH, X.0KjN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0273 A[LOOP:0: B:110:0x026d->B:112:0x0273, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0345 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0346  */
    /* JADX WARN: Type inference failed for: r4v19, types: [X.0KjQ] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(X.C529720KjH r21, X.C529790KjO r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJIIJ(X.0KjH, X.0KjO, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LIZJ(C529720KjH c529720KjH, SyncCMD syncCMD, C02QB c02qb, ContinuationImpl continuationImpl) {
        Conversation conversation = c529720KjH.LIZJ;
        String str = c529720KjH.LIZLLL;
        long j = c529720KjH.LJ + 1;
        SyncSourceDevice SourceDevice = c529720KjH.LIZ.SourceDevice;
        Intrinsics.checkNotNullExpressionValue(SourceDevice, "SourceDevice");
        List<SyncTargetDevice> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new SyncTargetDevice(SourceDevice.AppID, SourceDevice.UserID, SourceDevice.DeviceID));
        String str2 = c529720KjH.LJI;
        String str3 = c529720KjH.LJFF;
        String json = GsonProtectorUtils.toJson(this.LIZIZ.LIZJ(), c02qb);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object objLIZIZ = LIZIZ(conversation, syncCMD, str, j, listListOf, str2, str3, json, continuationImpl);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C529790KjO LJFF(X.C529720KjH r15, java.util.List r16, X.C529510Kiw r17, java.util.HashMap r18) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJFF(X.0KjH, java.util.List, X.0Kiw, java.util.HashMap):X.0KjO");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r7, java.lang.String r8, java.lang.String r9, X.C529510Kiw r10, java.util.HashMap<java.lang.String, java.lang.Long> r11, kotlin.coroutines.Continuation<? super X.C529780KjN> r12) {
        /*
            r6 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$generateAskCMDData$1
            if (r0 == 0) goto L87
            r5 = r12
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$generateAskCMDData$1 r5 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$generateAskCMDData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L87
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L68
            if (r0 != r2) goto L8d
            java.lang.Object r11 = r5.L$4
            java.util.HashMap r11 = (java.util.HashMap) r11
            java.lang.Object r9 = r5.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r5.L$2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r5.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L36:
            X.0Kiw r4 = (X.C529510Kiw) r4
            r10 = r4
        L39:
            X.0KjN r3 = new X.0KjN
            r3.<init>()
            r3.LJFF(r7)
            java.lang.String r0 = "genASKRequest"
            X.0KjX r0 = X.C529760KjL.LIZ(r10, r0)
            r3.LJ(r0)
            if (r11 != 0) goto L64
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            kotlin.Lazy r0 = r1.LJ
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r0 = r1.LIZIZ
            long r0 = r0.LJII(r8, r9)
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r11.put(r2, r0)
        L64:
            r3.LJI(r11)
            return r3
        L68:
            kotlin.ResultKt.throwOnFailure(r4)
            if (r10 != 0) goto L85
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r1 = r6.LIZIZ
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r8
            r5.L$3 = r9
            r5.L$4 = r11
            r5.label = r2
            r0 = 1
            java.lang.Object r4 = r1.LJ(r8, r2, r0, r5)
            if (r4 != r3) goto L83
            return r3
        L83:
            r1 = r6
            goto L36
        L85:
            r1 = r6
            goto L39
        L87:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$generateAskCMDData$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$generateAskCMDData$1
            r5.<init>(r6, r12)
            goto L12
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJ(java.lang.String, java.lang.String, java.lang.String, X.0Kiw, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.im.core.model.Conversation r18, com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD r19, java.lang.String r20, long r21, java.util.List<com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncTargetDevice> r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, kotlin.coroutines.Continuation<? super java.lang.Boolean> r27) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LIZIZ(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD, java.lang.String, long, java.util.List, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
