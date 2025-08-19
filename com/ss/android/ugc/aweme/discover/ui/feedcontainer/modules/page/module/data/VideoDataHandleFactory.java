package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoDataHandleFactory implements IModule.IFactory {
    public static volatile VideoDataHandleFactory LIZ;

    public static VideoDataHandleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoDataHandleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoDataHandleFactory();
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
        return "dataHandleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CachalotDataHandleModule() { // from class: X.0Ymk
            public InterfaceC891850Ys0<?> g;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void u(C0ZHL moduleContext) {
                Object obj2;
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.u(moduleContext);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj2 = null;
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
                if (next instanceof InterfaceC891850Ys0) {
                    obj2 = next;
                }
                this.g = (InterfaceC891850Ys0) obj2;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
            public final void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
                Fragment fragment;
                SearchResultParam searchResultParam;
                String asString;
                JsonElement jsonElement;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(result, "result");
                super.K0(requestType, responseType, result);
                CopyOnWriteArrayList<BusinessDataItem> businessData = result.getBusinessData();
                int size = 0;
                if (businessData != null) {
                    Iterator<BusinessDataItem> it = businessData.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        BusinessDataItem next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Object data = next.getData();
                        if ((data instanceof BaseFlowFeed) && (aweme = ((BaseFlowFeed) data).getAweme()) != null) {
                            String str = result.a;
                            String str2 = "";
                            if (str == null) {
                                str = "";
                            }
                            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                            if (iAwemeServiceLJIJI != null) {
                                iAwemeServiceLJIJI.LLIIIZ(aweme);
                            }
                            aweme.setAwemePosition(i);
                            aweme.setRequestId(str);
                            StringBuilder sb = StringBuilderCache.get();
                            String aid = aweme.getAid();
                            if (aid != null) {
                                str2 = aid;
                            }
                            sb.append(str2);
                            sb.append('9');
                            String strRelease = StringBuilderCache.release(sb);
                            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                            if (iRequestIdServiceLJ != null) {
                                iRequestIdServiceLJ.LIZJ(0, strRelease, str);
                            }
                        }
                        i = i2;
                    }
                }
                C0ZHL c0zhlB0 = B0();
                Fragment fragment2 = null;
                if (c0zhlB0 != null) {
                    fragment = c0zhlB0.LIZIZ;
                } else {
                    fragment = null;
                }
                C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
                if (c0z14LIZ != null) {
                    searchResultParam = c0z14LIZ.a;
                } else {
                    searchResultParam = null;
                }
                C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
                CopyOnWriteArrayList<BusinessDataItem> businessData2 = result.getBusinessData();
                if (businessData2 != null) {
                    size = businessData2.size();
                }
                c1184960gpfLIZIZ.LIZJ(size);
                c1184960gpfLIZIZ.LIZ();
                JsonObject log = result.getLog();
                if (log != null && (jsonElement = log.get("search_id")) != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null) {
                    fragment2 = c0zhlB02.LIZIZ;
                }
                C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment2);
                if (c880420YYzLIZ != null) {
                    c880420YYzLIZ.a = asString;
                }
                C0YYD.LIZIZ(result);
            }
        };
    }
}
