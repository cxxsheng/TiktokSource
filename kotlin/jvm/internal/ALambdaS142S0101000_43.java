package kotlin.jvm.internal;

import X.C12M5;
import X.C1421050myS;
import X.C17K7;
import X.C17KU;
import X.C17LK;
import X.C17LL;
import X.C17NR;
import X.C17WV;
import X.C21051917Jq;
import X.C941030aUE;
import X.InterfaceC1640970shA;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.debug.DebugAssetsManager;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.livesdk.chatroom.interact.model.InterComData;
import com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS142S0101000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S0101000_43 aLambdaS142S0101000_43, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C21051917Jq c21051917Jq = (C21051917Jq) aLambdaS142S0101000_43.l0;
        c21051917Jq.LIZ.Z3(c21051917Jq, aLambdaS142S0101000_43.i1, (int) jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS142S0101000_43 aLambdaS142S0101000_43, Object obj) {
        C17WV it = (C17WV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZIZ(aLambdaS142S0101000_43.i1, (FansClubEntranceParams) aLambdaS142S0101000_43.l0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS142S0101000_43 aLambdaS142S0101000_43, Object obj) {
        String str;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (aLambdaS142S0101000_43.i1 == 1) {
            ((MediaInteractCommentDataContext) aLambdaS142S0101000_43.l0).al1(new C17LL());
        } else {
            ((MediaInteractCommentDataContext) aLambdaS142S0101000_43.l0).al1(new C17LK());
        }
        InterComData interComData = (InterComData) c941030aUE.data;
        if (interComData != null && (str = interComData.toast) != null) {
            ToastUtil.centerToast(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S0101000_43 aLambdaS142S0101000_43, Object obj) {
        ExtraResponse listResponse = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(listResponse, "listResponse");
        ((DebugAssetsManager) aLambdaS142S0101000_43.l0).b = new CopyOnWriteArrayList<>(((AssetsListResult) listResponse.LIZJ).getAssets());
        AssetsUtils.LIZ();
        int size = ((DebugAssetsManager) aLambdaS142S0101000_43.l0).b.size();
        for (int i = 0; i < size; i++) {
            ((DebugAssetsManager) aLambdaS142S0101000_43.l0).gU(((DebugAssetsManager) aLambdaS142S0101000_43.l0).b.get(i), aLambdaS142S0101000_43.i1);
        }
        DebugAssetsManager debugAssetsManager = (DebugAssetsManager) aLambdaS142S0101000_43.l0;
        CopyOnWriteArrayList<IAssetsModel> copyOnWriteArrayList = debugAssetsManager.b;
        if (!Lists.isEmpty(copyOnWriteArrayList)) {
            Single.just(1).observeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43((List) copyOnWriteArrayList, (List<? extends IAssetsModel>) debugAssetsManager, (DebugAssetsManager) 5), 62), C1421050myS.a);
        }
        CopyOnWriteArrayList<IAssetsModel> copyOnWriteArrayList2 = ((DebugAssetsManager) aLambdaS142S0101000_43.l0).b;
        if (aLambdaS142S0101000_43.i1 != 1) {
            ArrayList arrayList = new ArrayList();
            Iterator<IAssetsModel> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                IAssetsModel next = it.next();
                if (next.getDownloadType() == 2) {
                    arrayList.add(Long.valueOf(next.getId()));
                }
            }
        }
        int size2 = ((ArrayList) ((DebugAssetsManager) aLambdaS142S0101000_43.l0).a).size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ((InterfaceC1640970shA) ((ArrayList) ((DebugAssetsManager) aLambdaS142S0101000_43.l0).a).get(size2)).LIZ(((DebugAssetsManager) aLambdaS142S0101000_43.l0).b);
                if (i2 < 0) {
                    break;
                }
                size2 = i2;
            }
        }
        Disposable disposable = ((DebugAssetsManager) aLambdaS142S0101000_43.l0).c;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = ((DebugAssetsManager) aLambdaS142S0101000_43.l0).c;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ((DebugAssetsManager) aLambdaS142S0101000_43.l0).c = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S0101000_43 aLambdaS142S0101000_43, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C17K7 c17k7 = (C17K7) aLambdaS142S0101000_43.l0;
        c17k7.LJIIJJI = false;
        ListRivalsSearchData listRivalsSearchData = (ListRivalsSearchData) c12m5.LIZJ;
        c17k7.LJIIIZ = listRivalsSearchData.hasMore;
        String searchId = listRivalsSearchData.searchId;
        Intrinsics.checkNotNullExpressionValue(searchId, "searchId");
        c17k7.LJIILJJIL = searchId;
        C17K7 c17k72 = (C17K7) aLambdaS142S0101000_43.l0;
        c17k72.getClass();
        c17k72.LJIILL += aLambdaS142S0101000_43.i1;
        List<RivalsSearchAnchorInfo> list = c17k72.LJ;
        List<RivalsSearchAnchorInfo> anchorInfo = ((ListRivalsSearchData) c12m5.LIZJ).anchorInfo;
        Intrinsics.checkNotNullExpressionValue(anchorInfo, "anchorInfo");
        ((ArrayList) list).addAll(anchorInfo);
        ((C17KU) ((C17K7) aLambdaS142S0101000_43.l0).LIZIZ).AV();
        C17K7 c17k73 = (C17K7) aLambdaS142S0101000_43.l0;
        c17k73.LJFF.postValue(c17k73.LJ);
        ((C17K7) aLambdaS142S0101000_43.l0).LJII.postValue(c12m5.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchId:");
        sb.append(((C17K7) aLambdaS142S0101000_43.l0).LJIILJJIL);
        sb.append(",size:");
        sb.append(((ListRivalsSearchData) c12m5.LIZJ).anchorInfo.size());
        C17NR.LIZ(0, "search_end", "", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0101000_43(C21051917Jq c21051917Jq, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c21051917Jq;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0101000_43(DebugAssetsManager debugAssetsManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = debugAssetsManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0101000_43(C17K7 c17k7, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c17k7;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0101000_43(int i, MediaInteractCommentDataContext mediaInteractCommentDataContext, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = mediaInteractCommentDataContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0101000_43(int i, FansClubEntranceParams fansClubEntranceParams, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = fansClubEntranceParams;
    }
}
