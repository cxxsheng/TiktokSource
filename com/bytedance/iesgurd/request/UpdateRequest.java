package com.bytedance.iesgurd.request;

import X.C1559740qa9;
import X.C1559860qaL;
import X.C1559870qaM;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.RequestExecutor;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.core.ReportNode;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.model.ResponseBodyUpdate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UpdateRequest {
    public static final /* synthetic */ int LJIIJJI = 0;
    public String LIZ;
    public boolean LIZIZ;
    public final C1559870qaM LIZJ;
    public final C1559860qaL LIZLLL;
    public GeckoUpdateListener LJ;
    public ReqType LJFF;
    public List<PrepareMeta> LJI;
    public final List<PrepareMeta> LJII;
    public ResponseBodyUpdate LJIIIIZZ;
    public final RequestBodyUpdate LJIIIZ;
    public final C1559740qa9 LJIIJ;

    public final void LJFF() {
        ((ThreadPoolExecutor) GeckoExecutors.LIZ.getValue()).execute(new Runnable() { // from class: X.0qaT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
            }
        });
    }

    public final void LIZLLL() {
        for (PrepareMeta prepareMeta : this.LJI) {
            String accessKey = prepareMeta.getAccessKey();
            String channel = prepareMeta.getChannel();
            if (prepareMeta.getFullPackage() != null) {
                prepareMeta.setLogId(this.LIZLLL.LJFF);
                prepareMeta.setApiVersion(this.LIZLLL.LJI);
                prepareMeta.setRetry(this.LIZLLL.LJIIL);
                Long localVersion = this.LJIIIZ.getLocalVersion(accessKey, channel);
                if (localVersion != null) {
                    prepareMeta.setLocalVersion(localVersion.longValue());
                }
                prepareMeta.initByRequest(this.LJFF);
                Map<String, ConcurrentHashMap<String, PrepareMeta>> map = PrepareMetaManager.LIZ;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.get(accessKey) == null) {
                    synchronized (map) {
                        if (((ConcurrentHashMap) map).get(accessKey) == null) {
                            ((ConcurrentHashMap) map).put(accessKey, new ConcurrentHashMap());
                        }
                    }
                }
                Object obj = concurrentHashMap.get(accessKey);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ((Map) obj).put(channel, prepareMeta);
            }
        }
    }

    public final void LIZIZ() {
        String str;
        boolean z;
        C1559860qaL c1559860qaL = this.LIZLLL;
        c1559860qaL.LJI = "update_v7_custom";
        ReqType reqType = this.LJFF;
        if (reqType == ReqType.POLLING) {
            c1559860qaL.LJI = "update_v7_polling";
            str = "/gkx/api/resource/v7/polling";
        } else if (reqType != ReqType.QUEUE && reqType != ReqType.REGISTER_LATE) {
            str = "/gkx/api/resource/v7/custom";
        } else {
            c1559860qaL.LJI = "update_v7_coldstart";
            str = "/gkx/api/resource/v7/coldstart";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        Intrinsics.checkExpressionValueIsNotNull(globalConfig, "GeckoGlobalManager.inst().globalConfig");
        sb.append(globalConfig.getHost());
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJFF != ReqType.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        GeckoLogger geckoLogger = GeckoLogger.LIZJ;
        ReportNode reportNode = ReportNode.CHECK_UPDATE_REQUEST;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("check update start, tag: ");
        sb2.append(this.LJIIJ.LJFF);
        sb2.append(", retry: ");
        sb2.append(this.LIZIZ);
        sb2.append(", reqType: ");
        sb2.append(this.LJFF);
        sb2.append(", ");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        geckoLogger.getClass();
        GeckoLogger.LIZJ(reportNode, strRelease2);
        new RequestExecutor(this.LJIIIZ, strRelease, z, this.LIZ, new ALambdaS156S1100000_31(this, strRelease, 9)).LIZIZ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0143, code lost:
    
        if (r1 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 1707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.iesgurd.request.UpdateRequest.LIZJ():void");
    }

    public UpdateRequest(RequestBodyUpdate requestBodyUpdate) {
        this(requestBodyUpdate, new C1559740qa9("gecko_backup", null, null, null, false, null, null, false, 1022));
    }

    public final void LIZ(PrepareMeta prepareMeta) {
        prepareMeta.setReqType(this.LJFF);
        prepareMeta.updateBlockType(true);
        if (prepareMeta.getBlockType() == null) {
            ((ArrayList) this.LJII).add(prepareMeta);
        }
    }

    public final void LJ(Throwable th) {
        String message = th.getMessage();
        String str = "";
        if (message == null) {
            message = "";
        }
        GeckoLogger.LJFF(message);
        this.LIZLLL.LJ = th.getMessage();
        this.LIZLLL.LIZ();
        if (this.LJFF == ReqType.NORMAL) {
            GeckoUpdateListener geckoUpdateListener = this.LJ;
            if (geckoUpdateListener != null) {
                geckoUpdateListener.onCheckServerVersionFail(null, th);
            }
            C1559740qa9 c1559740qa9 = this.LJIIJ;
            String message2 = th.getMessage();
            if (message2 != null) {
                str = message2;
            }
            c1559740qa9.LIZ(str);
        }
    }

    public UpdateRequest(RequestBodyUpdate requestBodyUpdate, C1559740qa9 c1559740qa9) {
        this.LJIIIZ = requestBodyUpdate;
        this.LJIIJ = c1559740qa9;
        this.LIZJ = new C1559870qaM();
        this.LIZLLL = new C1559860qaL();
        this.LJFF = ReqType.NORMAL;
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
    }
}
