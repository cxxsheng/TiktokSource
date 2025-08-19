package com.bytedance.lynx.hybrid;

import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes48.dex */
public class LynxSkeletonUI$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r6.equals("hasanimation") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.equals("src") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.equals("duration") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI r5, java.lang.String r6, com.lynx.tasm.behavior.StylesDiffMap r7) {
        /*
            r4 = this;
            r1 = r5
            com.bytedance.lynx.hybrid.LynxSkeletonUI r1 = (com.bytedance.lynx.hybrid.LynxSkeletonUI) r1
            r6.getClass()
            int r0 = r6.hashCode()
            r3 = 0
            switch(r0) {
                case -1992012396: goto L12;
                case -1971595734: goto L1b;
                case -1153009725: goto L24;
                case 114148: goto L2e;
                case 82301940: goto L37;
                default: goto Le;
            }
        Le:
            super.setProperty(r5, r6, r7)
            return
        L12:
            java.lang.String r0 = "duration"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L45
            goto Le
        L1b:
            java.lang.String r0 = "hasanimation"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L4d
            goto Le
        L24:
            java.lang.String r0 = "toalpha"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r2 = 2
            goto L40
        L2e:
            java.lang.String r0 = "src"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L5d
            goto Le
        L37:
            java.lang.String r0 = "fromalpha"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            r2 = 4
        L40:
            r0 = 0
            switch(r2) {
                case 0: goto L45;
                case 1: goto L4d;
                case 2: goto L55;
                case 3: goto L5d;
                case 4: goto L65;
                default: goto L44;
            }
        L44:
            goto Le
        L45:
            int r0 = r7.getInt(r6, r3)
            r1.setDuration(r0)
            return
        L4d:
            boolean r0 = r7.getBoolean(r6, r3)
            r1.setHasAnimation(r0)
            return
        L55:
            float r0 = r7.getFloat(r6, r0)
            r1.setToAlpha(r0)
            return
        L5d:
            java.lang.String r0 = r7.getString(r6)
            r1.setSrc(r0)
            return
        L65:
            float r0 = r7.getFloat(r6, r0)
            r1.setFromAlpha(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.LynxSkeletonUI$$PropsSetter.setProperty(com.lynx.tasm.behavior.ui.LynxBaseUI, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap):void");
    }
}
