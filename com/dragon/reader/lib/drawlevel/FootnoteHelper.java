package com.dragon.reader.lib.drawlevel;

import X.C2168708Uw;
import X.C393500FOf;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.dragon.reader.lib.drawlevel.FootnoteHelper;
import com.dragon.reader.lib.model.FootnoteConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FootnoteHelper {
    public static final FootnoteHelper INSTANCE = new FootnoteHelper();
    public static final ArrayList<View> LIZ = new ArrayList<>();

    public final void showTip(View view, final List<Rect> list, String str, final FootnoteConfig footnoteConfig) {
        Object systemService = view.getContext().getSystemService("window");
        if (systemService != null) {
            WindowManager windowManager = (WindowManager) systemService;
            Context context = view.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
            final C2168708Uw c2168708Uw = new C2168708Uw(context);
            c2168708Uw.i = list;
            c2168708Uw.f.setText(str);
            TextView textView = c2168708Uw.f;
            footnoteConfig.getClass();
            int i = (int) 4281348144L;
            textView.setTextColor(i);
            Drawable background = c2168708Uw.f.getBackground();
            if (!(background instanceof C393500FOf)) {
                background = null;
            }
            C393500FOf c393500FOf = (C393500FOf) background;
            if (c393500FOf != null) {
                c393500FOf.LIZJ.setColor((int) 4294967295L);
                int iArgb = Color.argb(15, Color.red(i), Color.green(i), Color.blue(i));
                int[] iArr = c393500FOf.LJ;
                iArr[0] = iArgb;
                iArr[1] = 0;
            }
            Drawable drawable = c2168708Uw.g.getDrawable();
            Intrinsics.checkExpressionValueIsNotNull(drawable, "tipArrowView.drawable");
            int i2 = (int) 4294967295L;
            if (drawable instanceof ShapeDrawable) {
                drawable.setColorFilter(i2, PorterDuff.Mode.SRC);
            } else {
                drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2168708Uw, new ACListenerS44S0100000_7(c2168708Uw, 73));
            c2168708Uw.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(c2168708Uw, list, footnoteConfig) { // from class: X.0E3e
                public final /* synthetic */ List a;
                public final /* synthetic */ FootnoteConfig b;

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    if (view2 != null) {
                        FootnoteHelper.INSTANCE.getClass();
                        FootnoteHelper.LIZ.remove(view2);
                        this.b.getClass();
                    }
                }

                {
                    this.a = list;
                    this.b = footnoteConfig;
                }
            });
            c2168708Uw.requestFocus();
            LIZ.add(c2168708Uw);
            IBinder windowToken = view.getWindowToken();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 8, -3);
            layoutParams.token = windowToken;
            layoutParams.width = -1;
            layoutParams.height = -1;
            WindowViewHook.onWindowViewAdded(new Object[]{c2168708Uw, layoutParams});
            windowManager.addView(c2168708Uw, layoutParams);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
