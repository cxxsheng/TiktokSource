package com.bytedance.android.shopping.mall.homepage.card.headercard.channel;

import X.C04F0;
import X.C04F2;
import X.C04F3;
import X.C0DYI;
import X.C0N53;
import X.C0N56;
import X.C0N57;
import X.C0N58;
import X.C0N5A;
import X.C0N5E;
import X.C0N5H;
import X.C0N5N;
import X.C1108204Ez;
import X.C1461605h5;
import X.C346650Dbg;
import X.C590830Mze;
import X.InterfaceC590870Mzi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.Channel21VH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou.Channel31VH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou.ChannelNew41VH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCID;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCardLayoutType;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ChannelAdapter extends ListAdapter<ChannelVO, ChannelBaseVH> implements InterfaceC590870Mzi {
    public final C590830Mze b;
    public List<ChannelVO> c;
    public RecyclerView d;
    public final C0N5N e;
    public final Function0<Boolean> f;
    public final ChannelAdapter$clickHighlightSub$1 g;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
        ECEventCenter.unregisterJsEventSubscriber("click_bubble_highlight_event", this.g);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ChannelVO> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber, com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelAdapter$clickHighlightSub$1] */
    public ChannelAdapter(C590830Mze mallContext) {
        super(new DiffUtil.ItemCallback<ChannelVO>() { // from class: X.0N5C
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(ChannelVO oldItem, ChannelVO newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(ChannelVO channelVO, ChannelVO channelVO2) {
                ChannelVO oldItem = channelVO;
                ChannelVO newItem = channelVO2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getComponentId(), newItem.getComponentId());
            }
        });
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.b = mallContext;
        this.e = new C0N5N(mallContext);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        this.f = (Function0) callScope.getCallResult().value;
        ?? r1 = new ECJsEventSubscriber() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelAdapter$clickHighlightSub$1
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(jsEvent, this.LIZ, 70));
            }
        };
        this.g = r1;
        mallContext.LIZ(this);
        ECEventCenter.registerJsEventSubscriber$default("click_bubble_highlight_event", r1, mallContext.c, 0L, null, 24, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer numValueOf;
        ChannelVO channelVO;
        Integer hSpan;
        JSONObject jSONObjectOrNull;
        List<ChannelVO> list = this.c;
        if (list != null && (numValueOf = Integer.valueOf(list.size())) != null && numValueOf.intValue() > i) {
            List<ChannelVO> list2 = this.c;
            if (list2 != null && (channelVO = list2.get(i)) != null) {
                ChannelVO.Layout layout = channelVO.getLayout();
                if (layout != null && (hSpan = layout.getHSpan()) != null) {
                    if (hSpan.intValue() == 4) {
                        Object extra = channelVO.getExtra();
                        if (extra != null) {
                            if (extra instanceof String) {
                                jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull((String) extra);
                            } else if (extra instanceof JSONObject) {
                                jSONObjectOrNull = (JSONObject) extra;
                            }
                            if (jSONObjectOrNull != null && jSONObjectOrNull.optBoolean("new_style", false)) {
                                HybridAppInfoService.INSTANCE.getClass();
                                if (HybridAppInfoService.LJIIJJI()) {
                                    return ChannelCardLayoutType.BIG_CARD_NEW_41.getValue();
                                }
                            }
                        }
                        return ChannelCardLayoutType.BIG_CARD.getValue();
                    }
                    if (hSpan.intValue() == 2) {
                        if (Intrinsics.areEqual(channelVO.getComponentId(), ChannelCID.LIVE_SQUARE.getValue())) {
                            return ChannelCardLayoutType.DOUBLE_PITS_LIVE_CARD.getValue();
                        }
                        return ChannelCardLayoutType.DOUBLE_PITS_CARD.getValue();
                    }
                    if (hSpan.intValue() == 3) {
                        if (Intrinsics.areEqual(channelVO.getComponentId(), ChannelCID.LIVE_SQUARE.getValue())) {
                            return ChannelCardLayoutType.THREE_PITS_CARD_LIVE.getValue();
                        }
                        return ChannelCardLayoutType.THREE_PITS_CARD.getValue();
                    }
                    if (hSpan.intValue() == 1) {
                        if (Intrinsics.areEqual(channelVO.getComponentId(), ChannelCID.LIVE_SQUARE.getValue())) {
                            return ChannelCardLayoutType.SINGLE_PIT_LIVE_CARD.getValue();
                        }
                        return ChannelCardLayoutType.SINGLE_PIT_CARD.getValue();
                    }
                }
            } else {
                return ChannelCardLayoutType.NONE.getValue();
            }
        }
        return ChannelCardLayoutType.NONE.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ChannelBaseVH holder = (ChannelBaseVH) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<ChannelVO> list = this.c;
        if (list != null && i < list.size()) {
            holder.h2(list.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ChannelCardLayoutType.SINGLE_PIT_CARD.getValue()) {
            int i2 = C0N53.j;
            C590830Mze mallContext = this.b;
            C0N5N action = this.e;
            Intrinsics.checkNotNullParameter(mallContext, "mallContext");
            Intrinsics.checkNotNullParameter(action, "action");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new C0N53(new C04F3(context), mallContext, action);
        }
        if (i == ChannelCardLayoutType.SINGLE_PIT_LIVE_CARD.getValue()) {
            int i3 = C0N58.j;
            C590830Mze mallContext2 = this.b;
            C0N5N action2 = this.e;
            Intrinsics.checkNotNullParameter(mallContext2, "mallContext");
            Intrinsics.checkNotNullParameter(action2, "action");
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new C0N58(new C04F0(context2), mallContext2, action2);
        }
        if (i == ChannelCardLayoutType.DOUBLE_PITS_CARD.getValue()) {
            int i4 = Channel21VH.f7173m;
            C590830Mze mallContext3 = this.b;
            C0N5N action3 = this.e;
            Intrinsics.checkNotNullParameter(mallContext3, "mallContext");
            Intrinsics.checkNotNullParameter(action3, "action");
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            return new Channel21VH(new C04F2(context3), mallContext3, action3);
        }
        if (i == ChannelCardLayoutType.DOUBLE_PITS_LIVE_CARD.getValue()) {
            int i5 = C0N5A.k;
            C590830Mze mallContext4 = this.b;
            C0N5N action4 = this.e;
            Intrinsics.checkNotNullParameter(mallContext4, "mallContext");
            Intrinsics.checkNotNullParameter(action4, "action");
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            return new C0N5A(new C1108204Ez(context4), mallContext4, action4);
        }
        int i6 = 0;
        if (i == ChannelCardLayoutType.THREE_PITS_CARD.getValue()) {
            int i7 = Channel31VH.f7174m;
            C590830Mze mallContext5 = this.b;
            C0N5N action5 = this.e;
            Function0<Boolean> function0 = this.f;
            Intrinsics.checkNotNullParameter(mallContext5, "mallContext");
            Intrinsics.checkNotNullParameter(action5, "action");
            C346650Dbg[] c346650DbgArr = new C346650Dbg[3];
            do {
                Context context5 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                c346650DbgArr[i6] = new C346650Dbg(context5);
                i6++;
            } while (i6 < 3);
            List list = ArraysKt___ArraysKt.toList(c346650DbgArr);
            Context context6 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            C1461605h5 c1461605h5 = new C1461605h5(context6);
            c1461605h5.LIZ(list);
            return new Channel31VH(c1461605h5, mallContext5, action5, function0);
        }
        if (i == ChannelCardLayoutType.THREE_PITS_CARD_LIVE.getValue()) {
            int i8 = C0N56.k;
            C590830Mze mallContext6 = this.b;
            C0N5N action6 = this.e;
            Function0<Boolean> function02 = this.f;
            Intrinsics.checkNotNullParameter(mallContext6, "mallContext");
            Intrinsics.checkNotNullParameter(action6, "action");
            C0N57[] c0n57Arr = new C0N57[3];
            do {
                Context context7 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                c0n57Arr[i6] = new C0N57(context7);
                i6++;
            } while (i6 < 3);
            List list2 = ArraysKt___ArraysKt.toList(c0n57Arr);
            Context context8 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            C1461605h5 c1461605h52 = new C1461605h5(context8);
            c1461605h52.LIZ(list2);
            return new C0N56(c1461605h52, mallContext6, action6, function02);
        }
        if (i == ChannelCardLayoutType.BIG_CARD.getValue()) {
            int i9 = C0N5E.f1820m;
            C590830Mze mallContext7 = this.b;
            C0N5N action7 = this.e;
            Intrinsics.checkNotNullParameter(mallContext7, "mallContext");
            Intrinsics.checkNotNullParameter(action7, "action");
            Context context9 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            return new C0N5E(new C0DYI(context9), mallContext7, action7);
        }
        if (i == ChannelCardLayoutType.BIG_CARD_NEW_41.getValue()) {
            int i10 = ChannelNew41VH.l;
            C590830Mze mallContext8 = this.b;
            C0N5N action8 = this.e;
            Function0<Boolean> function03 = this.f;
            Intrinsics.checkNotNullParameter(mallContext8, "mallContext");
            Intrinsics.checkNotNullParameter(action8, "action");
            Context context10 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            return new ChannelNew41VH(new C0N5H(context10), mallContext8, action8, function03);
        }
        final View view = new View(parent.getContext());
        final C590830Mze c590830Mze = this.b;
        final C0N5N c0n5n = this.e;
        return new ChannelBaseVH(view, c590830Mze, c0n5n) { // from class: X.0N52
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, c590830Mze, c0n5n);
                Intrinsics.checkNotNullParameter(view, "itemView");
                Intrinsics.checkNotNullParameter(c590830Mze, "mallContext");
                Intrinsics.checkNotNullParameter(c0n5n, "impressAction");
            }
        };
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && z2) {
            final Map<String, Object> globalProps = this.b.b.LIZIZ.getGlobalProps();
            final BtmData btmData = this.b.j;
            final C0N5N c0n5n = this.e;
            final List<ChannelVO> list = this.c;
            c0n5n.getClass();
            Intrinsics.checkNotNullParameter(globalProps, "globalProps");
            Single.fromCallable(new Callable() { // from class: X.0N5B
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5643021u.LIZIZ(new ALambdaS133S0400000_14(c0n5n, (C0N5N) list, (List<ChannelVO>) btmData, (BtmData) globalProps, (Map<String, ? extends Object>) 4));
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.single()).subscribe();
        }
    }
}
