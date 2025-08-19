package kotlin.jvm.internal;

import X.AbstractC1320090kLc;
import X.C0G29;
import X.C1298410jme;
import X.C1305130jxU;
import X.C1311870k8M;
import X.C1320140kLh;
import X.C1389190m94;
import X.C635802Th;
import X.InterfaceC1319930kLM;
import X.InterfaceC1348060l4j;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.timelock.config.TeenContentPreferenceLynxSettings;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotConfigNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotInitNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNormalVideoNode;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import com.ss.android.ugc.aweme.shortvideo.payment.TrialTimeType;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenterV2;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public class ALambdaS129S0101000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSpotConfigNode hotSpotConfigNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSpotConfigNode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSpotHiddenVideoNode hotSpotHiddenVideoNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSpotHiddenVideoNode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSpotNode hotSpotNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSpotNode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(MixPlaybackViewModel mixPlaybackViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = mixPlaybackViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(TrendsDetailAwemeViewModel trendsDetailAwemeViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = trendsDetailAwemeViewModel;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        HotSearchNode hotSearchNode = (HotSearchNode) aLambdaS129S0101000_28.l0;
        Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> function3 = hotSearchNode.LJIIIIZZ;
        if (function3 != null) {
            Intrinsics.checkNotNull(th);
            function3.invoke(hotSearchNode, th, Integer.valueOf(aLambdaS129S0101000_28.i1));
        }
        th.getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        final HotSpotConfigNode hotSpotConfigNode = (HotSpotConfigNode) aLambdaS129S0101000_28.l0;
        InterfaceC1319930kLM interfaceC1319930kLM = hotSpotConfigNode.LJIIL;
        if (interfaceC1319930kLM != null) {
            String str = hotSpotConfigNode.LJIILIIL;
            String str2 = hotSpotConfigNode.LJIILJJIL;
            int i = hotSpotConfigNode.LIZ.LIZIZ;
            final int i2 = aLambdaS129S0101000_28.i1;
            interfaceC1319930kLM.LJIIIZ(str, str2, i, new Function4<List<? extends Aweme>, Boolean, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotConfigNode$tryToLoadData$disposable$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Aweme> list, Boolean bool, Integer num, Integer num2) {
                    List<? extends Aweme> list2 = list;
                    boolean zBooleanValue = bool.booleanValue();
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    HotSpotConfigNode hotSpotConfigNode2 = hotSpotConfigNode;
                    C1320140kLh c1320140kLh = hotSpotConfigNode2.LIZ;
                    c1320140kLh.LIZ = zBooleanValue;
                    c1320140kLh.LIZIZ = iIntValue;
                    hotSpotConfigNode2.LIZLLL = iIntValue2;
                    String str3 = hotSpotConfigNode2.LJIILIIL;
                    if (str3 == null) {
                        str3 = "";
                    }
                    List listLIZ = C0G29.LIZ(list2, str3, null, null);
                    HotSpotConfigNode hotSpotConfigNode3 = hotSpotConfigNode;
                    Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = hotSpotConfigNode3.LJII;
                    if (function4 != null) {
                        function4.invoke(hotSpotConfigNode3, listLIZ, Integer.valueOf(i2), null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        HotSpotHiddenVideoNode hotSpotHiddenVideoNode = (HotSpotHiddenVideoNode) aLambdaS129S0101000_28.l0;
        Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> function3 = hotSpotHiddenVideoNode.LJIIIIZZ;
        if (function3 != null) {
            Intrinsics.checkNotNull(th);
            function3.invoke(hotSpotHiddenVideoNode, th, Integer.valueOf(aLambdaS129S0101000_28.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        HotSpotInitNode hotSpotInitNode = (HotSpotInitNode) aLambdaS129S0101000_28.l0;
        Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> function3 = hotSpotInitNode.LJIIIIZZ;
        if (function3 != null) {
            Intrinsics.checkNotNull(th);
            function3.invoke(hotSpotInitNode, th, Integer.valueOf(aLambdaS129S0101000_28.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        HotSpotNode hotSpotNode = (HotSpotNode) aLambdaS129S0101000_28.l0;
        Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> function3 = hotSpotNode.LJIIIIZZ;
        if (function3 != null) {
            Intrinsics.checkNotNull(th);
            function3.invoke(hotSpotNode, th, Integer.valueOf(aLambdaS129S0101000_28.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        if (((Boolean) obj).booleanValue() && aLambdaS129S0101000_28.i1 == 2) {
            String str = (String) TeenContentPreferenceLynxSettings.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://lynxview/?surl=");
            sb.append(str);
            sb.append("&dynamic=3&use_gecko_first=1&hide_nav_bar=1&should_full_screen=1&block_back_press=1");
            SmartRouter.buildRoute((Context) aLambdaS129S0101000_28.l0, StringBuilderCache.release(sb)).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        StickerPropDetailState setState = (StickerPropDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.shareEnable, setState.shareClickedEvent, setState.stickerMakerEntranceClickedEvent, setState.favoriteClickedEvent, setState.favoriteStateChangedEvent, new JediPairEvent<>(TuplesKt.to(Integer.valueOf(aLambdaS129S0101000_28.i1), (NewFaceStickerBean) aLambdaS129S0101000_28.l0)), setState.currentProfilePortraitData, setState.multiPortraitDataList, setState.customButtonClickedEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1311870k8M c1311870k8M = (C1311870k8M) aLambdaS129S0101000_28.l0;
        int i = aLambdaS129S0101000_28.i1;
        c1311870k8M.e.setValue(Boolean.FALSE);
        int i2 = -2;
        if (i == 1) {
            MutableLiveData<Integer> mutableLiveData = c1311870k8M.f;
            if (c1311870k8M.d != 1) {
                i2 = -3;
            }
            mutableLiveData.setValue(i2);
        } else {
            c1311870k8M.g.setValue(-2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        BatchDetailList batchDetailList;
        try {
            batchDetailList = DetailFeedServiceImpl.LIZ().queryBatchAweme(((HotSpotNormalVideoNode) aLambdaS129S0101000_28.l0).LJIILJJIL, "", "", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.fop.hot.HotSpotNormalVideoNode$tryToLoadData$disposable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            batchDetailList = new BatchDetailList();
            batchDetailList.setItems(CollectionsKt__CollectionsKt.emptyList());
        }
        ((HotSpotNormalVideoNode) aLambdaS129S0101000_28.l0).LIZ.LIZ = false;
        List<Aweme> items = batchDetailList.getItems();
        LogPbBean logPbBean = batchDetailList.getLogPbBean();
        HotSpotNormalVideoNode hotSpotNormalVideoNode = (HotSpotNormalVideoNode) aLambdaS129S0101000_28.l0;
        List listLIZ = C0G29.LIZ(items, hotSpotNormalVideoNode.LJIIL, hotSpotNormalVideoNode.LJIILIIL, logPbBean);
        HotSpotNormalVideoNode hotSpotNormalVideoNode2 = (HotSpotNormalVideoNode) aLambdaS129S0101000_28.l0;
        Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = hotSpotNormalVideoNode2.LJII;
        if (function4 != null) {
            function4.invoke(hotSpotNormalVideoNode2, listLIZ, Integer.valueOf(aLambdaS129S0101000_28.i1), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        if (((MixPlaybackViewModel) aLambdaS129S0101000_28.l0).c.getValue() == null) {
            ((MixPlaybackViewModel) aLambdaS129S0101000_28.l0).c.setValue(4);
        }
        MixPlaybackViewModel mixPlaybackViewModel = (MixPlaybackViewModel) aLambdaS129S0101000_28.l0;
        mixPlaybackViewModel.h = false;
        ArrayList<C1298410jme> arrayList = mixPlaybackViewModel.e;
        if (arrayList != null) {
            int i = aLambdaS129S0101000_28.i1;
            Iterator<C1298410jme> it = arrayList.iterator();
            while (it.hasNext()) {
                C1298410jme next = it.next();
                if (i != 0) {
                    if (i == 2) {
                        next.LIZJ();
                    }
                } else {
                    next.LIZ();
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response error, logPb:");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log("MixPlaybackViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS129S0101000_28 r1, java.lang.Object r2) {
        /*
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r0 = r1.l0
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.get()
            X.0l4j r0 = (X.InterfaceC1348060l4j) r0
            if (r0 == 0) goto L13
            r0.onFail()
        L13:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r2
            java.lang.String r0 = r2.getErrorMsg()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L33
            java.lang.String r1 = r2.getErrorMsg()
        L27:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            com.bytedance.common.utility.UIUtils.displayToast(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            int r1 = r1.i1
            r0 = 1
            if (r1 != r0) goto L49
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131826056(0x7f111588, float:1.9284986E38)
            java.lang.String r1 = r1.getString(r0)
            goto L27
        L49:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131824545(0x7f110fa1, float:1.928192E38)
            java.lang.String r1 = r1.getString(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS129S0101000_28.invoke$8(kotlin.jvm.internal.ALambdaS129S0101000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        int i;
        NoticeResponse it = (NoticeResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1311870k8M c1311870k8M = (C1311870k8M) aLambdaS129S0101000_28.l0;
        int i2 = aLambdaS129S0101000_28.i1;
        c1311870k8M.e.setValue(Boolean.FALSE);
        long j = it.maxTime;
        long j2 = it.minTime;
        c1311870k8M.a = j;
        c1311870k8M.b = j2;
        c1311870k8M.c = it.hasMore;
        if (i2 == 1) {
            c1311870k8M.Yk1(it.items);
            MutableLiveData<C1305130jxU<BaseNotice>> mutableLiveData = c1311870k8M.h;
            List arrayList = it.items;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            mutableLiveData.setValue(new C1305130jxU<>(0, arrayList, (Integer) null, 12));
        } else {
            List<BaseNotice> list = it.items;
            MutableLiveData<Integer> mutableLiveData2 = c1311870k8M.g;
            if (list != null && (!list.isEmpty()) && c1311870k8M.c) {
                i = 0;
            } else {
                i = -1;
            }
            mutableLiveData2.setValue(i);
            List<BaseNotice> listAl1 = c1311870k8M.al1();
            List<BaseNotice> list2 = it.items;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAl1, 10));
            Iterator<T> it2 = listAl1.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((BaseNotice) it2.next()).getNid());
            }
            HashSet hashSet = new HashSet(arrayList2);
            if (list2 != null) {
                for (BaseNotice baseNotice : list2) {
                    if (!hashSet.contains(baseNotice.getNid())) {
                        listAl1.add(baseNotice);
                    }
                }
            }
            c1311870k8M.h.setValue(new C1305130jxU<>(5, Integer.valueOf(listAl1.size()), Integer.valueOf(listAl1.size() - hashSet.size()), listAl1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        int i = aLambdaS129S0101000_28.i1;
        if (i != 0) {
            if (i == 1) {
                C635802Th.LIZ(((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().h, Long.valueOf(jLongValue));
            }
        } else {
            C635802Th.LIZ(((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().g, Long.valueOf(jLongValue));
        }
        C635802Th.LIZ(((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().k, Long.valueOf(jLongValue));
        Long value = ((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().h.getValue();
        long jLongValue2 = 0;
        if (value != null) {
            long jLongValue3 = value.longValue();
            Long value2 = ((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().g.getValue();
            if (value2 != null) {
                jLongValue2 = value2.longValue();
            }
            jLongValue2 = jLongValue3 - jLongValue2;
        }
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(Math.abs(jLongValue2), 1000L);
        C635802Th.LIZ(((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).LLJJL().i, Long.valueOf(jCoerceAtLeast));
        C635802Th.LIZ(((C1389190m94) ((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).a.getValue()).p, Integer.valueOf((int) jCoerceAtLeast));
        ((C1389190m94) ((PreviewTimeConfigPresenterV2) aLambdaS129S0101000_28.l0).a.getValue()).al1(TrialTimeType.CUSTOM);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS129S0101000_28 aLambdaS129S0101000_28, Object obj) {
        boolean z;
        int size;
        TrendsAwemeList trendsAwemeList = (TrendsAwemeList) obj;
        TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = (TrendsDetailAwemeViewModel) aLambdaS129S0101000_28.l0;
        int i = aLambdaS129S0101000_28.i1;
        Intrinsics.checkNotNull(trendsAwemeList);
        trendsDetailAwemeViewModel.i++;
        TrendsAwemeList value = trendsDetailAwemeViewModel.e.getValue();
        if (value == null) {
            value = new TrendsAwemeList();
        }
        if (CollectionUtils.isEmpty(trendsAwemeList.getItems()) && !trendsAwemeList.isHasMore()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (i != 1) {
                if (i == 4) {
                    List<FlashMobItem> items = value.getItems();
                    if (items != null && !items.isEmpty()) {
                        size = items.size();
                        List<FlashMobItem> items2 = trendsAwemeList.getItems();
                        if (items2 != null) {
                            for (FlashMobItem flashMobItem : items2) {
                                String strZk1 = TrendsDetailAwemeViewModel.Zk1(flashMobItem);
                                if (!trendsDetailAwemeViewModel.d.contains(strZk1)) {
                                    trendsDetailAwemeViewModel.d.add(strZk1);
                                    items.add(flashMobItem);
                                }
                            }
                        }
                    } else {
                        value.setItems(trendsAwemeList.getItems());
                    }
                }
            } else {
                List<FlashMobItem> items3 = trendsAwemeList.getItems();
                if (items3 != null) {
                    value.setItems(items3);
                }
                value.setLogPb(trendsAwemeList.getLogPb());
                List<FlashMobItem> items4 = trendsAwemeList.getItems();
                if (items4 != null) {
                    Iterator<T> it = items4.iterator();
                    while (it.hasNext()) {
                        trendsDetailAwemeViewModel.d.add(TrendsDetailAwemeViewModel.Zk1((FlashMobItem) it.next()));
                    }
                }
            }
            size = 0;
        } else {
            size = 0;
        }
        value.setCursor(trendsAwemeList.getCursor());
        value.setHasMore(trendsAwemeList.getHasMore());
        trendsDetailAwemeViewModel.e.setValue(value);
        if (i != 1) {
            if (i == 4) {
                if (value.isHasMore()) {
                    trendsDetailAwemeViewModel.f.setValue(TrendsDetailNetworkState.HasMore);
                } else {
                    trendsDetailAwemeViewModel.f.setValue(TrendsDetailNetworkState.NoMore);
                }
            }
        } else {
            trendsDetailAwemeViewModel.bl1(new ALambdaS912S0100000_28(value, 628));
            if ((value.isHasMore() || !CollectionUtils.isEmpty(value.getItems())) && value.isHasMore()) {
                trendsDetailAwemeViewModel.f.setValue(TrendsDetailNetworkState.HasMore);
                trendsDetailAwemeViewModel.cl1(true);
            } else {
                trendsDetailAwemeViewModel.f.setValue(TrendsDetailNetworkState.NoMore);
            }
        }
        try {
            trendsDetailAwemeViewModel.al1(i, trendsAwemeList, value, size);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.vie5.tre13", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(int i, PreviewTimeConfigPresenterV2 previewTimeConfigPresenterV2, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = previewTimeConfigPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(int i, NewFaceStickerBean newFaceStickerBean, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = newFaceStickerBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(C1311870k8M c1311870k8M, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1311870k8M;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0101000_28(WeakReference weakReference, WeakReference<InterfaceC1348060l4j> weakReference2, int i) {
        super(1);
        this.$t = i;
        this.l0 = weakReference;
        this.i1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSearchNode hotSearchNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSearchNode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSpotNormalVideoNode hotSpotNormalVideoNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSpotNormalVideoNode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0101000_28(HotSpotInitNode hotSpotInitNode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hotSpotInitNode;
        this.i1 = i;
    }
}
