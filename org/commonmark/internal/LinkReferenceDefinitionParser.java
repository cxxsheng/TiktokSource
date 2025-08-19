package org.commonmark.internal;

import X.C2328461FyT;
import X.C2328541Fyb;
import X.InterfaceC2328781Fyz;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public final class LinkReferenceDefinitionParser {
    public StringBuilder LIZLLL;
    public String LJ;
    public String LJFF;
    public char LJI;
    public StringBuilder LJII;
    public final InterfaceC2328781Fyz LJIIIZ;
    public State LIZ = State.START_DEFINITION;
    public final StringBuilder LIZIZ = new StringBuilder();
    public final List<C2328541Fyb> LIZJ = new ArrayList();
    public boolean LJIIIIZZ = false;

    public enum State {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    public final void LIZ() {
        String strLIZ;
        if (!this.LJIIIIZZ) {
            return;
        }
        String strLIZ2 = C2328461FyT.LIZ(this.LJFF);
        StringBuilder sb = this.LJII;
        if (sb != null) {
            strLIZ = C2328461FyT.LIZ(sb.toString());
        } else {
            strLIZ = null;
        }
        ((ArrayList) this.LIZJ).add(new C2328541Fyb(this.LJ, strLIZ2, strLIZ));
        this.LIZLLL = null;
        this.LJIIIIZZ = false;
        this.LJ = null;
        this.LJFF = null;
        this.LJII = null;
    }

    public LinkReferenceDefinitionParser(InterfaceC2328781Fyz interfaceC2328781Fyz) {
        this.LJIIIZ = interfaceC2328781Fyz;
    }
}
