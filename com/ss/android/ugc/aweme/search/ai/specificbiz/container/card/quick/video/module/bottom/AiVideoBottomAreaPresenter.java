package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.bottom;

import X.C1207240hPb;
import X.C850710XIs;
import X.C872770Y5o;
import X.C877450YNo;
import X.C880180YYb;
import X.C880190YYc;
import X.C882050YcC;
import X.InterfaceC872790Y5q;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiVideoBottomAreaPresenter extends C882050YcC<C1207240hPb<AiVideoCardInfo>> implements InterfaceC872790Y5q {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 843));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 840));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 844));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 839));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 841));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 842));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 838));

    @Override // X.InterfaceC872790Y5q
    public final /* synthetic */ void LJJJZ(long j, Aweme aweme) {
    }

    @Override // X.InterfaceC872790Y5q
    public final /* synthetic */ String LLILLL() {
        return null;
    }

    @Override // X.InterfaceC872790Y5q
    public final void LLLLIL(String str, int i, long j, Aweme aweme) {
    }

    @Override // X.InterfaceC872790Y5q
    public final void P(Aweme aweme, int i, String str, long j, Map map) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiVideoCardInfo> c1207240hPb) {
        UserVerify userVerify;
        Aweme aweme;
        UrlModel avatarThumb;
        AiVideoCardInfo aiVideoCardInfo;
        Aweme aweme2;
        User author;
        C1207240hPb<AiVideoCardInfo> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Integer, C880190YYc> map = C880180YYb.LIZ;
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        String nickname = null;
        if (c1207240hPb2 != null && (aiVideoCardInfo = (AiVideoCardInfo) c1207240hPb2.c) != null && (aweme2 = aiVideoCardInfo.getAweme()) != null && (author = aweme2.getAuthor()) != null) {
            userVerify = new UserVerify(author.getAvatarThumb(), author.getCustomVerify(), author.getEnterpriseVerifyReason(), Integer.valueOf(author.getVerificationType()), author.getWeiboVerify(), author.getAccountCertInfoStruct());
        } else {
            userVerify = null;
        }
        Pair pairLIZ = C880180YYb.LIZ(userVerify, false, false, false);
        if (pairLIZ != null) {
            ImageView imageView = (ImageView) this.g.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) this.g.getValue();
            if (imageView2 != null) {
                imageView2.setImageResource(((Number) pairLIZ.getFirst()).intValue());
            }
        } else {
            ImageView imageView3 = (ImageView) this.g.getValue();
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        AiVideoCardInfo aiVideoCardInfo2 = model.c;
        if (aiVideoCardInfo2 != null && (aweme = aiVideoCardInfo2.getAweme()) != null) {
            TextView textView = (TextView) this.c.getValue();
            if (textView != null) {
                textView.setText(aweme.getDesc());
            }
            ((C872770Y5o) this.i.getValue()).LIZIZ(aweme);
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.d.getValue();
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                avatarThumb = author2.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            FrescoHelper.LJI(simpleDraweeView, avatarThumb, (int) C850710XIs.LIZIZ(14), (int) C850710XIs.LIZIZ(14), "ai_video");
            TextView textView2 = (TextView) this.e.getValue();
            if (textView2 != null) {
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    nickname = author3.getNickname();
                }
                textView2.setText(nickname);
            }
            TextView textView3 = (TextView) this.h.getValue();
            if (textView3 != null) {
                textView3.setText(C877450YNo.LIZIZ(aweme));
            }
        }
    }
}
