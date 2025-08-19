package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.task;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.SearchSmartTaskRunEvent;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSmartTaskServiceImpl implements ISearchSmartTaskService {
    public static volatile SearchSmartTaskServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(594));

    public static SearchSmartTaskServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchSmartTaskServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchSmartTaskServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService
    public final boolean isReady() {
        return ((IPitayaCore) this.LIZ.getValue()).isReady();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService
    public final void runTask(final SearchSmartInData searchSmartInData, final SearchSmartCallback searchSmartCallback) {
        Intrinsics.checkNotNullParameter(searchSmartInData, "searchSmartInData");
        if (searchSmartInData.getBusinessName().length() == 0) {
            if (searchSmartCallback != null) {
                searchSmartCallback.onResult(new SearchSmartOutData(true, -1, null, "businessName is empty", null));
            }
        } else {
            PTYTaskData pTYTaskData = new PTYTaskData(searchSmartInData.getParams());
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(searchSmartInData.getSync(), searchSmartInData.getEntrance(), searchSmartInData.getPendingTimeout());
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((IPitayaCore) this.LIZ.getValue()).runTask(searchSmartInData.getBusinessName(), pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.task.SearchSmartTaskServiceImpl.runTask.1
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                    String str;
                    String string;
                    Integer numValueOf;
                    Integer numValueOf2;
                    String summary;
                    JSONObject params;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    SearchSmartCallback searchSmartCallback2 = searchSmartCallback;
                    String summary2 = null;
                    if (searchSmartCallback2 != null) {
                        if (z) {
                            if (pTYTaskData2 != null) {
                                params = pTYTaskData2.getParams();
                            } else {
                                params = null;
                            }
                            searchSmartCallback2.onResult(new SearchSmartOutData(true, 0, null, null, params));
                        } else {
                            if (pTYError != null) {
                                numValueOf2 = Integer.valueOf(pTYError.getCode());
                                summary = pTYError.getSummary();
                            } else {
                                numValueOf2 = null;
                                summary = null;
                            }
                            searchSmartCallback2.onResult(new SearchSmartOutData(false, -2, numValueOf2, summary, null));
                        }
                    }
                    SearchSmartTaskRunEvent searchSmartTaskRunEvent = new SearchSmartTaskRunEvent();
                    searchSmartTaskRunEvent.appendCustomParams("business_name", searchSmartInData.getBusinessName());
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    searchSmartTaskRunEvent.appendCustomParams("result", str);
                    if (pTYError != null && (numValueOf = Integer.valueOf(pTYError.getCode())) != null) {
                        string = numValueOf.toString();
                    } else {
                        string = null;
                    }
                    searchSmartTaskRunEvent.appendCustomParams("error_code", string);
                    searchSmartTaskRunEvent.appendCustomParams("time_cost", String.valueOf(jCurrentTimeMillis2));
                    searchSmartTaskRunEvent.appendCustomParams(Scene.SCENE_SERVICE, searchSmartInData.getScene());
                    searchSmartTaskRunEvent.appendCustomParams("channel", searchSmartInData.getChannel());
                    if (pTYError != null) {
                        summary2 = pTYError.getSummary();
                    }
                    searchSmartTaskRunEvent.appendCustomParams(PushMessageHelper.ERROR_MESSAGE, summary2);
                    Map<String, String> extra = searchSmartInData.getExtra();
                    if (extra != null) {
                        searchSmartTaskRunEvent.appendExtraParams(extra);
                    }
                    String extraInfo = searchSmartInData.getExtraInfo();
                    if (extraInfo != null) {
                        searchSmartTaskRunEvent.appendCustomParams("extra_info", extraInfo);
                    }
                    searchSmartTaskRunEvent.post();
                }
            });
        }
    }
}
