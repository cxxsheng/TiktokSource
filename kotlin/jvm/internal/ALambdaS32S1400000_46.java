package kotlin.jvm.internal;

import X.C21575419Oz;
import X.C2188351Ady;
import X.C2191651AjI;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicDetailResponse;
import com.ss.android.ugc.aweme.dsp.entrance.EntranceUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS32S1400000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S1400000_46 aLambdaS32S1400000_46, Object obj) {
        MDMediaStruct mDMediaStructLJJLIIIJLJLI;
        String musicQueueName;
        InterfaceC2195061Aon c2188351Ady;
        DspPlaylist dspPlaylist;
        PlayMode playMode;
        MusicDetailResponse musicDetailResponse = (MusicDetailResponse) obj;
        if (musicDetailResponse != null && (mDMediaStructLJJLIIIJLJLI = musicDetailResponse.LJJLIIIJLJLI()) != null) {
            if (TextUtils.isEmpty(((RequestParam) aLambdaS32S1400000_46.l4).getMusicQueueName())) {
                musicQueueName = "single";
            } else {
                musicQueueName = ((RequestParam) aLambdaS32S1400000_46.l4).getMusicQueueName();
            }
            mDMediaStructLJJLIIIJLJLI.setSourceQueue(musicQueueName);
            if (!C2191651AjI.LIZ((Context) aLambdaS32S1400000_46.l1)) {
                String str = aLambdaS32S1400000_46.s0;
                PageParam pageParam = (PageParam) aLambdaS32S1400000_46.l3;
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                serviceCenter.getClass();
                InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                if (interfaceC2194751AoI == null || (c2188351Ady = interfaceC2194751AoI.LJIILIIL()) == null) {
                    c2188351Ady = new C2188351Ady();
                }
                if ((c2188351Ady instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) c2188351Ady) != null) {
                    dspPlaylist.LJ();
                    ArrayList arrayList = new ArrayList();
                    C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ(mDMediaStructLJJLIIIJLJLI, dspPlaylist.LJIIJJI());
                    if (c2194521AnvLIZ != null) {
                        arrayList.add(c2194521AnvLIZ);
                    }
                    dspPlaylist.LJFF(arrayList);
                    serviceCenter.getClass();
                    InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                    if (interfaceC2194801AoN != null) {
                        if (pageParam == null || (playMode = pageParam.getPlayMode()) == null) {
                            playMode = PlayMode.LIST_LOOP;
                        }
                        interfaceC2194801AoN.LJJIZ(playMode);
                        interfaceC2194801AoN.LJJJJZI(c2188351Ady);
                        interfaceC2194801AoN.LJJIJ((C2194581Ao1) arrayList.get(0));
                    }
                    serviceCenter.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                    if (interfaceC2194661Ao9 != null) {
                        interfaceC2194661Ao9.play(null);
                    }
                }
                EntranceUtils entranceUtils = EntranceUtils.LIZ;
                Context context = (Context) aLambdaS32S1400000_46.l1;
                Intent intent = (Intent) aLambdaS32S1400000_46.l2;
                entranceUtils.getClass();
                EntranceUtils.LJI(context, intent);
            }
        } else {
            UIUtils.displayToast(ApplicationHolder.getApplication(), ((Context) aLambdaS32S1400000_46.l1).getResources().getString(R.string.__res_0x7f11572e));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S1400000_46 aLambdaS32S1400000_46, Object obj) {
        int size;
        String imprId;
        PlayletCinemaResponse result = (PlayletCinemaResponse) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = aLambdaS32S1400000_46.s0;
        String strValueOf = String.valueOf(((PlayletCinemaRequestType) aLambdaS32S1400000_46.l2).getValue());
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS32S1400000_46.l3).element;
        List<PlayletCinemaCardFeedStruct> cardList = result.getCardList();
        if (cardList != null) {
            size = cardList.size();
        } else {
            size = 0;
        }
        C21575419Oz.LIZ("/aweme/v1/series/card/feed/", str, true, (Map) aLambdaS32S1400000_46.l1, size, strValueOf, jCurrentTimeMillis, "", "");
        if (((PlayletCinemaRequestType) aLambdaS32S1400000_46.l2) != PlayletCinemaRequestType.PRELOAD) {
            PlayletCinemaCardFeedRepository playletCinemaCardFeedRepository = (PlayletCinemaCardFeedRepository) aLambdaS32S1400000_46.l4;
            String str2 = aLambdaS32S1400000_46.s0;
            playletCinemaCardFeedRepository.getClass();
            if (TextUtils.equals(str2, "homepage_playlet_cinema")) {
                ((PlayletCinemaCardFeedRepository) aLambdaS32S1400000_46.l4).LIZJ = result.getOffset();
                ((PlayletCinemaCardFeedRepository) aLambdaS32S1400000_46.l4).LIZLLL = result.getOffset();
            }
            LogPbBean logPb = result.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            List<PlayletCinemaCardFeedStruct> cardList2 = result.getCardList();
            if (cardList2 != null) {
                PlayletCinemaCardFeedRepository playletCinemaCardFeedRepository2 = (PlayletCinemaCardFeedRepository) aLambdaS32S1400000_46.l4;
                for (PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct : cardList2) {
                    Aweme aweme = playletCinemaCardFeedStruct.aweme;
                    if (aweme != null) {
                        aweme.setRequestId(imprId);
                    }
                    Object value = playletCinemaCardFeedRepository2.LJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((IAwemeService) value).LLIIIZ(playletCinemaCardFeedStruct.aweme);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S1400000_46(String str, String str2, PlayletCinemaRequestType playletCinemaRequestType, Ref.LongRef longRef, Map<String, String> map, PlayletCinemaCardFeedRepository playletCinemaCardFeedRepository) {
        super(1);
        this.$t = playletCinemaCardFeedRepository;
        this.s0 = str;
        this.l2 = str2;
        this.l3 = playletCinemaRequestType;
        this.l1 = longRef;
        this.l4 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1400000_46(Context context, RequestParam requestParam, String str, PageParam pageParam, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l4 = requestParam;
        this.s0 = str;
        this.l3 = pageParam;
        this.l2 = intent;
    }
}
