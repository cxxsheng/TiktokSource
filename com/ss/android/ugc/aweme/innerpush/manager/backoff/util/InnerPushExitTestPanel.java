package com.ss.android.ugc.aweme.innerpush.manager.backoff.util;

import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.InnerPushBackOffInterceptor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushSPUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InnerPushExitTestPanel {
    public static final InnerPushExitTestPanel INSTANCE = new InnerPushExitTestPanel();
    public static final ConcurrentHashMap<String, InnerPushExitStateInfo> exitInfo = new ConcurrentHashMap<>();
    public static DuxBasicPanel panel;

    public static final class InnerPushExitStateInfo {
        public final InnerPushExitCheckInfo checkInfo;
        public final int curNoClickCount;
        public final int curSlideCount;

        private Object[] getObjects() {
            return new Object[]{this.checkInfo, Integer.valueOf(this.curSlideCount), Integer.valueOf(this.curNoClickCount)};
        }

        public final InnerPushExitStateInfo copy(InnerPushExitCheckInfo checkInfo, int i, int i2) {
            Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
            return new InnerPushExitStateInfo(checkInfo, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InnerPushExitStateInfo) {
                return CheckNpe.checkEqual(((InnerPushExitStateInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("InnerPushExitTestPanel$InnerPushExitStateInfo:%s,%s,%s", getObjects());
        }

        public final InnerPushExitCheckInfo getCheckInfo() {
            return this.checkInfo;
        }

        public final int getCurNoClickCount() {
            return this.curNoClickCount;
        }

        public final int getCurSlideCount() {
            return this.curSlideCount;
        }

        public InnerPushExitStateInfo(InnerPushExitCheckInfo checkInfo, int i, int i2) {
            Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
            this.checkInfo = checkInfo;
            this.curSlideCount = i;
            this.curNoClickCount = i2;
        }
    }

    public final void showPanel() {
    }

    public final void clearExitInfo() {
        InnerPushBackOffInterceptor.INSTANCE.clearExitInfo();
        InnerPushSPUtils.INSTANCE.clearAllBannerStatus();
        exitInfo.clear();
        DuxBasicPanel duxBasicPanel = panel;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
    }

    private final String buildDescription() {
        ConcurrentHashMap<String, InnerPushExitStateInfo> concurrentHashMap = exitInfo;
        if (concurrentHashMap.isEmpty()) {
            return "退场记录为空";
        }
        StringBuilder sb = new StringBuilder();
        Collection<InnerPushExitStateInfo> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collectionValues) {
            String dimension = ((InnerPushExitStateInfo) obj).getCheckInfo().getDimension();
            Object arrayList = linkedHashMap.get(dimension);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(dimension, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("【维度：");
            sb2.append((String) entry.getKey());
            sb2.append("】\n");
            sb.append(StringBuilderCache.release(sb2));
            for (InnerPushExitStateInfo innerPushExitStateInfo : (Iterable) entry.getValue()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(innerPushExitStateInfo.getCheckInfo().getName());
                sb3.append("：上滑[");
                sb3.append(innerPushExitStateInfo.getCurSlideCount());
                sb3.append('/');
                sb3.append(innerPushExitStateInfo.getCheckInfo().getSlideCount());
                sb3.append(']');
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("，不点击[");
                sb4.append(innerPushExitStateInfo.getCurNoClickCount());
                sb4.append('/');
                sb4.append(innerPushExitStateInfo.getCheckInfo().getNotClickCount());
                sb4.append("]\n");
                sb.append(StringBuilderCache.release(sb4));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void saveExitInfo(InnerPushExitStateInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }
}
