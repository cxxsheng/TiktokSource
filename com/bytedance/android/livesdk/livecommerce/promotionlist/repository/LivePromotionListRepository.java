package com.bytedance.android.livesdk.livecommerce.promotionlist.repository;

import X.C0E4G;
import X.C0NTU;
import X.C0OP6;
import X.C0OP7;
import X.C0OQ3;
import X.C0OQA;
import X.C0OT8;
import X.C0OV3;
import X.C0OV4;
import X.C0OV6;
import X.C0OWH;
import X.C0OY9;
import X.C0OYD;
import X.C1490130ols;
import X.C1AJV;
import X.C1AJW;
import X.C2335311GMs;
import X.C2344151Gig;
import X.C2344681GjX;
import X.C2344691GjY;
import X.C2345101GkD;
import X.C2345341Gkb;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345461Gkn;
import X.C2345471Gko;
import X.C2345511Gks;
import X.C2345571Gky;
import X.C2346211Gm0;
import X.C2575009wH;
import X.C2575209wJ;
import X.C622230OLy;
import X.C623230OPu;
import X.C625110OXa;
import X.C980220bVR;
import X.InterfaceC1902420zUr;
import X.InterfaceC19884712kM;
import X.InterfaceC2214391Bes;
import X.InterfaceC2345501Gkr;
import X.InterfaceC2345611Gl2;
import X.InterfaceC2346081Gln;
import X.InterfaceC2346091Glo;
import X.InterfaceC2346111Glq;
import X.InterfaceC2346121Glr;
import X.InterfaceC2346371GmG;
import X.InterfaceC2347081GnP;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryUniqueIndex;
import com.bytedance.android.livesdk.livecommerce.model.CategoryInfo;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ECV2LotteryInfoList;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model.LivePromotionListStreamOptConfig;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.ALambdaS107S1300000_51;
import kotlin.jvm.internal.ALambdaS135S0201000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS81S0301000_51;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS95S0201000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes48.dex */
public final class LivePromotionListRepository implements C0OV4, InterfaceC2345611Gl2, InterfaceC2346371GmG {
    public final Function0<C0OV6> LIZ;
    public final IDisposableScope LIZIZ;
    public final InterfaceC2214391Bes LIZJ;
    public C2345431Gkk LIZLLL;
    public C0OT8 LJ;
    public LivePromotionListProductRefreshHandler LJFF;
    public LiveData<PagedList<C2344691GjY>> LJI;
    public MutableLiveData LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final LivePromotionListLocalDataSource LJIIJ;
    public final LivePromotionListRemoteDataSource LJIIJJI;
    public Disposable LJIIL;
    public InterfaceC2345501Gkr LJIILIIL;
    public final C980220bVR LJIILJJIL;
    public InterfaceC2347081GnP LJIILL;
    public final List<InterfaceC2346081Gln> LJIILLIIL;
    public final InterfaceC2346121Glr LJIIZILJ;
    public final InterfaceC2346091Glo LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;

    public final PromotionCategory LJIILLIIL() {
        if (this.LJIJI) {
            return this.LJIIZILJ.LIZLLL();
        }
        return this.LJIIJ.LJIIIIZZ;
    }

    public final PromotionListController LJIJJ() {
        String str;
        C0OV6 c0ov6Invoke = this.LIZ.invoke();
        C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (c2345431Gkk != null) {
            str = c2345431Gkk.LIZJ;
        } else {
            str = null;
        }
        PromotionListController promotionListControllerLJJIJL = C2344151Gig.LIZJ(c0ov6Invoke, str).LJJIIJ().LJJIJL();
        if (!promotionListControllerLJJIJL.LJJI()) {
            return null;
        }
        return promotionListControllerLJJIJL;
    }

    public final void LJJIIJ() {
        C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (c2345431Gkk != null) {
            C2345431Gkk c2345431GkkLIZ = C2345431Gkk.LIZ(c2345431Gkk);
            c2345431GkkLIZ.LJIJI = "";
            this.LJIIJJI.LIZLLL(c2345431GkkLIZ, c2345431GkkLIZ.LJIILL, 1, true, this.LIZIZ, new ALambdaS987S0100000_51(this, 23), new ALambdaS845S0100000_14(this, 184));
        }
    }

    @Deprecated(message = "可以使用subCategoryRepo缓存当前tab", replaceWith = @ReplaceWith(expression = "subCategoryRepo.cacheCurrentSelectedTab()", imports = {}))
    public final void LJIILIIL() {
        InterfaceC2346111Glq interfaceC2346111Glq;
        String uniqueIndex;
        PagedList<C2344691GjY> value;
        C0OP6 c0op6;
        MutableLiveData mutableLiveData = this.LJII;
        if (mutableLiveData != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveData.getValue()) != null) {
            LivePromotionListLocalDataSource livePromotionListLocalDataSource = this.LJIIJ;
            PromotionCategory promotionCategory = livePromotionListLocalDataSource.LJIIIIZZ;
            ArrayList arrayList = null;
            if (promotionCategory == null || (uniqueIndex = promotionCategory.getUniqueIndex()) == null) {
                uniqueIndex = "";
            }
            LiveData<PagedList<C2344691GjY>> liveData = this.LJI;
            if (liveData != null && (value = liveData.getValue()) != null) {
                PagedList pagedListLJIJI = value.LJIJI();
                arrayList = new ArrayList();
                Iterator<T> it = pagedListLJIJI.iterator();
                while (it.hasNext()) {
                    C2344691GjY c2344691GjY = (C2344691GjY) it.next();
                    if (c2344691GjY != null && (c0op6 = c2344691GjY.LIZ) != null) {
                        arrayList.add(c0op6);
                    }
                }
            }
            livePromotionListLocalDataSource.LJIIIIZZ(uniqueIndex, arrayList, interfaceC2346111Glq.getStartPosition(), interfaceC2346111Glq.LIZIZ(), interfaceC2346111Glq.LIZJ(), interfaceC2346111Glq.LIZLLL());
        }
    }

    @Override // X.InterfaceC2346371GmG
    public final void LJI(CategoryRefreshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJIIZILJ.LIZ(message);
    }

    @Override // X.InterfaceC2346371GmG
    public final void LJIIJJI(C2575209wJ message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJIJ.LIZJ(message);
    }

    @Override // X.InterfaceC2345611Gl2
    public final void N6(C2344681GjX<PageListLoadStatus> wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.N6(wrapper);
        }
    }

    @Override // X.InterfaceC2345611Gl2
    public final void ye(List<? extends C0OP6> totalPromotions) {
        Intrinsics.checkNotNullParameter(totalPromotions, "totalPromotions");
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.ye(totalPromotions);
        }
    }

    @Override // X.C0OV4
    public final void LJIIL(C2575209wJ message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJIIIZ) {
            return;
        }
        Context contextLIZ = C625110OXa.LIZ();
        if (message.b >= C0OV3.LIZ(contextLIZ, "ec_product_list_refresh_timestamp")) {
            InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
            if (interfaceC2345501Gkr != null) {
                interfaceC2345501Gkr.nV(null, message.c);
            }
            C0OV3.LIZJ(message.b, contextLIZ, "ec_product_list_refresh_timestamp");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.01PG] */
    @Override // X.C0OV4
    public final void LIZ(ProductRefreshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJIIIZ) {
            return;
        }
        LivePromotionListProductRefreshHandler livePromotionListProductRefreshHandler = this.LJFF;
        if (livePromotionListProductRefreshHandler != null) {
            String strValueOf = String.valueOf(message.b);
            List<C0OP6> listLJIIJ = livePromotionListProductRefreshHandler.LIZLLL.LJIIJ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIJ) {
                if (Intrinsics.areEqual(((C0OP6) obj).getPromotionId(), strValueOf)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                livePromotionListProductRefreshHandler.LJ(message, arrayList, null, null);
            }
        }
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != 0) {
            final Long lValueOf = Long.valueOf(message.b);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Object(lValueOf) { // from class: X.01MT
                public final Long LIZ;

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    return (obj2 instanceof C01MT) && Intrinsics.areEqual(this.LIZ, ((C01MT) obj2).LIZ);
                }

                public final int hashCode() {
                    Long l = this.LIZ;
                    if (l == null) {
                        return 0;
                    }
                    return l.hashCode();
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveListProductInfo(promotionId=");
                    sb.append(this.LIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = lValueOf;
                }
            });
            interfaceC2345501Gkr.n40(new Object(listListOf) { // from class: X.01PG
                public final List<C01MT> LIZ;

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    return (obj2 instanceof C01PG) && Intrinsics.areEqual(this.LIZ, ((C01PG) obj2).LIZ);
                }

                public final int hashCode() {
                    List<C01MT> list = this.LIZ;
                    if (list == null) {
                        return 0;
                    }
                    return list.hashCode();
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveListOpenMessage(productInfo=");
                    sb.append(this.LIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = listListOf;
                }
            });
        }
    }

    @Override // X.C0OV4
    public final void LIZIZ(LiveMarketingMessage message) {
        Object string;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJIIIZ) {
            return;
        }
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
            if (message.b == 4) {
                C0OT8 c0ot8 = this.LJ;
                if (c0ot8 != null) {
                    c0ot8.LIZ(message, true);
                    return;
                }
                return;
            }
            Iterator<C0OP6> it = this.LJIIJ.LJIIJ().iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    break;
                }
                C0OP6 next = it.next();
                C0OP6 c0op6 = next;
                if (c0op6.getProductId().length() > 0) {
                    String productId = c0op6.getProductId();
                    List<Long> list = message.j;
                    if (list != null) {
                        string = Long.valueOf(((Number) CollectionsKt___CollectionsKt.first((List) list)).longValue()).toString();
                    }
                    if (Intrinsics.areEqual(productId, string)) {
                        string = next;
                        break;
                    }
                }
            }
            C0OP6 c0op62 = (C0OP6) string;
            if (c0op62 == null) {
                return;
            }
            LJIJ(c0op62.getPromotionId(), 44, false);
            return;
        }
        C0OT8 c0ot82 = this.LJ;
        if (c0ot82 == null) {
            return;
        }
        c0ot82.LIZ(message, false);
    }

    @Override // X.C0OV4
    public final void LIZLLL(C2575009wH message) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.b;
        boolean z3 = true;
        if (i != 1 && i != 2) {
            return;
        }
        PromotionListController promotionListControllerLJIJJ = LJIJJ();
        if (promotionListControllerLJIJJ != null) {
            Boolean boolLJLZ = promotionListControllerLJIJJ.LJLZ();
            if (message.b == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (Intrinsics.areEqual(boolLJLZ, Boolean.valueOf(z2))) {
                return;
            }
        }
        PromotionListController promotionListControllerLJIJJ2 = LJIJJ();
        if (promotionListControllerLJIJJ2 != null) {
            if (message.b == 1) {
                z = true;
            } else {
                z = false;
            }
            promotionListControllerLJIJJ2.LLIL(Boolean.valueOf(z));
        }
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            if (message.b != 1) {
                z3 = false;
            }
            String str = message.c;
            if (str == null) {
                str = "";
            }
            interfaceC2345501Gkr.fi0(str, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    @Override // X.C0OV4
    public final void LJIIIZ(CategoryRefreshMessage message) {
        ArrayList arrayList;
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJIIIZ) {
            return;
        }
        Context contextLIZ = C625110OXa.LIZ();
        if (message.c >= C0OV3.LIZ(contextLIZ, "ec_category_refresh_timestamp")) {
            List<CategoryInfo> list = message.b;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (CategoryInfo categoryInfo : list) {
                    PromotionCategory.Companion.getClass();
                    arrayList.add(C2345571Gky.LIZ(categoryInfo));
                }
            } else {
                arrayList = null;
            }
            PromotionListController promotionListControllerLJIJJ = LJIJJ();
            if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null) {
                livePromotionListCacheCenterLJJJI.LJIIIZ(message);
            }
            InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
            ArrayList arrayListEmptyList = arrayList;
            if (interfaceC2345501Gkr != null) {
                if (arrayList == null) {
                    arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC2345501Gkr.Xs0(message.d, arrayListEmptyList);
            }
            C0OV3.LIZJ(message.c, contextLIZ, "ec_category_refresh_timestamp");
        }
    }

    public final void LJIILJJIL(PromotionCategory newSelectedTab) {
        List<? extends C0OP6> listEmptyList;
        Intrinsics.checkNotNullParameter(newSelectedTab, "newSelectedTab");
        ArrayList arrayList = (ArrayList) this.LJIILLIIL;
        if (!arrayList.isEmpty()) {
            Function0<? extends List<? extends C0OP6>> function0 = this.LJIIJ.LIZJ;
            if (function0 == null || (listEmptyList = function0.invoke()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC2346081Gln) it.next()).LIZJ(listEmptyList);
            }
        }
        if (this.LJIJI) {
            this.LJIIZILJ.LJ(newSelectedTab);
            return;
        }
        LJIILIIL();
        this.LJIIJ.LIZIZ(newSelectedTab);
        C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (c2345431Gkk != null) {
            c2345431Gkk.LJIJI = newSelectedTab.getUniqueIndex();
        }
        LJJ(7, null);
    }

    @Override // X.C0OV4
    public final void LIZJ(ProductUpdateMessage message) {
        C0OT8 c0ot8;
        ArrayList arrayList;
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.LJIIIZ && (c0ot8 = this.LJ) != null) {
            Context contextLIZ = C625110OXa.LIZ();
            int i = message.c;
            ArrayList arrayList2 = null;
            if (i != 4) {
                if (i == 9 && message.i >= C0OV3.LIZ(contextLIZ, "ec_update_hot_atmosphere_timestamp")) {
                    List<Long> list = message.b;
                    if (list != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                        }
                    } else {
                        arrayList = null;
                    }
                    if (c0ot8.LIZIZ.LIZLLL(message.f6825m, message.n, message.b)) {
                        C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
                        C2335311GMs c2335311GMs = message.a;
                        if (c2335311GMs == null || (str = c2335311GMs.LIZ) == null) {
                            str = "NoValue";
                        }
                        c622230OLy.LIZJ("message_id", str);
                        c622230OLy.LIZJ("product_id", String.valueOf(message.b));
                        c622230OLy.LIZJ(Scene.SCENE_SERVICE, "promotion_list");
                        c622230OLy.LIZJ("use_new_message", "0");
                        c622230OLy.LIZJ("handled", ProfileManager.VERSION);
                        c622230OLy.LJII(null);
                        c0ot8.LIZ.invoke(arrayList, Boolean.TRUE, UpdateLocalViewType.HOT_ATMOSPHERE);
                    }
                    C0OV3.LIZJ(message.i, contextLIZ, "ec_update_hot_atmosphere_timestamp");
                    return;
                }
                return;
            }
            if (message.i >= C0OV3.LIZ(contextLIZ, "ec_update_commentary_video_timestamp")) {
                c0ot8.LIZIZ.LIZJ(message.k, message.b);
                List<Long> list2 = message.b;
                if (list2 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.valueOf(((Number) it2.next()).longValue()));
                    }
                }
                c0ot8.LIZ.invoke(arrayList2, Boolean.TRUE, UpdateLocalViewType.UPDATE_ALL);
                C0OV3.LIZJ(message.i, contextLIZ, "ec_update_commentary_video_timestamp");
            }
        }
    }

    @Override // X.InterfaceC2345611Gl2
    public final void Ba(int i, String str) {
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.Ba(i, str);
        }
    }

    @Override // X.InterfaceC2345611Gl2
    public final void LJII(List<ECPromotionInterationData> list, boolean z) {
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.kN0(list, z, false);
        }
    }

    @Override // X.InterfaceC2345611Gl2
    public final void P7(PageListLoadStatus status, boolean z) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.P7(status, z);
        }
    }

    @Override // X.C0OV4
    public final void LJFF(List list, boolean z) {
        InterfaceC2345501Gkr interfaceC2345501Gkr;
        if (!this.LJIIIZ || list == null) {
            return;
        }
        if ((!z || !ECLiveABUtils.INSTANCE.getENABLE_REQUEST_INTERACTION()) && (interfaceC2345501Gkr = this.LJIILIIL) != null) {
            interfaceC2345501Gkr.kN0(list, z, true);
        }
    }

    public final void LJJI(int i, List<String> list) {
        LivePromotionListProductRefreshHandler livePromotionListProductRefreshHandler = this.LJFF;
        if (livePromotionListProductRefreshHandler != null) {
            livePromotionListProductRefreshHandler.LJFF("/live/promotions/page/get/", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_scene", String.valueOf(i))), list, null, null);
        }
    }

    public final void LJJ(int i, Integer num) {
        InterfaceC2346111Glq interfaceC2346111Glq;
        if (num != null) {
            int iIntValue = num.intValue();
            C2345431Gkk c2345431Gkk = this.LIZLLL;
            if (c2345431Gkk != null) {
                c2345431Gkk.LJIJJ = iIntValue;
            }
        }
        C2345431Gkk c2345431Gkk2 = this.LIZLLL;
        if (c2345431Gkk2 != null) {
            c2345431Gkk2.LJIJ = i;
        }
        MutableLiveData mutableLiveData = this.LJII;
        if (mutableLiveData != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveData.getValue()) != null) {
            interfaceC2346111Glq.refresh();
        }
    }

    public final void LJJIFFI(int i, Function0<Unit> function0) {
        C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (c2345431Gkk != null) {
            C2345431Gkk c2345431GkkLIZ = C2345431Gkk.LIZ(c2345431Gkk);
            c2345431GkkLIZ.LJIJI = "";
            c2345431GkkLIZ.LJIJ = 1;
            this.LJIIJJI.LIZLLL(c2345431GkkLIZ, c2345431Gkk.LJIILL, 2, true, this.LIZIZ, new ALambdaS81S0301000_51(this, (LivePromotionListRepository) c2345431GkkLIZ, (C2345431Gkk) i, (int) function0, (Function0<Unit>) 1), AFLambdaS349S0000000_51.get$arr$(26));
        }
    }

    public final void LJJII(C0OP6 c0op6, List<String> list) {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        C2345421Gkj c2345421Gkj;
        Integer numValueOf;
        InterfaceC2346111Glq interfaceC2346111Glq;
        if (this.LJIJI) {
            this.LJIIZILJ.LJI();
        } else {
            LJIILIIL();
        }
        this.LJIIJ.LJIJ(c0op6, list, true);
        InterfaceC2345501Gkr interfaceC2345501Gkr = this.LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            MutableLiveData mutableLiveData = this.LJII;
            String promotionId = null;
            if (mutableLiveData != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveData.getValue()) != null) {
                numValueOf = Integer.valueOf(interfaceC2346111Glq.getStartPosition());
            } else {
                numValueOf = null;
            }
            LJJ(2, numValueOf);
            if (c0op6 != null) {
                promotionId = c0op6.getPromotionId();
            }
            interfaceC2345501Gkr.mk(promotionId, list);
        }
        PromotionListController promotionListControllerLJIJJ = LJIJJ();
        if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null && (c2345421Gkj = livePromotionListCacheCenterLJJJI.LJ) != null) {
            c2345421Gkj.LIZJ = c0op6;
        }
    }

    @Override // X.C0OV4
    public final void LJIIJ(LiveMarketingMessage message, boolean z) {
        ECV2LotteryInfoList eCV2LotteryInfoList;
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LJIIIZ) {
            return;
        }
        ArrayList arrayList = null;
        C0OP6 c0op6 = null;
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
            Iterator<C0OP6> it = this.LJIIJ.LJIIJ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0OP6 next = it.next();
                C0OP6 c0op62 = next;
                if (c0op62.getProductId().length() > 0) {
                    String productId = c0op62.getProductId();
                    List<Long> list = message.j;
                    if (list != null) {
                        string = Long.valueOf(((Number) CollectionsKt___CollectionsKt.first((List) list)).longValue()).toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(productId, string)) {
                        c0op6 = next;
                        break;
                    }
                }
            }
            C0OP6 c0op63 = c0op6;
            if (c0op63 != null) {
                LJIJ(c0op63.getPromotionId(), 45, true);
                return;
            }
            return;
        }
        C0OT8 c0ot8 = this.LJ;
        if (c0ot8 == null || (eCV2LotteryInfoList = message.g) == null) {
            return;
        }
        c0ot8.LIZIZ.LIZIZ(eCV2LotteryInfoList, z);
        List<Long> list2 = message.j;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((Number) it2.next()).longValue()));
            }
        }
        c0ot8.LIZ.invoke(arrayList, Boolean.TRUE, UpdateLocalViewType.UPDATE_ALL);
    }

    public final void LJIJ(final String promotionId, final int i, boolean z) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        if (z) {
            this.LJIILJJIL.LIZJ(promotionId, true, 0, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$getPromotionById$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJJI(i, CollectionsKt__CollectionsJVMKt.listOf(promotionId));
                    return Unit.INSTANCE;
                }
            });
        } else {
            LJJI(i, CollectionsKt__CollectionsJVMKt.listOf(promotionId));
        }
    }

    @Override // X.C0OV4
    public final void LJ(String str, String str2, Map<String, String> map) {
        String strTakeIfNotEmpty;
        if (!this.LJIIIZ) {
            return;
        }
        if (str != null) {
            strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        } else {
            strTakeIfNotEmpty = null;
        }
        if (strTakeIfNotEmpty != null) {
            C2345431Gkk c2345431Gkk = this.LIZLLL;
            if (c2345431Gkk != null) {
                this.LJIILJJIL.LIZJ("update_explain_promotion", true, 0, new ALambdaS107S1300000_51(this, (LivePromotionListRepository) c2345431Gkk, (C2345431Gkk) str2, (String) map, (Map<String, String>) 0));
                return;
            }
            return;
        }
        this.LJIILJJIL.LJ("update_explain_promotion");
        Disposable disposable = this.LJIIL;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        LJJII(null, null);
        Iterator it = ((ArrayList) this.LJIILLIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC2346081Gln) it.next()).LIZ();
        }
    }

    public LivePromotionListRepository(Function0<C0OV6> roomContextController, IDisposableScope disposableScope, InterfaceC2214391Bes repoMonitor) {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        boolean z;
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(repoMonitor, "repoMonitor");
        this.LIZ = roomContextController;
        this.LIZIZ = disposableScope;
        this.LIZJ = repoMonitor;
        C0OV6 c0ov6Invoke = roomContextController.invoke();
        PromotionListController promotionListControllerLJIJJ = LJIJJ();
        if (promotionListControllerLJIJJ != null) {
            livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI();
        } else {
            livePromotionListCacheCenterLJJJI = null;
        }
        LivePromotionListLocalDataSource livePromotionListLocalDataSource = new LivePromotionListLocalDataSource(c0ov6Invoke, livePromotionListCacheCenterLJJJI);
        this.LJIIJ = livePromotionListLocalDataSource;
        LivePromotionListRemoteDataSource livePromotionListRemoteDataSource = new LivePromotionListRemoteDataSource();
        this.LJIIJJI = livePromotionListRemoteDataSource;
        C980220bVR c980220bVR = new C980220bVR();
        this.LJIILJJIL = c980220bVR;
        this.LJIILLIIL = new ArrayList();
        C2345471Gko c2345471Gko = new C2345471Gko(livePromotionListLocalDataSource, new ALambdaS882S0100000_51(this, 103), new ALambdaS882S0100000_51(this, 104), disposableScope, livePromotionListRemoteDataSource, c980220bVR, this);
        this.LJIIZILJ = c2345471Gko.LIZ;
        this.LJIJ = c2345471Gko.LIZIZ;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        LivePromotionListStreamOptConfig ec_live_list_stream_opt = eCLiveABUtils.getEC_LIVE_LIST_STREAM_OPT();
        if (ec_live_list_stream_opt != null && ec_live_list_stream_opt.getEnableCategoryMsgOpt() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIJI = z;
        LivePromotionListStreamOptConfig ec_live_list_stream_opt2 = eCLiveABUtils.getEC_LIVE_LIST_STREAM_OPT();
        this.LJIJJ = ec_live_list_stream_opt2 != null && ec_live_list_stream_opt2.getEnableListRefreshMsgOpt() == 1;
    }

    public final C0E4G LJIILL(C2345431Gkk requestParam, InterfaceC2345501Gkr interfaceC2345501Gkr, C2346211Gm0 listStateProvider) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(listStateProvider, "listStateProvider");
        this.LIZLLL = requestParam;
        this.LJIILIIL = interfaceC2345501Gkr;
        this.LJIILL = listStateProvider;
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZIZ(requestParam.LJIILL);
        c0ntu.LIZIZ = requestParam.LJIILLIIL;
        c0ntu.LIZJ = 0;
        c0ntu.LIZLLL = false;
        C1AJW c1ajwLIZ = c0ntu.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
        C2345461Gkn c2345461Gkn = new C2345461Gkn(requestParam, this.LJIIJ, this.LJIIJJI, new ALambdaS877S0100000_46(this, 19), new ALambdaS882S0100000_51(this, 101), new ALambdaS882S0100000_51(this, 102), this.LIZIZ, this.LIZ.invoke());
        LivePromotionListLocalDataSource livePromotionListLocalDataSource = this.LJIIJ;
        this.LIZ.invoke();
        this.LJ = new C0OT8(livePromotionListLocalDataSource, new ALambdaS1033S0100000_51(this, 3));
        this.LJFF = new LivePromotionListProductRefreshHandler(requestParam, this.LJIIJ, this.LJIIJJI, new ALambdaS877S0100000_46(this, 18), new ALambdaS882S0100000_51(this, 100), new ALambdaS1033S0100000_51(this, 4), this.LIZIZ, this.LJIILLIIL);
        this.LJII = c2345461Gkn.LJIIIIZZ;
        LivePagedListBuilder livePagedListBuilder = new LivePagedListBuilder(c2345461Gkn, c1ajwLIZ);
        livePagedListBuilder.setInitialLoadKey(Integer.valueOf(requestParam.LJIJJ));
        livePagedListBuilder.LIZLLL = new C1AJV<C2344691GjY>() { // from class: X.1AJh
            @Override // X.C1AJV
            public final void LIZIZ(C2344691GjY itemAtFront) {
                Intrinsics.checkNotNullParameter(itemAtFront, "itemAtFront");
                InterfaceC2345501Gkr interfaceC2345501Gkr2 = this.LIZ.LJIILIIL;
                if (interfaceC2345501Gkr2 != null) {
                    interfaceC2345501Gkr2.uV();
                }
            }
        };
        LiveData<PagedList<C2344691GjY>> liveDataLIZ = livePagedListBuilder.LIZ();
        Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "build(...)");
        this.LJI = liveDataLIZ;
        LivePromotionListLocalDataSource livePromotionListLocalDataSource2 = this.LJIIJ;
        ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(liveDataLIZ, (LiveData<PagedList<C2344691GjY>>) 183);
        livePromotionListLocalDataSource2.getClass();
        livePromotionListLocalDataSource2.LIZJ = aLambdaS845S0100000_14;
        return new C0E4G(liveDataLIZ, new ALambdaS935S0100000_51(this, 90), new ALambdaS935S0100000_51(c2345461Gkn, 91));
    }

    public final void LJIJI(final int i, final List list, final Function0 function0) {
        List<? extends C0OP6> list2;
        final boolean ec_live_list_use_promotion_v2 = ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2();
        final C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (!list.isEmpty() && c2345431Gkk != null) {
            LivePromotionListLocalDataSource livePromotionListLocalDataSource = this.LJIIJ;
            String str = c2345431Gkk.LJIJI;
            if (str == null) {
                str = "";
            }
            C623230OPu c623230OPuLIZLLL = livePromotionListLocalDataSource.LIZLLL(str);
            if (c623230OPuLIZLLL != null && (list2 = c623230OPuLIZLLL.LIZ) != null && (!list2.isEmpty())) {
                function0.invoke();
                return;
            }
            LivePromotionListRemoteDataSource livePromotionListRemoteDataSource = this.LJIIJJI;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1490130ols((String) it.next(), null, null, 6));
            }
            Disposable disposableSubscribe = livePromotionListRemoteDataSource.LIZJ(null, c2345431Gkk, arrayList, null).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C0OQA, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$getPromotionByIdAndRefreshList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0OQA c0oqa) {
                    Map mapLIZIZ;
                    Collection collectionValues;
                    String uniqueIndex;
                    C0OQA c0oqa2 = c0oqa;
                    if (c0oqa2 != null && c0oqa2.statusCode == 0) {
                        if (ec_live_list_use_promotion_v2) {
                            mapLIZIZ = c0oqa2.LIZJ();
                        } else {
                            mapLIZIZ = c0oqa2.LIZIZ();
                        }
                        if (mapLIZIZ != null && (collectionValues = mapLIZIZ.values()) != null && (!collectionValues.isEmpty())) {
                            LivePromotionListLocalDataSource livePromotionListLocalDataSource2 = this.LJIIJ;
                            PromotionCategory promotionCategory = livePromotionListLocalDataSource2.LJIIIIZZ;
                            C2345431Gkk c2345431Gkk2 = c2345431Gkk;
                            Pair<List<C0OP6>, List<C0OQ3>> pairLJIIL = livePromotionListLocalDataSource2.LJIIL(c2345431Gkk2.LJIJI, c2345431Gkk2.LIZJ, C2345441Gkl.LIZ(c0oqa2), 0);
                            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) pairLJIIL.getFirst());
                            ArrayList arrayList2 = new ArrayList();
                            C0OP6 c0op6 = (C0OP6) CollectionsKt___CollectionsKt.firstOrNull(mutableList);
                            if (c0op6 != null && c0op6.isOnTopExplaining()) {
                                arrayList2.add(CollectionsKt___CollectionsKt.first(mutableList));
                                CollectionsKt__MutableCollectionsKt.removeFirstOrNull(mutableList);
                            }
                            List<String> list3 = list;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : list3) {
                                Iterator it2 = mutableList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next = it2.next();
                                        if (Intrinsics.areEqual(((C0OP6) next).getProductId(), obj)) {
                                            if (next != null) {
                                                arrayList3.add(next);
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList2.addAll(arrayList3);
                            LivePromotionListLocalDataSource livePromotionListLocalDataSource3 = this.LJIIJ;
                            if (promotionCategory == null || (uniqueIndex = promotionCategory.getUniqueIndex()) == null) {
                                uniqueIndex = "";
                            }
                            livePromotionListLocalDataSource3.LJIIIIZZ(uniqueIndex, arrayList2, 0, RangesKt___RangesKt.coerceAtLeast(arrayList2.size() - 1, 0), -1, pairLJIIL.getSecond());
                        } else {
                            this.N6(new C2344681GjX<>(i, PageListLoadStatus.InitializeEmpty, false));
                        }
                        function0.invoke();
                    } else {
                        function0.invoke();
                        this.N6(new C2344681GjX<>(i, PageListLoadStatus.InitializeError, false));
                    }
                    return Unit.INSTANCE;
                }
            }, 18), new AConsumerS138S0100000_51((Function1) new ALambdaS95S0201000_51(function0, (Function0<Unit>) this, (LivePromotionListRepository) i, 1), 18));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, this.LIZIZ);
        }
    }

    public final void LJIIZILJ(final String str, final String str2, final String str3, boolean z, final Function1<? super ECPromotionListTopData, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$getListInteraction$action$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                LivePromotionListRepository livePromotionListRepository = this.this$0;
                Disposable disposableSubscribe = livePromotionListRepository.LJIIJJI.LIZIZ(str, livePromotionListRepository.LIZ.invoke().LJJIIZI(), str2, str3).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS934S0100000_50(callback, (Function1<? super ECPromotionListTopData, Unit>) 50), 18), new AConsumerS138S0100000_51((Function1) AFLambdaS377S0000000_19.get$arr$(89), 18));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe, this.this$0.LIZIZ);
                return Unit.INSTANCE;
            }
        };
        if (z) {
            function0.invoke();
        } else {
            this.LJIILJJIL.LIZJ("update_product_list_interaction", true, 1, function0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c  */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC2345611Gl2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C2345431Gkk r20, X.C2345421Gkj r21, int r22, boolean r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository.LJIIIIZZ(X.1Gkk, X.1Gkj, int, boolean, java.lang.String):void");
    }

    public final void LJIL(final String str, final String str2, final String str3, final String str4, final boolean z, final String str5, C2345341Gkb c2345341Gkb) {
        this.LJIIJJI.getClass();
        final int iLIZ = C0OWH.LIZ(str3, str4);
        String str6 = C0OY9.LIZ;
        Observable observableLIZIZ = C0OY9.LIZIZ(C0OYD.LJIIIZ, new InterfaceC19884712kM<C2345101GkD>() { // from class: X.0OYG
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C2345101GkD> execute() {
                String str7;
                String str8;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                if (C624970OWm.LJII()) {
                    str7 = "author_open_id";
                } else {
                    str7 = "author_id";
                }
                filterNullArrayList.add(C19884912kO.LIZ(str7, str));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str4));
                if (z) {
                    str8 = ProfileManager.VERSION;
                } else {
                    str8 = "0";
                }
                filterNullArrayList.add(C19884912kO.LIZ("close_order_banner", str8));
                filterNullArrayList.add(C19884912kO.LIZ("entrance_info", str5));
                filterNullArrayList.add(C19884912kO.LIZ("height_percent", String.valueOf(iLIZ)));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJIIIZ, filterNullArrayList), C2345101GkD.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "queryLivePromotionListBanner(...)");
        Disposable disposableSubscribe = observableLIZIZ.observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, (LivePromotionListRepository) c2345341Gkb, (InterfaceC1902420zUr<C2345101GkD>) 7), 18), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(c2345341Gkb, (InterfaceC1902420zUr<C2345101GkD>) 92), 18));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LIZIZ);
    }

    public final boolean LJIJJLI(boolean z, int i, C2345431Gkk c2345431Gkk, C2345421Gkj c2345421Gkj, String str, int i2, int i3, boolean z2, boolean z3) {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        InterfaceC2345501Gkr interfaceC2345501Gkr;
        List<ECPromotionInterationData> interactionData;
        Pair<List<C0OP6>, List<C0OQ3>> pairLJIIL = this.LJIIJ.LJIIL(str, c2345431Gkk.LIZJ, c2345421Gkj, i2);
        List<C0OP6> first = pairLJIIL.getFirst();
        Iterator it = ((ArrayList) this.LJIILLIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC2346081Gln) it.next()).LIZIZ(pairLJIIL.getFirst(), pairLJIIL.getSecond());
        }
        this.LJIIJ.LJIIIIZZ(str, first, i2, (i2 + i3) - 1, c2345421Gkj.LJII, pairLJIIL.getSecond());
        if (z) {
            c2345431Gkk.LJIJJLI = z2;
            LJJ(i, Integer.valueOf(i2));
        }
        InterfaceC2345501Gkr interfaceC2345501Gkr2 = this.LJIILIIL;
        if (interfaceC2345501Gkr2 != null) {
            interfaceC2345501Gkr2.aX(c2345421Gkj.LJI);
        }
        PromotionCategory.Companion.getClass();
        if (C2345571Gky.LIZIZ(str) || z3) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (!eCLiveABUtils.getENABLE_REQUEST_INTERACTION() && (interfaceC2345501Gkr = this.LJIILIIL) != null) {
                ECPromotionListTopData eCPromotionListTopData = c2345421Gkj.LJIIJ;
                if (eCPromotionListTopData != null) {
                    interactionData = eCPromotionListTopData.getInteractionData(eCLiveABUtils.getEC_LIVE_LIST_USE_PROMOTION_V2());
                } else {
                    interactionData = null;
                }
                interfaceC2345501Gkr.kN0(interactionData, true, false);
            }
            if (i2 == 0 || z3) {
                PromotionListController promotionListControllerLJIJJ = LJIJJ();
                if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null) {
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    livePromotionListCacheCenterLJJJI.LJIIZILJ(c2345431Gkk, c2345421Gkj, SystemClock.elapsedRealtime());
                }
                if (c2345421Gkj.LJIIJJI == null && c2345421Gkj.LJIILJJIL == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJJIII(final int i, final Integer num, final String changedCategoryUniqueIndex, final boolean z, final int i2, final boolean z2, boolean z3, final boolean z4, final boolean z5, final Function0<Unit> function0) {
        String uniqueIndex;
        int i3;
        final boolean z6;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        PromotionListController promotionListControllerLJIJJ;
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        Intrinsics.checkNotNullParameter(changedCategoryUniqueIndex, "changedCategoryUniqueIndex");
        if (this.LJIJJ) {
            this.LJIJ.LIZIZ(i, num, changedCategoryUniqueIndex, z, i2, z2, z3, z5, null, function0);
            return;
        }
        if (z3) {
            this.LJIIJ.LIZJ();
        } else {
            this.LJIIJ.LJIIIZ(changedCategoryUniqueIndex);
            PromotionCategory.Companion.getClass();
            if (C2345571Gky.LIZIZ(changedCategoryUniqueIndex)) {
                this.LJIIJ.LJIIIZ(NativeCategoryUniqueIndex.JUST_SEARCH_TAB_UNIQUE_INDEX.getUniqueIndex());
            }
        }
        PromotionCategory.Companion.getClass();
        boolean z7 = true;
        if (C2345571Gky.LIZIZ(changedCategoryUniqueIndex) && i == 1 && (promotionListControllerLJIJJ = LJIJJ()) != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null) {
            livePromotionListCacheCenterLJJJI.LJIILIIL();
        }
        PromotionCategory promotionCategory = this.LJIIJ.LJIIIIZZ;
        if (promotionCategory == null || (uniqueIndex = promotionCategory.getUniqueIndex()) == null) {
            uniqueIndex = "";
        }
        if (C2345571Gky.LIZIZ(changedCategoryUniqueIndex) && C2345571Gky.LIZJ(uniqueIndex)) {
            PromotionCategory promotionCategory2 = this.LJIIJ.LJIIIIZZ;
            if (promotionCategory2 == null || (listEmptyList2 = promotionCategory2.getPromotionIds()) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            LJIJI(i, listEmptyList2, new ALambdaS135S0201000_51(this, (LivePromotionListRepository) i, (int) function0, (Function0<Unit>) 2));
        }
        final C2345431Gkk c2345431Gkk = this.LIZLLL;
        if (c2345431Gkk != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = c2345431Gkk.LJIILL;
            if (Intrinsics.areEqual(uniqueIndex, changedCategoryUniqueIndex)) {
                if (C2345571Gky.LIZJ(uniqueIndex)) {
                    PromotionCategory promotionCategory3 = this.LJIIJ.LJIIIIZZ;
                    if (promotionCategory3 == null || (listEmptyList = promotionCategory3.getPromotionIds()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LJIJI(i, listEmptyList, new ALambdaS135S0201000_51(this, (LivePromotionListRepository) i, (int) function0, (Function0<Unit>) 3));
                    return;
                }
                if (!z) {
                    this.LJIIJ.LJIIIIZZ(changedCategoryUniqueIndex, CollectionsKt__CollectionsKt.emptyList(), 0, intRef.element, -1, CollectionsKt__CollectionsKt.emptyList());
                    LJJ(1, null);
                    return;
                }
                final C2345431Gkk c2345431GkkLIZ = C2345431Gkk.LIZ(c2345431Gkk);
                c2345431GkkLIZ.LJIJI = changedCategoryUniqueIndex;
                c2345431GkkLIZ.LJIJ = i;
                int i4 = intRef.element;
                if (i4 != 0) {
                    i3 = (i2 / i4) * i4;
                } else {
                    i3 = 0;
                }
                final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
                int i5 = intRef.element;
                if (((iCoerceAtLeast + i5) - 1) - i2 < 10) {
                    intRef.element = i5 + 10;
                }
                if (z5 || (C2345571Gky.LIZIZ(c2345431GkkLIZ.LJIJI) && iCoerceAtLeast == 0)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                C980220bVR c980220bVR = this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update_product_list_");
                sb.append(changedCategoryUniqueIndex);
                String strRelease = StringBuilderCache.release(sb);
                if (i == 10) {
                    z7 = false;
                }
                final String str = uniqueIndex;
                c980220bVR.LIZJ(strRelease, z7, 0, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        int iIntValue;
                        LivePromotionListRemoteDataSource livePromotionListRemoteDataSource = this.this$0.LJIIJJI;
                        C2345431Gkk c2345431Gkk2 = c2345431GkkLIZ;
                        int i6 = iCoerceAtLeast;
                        int i7 = intRef.element;
                        Integer num2 = num;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 2;
                        }
                        Observable<C2345451Gkm> observableObserveOn = livePromotionListRemoteDataSource.LIZ(c2345431Gkk2, i6, i7, iIntValue, false, z6).observeOn(Schedulers.io());
                        final LivePromotionListRepository livePromotionListRepository = this.this$0;
                        final String str2 = str;
                        final int i8 = i;
                        final C2345431Gkk c2345431Gkk3 = c2345431Gkk;
                        final String str3 = changedCategoryUniqueIndex;
                        final int i9 = iCoerceAtLeast;
                        final Ref.IntRef intRef2 = intRef;
                        final boolean z8 = z2;
                        final boolean z9 = z5;
                        final boolean z10 = z4;
                        final Function0<Unit> function02 = function0;
                        final Integer num3 = num;
                        final int i10 = i2;
                        final boolean z11 = z;
                        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C2345451Gkm c2345451Gkm) {
                                String uniqueIndex2;
                                String str4;
                                String string;
                                C2345451Gkm c2345451Gkm2 = c2345451Gkm;
                                if (c2345451Gkm2.statusCode == 0) {
                                    String str5 = null;
                                    if (!c2345451Gkm2.LJJI()) {
                                        Intrinsics.checkNotNull(c2345451Gkm2);
                                        C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(c2345451Gkm2);
                                        LivePromotionListRepository livePromotionListRepository2 = livePromotionListRepository;
                                        String str6 = str2;
                                        PromotionCategory promotionCategory4 = livePromotionListRepository2.LJIIJ.LJIIIIZZ;
                                        if (promotionCategory4 != null) {
                                            uniqueIndex2 = promotionCategory4.getUniqueIndex();
                                        } else {
                                            uniqueIndex2 = null;
                                        }
                                        String str7 = "";
                                        if (uniqueIndex2 == null) {
                                            uniqueIndex2 = "";
                                        }
                                        boolean zLJIJJLI = livePromotionListRepository2.LJIJJLI(Intrinsics.areEqual(str6, uniqueIndex2), i8, c2345431Gkk3, c2345421GkjLIZIZ, str3, i9, intRef2.element, z8, z9);
                                        if (z10) {
                                            if (zLJIJJLI) {
                                                livePromotionListRepository.LJIIIIZZ(c2345431Gkk3, c2345421GkjLIZIZ, i8, true, null);
                                                Function0<Unit> function03 = function02;
                                                if (function03 != null) {
                                                    function03.invoke();
                                                }
                                            } else {
                                                livePromotionListRepository.LJJIFFI(i8, function02);
                                            }
                                        } else {
                                            Function0<Unit> function04 = function02;
                                            if (function04 != null) {
                                                function04.invoke();
                                            }
                                        }
                                        C2345431Gkk c2345431Gkk4 = livePromotionListRepository.LIZLLL;
                                        if (c2345431Gkk4 != null) {
                                            str4 = c2345431Gkk4.LIZJ;
                                            str5 = c2345431Gkk4.LJ;
                                        } else {
                                            str4 = null;
                                        }
                                        Action action = Action.SHOP_LIST_DATA_FROM;
                                        Pair[] pairArr = new Pair[1];
                                        Integer num4 = num3;
                                        if (num4 != null && (string = num4.toString()) != null) {
                                            str7 = string;
                                        }
                                        pairArr[0] = TuplesKt.to("data_from", str7);
                                        C2345511Gks.LIZ(str4, str5, action, MapsKt__MapsKt.mutableMapOf(pairArr));
                                    } else if (c2345451Gkm2.LJIIIIZZ() < 0 && i9 > 0 && i10 > 0) {
                                        livePromotionListRepository.LJJIII(i8, num3, str3, z11, 0, true, false, z10, false, function02);
                                    } else {
                                        c2345431Gkk3.LJIJJLI = true;
                                        livePromotionListRepository.LJJ(i8, null);
                                        InterfaceC2345501Gkr interfaceC2345501Gkr = livePromotionListRepository.LJIILIIL;
                                        if (interfaceC2345501Gkr != null) {
                                            interfaceC2345501Gkr.aX(c2345451Gkm2.LJIL());
                                        }
                                        if (z10) {
                                            livePromotionListRepository.LJJIFFI(i8, function02);
                                        } else {
                                            Function0<Unit> function05 = function02;
                                            if (function05 != null) {
                                                function05.invoke();
                                            }
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, 18), new AConsumerS138S0100000_51((Function1) AFLambdaS383S0000000_25.get$arr$(176), 18));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        DisposableScopeKt.addTo(disposableSubscribe, this.this$0.LIZIZ);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (!C2345571Gky.LIZIZ(changedCategoryUniqueIndex)) {
                return;
            }
            C980220bVR c980220bVR2 = this.LJIILJJIL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update_product_list_");
            sb2.append(changedCategoryUniqueIndex);
            c980220bVR2.LIZJ(StringBuilderCache.release(sb2), true, 0, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x006f  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        r19 = this;
                        r0 = r19
                        X.1Gkk r1 = r2
                        X.1Gkk r13 = X.C2345431Gkk.LIZ(r1)
                        java.lang.String r2 = r6
                        int r1 = r7
                        r13.LJIJI = r2
                        r13.LJIJ = r1
                        boolean r1 = r3
                        if (r1 != 0) goto L6f
                        X.1Gky r2 = com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory.Companion
                        java.lang.String r1 = r13.LJIJI
                        r2.getClass()
                        boolean r1 = X.C2345571Gky.LIZIZ(r1)
                        if (r1 != 0) goto L6f
                        r18 = 0
                    L23:
                        com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository r1 = r4
                        com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource r12 = r1.LJIIJJI
                        r14 = 0
                        kotlin.jvm.internal.Ref$IntRef r1 = r5
                        int r15 = r1.element
                        r16 = 2
                        r17 = r14
                        io.reactivex.Observable r2 = r12.LIZ(r13, r14, r15, r16, r17, r18)
                        io.reactivex.Scheduler r1 = io.reactivex.schedulers.Schedulers.io()
                        io.reactivex.Observable r3 = r2.observeOn(r1)
                        com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$3$1 r4 = new com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$3$1
                        com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository r5 = r4
                        int r6 = r7
                        X.1Gkk r7 = r2
                        java.lang.String r8 = r6
                        kotlin.jvm.internal.Ref$IntRef r9 = r5
                        boolean r10 = r8
                        boolean r11 = r3
                        boolean r12 = r9
                        kotlin.jvm.functions.Function0<kotlin.Unit> r14 = r10
                        java.lang.Integer r15 = r11
                        r4.<init>()
                        Y.AConsumerS138S0100000_51 r2 = new Y.AConsumerS138S0100000_51
                        r1 = 18
                        r2.<init>(r4, r1)
                        io.reactivex.disposables.Disposable r2 = r3.subscribe(r2)
                        java.lang.String r1 = "subscribe(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
                        com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository r0 = r4
                        com.bytedance.android.ec.core.async.IDisposableScope r0 = r0.LIZIZ
                        com.bytedance.android.ec.core.async.DisposableScopeKt.addTo(r2, r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L6f:
                        r18 = 1
                        goto L23
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository$updateProductList$2$3.invoke():java.lang.Object");
                }
            });
        }
    }
}
