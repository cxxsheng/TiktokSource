package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A6F;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerChangeMediaInfoContent extends FlexModelBase<ILinkerChangeMediaInfoContent> implements ILinkerChangeMediaInfoContent, InterfaceC2508409lX, C07WH {
    public static final C0A6F Companion = new C0A6F();
    public static final InterfaceC21248117ym<LinkerChangeMediaInfoContent> META;
    public static final InterfaceC21252217zR meta_linkmic_media_param;
    public static final InterfaceC21252217zR meta_play_mode_list;
    public static final InterfaceC21252217zR meta_scene_list;

    @SerializedName("linkmic_media_param")
    public LinkmicMediaParam linkmicMediaParam;
    public NullableCachedModelProperty<LinkmicMediaParam> linkmicMediaParamDelegate;

    @SerializedName("play_mode_list")
    public List<Integer> playModeList;

    @SerializedName("scene_list")
    public List<Integer> sceneList;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent
    public LinkmicMediaParam getLinkmicMediaParam() {
        return this.linkmicMediaParamDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent
    public List<Integer> getPlayModeList() {
        List<Integer> list = (List) getDataNode().get(meta_play_mode_list, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent
    public List<Integer> getSceneList() {
        List<Integer> list = (List) getDataNode().get(meta_scene_list, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    public void setLinkmicMediaParam(LinkmicMediaParam linkmicMediaParam) {
        this.linkmicMediaParamDelegate.setValue(linkmicMediaParam);
    }

    public void setPlayModeList(List<Integer> list) {
        if (list == null) {
            list = null;
        }
        getDataNode().set(meta_play_mode_list, list);
    }

    public void setSceneList(List<Integer> list) {
        if (list == null) {
            list = null;
        }
        getDataNode().set(meta_scene_list, list);
    }

    public LinkerChangeMediaInfoContent() {
        super(ILinkerChangeMediaInfoContent.class);
        this.linkmicMediaParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_media_param, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scene_list", 1, new C1607280rop(c260330A2a), null);
        meta_scene_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_mode_list", 2, new C1607280rop(c260330A2a), null);
        meta_play_mode_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_media_param", 3, new C21247617yh("webcast.data.LinkmicMediaParam"), new AObjectS15S0000000_5(400));
        meta_linkmic_media_param = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerChangeMediaInfoContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerChangeMediaInfoContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkerChangeMediaInfoContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerChangeMediaInfoContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.linkmicMediaParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_media_param, null);
        getDataNode().initWith(reader, META);
    }
}
