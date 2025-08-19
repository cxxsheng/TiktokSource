package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.C0XNL;
import X.C1611760rw3;
import X.C1611790rw6;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C757540Tgr;
import X.C835370Wj6;
import X.InterfaceC1611810rw8;
import Y.AComparatorS83S0000000_32;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function2;

/* loaded from: classes27.dex */
public class HashTagMentionEditText extends MentionEditText {
    public static final /* synthetic */ int Q = 0;
    public String L;
    public int M;
    public final HashSet<String> N;

    /* renamed from: O, reason: collision with root package name */
    public C835370Wj6 f12776O;
    public ViewTreeObserver.OnWindowFocusChangeListener P;

    public void setOnExtraListListener(InterfaceC1611810rw8 interfaceC1611810rw8) {
    }

    public String getCreationId() {
        return this.L;
    }

    public int getVideoType() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText
    public List<TextExtraStruct> getCompatTextExtraStructList() {
        return getTextExtraStructListWithHashTag();
    }

    public boolean getConstrainHeight() {
        if (this.f12776O != null) {
            return true;
        }
        return false;
    }

    public List<TextExtraStruct> getTextExtraStructListWithHashTag() {
        return getTextExtraStructListWithHashTagWithoutListen();
    }

    public List<TextExtraStruct> getTextExtraStructListWithHashTagWithoutListen() {
        boolean zIsStarAtlasTag;
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList arrayList = new ArrayList();
            for (MentionEditText.MentionSpan mentionSpan : getMentionText()) {
                if (mentionSpan.c == 0) {
                    mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                    mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                    arrayList.add(mentionSpan.d);
                }
            }
            ArrayList arrayList2 = (ArrayList) LJIILIIL(getText().toString(), this.f12780J);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C757540Tgr c757540Tgr = (C757540Tgr) it.next();
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setType(1);
                int iIndexOf = arrayList2.indexOf(c757540Tgr);
                MentionEditText.MentionSpan[] mentionText = getMentionText();
                if (mentionText != null && iIndexOf >= 0 && iIndexOf < mentionText.length) {
                    zIsStarAtlasTag = mentionText[iIndexOf].d.isStarAtlasTag();
                } else {
                    zIsStarAtlasTag = false;
                }
                textExtraStruct.setStarAtlasTag(zIsStarAtlasTag);
                textExtraStruct.setHashTagName(c757540Tgr.LIZJ.toLowerCase(Locale.US).replaceAll("#", ""));
                textExtraStruct.setStart(c757540Tgr.LIZ);
                textExtraStruct.setEnd(c757540Tgr.LIZIZ);
                arrayList.add(textExtraStruct);
            }
            return arrayList;
        }
        return null;
    }

    public void setCreationId(String str) {
        this.L = str;
    }

    public void setVideoType(int i) {
        this.M = i;
    }

    public void setWindowFocusChangeListener(ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener) {
        this.P = onWindowFocusChangeListener;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = this.P;
        if (onWindowFocusChangeListener != null) {
            onWindowFocusChangeListener.onWindowFocusChanged(z);
        }
    }

    public void setConstrainHeight(boolean z) {
        if (z) {
            if (this.f12776O == null) {
                this.f12776O = new C835370Wj6(this);
            }
        } else {
            if (this.f12776O == null) {
                return;
            }
            this.f12776O = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText, com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.HashTagMentionEditText", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_HashTagMentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText
    public void setTextExtraList(List<TextExtraStruct> list) {
        super.setTextExtraList(list);
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            if (CollectionUtils.isEmpty(list)) {
                return;
            }
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct != null && textExtraStruct.getType() == 1 && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() >= 0) {
                    textExtraStruct.isStarAtlasTag();
                    MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getType(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid());
                    mentionSpan.d.setStarAtlasTag(textExtraStruct.isStarAtlasTag());
                    text.setSpan(mentionSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                }
            }
        }
    }

    public final void LJIILJJIL(boolean z) {
        int i;
        int i2;
        if (getText() == null) {
            return;
        }
        System.currentTimeMillis();
        LJIIJJI();
        ArrayList arrayList = new ArrayList();
        String string = getText().toString();
        Iterator it = ((ArrayList) LJIILIIL(string, this.f12780J)).iterator();
        while (it.hasNext()) {
            C757540Tgr c757540Tgr = (C757540Tgr) it.next();
            arrayList.add(new C1611760rw3(c757540Tgr.LIZ, c757540Tgr.LIZIZ));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        List<C1611760rw3> list = this.G;
        if (list != null && !((ArrayList) list).isEmpty()) {
            arrayList2.addAll(this.G);
        }
        Collections.sort(arrayList2, new AComparatorS83S0000000_32(9));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it2 = arrayList.iterator();
        while (true) {
            i = 0;
            zIsStarAtlasTag = false;
            zIsStarAtlasTag = false;
            boolean zIsStarAtlasTag = false;
            if (!it2.hasNext()) {
                break;
            }
            C1611760rw3 c1611760rw3 = (C1611760rw3) it2.next();
            if (!z) {
                int selectionStart = getSelectionStart() - 1;
                int selectionEnd = getSelectionEnd() - 1;
                if (c1611760rw3.LIZ > selectionStart || c1611760rw3.LIZIZ < selectionEnd) {
                    int selectionStart2 = getSelectionStart() + 1;
                    int selectionEnd2 = getSelectionEnd() + 1;
                    if (c1611760rw3.LIZ > selectionStart2 || c1611760rw3.LIZIZ < selectionEnd2) {
                    }
                }
            }
            spannableStringBuilder.append((CharSequence) string.substring(c1611760rw3.LIZ, c1611760rw3.LIZIZ));
            int iIndexOf = arrayList.indexOf(c1611760rw3);
            MentionEditText.MentionSpan[] mentionText = getMentionText();
            if (mentionText != null && iIndexOf >= 0 && iIndexOf < mentionText.length) {
                zIsStarAtlasTag = mentionText[iIndexOf].d.isStarAtlasTag();
            }
            MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(spannableStringBuilder.toString(), "", 1, "", "");
            mentionSpan.d.setStarAtlasTag(zIsStarAtlasTag);
            LJIILL(c1611760rw3.LIZ, c1611760rw3.LIZIZ);
            getText().setSpan(mentionSpan, c1611760rw3.LIZ, c1611760rw3.LIZIZ, 33);
            spannableStringBuilder.clear();
        }
        int length = string.length();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C1611760rw3 c1611760rw32 = (C1611760rw3) it3.next();
            if (i >= 0 && (i2 = c1611760rw32.LIZ) <= length && i <= i2) {
                LJIILL(i, i2);
                i = c1611760rw32.LIZIZ;
            }
        }
        if (i <= length) {
            LJIILL(i, length);
        }
        LJIIIIZZ();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("full: ");
        sb.append(z);
        sb.append("\n  text: ");
        sb.append(getText().toString());
        sb.append(" and se: ");
        sb.append(getSelectionEnd());
        C1G59.LIZLLL(c1776250wDM, "MentionEditText", StringBuilderCache.release(sb));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C835370Wj6 c835370Wj6 = this.f12776O;
        if (c835370Wj6 != null) {
            c835370Wj6.LIZIZ(i2, new Function2() { // from class: X.0rw7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    HashTagMentionEditText.LJIIL(this.a, (Integer) obj, (Integer) obj2);
                    return null;
                }
            });
        }
    }

    public HashTagMentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = "";
        this.N = new HashSet<>();
        this.f12776O = null;
        this.P = null;
        if (!C2268221DjV.LIZ().getAccountService().isChildrenMode()) {
            addTextChangedListener(new C1611790rw6(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText
    public final void LJIIJ(MentionEditText.MentionSpan mentionSpan, C1611760rw3 c1611760rw3) {
        if (!TextUtils.isEmpty(mentionSpan.b) && !this.N.contains(mentionSpan.b)) {
            if (((HashSet) this.f12780J).contains(mentionSpan.b)) {
                ((ArrayList) this.G).add(c1611760rw3);
            }
        }
    }

    public final void LJIILL(int i, int i2) {
        if (i >= i2 || getText() == null) {
            return;
        }
        for (MentionEditText.MentionSpan mentionSpan : (MentionEditText.MentionSpan[]) getText().getSpans(i, i2, MentionEditText.MentionSpan.class)) {
            getText().removeSpan(mentionSpan);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<X.C757540Tgr> LJIILIIL(java.lang.String r11, java.util.Set<java.lang.String> r12) {
        /*
            java.util.TreeSet r9 = new java.util.TreeSet
            X.0TqH r0 = new X.0TqH
            r0.<init>()
            r9.<init>(r0)
            java.util.ArrayList r0 = X.C763440TqN.LIZIZ(r11)
            java.util.Iterator r6 = r0.iterator()
            r1 = 0
        L13:
            boolean r0 = r6.hasNext()
            r5 = 1
            if (r0 == 0) goto L50
            java.lang.Object r4 = r6.next()
            java.lang.String r4 = (java.lang.String) r4
            int r3 = r11.indexOf(r4, r1)
            if (r3 < 0) goto L13
            if (r12 == 0) goto L4e
            java.util.Iterator r2 = r12.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r11.indexOf(r0, r1)
            if (r3 != r0) goto L2c
        L3e:
            int r1 = r4.length()
            int r1 = r1 + r3
            if (r5 != 0) goto L13
            X.0Tgr r0 = new X.0Tgr
            r0.<init>(r4, r3, r1)
            r9.add(r0)
            goto L13
        L4e:
            r5 = 0
            goto L3e
        L50:
            if (r12 == 0) goto Lac
            java.util.Iterator r10 = r12.iterator()
        L56:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r8 = r10.next()
            java.lang.String r8 = (java.lang.String) r8
            r6 = 0
        L63:
            int r7 = r11.indexOf(r8, r6)
            if (r7 < 0) goto L56
            int r6 = r8.length()
            int r6 = r6 + r7
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r9.iterator()
            r3 = 1
        L78:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r2 = r4.next()
            X.0Tgr r2 = (X.C757540Tgr) r2
            int r1 = r2.LIZIZ
            if (r1 < r7) goto L78
            int r0 = r2.LIZ
            if (r0 > r6) goto L9c
            if (r0 != r7) goto L94
            if (r1 >= r6) goto L9a
            r5.add(r2)
            goto L78
        L94:
            if (r0 <= r7) goto L9a
            r5.add(r2)
            goto L78
        L9a:
            r3 = 0
            goto L78
        L9c:
            r9.removeAll(r5)
            if (r3 == 0) goto La9
            X.0Tgr r0 = new X.0Tgr
            r0.<init>(r8, r7, r6)
            r9.add(r0)
        La9:
            if (r7 >= r6) goto L56
            goto L63
        Lac:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r9)
            X.0TqH r0 = new X.0TqH
            r0.<init>()
            java.util.Collections.sort(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText.LJIILIIL(java.lang.String, java.util.Set):java.util.List");
    }

    public static /* synthetic */ void LJIIL(HashTagMentionEditText hashTagMentionEditText, Integer num, Integer num2) {
        hashTagMentionEditText.getClass();
        hashTagMentionEditText.setMeasuredDimension(num.intValue(), num2.intValue());
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText, com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        super.onTextChanged(charSequence, i, i2, i3);
        if (i2 > 0 && i3 == 0) {
            if (charSequence == null) {
                string = "";
            } else {
                string = charSequence.toString();
            }
            Iterator it = ((HashSet) this.f12780J).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!string.contains(str)) {
                    this.N.add(str);
                }
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C835370Wj6 c835370Wj6 = this.f12776O;
        if (c835370Wj6 != null) {
            c835370Wj6.LIZ();
        }
    }
}
