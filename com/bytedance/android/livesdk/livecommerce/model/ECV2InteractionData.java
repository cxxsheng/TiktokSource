package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A30;
import X.C0A31;
import X.C0A32;
import X.C0A33;
import X.C0A34;
import X.C0A35;
import X.C0A36;
import X.C0A37;
import X.C0A38;
import X.C0A39;
import X.C0A3V;
import X.C0A3W;
import X.C0A3X;
import X.C0A3Y;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C260540A2v;
import X.C260550A2w;
import X.C260560A2x;
import X.C260570A2y;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.InteractionData")
/* loaded from: classes51.dex */
public final class ECV2InteractionData implements InterfaceC2508409lX {
    public static final C0A38 Companion = new Object() { // from class: X.0A38
    };
    public static final InterfaceC21248117ym<ECV2InteractionData> META;
    public static final InterfaceC21252217zR meta_contents;
    public static final InterfaceC21252217zR meta_full;

    @SerializedName("contents")
    public List<InteractionContent> contents;
    public transient FlexDataNode dataNode;

    @SerializedName("full")
    public boolean full;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2InteractionData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.contents == null) {
            this.contents = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    @ProtoMessage("live.BizActionMeta")
    public static final class BizActionMeta implements InterfaceC2508409lX {
        public static final C260570A2y Companion = new Object() { // from class: X.0A2y
        };
        public static final InterfaceC21248117ym<BizActionMeta> META;
        public static final InterfaceC21252217zR meta_action_name;
        public static final InterfaceC21252217zR meta_action_param;

        @SerializedName("action_name")
        public String actionName;

        @SerializedName("action_param")
        public String actionParam;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BizActionMeta(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public BizActionMeta() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2y] */
        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("action_name", 1, c260390A2g, null);
            meta_action_name = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("action_param", 2, c260390A2g, null);
            meta_action_param = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BizActionMeta.class));
            C21247617yh c21247617yh = new C21247617yh("live.BizActionMeta");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(BizActionMeta.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ElementAvatar")
    public static final class ElementAvatar implements InterfaceC2508409lX {
        public static final C0A39 Companion = new Object() { // from class: X.0A39
        };
        public static final InterfaceC21248117ym<ElementAvatar> META;
        public static final InterfaceC21252217zR meta_avatar;
        public transient FlexDataNode dataNode;

        @SerializedName("avatar")
        public UrlImage image;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementAvatar(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementAvatar() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A39] */
        static {
            C21247917yk c21247917yk = new C21247917yk("avatar", 1, new C21247617yh("live.UrlImage"), AFLambdaS301S0000000_5.get$arr$(1184));
            meta_avatar = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementAvatar.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementAvatar");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            META = new C21247717yi(ElementAvatar.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ElementBlank")
    public static final class ElementBlank implements InterfaceC2508409lX {
        public static final C0A31 Companion = new Object() { // from class: X.0A31
        };
        public static final InterfaceC21248117ym<ElementBlank> META;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementBlank(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementBlank() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A31] */
        static {
            C21247917yk c21247917yk = new C21247917yk("width", 1, C0A2Z.LIZJ, null);
            meta_width = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementBlank.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementBlank");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            META = new C21247717yi(ElementBlank.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ElementImage")
    public static final class ElementImage implements InterfaceC2508409lX {
        public static final C0A3V Companion = new Object() { // from class: X.0A3V
        };
        public static final InterfaceC21248117ym<ElementImage> META;
        public static final InterfaceC21252217zR meta_bubble;
        public static final InterfaceC21252217zR meta_image;

        @SerializedName("bubble")
        public ElementImageBubble bubble;
        public transient FlexDataNode dataNode;

        @SerializedName("image")
        public UrlImage image;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementImage(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementImage() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3V] */
        static {
            C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("live.UrlImage"), AFLambdaS301S0000000_5.get$arr$(1186));
            meta_image = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("bubble", 2, new C21247617yh("live.ElementImageBubble"), AFLambdaS301S0000000_5.get$arr$(1185));
            meta_bubble = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementImage.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementImage");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(ElementImage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ElementImageBubble")
    public static final class ElementImageBubble implements InterfaceC2508409lX {
        public static final C0A3W Companion = new Object() { // from class: X.0A3W
        };
        public static final InterfaceC21248117ym<ElementImageBubble> META;
        public static final InterfaceC21252217zR meta_background_color;
        public static final InterfaceC21252217zR meta_border_color;
        public static final InterfaceC21252217zR meta_border_radius;
        public static final InterfaceC21252217zR meta_color;
        public static final InterfaceC21252217zR meta_font_size;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_horizontal_padding;
        public static final InterfaceC21252217zR meta_text;

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("border_color")
        public String borderColor;

        @SerializedName("border_radius")
        public long borderRadius;

        @SerializedName("color")
        public String color;
        public transient FlexDataNode dataNode;

        @SerializedName("font_size")
        public long fontSize;

        @SerializedName("height")
        public long height;

        @SerializedName("horizontal_padding")
        public long horizontalPadding;

        @SerializedName("text")
        public String text;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementImageBubble(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementImageBubble() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3W] */
        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("height", 1, c0a2z, null);
            meta_height = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("border_radius", 2, c0a2z, null);
            meta_border_radius = c21247917yk2;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("background_color", 3, c260390A2g, null);
            meta_background_color = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("border_color", 4, c260390A2g, null);
            meta_border_color = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("text", 5, c260390A2g, null);
            meta_text = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("font_size", 6, c0a2z, null);
            meta_font_size = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("color", 7, c260390A2g, null);
            meta_color = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("horizontal_padding", 8, c0a2z, null);
            meta_horizontal_padding = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk8};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementImageBubble.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementImageBubble");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            META = new C21247717yi(ElementImageBubble.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ElementText")
    public static final class ElementText implements InterfaceC2508409lX {
        public static final C0A3Y Companion = new Object() { // from class: X.0A3Y
        };
        public static final InterfaceC21248117ym<ElementText> META;
        public static final InterfaceC21252217zR meta_background;
        public static final InterfaceC21252217zR meta_bold;
        public static final InterfaceC21252217zR meta_color;
        public static final InterfaceC21252217zR meta_ellipsis;
        public static final InterfaceC21252217zR meta_max_width;
        public static final InterfaceC21252217zR meta_size;
        public static final InterfaceC21252217zR meta_text;

        @SerializedName("bold")
        public boolean bold;

        @SerializedName("color")
        public String color;
        public transient FlexDataNode dataNode;

        @SerializedName("ellipsis")
        public boolean ellipsis;

        @SerializedName("background")
        public UrlImage image;

        @SerializedName("max_width")
        public long maxWidth;

        @SerializedName("size")
        public Long size;

        @SerializedName("text")
        public String text;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementText(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementText() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3Y] */
        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
            meta_text = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("color", 2, c260390A2g, null);
            meta_color = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("size", 3, c0a2z, null);
            meta_size = c21247917yk3;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("bold", 4, c260360A2d, null);
            meta_bold = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("background", 5, new C21247617yh("live.UrlImage"), AFLambdaS301S0000000_5.get$arr$(1187));
            meta_background = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("max_width", 6, c0a2z, null);
            meta_max_width = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("ellipsis", 7, c260360A2d, null);
            meta_ellipsis = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementText.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementText");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247717yi(ElementText.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.InteractionAvatar")
    public static final class InteractionAvatar implements InterfaceC2508409lX {
        public static final C260540A2v Companion = new Object() { // from class: X.0A2v
        };
        public static final InterfaceC21248117ym<InteractionAvatar> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_url_list;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("height")
        public int height;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public InteractionAvatar(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.urlList == null) {
                this.urlList = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public InteractionAvatar() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2v] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
            meta_url_list = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("width", 2, c260330A2a, null);
            meta_width = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("height", 3, c260330A2a, null);
            meta_height = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionAvatar.class));
            C21247617yh c21247617yh = new C21247617yh("live.InteractionAvatar");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(InteractionAvatar.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.InteractionContent")
    public static final class InteractionContent implements InterfaceC2508409lX {
        public static final C0A35 Companion = new Object() { // from class: X.0A35
        };
        public static final InterfaceC21248117ym<InteractionContent> META;
        public static final InterfaceC21252217zR meta_action;
        public static final InterfaceC21252217zR meta_bg_colors;
        public static final InterfaceC21252217zR meta_check;
        public static final InterfaceC21252217zR meta_content;
        public static final InterfaceC21252217zR meta_event_param;
        public static final InterfaceC21252217zR meta_loop_count;
        public static final InterfaceC21252217zR meta_priority;
        public static final InterfaceC21252217zR meta_product;
        public static final InterfaceC21252217zR meta_rows;

        @SerializedName("action")
        public ListAction action;

        @SerializedName("bg_colors")
        public List<String> bgColors;

        @SerializedName("check")
        public InteractionContentCheck check;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public List<InteractionElement> content;
        public transient FlexDataNode dataNode;

        @SerializedName("event_param")
        public Map<String, String> eventParam;

        @SerializedName("loop_count")
        public int loopCount;

        @SerializedName("priority")
        public int priority;

        @SerializedName("product")
        public MessageProduct product;

        @SerializedName("rows")
        public List<ListTopInteractionRow> rows;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public InteractionContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.content == null) {
                this.content = new ArrayList();
            }
            if (this.eventParam == null) {
                this.eventParam = new LinkedHashMap();
            }
            if (this.rows == null) {
                this.rows = new ArrayList();
            }
            if (this.bgColors == null) {
                this.bgColors = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public InteractionContent() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A35] */
        static {
            C21247917yk c21247917yk = new C21247917yk("check", 1, new C21247617yh("live.InteractionContentCheck"), AFLambdaS301S0000000_5.get$arr$(1189));
            meta_check = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c260330A2a, null);
            meta_priority = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("loop_count", 3, c260330A2a, null);
            meta_loop_count = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, new C1607280rop(new C21247617yh("live.InteractionElement")), AFLambdaS301S0000000_5.get$arr$(1190));
            meta_content = c21247917yk4;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk5 = new C21247917yk("event_param", 5, new C1607300ror(c260390A2g, c260390A2g), null);
            meta_event_param = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("product", 8, new C21247617yh("live.MessageProduct"), AFLambdaS301S0000000_5.get$arr$(1191));
            meta_product = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("rows", 6, new C1607280rop(new C21247617yh("live.ListTopInteractionRow")), AFLambdaS301S0000000_5.get$arr$(1192));
            meta_rows = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("action", 9, new C21247617yh("live.ListAction"), AFLambdaS301S0000000_5.get$arr$(1188));
            meta_action = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("bg_colors", 7, new C1607280rop(c260390A2g), null);
            meta_bg_colors = c21247917yk9;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk8, c21247917yk, c21247917yk2, c21247917yk7, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionContent.class));
            C21247617yh c21247617yh = new C21247617yh("live.InteractionContent");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 9);
            META = new C21247717yi(InteractionContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.InteractionContentCheck")
    public static final class InteractionContentCheck implements InterfaceC2508409lX {
        public static final C0A32 Companion = new Object() { // from class: X.0A32
        };
        public static final InterfaceC21248117ym<InteractionContentCheck> META;
        public static final InterfaceC21252217zR meta_index;
        public static final InterfaceC21252217zR meta_product_id;
        public transient FlexDataNode dataNode;

        @SerializedName("index")
        public int index;

        @SerializedName("product_id")
        public long product_id;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public InteractionContentCheck(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public InteractionContentCheck() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A32] */
        static {
            C21247917yk c21247917yk = new C21247917yk("product_id", 1, C0A2Z.LIZJ, null);
            meta_product_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("index", 2, C260330A2a.LIZJ, null);
            meta_index = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionContentCheck.class));
            C21247617yh c21247617yh = new C21247617yh("live.InteractionContentCheck");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(InteractionContentCheck.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.InteractionElement")
    public static final class InteractionElement implements InterfaceC2508409lX {
        public static final C0A37 Companion = new Object() { // from class: X.0A37
        };
        public static final InterfaceC21248117ym<InteractionElement> META;
        public static final InterfaceC21252217zR meta_avatars;
        public static final InterfaceC21252217zR meta_avatars_v2;
        public static final InterfaceC21252217zR meta_blank_v2;
        public static final InterfaceC21252217zR meta_blank_width;
        public static final InterfaceC21252217zR meta_element_type;
        public static final InterfaceC21252217zR meta_image_v2;
        public static final InterfaceC21252217zR meta_loop_text;
        public static final InterfaceC21252217zR meta_text;
        public static final InterfaceC21252217zR meta_text_color;
        public static final InterfaceC21252217zR meta_text_size;
        public static final InterfaceC21252217zR meta_text_v2;

        @SerializedName("avatars")
        public InteractionAvatar avatars;

        @SerializedName("blank_width")
        public int blankWidth;
        public transient FlexDataNode dataNode;

        @SerializedName("avatars_v2")
        public ElementAvatar elementAvatar;

        @SerializedName("blank_v2")
        public ElementBlank elementBlank;

        @SerializedName("image_v2")
        public ElementImage elementImage;

        @SerializedName("loop_text")
        public ElementLoopText elementLoopText;

        @SerializedName("text_v2")
        public ElementText elementTextV2;

        @SerializedName("element_type")
        public int elementType;

        @SerializedName("text")
        public String text;

        @SerializedName("text_color")
        public String textColor;

        @SerializedName("text_size")
        public Integer textSize;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public InteractionElement(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public InteractionElement() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A37] */
        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("element_type", 1, c260330A2a, null);
            meta_element_type = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
            meta_text = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("text_color", 3, c260390A2g, null);
            meta_text_color = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("text_size", 6, c260330A2a, null);
            meta_text_size = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("avatars", 4, new C21247617yh("live.InteractionAvatar"), AFLambdaS301S0000000_5.get$arr$(1193));
            meta_avatars = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("blank_width", 5, c260330A2a, null);
            meta_blank_width = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("text_v2", 20, new C21247617yh("live.ElementText"), AFLambdaS301S0000000_5.get$arr$(1198));
            meta_text_v2 = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("blank_v2", 21, new C21247617yh("live.ElementBlank"), AFLambdaS301S0000000_5.get$arr$(1195));
            meta_blank_v2 = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("avatars_v2", 23, new C21247617yh("live.ElementAvatar"), AFLambdaS301S0000000_5.get$arr$(1194));
            meta_avatars_v2 = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("image_v2", 24, new C21247617yh("live.ElementImage"), AFLambdaS301S0000000_5.get$arr$(1196));
            meta_image_v2 = c21247917yk10;
            C21247917yk c21247917yk11 = new C21247917yk("loop_text", 29, new C21247617yh("live.ElementLoopText"), AFLambdaS301S0000000_5.get$arr$(1197));
            meta_loop_text = c21247917yk11;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk10, c21247917yk4, c21247917yk6, c21247917yk9, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk11, c21247917yk8, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionElement.class));
            C21247617yh c21247617yh = new C21247617yh("live.InteractionElement");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 11);
            META = new C21247717yi(InteractionElement.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.JumpActionMeta")
    public static final class JumpActionMeta implements InterfaceC2508409lX {
        public static final C260550A2w Companion = new Object() { // from class: X.0A2w
        };
        public static final InterfaceC21248117ym<JumpActionMeta> META;
        public static final InterfaceC21252217zR meta_append_params_type;
        public static final InterfaceC21252217zR meta_url;

        @SerializedName("append_params_type")
        public Long appendParamsType;
        public transient FlexDataNode dataNode;

        @SerializedName("url")
        public String url;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public JumpActionMeta(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public JumpActionMeta() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2w] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url", 1, C260390A2g.LIZJ, null);
            meta_url = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("append_params_type", 2, C0A2Z.LIZJ, null);
            meta_append_params_type = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(JumpActionMeta.class));
            C21247617yh c21247617yh = new C21247617yh("live.JumpActionMeta");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(JumpActionMeta.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ListAction")
    public static final class ListAction implements InterfaceC2508409lX {
        public static final C260560A2x Companion = new Object() { // from class: X.0A2x
        };
        public static final InterfaceC21248117ym<ListAction> META;
        public static final InterfaceC21252217zR meta_action_type;
        public static final InterfaceC21252217zR meta_biz_action;
        public static final InterfaceC21252217zR meta_jump_action;

        @SerializedName("action_type")
        public Long actionType;

        @SerializedName("biz_action")
        public BizActionMeta bizAction;
        public transient FlexDataNode dataNode;

        @SerializedName("jump_action")
        public JumpActionMeta jumpAction;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ListAction(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ListAction() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2x] */
        static {
            C21247917yk c21247917yk = new C21247917yk("action_type", 1, C0A2Z.LIZJ, null);
            meta_action_type = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("biz_action", 2, new C21247617yh("live.BizActionMeta"), AFLambdaS301S0000000_5.get$arr$(1199));
            meta_biz_action = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("jump_action", 3, new C21247617yh("live.JumpActionMeta"), AFLambdaS301S0000000_5.get$arr$(1200));
            meta_jump_action = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListAction.class));
            C21247617yh c21247617yh = new C21247617yh("live.ListAction");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(ListAction.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ListTopInteractionRow")
    public static final class ListTopInteractionRow implements InterfaceC2508409lX {
        public static final C0A36 Companion = new Object() { // from class: X.0A36
        };
        public static final InterfaceC21248117ym<ListTopInteractionRow> META;
        public static final InterfaceC21252217zR meta_content;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public List<InteractionElement> content;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ListTopInteractionRow(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.content == null) {
                this.content = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ListTopInteractionRow() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A36] */
        static {
            C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, new C1607280rop(new C21247617yh("live.InteractionElement")), AFLambdaS301S0000000_5.get$arr$(1201));
            meta_content = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListTopInteractionRow.class));
            C21247617yh c21247617yh = new C21247617yh("live.ListTopInteractionRow");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            META = new C21247717yi(ListTopInteractionRow.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.MessageProduct")
    public static final class MessageProduct implements InterfaceC2508409lX {
        public static final C0A34 Companion = new Object() { // from class: X.0A34
        };
        public static final InterfaceC21248117ym<MessageProduct> META;
        public static final InterfaceC21252217zR meta_cover;
        public static final InterfaceC21252217zR meta_index;
        public static final InterfaceC21252217zR meta_show_index;

        @SerializedName("cover")
        public ProductCover cover;
        public transient FlexDataNode dataNode;

        @SerializedName("index")
        public int index;

        @SerializedName("show_index")
        public boolean showIndex;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MessageProduct(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public MessageProduct() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A34] */
        static {
            C21247917yk c21247917yk = new C21247917yk("cover", 1, new C21247617yh("live.ProductCover"), AFLambdaS301S0000000_5.get$arr$(1202));
            meta_cover = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("show_index", 2, C260360A2d.LIZJ, null);
            meta_show_index = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("index", 3, C260330A2a.LIZJ, null);
            meta_index = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MessageProduct.class));
            C21247617yh c21247617yh = new C21247617yh("live.MessageProduct");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(MessageProduct.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.ProductCover")
    public static final class ProductCover implements InterfaceC2508409lX {
        public static final C0A33 Companion = new Object() { // from class: X.0A33
        };
        public static final InterfaceC21248117ym<ProductCover> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_url_list;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("height")
        public int height;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ProductCover(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.urlList == null) {
                this.urlList = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ProductCover() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A33] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
            meta_url_list = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("width", 2, c0a2z, null);
            meta_width = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("height", 3, c0a2z, null);
            meta_height = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductCover.class));
            C21247617yh c21247617yh = new C21247617yh("live.ProductCover");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(ProductCover.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.UrlImage")
    public static final class UrlImage implements InterfaceC2508409lX {
        public static final C0A30 Companion = new Object() { // from class: X.0A30
        };
        public static final InterfaceC21248117ym<UrlImage> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_url_list;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("height")
        public int height;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public UrlImage(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.urlList == null) {
                this.urlList = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public UrlImage() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A30] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
            meta_url_list = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("width", 2, c0a2z, null);
            meta_width = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("height", 3, c0a2z, null);
            meta_height = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UrlImage.class));
            C21247617yh c21247617yh = new C21247617yh("live.UrlImage");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(UrlImage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public ECV2InteractionData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    @ProtoMessage("live.ElementLoopText")
    public static final class ElementLoopText implements InterfaceC2508409lX {
        public static final C0A3X Companion = new Object() { // from class: X.0A3X
        };
        public static final InterfaceC21248117ym<ElementLoopText> META;
        public static final InterfaceC21252217zR meta_anim_gap;
        public static final InterfaceC21252217zR meta_bold;
        public static final InterfaceC21252217zR meta_color;
        public static final InterfaceC21252217zR meta_size;
        public static final InterfaceC21252217zR meta_texts;

        @SerializedName("anim_gap")
        public long animGap;

        @SerializedName("bold")
        public boolean bold;
        public transient FlexDataNode dataNode;

        @SerializedName("texts")
        public List<String> loopText;

        @SerializedName("color")
        public String textColor;

        @SerializedName("size")
        public int textSize;

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ElementLoopText() {
            this.textSize = 12;
            this.animGap = 200L;
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3X] */
        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("texts", 1, new C1607280rop(c260390A2g), null);
            meta_texts = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("color", 2, c260390A2g, null);
            meta_color = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("size", 3, c0a2z, null);
            meta_size = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("bold", 4, C260360A2d.LIZJ, null);
            meta_bold = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("anim_gap", 5, c0a2z, null);
            meta_anim_gap = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ElementLoopText.class));
            C21247617yh c21247617yh = new C21247617yh("live.ElementLoopText");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247717yi(ElementLoopText.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ElementLoopText(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.textSize = 12;
            this.animGap = 200L;
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.loopText == null) {
                this.loopText = new ArrayList();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A38] */
    static {
        C21247917yk c21247917yk = new C21247917yk("full", 1, C260360A2d.LIZJ, null);
        meta_full = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("contents", 2, new C1607280rop(new C21247617yh("live.InteractionContent")), AFLambdaS301S0000000_5.get$arr$(1183));
        meta_contents = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2InteractionData.class));
        C21247617yh c21247617yh = new C21247617yh("live.InteractionData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ECV2InteractionData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
