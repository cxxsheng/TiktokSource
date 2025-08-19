package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C0FF8;
import X.C1710880uVv;
import X.C2234501CQz;
import X.InterfaceC1732500v4n;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardCancelAvatarClickExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AuthorInfoUI extends AbsCellUI<AuthorInfoState> implements InterfaceC1732500v4n {
    public AvatarImageView avatarIv;
    public DmtTextView nameTv;
    public View shadow;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_x_res_0x7f0a4c56;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.avatarIv = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e3o);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e4__res_0x7f0a254e);
        this.shadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.a_7_res_0x7f0a0cbb);
    }

    public final void bindAuthorInfo(String str, UrlModel urlModel) {
        ImFrescoHelper.LIZ(this.avatarIv, urlModel, "AuthorInfoHolder");
        DmtTextView dmtTextView = this.nameTv;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1714, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1714, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AuthorInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AuthorInfoState state, int i, List<? extends Object> payloads) {
        String str;
        GradientDrawable gradientDrawable;
        Drawable background;
        ShareAwemeContent content;
        AvatarImageView avatarImageView;
        ShareAwemeContent.LongVideoInfo longVideoInfo;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ShareAwemeContent content2 = state.getContent();
        Drawable drawableMutate = null;
        if (content2 != null && (longVideoInfo = content2.getLongVideoInfo()) != null) {
            str = longVideoInfo.title;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            AvatarImageView avatarImageView2 = this.avatarIv;
            if (avatarImageView2 != null) {
                IMExtKt.LJI(avatarImageView2);
            }
            DmtTextView dmtTextView = this.nameTv;
            if (dmtTextView != null) {
                IMExtKt.LJI(dmtTextView);
            }
            View view = this.shadow;
            if (view != null) {
                IMExtKt.LJI(view);
                return;
            }
            return;
        }
        AvatarImageView avatarImageView3 = this.avatarIv;
        if (avatarImageView3 != null) {
            IMExtKt.LJJ(avatarImageView3);
        }
        View view2 = this.shadow;
        if (view2 != null) {
            IMExtKt.LJJ(view2);
        }
        DmtTextView dmtTextView2 = this.nameTv;
        if (dmtTextView2 != null) {
            IMExtKt.LJJ(dmtTextView2);
            dmtTextView2.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060f08));
        }
        if (!TextUtils.isEmpty(state.getAuthorUid())) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = state.getAuthorUid();
            c0ff8.LIZ.LIZIZ = state.getAuthorSecUid();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "AuthorInfoHolder-onBindState";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34(this, state, 73));
        } else {
            bindAuthorInfo(state.getContentName(), state.getContentThumb());
        }
        if (!((Boolean) IMAwemeShareCardCancelAvatarClickExp.LIZ.getValue()).booleanValue() && (content = state.getContent()) != null && (avatarImageView = this.avatarIv) != null) {
            ViewExtensionKt.LIZJ(avatarImageView, new ALambdaS918S0100000_34(content, 598));
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            View view3 = this.shadow;
            if (view3 != null && (background = view3.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
            }
        }
    }
}
