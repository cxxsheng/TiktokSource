package com.ss.android.ugc.aweme.ui;

import X.C0XNL;
import X.C1181130gjU;
import X.InterfaceC1164540gIj;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.TextAttribute;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardInlineAbilityExp;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchEditText extends DmtEditText {
    public boolean e;
    public boolean f;
    public final Lazy g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC1164540gIj> f13665m;

    public final String getCurrentFragment() {
        return this.j;
    }

    public final String getSearchAuthorId() {
        return this.h;
    }

    public final String getSearchGroupId() {
        return this.i;
    }

    public final boolean getSetTextAction() {
        return this.k;
    }

    public final void LIZJ() {
        onVisibilityChanged(this, 4);
    }

    private final InterceptTouchEventViewModel getTouchEventViewModel() {
        return (InterceptTouchEventViewModel) this.g.getValue();
    }

    public final void setCurrentFragment(String str) {
        this.j = str;
    }

    public final void setFinishComposingText(boolean z) {
        this.f = z;
    }

    public final void setPastedAction(boolean z) {
        this.l = z;
    }

    public final void setProcessingBatchEdit(boolean z) {
        this.e = z;
    }

    public final void setSearchAuthorId(String str) {
        this.h = str;
    }

    public final void setSearchGroupId(String str) {
        this.i = str;
    }

    public final void setSetTextAction(boolean z) {
        this.k = z;
    }

    public final void LIZIZ(InterfaceC1164540gIj listener) {
        List<InterfaceC1164540gIj> list;
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC1164540gIj> list2 = this.f13665m;
        if ((list2 != null && ((ArrayList) list2).contains(listener)) || (list = this.f13665m) == null) {
            return;
        }
        ((ArrayList) list).add(listener);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (SearchKeyboardInlineAbilityExp.LIZ().LIZJ()) {
            return super.onCreateInputConnection(editorInfo);
        }
        final InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null) {
            return new InputConnectionWrapper(this, inputConnectionOnCreateInputConnection) { // from class: X.0gIm
                public final /* synthetic */ SearchEditText LIZ;

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean finishComposingText() {
                    if (LoaderUtils.INSTANCE.isNotNullOrEmpty(SearchKeyboardInlineAbilityExp.LIZ().LIZIZ())) {
                        this.LIZ.setFinishComposingText(true);
                    }
                    return super.finishComposingText();
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean beginBatchEdit() {
                    String strLIZ = SearchKeyboardInlineAbilityExp.LIZ().LIZ();
                    if (!SearchKeyboardInlineAbilityExp.LIZ().LIZJ() && LoaderUtils.INSTANCE.isNotNullOrEmpty(strLIZ) && StringsKt__StringsKt.contains$default((CharSequence) SearchKeyboardInlineAbilityExp.LIZ().LJ(), (CharSequence) strLIZ, false, 2, (Object) null)) {
                        boolean zBeginBatchEdit = super.beginBatchEdit();
                        this.LIZ.setProcessingBatchEdit(zBeginBatchEdit);
                        return zBeginBatchEdit;
                    }
                    return super.beginBatchEdit();
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean endBatchEdit() {
                    String strLIZ = SearchKeyboardInlineAbilityExp.LIZ().LIZ();
                    if (!SearchKeyboardInlineAbilityExp.LIZ().LIZJ() && LoaderUtils.INSTANCE.isNotNullOrEmpty(strLIZ) && StringsKt__StringsKt.contains$default((CharSequence) SearchKeyboardInlineAbilityExp.LIZ().LJ(), (CharSequence) strLIZ, false, 2, (Object) null)) {
                        boolean zEndBatchEdit = super.endBatchEdit();
                        this.LIZ.setProcessingBatchEdit(zEndBatchEdit);
                        return zEndBatchEdit;
                    }
                    return super.endBatchEdit();
                }

                public final boolean LIZ() {
                    String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                    SearchEditText searchEditText = this.LIZ;
                    if (searchEditText.e || searchEditText.f) {
                        return false;
                    }
                    if (((Boolean) SearchKeyboardInlineAbilityExp.LIZJ.getValue()).booleanValue()) {
                        if (!SearchKeyboardInlineAbilityExp.LIZIZ() || (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "default_input_method")) == null) {
                            return false;
                        }
                        String lowerCase = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) SearchKeyboardInlineAbilityExp.LIZ().LIZLLL(), false, 2, (Object) null)) {
                            return false;
                        }
                        return true;
                    }
                    return SearchKeyboardInlineAbilityExp.LIZIZ();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(inputConnectionOnCreateInputConnection, true);
                    Intrinsics.checkNotNullParameter(inputConnectionOnCreateInputConnection, "target");
                    this.LIZ = this;
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean setComposingText(CharSequence charSequence, int i) {
                    if (SearchKeyboardInlineAbilityExp.LIZ().LIZJ()) {
                        this.LIZ.setFinishComposingText(false);
                        return super.setComposingText(charSequence, i);
                    }
                    if (LIZ()) {
                        return true;
                    }
                    this.LIZ.setFinishComposingText(false);
                    return super.setComposingText(charSequence, i);
                }

                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public final boolean setComposingText(CharSequence text, int i, TextAttribute textAttribute) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (SearchKeyboardInlineAbilityExp.LIZ().LIZJ()) {
                        this.LIZ.setFinishComposingText(false);
                        return super.setComposingText(text, i, textAttribute);
                    }
                    if (LIZ()) {
                        return true;
                    }
                    this.LIZ.setFinishComposingText(false);
                    return super.setComposingText(text, i);
                }
            };
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public final void onEditorAction(int i) {
        super.onEditorAction(i);
        ((LiveData) getTouchEventViewModel().d.getValue()).setValue(Integer.valueOf(i));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        ((LiveData) getTouchEventViewModel().c.getValue()).setValue(keyEvent);
        if (Intrinsics.areEqual(((LiveData) getTouchEventViewModel().e.getValue()).getValue(), Boolean.TRUE)) {
            ((LiveData) getTouchEventViewModel().e.getValue()).setValue(Boolean.FALSE);
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            this.l = true;
        }
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
        String str = this.j;
        if (str != null && i == 16908322) {
            SearchServiceDelegate.LIZIZ.LLLII().searchEtPasteText(str, "paste", this.h, this.i);
        }
        return zOnTextContextMenuItem;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.SearchEditText", "com_ss_android_ugc_aweme_ui_SearchEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView
    public void setCursorVisible(boolean z) {
        super.setCursorVisible(z);
        List<InterfaceC1164540gIj> list = this.f13665m;
        if (list != null) {
            Iterator<InterfaceC1164540gIj> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(z);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCursorVisible: ");
        sb.append(z);
        C1181130gjU.LIZJ("search_keyboard", StringBuilderCache.release(sb));
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.k = true;
        super.setText(charSequence, bufferType);
    }

    public SearchEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1174));
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.05AL
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                EditText editText;
                Editable text;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if ((host instanceof EditText) && (editText = (EditText) host) != null && (text = editText.getText()) != null && text.length() != 0) {
                    info.setHintText(null);
                }
            }
        });
        this.f13665m = new ArrayList();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        List<InterfaceC1164540gIj> list = this.f13665m;
        if (list != null) {
            Iterator<InterfaceC1164540gIj> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(z);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inputBox hasFocus: ");
        sb.append(z);
        C1181130gjU.LIZJ("search_keyboard", StringBuilderCache.release(sb));
    }
}
