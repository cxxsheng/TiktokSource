package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainLinkmicProfitAudioSubtitleStartContent extends InterfaceC21248217yn<ILinkmicProfitAudioSubtitleStartContent>, ILinkmicProfitAudioSubtitleStartContent {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleStartContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleStartContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    LinkmicSubtitleSettingStatus getLinkmicSubtitleSettingStatus();

    void setLinkmicSubtitleSettingStatus(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247817yj LIZJ;

        public static C21247817yj LIZ() {
            return LIZJ;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("linkmic_subtitle_status", 2, new C21247617yh("webcast.data.LinkmicSubtitleStatus"), AFLambdaS301S0000000_5.get$arr$(1565));
            LIZIZ = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainLinkmicProfitAudioSubtitleStartContentExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicProfitAudioSubtitleStartContent");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{ILinkmicProfitAudioSubtitleStartContent.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            LIZJ = new C21247817yj(IMainLinkmicProfitAudioSubtitleStartContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
