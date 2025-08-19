package com.ss.android.ugc.aweme.xsearch.horizontallist;

import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchHorizontal$$PropsSetter extends PreloadedLynxUIGroup$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r6.equals("bounce") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.equals("anchortype") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        if (r6.equals("anchormargin") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if (r6.equals("sessionid") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r6.equals("horizontalstyle") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r6.equals("datalist") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        if (r6.equals("logextra") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0078, code lost:
    
        if (r6.equals("activearea") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.equals("scroll-monitor-tag") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) throws java.lang.NumberFormatException {
        /*
            r4 = this;
            r1 = r5
            com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontal r1 = (com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontal) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1988632153: goto L12;
                case -1797120373: goto L1b;
                case -1383205240: goto L25;
                case -1296109713: goto L2e;
                case -411446853: goto L37;
                case -243422045: goto L45;
                case 607797809: goto L4e;
                case 1088129037: goto L57;
                case 1789770568: goto L60;
                case 2019384140: goto L69;
                case 2044353683: goto L72;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "scroll-monitor-tag"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L7b
            goto Le
        L1b:
            java.lang.String r0 = "not-scroll-to-initial-after-attach"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 1
            goto L40
        L25:
            java.lang.String r0 = "bounce"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L95
            goto Le
        L2e:
            java.lang.String r0 = "anchortype"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9d
            goto Le
        L37:
            java.lang.String r0 = "initial-scroll-index"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 4
        L40:
            r2 = 0
            switch(r0) {
                case 0: goto L7b;
                case 1: goto L83;
                case 2: goto L95;
                case 3: goto L9d;
                case 4: goto La5;
                case 5: goto Lb7;
                case 6: goto Lbf;
                case 7: goto Lc7;
                case 8: goto Lcf;
                case 9: goto Ld7;
                case 10: goto Ldf;
                default: goto L44;
            }
        L44:
            goto Le
        L45:
            java.lang.String r0 = "anchormargin"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lb7
            goto Le
        L4e:
            java.lang.String r0 = "sessionid"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lbf
            goto Le
        L57:
            java.lang.String r0 = "horizontalstyle"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lc7
            goto Le
        L60:
            java.lang.String r0 = "datalist"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lcf
            goto Le
        L69:
            java.lang.String r0 = "logextra"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Ld7
            goto Le
        L72:
            java.lang.String r0 = "activearea"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Ldf
            goto Le
        L7b:
            java.lang.String r0 = r7.getString(r6)
            r1.setScrollMonitorTag(r0)
            return
        L83:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L91
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L91:
            r1.setNotScrollToInitialAfterAttach(r2)
            return
        L95:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.bounceFromLynx(r0)
            return
        L9d:
            java.lang.String r0 = r7.getString(r6)
            r1.anchorTypeFromLynx(r0)
            return
        La5:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lb3
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        Lb3:
            r1.setInitialScrollIndex(r2)
            return
        Lb7:
            java.lang.String r0 = r7.getString(r6)
            r1.anchorMarginFromLynx(r0)
            return
        Lbf:
            java.lang.String r0 = r7.getString(r6)
            r1.setSessionIdStringFromLynx(r0)
            return
        Lc7:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.horizontalStyleFromLynx(r0)
            return
        Lcf:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.bind(r0)
            return
        Ld7:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.logExtraFromLynx(r0)
            return
        Ldf:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r1.activeAreaFromLynx(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontal$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
