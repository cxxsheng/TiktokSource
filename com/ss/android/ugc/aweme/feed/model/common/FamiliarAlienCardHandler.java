package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1023670cdW;
import X.C1025110cfq;
import X.C1674180tYj;
import X.C1675190taM;
import X.C1675550taw;
import X.C1675600tb1;
import X.C786302vS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedAlienCardProcessor", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarAlienCardHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return C786302vS.LIZ();
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        Fragment fragment;
        BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (baseFamiliarModelLIZIZ.getListQueryType() == 1) {
            ((LinkedHashMap) C1023670cdW.LIZ).clear();
        }
        C1020750cYo<FamiliarFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        if (c1020750cYoRequest != null && (familiarFeedList = c1020750cYoRequest.LIZ) != null && (items = familiarFeedList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Aweme aweme = ((BaseFlowFeed) next).getAweme();
                if (aweme != null && aweme.getAwemeType() == 145) {
                    if (next != null) {
                        Object objLIZIZ = C1025110cfq.LIZIZ();
                        if (objLIZIZ instanceof FeedFamiliarFragment) {
                            fragment = (Fragment) objLIZIZ;
                        } else {
                            fragment = null;
                        }
                        if (fragment == null) {
                            Set<String> set = C1675600tb1.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FollowAlienCardHandler fragment err ");
                            sb.append((String) null);
                            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "");
                            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objLIZ;
                            }
                            return Unit.INSTANCE;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (BaseFlowFeed baseFlowFeed : items) {
                            Aweme aweme2 = baseFlowFeed.getAweme();
                            if (aweme2 != null) {
                                Set<String> set2 = C1675600tb1.LIZ;
                                if (C1675600tb1.LIZLLL(baseFlowFeed.getAweme())) {
                                    arrayList.add(aweme2);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("FollowAlienCardHandler get card ");
                                    sb2.append(aweme2.getAid());
                                    C1675600tb1.LJIILJJIL(aweme2, StringBuilderCache.release(sb2), "");
                                }
                            }
                        }
                        C1675550taw c1675550taw = C1675550taw.LIZ;
                        int listQueryType = baseFamiliarModelLIZIZ.getListQueryType();
                        c1675550taw.getClass();
                        C1675550taw.LIZJ("homepage_familiar", arrayList, listQueryType, fragment);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Aweme) it2.next()).getAid());
                        }
                        if (arrayList2.size() != arrayList.size()) {
                            Set<String> set3 = C1675600tb1.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("FollowAlienCardHandler filtered, ");
                            sb3.append(arrayList2);
                            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb3), "");
                        }
                        handleAlienCard(items, "homepage_familiar", arrayList2, interfaceC1020340cY9);
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        Object objLIZ2 = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ2;
        }
        return Unit.INSTANCE;
    }

    private final void handleAlienCard(List<FamiliarFeed> list, String str, List<String> list2, InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        boolean z;
        Fragment fragment;
        String imprId;
        String str2;
        String str3;
        FeedEventCardInfo feedEventCardInfo;
        String str4;
        FeedEventCardInfo feedEventCardInfo2;
        String aid;
        Integer numValueOf;
        String str5;
        int iIntValue;
        Object objLast;
        boolean z2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedEventCardInfo feedEventCardInfo4;
        LogPbBean logPbBean;
        BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
        Iterator<FamiliarFeed> it = list.iterator();
        AlienCardTemplateManager.LIZ.getClass();
        boolean zLJJ = AlienCardTemplateManager.LJJ();
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && familiarFeedList.getHasMore() == 1) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZIZ = C1025110cfq.LIZIZ();
        if (!(objLIZIZ instanceof FeedFamiliarFragment) || (fragment = (Fragment) objLIZIZ) == null) {
            return;
        }
        while (it.hasNext()) {
            FamiliarFeed next = it.next();
            Aweme aweme = next.getAweme();
            if (aweme != null && (logPbBean = aweme.logPb) != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LIZLLL(aweme)) {
                if (zLJJ) {
                    it.remove();
                    C1675190taM.LJII(aweme, str, "feed_mode_error", imprId, null);
                    C1675600tb1.LJIILJJIL(aweme, "FollowAlienCardHandler mode disable", "");
                } else if (AlienCardTemplateDownGradeSetting.LIZ()) {
                    it.remove();
                    C1675190taM.LJII(aweme, str, "business_downgrade", imprId, null);
                    C1675600tb1.LJIILJJIL(aweme, "FollowAlienCardHandler downgrade disable", "");
                } else {
                    if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null) {
                        str2 = feedEventCardInfo4.businessId;
                    } else {
                        str2 = null;
                    }
                    if (AlienCardTemplateDownGradeSetting.LIZIZ(str2)) {
                        it.remove();
                        C1675190taM.LJII(aweme, str, "business_downgrade", imprId, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FollowAlienCardHandler downgrade disable bid: ");
                        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
                            str3 = feedEventCardInfo.businessId;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        C1675600tb1.LJIILJJIL(aweme, StringBuilderCache.release(sb), "");
                    } else {
                        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                        alienCardTemplateManager.getClass();
                        if (!AlienCardTemplateManager.LJIJJLI(aweme)) {
                            it.remove();
                            C1675190taM.LJII(aweme, str, "template_data_invalid", imprId, null);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("FollowAlienCardHandler data error: ");
                            if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
                                str4 = feedEventCardInfo2.businessId;
                            } else {
                                str4 = null;
                            }
                            sb2.append(str4);
                            C1675600tb1.LJIILJJIL(aweme, StringBuilderCache.release(sb2), "");
                        } else {
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (list2.contains(aid)) {
                                C1674180tYj.LIZJ(aweme);
                                List<FamiliarFeed> items = baseFamiliarModelLIZIZ.getItems();
                                if (items != null) {
                                    numValueOf = Integer.valueOf(items.indexOf(next));
                                } else {
                                    numValueOf = null;
                                }
                                boolean zLJIIIZ = AlienCardTemplateManager.LJIIIZ(aweme, numValueOf, "homepage_familiar");
                                Map<String, String> map = C1023670cdW.LIZ;
                                if (aweme == null || (feedEventCardInfo3 = aweme.feedEventCardInfo) == null || (str5 = feedEventCardInfo3.businessId) == null) {
                                    str5 = "";
                                }
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = -1;
                                }
                                C1023670cdW.LIZ(iIntValue, str5);
                                if (zLJIIIZ) {
                                    it.remove();
                                    alienCardTemplateManager.getClass();
                                    AlienCardTemplateManager.LJJI(aweme, "onFilter: business filter", "homepage_hot");
                                    C1675190taM.LJII(aweme, "homepage_familiar", "cancel_by_business", imprId, null);
                                }
                                List<FamiliarFeed> items2 = baseFamiliarModelLIZIZ.getItems();
                                if (items2 != null) {
                                    objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) items2);
                                } else {
                                    objLast = null;
                                }
                                if (Intrinsics.areEqual(objLast, next) && !z) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (aweme != null) {
                                    aweme.appendMobParam("mate_need_guide", String.valueOf(z2));
                                }
                                AlienCardTemplateManager.LJJIII(fragment, aweme, numValueOf, AlienCardInsertType.FEED);
                                C1675600tb1.LJIILJJIL(aweme, "FollowAlienCardHandler insert card", "");
                                C1674180tYj.LJ(aweme);
                            } else {
                                it.remove();
                                AlienCardTemplateManager.LJJII(fragment, aweme, AlienCardControlType.FREQUENCY_CONTROL_AFTER_INSERT);
                            }
                        }
                    }
                }
            }
        }
    }
}
