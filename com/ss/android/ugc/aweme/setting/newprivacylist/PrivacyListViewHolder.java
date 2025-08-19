package com.ss.android.ugc.aweme.setting.newprivacylist;

import X.C08CP;
import X.C0XKL;
import X.C556160Lkp;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyListViewHolder extends EzViewHolder<C0XKL> {
    public User a;

    public PrivacyListViewHolder() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIZ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 298)), new AObjectS158S0100000_20(this, 87));
        iUserService.LJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 299)), new AObjectS158S0100000_20(this, 88));
        iUserService.LJJIL(C08CP.LIZ(new ALambdaS904S0100000_20(this, 300)), new AObjectS158S0100000_20(this, 89));
        iUserService.LJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 301)), new AObjectS158S0100000_20(this, 90));
        iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 302)), new AObjectS158S0100000_20(this, 86));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[PHI: r1
      0x0060: PHI (r1v10 boolean) = (r1v9 boolean), (r1v12 boolean) binds: [B:27:0x005d, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c A[PHI: r1
      0x008c: PHI (r1v5 boolean) = (r1v4 boolean), (r1v7 boolean) binds: [B:44:0x0089, B:39:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2() {
        /*
            r9 = this;
            android.view.View r1 = r9.itemView
            r0 = 2131396537(0x7f0a87b9, float:1.8413818E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            com.ss.android.ugc.aweme.profile.model.User r7 = r9.a
            com.bytedance.ies.ezlist.adapter.EzListAdapter r1 = r9.getAdapter()
            boolean r0 = r1 instanceof X.C0XKN
            r8 = 0
            if (r0 == 0) goto L24
            X.0XKN r1 = (X.C0XKN) r1
            if (r1 == 0) goto L24
            X.0XKK r0 = r1.f2437m
            if (r0 == 0) goto L24
            int r0 = r0.d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L24:
            com.ss.android.ugc.aweme.setting.newprivacylist.BlockType r0 = com.ss.android.ugc.aweme.setting.newprivacylist.BlockType.NOT_SEE
            int r1 = r0.getType()
            java.lang.String r4 = "{social_brand}"
            java.lang.String r3 = "作品和{social_brand}"
            r6 = 2
            r5 = 1
            if (r8 == 0) goto L62
            int r0 = r8.intValue()
            if (r0 != r1) goto L62
            if (r7 == 0) goto L9a
            int r0 = r7.userNotSee
            if (r0 != r5) goto L5c
            r1 = 1
        L3f:
            int r0 = X.C192188100p.LIZ(r6, r7)
            if (r0 != r5) goto L60
        L45:
            if (r1 == 0) goto L53
            if (r5 == 0) goto L8e
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            java.lang.String r0 = r0.getString(r3)
        L4f:
            r2.setText(r0)
            return
        L53:
            if (r5 == 0) goto L9a
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            java.lang.String r0 = r0.getString(r4)
            goto L4f
        L5c:
            r1 = 0
            if (r7 == 0) goto L60
            goto L3f
        L60:
            r5 = 0
            goto L45
        L62:
            com.ss.android.ugc.aweme.setting.newprivacylist.BlockType r0 = com.ss.android.ugc.aweme.setting.newprivacylist.BlockType.NOT_SHOW
            int r1 = r0.getType()
            if (r8 == 0) goto L9a
            int r0 = r8.intValue()
            if (r0 != r1) goto L9a
            if (r7 == 0) goto L9a
            int r0 = r7.userNotShow
            if (r0 != r6) goto L88
            r1 = 1
        L77:
            int r0 = X.C192188100p.LIZ(r5, r7)
            if (r0 != r5) goto L8c
        L7d:
            if (r1 == 0) goto L91
            if (r5 == 0) goto L8e
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            java.lang.String r0 = r0.getString(r3)
            goto L4f
        L88:
            r1 = 0
            if (r7 == 0) goto L8c
            goto L77
        L8c:
            r5 = 0
            goto L7d
        L8e:
            java.lang.String r0 = "作品"
            goto L4f
        L91:
            if (r5 == 0) goto L9a
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            java.lang.String r0 = r0.getString(r4)
            goto L4f
        L9a:
            java.lang.String r0 = "        "
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListViewHolder.h2():void");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d29fe, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(C0XKL c0xkl, int i, List list) {
        UrlModel avatarThumb;
        C0XKL item = c0xkl;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.a = item.LIZ;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.un0);
        User user = item.LIZ;
        String strLIZIZ = null;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        FrescoHelper.LJIIJJI(avatarThumb, remoteImageView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.un3);
        User user2 = item.LIZ;
        if (user2 != null) {
            strLIZIZ = UserNameUtils.LIZIZ(user2, "");
        }
        textView.setText(strLIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b0m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS493S0200000_20(this, item, 82));
        h2();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.un2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS493S0200000_20(this, item, 83));
    }
}
