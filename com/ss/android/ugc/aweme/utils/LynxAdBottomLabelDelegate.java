package com.ss.android.ugc.aweme.utils;

import X.C1526730piu;
import X.C1552850qP2;
import X.C1553030qPK;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.lynx.ILynxAdBottomLabelDelegate;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxAdBottomLabelDelegate extends IBulletLifeCycle.Base implements ILynxAdBottomLabelDelegate {
    public static volatile LynxAdBottomLabelDelegate c;
    public View a;
    public String b;

    public static LynxAdBottomLabelDelegate LJJIIZI() {
        if (c == null) {
            synchronized (LynxAdBottomLabelDelegate.class) {
                if (c == null) {
                    c = new LynxAdBottomLabelDelegate();
                }
            }
        }
        return c;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        View view = this.a;
        if (view != null) {
            view.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0qPJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = this.a.a;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }).start();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        View view = this.a;
        if (view != null && (bulletCardView = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6c60)) != null) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            bulletCardView.onEvent(new C1553030qPK(new JSONObject(str)));
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        View view = this.a;
        if (view != null && (bulletCardView = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6c60)) != null) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            bulletCardView.onEvent(new C1553030qPK(new JSONObject(str)));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.lynx.ILynxAdBottomLabelDelegate
    public final void LJJIIZ(View bulletRoot, String str, String str2) {
        Intrinsics.checkNotNullParameter(bulletRoot, "bulletRoot");
        if (str != null && str2 != null) {
            this.b = str2;
            bulletRoot.setVisibility(0);
            this.a = bulletRoot;
            BulletCardView bulletCardView = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bulletRoot, R.id.p_8_res_0x7f0a6c60);
            if (bulletCardView != null) {
                C1552850qP2 c1552850qP2 = new C1552850qP2(str, null, FeedAdLynxOptScene.AD_BOTTOM_LABEL);
                c1552850qP2.LIZ();
                Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
                Context context = bulletCardView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                bulletCardView.loadUri(BulletUriBuilder.LIZIZ(str, listListOf, bundleLIZIZ, new C1526730piu(context)), bundleLIZIZ, this);
                return;
            }
            return;
        }
        bulletRoot.setVisibility(8);
    }
}
