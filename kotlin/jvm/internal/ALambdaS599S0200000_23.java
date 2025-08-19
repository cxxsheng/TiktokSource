package kotlin.jvm.internal;

import X.AbstractC1019250cWO;
import X.C01BN;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011320cJb;
import X.C1012160cKx;
import X.C1019210cWK;
import X.C1019230cWM;
import X.C1021060cZJ;
import X.C1023360cd1;
import X.C980180bVN;
import X.C990340bll;
import X.C995940bun;
import X.InterfaceC1019240cWN;
import X.InterfaceC1659530tB6;
import android.net.Uri;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread.ExecutorType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedCustomInsertDataPriority;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.processor.FTFeedRecommendBigCardProcessor;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public class ALambdaS599S0200000_23 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(InterfaceC1659530tB6 interfaceC1659530tB6, DCardFeedComponent dCardFeedComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = dCardFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard, C980180bVN c980180bVN, int i) {
        super(2);
        this.$t = i;
        this.l1 = nearbyC2DiamondAnnieXCard;
        this.l0 = c980180bVN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        ((MsgReachHandler) aLambdaS599S0200000_23.l1).LJIIJ((C1021060cZJ) aLambdaS599S0200000_23.l0, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        return ((MsgReachHandler) aLambdaS599S0200000_23.l1).LJ((C1021060cZJ) aLambdaS599S0200000_23.l0, zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        return ((MsgReachHandler) aLambdaS599S0200000_23.l1).LJ((C1021060cZJ) aLambdaS599S0200000_23.l0, zBooleanValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(MsgReachHandler msgReachHandler, C1021060cZJ c1021060cZJ, int i) {
        super(2);
        this.$t = i;
        this.l1 = msgReachHandler;
        this.l0 = c1021060cZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        Uri uri = (Uri) obj;
        TemplateData templateData = (TemplateData) obj2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard = (NearbyC2DiamondAnnieXCard) aLambdaS599S0200000_23.l1;
        C980180bVN c980180bVN = (C980180bVN) aLambdaS599S0200000_23.l0;
        nearbyC2DiamondAnnieXCard.getClass();
        ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(nearbyC2DiamondAnnieXCard, c980180bVN, uri, templateData, 1);
        RefactorConfig refactorConfig = C990340bll.LIZ;
        NearbyPageType nearbyPageType = c980180bVN.LJIIIIZZ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
        if (nearbyPageType == null) {
            nearbyPageType = nearbyPageType2;
        }
        if (C990340bll.LIZ(nearbyPageType)) {
            C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, aLambdaS142S0400000_23);
        } else {
            aLambdaS142S0400000_23.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List list = (List) aLambdaS599S0200000_23.l0;
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority = FTFeedCustomInsertDataPriority.MATE_OBD_CARD;
        ((FTFeedRecommendBigCardProcessor) aLambdaS599S0200000_23.l1).getClass();
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(aweme);
        list.add(new C1023360cd1(fTFeedCustomInsertDataPriority, iIntValue, familiarFeed));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(DCardFeedComponent dCardFeedComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(2);
        this.$t = i;
        this.l1 = dCardFeedComponent;
        this.l0 = interfaceC1659530tB6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        int i;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (Intrinsics.areEqual(((DCardFeedComponent) aLambdaS599S0200000_23.l1).getEventType(), "homepage_hot")) {
            return ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().LJIILJJIL("poi_dcard", aweme, iIntValue);
        }
        ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().LJIILJJIL("poi_dcard", aweme, iIntValue);
        ReplaceResult replaceResult = new ReplaceResult();
        Iterator<T> it = ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().v3().iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            if (aweme == it.next()) {
                i = 0;
                break;
            }
        }
        replaceResult.LIZ = i;
        replaceResult.LIZIZ = "replace compat failed.  can't find it in feed item list.";
        return replaceResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        DCardLynxLayer.LoadStatus loadStatus;
        Object next;
        DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig;
        DCard dcard = (DCard) obj;
        DCardFactory.ReuseBy reuseBy = (DCardFactory.ReuseBy) obj2;
        Intrinsics.checkNotNullParameter(dcard, "dcard");
        Intrinsics.checkNotNullParameter(reuseBy, "reuseBy");
        DCardLynxLayer dCardLynxLayerLIZ = C1012160cKx.LIZ(dcard);
        Map<String, Object> map = null;
        if (dCardLynxLayerLIZ != null) {
            loadStatus = dCardLynxLayerLIZ.LJI;
        } else {
            loadStatus = null;
        }
        boolean z = true;
        if ((loadStatus != null && loadStatus.isSucceed()) || loadStatus == DCardLynxLayer.LoadStatus.LOADING_BIZ) {
            DCardVHDelegate dCardVHDelegate = (DCardVHDelegate) aLambdaS599S0200000_23.l1;
            C1011150cJK c1011150cJK = dcard.LIZIZ;
            Iterator<T> it = ((C1011150cJK) aLambdaS599S0200000_23.l0).LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C1011190cJO) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1011190cJO c1011190cJO = (C1011190cJO) next;
            if (c1011190cJO != null && (dCardLynxLayerLoaderConfig = c1011190cJO.LIZJ) != null) {
                map = dCardLynxLayerLoaderConfig.LIZLLL;
            }
            dCardVHDelegate.LJIIJJI(c1011150cJK, map);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(DCardVHDelegate dCardVHDelegate, C1011150cJK c1011150cJK, int i) {
        super(2);
        this.$t = i;
        this.l1 = dCardVHDelegate;
        this.l0 = c1011150cJK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        int i;
        C1019230cWM c1019230cWM;
        int iIntValue = ((Number) obj).intValue();
        InterfaceC1019240cWN sectionPageProvider = (InterfaceC1019240cWN) obj2;
        Intrinsics.checkNotNullParameter(sectionPageProvider, "sectionPageProvider");
        if (iIntValue == 0) {
            ((GridLayoutManager) aLambdaS599S0200000_23.l0).scrollToPositionWithOffset(0, 0);
        } else {
            ((GridLayoutManager) aLambdaS599S0200000_23.l0).scrollToPosition(iIntValue);
        }
        C1019210cWK c1019210cWK = ((InputSectionBoard) aLambdaS599S0200000_23.l1).a;
        if (c1019210cWK != null && (i = c1019210cWK.d) != iIntValue) {
            c1019210cWK.e.remove(Integer.valueOf(i));
            RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = c1019210cWK.a.findViewHolderForLayoutPosition(c1019210cWK.d);
            if ((viewHolderFindViewHolderForLayoutPosition instanceof C1019230cWM) && (c1019230cWM = (C1019230cWM) viewHolderFindViewHolderForLayoutPosition) != null) {
                c1019230cWM.h2(false);
            } else {
                int i2 = c1019210cWK.d;
                c1019210cWK.notifyItemChanged(i2, c1019210cWK.b.get(i2));
            }
            int i3 = c1019210cWK.d;
            if (i3 >= 0 && i3 < c1019210cWK.b.size()) {
                c1019210cWK.b.get(i3).LIZJ();
            }
            c1019210cWK.e.add(Integer.valueOf(iIntValue));
            c1019210cWK.notifyItemChanged(iIntValue, c1019210cWK.b.get(iIntValue));
            c1019210cWK.d = iIntValue;
            Function2<? super Integer, ? super AbstractC1019250cWO, Unit> function2 = c1019210cWK.c;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(iIntValue), c1019210cWK.b.get(c1019210cWK.d));
            }
            int i4 = c1019210cWK.d;
            if (i4 >= 0 && i4 < c1019210cWK.b.size()) {
                c1019210cWK.b.get(i4).LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS599S0200000_23(List list, List<C1023360cd1> list2, FTFeedRecommendBigCardProcessor fTFeedRecommendBigCardProcessor) {
        super(2);
        this.$t = fTFeedRecommendBigCardProcessor;
        this.l0 = list;
        this.l1 = list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS599S0200000_23 aLambdaS599S0200000_23, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List<Aweme> listV3 = ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().v3();
        Iterator<Aweme> it = listV3.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (listV3.isEmpty() && iIntValue != 0) {
            InsertResult insertResult = new InsertResult();
            insertResult.LIZ = -1;
            insertResult.LIZIZ = "feed_list_empty";
            return insertResult;
        }
        if (i2 != -1) {
            InsertResult insertResult2 = new InsertResult();
            insertResult2.LIZ = -2;
            insertResult2.LIZIZ = "have_same_aid_in_list";
            return insertResult2;
        }
        if ((!Intrinsics.areEqual(((DCardFeedComponent) aLambdaS599S0200000_23.l1).getEventType(), "homepage_hot") || !C01BN.LIZ()) && !C1011320cJb.LIZ) {
            String str = "insert_but_not_found";
            if (Intrinsics.areEqual(((DCardFeedComponent) aLambdaS599S0200000_23.l1).getEventType(), "homepage_hot")) {
                try {
                    InsertResult insertResultLJIIJJI = ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().LJIIJJI("poi_dcard", aweme, iIntValue);
                    if (insertResultLJIIJJI != null) {
                        Iterator<Aweme> it2 = ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().v3().iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (aweme != it2.next()) {
                                i3++;
                            } else if (i3 != -1) {
                                return insertResultLJIIJJI;
                            }
                        }
                        if (insertResultLJIIJJI.getStatusCode() != 0) {
                            return insertResultLJIIJJI;
                        }
                        insertResultLJIIJJI.LIZ = 1;
                        insertResultLJIIJJI.LIZIZ = "insert_but_not_found";
                        return insertResultLJIIJJI;
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.DCardFeedComponent$insertCompat$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e(((DCardFeedComponent) aLambdaS599S0200000_23.l1).j, "insert compat exception: " + th);
                    InsertResult insertResult3 = new InsertResult();
                    insertResult3.LIZ = 9;
                    insertResult3.LIZIZ = "exception: " + th;
                    return insertResult3;
                }
            }
            ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().LJIILL("poi_dcard", aweme, iIntValue);
            InsertResult insertResult4 = new InsertResult();
            Iterator<Aweme> it3 = ((InterfaceC1659530tB6) aLambdaS599S0200000_23.l0).feedDataContext().v3().iterator();
            int i4 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (aweme == it3.next()) {
                    if (i4 != -1) {
                        i = 1;
                    }
                } else {
                    i4++;
                }
            }
            insertResult4.LIZ = i ^ 1;
            if (i != 0) {
                str = "";
            }
            insertResult4.LIZIZ = str;
            return insertResult4;
        }
        InsertResult insertResult5 = new InsertResult();
        insertResult5.LIZ = -3;
        insertResult5.LIZIZ = "main_control";
        return insertResult5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS599S0200000_23(GridLayoutManager gridLayoutManager, InputSectionBoard inputSectionBoard, int i) {
        super(2);
        this.$t = i;
        this.l0 = gridLayoutManager;
        this.l1 = inputSectionBoard;
    }
}
