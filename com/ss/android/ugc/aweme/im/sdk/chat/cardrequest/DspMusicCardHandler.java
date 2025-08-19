package com.ss.android.ugc.aweme.im.sdk.chat.cardrequest;

import X.C20453214tr;
import X.C2197701At3;
import X.C2197711At4;
import X.C576640Mcl;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.miniluna.share.SharedMediaType;
import com.ss.android.ugc.aweme.miniluna.util.MappingScene;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class DspMusicCardHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(87);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(360);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    public static int LJIILL(SharedMediaType sharedMediaType) {
        int i = C2197701At3.LIZ[sharedMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 8701;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 0;
        }
        return 8700;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        DspMusicContent dspMusicContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 87) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && dspMusicContent.getMusicId() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        DspMusicContent dspMusicContent;
        String musicId;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof DspMusicContent) || (dspMusicContent = (DspMusicContent) baseContentLIZ) == null || (musicId = dspMusicContent.getMusicId()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return musicId;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Observable observableJust;
        Disposable disposableSubscribe;
        Observable observableJust2;
        DspMusicContent dspMusicContent;
        String musicId;
        C2197711At4 c2197711At4;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        boolean zUseMiniLuna = MusicABTest.createIMusicABTestbyMonsterPlugin(false).useMiniLuna();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ((Message) it.next());
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && (musicId = dspMusicContent.getMusicId()) != null) {
                int type = dspMusicContent.getType();
                if (type != 0) {
                    if (type != 8700) {
                        if (type == 8701) {
                            c2197711At4 = new C2197711At4(musicId, SharedMediaType.UGC_VIDEO);
                        }
                    } else {
                        c2197711At4 = new C2197711At4(musicId, SharedMediaType.TRACK);
                    }
                } else {
                    c2197711At4 = new C2197711At4(musicId, SharedMediaType.UGC_CLIP);
                }
                if (dspMusicContent.getType() == 0) {
                    arrayList.add(c2197711At4);
                } else {
                    arrayList2.add(c2197711At4);
                }
            }
        }
        Pair pair = TuplesKt.to(arrayList, arrayList2);
        objectRef.element = pair.getFirst();
        objectRef2.element = pair.getSecond();
        if (((List) objectRef.element).isEmpty() && ((List) objectRef2.element).isEmpty()) {
            return null;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (zUseMiniLuna) {
            List<C2197711At4> list = (List) objectRef.element;
            if (!list.isEmpty()) {
                observableJust2 = RxExtKt.io2main(DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LJIIIIZZ(list, MappingScene.DSP_TO_LUNA));
            } else {
                observableJust2 = Observable.just(new HashMap());
                Intrinsics.checkNotNull(observableJust2);
            }
            disposableSubscribe = observableJust2.onErrorReturn(new AFunctionS477S0100000_46(new ALambdaS888S0100000_4(booleanRef, 288), 20)).map(new AFunctionS477S0100000_46(new ALambdaS268S0300000_46(this, (DspMusicCardHandler) messages, (List<Message>) objectRef2, (Ref.ObjectRef<List<C2197711At4>>) 23), 20)).concatMap(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this, 496), 20)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS257S0300000_34(this, (DspMusicCardHandler) messages, (List<Message>) booleanRef, (Ref.BooleanRef) 24), 75), new AConsumerS133S0100000_46((Function1) new ALambdaS897S0100000_13(this, 491), 75));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        } else {
            List<C2197711At4> list2 = (List) objectRef2.element;
            if (!list2.isEmpty()) {
                observableJust = RxExtKt.io2main(DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LJIIIIZZ(list2, MappingScene.LUNA_TO_CLIP));
            } else {
                observableJust = Observable.just(new HashMap());
                Intrinsics.checkNotNull(observableJust);
            }
            disposableSubscribe = observableJust.onErrorReturn(new AFunctionS477S0100000_46(new ALambdaS888S0100000_4(booleanRef, 289), 20)).map(new AFunctionS477S0100000_46(new ALambdaS268S0300000_46(this, (DspMusicCardHandler) messages, (List<Message>) objectRef, (Ref.ObjectRef<List<C2197711At4>>) 24), 20)).concatMap(new AFunctionS477S0100000_46(new ALambdaS897S0100000_13(this, 492), 20)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS257S0300000_34(this, (DspMusicCardHandler) messages, (List<Message>) booleanRef, (Ref.BooleanRef) 25), 75), new AConsumerS133S0100000_46((Function1) new ALambdaS897S0100000_13(this, 493), 75));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(disposableSubscribe);
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.bytedance.im.core.model.Message r7, java.lang.Object r8) {
        /*
            r6 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = X.C576640Mcl.LIZ(r7)
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent
            if (r0 == 0) goto L4d
            java.util.Map r0 = r7.getLocalExt()
            java.lang.String r5 = "dsp_play_status"
            java.lang.Object r1 = r0.get(r5)
            boolean r0 = r8 instanceof X.C776960UTb
            if (r0 == 0) goto L52
            X.0UTb r8 = (X.C776960UTb) r8
            com.ss.android.ugc.aweme.miniluna.share.SharedAvailableStatus r0 = r8.LIZIZ
            if (r0 == 0) goto L50
            boolean r4 = r0.canPlay()
        L25:
            java.lang.String r3 = "1"
            java.lang.String r2 = "0"
            if (r1 == 0) goto L34
            if (r4 == 0) goto L4e
            r0 = r3
        L2e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L43
        L34:
            java.util.Map r1 = r7.getLocalExt()
            java.lang.String r0 = "getLocalExt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r4 != 0) goto L40
            r3 = r2
        L40:
            r1.put(r5, r3)
        L43:
            com.bytedance.im.core.model.UpdateMessageParam$Companion r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIIIZZ
            r0.getClass()
            com.bytedance.im.core.model.UpdateMessageParam r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIJJI
            X.C1736770vBg.LJJIFFI(r7, r0)
        L4d:
            return
        L4e:
            r0 = r2
            goto L2e
        L50:
            r4 = 1
            goto L25
        L52:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.ShareDspMusicDetailList.Music
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.ShareDspMusicDetailList$Music r8 = (com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.ShareDspMusicDetailList.Music) r8
            boolean r4 = r8.dspPlayEnable()
            goto L25
        L5d:
            r4 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler.LJIILIIL(com.bytedance.im.core.model.Message, java.lang.Object):void");
    }
}
