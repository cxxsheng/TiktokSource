package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public interface RtcMixParam extends InterfaceC21248317yo<RtcMixParam> {
    public static final Companion LLLLZLLIL = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            int i = 0;
            C21247917yk c21247917yk = new C21247917yk("video_bitrate_kbps", 0, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("task_id", 1, C260390A2g.LIZJ, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("mix_video_param_server", 2, new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.VideoParam"), AFLambdaS341S0000000_43.get$arr$(98));
            LIZLLL = c21247917yk3;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RtcMixParamSerialImpl.class));
            C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.RtcMixParam");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(RtcMixParamSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
