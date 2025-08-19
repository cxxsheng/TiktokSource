package com.example.ug.explore.api.widget.guide.picture;

import X.C1001700c45;
import X.C1116370f32;
import X.C1116440f39;
import X.C1116580f3N;
import X.C1117040f47;
import X.C1129620fOP;
import X.C1129630fOQ;
import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC1112950exW;
import X.InterfaceC2256481DDn;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class LongPicDesktopGuideDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C1116580f3N Companion = new Object() { // from class: X.0f3N
    };
    public boolean autoDismissed;
    public C1116440f39 config;
    public View contentView;
    public InterfaceC1112950exW listener;
    public C1117040f47 monitorModel;

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        RadiusLayout radiusLayout;
        View view = this.contentView;
        if (view != null && (radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container)) != null) {
            radiusLayout.setRadius(0.0f);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c9b);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1112950exW interfaceC1112950exW;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.autoDismissed && (interfaceC1112950exW = this.listener) != null) {
            interfaceC1112950exW.LIZLLL(null);
        }
        super.onDismiss(dialog);
    }

    private final void toIncentiveStyle(View view) {
        C1116370f32 c1116370f32;
        String strLJJI;
        C1116370f32 c1116370f322;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        String strLJIIIZ = null;
        if (textView != null) {
            C1116440f39 c1116440f39 = this.config;
            if (c1116440f39 != null && (c1116370f322 = c1116440f39.LIZIZ) != null) {
                strLJIIIZ = c1116370f322.LJIIIZ();
            }
            AppWidgetResourceManager.LIZIZ(strLJIIIZ, new ALambdaS941S0100000_4(textView, 12));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bl__res_0x7f0a0ed0);
        if (textView2 != null) {
            C1116440f39 c1116440f392 = this.config;
            if (c1116440f392 != null && (c1116370f32 = c1116440f392.LIZIZ) != null && (strLJJI = c1116370f32.LJJI()) != null && !StringsKt__StringsKt.isBlank(strLJJI)) {
                textView2.setVisibility(0);
                textView2.setText(strLJJI);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcc);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08736e);
                    return;
                }
                return;
            }
            textView2.setVisibility(4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strLJIILJJIL;
        String strLIZ;
        String strLJIIJ;
        C1116370f32 c1116370f32;
        final List<C1129630fOQ> listLJJ;
        C1116370f32 c1116370f322;
        C1116370f32 c1116370f323;
        C1116370f32 c1116370f324;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        C1116440f39 c1116440f39 = this.config;
        if (c1116440f39 != null && (c1116370f324 = c1116440f39.LIZIZ) != null) {
            strLJIILJJIL = c1116370f324.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        textView.setText(strLJIILJJIL);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uun);
        C1116440f39 c1116440f392 = this.config;
        if (c1116440f392 != null && (c1116370f323 = c1116440f392.LIZIZ) != null) {
            strLIZ = c1116370f323.LIZ();
        } else {
            strLIZ = null;
        }
        textView2.setText(strLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS43S0100000_6(this, 356));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1001700c45 c1001700c45 = C1001700c45.LIZ;
        Context context = textView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1116440f39 c1116440f393 = this.config;
        if (c1116440f393 == null || (c1116370f322 = c1116440f393.LIZIZ) == null || (strLJIIJ = c1116370f322.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        Intrinsics.checkNotNull(textView3);
        c1001700c45.getClass();
        C1001700c45.LIZ(context, textView3, strLJIIJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab), new ACListenerS43S0100000_6(this, 357));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tu__res_0x7f0a826f);
        C1116440f39 c1116440f394 = this.config;
        if (c1116440f394 != null && (c1116370f32 = c1116440f394.LIZIZ) != null && (listLJJ = c1116370f32.LJJ()) != null) {
            RecyclerView.Adapter<C1129620fOP> adapter = new RecyclerView.Adapter<C1129620fOP>(listLJJ) { // from class: X.0fOO
                public final List<C1129630fOQ> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(listLJJ, "guideContentList");
                    this.a = listLJJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d43e0, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1129620fOP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    int iIndexOf$default;
                    int iIndexOf$default2;
                    C1129620fOP holder = (C1129620fOP) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1129630fOQ c1129630fOQ = this.a.get(i);
                    holder.c.setText(String.valueOf(i + 1));
                    TextView textView4 = holder.a;
                    String strLJ = c1129630fOQ.LJ();
                    SpannableString spannableString = new SpannableString(strLJ);
                    if (StringsKt__StringsKt.contains$default((CharSequence) spannableString, (CharSequence) "「", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) spannableString, (CharSequence) "」", false, 2, (Object) null) && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJ, "「", 0, false, 6, (Object) null)) < (iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strLJ, "」", 0, false, 6, (Object) null) + 1)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, iIndexOf$default2, 33);
                    }
                    textView4.setText(spannableString);
                    if (StringsKt__StringsKt.isBlank(c1129630fOQ.LIZ())) {
                        holder.b.setVisibility(8);
                    } else {
                        holder.b.setVisibility(0);
                        holder.b.setText(c1129630fOQ.LIZ());
                    }
                    holder.d.setImageURI(c1129630fOQ.LIZIZ());
                    if (c1129630fOQ.LIZLLL().length() > 1) {
                        holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1129630fOQ.LIZLLL()));
                    }
                    String strLIZJ = c1129630fOQ.LIZJ();
                    if (strLIZJ != null && strLIZJ.length() != 0 && c1129630fOQ.LIZJ().length() > 1) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f));
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1129630fOQ.LIZJ()));
                        holder.e.setBackground(gradientDrawable);
                    }
                }
            };
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(adapter);
        }
        toIncentiveStyle(view);
        InterfaceC1112950exW interfaceC1112950exW = this.listener;
        if (interfaceC1112950exW != null) {
            interfaceC1112950exW.LIZ(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d43df, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
