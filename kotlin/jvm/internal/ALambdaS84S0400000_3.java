package kotlin.jvm.internal;

import X.AbstractViewOnClickListenerC1825706yi;
import X.C07C4;
import X.C07D8;
import X.C1806206vZ;
import X.InterfaceC1679906bC;
import X.InterfaceC1825806yj;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.button.utils.MorePanelButtonAnimUtils;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait6thDelegate;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS84S0400000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS84S0400000_3 aLambdaS84S0400000_3, Object obj) {
        Portrait6thDelegate.LJIILIIL((DataCenter) aLambdaS84S0400000_3.l1, (RoomContext) aLambdaS84S0400000_3.l2, (Portrait6thDelegate) aLambdaS84S0400000_3.l3, ((Boolean) obj).booleanValue(), (ViewGroup) aLambdaS84S0400000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S0400000_3 aLambdaS84S0400000_3, Object obj) {
        ((View) aLambdaS84S0400000_3.l2).setBackgroundDrawable(new BitmapDrawable(((Context) aLambdaS84S0400000_3.l1).getResources(), (Bitmap) obj));
        AbstractViewOnClickListenerC1825706yi abstractViewOnClickListenerC1825706yi = (AbstractViewOnClickListenerC1825706yi) aLambdaS84S0400000_3.l3;
        View view = (View) aLambdaS84S0400000_3.l2;
        InterfaceC1825806yj interfaceC1825806yj = (InterfaceC1825806yj) aLambdaS84S0400000_3.l0;
        abstractViewOnClickListenerC1825706yi.getClass();
        AbstractViewOnClickListenerC1825706yi.LIZ(view, interfaceC1825806yj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S0400000_3 aLambdaS84S0400000_3, Object obj) {
        Object second;
        C07C4 it = (C07C4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1806206vZ c1806206vZ = (C1806206vZ) aLambdaS84S0400000_3.l0;
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("ButtonViewBinder");
        simpleAlogArgsBuilder.LIZJ("动效展示了");
        Pair pair = TuplesKt.to("button", c1806206vZ.g);
        if (pair != null && (second = pair.getSecond()) != null) {
            simpleAlogArgsBuilder.LIZ(second, (String) pair.getFirst());
        }
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        ((C07C4) aLambdaS84S0400000_3.l3).rI((C1806206vZ) aLambdaS84S0400000_3.l0);
        ((InterfaceC1825806yj) aLambdaS84S0400000_3.l1).LIZJ();
        ((InterfaceC1825806yj) aLambdaS84S0400000_3.l1).LJFF();
        C07D8 c07d8LIZIZ = ((InterfaceC1825806yj) aLambdaS84S0400000_3.l1).LIZIZ();
        if (c07d8LIZIZ != null) {
            ((C07C4) aLambdaS84S0400000_3.l3).jh1(c07d8LIZIZ);
        }
        MorePanelButtonAnimUtils.LIZ((View) aLambdaS84S0400000_3.l2, 1.0f, 1.083f, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S0400000_3 aLambdaS84S0400000_3, Object obj) {
        Object objValueOf;
        int iIntValue;
        int iIntValue2;
        TicketData ticketData;
        List episodeGroup = (List) obj;
        Intrinsics.checkNotNullParameter(episodeGroup, "episodeGroup");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodeGroup, 10));
        Iterator it = episodeGroup.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        Long l = (Long) aLambdaS84S0400000_3.l2;
        Iterator it2 = listFlatten.iterator();
        while (true) {
            objValueOf = null;
            iIntValue = 0;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            FlexModelBase flexModelBase = (FlexModelBase) next;
            if (((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).isPaidReplay()) {
                ReplayPaidInfo replayPaidInfo = ((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).getReplayPaidInfo();
                if (replayPaidInfo != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                    objValueOf = Long.valueOf(ticketData.ticketId);
                }
                if (Intrinsics.areEqual(objValueOf, l)) {
                    objValueOf = next;
                    break;
                }
            }
        }
        Episode episode = (Episode) objValueOf;
        if (episode != null) {
            ReplayPaidInfo replayPaidInfo2 = ((IMainEpisode) episode.castTo(IMainEpisode.class)).getReplayPaidInfo();
            if (replayPaidInfo2 != null) {
                Integer num = (Integer) aLambdaS84S0400000_3.l3;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                replayPaidInfo2.setViewRight(iIntValue2);
            }
            ReplayPaidInfo replayPaidInfo3 = ((IMainEpisode) episode.castTo(IMainEpisode.class)).getReplayPaidInfo();
            if (replayPaidInfo3 != null) {
                Integer num2 = (Integer) aLambdaS84S0400000_3.l0;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                replayPaidInfo3.setDelivery(iIntValue);
            }
            ((InterfaceC1679906bC) aLambdaS84S0400000_3.l1).refreshItem(episode);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0400000_3(View view, Context context, AbstractViewOnClickListenerC1825706yi abstractViewOnClickListenerC1825706yi, InterfaceC1825806yj interfaceC1825806yj, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l1 = context;
        this.l3 = abstractViewOnClickListenerC1825706yi;
        this.l0 = interfaceC1825806yj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0400000_3(ViewGroup viewGroup, DataCenter dataCenter, RoomContext roomContext, Portrait6thDelegate portrait6thDelegate, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = dataCenter;
        this.l2 = roomContext;
        this.l3 = portrait6thDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0400000_3(Integer num, Integer num2, InterfaceC1679906bC interfaceC1679906bC, Long l, int i) {
        super(1);
        this.$t = i;
        this.l3 = num;
        this.l0 = num2;
        this.l1 = interfaceC1679906bC;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0400000_3(C07C4 c07c4, C1806206vZ c1806206vZ, InterfaceC1825806yj interfaceC1825806yj, View view, int i) {
        super(1);
        this.$t = i;
        this.l3 = c07c4;
        this.l0 = c1806206vZ;
        this.l1 = interfaceC1825806yj;
        this.l2 = view;
    }
}
