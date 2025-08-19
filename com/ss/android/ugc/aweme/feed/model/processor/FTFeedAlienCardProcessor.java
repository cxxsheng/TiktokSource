package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023350cd0;
import X.C1023360cd1;
import X.C1023670cdW;
import X.C1025110cfq;
import X.C1674180tYj;
import X.C1675190taM;
import X.C1675550taw;
import X.C1675600tb1;
import X.C786302vS;
import X.InterfaceC1023320ccx;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedAlienCardProcessor implements InterfaceC1023320ccx {
    public static volatile FTFeedAlienCardProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedAlienCardProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedAlienCardProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedAlienCardProcessor();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Object LJ(C1023310ccw c1023310ccw, Continuation<? super Pair<? extends List<C1023360cd1>, ? extends Function1<? super Aweme, Boolean>>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final FTFeedProcessorEnum LJII() {
        return FTFeedProcessorEnum.FT_FEED_ALIEN_CARD_PROCESSOR;
    }

    @Override // X.InterfaceC1023320ccx
    public final void LIZIZ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJFF(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Map<String, String> LJI(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJIIIIZZ(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1023320ccx
    public final void LIZLLL(C1023310ccw context) {
        List<FamiliarFeed> items;
        Fragment fragment;
        List<FamiliarFeed> items2;
        Integer numValueOf;
        boolean z;
        Fragment fragment2;
        String imprId;
        String str;
        String aid;
        String str2;
        int iIntValue;
        Object objLast;
        boolean z2;
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardInfo feedEventCardInfo2;
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C786302vS.LIZ()) {
            return;
        }
        int i = context.LIZ;
        if (i == 1) {
            ((LinkedHashMap) C1023670cdW.LIZ).clear();
        }
        FamiliarFeedList familiarFeedList = context.LJ;
        String str3 = null;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            for (Object obj : items) {
                Aweme aweme = ((BaseFlowFeed) obj).getAweme();
                if (aweme != null && aweme.getAwemeType() == 145) {
                    if (obj != null) {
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
                            return;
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
                        C1675550taw.LIZ.getClass();
                        C1675550taw.LIZJ("homepage_familiar", arrayList, i, fragment);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Aweme) it.next()).getAid());
                        }
                        if (arrayList2.size() != arrayList.size()) {
                            Set<String> set3 = C1675600tb1.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("FollowAlienCardHandler filtered, ");
                            sb3.append(arrayList2);
                            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb3), "");
                        }
                        FamiliarFeedList familiarFeedList2 = context.LIZLLL;
                        if (familiarFeedList2 != null) {
                            items2 = familiarFeedList2.getItems();
                        } else {
                            items2 = null;
                        }
                        FamiliarFeedList familiarFeedList3 = context.LJ;
                        if (familiarFeedList3 != null) {
                            numValueOf = Integer.valueOf(familiarFeedList3.getHasMore());
                        } else {
                            numValueOf = null;
                        }
                        Iterator<FamiliarFeed> it2 = items.iterator();
                        AlienCardTemplateManager.LIZ.getClass();
                        boolean zLJJ = AlienCardTemplateManager.LJJ();
                        if (numValueOf != null && numValueOf.intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Object objLIZIZ2 = C1025110cfq.LIZIZ();
                        if (!(objLIZIZ2 instanceof FeedFamiliarFragment) || (fragment2 = (Fragment) objLIZIZ2) == null) {
                            return;
                        }
                        while (it2.hasNext()) {
                            FamiliarFeed next = it2.next();
                            Aweme aweme3 = next.getAweme();
                            if (aweme3 != null && (logPbBean = aweme3.logPb) != null) {
                                imprId = logPbBean.getImprId();
                            } else {
                                imprId = str3;
                            }
                            Set<String> set4 = C1675600tb1.LIZ;
                            if (C1675600tb1.LIZLLL(aweme3)) {
                                if (zLJJ) {
                                    it2.remove();
                                    C1675190taM.LJII(aweme3, "homepage_familiar", "feed_mode_error", imprId, str3);
                                    C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler mode disable", "");
                                } else if (AlienCardTemplateDownGradeSetting.LIZ()) {
                                    it2.remove();
                                    C1675190taM.LJII(aweme3, "homepage_familiar", "business_downgrade", imprId, str3);
                                    C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler downgrade disable", "");
                                } else {
                                    if (aweme3 != null && (feedEventCardInfo2 = aweme3.feedEventCardInfo) != null) {
                                        str = feedEventCardInfo2.businessId;
                                    } else {
                                        str = str3;
                                    }
                                    if (AlienCardTemplateDownGradeSetting.LIZIZ(str)) {
                                        it2.remove();
                                        C1675190taM.LJII(aweme3, "homepage_familiar", "business_downgrade", imprId, str3);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("FollowAlienCardHandler downgrade disable bid: ");
                                        String str4 = str3;
                                        if (aweme3 != null) {
                                            FeedEventCardInfo feedEventCardInfo3 = aweme3.feedEventCardInfo;
                                            str4 = str3;
                                            if (feedEventCardInfo3 != null) {
                                                str4 = feedEventCardInfo3.businessId;
                                            }
                                        }
                                        sb4.append(str4);
                                        C1675600tb1.LJIILJJIL(aweme3, StringBuilderCache.release(sb4), "");
                                    } else {
                                        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                                        alienCardTemplateManager.getClass();
                                        if (!AlienCardTemplateManager.LJIJJLI(aweme3)) {
                                            it2.remove();
                                            C1675190taM.LJII(aweme3, "homepage_familiar", "template_data_invalid", imprId, str3);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("FollowAlienCardHandler data error: ");
                                            String str5 = str3;
                                            if (aweme3 != null) {
                                                FeedEventCardInfo feedEventCardInfo4 = aweme3.feedEventCardInfo;
                                                str5 = str3;
                                                if (feedEventCardInfo4 != null) {
                                                    str5 = feedEventCardInfo4.businessId;
                                                }
                                            }
                                            sb5.append(str5);
                                            C1675600tb1.LJIILJJIL(aweme3, StringBuilderCache.release(sb5), "");
                                        } else {
                                            if (aweme3 != null) {
                                                aid = aweme3.getAid();
                                            } else {
                                                aid = str3;
                                            }
                                            if (arrayList2.contains(aid)) {
                                                C1674180tYj.LIZJ(aweme3);
                                                Integer numValueOf2 = str3;
                                                if (items2 != null) {
                                                    numValueOf2 = Integer.valueOf(items2.indexOf(next));
                                                }
                                                boolean zLJIIIZ = AlienCardTemplateManager.LJIIIZ(aweme3, numValueOf2, "homepage_familiar");
                                                Map<String, String> map = C1023670cdW.LIZ;
                                                if (aweme3 == null || (feedEventCardInfo = aweme3.feedEventCardInfo) == null || (str2 = feedEventCardInfo.businessId) == null) {
                                                    str2 = "";
                                                }
                                                if (numValueOf2 != 0) {
                                                    iIntValue = numValueOf2.intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                C1023670cdW.LIZ(iIntValue, str2);
                                                if (zLJIIIZ) {
                                                    it2.remove();
                                                    alienCardTemplateManager.getClass();
                                                    AlienCardTemplateManager.LJJI(aweme3, "onFilter: business filter", "homepage_hot");
                                                    C1675190taM.LJII(aweme3, "homepage_familiar", "cancel_by_business", imprId, null);
                                                }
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
                                                if (aweme3 != null) {
                                                    aweme3.appendMobParam("mate_need_guide", String.valueOf(z2));
                                                }
                                                AlienCardTemplateManager.LJJIII(fragment2, aweme3, numValueOf2, AlienCardInsertType.FEED);
                                                C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler insert card", "");
                                                C1674180tYj.LJ(aweme3);
                                            } else {
                                                it2.remove();
                                                AlienCardTemplateManager.LJJII(fragment2, aweme3, AlienCardControlType.FREQUENCY_CONTROL_AFTER_INSERT);
                                            }
                                        }
                                    }
                                }
                            }
                            str3 = null;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
