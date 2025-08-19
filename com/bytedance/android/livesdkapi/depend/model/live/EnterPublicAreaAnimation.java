package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261520A6p;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.EnterPublicAreaAnimation")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EnterPublicAreaAnimation extends FlexModelBase<IEnterPublicAreaAnimation> implements IEnterPublicAreaAnimation, InterfaceC2508409lX, C07WH {
    public static final C261520A6p Companion = new C261520A6p();
    public static final InterfaceC21248117ym<EnterPublicAreaAnimation> META;
    public static final InterfaceC21252217zR meta_public_area_effect_url;

    @SerializedName("public_area_effect_url")
    public final String publicAreaEffectUrl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnterPublicAreaAnimation(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEnterPublicAreaAnimation
    public String getPublicAreaEffectUrl() {
        return (String) getDataNode().get(meta_public_area_effect_url, null);
    }

    public EnterPublicAreaAnimation() {
        super(IEnterPublicAreaAnimation.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("public_area_effect_url", 1, C260390A2g.LIZJ, null);
        meta_public_area_effect_url = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EnterPublicAreaAnimation.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EnterPublicAreaAnimation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(EnterPublicAreaAnimation.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
