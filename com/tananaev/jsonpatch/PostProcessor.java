package com.tananaev.jsonpatch;

import com.tananaev.jsonpatch.operation.AbsOperation;

/* loaded from: classes21.dex */
public class PostProcessor {
    public static boolean isNumeric(String str) throws NumberFormatException {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public void process(JsonPatch jsonPatch) throws NumberFormatException {
        if (jsonPatch.isEmpty()) {
            return;
        }
        AbsOperation last = jsonPatch.getLast();
        if (last.getOperationName().equals("remove")) {
            isNumeric(last.path.tail());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006e, code lost:
    
        r7.addLast(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void unwindMoves(com.tananaev.jsonpatch.JsonPatch r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            java.lang.Object r4 = r7.removeLast()
            com.tananaev.jsonpatch.operation.AbsOperation r4 = (com.tananaev.jsonpatch.operation.AbsOperation) r4
        L6:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L81
            java.lang.Object r3 = r7.removeLast()
            com.tananaev.jsonpatch.operation.AbsOperation r3 = (com.tananaev.jsonpatch.operation.AbsOperation) r3
            java.lang.String r1 = r3.getOperationName()
            java.lang.String r0 = "move"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7a
            com.tananaev.jsonpatch.JsonPath r0 = r3.path
            com.tananaev.jsonpatch.JsonPath r1 = r0.head()
            com.tananaev.jsonpatch.JsonPath r0 = r4.path
            com.tananaev.jsonpatch.JsonPath r0 = r0.head()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L76
            r5 = r3
            com.tananaev.jsonpatch.operation.MoveOperation r5 = (com.tananaev.jsonpatch.operation.MoveOperation) r5
            com.tananaev.jsonpatch.JsonPath r0 = r5.path
            com.tananaev.jsonpatch.JsonPath r1 = r0.head()
            com.tananaev.jsonpatch.JsonPath r0 = r5.from
            com.tananaev.jsonpatch.JsonPath r0 = r0.head()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L72
            com.tananaev.jsonpatch.JsonPath r0 = r4.path     // Catch: java.lang.NumberFormatException -> L7e
            java.lang.String r0 = r0.tail()     // Catch: java.lang.NumberFormatException -> L7e
            int r2 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7e
            com.tananaev.jsonpatch.JsonPath r0 = r5.path     // Catch: java.lang.NumberFormatException -> L7e
            java.lang.String r0 = r0.tail()     // Catch: java.lang.NumberFormatException -> L7e
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7e
            com.tananaev.jsonpatch.JsonPath r0 = r5.from     // Catch: java.lang.NumberFormatException -> L7e
            java.lang.String r0 = r0.tail()     // Catch: java.lang.NumberFormatException -> L7e
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7e
            if (r1 >= r0) goto L6e
            int r2 = r2 - r1
            r0 = 1
            if (r2 != r0) goto L6
            com.tananaev.jsonpatch.JsonPath r0 = r5.path     // Catch: java.lang.NumberFormatException -> L7e
            r4.path = r0     // Catch: java.lang.NumberFormatException -> L7e
            goto L6
        L6e:
            r7.addLast(r3)     // Catch: java.lang.NumberFormatException -> L7e
            goto L81
        L72:
            r7.addLast(r3)
            goto L81
        L76:
            r7.addLast(r3)
            goto L81
        L7a:
            r7.addLast(r3)
            goto L81
        L7e:
            r7.addLast(r3)
        L81:
            r7.addLast(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tananaev.jsonpatch.PostProcessor.unwindMoves(com.tananaev.jsonpatch.JsonPatch):void");
    }
}
