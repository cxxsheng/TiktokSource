package io.noties.markwon.html.jsoup.parser;

import X.AbstractC2327951Fxe;
import X.C2327821FxR;
import X.C2327921Fxb;
import X.C2327931Fxc;
import X.C2329241Fzj;
import X.C2329251Fzk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes47.dex */
public enum TokeniserState {
    Data { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.1
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            int i;
            String strLIZJ;
            char c;
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != '&') {
                    if (cLJIIIIZZ != '<') {
                        if (cLJIIIIZZ != 65535) {
                            c2329251Fzk.LIZIZ();
                            int i2 = c2329251Fzk.LJ;
                            int i3 = c2329251Fzk.LIZJ;
                            char[] cArr = c2329251Fzk.LIZ;
                            while (true) {
                                i = c2329251Fzk.LJ;
                                if (i >= i3 || (c = cArr[i]) == '&' || c == '<' || c == 0) {
                                    break;
                                } else {
                                    c2329251Fzk.LJ = i + 1;
                                }
                            }
                            if (i > i2) {
                                strLIZJ = C2329251Fzk.LIZJ(c2329251Fzk.LIZ, c2329251Fzk.LJII, i2, i - i2);
                            } else {
                                strLIZJ = "";
                            }
                            c2329241Fzj.LJII(strLIZJ);
                            return;
                        }
                        c2329241Fzj.LJI(new C2327921Fxb());
                        return;
                    }
                    c2329241Fzj.LIZ(TokeniserState.TagOpen);
                    return;
                }
                c2329241Fzj.LIZ(TokeniserState.CharacterReferenceInData);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJFF(c2329251Fzk.LIZLLL());
        }
    },
    CharacterReferenceInData { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.2
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.readCharRef(c2329241Fzj, TokeniserState.Data);
        }
    },
    Rcdata { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.3
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != '&') {
                    if (cLJIIIIZZ != '<') {
                        if (cLJIIIIZZ != 65535) {
                            c2329241Fzj.LJII(c2329251Fzk.LJI('&', '<', 0));
                            return;
                        } else {
                            c2329241Fzj.LJI(new C2327921Fxb());
                            return;
                        }
                    }
                    c2329241Fzj.LIZ(TokeniserState.RcdataLessthanSign);
                    return;
                }
                c2329241Fzj.LIZ(TokeniserState.CharacterReferenceInRcdata);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329251Fzk.LIZ();
            c2329241Fzj.LJFF((char) 65533);
        }
    },
    CharacterReferenceInRcdata { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.4
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.readCharRef(c2329241Fzj, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.5
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.readData(c2329241Fzj, c2329251Fzk, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.6
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.readData(c2329241Fzj, c2329251Fzk, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.7
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != 65535) {
                    c2329241Fzj.LJII(c2329251Fzk.LJFF((char) 0));
                    return;
                } else {
                    c2329241Fzj.LJI(new C2327921Fxb());
                    return;
                }
            }
            c2329241Fzj.LJIIL(this);
            c2329251Fzk.LIZ();
            c2329241Fzj.LJFF((char) 65533);
        }
    },
    TagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.8
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != '!') {
                if (cLJIIIIZZ != '/') {
                    if (cLJIIIIZZ != '?') {
                        if (c2329251Fzk.LJIILJJIL()) {
                            c2329241Fzj.LIZLLL(true);
                            c2329241Fzj.LIZJ = TokeniserState.TagName;
                            return;
                        } else {
                            c2329241Fzj.LJIIL(this);
                            c2329241Fzj.LJFF('<');
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LIZ(TokeniserState.BogusComment);
                    return;
                }
                c2329241Fzj.LIZ(TokeniserState.EndTagOpen);
                return;
            }
            c2329241Fzj.LIZ(TokeniserState.MarkupDeclarationOpen);
        }
    },
    EndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.9
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIIZ()) {
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LJII("</");
                c2329241Fzj.LIZJ = TokeniserState.Data;
            } else if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LIZLLL(false);
                c2329241Fzj.LIZJ = TokeniserState.TagName;
            } else if (c2329251Fzk.LJIIL('>')) {
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZ(TokeniserState.Data);
            } else {
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZ(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.10
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            int i;
            String strLIZJ;
            char c;
            c2329251Fzk.LIZIZ();
            int i2 = c2329251Fzk.LJ;
            int i3 = c2329251Fzk.LIZJ;
            char[] cArr = c2329251Fzk.LIZ;
            while (true) {
                i = c2329251Fzk.LJ;
                if (i >= i3 || (c = cArr[i]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                    break;
                } else {
                    c2329251Fzk.LJ = i + 1;
                }
            }
            if (i > i2) {
                strLIZJ = C2329251Fzk.LIZJ(c2329251Fzk.LIZ, c2329251Fzk.LJII, i2, i - i2);
            } else {
                strLIZJ = "";
            }
            c2329241Fzj.LJIIIIZZ.LJI(strLIZJ);
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '/') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                                    AbstractC2327951Fxe abstractC2327951Fxe = c2329241Fzj.LJIIIIZZ;
                                    abstractC2327951Fxe.getClass();
                                    abstractC2327951Fxe.LJI(String.valueOf(cLIZLLL));
                                    return;
                                }
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        } else {
                            c2329241Fzj.LJIIJ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    } else {
                        c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                }
                c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
                return;
            }
            c2329241Fzj.LJIIIIZZ.LJI(TokeniserState.replacementStr);
        }
    },
    RcdataLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.11
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            String lowerCase;
            if (c2329251Fzk.LJIIL('/')) {
                c2329241Fzj.LJ();
                c2329241Fzj.LIZ(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (c2329251Fzk.LJIILJJIL() && c2329241Fzj.LJIILJJIL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("</");
                sb.append(c2329241Fzj.LJIILJJIL);
                String strRelease = StringBuilderCache.release(sb);
                Locale locale = Locale.ENGLISH;
                String lowerCase2 = strRelease.toLowerCase(locale);
                String upperCase = strRelease.toUpperCase(locale);
                if (c2329251Fzk.LJIILL(lowerCase2) <= -1 && c2329251Fzk.LJIILL(upperCase) <= -1) {
                    AbstractC2327951Fxe abstractC2327951FxeLIZLLL = c2329241Fzj.LIZLLL(false);
                    String str = c2329241Fzj.LJIILJJIL;
                    abstractC2327951FxeLIZLLL.LIZIZ = str;
                    if (str != null) {
                        lowerCase = str.toLowerCase(locale);
                    } else {
                        lowerCase = "";
                    }
                    abstractC2327951FxeLIZLLL.LIZJ = lowerCase;
                    c2329241Fzj.LJIIIIZZ = abstractC2327951FxeLIZLLL;
                    c2329241Fzj.LJIIJ();
                    c2329251Fzk.LJIILLIIL();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
            }
            c2329241Fzj.LJII("<");
            c2329241Fzj.LIZJ = TokeniserState.Rcdata;
        }
    },
    RCDATAEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.12
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LIZLLL(false);
                AbstractC2327951Fxe abstractC2327951Fxe = c2329241Fzj.LJIIIIZZ;
                char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
                abstractC2327951Fxe.getClass();
                abstractC2327951Fxe.LJI(String.valueOf(cLJIIIIZZ));
                c2329241Fzj.LJII.append(c2329251Fzk.LJIIIIZZ());
                c2329241Fzj.LIZ(TokeniserState.RCDATAEndTagName);
                return;
            }
            c2329241Fzj.LJII("</");
            c2329241Fzj.LIZJ = TokeniserState.Rcdata;
        }
    },
    RCDATAEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.13
        public static void LIZIZ(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("</");
            sb.append(c2329241Fzj.LJII.toString());
            c2329241Fzj.LJII(StringBuilderCache.release(sb));
            c2329251Fzk.LJIILLIIL();
            c2329241Fzj.LIZJ = TokeniserState.Rcdata;
        }

        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIILJJIL()) {
                String strLJ = c2329251Fzk.LJ();
                c2329241Fzj.LJIIIIZZ.LJI(strLJ);
                c2329241Fzj.LJII.append(strLJ);
                return;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '/') {
                    if (cLIZLLL != '>') {
                        LIZIZ(c2329241Fzj, c2329251Fzk);
                        return;
                    } else if (c2329241Fzj.LJIILIIL()) {
                        c2329241Fzj.LJIIJ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    } else {
                        LIZIZ(c2329241Fzj, c2329251Fzk);
                        return;
                    }
                }
                if (c2329241Fzj.LJIILIIL()) {
                    c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                    return;
                } else {
                    LIZIZ(c2329241Fzj, c2329251Fzk);
                    return;
                }
            }
            if (c2329241Fzj.LJIILIIL()) {
                c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
            } else {
                LIZIZ(c2329241Fzj, c2329251Fzk);
            }
        }
    },
    RawtextLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.14
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIL('/')) {
                c2329241Fzj.LJ();
                c2329241Fzj.LIZ(TokeniserState.RawtextEndTagOpen);
            } else {
                c2329241Fzj.LJFF('<');
                c2329241Fzj.LIZJ = TokeniserState.Rawtext;
            }
        }
    },
    RawtextEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.15
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            TokeniserState.readEndTag(c2329241Fzj, c2329251Fzk, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.16
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.handleDataEndTag(c2329241Fzj, c2329251Fzk, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.17
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '!') {
                if (cLIZLLL != '/') {
                    c2329241Fzj.LJII("<");
                    c2329251Fzk.LJIILLIIL();
                    c2329241Fzj.LIZJ = TokeniserState.ScriptData;
                    return;
                } else {
                    c2329241Fzj.LJ();
                    c2329241Fzj.LIZJ = TokeniserState.ScriptDataEndTagOpen;
                    return;
                }
            }
            c2329241Fzj.LJII("<!");
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscapeStart;
        }
    },
    ScriptDataEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.18
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            TokeniserState.readEndTag(c2329241Fzj, c2329251Fzk, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.19
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.handleDataEndTag(c2329241Fzj, c2329251Fzk, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.20
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIL('-')) {
                c2329241Fzj.LJFF('-');
                c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapeStartDash);
            } else {
                c2329241Fzj.LIZJ = TokeniserState.ScriptData;
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.21
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIL('-')) {
                c2329241Fzj.LJFF('-');
                c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapedDashDash);
            } else {
                c2329241Fzj.LIZJ = TokeniserState.ScriptData;
            }
        }
    },
    ScriptDataEscaped { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.22
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIIIZ()) {
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != '-') {
                    if (cLJIIIIZZ != '<') {
                        c2329241Fzj.LJII(c2329251Fzk.LJI('-', '<', 0));
                        return;
                    } else {
                        c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                c2329241Fzj.LJFF('-');
                c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapedDash);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329251Fzk.LIZ();
            c2329241Fzj.LJFF((char) 65533);
        }
    },
    ScriptDataEscapedDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.23
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIIIZ()) {
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '<') {
                        c2329241Fzj.LJFF(cLIZLLL);
                        c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
                        return;
                    } else {
                        c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscapedLessthanSign;
                        return;
                    }
                }
                c2329241Fzj.LJFF(cLIZLLL);
                c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscapedDashDash;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJFF((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
        }
    },
    ScriptDataEscapedDashDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.24
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIIIZ()) {
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '<') {
                        if (cLIZLLL != '>') {
                            c2329241Fzj.LJFF(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
                            return;
                        } else {
                            c2329241Fzj.LJFF(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.ScriptData;
                            return;
                        }
                    }
                    c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscapedLessthanSign;
                    return;
                }
                c2329241Fzj.LJFF(cLIZLLL);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJFF((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
        }
    },
    ScriptDataEscapedLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.25
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LJ();
                c2329241Fzj.LJII.append(c2329251Fzk.LJIIIIZZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<");
                sb.append(c2329251Fzk.LJIIIIZZ());
                c2329241Fzj.LJII(StringBuilderCache.release(sb));
                c2329241Fzj.LIZ(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (c2329251Fzk.LJIIL('/')) {
                c2329241Fzj.LJ();
                c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                c2329241Fzj.LJFF('<');
                c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.26
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LIZLLL(false);
                AbstractC2327951Fxe abstractC2327951Fxe = c2329241Fzj.LJIIIIZZ;
                char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
                abstractC2327951Fxe.getClass();
                abstractC2327951Fxe.LJI(String.valueOf(cLJIIIIZZ));
                c2329241Fzj.LJII.append(c2329251Fzk.LJIIIIZZ());
                c2329241Fzj.LIZ(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            c2329241Fzj.LJII("</");
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataEscaped;
        }
    },
    ScriptDataEscapedEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.27
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.handleDataEndTag(c2329241Fzj, c2329251Fzk, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.28
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(c2329241Fzj, c2329251Fzk, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.29
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != '-') {
                    if (cLJIIIIZZ != '<') {
                        if (cLJIIIIZZ != 65535) {
                            c2329241Fzj.LJII(c2329251Fzk.LJI('-', '<', 0));
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJFF(cLJIIIIZZ);
                    c2329241Fzj.LIZ(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                c2329241Fzj.LJFF(cLJIIIIZZ);
                c2329241Fzj.LIZ(TokeniserState.ScriptDataDoubleEscapedDash);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329251Fzk.LIZ();
            c2329241Fzj.LJFF((char) 65533);
        }
    },
    ScriptDataDoubleEscapedDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.30
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '<') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJFF(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscaped;
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJFF(cLIZLLL);
                    c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                    return;
                }
                c2329241Fzj.LJFF(cLIZLLL);
                c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscapedDashDash;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJFF((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscaped;
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.31
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '<') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJFF(cLIZLLL);
                                c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscaped;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJFF(cLIZLLL);
                        c2329241Fzj.LIZJ = TokeniserState.ScriptData;
                        return;
                    }
                    c2329241Fzj.LJFF(cLIZLLL);
                    c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                    return;
                }
                c2329241Fzj.LJFF(cLIZLLL);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJFF((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscaped;
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.32
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIL('/')) {
                c2329241Fzj.LJFF('/');
                c2329241Fzj.LJ();
                c2329241Fzj.LIZ(TokeniserState.ScriptDataDoubleEscapeEnd);
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.ScriptDataDoubleEscaped;
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.33
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(c2329241Fzj, c2329251Fzk, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.34
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '\"' && cLIZLLL != '\'') {
                        if (cLIZLLL != '/') {
                            if (cLIZLLL != 65535) {
                                if (cLIZLLL == '\t' || cLIZLLL == '\n' || cLIZLLL == '\f' || cLIZLLL == '\r') {
                                    return;
                                }
                                switch (cLIZLLL) {
                                    case '<':
                                    case '=':
                                        break;
                                    case BaseNotice.CREATOR /* 62 */:
                                        c2329241Fzj.LJIIJ();
                                        c2329241Fzj.LIZJ = TokeniserState.Data;
                                        break;
                                    default:
                                        c2329241Fzj.LJIIIIZZ.LJIIIIZZ();
                                        c2329251Fzk.LJIILLIIL();
                                        c2329241Fzj.LIZJ = TokeniserState.AttributeName;
                                        break;
                                }
                                return;
                            }
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                        c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ.LJIIIIZZ();
                    c2329241Fzj.LJIIIIZZ.LIZJ(cLIZLLL);
                    c2329241Fzj.LIZJ = TokeniserState.AttributeName;
                    return;
                }
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LJIIIIZZ();
            c2329251Fzk.LJIILLIIL();
            c2329241Fzj.LIZJ = TokeniserState.AttributeName;
        }
    },
    AttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.35
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            String strLJII = c2329251Fzk.LJII(TokeniserState.attributeNameCharsSorted);
            AbstractC2327951Fxe abstractC2327951Fxe = c2329241Fzj.LJIIIIZZ;
            String str = abstractC2327951Fxe.LIZLLL;
            if (str != null) {
                strLJII = str.concat(strLJII);
            }
            abstractC2327951Fxe.LIZLLL = strLJII;
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '\"' && cLIZLLL != '\'') {
                        if (cLIZLLL != '/') {
                            if (cLIZLLL != 65535) {
                                if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                                    switch (cLIZLLL) {
                                        case '<':
                                            break;
                                        case '=':
                                            c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeValue;
                                            break;
                                        case BaseNotice.CREATOR /* 62 */:
                                            c2329241Fzj.LJIIJ();
                                            c2329241Fzj.LIZJ = TokeniserState.Data;
                                            break;
                                        default:
                                            c2329241Fzj.LJIIIIZZ.LIZJ(cLIZLLL);
                                            break;
                                    }
                                    return;
                                }
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        } else {
                            c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                            return;
                        }
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ.LIZJ(cLIZLLL);
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterAttributeName;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZJ((char) 65533);
        }
    },
    AfterAttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.36
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '\"' && cLIZLLL != '\'') {
                        if (cLIZLLL != '/') {
                            if (cLIZLLL != 65535) {
                                if (cLIZLLL == '\t' || cLIZLLL == '\n' || cLIZLLL == '\f' || cLIZLLL == '\r') {
                                    return;
                                }
                                switch (cLIZLLL) {
                                    case '<':
                                        break;
                                    case '=':
                                        c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeValue;
                                        break;
                                    case BaseNotice.CREATOR /* 62 */:
                                        c2329241Fzj.LJIIJ();
                                        c2329241Fzj.LIZJ = TokeniserState.Data;
                                        break;
                                    default:
                                        c2329241Fzj.LJIIIIZZ.LJIIIIZZ();
                                        c2329251Fzk.LJIILLIIL();
                                        c2329241Fzj.LIZJ = TokeniserState.AttributeName;
                                        break;
                                }
                                return;
                            }
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                        c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ.LJIIIIZZ();
                    c2329241Fzj.LJIIIIZZ.LIZJ(cLIZLLL);
                    c2329241Fzj.LIZJ = TokeniserState.AttributeName;
                    return;
                }
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZJ((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.AttributeName;
        }
    },
    BeforeAttributeValue { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.37
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '\"') {
                        if (cLIZLLL != '`') {
                            if (cLIZLLL != 65535) {
                                if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                                    if (cLIZLLL != '&') {
                                        if (cLIZLLL != '\'') {
                                            switch (cLIZLLL) {
                                                case '<':
                                                case '=':
                                                    break;
                                                case BaseNotice.CREATOR /* 62 */:
                                                    c2329241Fzj.LJIIL(this);
                                                    c2329241Fzj.LJIIJ();
                                                    c2329241Fzj.LIZJ = TokeniserState.Data;
                                                    break;
                                                default:
                                                    c2329251Fzk.LJIILLIIL();
                                                    c2329241Fzj.LIZJ = TokeniserState.AttributeValue_unquoted;
                                                    break;
                                            }
                                            return;
                                        }
                                        c2329241Fzj.LIZJ = TokeniserState.AttributeValue_singleQuoted;
                                        return;
                                    }
                                    c2329251Fzk.LJIILLIIL();
                                    c2329241Fzj.LIZJ = TokeniserState.AttributeValue_unquoted;
                                    return;
                                }
                                return;
                            }
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LJIIJ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LJIIIIZZ.LIZLLL(cLIZLLL);
                        c2329241Fzj.LIZJ = TokeniserState.AttributeValue_unquoted;
                        return;
                    }
                    c2329241Fzj.LIZJ = TokeniserState.AttributeValue_doubleQuoted;
                    return;
                }
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZLLL((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.AttributeValue_unquoted;
        }
    },
    AttributeValue_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.38
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            String strLJI = c2329251Fzk.LJI(TokeniserState.attributeDoubleValueCharsSorted);
            if (strLJI.length() > 0) {
                c2329241Fzj.LJIIIIZZ.LJ(strLJI);
            } else {
                c2329241Fzj.LJIIIIZZ.LJI = true;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '&') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIIIZZ.LIZLLL(cLIZLLL);
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    int[] iArrLIZJ = c2329241Fzj.LIZJ('\"', true);
                    if (iArrLIZJ != null) {
                        c2329241Fzj.LJIIIIZZ.LJFF(iArrLIZJ);
                        return;
                    } else {
                        c2329241Fzj.LJIIIIZZ.LIZLLL('&');
                        return;
                    }
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterAttributeValue_quoted;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZLLL((char) 65533);
        }
    },
    AttributeValue_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.39
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            String strLJI = c2329251Fzk.LJI(TokeniserState.attributeSingleValueCharsSorted);
            if (strLJI.length() > 0) {
                c2329241Fzj.LJIIIIZZ.LJ(strLJI);
            } else {
                c2329241Fzj.LJIIIIZZ.LJI = true;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != 65535) {
                    if (cLIZLLL != '&') {
                        if (cLIZLLL != '\'') {
                            c2329241Fzj.LJIIIIZZ.LIZLLL(cLIZLLL);
                            return;
                        } else {
                            c2329241Fzj.LIZJ = TokeniserState.AfterAttributeValue_quoted;
                            return;
                        }
                    }
                    int[] iArrLIZJ = c2329241Fzj.LIZJ('\'', true);
                    if (iArrLIZJ != null) {
                        c2329241Fzj.LJIIIIZZ.LJFF(iArrLIZJ);
                        return;
                    } else {
                        c2329241Fzj.LJIIIIZZ.LIZLLL('&');
                        return;
                    }
                }
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZLLL((char) 65533);
        }
    },
    AttributeValue_unquoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.40
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            String strLJII = c2329251Fzk.LJII(TokeniserState.attributeValueUnquoted);
            if (strLJII.length() > 0) {
                c2329241Fzj.LJIIIIZZ.LJ(strLJII);
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '\"' && cLIZLLL != '`') {
                        if (cLIZLLL != 65535) {
                            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                                if (cLIZLLL != '&') {
                                    if (cLIZLLL != '\'') {
                                        switch (cLIZLLL) {
                                            case '<':
                                            case '=':
                                                break;
                                            case BaseNotice.CREATOR /* 62 */:
                                                c2329241Fzj.LJIIJ();
                                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                                break;
                                            default:
                                                c2329241Fzj.LJIIIIZZ.LIZLLL(cLIZLLL);
                                                break;
                                        }
                                        return;
                                    }
                                } else {
                                    int[] iArrLIZJ = c2329241Fzj.LIZJ('>', true);
                                    if (iArrLIZJ != null) {
                                        c2329241Fzj.LJIIIIZZ.LJFF(iArrLIZJ);
                                        return;
                                    } else {
                                        c2329241Fzj.LJIIIIZZ.LIZLLL('&');
                                        return;
                                    }
                                }
                            }
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ.LIZLLL(cLIZLLL);
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIIIZZ.LIZLLL((char) 65533);
        }
    },
    AfterAttributeValue_quoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.41
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '/') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIL(this);
                            c2329251Fzk.LJIILLIIL();
                            c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJIIJ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.SelfClosingStartTag;
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
        }
    },
    SelfClosingStartTag { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.42
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '>') {
                if (cLIZLLL != 65535) {
                    c2329241Fzj.LJIIL(this);
                    c2329251Fzk.LJIILLIIL();
                    c2329241Fzj.LIZJ = TokeniserState.BeforeAttributeName;
                    return;
                } else {
                    c2329241Fzj.LJIIJJI(this);
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
            }
            c2329241Fzj.LJIIIIZZ.LJIIIIZZ = true;
            c2329241Fzj.LJIIJ();
            c2329241Fzj.LIZJ = TokeniserState.Data;
        }
    },
    BogusComment { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.43
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            c2329251Fzk.LJIILLIIL();
            C2327931Fxc c2327931Fxc = new C2327931Fxc();
            c2327931Fxc.LIZIZ.append(c2329251Fzk.LJFF('>'));
            c2329241Fzj.LJI(c2327931Fxc);
            c2329241Fzj.LIZ(TokeniserState.Data);
        }
    },
    MarkupDeclarationOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.44
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIJ("--")) {
                c2329241Fzj.LJIILIIL.LIZ();
                c2329241Fzj.LIZJ = TokeniserState.CommentStart;
            } else if (c2329251Fzk.LJIIJJI("DOCTYPE")) {
                c2329241Fzj.LIZJ = TokeniserState.Doctype;
            } else if (c2329251Fzk.LJIIJ("[CDATA[")) {
                c2329241Fzj.LJ();
                c2329241Fzj.LIZJ = TokeniserState.CdataSection;
            } else {
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZ(TokeniserState.BogusComment);
            }
        }
    },
    CommentStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.45
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIILIIL.LIZIZ.append(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.Comment;
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LJIIIIZZ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.CommentStartDash;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIILIIL.LIZIZ.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.Comment;
        }
    },
    CommentStartDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.46
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIILIIL.LIZIZ.append(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.Comment;
                            return;
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LJIIIIZZ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIIIZZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.CommentStartDash;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIILIIL.LIZIZ.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.Comment;
        }
    },
    Comment { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.47
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
            if (cLJIIIIZZ != 0) {
                if (cLJIIIIZZ != '-') {
                    if (cLJIIIIZZ != 65535) {
                        c2329241Fzj.LJIILIIL.LIZIZ.append(c2329251Fzk.LJI('-', 0));
                        return;
                    }
                    c2329241Fzj.LJIIJJI(this);
                    c2329241Fzj.LJIIIIZZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZ(TokeniserState.CommentEndDash);
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329251Fzk.LIZ();
            c2329241Fzj.LJIILIIL.LIZIZ.append((char) 65533);
        }
    },
    CommentEndDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.48
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != 65535) {
                        StringBuilder sb = c2329241Fzj.LJIILIIL.LIZIZ;
                        sb.append('-');
                        sb.append(cLIZLLL);
                        c2329241Fzj.LIZJ = TokeniserState.Comment;
                        return;
                    }
                    c2329241Fzj.LJIIJJI(this);
                    c2329241Fzj.LJIIIIZZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.CommentEnd;
                return;
            }
            c2329241Fzj.LJIIL(this);
            StringBuilder sb2 = c2329241Fzj.LJIILIIL.LIZIZ;
            sb2.append('-');
            sb2.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.Comment;
        }
    },
    CommentEnd { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.49
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '!') {
                    if (cLIZLLL != '-') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                StringBuilder sb = c2329241Fzj.LJIILIIL.LIZIZ;
                                sb.append("--");
                                sb.append(cLIZLLL);
                                c2329241Fzj.LIZJ = TokeniserState.Comment;
                                return;
                            }
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LJIIIIZZ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                        c2329241Fzj.LJIIIIZZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIILIIL.LIZIZ.append('-');
                    return;
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZJ = TokeniserState.CommentEndBang;
                return;
            }
            c2329241Fzj.LJIIL(this);
            StringBuilder sb2 = c2329241Fzj.LJIILIIL.LIZIZ;
            sb2.append("--");
            sb2.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.Comment;
        }
    },
    CommentEndBang { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.50
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '-') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            StringBuilder sb = c2329241Fzj.LJIILIIL.LIZIZ;
                            sb.append("--!");
                            sb.append(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.Comment;
                            return;
                        }
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIIIZZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIIIZZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LJIILIIL.LIZIZ.append("--!");
                c2329241Fzj.LIZJ = TokeniserState.CommentEndDash;
                return;
            }
            c2329241Fzj.LJIIL(this);
            StringBuilder sb2 = c2329241Fzj.LJIILIIL.LIZIZ;
            sb2.append("--!");
            sb2.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.Comment;
        }
    },
    Doctype { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.51
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '>') {
                    if (cLIZLLL != 65535) {
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LIZJ = TokeniserState.BeforeDoctypeName;
                        return;
                    }
                    c2329241Fzj.LJIIJJI(this);
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LJIIL.LIZ();
                c2329241Fzj.LJIIL.getClass();
                c2329241Fzj.LJIIIZ();
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.BeforeDoctypeName;
        }
    },
    BeforeDoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.52
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LJIIL.LIZ();
                c2329241Fzj.LIZJ = TokeniserState.DoctypeName;
                return;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != 65535) {
                        if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                            c2329241Fzj.LJIIL.LIZ();
                            c2329241Fzj.LJIIL.LIZIZ.append(cLIZLLL);
                            c2329241Fzj.LIZJ = TokeniserState.DoctypeName;
                            return;
                        }
                        return;
                    }
                    c2329241Fzj.LJIIJJI(this);
                    c2329241Fzj.LJIIL.LIZ();
                    c2329241Fzj.LJIIL.getClass();
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZ();
            c2329241Fzj.LJIIL.LIZIZ.append((char) 65533);
            c2329241Fzj.LIZJ = TokeniserState.DoctypeName;
        }
    },
    DoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.53
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            if (c2329251Fzk.LJIILJJIL()) {
                c2329241Fzj.LJIIL.LIZIZ.append(c2329251Fzk.LJ());
                return;
            }
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != ' ') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r') {
                                c2329241Fzj.LJIIL.LIZIZ.append(cLIZLLL);
                                return;
                            }
                        } else {
                            c2329241Fzj.LJIIJJI(this);
                            c2329241Fzj.LJIIL.getClass();
                            c2329241Fzj.LJIIIZ();
                            c2329241Fzj.LIZJ = TokeniserState.Data;
                            return;
                        }
                    } else {
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypeName;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZIZ.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.54
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) {
            if (c2329251Fzk.LJIIIZ()) {
                c2329241Fzj.LJIIJJI(this);
                c2329241Fzj.LJIIL.getClass();
                c2329241Fzj.LJIIIZ();
                c2329241Fzj.LIZJ = TokeniserState.Data;
                return;
            }
            if (c2329251Fzk.LJIILIIL('\t', '\n', '\r', '\f', ' ')) {
                c2329251Fzk.LIZ();
                return;
            }
            if (c2329251Fzk.LJIIL('>')) {
                c2329241Fzj.LJIIIZ();
                c2329241Fzj.LIZ(TokeniserState.Data);
                return;
            }
            if (c2329251Fzk.LJIIJJI("PUBLIC")) {
                c2329241Fzj.LJIIL.getClass();
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypePublicKeyword;
            } else if (c2329251Fzk.LJIIJJI("SYSTEM")) {
                c2329241Fzj.LJIIL.getClass();
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypeSystemKeyword;
            } else {
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LJIIL.getClass();
                c2329241Fzj.LIZ(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.55
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LIZJ = TokeniserState.DoctypePublicIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZJ = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.BeforeDoctypePublicIdentifier;
        }
    },
    BeforeDoctypePublicIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.56
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LIZJ = TokeniserState.DoctypePublicIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.57
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIL.LIZJ.append(cLIZLLL);
                            return;
                        }
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIL.getClass();
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypePublicIdentifier;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZJ.append((char) 65533);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.58
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '\'') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIL.LIZJ.append(cLIZLLL);
                            return;
                        }
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIL.getClass();
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypePublicIdentifier;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZJ.append((char) 65533);
        }
    },
    AfterDoctypePublicIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.59
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.BetweenDoctypePublicAndSystemIdentifiers;
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.60
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.61
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LJIIL(this);
                c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            c2329241Fzj.LIZJ = TokeniserState.BeforeDoctypeSystemIdentifier;
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.62
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '\'') {
                        if (cLIZLLL != '>') {
                            if (cLIZLLL != 65535) {
                                c2329241Fzj.LJIIL(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                                return;
                            } else {
                                c2329241Fzj.LJIIJJI(this);
                                c2329241Fzj.LJIIL.getClass();
                                c2329241Fzj.LJIIIZ();
                                c2329241Fzj.LIZJ = TokeniserState.Data;
                                return;
                            }
                        }
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.63
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '\"') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIL.LIZLLL.append(cLIZLLL);
                            return;
                        }
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIL.getClass();
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypeSystemIdentifier;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZLLL.append((char) 65533);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.64
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != 0) {
                if (cLIZLLL != '\'') {
                    if (cLIZLLL != '>') {
                        if (cLIZLLL != 65535) {
                            c2329241Fzj.LJIIL.LIZLLL.append(cLIZLLL);
                            return;
                        }
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                    c2329241Fzj.LJIIL(this);
                    c2329241Fzj.LJIIL.getClass();
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                c2329241Fzj.LIZJ = TokeniserState.AfterDoctypeSystemIdentifier;
                return;
            }
            c2329241Fzj.LJIIL(this);
            c2329241Fzj.LJIIL.LIZLLL.append((char) 65533);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.65
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '>') {
                    if (cLIZLLL != 65535) {
                        c2329241Fzj.LJIIL(this);
                        c2329241Fzj.LIZJ = TokeniserState.BogusDoctype;
                        return;
                    } else {
                        c2329241Fzj.LJIIJJI(this);
                        c2329241Fzj.LJIIL.getClass();
                        c2329241Fzj.LJIIIZ();
                        c2329241Fzj.LIZJ = TokeniserState.Data;
                        return;
                    }
                }
                c2329241Fzj.LJIIIZ();
                c2329241Fzj.LIZJ = TokeniserState.Data;
            }
        }
    },
    BogusDoctype { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.66
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '>') {
                if (cLIZLLL == 65535) {
                    c2329241Fzj.LJIIIZ();
                    c2329241Fzj.LIZJ = TokeniserState.Data;
                    return;
                }
                return;
            }
            c2329241Fzj.LJIIIZ();
            c2329241Fzj.LIZJ = TokeniserState.Data;
        }
    },
    CdataSection { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.67
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk) throws IOException {
            String strLIZJ;
            int iLJIILL = c2329251Fzk.LJIILL("]]>");
            if (iLJIILL != -1) {
                strLIZJ = C2329251Fzk.LIZJ(c2329251Fzk.LIZ, c2329251Fzk.LJII, c2329251Fzk.LJ, iLJIILL);
                c2329251Fzk.LJ += iLJIILL;
            } else {
                c2329251Fzk.LIZIZ();
                char[] cArr = c2329251Fzk.LIZ;
                String[] strArr = c2329251Fzk.LJII;
                int i = c2329251Fzk.LJ;
                strLIZJ = C2329251Fzk.LIZJ(cArr, strArr, i, c2329251Fzk.LIZJ - i);
                c2329251Fzk.LJ = c2329251Fzk.LIZJ;
            }
            c2329241Fzj.LJII.append(strLIZJ);
            if (c2329251Fzk.LJIIJ("]]>") || c2329251Fzk.LJIIIZ()) {
                final String string = c2329241Fzj.LJII.toString();
                c2329241Fzj.LJI(new C2327821FxR(string) { // from class: X.1FxS
                    @Override // X.C2327821FxR
                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("<![CDATA[");
                        sb.append(this.LIZIZ);
                        sb.append("]]>");
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZIZ = string;
                    }
                });
                c2329241Fzj.LIZJ = TokeniserState.Data;
            }
        }
    };

    public static final char[] attributeSingleValueCharsSorted = {0, '&', '\''};
    public static final char[] attributeDoubleValueCharsSorted = {0, '\"', '&'};
    public static final char[] attributeNameCharsSorted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
    public static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
    public static final String replacementStr = String.valueOf((char) 65533);

    TokeniserState() {
        throw null;
    }

    public abstract void read(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk);

    public static void readCharRef(C2329241Fzj c2329241Fzj, TokeniserState tokeniserState) throws IOException {
        int[] iArrLIZJ = c2329241Fzj.LIZJ(null, false);
        if (iArrLIZJ == null) {
            c2329241Fzj.LJFF('&');
        } else {
            c2329241Fzj.LJII(new String(iArrLIZJ, 0, iArrLIZJ.length));
        }
        c2329241Fzj.LIZJ = tokeniserState;
    }

    TokeniserState(AnonymousClass1 anonymousClass1) {
    }

    public static void handleDataEndTag(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk, TokeniserState tokeniserState) throws IOException {
        if (c2329251Fzk.LJIILJJIL()) {
            String strLJ = c2329251Fzk.LJ();
            c2329241Fzj.LJIIIIZZ.LJI(strLJ);
            c2329241Fzj.LJII.append(strLJ);
            return;
        }
        if (c2329241Fzj.LJIILIIL() && !c2329251Fzk.LJIIIZ()) {
            char cLIZLLL = c2329251Fzk.LIZLLL();
            if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ') {
                if (cLIZLLL != '/') {
                    if (cLIZLLL != '>') {
                        c2329241Fzj.LJII.append(cLIZLLL);
                    } else {
                        c2329241Fzj.LJIIJ();
                        c2329241Fzj.LIZJ = Data;
                        return;
                    }
                } else {
                    c2329241Fzj.LIZJ = SelfClosingStartTag;
                    return;
                }
            } else {
                c2329241Fzj.LIZJ = BeforeAttributeName;
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("</");
        sb.append(c2329241Fzj.LJII.toString());
        c2329241Fzj.LJII(StringBuilderCache.release(sb));
        c2329241Fzj.LIZJ = tokeniserState;
    }

    public static void readEndTag(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (c2329251Fzk.LJIILJJIL()) {
            c2329241Fzj.LIZLLL(false);
            c2329241Fzj.LIZJ = tokeniserState;
        } else {
            c2329241Fzj.LJII("</");
            c2329241Fzj.LIZJ = tokeniserState2;
        }
    }

    public static void readData(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        char cLJIIIIZZ = c2329251Fzk.LJIIIIZZ();
        if (cLJIIIIZZ != 0) {
            if (cLJIIIIZZ != '<') {
                if (cLJIIIIZZ != 65535) {
                    c2329241Fzj.LJII(c2329251Fzk.LJI('<', 0));
                    return;
                } else {
                    c2329241Fzj.LJI(new C2327921Fxb());
                    return;
                }
            }
            c2329241Fzj.LIZ(tokeniserState2);
            return;
        }
        c2329241Fzj.LJIIL(tokeniserState);
        c2329251Fzk.LIZ();
        c2329241Fzj.LJFF((char) 65533);
    }

    public static void handleDataDoubleEscapeTag(C2329241Fzj c2329241Fzj, C2329251Fzk c2329251Fzk, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        if (c2329251Fzk.LJIILJJIL()) {
            String strLJ = c2329251Fzk.LJ();
            c2329241Fzj.LJII.append(strLJ);
            c2329241Fzj.LJII(strLJ);
            return;
        }
        char cLIZLLL = c2329251Fzk.LIZLLL();
        if (cLIZLLL != '\t' && cLIZLLL != '\n' && cLIZLLL != '\f' && cLIZLLL != '\r' && cLIZLLL != ' ' && cLIZLLL != '/' && cLIZLLL != '>') {
            c2329251Fzk.LJIILLIIL();
            c2329241Fzj.LIZJ = tokeniserState2;
        } else {
            if (c2329241Fzj.LJII.toString().equals("script")) {
                c2329241Fzj.LIZJ = tokeniserState;
            } else {
                c2329241Fzj.LIZJ = tokeniserState2;
            }
            c2329241Fzj.LJFF(cLIZLLL);
        }
    }
}
