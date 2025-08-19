package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou;

import X.C0N4K;
import X.C0N5H;
import X.C0N5J;
import X.C0N5N;
import X.C585190MqY;
import X.C590830Mze;
import X.InterfaceC590870Mzi;
import android.view.View;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.BigCardTitleView$playLottie$1$sub$1;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.AnimationType;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECProductStruct;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ChannelNew41VH extends ChannelBaseVH implements InterfaceC590870Mzi {
    public static final /* synthetic */ int l = 0;
    public final C0N5H h;
    public final C0N5N i;
    public final Function0<Boolean> j;
    public final C0N5J k;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
        this.k.LJ();
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
        this.k.b = false;
        this.h.LIZIZ();
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
        BigCardTitleView$playLottie$1$sub$1 bigCardTitleView$playLottie$1$sub$1 = this.k.j;
        if (bigCardTitleView$playLottie$1$sub$1 != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.mallAllowEffectShow", bigCardTitleView$playLottie$1$sub$1);
        }
        ECEventCenter.unregisterJsEventSubscriber("disable_channel_swiper", this.h.j);
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void h2(ChannelVO channelVO) {
        String bgUrl;
        String bgUrl2;
        ChannelVO.Animation animation;
        List<ECCommonCard> subItems;
        Integer position;
        int iIntValue;
        ChannelVO.Data.Entrance entrance;
        List<ChannelVO.Data.EntrancePit> entranceContentFormat;
        String strLIZ;
        Object cover;
        String nYuanMPiece;
        Integer tagType;
        String content;
        int i;
        String str;
        Map<String, String> extra;
        ECProductStruct.Extra extra2;
        Integer tagType2;
        String content2;
        String nYuanMPiece2;
        long jLongValue;
        ECProductStruct.Extra extra3;
        Object coverWhiteBg;
        SkinConfigStyle skinConfigStyleLIZIZ;
        SkinConfigStyle.SecKillChannelStyle secKillChannelStyle;
        super.h2(channelVO);
        this.h.getTitleContainer().LIZ(channelVO, this.a, this.i);
        SimpleDraweeView title = this.h.getTitle();
        if (channelVO == null || (bgUrl = channelVO.getBgUrl()) == null) {
            bgUrl = "";
        }
        C585190MqY.LIZJ(title, bgUrl, this.a.k);
        C590830Mze c590830Mze = this.a;
        if (!(c590830Mze instanceof C590830Mze)) {
            c590830Mze = null;
        }
        int i2 = 0;
        if (c590830Mze == null || (skinConfigStyleLIZIZ = c590830Mze.LIZIZ()) == null || (secKillChannelStyle = skinConfigStyleLIZIZ.getSecKillChannelStyle()) == null || (bgUrl2 = secKillChannelStyle.getBgUrl()) == null || bgUrl2.length() == 0) {
            bgUrl2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/sshfteh7nuhpebps/20240513-114509.png";
        }
        C585190MqY.LIZJ(this.h.getBgStyleContainer(), bgUrl2, this.a.k);
        if (channelVO != null) {
            ChannelVO.Data data = channelVO.getData();
            if (data != null) {
                animation = data.getAnimation();
            } else {
                animation = null;
            }
            ChannelVO.Data data2 = channelVO.getData();
            if (data2 != null && (subItems = data2.getSubItems()) != null) {
                for (ECCommonCard eCCommonCard : subItems) {
                    if (eCCommonCard != null && (position = eCCommonCard.getPosition()) != null && (iIntValue = position.intValue()) >= 0) {
                        List<ECCommonCard> items = channelVO.getData().getItems();
                        if (items != null) {
                            ECProductStruct product = eCCommonCard.getProduct();
                            if (product == null || (coverWhiteBg = product.getCoverWhiteBg()) == null || (strLIZ = C0N4K.LIZ(coverWhiteBg)) == null) {
                                ECProductStruct product2 = eCCommonCard.getProduct();
                                if (product2 != null && (cover = product2.getCover()) != null) {
                                    strLIZ = C0N4K.LIZ(cover);
                                } else {
                                    strLIZ = null;
                                }
                            }
                            if (animation != null) {
                                int value = AnimationType.TAG_SUB_PRODUCT_CAROUSEL.getValue();
                                Integer animationType = animation.getAnimationType();
                                if (animationType != null && value == animationType.intValue()) {
                                    Map<Integer, ECCommonCard.AnimItem> animItems = eCCommonCard.getAnimItems();
                                    Integer numValueOf = Integer.valueOf(i2);
                                    ChannelVO.Data.EntrancePit entrancePit = eCCommonCard.getEntrancePit();
                                    if (entrancePit != null) {
                                        tagType2 = entrancePit.getTagType();
                                    } else {
                                        tagType2 = null;
                                    }
                                    ChannelVO.Data.EntrancePit entrancePit2 = eCCommonCard.getEntrancePit();
                                    if (entrancePit2 != null) {
                                        content2 = entrancePit2.getContent();
                                    } else {
                                        content2 = null;
                                    }
                                    ECProductStruct product3 = eCCommonCard.getProduct();
                                    if (product3 != null && (extra3 = product3.getExtra()) != null) {
                                        nYuanMPiece2 = extra3.getNYuanMPiece();
                                    } else {
                                        nYuanMPiece2 = null;
                                    }
                                    Long carouselPeriod = animation.getCarouselPeriod();
                                    long jLongValue2 = 0;
                                    if (carouselPeriod != null) {
                                        jLongValue = carouselPeriod.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    long j = jLongValue * 1000;
                                    long j2 = 2;
                                    Long carouselTimes = animation.getCarouselTimes();
                                    if (carouselTimes != null) {
                                        jLongValue2 = carouselTimes.longValue();
                                    }
                                    animItems.put(numValueOf, new ECCommonCard.AnimItem(tagType2, content2, strLIZ, -1, Integer.valueOf(iIntValue), nYuanMPiece2, 1000L, Long.valueOf(j), Long.valueOf(j2 * jLongValue2)));
                                }
                            }
                            ECProductStruct product4 = eCCommonCard.getProduct();
                            if (product4 != null && (extra2 = product4.getExtra()) != null) {
                                nYuanMPiece = extra2.getNYuanMPiece();
                            } else {
                                nYuanMPiece = null;
                            }
                            Map<Integer, ECCommonCard.AnimItem> animItems2 = eCCommonCard.getAnimItems();
                            ChannelVO.Data.EntrancePit entrancePit3 = eCCommonCard.getEntrancePit();
                            if (entrancePit3 != null) {
                                tagType = entrancePit3.getTagType();
                            } else {
                                tagType = null;
                            }
                            ChannelVO.Data.EntrancePit entrancePit4 = eCCommonCard.getEntrancePit();
                            if (entrancePit4 != null) {
                                content = entrancePit4.getContent();
                            } else {
                                content = null;
                            }
                            if (animation != null && (extra = animation.getExtra()) != null) {
                                str = extra.get(nYuanMPiece);
                                i = -1;
                            } else {
                                i = -1;
                                str = null;
                            }
                            animItems2.put(1, new ECCommonCard.AnimItem(tagType, content, str, Integer.valueOf(i), Integer.valueOf(iIntValue), nYuanMPiece, null, null, null));
                            items.add(iIntValue, eCCommonCard);
                        }
                        ChannelVO.Data.EntrancePit entrancePit5 = eCCommonCard.getEntrancePit();
                        if (entrancePit5 != null && (entrance = channelVO.getData().getEntrance()) != null && (entranceContentFormat = entrance.getEntranceContentFormat()) != null) {
                            entranceContentFormat.add(iIntValue, entrancePit5);
                        }
                    }
                    i2 = 0;
                }
            }
        }
        this.h.LIZ(channelVO, this.a);
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        this.k.LIZLLL(bool, z, z2);
        if (!z) {
            this.h.LIZIZ();
        }
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void i2(int i, long j, Map<String, ? extends Object> map) {
        super.i2(i, j, map);
        this.k.LIZJ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelNew41VH(C0N5H channelCardView, C590830Mze mallContext, C0N5N action, Function0<Boolean> function0) {
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = channelCardView;
        this.i = action;
        this.j = function0;
        this.k = channelCardView.getTitleContainer();
        channelCardView.setClickItem(new ALambdaS898S0100000_14(this, 257));
        j2(channelCardView.getTitleContainer());
        mallContext.LIZ(this);
    }
}
