package com.ss.android.ugc.aweme.common_interaction_bar;

import X.C14L0;
import X.C21620319cc;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BottomActionUserInfoModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BottomActionUserInfoModule";
    }

    public BottomActionUserInfoModule() {
        super(R.id.n___res_0x7f0a5fa3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.08Yr
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                InterfaceC2178808Yt interfaceC2178808Yt;
                InterfaceC2178708Ys interfaceC2178708YsLIZLLL;
                UrlModel avatarThumb;
                String nickname = null;
                if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null && (interfaceC2178708YsLIZLLL = interfaceC2178808Yt.LIZLLL()) != null) {
                    Aweme aweme = interfaceC2178708YsLIZLLL.getAweme();
                    final DuxAvatar duxAvatar = (DuxAvatar) getQuery().find(R.id.user_avatar).viewNullable();
                    if (duxAvatar != null) {
                        duxAvatar.setAvatarInset(0);
                        User author = aweme.getAuthor();
                        if (author != null) {
                            avatarThumb = author.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08Yx
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCanceled() {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onProgress(float f) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                C1275970jCS.LIZ(bitmap);
                                duxAvatar.setAvatar(new BitmapDrawable(getQContext().context().getResources(), bitmap));
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAvatar, new ACListenerS6S0300000_4(this, aweme, interfaceC2178708YsLIZLLL, 21));
                    }
                    TextView textView = (TextView) getQuery().find(R.id.user_name).viewNullable();
                    if (textView != null) {
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            nickname = author2.getNickname();
                        }
                        textView.setText(nickname);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S0300000_4(this, aweme, interfaceC2178708YsLIZLLL, 22));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        DuxAvatar duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        if (duxAvatar != null) {
            duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_36);
        }
        if (C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_130 && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name)) != null) {
            duxTextView.setTextSpec(DuxTextView.TextSpec.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZIZ(context, R.layout.__res_0x7f0d07e3, viewGroup);
    }
}
