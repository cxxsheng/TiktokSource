package com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel;

import X.C0OEQ;
import X.C0OHG;
import X.C0OHI;
import X.C0OHN;
import X.C0OHP;
import X.C2330211G3c;
import X.C620830OGo;
import androidx.paging.PagedList;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public /* synthetic */ class ECScrollProductCardViewModel$progressListener$1 extends FunctionReferenceImpl implements Function2<Long, Boolean, Unit> {
    public ECScrollProductCardViewModel$progressListener$1(Object obj) {
        super(2, obj, ECScrollProductCardViewModel.class, "onProgressListener", "onProgressListener(JZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool) {
        invoke(l.longValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, boolean z) {
        int size;
        final int i;
        final ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
        List<Long> list = eCScrollProductCardViewModel.f6823t;
        if (list != null) {
            if (z) {
                eCScrollProductCardViewModel.q = true;
                return;
            }
            final long j2 = eCScrollProductCardViewModel.f6822m + (j / 1000);
            if (!eCScrollProductCardViewModel.q) {
                return;
            }
            if (j2 < ((Number) CollectionsKt___CollectionsKt.first((List) list)).longValue()) {
                eCScrollProductCardViewModel.withState(new ALambdaS898S0100000_14(eCScrollProductCardViewModel, 76));
                return;
            }
            List<Long> list2 = eCScrollProductCardViewModel.f6823t;
            final PagedList pagedListLJIJI = null;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageTimestamp");
                list2 = null;
            }
            if (j2 >= ((Number) CollectionsKt___CollectionsKt.last((List) list2)).longValue()) {
                List<Long> list3 = eCScrollProductCardViewModel.f6823t;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTimestamp");
                    list3 = null;
                }
                size = list3.size();
            } else {
                List<Long> list4 = eCScrollProductCardViewModel.f6823t;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTimestamp");
                    list4 = null;
                }
                Iterator<Long> it = list4.iterator();
                size = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().longValue() > j2) {
                            break;
                        } else {
                            size++;
                        }
                    } else {
                        size = -1;
                        break;
                    }
                }
            }
            if (size <= 0) {
                ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
                StringBuilder sb = new StringBuilder("[ECScrollProductCardViewModel onProgressListener]获取页码不正确 page: ");
                sb.append(size);
                sb.append(" progress: ");
                sb.append(j);
                sb.append(" replayStartTime: ");
                sb.append(eCScrollProductCardViewModel.f6822m);
                sb.append(" pageTimestamp: ");
                List<Long> list5 = eCScrollProductCardViewModel.f6823t;
                if (list5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTimestamp");
                    list5 = null;
                }
                sb.append(list5);
                ILogger.DefaultImpls.e$default(eCLoggerLIZJ, sb.toString(), null, 2, null);
                return;
            }
            int i2 = (size - 1) * eCScrollProductCardViewModel.h;
            PagedList<C620830OGo> value = eCScrollProductCardViewModel.bl1().getValue();
            if (value != null) {
                pagedListLJIJI = value.LJIJI();
            }
            if (i2 >= 0 && pagedListLJIJI != null && i2 < pagedListLJIJI.size()) {
                if (pagedListLJIJI != null && pagedListLJIJI.get(i2) != null) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(pagedListLJIJI.size(), eCScrollProductCardViewModel.h + i2);
                    Function2<List<? extends C620830OGo>, Integer, Integer> function2 = new Function2<List<? extends C620830OGo>, Integer, Integer>() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$onProgressListener$position$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Integer invoke(List<? extends C620830OGo> list6, Integer num) {
                            long j3;
                            long j4;
                            List<? extends C620830OGo> list7 = list6;
                            int iIntValue = num.intValue();
                            Intrinsics.checkNotNullParameter(list7, "list");
                            int i3 = iIntValue + 1;
                            C620830OGo c620830OGo = list7.get(iIntValue);
                            if (c620830OGo != null) {
                                j3 = c620830OGo.b;
                            } else {
                                j3 = -1;
                            }
                            C620830OGo c620830OGo2 = (C620830OGo) CollectionsKt___CollectionsKt.getOrNull(list7, i3);
                            if (c620830OGo2 != null) {
                                j4 = c620830OGo2.b;
                            } else {
                                j4 = Long.MAX_VALUE;
                            }
                            long j5 = j2;
                            if (j3 <= j5 && j5 < j4) {
                                return 0;
                            }
                            if (j5 < j3) {
                                return -1;
                            }
                            return 1;
                        }
                    };
                    int i3 = iCoerceAtMost - 1;
                    while (true) {
                        if (i2 <= i3) {
                            i = ((i3 - i2) / 2) + i2;
                            int iIntValue = ((Number) function2.invoke(pagedListLJIJI, Integer.valueOf(i))).intValue();
                            if (iIntValue == 0) {
                                break;
                            } else if (iIntValue > 0) {
                                i2 = i + 1;
                            } else {
                                i3 = i - 1;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    eCScrollProductCardViewModel.withState(new Function1<C0OHI, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$onProgressListener$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C0OHI c0ohi) {
                            C0OHI it2 = c0ohi;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            C620830OGo c620830OGo = (C620830OGo) CollectionsKt___CollectionsKt.getOrNull(pagedListLJIJI, i);
                            final boolean z2 = false;
                            if (c620830OGo != null) {
                                long j3 = j2;
                                long j4 = c620830OGo.b;
                                if (j3 < c620830OGo.c && j4 <= j3) {
                                    z2 = true;
                                }
                            }
                            C0OHG c0ohg = it2.LIZIZ;
                            int i4 = c0ohg.LIZ;
                            final int i5 = i;
                            if (i4 != i5 || c0ohg.LIZJ != z2) {
                                eCScrollProductCardViewModel.setState(new Function1<C0OHI, C0OHI>() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$onProgressListener$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ C0OHI invoke(C0OHI c0ohi2) {
                                        C0OHI setState = c0ohi2;
                                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                                        return C0OHI.LIZ(setState, false, C0OHG.LIZ(setState.LIZIZ, i5, false, z2, 114), 1);
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                C2330211G3c.LIZLLL(eCScrollProductCardViewModel, new C0OHP(i2));
                return;
            }
            C2330211G3c.LIZLLL(eCScrollProductCardViewModel, new C0OHN(i2, false));
        }
    }
}
