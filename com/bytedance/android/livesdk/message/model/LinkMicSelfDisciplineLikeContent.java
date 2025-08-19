package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2406409Oh;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicSelfDisciplineLikeContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicSelfDisciplineLikeContent extends FlexModelBase<ILinkMicSelfDisciplineLikeContent> implements ILinkMicSelfDisciplineLikeContent, InterfaceC2508409lX, C07WH {
    public static final C2406409Oh Companion = new C2406409Oh();
    public static final InterfaceC21248117ym<LinkMicSelfDisciplineLikeContent> META;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;

    @SerializedName("from_open_id")
    public final String fromOpenId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("source")
    public int source;

    @SerializedName("to_open_id")
    public final String toOpenId;

    @SerializedName("to_user_id")
    public long toUserId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicSelfDisciplineLikeContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final String getFromOpenId() {
        return (String) getDataNode().get(meta_from_open_id, "");
    }

    public final long getFromUserId() {
        return ((Long) getDataNode().get(meta_from_user_id, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent
    public int getSource() {
        return ((Integer) getDataNode().get(meta_source, 0)).intValue();
    }

    public final String getToOpenId() {
        return (String) getDataNode().get(meta_to_open_id, "");
    }

    public final long getToUserId() {
        return ((Long) getDataNode().get(meta_to_user_id, -1L)).longValue();
    }

    public final void setFromUserId(long j) {
        getDataNode().set(meta_from_user_id, Long.valueOf(j));
    }

    public void setSource(int i) {
        getDataNode().set(meta_source, Integer.valueOf(i));
    }

    public final void setToUserId(long j) {
        getDataNode().set(meta_to_user_id, Long.valueOf(j));
    }

    public LinkMicSelfDisciplineLikeContent() {
        super(ILinkMicSelfDisciplineLikeContent.class);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent
    public String getFromUserIdStr() {
        return UserIdCompat.Companion.userId(Long.valueOf(getFromUserId()), getFromOpenId());
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent
    public String getToUserIdStr() {
        return UserIdCompat.Companion.userId(Long.valueOf(getToUserId()), getToOpenId());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("likeContent from=");
        sb.append(getFromUserId());
        sb.append(" to=");
        sb.append(getToUserId());
        sb.append(" source=");
        sb.append(getSource());
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user_id", 2, c0a2z, null);
        meta_to_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("source", 3, C260330A2a.LIZJ, null);
        meta_source = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicSelfDisciplineLikeContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicSelfDisciplineLikeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicSelfDisciplineLikeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
