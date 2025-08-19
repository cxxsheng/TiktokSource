package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0Z4H;
import X.C0ZHL;
import X.C1020003s3;
import X.C1972707hK;
import X.C880410YYy;
import X.C880420YYz;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import Y.ACallableS47S0300000_9;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public class CachalotDataHandleModule extends SearchDataHandleModule {
    public InterfaceC891850Ys0<?> f;

    public final String O0() {
        Fragment fragment;
        String str;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
        if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, X.InterfaceC894640YwV
    public final void LLL(FeedModel feedModel) {
        M0(false, feedModel);
        P0(feedModel);
    }

    public static void P0(FeedModel feedModel) {
        BusinessDataItem businessDataItem;
        if (feedModel == null) {
            return;
        }
        JsonObject log = feedModel.getLog();
        for (FeedStructModel feedStructModel : feedModel.getFlatList()) {
            if (log != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                JsonObject log2 = businessDataItem.getLog();
                if (log2 == null) {
                    log2 = new JsonObject();
                }
                for (String str : log.keySet()) {
                    if (!log2.has(str)) {
                        log2.add(str, log.get(str));
                    }
                }
                LogPbBean logPb = feedModel.getLogPb();
                if (logPb != null) {
                    log2.addProperty("log_pb", C1972707hK.LIZ.LJFF(logPb.getImprId()));
                }
                businessDataItem.setLog(log2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.f = (InterfaceC891850Ys0) next;
        Lazy lazy = AddCommonDataHandleLogicExperiment.LIZ;
        if (AddCommonDataHandleLogicExperiment.LIZIZ) {
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof C0Z4H) {
                obj = next2;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 258));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final void N0(C898510Z6o c898510Z6o) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realHandleData, feedModel: ");
        sb.append(System.identityHashCode(c898510Z6o));
        CachalotALog.LJ("CachalotDataHandleModule", StringBuilderCache.release(sb));
        super.N0(c898510Z6o);
        if (c898510Z6o != null) {
            LogPbBean logPb = c898510Z6o.getLogPb();
            InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.f;
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.A("log_pb", new ALambdaS852S0100000_21(logPb, 654));
            }
            P0(c898510Z6o);
            CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it = businessData.iterator();
                while (it.hasNext()) {
                    BusinessDataItem next = it.next();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Object data = next.getData();
                    if (data instanceof SearchDynamicPatch) {
                        Task.call(new ACallableS47S0300000_9(objectRef, data, c898510Z6o, 2), Task.BACKGROUND_EXECUTOR);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
        QueryCorrectInfo queryCorrectInfo;
        String imprId;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSearchFeedModel, feedModel: ");
        sb.append(System.identityHashCode(result));
        CachalotALog.LJ("CachalotDataHandleModule", StringBuilderCache.release(sb));
        super.K0(requestType, responseType, result);
        RequestType requestType2 = RequestType.REFRESH;
        String strLIZ = null;
        if (requestType == requestType2) {
            if (C1020003s3.LIZIZ(result.a)) {
                LogPbBean logPb = result.getLogPb();
                if (logPb == null || (imprId = logPb.getImprId()) == null) {
                    imprId = "";
                }
                result.a = imprId;
            }
            C1972707hK.LIZ.LJII(result.getLogPb(), result.a);
            Gson gson = C898070Z4w.LIZ;
            GlobalDoodleConfig globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(result);
            if (globalDoodleConfigLJIIIIZZ != null && (queryCorrectInfo = globalDoodleConfigLJIIIIZZ.queryCorrectInfo) != null) {
                queryCorrectInfo.setRequestId(result.a);
            }
        }
        J0(result);
        if (AddCommonDataHandleLogicExperiment.LIZIZ) {
            LogPbBean logPb2 = result.getLogPb();
            if (requestType == requestType2) {
                strLIZ = C1972707hK.LIZ.LIZ(logPb2);
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.f;
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.A("log_pb", strLIZ);
            }
        }
    }
}
