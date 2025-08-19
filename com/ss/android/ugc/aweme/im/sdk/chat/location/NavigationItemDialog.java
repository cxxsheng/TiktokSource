package com.ss.android.ugc.aweme.im.sdk.chat.location;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NavigationItemDialog extends BottomSheetDialog {
    public Pair<? extends CharSequence, ? extends Function0<Unit>> cancelOption;
    public LinearLayout itemContainer;
    public final List<Pair<CharSequence, Function0<Unit>>> optionList;
    public TextView tvCancel;

    public final Pair<CharSequence, Function0<Unit>> getCancelOption() {
        return this.cancelOption;
    }

    public final List<Pair<CharSequence, Function0<Unit>>> getOptionList() {
        return this.optionList;
    }

    public final void setOptions() throws Throwable {
        int size = this.optionList.size();
        int i = 0;
        for (Object obj : this.optionList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1bb1, this.itemContainer, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c2r)).setText((CharSequence) pair.getFirst());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(pair, 2659));
            LinearLayout linearLayout = this.itemContainer;
            if (linearLayout != null) {
                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (i != size - 1) {
                View view = new View(getContext());
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.LineReverse2));
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, ZoomUtils.LJ(context, 0.5d));
                LinearLayout linearLayout2 = this.itemContainer;
                if (linearLayout2 != null) {
                    linearLayout2.addView(view, layoutParams);
                }
            }
            i = i2;
        }
    }

    public final void setCancelOption(Pair<? extends CharSequence, ? extends Function0<Unit>> pair) {
        this.cancelOption = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemDialog(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.optionList = new ArrayList();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        CharSequence first;
        TextView textView;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1bb2);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        this.itemContainer = (LinearLayout) findViewById(R.id.jqf);
        this.tvCancel = (TextView) findViewById(R.id.c2r);
        Pair<? extends CharSequence, ? extends Function0<Unit>> pair = this.cancelOption;
        if (pair != null && (first = pair.getFirst()) != null && (textView = this.tvCancel) != null) {
            textView.setText(first);
        }
        TextView textView2 = this.tvCancel;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 2658));
        }
        setOptions();
    }
}
