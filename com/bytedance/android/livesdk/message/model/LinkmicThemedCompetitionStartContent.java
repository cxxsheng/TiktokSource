package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PD;
import X.C0AHQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicThemedCompetitionStartContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicThemedCompetitionStartContent extends FlexModelBase<ILinkmicThemedCompetitionStartContent> implements ILinkmicThemedCompetitionStartContent, InterfaceC2508409lX, C07WH {
    public static final C09PD Companion = new C09PD();
    public static final InterfaceC21248117ym<LinkmicThemedCompetitionStartContent> META;
    public static final InterfaceC21252217zR meta_info;
    public final C0AHQ info$delegate;
    public NullableCachedModelProperty<ThemedCompetitionInfo> infoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionStartContent
    public ThemedCompetitionInfo getInfo() {
        return this.infoDelegate.getValue();
    }

    public LinkmicThemedCompetitionStartContent() {
        super(ILinkmicThemedCompetitionStartContent.class);
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("info", 1, new C21247617yh("webcast.data.ThemedCompetitionInfo"), AFLambdaS301S0000000_5.get$arr$(1950));
        meta_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicThemedCompetitionStartContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicThemedCompetitionStartContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkmicThemedCompetitionStartContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicThemedCompetitionStartContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
        getDataNode().initWith(reader, META);
    }
}
