package com.ss.android.ugc.aweme.tools.external.profile.model;

import X.AbstractC1023460cdB;
import X.C0RK7;
import X.C1008460cEz;
import X.C423130Gbk;
import X.C423220Gbt;
import X.C423230Gbu;
import Y.ACallableS0S0001100_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.NewMvItemService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.DataConvertKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.ErrorType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.EventType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.MvDataChangeEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateCollectModel extends AbstractC1023460cdB<NewMvItem, C423130Gbk> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 303));

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return super.isDataEmpty();
    }

    public final C423230Gbu LJIIJJI() {
        return (C423230Gbu) this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((C423130Gbk) t2).LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<NewMvItem> getItems() {
        ArrayList<C423220Gbt> arrayListLJI;
        C423130Gbk c423130Gbk = (C423130Gbk) this.mData;
        if (c423130Gbk != null) {
            arrayListLJI = c423130Gbk.LJI();
        } else {
            arrayListLJI = null;
        }
        return LJIIZILJ(arrayListLJI);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 1;
        LJIILL(0, 0L);
    }

    @Override // X.C0G80
    public final void handleException(Throwable th) {
        String message;
        super.handleException(th);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        LJIILIIL(message, -1, "", false);
        LJIIJJI().LIZIZ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        C423130Gbk c423130Gbk;
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 4;
        C423130Gbk c423130Gbk2 = (C423130Gbk) this.mData;
        if (c423130Gbk2 != null && Integer.valueOf(c423130Gbk2.LIZ()) != null && (c423130Gbk = (C423130Gbk) this.mData) != null && Long.valueOf(c423130Gbk.LIZLLL()) != null) {
            LJIILL(((C423130Gbk) this.mData).LIZ(), ((C423130Gbk) this.mData).LIZLLL());
        }
    }

    public static List LJIIZILJ(List list) {
        List<String> listLJ;
        NewMvItemService newMvItemService;
        NewMvItem newMvItem;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C423220Gbt c423220Gbt = (C423220Gbt) it.next();
                if (c423220Gbt.LIZLLL() == 0) {
                    MvEffect mvEffectLIZIZ = c423220Gbt.LIZIZ();
                    if (mvEffectLIZIZ != null && (listLJ = c423220Gbt.LJ()) != null && !listLJ.isEmpty() && (newMvItemService = (NewMvItemService) ServiceManagerExt.getOrNull(NewMvItemService.class)) != null && (newMvItem = newMvItemService.toNewMvItem(mvEffectLIZIZ, listLJ)) != null) {
                        arrayList.add(newMvItem);
                    }
                } else {
                    TemplateResponseItem templateResponseItemLIZ = c423220Gbt.LIZ();
                    if (templateResponseItemLIZ != null) {
                        arrayList.add(DataConvertKt.toNewMvItem(templateResponseItemLIZ, c423220Gbt.LIZLLL(), ""));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, X.0Gbk] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        Integer numValueOf;
        String strLJFF;
        boolean z2;
        boolean z3;
        int iLIZIZ;
        long jLIZLLL;
        int iLIZ;
        boolean z4;
        ArrayList<C423220Gbt> arrayListLJI;
        ?? r13 = (C423130Gbk) obj;
        LJIIJJI().LIZIZ = false;
        boolean z5 = true;
        if (r13 != 0 && r13.LJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        String imprId = null;
        if (r13 != 0) {
            numValueOf = Integer.valueOf(r13.LJ());
            strLJFF = r13.LJFF();
            LogPb logPbLIZJ = r13.LIZJ();
            if (logPbLIZJ != null) {
                imprId = logPbLIZJ.getImprId();
            }
        } else {
            numValueOf = null;
            strLJFF = null;
        }
        LJIILIIL(strLJFF, numValueOf, imprId, z);
        if (this.mData == 0 || this.mListQueryType == 1) {
            this.mData = r13;
        }
        if (r13 != 0 && (arrayListLJI = r13.LJI()) != null && !arrayListLJI.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.mIsNewDataEmpty = z2;
        if (!z2 && r13 != 0 && this.mListQueryType == 4) {
            Iterable<C423220Gbt> iterableLJI = r13.LJI();
            if (iterableLJI == null) {
                iterableLJI = CollectionsKt__CollectionsKt.emptyList();
            }
            Collection collectionLJI = ((C423130Gbk) this.mData).LJI();
            if (collectionLJI == null) {
                collectionLJI = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (C423220Gbt c423220Gbt : iterableLJI) {
                if (!(collectionLJI instanceof Collection) || !collectionLJI.isEmpty()) {
                    Iterator it = collectionLJI.iterator();
                    while (it.hasNext()) {
                        if (((C423220Gbt) it.next()).LIZJ() == c423220Gbt.LIZJ()) {
                            break;
                        }
                    }
                }
                arrayList.add(c423220Gbt);
            }
            C423230Gbu c423230GbuLJIIJJI = LJIIJJI();
            List listLJIIZILJ = LJIIZILJ(arrayList);
            if (r13.LIZIZ() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            c423230GbuLJIIJJI.getClass();
            c423230GbuLJIIJJI.LIZIZ(new MvDataChangeEvent(EventType.LOAD_MORE, listLJIIZILJ, z4, true, ErrorType.NONE));
            ArrayList<C423220Gbt> arrayListLJI2 = ((C423130Gbk) this.mData).LJI();
            if (arrayListLJI2 != null) {
                arrayListLJI2.addAll(arrayList);
            }
        }
        C423130Gbk c423130Gbk = (C423130Gbk) this.mData;
        if (c423130Gbk != null) {
            if (r13 != 0) {
                iLIZ = r13.LIZ();
            } else {
                iLIZ = 0;
            }
            c423130Gbk.LJII(iLIZ);
        }
        C423130Gbk c423130Gbk2 = (C423130Gbk) this.mData;
        if (c423130Gbk2 != null) {
            if (r13 != 0) {
                jLIZLLL = r13.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            c423130Gbk2.LJIIIZ(jLIZLLL);
        }
        C423130Gbk c423130Gbk3 = (C423130Gbk) this.mData;
        if (c423130Gbk3 != null) {
            if (r13 != 0) {
                iLIZIZ = r13.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            c423130Gbk3.LJIIIIZZ(iLIZIZ);
        }
        LJIIJJI().LIZJ = isHasMore();
        if (this.mListQueryType == 1 && ((ArrayList) getItems()).size() < 10) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!this.mIsNewDataEmpty || !isHasMore()) {
            z5 = false;
        }
        if (z3 || z5) {
            C0RK7 c0rk7 = C0RK7.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryAutoLoadMore, refreshOption = ");
            sb.append(z3);
            sb.append(", loadMoreOption = ");
            sb.append(z5);
            ToolsLogUtil.i(c0rk7, "TemplateCollectModel", StringBuilderCache.release(sb));
            loadMoreList(new Object[0]);
        }
    }

    public final void LJIILL(int i, long j) {
        if (LJIIJJI().LIZIZ && !isHasMore()) {
            return;
        }
        LJIIJJI().LIZIZ = true;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S0001100_9(i, j, 5), 0);
    }

    public final void LJIILIIL(String str, Integer num, String str2, boolean z) {
        String str3;
        String str4;
        if (this.mListQueryType == 1) {
            str3 = "pull";
        } else {
            str3 = "load_more";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str4);
        eventMapBuilderNewBuilder.appendParam("refresh_way", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_mv");
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
        }
        ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateCollectModel", "monitorFetchCollectTemplateList, " + eventMapBuilderNewBuilder.builder());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mv_template_collect_list_error_state", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.profile.model.TemplateCollectModel", "com.ss.android.ugc.aweme.tools.external.profile.model.TemplateCollectModel", "monitorFetchCollectTemplateList", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
