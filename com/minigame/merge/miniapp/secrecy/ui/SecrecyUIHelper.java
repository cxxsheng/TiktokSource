package com.minigame.merge.miniapp.secrecy.ui;

import X.C0JF1;
import X.C0JF2;
import X.C0JF8;
import X.C496360JRv;
import X.InterfaceC1793410wf2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class SecrecyUIHelper extends ContextService<BdpAppContext> implements InterfaceC1793410wf2 {
    public final C0JF2 a;
    public final C0JF1 b;
    public final List<C0JF8> c;
    public C0JF8 d;

    @Override // X.InterfaceC1793410wf2
    public boolean callOnMainThread() {
        return true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public C0JF8 getShownEntity() {
        return this.d;
    }

    public SecrecyUIHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.c = new LinkedList();
        this.b = new C0JF1(this);
        this.a = new C0JF2(this);
        ((MiniAppSecrecyService) bdpAppContext.getService(MiniAppSecrecyService.class)).registerListener(-1, this);
    }

    @Override // X.InterfaceC1793410wf2
    public void onStop(int i) {
        boolean zRemove = ((LinkedList) this.c).remove(new C0JF8(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop, res=");
        sb.append(zRemove);
        AppBrandLogger.d("SecrecyUIHelper", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1793410wf2
    public void onStart(int i) {
        C0JF8 c0jf8 = new C0JF8(i);
        if (!((LinkedList) this.c).contains(c0jf8)) {
            ((LinkedList) this.c).add(c0jf8);
        }
        if (Objects.equals(this.d, c0jf8)) {
            AppBrandLogger.d("SecrecyUIHelper", "onStart, failed, showing");
            return;
        }
        this.d = c0jf8;
        this.b.LIZIZ(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart, type=");
        sb.append(i);
        AppBrandLogger.d("SecrecyUIHelper", StringBuilderCache.release(sb));
    }

    public void registerView(ImageView imageView, AbsBdpTitleBar absBdpTitleBar) {
        C0JF1 c0jf1 = this.b;
        int i = 0;
        boolean z = false;
        while (i < ((LinkedList) c0jf1.LIZIZ).size()) {
            Object obj = ((Reference) ((LinkedList) c0jf1.LIZIZ).get(i)).get();
            if (obj == null) {
                ((LinkedList) c0jf1.LIZIZ).remove(i);
            } else {
                if (Objects.equals(imageView, obj)) {
                    z = true;
                }
                i++;
            }
        }
        if (!z) {
            ((LinkedList) c0jf1.LIZIZ).add(new WeakReference(imageView));
            c0jf1.LIZJ(imageView, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addSecrecyTip(LinearLayout linearLayout, View.OnClickListener onClickListener) {
        List<C0JF8> list;
        String string;
        C0JF2 c0jf2 = this.a;
        c0jf2.getClass();
        Context context = linearLayout.getContext();
        TextView textView = new TextView(context);
        C0JF8 shownEntity = c0jf2.LIZ.getShownEntity();
        if (shownEntity != null && (list = c0jf2.LIZ.c) != null && !(!((LinkedList) list).contains(shownEntity))) {
            textView.setGravity(17);
            String strLIZ = c0jf2.LIZ(context, shownEntity.LIZ);
            final Drawable drawable = context.getDrawable(R.drawable.__res_0x7f08480f);
            if (!TextUtils.isEmpty(strLIZ) && drawable != null) {
                StringBuilder sb = new StringBuilder(strLIZ);
                int iLIZIZ = (int) C496360JRv.LIZIZ(11.0f);
                drawable.setBounds(0, 0, iLIZIZ, iLIZIZ);
                drawable.setColorFilter(ResUtils.getColor(R.color.__res_0x7f061344), PorterDuff.Mode.SRC_IN);
                sb.append(" >");
                ImageSpan imageSpan = new ImageSpan(drawable) { // from class: X.08bP
                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                        canvas.save();
                        Drawable drawable2 = getDrawable();
                        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                        canvas.translate(f, ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2));
                        drawable2.draw(canvas);
                        canvas.restore();
                    }
                };
                SpannableString spannableString = new SpannableString(sb);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, sb.length() - 1, sb.length(), 17);
                string = spannableString;
            } else {
                string = context.getString(R.string.__res_0x7f115ab9);
            }
            textView.setText(string);
            textView.setTextSize(15.0f);
            textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f061344));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
            linearLayout.addView(textView, 0, new LinearLayout.LayoutParams(-1, (int) C496360JRv.LIZIZ(44.0f)));
        }
    }

    public int addSecrecyTip(RelativeLayout relativeLayout, View.OnClickListener onClickListener, int i) {
        List<C0JF8> list;
        int i2;
        Drawable drawable;
        C0JF2 c0jf2 = this.a;
        c0jf2.getClass();
        Context context = relativeLayout.getContext();
        C0JF8 shownEntity = c0jf2.LIZ.getShownEntity();
        if (shownEntity != null && (list = c0jf2.LIZ.c) != null && !(true ^ ((LinkedList) list).contains(shownEntity))) {
            String strLIZ = c0jf2.LIZ(context, shownEntity.LIZ);
            if (!TextUtils.isEmpty(strLIZ) && ((MiniGamePermissions.RECORD_AUDIO.getPermissionId() == (i2 = shownEntity.LIZ) && (drawable = context.getDrawable(R.drawable.__res_0x7f084863)) != null) || (MiniGamePermissions.LOCATION.getPermissionId() == i2 && (drawable = context.getDrawable(R.drawable.__res_0x7f084862)) != null))) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setId(i);
                SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.minigame.merge.miniapp.secrecy.ui.MenuItemHelper.addSecrecyTip()");
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                int i3 = C0JF2.LIZIZ;
                linearLayout.setPadding(i3, 0, i3, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f061372));
                gradientDrawable.setCornerRadius(C0JF2.LIZJ / 2.0f);
                linearLayout.setBackground(gradientDrawable);
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(drawable);
                int i4 = C0JF2.LJ;
                linearLayout.addView(imageView, new LinearLayout.LayoutParams(i4, i4));
                TextView textView = new TextView(context);
                textView.setText(strLIZ);
                textView.setTextSize(12.0f);
                textView.setIncludeFontPadding(false);
                textView.setTextColor(-1728053248);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = (int) C496360JRv.LIZIZ(2.0f);
                linearLayout.addView(textView, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, C0JF2.LIZJ);
                layoutParams2.addRule(10);
                layoutParams2.addRule(14);
                layoutParams2.topMargin = C0JF2.LIZLLL;
                layoutParams2.bottomMargin = 0;
                relativeLayout.addView(linearLayout, 0, layoutParams2);
                return C0JF2.LIZLLL + C0JF2.LIZJ;
            }
        }
        return 0;
    }
}
