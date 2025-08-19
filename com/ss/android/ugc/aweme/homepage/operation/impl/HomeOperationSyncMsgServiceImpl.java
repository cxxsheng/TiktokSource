package com.ss.android.ugc.aweme.homepage.operation.impl;

import X.C2208601BPj;
import X.C561610Ltc;
import X.C561640Ltf;
import X.InterfaceC561500LtR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService;
import com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncMsgStorage;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class HomeOperationSyncMsgServiceImpl implements IHomeOperationSyncMsgService {
    public static volatile HomeOperationSyncMsgServiceImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(654));
    public final PriorityBlockingQueue<C561640Ltf> LIZIZ;

    public static HomeOperationSyncMsgServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (HomeOperationSyncMsgServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new HomeOperationSyncMsgServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final long LIZ() {
        return 124L;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MsgVerifyResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MsgVerifyResult[] $VALUES;
        public static final MsgVerifyResult ANDROID_TYPE_NOT_MATCH;
        public static final MsgVerifyResult CMD_INVALID;
        public static final MsgVerifyResult DATA_EMPTY;
        public static final MsgVerifyResult MSG_DATA_EMPTY;
        public static final MsgVerifyResult MSG_EMPTY;
        public static final MsgVerifyResult SUCCESS;
        public static final MsgVerifyResult VERSION_DUPLICATE;
        public static final MsgVerifyResult VERSION_EXPIRED;
        public static final MsgVerifyResult VERSION_INVALID;
        public static final MsgVerifyResult VERSION_TOO_LARGE;
        public final int errorCode;
        public final String errorDesc;

        public static EnumEntries<MsgVerifyResult> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC561500LtR
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // X.InterfaceC561500LtR
        public String getErrorDesc() {
            return this.errorDesc;
        }

        @Override // X.InterfaceC561500LtR
        public int getStatusCode() {
            return getErrorCode() / 1000;
        }

        public static MsgVerifyResult[] values() {
            return (MsgVerifyResult[]) $VALUES.clone();
        }

        static {
            MsgVerifyResult msgVerifyResult = new MsgVerifyResult("SUCCESS", 0, 0, "success");
            SUCCESS = msgVerifyResult;
            MsgVerifyResult msgVerifyResult2 = new MsgVerifyResult("VERSION_EXPIRED", 1, 1, "version expired");
            VERSION_EXPIRED = msgVerifyResult2;
            MsgVerifyResult msgVerifyResult3 = new MsgVerifyResult("VERSION_DUPLICATE", 2, 2, "version duplicate");
            VERSION_DUPLICATE = msgVerifyResult3;
            MsgVerifyResult msgVerifyResult4 = new MsgVerifyResult("DATA_EMPTY", 3, 4001, "data empty");
            DATA_EMPTY = msgVerifyResult4;
            MsgVerifyResult msgVerifyResult5 = new MsgVerifyResult("VERSION_INVALID", 4, 6002, "version invalid");
            VERSION_INVALID = msgVerifyResult5;
            MsgVerifyResult msgVerifyResult6 = new MsgVerifyResult("MSG_EMPTY", 5, 6003, "msg empty");
            MSG_EMPTY = msgVerifyResult6;
            MsgVerifyResult msgVerifyResult7 = new MsgVerifyResult("MSG_DATA_EMPTY", 6, 6004, "msg data empty");
            MSG_DATA_EMPTY = msgVerifyResult7;
            MsgVerifyResult msgVerifyResult8 = new MsgVerifyResult("CMD_INVALID", 7, 6005, "cmd invalid");
            CMD_INVALID = msgVerifyResult8;
            MsgVerifyResult msgVerifyResult9 = new MsgVerifyResult("VERSION_TOO_LARGE", 8, 6009, "version too large");
            VERSION_TOO_LARGE = msgVerifyResult9;
            MsgVerifyResult msgVerifyResult10 = new MsgVerifyResult("ANDROID_TYPE_NOT_MATCH", 9, 99001, "android type not match");
            ANDROID_TYPE_NOT_MATCH = msgVerifyResult10;
            MsgVerifyResult[] msgVerifyResultArr = {msgVerifyResult, msgVerifyResult2, msgVerifyResult3, msgVerifyResult4, msgVerifyResult5, msgVerifyResult6, msgVerifyResult7, msgVerifyResult8, msgVerifyResult9, msgVerifyResult10};
            $VALUES = msgVerifyResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(msgVerifyResultArr);
        }

        public static MsgVerifyResult valueOf(String str) {
            return (MsgVerifyResult) Enum.valueOf(MsgVerifyResult.class, str);
        }

        public MsgVerifyResult(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final Map<String, List<C561610Ltc>> LIZIZ() {
        return LJFF();
    }

    public final ConcurrentHashMap<String, ? extends List<C561610Ltc>> LJFF() {
        List<C561610Ltc> listLIZLLL;
        ConcurrentHashMap<String, ? extends List<C561610Ltc>> concurrentHashMap = new ConcurrentHashMap<>();
        PriorityQueue priorityQueue = new PriorityQueue(this.LIZIZ);
        while (!priorityQueue.isEmpty()) {
            C561640Ltf c561640Ltf = (C561640Ltf) priorityQueue.poll();
            if (c561640Ltf != null && (listLIZLLL = c561640Ltf.LIZLLL()) != null) {
                for (C561610Ltc c561610Ltc : listLIZLLL) {
                    c561610Ltc.LIZLLL(c561640Ltf.LJ());
                    String strLIZIZ = c561610Ltc.LIZIZ();
                    if (strLIZIZ != null) {
                        if (!concurrentHashMap.containsKey(strLIZIZ)) {
                            concurrentHashMap.put(strLIZIZ, new ArrayList());
                        }
                        List<C561610Ltc> list = concurrentHashMap.get(strLIZIZ);
                        if (list != null) {
                            list.add(c561610Ltc);
                        }
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    public HomeOperationSyncMsgServiceImpl() {
        Object objCreateFailure;
        PriorityBlockingQueue<C561640Ltf> priorityBlockingQueue = new PriorityBlockingQueue<>();
        this.LIZIZ = priorityBlockingQueue;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("begin loadLocalMsgs, currentThread: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C2208601BPj.LIZIZ.LIZLLL("HomeOperationSyncMsgServiceImpl", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                priorityBlockingQueue.clear();
                for (Map.Entry entry : ((LinkedHashMap) HomeOperationSyncMsgStorage.LIZ()).entrySet()) {
                    Gson gson = (Gson) this.LIZ.getValue();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                    this.LIZIZ.offer((C561640Ltf) gson.fromJson((String) value, C561640Ltf.class));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.im.hom25", "lolocmsg", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadLocalMsgs failed: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                C2208601BPj.LIZIZ.LIZLLL("HomeOperationSyncMsgServiceImpl", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loadLocalMsgs cost: ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb3.append(", queue:");
            sb3.append(this.LIZIZ);
            sb3.append(", map:");
            sb3.append(LJFF());
            C2208601BPj.LIZIZ.LIZLLL("HomeOperationSyncMsgServiceImpl", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final Map<String, List<C561610Ltc>> LIZJ(long j) {
        long jLongValue;
        Long lLJ;
        long jLongValue2;
        Keva keva = HomeOperationSyncMsgStorage.LIZ;
        keva.storeLong("cmd_version", j);
        if (keva.getLong("cmd_version", 0L) <= j) {
            Map<String, ?> all = keva.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNull(key);
                if (StringsKt__StringsJVMKt.startsWith$default(key, "msg", false, 2, null)) {
                    String strSubstring = key.substring(4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strSubstring);
                    if (longOrNull != null) {
                        jLongValue2 = longOrNull.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (jLongValue2 <= j) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                HomeOperationSyncMsgStorage.LIZ.erase((String) ((Map.Entry) it.next()).getKey());
            }
        }
        while (!this.LIZIZ.isEmpty()) {
            C561640Ltf c561640LtfPeek = this.LIZIZ.peek();
            if (c561640LtfPeek != null && (lLJ = c561640LtfPeek.LJ()) != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue >= j) {
                break;
            }
            this.LIZIZ.poll();
        }
        return LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01b4  */
    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.operation.impl.HomeOperationSyncMsgServiceImpl.LIZLLL(java.lang.String):void");
    }
}
