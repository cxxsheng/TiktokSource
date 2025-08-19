package com.ss.android.ugc.aweme.notice;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.homepage.notice.component.MANoticeCountHotLaunchRequestComponent;
import com.ss.android.ugc.aweme.homepage.notice.component.MAPullNewsCountComponent;
import com.ss.android.ugc.aweme.homepage.notice.component.MPFNoticeComponent;
import com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class NoticeDYOnlyServiceImpl implements INoticeDYOnlyService {
    public static volatile NoticeDYOnlyServiceImpl LIZ;

    public static NoticeDYOnlyServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (NoticeDYOnlyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeDYOnlyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final Class<?> LIZLLL() {
        return UrgeDetailActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final BaseComponent<? extends ViewModel> LIZ() {
        return new MANoticeCountHotLaunchRequestComponent();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final BaseComponent<? extends ViewModel> LIZJ() {
        return new MPFNoticeComponent();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new MAPullNewsCountComponent());
    }
}
