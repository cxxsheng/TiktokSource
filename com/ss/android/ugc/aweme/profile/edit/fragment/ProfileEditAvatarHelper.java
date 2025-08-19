package com.ss.android.ugc.aweme.profile.edit.fragment;

import X.AnonymousClass1082;
import X.C0L5H;
import X.C192355107a;
import X.C19818512Zg;
import X.C2207408e5;
import X.C511280Jud;
import X.C819590Vyk;
import X.InterfaceC539680KzL;
import Y.ACListenerS49S0100000_12;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class ProfileEditAvatarHelper implements InterfaceC539680KzL {
    public final ProfileEditFragmentV2 a;
    public final AnonymousClass1082 b;
    public final SmartAvatarBorderView c;
    public final SmartCircleImageView d;
    public final AvatarPresenter e;
    public String f;
    public final C192355107a g;

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        if (str == null) {
            str = "";
        }
        this.f = str;
        this.e.uploadAvatar();
    }

    public final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        FrescoHelper.LIZJ(this.c, user.getAvatarMedium());
        if (user.avatarUpdateReminder()) {
            this.d.setImageDrawable(PandaViewUtils.LJIIJ(-671088640));
        } else {
            this.d.setImageDrawable(PandaViewUtils.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d.getContext(), R.color.__res_0x7f060183)));
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) throws JSONException {
        if (!this.a.isViewValid()) {
            return;
        }
        this.e.dismissProgressDialog();
        if ((exc instanceof ApiServerException) && ((ApiException) exc).getErrorCode() == 20022) {
            C19818512Zg.onEvent(this.a.getContext(), "profile_image_setting", "review_failure");
        }
        C819590Vyk.LJFF(this.a.getContext(), exc, R.string.__res_0x7f1101c1);
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        this.e.dismissProgressDialog();
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(this.a.getContext(), R.string.__res_0x7f1101c1).show();
            return;
        }
        AnonymousClass1082 anonymousClass1082 = this.b;
        anonymousClass1082.getClass();
        anonymousClass1082.h = "avatar_uri";
        anonymousClass1082.i = avatarUri;
        anonymousClass1082.g.updateAvatar(avatarUri);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(this.f);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.LJIIIZ(this.c, uri.toString(), DimensUtilKt.getDp(84), DimensUtilKt.getDp(84));
    }

    public ProfileEditAvatarHelper(ProfileEditFragmentV2 fragment, C2207408e5 avatarView, AnonymousClass1082 profileEditCommitter) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        Intrinsics.checkNotNullParameter(profileEditCommitter, "profileEditCommitter");
        this.a = fragment;
        this.b = profileEditCommitter;
        SmartAvatarBorderView avatarView2 = avatarView.getAvatarView();
        this.c = avatarView2;
        this.d = avatarView.getAvatarMask();
        AvatarPresenter avatarPresenter = new AvatarPresenter();
        this.e = avatarPresenter;
        this.f = "";
        C192355107a c192355107a = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
        this.g = c192355107a;
        avatarPresenter.bindView(this);
        avatarPresenter.setMobInfo("profile_edit", "click_head");
        avatarPresenter.initHeadUploadHelper(fragment.getActivity(), fragment);
        c192355107a.b.postValue(new C0L5H("edit_profile_avatar_show"));
        fragment.getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0L5G
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.e.dismissProgressDialog();
                this.a.e.bindView(null);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarView2, new ACListenerS49S0100000_12(this, 47));
        c192355107a.j.observe(fragment, new C511280Jud(new ALambdaS922S0100000_38(this, 665)));
        c192355107a.g.observe(fragment, new C511280Jud(new ALambdaS511S0200000_38(this, avatarView, 109)));
        c192355107a.h.observe(fragment.getViewLifecycleOwner(), new C511280Jud(new ALambdaS922S0100000_38(this, 666)));
    }
}
