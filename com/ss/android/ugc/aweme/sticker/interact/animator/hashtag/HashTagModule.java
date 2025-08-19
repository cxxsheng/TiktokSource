package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.C0T21;
import X.C1EHO;
import X.C757540Tgr;
import X.C763570Tqa;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagModule;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class HashTagModule {
    public final HashTagMentionEditText LIZ;
    public final C1EHO LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public final Lazy LJFF;
    public final boolean LJI;
    public C0T21 LJII;

    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            this.LIZIZ.LJIIZILJ("");
            this.LIZIZ.LJIJJLI(true);
        } else {
            this.LIZIZ.LJIIZILJ(str);
            this.LIZIZ.LJIJJLI(true);
        }
    }

    public final void LIZ(AVChallenge challenge) {
        Set<String> set;
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        this.LIZIZ.LJIJJLI(false);
        this.LIZLLL = false;
        int selectionStart = this.LIZ.getSelectionStart();
        String strSubstring = String.valueOf(this.LIZ.getText()).substring(0, selectionStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (C763570Tqa.LIZ(strSubstring) || StringsKt__StringsJVMKt.endsWith$default(strSubstring, "#", false, 2, null)) {
            String challengeName = challenge.getChallengeName();
            C757540Tgr c757540Tgr = new C757540Tgr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#");
            sb.append(challengeName);
            sb.append(" ");
            String strRelease = StringBuilderCache.release(sb);
            int length = strSubstring.length();
            c757540Tgr.LIZ = length;
            c757540Tgr.LIZJ = strRelease;
            c757540Tgr.LIZIZ = length + strRelease.length();
            Editable text = this.LIZ.getText();
            if (text != null) {
                text.replace(StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "#", 0, false, 6, (Object) null), selectionStart, c757540Tgr.LIZJ);
            }
            this.LIZ.LJIILJJIL(true);
            HashTagMentionEditText hashTagMentionEditText = this.LIZ;
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.requestFocus();
            }
            String tagStr = c757540Tgr.LIZJ;
            Intrinsics.checkNotNullExpressionValue(tagStr, "tagStr");
            int length2 = tagStr.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length2) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length2;
                }
                if (Intrinsics.compare((int) tagStr.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length2--;
                }
            }
            String string = tagStr.subSequence(i2, length2 + 1).toString();
            if (!C763570Tqa.LIZ(string) && (set = this.LIZ.f12780J) != null) {
                ((HashSet) set).add(string);
            }
        }
    }

    public HashTagModule(HashTagMentionEditText widget, C1EHO callback) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = widget;
        this.LIZIZ = callback;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 221));
        this.LJI = true;
        widget.addTextChangedListener(new TextWatcher() { // from class: X.1EHP
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                int i;
                Intrinsics.checkNotNullParameter(s, "s");
                HashTagModule hashTagModule = this.a;
                if (hashTagModule.LIZLLL) {
                    if (hashTagModule.LJI) {
                        List<TextExtraStruct> textExtraStructListWithHashTag = hashTagModule.LIZ.getTextExtraStructListWithHashTag();
                        if (textExtraStructListWithHashTag == null || ((textExtraStructListWithHashTag instanceof Collection) && textExtraStructListWithHashTag.isEmpty())) {
                            i = 0;
                        } else {
                            Iterator<T> it = textExtraStructListWithHashTag.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (((TextExtraStruct) it.next()).getType() == 1 && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                            if (i >= 10) {
                                return;
                            }
                        }
                        if (hashTagModule.LIZIZ.LJIJJ() + i >= 30) {
                            CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), hashTagModule.LIZ.getContext().getResources().getString(R.string.__res_0x7f112a51, 30));
                            return;
                        }
                        if (!hashTagModule.LIZIZ.LJIJI()) {
                            return;
                        }
                        String str = this.a.LIZJ;
                        Intrinsics.checkNotNull(str);
                        if (StringsKt__StringsJVMKt.endsWith$default(str, "＃", false, 2, null)) {
                            s.replace(s.length() - 1, s.length(), "#");
                            this.a.LIZJ = s.toString();
                        }
                        String str2 = this.a.LIZJ;
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt__StringsJVMKt.endsWith$default(str2, "#", false, 2, null)) {
                            this.a.LIZIZ("");
                            if (this.a.LIZIZ.LJJI()) {
                                this.a.LIZIZ.LJJ();
                                C0T21 c0t21 = this.a.LJII;
                                if (c0t21 != null) {
                                    c0t21.LJII("button");
                                    return;
                                }
                                return;
                            }
                            C0T21 c0t212 = this.a.LJII;
                            if (c0t212 == null) {
                                return;
                            }
                            c0t212.LJII("input");
                            return;
                        }
                        String str3 = this.a.LIZJ;
                        Intrinsics.checkNotNull(str3);
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str3, '#', 0, false, 6, (Object) null);
                        HashTagModule hashTagModule2 = this.a;
                        String str4 = hashTagModule2.LIZJ;
                        Intrinsics.checkNotNull(str4);
                        int i2 = iLastIndexOf$default + 1;
                        String str5 = this.a.LIZJ;
                        Intrinsics.checkNotNull(str5);
                        String strSubstring = str4.substring(i2, str5.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        hashTagModule2.LIZIZ(strSubstring);
                        return;
                    }
                    return;
                }
                hashTagModule.LIZIZ.LJIJJLI(false);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                String string;
                String str;
                C1EHQ c1ehq;
                Intrinsics.checkNotNullParameter(s, "s");
                Editable text = this.a.LIZ.getText();
                HashTagModule hashTagModule = this.a;
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                hashTagModule.LIZJ = string;
                String str2 = this.a.LIZJ;
                if (str2 != null && StringsKt__StringsJVMKt.endsWith$default(str2, "\n", false, 2, null)) {
                    this.a.LIZLLL = false;
                    return;
                }
                if (C763570Tqa.LIZ(this.a.LIZJ)) {
                    this.a.LIZLLL = true;
                    return;
                }
                if (i3 == 1 && !TextUtils.isEmpty(s)) {
                    char cCharAt = s.toString().charAt(i);
                    if ('#' != cCharAt && 65283 != cCharAt) {
                        return;
                    }
                    this.a.LIZLLL = true;
                    return;
                }
                String str3 = this.a.LIZJ;
                Intrinsics.checkNotNull(str3);
                if (!StringsKt__StringsJVMKt.endsWith$default(str3, "#", false, 2, null)) {
                    String str4 = this.a.LIZJ;
                    Intrinsics.checkNotNull(str4);
                    if (!StringsKt__StringsJVMKt.endsWith$default(str4, "＃", false, 2, null)) {
                        HashTagModule hashTagModule2 = this.a;
                        if (hashTagModule2.LIZLLL) {
                            String str5 = hashTagModule2.LIZJ;
                            Intrinsics.checkNotNull(str5);
                            if (str5.length() != 0 && this.a.LJFF.getValue() != null) {
                                Object value = this.a.LJFF.getValue();
                                Intrinsics.checkNotNull(value);
                                value.getClass();
                            }
                        }
                        HashTagModule hashTagModule3 = this.a;
                        hashTagModule3.LIZLLL = false;
                        hashTagModule3.LIZIZ.LJIJJLI(false);
                        return;
                    }
                }
                HashTagModule hashTagModule4 = this.a;
                hashTagModule4.LIZLLL = true;
                if (i3 == 0) {
                    str = "clear_to_sharp";
                } else {
                    str = "input_sharp";
                }
                if (hashTagModule4.LJFF.getValue() == null || (c1ehq = (C1EHQ) hashTagModule4.LJFF.getValue()) == null) {
                    return;
                }
                if (Intrinsics.areEqual(str, "click_tag_button")) {
                    c1ehq.b = true;
                } else if (c1ehq.b) {
                    c1ehq.b = false;
                    return;
                }
                CreativeMonitorExperiment.LJII("show_tag", new ALambdaS173S1100000_49(c1ehq, str, 7));
            }
        });
    }
}
