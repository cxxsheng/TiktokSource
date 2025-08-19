package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P9;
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

@ProtoMessage("webcast.im.LinkmicThemedCompetitionOnceMoreContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicThemedCompetitionOnceMoreContent extends FlexModelBase<ILinkmicThemedCompetitionOnceMoreContent> implements ILinkmicThemedCompetitionOnceMoreContent, InterfaceC2508409lX, C07WH {
    public static final C09P9 Companion = new C09P9();
    public static final InterfaceC21248117ym<LinkmicThemedCompetitionOnceMoreContent> META;
    public static final InterfaceC21252217zR meta_info;
    public static final InterfaceC21252217zR meta_old_competition_id;
    public final C0AHQ info$delegate;
    public NullableCachedModelProperty<ThemedCompetitionInfo> infoDelegate;
    public final C0AHQ oldCompetitionId$delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionOnceMoreContent
    public ThemedCompetitionInfo getInfo() {
        return this.infoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionOnceMoreContent
    public long getOldCompetitionId() {
        return ((Long) getDataNode().get(meta_old_competition_id, 0L)).longValue();
    }

    public LinkmicThemedCompetitionOnceMoreContent() {
        super(ILinkmicThemedCompetitionOnceMoreContent.class);
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("info", 1, new C21247617yh("webcast.data.ThemedCompetitionInfo"), AFLambdaS301S0000000_5.get$arr$(1946));
        meta_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("old_competition_id", 2, C0A2Z.LIZJ, null);
        meta_old_competition_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicThemedCompetitionOnceMoreContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicThemedCompetitionOnceMoreContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicThemedCompetitionOnceMoreContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicThemedCompetitionOnceMoreContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
        getDataNode().initWith(reader, META);
    }
}
