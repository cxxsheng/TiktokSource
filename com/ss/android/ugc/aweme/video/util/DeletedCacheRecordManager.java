package com.ss.android.ugc.aweme.video.util;

import X.C1895510zJi;
import X.C902780ZMz;
import androidx.collection.RenamedLruCache;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoCacheDeleteRecordCountSwitch;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoCacheDeleteRecordSwitch;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DeletedCacheRecordManager {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Keva LIZIZ;
    public final String LIZJ;
    public final RenamedLruCache<String, C902780ZMz> LIZLLL;
    public final Object LJ;

    public static final class Companion {
        public final DeletedCacheRecordManager createInstance(String from) {
            Intrinsics.checkNotNullParameter(from, "from");
            if (((Boolean) PublishVideoCacheDeleteRecordSwitch.LIZ.getValue()).booleanValue()) {
                return new DeletedCacheRecordManager(from);
            }
            return null;
        }
    }

    public final String getRecord(String str) {
        String strLIZ = null;
        if (str == null) {
            return null;
        }
        synchronized (this.LJ) {
            C902780ZMz c902780ZMz = this.LIZLLL.get(str);
            if (c902780ZMz != null) {
                strLIZ = c902780ZMz.LIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get record ");
            sb.append(str);
            sb.append('-');
            sb.append(strLIZ);
            ToolsLogUtil.i(C1895510zJi.LIZIZ, this.LIZ, StringBuilderCache.release(sb));
        }
        return strLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeletedCacheRecordManager(String str) {
        Object objCreateFailure;
        boolean z;
        this.LIZ = str;
        Keva repo = Keva.getRepo("publish_cache_deleted_cache_record");
        this.LIZIZ = repo;
        String str2 = "records_" + str;
        this.LIZJ = str2;
        this.LIZLLL = new RenamedLruCache<>(((Number) PublishVideoCacheDeleteRecordCountSwitch.LIZ.getValue()).intValue());
        this.LJ = new Object();
        try {
            objCreateFailure = (HashMap) GsonHelper.get().fromJson(repo.getString(str2, ""), new TypeToken<HashMap<String, C902780ZMz>>() { // from class: X.0zJj
            }.getType());
            objCreateFailure = objCreateFailure == null ? MapsKt__MapsKt.emptyMap() : objCreateFailure;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.uti.del19", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Map map = (Map) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        if (map != null) {
            synchronized (this.LJ) {
                for (Map.Entry entry : map.entrySet()) {
                    this.LIZLLL.put(entry.getKey(), entry.getValue());
                }
            }
        }
        StringBuilder sb = new StringBuilder("cache restored isSuccess=");
        if (map != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", size=");
        sb.append(this.LIZLLL.size());
        ToolsLogUtil.i(C1895510zJi.LIZIZ, this.LIZ, sb.toString());
    }

    public final void putRecord(String str, String reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (str == null) {
            return;
        }
        synchronized (this.LJ) {
            RenamedLruCache<String, C902780ZMz> renamedLruCache = this.LIZLLL;
            C902780ZMz c902780ZMz = new C902780ZMz(reason);
            if (renamedLruCache.get(str) == null) {
                renamedLruCache.put(str, c902780ZMz);
                z = true;
            } else {
                z = false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("put record isSuccess=");
        sb.append(z);
        sb.append(' ');
        sb.append(str);
        sb.append('-');
        sb.append(reason);
        ToolsLogUtil.i(C1895510zJi.LIZIZ, this.LIZ, StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS868S0100000_37(this, 516));
    }

    public final void putRecords(List<String> ids, String reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (ids.isEmpty()) {
            return;
        }
        synchronized (this.LJ) {
            loop0: while (true) {
                z = false;
                for (String str : ids) {
                    RenamedLruCache<String, C902780ZMz> renamedLruCache = this.LIZLLL;
                    C902780ZMz c902780ZMz = new C902780ZMz(reason);
                    if (renamedLruCache.get(str) == null) {
                        renamedLruCache.put(str, c902780ZMz);
                    } else if (z) {
                    }
                    z = true;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("put records isSuccess=");
        sb.append(z);
        sb.append(" ids(size=");
        sb.append(ids.size());
        sb.append(")-");
        sb.append(reason);
        ToolsLogUtil.i(C1895510zJi.LIZIZ, this.LIZ, StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS868S0100000_37(this, 516));
    }
}
