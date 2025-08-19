package com.ss.android.ugc.aweme.social.at.utils;

import X.AbstractC1060880dbX;
import X.C1060890dbY;
import X.C1060900dbZ;
import X.InterfaceC1049520dJD;
import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS168S0101000_24;
import kotlin.jvm.internal.ALambdaS202S0101000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class MentionHintHelper implements IMentionHintHelper {
    public boolean LIZJ;
    public EditText LIZLLL;
    public boolean LJ;
    public InterfaceC1049520dJD LJFF;
    public String LJII;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MentionHintHelper$abValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper$abValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("mention_search_remind_setting", "");
            if (stringValue == null) {
                return "";
            }
            return stringValue;
        }
    });
    public int LIZIZ = UserPublishActiveness.INVALID_VALUE;
    public AbstractC1060880dbX LJI = C1060890dbY.LIZ;
    public CommentColorMode LJIIIIZZ = CommentColorMode.MODE_LIGHT;

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final boolean checkIsHandlingMentionHint() {
        return this.LJ;
    }

    public final boolean LJI() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LJFF(new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper$hasMentionHintShow$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                num.intValue();
                num2.intValue();
                booleanRef.element = true;
                return Unit.INSTANCE;
            }
        });
        return booleanRef.element;
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final boolean isEnabled() {
        boolean z;
        if (LIZ().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final String LIZ() {
        if (StringExtKt.isNotNullOrEmpty(this.LJII)) {
            String str = this.LJII;
            if (str == null) {
                return "";
            }
            return str;
        }
        String str2 = (String) this.LIZ.getValue();
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final void hideMentionHint() {
        if (!isEnabled()) {
            return;
        }
        this.LJI = C1060890dbY.LIZ;
        LIZLLL(new ALambdaS855S0100000_24(this, 723));
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final boolean LIZJ() {
        EditText editText;
        Editable text;
        boolean z = false;
        if (!isEnabled() || (editText = this.LIZLLL) == null || (text = editText.getText()) == null) {
            return false;
        }
        MentionHintSpan[] mentionHintSpanArr = (MentionHintSpan[]) text.getSpans(0, text.length(), MentionHintSpan.class);
        Intrinsics.checkNotNull(mentionHintSpanArr);
        if (mentionHintSpanArr.length == 0) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
    public final String LJ() {
        Editable text;
        EditText editText = this.LIZLLL;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        final ?? ValueOf = String.valueOf(text);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ValueOf;
        try {
            LJFF(new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper$getEditTextWithOutMentionHint$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    if (iIntValue >= 0 && iIntValue2 > iIntValue && iIntValue2 <= ValueOf.length()) {
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        objectRef2.element = StringsKt__StringsKt.removeRange((CharSequence) objectRef2.element, iIntValue, iIntValue2).toString();
                    }
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.ut.men12", "getEditTextWithOutMentionHint", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final void LIZIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LIZLLL(Function0<Unit> function0) {
        MentionEditText mentionEditText;
        MentionEditText mentionEditText2;
        this.LJ = true;
        EditText editText = this.LIZLLL;
        if ((editText instanceof MentionEditText) && (mentionEditText2 = (MentionEditText) editText) != null) {
            mentionEditText2.setHandlingMentionHint(true);
        }
        InterfaceC1049520dJD interfaceC1049520dJD = this.LJFF;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.O7(true);
        }
        function0.invoke();
        this.LJ = false;
        EditText editText2 = this.LIZLLL;
        if ((editText2 instanceof MentionEditText) && (mentionEditText = (MentionEditText) editText2) != null) {
            mentionEditText.setHandlingMentionHint(false);
        }
        InterfaceC1049520dJD interfaceC1049520dJD2 = this.LJFF;
        if (interfaceC1049520dJD2 != null) {
            interfaceC1049520dJD2.O7(false);
        }
    }

    public final void LJFF(Function2<? super Integer, ? super Integer, Unit> block) {
        Editable text;
        MentionHintSpan[] mentionHintSpanArr;
        Intrinsics.checkNotNullParameter(block, "block");
        EditText editText = this.LIZLLL;
        if (editText != null && (text = editText.getText()) != null && (mentionHintSpanArr = (MentionHintSpan[]) text.getSpans(0, text.length(), MentionHintSpan.class)) != null && mentionHintSpanArr.length != 0) {
            block.invoke(Integer.valueOf(text.getSpanStart(mentionHintSpanArr[0])), Integer.valueOf(text.getSpanEnd(mentionHintSpanArr[0])));
        }
    }

    @Override // com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper
    public final void handleOnSelectionChanged(int i, int i2) {
        boolean z;
        EditText editText;
        Editable text;
        Editable text2;
        int spanStart;
        Class<?> superclass;
        InputFunctionConfig inputConfig;
        Boolean boolValueOf;
        if (isEnabled()) {
            InterfaceC1049520dJD interfaceC1049520dJD = this.LJFF;
            boolean z2 = false;
            if (interfaceC1049520dJD != null && (inputConfig = interfaceC1049520dJD.getInputConfig()) != null && (boolValueOf = Boolean.valueOf(inputConfig.isAtDisabled())) != null && boolValueOf.booleanValue()) {
                return;
            }
            LJFF(new ALambdaS961S0100000_24(this, 73));
            EditText editText2 = this.LIZLLL;
            if (editText2 != null && (text2 = editText2.getText()) != null) {
                if (i != i2) {
                    z = true;
                } else {
                    z = false;
                }
                Object[] spans = text2.getSpans(0, text2.length(), MentionHintSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                MentionHintSpan[] mentionHintSpanArr = (MentionHintSpan[]) spans;
                if (mentionHintSpanArr.length != 0 && i2 > (spanStart = text2.getSpanStart(mentionHintSpanArr[0]))) {
                    if (i > spanStart) {
                        EditText editText3 = this.LIZLLL;
                        if (editText3 != null) {
                            editText3.setSelection(spanStart);
                        }
                        EditText editText4 = this.LIZLLL;
                        if (editText4 != null) {
                            try {
                                Field declaredField = TextView.class.getDeclaredField("mEditor");
                                if (declaredField != null) {
                                    declaredField.setAccessible(true);
                                    Object obj = declaredField.get(editText4);
                                    if (obj != null && (superclass = obj.getClass()) != null) {
                                        String name = superclass.getName();
                                        while (!Intrinsics.areEqual(name, "android.widget.Editor")) {
                                            superclass = superclass.getSuperclass();
                                            name = superclass.getName();
                                        }
                                        Field declaredField2 = superclass.getDeclaredField("mIsInsertionActionModeStartPending");
                                        if (declaredField2 != null) {
                                            declaredField2.setAccessible(true);
                                            declaredField2.setBoolean(obj, true);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.at.ut.men12", "for7andscon5men1", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    } else {
                        EditText editText5 = this.LIZLLL;
                        if (editText5 != null) {
                            editText5.setSelection(i, spanStart);
                        }
                    }
                }
            } else {
                z = false;
            }
            if (this.LJ) {
                return;
            }
            AbstractC1060880dbX abstractC1060880dbX = this.LJI;
            C1060900dbZ c1060900dbZ = C1060900dbZ.LIZ;
            if (Intrinsics.areEqual(abstractC1060880dbX, c1060900dbZ)) {
                LJFF(new ALambdaS202S0101000_24(this, i2, 1));
                return;
            }
            if (Intrinsics.areEqual(abstractC1060880dbX, C1060890dbY.LIZ)) {
                if (z || (editText = this.LIZLLL) == null || (text = editText.getText()) == null) {
                    return;
                }
                int length = text.length() - 1;
                if (text.length() + LIZ().length() >= this.LIZIZ) {
                    z2 = true;
                }
                if (length < 0 || i2 != length + 1 || text.charAt(length) != '@' || z2) {
                    return;
                }
                this.LJI = c1060900dbZ;
                LIZLLL(new ALambdaS168S0101000_24(this, length, 2));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
