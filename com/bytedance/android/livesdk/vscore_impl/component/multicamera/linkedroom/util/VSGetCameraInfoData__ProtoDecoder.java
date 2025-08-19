package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262800ABn;
import X.C262810ABo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSGetCameraInfoData__ProtoDecoder implements IProtoDecoder<C262810ABo> {
    public static final C262800ABn Companion;
    public static final InterfaceC21248117ym<C262810ABo> META;
    public static final InterfaceC21252217zR meta_entry_linked_room_sub_title_text;
    public static final InterfaceC21252217zR meta_entry_linked_room_title_text;
    public static final InterfaceC21252217zR meta_entry_multi_camera_sub_title_text;
    public static final InterfaceC21252217zR meta_entry_multi_camera_title_text;
    public static final InterfaceC21252217zR meta_vs_camera_infos;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262800ABn c262800ABn = new C262800ABn();
        Companion = c262800ABn;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("entry_linked_room_sub_title_text", 4, c260390A2g, null);
        meta_entry_linked_room_sub_title_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("entry_linked_room_title_text", 2, c260390A2g, null);
        meta_entry_linked_room_title_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("entry_multi_camera_title_text", 3, c260390A2g, null);
        meta_entry_multi_camera_title_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("entry_multi_camera_sub_title_text", 5, c260390A2g, null);
        meta_entry_multi_camera_sub_title_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("vs_camera_infos", 1, new C1607280rop(new C21247617yh("webcast.data.VSCameraInfo")), AFLambdaS301S0000000_5.get$arr$(2359));
        meta_vs_camera_infos = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk3};
        VSGetCameraInfoData__ProtoDecoder$Companion$META$1 vSGetCameraInfoData__ProtoDecoder$Companion$META$1 = new VSGetCameraInfoData__ProtoDecoder$Companion$META$1(c262800ABn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.CameraInfosResponse.Entry");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C262810ABo.class, c21247617yh, arrayList, vSGetCameraInfoData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C262810ABo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262800ABn.LIZ(flexDataNode);
    }
}
