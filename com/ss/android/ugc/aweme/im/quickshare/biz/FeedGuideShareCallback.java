package com.ss.android.ugc.aweme.im.quickshare.biz;

import X.C1D98;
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

/* loaded from: classes19.dex */
public final class FeedGuideShareCallback implements PTYTaskResultCallback {
    public final Aweme aweme;
    public final WeakReference<C1D98> presenterRef;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public FeedGuideShareCallback(C1D98 presenter, Aweme aweme) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.aweme = aweme;
        this.presenterRef = new WeakReference<>(presenter);
    }

    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        C1D98 c1d98;
        String aid;
        Aweme aweme;
        String aid2;
        String aid3;
        String string;
        boolean z2;
        String aid4;
        JSONObject params;
        JSONObject params2;
        WeakReference<C1D98> weakReference = this.presenterRef;
        String aid5 = null;
        if (weakReference != null) {
            c1d98 = weakReference.get();
        } else {
            c1d98 = null;
        }
        if (c1d98 != null) {
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme3 = c1d98.LIZ().getAweme();
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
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
                    Aweme aweme4 = this.aweme;
                    if (aweme4 == null || (aid4 = aweme4.getAid()) == null) {
                        aid4 = "";
                    }
                } else {
                    z2 = false;
                    aid4 = "hide";
                }
                c1d98.LIZJ = aid4;
                if (z2) {
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        string2 = JSONObjectProtectorUtils.getString(params, "pitaya_trace_id");
                    } else {
                        string2 = null;
                    }
                }
                c1d98.LIZLLL = string2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preRunTask：isSuccess=");
                sb.append(z);
                sb.append(", ");
                Aweme aweme5 = this.aweme;
                if (aweme5 != null) {
                    aid5 = aweme5.getAid();
                }
                sb.append(aid5);
                sb.append(", result=");
                sb.append(string);
                IMLog.i(StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preRunTask error, ");
        Aweme aweme6 = this.aweme;
        if (aweme6 != null) {
            aid = aweme6.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(", ");
        if (c1d98 != null && (aweme = c1d98.LIZ().getAweme()) != null) {
            aid5 = aweme.getAid();
        }
        sb2.append(aid5);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }
}
