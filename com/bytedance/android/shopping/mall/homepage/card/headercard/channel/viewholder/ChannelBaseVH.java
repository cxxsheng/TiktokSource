package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder;

import X.C0N42;
import X.C0N4J;
import X.C0N5M;
import X.C0N5N;
import X.C5643021u;
import X.C590830Mze;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.ItemAnimationController;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class ChannelBaseVH extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final C590830Mze a;
    public final C0N5N b;
    public ChannelVO c;
    public final Context d;
    public final View e;
    public View f;

    /* JADX WARN: Multi-variable type inference failed */
    public final void k2() {
        String componentId;
        List<Long> clickTimes;
        String string;
        ChannelVO channelVO = this.c;
        if (channelVO != null) {
            componentId = channelVO.getComponentId();
        } else {
            componentId = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel_swiper_na_");
        sb.append(componentId);
        String strRelease = StringBuilderCache.release(sb);
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        C0N4J c0n4jLIZJ = eCHybrid.LIZJ();
        String str = "";
        if (c0n4jLIZJ != null && (string = c0n4jLIZJ.getString(strRelease, "")) != null) {
            str = string;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str.length() > 0) {
            C5643021u.LIZIZ(new ALambdaS190S1100000_14(objectRef, (Ref.ObjectRef<ItemAnimationController.ChannelSwiperStorageStruct>) str, (String) 21));
            ItemAnimationController.ChannelSwiperStorageStruct channelSwiperStorageStruct = (ItemAnimationController.ChannelSwiperStorageStruct) objectRef.element;
            if (channelSwiperStorageStruct != null && (clickTimes = channelSwiperStorageStruct.getClickTimes()) != null) {
                if (clickTimes.size() >= 3) {
                    CollectionsKt__MutableCollectionsJVMKt.sort(clickTimes);
                    List listTakeLast = CollectionsKt___CollectionsKt.takeLast(clickTimes, 2);
                    clickTimes.clear();
                    clickTimes.addAll(listTakeLast);
                    clickTimes.add(Long.valueOf(jCurrentTimeMillis));
                } else {
                    clickTimes.add(Long.valueOf(jCurrentTimeMillis));
                }
            }
            C0N4J c0n4jLIZJ2 = eCHybrid.LIZJ();
            if (c0n4jLIZJ2 != null) {
                c0n4jLIZJ2.putString(strRelease, ECHybridGsonUtilKt.toJSONString(objectRef.element));
                return;
            }
            return;
        }
        C0N4J c0n4jLIZJ3 = eCHybrid.LIZJ();
        if (c0n4jLIZJ3 == null) {
            return;
        }
        c0n4jLIZJ3.putString(strRelease, ECHybridGsonUtilKt.toJSONString(new ItemAnimationController.ChannelSwiperStorageStruct(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(jCurrentTimeMillis)))));
    }

    public final void j2(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f = view;
    }

    public void h2(ChannelVO channelVO) {
        String componentId;
        this.c = channelVO;
        View view = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel-card-content-");
        ChannelVO channelVO2 = this.c;
        String componentId2 = null;
        if (channelVO2 != null) {
            componentId = channelVO2.getComponentId();
        } else {
            componentId = null;
        }
        sb.append(componentId);
        view.setTag(StringBuilderCache.release(sb));
        View view2 = this.f;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("channel-card-title-");
        ChannelVO channelVO3 = this.c;
        if (channelVO3 != null) {
            componentId2 = channelVO3.getComponentId();
        }
        sb2.append(componentId2);
        view2.setTag(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelBaseVH(View cardView, C590830Mze mallContext, C0N5N action) {
        super(cardView);
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = mallContext;
        this.b = action;
        this.d = mallContext.a;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.e = itemView;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        this.f = itemView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView, new ACListenerS40S0100000_2(this, 893));
    }

    public void i2(int i, long j, Map<String, ? extends Object> map) {
        BtmPositionResult btmPositionResult;
        String btm;
        int iIntValue;
        ChannelVO channelVO = this.c;
        if (channelVO == null) {
            return;
        }
        if (channelVO.getOriginChannelCardFIndex() != null && r0.intValue() - 1 >= 0) {
            BtmData btmData = this.a.j;
            String componentId = channelVO.getComponentId();
            if (componentId == null) {
                componentId = "0";
            }
            btmPositionResult = C0N42.LIZ(btmData, false, iIntValue, i, componentId, 1);
        } else {
            btmPositionResult = new BtmPositionResult(null, null, null);
        }
        Map<String, ? extends Object> globalProps = this.a.b.LIZIZ.getGlobalProps();
        C590830Mze c590830Mze = this.a;
        if (btmPositionResult != null) {
            btm = btmPositionResult.getBtm();
        } else {
            btm = null;
        }
        C0N5M.LIZ(i, j, c590830Mze, channelVO.getBcm(), channelVO, btm, globalProps);
        this.b.LIZIZ(channelVO, btmPositionResult, i, globalProps, map);
    }
}
