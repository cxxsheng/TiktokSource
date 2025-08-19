package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09PF;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreloadMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreloadMessage extends AbstractC2434109Yy implements IPreloadMessage, FlexModel.Delegated<IPreloadMessage> {
    public static final C09PF Companion = new C09PF();
    public static final InterfaceC21248117ym<PreloadMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_param;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("param")
    public String _param;

    @SerializedName(Scene.SCENE_SERVICE)
    public long _scene;
    public final transient FlexModelDelegate<IPreloadMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IPreloadMessage
    public String getParam() {
        return this._param;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPreloadMessage
    public long getScene() {
        return this._scene;
    }

    public final String get_param() {
        return this._param;
    }

    public final long get_scene() {
        return this._scene;
    }

    public final void set_param(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._param = value;
    }

    public final void set_scene(long j) {
        this._scene = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IPreloadMessage> getDelegate() {
        return this.delegate;
    }

    public PreloadMessage() {
        this.type = MessageType.PRELOAD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IPreloadMessage.class, this);
        this._param = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, C0A2Z.LIZJ, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("param", 3, C260390A2g.LIZJ, null);
        meta_param = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2036));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreloadMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreloadMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(PreloadMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IPreloadMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPreloadMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IPreloadMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPreloadMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreloadMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PRELOAD_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IPreloadMessage.class, this);
        this._param = "";
        getDelegate().getDataNode().initWith(reader, META);
    }
}
