package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0T40;
import X.C0T4S;
import X.C0T50;
import X.C0T5N;
import X.C1G59;
import X.C2268221DjV;
import X.C343401Ev;
import X.C351701Ia;
import X.C745150T4s;
import X.C753110TZi;
import X.InterfaceC753430TaE;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.JXPrePublishNoEncryption;
import com.ss.android.ugc.aweme.property.MLVNormalPublishSkipEnc;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.bduploader.BDVideoUploader;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class InfiniNormalUploadTask extends AbstractC753930Tb2 {
    public final String a;
    public final C753110TZi b;
    public C0T50 c;
    public final int d;
    public BDVideoUploader e;
    public InterfaceC753430TaE f;
    public C0T40 g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13707m;

    public final C0T4S LJ() {
        long jElapsed;
        long jLongValue;
        long j;
        long jMax;
        long j2;
        C745150T4s c745150T4s;
        Long l;
        C0T50 c0t50 = this.c;
        C0T50 c0t502 = null;
        if (c0t50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t50 = null;
        }
        if (c0t50.LIZ.isSkipEnc()) {
            jElapsed = 0;
        } else {
            jElapsed = ((WaitClickPublishTimeCounter) this.f13707m.getValue()).LIZ().elapsed(TimeUnit.MILLISECONDS);
        }
        C0T40 c0t40 = this.g;
        if (c0t40 != null && (c745150T4s = c0t40.LIZJ) != null && (l = c745150T4s.LJFF) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j3 = 1024 * jLongValue;
        long j4 = this.i;
        long j5 = this.h;
        long j6 = j4 - j5;
        long j7 = this.j;
        if (j7 > 0) {
            j = j7 - j5;
        } else {
            j = 0;
        }
        C0T50 c0t503 = this.c;
        if (c0t503 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
        } else {
            c0t502 = c0t503;
        }
        if (c0t502.LIZ.isSkipEnc()) {
            jMax = this.j;
        } else {
            jMax = Math.max(this.j, this.l);
        }
        long j8 = this.k;
        if (j8 > 0) {
            j2 = j8 - jMax;
        } else {
            j2 = 0;
        }
        return new C0T4S(jElapsed, 0L, 0L, 0L, j3, 0, j6, j, j2, 46);
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZIZ(Object info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info instanceof C351701Ia) {
            info.getClass();
            this.i = 0L;
        }
    }

    public InfiniNormalUploadTask(C753110TZi videoUploadParam) {
        Intrinsics.checkNotNullParameter(videoUploadParam, "videoUploadParam");
        this.a = "PUBLISH";
        this.b = videoUploadParam;
        this.d = C2268221DjV.LIZ().LJIJJLI().getPreUploadEncryptionMode(0);
        this.h = -1L;
        this.i = -1L;
        this.j = -1L;
        this.k = -1L;
        this.l = -1L;
        this.f13707m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(824));
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0T40 c0t40 = this.g;
        if (c0t40 != null && c0t40.LIZ) {
            this.f = callback;
            BDVideoUploader bDVideoUploader = this.e;
            if (bDVideoUploader != null) {
                bDVideoUploader.cancelUpload();
            }
        }
        super.LIZ(cause, callback);
        return false;
    }

    public final void LJFF(BDVideoUploader bDVideoUploader, CreationData creationData) throws JSONException {
        InfiniPackSyntheticData syntheticData;
        JSONObject jSONObject = new JSONObject();
        boolean z = true;
        if (creationData.getEditContextModel().getOrigin() != 1) {
            z = false;
        }
        jSONObject.put("is_from_shoot", z);
        jSONObject.put("is_from_activity", C343401Ev.LIZ(creationData.getEditContextModel().getActivityVideoType()));
        bDVideoUploader.setStringValue(62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            int totalPlayDuration = syntheticData.getTotalPlayDuration();
            int iLJJLJ = CreationReviewerExtKt.LJJLJ(creationData);
            ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfiniNormalUploadTask:setUserReference] videoDuration: ");
            sb.append(totalPlayDuration);
            sb.append(", bitrate: ");
            sb.append(iLJJLJ);
            StringBuilderCache.release(sb);
            C1G59.LJ(editPrePublish);
            if (totalPlayDuration > 0) {
                TreeMap<String, Object> treeMap = new TreeMap<>();
                treeMap.put("durationMs", Integer.valueOf(totalPlayDuration));
                treeMap.put("bitrateKb", Integer.valueOf(iLJJLJ));
                bDVideoUploader.setEstimatedVideoInfo(treeMap);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ed  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r29, X.C0R93 r30) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniNormalUploadTask.LIZJ(X.0T42, X.0R93):void");
    }

    public final void LIZLLL(BDVideoUploader bDVideoUploader, C0T5N c0t5n, boolean z, boolean z2) {
        C0T50 c0t50 = null;
        if (JXPrePublishNoEncryption.LIZ()) {
            C0T50 c0t502 = this.c;
            if (c0t502 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            } else {
                c0t50 = c0t502;
            }
            c0t50.LIZ.setSkipEnc(true);
            bDVideoUploader.setPreUploadEncryptionMode(0);
            bDVideoUploader.allowMergeUpload();
            return;
        }
        if (z2 || (((Boolean) MLVNormalPublishSkipEnc.LIZ.getValue()).booleanValue() && c0t5n.LIZ)) {
            C0T50 c0t503 = this.c;
            if (c0t503 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            } else {
                c0t50 = c0t503;
            }
            c0t50.LIZ.setSkipEnc(true);
            bDVideoUploader.setPreUploadEncryptionMode(0);
            bDVideoUploader.allowMergeUpload();
            return;
        }
        bDVideoUploader.setPreUploadEncryptionMode(this.d);
        if (z) {
            bDVideoUploader.allowMergeUpload();
        } else {
            c0t5n.LIZIZ(new ALambdaS543S0200000_18(this, bDVideoUploader, 112));
        }
    }
}
