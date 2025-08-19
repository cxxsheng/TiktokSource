package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AC4;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ItemComment__ProtoDecoder implements IProtoDecoder<ItemComment> {
    public static final C0AC4 Companion;
    public static final InterfaceC21248117ym<ItemComment> META;
    public static final InterfaceC21252217zR meta_item_comment_icon_dark;
    public static final InterfaceC21252217zR meta_item_comment_icon_light;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC4 c0ac4 = new C0AC4();
        Companion = c0ac4;
        C21247917yk c21247917yk = new C21247917yk("item_comment_icon_dark", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2937));
        meta_item_comment_icon_dark = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_comment_icon_light", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2938));
        meta_item_comment_icon_light = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ItemComment__ProtoDecoder$Companion$META$1 itemComment__ProtoDecoder$Companion$META$1 = new ItemComment__ProtoDecoder$Companion$META$1(c0ac4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ItemComment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ItemComment.class, c21247617yh, arrayList, itemComment__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ItemComment decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC4.LIZ(flexDataNode);
    }
}
