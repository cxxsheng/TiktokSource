package com.bytedance.bmf_mods_lite.downloader.custom;

import X.C1034703uQ;
import X.C459740Hth;
import X.C461620Hwj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class a {
    public static final ConcurrentHashMap<String, ICustomDavinciRequester> LIZ = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.bmf_mods_lite.downloader.custom.a$a, reason: collision with other inner class name */
    /* loaded from: classes17.dex */
    public static final class C0081a implements Callback<C1034703uQ> {
        public final /* synthetic */ Function3 a;

        public C0081a(Function3 function3) {
            this.a = function3;
        }

        @Override // com.bytedance.retrofit2.Callback
        public final void onFailure(Call<C1034703uQ> call, Throwable t2) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t2, "t");
            this.a.invoke(-4000, t2.getMessage(), null);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
        @Override // com.bytedance.retrofit2.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onResponse(com.bytedance.retrofit2.Call<X.C1034703uQ> r8, com.bytedance.retrofit2.SsResponse<X.C1034703uQ> r9) {
            /*
                r7 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.String r0 = "response"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                boolean r0 = r9.isSuccessful()
                r3 = 0
                if (r0 == 0) goto Lad
                java.lang.Object r0 = r9.body()
                X.03uQ r0 = (X.C1034703uQ) r0
                int r0 = r0.LIZJ()
                if (r0 != 0) goto L95
                java.lang.Object r0 = r9.body()
                X.03uQ r0 = (X.C1034703uQ) r0
                X.032F r0 = r0.LIZ()
                r6 = 0
                r5 = 1
                if (r0 == 0) goto L87
                X.032E r0 = r0.LIZ()
                if (r0 == 0) goto L87
                java.util.List r4 = r0.LIZ()
                if (r4 == 0) goto L87
                boolean r0 = r4 instanceof java.util.Collection
                if (r0 == 0) goto L56
                r0 = r4
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L56
            L44:
                boolean r0 = r4.isEmpty()
                if (r0 != 0) goto L87
                kotlin.jvm.functions.Function3 r2 = r7.a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                java.lang.String r0 = ""
                r2.invoke(r1, r0, r4)
                return
            L56:
                java.util.Iterator r2 = r4.iterator()
            L5a:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L44
                java.lang.Object r0 = r2.next()
                X.0b7u r0 = (X.C965630b7u) r0
                X.0b6M r1 = r0.LIZ()
                if (r1 == 0) goto L87
                java.lang.String r0 = r1.LIZIZ()
                if (r0 == 0) goto L87
                int r0 = r0.length()
                if (r0 == 0) goto L87
                java.util.List r0 = r1.LIZJ()
                if (r0 == 0) goto L87
                boolean r0 = r0.isEmpty()
                r0 = r0 ^ 1
                if (r0 != r5) goto L87
                goto L5a
            L87:
                kotlin.jvm.functions.Function3 r2 = r7.a
                r0 = -4001(0xfffffffffffff05f, float:NaN)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.lang.String r0 = "Response is successful but malformed"
                r2.invoke(r1, r0, r3)
                return
            L95:
                kotlin.jvm.functions.Function3 r2 = r7.a
                java.lang.Object r0 = r9.body()
                X.03uQ r0 = (X.C1034703uQ) r0
                int r0 = r0.LIZJ()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.lang.String r0 = r9.message()
                r2.invoke(r1, r0, r3)
                return
            Lad:
                kotlin.jvm.functions.Function3 r2 = r7.a
                r0 = -4002(0xfffffffffffff05e, float:NaN)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.lang.String r0 = r9.message()
                r2.invoke(r1, r0, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.downloader.custom.a.C0081a.onResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
        }
    }

    public static boolean LIZ(File file, List list) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(file, "file");
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String host = (String) it.next();
            C459740Hth.LIZJ(file);
            Throwable th = null;
            if (!StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "?", false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(host);
                sb.append("?module=model");
                host = StringBuilderCache.release(sb);
            }
            try {
                Intrinsics.checkNotNullParameter(host, "host");
                Object objCreate = RetrofitUtils.getSsRetrofit(host).create(IDownloadRequester.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "RetrofitUtils.getSsRetro…oadRequester::class.java)");
                SsResponse<TypedInput> response = ((IDownloadRequester) objCreate).downloadFile().execute();
                Intrinsics.checkNotNullExpressionValue(response, "response");
                if (response.isSuccessful()) {
                    InputStream ins = response.body().in();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            Intrinsics.checkNotNullExpressionValue(ins, "ins");
                            ByteStreamsKt.copyTo$default(ins, fileOutputStream, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(ins, null);
                            z = true;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.dow.cus2.CustomDavinciRepo", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    CloseableKt.closeFinally(fileOutputStream, th);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                th = null;
                            }
                        }
                    } finally {
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Download with url ");
                    sb2.append(host);
                    sb2.append(" failed, code: ");
                    sb2.append(response.code());
                    sb2.append(", msg: ");
                    sb2.append(response.message());
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb2));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.bmf_mods_lite.dow.cus2.CustomDavinciRepo", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th5);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Download with url ");
                sb3.append(host);
                sb3.append(" failed, ");
                sb3.append(thM1869exceptionOrNullimpl.getMessage());
                C461620Hwj.LIZIZ(StringBuilderCache.release(sb3));
            }
            if (z) {
                break;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(String host, String accessKey, String modelName, String deviceType, String str, String str2, String str3, String str4, Function3 callback) {
        Call<C1034703uQ> callArithmetics;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, ICustomDavinciRequester> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(host)) {
            ICustomDavinciRequester.LIZ.getClass();
            Object objCreate = RetrofitUtils.getSsRetrofit(host).create(ICustomDavinciRequester.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "RetrofitUtils.getSsRetro…nciRequester::class.java)");
            concurrentHashMap.put(host, objCreate);
        }
        ICustomDavinciRequester iCustomDavinciRequester = (ICustomDavinciRequester) concurrentHashMap.get(host);
        if (iCustomDavinciRequester != null && (callArithmetics = iCustomDavinciRequester.arithmetics(accessKey, modelName, deviceType, str, str2, str3, str4, "11.0.0", 1, "android", "501090")) != null) {
            callArithmetics.enqueue(new C0081a(callback));
        }
    }
}
