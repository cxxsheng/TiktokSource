package com.ss.android.ugc.aweme.xsearch.virtualitem;

import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup$$PropsSetter;

/* loaded from: classes15.dex */
public class SearchVirtualitem$$PropsSetter extends PreloadedLynxUIGroup$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r6.equals("awemeid") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.equals("anchortype") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.ss.android.ugc.aweme.xsearch.virtualitem.SearchVirtualitem r1 = (com.ss.android.ugc.aweme.xsearch.virtualitem.SearchVirtualitem) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1296109713: goto L12;
                case -602963934: goto L1b;
                case -243422045: goto L24;
                case 100346066: goto L2e;
                case 452771987: goto L38;
                case 607797809: goto L42;
                case 1652579297: goto L4c;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "anchortype"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L5a
            goto Le
        L1b:
            java.lang.String r0 = "awemeid"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L62
            goto Le
        L24:
            java.lang.String r0 = "anchormargin"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 2
            goto L55
        L2e:
            java.lang.String r0 = "index"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 3
            goto L55
        L38:
            java.lang.String r0 = "enableMagnifyTransition"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 4
            goto L55
        L42:
            java.lang.String r0 = "sessionid"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 5
            goto L55
        L4c:
            java.lang.String r0 = "enableShrinkTransition"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 6
        L55:
            r2 = 0
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L62;
                case 2: goto L6a;
                case 3: goto L7c;
                case 4: goto L8e;
                case 5: goto La0;
                case 6: goto Lb2;
                default: goto L59;
            }
        L59:
            goto Le
        L5a:
            java.lang.String r0 = r7.getString(r6)
            r1.setAnchorType(r0)
            return
        L62:
            java.lang.String r0 = r7.getString(r6)
            r1.setAwemeid(r0)
            return
        L6a:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L78
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L78:
            r1.setAnchorMargin(r2)
            return
        L7c:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L8a
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L8a:
            r1.setIndex(r2)
            return
        L8e:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L9c
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L9c:
            r1.setEnableMagnifyTransition(r2)
            return
        La0:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lae
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        Lae:
            r1.setSessionId(r2)
            return
        Lb2:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lc0
            boolean r0 = r7.getBoolean(r6, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Lc0:
            r1.setEnableShrinkTransition(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.virtualitem.SearchVirtualitem$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
