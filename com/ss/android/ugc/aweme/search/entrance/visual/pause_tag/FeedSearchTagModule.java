package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag;

import X.AnonymousClass1454;
import X.C21621719cq;
import X.C21629519e6;
import X.C3271018o;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagDefaultTagEnable;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagOptimizeV3AB;
import com.ss.android.ugc.aweme.search.tag.helper.TagOriginHelper;
import com.ss.android.ugc.aweme.search.tag.mob.SearchVisionVideoTagMonitorEvent;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedSearchTagModule extends QUIModule {
    public final VideoSearchTagPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSearchTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedSearchTagModule(int i) {
        super(i);
        this.a = new VideoSearchTagPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        List<InteractStickerStruct> interactStickerStructs;
        Boolean boolValueOf;
        VSearchTagStruct vSearchTagStruct;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (AnonymousClass1454.LIZIZ.LJIIJJI(videoItemParams.getAweme(), videoItemParams.getEventType())) {
            return 8;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (vSearchTagStruct = aweme.vtagSearch) != null && vSearchTagStruct.vtagEnable) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        if (!z) {
            Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
            VSearchTagStruct vSearchTagStruct2 = videoItemParams.getAweme().vtagSearch;
            if (vSearchTagStruct2 != null) {
                boolValueOf = Boolean.valueOf(vSearchTagStruct2.defaultVtagEnable);
            } else {
                boolValueOf = null;
            }
            if (!SearchVisionTagDefaultTagEnable.LIZ(boolValueOf)) {
                return 8;
            }
        }
        TagOriginHelper tagOriginHelper = TagOriginHelper.INSTANCE;
        Aweme aweme2 = videoItemParams.getAweme();
        tagOriginHelper.getClass();
        if (!TagOriginHelper.LIZIZ(aweme2, UGCMonitor.TYPE_VIDEO) || !C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
            return 8;
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if ((aweme3 != null && aweme3.getAwemeType() == 68) || C21629519e6.LJJIJL(videoItemParams.getAweme())) {
            return 8;
        }
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 != null && (interactStickerStructs = aweme4.getInteractStickerStructs()) != null && !interactStickerStructs.isEmpty() && !((Boolean) SearchVisionTagOptimizeV3AB.LIZ.getValue()).booleanValue()) {
            if (C3271018o.LIZ) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent = new SearchVisionVideoTagMonitorEvent();
                Aweme aweme5 = videoItemParams.getAweme();
                if (aweme5 != null) {
                    aid = aweme5.getAid();
                }
                searchVisionVideoTagMonitorEvent.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent.LIZLLL(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
                searchVisionVideoTagMonitorEvent.LIZLLL("type", "request_intercept_interaction");
                searchVisionVideoTagMonitorEvent.post();
            }
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d09bc);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
