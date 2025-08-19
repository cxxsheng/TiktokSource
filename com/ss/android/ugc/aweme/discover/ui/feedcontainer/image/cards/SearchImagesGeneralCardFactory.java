package com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.cards;

import X.AbstractC878530YRs;
import X.C0Y0H;
import X.C0Y5V;
import Y.AObjectS742S0100000_21;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchImagesGeneralCardFactory extends AbstractC878530YRs<C0Y0H> {
    public static volatile SearchImagesGeneralCardFactory LIZIZ;

    public static SearchImagesGeneralCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchImagesGeneralCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchImagesGeneralCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "14";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0Y5V(parent, cachalotContext) { // from class: X.0Y5R
            public C0Y0H h;
            public final C0Y0C i;
            public final View j;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.j;
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                C0Y0H c0y0h = this.h;
                if (c0y0h != null) {
                    this.g.LJI(c0y0h);
                }
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                C0Y0H c0y0h = this.h;
                if (c0y0h != null) {
                    this.g.LJIIJ(c0y0h, this.i.C2());
                }
            }

            {
                C0Y0C c0y0c;
                super(cachalotContext);
                AObjectS742S0100000_21 aObjectS742S0100000_21 = new AObjectS742S0100000_21(this, 1);
                if (C147400ab.LIZ) {
                    c0y0c = new C0Y0C(parent, aObjectS742S0100000_21, cachalotContext) { // from class: X.0Y0D
                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
                        public final void t2(Aweme it) {
                            int width;
                            ConstraintLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Video video = it.getVideo();
                            int height = 0;
                            if (video != null) {
                                width = video.getWidth();
                            } else {
                                width = 0;
                            }
                            Video video2 = it.getVideo();
                            if (video2 != null) {
                                height = video2.getHeight();
                            }
                            float f = height / width;
                            ViewGroup.LayoutParams layoutParams2 = z2().getLayoutParams();
                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                                if (f < 0.75f) {
                                    layoutParams.dimensionRatio = "W,3:4";
                                } else if (f > 1.3333334f) {
                                    layoutParams.dimensionRatio = "W,4:3";
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("W,");
                                    sb.append(height);
                                    sb.append(':');
                                    sb.append(width);
                                    layoutParams.dimensionRatio = StringBuilderCache.release(sb);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(z2(), layoutParams);
                            }
                        }

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(aObjectS742S0100000_21, "jumpCallback");
                            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d304b, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, aObjectS742S0100000_21, cachalotContext);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
                        public final void s2(C869740XxR struct, int i, String str2, InterfaceC872790Y5q diggAwemeListener) {
                            String nickname;
                            Intrinsics.checkNotNullParameter(struct, "struct");
                            Intrinsics.checkNotNullParameter(diggAwemeListener, "diggAwemeListener");
                            super.s2(struct, i, "search_image", diggAwemeListener);
                            Aweme awemeLIZ = struct.LIZ();
                            if (awemeLIZ != null) {
                                View view = this.itemView;
                                User author = awemeLIZ.getAuthor();
                                if (author == null || (nickname = author.getNickname()) == null) {
                                    nickname = "";
                                }
                                view.setContentDescription(nickname);
                                C0Y0G.LIZ(this.itemView);
                            }
                        }
                    };
                } else {
                    c0y0c = new C0Y0C(parent, aObjectS742S0100000_21, cachalotContext) { // from class: X.0Y0E

                        /* renamed from: t, reason: collision with root package name */
                        public final C0Y0I f2492t;

                        @Override // X.C0Y0C
                        public final C0Y0F C2() {
                            return this.f2492t;
                        }

                        @Override // X.C0Y0C, com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
                        public final BaseSearchBottomBlock x2() {
                            return this.f2492t;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
                        public final void t2(Aweme it) {
                            int width;
                            ConstraintLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Video video = it.getVideo();
                            int height = 0;
                            if (video != null) {
                                width = video.getWidth();
                            } else {
                                width = 0;
                            }
                            Video video2 = it.getVideo();
                            if (video2 != null) {
                                height = video2.getHeight();
                            }
                            float f = height / width;
                            ViewGroup.LayoutParams layoutParams2 = z2().getLayoutParams();
                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                                if (f < 0.5625f) {
                                    layoutParams.dimensionRatio = "W,9:16";
                                } else if (f > 1.7777778f) {
                                    layoutParams.dimensionRatio = "W,16:9";
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("W,");
                                    sb.append(height);
                                    sb.append(':');
                                    sb.append(width);
                                    layoutParams.dimensionRatio = StringBuilderCache.release(sb);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(z2(), layoutParams);
                            }
                        }

                        /* JADX WARN: Illegal instructions before constructor call */
                        /* JADX WARN: Type inference failed for: r2v1, types: [X.0Y0I] */
                        {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(aObjectS742S0100000_21, "jumpCallback");
                            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d304c, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, aObjectS742S0100000_21, cachalotContext);
                            final View itemView = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            this.f2492t = new C0Y0F(itemView) { // from class: X.0Y0I
                                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock
                                public final void LIZJ() {
                                }

                                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock
                                public final int LIZLLL() {
                                    return R.drawable.__res_0x7f085406;
                                }

                                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock
                                public final void LJFF() {
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(itemView);
                                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                                }
                            };
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
                        public final void s2(C869740XxR struct, int i, String str2, InterfaceC872790Y5q diggAwemeListener) {
                            Intrinsics.checkNotNullParameter(struct, "struct");
                            Intrinsics.checkNotNullParameter(diggAwemeListener, "diggAwemeListener");
                            super.s2(struct, i, "search_image", diggAwemeListener);
                            if (struct.LIZ() != null) {
                                C0Y0G.LIZ(this.itemView);
                            }
                        }
                    };
                }
                this.i = c0y0c;
                View itemView = c0y0c.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                this.j = itemView;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String str2;
                String str3;
                C0Y0H c0y0h = (C0Y0H) obj;
                if (c0y0h != null) {
                    this.h = c0y0h;
                    C0Y0C c0y0c = this.i;
                    if ((c0y0c instanceof C0Y0C) && c0y0c != null) {
                        int bindPosition = getBindPosition();
                        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                        int iLIZIZ = C1165780gKj.LIZIZ("image");
                        String str4 = "";
                        if (iSearchCommonMobParamProviderLIZ == null) {
                            str2 = "";
                            str3 = "";
                        } else {
                            str3 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
                        }
                        LogPbBean logPbBean = new LogPbBean();
                        String imprId = logPbBean.getImprId();
                        if (imprId != null) {
                            str4 = imprId;
                        }
                        String strLJFF = C1972707hK.LIZ.LJFF(str4);
                        C0Y5X.LIZ.getClass();
                        String strLIZ = C0YEU.LIZ(14);
                        ISearchContext.LIZ.getClass();
                        String strLIZ2 = C0YET.LIZ(14);
                        ItemMobParam.LJLIL.getClass();
                        ItemMobParam itemMobParam = new ItemMobParam();
                        itemMobParam.LJJIIZI = "aweme_image";
                        itemMobParam.LJII = "search_image";
                        itemMobParam.LIZ = false;
                        itemMobParam.LJIIZILJ(str3);
                        itemMobParam.LJIILJJIL = str4;
                        Intrinsics.checkNotNull(strLJFF);
                        itemMobParam.LJIILL(strLJFF);
                        itemMobParam.LJIILL = logPbBean;
                        itemMobParam.LJIIZILJ = bindPosition;
                        itemMobParam.LJIJ(str2);
                        itemMobParam.LIZIZ = 14;
                        itemMobParam.LJJ(strLIZ);
                        itemMobParam.LJIJI(strLIZ2);
                        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(142));
                        c0y0c.LJJII(itemMobParam);
                        c0y0c.s2(c0y0h, getBindPosition(), "search_image", this.g.LJIILL());
                    }
                }
            }
        };
    }
}
