package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C01BN;
import X.C1020750cYo;
import X.C140O;
import X.C1674180tYj;
import X.C1675190taM;
import X.C1675550taw;
import X.C1675600tb1;
import X.C2397141Ilx;
import X.InterfaceC1020340cY9;
import X.InterfaceC1023710cda;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.feed.alien_card.ab.OtherFeedAlienCardReverseExperiment;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FollowAlienCardHandler extends FollowFeedResponseHandler {
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FollowFeed> items;
        Fragment fragmentLJJLIL;
        String simpleName;
        InterfaceC1023710cda interfaceC1023710cda;
        String strLIZJ;
        String str;
        String aid;
        String str2;
        FeedEventCardInfo feedEventCardInfo;
        String str3;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        LogPbBean logPbBean;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        String str4 = followFeedModelV2LIZIZ.a;
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        String imprId = null;
        if (followFeedList != null && (items = followFeedList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Aweme aweme = ((BaseFlowFeed) next).getAweme();
                if (aweme != null && aweme.getAwemeType() == 145) {
                    if (next != null) {
                        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                        if (iMFPageAbility != null) {
                            fragmentLJJLIL = iMFPageAbility.Dq0();
                        } else {
                            fragmentLJJLIL = null;
                        }
                        if (fragmentLJJLIL instanceof C140O) {
                            fragmentLJJLIL = ((C140O) fragmentLJJLIL).LJJLIL();
                        }
                        if (fragmentLJJLIL != null && C2397141Ilx.LIZIZ.LJJLIIIJILLIZJL().LIZ(fragmentLJJLIL)) {
                            ArrayList arrayList = new ArrayList();
                            for (BaseFlowFeed baseFlowFeed : items) {
                                Aweme aweme2 = baseFlowFeed.getAweme();
                                if (aweme2 != null) {
                                    Set<String> set = C1675600tb1.LIZ;
                                    if (C1675600tb1.LIZLLL(baseFlowFeed.getAweme())) {
                                        arrayList.add(aweme2);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("FollowAlienCardHandler get card ");
                                        sb.append(aweme2.getAid());
                                        C1675600tb1.LJIILJJIL(aweme2, StringBuilderCache.release(sb), followFeedModelV2LIZIZ.a);
                                        C1675190taM.LJIIIZ(aweme2, followFeedModelV2LIZIZ.a);
                                    }
                                }
                            }
                            int size = arrayList.size();
                            if (Intrinsics.areEqual(str4, "homepage_hot")) {
                                interfaceC1023710cda = C01BN.LIZ;
                            } else {
                                interfaceC1023710cda = OtherFeedAlienCardReverseExperiment.LIZ;
                            }
                            boolean zEnable = interfaceC1023710cda.enable(str4);
                            if (zEnable) {
                                arrayList.clear();
                                Set<String> set2 = C1675600tb1.LIZ;
                                C1675600tb1.LJIILJJIL(null, "FollowAlienCardHandler reverse all", followFeedModelV2LIZIZ.a);
                                strLIZJ = null;
                            } else {
                                C1675550taw c1675550taw = C1675550taw.LIZ;
                                String str5 = followFeedModelV2LIZIZ.a;
                                int listQueryType = followFeedModelV2LIZIZ.getListQueryType();
                                c1675550taw.getClass();
                                strLIZJ = C1675550taw.LIZJ(str5, arrayList, listQueryType, fragmentLJJLIL);
                                Set<String> set3 = C1675600tb1.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("FollowAlienCardHandler filterReason ");
                                sb2.append(strLIZJ);
                                C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb2), followFeedModelV2LIZIZ.a);
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((Aweme) it2.next()).getAid());
                            }
                            if (arrayList2.size() != size) {
                                Set<String> set4 = C1675600tb1.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("FollowAlienCardHandler filtered, ");
                                sb3.append(arrayList2);
                                C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb3), followFeedModelV2LIZIZ.a);
                            }
                            Iterator<FollowFeed> it3 = items.iterator();
                            AlienCardTemplateManager.LIZ.getClass();
                            boolean zLJJ = AlienCardTemplateManager.LJJ();
                            int i = -1;
                            while (it3.hasNext()) {
                                Aweme aweme3 = it3.next().getAweme();
                                if (aweme3 != null && (logPbBean = aweme3.logPb) != null) {
                                    imprId = logPbBean.getImprId();
                                }
                                i++;
                                Set<String> set5 = C1675600tb1.LIZ;
                                if (C1675600tb1.LIZLLL(aweme3)) {
                                    if (zLJJ) {
                                        it3.remove();
                                        C1675190taM.LJII(aweme3, str4, "feed_mode_error", imprId, null);
                                        C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler mode disable", followFeedModelV2LIZIZ.a);
                                    } else if (AlienCardTemplateDownGradeSetting.LIZ()) {
                                        it3.remove();
                                        C1675190taM.LJII(aweme3, str4, "business_downgrade", imprId, null);
                                        C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler downgrade disable", followFeedModelV2LIZIZ.a);
                                    } else {
                                        if (aweme3 != null && (feedEventCardInfo3 = aweme3.feedEventCardInfo) != null) {
                                            str = feedEventCardInfo3.businessId;
                                        } else {
                                            str = null;
                                        }
                                        if (AlienCardTemplateDownGradeSetting.LIZIZ(str)) {
                                            it3.remove();
                                            C1675190taM.LJII(aweme3, str4, "business_downgrade", imprId, null);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("FollowAlienCardHandler downgrade disable bid: ");
                                            if (aweme3 != null && (feedEventCardInfo2 = aweme3.feedEventCardInfo) != null) {
                                                str3 = feedEventCardInfo2.businessId;
                                            } else {
                                                str3 = null;
                                            }
                                            sb4.append(str3);
                                            C1675600tb1.LJIILJJIL(aweme3, StringBuilderCache.release(sb4), followFeedModelV2LIZIZ.a);
                                        } else {
                                            AlienCardTemplateManager.LIZ.getClass();
                                            if (!AlienCardTemplateManager.LJIJJLI(aweme3)) {
                                                it3.remove();
                                                C1675190taM.LJII(aweme3, str4, "template_data_invalid", imprId, null);
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("FollowAlienCardHandler data error: ");
                                                if (aweme3 != null && (feedEventCardInfo = aweme3.feedEventCardInfo) != null) {
                                                    str2 = feedEventCardInfo.businessId;
                                                } else {
                                                    str2 = null;
                                                }
                                                sb5.append(str2);
                                                C1675600tb1.LJIILJJIL(aweme3, StringBuilderCache.release(sb5), followFeedModelV2LIZIZ.a);
                                            } else if (zEnable) {
                                                it3.remove();
                                                AlienCardTemplateManager.LJJII(fragmentLJJLIL, aweme3, AlienCardControlType.REVERSE);
                                                C1675190taM.LJII(aweme3, str4, "feed_card_reverse", null, null);
                                            } else {
                                                if (aweme3 != null) {
                                                    aid = aweme3.getAid();
                                                } else {
                                                    aid = null;
                                                }
                                                if (arrayList2.contains(aid)) {
                                                    C1674180tYj.LIZJ(aweme3);
                                                    AlienCardTemplateManager.LJJIII(fragmentLJJLIL, aweme3, Boxing.boxInt(i), AlienCardInsertType.FEED);
                                                    C1675600tb1.LJIILJJIL(aweme3, "FollowAlienCardHandler insert card", followFeedModelV2LIZIZ.a);
                                                    C1674180tYj.LJ(aweme3);
                                                } else {
                                                    it3.remove();
                                                    AlienCardTemplateManager.LJJII(fragmentLJJLIL, aweme3, AlienCardControlType.FREQUENCY_CONTROL_AFTER_INSERT);
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("FollowAlienCardHandler filter card ");
                                                    sb6.append(strLIZJ);
                                                    C1675600tb1.LJIILJJIL(aweme3, StringBuilderCache.release(sb6), followFeedModelV2LIZIZ.a);
                                                }
                                            }
                                        }
                                    }
                                }
                                imprId = null;
                            }
                            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objLIZ;
                            }
                            return Unit.INSTANCE;
                        }
                        Set<String> set6 = C1675600tb1.LIZ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("FollowAlienCardHandler fragment err ");
                        if (fragmentLJJLIL != null) {
                            simpleName = fragmentLJJLIL.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        sb7.append(simpleName);
                        C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb7), followFeedModelV2LIZIZ.a);
                        Object objLIZ2 = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                        if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objLIZ2;
                        }
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        Object objLIZ3 = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ3;
        }
        return Unit.INSTANCE;
    }
}
