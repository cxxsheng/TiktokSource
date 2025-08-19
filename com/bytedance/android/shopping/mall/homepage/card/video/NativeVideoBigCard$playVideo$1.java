package com.bytedance.android.shopping.mall.homepage.card.video;

import X.C589700Mxp;
import X.C591690N2m;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public /* synthetic */ class NativeVideoBigCard$playVideo$1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
    public NativeVideoBigCard$playVideo$1(Object obj) {
        super(2, obj, NativeVideoBigCard.class, "onVideoStateChange", "onVideoStateChange(Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) throws JSONException {
        invoke2(str, map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Map<String, ? extends Object> p1) throws JSONException {
        String str;
        Integer num;
        int seconds;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        NativeVideoBigCard nativeVideoBigCard = (NativeVideoBigCard) this.receiver;
        nativeVideoBigCard.getClass();
        switch (p0.hashCode()) {
            case -1581427716:
                if (p0.equals("onProgressChange")) {
                    Object obj = p1.get("progress");
                    if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                        int iIntValue = num.intValue();
                        VideoCardModel videoCardModel = nativeVideoBigCard.x;
                        if (videoCardModel != null && (seconds = videoCardModel.getVideo().getSeconds() * 1000) > 0) {
                            nativeVideoBigCard.u.setProgress((iIntValue * 100) / seconds);
                            break;
                        }
                    }
                }
                break;
            case -1433717972:
                if (p0.equals("onCompleted")) {
                    nativeVideoBigCard.onVideoComplete();
                    break;
                }
                break;
            case -1349867671:
                if (p0.equals("onError")) {
                    nativeVideoBigCard.l2();
                    String str2 = "";
                    Object objLJ = C589700Mxp.LJ("", "message", p1);
                    if ((objLJ instanceof String) && (str = (String) objLJ) != null) {
                        str2 = str;
                    }
                    C591690N2m.LIZIZ(nativeVideoBigCard, 2, -1, str2, 8);
                    break;
                }
                break;
            case -1138330660:
                if (p0.equals("onFirstFrame")) {
                    nativeVideoBigCard.C = System.currentTimeMillis();
                    C591690N2m.LIZIZ(nativeVideoBigCard, 1, 0, null, 14);
                    break;
                }
                break;
            case -1013054029:
                p0.equals("onPlay");
                break;
        }
    }
}
