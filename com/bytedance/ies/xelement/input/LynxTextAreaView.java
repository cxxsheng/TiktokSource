package com.bytedance.ies.xelement.input;

import O.O;
import X.C2235571CVc;
import X.C2293321Eit;
import X.C2293351Eiw;
import X.C2293431Ej4;
import X.InterfaceC2293331Eiu;
import X.InterfaceC2293341Eiv;
import X.InterfaceC2293641EjP;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.RemoteException;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiResHelper;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiSpan;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.ForegroundColorSpan;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.service.ILynxSystemInvokeService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public class LynxTextAreaView extends LynxBaseInputView {
    public static final C2293321Eit Companion = new Object() { // from class: X.1Eit
    };
    public final int FLAG_RICHTYPE_LINK_EMOJI;
    public final int FLAG_RICHTYPE_MENTION;
    public final int FLAG_RICHTYPE_NONE;
    public Function1<? super Context, ? extends ILynxEmojiAdapter> adapterProvider;
    public boolean autoHeightChanged;
    public boolean mAutoHeightInputNeedSmartScroll;
    public ClipboardManager mClipboardManager;
    public C2293351Eiw mEditText;
    public boolean mInitEmoji;
    public boolean mIsBindMention;
    public boolean mNeedApplyMaxLinesFilter;
    public final List<InterfaceC2293331Eiu> mRichTextDeleteHelper;
    public int mRichType;

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void customInputTypeSetting(EditText editText, String str) {
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @LynxUIMethod
    public final void resetSelectionMenu() {
    }

    public void setCustomRichType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public final Function1<Context, ILynxEmojiAdapter> getAdapterProvider() {
        return this.adapterProvider;
    }

    public final int getFLAG_RICHTYPE_LINK_EMOJI() {
        return this.FLAG_RICHTYPE_LINK_EMOJI;
    }

    public final int getFLAG_RICHTYPE_MENTION() {
        return this.FLAG_RICHTYPE_MENTION;
    }

    public final int getFLAG_RICHTYPE_NONE() {
        return this.FLAG_RICHTYPE_NONE;
    }

    public final boolean getMInitEmoji() {
        return this.mInitEmoji;
    }

    public final int getRichType() {
        return this.mRichType;
    }

    public final void blockInputEvent() {
        setMIsChangeFromLynx(true);
    }

    public final void clearRichTextDeleteHelper() {
        this.mRichTextDeleteHelper.clear();
    }

    public final boolean inputEventIsBlocked() {
        return getMIsChangeFromLynx();
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void setFont() {
        super.setFont();
        updateTextHeight();
    }

    public void setEmojiRichType() {
        this.mRichType |= this.FLAG_RICHTYPE_LINK_EMOJI;
        addRichTextDeleteHelper(new InterfaceC2293331Eiu() { // from class: X.1Eir
            @Override // X.InterfaceC2293331Eiu
            public final boolean LIZ(Editable editableText) {
                Intrinsics.checkNotNullParameter(editableText, "editableText");
                int selectionStart = Selection.getSelectionStart(editableText);
                int selectionEnd = Selection.getSelectionEnd(editableText);
                Object[] spans = editableText.getSpans(selectionStart, selectionEnd, LynxEmojiSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "editableText.getSpans(se…ynxEmojiSpan::class.java)");
                int length = spans.length;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Object obj = spans[i];
                    if (editableText.getSpanEnd(obj) == selectionStart) {
                        if (obj != null) {
                            if (selectionStart == selectionEnd) {
                                z = true;
                            }
                            editableText.delete(editableText.getSpanStart(obj), editableText.getSpanEnd(obj));
                        }
                    } else {
                        i++;
                    }
                }
                return z;
            }
        });
        initEmojiHelper();
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void setPlaceholderFont() {
        super.setPlaceholderFont();
        if (getMPlaceHolder() != null) {
            updatePlaceholderHeight();
        }
    }

    private final AutoHeightInputShadowNode getAutoHeightInputShadowNode() {
        ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
        if (shadowNodeFindShadowNodeBySign != null && (shadowNodeFindShadowNodeBySign instanceof AutoHeightInputShadowNode)) {
            return (AutoHeightInputShadowNode) shadowNodeFindShadowNodeBySign;
        }
        return null;
    }

    public final void initEmojiHelper() {
        LynxEmojiResHelper companion = LynxEmojiResHelper.Companion.getInstance();
        Function1<? super Context, ? extends ILynxEmojiAdapter> function1 = this.adapterProvider;
        LynxContext mContext = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        companion.setAdapter(function1.invoke(mContext));
        this.mInitEmoji = true;
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.autoHeightChanged) {
            updateTextHeight();
            updatePlaceholderHeight();
            this.autoHeightChanged = false;
        }
    }

    public final void transEmoji() {
        if (!LynxLiteConfigs.LIZIZ() || !this.mInitEmoji) {
            return;
        }
        LynxEmojiViewHelper lynxEmojiViewHelper = LynxEmojiViewHelper.INSTANCE;
        T mView = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        lynxEmojiViewHelper.checkEmoji((TextView) mView);
    }

    private final void setNoneRichType() {
        this.mRichType = this.FLAG_RICHTYPE_NONE;
        clearRichTextDeleteHelper();
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        C2293431Ej4 c2293431Ej4 = c2293351Eiw.b;
        if (c2293431Ej4 != null) {
            c2293431Ej4.LIZ = null;
        }
        C2293351Eiw c2293351Eiw2 = this.mEditText;
        if (c2293351Eiw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw2 = null;
        }
        c2293351Eiw2.c = null;
    }

    private final void updatePlaceholderHeight() {
        AutoHeightInputShadowNode autoHeightInputShadowNode;
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getHint() == null || (autoHeightInputShadowNode = getAutoHeightInputShadowNode()) == null) {
            return;
        }
        autoHeightInputShadowNode.LIZ();
        this.mAutoHeightInputNeedSmartScroll = autoHeightInputShadowNode.LIZIZ();
    }

    public void setMentionRichType() {
        this.mRichType |= this.FLAG_RICHTYPE_MENTION;
        addRichTextDeleteHelper(new InterfaceC2293331Eiu() { // from class: X.1Eiq
            @Override // X.InterfaceC2293331Eiu
            public final boolean LIZ(Editable editableText) {
                Intrinsics.checkNotNullParameter(editableText, "editableText");
                int selectionStart = Selection.getSelectionStart(editableText);
                int selectionEnd = Selection.getSelectionEnd(editableText);
                Object[] spans = editableText.getSpans(selectionStart, selectionEnd, C2235571CVc.class);
                Intrinsics.checkNotNullExpressionValue(spans, "editableText.getSpans(se…xMentionSpan::class.java)");
                int length = spans.length;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Object obj = spans[i];
                    if (editableText.getSpanEnd(obj) == selectionStart) {
                        if (obj != null) {
                            if (selectionStart == selectionEnd) {
                                z = true;
                            }
                            Selection.setSelection(editableText, editableText.getSpanStart(obj), editableText.getSpanEnd(obj));
                        }
                    } else {
                        i++;
                    }
                }
                return z;
            }
        });
        setMIsChangeFromLynx(true);
        final NoCopySpan[] noCopySpanArr = {new SpanWatcher() { // from class: X.1CUF
            public int a;
            public int b;

            @Override // android.text.SpanWatcher
            public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
            }

            @Override // android.text.SpanWatcher
            public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
            }

            @Override // android.text.SpanWatcher
            public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
                Object[] spans;
                Object objFirstOrNull;
                Object[] spans2;
                Object objFirstOrNull2;
                if (Intrinsics.areEqual(obj, Selection.SELECTION_END) && this.b != i3) {
                    this.b = i3;
                    if (spannable != null && (spans2 = spannable.getSpans(i3, i4, C2235571CVc.class)) != null && (objFirstOrNull2 = ArraysKt___ArraysKt.firstOrNull(spans2)) != null) {
                        int spanStart = spannable.getSpanStart(objFirstOrNull2);
                        int spanEnd = spannable.getSpanEnd(objFirstOrNull2);
                        if (Math.abs(this.b - spanEnd) <= Math.abs(this.b - spanStart)) {
                            spanStart = spanEnd;
                        }
                        Selection.setSelection(spannable, Selection.getSelectionStart(spannable), spanStart);
                    }
                }
                if (obj == Selection.SELECTION_START && this.a != i3) {
                    this.a = i3;
                    if (spannable != null && (spans = spannable.getSpans(i3, i4, C2235571CVc.class)) != null && (objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(spans)) != null) {
                        int spanStart2 = spannable.getSpanStart(objFirstOrNull);
                        int spanEnd2 = spannable.getSpanEnd(objFirstOrNull);
                        if (Math.abs(this.a - spanEnd2) <= Math.abs(this.a - spanStart2)) {
                            spanStart2 = spanEnd2;
                        }
                        Selection.setSelection(spannable, spanStart2, Selection.getSelectionEnd(spannable));
                    }
                }
            }
        }};
        setEditableFactory(new Editable.Factory(noCopySpanArr) { // from class: X.0Gnu
            public final NoCopySpan[] LIZ;

            {
                Intrinsics.checkNotNullParameter(noCopySpanArr, "spans");
                this.LIZ = noCopySpanArr;
            }

            @Override // android.text.Editable.Factory
            public final Editable newEditable(CharSequence source) {
                Intrinsics.checkNotNullParameter(source, "source");
                SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(source);
                for (NoCopySpan noCopySpan : this.LIZ) {
                    spannableStringBuilderValueOf.setSpan(noCopySpan, 0, source.length(), 18);
                }
                Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(source).apply {\n…)\n            }\n        }");
                return spannableStringBuilderValueOf;
            }
        });
    }

    public final void updateTextHeight() {
        AutoHeightInputShadowNode autoHeightInputShadowNode;
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getText() == null || (autoHeightInputShadowNode = getAutoHeightInputShadowNode()) == null) {
            return;
        }
        autoHeightInputShadowNode.LIZJ();
        this.mAutoHeightInputNeedSmartScroll = autoHeightInputShadowNode.LIZIZ();
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (hasSize() && this.mAutoHeightInputNeedSmartScroll && getMInputScrollHelper().LIZLLL()) {
            getMInputScrollHelper().LJ();
            this.mAutoHeightInputNeedSmartScroll = false;
        }
        if (hasSize() && this.mNeedApplyMaxLinesFilter) {
            this.mNeedApplyMaxLinesFilter = false;
            setMIsChangeFromLynx(true);
            C2293351Eiw c2293351Eiw = this.mEditText;
            C2293351Eiw c2293351Eiw2 = null;
            if (c2293351Eiw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw = null;
            }
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw3;
            }
            c2293351Eiw.setText(c2293351Eiw2.getText());
        }
    }

    public final void setMInitEmoji(boolean z) {
        this.mInitEmoji = z;
    }

    @LynxProp(defaultInt = UserPublishActiveness.INVALID_VALUE, name = "maxlines")
    public final void setMaxLines(int i) {
        setMMaxLines(i);
    }

    public final void setRichType(int i) {
        this.mRichType = i;
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    public final void setAdapterProvider(Function1<? super Context, ? extends ILynxEmojiAdapter> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.adapterProvider = function1;
    }

    public final void addRichTextDeleteHelper(InterfaceC2293331Eiu helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.mRichTextDeleteHelper.add(helper);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void customConfig(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setHorizontallyScrolling(false);
        editText.setSingleLine(false);
        editText.setGravity(48);
    }

    public final void setCopyListener(InterfaceC2293341Eiv copyListener) {
        Intrinsics.checkNotNullParameter(copyListener, "copyListener");
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setCopyListener(copyListener);
    }

    public final void setEditableFactory(Editable.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setEditableFactory(factory);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            setMIsBindLine(map.containsKey("line"));
            this.mIsBindMention = map.containsKey("mention");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxTextAreaView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mRichTextDeleteHelper = new ArrayList();
        this.FLAG_RICHTYPE_MENTION = 1;
        this.FLAG_RICHTYPE_LINK_EMOJI = 16;
        this.adapterProvider = AFLambdaS408S0000000_49.get$arr$(23);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI
    public C2293351Eiw createView(Context context) {
        final C2293351Eiw c2293351EiwCreateView = super.createView(context);
        this.mEditText = c2293351EiwCreateView;
        if (c2293351EiwCreateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351EiwCreateView = null;
        }
        c2293351EiwCreateView.addTextChangedListener(new TextWatcher() { // from class: X.1Eio
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (LynxLiteConfigs.LIZIZ()) {
                    boolean mIsChangeFromLynx = this.a.getMIsChangeFromLynx();
                    this.a.setMIsChangeFromLynx(true);
                    this.a.transEmoji();
                    this.a.setMIsChangeFromLynx(mIsChangeFromLynx);
                }
                this.a.updateTextHeight();
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!this.a.getMIsChangeFromLynx() && i3 != 0) {
                    this.a.clearRichTextStyle(i, i2, i3);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                LynxTextAreaView lynxTextAreaView = this.a;
                if ((lynxTextAreaView.getFLAG_RICHTYPE_MENTION() & lynxTextAreaView.mRichType) == this.a.getFLAG_RICHTYPE_MENTION()) {
                    LynxTextAreaView lynxTextAreaView2 = this.a;
                    if (lynxTextAreaView2.mIsBindMention && !lynxTextAreaView2.getMIsChangeFromLynx() && i2 == 0 && i3 == 1 && !TextUtils.isEmpty(charSequence) && charSequence != null && (charSequence.charAt(i) == '@' || charSequence.charAt(i) == '#')) {
                        LynxTextAreaView lynxTextAreaView3 = this.a;
                        lynxTextAreaView3.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxTextAreaView3.getSign(), "mention"));
                    }
                }
                if (!this.a.getMIsBindInput() && this.a.getMIsChangeFromLynx()) {
                    this.a.setMIsChangeFromLynx(false);
                }
            }
        });
        c2293351EiwCreateView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1Eis
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return LynxTextAreaView.m509createView$lambda2$lambda1(this.a, c2293351EiwCreateView, textView, i, keyEvent);
            }
        });
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        customConfig(c2293351Eiw);
        C2293351Eiw c2293351Eiw2 = this.mEditText;
        if (c2293351Eiw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            return null;
        }
        return c2293351Eiw2;
    }

    @LynxProp(name = "max-height")
    public final void setMaxHeight(String str) {
        if (str == null) {
            T t2 = this.mView;
            Intrinsics.checkNotNull(t2);
            ((TextView) t2).setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
        float pxWithDisplayMetrics = UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, getLynxContext().getScreenMetrics());
        T t3 = this.mView;
        Intrinsics.checkNotNull(t3);
        ((TextView) t3).setMaxHeight((int) (pxWithDisplayMetrics + 0.5d));
        this.autoHeightChanged = true;
    }

    @LynxProp(name = "min-height")
    public final void setMinHeight(String str) {
        if (str == null) {
            T t2 = this.mView;
            Intrinsics.checkNotNull(t2);
            ((TextView) t2).setMinLines(0);
        } else {
            float pxWithDisplayMetrics = UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, getLynxContext().getScreenMetrics());
            T t3 = this.mView;
            Intrinsics.checkNotNull(t3);
            ((TextView) t3).setMinHeight((int) (pxWithDisplayMetrics + 0.5d));
            this.autoHeightChanged = true;
        }
    }

    private final <T> JavaOnlyArray getSpansInfo(Class<T> cls) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text = c2293351Eiw.getText();
        Intrinsics.checkNotNull(text);
        Object[] spans = text.getSpans(0, text.length(), cls);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Intrinsics.checkNotNullExpressionValue(spans, "spans");
        for (Object obj : spans) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("start", Integer.valueOf(text.getSpanStart(obj)));
            javaOnlyMap.put("end", Integer.valueOf(text.getSpanEnd(obj)));
            javaOnlyArray.add(javaOnlyMap);
        }
        return javaOnlyArray;
    }

    @LynxUIMethod
    public final void getTextInfo(Callback callback) {
        if (callback == null) {
            return;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        javaOnlyMap.put("text", String.valueOf(c2293351Eiw.getText()));
        int i = this.mRichType;
        int i2 = this.FLAG_RICHTYPE_MENTION;
        if ((i & i2) == i2) {
            javaOnlyMap.put("mention", getSpansInfo(C2235571CVc.class));
        }
        if (LynxLiteConfigs.LIZIZ()) {
            int i3 = this.mRichType;
            int i4 = this.FLAG_RICHTYPE_LINK_EMOJI;
            if ((i3 & i4) == i4) {
                javaOnlyMap.put("emoji", getSpansInfo(LynxEmojiSpan.class));
            }
        }
        callback.invoke(0, javaOnlyMap);
    }

    public final void performCopy(ClipData clipData) {
        ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
        if (iLynxSystemInvokeService != null) {
            try {
                iLynxSystemInvokeService.setPrimaryClip(clipData);
                return;
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.inp.lyn13", "per1cop", "android/os/RemoteException", ProfileManager.VERSION);
                LLog.e("LynxTextAreaView", O.C("A RemoteException was encountered while calling systemInvokeService. ", e.getMessage()));
                return;
            }
        }
        try {
            ClipboardManager clipboardManager = this.mClipboardManager;
            if (clipboardManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipData);
            }
        } catch (RemoteException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xe.inp.lyn13", "per1cop", "android/os/RemoteException", ProfileManager.VERSION);
            LLog.e("LynxTextAreaView", O.C("When we tried to copy copyData, we encountered a RemoteException. ", e2.getMessage()));
        }
    }

    @LynxProp(name = "richtype")
    public final void setRichType(String str) {
        if (str == null) {
            str = "none";
        }
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "none", false)) {
            setNoneRichType();
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "mention", false)) {
            setMentionRichType();
        }
        if (LynxLiteConfigs.LIZIZ() && StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "bracket", false)) {
            setEmojiRichType();
        }
        setCustomRichType(str);
        if ((this.mRichType ^ this.FLAG_RICHTYPE_NONE) != 0) {
            C2293351Eiw c2293351Eiw = this.mEditText;
            if (c2293351Eiw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw = null;
            }
            c2293351Eiw.setBackSpaceListener(new InterfaceC2293641EjP() { // from class: X.1Eip
                @Override // X.InterfaceC2293641EjP
                public final boolean LIZ() {
                    C2293351Eiw c2293351Eiw2 = this.LIZ.mEditText;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw2 = null;
                    }
                    Editable text = c2293351Eiw2.getText();
                    boolean z = false;
                    if (text == null || text.length() != 0) {
                        LynxTextAreaView lynxTextAreaView = this.LIZ;
                        loop0: while (true) {
                            z = false;
                            for (InterfaceC2293331Eiu interfaceC2293331Eiu : lynxTextAreaView.mRichTextDeleteHelper) {
                                if (!z) {
                                    C2293351Eiw c2293351Eiw3 = lynxTextAreaView.mEditText;
                                    if (c2293351Eiw3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                                        c2293351Eiw3 = null;
                                    }
                                    Editable text2 = c2293351Eiw3.getText();
                                    Intrinsics.checkNotNull(text2);
                                    if (interfaceC2293331Eiu.LIZ(text2)) {
                                    }
                                }
                                z = true;
                            }
                        }
                    }
                    return z;
                }
            });
            this.mClipboardManager = (ClipboardManager) getLynxContext().getSystemService("clipboard");
            setCopyListener(new InterfaceC2293341Eiv() { // from class: X.1Ein
                @Override // X.InterfaceC2293341Eiv
                public final void LIZ() throws SecurityException {
                    int i;
                    ClipData clipDataNewPlainText;
                    C2293351Eiw c2293351Eiw2 = this.LIZ.mEditText;
                    C2293351Eiw c2293351Eiw3 = null;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw2 = null;
                    }
                    int selectionStart = Selection.getSelectionStart(c2293351Eiw2.getText());
                    C2293351Eiw c2293351Eiw4 = this.LIZ.mEditText;
                    if (c2293351Eiw4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw4 = null;
                    }
                    int selectionEnd = Selection.getSelectionEnd(c2293351Eiw4.getText());
                    try {
                        Method declaredMethod = TextView.class.getDeclaredMethod("stopTextActionMode", new Class[0]);
                        Intrinsics.checkNotNullExpressionValue(declaredMethod, "{\n                      …                        }");
                        if (selectionStart != -1 && selectionEnd != -1) {
                            if (selectionStart <= selectionEnd) {
                                i = selectionStart;
                            } else {
                                i = selectionEnd;
                            }
                            if (selectionStart <= selectionEnd) {
                                selectionStart = selectionEnd;
                            }
                            LynxTextAreaView lynxTextAreaView = this.LIZ;
                            C2293351Eiw c2293351Eiw5 = lynxTextAreaView.mEditText;
                            if (c2293351Eiw5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                                c2293351Eiw5 = null;
                            }
                            Editable text = c2293351Eiw5.getText();
                            Intrinsics.checkNotNull(text);
                            SpannableStringBuilder rawText = lynxTextAreaView.getRawText(text, i, selectionStart);
                            if (i <= rawText.length() && selectionStart <= rawText.length()) {
                                clipDataNewPlainText = ClipData.newPlainText(null, rawText.subSequence(i, selectionStart));
                                Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "{\n                      …  )\n                    }");
                            } else {
                                clipDataNewPlainText = ClipData.newPlainText(null, "");
                                Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "{\n                      …\"\")\n                    }");
                            }
                            this.LIZ.performCopy(clipDataNewPlainText);
                            declaredMethod.setAccessible(true);
                            C2293351Eiw c2293351Eiw6 = this.LIZ.mEditText;
                            if (c2293351Eiw6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            } else {
                                c2293351Eiw3 = c2293351Eiw6;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, c2293351Eiw3, new Object[0]);
                            return;
                        }
                        LynxTextAreaView lynxTextAreaView2 = this.LIZ;
                        ClipData clipDataNewPlainText2 = ClipData.newPlainText(null, "");
                        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText2, "newPlainText(null, \"\")");
                        lynxTextAreaView2.performCopy(clipDataNewPlainText2);
                        declaredMethod.setAccessible(true);
                        C2293351Eiw c2293351Eiw7 = this.LIZ.mEditText;
                        if (c2293351Eiw7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        } else {
                            c2293351Eiw3 = c2293351Eiw7;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, c2293351Eiw3, new Object[0]);
                    } catch (NoSuchMethodException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.inp.LynxTextAreaView$setRichType$copyListener$1", "onCopy", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        LLog.e("LynxTextAreaView", "Unable to find stopTextActionMode method");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xe.inp.LynxTextAreaView$setRichType$copyListener$1", "onCopy", "java/lang/Throwable", ProfileManager.VERSION);
                        LLog.e("LynxTextAreaView", O.C("An unexpected error was encountered while getting the stopTextActionMode method. error message: ", th.getMessage()));
                    }
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int i, String str) {
        super.setSign(i, str);
        AutoHeightInputShadowNode autoHeightInputShadowNode = getAutoHeightInputShadowNode();
        if (autoHeightInputShadowNode != null) {
            C2293351Eiw edittext = this.mEditText;
            if (edittext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                edittext = null;
            }
            Intrinsics.checkNotNullParameter(edittext, "edittext");
            autoHeightInputShadowNode.f = edittext;
        }
    }

    private final Spannable setMentionStyle(ReadableMap readableMap, Spannable spannable) {
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int length = spannable.length();
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        spannable.setSpan(Integer.valueOf(c2293351Eiw.getHeight()), 0, length, 33);
        if (readableMap.hasKey("font-style")) {
            i = readableMap.getInt("font-style");
        } else {
            i = 1;
        }
        spannable.setSpan(new StyleSpan(i), 0, length, 33);
        if (readableMap.hasKey("font-color")) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(readableMap.getString("font-color"));
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -65536;
        }
        spannable.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), 0, length, 33);
        return spannable;
    }

    @LynxUIMethod
    public final void addMention(ReadableMap readableMap, Callback callback) {
        C2235571CVc c2235571CVc;
        if (readableMap == null) {
            return;
        }
        int i = this.mRichType;
        int i2 = this.FLAG_RICHTYPE_MENTION;
        if ((i & i2) == i2 && readableMap.hasKey("name")) {
            if (readableMap.hasKey("symbol")) {
                String string = readableMap.getString("name");
                Intrinsics.checkNotNullExpressionValue(string, "params.getString(\"name\")");
                String string2 = readableMap.getString("symbol");
                Intrinsics.checkNotNullExpressionValue(string2, "params.getString(\"symbol\")");
                c2235571CVc = new C2235571CVc(string, string2);
            } else {
                String string3 = readableMap.getString("name");
                Intrinsics.checkNotNullExpressionValue(string3, "params.getString(\"name\")");
                c2235571CVc = new C2235571CVc(string3, "@");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2235571CVc.LIZIZ);
            sb.append(c2235571CVc.LIZ);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            setMentionStyle(readableMap, spannableString);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Object[] objArr = {c2235571CVc};
            SpannableString spannableStringValueOf = SpannableString.valueOf(spannableString);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, objArr[0], 0, spannableStringValueOf.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringValueOf);
            if (readableMap.hasKey("extraSpace")) {
                spannableStringBuilder.append((CharSequence) readableMap.getString("extraSpace"));
            } else {
                spannableStringBuilder.append((CharSequence) " ");
            }
            C2293351Eiw c2293351Eiw = this.mEditText;
            C2293351Eiw c2293351Eiw2 = null;
            if (c2293351Eiw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw = null;
            }
            Editable text = c2293351Eiw.getText();
            if (text != null) {
                C2293351Eiw c2293351Eiw3 = this.mEditText;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw2 = c2293351Eiw3;
                }
                text.insert(c2293351Eiw2.getSelectionEnd(), spannableStringBuilder);
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    @LynxUIMethod
    public void sendDelEvent(ReadableMap readableMap, Callback callback) {
        boolean z;
        C2293351Eiw c2293351Eiw;
        if (readableMap == null) {
            return;
        }
        if ((this.mRichType ^ this.FLAG_RICHTYPE_NONE) == 0) {
            super.sendDelEvent(readableMap, callback);
            return;
        }
        Iterator<T> it = this.mRichTextDeleteHelper.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                c2293351Eiw = null;
                if (!it.hasNext()) {
                    break loop0;
                }
                InterfaceC2293331Eiu interfaceC2293331Eiu = (InterfaceC2293331Eiu) it.next();
                if (!z) {
                    C2293351Eiw c2293351Eiw2 = this.mEditText;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    Editable text = c2293351Eiw.getText();
                    Intrinsics.checkNotNull(text);
                    if (interfaceC2293331Eiu.LIZ(text)) {
                    }
                }
                z = true;
            }
        }
        if (z) {
            return;
        }
        try {
            int i = readableMap.getInt("action");
            if (i != 0) {
                if (i == 1) {
                    ((EditText) this.mView).dispatchKeyEvent(new KeyEvent(0, 67));
                }
            } else {
                int i2 = readableMap.getInt("length");
                C2293351Eiw c2293351Eiw3 = this.mEditText;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw3;
                }
                C2293431Ej4 c2293431Ej4LIZ = c2293351Eiw.LIZ();
                if (c2293431Ej4LIZ != null) {
                    c2293431Ej4LIZ.deleteSurroundingText(i2, 0);
                }
            }
            if (callback == null) {
                return;
            }
            callback.invoke(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.inp.lyn13", "sendel4e", "java/lang/Throwable", ProfileManager.VERSION);
            if (callback == null) {
                return;
            }
            callback.invoke(1, th);
        }
    }

    public SpannableStringBuilder getRawText(Editable editable, int i, int i2) {
        Intrinsics.checkNotNullParameter(editable, "editable");
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c2293351Eiw.getText());
        C2235571CVc[] mentions = (C2235571CVc[]) spannableStringBuilder.getSpans(i, i2, C2235571CVc.class);
        Intrinsics.checkNotNullExpressionValue(mentions, "mentions");
        for (C2235571CVc c2235571CVc : mentions) {
            int spanStart = spannableStringBuilder.getSpanStart(c2235571CVc);
            spannableStringBuilder.delete(spanStart, spannableStringBuilder.getSpanEnd(c2235571CVc));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2235571CVc.LIZIZ);
            sb.append(c2235571CVc.LIZ);
            spannableStringBuilder.insert(spanStart, (CharSequence) StringBuilderCache.release(sb));
        }
        if (LynxLiteConfigs.LIZIZ()) {
            LynxEmojiSpan[] emojis = (LynxEmojiSpan[]) spannableStringBuilder.getSpans(i, i2, LynxEmojiSpan.class);
            Intrinsics.checkNotNullExpressionValue(emojis, "emojis");
            for (LynxEmojiSpan lynxEmojiSpan : emojis) {
                spannableStringBuilder.removeSpan(lynxEmojiSpan);
            }
        }
        return spannableStringBuilder;
    }

    public void clearRichTextStyle(int i, int i2, int i3) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        Object obj = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text = c2293351Eiw.getText();
        if (text == null) {
            return;
        }
        if (LynxLiteConfigs.LIZIZ()) {
            int i4 = this.mRichType;
            int i5 = this.FLAG_RICHTYPE_LINK_EMOJI;
            if ((i4 & i5) == i5) {
                int i6 = i + i2;
                Object[] spans = text.getSpans(i, i6, LynxEmojiSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "editableText.getSpans(st…ynxEmojiSpan::class.java)");
                int length = spans.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    Object obj2 = spans[i7];
                    if (text.getSpanStart(obj2) == i && text.getSpanEnd(obj2) == i6) {
                        if (obj2 != null) {
                            text.removeSpan(obj2);
                        }
                    } else {
                        i7++;
                    }
                }
            }
        }
        int i8 = this.mRichType;
        int i9 = this.FLAG_RICHTYPE_MENTION;
        if ((i8 & i9) == i9) {
            int i10 = i2 + i;
            Object[] spans2 = text.getSpans(i, i10, C2235571CVc.class);
            Intrinsics.checkNotNullExpressionValue(spans2, "editableText.getSpans(st…xMentionSpan::class.java)");
            int length2 = spans2.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    break;
                }
                Object obj3 = spans2[i11];
                if (text.getSpanStart(obj3) == i && text.getSpanEnd(obj3) == i10) {
                    obj = obj3;
                    break;
                }
                i11++;
            }
            C2235571CVc c2235571CVc = (C2235571CVc) obj;
            if (c2235571CVc != null) {
                setMIsChangeFromLynx(true);
                text.delete(text.getSpanStart(c2235571CVc), text.getSpanEnd(c2235571CVc));
                setMIsChangeFromLynx(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2235571CVc.LIZIZ);
                sb.append(c2235571CVc.LIZ);
                text.insert(i, StringBuilderCache.release(sb));
            }
        }
    }

    /* renamed from: createView$lambda-2$lambda-1, reason: not valid java name */
    public static final boolean m509createView$lambda2$lambda1(LynxTextAreaView this$0, C2293351Eiw this_apply, TextView textView, int i, KeyEvent keyEvent) {
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if ((i != 0 && i != 2 && i != 3 && i != 4 && i != 5 && i != 6) || !this$0.getMIsBindConfirm()) {
            return false;
        }
        EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "confirm");
        Editable text = this_apply.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        lynxDetailEvent.addDetail("value", string);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.CharSequence maxlinesFilter(java.lang.CharSequence r12, int r13, int r14, android.text.Spanned r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxTextAreaView.maxlinesFilter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }
}
