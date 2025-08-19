package com.bytedance.ies.xelement.text.inlinetext;

import X.C2292201Eh5;
import android.text.SpannableStringBuilder;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode;
import com.lynx.tasm.behavior.utils.UnicodeFontUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxInlineTextShadowNode extends InlineTextShadowNode {
    public static final C2292201Eh5 Companion = new Object() { // from class: X.1Eh5
    };
    public boolean mNoTrim;
    public String mRichType = "none";

    public final String getMRichType() {
        return this.mRichType;
    }

    public final void setMRichType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mRichType = str;
    }

    @LynxProp(defaultBoolean = true, name = "no-trim")
    public final void setNoTrim(boolean z) {
        this.mNoTrim = z;
        markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void appendText(SpannableStringBuilder sb, String str, boolean z) throws NumberFormatException {
        int lineHeight;
        Intrinsics.checkNotNullParameter(sb, "sb");
        if (!this.mNoTrim) {
            LynxTextShadowNode.Companion.getClass();
            if (str != null) {
                str = UnicodeFontUtils.decode(LynxTextShadowNode.TRIM_REGEX.replace(str, ""), 0);
            } else {
                str = null;
            }
        }
        if (LynxLiteConfigs.LIZJ()) {
            if (Intrinsics.areEqual(this.mRichType, "bracket")) {
                LynxEmojiViewHelper lynxEmojiViewHelper = LynxEmojiViewHelper.INSTANCE;
                LynxContext context = getContext();
                if (MeasureUtils.isUndefined(getTextAttributes().getLineHeight())) {
                    lineHeight = 40;
                } else {
                    lineHeight = (int) getTextAttributes().getLineHeight();
                }
                sb.append(lynxEmojiViewHelper.convertToEmojiSpan(context, str, lineHeight));
                return;
            }
            sb.append((CharSequence) str);
            return;
        }
        sb.append((CharSequence) str);
    }
}
