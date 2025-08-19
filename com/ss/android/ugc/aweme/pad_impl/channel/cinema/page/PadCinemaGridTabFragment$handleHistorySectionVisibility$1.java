package com.ss.android.ugc.aweme.pad_impl.channel.cinema.page;

import X.C10BH;
import X.C10BJ;
import X.C10CE;
import X.C19244710Ao;
import X.C19244810Ap;
import X.C19244910Aq;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadCinemaGridTabFragment$handleHistorySectionVisibility$1", f = "PadCinemaGridTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class PadCinemaGridTabFragment$handleHistorySectionVisibility$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<C19244810Ap> $cardList;
    public final /* synthetic */ boolean $visible;
    public int label;
    public final /* synthetic */ PadCinemaGridTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCinemaGridTabFragment$handleHistorySectionVisibility$1(PadCinemaGridTabFragment padCinemaGridTabFragment, boolean z, ArrayList<C19244810Ap> arrayList, Continuation<? super PadCinemaGridTabFragment$handleHistorySectionVisibility$1> continuation) {
        super(2, continuation);
        this.this$0 = padCinemaGridTabFragment;
        this.$visible = z;
        this.$cardList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadCinemaGridTabFragment$handleHistorySectionVisibility$1(this.this$0, this.$visible, this.$cardList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C10BJ c10bj;
        ChannelPageResponse channelPageResponseLIZ;
        ArrayList<C19244910Aq> sectionList;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        BasePadChannelSection basePadChannelSection;
        C19244710Ao orDefault;
        ViewGroup viewGroup;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C10BH value = this.this$0.FV().e.getValue();
            if (value != null && (c10bj = value.LIZ) != null && (channelPageResponseLIZ = c10bj.LIZ()) != null && (sectionList = channelPageResponseLIZ.getSectionList()) != null) {
                PadCinemaGridTabFragment padCinemaGridTabFragment = this.this$0;
                boolean z = this.$visible;
                ArrayList<C19244810Ap> arrayList = this.$cardList;
                Iterator<C19244910Aq> it = sectionList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C19244910Aq next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C19244910Aq c19244910Aq = next;
                    Set<String> set = BasePadChannelSection.A;
                    if (CollectionsKt___CollectionsKt.contains(BasePadChannelSection.A, c19244910Aq.LJIIIZ())) {
                        RecyclerView recyclerView = padCinemaGridTabFragment.w;
                        if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null) {
                            view = viewHolderFindViewHolderForAdapterPosition.itemView;
                        } else {
                            view = null;
                        }
                        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BasePadChannelSection) && (basePadChannelSection = (BasePadChannelSection) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                            if (z) {
                                C10CE.LIZ.getClass();
                                C10CE.LJ = true;
                                if (arrayList != null) {
                                    Iterator<C19244810Ap> it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        C19244810Ap next2 = it2.next();
                                        next2.LJIILIIL(Boxing.boxInt(c19244910Aq.LJFF()));
                                        HashMap<String, C19244710Ao> mapLIZIZ = c19244910Aq.LIZIZ();
                                        if (mapLIZIZ != null && (orDefault = mapLIZIZ.getOrDefault(String.valueOf(next2.LJFF()), null)) != null) {
                                            next2.LJIIJ(orDefault.LIZIZ());
                                            next2.LJIIL(orDefault.LIZ());
                                        }
                                    }
                                }
                                basePadChannelSection.LJFF(arrayList, PadChannelSectionType.HISTORY);
                            } else {
                                C10CE.LIZ.getClass();
                                C10CE.LJ = false;
                                basePadChannelSection.setVisibility(8);
                                View containerView = basePadChannelSection.getContainerView();
                                if (containerView != null) {
                                    containerView.setVisibility(8);
                                }
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
