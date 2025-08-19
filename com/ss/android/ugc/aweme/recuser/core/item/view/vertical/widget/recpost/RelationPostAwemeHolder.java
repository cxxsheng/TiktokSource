package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.recpost;

import X.C05AE;
import X.C08CP;
import X.C1901400zTD;
import X.C1901410zTE;
import X.C19324410cB;
import X.C19325610cN;
import X.C19512111Fk;
import X.C1EAQ;
import X.C21629519e6;
import X.C556160Lkp;
import X.C562600LvD;
import X.InterfaceC19325810cP;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationPostAwemeHolder extends RecyclerView.ViewHolder implements InterfaceC19325810cP {
    public final RelationPostAwemeConfig a;
    public final SmartImageView b;
    public final C1901400zTD c;
    public C19324410cB d;
    public C1901410zTE e;
    public List<C1901410zTE> f;
    public int g;
    public int h;
    public final Lazy i;

    @Override // X.InterfaceC19325810cP
    public final void LLJLL() {
        Story24BlurStruct story24BlurStruct;
        Aweme aweme;
        List<C1901410zTE> list;
        User user;
        Integer numValueOf;
        int i;
        User user2;
        User user3;
        C1901410zTE c1901410zTE = this.e;
        String uid = null;
        if (c1901410zTE != null) {
            story24BlurStruct = c1901410zTE.LIZIZ;
        } else {
            story24BlurStruct = null;
        }
        if (story24BlurStruct != null) {
            C19325610cN c19325610cN = (C19325610cN) this.i.getValue();
            C1901410zTE c1901410zTEInvoke = c19325610cN.LIZLLL.invoke();
            if (c1901410zTEInvoke != null && c1901410zTEInvoke.LIZIZ != null && c1901410zTEInvoke.LIZ == null) {
                C19324410cB c19324410cB = c19325610cN.LJII;
                if (c19324410cB != null && (user3 = c19324410cB.LIZ) != null) {
                    numValueOf = Integer.valueOf(user3.getFollowStatus());
                } else {
                    numValueOf = null;
                }
                if (c1901410zTEInvoke.LIZ != null) {
                    i = 4;
                } else {
                    i = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("click story cover, ");
                C19324410cB c19324410cB2 = c19325610cN.LJII;
                if (c19324410cB2 != null && (user2 = c19324410cB2.LIZ) != null) {
                    uid = user2.getUid();
                }
                sb.append(uid);
                sb.append(", ");
                sb.append(c1901410zTEInvoke.LIZ());
                sb.append(", state:");
                sb.append(i);
                sb.append(", followStatus:");
                sb.append(numValueOf);
                RelationLog.i("recommend_post", StringBuilderCache.release(sb));
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    if (i != 2 && i == 3) {
                        DuxToast.showText(c19325610cN.LIZ.getContext(), R.string.__res_0x7f1173dd);
                        return;
                    }
                    return;
                }
                DuxToast.showText(c19325610cN.LIZ.getContext(), R.string.__res_0x7f1173de);
                return;
            }
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showFailToast(this.itemView.getContext(), "网络不可用");
            return;
        }
        C1901410zTE c1901410zTE2 = this.e;
        if (c1901410zTE2 != null && (aweme = c1901410zTE2.LIZ) != null && (list = this.f) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((C1901410zTE) it.next()).LIZ;
                if (aweme2 != null) {
                    arrayList.add(aweme2);
                }
            }
            User author = aweme.getAuthor();
            if (author == null) {
                return;
            }
            C562600LvD.LIZ = C19512111Fk.LIZIZ.getAwemeModel(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), author.getUid(), author.getSecUid(), true, null, "17");
            Bundle bundle = new Bundle();
            bundle.putString("id", aweme.getAid());
            bundle.putString("video_from", "from_relation_list_card");
            bundle.putInt("video_type", 0);
            bundle.putString("userid", author.getUid());
            bundle.putString("sec_userid", author.getSecUid());
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putString("refer", "others_homepage");
            bundle.putInt("from_post_list", 1);
            this.a.LJI.invoke(bundle);
            View view = this.itemView;
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), this.itemView.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(UGFileUtilsKt.getContext(), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute.open();
            Function3<User, Integer, Integer, Unit> function3 = this.a.LJFF;
            C19324410cB c19324410cB3 = this.d;
            if (c19324410cB3 != null && (user = c19324410cB3.LIZ) != null) {
                author = user;
            }
            function3.invoke(author, Integer.valueOf(this.h), Integer.valueOf(getAdapterPosition()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationPostAwemeHolder(RelationPostAwemeConfig config, View view) {
        Aweme aweme;
        String str;
        super(view);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = config;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ne4);
        this.b = smartImageView;
        this.c = new C1901400zTD(config.LJ.LJFF, config.LIZ);
        this.g = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(this, 195);
        AObjectS175S0100000_38 aObjectS175S0100000_382 = new AObjectS175S0100000_38(this, 196);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 678));
        if (smartImageView != null) {
            smartImageView.setActualImageScaleType(ScaleType.CENTER_CROP);
        }
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 832)), aObjectS175S0100000_38);
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 833)), aObjectS175S0100000_382);
        if (smartImageView != null) {
            C1901410zTE c1901410zTE = this.e;
            if (c1901410zTE != null) {
                aweme = c1901410zTE.LIZ;
            } else {
                aweme = null;
            }
            if (C21629519e6.LJJJIL(aweme)) {
                str = "图文";
            } else {
                C1901410zTE c1901410zTE2 = this.e;
                if (C21629519e6.LJJLIIIJLLLLLLLZ(c1901410zTE2 != null ? c1901410zTE2.LIZ : null)) {
                    str = "全景视频";
                } else {
                    str = "视频";
                }
            }
            smartImageView.setContentDescription(str);
            C05AE.LIZ(smartImageView, "");
        }
    }
}
