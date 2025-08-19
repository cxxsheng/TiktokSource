package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public interface PushBase extends InterfaceC21248317yo<PushBase> {
    public static final Companion LLLLZIL = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247817yj LJI;

        static {
            int i = 0;
            C21247917yk c21247917yk = new C21247917yk("mixOnClient", 0, new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.MixOnClient"), AFLambdaS341S0000000_43.get$arr$(95));
            LIZIZ = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("width", 1, c260330A2a, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("height", 2, c260330A2a, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("defaultBitrate", 3, c260330A2a, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("fps", 4, c260330A2a, null);
            LJFF = c21247917yk5;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PushBaseSerialImpl.class));
            C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.PushBase");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            LJI = new C21247817yj(PushBaseSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
