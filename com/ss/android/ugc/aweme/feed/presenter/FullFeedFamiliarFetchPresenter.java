package com.ss.android.ugc.aweme.feed.presenter;

import X.AbstractC1023460cdB;
import X.C0XH9;
import X.C1009790cH8;
import X.C1023390cd4;
import X.C1023860cdp;
import X.C1023910cdu;
import X.C1024130ceG;
import X.C1024450cem;
import X.C1024940cfZ;
import X.C13Q2;
import X.C243800q9;
import X.C3257018a;
import X.C410370FwG;
import X.C454030HkU;
import X.C454070HkY;
import X.C700290RSe;
import X.C986103ma;
import X.InterfaceC1023420cd7;
import X.InterfaceC1023790cdi;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedRefreshParam;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public class FullFeedFamiliarFetchPresenter extends BaseListPresenter<FamiliarFeedModel> implements InterfaceC1023790cdi {
    public boolean a;
    public String b;
    public String c;
    public boolean d = true;

    public void LJJJJZI(FTFeedRefreshParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
    }

    public boolean LJJLIIIJILLIZJL() {
        return false;
    }

    public boolean LJJLIIJ(FTFeedRefreshParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        return false;
    }

    @Override // X.InterfaceC1023790cdi
    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public final boolean qn0() {
        return isLoading();
    }

    public final FamiliarFullFeedFragmentPanel LJJJLIIL() {
        K k = this.mView;
        if (k instanceof FamiliarFullFeedFragmentPanel) {
            return (FamiliarFullFeedFragmentPanel) k;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1023790cdi
    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public final boolean j30() {
        return ((AbstractC1023460cdB) getModel()).isHasMore();
    }

    public static boolean LJJJLL() {
        IPushApi iPushApiLIZ = C454070HkY.LIZ();
        C454030HkU dislikeBarData = iPushApiLIZ.getDislikeBarData();
        Intrinsics.checkNotNullExpressionValue(dislikeBarData, "getDislikeBarData(...)");
        iPushApiLIZ.removePushDislikeBarData();
        return dislikeBarData.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJLIIIJJI() {
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel == null) {
            return false;
        }
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) familiarFeedModel.mData;
        if (familiarFeedModel.LJJJJ() < C3257018a.LIZ) {
            FamiliarFeedModelUtils.INSTANCE.getClass();
            if (FamiliarFeedModelUtils.LIZLLL(familiarFeedModel, familiarFeedList)) {
                if (familiarFeedModel.LJJJJ() == 0) {
                    familiarFeedModel.LJLJI(familiarFeedModel.mListQueryType);
                }
                familiarFeedModel.LJJLJLI(familiarFeedModel.LJJJJ() + 1);
                super.sendRequest(4, new C1023860cdp(2, 0L, 0, familiarFeedModel.getItems(), null, null, 0, null, 0, null, Boolean.valueOf(LJJJLL()), null, false, null, null, 1044470));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        Integer numValueOf;
        C0XH9 c0xh9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            boolean zLJJLIIIJILLIZJL = ((BaseFamiliarModel) t2).LJJLIIIJILLIZJL();
            AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
            String toast = null;
            if (abstractC1023460cdB != null) {
                numValueOf = Integer.valueOf(abstractC1023460cdB.getListQueryType());
            } else {
                numValueOf = null;
            }
            if (LJJLIIIJJI()) {
                return;
            }
            FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
            if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
                familiarFullFeedFragmentPanelLJJJLIIL.b = this.a;
            }
            this.a = false;
            C1009790cH8.LIZ(false, true);
            FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
            if (familiarFeedModel != null) {
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        LJJLIIIJLLLLLLLZ(familiarFeedModel);
                    } else if (numValueOf.intValue() == 4) {
                        List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
                        LJJLJ(familiarFeedModel);
                        if (zLJJLIIIJILLIZJL && ((BaseFamiliarModel) this.mModel).LJJJJZI() == 1) {
                            if (listLJLLJ != null && !((ArrayList) listLJLLJ).isEmpty()) {
                                if (LJJLIIIIJ(familiarFeedModel)) {
                                    FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL2 = LJJJLIIL();
                                    if (familiarFullFeedFragmentPanelLJJJLIIL2 != null) {
                                        familiarFullFeedFragmentPanelLJJJLIIL2.Eu(listLJLLJ, familiarFeedModel.isHasMore());
                                    }
                                } else {
                                    C0XH9 c0xh92 = (C0XH9) this.mView;
                                    if (c0xh92 != null) {
                                        if (familiarFeedModel.isHasMore() && !familiarFeedModel.isNewDataEmpty()) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        c0xh92.onRefreshResult(listLJLLJ, z4);
                                    }
                                }
                            } else {
                                C0XH9 c0xh93 = (C0XH9) this.mView;
                                if (c0xh93 != null) {
                                    c0xh93.showLoadEmpty();
                                }
                            }
                        } else if (LJJLIIIIJ(familiarFeedModel)) {
                            FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL3 = LJJJLIIL();
                            if (familiarFullFeedFragmentPanelLJJJLIIL3 != null) {
                                if (familiarFeedModel.isHasMore() && !familiarFeedModel.isNewDataEmpty()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                familiarFullFeedFragmentPanelLJJJLIIL3.Eu(listLJLLJ, z2);
                            }
                        } else {
                            C0XH9 c0xh94 = (C0XH9) this.mView;
                            if (c0xh94 != null) {
                                if (familiarFeedModel.isHasMore() && !familiarFeedModel.isNewDataEmpty()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c0xh94.onLoadMoreResult(listLJLLJ, z);
                            }
                        }
                        String str = this.c;
                        if (familiarFeedModel.isHasMore() && !familiarFeedModel.isNewDataEmpty()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        C1023910cdu.LIZIZ(str, true, z3);
                        this.c = null;
                    } else if (numValueOf.intValue() == 2 && (c0xh9 = (C0XH9) this.mView) != null) {
                        c0xh9.onLoadLatestResult(familiarFeedModel.LJLLJ(), !familiarFeedModel.isNewDataEmpty());
                    }
                }
                if (zLJJLIIIJILLIZJL) {
                    familiarFeedModel.LJJLIL();
                }
                if (FTTolerateManager.LIZLLL(familiarFeedModel.getData()) && numValueOf != null && numValueOf.intValue() == 1) {
                    FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL4 = LJJJLIIL();
                    if (familiarFullFeedFragmentPanelLJJJLIIL4 != null) {
                        familiarFullFeedFragmentPanelLJJJLIIL4.zJ(C243800q9.LIZ);
                    }
                } else if (FTTolerateManager.LIZJ(familiarFeedModel.getData()) && numValueOf != null && numValueOf.intValue() == 1) {
                    FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL5 = LJJJLIIL();
                    if (familiarFullFeedFragmentPanelLJJJLIIL5 != null) {
                        DmtToast.makeNeutralToast(familiarFullFeedFragmentPanelLJJJLIIL5.getContext(), R.string.__res_0x7f116154).show();
                    }
                } else {
                    FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL6 = LJJJLIIL();
                    if (familiarFullFeedFragmentPanelLJJJLIIL6 != null) {
                        FamiliarFeedList data = familiarFeedModel.getData();
                        if (data != null) {
                            toast = data.getToast();
                        }
                        familiarFullFeedFragmentPanelLJJJLIIL6.zJ(toast);
                    }
                }
            }
            if (this.d) {
                LJJLIL("no_data_refresh_success");
                this.d = false;
                return;
            }
            return;
        }
        C986103ma.LIZ("FullFeedFamiliarFetchPresenter", "model 或 view 为空");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1023790cdi
    public final List<FamiliarFeed> H60(FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ((AbstractC1023460cdB) getModel()).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1023790cdi
    public final List<Aweme> ct(FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ArrayList arrayList = null;
        if (getModel() == 0) {
            return null;
        }
        List items = ((AbstractC1023460cdB) getModel()).getItems();
        if (items != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFlowFeed) it.next()).getAweme());
            }
        }
        return TypeIntrinsics.asMutableList(arrayList);
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public void deleteItemByUid(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items != null) {
            CollectionsKt__MutableCollectionsKt.removeAll(items, (Function1) new ALambdaS52S1000000_1(uid, 9));
        }
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#deleteItemByUid");
        }
    }

    @Override // X.C2244551CmQ
    public boolean sendRequest(Object... params) {
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        T t2 = this.mModel;
        if (t2 == 0 || C410370FwG.LIZ(((AbstractC1023460cdB) t2).getItems())) {
            LJJLIL("no_data_refresh_page");
        }
        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
        if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
            familiarFullFeedFragmentPanelLJJJLIIL.b = this.a;
        }
        Object obj = params[0];
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        C1023910cdu.LIZLLL(num);
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    public final boolean LJJLIIIIJ(FamiliarFeedModel familiarFeedModel) {
        boolean z;
        if ((!familiarFeedModel.LJJLIIIJ() || familiarFeedModel.LJJJJZ() != 4) && familiarFeedModel.LJJJJLL() != 4) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLoadMoreAfterCache: isAfterPreload = ");
        sb.append(familiarFeedModel.LJJLIIIJ());
        sb.append(", requestTypeAfterPreload = ");
        sb.append(familiarFeedModel.LJJJJZ());
        sb.append(", requestTypeAfterCache = ");
        sb.append(familiarFeedModel.LJJJJLL());
        sb.append(", res = ");
        sb.append(z);
        C986103ma.LIZ("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb));
        return z;
    }

    public final void LJJLIL(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter", "com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter", "reportNetEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LJJLJ(FamiliarFeedModel familiarFeedModel) {
        int size;
        Integer numValueOf;
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(familiarFeedModel, "<this>");
        try {
            int i = 0;
            if (C1024450cem.LIZIZ) {
                C700290RSe.LIZ("loadmore onSuccess: loadMoreFromTypeAdapter", "tryMobFamiliarFeedFirstLoadWhenLoadMore");
                C1024450cem.LIZIZ = false;
                return;
            }
            FamiliarFeedList data = familiarFeedModel.getData();
            if (data != null && (items2 = data.getItems()) != null) {
                size = items2.size();
            } else {
                size = 0;
            }
            List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
            FamiliarFeedList data2 = familiarFeedModel.getData();
            if (data2 != null && (items = data2.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
                i = 0;
                for (FamiliarFeed familiarFeed : items) {
                    Aweme aweme = familiarFeed.getAweme();
                    if (aweme != null && aweme.isFromFamiliarCache() == 0 && familiarFeed.LJJLJLI() && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("loadmore onSuccess: awemeCount = ");
            sb.append(size);
            sb.append(", newAwemeCount = ");
            sb.append(i);
            sb.append(", realAwemes = ");
            if (listLJLLJ == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((ArrayList) listLJLLJ).size());
            }
            sb.append(numValueOf);
            C700290RSe.LIZ(sb.toString(), "tryMobFamiliarFeedFirstLoadWhenLoadMore");
            C1024450cem.LIZLLL(size, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.ful7", "trmfamfefirlowhlomor", "java/lang/Throwable", ProfileManager.VERSION);
            C700290RSe.LIZ("exception = " + th, "tryMobFamiliarFeedFirstLoadWhenLoadMore");
        }
    }

    public static void LJJLJLI(FamiliarFeedModel familiarFeedModel) {
        int size;
        Integer numValueOf;
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(familiarFeedModel, "<this>");
        try {
            FamiliarFeedList data = familiarFeedModel.getData();
            int i = 0;
            if (data != null && (items2 = data.getItems()) != null) {
                size = items2.size();
            } else {
                size = 0;
            }
            List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
            if (size > 3) {
                FamiliarFeedList data2 = familiarFeedModel.getData();
                if (data2 != null && (items = data2.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
                    i = 0;
                    for (FamiliarFeed familiarFeed : items) {
                        Aweme aweme = familiarFeed.getAweme();
                        if (aweme != null && aweme.isFromFamiliarCache() == 0 && familiarFeed.LJJLJLI() && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("refresh onSuccess: awemeCount = ");
                sb.append(size);
                sb.append(", newAwemeCount = ");
                sb.append(i);
                sb.append(", realAwemes = ");
                if (listLJLLJ == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(((ArrayList) listLJLLJ).size());
                }
                sb.append(numValueOf);
                C700290RSe.LIZ(sb.toString(), "tryMobFamiliarFeedFirstLoadWhenRefresh");
                C1024450cem.LIZLLL(size, i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.ful7", "trmfamfefirlowhref", "java/lang/Throwable", ProfileManager.VERSION);
            C700290RSe.LIZ("exception = " + th, "tryMobFamiliarFeedFirstLoadWhenRefresh");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public boolean LJJJJLL(Object obj) {
        Iterator it;
        Long lValueOf;
        String aid;
        LiveRoomStruct liveRoomStruct;
        boolean z = false;
        if (obj instanceof Aweme) {
            List items = ((AbstractC1023460cdB) getModel()).getItems();
            if (items != null) {
                it = items.iterator();
            } else {
                it = null;
            }
            z = false;
            while (it != null && it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                Aweme aweme = (Aweme) obj;
                String aid2 = aweme.getAid();
                RoomFeedCellStruct roomStruct = familiarFeed.getRoomStruct();
                if (roomStruct != null && (liveRoomStruct = roomStruct.room) != null) {
                    lValueOf = Long.valueOf(liveRoomStruct.id);
                } else {
                    lValueOf = null;
                }
                if (!Intrinsics.areEqual(aid2, String.valueOf(lValueOf))) {
                    String aid3 = aweme.getAid();
                    Aweme aweme2 = familiarFeed.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid3, aid)) {
                    }
                }
                int iIndexOf = items.indexOf(familiarFeed);
                Iterator it2 = items.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((BaseFlowFeed) it2.next()).getFeedType() == 65297) {
                        if (i != -1 && i <= iIndexOf) {
                            iIndexOf--;
                        }
                    } else {
                        i++;
                    }
                }
                if (iIndexOf >= 0 && iIndexOf < items.size()) {
                    onItemDeleted(iIndexOf);
                }
                it.remove();
                z = true;
            }
        }
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#deleteItemObject");
        }
        return z;
    }

    public final void LJJLIIIJLLLLLLLZ(FamiliarFeedModel familiarFeedModel) {
        Boolean boolLJJJJJL;
        boolean zBooleanValue;
        Boolean boolLJJJJJL2;
        RelationService.INSTANCE.feedService().LJFF();
        LJJLJLI(familiarFeedModel);
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
        if (abstractC1023460cdB != null) {
            abstractC1023460cdB.getItems();
        }
        boolean zBooleanValue2 = false;
        if (familiarFeedModel.isDataEmpty()) {
            C0XH9 c0xh9 = (C0XH9) this.mView;
            if (c0xh9 != null) {
                c0xh9.showLoadEmpty();
            }
            String str = this.b;
            BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
            if (baseFamiliarModel != null && (boolLJJJJJL2 = baseFamiliarModel.LJJJJJL()) != null) {
                zBooleanValue = boolLJJJJJL2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C1024940cfZ.LIZJ(str, true, true, false, zBooleanValue);
            this.b = null;
            return;
        }
        final List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
        C0XH9 c0xh92 = (C0XH9) this.mView;
        if (c0xh92 != null) {
            c0xh92.onRefreshResult(listLJLLJ, familiarFeedModel.isHasMore());
        }
        if (((BaseFamiliarModel) this.mModel).LJJJLL()) {
            CrashlyticsWrapper.log("FullFeedFamiliarFetchPresenter", "do loadMore when preloadData = feed response = 1");
            AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
            if (abstractC1023460cdB2 != null) {
                super.sendRequest(4, new C1023860cdp(2, 0L, 0, abstractC1023460cdB2.getItems(), null, null, 0, null, 0, null, null, null, false, null, null, 1048566));
            }
            ((BaseFamiliarModel) this.mModel).LJLJJI(false);
        }
        EventBusWrapper.post(new Object(listLJLLJ) { // from class: X.01Lm
            public final List<Aweme> LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C360701Lm) && Intrinsics.areEqual(this.LIZ, ((C360701Lm) obj).LIZ);
            }

            public final int hashCode() {
                List<Aweme> list = this.LIZ;
                if (list == null) {
                    return 0;
                }
                return list.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnreadRefreshEvent(feedlist=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = listLJLLJ;
            }
        });
        String str2 = this.b;
        boolean z = !familiarFeedModel.isHasMore();
        boolean zLJJLIIIIJ = ((BaseFamiliarModel) this.mModel).LJJLIIIIJ();
        BaseFamiliarModel baseFamiliarModel2 = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel2 != null && (boolLJJJJJL = baseFamiliarModel2.LJJJJJL()) != null) {
            zBooleanValue2 = boolLJJJJJL.booleanValue();
        }
        C1024940cfZ.LIZJ(str2, true, z, zLJJLIIIIJ, zBooleanValue2);
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        FamiliarFeedList familiarFeedList;
        boolean zBooleanValue;
        Boolean boolLJJJJJL;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            boolean zLJJLIIIJILLIZJL = ((BaseFamiliarModel) t2).LJJLIIIJILLIZJL();
            FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
            if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
                familiarFullFeedFragmentPanelLJJJLIIL.b = this.a;
            }
            this.a = false;
            C1009790cH8.LIZ(false, true);
            FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
            LogPbBean logPb = null;
            if (familiarFeedModel != null) {
                int listQueryType = familiarFeedModel.getListQueryType();
                if (listQueryType != 1) {
                    if (listQueryType != 2) {
                        if (listQueryType == 4) {
                            if (zLJJLIIIJILLIZJL && ((BaseFamiliarModel) this.mModel).LJJJJZI() == 1) {
                                List<Aweme> listLJLLJ = familiarFeedModel.LJLLJ();
                                if (listLJLLJ != null && !((ArrayList) listLJLLJ).isEmpty()) {
                                    C0XH9 c0xh9 = (C0XH9) this.mView;
                                    if (c0xh9 != null) {
                                        c0xh9.onRefreshResult(listLJLLJ, familiarFeedModel.isHasMore());
                                    }
                                } else {
                                    C0XH9 c0xh92 = (C0XH9) this.mView;
                                    if (c0xh92 != null) {
                                        c0xh92.showLoadEmpty();
                                    }
                                }
                            } else {
                                C0XH9 c0xh93 = (C0XH9) this.mView;
                                if (c0xh93 != null) {
                                    c0xh93.showLoadMoreError(exc);
                                }
                            }
                            C1023910cdu.LIZIZ(this.c, false, true);
                            this.c = null;
                        }
                    } else {
                        C0XH9 c0xh94 = (C0XH9) this.mView;
                        if (c0xh94 != null) {
                            c0xh94.showLoadLatestError(exc);
                        }
                    }
                } else {
                    if (!C1023390cd4.LIZ) {
                        C0XH9 c0xh95 = (C0XH9) this.mView;
                        if (c0xh95 != null) {
                            c0xh95.showLoadError(exc);
                        }
                    } else {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FullFeedFamiliarFetchPresenter$addTolerateData$1(exc, familiarFeedModel, this, null), 3, null);
                    }
                    String str = this.b;
                    BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
                    if (baseFamiliarModel != null && (boolLJJJJJL = baseFamiliarModel.LJJJJJL()) != null) {
                        zBooleanValue = boolLJJJJJL.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    C1024940cfZ.LIZJ(str, false, true, false, zBooleanValue);
                    this.b = null;
                }
                if (zLJJLIIIJILLIZJL) {
                    familiarFeedModel.LJJLIL();
                }
            }
            Integer numValueOf = Integer.valueOf(((AbstractC1023460cdB) this.mModel).getListQueryType());
            T t3 = this.mModel;
            if (t3 != 0 && (familiarFeedList = (FamiliarFeedList) t3.getData()) != null) {
                logPb = familiarFeedList.getLogPb();
            }
            C1023910cdu.LIZJ(numValueOf, logPb, exc);
        }
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除")
    public void zF(int i, Aweme aweme) {
        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
        if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
            familiarFullFeedFragmentPanelLJJJLIIL.deleteAwemeAtPosNew(i, aweme);
        }
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public boolean Nf0(String str, FTFeedCRUDScene scene) {
        boolean zLJLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        FamiliarFeedModel familiarFeedModel = (FamiliarFeedModel) this.mModel;
        if (familiarFeedModel != null) {
            zLJLL = familiarFeedModel.LJLL(str);
        } else {
            zLJLL = false;
        }
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#deleteItemByAid");
        }
        return zLJLL;
    }

    public final void LJJLIIIJLJLI(int i, List list) {
        if (this.mView != 0) {
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                ((C0XH9) this.mView).showLoadEmpty();
                return;
            }
            FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = LJJJLIIL();
            if (familiarFullFeedFragmentPanelLJJJLIIL == null || list == null) {
                return;
            }
            try {
                familiarFullFeedFragmentPanelLJJJLIIL.mAdapter.setData(list);
                familiarFullFeedFragmentPanelLJJJLIIL.mAdapter.notifyDataSetChanged();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fam7", "oitu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public void LJJLI(int i, List list) {
        List<Aweme> listLJLLJ;
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items == null) {
            items = new ArrayList();
        }
        if (i < 0 || i > items.size() || list == null) {
            return;
        }
        items.addAll(i, list);
        ((AbstractC1023460cdB) this.mModel).setItems(items);
        ((BaseFamiliarModel) this.mModel).LJJLIIJ("FullFeedFamiliarFetchPresenter#insertItemList");
        if (((AbstractC1023460cdB) getModel()).isDataEmpty()) {
            listLJLLJ = null;
        } else {
            listLJLLJ = ((FamiliarFeedModel) this.mModel).LJLLJ();
        }
        LJJLIIIJLJLI(i, listLJLLJ);
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public boolean LJJJLZIJ(Object obj, int i) {
        Integer numValueOf;
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items == null) {
            items = new ArrayList();
        }
        if (i >= 0 && i <= items.size()) {
            List items2 = ((AbstractC1023460cdB) this.mModel).getItems();
            Integer numValueOf2 = null;
            if (items2 != null) {
                numValueOf = Integer.valueOf(items2.size());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bean.FamiliarFeed");
            items.add(i, obj);
            ((AbstractC1023460cdB) this.mModel).setItems(items);
            List items3 = ((AbstractC1023460cdB) this.mModel).getItems();
            if (items3 != null) {
                numValueOf2 = Integer.valueOf(items3.size());
            }
            ((BaseFamiliarModel) this.mModel).LJJLIIJ("FullFeedFamiliarFetchPresenter#insertItem");
            if (this.mView != 0) {
                if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                    ((C0XH9) this.mView).showLoadEmpty();
                } else {
                    onItemInserted(((FamiliarFeedModel) this.mModel).LJLLJ(), i);
                    if (PlayerSettingCenter.isSendSelectedWhenAddInEmptyList() && numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 1) {
                        K k = this.mView;
                        Intrinsics.checkNotNull(k, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.IFamiliarPanel");
                        final InterfaceC1023420cd7 interfaceC1023420cd7 = (InterfaceC1023420cd7) k;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cd8
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC1023420cd7.fK0();
                            }
                        });
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void LJJLIIIJ(FamiliarFeedStashType type, List list) {
        FamiliarFeedModel familiarFeedModel;
        C0XH9 c0xh9;
        String aid;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStashList, list.size: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(type);
        CrashlyticsWrapper.log("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb));
        if (list == null || list.isEmpty() || (familiarFeedModel = (FamiliarFeedModel) this.mModel) == null) {
            return;
        }
        if (type == FamiliarFeedStashType.CACHE) {
            List<FamiliarFeed> items = familiarFeedModel.getItems();
            if (items != null && !items.isEmpty()) {
                return;
            }
            C1024130ceG c1024130ceG = C1024130ceG.h;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    arrayList.add(aid);
                }
            }
            c1024130ceG.getClass();
            C1024130ceG.i = arrayList;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AwemeService.LJIJI().LLIIIZ(((BaseFlowFeed) it2.next()).getAweme());
        }
        FamiliarFeedCollectionTypeAdapterFactory.c = 4;
        familiarFeedModel.setItems(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#loadPreloadData");
        }
        C0XH9 c0xh92 = (C0XH9) this.mView;
        if (c0xh92 != null) {
            c0xh92.onRefreshResult(familiarFeedModel.LJLLJ(), familiarFeedModel.isHasMore());
        }
        if (familiarFeedModel.isLoading() && type == FamiliarFeedStashType.CACHE && (c0xh9 = (C0XH9) this.mView) != null) {
            c0xh9.showLoading();
        }
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public void rN(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(aweme);
        familiarFeed.setFeedType(i2);
        LJJJLZIJ(familiarFeed, i);
    }

    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    public boolean gt0(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(aweme);
        familiarFeed.setFeedType(i2);
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items == null || items.isEmpty() || i < 0 || i >= items.size()) {
            return false;
        }
        items.set(i, familiarFeed);
        ((AbstractC1023460cdB) this.mModel).setItems(items);
        ((BaseFamiliarModel) this.mModel).LJJLIIJ("FullFeedFamiliarFetchPresenter#replaceItem");
        onItemInserted(((FamiliarFeedModel) this.mModel).LJLLJ(), i);
        return true;
    }
}
