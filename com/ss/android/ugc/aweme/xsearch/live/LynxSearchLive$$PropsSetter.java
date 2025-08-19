package com.ss.android.ugc.aweme.xsearch.live;

import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchLive$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r6.equals("objectfit") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r6.equals("awemeindex") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.equals("poster") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r6.equals("muted") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r6.equals("sessionid") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r6.equals("isplayclip") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r6.equals("autoplay") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        if (r6.equals("logextra") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r6.equals("btm_info") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.ss.android.ugc.aweme.xsearch.live.LynxSearchLive r1 = (com.ss.android.ugc.aweme.xsearch.live.LynxSearchLive) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1992012396: goto L12;
                case -1489589134: goto L1c;
                case -1344928661: goto L25;
                case -982450867: goto L2e;
                case 104264043: goto L37;
                case 607797809: goto L40;
                case 1021294510: goto L49;
                case 1439562083: goto L52;
                case 1942185571: goto L5b;
                case 2019384140: goto L6a;
                case 2079481874: goto L73;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "duration"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r2 = 0
            goto L65
        L1c:
            java.lang.String r0 = "objectfit"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L84
            goto Le
        L25:
            java.lang.String r0 = "awemeindex"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L8c
            goto Le
        L2e:
            java.lang.String r0 = "poster"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L94
            goto Le
        L37:
            java.lang.String r0 = "muted"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9c
            goto Le
        L40:
            java.lang.String r0 = "sessionid"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La4
            goto Le
        L49:
            java.lang.String r0 = "isplayclip"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lac
            goto Le
        L52:
            java.lang.String r0 = "autoplay"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lb4
            goto Le
        L5b:
            java.lang.String r0 = "startplaytime"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r2 = 8
        L65:
            r0 = 0
            switch(r2) {
                case 0: goto L7c;
                case 1: goto L84;
                case 2: goto L8c;
                case 3: goto L94;
                case 4: goto L9c;
                case 5: goto La4;
                case 6: goto Lac;
                case 7: goto Lb4;
                case 8: goto Lbc;
                case 9: goto Lc4;
                case 10: goto Lcc;
                default: goto L69;
            }
        L69:
            goto Le
        L6a:
            java.lang.String r0 = "logextra"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lc4
            goto Le
        L73:
            java.lang.String r0 = "btm_info"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lcc
            goto Le
        L7c:
            float r0 = r7.getFloat(r6, r0)
            r1.setDuration(r0)
            return
        L84:
            java.lang.String r0 = r7.getString(r6)
            r1.setObjectFit(r0)
            return
        L8c:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.setAwemeIndex(r0)
            return
        L94:
            java.lang.String r0 = r7.getString(r6)
            r1.setPoster(r0)
            return
        L9c:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setMuted(r0)
            return
        La4:
            java.lang.String r0 = r7.getString(r6)
            r1.setSessionId(r0)
            return
        Lac:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setIsPlayClip(r0)
            return
        Lb4:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setAutoPlay(r0)
            return
        Lbc:
            float r0 = r7.getFloat(r6, r0)
            r1.setStartPlayTime(r0)
            return
        Lc4:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.setLogExtra(r0)
            return
        Lcc:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.setBtmInfo(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.live.LynxSearchLive$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
