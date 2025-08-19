package kotlin.jvm.internal;

import X.C12DI;
import X.C12M5;
import X.C1636900sab;
import X.C1E03;
import X.C1E04;
import X.C1E0A;
import X.C1E0Z;
import X.C1EHQ;
import X.C1EQQ;
import X.C2278361Dzr;
import X.C2279381E3p;
import X.C2299941EtZ;
import X.C468180IHl;
import X.InterfaceC2279481E3z;
import android.content.Context;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudPlayManager;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.formatimpl.xplay.FormatLiveXplayEngine;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.factory.CustomImageSpanFactory;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.ImageSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS173S1100000_49 extends Lambda implements Function1 {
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        FormatLiveCloudPlayManager formatLiveCloudPlayManager = (FormatLiveCloudPlayManager) aLambdaS173S1100000_49.l1;
        String str = aLambdaS173S1100000_49.s0;
        ConstValue$LinkStatus constValue$LinkStatus = ConstValue$LinkStatus.LINK_STATUS_ERROR;
        formatLiveCloudPlayManager.getClass();
        FormatLiveCloudPlayManager.LJ(str, constValue$LinkStatus);
        C1E03.LIZ.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        InterfaceC2279481E3z listener = (InterfaceC2279481E3z) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.id(((C2279381E3p) aLambdaS173S1100000_49.l1).LIZ, aLambdaS173S1100000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        InterfaceC2279481E3z listener = (InterfaceC2279481E3z) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.c4(aLambdaS173S1100000_49.s0, ((C1636900sab) aLambdaS173S1100000_49.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C1EHQ) aLambdaS173S1100000_49.l1).a);
        creativeMobEvent.appendParam("enter_method", aLambdaS173S1100000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        SpeechEngine speechEngine = (SpeechEngine) obj;
        Intrinsics.checkNotNullParameter(speechEngine, "speechEngine");
        int iSendDirective = speechEngine.sendDirective(1610, aLambdaS173S1100000_49.s0);
        if (iSendDirective != 0) {
            C468180IHl c468180IHl = ((GiftSpeechSdkManager) aLambdaS173S1100000_49.l1).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set hot words failed. ret=");
            sb.append(iSendDirective);
            c468180IHl.LIZIZ("setHotWords", StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) throws JSONException {
        ((C1EQQ) aLambdaS173S1100000_49.l1).LJJJJZI(null, false);
        C1EQQ c1eqq = (C1EQQ) aLambdaS173S1100000_49.l1;
        String[] strArr = {"room_id", String.valueOf(((C1EQQ) aLambdaS173S1100000_49.l1).d), "meta_id", String.valueOf(aLambdaS173S1100000_49.s0)};
        c1eqq.getClass();
        C1EQQ.LJJJLZIJ(1, strArr, "ttlive_live_coupon_apply");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        FormatLiveRoom formatLiveRoom;
        FormatLiveXplayEngine formatLiveXplayEngineLIZ;
        C1E0A c1e0aLJIIIZ;
        C1E04 c1e04;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (formatLiveRoom = (FormatLiveRoom) c12m5.LIZJ) != null) {
            final FormatLiveCloudPlayManager formatLiveCloudPlayManager = (FormatLiveCloudPlayManager) aLambdaS173S1100000_49.l1;
            final String str = aLambdaS173S1100000_49.s0;
            C1E0Z c1e0z = (C1E0Z) formatLiveCloudPlayManager.LIZLLL.getValue();
            Context context = null;
            if (c1e0z != null) {
                formatLiveXplayEngineLIZ = c1e0z.LIZ();
            } else {
                formatLiveXplayEngineLIZ = null;
            }
            C1E0A c1e0aLJIIIZ2 = C2278361Dzr.LJIIIZ(str);
            boolean z = true;
            if (c1e0aLJIIIZ2 != null) {
                c1e0aLJIIIZ2.LIZJ = formatLiveRoom;
                C1E04 c1e042 = c1e0aLJIIIZ2.LJFF;
                c1e042.LIZIZ = formatLiveXplayEngineLIZ;
                c1e042.LJ = true;
            }
            if (formatLiveXplayEngineLIZ != null && (c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(str)) != null && (c1e04 = c1e0aLJIIIZ.LJFF) != null) {
                FormatLiveRoom.CharacterInfo characterInfo = formatLiveRoom.getCharacterInfo();
                if (characterInfo == null || !characterInfo.getEnableHotLoad()) {
                    z = false;
                }
                c1e04.LJIJ = z;
                C1E03 c1e03 = C1E03.LIZ;
                Context context2 = formatLiveCloudPlayManager.LIZIZ;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                C12DI c12di = new C12DI() { // from class: X.1Dzp
                    @Override // X.C12DI
                    public final void LIZIZ() {
                    }

                    @Override // X.C12DI
                    public void onPlayEvent(int i, JSONObject jSONObject) {
                    }

                    @Override // X.C12DI
                    public final void LIZ() {
                        FormatLiveCloudPlayManager formatLiveCloudPlayManager2 = formatLiveCloudPlayManager;
                        String str2 = str;
                        ConstValue$LinkStatus constValue$LinkStatus = ConstValue$LinkStatus.LINK_STATUS_ERROR;
                        formatLiveCloudPlayManager2.getClass();
                        FormatLiveCloudPlayManager.LJ(str2, constValue$LinkStatus);
                    }

                    @Override // X.C12DI
                    public final void LIZLLL() {
                        FormatLiveCloudPlayManager formatLiveCloudPlayManager2 = formatLiveCloudPlayManager;
                        String str2 = str;
                        ConstValue$LinkStatus constValue$LinkStatus = ConstValue$LinkStatus.LINK_STATUS_ERROR;
                        formatLiveCloudPlayManager2.getClass();
                        FormatLiveCloudPlayManager.LJ(str2, constValue$LinkStatus);
                    }

                    @Override // X.C12DI
                    public final void onError() {
                        FormatLiveCloudPlayManager formatLiveCloudPlayManager2 = formatLiveCloudPlayManager;
                        String str2 = str;
                        ConstValue$LinkStatus constValue$LinkStatus = ConstValue$LinkStatus.LINK_STATUS_ERROR;
                        formatLiveCloudPlayManager2.getClass();
                        FormatLiveCloudPlayManager.LJ(str2, constValue$LinkStatus);
                    }

                    @Override // X.C12DI
                    public final void LIZJ() {
                        FormatLiveCloudPlayManager formatLiveCloudPlayManager2 = formatLiveCloudPlayManager;
                        String str2 = str;
                        ConstValue$LinkStatus constValue$LinkStatus = ConstValue$LinkStatus.LINK_STATUS_ERROR;
                        formatLiveCloudPlayManager2.getClass();
                        FormatLiveCloudPlayManager.LJ(str2, constValue$LinkStatus);
                        FormatLiveCloudPlayManager formatLiveCloudPlayManager3 = formatLiveCloudPlayManager;
                        String str3 = str;
                        formatLiveCloudPlayManager3.getClass();
                        C2278361Dzr.LJIIIZ(str3);
                    }

                    @Override // X.C12DI
                    public final void onInitSuccess() {
                        C1E04 c1e043;
                        C1E02 c1e02;
                        C1E0A c1e0aLJIIIZ3 = C2278361Dzr.LJIIIZ(str);
                        if (c1e0aLJIIIZ3 != null && (c1e043 = c1e0aLJIIIZ3.LJFF) != null && (c1e02 = c1e043.LIZIZ) != null) {
                            c1e02.play();
                        }
                    }

                    @Override // X.C12DI
                    public final void onPlaySuccess() {
                        C1E04 c1e043;
                        C1E02 c1e02;
                        C1E0A c1e0aLJIIIZ3 = C2278361Dzr.LJIIIZ(str);
                        if (c1e0aLJIIIZ3 != null && (c1e043 = c1e0aLJIIIZ3.LJFF) != null && (c1e02 = c1e043.LIZIZ) != null) {
                            c1e02.mute();
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
                    @Override // X.C12DI
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onReceiveCustomMsg(java.lang.String r11) {
                        /*
                            Method dump skipped, instructions count: 308
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2278341Dzp.onReceiveCustomMsg(java.lang.String):void");
                    }
                };
                c1e03.getClass();
                C1E03.LIZLLL(context, formatLiveXplayEngineLIZ, formatLiveRoom, c1e04, c12di);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS173S1100000_49 aLambdaS173S1100000_49, Object obj) {
        AsyncDrawable it = (AsyncDrawable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (Intrinsics.areEqual(it.getDestination(), aLambdaS173S1100000_49.s0) && Intrinsics.areEqual(it.getClass(), AsyncDrawable.class)) {
            float f = CustomImageSpanFactory.LIZIZ;
            ImageSize imageSize = it.getImageSize();
            ImageSize imageSize2 = (ImageSize) aLambdaS173S1100000_49.l1;
            if (imageSize != null ? !(imageSize2 == null || !C2299941EtZ.LIZ(imageSize.width, imageSize2.width) || !C2299941EtZ.LIZ(imageSize.height, imageSize2.height)) : imageSize2 == null) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(FormatLiveCloudPlayManager formatLiveCloudPlayManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatLiveCloudPlayManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(C2279381E3p c2279381E3p, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2279381E3p;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(String str, ImageSize imageSize, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageSize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(String str, GiftSpeechSdkManager giftSpeechSdkManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = giftSpeechSdkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(String str, C1636900sab c1636900sab, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1636900sab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(C1EHQ c1ehq, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1ehq;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1100000_49(C1EQQ c1eqq, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1eqq;
        this.s0 = str;
    }
}
