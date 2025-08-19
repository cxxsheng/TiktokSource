package com.ss.android.ugc.aweme.ad.download.depend;

import X.C1555330qT2;
import X.InterfaceC19568211aP;
import android.content.Context;
import com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadDependProvider;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AdDownloadDependProviderImpl implements IAdDownloadDependProvider {
    public static AdDownloadDependProviderImpl LIZIZ() {
        return new AdDownloadDependProviderImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qT2] */
    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadDependProvider
    public final C1555330qT2 LIZ() {
        return new InterfaceC19568211aP() { // from class: X.0qT2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.11Mv] */
            @Override // X.InterfaceC19568211aP
            public final C19531411Mv LIZIZ() {
                return new AbsDownloadInterceptor() { // from class: X.11Mv
                    /* JADX WARN: Code restructure failed: missing block: B:141:0x02d9, code lost:
                    
                        if (r20.getId() == X.C19579911cI.LIZ) goto L142;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:102:0x022b  */
                    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x0247  */
                    /* JADX WARN: Removed duplicated region for block: B:114:0x0257  */
                    /* JADX WARN: Removed duplicated region for block: B:115:0x0259  */
                    /* JADX WARN: Removed duplicated region for block: B:127:0x02a6  */
                    /* JADX WARN: Removed duplicated region for block: B:128:0x02a8  */
                    /* JADX WARN: Removed duplicated region for block: B:130:0x02ac  */
                    /* JADX WARN: Removed duplicated region for block: B:131:0x02ae  */
                    /* JADX WARN: Removed duplicated region for block: B:134:0x02b7  */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x02b8  */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x02f2  */
                    /* JADX WARN: Removed duplicated region for block: B:153:0x02c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[Catch: JSONException -> 0x0048, TryCatch #3 {JSONException -> 0x0048, blocks: (B:13:0x0031, B:15:0x0035, B:16:0x0039), top: B:155:0x0031 }] */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x01ba A[EDGE_INSN: B:40:0x00c2->B:75:0x01ba BREAK  A[LOOP:0: B:31:0x008e->B:161:0x008e, LOOP_LABEL: LOOP:0: B:31:0x008e->B:161:0x008e], EDGE_INSN: B:75:0x01ba->B:82:0x01e1 BREAK  A[LOOP:2: B:62:0x0157->B:168:0x0157, LOOP_LABEL: LOOP:2: B:62:0x0157->B:168:0x0157]] */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x01e5  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x01f7 A[Catch: all -> 0x02e5, TryCatch #2 {all -> 0x02e5, blocks: (B:86:0x01eb, B:88:0x01f7, B:89:0x0200, B:93:0x020c, B:95:0x0213, B:98:0x021b, B:100:0x0225, B:103:0x022d, B:105:0x0234, B:108:0x023c, B:112:0x0248, B:116:0x025a, B:118:0x0265, B:120:0x026b, B:121:0x026f, B:123:0x027a, B:125:0x0280, B:126:0x0284, B:132:0x02af, B:136:0x02ba, B:137:0x02be, B:142:0x02db, B:138:0x02c9, B:140:0x02d3, B:85:0x01e7), top: B:153:0x02c9 }] */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x020b  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x0213 A[Catch: all -> 0x02e5, TryCatch #2 {all -> 0x02e5, blocks: (B:86:0x01eb, B:88:0x01f7, B:89:0x0200, B:93:0x020c, B:95:0x0213, B:98:0x021b, B:100:0x0225, B:103:0x022d, B:105:0x0234, B:108:0x023c, B:112:0x0248, B:116:0x025a, B:118:0x0265, B:120:0x026b, B:121:0x026f, B:123:0x027a, B:125:0x0280, B:126:0x0284, B:132:0x02af, B:136:0x02ba, B:137:0x02be, B:142:0x02db, B:138:0x02c9, B:140:0x02d3, B:85:0x01e7), top: B:153:0x02c9 }] */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x0219  */
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean intercept(com.ss.android.socialbase.downloader.model.DownloadInfo r20) {
                        /*
                            Method dump skipped, instructions count: 783
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19531411Mv.intercept(com.ss.android.socialbase.downloader.model.DownloadInfo):boolean");
                    }
                };
            }

            @Override // X.InterfaceC19568211aP
            public void onAdDownloadEvent(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(context, "context");
                FeedRawAdLogServiceImpl.LJLLI().onAdDownloadEvent(context, str, str2, str3, j, jSONObject);
            }

            @Override // X.InterfaceC19568211aP
            public final void LIZ(Context context, String str, String str2, long j, String str3, String str4, String str5, int i, int i2, String str6, boolean z) {
                Aweme awemeLJIIJJI;
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null && !z && (awemeLJIIJJI = iAwemeServiceLJIJI.LJIIJJI(String.valueOf(j))) != null) {
                    AdContainerServiceProvider.LIZ().LJIILIIL(new C1554280qRL(context, null, null, false, null, false, null, awemeLJIIJJI, 2046));
                    return;
                }
                C1554370qRU c1554370qRU = new C1554370qRU(null, null, null, null, null, null, 4095);
                c1554370qRU.LIZIZ = str3;
                c1554370qRU.LIZ = Long.valueOf(j);
                c1554370qRU.LIZJ = str4;
                c1554370qRU.LIZLLL = str5;
                c1554370qRU.LJ = "";
                c1554370qRU.LJI = i;
                c1554370qRU.LJII = i2;
                c1554370qRU.LJIIJ = 7;
                c1554370qRU.LJIIJJI = str6;
                AdContainerServiceProvider.LIZ().LJII(context, str, str2, false, null, true, c1554370qRU, false);
            }
        };
    }
}
