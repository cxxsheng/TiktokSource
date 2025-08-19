package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PA;
import X.C0A2Z;
import X.C0AHQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicThemedCompetitionScoreChangeContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicThemedCompetitionScoreChangeContent extends FlexModelBase<ILinkmicThemedCompetitionScoreChangeContent> implements ILinkmicThemedCompetitionScoreChangeContent, InterfaceC2508409lX, C07WH {
    public static final C09PA Companion = new C09PA();
    public static final InterfaceC21248117ym<LinkmicThemedCompetitionScoreChangeContent> META;
    public static final InterfaceC21252217zR meta_info;
    public static final InterfaceC21252217zR meta_quick_interact;
    public static final InterfaceC21252217zR meta_score_change_open_id;
    public static final InterfaceC21252217zR meta_score_change_user_id;
    public final C0AHQ info$delegate;
    public NullableCachedModelProperty<ThemedCompetitionInfo> infoDelegate;
    public final C0AHQ quickInteract$delegate;
    public NullableCachedModelProperty<LinkMicQuickInteract> quickInteractDelegate;
    public final C0AHQ scoreChangeUserId$delegate;
    public final C0AHQ scoreChangeUserOpenId$delegate;

    @Deprecated(message = "不要直接使用")
    public static /* synthetic */ void getScoreChangeUserId$annotations() {
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent
    public ThemedCompetitionInfo getInfo() {
        return this.infoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent
    public LinkMicQuickInteract getQuickInteract() {
        return this.quickInteractDelegate.getValue();
    }

    public final long getScoreChangeUserId() {
        return ((Long) getDataNode().get(meta_score_change_user_id, 0L)).longValue();
    }

    public final String getScoreChangeUserOpenId() {
        return (String) getDataNode().get(meta_score_change_open_id, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent
    public ThemedCompetitionInfo.Score getChangeUserScore() {
        Map<String, ThemedCompetitionInfo.Score> userIdToScore;
        ThemedCompetitionInfo.Score score;
        ThemedCompetitionInfo info = getInfo();
        if (info == null || (userIdToScore = info.getUserIdToScore()) == null || (score = userIdToScore.get(getScoreChangeUserIdStr())) == null) {
            return new ThemedCompetitionInfo.Score();
        }
        return score;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent
    public String getScoreChangeUserIdStr() {
        return UserIdCompat.Companion.userId(Long.valueOf(getScoreChangeUserId()), getScoreChangeUserOpenId());
    }

    public LinkmicThemedCompetitionScoreChangeContent() {
        super(ILinkmicThemedCompetitionScoreChangeContent.class);
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
        this.quickInteractDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_quick_interact, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("info", 1, new C21247617yh("webcast.data.ThemedCompetitionInfo"), AFLambdaS301S0000000_5.get$arr$(1947));
        meta_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score_change_open_id", 5000, C260390A2g.LIZJ, null);
        meta_score_change_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score_change_user_id", 2, C0A2Z.LIZJ, null);
        meta_score_change_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("quick_interact", 3, new C21247617yh("webcast.data.LinkmicQuickInteract"), AFLambdaS301S0000000_5.get$arr$(1948));
        meta_quick_interact = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicThemedCompetitionScoreChangeContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicThemedCompetitionScoreChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkmicThemedCompetitionScoreChangeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicThemedCompetitionScoreChangeContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.infoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_info, null);
        this.quickInteractDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_quick_interact, null);
        getDataNode().initWith(reader, META);
    }
}
