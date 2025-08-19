package com.ss.android.ugc.aweme.topic.container.card.impl;

import X.C0G0D;
import X.C1073260dvV;
import X.C1074360dxH;
import X.C2227308hI;
import X.C866380Xs1;
import X.C870470Xyc;
import X.C873350Y7u;
import X.C873710Y9e;
import X.C878160YQh;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TopicSingleVideoCardImpl extends AbsTopicVideoCardImpl {
    public final Lazy g;
    public final Lazy h;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return (View) this.g.getValue();
    }

    @Override // X.AbstractC882730YdI
    public final void LJJLIIIJJIZ(Object obj) throws Resources.NotFoundException {
        UrlModel originCover;
        Integer numValueOf;
        Float fValueOf;
        C866380Xs1 c866380Xs1;
        TopicVideoCardStruct topicVideoCardStruct = (TopicVideoCardStruct) obj;
        if (topicVideoCardStruct != null) {
            ItemMobParam itemMobParamLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(this.e.LIZJ, topicVideoCardStruct);
            if (itemMobParamLJJLIIIJLLLLLLLZ != null) {
                ((AbsSearchViewHolder) this.h.getValue()).LJJII(itemMobParamLJJLIIIJLLLLLLLZ);
                C878160YQh.LIZ.LIZ(itemMobParamLJJLIIIJLLLLLLLZ);
                itemMobParamLJJLIIIJLLLLLLLZ.LJJIIJZLJL.put("is_fullscreen", "0");
                itemMobParamLJJLIIIJLLLLLLLZ.LJJIIJZLJL.put("token_type", UGCMonitor.TYPE_VIDEO);
            }
            C870470Xyc c870470Xyc = (C870470Xyc) this.h.getValue();
            int bindPosition = getBindPosition();
            c870470Xyc.getClass();
            Aweme aweme = topicVideoCardStruct.getAweme();
            if (aweme != null) {
                c870470Xyc.r = aweme;
                c870470Xyc.u = bindPosition;
                View view = c870470Xyc.itemView;
                UrlModel labelThumb = null;
                if ((view instanceof C866380Xs1) && (c866380Xs1 = (C866380Xs1) view) != null) {
                    c866380Xs1.setEnterFrom(c870470Xyc.LJJJIL().LJII);
                    c866380Xs1.setPageType(((Number) c870470Xyc.q.getValue()).intValue());
                    c866380Xs1.setActionHelper(c870470Xyc.p);
                    c866380Xs1.setItemMobParams(c870470Xyc.LJJJIL());
                    c866380Xs1.LIZ(c870470Xyc.f2488m, topicVideoCardStruct, (C1074360dxH) c870470Xyc.f2489t.getValue(), (C1073260dvV) c870470Xyc.s.getValue());
                }
                Aweme aweme2 = topicVideoCardStruct.getAweme();
                if (aweme2 != null) {
                    C873350Y7u c873350Y7uE = c870470Xyc.l.e();
                    if (c873350Y7uE != null) {
                        c873350Y7uE.n = aweme2;
                    }
                    SearchVideoDataProvider dataProvider = c870470Xyc.getDataProvider();
                    if (dataProvider != null) {
                        dataProvider.x = c870470Xyc.LJJJIL();
                    }
                    C873350Y7u c873350Y7uE2 = c870470Xyc.l.e();
                    if (c873350Y7uE2 != null) {
                        c873350Y7uE2.n = aweme2;
                    }
                    c870470Xyc.s2(c870470Xyc.u);
                    c870470Xyc.h.bind(aweme2);
                    SmartImageView smartImageView = c870470Xyc.i;
                    if (smartImageView != null) {
                        Video video = aweme2.getVideo();
                        smartImageView.setPlaceholderImage(R.drawable.__res_0x7f08423b);
                        if (video != null) {
                            originCover = video.getOriginCover();
                        } else {
                            originCover = null;
                        }
                        if (originCover != null) {
                            Video video2 = aweme2.getVideo();
                            if (video2 != null) {
                                numValueOf = Integer.valueOf(video2.getHeight());
                            } else {
                                numValueOf = null;
                            }
                            float fLJI = C0G0D.LJI(numValueOf);
                            if (aweme2.getVideo() != null) {
                                fValueOf = Float.valueOf(r0.getWidth());
                            } else {
                                fValueOf = null;
                            }
                            float fLJFF = fLJI / C0G0D.LJFF(fValueOf);
                            if (fLJFF < 1.0f) {
                                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                                int i = layoutParams.width;
                                int i2 = (int) (i * fLJFF);
                                layoutParams.width = i;
                                layoutParams.height = i2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                                FrescoHelper.LIZLLL(smartImageView, originCover, i, i2, null);
                            } else {
                                FrescoHelper.LIZLLL(smartImageView, originCover, 0, 0, null);
                            }
                        } else {
                            if ((video == null || (labelThumb = video.getCover()) == null) && aweme2.getImageInfos() != null) {
                                List<ImageInfo> imageInfos = aweme2.getImageInfos();
                                Intrinsics.checkNotNull(imageInfos);
                                if (imageInfos.size() > 1) {
                                    List<ImageInfo> imageInfos2 = aweme2.getImageInfos();
                                    Intrinsics.checkNotNull(imageInfos2);
                                    labelThumb = imageInfos2.get(0).getLabelThumb();
                                }
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(labelThumb));
                            lightenImageRequestBuilderLoad.callerId("TopicVideoViewHolder");
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                    C873710Y9e c873710Y9e = c870470Xyc.p;
                    c873710Y9e.e = aweme2;
                    c873710Y9e.d = topicVideoCardStruct;
                    c873710Y9e.LIZLLL(c870470Xyc.LJJJIL());
                    c870470Xyc.p.h = c870470Xyc.u;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicSingleVideoCardImpl(CachalotContext cachalotContext, ViewGroup parent) {
        super(cachalotContext, parent);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 439));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(cachalotContext, parent, 93));
    }
}
