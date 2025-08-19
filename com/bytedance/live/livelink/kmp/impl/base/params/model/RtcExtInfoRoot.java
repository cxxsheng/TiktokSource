package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248317yo;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface RtcExtInfoRoot extends InterfaceC21248317yo<RtcExtInfoRoot> {
    public static final Companion LLLLZLL = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            int i = 0;
            C21247917yk c21247917yk = new C21247917yk("rtc_business_id", 0, C260390A2g.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("live_rtc_engine_config", 1, new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcEngineConfig"), AFLambdaS341S0000000_43.get$arr$(96));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("live_rtc_video_param", 2, new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcVideoParam"), AFLambdaS341S0000000_43.get$arr$(97));
            LIZLLL = c21247917yk3;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RtcExtInfoRootSerialImpl.class));
            C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.RtcExtInfoRoot");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(RtcExtInfoRootSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
