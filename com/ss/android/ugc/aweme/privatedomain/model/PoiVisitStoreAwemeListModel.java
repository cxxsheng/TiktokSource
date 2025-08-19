package com.ss.android.ugc.aweme.privatedomain.model;

import X.AbstractC1023460cdB;
import X.C21629519e6;
import X.C408120Fsd;
import X.C410360FwF;
import X.C410370FwG;
import X.C888750Yn0;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiVisitStoreAwemeListModel extends AbstractC1023460cdB<Aweme, C408120Fsd> {
    public final int a;
    public final boolean b;
    public final String c;
    public final Lazy d;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((C408120Fsd) t2).LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return ((C408120Fsd) this.mData).LIZIZ();
    }

    @Override // X.AbstractC1023460cdB
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL(LJIILL(65282));
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL(LJIILL(65281));
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    public final void LJIILIIL(C410360FwF c410360FwF) {
        PoiFeedApi.LIZ.getPoiVisitStoreAwemeList(Long.valueOf(c410360FwF.LIZ), c410360FwF.LIZIZ, c410360FwF.LIZJ).continueWith(new C888750Yn0(this.mHandler, c410360FwF.LIZLLL), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C410360FwF LJIILL(int i) {
        long jLIZLLL;
        C408120Fsd c408120Fsd;
        if (i != 65281 && (c408120Fsd = (C408120Fsd) this.mData) != null) {
            jLIZLLL = c408120Fsd.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        int i2 = this.a;
        String curUserId = this.c;
        if (curUserId == null) {
            curUserId = AccountProxyService.userService().getCurUserId();
        }
        Intrinsics.checkNotNull(curUserId);
        return new C410360FwF(i2, i, jLIZLLL, curUserId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, X.0Fsd] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> listLIZ;
        int i;
        List<Aweme> listLIZ2;
        Aweme aweme;
        Aweme awemeLLIIIZ;
        String aid;
        LogPbBean logPbBean;
        List<Aweme> listLIZ3;
        boolean zLIZIZ;
        List<Aweme> listLIZ4;
        int isTop;
        String imprId;
        Aweme awemeLLIIIZ2;
        ?? r11 = (C408120Fsd) obj;
        if (r11 != 0 && (listLIZ4 = r11.LIZ()) != null) {
            int size = listLIZ4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Aweme aweme2 = listLIZ4.get(i2);
                if (aweme2 != null) {
                    isTop = aweme2.getIsTop();
                } else {
                    isTop = -1;
                }
                LogPbBean logPbBeanLIZJ = r11.LIZJ();
                if (logPbBeanLIZJ == null || (imprId = logPbBeanLIZJ.getImprId()) == null) {
                    imprId = "";
                }
                aweme2.setRequestId(imprId);
                IAwemeService iAwemeService = (IAwemeService) this.d.getValue();
                if (iAwemeService != null && (awemeLLIIIZ2 = iAwemeService.LLIIIZ(aweme2)) != null) {
                    aweme2 = awemeLLIIIZ2;
                }
                listLIZ4.set(i2, aweme2);
                Integer.valueOf(isTop).intValue();
                listLIZ4.get(i2).setIsTop(isTop);
            }
        }
        if (this.mListQueryType == 4) {
            if (((C408120Fsd) this.mData).LIZ() == null) {
                this.mData = r11;
                if (r11 != 0) {
                    zLIZIZ = r11.LIZIZ();
                } else {
                    zLIZIZ = false;
                }
                r11.LJFF(zLIZIZ);
                ((C408120Fsd) this.mData).LJII(r11.LIZLLL());
            } else if (r11 != 0 && (listLIZ3 = r11.LIZ()) != null) {
                List<Aweme> listLIZ5 = ((C408120Fsd) this.mData).LIZ();
                if (listLIZ5 != null) {
                    listLIZ5.addAll(listLIZ3);
                }
                ((C408120Fsd) this.mData).LJFF(r11.LIZIZ());
                ((C408120Fsd) this.mData).LJII(r11.LIZLLL());
            }
        } else if (r11 != 0 && r11.LIZ() != null) {
            this.mData = r11;
            r11.LJFF(r11.LIZIZ());
            ((C408120Fsd) this.mData).LJII(r11.LIZLLL());
        }
        C408120Fsd c408120Fsd = (C408120Fsd) this.mData;
        if (c408120Fsd != null) {
            if (r11 == 0 || (logPbBean = r11.LIZJ()) == null) {
                logPbBean = new LogPbBean();
            }
            c408120Fsd.LJI(logPbBean);
        }
        if (r11 != 0) {
            listLIZ = r11.LIZ();
        } else {
            listLIZ = null;
        }
        if (!C410370FwG.LIZ(listLIZ)) {
            if (this.b) {
                i = 1000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            if (r11 != 0 && (listLIZ2 = r11.LIZ()) != null) {
                int size2 = listLIZ2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    List<Aweme> listLIZ6 = r11.LIZ();
                    if (listLIZ6 != null) {
                        aweme = listLIZ6.get(i3);
                    } else {
                        aweme = null;
                    }
                    int i4 = i + 22;
                    if (aweme != null && (aweme.isSelfSee() || aweme.isProhibited())) {
                        awemeLLIIIZ = AwemeService.LJIJI().LJIJ(22, aweme);
                    } else {
                        awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    if (awemeLLIIIZ == null || (aid = awemeLLIIIZ.getAid()) == null) {
                        aid = "";
                    }
                    sb.append(aid);
                    sb.append(i4);
                    iRequestIdServiceLJ.LIZJ(i3, StringBuilderCache.release(sb), r11.LJ());
                    if (awemeLLIIIZ != null && r11.LIZ() != null) {
                        r11.LIZ().set(i3, awemeLLIIIZ);
                    }
                }
            }
        }
    }

    public PoiVisitStoreAwemeListModel(boolean z, String userId, String secUid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.a = 12;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(359));
        this.b = z;
        this.c = userId;
    }
}
