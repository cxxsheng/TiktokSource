package com.bytedance.android.livesdk.schema;

import X.C1419260mvZ;
import X.C2359291HGy;
import android.net.Uri;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenPkPanelSchemaModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;

/* loaded from: classes25.dex */
public final class OpenPkPanelActionHandler implements IBaseSchemaHandler<OpenPkPanelSchemaModel> {
    public static final C1419260mvZ Companion = new Object() { // from class: X.0mvZ
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_pk_panel");
        }
        return false;
    }

    private final void onPkGuideMsgClick(OpenPkPanelSchemaModel openPkPanelSchemaModel) {
        String guideType;
        String string;
        String toUserGroup;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (openPkPanelSchemaModel == null || (guideType = openPkPanelSchemaModel.getGuideType()) == null) {
            guideType = "";
        }
        linkedHashMap.put("guide_type", guideType);
        if (openPkPanelSchemaModel == null || (string = Integer.valueOf(openPkPanelSchemaModel.getWatchUv()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("watch_uv", string);
        if (openPkPanelSchemaModel != null && (toUserGroup = openPkPanelSchemaModel.getToUserGroup()) != null) {
            str = toUserGroup;
        }
        linkedHashMap.put("to_user_group", str);
        linkedHashMap.putAll(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LIZLLL());
        C2359291HGy.LIZLLL().sendLog("livesdk_pk_guide_toast_click", linkedHashMap, Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[PHI: r5
      0x008c: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:32:0x008a, B:30:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b A[PHI: r7
      0x009b: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:38:0x0099, B:36:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa A[PHI: r7
      0x00aa: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:38:0x0099, B:40:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r10, com.bytedance.android.livesdk.schema.model.OpenPkPanelSchemaModel r11) {
        /*
            r9 = this;
            r4 = 0
            if (r10 != 0) goto L4
            return r4
        L4:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handle guideType="
            r1.append(r0)
            r6 = 0
            if (r11 == 0) goto Lb4
            java.lang.String r0 = r11.getGuideType()
        L14:
            r1.append(r0)
            java.lang.String r0 = " watchUv="
            r1.append(r0)
            if (r11 == 0) goto Lb1
            int r0 = r11.getWatchUv()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L26:
            r1.append(r0)
            java.lang.String r0 = " toUserGroup="
            r1.append(r0)
            if (r11 == 0) goto Laf
            java.lang.String r0 = r11.getToUserGroup()
        L34:
            r1.append(r0)
            java.lang.String r0 = " page="
            r1.append(r0)
            if (r11 == 0) goto Lad
            java.lang.String r0 = r11.getPage()
        L42:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "OpenPkPanelActionHandler"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 0
            r2 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r6, r0, r2)
            r1 = 1
            if (r0 == 0) goto La9
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto La9
            r9.onPkGuideMsgClick(r11)
            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
            if (r0 == 0) goto La9
            X.0o0d r3 = r0.getControlServiceExternal()
            if (r3 == 0) goto La9
            java.lang.String r8 = ""
            if (r11 == 0) goto L89
            java.lang.String r5 = r11.getGuideType()
            if (r5 != 0) goto L8c
        L89:
            r5 = r8
            if (r11 == 0) goto L90
        L8c:
            int r4 = r11.getWatchUv()
        L90:
            if (r11 == 0) goto L98
            java.lang.String r7 = r11.getToUserGroup()
            if (r7 != 0) goto L9b
        L98:
            r7 = r8
            if (r11 == 0) goto Laa
        L9b:
            java.lang.String r0 = r11.getPage()
            if (r0 == 0) goto Laa
            r8 = r0
        La2:
            java.lang.Integer r6 = r11.getTabType()
        La6:
            r3.LJI(r4, r5, r6, r7, r8)
        La9:
            return r1
        Laa:
            if (r11 == 0) goto La6
            goto La2
        Lad:
            r0 = r6
            goto L42
        Laf:
            r0 = r6
            goto L34
        Lb1:
            r0 = r6
            goto L26
        Lb4:
            r0 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.OpenPkPanelActionHandler.handle(android.content.Context, com.bytedance.android.livesdk.schema.model.OpenPkPanelSchemaModel):boolean");
    }
}
