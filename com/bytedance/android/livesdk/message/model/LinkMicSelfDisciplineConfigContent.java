package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2406309Og;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent;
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

@ProtoMessage("webcast.im.LinkmicSelfDisciplineConfigContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicSelfDisciplineConfigContent extends FlexModelBase<ILinkMicSelfDisciplineConfigContent> implements ILinkMicSelfDisciplineConfigContent, InterfaceC2508409lX, C07WH {
    public static final C2406309Og Companion = new C2406309Og();
    public static final InterfaceC21248117ym<LinkMicSelfDisciplineConfigContent> META;
    public static final InterfaceC21252217zR meta_current_target;
    public static final InterfaceC21252217zR meta_punch_duration;
    public static final InterfaceC21252217zR meta_switch_status;
    public static final InterfaceC21252217zR meta_target_icon_uri;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("current_target")
    public String currentTarget;

    @SerializedName("punch_duration")
    public long punchDuration;

    @SerializedName("text")
    public String source;

    @SerializedName("switch_status")
    public int status;

    @SerializedName("target_icon_uri")
    public String targetIconUri;

    @SerializedName("toast")
    public String toast;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicSelfDisciplineConfigContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public String getCurrentTarget() {
        return (String) getDataNode().get(meta_current_target, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public long getPunchDuration() {
        return ((Long) getDataNode().get(meta_punch_duration, 600L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public String getSource() {
        return (String) getDataNode().get(meta_text, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_switch_status, 0)).intValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public String getTargetIconUri() {
        return (String) getDataNode().get(meta_target_icon_uri, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent
    public String getToast() {
        return (String) getDataNode().get(meta_toast, null);
    }

    public void setCurrentTarget(String str) {
        getDataNode().set(meta_current_target, str);
    }

    public void setPunchDuration(long j) {
        getDataNode().set(meta_punch_duration, Long.valueOf(j));
    }

    public void setSource(String str) {
        getDataNode().set(meta_text, str);
    }

    public void setStatus(int i) {
        getDataNode().set(meta_switch_status, Integer.valueOf(i));
    }

    public void setTargetIconUri(String str) {
        getDataNode().set(meta_target_icon_uri, str);
    }

    public void setToast(String str) {
        getDataNode().set(meta_toast, str);
    }

    public LinkMicSelfDisciplineConfigContent() {
        super(ILinkMicSelfDisciplineConfigContent.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configContent status=");
        sb.append(getStatus());
        sb.append(" currentTarget=");
        sb.append(getCurrentTarget());
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("switch_status", 1, C260330A2a.LIZJ, null);
        meta_switch_status = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("current_target", 2, c260390A2g, null);
        meta_current_target = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("target_icon_uri", 3, c260390A2g, null);
        meta_target_icon_uri = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("text", 4, c260390A2g, null);
        meta_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("punch_duration", 5, C0A2Z.LIZJ, null);
        meta_punch_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("toast", 6, c260390A2g, null);
        meta_toast = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicSelfDisciplineConfigContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicSelfDisciplineConfigContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkMicSelfDisciplineConfigContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
