package com.bytedance.sync.v4.presistence;

import X.C0HKM;
import X.C14ZM;
import X.C20328414Zj;
import X.C20329214Zr;
import X.C20331914aI;
import X.C20332614aP;
import X.C20333114aU;
import X.C20333714aa;
import X.C20334314ag;
import X.C20334514ai;
import X.C20334614aj;
import X.C20334714ak;
import X.C20334814al;
import X.C446040HUh;
import X.InterfaceC20332914aS;
import X.InterfaceC20333014aT;
import X.InterfaceC20337014b7;
import X.InterfaceC20337114b8;
import X.InterfaceC20337214b9;
import android.content.Context;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.ConsumeType;
import com.bytedance.sync.v4.protocal.PacketStatus;
import com.bytedance.sync.v4.protocal.TopicType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S0100200_41;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.ALambdaS21S0102000_41;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS38S1100100_41;
import kotlin.jvm.internal.ALambdaS40S1201000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS89S0100100_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes37.dex */
public final class DBServiceImplV4 implements InterfaceC20333014aT {
    public final Context a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.InterfaceC20333014aT
    public final void LIZIZ() {
        LJJIIZI(new ALambdaS872S0100000_41(this, 108));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJII() {
        LJJIIZI(new ALambdaS872S0100000_41(this, 116));
    }

    public final InterfaceC20337114b8 LJJJIL() {
        return (InterfaceC20337114b8) this.e.getValue();
    }

    @Override // X.InterfaceC20333014aT
    public final void LJLI() {
        LJJIIZI(new ALambdaS872S0100000_41(this, 107));
    }

    public final AppDatabaseV4 LJLJJLL() {
        return (AppDatabaseV4) this.c.getValue();
    }

    public final C446040HUh LJLJL() {
        return (C446040HUh) this.i.getValue();
    }

    public final InterfaceC20337014b7 LJLJLJ() {
        return (InterfaceC20337014b7) this.f.getValue();
    }

    public final InterfaceC20337214b9 LJLJLLL() {
        return (InterfaceC20337214b9) this.d.getValue();
    }

    @Override // X.InterfaceC20333014aT
    public final void LJFF(long j) {
        LJJIIZI(new ALambdaS89S0100100_41(this, j, 0));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJIIIZ(C20333714aa it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LJJIIZI(new ALambdaS566S0200000_41(this, it, 54));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJIJI(C20334714ak item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LJJIIZI(new ALambdaS566S0200000_41(this, item, 58));
    }

    @Override // X.InterfaceC20333014aT
    public final C20334314ag LJIL(long j) {
        return (C20334314ag) LJJIIZI(new ALambdaS89S0100100_41(this, j, 1));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJJIII(ArrayList<C20334614aj> historyLogs) {
        Intrinsics.checkNotNullParameter(historyLogs, "historyLogs");
        LJJIIZI(new ALambdaS566S0200000_41(this, (DBServiceImplV4) historyLogs, (ArrayList<C20334614aj>) 57));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJJIJLIJ(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        LJJIIZI(new ALambdaS566S0200000_41(this, (DBServiceImplV4) items, (List<? extends C20334614aj>) 59));
    }

    @Override // X.InterfaceC20333014aT
    public final void LJJJI(List<? extends C20334614aj> deleteHistoryLogs) {
        Intrinsics.checkNotNullParameter(deleteHistoryLogs, "deleteHistoryLogs");
        LJJIIZI(new ALambdaS566S0200000_41(this, (DBServiceImplV4) deleteHistoryLogs, (List<? extends C20334614aj>) 55));
    }

    @Override // X.InterfaceC20333014aT
    public final List<C20334314ag> LJIIJJI(List<String> syncIds) {
        Intrinsics.checkNotNullParameter(syncIds, "syncIds");
        List<C20334314ag> list = (List) LJJIIZI(new ALambdaS566S0200000_41(this, (DBServiceImplV4) syncIds, (List<? extends C20334614aj>) 61));
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final boolean LJIILLIIL(List<? extends C20334514ai> obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Boolean bool = (Boolean) LJJIIZI(new ALambdaS566S0200000_41(this, (DBServiceImplV4) obj, (List<? extends C20334614aj>) 56));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC20333014aT
    public final List<C20334314ag> LJIIZILJ(C20328414Zj deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        List<C20334314ag> list = (List) LJJIIZI(new ALambdaS566S0200000_41(this, deviceInfo, 60));
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final boolean LJIJJLI(String syncId) {
        Intrinsics.checkNotNullParameter(syncId, "syncId");
        Boolean bool = (Boolean) LJJIIZI(new ALambdaS217S1100000_41(this, syncId, 10));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJIIJZLJL(final String syncId) {
        Intrinsics.checkNotNullParameter(syncId, "syncId");
        final int i = 100;
        Object objLJJIIZI = LJJIIZI(new Function0<List<C20334714ak>>() { // from class: com.bytedance.sync.v4.presistence.DBServiceImplV4$queryDistributeMsgs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<C20334714ak> invoke() {
                return this.this$0.LJLJLLL().LJII(i, syncId);
            }
        });
        if (objLJJIIZI != null) {
            return TypeIntrinsics.asMutableList(objLJJIIZI);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.sync.v4.presistence.table.UploadItemV4>");
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJLIIIIJ(int i) {
        List list = (List) LJJIIZI(new ALambdaS21S0102000_41(this, 50, i, 8));
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public DBServiceImplV4(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = "[DBServiceImplV4] ";
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 110));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 115));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 109));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 114));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 111));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 113));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 112));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:3:0x0009, B:5:0x001a, B:10:0x0027, B:12:0x002f, B:14:0x0037, B:27:0x00af, B:16:0x0041, B:22:0x007b, B:23:0x0083, B:26:0x00a5), top: B:46:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LJJIIZI(kotlin.jvm.functions.Function0<? extends T> r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sync.v4.presistence.DBServiceImplV4.LJJIIZI(kotlin.jvm.functions.Function0):java.lang.Object");
    }

    @Override // X.InterfaceC20333014aT
    public final void LJI(long j, long j2) {
        LJJIIZI(new ALambdaS15S0100200_41(this, j, j2, 0));
    }

    @Override // X.InterfaceC20333014aT
    public final C20333714aa LJ(long j, String syncId) {
        Intrinsics.checkNotNullParameter(syncId, "syncId");
        C20333714aa c20333714aa = (C20333714aa) LJJIIZI(new ALambdaS38S1100100_41(this, syncId, j, 1));
        if (c20333714aa == null) {
            return new C20333714aa();
        }
        return c20333714aa;
    }

    @Override // X.InterfaceC20333014aT
    public final void LJJLIL(ArrayList<C20334514ai> logs, C20334314ag newCursor) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(newCursor, "newCursor");
        LJJIIZI(new ALambdaS315S0300000_41(this, (DBServiceImplV4) logs, (ArrayList<C20334514ai>) newCursor, (C20334314ag) 10));
    }

    @Override // X.InterfaceC20333014aT
    public final boolean LJJLL(C20333714aa snapshot, List<? extends C20334514ai> syncLogs) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(syncLogs, "syncLogs");
        Boolean bool = (Boolean) LJJIIZI(new ALambdaS315S0300000_41(this, (DBServiceImplV4) snapshot, (C20333714aa) syncLogs, (List<? extends C20334514ai>) 11));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJJLIIL(Bucket bucket, String did) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(did, "did");
        List list = (List) LJJIIZI(new ALambdaS40S1201000_41(this, bucket, did, 100, 2));
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJLIIIJJI(final int i, final long j, final long j2) {
        final int i2 = 50;
        List list = (List) LJJIIZI(new Function0<List<? extends C20334514ai>>() { // from class: com.bytedance.sync.v4.presistence.DBServiceImplV4$querySyncLogsByBusiness$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends C20334514ai> invoke() {
                try {
                    return this.this$0.LJLJLJ().LJI(j, i2, ConsumeType.OneByOne, i, j2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.v4.presistence.DBServiceImplV4$querySyncLogsByBusiness$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Intrinsics.stringPlus(this.this$0.b, Log.getStackTraceString(th)));
                    C20329214Zr.LIZJ().ensureNotReachHere(th, th.getMessage());
                    return Collections.emptyList();
                }
            }
        });
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final void LJLILLLLZI(List<C20334314ag> syncCursors, List<String> pendingDelete, List<? extends C20334814al> businesses) {
        Intrinsics.checkNotNullParameter(syncCursors, "syncCursors");
        Intrinsics.checkNotNullParameter(pendingDelete, "pendingDelete");
        Intrinsics.checkNotNullParameter(businesses, "businesses");
        LJJIIZI(new ALambdaS160S0400000_41(this, (DBServiceImplV4) businesses, (List<? extends C20334814al>) syncCursors, (List<C20334314ag>) pendingDelete, (List<String>) 6));
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJIZ(final Bucket bucket, final String did, final String uid) {
        final int i = 100;
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(uid, "uid");
        List list = (List) LJJIIZI(new Function0<List<? extends C20334714ak>>() { // from class: com.bytedance.sync.v4.presistence.DBServiceImplV4$queryUploadMsgByDeviceInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends C20334714ak> invoke() {
                return this.this$0.LJLJLLL().LJIIJJI(bucket, did, uid, i);
            }
        });
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final boolean LJJL(List<? extends C20334714ak> undistributedUploads, C20334314ag syncCursor, List<? extends C20334714ak> pendingDeleteList) {
        Intrinsics.checkNotNullParameter(undistributedUploads, "undistributedUploads");
        Intrinsics.checkNotNullParameter(syncCursor, "syncCursor");
        Intrinsics.checkNotNullParameter(pendingDeleteList, "pendingDeleteList");
        Boolean bool = (Boolean) LJJIIZI(new ALambdaS160S0400000_41(this, (DBServiceImplV4) undistributedUploads, pendingDeleteList, (List<? extends C20334714ak>) syncCursor, (C20334314ag) 7));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC20333014aT
    public final List LJJJJLI(final Set syncIds, final PacketStatus packetStatus, final int i, final long j) {
        final int i2 = 100;
        Intrinsics.checkNotNullParameter(syncIds, "syncIds");
        Intrinsics.checkNotNullParameter(packetStatus, "packetStatus");
        List list = (List) LJJIIZI(new Function0<List<? extends C20334514ai>>() { // from class: com.bytedance.sync.v4.presistence.DBServiceImplV4$querySyncLogs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends C20334514ai> invoke() {
                return this.this$0.LJLJLJ().LJII(syncIds, packetStatus, i2, i, j);
            }
        });
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC20333014aT
    public final List<C20334614aj> LJJLIIJ(final TopicType topicType, final long j, final String str, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(topicType, "topicType");
        final int i2 = -1;
        try {
            List listEmptyList = (List) LJJIIZI(new Function0<List<? extends C20334614aj>>() { // from class: com.bytedance.sync.v4.presistence.DBServiceImplV4$queryHistorySyncLog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C20334614aj> invoke() {
                    try {
                        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                        int i3 = C20333114aU.LIZ[topicType.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    return CollectionsKt__CollectionsKt.emptyList();
                                }
                                InterfaceC20332914aS interfaceC20332914aS = (InterfaceC20332914aS) this.g.getValue();
                                String str2 = deviceInfo.LIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "deviceInfo.did");
                                String str3 = deviceInfo.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str3, "deviceInfo.uid");
                                return interfaceC20332914aS.LJ(str2, str3, j, topicType, i2);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(j);
                            sb.append(':');
                            sb.append((Object) str);
                            String strRelease = StringBuilderCache.release(sb);
                            InterfaceC20332914aS interfaceC20332914aS2 = (InterfaceC20332914aS) this.g.getValue();
                            String str4 = deviceInfo.LIZ;
                            Intrinsics.checkNotNullExpressionValue(str4, "deviceInfo.did");
                            String str5 = deviceInfo.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(str5, "deviceInfo.uid");
                            return interfaceC20332914aS2.LIZLLL(str4, str5, j, topicType, strRelease, i2);
                        }
                        InterfaceC20332914aS interfaceC20332914aS3 = (InterfaceC20332914aS) this.g.getValue();
                        String str6 = deviceInfo.LIZ;
                        Intrinsics.checkNotNullExpressionValue(str6, "deviceInfo.did");
                        String str7 = deviceInfo.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str7, "deviceInfo.uid");
                        return interfaceC20332914aS3.LIZIZ(str6, str7, j, topicType, i2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sy.v4.presistence.DBServiceImplV4$queryHistorySyncLog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        C20332614aP.LIZIZ(Intrinsics.stringPlus(this.b, Log.getStackTraceString(th)));
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                }
            });
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj : listEmptyList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i3 >= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(obj);
                }
                i3 = i4;
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.presistence.DBServiceImplV4", "queryDeleteHistorySyncLog", "java/lang/Throwable", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(this.b, Log.getStackTraceString(th)));
            C20331914aI.LIZLLL(th, Intrinsics.stringPlus("deleteLimitHistorySyncLog failed, error: ", Log.getStackTraceString(th)));
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
