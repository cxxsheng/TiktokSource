package com.ss.android.ugc.aweme.ad.mask;

import X.AbstractC1573420qwD;
import X.C1566930qlk;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.mask.WebMaskUIModule;
import com.ss.android.ugc.aweme.ad.mask.api.IWebMaskService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class WebMaskServiceImpl implements IWebMaskService {
    @Override // com.ss.android.ugc.aweme.ad.mask.api.IWebMaskService
    public AbstractC1573420qwD<C1566930qlk> getEntrance() {
        return new AbstractC1573420qwD<C1566930qlk>() { // from class: X.0qut
            public QUIManager LJFF;

            @Override // X.AbstractC1573420qwD
            public final void LIZLLL() throws JSONException {
                C1566930qlk c1566930qlk;
                View viewRootView;
                if (!C1566970qlo.LIZ(this.LJ) || (c1566930qlk = (C1566930qlk) this.LJ) == null) {
                    return;
                }
                QUIManager qUIManager = this.LJFF;
                if (qUIManager != null) {
                    qUIManager.unbind(WebMaskUIModule.class);
                }
                QUIManager qUIManager2 = this.LJFF;
                if (qUIManager2 != null && (viewRootView = qUIManager2.rootView()) != null) {
                    LJ(viewRootView, c1566930qlk.e);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewHolderUnBind. aid = ");
                sb.append(c1566930qlk.a);
                AdALogHelper.LIZIZ("WebMaskEntrance", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC1573420qwD
            public final void LIZJ() {
                String str;
                ViewGroup viewGroup;
                Fragment fragment;
                Context context;
                if (!C1566970qlo.LIZ(this.LJ)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewHolderBind. aid = ");
                C1566930qlk c1566930qlk = (C1566930qlk) this.LJ;
                String str2 = null;
                if (c1566930qlk != null) {
                    str = c1566930qlk.a;
                } else {
                    str = null;
                }
                sb.append(str);
                AdALogHelper.LIZIZ("WebMaskEntrance", StringBuilderCache.release(sb));
                C1566930qlk c1566930qlk2 = (C1566930qlk) this.LJ;
                if (c1566930qlk2 != null && (viewGroup = c1566930qlk2.e) != null && viewGroup.getParent() != null) {
                    C1566930qlk c1566930qlk3 = (C1566930qlk) this.LJ;
                    if (c1566930qlk3 == null || (fragment = this.LIZ) == null || (context = fragment.getContext()) == null) {
                        return;
                    }
                    QUIManager qUIManager = this.LJFF;
                    if (qUIManager == null) {
                        qUIManager = new QUIManager();
                        qUIManager.init((QUIModule) new WebMaskUIModule(fragment), context, true);
                        qUIManager.setFragment(fragment);
                    }
                    qUIManager.bind(WebMaskUIModule.class, c1566930qlk3);
                    LJ(c1566930qlk3.e, qUIManager.rootView());
                    this.LJFF = qUIManager;
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("model.container.parent is null, catch exception. aid = ");
                C1566930qlk c1566930qlk4 = (C1566930qlk) this.LJ;
                if (c1566930qlk4 != null) {
                    str2 = c1566930qlk4.a;
                }
                sb2.append(str2);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
            }

            public static void LJ(View view, View view2) {
                ViewGroup viewGroup;
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    int iIndexOfChild = viewGroup.indexOfChild(view);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, view);
                    if (view.getLayoutParams() != null) {
                        viewGroup.addView(view2, iIndexOfChild, view.getLayoutParams());
                        return;
                    } else {
                        viewGroup.addView(view2, iIndexOfChild);
                        return;
                    }
                }
                throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
            }
        };
    }
}
