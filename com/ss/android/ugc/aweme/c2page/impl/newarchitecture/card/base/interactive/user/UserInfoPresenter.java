package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.user;

import X.AbstractC2204171B8i;
import X.C0G9N;
import X.C0ME3;
import X.C14MU;
import X.C1BCM;
import X.C2204521B9r;
import X.C2226908hE;
import X.C365201Nf;
import X.RunnableC899803Wv;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.JobDisperser;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2AvatarImgExp;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2LightenResizeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UserInfoPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(54));

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.cv6);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.user_name);
        if (C1BCM.LJIJ(aweme)) {
            ((C0G9N) this.a.getValue()).LIZ(aweme, getPageContext().getScene().getValue(), "avatar");
        }
        String strLIZIZ = null;
        if (IPadUIService.LIZ.getInstance().LJIIIIZZ().LIZLLL()) {
            if (smartImageView != null) {
                smartImageView.setController(null);
            }
            TransmitHandler transmitHandler = JobDisperser.LIZ;
            ALambdaS319S0300000_46 aLambdaS319S0300000_46 = new ALambdaS319S0300000_46(this, aweme, smartImageView, 1);
            if (smartImageView != null) {
                JobDisperser.LIZIZ.put((Object) smartImageView, (Object) aLambdaS319S0300000_46);
                if (!JobDisperser.LIZJ) {
                    JobDisperser.LIZJ = true;
                    JobDisperser.LIZ.post(RunnableC899803Wv.a);
                }
            }
        } else {
            LIZ(smartImageView, aweme);
        }
        if (appCompatTextView != null) {
            Function1<Aweme, C365201Nf> function1LIZ = getPageContext().getArguments().LIZIZ.LJI.LIZIZ.LIZ(getCardContext().j);
            if (function1LIZ != null) {
                function1LIZ.invoke(aweme).getClass();
            } else if (C2204521B9r.LJ(aweme)) {
                IRoom liveRoom = aweme.getLiveRoom();
                if (liveRoom != null && (owner = liveRoom.getOwner()) != null) {
                    strLIZIZ = owner.getNickName();
                }
            } else {
                User author = aweme.getAuthor();
                if (author != null) {
                    strLIZIZ = UserNameUtils.LIZIZ(author, "");
                }
            }
            appCompatTextView.setText(strLIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("用户名");
            sb.append((Object) appCompatTextView.getText());
            appCompatTextView.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(SmartImageView smartImageView, Aweme aweme) {
        UrlModel avatarThumb;
        List<String> urlList;
        C2226908hE c2226908hE;
        String uri;
        UrlModel avatarThumb2;
        ImagePiplinePriority imagePiplinePriority;
        IBaseUser owner;
        IImageModel avatarThumb3;
        Function1<Aweme, C365201Nf> function1LIZ = getPageContext().getArguments().LIZIZ.LJI.LIZIZ.LIZ(getCardContext().j);
        if (function1LIZ != null) {
            function1LIZ.invoke(aweme).getClass();
            return;
        }
        if (C2204521B9r.LJ(aweme)) {
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom == null || (owner = liveRoom.getOwner()) == null || (avatarThumb3 = owner.getAvatarThumb()) == null) {
                return;
            } else {
                c2226908hE = new C2226908hE(avatarThumb3.getUri(), avatarThumb3.getUrls());
            }
        } else {
            User author = aweme.getAuthor();
            if (author == null || (avatarThumb = author.getAvatarThumb()) == null || (urlList = avatarThumb.getUrlList()) == null) {
                return;
            }
            User author2 = aweme.getAuthor();
            if (author2 == null || (avatarThumb2 = author2.getAvatarThumb()) == null || (uri = avatarThumb2.getUri()) == null) {
                uri = "";
            }
            c2226908hE = new C2226908hE(uri, urlList);
        }
        if (smartImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.into(smartImageView);
        Lazy lazy = DataUtils.LIZ;
        lightenImageRequestBuilderLoad.callerId(DataUtils.LIZIZ(getPageContext().getScene().getValue()));
        int iIntValue = ((Number) C2AvatarImgExp.LIZ.getValue()).intValue();
        if (iIntValue == 2) {
            imagePiplinePriority = ImagePiplinePriority.IMMEDIATE;
        } else if (iIntValue == 1) {
            imagePiplinePriority = ImagePiplinePriority.LOW;
        } else {
            imagePiplinePriority = ImagePiplinePriority.MEDIUM;
        }
        lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
        if (C2LightenResizeSetting.LIZ()) {
            int width = smartImageView.getWidth();
            int height = smartImageView.getHeight();
            if (width > 0 && height > 0) {
                lightenImageRequestBuilderLoad.resize(smartImageView.getWidth(), smartImageView.getHeight());
            }
        }
        C0ME3 pageContext = getPageContext();
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        pageContext.M70(new C14MU(1, lightenImageRequestBuilderLoad, aweme), IDispatcher.EventType.NONE);
        lightenImageRequestBuilderLoad.display();
    }
}
