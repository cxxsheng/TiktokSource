package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button;

import X.C032X;
import X.C1AS2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button.FeedTabGuideBtnPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTabGuideButtonFactory implements IFeedBottomBtnFactory {
    public static volatile FeedTabGuideButtonFactory LIZJ;
    public final C032X LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.032X
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return "hp_tab_guide";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return null;
        }
    };

    public static FeedTabGuideButtonFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedTabGuideButtonFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedTabGuideButtonFactory();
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
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.14EX
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedTabGuideBtnPresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09cf, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                CommonBtnInfoStruct commonBtnInfoStruct;
                CopyOnWriteArrayList<C14EW> copyOnWriteArrayList;
                C14EY c14ey;
                String str;
                CharSequence charSequence;
                CharSequence charSequence2;
                List<CommonBtnInfoStruct> list;
                Object next;
                String str2;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Aweme aweme = videoItemParams.getAweme();
                String eventType = videoItemParams.getEventType();
                CommonBtnStruct commonBtnStruct = videoItemParams.getAweme().commonButton;
                String str3 = null;
                if (commonBtnStruct != null && (list = commonBtnStruct.buttonList) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) next).basicInfo;
                            if (commonBtnBasicInfoStruct != null) {
                                str2 = commonBtnBasicInfoStruct.btnName;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual(str2, btnName)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    commonBtnInfoStruct = (CommonBtnInfoStruct) next;
                } else {
                    commonBtnInfoStruct = null;
                }
                AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(aweme, eventType);
                if (awemeFeedTabGuideModelLIZ == null) {
                    return false;
                }
                C1AS2 c1as2 = C1AS2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldActivate aweme ");
                sb.append(aweme.getAid());
                sb.append(", btnName ");
                sb.append(btnName);
                sb.append(", feedTabGuideModel ");
                sb.append(awemeFeedTabGuideModelLIZ);
                sb.append(", ");
                sb.append(commonBtnInfoStruct);
                c1as2.LIZLLL("FeedTabGuideBtnModule", StringBuilderCache.release(sb));
                if (commonBtnInfoStruct == null) {
                    return false;
                }
                C14EZ c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
                if (c14ez != null && (copyOnWriteArrayList = c14ez.LJFF) != null && !copyOnWriteArrayList.isEmpty()) {
                    C14EW c14ewLJI = C20273814Ej.LJI(aweme, eventType);
                    if (c14ewLJI != null && (c14ey = c14ewLJI.LIZIZ) != null) {
                        Pair pairLIZ = C14EV.LIZ(commonBtnInfoStruct.basicInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onAsyncBind targetTabId ");
                        if (pairLIZ != null) {
                            str = (String) pairLIZ.getFirst();
                        } else {
                            str = null;
                        }
                        sb2.append(str);
                        sb2.append(", componentId ");
                        if (pairLIZ != null) {
                            str3 = (String) pairLIZ.getSecond();
                        }
                        sb2.append(str3);
                        sb2.append(", canShowButtonInfo ");
                        sb2.append(c14ey);
                        c1as2.LIZLLL("FeedTabGuideBtnModule", StringBuilderCache.release(sb2));
                        if (pairLIZ == null || (charSequence = (CharSequence) pairLIZ.getFirst()) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) pairLIZ.getSecond()) == null || charSequence2.length() == 0 || !Intrinsics.areEqual(pairLIZ.getFirst(), c14ey.LIZIZ) || !Intrinsics.areEqual(pairLIZ.getSecond(), c14ey.LIZ)) {
                            return false;
                        }
                        c1as2.LIZLLL("FeedTabGuideBtnModule", "shouldActivate return true!!");
                        return true;
                    }
                    c1as2.LIZLLL("FeedTabGuideBtnModule", "shouldActivate canShowButtonInfo is null");
                    return false;
                }
                c1as2.LIZLLL("FeedTabGuideBtnModule", "shouldActivate pitayaCandidates is null");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldCreateModule, mEventType ");
        sb.append(feedParams.getEventType());
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        Lazy lazy = FeedTabGuideConfigExperiment.LIZ;
        return FeedTabGuideConfigExperiment.LIZIZ(feedParams.getEventType());
    }
}
