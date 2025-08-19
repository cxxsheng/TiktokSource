package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview;

import X.C0N55;
import X.C5643021u;
import android.animation.AnimatorSet;
import android.view.View;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes7.dex */
public final class ItemAnimationController {
    public final C0N55 LIZ;
    public final View LIZIZ;
    public CoroutineScope LIZJ;
    public AnimatorSet LIZLLL;
    public AnimatorSet LJ;
    public ChannelVO LJFF;
    public ChannelVO.Animation LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;

    public static final class ChannelSwiperStorageStruct {
        public final List<Long> clickTimes;

        public final ChannelSwiperStorageStruct copy(List<Long> list) {
            return new ChannelSwiperStorageStruct(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ChannelSwiperStorageStruct) && Intrinsics.areEqual(this.clickTimes, ((ChannelSwiperStorageStruct) obj).clickTimes);
        }

        public int hashCode() {
            List<Long> list = this.clickTimes;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChannelSwiperStorageStruct(clickTimes=");
            sb.append(this.clickTimes);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<Long> getClickTimes() {
            return this.clickTimes;
        }

        public ChannelSwiperStorageStruct() {
            this(null);
        }

        public ChannelSwiperStorageStruct(List<Long> list) {
            this.clickTimes = list;
        }
    }

    public final void LIZ() {
        C5643021u.LIZIZ(new ALambdaS845S0100000_14(this, 290));
    }

    public final void LIZJ() {
        int i;
        if (this.LJII >= 0 && this.LJIIIIZZ >= 0 && (i = this.LJIIIZ) > 0 && this.LJIIJ >= i && this.LJIIJJI > 0 && this.LJIIL > 0 && this.LJIILIIL >= 0) {
            LIZ();
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
            this.LIZJ = CoroutineScope;
            if (CoroutineScope == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new ItemAnimationController$startAnimationInner$1(this, null), 3, null);
        }
    }

    public ItemAnimationController(C0N55 itemChangedListener, View targetView) {
        Intrinsics.checkNotNullParameter(itemChangedListener, "itemChangedListener");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = itemChangedListener;
        this.LIZIZ = targetView;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILIIL = -1L;
    }

    public final void LIZIZ(ChannelVO channel, int i) {
        ChannelVO.Animation animation;
        Integer hSpan;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LJFF = channel;
        ChannelVO.Data data = channel.getData();
        if (data != null && (animation = data.getAnimation()) != null) {
            this.LJI = animation;
            ChannelVO.Layout layout = channel.getLayout();
            if (layout != null && (hSpan = layout.getHSpan()) != null) {
                this.LJIIIZ = hSpan.intValue();
                List<ECCommonCard> items = channel.getData().getItems();
                if (items != null) {
                    this.LJIIJ = items.size();
                    Long carouselPeriod = animation.getCarouselPeriod();
                    if (carouselPeriod != null) {
                        long jLongValue = carouselPeriod.longValue() * 1000;
                        this.LJIIJJI = jLongValue;
                        this.LJII = i;
                        this.LJIIIIZZ = i;
                        this.LJIIL = this.LJIIIZ * jLongValue;
                        this.LJIILIIL = (r2 - i) * jLongValue;
                        LIZJ();
                    }
                }
            }
        }
    }
}
