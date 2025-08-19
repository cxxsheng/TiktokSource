package com.bytedance.android.shopping.commentgallery.view;

import X.C048J;
import X.C0XNL;
import X.C357840Dtj;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentGalleryExpandableTextView extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public float f;
    public float g;
    public int h;
    public int i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7096m;
    public boolean n;
    public Function0<Unit> o;

    public final void LIZJ() {
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        this.a.setHeight(-2);
        this.a.setMaxLines(this.d);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setMovementMethod(null);
        this.a.setText(this.j);
        this.f7096m = false;
        LIZ();
    }

    public final void LIZ() {
        if (!TextUtils.isEmpty(this.j) && this.d > 1) {
            Layout layout = this.a.getLayout();
            if (layout != null && layout.getEllipsisCount(this.a.getLineCount() - 1) > 0) {
                this.f7096m = true;
                int lineStart = this.a.getLayout().getLineStart(this.d - 1);
                LIZIZ(lineStart, this.a.getLayout().getEllipsisStart(this.d - 1) + lineStart);
                this.b.setVisibility(0);
            } else {
                this.b.setVisibility(4);
            }
            this.c.setVisibility(8);
        }
    }

    public final void setExpandBtnClickListener(Function0<Unit> function0) {
        this.o = function0;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentgallery.v.CommentGalleryExpandableTextView", "com_bytedance_android_shopping_commentgallery_view_CommentGalleryExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i, int i2) {
        if (i > 0 && i2 < this.j.length() && i2 > i) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = this.j.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            if (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.a.getPaint().measureText(StringBuilderCache.release(sb)) < this.b.getWidth()) {
                LIZIZ(i, i2 - 1);
                return;
            }
            TextView textView = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            String strSubstring2 = this.j.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            sb2.append("...");
            textView.setText(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentGalleryExpandableTextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 4;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161623");
        this.f = UIUtils.dip2Px(context, 15.0f);
        this.g = UIUtils.dip2Px(context, 12.0f);
        this.h = C357840Dtj.LIZIZ(220);
        this.i = this.e;
        this.j = "";
        String string = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f11837a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.k = string;
        String string2 = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f118379);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.l = string2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c78, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g_5_res_0x7f0a3346);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gy5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gsf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = textView3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403c8, R.attr.__res_0x7f040434, R.attr.__res_0x7f04043c, R.attr.__res_0x7f04043d, R.attr.__res_0x7f040440, R.attr.__res_0x7f040585, R.attr.__res_0x7f0405ab, R.attr.__res_0x7f0405ac, R.attr.__res_0x7f0405b6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.e = typedArrayObtainStyledAttributes.getColor(3, this.e);
        this.f = typedArrayObtainStyledAttributes.getDimension(4, this.f);
        this.i = typedArrayObtainStyledAttributes.getColor(6, this.e);
        this.g = typedArrayObtainStyledAttributes.getDimension(7, this.g);
        String string3 = typedArrayObtainStyledAttributes.getString(8);
        this.k = string3 == null ? this.k : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(0);
        this.l = string4 == null ? this.l : string4;
        this.d = typedArrayObtainStyledAttributes.getInt(2, 4);
        this.h = (int) typedArrayObtainStyledAttributes.getDimension(1, this.h);
        this.n = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        textView.setTextSize(0, this.f);
        textView.setTextColor(this.e);
        textView.setMaxLines(this.d);
        textView2.setTextSize(0, this.g);
        textView2.setTextColor(this.i);
        textView3.setTextSize(0, this.g);
        textView3.setTextColor(this.i);
        textView2.setText(this.l);
        textView3.setText(this.k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WFa
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.a.getViewTreeObserver(), this);
            }
        });
        if (this.n) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            textView2.setBackgroundColor(companion.getColor(context, R.color.transparent));
            textView3.setBackgroundColor(companion.getColor(context, R.color.transparent));
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setLineHeight(C357840Dtj.LIZIZ(22));
            }
            textView2.setPadding(0, 0, 0, 0);
            textView3.setPadding(0, 0, 0, 0);
            C048J.LIZJ(textView2, 600);
            C048J.LIZJ(textView3, 600);
        }
        ACListenerS57S0100000_20 aCListenerS57S0100000_20 = new ACListenerS57S0100000_20(this, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, aCListenerS57S0100000_20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, aCListenerS57S0100000_20);
    }
}
