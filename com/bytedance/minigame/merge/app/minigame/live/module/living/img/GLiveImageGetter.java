package com.bytedance.minigame.merge.app.minigame.live.module.living.img;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.widget.TextView;
import androidx.core.net.UriKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class GLiveImageGetter implements Html.ImageGetter {
    public static final Companion Companion = new Companion();
    public final TextView container;
    public final ColorDrawable emptyDrawable;
    public final int imgHeight;
    public final int imgWidth;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    private final Drawable buildNetworkDrawable(String str) {
        if (this.service != null && this.container != null) {
            return new GLiveMsgDrawable(this.service, this.container, this.emptyDrawable, this.imgWidth, this.imgHeight, str);
        }
        return this.emptyDrawable;
    }

    private final Drawable buildFileDrawable(String str) {
        if (this.service != null && this.container != null) {
            GameLiveServiceImpl gameLiveServiceImpl = this.service;
            TextView textView = this.container;
            ColorDrawable colorDrawable = this.emptyDrawable;
            int i = this.imgWidth;
            int i2 = this.imgHeight;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(src)");
            return new GLiveMsgDrawable(gameLiveServiceImpl, textView, colorDrawable, i, i2, UriKt.toFile(uri));
        }
        return this.emptyDrawable;
    }

    @Override // android.text.Html.ImageGetter
    public Drawable getDrawable(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDrawable: src=");
        sb.append(str);
        sb.append(", view=");
        sb.append(this.container);
        BdpLogger.d("GLive.client.m.living.ui.img", StringBuilderCache.release(sb));
        if (str != null && this.container != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "res", false, 2, null)) {
                Context context = this.container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "container.context");
                return buildResDrawable(str, context);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "file", false, 2, null)) {
                return buildFileDrawable(str);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                return buildNetworkDrawable(str);
            }
            return this.emptyDrawable;
        }
        return this.emptyDrawable;
    }

    public GLiveImageGetter(GameLiveServiceImpl gameLiveServiceImpl, TextView textView) {
        int iDip2Px;
        int iDip2Px2;
        this.service = gameLiveServiceImpl;
        this.container = textView;
        if (textView != null) {
            iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 18.0f);
        } else {
            iDip2Px = 0;
        }
        this.imgWidth = iDip2Px;
        if (textView != null) {
            iDip2Px2 = (int) UIUtils.dip2Px(textView.getContext(), 12.0f);
        } else {
            iDip2Px2 = 0;
        }
        this.imgHeight = iDip2Px2;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setBounds(0, 0, 0, 0);
        this.emptyDrawable = colorDrawable;
    }

    private final Drawable buildResDrawable(String str, Context context) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "://", 0, false, 6, (Object) null);
        int i = iIndexOf$default + 3;
        if (iIndexOf$default >= 0 && i < str.length() && this.service != null && this.container != null) {
            Drawable drawable = null;
            try {
                String strSubstring = str.substring(i);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                drawable = context.getDrawable(Integer.parseInt(strSubstring));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.img.gli1", "bures4dra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                BdpLogger.e("GLive.client.m.living.ui.img", "buildResDrawable ResNotFound:", e);
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.l.mod.liv114.img.gli1", "bures4dra1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                BdpLogger.e("GLive.client.m.living.ui.img", "buildResDrawable NumberFormat:", e2);
            }
            if (drawable == null) {
                return this.emptyDrawable;
            }
            BdpLogger.d("GLive.client.m.living.ui.img", "buildResDrawable: res=" + drawable + ",ui?" + BdpPool.isOnMain());
            return new GLiveMsgDrawable(this.service, this.container, drawable, this.imgWidth, this.imgHeight);
        }
        return this.emptyDrawable;
    }
}
