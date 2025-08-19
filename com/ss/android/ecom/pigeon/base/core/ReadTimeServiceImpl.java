package com.ss.android.ecom.pigeon.base.core;

import X.C1099730ecC;
import X.C1099740ecD;
import X.InterfaceC1099990ecc;
import X.InterfaceC1100100ecn;
import X.InterfaceC637040Orz;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.depend.frontier.FrontierMessage;
import com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ReadTimeServiceImpl implements InterfaceC1099990ecc {
    public final PigeonOptions LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public final Lazy LIZLLL;
    public final C1099730ecC LJ;

    public final List<WeakReference<InterfaceC637040Orz>> LJFF() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1099990ecc
    public final void start() {
        this.LIZIZ.dZ0().registerListener(this.LJ);
    }

    @Override // X.InterfaceC1099990ecc
    public final void stop() {
        this.LIZJ.clear();
        this.LIZIZ.dZ0().removeListener(this.LJ);
    }

    @Override // X.InterfaceC1099990ecc
    public final void LIZIZ(InterfaceC637040Orz observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ArrayList arrayList = new ArrayList();
        synchronized (LJFF()) {
            Iterator<T> it = LJFF().iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null) {
                    arrayList.add(weakReference);
                }
            }
            LJFF().removeAll(arrayList);
            Iterator<WeakReference<InterfaceC637040Orz>> it2 = LJFF().iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!Intrinsics.areEqual(it2.next().get(), observer)) {
                    i++;
                } else if (i >= 0) {
                    return;
                }
            }
            LJFF().add(new WeakReference<>(observer));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r1 < 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r0 = LJFF().remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        return;
     */
    @Override // X.InterfaceC1099990ecc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC637040Orz r6) {
        /*
            r5 = this;
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r3 = r5.LJFF()
            monitor-enter(r3)
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L67
        L17:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r1.get()     // Catch: java.lang.Throwable -> L67
            if (r0 != 0) goto L17
            r4.add(r1)     // Catch: java.lang.Throwable -> L67
            goto L17
        L2d:
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            r0.removeAll(r4)     // Catch: java.lang.Throwable -> L67
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L67
            r1 = 0
        L3d:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L65
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L67
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L54
            goto L57
        L54:
            int r1 = r1 + 1
            goto L3d
        L57:
            if (r1 < 0) goto L65
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L67
            monitor-exit(r3)
            return
        L65:
            monitor-exit(r3)
            return
        L67:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.core.ReadTimeServiceImpl.LJ(X.0Orz):void");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ecC] */
    public ReadTimeServiceImpl(PigeonOptions pigeonOptions, InterfaceC1100100ecn depContext) {
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        this.LIZ = pigeonOptions;
        this.LIZIZ = depContext;
        this.LIZJ = new HashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(223));
        this.LJ = new IFrontierCallBack() { // from class: X.0ecC
            @Override // com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack
            public void onFrontierEvent(int i, JSONObject jSONObject) {
            }

            @Override // com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack
            public final void onReceiveFrontierMessage(FrontierMessage frontierMessage) {
                int i = this.LIZ.LIZ.LIZJ;
                if (frontierMessage != null) {
                    if (frontierMessage.getMethod() == 1011 && frontierMessage.getService() == i) {
                        try {
                            byte[] payload = frontierMessage.getPayload();
                            if (payload == null) {
                                payload = new byte[0];
                            }
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            String str = new String(payload, UTF_8);
                            if (str.length() == 0) {
                                return;
                            }
                            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("conversation_index_list");
                            int length = jSONArrayOptJSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                C1099740ecD c1099740ecD = new C1099740ecD(jSONArrayOptJSONArray.get(i2).toString());
                                this.LIZ.LIZJ(c1099740ecD.LIZJ, c1099740ecD.LIZ, c1099740ecD.LJ, c1099740ecD.LIZLLL, false);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.co.ReadTimeServiceImpl$mTemaiReadMsgObserver$1", "onReceiveFrontierMessage", "java/lang/Exception", ProfileManager.VERSION);
                            PigeonLogger.ee("mTemaiReadMsgObserver", e);
                        }
                    }
                    if (frontierMessage.getMethod() == 1010 && frontierMessage.getService() == i) {
                        try {
                            byte[] payload2 = frontierMessage.getPayload();
                            if (payload2 == null) {
                                payload2 = new byte[0];
                            }
                            Charset UTF_82 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
                            String str2 = new String(payload2, UTF_82);
                            if (str2.length() == 0) {
                                return;
                            }
                            C1099740ecD c1099740ecD2 = new C1099740ecD(str2);
                            try {
                                this.LIZ.LIZJ(c1099740ecD2.LIZJ, c1099740ecD2.LIZ, c1099740ecD2.LJ, c1099740ecD2.LIZLLL, false);
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.co.ReadTimeServiceImpl$mTemaiReadMsgObserver$1", "onReceiveFrontierMessage", "java/lang/Exception", ProfileManager.VERSION);
                                PigeonLogger.ee("mTemaiReadMsgObserver", e);
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1099990ecc
    public final long LIZ(String conversationID, String bizConversationId, String uid, String pigeonBizType, boolean z) {
        String strRelease;
        C1099740ecD c1099740ecD;
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        if ((TextUtils.isEmpty(conversationID) && TextUtils.isEmpty(bizConversationId)) || TextUtils.isEmpty(uid)) {
            return 0L;
        }
        if (this.LIZ.LJJIII) {
            strRelease = conversationID;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bizConversationId);
            sb.append(":biz_type=");
            sb.append(pigeonBizType);
            strRelease = StringBuilderCache.release(sb);
        }
        Long l = this.LIZJ.get(strRelease);
        if (l != null && !z) {
            return l.longValue();
        }
        if (this.LIZ.LJJIII) {
            c1099740ecD = new C1099740ecD(conversationID, conversationID, uid, pigeonBizType);
        } else {
            c1099740ecD = new C1099740ecD(conversationID, bizConversationId, uid, pigeonBizType);
        }
        byte[] bArrLIZIZ = c1099740ecD.LIZIZ();
        if (bArrLIZIZ != null) {
            this.LIZIZ.dZ0().sendFrontierMessage(this.LIZIZ.getAppContext(), "json", this.LIZ.LIZJ, 1010, "", bArrLIZIZ, 0L, CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("cmd", "100"), TuplesKt.to("conversationId", conversationID), TuplesKt.to("bizConversationId", bizConversationId), TuplesKt.to("userId", uid)}));
            return 0L;
        }
        return 0L;
    }

    @Override // X.InterfaceC1099990ecc
    public final boolean LIZJ(long j, String conversationID, String bizConversationId, String pigeonBizType, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        boolean z2 = false;
        if (TextUtils.isEmpty(conversationID) && TextUtils.isEmpty(bizConversationId)) {
            return false;
        }
        if (this.LIZ.LJJIII) {
            strRelease = conversationID;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bizConversationId);
            sb.append(":biz_type=");
            sb.append(pigeonBizType);
            strRelease = StringBuilderCache.release(sb);
        }
        synchronized (this.LIZJ) {
            Long l = this.LIZJ.get(strRelease);
            if (l == null || l.longValue() < j) {
                this.LIZJ.put(strRelease, Long.valueOf(j));
                z2 = true;
            }
        }
        if (z2 && !z) {
            synchronized (LJFF()) {
                Iterator<T> it = LJFF().iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (this.LIZ.LJJIII) {
                        InterfaceC637040Orz interfaceC637040Orz = (InterfaceC637040Orz) weakReference.get();
                        if (interfaceC637040Orz != null) {
                            interfaceC637040Orz.LIZIZ(j, conversationID, pigeonBizType);
                        }
                    } else {
                        InterfaceC637040Orz interfaceC637040Orz2 = (InterfaceC637040Orz) weakReference.get();
                        if (interfaceC637040Orz2 != null) {
                            interfaceC637040Orz2.LIZIZ(j, bizConversationId, pigeonBizType);
                        }
                    }
                }
            }
        }
        return z2;
    }

    @Override // X.InterfaceC1099990ecc
    public final void LIZLLL(long j, String conversationID, String bizConversationId, String otherUid, String pigeonBizType, boolean z) {
        byte[] bArrLIZIZ;
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(otherUid, "otherUid");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        if (j > 0 && (bArrLIZIZ = new C1099740ecD(j, conversationID, bizConversationId, otherUid, pigeonBizType, z).LIZIZ()) != null) {
            this.LIZIZ.dZ0().sendFrontierMessage(this.LIZIZ.getAppContext(), "json", this.LIZ.LIZJ, 1000, "", bArrLIZIZ, 0L, CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("cmd", "100")));
        }
    }
}
