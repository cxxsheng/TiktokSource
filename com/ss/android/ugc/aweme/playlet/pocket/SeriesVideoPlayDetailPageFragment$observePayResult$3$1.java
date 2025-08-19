package com.ss.android.ugc.aweme.playlet.pocket;

import X.C1693640u47;
import X.C1693810u4O;
import X.C1693940u4b;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseRefreshSetting;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.LinkedHashSet;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment$observePayResult$3$1", f = "SeriesVideoPlayDetailPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class SeriesVideoPlayDetailPageFragment$observePayResult$3$1 extends SuspendLambda implements Function2<C1693640u47, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SeriesVideoPlayDetailPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesVideoPlayDetailPageFragment$observePayResult$3$1(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, Continuation<? super SeriesVideoPlayDetailPageFragment$observePayResult$3$1> continuation) {
        super(2, continuation);
        this.this$0 = seriesVideoPlayDetailPageFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesVideoPlayDetailPageFragment$observePayResult$3$1 seriesVideoPlayDetailPageFragment$observePayResult$3$1 = new SeriesVideoPlayDetailPageFragment$observePayResult$3$1(this.this$0, continuation);
        seriesVideoPlayDetailPageFragment$observePayResult$3$1.L$0 = obj;
        return seriesVideoPlayDetailPageFragment$observePayResult$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1693640u47 c1693640u47, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1693640u47, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1693940u4b c1693940u4b;
        int iHashCode;
        boolean z;
        Set<Integer> linkedHashSet;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1693640u47 c1693640u47 = (C1693640u47) this.L$0;
            String str = null;
            if ((c1693640u47 instanceof C1693940u4b) && (c1693940u4b = (C1693940u4b) c1693640u47) != null) {
                SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.this$0;
                if (c1693640u47 != null && Intrinsics.areEqual(c1693640u47.LJI, Boxing.boxBoolean(true))) {
                    String str2 = c1693940u4b.LJ;
                    FragmentActivity activity = seriesVideoPlayDetailPageFragment.getActivity();
                    if (activity != null) {
                        iHashCode = activity.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (Intrinsics.areEqual(str2, String.valueOf(iHashCode))) {
                        String str3 = c1693940u4b.LJIIZILJ;
                        SeriesStructV2 value = seriesVideoPlayDetailPageFragment.jW().H0.getValue();
                        if (value != null) {
                            str = value.seriesId;
                        }
                        if (Intrinsics.areEqual(str3, str)) {
                            if (c1693640u47.LIZLLL == OrderType.PLAY_AHEAD.getType()) {
                                String str4 = c1693640u47.LIZIZ;
                                if (str4 != null) {
                                    seriesVideoPlayDetailPageFragment.CW(str4);
                                }
                                if (!Intrinsics.areEqual(c1693940u4b.LIZIZ, seriesVideoPlayDetailPageFragment.getCurrentAweme().getAid())) {
                                    return Unit.INSTANCE;
                                }
                            }
                            if (PaymentRePurchaseExperiment.LIZ() && ((Boolean) PaymentRePurchaseRefreshSetting.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(c1693640u47.LJI, Boxing.boxBoolean(false)) && !Intrinsics.areEqual(c1693640u47.LJIIIZ, Boxing.boxBoolean(true))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str5 = "";
                            if (C1693810u4O.LIZ(c1693640u47.LIZLLL) || z) {
                                String str6 = c1693940u4b.LIZIZ;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                SeriesVideoPlayDetailPageFragment.GW(seriesVideoPlayDetailPageFragment, str6, true, true, null, 8);
                            }
                            HashMap<String, Set<Integer>> value2 = seriesVideoPlayDetailPageFragment.jW().C1.getValue();
                            if (value2 != null && value2.containsKey(c1693940u4b.LJIIZILJ)) {
                                HashMap<String, Set<Integer>> value3 = seriesVideoPlayDetailPageFragment.jW().C1.getValue();
                                if (value3 != null && (linkedHashSet = value3.get(c1693940u4b.LJIIZILJ)) != null) {
                                    linkedHashSet.addAll(c1693940u4b.LJFF);
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                HashMap<String, Set<Integer>> value4 = seriesVideoPlayDetailPageFragment.jW().C1.getValue();
                                if (value4 != null) {
                                    String str7 = c1693940u4b.LJIIZILJ;
                                    if (str7 != null) {
                                        str5 = str7;
                                    }
                                    value4.put(str5, linkedHashSet);
                                }
                                seriesVideoPlayDetailPageFragment.jW().C1.setValue(seriesVideoPlayDetailPageFragment.jW().C1.getValue());
                            } else {
                                MutableLiveData<HashMap<String, Set<Integer>>> mutableLiveData = seriesVideoPlayDetailPageFragment.jW().C1;
                                HashMap<String, Set<Integer>> map = new HashMap<>();
                                String str8 = c1693940u4b.LJIIZILJ;
                                if (str8 != null) {
                                    str5 = str8;
                                }
                                map.put(str5, CollectionsKt___CollectionsKt.toMutableSet(c1693940u4b.LJFF));
                                mutableLiveData.setValue(map);
                            }
                            seriesVideoPlayDetailPageFragment.jW().bm1();
                        }
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
