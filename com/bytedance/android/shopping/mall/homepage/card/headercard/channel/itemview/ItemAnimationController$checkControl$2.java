package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview;

import X.C0N4J;
import X.C589700Mxp;
import X.C591350N1e;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.ItemAnimationController;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.ItemAnimationController$checkControl$2", f = "ItemAnimationController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ItemAnimationController$checkControl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ ItemAnimationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemAnimationController$checkControl$2(ItemAnimationController itemAnimationController, Continuation<? super ItemAnimationController$checkControl$2> continuation) {
        super(2, continuation);
        this.this$0 = itemAnimationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ItemAnimationController$checkControl$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelVO.Animation animation;
        Long dayRange;
        String componentId;
        boolean z;
        List<Long> clickTimes;
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                animation = this.this$0.LJI;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.ItemAnimationController$checkControl$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C589700Mxp.LJIIL(e, e.getMessage());
            }
            if (animation != null && (dayRange = animation.getDayRange()) != null) {
                long millis = TimeUnit.DAYS.toMillis(dayRange.longValue());
                long jCurrentTimeMillis = System.currentTimeMillis();
                ChannelVO channelVO = this.this$0.LJFF;
                if (channelVO != null) {
                    componentId = channelVO.getComponentId();
                } else {
                    componentId = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("channel_swiper_na_");
                sb.append(componentId);
                String strRelease = StringBuilderCache.release(sb);
                C0N4J c0n4jLIZJ = ECHybrid.INSTANCE.LIZJ();
                String str = "";
                if (c0n4jLIZJ != null && (string = c0n4jLIZJ.getString(strRelease, "")) != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ItemAnimationController.ChannelSwiperStorageStruct channelSwiperStorageStruct = (ItemAnimationController.ChannelSwiperStorageStruct) C591350N1e.LIZJ().fromJson(str, ItemAnimationController.ChannelSwiperStorageStruct.class);
                    Ref.IntRef intRef = new Ref.IntRef();
                    if (channelSwiperStorageStruct != null && (clickTimes = channelSwiperStorageStruct.getClickTimes()) != null) {
                        Iterator<T> it = clickTimes.iterator();
                        while (it.hasNext()) {
                            if (millis > jCurrentTimeMillis - ((Number) it.next()).longValue()) {
                                intRef.element++;
                            }
                        }
                    }
                    if (intRef.element >= 3) {
                        return Boxing.boxBoolean(false);
                    }
                }
                return Boxing.boxBoolean(true);
            }
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
