package com.ss.ugc.android.cachalot.core.monitor;

import X.C0Z4R;
import X.C0Z4T;
import X.C893910YvK;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotEvent {
    public final String LIZ;
    public final C0Z4R LIZIZ;
    public final C0Z4T LIZJ;
    public C893910YvK LIZLLL;

    public interface IService {
        void LIZ(Throwable th);

        boolean LIZIZ(RecyclerView.ViewHolder viewHolder);

        RenderPipelineContext LIZJ(String str, String str2);

        void LIZLLL(CachalotEvent cachalotEvent);

        Gson gson();
    }

    public static final class Stub implements IService {
        @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
        public final void LIZ(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
        public final boolean LIZIZ(RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            return false;
        }

        @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
        public final void LIZLLL(CachalotEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
        public final Gson gson() {
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
        public final RenderPipelineContext LIZJ(String business, String containerName) {
            Intrinsics.checkNotNullParameter(business, "business");
            Intrinsics.checkNotNullParameter(containerName, "containerName");
            return new RenderPipelineContext(business, false);
        }
    }

    public CachalotEvent(String name, C0Z4R category, C0Z4T c0z4t) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = name;
        this.LIZIZ = category;
        this.LIZJ = c0z4t;
        this.LIZLLL = null;
    }
}
