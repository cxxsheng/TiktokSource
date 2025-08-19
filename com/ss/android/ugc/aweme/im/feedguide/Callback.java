package com.ss.android.ugc.aweme.im.feedguide;

import X.C1D94;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class Callback implements PTYTaskResultCallback {
    public final Aweme aweme;
    public final WeakReference<BaseFeedImShareGuidePresenter> presenterRef;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public Callback(BaseFeedImShareGuidePresenter presenter, Aweme aweme) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.aweme = aweme;
        this.presenterRef = new WeakReference<>(presenter);
    }

    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter;
        String aid;
        Aweme currentAweme;
        String aid2;
        String aid3;
        String string;
        boolean z2;
        String aid4;
        String aid5;
        JSONObject params;
        JSONObject params2;
        WeakReference<BaseFeedImShareGuidePresenter> weakReference = this.presenterRef;
        String aid6 = null;
        if (weakReference != null) {
            baseFeedImShareGuidePresenter = weakReference.get();
        } else {
            baseFeedImShareGuidePresenter = null;
        }
        if (baseFeedImShareGuidePresenter != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            Aweme currentAweme2 = baseFeedImShareGuidePresenter.getCurrentAweme();
            if (currentAweme2 != null) {
                aid3 = currentAweme2.getAid();
            } else {
                aid3 = null;
            }
            if (Intrinsics.areEqual(aid2, aid3)) {
                String string2 = "";
                if (pTYTaskData == null || (params2 = pTYTaskData.getParams()) == null || (string = JSONObjectProtectorUtils.getString(params2, "is_show")) == null) {
                    string = "";
                }
                if (z && Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                    z2 = true;
                    Aweme aweme2 = this.aweme;
                    if (aweme2 == null || (aid4 = aweme2.getAid()) == null) {
                        aid4 = "";
                    }
                } else {
                    z2 = false;
                    aid4 = "hide";
                }
                baseFeedImShareGuidePresenter.setCurrentAwemeId(aid4);
                C1D94 c1d94 = FeedImShareGuidePresenter.Companion;
                Aweme aweme3 = this.aweme;
                if (aweme3 != null) {
                    aid5 = aweme3.getAid();
                } else {
                    aid5 = null;
                }
                c1d94.getClass();
                FeedImShareGuidePresenterV2.Companion.getClass();
                C1D94.LIZ(aid5, z2, FeedImShareGuidePresenter.canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
                if (z2) {
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        string2 = JSONObjectProtectorUtils.getString(params, "pitaya_trace_id");
                    } else {
                        string2 = null;
                    }
                }
                baseFeedImShareGuidePresenter.setPitayaTraceId(string2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preRunTask：isSuccess=");
                sb.append(z);
                sb.append(", ");
                Aweme aweme4 = this.aweme;
                if (aweme4 != null) {
                    aid6 = aweme4.getAid();
                }
                sb.append(aid6);
                sb.append(", result=");
                sb.append(string);
                IMLog.i(StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preRunTask error, ");
        Aweme aweme5 = this.aweme;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(", ");
        if (baseFeedImShareGuidePresenter != null && (currentAweme = baseFeedImShareGuidePresenter.getCurrentAweme()) != null) {
            aid6 = currentAweme.getAid();
        }
        sb2.append(aid6);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }
}
