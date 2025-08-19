package com.ss.android.ugc.aweme.tools.draft.security.events;

import X.AbstractC2383301IBh;
import X.C0TQG;
import X.C2383291IBg;
import X.C2383311IBi;
import X.C2383321IBj;
import X.C2383331IBk;
import X.C2383341IBl;
import X.C2383351IBm;
import X.C2383361IBn;
import X.C2383371IBo;
import X.C2383381IBp;
import X.C2383391IBq;
import X.C2383401IBr;
import X.C2383411IBs;
import X.C2383421IBt;
import X.C2383431IBu;
import com.google.gson.annotations.SerializedName;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ExtraInfoPackKt {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IBg, X.1IBr] */
    public static final C2383401IBr LIZ(AbstractC2383301IBh abstractC2383301IBh) {
        Intrinsics.checkNotNullParameter(abstractC2383301IBh, "<this>");
        ?? r2 = new C2383291IBg() { // from class: X.1IBr

            @SerializedName("extra_info")
            public C2383311IBi LJIIIZ;

            public final void LJIIJJI(C2383311IBi c2383311IBi) {
                this.LJIIIZ = c2383311IBi;
            }
        };
        r2.LJI(abstractC2383301IBh.LIZIZ());
        r2.LJIIIIZZ(abstractC2383301IBh.LIZJ());
        r2.LJFF(abstractC2383301IBh.LIZ());
        C2383311IBi c2383311IBi = new C2383311IBi();
        if (abstractC2383301IBh instanceof C2383391IBq) {
            c2383311IBi.LIZIZ(((C2383391IBq) abstractC2383301IBh).LJIILL());
            C0TQG.LJIIZILJ("toEventRemotePack", new ALambdaS878S0100000_47(c2383311IBi, 283));
        } else if (abstractC2383301IBh instanceof C2383321IBj) {
            c2383311IBi.LJIIIIZZ(((C2383321IBj) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383331IBk) {
            c2383311IBi.LIZJ(((C2383331IBk) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383361IBn) {
            c2383311IBi.LJFF(((C2383361IBn) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383351IBm) {
            c2383311IBi.LJ(((C2383351IBm) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383371IBo) {
            c2383311IBi.LJI(((C2383371IBo) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383341IBl) {
            c2383311IBi.LIZLLL(((C2383341IBl) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383381IBp) {
            c2383311IBi.LJII(((C2383381IBp) abstractC2383301IBh).LJIILL());
        } else if (abstractC2383301IBh instanceof C2383411IBs) {
            r2.LJII();
        } else if (!(abstractC2383301IBh instanceof C2383431IBu) && !(abstractC2383301IBh instanceof C2383421IBt)) {
            throw new NoWhenBranchMatchedException();
        }
        r2.LJIIJJI(c2383311IBi);
        r2.LJIIIZ(abstractC2383301IBh.LIZLLL());
        return r2;
    }
}
