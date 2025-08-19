package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABP;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentSpecialEffectData__ProtoDecoder implements IProtoDecoder<CommentSpecialEffectData> {
    public static final C0ABP Companion;
    public static final InterfaceC21248117ym<CommentSpecialEffectData> META;
    public static final InterfaceC21252217zR meta_comment_special_effect_type;
    public static final InterfaceC21252217zR meta_effect_type_sdk_key;
    public static final InterfaceC21252217zR meta_masked_offset_list;
    public static final InterfaceC21252217zR meta_max_comment_count_per_effect;
    public static final InterfaceC21252217zR meta_special_effect_interval;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABP c0abp = new C0ABP();
        Companion = c0abp;
        C21247917yk c21247917yk = new C21247917yk("comment_special_effect_type", 1, C260330A2a.LIZJ, null);
        meta_comment_special_effect_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_type_sdk_key", 5, C260390A2g.LIZJ, null);
        meta_effect_type_sdk_key = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("masked_offset_list", 3, new C1607280rop(new C21247617yh("webcast.data.CommentSpecialEffectData.TimeRange")), AFLambdaS301S0000000_5.get$arr$(2835));
        meta_masked_offset_list = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("max_comment_count_per_effect", 6, c0a2z, null);
        meta_max_comment_count_per_effect = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("special_effect_interval", 4, c0a2z, null);
        meta_special_effect_interval = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk5};
        CommentSpecialEffectData__ProtoDecoder$Companion$META$1 commentSpecialEffectData__ProtoDecoder$Companion$META$1 = new CommentSpecialEffectData__ProtoDecoder$Companion$META$1(c0abp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentSpecialEffectData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(CommentSpecialEffectData.class, c21247617yh, arrayList, arrayList2, commentSpecialEffectData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentSpecialEffectData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABP.LIZ(flexDataNode);
    }
}
