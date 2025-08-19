package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.AbstractC2238501Ccf;
import X.C13337053s;
import X.C1DWD;
import X.C1DWF;
import X.C2238251CcG;
import X.C2238271CcI;
import X.C2238421CcX;
import X.C2238431CcY;
import X.C2238531Cci;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.forward.comment.ForwardCommentEditTextWrapper;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareEditPresenter;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class QuickShareEditPresenter extends C2238531Cci {
    public DmtEditText h;
    public ImageView i;
    public ForwardCommentEditTextWrapper j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public IMentionHintHelper f10253m;
    public boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public final int g = ABManager.getInstance().getIntValue(true, "creative_share_story_edit_caption_max_words", 31744, 75);
    public final String l = "搜索要@的人";
    public final C1DWF o = new TextWatcher() { // from class: X.1DWF
        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            int length;
            Editable text;
            IMentionHintHelper iMentionHintHelper = this.a.f10253m;
            if (iMentionHintHelper != null && iMentionHintHelper.LIZJ()) {
                QuickShareEditPresenter quickShareEditPresenter = this.a;
                int i = quickShareEditPresenter.g;
                DmtEditText dmtEditText = quickShareEditPresenter.h;
                if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                if (i - length <= 2) {
                    QuickShareEditPresenter quickShareEditPresenter2 = this.a;
                    quickShareEditPresenter2.n = true;
                    IMentionHintHelper iMentionHintHelper2 = quickShareEditPresenter2.f10253m;
                    if (iMentionHintHelper2 != null) {
                        iMentionHintHelper2.hideMentionHint();
                    }
                }
            }
        }
    };
    public final C1DWD s = new C1DWD(this);

    public final void W() {
        IMentionHintHelper iMentionHintHelper;
        if (this.n) {
            this.n = false;
            return;
        }
        DmtEditText dmtEditText = this.h;
        if (dmtEditText != null && (iMentionHintHelper = this.f10253m) != null) {
            iMentionHintHelper.handleOnSelectionChanged(dmtEditText.getSelectionStart(), dmtEditText.getSelectionEnd());
        }
    }

    public final boolean U() {
        MentionEditText mentionEditText;
        Editable text;
        MentionEditText.MentionSpan[] mentionText;
        DmtEditText dmtEditText = this.h;
        if (dmtEditText instanceof MentionEditText) {
            mentionEditText = (MentionEditText) dmtEditText;
        } else {
            mentionEditText = null;
        }
        if (mentionEditText == null || (text = mentionEditText.getText()) == null || text.length() == 0) {
            return false;
        }
        int selectionStart = mentionEditText.getSelectionStart();
        if (selectionStart != mentionEditText.getSelectionEnd() || (mentionText = mentionEditText.getMentionText()) == null) {
            return true;
        }
        for (MentionEditText.MentionSpan mentionSpan : mentionText) {
            TextExtraStruct textExtraStruct = mentionSpan.d;
            if (textExtraStruct != null && textExtraStruct.getEnd() == selectionStart) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C2238531Cci
    public final void observeVM(Fragment fragment) {
        MutableLiveData<ContentState> mutableLiveData;
        MutableLiveData<AbstractC2238501Ccf> mutableLiveData2;
        MutableLiveData<C2238271CcI> mutableLiveData3;
        MutableLiveData<C2238251CcG> mutableLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (mutableLiveData4 = c2238431CcY.c) != null) {
            mutableLiveData4.observe(fragment, new C13337053s(new ALambdaS932S0100000_48(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        }
        if (C2238421CcX.LIZ(this.c)) {
            C2238431CcY c2238431CcY2 = this.f;
            if (c2238431CcY2 != null && (mutableLiveData3 = c2238431CcY2.j) != null) {
                mutableLiveData3.observe(fragment, new C13337053s(new ALambdaS932S0100000_48(this, 144)));
            }
            C2238431CcY c2238431CcY3 = this.f;
            if (c2238431CcY3 != null && (mutableLiveData2 = c2238431CcY3.k) != null) {
                mutableLiveData2.observe(fragment, new C13337053s(new ALambdaS932S0100000_48(this, 145)));
            }
            C2238431CcY c2238431CcY4 = this.f;
            if (c2238431CcY4 != null && (mutableLiveData = c2238431CcY4.e) != null) {
                mutableLiveData.observe(fragment, new C13337053s(new ALambdaS932S0100000_48(this, 146)));
            }
        }
    }

    public final String V(boolean z) {
        Editable editableText;
        int selectionStart;
        DmtEditText dmtEditText = this.h;
        if (dmtEditText != null) {
            editableText = dmtEditText.getEditableText();
        } else {
            editableText = null;
        }
        DmtEditText dmtEditText2 = this.h;
        if (dmtEditText2 != null) {
            selectionStart = dmtEditText2.getSelectionStart();
        } else {
            selectionStart = 0;
        }
        if (editableText != null && editableText.length() != 0 && selectionStart != 0) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, selectionStart).iterator();
            Integer num = null;
            while (it.hasNext()) {
                Integer next = it.next();
                if (editableText.charAt(next.intValue()) == '@') {
                    num = next;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                MentionEditText.MentionSpan[] mentionSpanArr = (MentionEditText.MentionSpan[]) editableText.getSpans(iIntValue, selectionStart, MentionEditText.MentionSpan.class);
                if (mentionSpanArr != null && mentionSpanArr.length != 0) {
                    return null;
                }
                String string = editableText.subSequence(iIntValue + 1, selectionStart).toString();
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "  ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) string, '\n', false, 2, (Object) null)) {
                    return null;
                }
                if (z) {
                    return StringsKt__StringsKt.trim((CharSequence) string).toString();
                }
                return string;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0152  */
    @Override // X.C2238531Cci
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(android.view.View r14) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareEditPresenter.initView(android.view.View):void");
    }
}
