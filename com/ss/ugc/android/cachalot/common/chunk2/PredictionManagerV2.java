package com.ss.ugc.android.cachalot.common.chunk2;

import X.C0Z73;
import X.C2295601EmZ;
import X.C896500YzV;
import X.InterfaceC889970Yoy;
import X.InterfaceC898860Z7x;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.patch.PatchElement;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.ugc.android.cachalot.api.IContainerGetter;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2PatchPreBindExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2RefreshWhenPatchExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2RemoveNotifyWhenDeleteExperimentV2;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchData;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PredictionManagerV2 {
    public final RecyclerView.Adapter<?> LIZ;
    public final RecyclerView LIZIZ;
    public final InterfaceC898860Z7x LIZJ;
    public final String LIZLLL;
    public final PredictionVhManagerV2 LJ;
    public int LJFF;

    public final void LIZ(List<FeedStructModel> newList, List<FeedModelPatchOp> patchOps) {
        ArrayList<FeedModelPatchData> patchData;
        IPatchSupportedViewHolder iPatchSupportedViewHolder;
        Object data;
        Integer numValueOf;
        Map<String, Object> rawDataPatch;
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(patchOps, "patchOps");
        if (this.LIZ instanceof C0Z73) {
            final ArrayList arrayList = new ArrayList();
            Collection collection = ((BaseAdapter) this.LIZ).mItems;
            if (collection != null && !collection.isEmpty()) {
                arrayList.addAll(((BaseAdapter) this.LIZ).mItems);
            }
            RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: X.0Z6a
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    String str = this.LIZ.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onItemRangeInserted, positionStart: ");
                    sb.append(i);
                    sb.append("，itemCount: ");
                    sb.append(i2);
                    CachalotALog.LJ(str, StringBuilderCache.release(sb));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeRemoved(int i, int i2) {
                    String str = this.LIZ.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onItemRangeRemoved, positionStart: ");
                    sb.append(i);
                    sb.append("，itemCount: ");
                    sb.append(i2);
                    CachalotALog.LJ(str, StringBuilderCache.release(sb));
                    if ((this.LIZ.LIZIZ instanceof FeedRecyclerView) && ((Boolean) Chunk2RemoveNotifyWhenDeleteExperimentV2.LIZ.getValue()).booleanValue() && !arrayList.isEmpty()) {
                        int i3 = i2 + i;
                        while (i < i3) {
                            String fp = arrayList.get(i).getFp();
                            String str2 = this.LIZ.LIZLLL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("removeStateChangedListener when remove, fp: ");
                            sb2.append(fp);
                            CachalotALog.LJ(str2, StringBuilderCache.release(sb2));
                            if (fp != null && fp.length() > 0) {
                                ((FeedRecyclerView) this.LIZ.LIZIZ).removeStateChangedListener(fp);
                            }
                            i++;
                        }
                    }
                }
            };
            this.LIZ.registerAdapterDataObserver(adapterDataObserver);
            ((BaseAdapter) this.LIZ).LLLLLZL(newList, new ALambdaS958S0100000_21(this, 55));
            this.LIZ.unregisterAdapterDataObserver(adapterDataObserver);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        for (Object obj : newList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            linkedHashMap.put(((FeedStructModel) obj).getFp(), Integer.valueOf(i));
            i = i2;
        }
        if (this.LJFF >= 2) {
            PredictionVhManagerV2 predictionVhManagerV2 = this.LJ;
            predictionVhManagerV2.getClass();
            ((ArrayList) predictionVhManagerV2.LIZJ).clear();
            ((ArrayList) predictionVhManagerV2.LIZJ).addAll(newList);
            predictionVhManagerV2.LJ = false;
            if (!Chunk2PatchPreBindExperiment.LIZJ) {
                predictionVhManagerV2.LJ = false;
                ((ArrayList) predictionVhManagerV2.LIZJ).clear();
            } else {
                predictionVhManagerV2.LIZ(Chunk2PatchPreBindExperiment.LIZLLL);
            }
        }
        Iterator<T> it = newList.iterator();
        int i3 = 0;
        while (true) {
            Object data2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FeedStructModel feedStructModel = (FeedStructModel) next;
            Integer num = (Integer) linkedHashMap.get(feedStructModel.getFp());
            if (num == null || num.intValue() != i3) {
                Object objFindViewHolderForAdapterPosition = this.LIZIZ.findViewHolderForAdapterPosition(i3);
                if (objFindViewHolderForAdapterPosition == null) {
                    objFindViewHolderForAdapterPosition = this.LIZJ.LIZ(i3);
                }
                if (objFindViewHolderForAdapterPosition instanceof IPatchSupportedViewHolder) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data2 = businessDataItem.getData();
                    }
                    if (data2 instanceof BaseFlowFeed) {
                        ((IPatchSupportedViewHolder) objFindViewHolderForAdapterPosition).LLLLLLLZIL((BaseFlowFeed) data2);
                    } else if (data2 instanceof DynamicPatch) {
                        ((IPatchSupportedViewHolder) objFindViewHolderForAdapterPosition).onPositionChanged(i3, (DynamicPatch) data2);
                    }
                }
            }
            i3 = i4;
        }
        for (FeedModelPatchOp feedModelPatchOp : patchOps) {
            if (feedModelPatchOp.isPatchOp() && (patchData = feedModelPatchOp.getPatchData()) != null) {
                Iterator<FeedModelPatchData> it2 = patchData.iterator();
                while (it2.hasNext()) {
                    FeedModelPatchData next2 = it2.next();
                    int i5 = 0;
                    for (FeedStructModel feedStructModel2 : newList) {
                        if (Intrinsics.areEqual(feedStructModel2.getFp(), next2.getFp()) && feedStructModel2.getDirtyFields() != null) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.LIZIZ.findViewHolderForAdapterPosition(i5);
                            if (viewHolderFindViewHolderForAdapterPosition == null) {
                                viewHolderFindViewHolderForAdapterPosition = this.LIZJ.LIZ(i5);
                            }
                            if (viewHolderFindViewHolderForAdapterPosition instanceof C896500YzV) {
                                C896500YzV c896500YzV = (C896500YzV) viewHolderFindViewHolderForAdapterPosition;
                                ItemEffectiveExposureListener itemEffectiveExposureListener = c896500YzV.b;
                                if (itemEffectiveExposureListener instanceof IContainerGetter) {
                                    Object container = ((IContainerGetter) itemEffectiveExposureListener).getContainer();
                                    if (container instanceof IPatchSupportedViewHolder) {
                                        iPatchSupportedViewHolder = (IPatchSupportedViewHolder) container;
                                    } else if (container instanceof InterfaceC889970Yoy) {
                                        DynamicCardContext dynamicCardContextLJIIJJI = ((InterfaceC889970Yoy) container).LJIIJJI();
                                        dynamicCardContextLJIIJJI.getClass();
                                        Object objLIZIZ = dynamicCardContextLJIIJJI.f12103m.LIZIZ("PatchAbility");
                                        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder");
                                        iPatchSupportedViewHolder = (IPatchSupportedViewHolder) objLIZIZ;
                                    }
                                    Boolean boolHasLynxLoaded = iPatchSupportedViewHolder.hasLynxLoaded();
                                    PatchElement ops = next2.getOps();
                                    if (ops != null && ops.isSSRPatch() && !boolHasLynxLoaded.booleanValue()) {
                                        DynamicPatch dynamicPatch = feedStructModel2.getDynamicPatch();
                                        if (dynamicPatch != null && (rawDataPatch = dynamicPatch.getRawDataPatch()) != null) {
                                            iPatchSupportedViewHolder.onSSRPatchUpdate(rawDataPatch);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("ssr patch, data:");
                                            sb.append(rawDataPatch);
                                            StringBuilderCache.release(sb);
                                        }
                                    } else {
                                        BusinessDataItem businessDataItem2 = feedStructModel2.getBusinessDataItem();
                                        if (businessDataItem2 != null) {
                                            data = businessDataItem2.getData();
                                        } else {
                                            data = null;
                                        }
                                        if (feedStructModel2.getDirtyFields() != null) {
                                            if (data instanceof BaseFlowFeed) {
                                                Map<Object, Set<String>> dirtyFields = feedStructModel2.getDirtyFields();
                                                Intrinsics.checkNotNull(dirtyFields);
                                                iPatchSupportedViewHolder.LLILL(i5, (BaseFlowFeed) data, dirtyFields);
                                            } else if (data instanceof DynamicPatch) {
                                                String str = this.LIZLLL;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("handleCardPatch, awemeList: ");
                                                DynamicPatch dynamicPatch2 = (DynamicPatch) data;
                                                List<JsonElement> awemeListElement = dynamicPatch2.getAwemeListElement();
                                                if (awemeListElement != null) {
                                                    numValueOf = Integer.valueOf(awemeListElement.size());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                sb2.append(numValueOf);
                                                sb2.append(", rawData: ");
                                                sb2.append(dynamicPatch2.getRawData());
                                                CachalotALog.LJ(str, StringBuilderCache.release(sb2));
                                                if (((Boolean) Chunk2RefreshWhenPatchExperiment.LIZ.getValue()).booleanValue()) {
                                                    dynamicPatch2.setPatchUpdate(true);
                                                }
                                                CachalotCard.bind$default(c896500YzV.b, feedStructModel2, i5, false, false, 12, null);
                                                dynamicPatch2.setPatchUpdate(false);
                                            }
                                            feedStructModel2.setDirtyFields(null);
                                        }
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
    }

    public PredictionManagerV2(C0Z73 adapter, RecyclerView recyclerView, C2295601EmZ vhPreloader, C0Z73 dataProvider) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(vhPreloader, "vhPreloader");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = adapter;
        this.LIZIZ = recyclerView;
        this.LIZJ = vhPreloader;
        this.LIZLLL = "PredictionManagerV2";
        this.LJ = new PredictionVhManagerV2(vhPreloader, dataProvider);
        this.LJFF = -1;
    }
}
