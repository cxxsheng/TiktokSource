package kotlin.jvm.internal;

import X.C2188271Adq;
import X.C2190601Ahb;
import X.C2190621Ahd;
import com.ss.android.ugc.aweme.apibean.AddToPlaylistResponse;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS10S0400100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0400100_46 aLambdaS10S0400100_46, Object obj) {
        ((C2190621Ahd) aLambdaS10S0400100_46.l3).o.postValue(Boolean.FALSE);
        MusicLoggerUtil.LJJJJZ(((Ref.LongRef) aLambdaS10S0400100_46.l0).element, ((List) aLambdaS10S0400100_46.l1).size(), ((Ref.LongRef) aLambdaS10S0400100_46.l2).element, System.currentTimeMillis() - aLambdaS10S0400100_46.j4, ((C2190621Ahd) aLambdaS10S0400100_46.l3).c, ((C2190621Ahd) aLambdaS10S0400100_46.l3).al1());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0400100_46 aLambdaS10S0400100_46, Object obj) {
        Throwable th = (Throwable) obj;
        ((C2190621Ahd) aLambdaS10S0400100_46.l3).o.postValue(Boolean.FALSE);
        C2190621Ahd c2190621Ahd = (C2190621Ahd) aLambdaS10S0400100_46.l3;
        List list = (List) aLambdaS10S0400100_46.l1;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IPlayable iPlayable = ((C2190601Ahb) it.next()).LIZJ;
            if (iPlayable != null) {
                arrayList.add(iPlayable);
            }
        }
        c2190621Ahd.cl1(C2188271Adq.LIZ(0, th), arrayList, false);
        MusicLoggerUtil.LJJJJZ(((Ref.LongRef) aLambdaS10S0400100_46.l0).element, ((List) aLambdaS10S0400100_46.l1).size(), ((Ref.LongRef) aLambdaS10S0400100_46.l2).element, System.currentTimeMillis() - aLambdaS10S0400100_46.j4, ((C2190621Ahd) aLambdaS10S0400100_46.l3).c, ((C2190621Ahd) aLambdaS10S0400100_46.l3).al1());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0400100_46 aLambdaS10S0400100_46, Object obj) {
        AddToPlaylistResponse addToPlaylistResponse = (AddToPlaylistResponse) obj;
        if (addToPlaylistResponse.status_code == 0) {
            ((C2190621Ahd) aLambdaS10S0400100_46.l3).o.postValue(Boolean.TRUE);
            MusicLoggerUtil.LJJJJZ(((Ref.LongRef) aLambdaS10S0400100_46.l0).element, ((List) aLambdaS10S0400100_46.l1).size(), ((Ref.LongRef) aLambdaS10S0400100_46.l2).element, System.currentTimeMillis() - aLambdaS10S0400100_46.j4, ((C2190621Ahd) aLambdaS10S0400100_46.l3).c, ((C2190621Ahd) aLambdaS10S0400100_46.l3).al1());
            SongListInfo songListInfo = addToPlaylistResponse.b;
            if (songListInfo != null) {
                C2190621Ahd c2190621Ahd = (C2190621Ahd) aLambdaS10S0400100_46.l3;
                Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                MusicPlaylistChangeDispatcher.LIZ(c2190621Ahd.c, songListInfo, PlaylistChangeActionEnum.BASE_INFO);
            }
        } else {
            ((C2190621Ahd) aLambdaS10S0400100_46.l3).o.postValue(Boolean.FALSE);
            MusicLoggerUtil.LJJJJZ(((Ref.LongRef) aLambdaS10S0400100_46.l0).element, ((List) aLambdaS10S0400100_46.l1).size(), ((Ref.LongRef) aLambdaS10S0400100_46.l2).element, System.currentTimeMillis() - aLambdaS10S0400100_46.j4, ((C2190621Ahd) aLambdaS10S0400100_46.l3).c, ((C2190621Ahd) aLambdaS10S0400100_46.l3).al1());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS10S0400100_46) (LINE:100859904) kotlin.jvm.internal.ALambdaS10S0400100_46.$t int, block:B:2:0x0000 */
    public ALambdaS10S0400100_46(C2190621Ahd c2190621Ahd, C2190621Ahd c2190621Ahd2, List<C2190601Ahb> list, Ref.LongRef longRef, Ref.LongRef longRef2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l3 = c2190621Ahd;
        this.l1 = c2190621Ahd2;
        this.l0 = list;
        this.l2 = longRef;
        this.j4 = longRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS10S0400100_46) (LINE:100925440) kotlin.jvm.internal.ALambdaS10S0400100_46.$t int, block:B:2:0x0000 */
    public ALambdaS10S0400100_46(C2190621Ahd c2190621Ahd, C2190621Ahd c2190621Ahd2, Ref.LongRef longRef, List<DspMusicItemStruct> list, Ref.LongRef longRef2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l3 = c2190621Ahd;
        this.l0 = c2190621Ahd2;
        this.l1 = longRef;
        this.l2 = list;
        this.j4 = longRef2;
    }
}
