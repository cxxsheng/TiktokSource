package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC374180Eez;
import X.InterfaceC844030Wx4;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.LeadingMarginSpan;
import android.util.TypedValue;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.note.utils.EmojiUtils;
import com.bytedance.ies.ugc.aweme.classroom.note.view.VideoTimestampView;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.MaxHeightScrollView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class NoteEditInputPresenter extends NoteEditBasePresenter {
    public EditText r;
    public MaxHeightScrollView s;

    /* renamed from: t, reason: collision with root package name */
    public VideoTimestampView f7636t;
    public LeadingMarginSpan.Standard u = new LeadingMarginSpan.Standard(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        final long jLongValue;
        Long currentVideoPosition;
        EditText editText;
        super.s0(qModel);
        this.r = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sba);
        this.f7636t = (VideoTimestampView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0j__res_0x7f0aad04);
        this.s = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fnr);
        if (Build.VERSION.SDK_INT >= 28 && (editText = this.r) != null) {
            editText.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        EditText editText2 = this.r;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.0WxN
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable == null) {
                        return;
                    }
                    editable.removeSpan(this.a.u);
                    int length = editable.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (editable.charAt(i) == '\n') {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    if (i == -1) {
                        editable.setSpan(this.a.u, 0, editable.length(), 17);
                    } else {
                        editable.setSpan(this.a.u, 0, i + 1, 17);
                    }
                    this.a.x0().jl1(editable.toString());
                }
            });
        }
        EditText editText3 = this.r;
        if (editText3 != null) {
            final ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 46);
            editText3.setFilters(new InputFilter[]{new InputFilter() { // from class: X.0BvJ
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    boolean z;
                    Object objCreateFailure;
                    Matcher matcher;
                    Lazy lazy = EmojiUtils.LIZ;
                    boolean z2 = false;
                    if (charSequence != null && charSequence.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        matcher = null;
                    } else {
                        try {
                            objCreateFailure = ((Pattern) EmojiUtils.LIZ.getValue()).matcher(charSequence);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.note.ut.EmojiUtils", "getEmojiMatcher", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        matcher = (Matcher) objCreateFailure;
                    }
                    if (matcher != null && matcher.find()) {
                        z2 = true;
                    }
                    if (!z2) {
                        return null;
                    }
                    return matcher.replaceAll("");
                }
            }, new InputFilter(aLambdaS844S0100000_13) { // from class: X.05Hs
                public final int a;
                public final Function0<Unit> b;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS844S0100000_13, "onMax");
                    this.a = LivePhotoEditExperiments.DEFAULT;
                    this.b = aLambdaS844S0100000_13;
                }

                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    int length = this.a - (dest.length() - (i4 - i3));
                    if (length <= 0) {
                        this.b.invoke();
                        return "";
                    }
                    if (length >= i2 - i) {
                        return null;
                    }
                    this.b.invoke();
                    int i5 = length + i;
                    if (Character.isHighSurrogate(source.charAt(i5 - 1)) && i5 - 1 == i) {
                        return "";
                    }
                    return source.subSequence(i, i5);
                }
            }});
        }
        VideoTimestampView videoTimestampView = this.f7636t;
        if (videoTimestampView != null) {
            videoTimestampView.f = new ALambdaS904S0100000_20(this, 78);
        }
        InterfaceC844030Wx4 interfaceC844030Wx4 = (InterfaceC844030Wx4) this.p.getValue();
        if (interfaceC844030Wx4 != null && (currentVideoPosition = interfaceC844030Wx4.getCurrentVideoPosition()) != null) {
            jLongValue = currentVideoPosition.longValue();
        } else {
            jLongValue = 0;
        }
        VideoTimestampView videoTimestampView2 = this.f7636t;
        if (videoTimestampView2 != null) {
            videoTimestampView2.LIZ(jLongValue, false);
        }
        x0().il1(new Function1<NoteEditPageState, NoteEditPageState>() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ NoteEditPageState invoke(NoteEditPageState noteEditPageState) {
                NoteEditPageState setState = noteEditPageState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(jLongValue, setState.inputText, setState.isPublic, setState.isSuccessCommit, setState.showingDialog, setState.isKeyBoardOpen);
            }
        });
        AbstractC374180Eez.dl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$5$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((NoteEditPageState) obj).getVideoTimestamp());
            }
        }, true, true, null, new NoteEditInputPresenter$initComponent$5$2(this, null), 56);
        NoteEditOperationViewModel noteEditOperationViewModelW0 = w0();
        AbstractC374180Eez.dl1(noteEditOperationViewModelW0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$6$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditOperationState) obj).getClearNoteContent();
            }
        }, false, false, null, new NoteEditInputPresenter$initComponent$6$2(this, null), 56);
        AbstractC374180Eez.dl1(noteEditOperationViewModelW0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$6$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditOperationState) obj).getEditContainerScrollToTop();
            }
        }, false, true, null, new NoteEditInputPresenter$initComponent$6$4(this, null), 56);
    }
}
