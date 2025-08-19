package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A73;
import X.C0A7W;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomFeedData.DrawerConfig")
/* loaded from: classes51.dex */
public final class DrawerConfig implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("avatar_area")
    public AvatarArea b;

    @SerializedName("entrance_icon")
    public EntranceIcon c;

    @SerializedName("entrace_title")
    public EntranceTitle d;

    @SerializedName("arrow_view")
    public C0A73 e;

    @SerializedName("entrance_layout")
    public EntranceLayout f;

    @SerializedName("special_config")
    public SpecialDrawerConfig g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawerConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public final AvatarArea getAvatarArea() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final EntranceIcon getEntranceIcon() {
        return this.c;
    }

    public final EntranceLayout getEntranceLayout() {
        return this.f;
    }

    public final EntranceTitle getEntranceTitle() {
        return this.d;
    }

    @ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.AvatarArea")
    public static final class AvatarArea implements InterfaceC2508409lX {
        public static final C21247717yi c;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("can_show_follow")
        public int b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AvatarArea(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }

        public final int getCanShowFollow() {
            return this.b;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public AvatarArea() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("can_show_follow", 1, C260330A2a.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AvatarArea.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.AvatarArea");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(AvatarArea.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.EntranceIcon")
    public static final class EntranceIcon implements InterfaceC2508409lX {
        public static final C21247717yi f;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("image")
        public ImageModel b;

        @SerializedName("anim_show_method")
        public int c;

        @SerializedName("anim_stop_method")
        public int d;

        @SerializedName("height")
        public String e;

        public final int getAnimShowMethod() {
            return this.c;
        }

        public final int getAnimStopMethod() {
            return this.d;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public final String getHeight() {
            return this.e;
        }

        public final ImageModel getImage() {
            return this.b;
        }

        public EntranceIcon() {
            this.a = new ReflectiveFlexDataNode(this);
            this.e = "22";
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2541));
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("anim_stop_method", 3, c260330A2a, null), new C21247917yk("anim_show_method", 2, c260330A2a, null), new C21247917yk("height", 4, C260390A2g.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EntranceIcon.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceIcon");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            f = new C21247717yi(EntranceIcon.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EntranceIcon(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            this.e = "22";
            reflectiveFlexDataNode.initWith(reader, f);
        }
    }

    @ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.EntranceLayout")
    public static final class EntranceLayout implements InterfaceC2508409lX {
        public static final C21247717yi c;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("layout_params")
        public int b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EntranceLayout(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public final int getLayoutParams() {
            return this.b;
        }

        public EntranceLayout() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("layout_params", 1, C260330A2a.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EntranceLayout.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceLayout");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(EntranceLayout.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.EntranceTitle")
    public static final class EntranceTitle implements InterfaceC2508409lX {
        public static final C21247717yi c;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("text")
        public String b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EntranceTitle(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public final String getText() {
            return this.b;
        }

        public EntranceTitle() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("text", 1, C260390A2g.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EntranceTitle.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceTitle");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(EntranceTitle.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.data.RoomFeedData.DrawerConfig.SpecialConfig")
    public static final class SpecialDrawerConfig implements InterfaceC2508409lX {
        public static final C21247717yi g;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("entrace_title")
        public EntranceTitle b;

        @SerializedName("more_live_tab")
        public Integer c;

        @SerializedName("insert_room_reason")
        public Integer d;

        @SerializedName("freq_info")
        public C0A7W e;

        @SerializedName("current_talent")
        public String f;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SpecialDrawerConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public SpecialDrawerConfig() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("entrace_title", 1, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceTitle"), AFLambdaS301S0000000_5.get$arr$(2542));
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("more_live_tab", 2, c260330A2a, null), c21247917yk, new C21247917yk("insert_room_reason", 3, c260330A2a, null), new C21247917yk("freq_info", 4, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.FreqInfo"), AFLambdaS301S0000000_5.get$arr$(2543)), new C21247917yk("current_talent", 5, C260390A2g.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SpecialDrawerConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.SpecialConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(SpecialDrawerConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public DrawerConfig() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("entrace_title", 3, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceTitle"), AFLambdaS301S0000000_5.get$arr$(2537)), new C21247917yk("arrow_view", 4, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.ArrowView"), AFLambdaS301S0000000_5.get$arr$(2535)), new C21247917yk("entrance_layout", 5, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceLayout"), AFLambdaS301S0000000_5.get$arr$(2539)), new C21247917yk("avatar_area", 1, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.AvatarArea"), AFLambdaS301S0000000_5.get$arr$(2536)), new C21247917yk("entrance_icon", 2, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.EntranceIcon"), AFLambdaS301S0000000_5.get$arr$(2538)), new C21247917yk("special_config", 6, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig.SpecialConfig"), AFLambdaS301S0000000_5.get$arr$(2540))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DrawerConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.DrawerConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(DrawerConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
