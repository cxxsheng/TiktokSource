package com.bytedance.ies.xelement.live;

import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxLiveLight$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r6.equals("objectfit") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r6.equals("qualities") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.equals("biz-domain") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r6.equals(com.bytedance.scene.Scene.SCENE_SERVICE) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (r6.equals("log-extra") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        if (r6.equals("room-id") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        if (r6.equals("stream-data") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r6.equals("in-list") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.bytedance.ies.xelement.live.LynxLiveLight r1 = (com.bytedance.ies.xelement.live.LynxLiveLight) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -2109027583: goto L12;
                case -1489589134: goto L1c;
                case -1247523363: goto L25;
                case -756386114: goto L2e;
                case -350033731: goto L37;
                case 3363353: goto L41;
                case 109254796: goto L4f;
                case 850708551: goto L58;
                case 1379844941: goto L61;
                case 1580822999: goto L6a;
                case 1892693062: goto L73;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "android-share"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 0
            goto L4a
        L1c:
            java.lang.String r0 = "objectfit"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L8e
            goto Le
        L25:
            java.lang.String r0 = "qualities"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L96
            goto Le
        L2e:
            java.lang.String r0 = "biz-domain"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9e
            goto Le
        L37:
            java.lang.String r0 = "custom-player"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 4
            goto L4a
        L41:
            java.lang.String r0 = "mute"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 5
        L4a:
            r2 = 0
            switch(r0) {
                case 0: goto L7c;
                case 1: goto L8e;
                case 2: goto L96;
                case 3: goto L9e;
                case 4: goto La6;
                case 5: goto Lb8;
                case 6: goto Lca;
                case 7: goto Ld2;
                case 8: goto Lda;
                case 9: goto Le2;
                case 10: goto Lea;
                default: goto L4e;
            }
        L4e:
            goto Le
        L4f:
            java.lang.String r0 = "scene"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lca
            goto Le
        L58:
            java.lang.String r0 = "log-extra"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Ld2
            goto Le
        L61:
            java.lang.String r0 = "room-id"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lda
            goto Le
        L6a:
            java.lang.String r0 = "stream-data"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Le2
            goto Le
        L73:
            java.lang.String r0 = "in-list"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lea
            goto Le
        L7c:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L8a
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L8a:
            r1.setShareToOther(r2)
            return
        L8e:
            java.lang.String r0 = r7.getString(r6)
            r1.setObjectfit(r0)
            return
        L96:
            java.lang.String r0 = r7.getString(r6)
            r1.setQualities(r0)
            return
        L9e:
            java.lang.String r0 = r7.getString(r6)
            r1.setBizDomain(r0)
            return
        La6:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lb4
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Lb4:
            r1.setCustomPlayer(r2)
            return
        Lb8:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lc6
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Lc6:
            r1.setVolume(r2)
            return
        Lca:
            java.lang.String r0 = r7.getString(r6)
            r1.setPage(r0)
            return
        Ld2:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.setLogExtra(r0)
            return
        Lda:
            java.lang.String r0 = r7.getString(r6)
            r1.setRoomId(r0)
            return
        Le2:
            java.lang.String r0 = r7.getString(r6)
            r1.setStreamData(r0)
            return
        Lea:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setInList(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.live.LynxLiveLight$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
