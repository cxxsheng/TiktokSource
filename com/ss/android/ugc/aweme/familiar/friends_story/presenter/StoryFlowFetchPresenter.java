package com.ss.android.ugc.aweme.familiar.friends_story.presenter;

import X.AbstractC1023460cdB;
import X.C0XH9;
import X.C1009790cH8;
import X.C1023700cdZ;
import X.C1023910cdu;
import X.C1024130ceG;
import X.C1024940cfZ;
import X.C410370FwG;
import X.InterfaceC1023510cdG;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.familiar.friends_story.util.StoryFlowFilter;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFlowFetchPresenter extends FullFeedFamiliarFetchPresenter {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 352));

    public final InterfaceC1023510cdG LJJLL() {
        return (InterfaceC1023510cdG) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zBooleanValue;
        Boolean boolLJJJJJL;
        boolean zBooleanValue2;
        Boolean boolLJJJJJL2;
        boolean zLJJLIIIJILLIZJL = ((BaseFamiliarModel) this.mModel).LJJLIIIJILLIZJL();
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            Integer numValueOf = Integer.valueOf(((AbstractC1023460cdB) t2).getListQueryType());
            if (LJJLIIIJJI()) {
                return;
            }
            LJJLL().Sn(this.a);
            this.a = false;
            C1009790cH8.LIZ(false, true);
            BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
            if (baseFamiliarModel != null) {
                String toast = null;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        T mModel = this.mModel;
                        Intrinsics.checkNotNullExpressionValue(mModel, "mModel");
                        FullFeedFamiliarFetchPresenter.LJJLJLI((FamiliarFeedModel) mModel);
                        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
                        if (abstractC1023460cdB != null) {
                            abstractC1023460cdB.getItems();
                        }
                        if (((BaseFamiliarModel) this.mModel).LJJLIIIJJI()) {
                            C0XH9 c0xh9 = (C0XH9) this.mView;
                            if (c0xh9 != null) {
                                c0xh9.showLoadEmpty();
                            }
                            String str = this.b;
                            BaseFamiliarModel baseFamiliarModel2 = (BaseFamiliarModel) this.mModel;
                            if (baseFamiliarModel2 != null && (boolLJJJJJL2 = baseFamiliarModel2.LJJJJJL()) != null) {
                                zBooleanValue2 = boolLJJJJJL2.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            C1024940cfZ.LIZJ(str, true, true, false, zBooleanValue2);
                            this.b = null;
                        } else {
                            C0XH9 c0xh92 = (C0XH9) this.mView;
                            if (c0xh92 != null) {
                                c0xh92.onRefreshResult(((AbstractC1023460cdB) this.mModel).getItems(), ((AbstractC1023460cdB) this.mModel).isHasMore());
                            }
                            String str2 = this.b;
                            boolean z5 = !((AbstractC1023460cdB) this.mModel).isHasMore();
                            boolean zLJJLIIIIJ = ((BaseFamiliarModel) this.mModel).LJJLIIIIJ();
                            BaseFamiliarModel baseFamiliarModel3 = (BaseFamiliarModel) this.mModel;
                            if (baseFamiliarModel3 != null && (boolLJJJJJL = baseFamiliarModel3.LJJJJJL()) != null) {
                                zBooleanValue = boolLJJJJJL.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            C1024940cfZ.LIZJ(str2, true, z5, zLJJLIIIIJ, zBooleanValue);
                            this.b = null;
                        }
                    } else if (numValueOf.intValue() == 4) {
                        List<FamiliarFeed> items = ((AbstractC1023460cdB) getModel()).getItems();
                        T mModel2 = this.mModel;
                        Intrinsics.checkNotNullExpressionValue(mModel2, "mModel");
                        FullFeedFamiliarFetchPresenter.LJJLJ((FamiliarFeedModel) mModel2);
                        if (((BaseFamiliarModel) this.mModel).LJJLIIIJILLIZJL() && ((BaseFamiliarModel) this.mModel).LJJJJZI() == 1) {
                            if (items != null && !items.isEmpty()) {
                                if (((BaseFamiliarModel) this.mModel).LJJLIIIJ() && ((BaseFamiliarModel) this.mModel).LJJJJZ() == 4) {
                                    LJJLL().Eu(items, ((AbstractC1023460cdB) this.mModel).isHasMore());
                                } else {
                                    C0XH9 c0xh93 = (C0XH9) this.mView;
                                    if (c0xh93 != null) {
                                        if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        c0xh93.onRefreshResult(items, z4);
                                    }
                                }
                            } else {
                                C0XH9 c0xh94 = (C0XH9) this.mView;
                                if (c0xh94 != null) {
                                    c0xh94.showLoadEmpty();
                                }
                            }
                        } else if (items != null && !items.isEmpty()) {
                            if (((BaseFamiliarModel) this.mModel).LJJLIIIJ() && ((BaseFamiliarModel) this.mModel).LJJJJZ() == 4) {
                                InterfaceC1023510cdG interfaceC1023510cdGLJJLL = LJJLL();
                                if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                interfaceC1023510cdGLJJLL.Eu(items, z2);
                            } else {
                                C0XH9 c0xh95 = (C0XH9) this.mView;
                                if (c0xh95 != null) {
                                    if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c0xh95.onLoadMoreResult(items, z);
                                }
                            }
                        } else {
                            C0XH9 c0xh96 = (C0XH9) this.mView;
                            if (c0xh96 != null) {
                                c0xh96.showLoadEmpty();
                            }
                        }
                        String str3 = this.c;
                        if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        C1023910cdu.LIZIZ(str3, true, z3);
                        this.c = null;
                    } else if (numValueOf.intValue() == 2) {
                        List items2 = ((AbstractC1023460cdB) getModel()).getItems();
                        C0XH9 c0xh97 = (C0XH9) this.mView;
                        if (c0xh97 != null) {
                            c0xh97.onLoadLatestResult(items2, !baseFamiliarModel.isNewDataEmpty());
                        }
                    }
                }
                if (zLJJLIIIJILLIZJL) {
                    baseFamiliarModel.LJJLIL();
                }
                InterfaceC1023510cdG interfaceC1023510cdGLJJLL2 = LJJLL();
                FamiliarFeedList data = baseFamiliarModel.getData();
                if (data != null) {
                    toast = data.getToast();
                }
                interfaceC1023510cdGLJJLL2.zJ(toast);
            }
            if (this.d) {
                LJJLIL("no_data_refresh_success");
                this.d = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        T t2 = this.mModel;
        if (t2 == 0 || C410370FwG.LIZ(((AbstractC1023460cdB) t2).getItems())) {
            LJJLIL("no_data_refresh_page");
        }
        LJJLL().Sn(this.a);
        Object obj = params[0];
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        C1023910cdu.LIZLLL(num);
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final boolean LJJJJLL(Object obj) {
        Aweme aweme;
        Iterator it;
        Long lValueOf;
        String aid;
        LiveRoomStruct liveRoomStruct;
        BaseFlowFeed baseFlowFeed;
        if ((obj instanceof FamiliarFeed) && (baseFlowFeed = (BaseFlowFeed) obj) != null) {
            aweme = baseFlowFeed.getAweme();
        } else {
            aweme = null;
        }
        if (aweme == null) {
            return false;
        }
        List items = ((AbstractC1023460cdB) getModel()).getItems();
        boolean zLJJLIIIJJI = ((BaseFamiliarModel) this.mModel).LJJLIIIJJI();
        if (items != null) {
            it = items.iterator();
        } else {
            it = null;
        }
        boolean z = false;
        while (it != null && it.hasNext()) {
            FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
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
            if (iIndexOf >= 0 && iIndexOf < items.size()) {
                onItemDeleted(iIndexOf);
            }
            it.remove();
            z = true;
        }
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#deleteItemObject");
        }
        if (((BaseFamiliarModel) this.mModel).LJJLIIIJJI() && !zLJJLIIIJJI) {
            LJJLL().d40(false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItem, aid: ");
        String aid4 = aweme.getAid();
        if (aid4 == null) {
            aid4 = "null";
        }
        sb.append(aid4);
        sb.append(" deleteResult: ");
        sb.append(z);
        C1023700cdZ.LIZ("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    public final void deleteItemByUid(String uid) {
        String authorUid;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        boolean zLJJLIIIJJI = ((BaseFamiliarModel) this.mModel).LJJLIIIJJI();
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj;
                Aweme aweme = baseFlowFeed.getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (Intrinsics.areEqual(authorUid, uid) && !RelationService.INSTANCE.isRecUserBigCard(baseFlowFeed.getAweme())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((FamiliarFeedModel) this.mModel).deleteItem((FamiliarFeed) it.next());
            }
        }
        if (((BaseFamiliarModel) this.mModel).LJJLIIIJJI() && !zLJJLIIIJJI) {
            LJJLL().d40(false);
        }
        BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel != null) {
            baseFamiliarModel.LJJLIIJ("FullFeedFamiliarFetchPresenter#deleteItemByUid");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        FamiliarFeedList familiarFeedList;
        boolean zBooleanValue;
        Boolean boolLJJJJJL;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            boolean zLJJLIIIJILLIZJL = ((BaseFamiliarModel) t2).LJJLIIIJILLIZJL();
            LJJLL().Sn(this.a);
            this.a = false;
            C1009790cH8.LIZ(false, true);
            BaseFamiliarModel baseFamiliarModel = (BaseFamiliarModel) this.mModel;
            LogPbBean logPb = null;
            if (baseFamiliarModel != null) {
                int listQueryType = baseFamiliarModel.getListQueryType();
                if (listQueryType != 1) {
                    if (listQueryType != 2) {
                        if (listQueryType == 4) {
                            if (zLJJLIIIJILLIZJL && ((BaseFamiliarModel) this.mModel).LJJJJZI() == 1) {
                                List items = ((AbstractC1023460cdB) getModel()).getItems();
                                if (items != null && !items.isEmpty()) {
                                    C0XH9 c0xh9 = (C0XH9) this.mView;
                                    if (c0xh9 != null) {
                                        c0xh9.onRefreshResult(items, baseFamiliarModel.isHasMore());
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
                    C0XH9 c0xh95 = (C0XH9) this.mView;
                    if (c0xh95 != null) {
                        c0xh95.showLoadError(exc);
                    }
                    String str = this.b;
                    BaseFamiliarModel baseFamiliarModel2 = (BaseFamiliarModel) this.mModel;
                    if (baseFamiliarModel2 != null && (boolLJJJJJL = baseFamiliarModel2.LJJJJJL()) != null) {
                        zBooleanValue = boolLJJJJJL.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    C1024940cfZ.LIZJ(str, false, true, false, zBooleanValue);
                    this.b = null;
                }
                if (zLJJLIIIJILLIZJL) {
                    baseFamiliarModel.LJJLIL();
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

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter, X.InterfaceC1023790cdi
    public final boolean Nf0(String str, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zLJJLIIIJJI = ((BaseFamiliarModel) this.mModel).LJJLIIIJJI();
        boolean zNf0 = super.Nf0(str, scene);
        if (((BaseFamiliarModel) this.mModel).LJJLIIIJJI() && !zLJJLIIIJJI) {
            LJJLL().d40(false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByAid, aid: ");
        sb.append(str);
        sb.append(" deleteResult: ");
        sb.append(zNf0);
        C1023700cdZ.LIZ("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb));
        return zNf0;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final void LJJLIIIJ(FamiliarFeedStashType type, List list) {
        BaseFamiliarModel baseFamiliarModel;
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
        if (list == null || list.isEmpty() || (baseFamiliarModel = (BaseFamiliarModel) this.mModel) == null) {
            return;
        }
        if (type == FamiliarFeedStashType.CACHE) {
            if (!baseFamiliarModel.LJJLIIIJJI()) {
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
        List listLIZ = StoryFlowFilter.LIZ(list);
        Iterator it2 = ((ArrayList) listLIZ).iterator();
        while (it2.hasNext()) {
            AwemeService.LJIJI().LLIIIZ(((BaseFlowFeed) it2.next()).getAweme());
        }
        baseFamiliarModel.setItems(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ));
        BaseFamiliarModel baseFamiliarModel2 = (BaseFamiliarModel) this.mModel;
        if (baseFamiliarModel2 != null) {
            baseFamiliarModel2.LJJLIIJ("FullFeedFamiliarFetchPresenter#loadPreloadData");
        }
        if (type == FamiliarFeedStashType.CACHE && (c0xh9 = (C0XH9) this.mView) != null) {
            c0xh9.onRefreshResult(baseFamiliarModel.getItems(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter
    public final boolean LJJJLZIJ(Object obj, int i) {
        boolean z;
        String aid;
        String aid2;
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (items == null) {
            items = new ArrayList();
        }
        int i2 = 0;
        if (i < 0 || i > items.size() || !(obj instanceof FamiliarFeed)) {
            return false;
        }
        Lazy lazy = StoryFlowFilter.LIZ;
        FamiliarFeed feed = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(feed, "feed");
        Iterator it = ((List) StoryFlowFilter.LIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((IStoryHolderFactory) it.next()).LIZIZ(feed)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertItem, can't show item ");
            Aweme aweme = feed.getAweme();
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            sb.append(aid2);
            C1023700cdZ.LIZ("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb));
            return false;
        }
        boolean zLJJLIIIJJI = ((BaseFamiliarModel) this.mModel).LJJLIIIJJI();
        int size = items.size();
        for (int i3 = i; i3 < size && ((FamiliarFeed) items.get(i3)).l < feed.l; i3++) {
            i2++;
        }
        int i4 = i2 + i;
        items.add(i4, obj);
        if (((AbstractC1023460cdB) this.mModel).getItems() != null && !zLJJLIIIJJI) {
            ((BaseFamiliarModel) this.mModel).LJJLIIJ("FullFeedFamiliarFetchPresenter#insertItem");
            if (this.mView != 0) {
                if (((BaseFamiliarModel) this.mModel).LJJLIIIJJI()) {
                    ((C0XH9) this.mView).showLoadEmpty();
                } else {
                    onItemInserted(((AbstractC1023460cdB) this.mModel).getItems(), i4);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("insertItem, position: ");
            sb2.append(i);
            sb2.append(" aid: ");
            Aweme aweme2 = feed.getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "null";
            }
            sb2.append(aid);
            C1023700cdZ.LIZ("FullFeedFamiliarFetchPresenter", StringBuilderCache.release(sb2));
            return true;
        }
        ((AbstractC1023460cdB) this.mModel).setItems(items);
        K k = this.mView;
        if (k != 0) {
            ((C0XH9) k).onRefreshResult(((AbstractC1023460cdB) this.mModel).getItems(), ((AbstractC1023460cdB) this.mModel).isHasMore());
        }
        return true;
    }
}
