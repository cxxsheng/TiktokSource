package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C10K4;
import X.C2177108Yc;
import X.C2227308hI;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class ArticleTopInfoPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 647));

    @Override // X.AbstractC2377409Dd
    public final void U() {
        Aweme aweme;
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
            TextView textView = (TextView) getQuery().find(R.id.a40).view();
            SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.a4x).view();
            User author = aweme.getAuthor();
            if (author != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(author.getAvatarThumb()));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                lightenImageRequestBuilderLoad.LJJIZ = true;
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                textView.setText(UserNameUtils.LIZIZ(author, ""));
                textView.getPaint().setFakeBoldText(true);
            }
            View view = getQuery().find(R.id.a4d).view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 316));
        }
    }
}
