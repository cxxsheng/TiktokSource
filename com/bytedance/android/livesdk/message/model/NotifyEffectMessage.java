package com.bytedance.android.livesdk.message.model;

import X.C09WT;
import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.IBackground;
import com.bytedance.android.live.base.model.message.IDynamicConfig;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.ISceneConfig;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.NotifyEffectMessage")
/* loaded from: classes51.dex */
public final class NotifyEffectMessage extends BaseLiveMessage implements INotifyEffectMessage, InterfaceC2508409lX {
    public static final C21247717yi k;
    public long a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("icons")
    public List<? extends ImageModel> c;

    @SerializedName("text")
    public Text d;

    @SerializedName("background")
    public Background e;

    @SerializedName("dynamic_config")
    public C09WT f;

    @SerializedName("scene_config")
    public SceneConfig g;

    @SerializedName("buried_point")
    public Map<String, String> h;

    @SerializedName("text_v2")
    public CombinedText i;

    @SerializedName("support_landscape")
    public boolean j;

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final Map<String, String> getBuriedPoint() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final CombinedText getCombinedText() {
        return this.i;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final boolean getSupportLandscape() {
        return this.j;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final void setBuriedPoint(Map<String, String> map) {
        this.h = map;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final void setSupportLandscape(boolean z) {
        this.j = z;
    }

    @ProtoMessage("webcast.im.NotifyEffectMessage.Background")
    public static final class Background implements IBackground, InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("background_image")
        public ImageModel b;

        @SerializedName("background_color")
        public String c;

        @SerializedName("background_effect")
        public ImageModel d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Background(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
        }

        @Override // com.bytedance.android.live.base.model.message.IBackground
        public final String getBackgroundColor() {
            return this.c;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        @Override // com.bytedance.android.live.base.model.message.IBackground
        public final void setBackgroundColor(String str) {
            this.c = str;
        }

        @Override // com.bytedance.android.live.base.model.message.IBackground
        public final IImageModel getBackground() {
            return this.b;
        }

        @Override // com.bytedance.android.live.base.model.message.IBackground
        public final IImageModel getBackgroundEffect() {
            return this.d;
        }

        public Background() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("background_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1982)), new C21247917yk("background_color", 10, C260390A2g.LIZJ, null), new C21247917yk("background_effect", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1981))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Background.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyEffectMessage.Background");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(Background.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.NotifyEffectMessage.SceneConfig")
    public static final class SceneConfig implements ISceneConfig, InterfaceC2508409lX {
        public static final C21247717yi i;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName(Scene.SCENE_SERVICE)
        public String b;

        @SerializedName("priority")
        public Long c;

        @SerializedName("need_aggregate")
        public Boolean d;

        @SerializedName("aggregate_num")
        public Long e;

        @SerializedName("aggregate_text")
        public Text f;

        @SerializedName("sub_scene")
        public String g;

        @SerializedName("max_wait_time")
        public long h;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SceneConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, i);
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final Long getAggregateNum() {
            return this.e;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final Boolean getNeedAggregate() {
            return this.d;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final Long getPriority() {
            return this.c;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final String getScene() {
            return this.b;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final String getSubScene() {
            return this.g;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final long getValidTime() {
            return this.h;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setAggregateNum(Long l) {
            this.e = l;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setNeedAggregate(Boolean bool) {
            this.d = bool;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setPriority(Long l) {
            this.c = l;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setScene(String str) {
            this.b = str;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setSubScene(String str) {
            this.g = str;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final void setValidTime(long j) {
            this.h = j;
        }

        @Override // com.bytedance.android.live.base.model.message.ISceneConfig
        public final IText getAggregateText() {
            return this.f;
        }

        public SceneConfig() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c0a2z, null);
            C21247917yk c21247917yk3 = new C21247917yk("need_aggregate", 3, C260360A2d.LIZJ, null);
            C21247917yk c21247917yk4 = new C21247917yk("aggregate_num", 4, c0a2z, null);
            C21247917yk c21247917yk5 = new C21247917yk("aggregate_text", 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1990));
            C21247917yk c21247917yk6 = new C21247917yk("sub_scene", 6, c260390A2g, null);
            C21247917yk c21247917yk7 = new C21247917yk("max_wait_time", 7, c0a2z, null);
            int i2 = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SceneConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyEffectMessage.SceneConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i2++;
            } while (i2 < 7);
            i = new C21247717yi(SceneConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final IBackground getBackground() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final IDynamicConfig getDynamicConfig() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final List<IImageModel> getIconList() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final ISceneConfig getSceneConfig() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final long getShowTime() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final IText getText() {
        return this.d;
    }

    public NotifyEffectMessage() {
        this.type = MessageType.NOTIFY_EFFECT;
        this.b = new ReflectiveFlexDataNode(this);
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final long getScenePriority() {
        Long l;
        SceneConfig sceneConfig = this.g;
        if (sceneConfig != null && (l = sceneConfig.c) != null) {
            return l.longValue();
        }
        return 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icons", 2, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(1986));
        C21247917yk c21247917yk2 = new C21247917yk("text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1988));
        C21247917yk c21247917yk3 = new C21247917yk("background", 4, new C21247617yh("webcast.im.NotifyEffectMessage.Background"), AFLambdaS301S0000000_5.get$arr$(1983));
        C21247917yk c21247917yk4 = new C21247917yk("dynamic_config", 5, new C21247617yh("webcast.im.NotifyEffectMessage.DynamicConfig"), AFLambdaS301S0000000_5.get$arr$(1985));
        C21247917yk c21247917yk5 = new C21247917yk("scene_config", 10, new C21247617yh("webcast.im.NotifyEffectMessage.SceneConfig"), AFLambdaS301S0000000_5.get$arr$(1987));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("buried_point", 20, new C1607300ror(c260390A2g, c260390A2g), null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, new C21247917yk("text_v2", 6, new C21247617yh("webcast.data.CombinedText"), AFLambdaS301S0000000_5.get$arr$(1989)), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1984)), c21247917yk3, c21247917yk6, new C21247917yk("support_landscape", 7, C260360A2d.LIZJ, null), c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NotifyEffectMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyEffectMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(NotifyEffectMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.base.model.message.INotifyEffectMessage
    public final void setShowTime(long j) {
        this.a = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotifyEffectMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.NOTIFY_EFFECT;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
    }
}
