package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0A68;
import X.C0AT4;
import X.C0AT8;
import X.C0C7H;
import X.C0PQD;
import X.C0PRG;
import X.C0PS0;
import X.C0PWP;
import X.C0PWW;
import X.C12M5;
import X.C268680AYd;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C269920AbD;
import X.C648360POl;
import X.C648950PQs;
import X.C650330PWa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC270250Abk;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.OpusMvModel;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvSongWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.GetMultiChorusWaitingListResponse;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.KtvTypetv;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS36S0210000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S0210000_5 aLambdaS36S0210000_5, Object obj) {
        List<MusicPanel> arrayList;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aLambdaS36S0210000_5.l1;
        C0AT8 c0at8 = ktvComponentOrderSongViewModel.W;
        c0at8.LIZ = false;
        boolean z = aLambdaS36S0210000_5.z2;
        String strValueOf = String.valueOf(((GetListenSongListResponse) response.LIZJ).getNextWantListenCursor());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c0at8.LIZLLL = strValueOf;
        c0at8.LIZJ = ((GetListenSongListResponse) response.LIZJ).getNextRecommendListCursor();
        String queryId = ((GetListenSongListResponse) response.LIZJ).getQueryId();
        Intrinsics.checkNotNullParameter(queryId, "<set-?>");
        c0at8.LIZIZ = queryId;
        c0at8.LJ = z;
        MutableLiveData<List<MusicPanel>> mutableLiveData = c0at8.LJFF;
        List<KtvMusic> songs = ((GetListenSongListResponse) response.LIZJ).getSongs();
        if (songs != null) {
            arrayList = ktvComponentOrderSongViewModel.ml1("听歌", songs);
        } else {
            arrayList = new ArrayList<>();
        }
        mutableLiveData.setValue(arrayList);
        Function1 function1 = (Function1) aLambdaS36S0210000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0210000_5 aLambdaS36S0210000_5, Object obj) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        boolean zBooleanValue = false;
        ((KtvComponentOrderSongViewModel) aLambdaS36S0210000_5.l1).U.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getMultiChorusWaitingList, success, logId=");
        sb.append(response.logId);
        C0A68.LIZ("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.b) != null) {
            long totalCount = ((GetMultiChorusWaitingListResponse) response.LIZJ).getTotalCount();
            if (totalCount == null) {
                totalCount = 0L;
            }
            nextLiveData.setValue(totalCount);
        }
        C0AT4 c0at4 = ((KtvComponentOrderSongViewModel) aLambdaS36S0210000_5.l1).U;
        boolean z = aLambdaS36S0210000_5.z2;
        MutableLiveData<List<KtvSongWaitingUser>> mutableLiveData = c0at4.LIZLLL;
        List<KtvSongWaitingUser> songWaitingUserList = ((GetMultiChorusWaitingListResponse) response.LIZJ).getSongWaitingUserList();
        if (songWaitingUserList == null) {
            songWaitingUserList = new ArrayList<>();
        }
        mutableLiveData.setValue(songWaitingUserList);
        String nextCursor = ((GetMultiChorusWaitingListResponse) response.LIZJ).getNextCursor();
        if (nextCursor == null) {
            nextCursor = "";
        }
        c0at4.LIZJ = nextCursor;
        Boolean hasMore = ((GetMultiChorusWaitingListResponse) response.LIZJ).getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        }
        c0at4.LIZIZ = zBooleanValue;
        c0at4.LJFF = z;
        Long totalCount2 = ((GetMultiChorusWaitingListResponse) response.LIZJ).getTotalCount();
        if (totalCount2 != null) {
            totalCount2.longValue();
        }
        Function1 function1 = (Function1) aLambdaS36S0210000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0210000_5 aLambdaS36S0210000_5, Object obj) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        boolean zBooleanValue = false;
        ((KtvComponentOrderSongViewModel) aLambdaS36S0210000_5.l1).V.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseOrderSongViewModel: getSongWaitingList, success, logId=");
        sb.append(response.logId);
        ALogger.w("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.c) != null) {
            long totalCount = ((KtvSongWaitingListResponse) response.LIZJ).getTotalCount();
            if (totalCount == null) {
                totalCount = 0L;
            }
            nextLiveData.setValue(totalCount);
        }
        C0AT4 c0at4 = ((KtvComponentOrderSongViewModel) aLambdaS36S0210000_5.l1).V;
        boolean z = aLambdaS36S0210000_5.z2;
        MutableLiveData<List<KtvSongWaitingUser>> mutableLiveData = c0at4.LIZLLL;
        List<KtvSongWaitingUser> songWaitingUserList = ((KtvSongWaitingListResponse) response.LIZJ).getSongWaitingUserList();
        if (songWaitingUserList == null) {
            songWaitingUserList = new ArrayList<>();
        }
        mutableLiveData.setValue(songWaitingUserList);
        String nextCursor = ((KtvSongWaitingListResponse) response.LIZJ).getNextCursor();
        if (nextCursor == null) {
            nextCursor = "";
        }
        c0at4.LIZJ = nextCursor;
        Boolean hasMore = ((KtvSongWaitingListResponse) response.LIZJ).getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        }
        c0at4.LIZIZ = zBooleanValue;
        c0at4.LJFF = z;
        c0at4.LJ.setValue(((KtvSongWaitingListResponse) response.LIZJ).getOwnUser());
        Long totalCount2 = ((KtvSongWaitingListResponse) response.LIZJ).getTotalCount();
        if (totalCount2 != null) {
            totalCount2.longValue();
        }
        Function1 function1 = (Function1) aLambdaS36S0210000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0210000_5 aLambdaS36S0210000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        ((OpusMvModel) aLambdaS36S0210000_5.l1).LJIIL = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logid:");
        sb.append(c12m5.logId);
        ALogger.i("requestMvList", StringBuilderCache.release(sb));
        DATA data = c12m5.LIZJ;
        OpusMvModel opusMvModel = (OpusMvModel) aLambdaS36S0210000_5.l1;
        boolean z = aLambdaS36S0210000_5.z2;
        Function1 function1 = (Function1) aLambdaS36S0210000_5.l0;
        GetMVListResponse getMVListResponse = (GetMVListResponse) data;
        opusMvModel.getClass();
        opusMvModel.LJFF = getMVListResponse.getMaxCursor();
        opusMvModel.LJI = getMVListResponse.getHasMore();
        ArrayList<KtvMVInfo> value = opusMvModel.LJIIIIZZ.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (!z) {
            List<KtvMVInfo> value2 = opusMvModel.LJII.getValue();
            if (value2 == null) {
                value2 = new ArrayList<>();
            }
            List<KtvMVInfo> list = getMVListResponse.b;
            if (list != null) {
                for (KtvMVInfo ktvMVInfo : list) {
                    ktvMVInfo.getKtvMVType();
                    if (ktvMVInfo.getKtvMVType() == KtvTypetv.KTVMVType_Unknown.ordinal()) {
                        ktvMVInfo.setKtvMVType(KtvTypetv.KTVMVType_OFFICIAl.ordinal());
                    }
                }
                value2.addAll(list);
                opusMvModel.LJII.setValue(value2);
                opusMvModel.LJIIJ = Long.valueOf(System.currentTimeMillis());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("personalMVList:");
        sb2.append(getMVListResponse.c);
        sb2.append("---");
        ALogger.i("requestMvList", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cursor:");
        sb3.append(getMVListResponse.getMaxCursor());
        sb3.append("---");
        sb3.append(getMVListResponse.getMinCursor());
        sb3.append("---");
        sb3.append(getMVListResponse.getHasMore());
        ALogger.i("requestMvList", StringBuilderCache.release(sb3));
        Collection<? extends KtvMVInfo> arrayList = getMVListResponse.c;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (KtvMVInfo ktvMVInfo2 : arrayList) {
            if (ktvMVInfo2.getKtvMVType() == KtvTypetv.KTVMVType_Unknown.ordinal()) {
                ktvMVInfo2.setKtvMVType(KtvTypetv.KTVMVType_PERSONAL.ordinal());
            }
        }
        if (z) {
            value.clear();
        }
        value.addAll(arrayList);
        opusMvModel.LJIIIIZZ.setValue(value);
        opusMvModel.LJIIJJI = Long.valueOf(System.currentTimeMillis());
        if (function1 != null) {
            function1.invoke(getMVListResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0210000_5 aLambdaS36S0210000_5, Object obj) throws JSONException {
        boolean z;
        List<MusicPanel> arrayList;
        InterfaceC1162204Zt<InterfaceC270250Abk> interfaceC1162204ZtUl1;
        InterfaceC270250Abk value;
        C0PS0 c0ps0LJIIIZ;
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS36S0210000_5.l0).getMusic().LJIILIIL(), "cut_api_success");
        MusicPanel musicPanel = (MusicPanel) aLambdaS36S0210000_5.l0;
        String str = it.logId;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        C0PQD.LJIIJJI(musicPanel, str, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMusic:");
        sb.append(((MusicPanel) aLambdaS36S0210000_5.l0).getMusic().LJIJJ());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(CutMusicControlNode.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Gl1()) {
            int i = C648950PQs.g;
            C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
            if (c648950PQsLIZ == null || (arrayList = c648950PQsLIZ.al1()) == null) {
                arrayList = new ArrayList<>();
            }
        } else {
            int i2 = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ == null || (arrayList = c648360POlLIZ.al1()) == null) {
                arrayList = new ArrayList<>();
            }
        }
        List<MusicPanel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS36S0210000_5.l0;
        CutMusicControlNode cutMusicControlNode = (CutMusicControlNode) aLambdaS36S0210000_5.l1;
        mutableList.remove(musicPanel2);
        C0PRG.LJJIJIIJI(musicPanel2.getMusic().LJIILIIL(), "cut_music_list_change");
        Iterator it2 = mutableList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (KtvUtilsKt.LJJI(((MusicPanel) next).getMusic())) {
                if (next == null) {
                    break;
                }
            }
        }
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num2 != null && num2.intValue() == 1) {
            cutMusicControlNode.getClass();
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162204ZtUl1 = ktvContextLJI.ul1()) != null && (value = interfaceC1162204ZtUl1.getValue()) != null) {
                value.pb(null);
            }
        }
        cutMusicControlNode.getClass();
        if (mutableList.isEmpty() && (c0ps0LJIIIZ = CutMusicControlNode.LJIIIZ(cutMusicControlNode)) != null) {
            c0ps0LJIIIZ.ol1(new ArrayList());
        }
        C0PS0 c0ps0LJIIIZ2 = CutMusicControlNode.LJIIIZ(cutMusicControlNode);
        if (c0ps0LJIIIZ2 != null) {
            c0ps0LJIIIZ2.ml1(mutableList);
        }
        if (aLambdaS36S0210000_5.z2) {
            ToastUtil.centerToast(R.string.__res_0x7f119e1c);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119eb6);
        }
        ((CutMusicControlNode) aLambdaS36S0210000_5.l1).LJI((MusicPanel) aLambdaS36S0210000_5.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0210000_5(OpusMvModel opusMvModel, OpusMvModel opusMvModel2, boolean z, Function1<? super GetMVListResponse, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = opusMvModel;
        this.z2 = opusMvModel2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0210000_5(MusicPanel musicPanel, CutMusicControlNode cutMusicControlNode, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = cutMusicControlNode;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0210000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel2, Function1<? super Boolean, Unit> function1, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = ktvComponentOrderSongViewModel;
        this.l0 = ktvComponentOrderSongViewModel2;
        this.z2 = function1;
    }
}
