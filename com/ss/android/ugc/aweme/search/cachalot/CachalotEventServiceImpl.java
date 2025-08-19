package com.ss.android.ugc.aweme.search.cachalot;

import X.C0YN4;
import X.C898070Z4w;
import Y.ACallableS116S0200000_21;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTestEnv;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.common.abtest.experiment.AllowCardReuseExperiment;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotEventServiceImpl implements CachalotEvent.IService {
    public static volatile CachalotEventServiceImpl LIZJ;
    public final String LIZ = "cachalot_event";
    public final String LIZIZ = "CachalotError";

    public static CachalotEventServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (CachalotEventServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CachalotEventServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
    public final Gson gson() {
        return C898070Z4w.LIZ;
    }

    public static CachalotEvent.IService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CachalotEvent.IService.class, false);
        if (serviceFromMap != null) {
            return (CachalotEvent.IService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
    public final void LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (((Boolean) SearchLocalTestCrashExperiment.LIZ.getValue()).booleanValue()) {
            SearchTool.LIZLLL(e);
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
    public final boolean LIZIZ(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (SearchTestEnv.LIZJ) {
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (C0YN4.LIZIZ(itemView) instanceof BulletWrapperView) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
    public final void LIZLLL(CachalotEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LIZIZ(new ACallableS116S0200000_21(event, this, 14));
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.CachalotEvent.IService
    public final RenderPipelineContext LIZJ(String business, String containerName) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        return new RenderPipelineContext(business, ((Boolean) AllowCardReuseExperiment.LIZ.getValue()).booleanValue());
    }
}
