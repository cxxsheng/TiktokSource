package com.lynx.tasm.behavior.ui.scroll;

/* loaded from: classes46.dex */
public class UIScrollView$$PropsSetter extends AbsLynxUIScroll$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r6.equals("android-touch-slop") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r6.equals("scroll-orientation") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r6.equals("fading-edge-length") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r6.equals("android-preference-consume-gesture") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r6.equals("force-can-scroll") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r6.equals("android-enable-new-bounce") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.equals("enable-nested-scroll") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.lynx.tasm.behavior.ui.scroll.UIScrollView r1 = (com.lynx.tasm.behavior.ui.scroll.UIScrollView) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1305579111: goto L12;
                case -746453530: goto L1b;
                case -711580976: goto L24;
                case 293962082: goto L2d;
                case 294508746: goto L36;
                case 616977828: goto L40;
                case 1013897100: goto L49;
                case 1730905463: goto L52;
                case 1868120577: goto L60;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "enable-nested-scroll"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L69
            goto Le
        L1b:
            java.lang.String r0 = "android-touch-slop"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L71
            goto Le
        L24:
            java.lang.String r0 = "scroll-orientation"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L79
            goto Le
        L2d:
            java.lang.String r0 = "fading-edge-length"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L81
            goto Le
        L36:
            java.lang.String r0 = "initial-scroll-offset"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 4
            goto L5b
        L40:
            java.lang.String r0 = "android-preference-consume-gesture"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9b
            goto Le
        L49:
            java.lang.String r0 = "force-can-scroll"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La3
            goto Le
        L52:
            java.lang.String r0 = "initial-scroll-to-index"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r0 = 7
        L5b:
            r2 = 0
            switch(r0) {
                case 0: goto L69;
                case 1: goto L71;
                case 2: goto L79;
                case 3: goto L81;
                case 4: goto L89;
                case 5: goto L9b;
                case 6: goto La3;
                case 7: goto Lab;
                case 8: goto Lbd;
                default: goto L5f;
            }
        L5f:
            goto Le
        L60:
            java.lang.String r0 = "android-enable-new-bounce"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lbd
            goto Le
        L69:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setEnableNestedScroll(r0)
            return
        L71:
            java.lang.String r0 = r7.getString(r6)
            r1.setTouchSlop(r0)
            return
        L79:
            java.lang.String r0 = r7.getString(r6)
            r1.setScrollOrientation(r0)
            return
        L81:
            java.lang.String r0 = r7.getString(r6)
            r1.setFadingEdgeLength(r0)
            return
        L89:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto L97
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L97:
            r1.setInitialScrollOffset(r2)
            return
        L9b:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setPreferenceConsumeGesture(r0)
            return
        La3:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setForceCanScroll(r0)
            return
        Lab:
            boolean r0 = r7.isNull(r6)
            if (r0 != 0) goto Lb9
            int r0 = r7.getInt(r6, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        Lb9:
            r1.setInitialScrollToIndex(r2)
            return
        Lbd:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setEnableNewBounce(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.UIScrollView$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
