package com.bytedance.lynx.hybrid.resource.loader;

import X.AbstractC1562920qfH;
import X.C1562040qdr;
import X.C1562170qe4;
import X.C1562300qeH;
import X.C1562560qeh;
import X.C1562850qfA;
import X.C1562950qfK;
import X.C1563220qfl;
import X.C1563250qfo;
import X.C1563330qfw;
import X.C595820NIj;
import X.InterfaceC1562110qdy;
import X.InterfaceC1562220qe9;
import X.InterfaceC1562910qfG;
import X.InterfaceC595830NIk;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.model.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoLoader extends AbstractC1562920qfH {
    public final String LIZ = "GECKO";

    @Override // X.AbstractC1562920qfH, com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    public final String LJ(TaskConfig taskConfig) {
        GeckoConfig geckoConfigLIZJ = C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(getService()), taskConfig.getAccessKey());
        if (geckoConfigLIZJ.getGeckoDepender() instanceof InterfaceC1562220qe9) {
            InterfaceC1562910qfG geckoDepender = geckoConfigLIZJ.getGeckoDepender();
            if (geckoDepender != null) {
                ((InterfaceC1562220qe9) geckoDepender).getSdkVersion();
                return "3.2.29-mt";
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.IRlLoaderDepender");
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1562920qfH
    public final ResourceInfo LIZIZ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr) throws InterruptedException {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to loadSync load  channel = ");
        sb.append(c1562040qdr.getChannel());
        sb.append(",bundle = ");
        sb.append(c1562040qdr.getBundle());
        sb.append(" from gecko");
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        loadAsync(resourceInfo, c1562040qdr, new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.GeckoLoader$loadSyncInner$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.lynx.hybrid.resource.model.ResourceInfo] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo2) {
                objectRef.element = resourceInfo2;
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.GeckoLoader$loadSyncInner$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await(c1562040qdr.LIZJ, TimeUnit.MILLISECONDS);
        return (ResourceInfo) objectRef.element;
    }

    public final File LIZLLL(String str, TaskConfig taskConfig) {
        String accessKey = taskConfig.getAccessKey();
        GeckoConfig geckoConfigLIZJ = C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(getService()), taskConfig.getAccessKey());
        String offlineDir = geckoConfigLIZJ.getOfflineDir();
        InterfaceC1562910qfG geckoDepender = geckoConfigLIZJ.getGeckoDepender();
        if (geckoDepender == null) {
            Intrinsics.throwNpe();
        }
        String geckoOfflineDir = geckoDepender.getGeckoOfflineDir(offlineDir, accessKey, str);
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("using gecko info [accessKey=");
        sb.append(accessKey);
        sb.append(",filePath=");
        sb.append(geckoOfflineDir);
        sb.append(']');
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        if (geckoOfflineDir == null || geckoOfflineDir.length() == 0) {
            return null;
        }
        return new File(geckoOfflineDir);
    }

    public final void LIZJ(Uri uri, TaskConfig taskConfig, InterfaceC1562110qdy interfaceC1562110qdy) {
        if (Intrinsics.areEqual(uri.getScheme(), "local_file") && Intrinsics.areEqual(uri.getAuthority(), "relative")) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (path.length() > 1 && StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
                String strSubstring = path.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                ArrayList arrayList = new ArrayList();
                arrayList.add(strSubstring);
                InterfaceC1562910qfG geckoDepender = C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(getService()), taskConfig.getAccessKey()).getGeckoDepender();
                if (geckoDepender == null) {
                    Intrinsics.throwNpe();
                }
                geckoDepender.LIZIZ(taskConfig, arrayList, interfaceC1562110qdy);
                return;
            }
            new ArrayList();
            interfaceC1562110qdy.LIZIZ(new Exception("update failed because channel is null"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084 A[Catch: FileNotFoundException -> 0x00d4, TryCatch #0 {FileNotFoundException -> 0x00d4, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x0012, B:10:0x001a, B:12:0x0020, B:17:0x0030, B:19:0x0038, B:22:0x003f, B:30:0x005a, B:32:0x0084, B:34:0x008a, B:37:0x00a1, B:38:0x00a8, B:35:0x009e, B:23:0x0045, B:25:0x004d, B:28:0x0054, B:40:0x00aa, B:41:0x00be, B:42:0x00bf, B:43:0x00d3), top: B:47:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1563220qfl LJFF(android.net.Uri r7, com.bytedance.lynx.hybrid.resource.config.TaskConfig r8, java.lang.String r9) throws java.io.FileNotFoundException {
        /*
            r6 = this;
            r5 = 0
            java.lang.String r3 = r7.getScheme()     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r2 = " not found"
            if (r3 == 0) goto Lbf
            int r1 = r3.hashCode()     // Catch: java.io.FileNotFoundException -> Ld4
            r0 = 1303296464(0x4daeb9d0, float:3.66426624E8)
            if (r1 != r0) goto Lbf
            java.lang.String r0 = "local_file"
            boolean r0 = r3.equals(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto Lbf
            java.lang.String r4 = r7.getAuthority()     // Catch: java.io.FileNotFoundException -> Ld4
            if (r4 == 0) goto Laa
            int r3 = r4.hashCode()     // Catch: java.io.FileNotFoundException -> Ld4
            r0 = -554435892(0xffffffffdef3facc, float:-8.7902942E18)
            java.lang.String r1 = ""
            if (r3 == r0) goto L45
            r0 = 1728122231(0x67010d77, float:6.0943366E23)
            if (r3 != r0) goto Laa
            java.lang.String r0 = "absolute"
            boolean r0 = r4.equals(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto Laa
            java.lang.String r0 = r7.getPath()     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto L3f
            r1 = r0
        L3f:
            java.io.File r2 = new java.io.File     // Catch: java.io.FileNotFoundException -> Ld4
            r2.<init>(r1)     // Catch: java.io.FileNotFoundException -> Ld4
            goto L5a
        L45:
            java.lang.String r0 = "relative"
            boolean r0 = r4.equals(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto Laa
            java.lang.String r0 = r7.getPath()     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto L54
            r1 = r0
        L54:
            java.io.File r2 = r6.LIZLLL(r1, r8)     // Catch: java.io.FileNotFoundException -> Ld4
            if (r2 == 0) goto La9
        L5a:
            X.0qfl r4 = new X.0qfl     // Catch: java.io.FileNotFoundException -> Ld4
            r4.<init>()     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r1 = "load from gecko success"
            r0 = 6
            X.C595820NIj.LIZIZ(r1, r5, r5, r0)     // Catch: java.io.FileNotFoundException -> Ld4
            X.0qfo r3 = new X.0qfo     // Catch: java.io.FileNotFoundException -> Ld4
            r3.<init>(r2)     // Catch: java.io.FileNotFoundException -> Ld4
            X.0qeF r1 = X.C1562300qeH.LIZ     // Catch: java.io.FileNotFoundException -> Ld4
            com.bytedance.lynx.hybrid.service.IResourceService r0 = r6.getService()     // Catch: java.io.FileNotFoundException -> Ld4
            X.0qe3 r1 = r1.LIZ(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r0 = r8.getAccessKey()     // Catch: java.io.FileNotFoundException -> Ld4
            com.bytedance.lynx.hybrid.resource.config.GeckoConfig r1 = X.C1562170qe4.LIZJ(r1, r0)     // Catch: java.io.FileNotFoundException -> Ld4
            X.0qfG r0 = r1.getGeckoDepender()     // Catch: java.io.FileNotFoundException -> Ld4
            boolean r0 = r0 instanceof X.InterfaceC1562220qe9     // Catch: java.io.FileNotFoundException -> Ld4
            if (r0 == 0) goto L9e
            X.0qfG r2 = r1.getGeckoDepender()     // Catch: java.io.FileNotFoundException -> Ld4
            if (r2 == 0) goto La1
            X.0qe9 r2 = (X.InterfaceC1562220qe9) r2     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r1 = r1.getOfflineDir()     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r0 = r8.getAccessKey()     // Catch: java.io.FileNotFoundException -> Ld4
            long r0 = r2.getChannelVersion(r1, r0, r9)     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            r3.LIZIZ = r0     // Catch: java.io.FileNotFoundException -> Ld4
        L9e:
            r4.LIZ = r3     // Catch: java.io.FileNotFoundException -> Ld4
            return r4
        La1:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.IRlLoaderDepender"
            r1.<init>(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            throw r1     // Catch: java.io.FileNotFoundException -> Ld4
        La9:
            return r5
        Laa:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Ld4
            r0.<init>()     // Catch: java.io.FileNotFoundException -> Ld4
            r0.append(r7)     // Catch: java.io.FileNotFoundException -> Ld4
            r0.append(r2)     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r0 = r0.toString()     // Catch: java.io.FileNotFoundException -> Ld4
            r1.<init>(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            throw r1     // Catch: java.io.FileNotFoundException -> Ld4
        Lbf:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Ld4
            r0.<init>()     // Catch: java.io.FileNotFoundException -> Ld4
            r0.append(r7)     // Catch: java.io.FileNotFoundException -> Ld4
            r0.append(r2)     // Catch: java.io.FileNotFoundException -> Ld4
            java.lang.String r0 = r0.toString()     // Catch: java.io.FileNotFoundException -> Ld4
            r1.<init>(r0)     // Catch: java.io.FileNotFoundException -> Ld4
            throw r1     // Catch: java.io.FileNotFoundException -> Ld4
        Ld4:
            r4 = move-exception
            java.lang.String r3 = "c.b.ly.hy.res2.loa.GeckoLoader"
            java.lang.String r2 = "innerLoadFromGeckoFile"
            java.lang.String r1 = "java/io/FileNotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.resource.loader.GeckoLoader.LJFF(android.net.Uri, com.bytedance.lynx.hybrid.resource.config.TaskConfig, java.lang.String):X.0qfl");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0240  */
    @Override // X.AbstractC1562920qfH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.lynx.hybrid.resource.model.ResourceInfo r20, X.C1562040qdr r21, final kotlin.jvm.functions.Function1<? super com.bytedance.lynx.hybrid.resource.model.ResourceInfo, kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r23) throws org.json.JSONException, java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.resource.loader.GeckoLoader.LIZ(com.bytedance.lynx.hybrid.resource.model.ResourceInfo, X.0qdr, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public final void LJII(ResourceInfo resourceInfo, C1562040qdr c1562040qdr, String str, String str2, String str3, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException {
        boolean z;
        C1563330qfw c1563330qfw = new C1563330qfw();
        if (!Intrinsics.areEqual(resourceInfo.getSrcUri().getQueryParameter("onlyLocal"), ProfileManager.VERSION) && !c1562040qdr.LJ) {
            z = false;
        } else {
            z = true;
            if (resourceInfo instanceof C1562850qfA) {
                ((C1562850qfA) resourceInfo).LJIILJJIL = "gecko only local";
                JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", this.LIZ);
                jSONObject.put("status", "failed");
                jSONObject.put("detail", resourceInfo);
                pipelineStatus.put(jSONObject);
            }
            function12.invoke(new Exception("gecko only local"));
        }
        Uri uriLIZIZ = C1562950qfK.LIZIZ(str);
        c1562040qdr.LJJI = 1;
        LIZJ(uriLIZIZ, c1562040qdr, new C1562560qeh(this, str3, str, str2, resourceInfo, c1563330qfw, z, c1562040qdr, function1, function12));
    }

    public final void LJI(ResourceInfo resourceInfo, TaskConfig taskConfig, String str, String str2, boolean z, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException, FileNotFoundException {
        C1563250qfo c1563250qfoLIZ;
        Object objCreateFailure;
        String strRelease;
        C1562850qfA c1562850qfA;
        String str3;
        long jLongValue;
        FileInputStream fileInputStream;
        C1563330qfw c1563330qfw = new C1563330qfw();
        Uri uriLIZIZ = C1562950qfK.LIZIZ(C1562170qe4.LIZ(str, str2));
        C1563220qfl c1563220qflLJFF = LJFF(uriLIZIZ, taskConfig, str);
        if (c1563220qflLJFF != null) {
            c1563250qfoLIZ = c1563220qflLJFF.LIZ();
        } else {
            c1563250qfoLIZ = null;
        }
        JSONObject performanceInfo = resourceInfo.getPerformanceInfo();
        if (performanceInfo != null) {
            try {
                objCreateFailure = Long.valueOf(JSONObjectProtectorUtils.getLong(performanceInfo, "g_local"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.loa.GeckoLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0L;
            }
            performanceInfo.put("g_local", ((Number) objCreateFailure).longValue() + c1563330qfw.LIZ());
        }
        if (c1563250qfoLIZ != null && c1563250qfoLIZ.LIZJ.exists()) {
            try {
                fileInputStream = new FileInputStream(c1563250qfoLIZ.LIZJ);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ly.hy.res2.loa.GeckoLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            if (fileInputStream.available() == 0) {
                if (resourceInfo instanceof C1562850qfA) {
                    ((C1562850qfA) resourceInfo).LJIILJJIL = "gecko size 0";
                }
                function12.invoke(new FileNotFoundException("size 0"));
                fileInputStream.close();
                return;
            }
            fileInputStream.close();
            Result.m1866constructorimpl(Unit.INSTANCE);
            resourceInfo.LJFF = c1563250qfoLIZ.LIZJ.getAbsolutePath();
            resourceInfo.LJI = ResourceType.DISK;
            resourceInfo.LJII = ResourceFrom.GECKO;
            Long l = c1563250qfoLIZ.LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            resourceInfo.LJIIIZ = jLongValue;
            resourceInfo.LJIIIIZZ = z;
            JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", this.LIZ);
            jSONObject.put("status", "success");
            pipelineStatus.put(jSONObject);
            LJ(taskConfig);
            function1.invoke(resourceInfo);
            return;
        }
        boolean z2 = resourceInfo instanceof C1562850qfA;
        if (z2) {
            if (taskConfig.getAccessKey().length() == 0 && ((str3 = (c1562850qfA = (C1562850qfA) resourceInfo).LJIILJJIL) == null || str3.length() == 0)) {
                c1562850qfA.LJIILJJIL = "gecko accessKey invalid";
            } else {
                ((C1562850qfA) resourceInfo).LJIILJJIL = "gecko File Not Found";
            }
        }
        if (z2) {
            strRelease = ((C1562850qfA) resourceInfo).LJIILJJIL;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file not find ");
            sb.append(uriLIZIZ);
            strRelease = StringBuilderCache.release(sb);
        }
        function12.invoke(new FileNotFoundException(strRelease));
    }
}
