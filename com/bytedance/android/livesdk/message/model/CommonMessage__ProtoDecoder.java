package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2483709hY;
import X.C2483809hZ;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonMessage__ProtoDecoder implements IProtoDecoder<C2483709hY> {
    public static final C2483809hZ Companion;
    public static final InterfaceC21248117ym<C2483709hY> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2483809hZ c2483809hZ = new C2483809hZ();
        Companion = c2483809hZ;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1411));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 3, C260390A2g.LIZJ, null);
        meta_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("public_area_common", 4, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1410));
        meta_public_area_common = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1409));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        CommonMessage__ProtoDecoder$Companion$META$1 commonMessage__ProtoDecoder$Companion$META$1 = new CommonMessage__ProtoDecoder$Companion$META$1(c2483809hZ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonTextMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2483709hY.class, c21247617yh, arrayList, commonMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2483709hY decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2483809hZ.LIZ(flexDataNode);
    }
}
