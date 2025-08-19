package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotVideoListRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class VideoRequestParamsFactory implements IModule.IFactory {
    public static volatile VideoRequestParamsFactory LIZ;

    public static VideoRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoRequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CommonRequestParamsModule() { // from class: X.0gnZ
            public Integer j;
            public C400401aJ k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String N0() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String O0() {
                return "video_search";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                this.j = Integer.valueOf(C882260YcX.LIZ(moduleContext.LIZ));
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest J0(String keyword) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                SearchCachalotVideoListRequest searchCachalotVideoListRequest = new SearchCachalotVideoListRequest(keyword);
                C400401aJ c400401aJ = this.k;
                JSONObject jSONObjectLIZ = null;
                this.k = null;
                if (c400401aJ == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{\"reason\":\"null\"}";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c400401aJ.LIZ());
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                }
                searchCachalotVideoListRequest.LJJJLL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[createRequest] this:");
                sb.append(hashCode());
                sb.append(" keyword:");
                sb.append(keyword);
                sb.append(" reasonHashcode:");
                if (c400401aJ != null) {
                    numValueOf = Integer.valueOf(c400401aJ.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" reason:");
                if (c400401aJ != null) {
                    jSONObjectLIZ = c400401aJ.LIZ();
                }
                sb.append(C400301aI.LIZIZ(jSONObjectLIZ));
                CachalotALog.LJ("VideoRequestParamsModul", StringBuilderCache.release(sb));
                return searchCachalotVideoListRequest;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0062 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x011a  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0146  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0156  */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String M0(java.lang.String r26) {
                /*
                    Method dump skipped, instructions count: 356
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1183660gnZ.M0(java.lang.String):java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x010b  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x014c  */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest I0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r9, com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest r10) {
                /*
                    Method dump skipped, instructions count: 381
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1183660gnZ.I0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest):com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest");
            }
        };
    }
}
