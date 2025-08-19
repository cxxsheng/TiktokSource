package kotlin.jvm.internal;

import X.C09V5;
import X.C12M5;
import X.C1430760nE7;
import X.C1439060nRV;
import X.C15941065w;
import X.C267290ASu;
import X.C269880Ab9;
import X.C518760KFz;
import X.InterfaceC1595270rVS;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.livesdk.chatroom.replay.paid.ReplayInnerPaidTicketService;
import com.bytedance.android.livesdk.chatroom.replay.paid.api.PublicPaidLiveTicketResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.PinAnswerProcessor;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel;
import com.bytedance.android.livesdkapi.depend.model.broadcast.AnchorVideoSticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.RoomClipStickerData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.AsyncSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes51.dex */
public class ALambdaS131S1100000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S1100000_5 aLambdaS131S1100000_5, Object obj) {
        Context context;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send comment failed before ");
        sb.append(aLambdaS131S1100000_5.s0);
        C267290ASu.LIZIZ(StringBuilderCache.release(sb), th);
        InterfaceC1595270rVS interfaceC1595270rVS = ((PinAnswerProcessor) aLambdaS131S1100000_5.l1).LIZJ;
        if (interfaceC1595270rVS != null) {
            context = interfaceC1595270rVS.getContext();
        } else {
            context = null;
        }
        ExceptionUtils.handleException(context, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S1100000_5 aLambdaS131S1100000_5, Object obj) {
        boolean z;
        C12M5 c12m5 = (C12M5) obj;
        ALogger.e(((ReplayInnerPaidTicketService) aLambdaS131S1100000_5.l1).a, c12m5.LIZJ.toString());
        List<C09V5> list = ((PublicPaidLiveTicketResponseData) c12m5.LIZJ).d;
        C09V5 c09v5 = null;
        if (list != null) {
            String str = aLambdaS131S1100000_5.s0;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C09V5) next).b, str)) {
                    c09v5 = next;
                    break;
                }
            }
            c09v5 = c09v5;
        }
        AsyncSubject<Boolean> asyncSubject = ((ReplayInnerPaidTicketService) aLambdaS131S1100000_5.l1).b;
        if (c09v5 != null && c09v5.c != 2) {
            z = true;
        } else {
            z = false;
        }
        asyncSubject.onNext(Boolean.valueOf(z));
        ((ReplayInnerPaidTicketService) aLambdaS131S1100000_5.l1).b.onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S1100000_5 aLambdaS131S1100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        Function3<? super String, ? super Long, ? super String, Unit> function3 = ((KtvMvModel) aLambdaS131S1100000_5.l1).h;
        if (function3 != null) {
            function3.invoke(aLambdaS131S1100000_5.s0, null, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKtvGroupUser error ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvMvModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S1100000_5 aLambdaS131S1100000_5, Object obj) {
        Long stickerTypeId;
        String stickerId;
        String title;
        boolean z;
        String metaData;
        String metaData2;
        C1430760nE7 it = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resp = ");
        AnchorVideoSticker anchorVideoSticker = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
        String metaData3 = null;
        if (anchorVideoSticker != null) {
            stickerTypeId = anchorVideoSticker.getStickerTypeId();
        } else {
            stickerTypeId = null;
        }
        sb.append(stickerTypeId);
        sb.append(' ');
        AnchorVideoSticker anchorVideoSticker2 = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
        if (anchorVideoSticker2 != null) {
            stickerId = anchorVideoSticker2.getStickerId();
        } else {
            stickerId = null;
        }
        sb.append(stickerId);
        sb.append(' ');
        AnchorVideoSticker anchorVideoSticker3 = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
        if (anchorVideoSticker3 != null) {
            title = anchorVideoSticker3.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append(' ');
        AnchorVideoSticker anchorVideoSticker4 = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
        if (anchorVideoSticker4 != null) {
            metaData3 = anchorVideoSticker4.getMetaData();
        }
        sb.append(metaData3);
        ALogger.i("FileMetadataUtils", StringBuilderCache.release(sb));
        AnchorVideoSticker anchorVideoSticker5 = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
        if (anchorVideoSticker5 != null && (metaData2 = anchorVideoSticker5.getMetaData()) != null && metaData2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Pair[] pairArr = new Pair[1];
            AnchorVideoSticker anchorVideoSticker6 = ((RoomClipStickerData) it.data).getAnchorVideoSticker();
            if (anchorVideoSticker6 != null && (metaData = anchorVideoSticker6.getMetaData()) != null) {
                str = metaData;
            }
            pairArr[0] = TuplesKt.to("LvMetaInfo", str);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            C1439060nRV c1439060nRV = (C1439060nRV) aLambdaS131S1100000_5.l1;
            str = aLambdaS131S1100000_5.s0;
            c1439060nRV.getClass();
            if (C15941065w.LIZ.getValue().booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("metadata file = ");
                sb2.append(str);
                ALogger.i("FileMetadataUtils", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(".temp");
                String strRelease = StringBuilderCache.release(sb3);
                C518760KFz.LIZIZ(str, strRelease, mapHashMapOf);
                return strRelease;
            }
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1100000_5(String str, PinAnswerProcessor pinAnswerProcessor, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = pinAnswerProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1100000_5(C1439060nRV c1439060nRV, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1439060nRV;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1100000_5(ReplayInnerPaidTicketService replayInnerPaidTicketService, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayInnerPaidTicketService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1100000_5(KtvMvModel ktvMvModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvMvModel;
        this.s0 = str;
    }
}
