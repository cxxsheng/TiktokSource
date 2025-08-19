package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ThreadReadVersionRangeManager extends BaseVersionRangeManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadReadVersionRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.model.BaseVersionRangeManager
    public final void o3(final int i) {
        execute("storeThreadReadVersionRange", new ITaskRunnable() { // from class: com.bytedance.im.core.model.ThreadReadVersionRangeManager$persistenceRangeList$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                try {
                    String json = GsonUtil.getGson().toJson(this.a.a);
                    if (json == null) {
                        json = "";
                    }
                    SPUtils sPUtils = this.a.getSPUtils();
                    String strG4 = sPUtils.g4(i, "im_thread_read_version_range");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMSDK_SPUtils setImThreadReadVersionRange key=");
                    sb.append(strG4);
                    sb.append(", value=");
                    sb.append(json);
                    sPUtils.logi(StringBuilderCache.release(sb));
                    sPUtils.a.putString(strG4, json);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.mo.ThreadReadVersionRangeManager$persistenceRangeList$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                    this.a.loge("persistenceRangeList failed!", th);
                }
                return Unit.INSTANCE;
            }
        }, null, getExecutorFactory().I0());
    }

    @Override // com.bytedance.im.core.model.BaseVersionRangeManager
    public final ArrayList<Range> n3(int i) {
        SPUtils sPUtils = getSPUtils();
        String strG4 = sPUtils.g4(i, "im_thread_read_version_range");
        String string = sPUtils.a.getString(strG4, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getImThreadReadVersionRange key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(string);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(string)) {
            return new ArrayList<>();
        }
        try {
            ArrayList arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.ThreadReadVersionRangeManager$loadRangeList$rangeList$1
            }.getType());
            if (arrayList != null) {
                this.a.addAll(arrayList);
            }
            logi("loadRangeList success, rangeList:" + this.a);
            return new ArrayList<>(this.a);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.thr7", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
            loge("loadRangeList failed! json:" + string, th);
            return new ArrayList<>();
        }
    }
}
