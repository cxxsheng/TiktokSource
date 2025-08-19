package com.oplus.channel.client;

import X.C0H2D;
import X.C0H58;
import X.C2214631BfG;
import X.C2214651BfI;
import X.C2214671BfK;
import X.InterfaceC2214621BfF;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.channel.client.ClientProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class ClientProxy implements InterfaceC2214621BfF {
    public static final /* synthetic */ int LJIIJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final IClient LIZJ;
    public final Lazy LIZLLL;
    public final Uri LJ;
    public final CopyOnWriteArrayList<String> LJFF;
    public boolean LJI;
    public final String LJII;
    public final AtomicBoolean LJIIIIZZ;
    public final c LJIIIZ;

    /* loaded from: classes36.dex */
    public static final class ActionIdentify {
        public final String action;
        public final String cardId;
        public final String hostId;
        public final String type;

        public ActionIdentify(String type, String cardId, String hostId, String action) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(hostId, "hostId");
            Intrinsics.checkNotNullParameter(action, "action");
            this.type = type;
            this.cardId = cardId;
            this.hostId = hostId;
            this.action = action;
        }

        private Object[] getObjects() {
            return new Object[]{this.type, this.cardId, this.hostId, this.action};
        }

        public final ActionIdentify copy(String type, String cardId, String hostId, String action) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(hostId, "hostId");
            Intrinsics.checkNotNullParameter(action, "action");
            return new ActionIdentify(type, cardId, hostId, action);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ActionIdentify) {
                return CheckNpe.checkEqual(((ActionIdentify) obj).getObjects(), getObjects());
            }
            return false;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getCardId() {
            return this.cardId;
        }

        public final String getHostId() {
            return this.hostId;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ClientProxy$ActionIdentify:%s,%s,%s,%s", getObjects());
        }
    }

    /* loaded from: classes36.dex */
    public static final class a {
    }

    /* loaded from: classes36.dex */
    public static final class b {
        public final List<C2214651BfI> LIZ;
        public final boolean LIZIZ;

        public b(List<C2214651BfI> commandClients, boolean z) {
            Intrinsics.checkNotNullParameter(commandClients, "commandClients");
            this.LIZ = commandClients;
            this.LIZIZ = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.LIZ, bVar.LIZ) && this.LIZIZ == bVar.LIZIZ;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            boolean z = this.LIZIZ;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode + i;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PullResult(commandClients=");
            sb.append(this.LIZ);
            sb.append(", idleState=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    public static ContentProviderClient LJI(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1101406789);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(str);
    }

    public final b LIZIZ(Bundle bundle) {
        byte[] byteArray;
        boolean z;
        boolean z2 = bundle != null && bundle.getBoolean("RESULT_BATCH_CALLBACK_SUPPORT");
        if (z2 != this.LJIIIIZZ.get()) {
            this.LJIIIIZZ.set(z2);
            C0H58.LIZ(Intrinsics.stringPlus("handlePullCommand batchCallBackSupport is ", Boolean.valueOf(z2)));
        }
        if (bundle == null) {
            byteArray = null;
            z = false;
        } else {
            byteArray = bundle.getByteArray("RESULT_COMMAND_LIST");
            z = bundle.getBoolean("RESULT_IDLE_STATE", false);
        }
        if (byteArray == null) {
            C0H58.LJ("pullCommand, result.byteArray is null");
            return new b(CollectionsKt__CollectionsKt.emptyList(), z);
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        ArrayList arrayList = new ArrayList();
        try {
            try {
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                if (parcelObtain.readInt() == 1) {
                    int i2 = parcelObtain.readInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        parcelObtain.readInt();
                        int i4 = parcelObtain.readInt();
                        parcelObtain.readInt();
                        String string = parcelObtain.readString();
                        if (string == null) {
                            string = "";
                        }
                        parcelObtain.readInt();
                        byte[] bArr = new byte[parcelObtain.readInt()];
                        parcelObtain.readByteArray(bArr);
                        arrayList.add(new C2214651BfI(i4, string, bArr));
                        C2214671BfK.LIZ(parcelObtain);
                    }
                }
            } catch (Exception e2) {
                C0H58.LIZJ(Intrinsics.stringPlus("handlePullCommand Exception : ", e2.getMessage()));
            }
            parcelObtain.recycle();
            return new b(arrayList, z);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public final void LIZJ(Function0 function0) {
        Object objCreateFailure;
        try {
            function0.invoke();
            objCreateFailure = Unit.INSTANCE;
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Intrinsics.stringPlus(this.LJII, "_ERR");
            C0H58.LIZJ(Intrinsics.stringPlus("executorService has error:", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    public final class i extends Lambda implements Function0<Unit> {
        public final /* synthetic */ byte[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(byte[] bArr) {
            super(0);
            this.b = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public final void a() {
            ClientProxy.this.LIZJ.request(this.b);
        }
    }

    public final class m extends Lambda implements Function0<Unit> {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public final void a() {
            ClientProxy.this.LIZJ.unObserve(this.b);
        }
    }

    public final class e extends Lambda implements Function0<Unit> {
        public final /* synthetic */ String b;
        public final /* synthetic */ byte[] c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, byte[] bArr) {
            super(0);
            this.b = str;
            this.c = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public final void a() {
            ClientProxy clientProxy = ClientProxy.this;
            IClient iClient = clientProxy.LIZJ;
            String str = this.b;
            iClient.observe(str, this.c, new a(clientProxy, str));
        }

        public static final class a extends Lambda implements Function1<byte[], Unit> {
            public final /* synthetic */ ClientProxy a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClientProxy clientProxy, String str) {
                super(1);
                this.a = clientProxy;
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) throws RemoteException {
                a(bArr);
                return Unit.INSTANCE;
            }

            public final void a(byte[] result) throws RemoteException {
                Intrinsics.checkNotNullParameter(result, "result");
                ContentProviderClient contentProviderClientLJFF = this.a.LJFF();
                if (contentProviderClientLJFF == null) {
                    ClientProxy clientProxy = this.a;
                    String str = this.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processObserve resUri=");
                    sb.append(str);
                    sb.append(", serverAuthority: ");
                    sb.append(clientProxy.LIZ);
                    sb.append(", providerClient is null.");
                    C0H58.LIZLLL(StringBuilderCache.release(sb));
                    return;
                }
                String str2 = this.a.LIZIZ;
                Bundle bundle = new Bundle();
                String str3 = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("processObserve resUri=");
                sb2.append(str3);
                sb2.append(", size is: ");
                sb2.append(result.length);
                C0H58.LIZLLL(StringBuilderCache.release(sb2));
                bundle.putString("RESULT_CALLBACK_ID", str3);
                bundle.putByteArray("RESULT_CALLBACK_DATA", result);
                contentProviderClientLJFF.call("callback", str2, bundle);
                contentProviderClientLJFF.close();
            }
        }
    }

    public final class g extends Lambda implements Function0<Unit> {
        public final /* synthetic */ String b;
        public final /* synthetic */ byte[] c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, byte[] bArr) {
            super(0);
            this.b = str;
            this.c = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public final void a() {
            C0H58.LIZLLL(Intrinsics.stringPlus("processReplaceObserve--resUri: ", this.b));
            ClientProxy clientProxy = ClientProxy.this;
            IClient iClient = clientProxy.LIZJ;
            String str = this.b;
            iClient.replaceObserve(str, this.c, new a(clientProxy, str));
        }

        public static final class a extends Lambda implements Function1<byte[], Unit> {
            public final /* synthetic */ ClientProxy a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClientProxy clientProxy, String str) {
                super(1);
                this.a = clientProxy;
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) throws RemoteException {
                a(bArr);
                return Unit.INSTANCE;
            }

            public final void a(byte[] result) throws RemoteException {
                Intrinsics.checkNotNullParameter(result, "result");
                ContentProviderClient contentProviderClientLJFF = this.a.LJFF();
                if (contentProviderClientLJFF == null) {
                    return;
                }
                String str = this.a.LIZIZ;
                Bundle bundle = new Bundle();
                bundle.putString("RESULT_CALLBACK_ID", this.b);
                bundle.putByteArray("RESULT_CALLBACK_DATA", result);
                contentProviderClientLJFF.call("callback", str, bundle);
                contentProviderClientLJFF.close();
            }
        }
    }

    public final class k extends Lambda implements Function0<Unit> {
        public final /* synthetic */ C2214651BfI b;
        public final /* synthetic */ byte[] c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2214651BfI c2214651BfI, byte[] bArr) {
            super(0);
            this.b = c2214651BfI;
            this.c = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public final void a() {
            C0H58.LIZLLL(Intrinsics.stringPlus("processRequestOnce: cmd=", this.b));
            ClientProxy clientProxy = ClientProxy.this;
            clientProxy.LIZJ.requestOnce(this.c, new a(clientProxy, this.b));
        }

        public static final class a extends Lambda implements Function1<byte[], Unit> {
            public final /* synthetic */ ClientProxy a;
            public final /* synthetic */ C2214651BfI b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClientProxy clientProxy, C2214651BfI c2214651BfI) {
                super(1);
                this.a = clientProxy;
                this.b = c2214651BfI;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) throws RemoteException {
                a(bArr);
                return Unit.INSTANCE;
            }

            public final void a(byte[] result) throws RemoteException {
                Intrinsics.checkNotNullParameter(result, "result");
                ContentProviderClient contentProviderClientLJFF = this.a.LJFF();
                if (contentProviderClientLJFF == null) {
                    return;
                }
                String str = this.a.LIZIZ;
                Bundle bundle = new Bundle();
                bundle.putString("RESULT_CALLBACK_ID", this.b.LIZIZ);
                bundle.putByteArray("RESULT_CALLBACK_DATA", result);
                contentProviderClientLJFF.call("callback", str, bundle);
                contentProviderClientLJFF.close();
            }
        }
    }

    public final void LJII() {
        C0H2D c0h2dLIZ = C0H2D.LIZJ.LIZ();
        Runnable runnable = new Runnable() { // from class: X.1BfH
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                Object objCreateFailure2;
                ContentResolver contentResolver;
                ClientProxy this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.LJI) {
                    C0H58.LIZ("tryRegisterContentObserver");
                    try {
                        Context context = (Context) this$0.LIZLLL.getValue();
                        if (context != null && (contentResolver = context.getContentResolver()) != null) {
                            ClientProxy.LIZLLL(contentResolver, this$0.LJ, this$0.LJIIIZ);
                        }
                        this$0.LJI = false;
                        objCreateFailure2 = Unit.INSTANCE;
                        kotlin.Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        objCreateFailure2 = ResultKt.createFailure(th);
                        kotlin.Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl != null) {
                        C0H58.LIZJ(Intrinsics.stringPlus("try registerContentObserver error ", thM1869exceptionOrNullimpl.getMessage()));
                        this$0.LJI = true;
                    }
                }
                try {
                    ContentProviderClient contentProviderClientLJFF = this$0.LJFF();
                    if (contentProviderClientLJFF == null) {
                        C0H58.LIZLLL("pullCommand with null client ");
                        objCreateFailure = new ClientProxy.b(CollectionsKt__CollectionsKt.emptyList(), false);
                    } else {
                        Bundle bundleCall = contentProviderClientLJFF.call("pullCommand", this$0.LIZIZ, null);
                        contentProviderClientLJFF.close();
                        objCreateFailure = this$0.LIZIZ(bundleCall);
                    }
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    objCreateFailure = ResultKt.createFailure(th2);
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl2 = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pullAndRunCommand exception = ");
                    sb.append((Object) thM1869exceptionOrNullimpl2.getMessage());
                    sb.append(' ');
                    C0H58.LIZJ(StringBuilderCache.release(sb));
                }
                ClientProxy.b bVar = new ClientProxy.b(CollectionsKt__CollectionsKt.emptyList(), true);
                if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bVar;
                }
                ClientProxy.b bVar2 = (ClientProxy.b) objCreateFailure;
                if (bVar2.LIZIZ) {
                    C0H58.LIZLLL("pullAndRunCommand pullResult.idleState = true ");
                    return;
                }
                List<C2214651BfI> list = bVar2.LIZ;
                C0H58.LIZLLL(Intrinsics.stringPlus("pullAndRunCommand commandList = ", list));
                this$0.LJ(list);
            }
        };
        Handler handler = c0h2dLIZ.LIZIZ;
        if (handler == null || Boolean.valueOf(handler.post(runnable)) == null) {
            synchronized (C0H2D.class) {
                Handler handler2 = c0h2dLIZ.LIZIZ;
                if (handler2 == null || Boolean.valueOf(handler2.post(runnable)) == null) {
                    C0H58.LIZ("post handler is null, add to map.");
                    c0h2dLIZ.LIZ.put(runnable, 0L);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.ContentProviderClient LJFF() {
        /*
            r11 = this;
            java.util.concurrent.CountDownLatch r0 = com.oplus.channel.client.a.LIZ
            com.oplus.channel.client.IClientUserContext r1 = com.oplus.channel.client.a.LJ
            r2 = 0
            if (r1 == 0) goto Lf
            java.lang.String r0 = r11.LIZ
            android.content.ContentProviderClient r0 = r1.acquireUnstableContentProviderClient(r0)
            if (r0 != 0) goto L63
        Lf:
            kotlin.Lazy r0 = r11.LIZLLL
            java.lang.Object r0 = r0.getValue()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L64
            android.content.ContentResolver r7 = r0.getContentResolver()
            if (r7 == 0) goto L64
            java.lang.String r2 = r11.LIZ
            r3 = 240008(0x3a988, float:3.36323E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L82
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L82
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)Landroid/content/ContentProviderClient;"
            r10.<init>(r1, r0)
            r0 = 876737065(0x3441f229, float:1.8062623E-7)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 240008(0x3a988, float:3.36323E-40)
            java.lang.String r5 = "android/content/ContentResolver"
            java.lang.String r6 = "acquireUnstableContentProviderClient"
            java.lang.String r9 = "android.content.ContentProviderClient"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r1.getReturnValue()
            android.content.ContentProviderClient r0 = (android.content.ContentProviderClient) r0
        L63:
            r2 = r0
        L64:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getProviderClient, providerClient="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", serverAuthority="
            r1.append(r0)
            java.lang.String r0 = r11.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0H58.LIZ(r0)
            return r2
        L82:
            android.content.ContentProviderClient r0 = r7.acquireUnstableContentProviderClient(r2)
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.channel.client.ClientProxy.LJFF():android.content.ContentProviderClient");
    }

    public static final class c extends ContentObserver {
        public AsyncContext _async_context;

        public c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChange selfChange = [");
                sb.append(z);
                sb.append(']');
                C0H58.LIZ(StringBuilderCache.release(sb));
                ClientProxy.this.LJII();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x024a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.List<X.C2214651BfI> r16) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.channel.client.ClientProxy.LJ(java.util.List):void");
    }

    public static void LIZLLL(ContentResolver contentResolver, Uri uri, c cVar) {
        if (cVar != null) {
            CallbackContextCarrier.captureAndSet(cVar);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, cVar};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1102436031);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, cVar);
    }

    public ClientProxy(String serverAuthority, String str, IClient iClient) {
        Lazy<?> lazy;
        String clientName = str;
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(iClient, "iClient");
        this.LIZ = serverAuthority;
        this.LIZIZ = clientName;
        this.LIZJ = iClient;
        ConcurrentHashMap<KClass<?>, Lazy<?>> concurrentHashMap = C2214631BfG.LIZ;
        if (concurrentHashMap.get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the class of [");
            sb.append((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName());
            sb.append("] are not injected");
            C2214631BfG.LIZ(StringBuilderCache.release(sb));
            lazy = new Lazy<Context>() { // from class: X.0IQB
                @Override // kotlin.Lazy
                public final Context getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public final boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        this.LIZLLL = lazy;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content://");
        sb2.append(serverAuthority);
        sb2.append("/pull/");
        sb2.append(clientName);
        this.LJ = Uri.parse(StringBuilderCache.release(sb2));
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = true;
        try {
            clientName = (String) StringsKt__StringsKt.split$default((CharSequence) clientName, new String[]{"."}, false, 0, 6, (Object) null).get(r1.size() - 1);
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            if (kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                C0H58.LIZ(Intrinsics.stringPlus("client name is ", clientName));
            }
        }
        this.LJII = Intrinsics.stringPlus("ClientProxy.", clientName);
        this.LJIIIIZZ = new AtomicBoolean(false);
        C0H2D c0h2dLIZ = C0H2D.LIZJ.LIZ();
        C0H58.LIZ(Intrinsics.stringPlus("getHandler, handler: ", c0h2dLIZ.LIZIZ));
        this.LJIIIZ = new c(c0h2dLIZ.LIZIZ);
        LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009d A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x003d, B:9:0x0048, B:11:0x004e, B:25:0x0088, B:36:0x00a3, B:37:0x00a7, B:33:0x0099, B:34:0x009c, B:35:0x009d, B:14:0x0058, B:16:0x005f, B:18:0x0069, B:20:0x0079, B:24:0x0084, B:28:0x008e, B:29:0x0095, B:31:0x0097), top: B:51:0x003d, inners: #0, #1 }] */
    @Override // X.InterfaceC2214621BfF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r9, java.util.List<java.lang.String> r10, byte[] r11) {
        /*
            r8 = this;
            java.lang.String r0 = "clientName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "callbackIds"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.LJIIIIZZ
            boolean r0 = r0.get()
            r5 = 0
            if (r0 != 0) goto L1e
            java.lang.String r0 = "batchCallback not batchCallBackSupport"
            X.C0H58.LJ(r0)
            return r5
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "batchCallback clientName:"
            r1.append(r3)
            r1.append(r9)
            java.lang.String r0 = " callbackIds:"
            r1.append(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r10)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0H58.LIZ(r0)
            kotlin.Lazy r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Laf
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> Laf
            r4 = 0
            if (r0 == 0) goto L9d
            android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: java.lang.Throwable -> Laf
            if (r1 == 0) goto L9d
            java.lang.String r0 = r8.LIZ     // Catch: java.lang.Throwable -> Laf
            android.content.ContentProviderClient r2 = LJI(r1, r0)     // Catch: java.lang.Throwable -> Laf
            if (r2 == 0) goto L9d
            java.lang.String r7 = "batch_callback"
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L96
            r6.<init>()     // Catch: java.lang.Throwable -> L96
            java.lang.String r1 = "RESULT_CALLBACK_ID_LIST"
            java.lang.String[] r0 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L96
            java.util.ArrayList r10 = (java.util.ArrayList) r10     // Catch: java.lang.Throwable -> L96
            java.lang.Object[] r0 = r10.toArray(r0)     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L8e
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L96
            r6.putStringArray(r1, r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "RESULT_CALLBACK_DATA"
            r6.putByteArray(r0, r11)     // Catch: java.lang.Throwable -> L96
            android.os.Bundle r1 = r2.call(r7, r9, r6)     // Catch: java.lang.Throwable -> L96
            if (r1 == 0) goto L83
            java.lang.String r0 = "batch_call_result"
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L96
            if (r0 != 0) goto L83
            r0 = 1
            goto L84
        L83:
            r0 = 0
        L84:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L96
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r4)     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L9d
            goto La3
        L8e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L96
            throw r1     // Catch: java.lang.Throwable -> L96
        L96:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L98
        L98:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r1)     // Catch: java.lang.Throwable -> Laf
            throw r0     // Catch: java.lang.Throwable -> Laf
        L9d:
            java.lang.String r0 = "batchCallback with null client"
            X.C0H58.LJ(r0)     // Catch: java.lang.Throwable -> Laf
            goto La7
        La3:
            boolean r5 = r0.booleanValue()     // Catch: java.lang.Throwable -> Laf
        La7:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> Laf
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> Laf
            goto Lb7
        Laf:
            r0 = move-exception
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r4)
        Lb7:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r0 == 0) goto Lca
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "batchCallback error "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            X.C0H58.LIZJ(r0)
        Lca:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Ld3
            r4 = r1
        Ld3:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r2 = r4.booleanValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r1.append(r9)
            java.lang.String r0 = " batchCallResult:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0H58.LIZ(r0)
            boolean r0 = r4.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.channel.client.ClientProxy.LIZ(java.lang.String, java.util.List, byte[]):boolean");
    }
}
