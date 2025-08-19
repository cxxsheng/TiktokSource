package com.ss.android.ugc.aweme.feed.alien_card;

import X.C1675570tay;
import X.C1979607iR;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.alien_card.FeedAlienCardControlComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAlienCardControlComponent extends AbsFeedComponent {
    public C1675570tay j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedAlienCardControlComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAlienCardControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1675570tay c1675570tay = this.j;
        if (c1675570tay != null) {
            c1675570tay.c.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1675570tay c1675570tay = this.j;
        if (c1675570tay != null) {
            c1675570tay.c.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            C1675570tay c1675570tay = (C1675570tay) ViewModelProviders.of(fragmentP).get(C1675570tay.class);
            this.j = c1675570tay;
            if (c1675570tay != null) {
                c1675570tay.e = getEventType();
            }
            C1675570tay c1675570tay2 = this.j;
            if (c1675570tay2 != null) {
                c1675570tay2.b = new ALambdaS832S0100000_1(this, 187);
            }
        }
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        VerticalViewPager verticalViewPagerLJFF = null;
        if (feedViewPagerContext != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        }
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new C1979607iR() { // from class: X.0tax
                @Override // X.C1979607iR, X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    Aweme currentItem;
                    int i;
                    String str;
                    FeedAlienCardControlComponent feedAlienCardControlComponent = this.a;
                    C1675570tay c1675570tay3 = feedAlienCardControlComponent.j;
                    if (c1675570tay3 != null && (currentItem = feedAlienCardControlComponent.a.feedDataContext().getCurrentItem()) != null) {
                        c1675570tay3.a = currentItem;
                        Set<String> set = c1675570tay3.c;
                        String aid = currentItem.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        if (set.add(aid)) {
                            Set<String> set2 = C1675600tb1.LIZ;
                            if (C1675600tb1.LIZJ(currentItem)) {
                                C1675550taw c1675550taw = C1675550taw.LIZ;
                                String eventType = this.a.getEventType();
                                c1675550taw.getClass();
                                Intrinsics.checkNotNullParameter(eventType, "eventType");
                                Keva kevaLIZ = C1024240ceR.LIZ(eventType, false);
                                FeedEventCardInfo feedEventCardInfo = currentItem.feedEventCardInfo;
                                if (feedEventCardInfo != null) {
                                    str = feedEventCardInfo.businessId;
                                } else {
                                    str = null;
                                }
                                String strLJIILL = C1675190taM.LJIILL(currentItem, str);
                                if (strLJIILL == null) {
                                    strLJIILL = C780720Ud9.LIZ(currentItem);
                                }
                                kevaLIZ.storeString("time_biz_id", strLJIILL);
                                kevaLIZ.storeLong("time_card_show", System.currentTimeMillis());
                            }
                            C1675550taw c1675550taw2 = C1675550taw.LIZ;
                            String eventType2 = this.a.getEventType();
                            c1675550taw2.getClass();
                            Intrinsics.checkNotNullParameter(eventType2, "eventType");
                            int iLIZJ = C780720Ud9.LIZJ(eventType2).LIZJ(eventType2, null);
                            if (C1675550taw.LJII(currentItem)) {
                                if (C780720Ud9.LIZJ(eventType2).LJFF(eventType2, null)) {
                                    int i2 = c1675570tay3.g + 1;
                                    if (i2 > iLIZJ) {
                                        c1675570tay3.g = 1;
                                        c1675570tay3.f = 1;
                                    } else {
                                        c1675570tay3.g = i2;
                                        c1675570tay3.f++;
                                    }
                                }
                                if (C780720Ud9.LIZJ(eventType2).LIZ(eventType2, null)) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j = c1675570tay3.Zk1().getLong("time_card_show", 0L);
                                    float f = 60;
                                    long jLIZIZ = ((long) (C780720Ud9.LIZJ(eventType2).LIZIZ(eventType2, null) * f * f * 1000)) + j;
                                    if (jLIZIZ < jCurrentTimeMillis) {
                                        c1675570tay3.Zk1().storeInt("time_limit_counter", 1);
                                    } else {
                                        c1675570tay3.Zk1().storeInt("time_limit_counter", c1675570tay3.Zk1().getInt("time_limit_counter", 0) + 1);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("更新时间频控数据，上一张卡片展示时间: ");
                                    sb.append(j);
                                    sb.append(", 下一次能展示时间: ");
                                    sb.append(jLIZIZ);
                                    sb.append(", 当前时间: ");
                                    sb.append(jCurrentTimeMillis);
                                    C1675600tb1.LJIILJJIL(currentItem, StringBuilderCache.release(sb), eventType2);
                                    return;
                                }
                                return;
                            }
                            if (!C780720Ud9.LIZJ(eventType2).LJFF(eventType2, null) || (i = c1675570tay3.g) <= 0) {
                                return;
                            }
                            int i3 = i + 1;
                            if (i3 > iLIZJ) {
                                c1675570tay3.g = 0;
                                c1675570tay3.f = 0;
                            } else {
                                c1675570tay3.g = i3;
                            }
                        }
                    }
                }
            });
        }
    }
}
