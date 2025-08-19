package com.bytedance.forest.model;

import X.C1530640ppD;
import X.C1530670ppG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.pollyfill.CDNFetchDepender;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class HttpResponseCache$updateFromOnline$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HttpResponseCache a;
    public final /* synthetic */ Ref.ObjectRef b;
    public final /* synthetic */ C1530670ppG c;
    public final /* synthetic */ Response d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ String f;

    public HttpResponseCache$updateFromOnline$1(HttpResponseCache httpResponseCache, Ref.ObjectRef objectRef, C1530670ppG c1530670ppG, Response response, Map map, String str) {
        this.a = httpResponseCache;
        this.b = objectRef;
        this.c = c1530670ppG;
        this.d = response;
        this.e = map;
        this.f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LJ()) {
            return;
        }
        File file = new File(CDNFetchDepender.LIZJ(), (String) this.b.element);
        if (file.exists()) {
            C1530670ppG.LIZ(this.c, 6, "ResponseCache", "update but new file already existed", true, null, null, 48);
            return;
        }
        File file2 = this.a.LIZJ;
        if (file2 != null) {
            try {
                file2.renameTo(file);
                this.d.LJIIJJI(file.getAbsolutePath());
                List<String> list = OfflineUtil.LIZ;
                String json = GsonProtectorUtils.toJson(OfflineUtil.LIZIZ, this.e);
                Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(map)");
                Keva keva = C1530640ppD.LIZ;
                String str = (String) this.b.element;
                Keva keva2 = C1530640ppD.LIZ;
                if (keva2 != null) {
                    keva2.storeStringJustDisk(str, json);
                }
                this.c.LIZIZ(4, "ResponseCache", false, null, "", new ALambdaS159S1200000_31(json, this, file, 5));
                this.a.LIZJ = file;
                String str2 = this.f;
                if (keva2 != null) {
                    keva2.erase(str2);
                }
                this.c.LIZIZ(4, "ResponseCache", true, null, "", new ALambdaS159S1200000_31(MD5Utils.stringToMd5(json), this, file, 6));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.HttpResponseCache$updateFromOnline$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                C1530670ppG.LIZ(this.c, 6, "ResponseCache", "rename failed", true, th, null, 32);
            }
        }
    }
}
