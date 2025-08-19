package com.bytedance.im.core.model;

/* loaded from: classes37.dex */
public class SaveMsgResult {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public Message message;

    public SaveMsgResult(Message message, boolean z, boolean z2, boolean z3) {
        this(message, z, z2, z3, false);
    }

    public SaveMsgResult(Message message, boolean z, boolean z2, boolean z3, boolean z4) {
        this(message, z, z2, z3, z4, false);
    }

    public SaveMsgResult(Message message, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.message = message;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
