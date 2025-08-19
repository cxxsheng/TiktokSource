package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view;

import X.C1672450tVw;
import X.C1741200vIp;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS69S0301000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PaneViewCreator {
    public final boolean LIZ;
    public final Context LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;

    public static String LJ(int i) {
        if (i == R.layout.__res_0x7f0d0f8a) {
            return "emoticon_panel_page_multi";
        }
        if (i == R.layout.__res_0x7f0d0f88) {
            return "emoticon_panel_page_simple";
        }
        if (i == R.layout.__res_0x7f0d0f89) {
            return "emoticon_panel_page_small";
        }
        return null;
    }

    public final void LJFF(AbsEmoticonPage<?> page) {
        Context contextLIZ;
        Intrinsics.checkNotNullParameter(page, "page");
        Context context = this.LIZIZ;
        if (context != null) {
            contextLIZ = C1741200vIp.LIZ(context);
        } else {
            contextLIZ = null;
        }
        if ((contextLIZ instanceof Activity) && (contextLIZ instanceof LifecycleOwner)) {
            int iLJIIL = page.LJIIL();
            String strLJ = LJ(iLJIIL);
            if (strLJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadPage not found viewTag return,layoutId=");
                sb.append(iLJIIL);
                IMLog.e("PaneViewCreator", StringBuilderCache.release(sb));
                return;
            }
            String strLIZJ = page.LIZJ();
            ((List) this.LIZLLL.getValue()).add(strLIZJ);
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            int iLIZIZ = Nita.LIZIZ(strLJ, iLJIIL, contextLIZ);
            if (iLIZIZ > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadPage return, cachedCount=");
                sb2.append(iLIZIZ);
                sb2.append("，preloadPageKey=");
                sb2.append(strLIZJ);
                IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preloadPage preload Page preloadPageKey=");
            sb3.append(strLIZJ);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb3));
            C1672450tVw c1672450tVwLIZ = Nita.LIZ(nita, strLJ, null, NitaSchdulerType.IDEL, 2);
            c1672450tVwLIZ.b = (Activity) contextLIZ;
            c1672450tVwLIZ.c = 1;
            c1672450tVwLIZ.LIZIZ(iLJIIL);
            c1672450tVwLIZ.LIZ();
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("preloadPage return, activity is illegal:");
        sb4.append(contextLIZ);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb4));
    }

    public PaneViewCreator(boolean z, Context panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZ = z;
        this.LIZIZ = panelContext;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(294));
    }

    public static View LIZLLL(Context context, int i, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final View LIZJ(ViewGroup parent, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Context contextLIZ = C1741200vIp.LIZ(this.LIZIZ);
        if ((contextLIZ instanceof Activity) && (contextLIZ instanceof LifecycleOwner)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createView getDynamicView viewTAG=");
            sb.append(viewTag);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
            Nita nita = Nita.INSTANCE;
            ALambdaS69S0301000_34 aLambdaS69S0301000_34 = new ALambdaS69S0301000_34(i, this, contextLIZ, parent, 2);
            nita.getClass();
            return Nita.LJIIIIZZ(i, (Activity) contextLIZ, viewTag, aLambdaS69S0301000_34);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createView direct create layoutId=");
        sb2.append(i);
        sb2.append(",viewTAG=");
        sb2.append(viewTag);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb2));
        return LIZLLL(contextLIZ, i, parent);
    }

    public final void LJI(int i, int i2, String viewTag) {
        Context contextLIZ;
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Context context = this.LIZIZ;
        if (context != null) {
            contextLIZ = C1741200vIp.LIZ(context);
        } else {
            contextLIZ = null;
        }
        if ((contextLIZ instanceof Activity) && (contextLIZ instanceof LifecycleOwner)) {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            int iLIZIZ = Nita.LIZIZ(viewTag, i, contextLIZ);
            if (iLIZIZ >= i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadIndicatorItemView return, cachedCount=");
                sb.append(iLIZIZ);
                sb.append("，viewTag=");
                sb.append(viewTag);
                IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadPage preload Page viewTag=");
            sb2.append(viewTag);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb2));
            C1672450tVw c1672450tVwLIZ = Nita.LIZ(nita, viewTag, null, NitaSchdulerType.IDEL, 2);
            c1672450tVwLIZ.b = (Activity) contextLIZ;
            c1672450tVwLIZ.c = i2;
            c1672450tVwLIZ.LIZIZ(i);
            c1672450tVwLIZ.LIZ();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preloadPage return, activity is illegal:");
        sb3.append(contextLIZ);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb3));
    }

    public final View LIZ(ViewGroup viewGroup, int i, String pageKey) {
        String str;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Context context = this.LIZIZ;
        if (!Intrinsics.areEqual(this.LIZJ, pageKey)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createItemView direct create preload=");
            sb.append(this.LIZ);
            sb.append(",itemPreloadPageKey=");
            sb.append(this.LIZJ);
            sb.append(",currentKey=");
            sb.append(pageKey);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
            return LIZLLL(context, i, viewGroup);
        }
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            if (i == R.layout.__res_0x7f0d0f7a) {
                str = "emoticon_panel_item_small";
            } else if (i == R.layout.__res_0x7f0d0f73) {
                str = "emoticon_panel_item_big";
            } else if (i == R.layout.__res_0x7f0d0f74) {
                str = "emoticon_panel_item_big_opt";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createItemView not found viewTag layoutId=");
                sb2.append(i);
                IMLog.e("PaneViewCreator", StringBuilderCache.release(sb2));
                return LIZLLL(context, i, viewGroup);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createItemView getDynamicView itemPreloadPageKey=");
            sb3.append(this.LIZJ);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb3));
            Nita nita = Nita.INSTANCE;
            ALambdaS69S0301000_34 aLambdaS69S0301000_34 = new ALambdaS69S0301000_34(i, this, context, viewGroup, 0);
            nita.getClass();
            return Nita.LJIIIIZZ(i, (Activity) context, str, aLambdaS69S0301000_34);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("createItemView direct create layoutId=");
        sb4.append(i);
        sb4.append(",pageKey=");
        sb4.append(pageKey);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb4));
        return LIZLLL(context, i, viewGroup);
    }

    public final View LIZIZ(ViewGroup parent, int i, String pageKey) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context contextLIZ = C1741200vIp.LIZ(context);
        if (!Intrinsics.areEqual(this.LIZJ, pageKey) && !((List) this.LIZLLL.getValue()).contains(pageKey)) {
            return LIZLLL(contextLIZ, i, parent);
        }
        Context context2 = this.LIZIZ;
        if ((context2 instanceof Activity) && (context2 instanceof LifecycleOwner)) {
            String strLJ = LJ(i);
            if (strLJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createPageView not found viewTag layoutId=");
                sb.append(i);
                IMLog.e("PaneViewCreator", StringBuilderCache.release(sb));
                return LIZLLL(context2, i, parent);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createPageView getDynamicView layoutId=");
            sb2.append(i);
            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb2));
            Nita nita = Nita.INSTANCE;
            ALambdaS69S0301000_34 aLambdaS69S0301000_34 = new ALambdaS69S0301000_34(i, this, context2, parent, 1);
            nita.getClass();
            return Nita.LJIIIIZZ(i, (Activity) context2, strLJ, aLambdaS69S0301000_34);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("createPageView direct create layoutId=");
        sb3.append(i);
        sb3.append(",pageKey=");
        sb3.append(pageKey);
        IMLog.e("PaneViewCreator", StringBuilderCache.release(sb3));
        return LIZLLL(context2, i, parent);
    }
}
