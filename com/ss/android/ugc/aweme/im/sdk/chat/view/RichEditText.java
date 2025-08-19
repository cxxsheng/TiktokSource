package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0FEA;
import X.C0FF8;
import X.C0XNL;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1747050vSG;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2190708bO;
import X.C559630LqQ;
import X.InterfaceC1718670uiU;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS121S0201000_32;
import kotlin.jvm.internal.ALambdaS208S1100000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes29.dex */
public abstract class RichEditText extends DmtEditText {
    public View.OnKeyListener e;
    public final ISmallEmojiAdapter f;
    public Function0<Unit> g;
    public String h;
    public boolean i;

    public final InterfaceC1718670uiU getMOnMentionInputListener() {
        return null;
    }

    public final void setMOnMentionInputListener(InterfaceC1718670uiU interfaceC1718670uiU) {
    }

    public final Function0<Unit> getHeightChangeListener() {
        return this.g;
    }

    public String getsetTextfrom() {
        return this.h;
    }

    public final C1717200ug7 getComponentInfoSpan() {
        Object[] spans;
        List list;
        Editable text = getText();
        C1717200ug7 c1717200ug7 = null;
        if (text != null && (spans = text.getSpans(0, text.length(), C1717200ug7.class)) != null && (list = ArraysKt___ArraysKt.toList(spans)) != null && (c1717200ug7 = (C1717200ug7) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            c1717200ug7.LIZLLL(new Range(text.getSpanStart(c1717200ug7), text.getSpanEnd(c1717200ug7)));
        }
        return c1717200ug7;
    }

    public final C1717130ug0 getFinalMentionSpans() {
        Object[] spans;
        List list;
        Editable text = getText();
        if (text == null || (spans = text.getSpans(0, text.length(), C1717130ug0.class)) == null || (list = ArraysKt___ArraysKt.toList(spans)) == null || list.isEmpty()) {
            return null;
        }
        C1717130ug0 c1717130ug0 = (C1717130ug0) list.get(list.size() - 1);
        c1717130ug0.LJII(new Range(text.getSpanStart(c1717130ug0), text.getSpanEnd(c1717130ug0)));
        return c1717130ug0;
    }

    public final List<C1717130ug0> getMentionSpans() {
        Object[] spans;
        Editable text = getText();
        List<C1717130ug0> list = null;
        if (text != null && (spans = text.getSpans(0, text.length(), C1717130ug0.class)) != null && (list = ArraysKt___ArraysKt.toList(spans)) != null) {
            for (C1717130ug0 c1717130ug0 : list) {
                c1717130ug0.LJII(new Range(text.getSpanStart(c1717130ug0), text.getSpanEnd(c1717130ug0)));
            }
        }
        return list;
    }

    public final C1717220ug9 getQuickReplySpan() {
        Object[] spans;
        List list;
        Editable text = getText();
        C1717220ug9 c1717220ug9 = null;
        if (text != null && (spans = text.getSpans(0, text.length(), C1717220ug9.class)) != null && (list = ArraysKt___ArraysKt.toList(spans)) != null && (c1717220ug9 = (C1717220ug9) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            c1717220ug9.LIZJ(new Range(text.getSpanStart(c1717220ug9), text.getSpanEnd(c1717220ug9)));
        }
        return c1717220ug9;
    }

    public final C1717210ug8 getSuggestMsgSpan() {
        Object[] spans;
        List list;
        Editable text = getText();
        C1717210ug8 c1717210ug8 = null;
        if (text != null && (spans = text.getSpans(0, text.length(), C1717210ug8.class)) != null && (list = ArraysKt___ArraysKt.toList(spans)) != null && (c1717210ug8 = (C1717210ug8) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            c1717210ug8.LIZLLL(new Range(text.getSpanStart(c1717210ug8), text.getSpanEnd(c1717210ug8)));
        }
        return c1717210ug8;
    }

    public final List<String> getMentionLabels() {
        List<C1717130ug0> mentionSpans = getMentionSpans();
        if (mentionSpans != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mentionSpans) {
                C1717130ug0 c1717130ug0 = (C1717130ug0) obj;
                if (c1717130ug0.LJ() == 2 && StringUtilKt.isNotNullOrEmpty(c1717130ug0.LIZIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZIZ = ((C1717130ug0) it.next()).LIZIZ();
                if (strLIZIZ != null) {
                    arrayList2.add(strLIZIZ);
                }
            }
            return arrayList2;
        }
        return null;
    }

    public final List<String> getSingleMentionIds() {
        List<C1717130ug0> mentionSpans = getMentionSpans();
        if (mentionSpans != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mentionSpans) {
                C1717130ug0 c1717130ug0 = (C1717130ug0) obj;
                if (c1717130ug0.LJ() == 0 && StringUtilKt.isNotNullOrEmpty(c1717130ug0.LIZIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZIZ = ((C1717130ug0) it.next()).LIZIZ();
                if (strLIZIZ != null) {
                    arrayList2.add(strLIZIZ);
                }
            }
            return arrayList2;
        }
        return null;
    }

    public final Pair<List<String>, List<String>> getSingleMentionIdsAndLabels() {
        List<C1717130ug0> mentionSpans = getMentionSpans();
        if (mentionSpans != null && !mentionSpans.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C1717130ug0 c1717130ug0 : mentionSpans) {
                int iLJ = c1717130ug0.LJ();
                String strLIZIZ = c1717130ug0.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                if (strLIZIZ.length() != 0) {
                    if (iLJ != 0) {
                        if (iLJ == 2) {
                            arrayList2.add(strLIZIZ);
                        }
                    } else {
                        arrayList.add(strLIZIZ);
                    }
                }
            }
            return new Pair<>(arrayList, arrayList2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText.LJIIJJI():boolean");
    }

    public final void setDeleting(boolean z) {
        this.i = z;
    }

    public final void setHeightChangeListener(Function0<Unit> function0) {
        this.g = function0;
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.e = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    public final void LIZJ(String str) {
        if (getEditableText() == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            LJIIJ("addInputText", new ALambdaS208S1100000_32(this, str, 2));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content=");
        sb.append((Object) getText());
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(String recallMsg) {
        Intrinsics.checkNotNullParameter(recallMsg, "recallMsg");
        if (getEditableText() == null) {
            return;
        }
        int selectionStart = getSelectionStart();
        if (selectionStart < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRecallText index invalid: ");
            sb.append(selectionStart);
            IMLog.e("RichEditText", StringBuilderCache.release(sb));
            return;
        }
        LJIIJ("addRichTextInfoText", new ALambdaS121S0201000_32(this, selectionStart, new SpannableString(recallMsg), 3));
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        try {
            final InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            Intrinsics.checkNotNull(inputConnectionOnCreateInputConnection);
            return new InputConnectionWrapper(this, inputConnectionOnCreateInputConnection, this) { // from class: X.0rwB
                public final RichEditText LIZ;
                public final /* synthetic */ RichEditText LIZIZ;

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean sendKeyEvent(KeyEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.getAction() == 0 && event.getKeyCode() == 67 && this.LIZ.LJIIJJI()) {
                        View.OnKeyListener onKeyListener = this.LIZIZ.e;
                        if (onKeyListener != null) {
                            onKeyListener.onKey(this.LIZ, event.getKeyCode(), event);
                        }
                    } else if (!super.sendKeyEvent(event)) {
                        return false;
                    }
                    return true;
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean deleteSurroundingText(int i, int i2) {
                    if ((i != 1 || i2 != 0 || !this.LIZ.LJIIJJI()) && !super.deleteSurroundingText(i, i2)) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(inputConnectionOnCreateInputConnection, true);
                    Intrinsics.checkNotNullParameter(inputConnectionOnCreateInputConnection, "target");
                    Intrinsics.checkNotNullParameter(this, "editText");
                    this.LIZIZ = this;
                    this.LIZ = this;
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric1", "ocinpcon12", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            return super.onCreateInputConnection(editorInfo);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric1", "com_ss_android_ugc_aweme_im_sdk_chat_view_RichEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (getEditableText() == null) {
            return;
        }
        int selectionStart = getSelectionStart();
        if (selectionStart < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addEmojiText index invalid: ");
            sb.append(selectionStart);
            IMLog.e("RichEditText", StringBuilderCache.release(sb));
            return;
        }
        SpannableString spannableString = new SpannableString(emojiText);
        Drawable realDrawable = this.f.getRealDrawable(getContext(), emojiText);
        if (realDrawable != null) {
            int lineHeight = getLineHeight();
            realDrawable.setBounds(0, 0, (int) ((lineHeight * ((realDrawable.getIntrinsicWidth() + 0.0f) / realDrawable.getIntrinsicHeight())) + 0.5f), lineHeight);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2190708bO(realDrawable), 0, spannableString.length(), 33);
        }
        LJIIJ("addEmojiText", new ALambdaS121S0201000_32(this, selectionStart, spannableString, 2));
    }

    public final void LJI(RecommendQuickReply quickReply) {
        Intrinsics.checkNotNullParameter(quickReply, "quickReply");
        if (getEditableText() == null) {
            return;
        }
        String str = quickReply.content;
        if (str != null && str.length() != 0) {
            SpannableString spannableString = new SpannableString(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1717220ug9(quickReply), 0, spannableString.length(), 33);
            LJIIJ("addQuickReply", new ALambdaS557S0200000_32(this, spannableString, 74));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content=");
            sb.append(str);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public final void LJIILIIL(String str) {
        List<C1717130ug0> mentionSpans;
        if (str != null && str.length() != 0 && (mentionSpans = getMentionSpans()) != null && !mentionSpans.isEmpty()) {
            Iterator it = CollectionsKt___CollectionsKt.reversed(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(mentionSpans), new ALambdaS85S1000000_34(str, 16)), AFLambdaS392S0000000_34.get$arr$(245))))).iterator();
            while (it.hasNext()) {
                LJIIJ("removeMentionText", new ALambdaS559S0200000_34(this, (Range) it.next(), 78));
            }
        }
    }

    public final void LJIIL(AtCollectionType atCollectionType) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        List<C1717130ug0> mentionSpans = getMentionSpans();
        if (mentionSpans != null && !mentionSpans.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mentionSpans) {
                C1717130ug0 c1717130ug0 = (C1717130ug0) obj;
                if (c1717130ug0.LJ() == 2 && StringsKt__StringsJVMKt.equals$default(c1717130ug0.LIZIZ(), String.valueOf(atCollectionType.getType()), false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Range rangeLIZJ = ((C1717130ug0) it.next()).LIZJ();
                if (rangeLIZJ != null) {
                    arrayList2.add(rangeLIZJ);
                }
            }
            Iterator it2 = CollectionsKt___CollectionsKt.reversed(arrayList2).iterator();
            while (it2.hasNext()) {
                LJIIJ("removeMentionText", new ALambdaS559S0200000_34(this, (Range) it2.next(), 79));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RichEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIILL(CharSequence charSequence, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.h = from;
        super.setText(charSequence);
        this.h = null;
    }

    public final boolean LJ(AtCollectionType atCollectionType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        return LIZLLL(2, atCollectionType.getTitle(), String.valueOf(atCollectionType.getType()), map);
    }

    public final void LJIIJ(String from, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(block, "block");
        this.h = from;
        block.invoke();
        this.h = null;
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        Range rangeLIZIZ;
        Object next;
        super.onSelectionChanged(i, i2);
        List<C1717130ug0> mentionSpans = getMentionSpans();
        if (mentionSpans != null) {
            Iterator<T> it = mentionSpans.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Range rangeLIZJ = ((C1717130ug0) next).LIZJ();
                    if (rangeLIZJ != null && rangeLIZJ.isWrappedBy(i, i2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1717130ug0 c1717130ug0 = (C1717130ug0) next;
            if (c1717130ug0 != null) {
                LJIILJJIL(c1717130ug0.LIZJ(), i, i2);
                return;
            }
        }
        C1717200ug7 componentInfoSpan = getComponentInfoSpan();
        if (componentInfoSpan != null && (rangeLIZIZ = componentInfoSpan.LIZIZ()) != null && rangeLIZIZ.isWrappedBy(i, i2)) {
            LJIILJJIL(componentInfoSpan.LIZIZ(), i, i2);
        }
    }

    public final void LJIIIZ(SuggestMsg suggestMsg, Long l) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        if (getEditableText() == null) {
            return;
        }
        String str2 = suggestMsg.content;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            SpannableString spannableString = new SpannableString(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1717210ug8(suggestMsg, l), 0, spannableString.length(), 33);
            LJIIJ("addSuggestMsg", new ALambdaS557S0200000_32(this, spannableString, 75));
        }
        ComponentInfo componentInfo = suggestMsg.component_info;
        if (componentInfo != null && (str = componentInfo.content) != null && str.length() != 0) {
            SpannableString spannableString2 = new SpannableString(C0FEA.LIZ(R.string.__res_0x7f114b14));
            C1717200ug7 c1717200ug7 = new C1717200ug7(componentInfo);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, C1717200ug7.LIZJ(context), 0, spannableString2.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, c1717200ug7, 0, spannableString2.length(), 33);
            LJIIJ("addSuggestMsg2", new ALambdaS557S0200000_32(this, spannableString2, 76));
        }
    }

    public final void LJII(CharSequence inputText, ArrayList<RichTextInfo> richTextInfos) {
        String str;
        String str2;
        String str3 = "";
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(richTextInfos, "richTextInfos");
        try {
            if (C1748690vUu.LIZIZ(richTextInfos)) {
                int size = richTextInfos.size();
                List list = StringsKt___StringsKt.toList(inputText);
                String strRelease = "";
                int length = 0;
                int i = 0;
                while (length < list.size()) {
                    int i2 = 2;
                    if (i >= size || richTextInfos.get(i).getInfoType() != 2) {
                        if (i < size && length == richTextInfos.get(i).getLocation()) {
                            if (StringUtilKt.isNotNullOrEmpty(strRelease)) {
                                LJIIIIZZ(strRelease);
                                strRelease = "";
                            }
                            RichTextInfo richTextInfo = richTextInfos.get(i);
                            Intrinsics.checkNotNullExpressionValue(richTextInfo, "get(...)");
                            RichTextInfo richTextInfo2 = richTextInfo;
                            if (richTextInfo2.getInfoType() == 1 || richTextInfo2.getInfoType() != 4) {
                                i2 = 0;
                            }
                            HashMap<String, String> info = richTextInfo2.getInfo();
                            if (info != null) {
                                str = info.get("uid");
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                HashMap<String, String> info2 = richTextInfo2.getInfo();
                                if (info2 == null || info2.get("mention_label") == null) {
                                    str2 = "";
                                } else {
                                    HashMap<String, String> info3 = richTextInfo2.getInfo();
                                    Intrinsics.checkNotNull(info3);
                                    String str4 = info3.get("mention_label");
                                    Intrinsics.checkNotNull(str4, "null cannot be cast to non-null type kotlin.String");
                                    str2 = str4;
                                }
                            } else {
                                HashMap<String, String> info4 = richTextInfo2.getInfo();
                                Intrinsics.checkNotNull(info4);
                                String str5 = info4.get("uid");
                                Intrinsics.checkNotNull(str5, "null cannot be cast to non-null type kotlin.String");
                                str2 = str5;
                            }
                            LIZLLL(i2, StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsKt.removePrefix(inputText.subSequence(richTextInfo2.getLocation(), richTextInfo2.getLocation() + richTextInfo2.getLength()).toString(), (CharSequence) "@")).toString(), str2, null);
                            length = richTextInfo2.getLength() + richTextInfo2.getLocation();
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(((Character) list.get(length)).charValue());
                            strRelease = StringBuilderCache.release(sb);
                            length++;
                        }
                    }
                    i++;
                }
                if (StringUtilKt.isNotNullOrEmpty(strRelease)) {
                    LJIIIIZZ(strRelease);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric1", "aricteite", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("fail");
            C559630LqQ.LJI(e, false, false, 12);
            String str6 = C1848800y6N.LIZ;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            String message = e.getMessage();
            if (message != null) {
                str3 = message;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("error_msg", str3);
            String stackTraceString = Log.getStackTraceString(e);
            if (stackTraceString.length() > 2000) {
                stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            c1849320y7D.LJJIFFI("error_stack", stackTraceString);
            C1866710yZG.LJFF("recalled_message_convert_fail", c1849320y7D.builder());
        }
    }

    public static boolean LJFF(SearchableEditText searchableEditText, String nickname, String uid) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return searchableEditText.LIZLLL(0, nickname, uid, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = EmojiServiceProxy.get().getSmartAdapter();
        Context context2 = getContext();
        if (context2 != null && context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            setTextAlignment(5);
            setGravity(getGravity() | 8388611);
        }
        addTextChangedListener(new TextWatcher() { // from class: X.0uiS
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                if (i4 == 1 && !TextUtils.isEmpty(charSequence) && '@' == charSequence.toString().charAt(i2)) {
                    this.a.getMOnMentionInputListener();
                }
            }
        });
    }

    public final void LJIILJJIL(Range range, int i, int i2) {
        if (range == null) {
            setSelection(i);
            return;
        }
        try {
            if (i == i2) {
                setSelection(range.getAnchorPosition(i));
                return;
            }
            if (i2 < range.getTo()) {
                setSelection(i, range.getTo());
            }
            if (i > range.getFrom()) {
                setSelection(range.getFrom(), i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric1", "serictesel3", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
        }
    }

    public final boolean LIZLLL(int i, String str, String str2, Map<String, String> map) {
        boolean z;
        C1717130ug0 c1717130ug0;
        int i2;
        if (getEditableText() == null) {
            return false;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = getSelectionStart();
        if (i == 0 && (IMGroupAIDoubleFuncSetting.LIZ() & 8) == 8) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str2;
            userRequestParam.LIZIZ = null;
            c0ff8.LIZ.LJ = "AINickNameTagHelper-showInputMentionTag";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
            if (C1748700vUv.LJIILIIL(iMUserLJIILJJIL)) {
                z = true;
            } else {
                if (iMUserLJIILJJIL == null) {
                    IMLog.LIZJ("cache no user");
                }
                z = false;
            }
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("@");
        sb.append(str);
        sb.append(' ');
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        if (map != null) {
            c1717130ug0 = new C1717130ug0(spannableString.toString(), str2, i, map);
        } else {
            c1717130ug0 = new C1717130ug0(spannableString.toString(), str2, i);
        }
        if (z) {
            c1717130ug0.LJIIIIZZ();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CenterImageSpan centerImageSpanLIZ = C1747050vSG.LIZ(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2), 12, true, false);
            if (centerImageSpanLIZ != null) {
                int length = spannableString.length() - 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpanLIZ, length, length + 1, 33);
            }
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, C1717130ug0.LJFF(context2), 0, spannableString.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717130ug0, 0, spannableString.length(), 33);
        LJIIJ("addMentionText", new ALambdaS306S0300000_32(this, intRef, spannableString, 33));
        Editable editableText = getEditableText();
        Intrinsics.checkNotNullExpressionValue(editableText, "getEditableText(...)");
        if (editableText.length() > 0 && 1 <= (i2 = intRef.element) && i2 <= getEditableText().length()) {
            Editable editableText2 = getEditableText();
            int i3 = intRef.element;
            if (TextUtils.equals(editableText2.subSequence(i3 - 1, i3), "@")) {
                LJIIJ("addMentionText_delete", new ALambdaS557S0200000_32(this, intRef, 73));
            }
        }
        return true;
    }
}
