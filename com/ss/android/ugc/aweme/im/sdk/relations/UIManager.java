package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1866710yZG;
import X.C2355261H1l;
import X.C440190H7u;
import Y.ACallableS2S2200000_13;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.im.sdk.abtest.NoticeReplaceIconSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import java.lang.ref.WeakReference;
import java.util.regex.Matcher;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UIManager {
    public static final UIManager LIZ = new UIManager();
    public static final C2355261H1l<String, BitmapDrawable> LIZIZ = new C2355261H1l<>(50);

    @JvmStatic
    public static final Drawable LIZIZ() {
        String strLIZ = NoticeReplaceIconSetting.LIZ("text_push_guide_notice_icon");
        if (strLIZ != null && strLIZ.length() != 0) {
            return LIZ.LIZJ(strLIZ);
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null || NoticeReplaceIconSetting.LIZ(str) == null) {
            return false;
        }
        return Fresco.hasBeenInitialized();
    }

    public final Drawable LIZJ(String str) {
        BitmapDrawable bitmapDrawableLIZIZ;
        if (!Fresco.hasBeenInitialized()) {
            IMLog.LIZJ("Fresco is not initialized!");
            return null;
        }
        C2355261H1l<String, BitmapDrawable> c2355261H1l = LIZIZ;
        if (c2355261H1l.LIZIZ(str) != null) {
            bitmapDrawableLIZIZ = c2355261H1l.LIZIZ(str);
            if (bitmapDrawableLIZIZ == null || bitmapDrawableLIZIZ.getBitmap().isRecycled()) {
            }
            return bitmapDrawableLIZIZ;
        }
        bitmapDrawableLIZIZ = null;
        if (this != null) {
            LIZ.getClass();
            LJ(str, null, null);
            return null;
        }
        return bitmapDrawableLIZIZ;
    }

    public static Matcher LIZLLL(CharSequence charSequence, CharSequence charSequence2) {
        boolean z;
        boolean z2 = false;
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (charSequence2 == null || ((String) charSequence2).length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(charSequence2.toString()).matcher(charSequence);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uim2", "gpla13holmat3", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static void LJFF(String str, String str2, String str3) {
        C1866710yZG.LJFF(str, MapsKt__MapsKt.mapOf(TuplesKt.to("name", str2), TuplesKt.to("source", str3)));
    }

    public static void LJ(String str, String str2, Function1 function1) {
        Resources resources;
        if (str == null) {
            return;
        }
        Application application = C440190H7u.LIZ;
        if (application != null) {
            resources = application.getResources();
        } else {
            resources = null;
        }
        if (function1 != null) {
            function1.invoke(new BitmapDrawable(resources));
        }
        ImTask.callInBackground("UIManager_loadUrlAndInvokeCallback", new ACallableS2S2200000_13(resources, str, str2, function1, 1));
    }

    @JvmStatic
    public static final void LJI(Context context, final SpannableString spannableString, String str, final String str2, final int i, final int i2, final WeakReference<TextView> weakReference) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        if (str == null || str2 == null) {
            return;
        }
        UIManager uIManager = LIZ;
        Function1<Drawable, Unit> function1 = new Function1<Drawable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.UIManager$replaceWithDrawable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                TextView textView;
                Drawable it = drawable;
                Intrinsics.checkNotNullParameter(it, "it");
                UIManager uIManager2 = UIManager.LIZ;
                SpannableString spannableString2 = spannableString;
                String str3 = str2;
                uIManager2.getClass();
                Matcher matcherLIZLLL = UIManager.LIZLLL(spannableString2, str3);
                if (matcherLIZLLL != null) {
                    SpannableString spannableString3 = spannableString;
                    int i3 = i;
                    int i4 = i2;
                    while (matcherLIZLLL.find()) {
                        int iStart = matcherLIZLLL.start();
                        int iEnd = matcherLIZLLL.end();
                        if (iEnd <= spannableString3.length()) {
                            it.setBounds(0, 0, it.getMinimumWidth(), it.getMinimumHeight());
                            CenterImageSpan centerImageSpan = new CenterImageSpan(it);
                            centerImageSpan.LIZ(i3, i4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, centerImageSpan, iStart, iEnd, 17);
                        }
                    }
                }
                WeakReference<TextView> weakReference2 = weakReference;
                if (weakReference2 != null && (textView = weakReference2.get()) != null) {
                    textView.setText(spannableString);
                }
                return Unit.INSTANCE;
            }
        };
        uIManager.getClass();
        String strLIZ = NoticeReplaceIconSetting.LIZ(str);
        C2355261H1l<String, BitmapDrawable> c2355261H1l = LIZIZ;
        if (c2355261H1l.LIZIZ(strLIZ) != null) {
            z = true;
        } else {
            z = false;
        }
        BitmapDrawable bitmapDrawable = null;
        if (!(!z)) {
            BitmapDrawable bitmapDrawableLIZIZ = c2355261H1l.LIZIZ(strLIZ);
            if (!bitmapDrawableLIZIZ.getBitmap().isRecycled()) {
                bitmapDrawable = bitmapDrawableLIZIZ;
            }
        }
        if (bitmapDrawable != null) {
            function1.invoke(bitmapDrawable);
            LJFF("notice_image_source", str, "cache");
            return;
        }
        LJFF("notice_image_source", str, "download");
        String strLIZ2 = NoticeReplaceIconSetting.LIZ(str);
        if (strLIZ2 == null || strLIZ2.length() == 0) {
            return;
        }
        LJ(strLIZ2, str, function1);
    }
}
