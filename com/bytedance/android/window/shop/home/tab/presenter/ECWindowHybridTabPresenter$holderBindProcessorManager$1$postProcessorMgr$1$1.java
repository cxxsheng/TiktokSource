package com.bytedance.android.window.shop.home.tab.presenter;

import X.AbstractC597700NPp;
import X.AbstractC597750NPu;
import X.C0NQ2;
import X.C597690NPo;
import X.C597710NPq;
import X.C597760NPv;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1 extends FunctionReferenceImpl implements Function2<C597690NPo, String, Unit> {
    public static final ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1 INSTANCE = new ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1();

    public ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1() {
        super(2, C597690NPo.class, "onRenderEnd", "onRenderEnd(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C597690NPo c597690NPo, String str) {
        invoke2(c597690NPo, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C597690NPo p0, final String str) {
        JSONObject jSONObject;
        Object objPrevious;
        C597710NPq c597710NPq;
        C597760NPv c597760NPv;
        List<AbstractC597700NPp> listSubList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (str == null) {
            p0.getClass();
            return;
        }
        ArrayList arrayList = (ArrayList) p0.LIZIZ;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            jSONObject = null;
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (objPrevious instanceof C597710NPq) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        if (!(objPrevious instanceof C597710NPq) || (c597710NPq = (C597710NPq) objPrevious) == null || !Intrinsics.areEqual(c597710NPq.LIZJ, str)) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) p0.LIZIZ;
        ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                return;
            }
            AbstractC597700NPp abstractC597700NPp = (AbstractC597700NPp) listIterator2.previous();
            if ((abstractC597700NPp instanceof C597760NPv) && ((C597760NPv) abstractC597700NPp).LIZLLL == c597710NPq.LJ) {
                int iNextIndex = listIterator2.nextIndex();
                if (iNextIndex < 0) {
                    return;
                }
                Object obj = ((ArrayList) p0.LIZIZ).get(iNextIndex);
                if (!(obj instanceof C597760NPv) || (c597760NPv = (C597760NPv) obj) == null) {
                    return;
                }
                if (c597760NPv.LIZJ == 0) {
                    List<AbstractC597700NPp> list = p0.LIZIZ;
                    for (int i = 0; i < iNextIndex; i++) {
                        if (((ArrayList) list).get(i) instanceof C0NQ2) {
                            Integer numValueOf = Integer.valueOf(i);
                            if (numValueOf == null) {
                                return;
                            } else {
                                iNextIndex = numValueOf.intValue();
                            }
                        }
                    }
                    return;
                }
                if (iNextIndex == 0) {
                    listSubList = p0.LIZIZ;
                } else {
                    ArrayList arrayList3 = (ArrayList) p0.LIZIZ;
                    listSubList = arrayList3.subList(iNextIndex, arrayList3.size());
                }
                AbstractC597750NPu abstractC597750NPu = new AbstractC597750NPu(str) { // from class: X.0NPt
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("t_render_loadmore_end", str);
                        Intrinsics.checkNotNullParameter(str, "uniqueId");
                    }
                };
                listSubList.add(abstractC597750NPu);
                if (c597760NPv.LIZJ == 0) {
                    ((ArrayList) p0.LIZLLL).clear();
                    ((ArrayList) p0.LIZLLL).addAll(listSubList);
                } else {
                    p0.LIZJ(Long.valueOf(abstractC597750NPu.LIZIZ), listSubList);
                    Map mapLIZIZ = p0.LIZIZ(c597710NPq.LJFF, listSubList);
                    Map mapLIZ = C597690NPo.LIZ(listSubList);
                    ECMonitorService.Companion companion = ECMonitorService.Companion;
                    JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(mapLIZ);
                    JSONObject jSONObject3 = ECHybridGsonUtilKt.toJSONObject(mapLIZIZ);
                    Map<String, ? extends Object> map = p0.LIZJ;
                    if (map != null) {
                        jSONObject = ECHybridGsonUtilKt.toJSONObject(map);
                    }
                    companion.monitorEvent("ec_perf_loadmore_window", jSONObject2, jSONObject3, jSONObject);
                }
                ((ArrayList) p0.LIZIZ).clear();
                return;
            }
        }
    }
}
