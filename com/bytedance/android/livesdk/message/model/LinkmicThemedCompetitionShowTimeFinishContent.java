package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PB;
import X.C0A2Z;
import X.C0AHQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicThemedCompetitionShowTimeFinishContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicThemedCompetitionShowTimeFinishContent extends FlexModelBase<ILinkmicThemedCompetitionShowTimeFinishContent> implements ILinkmicThemedCompetitionShowTimeFinishContent, InterfaceC2508409lX, C07WH {
    public static final C09PB Companion = new C09PB();
    public static final InterfaceC21248117ym<LinkmicThemedCompetitionShowTimeFinishContent> META;
    public static final InterfaceC21252217zR meta_competition_id;
    public final C0AHQ competitionId$delegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicThemedCompetitionShowTimeFinishContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionShowTimeFinishContent
    public long getCompetitionId() {
        return ((Long) getDataNode().get(meta_competition_id, 0L)).longValue();
    }

    public LinkmicThemedCompetitionShowTimeFinishContent() {
        super(ILinkmicThemedCompetitionShowTimeFinishContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("competition_id", 1, C0A2Z.LIZJ, null);
        meta_competition_id = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicThemedCompetitionShowTimeFinishContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicThemedCompetitionShowTimeFinishContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkmicThemedCompetitionShowTimeFinishContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
