package com.ss.android.ugc.aweme.familiar.friends_story.service;

import X.AbstractC1025500cgT;
import X.AbstractC1025520cgV;
import X.C045D;
import X.C1665740tL7;
import X.C1668510tPa;
import X.C1677710teQ;
import X.C1678000tet;
import X.C1678020tev;
import X.C1678030tew;
import X.C1678150tf8;
import X.C988103mu;
import X.InterfaceC1025590cgc;
import X.InterfaceC1406630mbC;
import X.InterfaceC1665780tLB;
import X.InterfaceC972203kL;
import X.InterfaceC987503mo;
import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.familiar.friends_story.list.StoryLayoutManager;
import com.ss.android.ugc.aweme.familiar.service.IStoryFlowService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryFlowServiceImpl implements IStoryFlowService {
    public static volatile StoryFlowServiceImpl LIZ;

    public static StoryFlowServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (StoryFlowServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new StoryFlowServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final int getFlowContainerWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C045D.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final AbstractC1025500cgT getStoryFlowViewHolderRegister(final AbstractC1025520cgV adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return new AbstractC1025500cgT(adapter) { // from class: X.0cgU
            public final AbstractC1025520cgV LIZ;

            @Override // X.AbstractC1025500cgT
            public final void LIZ() {
                AbstractC1025520cgV abstractC1025520cgV = this.LIZ;
                ServiceManager.get();
                Set<IStoryHolderFactory> setCom_ss_android_ugc_aweme_familiar_friends_story_list_IStoryHolderFactory = MonsterSingleTon.com_ss_android_ugc_aweme_familiar_friends_story_list_IStoryHolderFactory(false);
                if (setCom_ss_android_ugc_aweme_familiar_friends_story_list_IStoryHolderFactory != null) {
                    for (IStoryHolderFactory iStoryHolderFactory : setCom_ss_android_ugc_aweme_familiar_friends_story_list_IStoryHolderFactory) {
                        Intrinsics.checkNotNull(iStoryHolderFactory);
                        abstractC1025520cgV.LLLLZIL(iStoryHolderFactory);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(adapter);
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LIZ = adapter;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final InterfaceC987503mo getStoryFlowHolderItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        if (itemFragment.isAdded() && itemFragment.getActivity() != null) {
            return (InterfaceC987503mo) ViewModelProviders.of(itemFragment).get(C1677710teQ.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final InterfaceC1665780tLB getStoryFlowSlidesItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        if (itemFragment.isAdded() && itemFragment.getActivity() != null) {
            return (InterfaceC1665780tLB) ViewModelProviders.of(itemFragment).get(C1665740tL7.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final InterfaceC1406630mbC getStoryFlowVideoItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        if (itemFragment.isAdded() && itemFragment.getActivity() != null) {
            return (InterfaceC1406630mbC) ViewModelProviders.of(itemFragment).get(C1668510tPa.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final AbstractC1025520cgV getStoryFlowAdapter(final LifecycleOwner lifecycleOwner, final InterfaceC1025590cgc interfaceC1025590cgc) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return new AbstractC1025520cgV(lifecycleOwner, interfaceC1025590cgc) { // from class: X.0tei
            public InterfaceC972203kL A;
            public final InterfaceC1025590cgc x;
            public final LifecycleOwner y;
            public final C1677900tej z;

            @Override // X.AbstractC1025520cgV
            public final void LLLLZLL(C1025430cgM c1025430cgM) {
                this.A = c1025430cgM;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
            public final void setData(List<FamiliarFeed> list) {
                super.setData(list);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof AbstractC1677870teg) {
                    ((AbstractC1677870teg) holder).j2();
                }
                return super.onFailedToRecycleView(holder);
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof AbstractC1677870teg) {
                    AbstractC1677870teg abstractC1677870teg = (AbstractC1677870teg) holder;
                    abstractC1677870teg.onViewAttachedToWindow();
                    InterfaceC1025590cgc interfaceC1025590cgc2 = this.x;
                    if (interfaceC1025590cgc2 != null) {
                        interfaceC1025590cgc2.LIZLLL(abstractC1677870teg.h);
                    }
                }
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof AbstractC1677870teg) {
                    AbstractC1677870teg abstractC1677870teg = (AbstractC1677870teg) holder;
                    abstractC1677870teg.onViewDetachedFromWindow();
                    InterfaceC1025590cgc interfaceC1025590cgc2 = this.x;
                    if (interfaceC1025590cgc2 != null) {
                        interfaceC1025590cgc2.LJFF(abstractC1677870teg.h);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewRecycled(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewRecycled(holder);
                if (holder instanceof AbstractC1677870teg) {
                    ((AbstractC1677870teg) holder).onViewRecycled();
                }
            }

            @Override // X.AbstractC1025520cgV
            public final void LLLLZIL(IStoryHolderFactory factory) {
                Map<Integer, IStoryHolderFactory> map;
                Intrinsics.checkNotNullParameter(factory, "factory");
                C1677900tej c1677900tej = this.z;
                c1677900tej.getClass();
                int priority = factory.getPriority();
                if (priority != 0) {
                    if (priority == 128 || priority != 240) {
                        map = c1677900tej.LIZIZ;
                    } else {
                        map = c1677900tej.LIZJ;
                    }
                } else {
                    map = c1677900tej.LIZLLL;
                }
                if (!map.containsKey(Integer.valueOf(factory.getViewType()))) {
                    map.put(Integer.valueOf(factory.getViewType()), factory);
                    ((ArrayList) c1677900tej.LIZ).add(factory);
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                int itemViewType = super.getItemViewType(i);
                if (itemViewType == Integer.MIN_VALUE) {
                    return itemViewType;
                }
                if (this.mItems.get(i) != null) {
                    C1677900tej c1677900tej = this.z;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    FamiliarFeed item = (FamiliarFeed) obj;
                    c1677900tej.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    ArrayList arrayList = (ArrayList) c1677900tej.LIZ;
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS55S0000000_1(1));
                    }
                    Iterator it = ((ArrayList) c1677900tej.LIZ).iterator();
                    while (it.hasNext()) {
                        IStoryHolderFactory iStoryHolderFactory = (IStoryHolderFactory) it.next();
                        if (iStoryHolderFactory.LIZIZ(item)) {
                            Integer numValueOf = Integer.valueOf(iStoryHolderFactory.getViewType());
                            if (numValueOf != null) {
                                return numValueOf.intValue();
                            }
                            return -1;
                        }
                    }
                    return -1;
                }
                return -1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1025590cgc);
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                this.x = interfaceC1025590cgc;
                this.z = new C1677900tej();
                this.y = lifecycleOwner;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                if (viewHolder instanceof AbstractC1677870teg) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    ((AbstractC1677870teg) viewHolder).i2(i, (FamiliarFeed) obj);
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBindBasicViewHolder position = ");
                    sb.append(i);
                    sb.append(", time: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    log.d("[StoryFlowPerformance]", StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws IllegalAccessException, IllegalArgumentException {
                IStoryHolderFactory iStoryHolderFactory;
                InterfaceC972203kL interfaceC972203kL;
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1677900tej c1677900tej = this.z;
                if (c1677900tej.LIZJ.containsKey(Integer.valueOf(i))) {
                    iStoryHolderFactory = (IStoryHolderFactory) ((LinkedHashMap) c1677900tej.LIZJ).get(Integer.valueOf(i));
                } else if (c1677900tej.LIZIZ.containsKey(Integer.valueOf(i))) {
                    iStoryHolderFactory = (IStoryHolderFactory) ((LinkedHashMap) c1677900tej.LIZIZ).get(Integer.valueOf(i));
                } else if (c1677900tej.LIZLLL.containsKey(Integer.valueOf(i))) {
                    iStoryHolderFactory = (IStoryHolderFactory) ((LinkedHashMap) c1677900tej.LIZLLL).get(Integer.valueOf(i));
                } else {
                    iStoryHolderFactory = null;
                }
                if (i == Integer.MIN_VALUE) {
                    RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = onCreateFooterViewHolder(parent);
                    Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
                    return viewHolderOnCreateFooterViewHolder;
                }
                if (iStoryHolderFactory != null && (interfaceC972203kL = this.A) != null) {
                    AbstractC1677870teg abstractC1677870tegLIZ = iStoryHolderFactory.LIZ(interfaceC972203kL);
                    abstractC1677870tegLIZ.getClass();
                    abstractC1677870tegLIZ.b = interfaceC972203kL.getFragment();
                    abstractC1677870tegLIZ.g = interfaceC972203kL;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    System.currentTimeMillis();
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                    View viewCreateView = abstractC1677870tegLIZ.createView(context, layoutInflaterFrom, parent);
                    AbstractC1677870teg.i.set(abstractC1677870tegLIZ, viewCreateView);
                    abstractC1677870tegLIZ.onViewCreated(viewCreateView);
                    return abstractC1677870tegLIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreateBasicViewHolder: viewType = ");
                sb.append(i);
                sb.append(", cannot be parsed");
                C1677760teV.LIZIZ("StoryFlowAdapter", StringBuilderCache.release(sb));
                return new AbstractC1677870teg(this.A) { // from class: X.0teT
                    @Override // X.AbstractC1677870teg
                    public final void i2(int i2, FamiliarFeed data) {
                        String aid;
                        Intrinsics.checkNotNullParameter(data, "data");
                        super.i2(i2, data);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onBind position = ");
                        sb2.append(i2);
                        sb2.append(", data = ");
                        sb2.append(data);
                        sb2.append(", aid = ");
                        Aweme aweme = data.getAweme();
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        sb2.append(aid);
                        C1677760teV.LIZIZ("Story2DefaultHolder", StringBuilderCache.release(sb2));
                    }

                    @Override // X.AbstractC1677870teg
                    public final View createView(Context context2, LayoutInflater layoutInflater, ViewGroup parent2) throws Throwable {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
                        Intrinsics.checkNotNullParameter(parent2, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d10e1, parent2, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final RecyclerView.LayoutManager getStoryFlowLayoutManager(RecyclerView recyclerView, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new StoryLayoutManager(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final Pair<Integer, Integer> getFlowContentSize(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getVideo() == null) {
            return TuplesKt.to(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
        }
        float height = 1.0f;
        if (aweme.getVideo() != null) {
            height = (r3.getHeight() * 1.0f) / r3.getWidth();
        }
        return C045D.LIZ(C988103mu.LIZ(aweme, height), C045D.LIZIZ(context));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final InterfaceC1025590cgc getStoryScrollStateManager(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, InterfaceC972203kL storyFlowContext) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        return new C1678150tf8(recyclerView, lifecycleOwner, storyFlowContext);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final boolean shouldHideDislikeAction(Aweme aweme, String str, String str2, String str3) {
        if (Intrinsics.areEqual(str, "homepage_familiar") && StoryExpService.INSTANCE.isNewStoryListEnable()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final Intent getStoryFlowDetailIntent(String str, String str2, String str3, boolean z) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        Intent intentBuildIntent = C1678000tet.LIZIZ(new C1678020tev(topActivity, str, z, new C1678030tew(str2, str3, 4))).buildIntent();
        Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
        return intentBuildIntent;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public final void jumpToStoryFlowDetail(String str, String str2, String str3, boolean z) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || str == null) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        C1678000tet.LIZIZ(new C1678020tev(topActivity, str, z, new C1678030tew(str2, str3, 4))).open();
    }
}
