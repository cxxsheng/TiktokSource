package com.bytedance.common.ultra.danmaku.filter;

import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FilterRegister implements IDanmakuFilterRegister {
    public static final int $stable = 8;
    public int filterFlag;
    public final List<IDanmakuFilter> renderFilters = new ArrayList();

    public final int getFilterFlag() {
        return this.filterFlag;
    }

    public final boolean getFilters$feed_danmaku_sdk_release(List<IDanmakuFilter> dest) {
        boolean zAddAll;
        Intrinsics.checkNotNullParameter(dest, "dest");
        synchronized (this.renderFilters) {
            zAddAll = dest.addAll(this.renderFilters);
        }
        return zAddAll;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister
    public void unRegister(int i) {
        if (!this.renderFilters.isEmpty()) {
            synchronized (this.renderFilters) {
                Iterator<IDanmakuFilter> it = this.renderFilters.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next().filterType() == i) {
                        it.remove();
                        z = true;
                    }
                }
                if (z) {
                    this.filterFlag++;
                }
            }
        }
    }

    public final int onEach$feed_danmaku_sdk_release(Function1<? super IDanmakuFilter, Boolean> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.renderFilters.isEmpty()) {
            return 0;
        }
        synchronized (this.renderFilters) {
            int size = this.renderFilters.size();
            for (int i = 0; i < size; i++) {
                if (block.invoke(this.renderFilters.get(i)).booleanValue()) {
                    return this.renderFilters.get(i).filterType();
                }
            }
            return 0;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister
    public void register(IDanmakuFilter danmakuFilter) {
        Intrinsics.checkNotNullParameter(danmakuFilter, "danmakuFilter");
        synchronized (this.renderFilters) {
            Iterator<IDanmakuFilter> it = this.renderFilters.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().filterType() != danmakuFilter.filterType()) {
                    i++;
                } else if (i >= 0) {
                    this.renderFilters.set(i, danmakuFilter);
                }
            }
            this.renderFilters.add(danmakuFilter);
            this.filterFlag++;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister
    public void unRegister(IDanmakuFilter danmakuFilter) {
        Intrinsics.checkNotNullParameter(danmakuFilter, "danmakuFilter");
        if (!this.renderFilters.isEmpty()) {
            synchronized (this.renderFilters) {
                if (this.renderFilters.remove(danmakuFilter)) {
                    this.filterFlag++;
                }
            }
        }
    }
}
