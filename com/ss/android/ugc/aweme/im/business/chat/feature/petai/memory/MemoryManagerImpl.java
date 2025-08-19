package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import O.O;
import X.AbstractC525390KcI;
import X.C0KLG;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C521390KQc;
import X.C525160Kbv;
import X.C526470Ke2;
import X.C529510Kiw;
import X.C529520Kix;
import X.C529570Kj2;
import X.C529610Kj6;
import X.C529620Kj7;
import X.InterfaceC1827610xYC;
import X.InterfaceC19389010mb;
import X.InterfaceC525370KcG;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$observePushMsg$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIFrontierPushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okio.Buffer;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class MemoryManagerImpl implements InterfaceC525370KcG {
    public final MemoryStorageHelper LIZ;
    public final CoroutineScope LIZIZ;
    public final MemorySyncHelper LIZJ;
    public final Lazy LIZLLL;
    public final List<Job> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public C0KLG LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final ConcurrentHashMap<String, AbstractC525390KcI> LJIILJJIL() {
        return (ConcurrentHashMap) this.LJFF.getValue();
    }

    public final ConcurrentHashMap<String, Pair<Long, Boolean>> LJIILL() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    public final void LJIJJ() {
        if (PetAIMemorySetting.LIZIZ()) {
            final MemorySyncHelper memorySyncHelper = this.LIZJ;
            memorySyncHelper.getClass();
            PlatformAbility.LIZIZ.getFrontier().LJ(33554849, new InterfaceC1827610xYC() { // from class: X.1DKn
                @Override // X.InterfaceC1827610xYC
                public final void LIZ(long j, long j2, WsChannelMsg wsChannelMsg) {
                    Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
                    if (wsChannelMsg.getService() == 33554849 && wsChannelMsg.getMethod() == 1) {
                        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
                            IMLog2.LIZJ(IMModuleTag.PETAI, "Not logged in");
                            return;
                        }
                        try {
                            ChatAIFrontierPushMessage chatAIFrontierPushMessageDecode = ChatAIFrontierPushMessage.ADAPTER.decode(wsChannelMsg.getPayload());
                            if (chatAIFrontierPushMessageDecode != null) {
                                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                                IMLog2.LJIIJ(iMModuleTag, "MemorySyncHelper: receive pet_ai msg,type=" + chatAIFrontierPushMessageDecode.Type + ",packetCount=" + chatAIFrontierPushMessageDecode.PacketCount + ",packetIndex=" + chatAIFrontierPushMessageDecode.PacketIndex + ",logId=" + wsChannelMsg.getLogId() + ",data.len=" + chatAIFrontierPushMessageDecode.Message.size(), null);
                                if (chatAIFrontierPushMessageDecode.PacketCount.intValue() > 1) {
                                    MemorySyncHelper memorySyncHelper2 = memorySyncHelper;
                                    synchronized (memorySyncHelper2) {
                                        TreeMap treeMap = new TreeMap();
                                        Map map = (Map) ((ConcurrentMap) memorySyncHelper2.LJFF.getValue()).get(chatAIFrontierPushMessageDecode.UniqueID);
                                        if (map != null) {
                                            treeMap.putAll(map);
                                        }
                                        treeMap.put(chatAIFrontierPushMessageDecode.PacketIndex, chatAIFrontierPushMessageDecode);
                                        int size = treeMap.size();
                                        Integer num = chatAIFrontierPushMessageDecode.PacketCount;
                                        if (num != null && size == num.intValue()) {
                                            Buffer buffer = new Buffer();
                                            Collection collectionValues = treeMap.values();
                                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                            Iterator it = collectionValues.iterator();
                                            while (it.hasNext()) {
                                                ByteString Message = ((ChatAIFrontierPushMessage) it.next()).Message;
                                                Intrinsics.checkNotNullExpressionValue(Message, "Message");
                                                buffer.write(Message);
                                            }
                                            ByteString byteString = buffer.readByteString();
                                            if (!Intrinsics.areEqual(C0IF4.LJFF(byteString.toByteArray()), chatAIFrontierPushMessageDecode.CheckMD5)) {
                                                IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("MemorySyncHelper: receive pet_ai msg,md5 check failed,uniqueId=");
                                                sb.append(chatAIFrontierPushMessageDecode.UniqueID);
                                                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb));
                                            } else {
                                                ((ConcurrentMap) memorySyncHelper2.LJFF.getValue()).remove(chatAIFrontierPushMessageDecode.UniqueID);
                                                IMLog2.LJIIJ(IMModuleTag.PETAI, "MemorySyncHelper: receive pet_ai msg,merge data success,index=" + chatAIFrontierPushMessageDecode.PacketIndex, null);
                                                memorySyncHelper.LJIIIZ(chatAIFrontierPushMessageDecode, byteString);
                                                return;
                                            }
                                        } else if (treeMap.size() < chatAIFrontierPushMessageDecode.PacketCount.intValue()) {
                                            ((ConcurrentMap) memorySyncHelper2.LJFF.getValue()).put(chatAIFrontierPushMessageDecode.UniqueID, treeMap);
                                        } else {
                                            IMLog2.LIZJ(iMModuleTag, "MemorySyncHelper: receive pet_ai msg,packetIndex is invalid");
                                        }
                                        return;
                                    }
                                }
                                Integer num2 = chatAIFrontierPushMessageDecode.PacketCount;
                                if (num2 != null && num2.intValue() == 1) {
                                    MemorySyncHelper memorySyncHelper3 = memorySyncHelper;
                                    ByteString Message2 = chatAIFrontierPushMessageDecode.Message;
                                    Intrinsics.checkNotNullExpressionValue(Message2, "Message");
                                    memorySyncHelper3.LJIIIZ(chatAIFrontierPushMessageDecode, Message2);
                                    return;
                                }
                                IMLog2.LIZJ(iMModuleTag, "MemorySyncHelper: receive pet_ai msg,packetCount is " + chatAIFrontierPushMessageDecode.PacketCount);
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemorySyncHelper$registerWSReceiver$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, false, 14);
                        }
                        IMLog2.LIZJ(IMModuleTag.PETAI, "decode failed，body is null");
                    }
                }
            });
            LJIIIIZZ(BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$observePushMsg$1(this, null), 3, null));
        }
        PlatformAbility.LIZIZ.getAccount().LJIJJ(new InterfaceC19389010mb() { // from class: X.0Kin
            @Override // X.InterfaceC19389010mb
            public final String getListenerTag() {
                return "PetAIMemoryManager";
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogin(User user) {
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                IMLog2.LJIIJ(IMModuleTag.PETAI, "onUserSwitched", null);
                if (!Intrinsics.areEqual(oldUser.getUid(), newUser.getUid())) {
                    MemoryManagerImpl memoryManagerImpl = this.a;
                    memoryManagerImpl.LIZ.LIZLLL().clear();
                    memoryManagerImpl.LJIILL().clear();
                    memoryManagerImpl.LJIILJJIL().clear();
                    ((ConcurrentHashMap) memoryManagerImpl.LJI.getValue()).clear();
                    C529970Kjg c529970Kjg = (C529970Kjg) memoryManagerImpl.LJIIIZ.getValue();
                    c529970Kjg.d = true;
                    ((ConcurrentHashMap) c529970Kjg.f.getValue()).clear();
                    try {
                        Iterator it = ((ArrayList) memoryManagerImpl.LJ).iterator();
                        while (it.hasNext()) {
                            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                        }
                        ((ArrayList) memoryManagerImpl.LJ).clear();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryManagerImpl", "res6", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.PETAI, O.C("reset userChangeJobs.cancel error,e=", e.getMessage()));
                    }
                    if (PetAIMemorySetting.LIZIZ()) {
                        MemoryManagerImpl memoryManagerImpl2 = this.a;
                        memoryManagerImpl2.LJIIIIZZ(BuildersKt__Builders_commonKt.launch$default(memoryManagerImpl2.LIZIZ, null, null, new MemoryManagerImpl$observePushMsg$1(memoryManagerImpl2, null), 3, null));
                    }
                    this.a.LJIL(2000L);
                }
            }
        });
    }

    @Override // X.InterfaceC525370KcG
    public final AbstractC525390KcI LJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return LJIILJJIL().get(conversationId);
    }

    public final void LJIIIIZZ(Job job) {
        ((ArrayList) this.LJ).add(job);
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJ, (Function1) AFLambdaS365S0000000_12.get$arr$(330));
    }

    public final void LJJIFFI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJIIIIZZ(BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$onEnterChat$1(this, conversation, null), 3, null));
    }

    public final void LJJIIJZLJL(String convShortIdStr) {
        Intrinsics.checkNotNullParameter(convShortIdStr, "convShortIdStr");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$requestBasicInfo$1("bots_change", convShortIdStr, this, null), 3, null);
    }

    public MemoryManagerImpl(MemoryStorageHelper storageHelper) {
        Intrinsics.checkNotNullParameter(storageHelper, "storageHelper");
        this.LIZ = storageHelper;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C525160Kbv(CoroutineExceptionHandler.Key)));
        this.LIZIZ = CoroutineScope;
        this.LIZJ = new MemorySyncHelper(this, storageHelper, CoroutineScope);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((MemoryManagerImpl$userActiveSyncStateMap$2) new Function0<ConcurrentHashMap<String, Pair<? extends Long, ? extends Boolean>>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$userActiveSyncStateMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Pair<? extends Long, ? extends Boolean>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.LJ = new ArrayList();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(185));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(184));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(186));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 100));
    }

    public final void LJIL(long j) {
        if (PetAIMemorySetting.LIZ().LJ() == 1) {
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("launchBootGenMemoryTask,initialDelay=");
            sb.append(j);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!NetworkStateManager.getInstance().LIZ()) {
                IMLog2.LJIIJ(iMModuleTag, "launchBootGenMemoryTask,network not available", null);
            } else {
                LJIIIIZZ(BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$launchBootGenMemoryTask$1(j, this, null), 3, null));
            }
        }
    }

    @Override // X.InterfaceC525370KcG
    public final void LIZLLL(String source, String convShortIdStr) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(convShortIdStr, "convShortIdStr");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$requestEncryptKey$1(source, convShortIdStr, this, null), 3, null);
    }

    public static Object LJIJJLI(String str, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C20553215Nv.LIZIZ.LJJIJLIJ(str, new ALambdaS892S0100000_8(cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 180));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void LJIJI(long j, Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 7902) {
                LJJIJL(j, Boolean.FALSE, null, null, "handleGenMemoryIllegalCode");
            } else {
                if (num.intValue() != 7903) {
                    return;
                }
                LJJIJL(j, null, Boolean.FALSE, null, "handleGenMemoryIllegalCode");
            }
        }
    }

    @Override // X.InterfaceC525370KcG
    public final Object LIZIZ(AbstractC525390KcI abstractC525390KcI, Continuation<? super Unit> continuation) {
        if (PetAIMemorySetting.LIZ().LJ() == 1) {
            if (LJIILJJIL().get(abstractC525390KcI.LIZJ) != null) {
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryGenMemoryInLock but has generating scene, scene=");
                sb.append(abstractC525390KcI);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryGenMemoryInLock-scene=");
            sb2.append(abstractC525390KcI);
            StringBuilderCache.release(sb2);
            Object objLJ = LJ(String.valueOf(abstractC525390KcI.LIZIZ), new MemoryManagerImpl$tryGenMemoryInLock$2(this, abstractC525390KcI, null), continuation);
            if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJ;
            }
            return Unit.INSTANCE;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryGenMemoryInLock but genMemoryEnable=false, scene=");
        sb3.append(abstractC525390KcI);
        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
        return Unit.INSTANCE;
    }

    public final C529520Kix LJIILIIL(long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            if (C20553215Nv.LIZIZ.LJIJJLI().LIZJ(conversationId, true) && this.LIZ.LJIIIIZZ(j, true)) {
                String shortId = String.valueOf(j);
                MemoryStorageHelper memoryStorageHelper = this.LIZ;
                memoryStorageHelper.getClass();
                Intrinsics.checkNotNullParameter(shortId, "shortId");
                C529510Kiw c529510Kiw = memoryStorageHelper.LIZLLL().get(shortId);
                if (c529510Kiw != null) {
                    return c529510Kiw.LJIIIIZZ();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryManagerImpl", "getChatContextObj", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getChatContextObj error,e=");
            sb.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJ(long r8, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$queryMemoryDataMap$1
            if (r0 == 0) goto L46
            r6 = r10
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$queryMemoryDataMap$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$queryMemoryDataMap$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r4 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            if (r0 == 0) goto L2f
            if (r0 != r3) goto L6f
            java.lang.Object r5 = r6.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r5 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r5
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            if (r4 != 0) goto L4c
            kotlin.Pair r1 = new kotlin.Pair
            r0 = 0
            r1.<init>(r0, r0)
            return r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r2 = r7.LIZ
            java.lang.String r1 = java.lang.String.valueOf(r8)
            r6.L$0 = r7
            r6.label = r3
            r0 = 1
            java.lang.Object r4 = r2.LJ(r1, r3, r0, r6)
            if (r4 != r5) goto L44
            return r5
        L44:
            r5 = r7
            goto L26
        L46:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$queryMemoryDataMap$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$queryMemoryDataMap$1
            r6.<init>(r7, r10)
            goto L12
        L4c:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r0 = r5.LIZ
            com.google.gson.Gson r0 = r0.LIZJ()
            java.lang.String r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r4)
            X.01Tk r0 = new X.01Tk
            r0.<init>()
            java.lang.reflect.Type r2 = r0.getType()
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r0 = r5.LIZ
            com.google.gson.Gson r0 = r0.LIZJ()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r3, r2)
            r1.<init>(r4, r0)
            return r1
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJJIIJ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJII(com.bytedance.im.core.model.Conversation r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChatAfterAggr$1
            if (r0 == 0) goto L86
            r6 = r11
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChatAfterAggr$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChatAfterAggr$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L86
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r8 = 1
            r7 = 2
            if (r0 == 0) goto L32
            if (r0 == r8) goto L28
            if (r0 != r7) goto L8c
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            long r3 = r6.J$0
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r2 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L75
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            long r3 = r10.getConversationShortId()
            java.lang.String r1 = r10.getConversationId()
            if (r1 == 0) goto L97
            int r0 = r1.length()
            if (r0 == 0) goto L97
            X.15Nv r0 = X.C20553215Nv.LIZIZ
            X.0uuN r0 = r0.LJIJJLI()
            boolean r0 = r0.LIZJ(r1, r8)
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r0 = r9.LIZ
            boolean r0 = r0.LJIIIIZZ(r3, r8)
            if (r0 == 0) goto L94
            X.0KcJ r2 = new X.0KcJ
            java.lang.String r1 = r10.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r3, r1)
            r6.L$0 = r9
            r6.J$0 = r3
            r6.label = r8
            java.lang.Object r0 = r9.LIZIZ(r2, r6)
            if (r0 != r5) goto L74
            return r5
        L74:
            r2 = r9
        L75:
            X.0KQQ r1 = new X.0KQQ
            r1.<init>(r3)
            r0 = 0
            r6.L$0 = r0
            r6.label = r7
            java.lang.Object r0 = r2.LIZJ(r1, r6)
            if (r0 != r5) goto L25
            return r5
        L86:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChatAfterAggr$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChatAfterAggr$1
            r6.<init>(r9, r11)
            goto L12
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJJII(com.bytedance.im.core.model.Conversation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (r1 != false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJIIJI(X.AbstractC525390KcI r15, kotlin.coroutines.Continuation<? super java.lang.Integer> r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJJIJIIJI(X.0KcI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[PHI: r23
      0x00bb: PHI (r23v1 boolean) = (r23v0 boolean), (r23v3 boolean) binds: [B:37:0x00b8, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJIIJIL(com.bytedance.im.core.model.Conversation r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJJIJIIJIL(com.bytedance.im.core.model.Conversation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013d A[PHI: r3 r5 r6 r9 r11
      0x013d: PHI (r3v6 ??) = (r3v3 ??), (r3v7 ??) binds: [B:50:0x013b, B:85:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r5v5 int) = (r5v2 int), (r5v6 int) binds: [B:50:0x013b, B:85:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r6v6 long) = (r6v4 long), (r6v7 long) binds: [B:50:0x013b, B:85:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r9v14 com.bytedance.im.core.model.Conversation) = (r9v10 com.bytedance.im.core.model.Conversation), (r9v15 com.bytedance.im.core.model.Conversation) binds: [B:50:0x013b, B:85:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r11v6 com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) = 
      (r11v4 com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl)
      (r11v7 com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl)
     binds: [B:50:0x013b, B:85:0x01ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f2  */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0KQP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // X.InterfaceC525370KcG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0KQP r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LIZJ(X.0KQP, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJJI(Conversation conversation, AbstractC525390KcI abstractC525390KcI, C529510Kiw c529510Kiw) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        HashMap<String, C529620Kj7> mapLJIIIZ;
        int i;
        ArrayList<C529570Kj2> arrayListLJIIIZ;
        if (!(abstractC525390KcI instanceof C521390KQc)) {
            return;
        }
        int i2 = 4;
        if (abstractC525390KcI.LIZLLL) {
            if (c529510Kiw == null) {
                i = 2;
            } else {
                C526470Ke2 c526470Ke2LJ = c529510Kiw.LJ();
                if (c526470Ke2LJ != null && (arrayListLJIIIZ = c526470Ke2LJ.LJIIIZ()) != null && !arrayListLJIIIZ.isEmpty()) {
                    i = 3;
                } else {
                    i = 4;
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        if (abstractC525390KcI.LJ) {
            if (c529510Kiw == null) {
                i2 = 2;
            } else {
                C529610Kj6 c529610Kj6LIZIZ = c529510Kiw.LIZIZ();
                if (c529610Kj6LIZIZ != null && (mapLJIIIZ = c529610Kj6LIZIZ.LJIIIZ()) != null && !mapLJIIIZ.isEmpty()) {
                    i2 = 3;
                }
            }
            numValueOf2 = Integer.valueOf(i2);
        } else {
            numValueOf2 = null;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LJJIIZI(numValueOf, numValueOf2, null, conversationId);
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$notifyManualGen$1(this, conversation, numValueOf, numValueOf2, null), 3, null);
    }

    public final void LJJIJ(Conversation conversation, int i, LifecycleCoroutineScope lifecycleScope) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startEnterChatAggrCheck,conversationId=");
        sb.append(conversation.getConversationId());
        sb.append(",delayCheckTime=");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new MemoryManagerImpl$startEnterChatAggrCheck$1(i, this, conversation, null), 3, null);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        this.LJIIIIZZ = new C0KLG(conversationId, jobLaunch$default);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    @Override // X.InterfaceC525370KcG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r22, java.lang.String r24, kotlin.coroutines.Continuation r25) {
        /*
            r21 = this;
            r3 = r25
            r7 = r24
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$requestDeleteRecord$1
            r6 = r21
            if (r0 == 0) goto L96
            r4 = r3
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$requestDeleteRecord$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$requestDeleteRecord$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L96
            int r2 = r2 - r1
            r4.label = r2
        L18:
            java.lang.Object r0 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r4.label
            r2 = 2
            r1 = 1
            if (r5 == 0) goto L2e
            if (r5 == r1) goto L4a
            if (r5 != r2) goto L9d
            kotlin.ResultKt.throwOnFailure(r0)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r0)
            java.lang.String r8 = java.lang.String.valueOf(r22)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r5 = r6.LIZ
            r4.L$0 = r6
            r4.L$1 = r7
            r4.L$2 = r8
            r4.label = r1
            r1 = 1
            r0 = 1
            java.lang.Object r0 = r5.LJ(r8, r0, r1, r4)
            if (r0 != r3) goto L48
            return r3
        L48:
            r15 = r6
            goto L59
        L4a:
            java.lang.Object r8 = r4.L$2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r4.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r15 = r4.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r15 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r15
            kotlin.ResultKt.throwOnFailure(r0)
        L59:
            X.0Kit r0 = (X.C529480Kit) r0
            if (r0 == 0) goto L93
            java.lang.Long r0 = r0.LIZLLL()
            if (r0 == 0) goto L93
            long r0 = r0.longValue()
        L67:
            X.0Kik r6 = new X.0Kik
            r9 = 0
            X.039E r12 = new X.039E
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r12.<init>(r0)
            r13 = 0
            r11 = 1
            r10 = r9
            r14 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            r4.L$0 = r13
            r4.L$1 = r13
            r4.L$2 = r13
            r4.label = r2
            r16 = r7
            r17 = r6
            r18 = r13
            r19 = r9
            r20 = r4
            java.lang.Object r0 = r15.LJIIJJI(r16, r17, r18, r19, r20)
            if (r0 != r3) goto L2b
            return r3
        L93:
            r0 = 0
            goto L67
        L96:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$requestDeleteRecord$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$requestDeleteRecord$1
            r4.<init>(r6, r3)
            goto L18
        L9d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LIZ(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // X.InterfaceC525370KcG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$executeWithLock$1
            if (r0 == 0) goto L28
            r7 = r11
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$executeWithLock$1 r7 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$executeWithLock$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L46
            if (r0 == r4) goto L3a
            if (r0 != r5) goto L32
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            goto L2e
        L28:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$executeWithLock$1 r7 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$executeWithLock$1
            r7.<init>(r8, r11)
            goto L12
        L2e:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L88
            goto L82
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r10 = r7.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r2)
            goto L75
        L46:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlin.Lazy r0 = r8.LJI
            java.lang.Object r2 = r0.getValue()
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            java.lang.Object r1 = r2.get(r9)
            if (r1 != 0) goto L63
            r0 = 0
            kotlinx.coroutines.sync.Mutex r1 = kotlinx.coroutines.sync.MutexKt.Mutex$default(r0, r4, r3)
            java.lang.Object r0 = r2.putIfAbsent(r9, r1)
            if (r0 == 0) goto L63
            r1 = r0
        L63:
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r7.L$0 = r10
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r0 = r1.lock(r3, r7)
            if (r0 != r6) goto L75
            return r6
        L75:
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L88
            r7.L$1 = r3     // Catch: java.lang.Throwable -> L88
            r7.label = r5     // Catch: java.lang.Throwable -> L88
            java.lang.Object r0 = r10.invoke(r7)     // Catch: java.lang.Throwable -> L88
            if (r0 != r6) goto L82
            return r6
        L82:
            r1.unlock(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L88:
            r0 = move-exception
            r1.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJ(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJ(java.lang.String r14, X.C529400Kil r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r13 = this;
            r3 = r16
            r7 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleDeleteRecordPull$1
            if (r0 == 0) goto Lc0
            r12 = r3
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleDeleteRecordPull$1 r12 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleDeleteRecordPull$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc0
            int r2 = r2 - r1
            r12.label = r2
        L15:
            java.lang.Object r8 = r12.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r3 = 2
            r6 = 1
            if (r0 == 0) goto L3b
            if (r0 == r6) goto L2b
            if (r0 != r3) goto Lc7
            kotlin.ResultKt.throwOnFailure(r8)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r15 = r12.L$2
            X.0Kil r15 = (X.C529400Kil) r15
            java.lang.Object r7 = r12.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r12.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r5 = r13.LIZ
            java.lang.String r4 = "last_request_delete_time_"
            long r0 = X.C529760KjL.LIZIZ()
            r5.LJIILL(r7, r4, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r4 = r13.LIZ
            r12.L$0 = r13
            r12.L$1 = r7
            r12.L$2 = r15
            r12.label = r6
            r1 = 1
            r0 = 1
            java.lang.Object r8 = r4.LJ(r7, r0, r1, r12)
            if (r8 != r2) goto L5c
            return r2
        L5c:
            r6 = r13
        L5d:
            X.0Kiw r8 = (X.C529510Kiw) r8
            if (r8 != 0) goto L6b
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
            java.lang.String r0 = "handleDeleteRecordPull but no cache Data"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6b:
            java.lang.Long r1 = r15.LIZLLL()
            X.0Ke2 r0 = r8.LJ()
            r4 = 0
            if (r0 == 0) goto La1
            X.0Kj3 r0 = r0.LIZJ()
            if (r0 == 0) goto La1
            java.lang.Long r0 = r0.LIZIZ()
        L80:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La3
            X.0Kj6 r0 = r8.LIZIZ()
            if (r0 == 0) goto L9f
            X.0Kj3 r0 = r0.LIZJ()
            if (r0 == 0) goto L9f
            java.lang.Long r0 = r0.LIZIZ()
        L96:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9f:
            r0 = r4
            goto L96
        La1:
            r0 = r4
            goto L80
        La3:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.MemoryStorageModelsKt.LIZLLL(r8, r15)
            X.0KQK r9 = new X.0KQK
            long r0 = java.lang.Long.parseLong(r7)
            r9.<init>(r0)
            r11 = 0
            r12.L$0 = r4
            r12.L$1 = r4
            r12.L$2 = r4
            r12.label = r3
            r10 = 1
            java.lang.Object r0 = r6.LJFF(r7, r8, r9, r10, r11, r12)
            if (r0 != r2) goto L28
            return r2
        Lc0:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleDeleteRecordPull$1 r12 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleDeleteRecordPull$1
            r12.<init>(r13, r3)
            goto L15
        Lc7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIJ(java.lang.String, X.0Kil, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final java.lang.Object LJIIJ(com.bytedance.im.core.model.Conversation r34, X.AbstractC525390KcI r35, kotlin.coroutines.Continuation<? super java.lang.Boolean> r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIIJ(com.bytedance.im.core.model.Conversation, X.0KcI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJJIIZI(Integer num, Integer num2, Integer num3, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("conversation_id", str);
        JSONObject jSONObject2 = new JSONObject();
        if (num != null) {
            jSONObject2.put(MiPushMessage.KEY_TOPIC, num.intValue());
        }
        if (num2 != null) {
            jSONObject2.put("archive", num2.intValue());
        }
        jSONObject.put("status", jSONObject2);
        if (num3 != null) {
            jSONObject.put("estimated_second", num3.intValue());
        }
        EventCenter.enqueueEvent(new Event("im_pet_ai_gen_memory", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGenJsEvent,topicStatus=");
        sb.append(num);
        sb.append(",archiveStatus=");
        sb.append(num2);
        sb.append(",estimatedSecond=");
        sb.append(num3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x010e, code lost:
    
        if ((r9 - com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper.LJIIJ(r12.LIZ, r4, "last_request_delete_time_")) > com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting.LIZ().LIZIZ()) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(java.lang.String r13, java.lang.String r14, java.util.Map<java.lang.String, java.lang.Object> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJII(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(X.C529450Kiq r9, java.lang.String r10, boolean r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIILLIIL(X.0Kiq, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:14|231|22|234|23|238|24|(6:215|26|178|(1:180)|181|(4:183|(1:185)|12|(0)))(9:27|239|28|223|29|30|225|31|(2:33|191)(6:34|227|35|229|36|(1:(9:42|243|43|236|44|178|(0)|181|(0))(16:217|47|(6:53|(1:55)(1:59)|56|(1:58)(1:60)|219|63)|64|(4:66|(1:68)(1:69)|(1:71)|(1:73))|74|75|(11:77|221|78|(1:80)(1:92)|81|(1:83)(1:91)|84|(1:94)(2:90|93)|(3:96|(1:98)(1:99)|(1:101))|102|(4:104|(1:106)|107|(1:109)))|110|(9:112|(1:114)(1:126)|115|(1:117)(1:125)|118|(1:128)(2:124|127)|(3:130|(1:132)(1:133)|(1:135))|136|(4:138|(1:140)|141|(1:143)))|144|(1:153)|178|(0)|181|(0)))(6:245|38|178|(0)|181|(0))))|177|178|(0)|181|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:227|35|229|36|(1:(9:42|243|43|236|44|178|(0)|181|(0))(16:217|47|(6:53|(1:55)(1:59)|56|(1:58)(1:60)|219|63)|64|(4:66|(1:68)(1:69)|(1:71)|(1:73))|74|75|(11:77|221|78|(1:80)(1:92)|81|(1:83)(1:91)|84|(1:94)(2:90|93)|(3:96|(1:98)(1:99)|(1:101))|102|(4:104|(1:106)|107|(1:109)))|110|(9:112|(1:114)(1:126)|115|(1:117)(1:125)|118|(1:128)(2:124|127)|(3:130|(1:132)(1:133)|(1:135))|136|(4:138|(1:140)|141|(1:143)))|144|(1:153)|178|(0)|181|(0)))(6:245|38|178|(0)|181|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:53|(1:55)(1:59)|56|(1:58)(1:60)|219|63) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:42|(1:243)|236|44|178|(0)|181|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:27|(1:239)|28|223|29|30|225|31|(2:33|191)(6:34|227|35|229|36|(1:(9:42|243|43|236|44|178|(0)|181|(0))(16:217|47|(6:53|(1:55)(1:59)|56|(1:58)(1:60)|219|63)|64|(4:66|(1:68)(1:69)|(1:71)|(1:73))|74|75|(11:77|221|78|(1:80)(1:92)|81|(1:83)(1:91)|84|(1:94)(2:90|93)|(3:96|(1:98)(1:99)|(1:101))|102|(4:104|(1:106)|107|(1:109)))|110|(9:112|(1:114)(1:126)|115|(1:117)(1:125)|118|(1:128)(2:124|127)|(3:130|(1:132)(1:133)|(1:135))|136|(4:138|(1:140)|141|(1:143)))|144|(1:153)|178|(0)|181|(0)))(6:245|38|178|(0)|181|(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0375, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0379, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037d, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x037f, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0383, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0385, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e4, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:102:0x0299, B:96:0x0272], limit reached: 227 */
    /* JADX WARN: Path cross not found for [B:136:0x033a, B:130:0x0313], limit reached: 227 */
    /* JADX WARN: Path cross not found for [B:41:0x019d, B:245:0x0192], limit reached: 227 */
    /* JADX WARN: Path cross not found for [B:42:0x019f, B:217:0x01b4], limit reached: 227 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0155 A[Catch: Exception -> 0x0383, CancellationException -> 0x0429, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0429, blocks: (B:22:0x0130, B:23:0x0132, B:24:0x0135, B:26:0x013b, B:27:0x0155, B:28:0x016f, B:29:0x0175, B:30:0x0179, B:31:0x017e), top: B:231:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, X.0Kiv] */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, X.0Kj0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x040e -> B:12:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZ(com.bytedance.im.core.model.Conversation r27, X.AbstractC525390KcI r28, X.C529430Kio r29, kotlin.coroutines.Continuation<? super X.C529460Kir> r30) {
        /*
            Method dump skipped, instructions count: 1125
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJJIIZ(com.bytedance.im.core.model.Conversation, X.0KcI, X.0Kio, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJJIJL(long j, Boolean bool, Boolean bool2, Boolean bool3, String str) {
        String strValueOf = String.valueOf(j);
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSwitch from ");
        sb.append(str);
        sb.append(", convShortId=");
        sb.append(strValueOf);
        sb.append(",isOpen=");
        sb.append(bool);
        sb.append(",isOpenMemory=");
        sb.append(bool2);
        sb.append(",isFeatureEnable=");
        sb.append(bool3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (bool != null) {
            boolean zLJIIIZ = this.LIZ.LJIIIZ(strValueOf, "pet_ai_switch_");
            this.LIZ.LJIILJJIL(strValueOf, "pet_ai_switch_", bool.booleanValue());
            if (Intrinsics.areEqual(bool, Boolean.FALSE) && zLJIIIZ) {
                BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$updateSwitch$1(this, strValueOf, null), 3, null);
            }
        }
        if (bool2 != null) {
            this.LIZ.LJIILJJIL(strValueOf, "memory_switch_", bool2.booleanValue());
        }
        if (bool3 != null) {
            this.LIZ.LJIILJJIL(strValueOf, "feature_enable_", bool3.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0165 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(java.lang.String r28, X.C529390Kik r29, java.lang.String r30, boolean r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIIJJI(java.lang.String, X.0Kik, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJJIII(String scene, String conversationId, int i, boolean z, Map requestBody, String responseStr) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(responseStr, "responseStr");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        if (i != 0) {
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFetchAggrByJSB,statusCode=");
            sb.append(i);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        LJIIIIZZ(BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new MemoryManagerImpl$onFetchAggrByJSB$1(conversationId, responseStr, requestBody, this, scene, z, null), 3, null));
    }

    public final Object LJJIJIL(long j, String str, long j2, boolean z, String str2, Continuation<? super Pair<Integer, String>> continuation) {
        if (!Intrinsics.areEqual(String.valueOf(j2), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
            return new Pair(null, null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCustomArchive, enable=");
        sb.append(z);
        sb.append(", convId=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MemoryManagerImpl$updateCustomArchive$2(j, z, str2, this, str, j2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    @Override // X.InterfaceC525370KcG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r13, X.C529510Kiw r14, X.C0KQI r15, boolean r16, boolean r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r12 = this;
            r9 = r13
            r3 = r18
            r7 = r15
            r4 = r16
            r8 = r17
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$1
            if (r0 == 0) goto L95
            r6 = r3
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L95
            int r2 = r2 - r1
            r6.label = r2
        L1a:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r0 = 1
            if (r1 == 0) goto L62
            if (r1 != r0) goto L9b
            boolean r8 = r6.Z$1
            boolean r4 = r6.Z$0
            java.lang.Object r7 = r6.L$2
            X.0KQI r7 = (X.C0KQI) r7
            java.lang.Object r9 = r6.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r6.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r10 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r10
            kotlin.ResultKt.throwOnFailure(r2)
        L3a:
            if (r4 == 0) goto L4f
            long r0 = X.C539460Kyz.LIZ()
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r3 = r10.LIZ
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r2 = r2.getAccount()
            java.lang.String r2 = r2.getCurUserId()
            r3.LJIIZILJ(r0, r9, r2)
        L4f:
            kotlinx.coroutines.CoroutineScope r0 = r10.LIZIZ
            r11 = 0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$2 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$2
            r6.<init>(r7, r8, r9, r10, r11)
            r4 = 3
            r1 = r11
            r2 = r11
            r3 = r6
            r5 = r11
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L62:
            kotlin.ResultKt.throwOnFailure(r2)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r3 = r12.LIZ
            r6.L$0 = r12
            r6.L$1 = r9
            r6.L$2 = r7
            r6.Z$0 = r4
            r6.Z$1 = r8
            r6.label = r0
            java.util.concurrent.ConcurrentMap r0 = r3.LIZLLL()
            r0.put(r9, r14)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$storeConvMemory$2 r1 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$storeConvMemory$2
            r0 = 0
            r1.<init>(r14, r3, r9, r0)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L90
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L90:
            if (r1 != r5) goto L93
            return r5
        L93:
            r10 = r12
            goto L3a
        L95:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$1
            r6.<init>(r12, r3)
            goto L1a
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJFF(java.lang.String, X.0Kiw, X.0KQI, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.0KjA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(long r24, boolean r26, java.lang.String r27, final java.lang.String r28, final java.util.Map r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIIIZ(long, boolean, java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJJ(Conversation conversation, final AbstractC525390KcI abstractC525390KcI, final boolean z, final boolean z2, final String str, final boolean z3, final long j) {
        try {
            C20553215Nv.LIZIZ.LJIJJLI().LJIIL(conversation.getConversationId(), new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$mobGenMemory$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                    String str2;
                    String str3;
                    String str4;
                    JSONObject jsonObj = jSONObject;
                    Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
                    if (abstractC525390KcI instanceof C521390KQc) {
                        str2 = "manual";
                    } else {
                        str2 = "auto";
                    }
                    JSONObject jSONObjectPut = jsonObj.put("generate_scene", str2);
                    String strOptString = null;
                    if (z) {
                        if (z2) {
                            str3 = "topic,archive";
                        } else {
                            str3 = MiPushMessage.KEY_TOPIC;
                        }
                    } else if (z2) {
                        str3 = "archive";
                    } else {
                        str3 = null;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("generate_type", str3);
                    String str5 = str;
                    if (str5 != null) {
                        strOptString = new JSONObject(str5).optString("recent_days");
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("generate_option", strOptString).put("generate_duration", RangesKt___RangesKt.coerceAtLeast(j / 1000, 1L));
                    if (z3) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    C1866710yZG.LJI("streak_monster_ai_chat_content_generate", jSONObjectPut3.put("is_success", str4));
                    return Unit.INSTANCE;
                }
            });
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryManagerImpl", "mobGenMemory", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
            throw e;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryManagerImpl", "mobGenMemory", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobGenMemory error,e=");
            sb.append(e2.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.AggrInfoResponse r18, java.lang.String r19, java.lang.String r20, boolean r21, X.C529380Kij r22, java.lang.String r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) throws java.lang.IllegalStateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl.LJIIZILJ(com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.AggrInfoResponse, java.lang.String, java.lang.String, boolean, X.0Kij, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
