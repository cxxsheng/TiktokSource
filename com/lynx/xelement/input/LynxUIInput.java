package com.lynx.xelement.input;

import X.C1778460wGv;
import X.C1CNS;
import android.content.Context;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.xelement.input.LynxUIInput;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public class LynxUIInput extends LynxUIBaseInput {
    public static final /* synthetic */ int q = 0;

    @Override // com.lynx.xelement.input.LynxUIBaseInput, com.lynx.tasm.behavior.ui.LynxUI
    public final /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxUIInput(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput
    /* renamed from: LIZIZ */
    public final C1778460wGv createView(Context context) {
        C1778460wGv c1778460wGvCreateView = super.createView(context);
        c1778460wGvCreateView.setLines(1);
        c1778460wGvCreateView.setSingleLine(true);
        c1778460wGvCreateView.setGravity(16);
        c1778460wGvCreateView.setHorizontallyScrolling(true);
        c1778460wGvCreateView.setEllipsize(TextUtils.TruncateAt.END);
        c1778460wGvCreateView.setPadding(0, 0, 0, 0);
        c1778460wGvCreateView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1EjE
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                LynxUIInput this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i != 0 && i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                    return false;
                }
                this$0.LIZJ();
                if (i == 5) {
                    return false;
                }
                this$0.blur(null, null);
                return true;
            }
        });
        return c1778460wGvCreateView;
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        if (Build.VERSION.SDK_INT >= 28) {
            ((EditText) this.mView).setLineHeight((int) this.mFontSize);
        }
        ((TextView) this.mView).setFilters(new InputFilter[]{this.l, this.f8287m});
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput
    public final void LJII(int i) {
        CharSequence hint = ((TextView) this.mView).getHint();
        Intrinsics.checkNotNullExpressionValue(hint, "mView.hint");
        T mView = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        Layout layoutLIZ = C1CNS.LIZ(hint, (EditText) mView, UserPublishActiveness.INVALID_VALUE);
        ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
        if (shadowNodeFindShadowNodeBySign != null && (shadowNodeFindShadowNodeBySign instanceof LynxUIBaseInputShadowNode)) {
            LynxUIBaseInputShadowNode lynxUIBaseInputShadowNode = (LynxUIBaseInputShadowNode) shadowNodeFindShadowNodeBySign;
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(layoutLIZ.getHeight(), i);
            if (iCoerceAtLeast != lynxUIBaseInputShadowNode.a) {
                lynxUIBaseInputShadowNode.a = iCoerceAtLeast;
                lynxUIBaseInputShadowNode.markDirty();
            }
        }
    }
}
