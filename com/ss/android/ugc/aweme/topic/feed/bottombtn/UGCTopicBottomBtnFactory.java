package com.ss.android.ugc.aweme.topic.feed.bottombtn;

import X.C790302w6;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.BtnActionInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UGCTopicBottomBtnFactory implements IFeedBottomBtnFactory {
    public static volatile UGCTopicBottomBtnFactory LIZJ;
    public final C790302w6 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02w6
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "join_trending_result";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static UGCTopicBottomBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (UGCTopicBottomBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new UGCTopicBottomBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.0Vlu
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(final IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedBottomBtnTemplatePresenter(ability) { // from class: X.0dzX
                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ability);
                        Intrinsics.checkNotNullParameter(ability, "ability");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJJLI(View view, C20273214Ed config) {
                        String str;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(config, "config");
                        Uri uri = Uri.parse(config.LIZ.schema);
                        Intrinsics.checkNotNull(uri);
                        Map<String, String> mapLJIIJJI = CommonUtilsKt.LJIIJJI(uri);
                        BtnActionInfo btnActionInfo = config.LIZ;
                        if (btnActionInfo.clickAction == 0 && (str = btnActionInfo.schema) != null && str.length() != 0) {
                            String str2 = this.h;
                            if (str2 == null) {
                                str2 = "";
                            }
                            mapLJIIJJI.put("enter_from", str2);
                        }
                        C1350040l7v c1350040l7v = C1350040l7v.LIZ;
                        InterfaceC1075770dzY.LIZ.getClass();
                        C1075790dza c1075790dzaLIZIZ = C1075800dzb.LIZIZ(mapLJIIJJI);
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        c1350040l7v.getClass();
                        C1350040l7v.LIZ(c1075790dzaLIZIZ, awemeLJJIJLIJ);
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        builderBuildUpon.clearQuery();
                        Intrinsics.checkNotNull(builderBuildUpon);
                        CommonUtilsKt.LIZLLL(builderBuildUpon, mapLJIIJJI);
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SmartRouter.buildRoute(view.getContext(), string).open();
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }
        };
    }
}
