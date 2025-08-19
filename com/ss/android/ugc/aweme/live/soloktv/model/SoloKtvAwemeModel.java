package com.ss.android.ugc.aweme.live.soloktv.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C10W6;
import X.C1332130kf2;
import X.C1332140kf3;
import X.C1332150kf4;
import X.C1332160kf5;
import X.C21629519e6;
import X.C410200Fvz;
import Y.ACallableS13S1100000_22;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SoloKtvAwemeModel extends AbstractC1023460cdB<Aweme, C1332160kf5> {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public long f;

    public SoloKtvAwemeModel() {
        this(0);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<C1332130kf2> listLIZ;
        C1332150kf4 c1332150kf4LIZ;
        C1332160kf5 c1332160kf5 = (C1332160kf5) this.mData;
        if (c1332160kf5 != null && (c1332150kf4LIZ = c1332160kf5.LIZ()) != null) {
            listLIZ = c1332150kf4LIZ.LIZ();
        } else {
            listLIZ = null;
        }
        return LJIIJJI(listLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        C1332150kf4 c1332150kf4LIZ;
        C1332160kf5 c1332160kf5 = (C1332160kf5) this.mData;
        if (c1332160kf5 == null || (c1332150kf4LIZ = c1332160kf5.LIZ()) == null || !c1332150kf4LIZ.LIZIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        C1332160kf5 c1332160kf5;
        C1332150kf4 c1332150kf4LIZ;
        T t2 = this.mData;
        if (t2 == 0 || ((c1332160kf5 = (C1332160kf5) t2) != null && (c1332150kf4LIZ = c1332160kf5.LIZ()) != null && !c1332150kf4LIZ.LIZIZ() && CollectionUtils.isEmpty(getItems()))) {
            return true;
        }
        return false;
    }

    public /* synthetic */ SoloKtvAwemeModel(int i) {
        this(null, null, null, null, null);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!C10W6.LJIIIZ()) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS13S1100000_22(this, str, 4), 0);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!C10W6.LJIIIZ()) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS13S1100000_22(this, str, 4), 0);
        }
    }

    public static List LJIIJJI(List list) {
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1332130kf2 c1332130kf2 = (C1332130kf2) it.next();
                try {
                    Gson gson = GsonHelper.get();
                    C1332140kf3 c1332140kf3LIZ = c1332130kf2.LIZ();
                    if (c1332140kf3LIZ != null) {
                        strLIZ = c1332140kf3LIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    Aweme aweme = (Aweme) gson.fromJson(strLIZ, Aweme.class);
                    if (aweme != null) {
                        arrayList.add(aweme);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.mo.sol7", "feite3awstr5", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        C1332150kf4 c1332150kf4LIZ;
        List<C1332130kf2> listLIZ;
        C1332150kf4 c1332150kf4LIZ2;
        List<C1332130kf2> listLIZ2;
        C1332160kf5 c1332160kf5 = (C1332160kf5) this.mData;
        if (c1332160kf5 != null && (c1332150kf4LIZ2 = c1332160kf5.LIZ()) != null && (listLIZ2 = c1332150kf4LIZ2.LIZ()) != null) {
            listLIZ2.clear();
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), it.next());
                C1332160kf5 c1332160kf52 = (C1332160kf5) this.mData;
                if (c1332160kf52 != null && (c1332150kf4LIZ = c1332160kf52.LIZ()) != null && (listLIZ = c1332150kf4LIZ.LIZ()) != null) {
                    listLIZ.add(new C1332130kf2(new C1332140kf3(json)));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(C1332160kf5 c1332160kf5) {
        List<C1332130kf2> listLIZ;
        List<C1332130kf2> listLIZ2;
        boolean z;
        C1332150kf4 c1332150kf4LIZ;
        C1332150kf4 c1332150kf4LIZ2;
        List<C1332130kf2> listLIZ3;
        List<C1332130kf2> listLIZ4;
        C1332150kf4 c1332150kf4LIZ3;
        List<C1332130kf2> listLIZ5;
        C1332150kf4 c1332150kf4LIZ4;
        List<C1332130kf2> listLIZ6;
        C1332150kf4 c1332150kf4LIZ5;
        C1332150kf4 c1332150kf4LIZ6;
        C1332150kf4 c1332150kf4LIZ7;
        C1332150kf4 c1332150kf4LIZ8;
        C1332150kf4 c1332150kf4LIZ9;
        C1332150kf4 c1332150kf4LIZ10;
        C1332150kf4 c1332150kf4LIZ11;
        List<C1332130kf2> listLIZ7;
        C1332150kf4 c1332150kf4LIZ12;
        List<C1332130kf2> listLIZ8;
        C1332150kf4 c1332150kf4LIZ13;
        C1332150kf4 c1332150kf4LIZ14;
        C1332150kf4 c1332150kf4LIZ15;
        C1332160kf5 c1332160kf52 = (C1332160kf5) this.mData;
        Integer numValueOf = null;
        listLIZ = null;
        List<C1332130kf2> listLIZ9 = null;
        numValueOf = null;
        numValueOf = null;
        if (c1332160kf52 != null && (c1332150kf4LIZ15 = c1332160kf52.LIZ()) != null) {
            listLIZ = c1332150kf4LIZ15.LIZ();
        } else {
            listLIZ = null;
        }
        List listLJIIJJI = LJIIJJI(listLIZ);
        if (c1332160kf5 != 0 && (c1332150kf4LIZ14 = c1332160kf5.LIZ()) != null) {
            listLIZ2 = c1332150kf4LIZ14.LIZ();
        } else {
            listLIZ2 = null;
        }
        List listLJIIJJI2 = LJIIJJI(listLIZ2);
        boolean z2 = true;
        if (c1332160kf5 == 0 || (CollectionUtils.isEmpty(listLJIIJJI2) && (c1332150kf4LIZ13 = c1332160kf5.LIZ()) != null && !c1332150kf4LIZ13.LIZIZ())) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            ArrayList arrayList = (ArrayList) listLJIIJJI2;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ((Aweme) arrayList.get(i));
                if (awemeLLIIIZ != null) {
                    awemeLLIIIZ.setIsTop(((Aweme) arrayList.get(i)).getIsTop());
                    arrayList.set(i, awemeLLIIIZ);
                }
            }
            if (c1332160kf5 != 0 && (c1332150kf4LIZ12 = c1332160kf5.LIZ()) != null && (listLIZ8 = c1332150kf4LIZ12.LIZ()) != null) {
                listLIZ8.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), it.next());
                if (c1332160kf5 != 0 && (c1332150kf4LIZ11 = c1332160kf5.LIZ()) != null && (listLIZ7 = c1332150kf4LIZ11.LIZ()) != null) {
                    listLIZ7.add(new C1332130kf2(new C1332140kf3(json)));
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    C1332160kf5 c1332160kf53 = (C1332160kf5) this.mData;
                    if (c1332160kf53 != null && (c1332150kf4LIZ10 = c1332160kf53.LIZ()) != null) {
                        listLIZ4 = c1332150kf4LIZ10.LIZ();
                    } else {
                        listLIZ4 = null;
                    }
                    if (CollectionUtils.isEmpty(listLIZ4)) {
                        C1332160kf5 c1332160kf54 = (C1332160kf5) this.mData;
                        if (c1332160kf54 != null && (c1332150kf4LIZ8 = c1332160kf54.LIZ()) != null) {
                            if (c1332160kf5 != 0 && (c1332150kf4LIZ9 = c1332160kf5.LIZ()) != null) {
                                listLIZ9 = c1332150kf4LIZ9.LIZ();
                            }
                            c1332150kf4LIZ8.LIZJ(listLIZ9);
                        }
                    } else {
                        C410200Fvz.LIZ(listLJIIJJI, listLJIIJJI2, AFLambdaS414S0000000_1.get$arr$(75));
                        C1332160kf5 c1332160kf55 = (C1332160kf5) this.mData;
                        if (c1332160kf55 != null && (c1332150kf4LIZ4 = c1332160kf55.LIZ()) != null && (listLIZ6 = c1332150kf4LIZ4.LIZ()) != null) {
                            listLIZ6.clear();
                        }
                        Iterator it2 = ((ArrayList) listLJIIJJI).iterator();
                        while (it2.hasNext()) {
                            String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), it2.next());
                            C1332160kf5 c1332160kf56 = (C1332160kf5) this.mData;
                            if (c1332160kf56 != null && (c1332150kf4LIZ3 = c1332160kf56.LIZ()) != null && (listLIZ5 = c1332150kf4LIZ3.LIZ()) != null) {
                                listLIZ5.add(new C1332130kf2(new C1332140kf3(json2)));
                            }
                        }
                    }
                    this.f++;
                    C1332160kf5 c1332160kf57 = (C1332160kf5) this.mData;
                    if (c1332160kf57 != null && (c1332150kf4LIZ5 = c1332160kf57.LIZ()) != null) {
                        if (c1332160kf5 == 0 || (c1332150kf4LIZ6 = c1332160kf5.LIZ()) == null || !c1332150kf4LIZ6.LIZIZ() || (c1332150kf4LIZ7 = ((C1332160kf5) this.mData).LIZ()) == null || !c1332150kf4LIZ7.LIZIZ()) {
                            z2 = false;
                        }
                        c1332150kf4LIZ5.LIZLLL(z2);
                        return;
                    }
                    return;
                }
                return;
            }
            this.mData = c1332160kf5;
            this.f = 1L;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", this.a);
            eventMapBuilderNewBuilder.appendParam("author_id", this.c);
            eventMapBuilderNewBuilder.appendParam("group_id", this.b);
            eventMapBuilderNewBuilder.appendParam("song_name", this.d);
            eventMapBuilderNewBuilder.appendParam("song_id", this.a);
            eventMapBuilderNewBuilder.appendParam("singer", this.e);
            if (c1332160kf5 != 0 && (c1332150kf4LIZ2 = c1332160kf5.LIZ()) != null && (listLIZ3 = c1332150kf4LIZ2.LIZ()) != null) {
                numValueOf = Integer.valueOf(listLIZ3.size());
            }
            eventMapBuilderNewBuilder.appendParam("solo_cnt", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_solo_ktv_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.model.SoloKtvAwemeModel", "com.ss.android.ugc.aweme.live.soloktv.model.SoloKtvAwemeModel", "handleData", "(Lcom/ss/android/ugc/aweme/live/soloktv/model/SoloKtvAnchorItemListResponse;)V", "0");
            return;
        }
        C1332160kf5 c1332160kf58 = (C1332160kf5) this.mData;
        if (c1332160kf58 != null && (c1332150kf4LIZ = c1332160kf58.LIZ()) != null) {
            c1332150kf4LIZ.LIZLLL(false);
        }
    }

    public SoloKtvAwemeModel(Long l, String str, String str2, String str3, String str4) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }
}
