package com.ss.android.ugc.aweme.xsearch.cityhorizontal;

import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchHorizontalV2$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r6.equals("data") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r6.equals("sessionid") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        if (r6.equals("logextra") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r2 = r5
            com.ss.android.ugc.aweme.xsearch.cityhorizontal.LynxSearchHorizontalV2 r2 = (com.ss.android.ugc.aweme.xsearch.cityhorizontal.LynxSearchHorizontalV2) r2
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1383205240: goto L12;
                case 3076010: goto L1c;
                case 3492908: goto L25;
                case 607797809: goto L33;
                case 2019384140: goto L3c;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "bounce"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 0
            goto L2e
        L1c:
            java.lang.String r0 = "data"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L57
            goto Le
        L25:
            java.lang.String r0 = "rank"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 2
        L2e:
            r1 = 0
            switch(r0) {
                case 0: goto L45;
                case 1: goto L57;
                case 2: goto L5f;
                case 3: goto L71;
                case 4: goto L79;
                default: goto L32;
            }
        L32:
            goto Le
        L33:
            java.lang.String r0 = "sessionid"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L71
            goto Le
        L3c:
            java.lang.String r0 = "logextra"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L79
            goto Le
        L45:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L53
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L53:
            r2.hasBounce(r1)
            return
        L57:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r2.data(r0)
            return
        L5f:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L6d
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L6d:
            r2.rank(r1)
            return
        L71:
            java.lang.String r0 = r7.getString(r6)
            r2.sessionId(r0)
            return
        L79:
            com.lynx.react.bridge.ReadableMap r0 = r7.getMap(r6)
            r2.logExtra(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.cityhorizontal.LynxSearchHorizontalV2$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
