package com.bytedance.android.livesdk.message.model;

import X.AnonymousClass1820;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C212608181z;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MemberMessage_EffectConfigBean__ProtoDecoder implements IProtoDecoder<C212608181z> {
    public static final AnonymousClass1820 Companion;
    public static final InterfaceC21248117ym<C212608181z> META;
    public static final InterfaceC21252217zR meta_alignment;
    public static final InterfaceC21252217zR meta_alignment_offset;
    public static final InterfaceC21252217zR meta_anim_asset_id;
    public static final InterfaceC21252217zR meta_animated_badge;
    public static final InterfaceC21252217zR meta_avatar_pos;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_center_anim_asset_id;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_dynamic_image;
    public static final InterfaceC21252217zR meta_effect_scene;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_has_sweep_light;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_max_wait_time;
    public static final InterfaceC21252217zR meta_mp4_anim_asset_id;
    public static final InterfaceC21252217zR meta_piece_values;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_stay_time;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_icon;
    public static final InterfaceC21252217zR meta_text_icon_overlay;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        AnonymousClass1820 anonymousClass1820 = new AnonymousClass1820();
        Companion = anonymousClass1820;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c0a2z, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(156));
        meta_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(157));
        meta_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_pos", 3, c0a2z, null);
        meta_avatar_pos = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("text_icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(158));
        meta_text_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("stay_time", 6, C260330A2a.LIZJ, null);
        meta_stay_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("anim_asset_id", 7, c0a2z, null);
        meta_anim_asset_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("center_anim_asset_id", 14, c0a2z, null);
        meta_center_anim_asset_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("mp4_anim_asset_id", 17, c0a2z, null);
        meta_mp4_anim_asset_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("badge", 8, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(154));
        meta_badge = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("text_icon_overlay", 10, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(159));
        meta_text_icon_overlay = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("animated_badge", 11, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(153));
        meta_animated_badge = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("has_sweep_light", 12, C260360A2d.LIZJ, null);
        meta_has_sweep_light = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("dynamic_image", 15, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(155));
        meta_dynamic_image = c21247917yk14;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk15 = new C21247917yk(MiPushMessage.KEY_EXTRA, 16, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("priority", 18, c0a2z, null);
        meta_priority = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("max_wait_time", 19, c0a2z, null);
        meta_max_wait_time = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("dress_id", 20, c260390A2g, null);
        meta_dress_id = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("alignment", 21, c0a2z, null);
        meta_alignment = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("alignment_offset", 22, c0a2z, null);
        meta_alignment_offset = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("effect_scene", 23, c260390A2g, null);
        meta_effect_scene = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("piece_values", 24, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.TextPiece")), AFLambdaS301S0000000_5.get$arr$(1966));
        meta_piece_values = c21247917yk22;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk21, c21247917yk20, c21247917yk14, c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk, c21247917yk16, c21247917yk10, c21247917yk22, c21247917yk4, c21247917yk11, c21247917yk8, c21247917yk15, c21247917yk12, c21247917yk13, c21247917yk3, c21247917yk18, c21247917yk19, c21247917yk6, c21247917yk9, c21247917yk17};
        MemberMessage_EffectConfigBean__ProtoDecoder$Companion$META$1 memberMessage_EffectConfigBean__ProtoDecoder$Companion$META$1 = new MemberMessage_EffectConfigBean__ProtoDecoder$Companion$META$1(anonymousClass1820);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MemberMessage.EffectConfig");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 22);
        META = new C21247717yi(C212608181z.class, c21247617yh, arrayList, memberMessage_EffectConfigBean__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C212608181z decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return AnonymousClass1820.LIZ(flexDataNode);
    }
}
