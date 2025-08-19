package com.bytedance.android.livesdk.message.linker;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface LinkerEnlargeGuestInviteContent extends FlexModel<LinkerEnlargeGuestInviteContent> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getInviteType();

    int getTargetEnlargeGuestType();

    IImageModel getUiImage();

    String get_fromOpenId();

    long get_fromUid();

    String get_toOpenId();

    long get_toUid();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247817yj LJIIIIZZ;

        public static C21247817yj LIZ() {
            return LJIIIIZZ;
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("invite_type", 3, c260330A2a, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("ui_image", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1258));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("target_enlarge_guest_type", 5, c260330A2a, null);
            LIZLLL = c21247917yk3;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("from_user_id", 1, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("to_user_id", 2, c0a2z, null);
            LJFF = c21247917yk5;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk6 = new C21247917yk("from_openid", 5000, c260390A2g, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("to_openid", 5001, c260390A2g, null);
            LJII = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerEnlargeGuestInviteContentFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnlargeGuestInviteContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            LJIIIIZZ = new C21247817yj(LinkerEnlargeGuestInviteContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
