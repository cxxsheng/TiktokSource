package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide;

import X.C05I4;
import X.C1747300vSf;
import X.C1747320vSh;
import X.C1754270vdu;
import X.C2234501CQz;
import X.C581150Mk2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class TextPushGuideCellUI extends AbsCellUI<TextPushGuideState> implements Observer<ChatRoomState> {
    public double groupId;
    public InterceptTouchLinearLayout rootView;
    public TextView textView;
    public final Lazy textPushGuideManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 848));
    public String ruleId = "";
    public final Lazy roomStateServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 552));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    private final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue();
    }

    private final C1747320vSh getTextPushGuideManager() {
        return (C1747320vSh) this.textPushGuideManager$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1754270vdu.LJII().LJFF(this.groupId, this.ruleId);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIJJLI(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.rootView;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rm0);
        this.rootView = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.root_view);
        TextView textView = this.textView;
        if (textView != null) {
            textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - (((int) textView.getContext().getResources().getDimension(R.dimen.__res_0x7f070648)) * 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19e3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextPushGuideState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TextPushGuideState state, int i, List<? extends Object> payloads) {
        boolean z;
        double dDoubleValue;
        CenterImageSpan centerImageSpan;
        String pushContent;
        Drawable drawableLIZIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        TextPushGuideContent content = state.getContent();
        if (content != null) {
            Context context = getItemView().getContext();
            TextView textView = this.textView;
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            boolean z2 = true;
            if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
                z = true;
            } else {
                z = false;
            }
            MessageViewHelper.LIZJ(textView, context, z, R.color.__res_0x7f060198);
            String pushKey = content.getPushKey();
            if (pushKey == null) {
                pushKey = "打开消息推送设置";
            }
            Double groupId = content.getGroupId();
            if (groupId != null) {
                dDoubleValue = groupId.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            this.groupId = dDoubleValue;
            String ruleId = content.getRuleId();
            String str = "";
            if (ruleId == null) {
                ruleId = "";
            }
            this.ruleId = ruleId;
            String extraStr = content.getExtraStr();
            if (extraStr != null) {
                str = extraStr;
            }
            Fragment fragment = null;
            if (C581150Mk2.LIZ && (drawableLIZIZ = UIManager.LIZIZ()) != null) {
                centerImageSpan = new CenterImageSpan(drawableLIZIZ);
                float f = 16;
                centerImageSpan.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("  ");
                sb.append(content.getPushContent());
                pushContent = StringBuilderCache.release(sb);
            } else {
                centerImageSpan = null;
                pushContent = content.getPushContent();
            }
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(pushContent);
            if (centerImageSpan != null) {
                spannableNewSpannable.setSpan(centerImageSpan, 0, 1, 33);
            }
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 == null || !cellInteractLIZ2.isWallpaperFinalSet()) {
                z2 = false;
            }
            int iLJI = MessageViewHelper.LJI(getItemView().getContext(), z2);
            C1747320vSh textPushGuideManager = getTextPushGuideManager();
            if (textPushGuideManager != null) {
                fragment = textPushGuideManager.e;
            }
            C1747300vSf c1747300vSf = new C1747300vSf(iLJI, fragment, Double.valueOf(this.groupId), str, this.ruleId);
            Intrinsics.checkNotNull(spannableNewSpannable);
            for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, iIndexOf$default + pushKey.length(), false, 4, (Object) null)) {
                spannableNewSpannable.setSpan(c1747300vSf, iIndexOf$default, pushKey.length() + iIndexOf$default, 33);
            }
            TextView textView2 = this.textView;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.textView;
            if (textView3 != null) {
                textView3.setText(spannableNewSpannable);
            }
            TextView textView4 = this.textView;
            if (textView4 != null) {
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(this);
        }
    }
}
